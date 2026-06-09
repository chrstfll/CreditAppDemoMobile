package com.blas.creditappdemo.ui.form.view

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.blas.creditappdemo.R
import com.blas.creditappdemo.databinding.FragmentStep3Binding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class Step3Fragment : Fragment() {

    private var _binding: FragmentStep3Binding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentStep3Binding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Simulasi proses menghitung skor selama 3 detik
        Handler(Looper.getMainLooper()).postDelayed({
            // Cek jika fragment masih menempel pada activity agar tidak crash
            if (isAdded) {
                findNavController().navigate(R.id.action_step3_to_step4)
            }
        }, 3000) // 3000 ms = 3 detik
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}