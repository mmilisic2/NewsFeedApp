package etf.ri.rma.newsfeedapp.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.DateRangePicker
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.rememberDateRangePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import etf.ri.rma.newsfeedapp.data.network.NewsDAO
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.format.DateTimeFormatter

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FilterScreen(navController: NavController) {
    val context = LocalContext.current
    val newsDao = remember { NewsDAO.getInstance(context) }
    val coroutineScope = rememberCoroutineScope()

    var dateRangePickerShown by remember { mutableStateOf(false) }
    val savedStateHandle = navController.previousBackStackEntry?.savedStateHandle
    var selectedCategory by remember {
        mutableStateOf(savedStateHandle?.get<String>("selectedCategory") ?: "Sve")
    }
    var startDate by remember {
        mutableStateOf(savedStateHandle?.get<LocalDate>("startDate"))
    }
    var endDate by remember {
        mutableStateOf(savedStateHandle?.get<LocalDate>("endDate"))
    }
    var unwantedWord by remember { mutableStateOf("") }
    var unwantedWordsList by remember {
        mutableStateOf(savedStateHandle?.get<List<String>>("unwantedWords") ?: emptyList())
    }
    val dateFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .background(MaterialTheme.colorScheme.background),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        FilterChipNews(
            selectedCategory = selectedCategory,
            onCategorySelected = { category ->
                selectedCategory = category
            },
            navController = navController,
            showViseFilteraChip = false,
            onCategorySelectedWithApi = { category ->
                coroutineScope.launch {
                    newsDao.getTopStoriesByCategory(category)
                }
            }
        )
        Row(
            modifier = Modifier.fillMaxWidth()
                .background(MaterialTheme.colorScheme.background)
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = if (startDate != null && endDate != null) {
                    "${startDate!!.format(dateFormatter)};${endDate!!.format(dateFormatter)}"
                } else {
                    "Odaberite opseg datuma:"
                },
                modifier = Modifier.testTag("filter_daterange_display")
                    .background(MaterialTheme.colorScheme.background),
                color = MaterialTheme.colorScheme.onBackground
            )

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = { dateRangePickerShown = true },
                modifier = Modifier.testTag("filter_daterange_button")
                    .background(MaterialTheme.colorScheme.background)
            ) {
                Text("Odaberi datume",
                    color = MaterialTheme.colorScheme.onBackground)
            }
        }
        Row(
            modifier = Modifier.fillMaxWidth()
                .background(MaterialTheme.colorScheme.background)
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextField(
                value = unwantedWord,
                onValueChange = { unwantedWord = it },
                label = { Text("Dodajte nepoželjnu riječ",
                    color = MaterialTheme.colorScheme.onBackground) },
                modifier = Modifier
                    .weight(1f)
                    .testTag("filter_unwanted_input"),
                colors = TextFieldDefaults.colors(
                    focusedIndicatorColor = MaterialTheme.colorScheme.primary,
                    unfocusedIndicatorColor = MaterialTheme.colorScheme.onBackground,
                    focusedLabelColor = MaterialTheme.colorScheme.primary,
                    unfocusedLabelColor = MaterialTheme.colorScheme.onBackground
                )
            )
            Button(
                onClick = {
                    val word = unwantedWord.trim()
                    if (word.isNotEmpty() && unwantedWordsList.none { it.equals(word, ignoreCase = true) }) {
                        unwantedWordsList = unwantedWordsList + word
                        unwantedWord = ""
                    }
                },
                modifier = Modifier.testTag("filter_unwanted_add_button")
                    .background(MaterialTheme.colorScheme.background),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary
                )
            ) {
                Text("Dodaj",
                    color = MaterialTheme.colorScheme.onBackground)
            }
        }
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .testTag("filter_unwanted_list")
                .padding(horizontal = 16.dp)
                .background(MaterialTheme.colorScheme.background)
        ) {
            unwantedWordsList.forEach { word ->
                Text(text = word,
                    color = MaterialTheme.colorScheme.onBackground)
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        Button(
            onClick = {
                navController.previousBackStackEntry?.savedStateHandle?.apply {
                    set("selectedCategory", selectedCategory)
                    set("startDate", startDate)
                    set("endDate", endDate)
                    set("unwantedWords", unwantedWordsList)
                    set("filtersApplied", true) // filteri su primijenjeni
                }

                // cuvamo stanje
                navController.popBackStack()
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .testTag("filter_apply_button")
                .background(MaterialTheme.colorScheme.background),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            )
        ) {
            Text("Primijeni filtere",
                color = MaterialTheme.colorScheme.onBackground)
        }
    }

    if (dateRangePickerShown) {
        val datePickerState = rememberDateRangePickerState()
        DatePickerDialog(
            onDismissRequest = { dateRangePickerShown = false },
            confirmButton = {
                TextButton(onClick = {
                    startDate = datePickerState.selectedStartDateMillis?.let {
                        LocalDate.ofEpochDay(it / (24 * 60 * 60 * 1000))
                    }
                    endDate = datePickerState.selectedEndDateMillis?.let {
                        LocalDate.ofEpochDay(it / (24 * 60 * 60 * 1000))
                    }
                    dateRangePickerShown = false
                }) {
                    Text("OK",
                        color = MaterialTheme.colorScheme.onBackground)
                }
            },
            dismissButton = {
                TextButton(onClick = { dateRangePickerShown = false }) {
                    Text("Cancel",
                        color = MaterialTheme.colorScheme.onBackground)
                }
            }
        ) {
            DateRangePicker(state = datePickerState)
        }
    }
}