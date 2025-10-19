package com.example.android_compose_mvi.di

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import javax.inject.Inject
import javax.inject.Provider

class ViewModelFactory @Inject constructor(
    private val creators: Map<Class<out ViewModel>, @JvmSuppressWildcards Provider<ViewModel>>
) : ViewModelProvider.Factory {
    private val TAG = "ViewModelFactory -->> "

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        val creator = creators[modelClass] ?: creators.entries.firstOrNull {
            modelClass.isAssignableFrom(it.key)
        }?.value
        try {
            if (creator == null) {
                Log.e(TAG, "create: This ViewModel is injected with Dagger : $modelClass")
                return modelClass.newInstance()
            }
            @Suppress("UNCHECKED_CAST")
            return creator.get() as T
        } catch (e: ClassCastException) {
            Log.e(TAG, "create: ", e)
            throw ClassCastException(e.toString())
        }catch (e: InstantiationException) {
            Log.e(TAG, "create: ", e)
            throw RuntimeException("Cannot create an instance of $modelClass")
        }catch (e: IllegalAccessException) {
            Log.e(TAG, "create: ", e)
            throw RuntimeException("Cannot create an instance of $modelClass")
        }
    }
}