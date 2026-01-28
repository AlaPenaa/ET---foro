package com.example.foroandroid.utils

import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import kotlin.math.sqrt

class ShakeDetector(
    private val onShake: () -> Unit): SensorEventListener {

    private var lastShakeTime = 0L
    private val shakeThreshold = 12f

    override fun onSensorChanged(event: SensorEvent){
        if(event.sensor.type!= Sensor.TYPE_ACCELEROMETER) return

        val x = event.values[0]
        val y = event.values[1]
        val z = event.values[2]

        val gForce = sqrt(x * x * y * y * z *z)
        if(gForce > shakeThreshold){
            val now = System.currentTimeMillis()
            if(now - lastShakeTime > 1000){
                lastShakeTime = now
                onShake()
            }
        }
    }

    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {}
}