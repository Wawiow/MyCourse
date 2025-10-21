package com.example.mycourse

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.annotation.StringRes
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator
import com.example.mycourse.SectionsPagerAdapter
import com.example.mycourse.databinding.ActivityMateriBinding

class MateriActivity : AppCompatActivity() {

    //object companion
    companion object{
        @StringRes
        private val TAB_TITLE = intArrayOf(
            R.string.tab_materi_1,
            R.string.tab_materi_2
        )
    }
    private lateinit var binding: ActivityMateriBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMateriBinding.inflate(layoutInflater)

        setContentView(binding.root)

        //init adapter
        var sectionsPagerAdapter = SectionsPagerAdapter(this)

        with(binding){
            //handle UI

            //setting adapter ke viewpager
            viewPager.adapter = sectionsPagerAdapter

            // tab layout mediator
            // koneksikan viewpager dengan tablayout
            // setting tab title
            TabLayoutMediator(tabLayout, viewPager){tab, position ->
                tab.text = resources.getString(TAB_TITLE[position])
            }.attach()
        }
    }
}