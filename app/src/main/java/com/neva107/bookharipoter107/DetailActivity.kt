package com.neva107.bookharipoter107

import android.graphics.BitmapFactory
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.neva107.bookharipoter107.databinding.ActivityDetailBinding


class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val title = intent.getStringExtra("title")
        val release = intent.getStringExtra("release")
        val desc = intent.getStringExtra("desc")
        val pages = intent.getStringExtra("pages")
        val cover = intent.getStringExtra("cover")

        binding.tvTitleDetail.text = title
        binding.tvReleaseDetail.text = release
        binding.tvDescDetail.text = desc
        binding.tvPagesDetail.text = "Pages: $pages"

        if (!cover.isNullOrEmpty()) {
            Glide.with(this)
                .load(cover)
                .into(binding.imgCoverDetail)
        }
    }


}