package com.example.latihan.ZonaBakatApp.Session


import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.latihan.R

class UserAdapter(
    private val userList: List<User>,
    private val listener: OnUserActionListener
) : RecyclerView.Adapter<UserAdapter.UserViewHolder>() {

    interface OnUserActionListener {
        fun onEdit(user: User)
        fun onDelete(user: User)
    }

    inner class UserViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvNama: TextView = itemView.findViewById(R.id.tvNamaUser)
        val tvEmail: TextView = itemView.findViewById(R.id.tvEmailUser)
        val btnEdit: ImageButton = itemView.findViewById(R.id.btnEdit)
        val btnDelete: ImageButton = itemView.findViewById(R.id.btnDelete)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): UserViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_manage, parent, false)
        return UserViewHolder(view)
    }

    override fun onBindViewHolder(holder: UserViewHolder, position: Int) {
        val user = userList[position]
        holder.tvNama.text = user.name
        holder.tvEmail.text = user.email

        holder.btnEdit.setOnClickListener {
            listener.onEdit(user)
        }

        holder.btnDelete.setOnClickListener {
            listener.onDelete(user)
        }
    }

    override fun getItemCount(): Int = userList.size
}
