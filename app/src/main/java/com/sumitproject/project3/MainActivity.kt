package com.sumitproject.project3
import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Bundle
import android.provider.AlarmClock
import android.provider.CallLog
import android.provider.MediaStore
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat

class MainActivity : AppCompatActivity() {
    private val CALL_PERMISSION_CODE =101
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnCall = findViewById<Button>(R.id.btnCall)
        val btnOpenURL = findViewById<Button>(R.id.btnOpenURL)
        val btnCallLog = findViewById<Button>(R.id.btnCallLog)
        val btnGallery = findViewById<Button>(R.id.bttnGallery)
        val btnAlarm = findViewById<Button>(R.id.btnAlarm)
        val btnCamera = findViewById<Button>(R.id.btnCamera)
        val btnLogin = findViewById<Button>(R.id.btnLoginActivity)

        //1.make a call
        btnCall.setOnClickListener {
            val number = "1234567890"
            val intent = Intent(Intent.ACTION_CALL)
            intent.data = Uri.parse("tel:$number")

            if (ContextCompat.checkSelfPermission(this, Manifest.permission.CALL_PHONE)
                != PackageManager.PERMISSION_GRANTED){
                ActivityCompat.requestPermissions(this,arrayOf(Manifest.permission.CALL_PHONE),
                    CALL_PERMISSION_CODE)
            } else{
                startActivity(intent)
            }
        }
        //2.open URL
        btnOpenURL.setOnClickListener {
            val  url = "https://www.google.com"
            val intent = Intent(Intent.ACTION_VIEW)
            intent.data = Uri.parse(url)
            startActivity(intent)
        }
        //3.open call log
        btnCallLog.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW)
            intent.type = CallLog.Calls.CONTENT_TYPE
            startActivity(intent)
        }
        //4.open gallery
        btnGallery.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW)
            intent.type = "image/*"
            startActivity(intent)
        }
        //5.set alarm
        btnAlarm.setOnClickListener {
            val intent = Intent(AlarmClock.ACTION_SET_ALARM).apply {
                putExtra(AlarmClock.EXTRA_HOUR,9)
                putExtra(AlarmClock.EXTRA_MINUTES,30)
                putExtra(AlarmClock.EXTRA_MESSAGE,"Wake Up!")
            }
            startActivity(intent)
        }
        //6.open camera
        btnCamera.setOnClickListener {
            val intent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
            startActivity(intent)
        }
        //7.open login activity
        btnLogin.setOnClickListener {
            val intent = Intent(this,LoginActivity::class.java)
            startActivity(intent)
        }
    }
    //handle permission result
    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == CALL_PERMISSION_CODE){
            if (grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED){
                Toast.makeText(this,"permission granted. Try again.", Toast.LENGTH_SHORT).show()
            } else{
                Toast.makeText(this,"Call permission denied.", Toast.LENGTH_SHORT).show()
            }
        }
    }
}