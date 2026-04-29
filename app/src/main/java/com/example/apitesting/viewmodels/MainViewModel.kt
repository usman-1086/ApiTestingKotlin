package com.example.apitesting.viewmodels

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.apitesting.repositories.PostRepository
import com.example.apitesting.models.PostModel
import kotlinx.coroutines.launch

class MainViewModel(private val repository: PostRepository) : ViewModel() {

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> get() = _isLoading

    private val _postList = MutableLiveData<List<PostModel>>()
    val postList: LiveData<List<PostModel>> get() = _postList

    private val _errorMessage = MutableLiveData<String>()
    val errorMessage: LiveData<String> get() = _errorMessage

    fun fetchPosts() {
        _isLoading.value = true

        viewModelScope.launch {
            try {
                val response = repository.getAllPosts()
                if (response.isSuccessful) {
                    _postList.postValue(response.body())
                } else {
                    _errorMessage.postValue("Server Error: ${response.code()}")
                }
            } catch (e: Exception) {
                _errorMessage.postValue("Connection Failed: ${e.message}")
            } finally {
                _isLoading.postValue(false)
            }
        }
    }
}