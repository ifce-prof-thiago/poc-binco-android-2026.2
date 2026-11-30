package br.edu.ifce.ads.poc_bingo.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.json.JSONObject

val resp = """
            {
                "B": [7, 8, 10, 13, 14],
                "G": [47, 52, 53, 54, 57],
                "I": [16, 21, 26, 27, 28],
                "N": [36, 43, 0, 44, 45],
                "O": [61, 65, 68, 69, 74]
            }
        """.trimIndent()

@Composable
fun SheetScreen(numbers: Set<Int>) {
    val json = JSONObject(resp)
    val letters = listOf("B", "I", "N", "G", "O")
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Row {
            letters.forEach { letter ->
                Cell(
                    value = letter,
                    background = Color.Blue,
                    color = Color.White
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        repeat(5) { index ->
            Row {
                letters.forEach { letter ->
                    val number =
                        json.getJSONArray(letter)
                            .getInt(index)

                    val text = if (number == 0) "LIVRE" else number.toString()
                    Cell(
                        value = text,
                        background = if (number in numbers) Color.Cyan else Color.Yellow
                    )
                }
            }
        }

    }
}

@Composable
fun RowScope.Cell(
    value: String,
    background: Color,
    color: Color = Color.Black
) {
    Box(
        modifier = Modifier
            .weight(1f)
            .aspectRatio(1f)
            .padding(2.dp)
            .background(background),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = value,
            color = color,
            fontSize = if (value == "LIVRE") 12.sp else 20.sp,
            fontWeight = FontWeight.Bold
        )
    }

}