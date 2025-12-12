package com.devan.moneytracker

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.devan.moneytracker.databinding.FragmentWalletBinding

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [WalletFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class WalletFragment : Fragment() {
    // TODO: Rename and change types of parameters
    private var _binding: FragmentWalletBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentWalletBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // SIMULASI DATA AKUN
        val totalBalance = 13500000.0 // Contoh total saldo

        // 1. Tampilkan Total Saldo
        binding.tvWalletTotalBalance.text = "Rp ${String.format("%,.0f", totalBalance)}"

        // 2. Siapkan data akun (diperlukan Account data class dan adapter baru)
        // val dummyAccounts = listOf(Account("Cash", 500000.0), Account("Bank BCA", 13000000.0))

        // 3. Konfigurasi RecyclerView (Asumsi Anda membuat AccountAdapter dan item_account.xml)
        // binding.rvAccounts.apply {
        //     layoutManager = LinearLayoutManager(context)
        //     adapter = AccountAdapter(dummyAccounts)
        // }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}