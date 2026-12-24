package com.troneek.counterapp.ui.screen

sealed interface HomeUiEvent {
    data object addone : HomeUiEvent
    data object subone : HomeUiEvent
}