package com.composechef.alize.ui.features.weather.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.composechef.alize.R
import com.composechef.alize.model.HourlyForecast
import com.composechef.alize.ui.format.hourText
import com.composechef.alize.ui.format.temperatureText
import com.composechef.alize.ui.preview.PreviewData
import com.composechef.alize.ui.theme.AlizeTheme

@Composable
fun HourlyForecastRow(
    hourly: List<HourlyForecast>,
    modifier: Modifier = Modifier
) {
    LazyRow(
        modifier = modifier,
        contentPadding = PaddingValues(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        items(
            hourly,
            key = { it.time.toEpochSecond() },
        ) { hour ->
            HourlyForecastItem(hour)
        }
    }
}

@Composable
private fun HourlyForecastItem(hour: HourlyForecast) {
    Surface(
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.surfaceContainer
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            Text(
                text = hourText(hour.time),
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Image(
                painter = painterResource(hour.condition.icon(hour.isDay)),
                contentDescription = stringResource(hour.condition.label),
                modifier = Modifier.size(32.dp),
            )
            Text(
                text = temperatureText(hour.temperature),
                style = MaterialTheme.typography.titleMedium
            )
            Text(
                text = stringResource(R.string.value_percent, hour.precipitationProbability),
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.primary,
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun HourlyForecastRowPreview() {
    AlizeTheme {
        HourlyForecastRow(
            hourly = PreviewData.forecast.hourly,
            modifier = Modifier.padding(vertical = 16.dp),
        )
    }
}
