package etf.ri.rma.newsfeedapp.screen

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp

@Composable
fun SortingChips(sortOption: SortOption?, onSortOptionSelected: (SortOption) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(6.dp),
    ) {
        FilterChip(
            onClick = { onSortOptionSelected(SortOption.DATE_ASC) },
            selected = sortOption == SortOption.DATE_ASC,
            label = { Text(text = "Datum ⇩") },
            modifier = Modifier
                .padding(end = 4.dp)
                .testTag("sort_chip_date_asc")
        )
        FilterChip(
            onClick = { onSortOptionSelected(SortOption.DATE_DESC) },
            selected = sortOption == SortOption.DATE_DESC,
            label = { Text(text = "Datum ⇧") },
            modifier = Modifier
                .padding(end = 4.dp)
                .testTag("sort_chip_date_desc")
        )
    }
}