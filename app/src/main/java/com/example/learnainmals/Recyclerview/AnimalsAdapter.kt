package com.example.learnainmals.Recyclerview

import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.navigation.Navigation.findNavController
import androidx.navigation.findNavController
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.learnainmals.Data.Animal
import com.example.learnainmals.R



class AnimalsAdapter(private val list: List<Animal>) : RecyclerView.Adapter<AnimalsAdapter.ainmalsView>() {

    class ainmalsView(itemView : View) :RecyclerView.ViewHolder(itemView) {
        val linearLayout=itemView.findViewById<LinearLayout>(R.id.linear_layout_color)
        val nameOfAnimal=itemView.findViewById<TextView>(R.id.name_of_animals)
        val simpleDescription=itemView.findViewById<TextView>(R.id.simple_decription_of_animals)
        val imageOfAnimal=itemView.findViewById<ImageView>(R.id.image_of_Animals)
    }
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ainmalsView {
        val view=View.inflate(parent.context,R.layout.animals_list,null)
        return ainmalsView(view)

    }

    override fun onBindViewHolder(holder: ainmalsView, position: Int) {
        val animal=list[position]
        holder.apply {
           val color=Color.parseColor(animal.color)
            linearLayout.setBackgroundColor(color)
            linearLayout.setOnClickListener {
                var bundle=Bundle()
                bundle.putInt("id",animal.id)
                bundle.putString("name",animal.nameOfAnimal)
                bundle.putString("description",animal.descriptionOfAnimal)
                bundle.putString("lifeSpan",animal.lifeSpan)
                bundle.putString("speed",animal.speed)
                bundle.putByteArray("image",animal.imageOfAnimal)
                bundle.putString("color",animal.color)
                itemView.findNavController().navigate(R.id.action_info_Fragment_to_details_Fragment,bundle)
            }
            nameOfAnimal.text=animal.nameOfAnimal
            simpleDescription.text=animal.SimpledescriptionOfAnimals
            imageOfAnimal.load(animal.imageOfAnimal)
        }
    }

    override fun getItemCount(): Int =list.size
}