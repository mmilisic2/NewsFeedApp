package etf.ri.rma.newsfeedapp.screen

import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun FilterChipNews(selectedCategory: String, onCategorySelected: (String) -> Unit) {
    // on category selected je funkcija
    val categories = listOf("Sve", "Politika", "Sport", "Nauka/tehnologija", "Biznis")
    FlowRow (
        modifier = Modifier.fillMaxWidth().padding(6.dp),
    ) {
        categories.forEach { category ->
            FilterChip(
                onClick = {
                    // ako nie kliknut isti chip
                    if (selectedCategory != category) {
                        onCategorySelected(category)
                    }
                },
                selected = selectedCategory == category,
                label = { Text(text = category) },
                modifier = Modifier.padding(end = 4.dp, bottom = 4.dp).testTag(
                    when (category){
                        "Politika" -> "filter_chip_pol"
                        "Sport" -> "filter_chip_spo"
                        "Nauka/tehnologija" -> "filter_chip_sci"
                        "Sve" -> "filter_chip_all"
                        else -> "filter_chip_none"
                    }
                )
            )
        }
    }
}