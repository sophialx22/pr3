package com.example.pr3.ui.fragments
import com.example.pr3.ui.viewmodel.FragmentViewModel
import com.example.pr3.ui.viewmodel.FragmentViewModelFactory
import com.example.pr3.MainActivity
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import com.example.pr3.R
import com.example.pr3.databinding.Fragment2Binding

class Fragment2 : Fragment() {
    private lateinit var binding: Fragment2Binding
    private lateinit var viewModel: FragmentViewModel

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        binding = Fragment2Binding.inflate(inflater, container, false)

        viewModel = ViewModelProvider(this, FragmentViewModelFactory())[FragmentViewModel::class.java]

        viewModel.getText(2).observe(viewLifecycleOwner) { text ->
            binding.textViewFragment2.text = text
        }

        binding.buttonBackToFragment1.setOnClickListener {
            (activity as MainActivity).hideManualFragment()
        }

        binding.buttonGotoFragment3.setOnClickListener {
            (activity as MainActivity).hideManualFragment()
            findNavController().navigate(R.id.fragment3)
        }

        return binding.root
    }
}