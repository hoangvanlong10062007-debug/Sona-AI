package com.sona.ai

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.app.Notification
import android.app.NotificationManager
import android.os.Build
import androidx.core.app.NotificationCompat

class MorningReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent?) {
        val phrases = arrayOf(
            "Chào buổi sáng nha! Mong hôm nay m gặp nhiều điều dễ thương và đủ năng lượng 🌅",
            "6 giờ rồi Boss ơi! Cứ bình tĩnh tiến từng bước nhé ✨",
            "Buổi sáng vui vẻ! Nhớ ăn sáng, uống nước và chăm sóc bản thân nha 💖",
            "Ngày mới rồi! Không cần hoàn hảo, chỉ cần cố gắng hơn một chút 🌷",
            "Chúc m sáng bình an. Mong điều tốt lành tìm đến m hôm nay 🌞",
            "Good morning! Bắt đầu ngày mới với tâm trạng nhẹ nhàng và một mục tiêu nhỏ nhé.",
            "Dậy đón ngày mới thôi! Hôm nay cũng là cơ hội để tạo kỷ niệm đẹp ✨"
        )
        val day = java.util.Calendar.getInstance().get(java.util.Calendar.DAY_OF_YEAR)
        val phrase = phrases[day % phrases.size]
        val notification = NotificationCompat.Builder(context, "sona_morning")
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentTitle("Sona AI 💖 - Chào buổi sáng")
            .setContentText(phrase)
            .setStyle(NotificationCompat.BigTextStyle().bigText(phrase))
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setAutoCancel(true).build()
        val nm = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        nm.notify(600, notification)
        MorningScheduler.schedule(context)
    }
}

class BootReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent?) {
        if (intent?.action == Intent.ACTION_BOOT_COMPLETED) MorningScheduler.schedule(context)
    }
}
