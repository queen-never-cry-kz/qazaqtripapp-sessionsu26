package com.appai.qazaqtrip

import android.graphics.Paint
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.appai.qazaqtrip.databinding.ItemChecklistBinding

class ChecklistAdapter(
    private val onChecked: (ChecklistItem, Boolean) -> Unit,
    private val onDelete: (ChecklistItem) -> Unit
) : ListAdapter<
        ChecklistItem,
        ChecklistAdapter.ChecklistViewHolder
        >(ChecklistDiffCallback()) {

    inner class ChecklistViewHolder(
        private val binding: ItemChecklistBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: ChecklistItem) {

            binding.checkItem
                .setOnCheckedChangeListener(null)

            binding.checkItem.text = item.title

            binding.checkItem.isChecked = item.checked

            binding.checkItem.paintFlags =
                if (item.checked) {

                    binding.checkItem.paintFlags or
                            Paint.STRIKE_THRU_TEXT_FLAG

                } else {

                    binding.checkItem.paintFlags and
                            Paint.STRIKE_THRU_TEXT_FLAG.inv()
                }

            binding.checkItem
                .setOnCheckedChangeListener { _, checked ->

                    onChecked(item, checked)
                }

            binding.btnDeleteItem.setOnClickListener {

                onDelete(item)
            }
        }
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ChecklistViewHolder {

        val binding = ItemChecklistBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )

        return ChecklistViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: ChecklistViewHolder,
        position: Int
    ) {

        holder.bind(getItem(position))
    }

    class ChecklistDiffCallback :
        DiffUtil.ItemCallback<ChecklistItem>() {

        override fun areItemsTheSame(
            oldItem: ChecklistItem,
            newItem: ChecklistItem
        ): Boolean {

            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(
            oldItem: ChecklistItem,
            newItem: ChecklistItem
        ): Boolean {

            return oldItem == newItem
        }
    }
}