package com.example.pz6_pr_25107k_tsikh.ui

import android.util.Log
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.pz6_pr_25107k_tsikh.R
import com.example.pz6_pr_25107k_tsikh.ui.theme.PZ6pr25107ktsikhTheme

private const val TAG = "PZ6Compose"

@Composable
fun HomeScreen(
    counter: State<Int>,
    onCounterClick: () -> Unit,
    checked: State<Boolean>,
    onCheckedChange: (Boolean) -> Unit,
    text: State<String>,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    // Composable функция читает State и подписывается на его изменения
    val counterValue = counter.value
    val checkedValue = checked.value
    val textValue = text.value

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = stringResource(R.string.screen_title),
            style = MaterialTheme.typography.displayLarge,
            color = MaterialTheme.colorScheme.primary
        )
        Text(
            text = stringResource(R.string.screen_subtitle),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onBackground
        )

        LessonCard(title = stringResource(R.string.lesson_state)) {
            Text(
                text = "Счётчик хранится снаружи Composable-функции, а функция получает значение и лямбду клика.",
                style = MaterialTheme.typography.bodyMedium
            )
            ClickCounter(
                counterValue = counterValue,
                onCounterClick = onCounterClick,
                modifier = Modifier.fillMaxWidth()
            )
        }

        LessonCard(title = stringResource(R.string.lesson_widgets)) {
            LabeledCheckbox(
                checked = checkedValue,
                label = "Переводить текст в ВЕРХНИЙ РЕГИСТР",
                onCheckedChange = onCheckedChange
            )
            OutlinedTextField(
                value = textValue,
                onValueChange = onValueChange,
                label = { Text("Текстовое поле") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
            Text(
                text = "Результат: ${if (checkedValue) textValue.uppercase() else textValue}",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.tertiary
            )
        }

        LessonCard(title = stringResource(R.string.lesson_recomposition)) {
            Text(
                text = "InfoText перезапускается только когда меняется его входной текст, а ClickCounter — при каждом изменении счётчика. Логи с тегом $TAG в Logcat.",
                style = MaterialTheme.typography.bodyMedium
            )
            InfoText(text = if (counterValue < 3) "Пока кликайте: $counterValue из 3" else "Порог достигнут!")
        }

        LessonCard(title = stringResource(R.string.lesson_remember)) {
            Text(
                text = "EvenOdd создаётся через remember(uppercase): объект сохраняется между рекомпозициями и пересоздаётся только при смене ключа.",
                style = MaterialTheme.typography.bodyMedium
            )
            EvenOddDemo(counterValue = counterValue, uppercase = checkedValue)
        }

        LessonCard(title = stringResource(R.string.lesson_remember_state)) {
            DetailsToggle()
        }
    }
}

@Composable
private fun LessonCard(
    title: String,
    content: @Composable ColumnScope.() -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.primary
            )
            content()
        }
    }
}

// Урок 6: State и колбэк вместо изменения данных внутри Composable функции
@Composable
private fun ClickCounter(
    counterValue: Int,
    onCounterClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Log.d(TAG, "ClickCounter recomposition: $counterValue")
    Text(
        text = "Кликов: $counterValue (нажмите на этот текст)",
        modifier = modifier
            .clickable(onClick = onCounterClick)
            .padding(12.dp),
        style = MaterialTheme.typography.titleMedium,
        color = MaterialTheme.colorScheme.primary
    )
}

// Урок 8: один и тот же текст не вызывает повторной рекомпозиции
@Composable
private fun InfoText(text: String) {
    Log.d(TAG, "InfoText recomposition: $text")
    Text(
        text = text,
        style = MaterialTheme.typography.titleMedium,
        color = MaterialTheme.colorScheme.secondary
    )
}

// Урок 7: Checkbox не хранит состояние сам — состояние и колбэк приходят снаружи
@Composable
private fun LabeledCheckbox(
    checked: Boolean,
    label: String,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.clickable { onCheckedChange(!checked) }
    ) {
        Checkbox(checked = checked, onCheckedChange = onCheckedChange)
        Text(text = label, style = MaterialTheme.typography.bodyLarge)
    }
}

// Урок 9: remember с ключом
class EvenOdd(private val uppercase: Boolean) {
    fun check(value: Int): String {
        var result = if (value % 2 == 0) "чётное" else "нечётное"
        if (uppercase) result = result.uppercase()
        return result
    }

    override fun toString(): String =
        "EvenOdd(uppercase=$uppercase, hash=${Integer.toHexString(hashCode())})"
}

@Composable
private fun EvenOddDemo(counterValue: Int, uppercase: Boolean) {
    val evenOdd = remember(uppercase) { EvenOdd(uppercase) }
    Log.d(TAG, "EvenOddDemo: counter=$counterValue, uppercase=$uppercase, $evenOdd")
    Text(
        text = "$counterValue — ${evenOdd.check(counterValue)}",
        style = MaterialTheme.typography.bodyLarge
    )
    Text(
        text = "Объект: $evenOdd",
        style = MaterialTheme.typography.labelSmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant
    )
}

// Урок 10: State внутри Composable + remember и делегат by
@Composable
private fun DetailsToggle() {
    var showDetails by remember { mutableStateOf(false) }

    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.clickable { showDetails = !showDetails }
    ) {
        Checkbox(checked = showDetails, onCheckedChange = null)
        Text(text = "Показать подробности", style = MaterialTheme.typography.bodyLarge)
    }
    if (showDetails) {
        Text(
            text = "State создан внутри Composable и сохраняется между рекомпозициями благодаря remember + mutableStateOf. Делегат by позволяет читать и менять значение как обычную переменную.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.secondary
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun HomeScreenPreview() {
    PZ6pr25107ktsikhTheme {
        val counter = remember { mutableIntStateOf(2) }
        val checked = remember { mutableStateOf(false) }
        val text = remember { mutableStateOf("Привет, Compose!") }
        HomeScreen(
            counter = counter,
            onCounterClick = { counter.intValue++ },
            checked = checked,
            onCheckedChange = { checked.value = it },
            text = text,
            onValueChange = { text.value = it }
        )
    }
}
