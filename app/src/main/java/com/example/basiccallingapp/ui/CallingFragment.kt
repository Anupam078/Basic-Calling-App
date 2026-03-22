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
import com.example.basiccallingapp.databinding.FragmentCallingBinding
import com.example.basiccallingapp.viewmodel.MainViewModel
import kotlinx.coroutines.launch

class CallingFragment : Fragment() {

    private var _binding: FragmentCallingBinding? = null
    private val binding get() = _binding!!

    private val viewModel: MainViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCallingBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnEndCall.setOnClickListener { viewModel.endCall() }
        binding.btnAcceptCall.setOnClickListener { viewModel.acceptCall() }

        // Initial setup for toggle buttons (UI only for MVP)
        binding.btnMute.setOnClickListener { 
            binding.btnMute.isSelected = !binding.btnMute.isSelected 
        }
        binding.btnSpeaker.setOnClickListener { 
            binding.btnSpeaker.isSelected = !binding.btnSpeaker.isSelected 
        }

        observeViewModel()
    }

    private fun observeViewModel() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                
                launch {
                    viewModel.timerDisplay.collect { time ->
                        binding.tvCallTimer.text = time
                    }
                }

                launch {
                    viewModel.callState.collect { state ->
                        updateUiForState(state)
                    }
                }
            }
        }
    }

    private fun updateUiForState(state: CallState) {
        when (state) {
            is CallState.Calling -> {
                binding.tvCallStatus.text = "Calling..."
                binding.tvCallerInfo.text = state.number
                
                binding.tvCallTimer.visibility = View.GONE
                binding.btnAcceptCall.visibility = View.GONE
                binding.controlBar.visibility = View.GONE
            }
            is CallState.Ringing -> {
                binding.tvCallStatus.text = "Incoming Call"
                binding.tvCallerInfo.text = state.callerName
                
                binding.tvCallTimer.visibility = View.GONE
                binding.btnAcceptCall.visibility = View.VISIBLE
                binding.controlBar.visibility = View.GONE
            }
            is CallState.Active -> {
                binding.tvCallStatus.text = "Ongoing Call"
                
                binding.tvCallTimer.visibility = View.VISIBLE
                binding.btnAcceptCall.visibility = View.GONE
                binding.controlBar.visibility = View.VISIBLE
            }
            is CallState.Ended -> {
                binding.tvCallStatus.text = "Call Ended"
                binding.tvCallTimer.visibility = View.GONE
                binding.btnAcceptCall.visibility = View.GONE
                binding.controlBar.visibility = View.GONE
                binding.btnEndCall.visibility = View.GONE
            }
            is CallState.Idle -> {
                // Return to dial pad when idle
                if (findNavController().currentDestination?.id == R.id.callingFragment) {
                    findNavController().navigateUp()
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
