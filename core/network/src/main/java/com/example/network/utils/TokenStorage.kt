package com.example.network.utils

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.google.crypto.tink.Aead
import com.google.crypto.tink.KeyTemplates
import com.google.crypto.tink.KeysetHandle
import com.google.crypto.tink.integration.android.AndroidKeysetManager
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.map
import androidx.datastore.preferences.core.Preferences
import com.google.crypto.tink.aead.AeadConfig
import com.google.crypto.tink.aead.AeadKeyTemplates
import java.security.GeneralSecurityException
import javax.inject.Inject

const val SECURE_PREFS = "secure_prefs"
const val JWT_TOKEN = "jwt_token"

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(SECURE_PREFS)

class TokenStorage @Inject constructor (private val context: Context) {

    private val keysetHandle: KeysetHandle by lazy {
        try {
            AeadConfig.register()

            AndroidKeysetManager.Builder()
                .withSharedPref(context, "master_keyset", "secure_prefs")
                .withKeyTemplate(AeadKeyTemplates.AES256_GCM)
                .withMasterKeyUri("android-keystore://master_key")
                .build()
                .keysetHandle
        } catch (e: GeneralSecurityException) {
            throw RuntimeException("Failed to initialize Tink", e)
        }
    }
    private val aead: Aead by lazy {
        keysetHandle.getPrimitive(Aead::class.java)
    }

    private val tokenKey = stringPreferencesKey(JWT_TOKEN)

    suspend fun saveToken(token: String) {
        val encrypted = aead.encrypt(token.toByteArray(), null)
        context.dataStore.edit { preferences ->
            preferences[tokenKey] =
                android.util.Base64.encodeToString(encrypted, android.util.Base64.DEFAULT)
        }
    }

    val tokenFlow: Flow<String?> = context.dataStore.data.map { preferences ->
        val encryptedBase64 = preferences[tokenKey] ?: return@map null
        val encrypted = android.util.Base64.decode(encryptedBase64, android.util.Base64.DEFAULT)
        String(aead.decrypt(encrypted, null))
    }

    suspend fun getToken(): String? {
        return tokenFlow.firstOrNull()
    }

    suspend fun clear() {
        context.dataStore.edit { it.remove(tokenKey) }
    }

    companion object{
        private val KEYSET_NAME = "master_keyset"
        private val KEY_TEMPLATE = "AES256_GCM"
        private val MASTER_KEY_URI = "android-keystore://master_key"
    }

}