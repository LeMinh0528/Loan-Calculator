package com.example.loanvip.shared

import platform.UIKit.UIDevice
import kotlin.math.roundToInt

actual class BatteryManager {
    actual fun getBatteryLevel(): Int {
        UIDevice.Companion.currentDevice.batteryMonitoringEnabled = true
        val batteryLevel = UIDevice.Companion.currentDevice.batteryLevel

        return (batteryLevel * 100).roundToInt()
    }
}