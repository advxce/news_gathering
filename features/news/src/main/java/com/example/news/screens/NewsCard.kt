package com.example.news.screens

import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.news.model.NewsUi
import com.example.news.screens.utils.ShimmerPlaceholder

@Composable
fun NewsCard(
    news: NewsUi,
    onClick: (NewsUi) -> Unit,
    modifier: Modifier = Modifier
) {
    var isLoading by remember { mutableStateOf(true) }

    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp),
        onClick = {
            onClick(news)
            Log.i("Check", "${news}")
        }
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.Top
            ) {
                Box(
                    modifier = Modifier
                        .size(100.dp)
                ) {
                    AsyncImage(
                        model = news.image,
                        contentDescription = null,
                        modifier = Modifier.fillMaxSize(),
                        onLoading = { isLoading = true },
                        onSuccess = { isLoading = false },
                        onError = { isLoading = false },
                        contentScale = ContentScale.Crop
                    )

                    if (isLoading) {
                        ShimmerPlaceholder(
                            modifier = Modifier.fillMaxSize()
                        )
                    }
                }

                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = news.title,
                        style = MaterialTheme.typography.titleMedium,
                        maxLines = 2
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = news.categoryName,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = news.publishedAt.toString(),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = news.content.toString(),
                style = MaterialTheme.typography.bodyMedium,
                maxLines = 3,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }

}

@Preview(showBackground = true)
@Composable
fun NewsCardPreview() {
    NewsCard(
        NewsUi(
            1,
            "feofweffew",
            "wefhweeehwfgewhgfehwgfehfhewgfhewfhegfhe" +
                    "fghgewfhjewgfhefhegfhewghjegfhjewgfhjghegfhjewgfhewfhefhjefhj" +
                    "ewgfhjwegfhjeghejwfhewfhjewgfhjeghjewfhjwefhjwefhjwefhw" +
                    "effewfefewfeewfefewewefhweeehwfgewhgfehwgfehfhewgfhewfhegfhe\" +\n" +
                    "                    \"fghgewfhjewgfhefhegfhewghjegfhjewgfhjghegfhjewgfhewfhefhjefhj\" +\n" +
                    "                    \"ewgfhjwegfhjeghejwfhewfhjewgfhjeghjewfhjwefhjwefhjwefhw\" +\n" +
                    "                    \"effewfefewfeewfefewe",
            "23232323",
            1,
            "sport",
            1,
            "image"
        ),
        onClick = {}
    )
}