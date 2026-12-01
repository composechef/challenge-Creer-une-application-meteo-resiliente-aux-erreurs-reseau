package com.composechef.alize.ui.features.weather.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.composechef.alize.R
import com.composechef.alize.ui.theme.AlizeTheme

@Composable
fun WeatherMetric(
    label: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        Text(text = value, style = MaterialTheme.typography.titleMedium)
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.7f),
        )
    }
}

@Preview
@Composable
private fun WeatherMetricPreview() {
    AlizeTheme {
        Surface(color = MaterialTheme.colorScheme.primaryContainer) {
            WeatherMetric(
                label = stringResource(R.string.metric_humidity),
                value = stringResource(R.string.value_percent, 62),
                modifier = Modifier.padding(16.dp),
            )
        }
    }
}
