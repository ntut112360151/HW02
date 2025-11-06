package com.example.kotlinhw01

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat


class MainActivity : AppCompatActivity() {

    // 宣告元件變數
    private lateinit var edName : EditText
    private lateinit var tvText: TextView
    private lateinit var radioGroup: RadioGroup
    private lateinit var btnScissor: RadioButton
    private lateinit var btnStone: RadioButton
    private lateinit var btnPaper: RadioButton
    private lateinit var btnStart: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 綁定元件
        initViews()

        // 設定監聽事件
        setupListeners()
    }

    /**
     * 初始化所有視圖元件
     */
    private fun initViews() {
        edName = findViewById(R.id.edName)
        tvText = findViewById(R.id.tvText)
        radioGroup = findViewById(R.id.radioGroup)
        btnScissor = findViewById(R.id.btnScissor)
        btnStone = findViewById(R.id.btnStone)
        btnPaper = findViewById(R.id.btnPaper)
        btnStart = findViewById(R.id.btnMora)
    }

    /**
     * 設定所有監聽器
     */
    private fun setupListeners() {
        // 按鈕點擊監聽
        btnStart.setOnClickListener {
            startGame()
        }
    }

    /**
     * 開始遊戲邏輯
     */
    private fun startGame() {
        // 1. 檢查姓名是否輸入
        val playerName = edName.text.toString().trim()
        if (playerName.isEmpty()) {
            Toast.makeText(this, "請輸入姓名！", Toast.LENGTH_SHORT).show()
            return
        }

        // 2. 檢查是否選擇出拳
        val selectedId = radioGroup.checkedRadioButtonId
        if (selectedId == -1) {
            Toast.makeText(this, "請選擇剪刀、石頭或布！", Toast.LENGTH_SHORT).show()
            return
        }

        // 3. 取得玩家選擇
        val playerChoice = when (selectedId) {
            R.id.btnScissor -> 0  // 剪刀
            R.id.btnStone -> 1     // 石頭
            R.id.btnPaper -> 2     // 布
            else -> -1
        }

        // 4. 電腦隨機出拳 (0:剪刀, 1:石頭, 2:布)
        val computerChoice = (0..2).random()

        // 5. 判斷勝負
        val result = determineWinner(playerChoice, computerChoice)

        // 6. 顯示結果
        displayResult(playerName, playerChoice, computerChoice, result)
    }

    /**
     * 判斷勝負
     * @param player 玩家選擇 (0:剪刀, 1:石頭, 2:布)
     * @param computer 電腦選擇 (0:剪刀, 1:石頭, 2:布)
     * @return 0:平手, 1:玩家勝, 2:電腦勝
     */
    private fun determineWinner(player: Int, computer: Int): Int {
        return when {
            player == computer -> 0  // 平手
            (player == 0 && computer == 2) ||  // 剪刀贏布
                    (player == 1 && computer == 0) ||  // 石頭贏剪刀
                    (player == 2 && computer == 1) -> 1  // 布贏石頭
            else -> 2  // 電腦勝
        }
    }

    /**
     * 顯示遊戲結果
     */
    private fun displayResult(playerName: String, playerChoice: Int, computerChoice: Int, result: Int) {
        // 將數字轉換為文字
        val choiceToText = { choice: Int ->
            when (choice) {
                0 -> "剪刀 ✂️"
                1 -> "石頭 ✊"
                2 -> "布 ✋"
                else -> "未知"
            }
        }

        val playerChoiceText = choiceToText(playerChoice)
        val computerChoiceText = choiceToText(computerChoice)

        // 組合結果文字
        val resultText = when (result) {
            0 -> "平手！再來一局吧！"
            1 -> "恭喜 $playerName 獲勝！🎉"
            2 -> "電腦獲勝！再接再厲！"
            else -> "錯誤"
        }

        // 完整顯示文字
        val fullText = """
            玩家：$playerName
            $playerName 出：$playerChoiceText
            電腦出：$computerChoiceText
            
            結果：$resultText
        """.trimIndent()

        tvText.text = fullText
    }
}