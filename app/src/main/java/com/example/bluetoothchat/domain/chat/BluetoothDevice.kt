package com.example.bluetoothchat.domain.chat


typealias BluetoothDeviceDomain = BluetoothDevice
/**
 * Data class representing a Bluetooth device with its name and address.
 */
data class BluetoothDevice(
    val name: String?,
    val address: String
)
