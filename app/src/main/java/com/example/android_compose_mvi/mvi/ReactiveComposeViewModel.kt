package com.example.android_compose_mvi.mvi

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelStoreOwner
import androidx.lifecycle.liveData
import androidx.lifecycle.viewModelScope
import androidx.navigation.NavHostController
import com.example.android_compose_mvi.presentation.BaseActivity
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlin.reflect.KClass

abstract class ReactiveComposeViewModel<S: UiState, I: UiIntent, N: NavDirection>(initialState: S): ViewModel() {
    private val _state = MutableStateFlow(initialState)
    val uiState: StateFlow<S> get() = _state.asStateFlow()
    protected var state: S
        get() = _state.value
        set(value) {
            _state.value = value
        }

    protected abstract fun process(intent: I, state: S)

    val intentHandler: (I) -> Unit = { intent ->
        process(intent, state)
    }

    private val navigation: Channel<N> = Channel()

    internal suspend fun navigate(navDirection: N) {
        navigation.send(navDirection)
    }

    val navigationDirection: LiveData<N> = liveData(viewModelScope.coroutineContext) {
        navigation.receiveAsFlow().collect {
            emit(it)
        }
    }
}

fun <VM: ReactiveComposeViewModel<S, I, N>, S: UiState, I: UiIntent, N: NavDirection, V> V.observeNavigation(
    viewModelClass: KClass<VM>, navHostController: NavHostController
) where V: BaseActivity {
    val viewModelProvider = ViewModelProvider(this, viewModelFactory)
    viewModelProvider[viewModelClass.java].let { viewModel ->
        viewModel.navigationDirection.observe(this) { navDirection ->
            navHostController.navigate(navDirection)
        }
    }
}

fun <VM: ReactiveComposeViewModel<S, I, N>, S: UiState, I: UiIntent, N: NavDirection, Proxy> provideViewModelProxy(
    viewModelStoreOwner: ViewModelStoreOwner,
    viewModelClass: KClass<VM>,
    viewModelFactory: ViewModelProvider.Factory
): IViewModelProxy<S, I> where Proxy: IViewModelProxy<S, I> {
    val viewModelProvider = ViewModelProvider(viewModelStoreOwner, viewModelFactory)
    val viewModel = viewModelProvider[viewModelClass.java]
    return object: IViewModelProxy<S, I> {
        override val state: StateFlow<S>
            get() = viewModel.uiState
        override val intent: (I) -> Unit
            get() = viewModel.intentHandler
    }
}