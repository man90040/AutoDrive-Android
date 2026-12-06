package com.portfolio.auto
 import android.os.Bundle
 import androidx.activity.ComponentActivity
 import androidx.activity.compose.setContent
 import androidx.compose.foundation.layout.*
 import androidx.compose.foundation.lazy.*
 import androidx.compose.material3.*
 import androidx.compose.runtime.*
 import androidx.compose.ui.Modifier
 import androidx.compose.ui.graphics.Color
 import androidx.compose.ui.unit.dp
 import androidx.lifecycle.viewmodel.compose.viewModel
 import androidx.lifecycle.compose.collectAsStateWithLifecycle
 import androidx.lifecycle.ViewModel
 import androidx.lifecycle.viewModelScope
 import kotlinx.coroutines.flow.*
 import kotlinx.coroutines.launch
 import kotlinx.coroutines.delay
 class MainActivity : ComponentActivity() {
 override fun onCreate(savedInstanceState: Bundle?) { super.onCreate(savedInstanceState); setContent { MaterialTheme(colorScheme=lightColorScheme(primary=Color(0xFF245B78))) { Surface(Modifier.fillMaxSize()) { Screen() } } } }
 }
 @Composable fun Header(title:String, subtitle:String) { Column { Text(title,style=MaterialTheme.typography.headlineLarge); Text(subtitle,style=MaterialTheme.typography.bodyMedium); Spacer(Modifier.height(16.dp)) } }
data class Vehicle(val battery:Int=76,val charging:Boolean=false,val cabin:Int=21)
 class VehicleModel:ViewModel(){ private val _state=MutableStateFlow(Vehicle());val state=_state.asStateFlow();init{viewModelScope.launch{while(true){delay(3000);_state.update{if(it.charging)it.copy(battery=(it.battery+1).coerceAtMost(100)) else it}}}};fun toggle(){_state.update{it.copy(charging=!it.charging)}};fun temperature(delta:Int){_state.update{it.copy(cabin=(it.cabin+delta).coerceIn(16,28))}} }
 @Composable fun Screen(vm:VehicleModel=viewModel()){val v by vm.state.collectAsStateWithLifecycle();Column(Modifier.fillMaxSize().padding(24.dp),verticalArrangement=Arrangement.spacedBy(16.dp)){Header("AutoDrive","Parked mode • simulated vehicle");ElevatedCard{Column(Modifier.fillMaxWidth().padding(24.dp)){Text("Battery",style=MaterialTheme.typography.titleLarge);Text("${v.battery}%",style=MaterialTheme.typography.displayLarge);LinearProgressIndicator(progress={v.battery/100f},modifier=Modifier.fillMaxWidth());Text("Estimated range: ${VehicleMath.range(v.battery)} km");Button(onClick=vm::toggle){Text(if(v.charging)"Stop simulated charging" else "Start simulated charging")}}};ElevatedCard{Column(Modifier.fillMaxWidth().padding(24.dp)){Text("Cabin temperature",style=MaterialTheme.typography.titleLarge);Row(horizontalArrangement=Arrangement.spacedBy(16.dp)){OutlinedButton(onClick={vm.temperature(-1)}){Text("−")};Text("${v.cabin} °C",style=MaterialTheme.typography.headlineMedium);OutlinedButton(onClick={vm.temperature(1)}){Text("+")}}}};Text("Demo only. No connection to vehicle hardware.")}}

