package com.example.coroutines

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.MutableLiveData

class FlamesViewModel: ViewModel() {
    private val repo = Repository()
  private val _result = MutableLiveData<ResultModel?>()
    val result: LiveData<ResultModel?> = _result
    fun calculate(name1: String, name2:String) {
        if (name1.isBlank() || name2.isBlank()) {
            return

        }
        val res = repo.calculateFlames(name1, name2)
        _result.value = res
    }
        fun reset(){
            _result.value = null

        }
    }

