package ma.ofppt.ista.alamal.tp.s02

import android.icu.util.Calendar
import android.app.DatePickerDialog
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.RadioGroup
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import ma.ofppt.ista.alamal.R

// TP S02 — écran MainActivity : à vous de jouer
class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.tp02_activity_main)

        var dateChoisie = ""
        val grpForfait = findViewById<RadioGroup>(R.id.grpForfait)
        val chkImpression = findViewById<CheckBox>(R.id.chkImpression)
        val btnDate = findViewById<Button>(R.id.btnDate)
        val txtDate = findViewById<TextView>(R.id.txtDate)
        val btnReserver = findViewById<Button>(R.id.btnReserver)
        val txtInfo = findViewById<TextView>(R.id.txtInfo)
        val c = Calendar.getInstance()
        val annee = c.get(Calendar.YEAR)
        val mois = c.get(Calendar.MONTH)
        val jour = c.get(Calendar.DAY_OF_MONTH)
        btnDate.setOnClickListener {
            DatePickerDialog(this, { _, a, m, j ->
                dateChoisie = "$annee/${mois + 1}, $jour"
                txtDate.text = getString(R.string.tp02_date_choisie, dateChoisie)
            }, annee, mois, jour).show()
        }
        btnReserver.setOnClickListener {
            if (dateChoisie.isEmpty())
                Toast.makeText(this, R.string.tp02_erreur_date, Toast.LENGTH_SHORT).show()
            else {
                var prix = 10
                if (grpForfait.checkedRadioButtonId == R.id.rad30)
                    prix = 6
                else if (grpForfait.checkedRadioButtonId == R.id.rad120)
                    prix = 18
                if (chkImpression.isChecked)
                    prix += 2
                val boite = AlertDialog.Builder(this)
                boite.setTitle(R.string.tp02_dialog_titre)
                boite.setMessage(getString(R.string.tp02_dialog_message, dateChoisie, prix))
                boite.setPositiveButton(R.string.tp02_dialog_confirmer) { dialog, which ->
                    txtInfo.setText(R.string.tp02_reservation_ok)
                }
                boite.setNegativeButton(R.string.tp02_dialog_annuler, null)
                boite.show()
            }
        }
    }
}
