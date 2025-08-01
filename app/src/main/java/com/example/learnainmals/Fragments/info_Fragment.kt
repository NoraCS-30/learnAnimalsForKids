package com.example.learnainmals.Fragments


import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.learnainmals.Data.Animal
import com.example.learnainmals.DataBase.AnimalsDataBase
import com.example.learnainmals.R
import com.example.learnainmals.Recyclerview.AnimalsAdapter
import com.example.learnainmals.databinding.FragmentInfoBinding


class info_Fragment : Fragment() {
    private lateinit var binding: FragmentInfoBinding
    private lateinit var db: AnimalsDataBase
    private lateinit var adapter: AnimalsAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding= FragmentInfoBinding.inflate(inflater, container,false)
        return binding.root
    }


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        db=AnimalsDataBase(requireContext())
        val animals=db.getAllAnimals()
        adapter = AnimalsAdapter(animals)
       binding.ainmalsRec.adapter = adapter

    }
}