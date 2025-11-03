package ro.pub.cs.systems.eim.lab03.practicalprobatest

import android.content.Context
import android.content.Intent
import android.os.Process
import android.util.Log
import java.util.Date
import kotlin.random.Random
import kotlin.math.sqrt

class ProcessingThread(
    private val context: Context,
    firstNumber: Int,
    secondNumber: Int
) : Thread() {

    @Volatile private var isRunning = true

    private val arithmeticMean = (firstNumber + secondNumber) / 2.0
    private val geometricMean  = sqrt(firstNumber.toDouble() * secondNumber)

    override fun run() {
        Log.d("ProcessingThread", "Thread started! PID: ${Process.myPid()} TID: ${Process.myTid()}")
        while (isRunning) {
            sendMessage()
            sleepSafe()
        }
        Log.d("ProcessingThread", "Thread stopped!")
    }

    private fun sendMessage() {
        val action = Constants.randomAction()
        val payload = "${Date(System.currentTimeMillis())} $arithmeticMean $geometricMean"

        val intent = Intent(action).apply {
            putExtra(Constants.BROADCAST_RECEIVER_EXTRA, payload)
        }
        context.sendBroadcast(intent)
    }

    private fun sleepSafe() {
        try {
            sleep(10_000) // 10 secunde (cerință)
        } catch (_: InterruptedException) { /* no-op */ }
    }

    fun stopThread() {
        isRunning = false
        interrupt()
    }
}
