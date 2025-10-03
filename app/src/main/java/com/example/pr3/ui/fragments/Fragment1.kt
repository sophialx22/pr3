package com.example.pr3.ui.fragments
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.example.pr3.databinding.Fragment1Binding
import com.example.pr3.ui.viewmodel.FragmentViewModel
import com.example.pr3.ui.viewmodel.FragmentViewModelFactory
import com.example.pr3.MainActivity

class Fragment1 : Fragment() {
    private lateinit var binding: Fragment1Binding
    private lateinit var viewModel: FragmentViewModel

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        binding = Fragment1Binding.inflate(inflater, container, false)

        viewModel = ViewModelProvider(this, FragmentViewModelFactory())[FragmentViewModel::class.java]

        viewModel.getText(1).observe(viewLifecycleOwner) { text ->
            binding.textViewFragment1.text = text
        }

        binding.buttonGotoFragment2.setOnClickListener {
            (activity as MainActivity).showManualFragment(Fragment2())
        }

        return binding.root
    }
}