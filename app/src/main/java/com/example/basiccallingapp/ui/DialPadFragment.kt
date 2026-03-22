package com.example.basiccallingapp.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import com.example.basiccallingapp.R
import com.example.basiccallingapp.data.CallState
import com.example.basiccallingapp.databinding.FragmentDialPadBinding
import com.example.basiccallingapp.viewmodel.MainViewModel
import kotlinx.coroutines.launch

class DialPadFragment : Fragment() {

    private var _binding: FragmentDialPadBinding? = null
    private val binding get() = _binding!!

    // Shared ViewModel tied to Activity lifecycle
    private val viewModel: MainViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDialPadBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupClickListeners()
        observeViewModel()
    }

    private fun setupClickListeners() {
        val numberButtons = listOf(
            binding.btn0 to "0", binding.btn1 to "1", binding.btn2 to "2",
            binding.btn3 to "3", binding.btn4 to "4", binding.btn5 to "5",
            binding.btn6 to "6", binding.btn7 to "7", binding.btn8 to "8",
            binding.btn9 to "9", binding.btnStar to "*", binding.btnHash to "#"
        )

        numberButtons.forEach { (button, number) ->
            button.setOnClickListener { viewModel.onKeypadPress(number) }
        }

        binding.btnBackspace.setOnClickListener { viewModel.onBackspace() }
        
        binding.btnCall.setOnClickListener { viewModel.initiateCall() }

        // Hidden / Test button to simulate incoming call
        binding.btnSimulateIncoming.setOnClickListener { viewModel.simulateIncomingCall() }
    }

    private fun observeViewModel() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                // Observe dialed number
                launch {
                    viewModel.dialedNumber.collect { number ->
                        binding.tvDialedNumber.text = number
                        binding.btnCall.isEnabled = number.isNotBlank()
                    }
                }

                // Observe call state for navigation
                launch {
                    viewModel.callState.collect { state ->
                        when (state) {
                            is CallState.Calling,
                            is CallState.Ringing -> {
                                // Navigate to ongoing call flow
                                if (findNavController().currentDestination?.id == R.id.dialPadFragment) {
                                  findNavController().navigate(R.id.action_dialPad_to_calling)
                                }
                            }
                            else -> {} // Stay on dial pad
                        }
                    }
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
