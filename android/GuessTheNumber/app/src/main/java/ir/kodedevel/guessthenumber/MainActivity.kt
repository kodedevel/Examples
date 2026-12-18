package ir.kodedevel.guessthenumber

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Keyboard
import androidx.compose.material.icons.filled.Replay
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.ShapeDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.LineBreak
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.text.isDigitsOnly
import ir.kodedevel.guessthenumber.ui.theme.GuessTheNumberTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GuessTheNumberTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    GuessTheNumberScreen(Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun GuessTheNumberScreen(modifier: Modifier = Modifier) {

    var number by remember { mutableIntStateOf((1..100).random()) }

    var input by remember { mutableStateOf("") }

    var numberOfWrongGuesses by remember { mutableIntStateOf(0) }

    var guessMessage by remember { mutableIntStateOf(R.string.guess_result) }

    Box(modifier = modifier.fillMaxSize()) {

        GuessDetails(
            modifier = Modifier.align(Alignment.TopStart),
            numberOfWrongGuesses = numberOfWrongGuesses
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.Center)
                .padding(bottom = 70.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Result(guessMessage = guessMessage, number = number)

            GuessField(userInput = input, keyboardActions = KeyboardActions(onGo = {
                guessMessage = checkTheGuess(input, number)
                if (isGuessWrong(guessMessage))
                    numberOfWrongGuesses++
            })) {
                input = it
            }

            Spacer(Modifier.height(20.dp))

            Control(onResetClick = {
                number = (0..100).random()
                numberOfWrongGuesses = 0
                guessMessage = R.string.guess_result
                input = ""

            }, onCheckGuessClick = {
                guessMessage = checkTheGuess(input, number)
                if (isGuessWrong(guessMessage))
                    numberOfWrongGuesses++
            })
        }

    }
}

@Composable
fun Control(onResetClick: () -> Unit, onCheckGuessClick: () -> Unit) {
    Row {
        Button(
            onClick = onCheckGuessClick
        ) {
            Text("Check the guess")
        }
        IconButton(onClick = onResetClick) {
            Icon(imageVector = Icons.Filled.Replay, contentDescription = "Reset number")
        }
    }
}

@Composable
fun GuessField(
    modifier: Modifier = Modifier,
    userInput: String,
    keyboardActions: KeyboardActions,
    onValueChange: (String) -> Unit
) {


    Column {
        OutlinedTextField(
            modifier = modifier,
            value = userInput,
            onValueChange = onValueChange,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number,
                imeAction = ImeAction.Go
            ),
            trailingIcon = {
                Icon(Icons.Default.Keyboard, contentDescription = null)
            },
            maxLines = 1,
            placeholder = {
                Text(stringResource(R.string.text_field_guess_place_holder))
            },
            label = {
                Text(stringResource(R.string.text_field_guess_label))
            },
            shape = ShapeDefaults.Large,
            keyboardActions = keyboardActions,
            textStyle = TextStyle(lineBreak = LineBreak.Simple, fontSize = 18.sp)

        )


    }
}

@Composable
fun GuessDetails(modifier: Modifier = Modifier, numberOfWrongGuesses: Int) {

    val wrongMessage = buildAnnotatedString {
        append("Number of wrong guesses: ")
        withStyle(SpanStyle(color = Color(0xFFFA0000))) {
            append(numberOfWrongGuesses.toString())
        }
    }

    Column(modifier = modifier) {
        Text(
            text = wrongMessage,
            style = TextStyle(fontWeight = FontWeight.Bold, fontSize = 18.sp)
        )
    }
}


@Composable
fun Result(modifier: Modifier = Modifier, guessMessage: Int, number: Int) {
    Column(
        modifier = modifier
            .padding(8.dp)
            .fillMaxWidth()
            .padding(8.dp)
    ) {
        Spacer(modifier = Modifier.height(40.dp))

        val isWrongMessage = isGuessWrong(guessMessage)
        Text(
            text = number.toString(),
            style = TextStyle(fontSize = 40.sp),
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .blur(radius = if (isWrongMessage) 18.dp else 0.dp)
        )

        Spacer(Modifier.height(16.dp))

        Text(
            stringResource(guessMessage),
            style = TextStyle(fontWeight = FontWeight.Bold, fontSize = 18.sp),
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )
    }
}

private fun checkTheGuess(input: String, number: Int): Int {
    var guessResult = R.string.guess_message_invalid_input
    if (input.isNotBlank() && input.isDigitsOnly()) {
        guessResult = if (input.toInt() > number) {
            R.string.guess_message_too_high
        } else if (input.toInt() < number) {
            R.string.guess_message_too_low
        } else {
            R.string.guess_message_correct
        }
    }

    return guessResult
}

private fun isGuessWrong(guessResult: Int): Boolean {
    return guessResult != R.string.guess_message_correct
}
