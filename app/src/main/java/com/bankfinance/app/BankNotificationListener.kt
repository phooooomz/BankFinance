package com.bankfinance.app

import android.service.notification.NotificationListenerService
import android.service.notification.StatusBarNotification
import android.util.Log

class BankNotificationListener : NotificationListenerService() {

    override fun onNotificationPosted(sbn: StatusBarNotification?) {
        if (sbn == null) return

        if (!NotificationFilter.isKPlus(sbn.packageName)) return

        Log.d("BankFinance", "พบการแจ้งเตือนจาก K PLUS")
    }
}
