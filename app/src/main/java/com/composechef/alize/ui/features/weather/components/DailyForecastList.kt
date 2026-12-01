package com.composechef.alize.ui.features.weather.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.key
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.composechef.alize.R
import com.composechef.alize.model.DailyForecast
import com.composechef.alize.ui.format.dayText
import com.composechef.alize.ui.format.temperatureText
import com.composechef.alize.ui.preview.PreviewData
import com.composechef.alize.ui.theme.AlizeTheme

@Composable
fun DailyForecastList(daily: List<DailyForecast>, modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        color = MaterialTheme.colorScheme.surfaceContainer,
    ) {
        Column {
            daily.forEachIndexed { index, day ->
                key(index) {
                    if (index > 0) HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                    DailyForecastRow(label = dayText(index, day.date), day = day)
                }
            }
        }
    }
}

@Composable
private fun DailyForecastRow(label: String, day: DailyForecast) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.weight(1f)
        )
        Text(
            text = stringResource(R.string.value_percent, day.precipitationProbability),
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.primary,
            textAlign = TextAlign.End,
            modifier = Modifier.width(48.dp),
        )
        Image(
            painter = painterResource(day.condition.icon(isDay = true)),
            contentDescription = stringResource(day.condition.label),
            modifier = Modifier
                .padding(horizontal = 12.dp)
                .size(28.dp),
        )
        Text(
            text = stringResource(
                R.string.min_max,
                temperatureText(day.minTemperature),
                temperatureText(day.maxTemperature)
            ),
            style = MaterialTheme.typography.bodyLarge,
            textAlign = TextAlign.End,
            modifier = Modifier.width(88.dp),
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun DailyForecastListPreview() {
    AlizeTheme {
        DailyForecastList(
            daily = PreviewData.forecast.daily,
            modifier = Modifier.padding(16.dp),
        )
    }
}
