package com.example.primerparcial

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Success(navController: NavController, usuario: Usuario){
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text("Comprobante de retiro exitoso") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.tertiary,
                    titleContentColor = MaterialTheme.colorScheme.onTertiary,
                )
            )
        }
    ) { paddingValues ->
        Column (
          modifier = Modifier
              .padding(paddingValues)
              .padding(16.dp)
              .fillMaxSize(),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            WithdrawDetail(usuario = usuario, navController = navController)
        }
    }
}

@Composable
fun WithdrawDetail(usuario: Usuario, navController: NavController){
    val sdf = SimpleDateFormat("dd/M/yyyy hh:mm:ss", Locale.getDefault())
    val currentDate = sdf.format(Date())
    val operationNumber = System.currentTimeMillis()

    Column {
        Text(text = "Detalles de la operación:", fontSize = 20.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(16.dp))

        Text(text = "Fecha y Hora:", fontWeight = FontWeight.SemiBold)
        Text(text = currentDate)
        Spacer(modifier = Modifier.height(8.dp))

        Text(text = "Monto Retirado:", fontWeight = FontWeight.SemiBold)
        Text(text = "$ ${usuario.lastWithdrawal}")
        Spacer(modifier = Modifier.height(8.dp))

        Text(text = "Número de Operación:", fontWeight = FontWeight.SemiBold)
        Text(text = "$operationNumber")

        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = { navController.navigate("Home") },
            modifier = Modifier.fillMaxWidth(),
            colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.tertiary,
                contentColor = MaterialTheme.colorScheme.onTertiary
            )
        ) {
            Text("Realizar otro retiro")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SuccesPreview(){
    Success(
        navController = rememberNavController(),
        usuario = Usuario()
    )
}