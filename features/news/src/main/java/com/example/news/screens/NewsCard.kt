package com.example.news.screens

import android.util.Log
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.news.model.NewsUi
import com.example.news.screens.utils.ShimmerPlaceholder
import com.example.news.ui.AccentOrange
import com.example.news.ui.CardWhite
import com.example.news.ui.SoftGray
import com.example.news.ui.TextDark
import com.example.news.ui.TextLight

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
            .animateContentSize(),
        shape = RoundedCornerShape(20.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        colors = CardDefaults.cardColors(containerColor = CardWhite),
        onClick = { onClick(news) }
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Изображение с обрезкой
            Box(
                modifier = Modifier
                    .size(100.dp, 100.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(SoftGray)
            ) {
                AsyncImage(
                    model = news.image,
                    contentDescription = null,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop,
                    onLoading = {isLoading = true},
                    onSuccess = {isLoading = false}
                )
                if (isLoading) {
                    ShimmerPlaceholder(modifier = Modifier.fillMaxSize())
                }
            }

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = news.title,
                    style = MaterialTheme.typography.titleMedium,
                    color = TextDark,
                    fontWeight = FontWeight.Bold,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(modifier = Modifier.height(6.dp))

                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = AccentOrange.copy(alpha = 0.1f)
                    ) {
                        Text(
                            text = news.categoryName.uppercase(),
                            fontSize = 10.sp,
                            color = AccentOrange,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                        )
                    }
                    Text(
                        text = news.publishedAt.toString(),
                        style = MaterialTheme.typography.labelSmall,
                        color = TextLight,
                        fontSize = 10.sp
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = news.content?.take(80) + "...",
                    style = MaterialTheme.typography.bodySmall,
                    color = TextLight,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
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