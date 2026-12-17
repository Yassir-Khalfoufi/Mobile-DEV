package ma.ofppt.ista.alamal

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.text.InputType
import android.view.View
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import kotlin.jvm.java

// MODE COURS (Playground) : écran VIDE pour tester en direct les exemples montrés en cours.
// Écrivez le layout dans res/layout/activity_playground.xml et le code Kotlin ci-dessous, dans onCreate.
class PlaygroundActivity : AppCompatActivity() {


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_playground)

        val txt = findViewById<EditText>(R.id.saisieClient)
        val btn = findViewById<Button>(R.id.btnDetail)
        btn.setOnClickListener {
            val nom = txt.text.toString()
            val poste = "7"
            val i = Intent(this, DetailPosteActivity::class.java)
            i.putExtra("nom", nom)
            i.putExtra("poste", poste)
            startActivity(i)
        }
    }
}
class DetailPosteActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState : Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.s09_activity_detail)

        val name = intent.getStringExtra("nom")
        val poste = intent.getIntExtra("poste", 0)
        val txtV = findViewById<TextView>(R.id.txtDetail)
        val btnRetour = findViewById<Button>(R.id.btnRetour)
        txtV.text = "Poste $poste reserve pour $name"
        btnRetour.setOnClickListener {
            finish()
        }
    }
}