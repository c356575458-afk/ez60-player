package com.ez60.player

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.ez60.player.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private var isPlaying = false
    private var lyricsEnabled = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        setupButtons()
    }

    private fun setupRecyclerView() {
        binding.rvTrackList.layoutManager = LinearLayoutManager(this)
    }

    private fun setupButtons() {
        binding.btnScanUsb.setOnClickListener {
            binding.tvStatusInfo.text = "正在扫描 U 盘无损音频文件..."
            showTip("准备扫描外部存储中的无损曲目")
        }

        binding.btnEqSettings.setOnClickListener {
            showTip("均衡器（EQ）调节模块待接入")
        }

        binding.btnLyricsToggle.setOnClickListener {
            lyricsEnabled = !lyricsEnabled
            binding.btnLyricsToggle.text = if (lyricsEnabled) "在线歌词：开" else "在线歌词：关"
            showTip(if (lyricsEnabled) "已开启自动在线歌词匹配" else "已关闭在线歌词")
        }

        binding.btnPrev.setOnClickListener {
            showTip("上一首")
        }

        binding.btnPlayPause.setOnClickListener {
            isPlaying = !isPlaying
            binding.btnPlayPause.text = if (isPlaying) "暂停" else "播放"
            binding.tvNowPlaying.text = if (isPlaying) {
                "当前曲目：试音无损曲目.flac"
            } else {
                "当前曲目：已暂停"
            }
        }

        binding.btnNext.setOnClickListener {
            showTip("下一首")
        }
    }

    private fun showTip(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}
