package com.example.core.di

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import javax.inject.Inject
import javax.inject.Provider
import javax.inject.Singleton

@Singleton
class AppViewModelFactory @Inject constructor(
    private val creators: Map<Class<out ViewModel>, @JvmSuppressWildcards Provider<ViewModel>>
): ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        val provider = creators[modelClass]
            ?: creators.entries.firstOrNull{
                modelClass.isAssignableFrom(it.key)
            }?.value
            ?: throw IllegalArgumentException(
                "Unknown ViewModel class: ${modelClass.name}"
            )

        return provider.get() as T
    }

}