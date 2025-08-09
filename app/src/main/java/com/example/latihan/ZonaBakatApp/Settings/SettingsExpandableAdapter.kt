package com.example.latihan.ZonaBakatApp.Settings

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseExpandableListAdapter
import android.widget.TextView
import com.example.latihan.R

class SettingsExpandableAdapter(
    private val context: Context,
    private val titles: List<String>,
    private val data: HashMap<String, List<String>>
) : BaseExpandableListAdapter() {

    override fun getGroupCount(): Int = titles.size

    override fun getChildrenCount(groupPosition: Int): Int =
        data[titles[groupPosition]]?.size ?: 0

    override fun getGroup(groupPosition: Int): Any = titles[groupPosition]

    override fun getChild(groupPosition: Int, childPosition: Int): Any =
        data[titles[groupPosition]]?.get(childPosition) ?: ""

    override fun getGroupId(groupPosition: Int): Long = groupPosition.toLong()

    override fun getChildId(groupPosition: Int, childPosition: Int): Long = childPosition.toLong()

    override fun hasStableIds(): Boolean = false

    override fun getGroupView(
        groupPosition: Int, isExpanded: Boolean,
        convertView: View?, parent: ViewGroup?
    ): View {
        val view = convertView ?: LayoutInflater.from(context).inflate(R.layout.list_item_group, parent, false)

        val textView = view.findViewById<TextView>(R.id.groupText)
        val iconView = view.findViewById<android.widget.ImageView>(R.id.groupIcon)

        val groupTitle = getGroup(groupPosition) as String
        textView.text = groupTitle.replaceFirstChar { it.uppercase() } // Capitalize first

        // Ambil nama ikon dari nama group (contoh: group "akun" → drawable "ic_akun")
        val iconName = "ic_${groupTitle.lowercase()}"
        val resId = context.resources.getIdentifier(iconName, "drawable", context.packageName)

        if (resId != 0) {
            iconView.setImageResource(resId)
        } else {
            iconView.setImageResource(R.drawable.ic_about) // fallback icon
        }

        return view
    }


    override fun getChildView(
        groupPosition: Int, childPosition: Int,
        isLastChild: Boolean, convertView: View?, parent: ViewGroup?
    ): View {
        val view = convertView ?: LayoutInflater.from(context).inflate(android.R.layout.simple_list_item_1, parent, false)
        val textView = view.findViewById<TextView>(android.R.id.text1)
        textView.text = getChild(groupPosition, childPosition) as String
        return view
    }

    override fun isChildSelectable(groupPosition: Int, childPosition: Int): Boolean = true
}
