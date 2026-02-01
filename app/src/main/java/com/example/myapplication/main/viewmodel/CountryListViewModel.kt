package com.example.myapplication.main.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.network.Resource
import com.example.myapplication.main.reponse.CountryResponse
import com.example.myapplication.main.repository.CountryListRepo
import kotlinx.coroutines.launch

// ViewModel with repository injected via constructor
class CountryListViewModel(private val repository: CountryListRepo) : ViewModel() {

    private val _repoListResponse = MutableLiveData<Resource<CountryResponse>>()
    val repoListResponse: LiveData<Resource<CountryResponse>> get() = _repoListResponse

    // Function to call API
    fun generateRepo() {
        viewModelScope.launch {
            _repoListResponse.value = Resource.Loading
            val result = repository.countryListRepo()
            _repoListResponse.value = result
        }
    }
}

// Factory to create ViewModel with parameters
class CountryListViewModelFactory(private val repo: CountryListRepo) :
    androidx.lifecycle.ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(CountryListViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return CountryListViewModel(repo) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}