package com.chatdemo.chat.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.chatdemo.chat.model.MenuItem
import com.chatdemo.chat.repository.MainMenuRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MenuListViewModel @Inject constructor(
    private val repository: MainMenuRepository,
) : ViewModel() {

    var _menus: MutableStateFlow<List<MenuItem>> = MutableStateFlow(emptyList())
    val menus: StateFlow<List<MenuItem>> get() = _menus

    init {
        viewModelScope.launch {
            repository.menus.collect {
               // _menus.value = it
                _menus.emit(it)
            }
        }
    }

}
