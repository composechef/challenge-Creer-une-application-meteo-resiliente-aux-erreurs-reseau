package com.composechef.alize.ui.format

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.composechef.alize.R
import java.time.LocalDate
import java.time.OffsetDateTime
import java.time.format.DateTimeFormatter
import java.util.Locale
import kotlin.math.roundToInt

private val TimeFormatter = DateTimeFormatter.ofPattern("HH:mm")
private val DayFormatter = DateTimeFormatter.ofPattern("EEE d", Locale.FRENCH)

/** 27,4 °C devient « 27° ». */
@Composable
fun temperatureText(celsius: Double): String = stringResource(R.string.temperature, celsius.roundToInt())

@Composable
fun hourText(time: OffsetDateTime): String = stringResource(R.string.hour_label, time.hour)

fun timeText(time: OffsetDateTime): String = time.format(TimeFormatter)

/** « Aujourd'hui », « Demain », puis « Sam. 27 ». */
@Composable
fun dayText(index: Int, date: LocalDate): String = when (index) {
    0 -> stringResource(R.string.today)
    1 -> stringResource(R.string.tomorrow)
    else -> date.format(DayFormatter).replaceFirstChar { it.titlecase(Locale.FRENCH) }
}
