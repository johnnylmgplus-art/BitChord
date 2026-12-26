package com.music.bitchord.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.music.bitchord.data.model.HomeShelf
import com.music.bitchord.data.model.ShelfItem

/** Mosaico de accesos rápidos de Bitify: carátulas grandes en tres columnas. */
@Composable
internal fun BitifyQuick(shelves: List<HomeShelf>, onClick: (ShelfItem, String) -> Unit) {
    val picks = shelves
        .flatMap { shelf -> shelf.items.map { it to shelf.title } }
        .distinctBy { it.first.videoId ?: it.first.browseId ?: it.first.title }
        .take(6)
    if (picks.isEmpty()) return
    val shape = RoundedCornerShape(topStart = 22.dp, bottomEnd = 22.dp, topEnd = 6.dp, bottomStart = 6.dp)

    Column(Modifier.padding(horizontal = 16.dp, vertical = 8.dp)) {
        Text("A un toque", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(10.dp))
        picks.chunked(3).forEach { row ->
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                row.forEach { (item, shelf) ->
                    Column(Modifier.weight(1f).clickable { onClick(item, shelf) }) {
                        AsyncImage(
                            model = item.thumbnailUrl,
                            contentDescription = null,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .fillMaxWidth()
                                .aspectRatio(1f)
                                .clip(shape)
                                .background(MaterialTheme.colorScheme.surfaceVariant),
                        )
                        Spacer(Modifier.height(4.dp))
                        Spacer(
                            Modifier.width(20.dp).height(3.dp)
                                .background(MaterialTheme.colorScheme.primary),
                        )
                        Text(
                            item.title,
                            style = MaterialTheme.typography.labelMedium,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                }
                repeat(3 - row.size) { Spacer(Modifier.weight(1f)) }
            }
            Spacer(Modifier.height(10.dp))
        }
    }
}
