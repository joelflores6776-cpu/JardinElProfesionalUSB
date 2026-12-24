package com.jardinelprofesional.usbtool

import android.app.Activity
import android.hardware.usb.UsbManager
import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView

class MainActivity : Activity() {

    private lateinit var usbManager: UsbManager
    private lateinit var output: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        usbManager = getSystemService(USB_SERVICE) as UsbManager

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(28, 36, 28, 28)
        }

        val title = TextView(this).apply {
            text = "JARDÍN EL PROFESIONAL USB"
            textSize = 22f
            gravity = Gravity.CENTER
        }

        val subtitle = TextView(this).apply {
            text = "Diagnóstico de dispositivos USB"
            textSize = 15f
            gravity = Gravity.CENTER
            setPadding(0, 16, 0, 24)
        }

        val scan = Button(this).apply {
            text = "BUSCAR DISPOSITIVOS USB"
            setOnClickListener { scanDevices() }
        }

        output = TextView(this).apply {
            textSize = 15f
            setPadding(0, 20, 0, 0)
            text = "Conectá un dispositivo mediante USB OTG y tocá Buscar."
        }

        layout.addView(title)
        layout.addView(subtitle)
        layout.addView(scan)
        layout.addView(output)

        val scroll = ScrollView(this)
        scroll.addView(layout)
        setContentView(scroll)
    }

    private fun scanDevices() {
        val devices = usbManager.deviceList.values

        if (devices.isEmpty()) {
            output.text = "No se detectaron dispositivos USB. Revisá el cable OTG."
            return
        }

        val details = devices.joinToString(separator = "\n\n") { device ->
            buildString {
                append("Fabricante: ").append(device.manufacturerName ?: "No disponible").append("\n")
                append("Producto: ").append(device.productName ?: "No disponible").append("\n")
                append("VID: ").append(device.vendorId).append("\n")
                append("PID: ").append(device.productId).append("\n")
                append("Clase USB: ").append(device.deviceClass).append("\n")
                append("Interfaces: ").append(device.interfaceCount)
            }
        }

        output.text = "Dispositivos detectados: ${devices.size}\n\n$details"
    }
}
