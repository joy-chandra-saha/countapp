package com.troneek.counterapp.ui.screen

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class HomeViewmodel : ViewModel()  {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState = _uiState.asStateFlow()

    fun onEvent(event: HomeUiEvent){
             when(event){
                 HomeUiEvent.addone -> addOne()
                 HomeUiEvent.subone -> subOne()
             }
    }




    private fun addOne(){
             _uiState.update {
                 it.copy(count = it.count + 1)
             }
    }






    private fun subOne(){
        _uiState.update {
            if (it.count > 0){
                it.copy(count = it.count - 1)
            }else{
                it
            }
        }
    }







}