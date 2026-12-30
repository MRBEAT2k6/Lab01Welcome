package vn.edu.eaut.it2205.lab0

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import vn.edu.eaut.it2205.lab0.ui.theme.Lab01WelcomeTheme



class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Lab01WelcomeTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    GreetingScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun GreetingScreen(modifier: Modifier = Modifier) {
    var fullName by remember { mutableStateOf("") }
    var studentId by remember { mutableStateOf("") }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    var greetingText by remember { mutableStateOf<String?>(null) }
    var isSubmitting by remember { mutableStateOf(false) }

    val scrollState = rememberScrollState()
    val maxNameLength = 60
    val maxIdLength = 15

    val defaultGreeting = stringResource(R.string.label_greeting_default)
    val hintName = stringResource(R.string.hint_student_name)
    val hintId = stringResource(R.string.hint_student_id)
    val btnGreetLabel = stringResource(R.string.btn_greet)
    val errEmptyName = stringResource(R.string.err_empty_name)
    val errEmptyId = stringResource(R.string.err_empty_id)
    val errInvalidId = stringResource(R.string.err_invalid_id)
    val greetingFormat = stringResource(R.string.greeting_format)

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        OutlinedTextField(
            value = fullName,
            onValueChange = { input ->
                fullName = input.take(maxNameLength)
                errorMessage = null
            },
            label = { Text(hintName, maxLines = 1, overflow = TextOverflow.Ellipsis) },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = studentId,
            onValueChange = { input ->
                studentId = input.uppercase().take(maxIdLength)
                errorMessage = null
            },
            label = { Text(hintId, maxLines = 1, overflow = TextOverflow.Ellipsis) },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = {
                if (isSubmitting) return@Button
                isSubmitting = true
                try {
                    val cleanName = fullName.trim()
                    val cleanId = studentId.trim()

                    when {
                        cleanName.isEmpty() -> {
                            errorMessage = errEmptyName
                            return@Button
                        }
                        cleanId.isEmpty() -> {
                            errorMessage = errEmptyId
                            return@Button
                        }
                        !cleanId.matches(Regex("^[A-Za-z0-9]{5,15}$")) -> {
                            errorMessage = errInvalidId
                            return@Button
                        }
                        else -> {
                            val student = StudentInfo(cleanName, cleanId)
                            errorMessage = null
                            greetingText = String.format(
                                greetingFormat,
                                student.fullName,
                                student.studentId
                            )
                        }
                    }
                } finally {
                    isSubmitting = false
                }
            },
            enabled = !isSubmitting,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(btnGreetLabel, maxLines = 1, softWrap = false)
        }

        if (errorMessage != null) {
            Text(
                text = errorMessage!!,
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodyMedium,
                softWrap = true,
                modifier = Modifier.fillMaxWidth()
            )
        }

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = greetingText ?: defaultGreeting,
            style = MaterialTheme.typography.titleMedium,
            softWrap = true,
            overflow = TextOverflow.Ellipsis,
            maxLines = 4,
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Lab01WelcomeTheme {
        GreetingScreen()
    }
}