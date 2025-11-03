package ro.pub.cs.systems.eim.lab03.practicalprobatest

import android.app.Activity
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import ro.pub.cs.systems.eim.lab03.practicalprobatest.Constants.INPUT1
import ro.pub.cs.systems.eim.lab03.practicalprobatest.Constants.INPUT2


object Constants {
    const val INPUT1 = "input1"
    const val INPUT2 = "input2"
    const val RESULT_SUM = "result_sum"

}

class MainActivity : AppCompatActivity() {

    private lateinit var input1: EditText
    private lateinit var input2: EditText


    private lateinit var leftButton: Button
    private lateinit var rightButton: Button
    private lateinit var navigateSecondaryActivity: Button

    private var leftNumber = 0
    private var rightNumber = 0





    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_practical_proba)

        input1 = findViewById(R.id.input1)
        input2 = findViewById(R.id.input2)
        input1.setText("0")
        input2.setText("0")

        navigateSecondaryActivity = findViewById(R.id.second_activity)

        leftButton = findViewById(R.id.left_button)
        leftButton.setOnClickListener {
            leftNumber++
            input1.setText(leftNumber.toString())
            startStatsService()
        }

        rightButton = findViewById(R.id.right_button)
        rightButton.setOnClickListener {
            rightNumber++
            input2.setText(rightNumber.toString())
            startStatsService()
        }


        val activityResultsLauncher =
            registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
                if (result.resultCode == Activity.RESULT_OK) {
                    val sum = result.data?.getIntExtra(Constants.RESULT_SUM, 0) ?: 0
                    Toast.makeText(this, "OK, suma = $sum", Toast.LENGTH_LONG).show()
                } else {
                    Toast.makeText(this, "Anulat", Toast.LENGTH_LONG).show()
                }
            }


        navigateSecondaryActivity.setOnClickListener {
            val intent = Intent(this, PracticalProbaSecondary::class.java).apply {
                putExtra(INPUT1, input1.text.toString().toIntOrNull() ?: 0)
                putExtra(INPUT2, input2.text.toString().toIntOrNull() ?: 0)
            }
            activityResultsLauncher.launch(intent)
        }

    }

    private fun startStatsService() {
        val intent = Intent(this, PracticalProbaTest01Service::class.java).apply {
            putExtra(Constants.INPUT1, input1.text.toString().toIntOrNull() ?: 0)
            putExtra(Constants.INPUT2, input2.text.toString().toIntOrNull() ?: 0)
        }
        startService(intent)
    }



    override fun onSaveInstanceState(outState: Bundle) {
        outState.putString(INPUT1, input1.text.toString())
        outState.putString(INPUT2, input2.text.toString())
        super.onSaveInstanceState(outState)
    }

    override fun onRestoreInstanceState(savedInstanceState: Bundle) {
        super.onRestoreInstanceState(savedInstanceState)
        if (savedInstanceState.containsKey(INPUT1) && savedInstanceState.containsKey(INPUT2)) {
            input1.setText(savedInstanceState.getString(INPUT1))
            input2.setText(savedInstanceState.getString(INPUT2))
        }
    }

}

