package com.contentcontrolcenter.core.domain.security

import kotlinx.coroutines.flow.Flow

/**
 * Security interfaces prepared for future App Lock / PIN / Biometric support.
 * Only interfaces are defined in Stage 1 without implementation.
 */
interface SecurityManager {
    fun isSecurityEnabled(): Flow<Boolean>
    suspend fun setSecurityEnabled(enabled: Boolean)
    suspend fun verifyPin(pin: String): Boolean
    suspend fun setPin(pin: String)
    fun isBiometricsAvailable(): Boolean
}

interface BiometricAuthManager {
    fun canAuthenticate(): Boolean
    suspend fun promptBiometricAuth(title: String, subtitle: String): Boolean
}

interface AppLockManager {
    fun isLocked(): Boolean
    fun lockApp()
    fun unlockApp()
    fun onUserInteraction()
}

interface EncryptionManager {
    fun encrypt(data: ByteArray): ByteArray
    fun decrypt(encryptedData: ByteArray): ByteArray
    fun encryptFile(inputPath: String, outputPath: String)
    fun decryptFile(inputPath: String, outputPath: String)
}
