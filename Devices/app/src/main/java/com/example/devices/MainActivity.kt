package com.example.devices

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.lifecycleScope
import com.example.devices.ui.theme.DevicesTheme
import kotlinx.coroutines.cancel
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DevicesTheme {
            var devices by remember { mutableStateOf(listOf<Device>()) }
                var isloading by remember { mutableStateOf(true) }

                getDevices { result ->
                    if (result != null)
                    devices = result
                }
                isloading = false

                /*getDeviceChallenge{ result ->
                    devices = result
                }*/

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                   /* Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )*/
                    Column(horizontalAlignment = Alignment.CenterHorizontally){
                        MainView(Modifier.padding(innerPadding),
                            devices = devices )

                        if (isloading){
                            CircularProgressIndicator()
                        }
                   }
                }
            }
        }
    }

    private fun getDevices(onResult: (List<Device>?) -> Unit){
        val retrofit = Retrofit.Builder()
            .baseUrl(Constants.Base_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
        val service = retrofit.create(DeviceService::class.java)
        var devices: List<Device>? = null
        lifecycleScope.launch {
           // this.cancel()
            devices = service.getAllDevices()
        }.invokeOnCompletion {
            onResult(devices)
        }
    }
    private fun getDeviceChallenge(onResult: (List<Device>) -> Unit){
        val retrofit = Retrofit.Builder()
            .baseUrl(Constants.Base_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
        val service = retrofit.create(DeviceService::class.java)
        var device: Device
        lifecycleScope.launch {
          device = service.getDevice()
            onResult(listOf(device))
        }
    }
}

