package com.example.news.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.ArrowDropUp
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.example.news.model.CategoryUi
import com.example.news.viewModel.CreateNewsViewModel
import com.example.news.viewModel.NewsViewModel

@Composable
fun CreateNewsScreen(
    viewModel: CreateNewsViewModel,
    onNavigateToNewsScreen: () -> Unit,
    userId: Long,
    modifier: Modifier
) {
    var title by remember { mutableStateOf("") }
    var content by remember { mutableStateOf("") }
    var selectedCategoryId: Long? by remember { mutableStateOf(null) }
    var image by remember { mutableStateOf("") }

    var showCategorySelector by remember { mutableStateOf(false) }
    val categories by viewModel.categories.collectAsState()

    Column(modifier = modifier.fillMaxSize()) {
        OutlinedTextField(
            value = title,
            onValueChange = { title = it },
            label = { Text("News title") },
            placeholder = { Text("Enter news title") }
        )

        OutlinedTextField(
            value = content,
            onValueChange = { content = it },
            label = { Text("News content") },
            placeholder = { Text("Enter news content") }
        )

        OutlinedTextField(
            value = categories.find { it.id == selectedCategoryId }?.name ?: "",
            onValueChange = { },
            label = { Text("News category") },
            placeholder = { Text("Chose news category") },
            trailingIcon = {
                IconButton(onClick = { showCategorySelector = true }) {
                    Icon(
                        imageVector = Icons.Default.ArrowDropDown,
                        contentDescription = null,
                    )
                }
            }
        )

        OutlinedTextField(
            value = image,
            onValueChange = { image = it },
            label = { Text("News title") },
            placeholder = { Text("Enter news title") }
        )

        Button(
            onClick = {
                viewModel.createNews(
                    title = title,
                    content = content,
                    categoryName = categories.find { it.id == selectedCategoryId }?.name ?: "",
                    authorId = userId,
                    image = image
                )

                onNavigateToNewsScreen()
            }

        ) {
            Text(
                text = "Create article"
            )
        }

        if (showCategorySelector) {
            AlertDialog(
                onDismissRequest = { showCategorySelector = false },
                title = { Text(text = "Choose category") },
                text = {
                    Column {
                        categories.forEach { category ->
                            TextButton(
                                onClick = {
                                    selectedCategoryId = category.id
                                    showCategorySelector = false
                                },
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = category.name,
                                    modifier = Modifier.fillMaxWidth()
                                )
                            }
                            Divider()
                        }
                    }
                    if (categories.isEmpty()) {
                        Text(
                            text = "Category is empty"
                        )
                    }
                },
                confirmButton = {
                    TextButton(onClick = { showCategorySelector = false }) {
                        Text("Cancel")
                    }
                }
            )
        }
    }


}