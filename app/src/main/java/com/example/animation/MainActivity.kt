package com.example.animation

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import android.view.animation.AnimationUtils
import androidx.appcompat.app.AppCompatActivity
import com.example.animation.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.fadeIn.setOnClickListener {
            binding.textView.visibility = View.VISIBLE
            val animation = AnimationUtils.loadAnimation(this, R.anim.fade_in)
            binding.textView.startAnimation(animation)
        }

        binding.fadeOut.setOnClickListener {
            val animation = AnimationUtils.loadAnimation(this, R.anim.fade_out)
            binding.textView.startAnimation(animation)

            Handler(Looper.getMainLooper()).postDelayed({
                binding.textView.visibility = View.GONE
            }, 1000)
        }

        binding.zoomIn.setOnClickListener {
            binding.textView.startAnimation(
                AnimationUtils.loadAnimation(this, R.anim.zoom_in)
            )
        }

        binding.zoomOut.setOnClickListener {
            binding.textView.startAnimation(
                AnimationUtils.loadAnimation(this, R.anim.zoom_out)
            )
        }

        binding.slideDown.setOnClickListener {
            binding.textView.startAnimation(
                AnimationUtils.loadAnimation(this, R.anim.slide_in)
            )
        }

        binding.slideUp.setOnClickListener {
            binding.textView.startAnimation(
                AnimationUtils.loadAnimation(this, R.anim.slide_out)
            )
        }

        binding.bounce.setOnClickListener {
            binding.textView.startAnimation(
                AnimationUtils.loadAnimation(this, R.anim.bounce)
            )
        }

        binding.rotate.setOnClickListener {
            binding.textView.startAnimation(
                AnimationUtils.loadAnimation(this, R.anim.rotate)
            )
        }
    }
}