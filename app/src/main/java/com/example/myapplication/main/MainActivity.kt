package com.example.myapplication.main

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.example.myapplication.data.network.Resource
import com.example.myapplication.databinding.ActivityMainBinding
import com.example.myapplication.main.adapter.CountryListAdapter
import com.example.myapplication.main.api.CountryListApi
import com.example.myapplication.main.repository.CountryListRepo
import com.example.myapplication.main.viewmodel.CountryListViewModel
import com.example.myapplication.main.viewmodel.CountryListViewModelFactory
import com.example.myapplication.utils.ProgressDialog
import com.example.myapplication.data.network.RemoteDataSource

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var progressDialog: ProgressDialog
    private lateinit var viewModel: CountryListViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        progressDialog = ProgressDialog(this)

        // --- Setup without Hilt ---
        val remoteDataSource = RemoteDataSource(this)
        val countryApi = remoteDataSource.buildApiForCountryList(CountryListApi::class.java)
        val countryRepo = CountryListRepo(countryApi)

        // ViewModelFactory required because ViewModel has constructor params
        val viewModelFactory = CountryListViewModelFactory(countryRepo)
        viewModel = ViewModelProvider(this, viewModelFactory)
            .get(CountryListViewModel::class.java)

        callRepoListApi()
    }

    private fun callRepoListApi() {
        viewModel.generateRepo()
        observeCountryListApi()
    }

    @SuppressLint("NotifyDataSetChanged")
    private fun observeCountryListApi() {
        viewModel.repoListResponse.observe(this) { resource ->
            when (resource) {
                is Resource.Loading -> progressDialog.setLoading(true)
                is Resource.Success -> {
                    progressDialog.setLoading(false)
                    val countryList = resource.value.data.values.toList()
                    val countryAdapter = CountryListAdapter(countryList)
                    binding.countryListRv.adapter = countryAdapter
                }
                is Resource.Failure -> {
                    progressDialog.setLoading(false)
                    // Optionally show error message
                }
                else -> progressDialog.setLoading(false)
            }
        }
    }
}