package com.example.learnainmals.Fragments

import android.graphics.Color
import android.media.MediaPlayer
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.navigation.fragment.findNavController
import coil.load
import com.example.learnainmals.DataBase.AnimalsDataBase
import com.example.learnainmals.R
import com.example.learnainmals.databinding.FragmentDetailsBinding
import java.io.File


class details_Fragment : Fragment() {
    private lateinit var binding: FragmentDetailsBinding
    private lateinit var dataBase: AnimalsDataBase

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding= FragmentDetailsBinding.inflate(inflater, container,false)
        return binding.root
    }


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        dataBase= AnimalsDataBase(requireContext())
        val id=arguments?.getInt("id")
        var nameAnimals=arguments?.getString("name")
        var description=arguments?.getString("description")
        var lifeSpan=arguments?.getString("lifeSpan")
        var speed=arguments?.getString("speed")
        var image=arguments?.getByteArray("image")
        var color=arguments?.getString("color")

        binding.nameOfAnimalsDetails.text=nameAnimals
        binding.decOfAnimalsDetails.text=description
        binding.lifeSpanDetails.text=lifeSpan
        binding.speedOfAnimalsDetails.text=speed
        binding.imageOfAnimalsDetalis.load(image)
        binding.linear.setBackgroundColor(Color.parseColor(color))

        binding.soundOfAnimalsDetails.setOnClickListener {
            val audioFile = dataBase.getAudioFromDatabase(requireContext(), id.toString().toInt())
            audioFile?.let {
                playAudio(it)
            }
        }
        binding.back.setOnClickListener {
            findNavController().navigate(R.id.action_details_Fragment_to_info_Fragment)
        }


    }

     private fun playAudio(file: File) {
        val mediaPlayer = MediaPlayer()
        mediaPlayer.setDataSource(file.absolutePath)
        mediaPlayer.prepare()
        mediaPlayer.start()

        mediaPlayer.setOnCompletionListener {
            mediaPlayer.release()
        }
    }

}