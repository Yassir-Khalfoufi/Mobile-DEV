package ma.ofppt.ista.alamal.tp.s03

import android.os.Bundle
import android.os.strictmode.WebViewMethodCalledOnWrongThreadViolation
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import ma.ofppt.ista.alamal.R

// TP S03 — écran MainActivity : à vous de jouer
class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.tp03_activity_main)

        val edtNom = findViewById<EditText>(R.id.edtNom)
        val edtCin = findViewById<EditText>(R.id.edtCin)

        val edtMdp = findViewById<EditText>(R.id.edtMdp)
        val btn = findViewById<Button>(R.id.btnEnregistrer)
        val res = findViewById<TextView>(R.id.txtResultat)

        btn.setOnClickListener {
            val edtTel = findViewById<EditText>(R.id.edtTel)
            val nom = edtNom.toString().trim()
            val cin = edtCin.toString().trim()
            val tel = edtTel.toString().trim().filter { it.isDigit() }
            val mdp = edtMdp.toString().trim()
            res.text = ""
            if (nom.isEmpty())
                edtNom.error = getString(R.string.tp03_erreur_nom)
            else if (cin.isEmpty())
                edtCin.error = getString(R.string.tp03_erreur_cin)
            else if (tel.length != 10)
                edtTel.error = getString(R.string.tp03_erreur_tel)
            else if (mdp.length < 6)
                edtMdp.error = getString(R.string.tp03_erreur_mdp)
            else
                res.text = getString(R.string.tp03_fiche_ok, nom, cin)
        }
    }
}
