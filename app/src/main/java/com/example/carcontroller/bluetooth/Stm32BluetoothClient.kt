package com.example.carcontroller.bluetooth

import android.bluetooth.BluetoothAdapter
import android.bluetooth.BluetoothDevice
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.util.UUID

class Stm32BluetoothClient(
    private val adapter: BluetoothAdapter?
) {
    private val sppUuid: UUID = UUID.fromString("00001101-0000-1000-8000-00805F9B34FB")

    suspend fun send(macAddress: String, payload: String): Result<Unit> = withContext(Dispatchers.IO) {
        runCatching {
            val device: BluetoothDevice = adapter?.getRemoteDevice(macAddress)
                ?: error("Bluetooth unavailable")
            val socket = device.createRfcommSocketToServiceRecord(sppUuid)
            socket.connect()
            socket.outputStream.use { out ->
                out.write((payload + "\n").toByteArray())
                out.flush()
            }
            socket.close()
        }
    }
}
