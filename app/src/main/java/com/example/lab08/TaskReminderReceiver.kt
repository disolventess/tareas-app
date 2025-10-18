package com.example.lab08

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent

class TaskReminderReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val taskId = intent.getIntExtra("TASK_ID", 0)
        val taskDescription = intent.getStringExtra("TASK_DESCRIPTION") ?: "Tarea pendiente"

        NotificationHelper.showNotification(context, taskId, taskDescription)
    }
}