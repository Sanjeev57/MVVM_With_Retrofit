package com.example.myapplication.main.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.databinding.DataItemLayoutBinding
import com.example.myapplication.main.reponse.CountryResponseItem

class CountryListAdapter(
    private val countryList: List<CountryResponseItem>
) : RecyclerView.Adapter<CountryListAdapter.CountryViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CountryViewHolder {
        val binding = DataItemLayoutBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return CountryViewHolder(binding)
    }

    override fun getItemCount() = countryList.size

    override fun onBindViewHolder(holder: CountryViewHolder, position: Int) {
        val country = countryList[position]
        holder.binding.countryName.text = "Country: ${country.country}"
        holder.binding.countryRegion.text = "Region: ${country.region}"

    }

    inner class CountryViewHolder(val binding: DataItemLayoutBinding) :
        RecyclerView.ViewHolder(binding.root)
}