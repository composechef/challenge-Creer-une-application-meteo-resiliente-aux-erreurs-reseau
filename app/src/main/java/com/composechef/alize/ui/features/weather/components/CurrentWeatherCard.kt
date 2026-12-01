package com.composechef.alize.ui.features.weather.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.composechef.alize.R
import com.composechef.alize.model.City
import com.composechef.alize.model.CurrentWeather
import com.composechef.alize.ui.format.temperatureText
import com.composechef.alize.ui.format.timeText
import com.composechef.alize.ui.preview.PreviewData
import com.composechef.alize.ui.theme.AlizeTheme
import java.time.OffsetDateTime
import kotlin.math.roundToInt

@Composable
fun CurrentWeatherCard(
    city: City,
    current: CurrentWeather,
    updatedAt: OffsetDateTime,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(28.dp),
        color = MaterialTheme.colorScheme.primaryContainer,
    ) {
        Column(
            modifier = Modifier.padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = city.name,
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.SemiBold
            )
            Text(
                text = city.country,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.7f),
            )
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = temperatureText(current.temperature),
                    style = MaterialTheme.typography.displayLarge.copy(
                        fontSize = 80.sp,
                        fontWeight = FontWeight.Light
                    ),
                )
                Spacer(modifier = Modifier.weight(1f))
                Image(
                    painter = painterResource(current.condition.icon(current.isDay)),
                    contentDescription = null,
                    modifier = Modifier.size(96.dp),
                )
            }
            Text(
                text = stringResource(current.condition.label),
                style = MaterialTheme.typography.titleLarge
            )
            Text(
                text = stringResource(R.string.feels_like, temperatureText(current.feelsLike)),
                style = MaterialTheme.typography.bodyMedium,
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                WeatherMetric(
                    label = stringResource(R.string.metric_humidity),
                    value = stringResource(R.string.value_percent, current.humidity),
                )
                WeatherMetric(
                    label = stringResource(R.string.metric_wind),
                    value = stringResource(R.string.value_wind, current.windSpeed.roundToInt()),
                )
                WeatherMetric(
                    label = stringResource(R.string.metric_precipitation),
                    value = stringResource(
                        R.string.value_percent,
                        current.precipitationProbability
                    ),
                )
            }
            Text(
                text = stringResource(R.string.updated_at, timeText(updatedAt)),
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.7f),
                modifier = Modifier.padding(top = 12.dp),
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun CurrentWeatherCardPreview() {
    AlizeTheme {
        CurrentWeatherCard(
            city = PreviewData.forecast.city,
            current = PreviewData.forecast.current,
            updatedAt = PreviewData.forecast.updatedAt,
            modifier = Modifier.padding(16.dp),
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun CurrentWeatherCardNightPreview() {
    AlizeTheme(darkTheme = true) {
        CurrentWeatherCard(
            city = PreviewData.forecast.city,
            current = PreviewData.forecast.current.copy(isDay = false),
            updatedAt = PreviewData.forecast.updatedAt,
            modifier = Modifier.padding(16.dp),
        )
    }
}
