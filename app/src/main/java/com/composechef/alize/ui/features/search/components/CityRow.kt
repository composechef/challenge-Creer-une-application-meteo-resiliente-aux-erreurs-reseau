package com.composechef.alize.ui.features.search.components

import androidx.compose.foundation.clickable
import androidx.compose.material3.ListItem
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import com.composechef.alize.model.City
import com.composechef.alize.ui.preview.PreviewData
import com.composechef.alize.ui.theme.AlizeTheme

@Composable
fun CityRow(city: City, onClick: () -> Unit, modifier: Modifier = Modifier) {
    ListItem(
        headlineContent = { Text(text = city.name) },
        supportingContent = { Text(text = city.country) },
        colors = ListItemDefaults.colors(containerColor = Color.Transparent),
        modifier = modifier.clickable(onClick = onClick),
    )
}

@Preview(showBackground = true)
@Composable
private fun CityRowPreview() {
    AlizeTheme {
        CityRow(city = PreviewData.dakar, onClick = {})
    }
}
