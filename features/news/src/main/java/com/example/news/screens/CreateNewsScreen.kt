package com.example.news.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.news.ui.DeepBlue
import com.example.news.ui.AccentOrange
import com.example.news.ui.SoftGray
import com.example.news.ui.TextLight
import com.example.news.viewModel.CreateNewsViewModel

@Composable
fun CreateNewsScreen(
    viewModel: CreateNewsViewModel,
    onNavigateToNewsScreen: () -> Unit,
    userId: Long,
    modifier: Modifier
) {
    var title by remember { mutableStateOf("") }
    var content by remember { mutableStateOf("") }
    var selectedCategoryId by remember { mutableStateOf<Long?>(null) }
    var image by remember { mutableStateOf("") }
    var showCategorySelector by remember { mutableStateOf(false) }
    val categories by viewModel.categories.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SoftGray)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "📝 Создание новости",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            color = DeepBlue
        )
        OutlinedTextField(
            value = title,
            onValueChange = { title = it },
            label = { Text("Заголовок") },
            placeholder = { Text("Введите заголовок...") },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = com.example.news.ui.AccentOrange,
                unfocusedBorderColor = TextLight
            )
        )

        OutlinedTextField(
            value = content,
            onValueChange = { content = it },
            label = { Text("Содержание") },
            placeholder = { Text("Введите текст новости...") },
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp),
            shape = RoundedCornerShape(16.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = com.example.news.ui.AccentOrange,
                unfocusedBorderColor = TextLight
            )
        )

        OutlinedTextField(
            value = categories.find { it.id == selectedCategoryId }?.name ?: "",
            onValueChange = {},
            label = { Text("Категория") },
            placeholder = { Text("Выберите категорию") },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            trailingIcon = {
                IconButton(onClick = { showCategorySelector = true }) {
                    Icon(Icons.Default.ArrowDropDown, contentDescription = "Выбрать")
                }
            },
            readOnly = true,
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = com.example.news.ui.AccentOrange,
                unfocusedBorderColor = TextLight
            )
        )

        OutlinedTextField(
            value = image,
            onValueChange = { image = it },
            label = { Text("URL изображения") },
            placeholder = { Text("https://example.com/image.jpg") },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = com.example.news.ui.AccentOrange,
                unfocusedBorderColor = TextLight
            )
        )

        Spacer(modifier = Modifier.weight(1f))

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
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            colors = ButtonDefaults.buttonColors(containerColor = com.example.news.ui.AccentOrange),
            shape = RoundedCornerShape(50.dp)
        ) {
            Text("Опубликовать новость", fontSize = 16.sp, fontWeight = FontWeight.Bold)
        }
    }

    if (showCategorySelector) {
        AlertDialog(
            onDismissRequest = { showCategorySelector = false },
            title = { Text("Выберите категорию", fontWeight = FontWeight.Bold) },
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
                            Text(category.name, modifier = Modifier.fillMaxWidth())
                        }
                        Divider()
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { showCategorySelector = false }) {
                    Text("Отмена", color = AccentOrange)
                }
            },
            shape = RoundedCornerShape(24.dp)
        )
    }

}