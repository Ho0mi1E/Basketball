package com.example.mylifecodingtest.presintation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mylifecodingtest.domain.model.TransferDataDomain
import com.example.mylifecodingtest.domain.useCase.GetDataUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ItemsViewModel @Inject constructor(private val getDataUseCase: GetDataUseCase) : ViewModel() {

    private val _dataList = MutableStateFlow<List<TransferDataDomain>>(emptyList())
    val dataList = _dataList.asStateFlow()

    init {
        getData()
    }

    private fun getData(){
        viewModelScope.launch(Dispatchers.IO) {
            _dataList.emit(getDataUseCase())
        }
    }

}