package com.wavez.base.ui.onboard_language.adapter

import android.annotation.SuppressLint
import android.graphics.Typeface
import android.view.View
import androidx.core.content.res.ResourcesCompat
import androidx.recyclerview.widget.RecyclerView
import com.wavez.base.R
import com.wavez.base.base.BaseRecyclerViewAdapter
import com.wavez.base.databinding.ItemLanguageBinding
import com.wavez.base.ui.onboard_language.model.Language
import com.wavez.base.ui.onboard_language.model.LanguageFlags

class LanguageAdapter : BaseRecyclerViewAdapter<Language>() {

    companion object {

        private const val TYPE_ITEM = 1

    }

    var selectPosition = -1

    var selectedLanguageCode: String? = null

    var onSelected: ((Language) -> Unit)? = null

    @SuppressLint("NotifyDataSetChanged")
    fun onLanguageSelected(code: String) {
        selectedLanguageCode = code
        notifyDataSetChanged()
    }

    override fun bindViewHolder(holder: RecyclerView.ViewHolder, item: Language, position: Int) {
        if (holder is LanguageViewHolder) {
            holder.bind(item, position)
        } else {
            throw IllegalArgumentException("Invalid view holder type")
        }
    }

    override fun getItemLayout(viewType: Int): Int {
        if (viewType == TYPE_ITEM) {
            return R.layout.item_language
        } else {
            throw IllegalArgumentException("Invalid view type")
        }
    }

    override fun createViewHolder(view: View, viewType: Int): RecyclerView.ViewHolder {
        if (viewType == TYPE_ITEM) {
            val binding = ItemLanguageBinding.bind(view)
            return LanguageViewHolder(binding)
        } else {
            throw IllegalArgumentException("Invalid view type")
        }
    }

    override fun getItemType(item: Language): Int {
        return TYPE_ITEM
    }

    inner class LanguageViewHolder(private val binding: ItemLanguageBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(data: Language, position: Int) {
            val context = binding.root.context
            binding.tvLanguageName.text = LanguageFlags.displayName(context, data)
            val flag = LanguageFlags.flag(data)
            binding.tvLanguage.text = flag
            binding.tvLanguage.visibility = if (flag.isEmpty()) View.GONE else View.VISIBLE
            val selected = data.code == selectedLanguageCode || selectPosition == position
            binding.root.isSelected = selected
            binding.tvLanguageName.typeface = ResourcesCompat.getFont(
                context, if(selected) R.font.quicksand_semi_bold_600 else R.font.quicksand_medium_500
            )
            binding.root.setOnClickListener {
                if (selectPosition != position) {
                    notifyItemChanged(selectPosition)
                    selectPosition = position
                    notifyItemChanged(position)
                }
                onSelected?.invoke(data)
            }
        }
    }

}