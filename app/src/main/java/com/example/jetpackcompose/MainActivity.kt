package com.example.jetpackcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Spa
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// --- Definição de Cores ---
val ForestGreen = Color(0xFF1B3022)
val CharcoalGray = Color(0xFF2E2E2E)
val MintGreen = Color(0xFFB2D8D0)
val SoftMint = Color(0xFFD1E8E2)
val DarkBg = Color(0xFF0F1A13)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MeditationTheme {
                AuthScreen()
            }
        }
    }
}

@Composable
fun MeditationTheme(content: @Composable () -> Unit) {
    val colorScheme = darkColorScheme(
        primary = MintGreen,
        secondary = SoftMint,
        background = DarkBg,
        surface = ForestGreen,
        onPrimary = ForestGreen,
        onSurface = Color.White
    )
    MaterialTheme(colorScheme = colorScheme, content = content)
}

@Composable
fun AuthScreen() {
    var isLogin by remember { mutableStateOf(true) }
    
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(DarkBg, ForestGreen, DarkBg)
                )
            )
    ) {
        Scaffold(
            containerColor = Color.Transparent
        ) { innerPadding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(horizontal = 24.dp)
                    .verticalScroll(rememberScrollState()),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Spacer(modifier = Modifier.height(48.dp))
                
                Icon(
                    imageVector = Icons.Default.Spa,
                    contentDescription = "Lotus Logo",
                    tint = MintGreen,
                    modifier = Modifier.size(80.dp)
                )
                
                Spacer(modifier = Modifier.height(16.dp))
                
                Text(
                    text = if (isLogin) "Bem-vindo de volta" else "Criar Conta",
                    style = MaterialTheme.typography.headlineMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        letterSpacing = 1.sp
                    )
                )
                
                Text(
                    text = if (isLogin) "Faça login para continuar sua jornada" else "Comece sua jornada de meditação hoje",
                    style = MaterialTheme.typography.bodyMedium.copy(
                        color = Color.White.copy(alpha = 0.7f),
                        fontWeight = FontWeight.Light
                    ),
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(40.dp))

                if (!isLogin) {
                    MeditationTextField(label = "Nome", icon = Icons.Default.Person)
                    Spacer(modifier = Modifier.height(16.dp))
                }
                
                MeditationTextField(label = "E-mail", icon = Icons.Default.Email)
                Spacer(modifier = Modifier.height(16.dp))
                
                MeditationTextField(
                    label = "Senha",
                    icon = Icons.Default.Lock, 
                    isPassword = true
                )

                Spacer(modifier = Modifier.height(32.dp))

                Button(
                    onClick = { /* Lógica de Auth */ },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = MintGreen)
                ) {
                    Text(
                        text = if (isLogin) "Entrar" else "Cadastrar-se",
                        color = ForestGreen,
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                TextButton(onClick = { isLogin = !isLogin }) {
                    Text(
                        text = if (isLogin) "Não tem uma conta? Inscrever-se" else "Já tem uma conta? Entrar",
                        color = SoftMint.copy(alpha = 0.9f)
                    )
                }
                
                Spacer(modifier = Modifier.height(48.dp))
            }
        }
    }
}

@Composable
fun MeditationTextField(
    label: String,
    icon: ImageVector,
    isPassword: Boolean = false
) {
    var value by remember { mutableStateOf("") }
    
    OutlinedTextField(
        value = value,
        onValueChange = { value = it },
        label = { Text(label, fontWeight = FontWeight.Light) },
        leadingIcon = { Icon(icon, contentDescription = null, tint = MintGreen) },
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = MintGreen,
            unfocusedBorderColor = Color.White.copy(alpha = 0.3f),
            focusedLabelColor = MintGreen,
            unfocusedLabelColor = Color.White.copy(alpha = 0.5f),
            cursorColor = MintGreen,
            focusedTextColor = Color.White,
            unfocusedTextColor = Color.White
        ),
        visualTransformation = if (isPassword) PasswordVisualTransformation() else VisualTransformation.None,
        keyboardOptions = if (isPassword) KeyboardOptions(keyboardType = KeyboardType.Password) else KeyboardOptions.Default,
        singleLine = true
    )
}

@Preview(showBackground = true)
@Composable
fun PreviewAuth() {
    MeditationTheme {
        AuthScreen()
    }
}
