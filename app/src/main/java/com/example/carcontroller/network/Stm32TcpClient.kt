package com.example.carcontroller.network

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.BufferedWriter
import java.io.OutputStreamWriter
import java.net.Socket

class Stm32TcpClient(
    private val host: String,
    private val port: Int
) {
    suspend fun send(payload: String): Result<Unit> = withContext(Dispatchers.IO) {
        runCatching {
            Socket(host, port).use { socket ->
                BufferedWriter(OutputStreamWriter(socket.getOutputStream())).use { writer ->
                    writer.write(payload)
                    writer.newLine()
                    writer.flush()
                }
            }
        }
    }
}
