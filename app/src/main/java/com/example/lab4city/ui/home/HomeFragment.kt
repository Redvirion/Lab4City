package com.example.lab4city.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.lab4city.R
import com.example.lab4city.databinding.FragmentHomeBinding

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // навигация по кнопкам
        binding.btnCafe?.setOnClickListener { navigateToCategory("coffee") }
        binding.btnRestaurant?.setOnClickListener { navigateToCategory("restaurant") }
        binding.btnPark?.setOnClickListener { navigateToCategory("park") }
        binding.btnChildren?.setOnClickListener { navigateToCategory("children") }
        binding.btnMall?.setOnClickListener { navigateToCategory("mall") }
    }

    private fun navigateToCategory(categoryId: String) {
        val destinationId = when (categoryId) {
            "coffee" -> R.id.coffeeCategory
            "restaurant" -> R.id.restaurantCategory
            "park" -> R.id.parkCategory
            "children" -> R.id.childrenCategory
            "mall" -> R.id.mallCategory
            else -> return
        }
        findNavController().navigate(destinationId)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}