package com.composechef.alize.ui.features.search

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.composechef.alize.R
import com.composechef.alize.model.City
import com.composechef.alize.ui.preview.PreviewData
import com.composechef.alize.ui.features.search.components.CityRow
import com.composechef.alize.ui.theme.AlizeTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchScreen(
    uiState: SearchUiState,
    onQueryChange: (String) -> Unit,
    onRetry: () -> Unit,
    onCitySelected: (City) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    var query by rememberSaveable { mutableStateOf("") }
    val focusRequester = remember { FocusRequester() }
    LaunchedEffect(Unit) { focusRequester.requestFocus() }

    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                title = { Text(text = stringResource(R.string.action_search)) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = stringResource(R.string.action_back)
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                ),
            )
        },
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
        ) {
            OutlinedTextField(
                value = query,
                onValueChange = {
                    query = it
                    onQueryChange(it)
                },
                label = { Text(text = stringResource(R.string.search_field_label)) },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = null
                    )
                },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .focusRequester(focusRequester),
            )
            when (uiState) {
                SearchUiState.Idle -> Message(
                    text = stringResource(R.string.search_hint)
                )

                SearchUiState.Loading -> LinearProgressIndicator(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                )

                SearchUiState.Empty -> Message(
                    text = stringResource(R.string.search_empty)
                )

                is SearchUiState.Error -> Column {
                    Message(text = stringResource(uiState.message))
                    Button(
                        onClick = onRetry,
                        modifier = Modifier.padding(horizontal = 16.dp),
                    ) {
                        Text(text = stringResource(R.string.action_retry))
                    }
                }

                is SearchUiState.Results -> LazyColumn(
                    modifier = Modifier.padding(top = 8.dp)
                ) {
                    items(uiState.cities, key = { it.id }) { city ->
                        CityRow(
                            city = city,
                            onClick = { onCitySelected(city) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun Message(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = Modifier.padding(16.dp),
    )
}

@Preview(showBackground = true)
@Composable
private fun SearchScreenResultsPreview() {
    AlizeTheme {
        SearchScreen(
            uiState = SearchUiState.Results(
                listOf(
                    PreviewData.kinshasa,
                    PreviewData.kisangani
                )
            ),
            onQueryChange = {},
            onRetry = {},
            onCitySelected = {},
            onBack = {},
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun SearchScreenEmptyPreview() {
    AlizeTheme {
        SearchScreen(
            uiState = SearchUiState.Empty,
            onQueryChange = {},
            onRetry = {},
            onCitySelected = {},
            onBack = {})
    }
}

@Preview(showBackground = true)
@Composable
private fun SearchScreenIdlePreview() {
    AlizeTheme {
        SearchScreen(
            uiState = SearchUiState.Idle,
            onQueryChange = {},
            onRetry = {},
            onCitySelected = {},
            onBack = {},
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun SearchScreenErrorPreview() {
    AlizeTheme {
        SearchScreen(
            uiState = SearchUiState.Error(R.string.error_network),
            onQueryChange = {},
            onRetry = {},
            onCitySelected = {},
            onBack = {},
        )
    }
}
