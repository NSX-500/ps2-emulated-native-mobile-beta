package com.armsx2.ui.home

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.armsx2.*
import com.armsx2.navigation.*
import com.armsx2.runtime.MainActivityRuntime

@Composable
fun HomeScreen(onOpenMenu: () -> Unit, onOpenGameSettings: (GameInfo) -> Unit, modifier: Modifier = Modifier, viewModel: HomeViewModel = viewModel()) {
    val dirs = MainActivityRuntime.romsDirs.value
    val ready = MainActivityRuntime.nativeReady.value
    LaunchedEffect(dirs, ready) { viewModel.load(dirs, ready) }
    val game = viewModel.state.value.visibleGames.firstOrNull()
    val limeMuted = Color(0xFF5A8F49)
    Column(modifier = modifier.fillMaxSize().background(Color(0xFF1E1E1E)).statusBarsPadding()) {
        Row(Modifier.fillMaxWidth().background(Color(0xFF252526)).padding(horizontal = 16.dp, vertical = 8.dp), horizontalArrangement = Arrangement.End, verticalAlignment = Alignment.CenterVertically) {
            OutlinedButton(onClick = { UiNavigator.navigate(AppRoute.BiosManager()) }, modifier = Modifier.height(42.dp), shape = RoundedCornerShape(6.dp)) { Text("BIOS", color = Color.White) }
            Spacer(Modifier.width(8.dp))
            OutlinedButton(onClick = { MainActivityRuntime.instance?.promptLaunchGame() }, modifier = Modifier.height(42.dp), shape = RoundedCornerShape(6.dp)) { Text("Abrir ISO", color = Color.White) }
            Spacer(Modifier.width(8.dp))
            OutlinedButton(onClick = { if (game != null) onOpenGameSettings(game) else onOpenMenu() }, modifier = Modifier.height(42.dp), shape = RoundedCornerShape(6.dp)) { Text("Ajustes", color = Color.White) }
            Spacer(Modifier.width(8.dp))
            Button(onClick = { if (game != null) viewModel.launch(game) else MainActivityRuntime.instance?.promptLaunchGame() }, colors = ButtonDefaults.buttonColors(containerColor = limeMuted), modifier = Modifier.height(42.dp), shape = RoundedCornerShape(6.dp)) { Text("Iniciar", color = Color.White, fontWeight = FontWeight.Bold) }
        }
        Box(Modifier.weight(1f).fillMaxWidth()) {
            if (game != null) {
                Row(Modifier.fillMaxWidth().background(limeMuted).clickable { viewModel.launch(game) }.padding(horizontal = 18.dp, vertical = 12.dp), verticalAlignment = Alignment.CenterVertically) {
                    Image(painterResource(R.drawable.ic_gtasa_box), contentDescription = "Caja PS2", modifier = Modifier.size(54.dp))
                    Spacer(Modifier.width(16.dp))
                    Column(Modifier.weight(1f)) {
                        Text("Grand Theft Auto: San Andreas", color = Color.White, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(2.dp))
                        Text("Grand Theft Auto - San Andreas (USA) (v1.03).iso", color = Color(0xFFE5EFE2), style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
        }
        Row(Modifier.fillMaxWidth().background(Color(0xFF181818)).padding(horizontal = 16.dp, vertical = 6.dp)) {
            val footer = if (game != null) "SLUS-20946  •  Listo para iniciar" else "Sin ISO seleccionada — Pulsa 'Abrir ISO' para cargar v1.03 USA"
            Text(footer, color = Color(0xFF9AA4B2), style = MaterialTheme.typography.bodySmall)
        }
    }
}
