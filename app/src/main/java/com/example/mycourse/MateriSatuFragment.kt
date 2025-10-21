package com.example.mycourse

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.mycourse.databinding.FragmentMateriSatuBinding
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager


/**
 * A simple [Fragment] subclass.
 * Use the [MateriSatuFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class MateriSatuFragment : Fragment() {
    private var _binding: FragmentMateriSatuBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?): View? {
        _binding = FragmentMateriSatuBinding.inflate(layoutInflater)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val listMateri = generateDummy()
        val materiAdapter = MateriAdapter(listMateri) { materi ->
            Toast.makeText(requireContext(), "Kamu klik ${materi.judul}", Toast.LENGTH_SHORT).show()
        }

        with(binding) {
            recyclerViewMateriSatu.apply {
                adapter = materiAdapter
                layoutManager = LinearLayoutManager(requireContext())
            }
        }
    }


    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    private fun generateDummy(): List<Materi> {
        return listOf(
            Materi(judul = "Materi 1", deskripsi = "Linear Layout", tanggal = "19 agustus 2025"),
            Materi(judul = "Materi 2", deskripsi = "Relative Layout", tanggal = "26 agustus 2025"),
            Materi(judul = "Materi 3", deskripsi = "Constrain Layout", tanggal = "26 agustus 2025"),
            Materi(judul = "Materi 4", deskripsi = "Recycler View", tanggal = "2 september 2025"),
            Materi(judul = "Materi 5", deskripsi = "Android Activity & Intent", tanggal = "2 september 2025"),
            Materi(judul = "Materi 6", deskripsi = "Bottom Navigation View & Fragment", tanggal = "9 september 2025"),
            Materi(judul = "Materi 7", deskripsi = "Spinner, Date Picker, Time Picker", tanggal = "23 september 2025"),
            Materi(judul = "Materi 8", deskripsi = "Style, Option Menu, Tabs Layout", tanggal = "30 september 2025")
            )
    }


}