package es.etg.pmdm.contador
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.TextView
import android.widget.Button

class MainActivity : AppCompatActivity() {

    private var contador = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)


        contador = savedInstanceState?.getInt("contador") ?: 0

        val Contador = findViewById<TextView>(R.id.Contador)
        val Boton = findViewById<Button>(R.id.Boton)

        Contador.text = contador.toString()

        Boton.setOnClickListener {
            contador++
            Contador.text = contador.toString()
        }
    }


    override fun onSaveInstanceState(outState: Bundle) {
        outState.putInt("contador", contador)
        super.onSaveInstanceState(outState)
    }
}
