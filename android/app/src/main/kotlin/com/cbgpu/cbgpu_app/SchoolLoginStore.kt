package com.cbgpu.cbgpu_app

import android.content.Context
import android.security.keystore.KeyGenParameterSpec
import android.security.keystore.KeyProperties
import android.util.Base64
import java.security.KeyStore
import javax.crypto.Cipher
import javax.crypto.KeyGenerator
import javax.crypto.SecretKey
import javax.crypto.spec.GCMParameterSpec
import org.json.JSONObject

/**
 * The student's own EduSet login, kept only on this phone under an Android Keystore key and only
 * after they agree. It is filled into the official sign-in page and never sent to CBGPU.
 */
class SchoolLoginStore(context: Context) {
    private val prefs = context.getSharedPreferences("cbgpu_school_login", Context.MODE_PRIVATE)

    private fun key(): SecretKey {
        val store = KeyStore.getInstance("AndroidKeyStore").apply { load(null) }
        (store.getKey(ALIAS, null) as? SecretKey)?.let {
            return it
        }
        return KeyGenerator.getInstance(KeyProperties.KEY_ALGORITHM_AES, "AndroidKeyStore")
            .apply {
                init(
                    KeyGenParameterSpec.Builder(
                            ALIAS,
                            KeyProperties.PURPOSE_ENCRYPT or KeyProperties.PURPOSE_DECRYPT,
                        )
                        .setBlockModes(KeyProperties.BLOCK_MODE_GCM)
                        .setEncryptionPaddings(KeyProperties.ENCRYPTION_PADDING_NONE)
                        .build(),
                )
            }
            .generateKey()
    }

    fun read(owner: String): Pair<String, String>? =
        try {
            val bytes = Base64.decode(prefs.getString(owner, null)!!, Base64.NO_WRAP)
            val cipher = Cipher.getInstance("AES/GCM/NoPadding")
            cipher.init(
                Cipher.DECRYPT_MODE,
                key(),
                GCMParameterSpec(128, bytes.copyOfRange(0, 12)),
            )
            val value =
                JSONObject(
                    String(cipher.doFinal(bytes.copyOfRange(12, bytes.size)), Charsets.UTF_8),
                )
            value.getString("id") to value.getString("password")
        } catch (_: Exception) {
            null
        }

    fun save(owner: String, id: String, password: String) {
        val cipher = Cipher.getInstance("AES/GCM/NoPadding")
        cipher.init(Cipher.ENCRYPT_MODE, key())
        val value = JSONObject().put("id", id).put("password", password).toString()
        val bytes = cipher.iv + cipher.doFinal(value.toByteArray())
        prefs.edit().putString(owner, Base64.encodeToString(bytes, Base64.NO_WRAP)).apply()
    }

    fun clear(owner: String) = prefs.edit().remove(owner).apply()

    fun clearAll() = prefs.edit().clear().apply()

    private companion object {
        const val ALIAS = "cbgpu.school.login.v1"
    }
}
