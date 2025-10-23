package com.example.desafioandroid.challenges.bugs.bug2

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp


@Composable
fun Bug2Screen() {
    val viewModel = remember { Bug2ViewModel() }
    val state by viewModel.state.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Spacer(modifier = Modifier.height(16.dp))
        GridSection(items = state)
        Spacer(modifier = Modifier.height(24.dp))
        Button(
            modifier =  Modifier
                .align(Alignment.CenterHorizontally),
            onClick = { viewModel.startCounting() }
        ) {
            Text("Contar até 100")

        }
    }
}

@Composable
fun ColumnScope.GridSection(items: List<Int>) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(5),
        modifier = Modifier
            .weight(1f)
            .fillMaxSize()
            .padding(vertical = 8.dp),
        contentPadding = PaddingValues(4.dp)
    ) {
        items(items.size) { index ->
            Box(
                modifier = Modifier
                    .padding(4.dp)
                    .size(40.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(text = items[index].toString())
            }
        }
    }
}