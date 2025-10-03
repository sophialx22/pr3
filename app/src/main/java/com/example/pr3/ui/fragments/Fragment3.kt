package com.example.pr3.ui.fragments
import com.example.pr3.ui.viewmodel.FragmentViewModel
import com.example.pr3.ui.viewmodel.FragmentViewModelFactory
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import com.example.pr3.databinding.Fragment3Binding

class Fragment3 : Fragment() {
    private lateinit var binding: Fragment3Binding
    private lateinit var viewModel: FragmentViewModel

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        binding = Fragment3Binding.inflate(inflater, container, false)

        viewModel = ViewModelProvider(this, FragmentViewModelFactory())[FragmentViewModel::class.java]

        viewModel.getText(3).observe(viewLifecycleOwner) { text ->
            binding.textViewFragment3.text = text
        }

        binding.buttonBack.setOnClickListener {
            findNavController().popBackStack()
        }

        return binding.root
    }
}