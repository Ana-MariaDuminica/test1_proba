package ro.pub.cs.systems.eim.lab03.practicalprobatest

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class PracticalProbaSecondary : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_secondary_proba)

        val sumaDisplay = findViewById<TextView>(R.id.suma_display)
        val input1 = intent.getIntExtra(Constants.INPUT1, 0)
        val input2 = intent.getIntExtra(Constants.INPUT2, 0)
        val suma = input1 + input2
        sumaDisplay.text = suma.toString()

        val okButton = findViewById<Button>(R.id.ok_button)
        val cancelButton = findViewById<Button>(R.id.cancel_button)


        okButton.setOnClickListener {
            val data = Intent().putExtra(Constants.RESULT_SUM, suma)
            setResult(RESULT_OK, data)
            finish()
        }

        cancelButton.setOnClickListener {
            setResult(RESULT_CANCELED)
            finish()
        }
    }

}