package com.example.gamerapp.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.gamerapp.R
import com.example.gamerapp.ui.navigation.Screen
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ForgotPasswordScreen(navController: NavHostController) {
    var emailOrPhone by remember { mutableStateOf("") }
    val emailError = remember { mutableStateOf(false) }

    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()


    LaunchedEffect(emailOrPhone) {
        emailError.value = emailOrPhone.isNotEmpty() && !isValidEmailOrPhone(emailOrPhone)
    }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            Image(
                painter = painterResource(id = R.drawable.logo_gamer),
                contentDescription = "Gamer Logo",
                modifier = Modifier
                    .size(100.dp)
                    .padding(bottom = 24.dp)
            )


            Text(
                text = "GAMER",
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(bottom = 16.dp)
            )


            Text(
                text = "Forgot Password",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Medium,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.padding(bottom = 8.dp)
            )


            Text(
                text = "Please enter your registered email to reset your password",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 32.dp)
            )


            OutlinedTextField(
                value = emailOrPhone,
                onValueChange = { emailOrPhone = it },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Email/Phone") },
                placeholder = { Text("Enter your email or phone number") },
                leadingIcon = {
                    Icon(Icons.Default.Email, contentDescription = "Email/Phone")
                },
                isError = emailError.value,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                singleLine = true
            )
            if (emailError.value) {
                Text(
                    text = "Must not be empty!",
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 16.dp, top = 4.dp)
                )
            }

            Spacer(modifier = Modifier.height(32.dp))


            Button(
                onClick = {
                    when {
                        emailOrPhone.isEmpty() -> {
                            scope.launch { snackbarHostState.showSnackbar("Please enter your email or phone number") }
                        }
                        !isValidEmailOrPhone(emailOrPhone) -> {
                            scope.launch { snackbarHostState.showSnackbar("Please enter a valid email or phone number") }
                        }
                        else -> {
                            navController.navigate(Screen.OTPValidation.route + "/1234")
                        }
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
            ) {
                Icon(
                    Icons.Default.Email,
                    contentDescription = "Submit Email",
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text("SUBMIT", fontSize = 16.sp, fontWeight = FontWeight.Bold)
            }

            Spacer(modifier = Modifier.height(16.dp))


            OutlinedButton(
                onClick = {
                    when {
                        emailOrPhone.isEmpty() -> {
                            scope.launch { snackbarHostState.showSnackbar("Please enter your email or phone number") }
                        }
                        !isValidEmailOrPhone(emailOrPhone) -> {
                            scope.launch { snackbarHostState.showSnackbar("Please enter a valid email or phone number") }
                        }
                        else -> {
                            navController.navigate(Screen.OTPValidation.route + "/6789")
                        }
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
            ) {
                Icon(
                    Icons.Default.Phone,
                    contentDescription = "Send SMS",
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text("SEND SMS", fontSize = 16.sp, fontWeight = FontWeight.Bold)
            }


            if (emailError.value) {
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "You have some errors in your inputs!",
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodySmall,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}

private fun isValidEmailOrPhone(input: String): Boolean {
    return if (input.contains("@")) {
        input.contains(".") && input.length > 5
    } else {
        input.all { it.isDigit() } && input.length in 8..15
    }
}