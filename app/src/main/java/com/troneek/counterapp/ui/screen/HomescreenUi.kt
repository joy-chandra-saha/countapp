package com.troneek.counterapp.ui.screen

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun Homescreenui(
    viewmodel: HomeViewmodel = viewModel()
) {

    val uiState by viewmodel.uiState.collectAsStateWithLifecycle()
    HomescreenContent(
        uiState = uiState,
        onEvent = viewmodel::onEvent
    )

}




@Composable
fun HomescreenContent(
    uiState: HomeUiState,
    onEvent: (HomeUiEvent) -> Unit
) {
    Scaffold(
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(paddingValues = innerPadding)
                .padding(16.dp)
        ) {

            Text("Count = ${uiState.count}"
            )

            Spacer(modifier = Modifier.height(100.dp))

            Button(
                onClick = {
                    onEvent(HomeUiEvent.addone)
                }

            ) { Text("Add one") }

            Spacer(modifier = Modifier.height(100.dp))

            Button(
                onClick = {
                    onEvent(HomeUiEvent.subone)
                }
            ) { Text("Sub one") }


        }
    }
}


@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun HomescreenPreview() {
    HomescreenContent(
        uiState = HomeUiState(count = 0),
        onEvent = {}
    )
}