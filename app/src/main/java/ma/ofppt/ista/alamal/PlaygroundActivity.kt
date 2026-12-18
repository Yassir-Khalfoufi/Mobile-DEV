package ma.ofppt.ista.alamal

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.os.PersistableBundle
import android.text.InputType
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

// MODE COURS (Playground) : écran VIDE pour tester en direct les exemples montrés en cours.
// Écrivez le layout dans res/layout/activity_playground.xml et le code Kotlin ci-dessous, dans onCreate.
class PlaygroundActivity : AppCompatActivity() {


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_playground)

        val postes = mutableListOf<String>()
        for (i in 1..40){
            postes.add("Poste $i")
        }

        val liste = findViewById<RecyclerView>(R.id.listPostes)
        liste.layoutManager = LinearLayoutManager(this)
        liste.adapter = PosteAdapter(postes)
    }
}

class Poste(val nom: String, val type : String, val prix: Int, val libre: Boolean)

fun genererPosteListe(): List<Poste>{
    val typePoste = listOf("Bureautique", "Gamer", "Impression", "Visio")
    val prixPoste = listOf(5,10,8, 5)
    val postes = mutableListOf<Poste>()
    for (i in 1..30){
        val t = (i - 1) % 4
        postes.add(Poste("Poste $i", typePoste[t], prixPoste[t], i%3 != 0))
    }
    return postes
}

class PosteAdapter(val lstPoste: List<String>) : RecyclerView.Adapter<PosteAdapter.PosteViewHolder>(){
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): PosteViewHolder {
        val ligne = LayoutInflater.from(parent.context).inflate(R.layout.s11_item_poste, parent, false)
        return PosteViewHolder(ligne)

    }

    //    2.  remplissage de la ligne avec les doonnee de la position demades
    override fun onBindViewHolder(
        holder: PosteViewHolder,
        position: Int
    ) {
        holder.nom.text = lstPoste[position]
    }

    override fun getItemCount(): Int {
        return  lstPoste.size
    }

    class PosteViewHolder(ligne: View) : RecyclerView.ViewHolder(ligne)  {

        val nom : TextView = ligne.findViewById(R.id.nom)

    }
}

class PosteRichAdapter(val postes: List<Poste>): RecyclerView.Adapter<PosteRichAdapter.PosteViewHolder>(){
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): PosteViewHolder {
        val ligne  = LayoutInflater.from(parent.context).inflate(R.layout.s11_item_poste_riche, parent, false)
        val holder = PosteViewHolder(ligne)
        ligne.setOnClickListener {
            val poste = postes[holder.bindingAdapterPosition]
            Toast.makeText(parent.context, "Poste: ${poste.nom} Résérvé !!", Toast.LENGTH_LONG).show()
        }
        return holder
    }

    override fun onBindViewHolder(
        holder: PosteViewHolder,
        position: Int
    ) {
        val p = postes[position]

        var etat = "occupé"
        holder.texte.setTextColor(Color.GRAY)
        if (p.libre){
            etat = "libre"
            holder.texte.setTextColor(Color.GREEN)
        }
        holder.texte.text = "${p.nom} - ${p.type} - ${p.prix} - $etat"
    }

    override fun getItemCount(): Int {
        return postes.size
    }

    class PosteViewHolder(val ligne: View) : RecyclerView.ViewHolder(ligne){
        val texte : TextView = ligne.findViewById(R.id.texte)
    }
}