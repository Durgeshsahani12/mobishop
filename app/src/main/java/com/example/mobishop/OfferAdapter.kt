import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.mobishop.R

class OfferAdapter(private val list: List<String>) :
    RecyclerView.Adapter<OfferAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val title: TextView = view.findViewById(R.id.tvOfferTitle)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {
        TODO("Not yet implemented")
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.title.text = list[position]
    }

    override fun getItemCount() = list.size
}

    fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OfferAdapter.ViewHolder {
    val view = LayoutInflater.from(parent.context)
        .inflate(R.layout.item_offer, parent, false)
    return OfferAdapter.ViewHolder(view)
}