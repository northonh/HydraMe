package br.edu.ifsp.scl.bes.prdm.sc090578.hydrame

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import br.edu.ifsp.scl.bes.prdm.sc090578.hydrame.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private val amb: ActivityMainBinding by lazy {
        ActivityMainBinding.inflate(layoutInflater)
    }

    private val target = 10
    private var current = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(amb.root)

        with(amb) {
            currentPb.max = target
            incrementBt.setOnClickListener {
                if (current < target) {
                    current++
                    currentTv.text = current.toString()
                    currentPb.progress = current
                    if (current == target) {
                        Toast.makeText(
                            this@MainActivity,
                            "Congratulations!",
                            Toast.LENGTH_SHORT
                        ).show()
//                    incrementBt.isEnabled = false
                        incrementBt.visibility = View.GONE
                    }
                }
            }
            resetBt.setOnClickListener {
                current = 0
                currentPb.progress = current
                currentTv.text = current.toString()
//            incrementBt.isEnabled = true
                incrementBt.visibility = View.VISIBLE
            }
        }
    }
}