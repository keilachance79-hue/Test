package com.example.carcontroller.ui

import android.bluetooth.BluetoothAdapter
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.carcontroller.bluetooth.Stm32BluetoothClient
import com.example.carcontroller.model.CarCommand
import com.example.carcontroller.network.Stm32TcpClient
import kotlinx.coroutines.launch

@Composable
fun MainControlScreen(sessionToken: String) {
    var useTcp by remember { mutableStateOf(true) }
    var host by remember { mutableStateOf("192.168.4.1") }
    var port by remember { mutableStateOf("5000") }
    var mac by remember { mutableStateOf("00:11:22:33:44:55") }
    var lastMessage by remember { mutableStateOf("已连接会话: $sessionToken") }
    val scope = rememberCoroutineScope()

    fun sendCommand(command: CarCommand) {
        scope.launch {
            val result = if (useTcp) {
                Stm32TcpClient(host, port.toIntOrNull() ?: 5000).send(command.payload)
            } else {
                Stm32BluetoothClient(BluetoothAdapter.getDefaultAdapter()).send(mac, command.payload)
            }
            lastMessage = if (result.isSuccess) {
                "命令发送成功: ${command.name}"
            } else {
                "命令发送失败: ${result.exceptionOrNull()?.message}"
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("主控台", style = MaterialTheme.typography.headlineMedium)

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(if (useTcp) "TCP 模式" else "蓝牙模式")
            Switch(checked = useTcp, onCheckedChange = { useTcp = it })
        }

        if (useTcp) {
            OutlinedTextField(value = host, onValueChange = { host = it }, label = { Text("STM32 IP") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = port, onValueChange = { port = it }, label = { Text("端口") }, modifier = Modifier.fillMaxWidth())
        } else {
            OutlinedTextField(value = mac, onValueChange = { mac = it }, label = { Text("STM32 蓝牙 MAC") }, modifier = Modifier.fillMaxWidth())
        }

        Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
            Button(onClick = { sendCommand(CarCommand.FORWARD) }, modifier = Modifier.weight(1f)) { Text("前进") }
            Button(onClick = { sendCommand(CarCommand.BACKWARD) }, modifier = Modifier.weight(1f)) { Text("后退") }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
            Button(onClick = { sendCommand(CarCommand.LEFT) }, modifier = Modifier.weight(1f)) { Text("左转") }
            Button(onClick = { sendCommand(CarCommand.RIGHT) }, modifier = Modifier.weight(1f)) { Text("右转") }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
            Button(onClick = { sendCommand(CarCommand.STOP) }, modifier = Modifier.weight(1f)) { Text("急停") }
            Button(onClick = { sendCommand(CarCommand.HORN) }, modifier = Modifier.weight(1f)) { Text("鸣笛") }
        }

        Text("状态：$lastMessage", style = MaterialTheme.typography.bodyMedium)
    }
}
