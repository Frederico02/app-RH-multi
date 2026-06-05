package br.com.apprh.core.security

import android.content.Context
import android.content.SharedPreferences
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKey
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SecureStorage @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private val masterKey = MasterKey.Builder(context)
        .setKeyScheme(MasterKey.KeyScheme.AES256_GCM)
        .build()

    private val prefs: SharedPreferences = EncryptedSharedPreferences.create(
        context,
        "secure_prefs",
        masterKey,
        EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
        EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
    )

    fun saveAccessToken(token: String) = prefs.edit().putString(KEY_ACCESS_TOKEN, token).apply()
    fun getAccessToken(): String? = prefs.getString(KEY_ACCESS_TOKEN, null)

    fun saveRefreshToken(token: String) = prefs.edit().putString(KEY_REFRESH_TOKEN, token).apply()
    fun getRefreshToken(): String? = prefs.getString(KEY_REFRESH_TOKEN, null)

    fun saveUserId(userId: String) = prefs.edit().putString(KEY_USER_ID, userId).apply()
    fun getUserId(): String? = prefs.getString(KEY_USER_ID, null)

    fun saveRememberAccess(remember: Boolean) = prefs.edit().putBoolean(KEY_REMEMBER, remember).apply()
    fun getRememberAccess(): Boolean = prefs.getBoolean(KEY_REMEMBER, false)

    fun saveCpf(cpf: String) = prefs.edit().putString(KEY_CPF, cpf).apply()
    fun getCpf(): String? = prefs.getString(KEY_CPF, null)

    fun saveFcmToken(token: String) = prefs.edit().putString(KEY_FCM_TOKEN, token).apply()
    fun getFcmToken(): String? = prefs.getString(KEY_FCM_TOKEN, null)

    fun clearSession() {
        val remember = getRememberAccess()
        val cpf = getCpf()
        prefs.edit().clear().apply()
        if (remember && cpf != null) {
            saveRememberAccess(true)
            saveCpf(cpf)
        }
    }

    companion object {
        private const val KEY_ACCESS_TOKEN = "access_token"
        private const val KEY_REFRESH_TOKEN = "refresh_token"
        private const val KEY_USER_ID = "user_id"
        private const val KEY_REMEMBER = "remember_access"
        private const val KEY_CPF = "saved_cpf"
        private const val KEY_FCM_TOKEN = "fcm_token"
    }
}
