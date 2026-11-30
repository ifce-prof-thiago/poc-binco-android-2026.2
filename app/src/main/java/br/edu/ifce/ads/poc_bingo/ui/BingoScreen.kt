package br.edu.ifce.ads.poc_bingo.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import br.edu.ifce.ads.poc_bingo.infra.gateways.network.BingoSseClient
import org.json.JSONObject


@Composable
fun BingoScreen(modifier: Modifier = Modifier) {

    var numbers by remember {
        mutableStateOf<Set<Int>>(emptySet())
    }

    LaunchedEffect(Unit) {
        BingoSseClient
            .observer("http://10.0.8.131:8080/api/v1/games/b101269d-7f49-43f2-8b07-67f88855153e/events")
            .collect { resp ->
                val n = JSONObject(resp).getJSONArray("numbers")
                numbers = n.let { (0 until it.length()).map(it::getInt).toSet() }
            }
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        SheetScreen(numbers)
    }

}
