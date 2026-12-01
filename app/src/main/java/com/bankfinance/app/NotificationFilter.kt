package com.bankfinance.app

object NotificationFilter {

    private const val KPLUS_PACKAGE = "com.kasikornbank.kplus"

    fun isKPlus(packageName: String): Boolean {
        return packageName == KPLUS_PACKAGE
    }
}
