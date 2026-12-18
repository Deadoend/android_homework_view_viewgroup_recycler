package com.tinkoff.android_homework.presentation.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.tinkoff.android_homework.R
import com.tinkoff.android_homework.presentation.model.operations.OperationItem
import com.tinkoff.android_homework.presentation.model.operations.OperationType

class OperationAdapter(
    private val onItemClick: (OperationItem) -> Unit = {}
) : RecyclerView.Adapter<OperationAdapter.OperationViewHolder>() {

    var data: List<OperationItem> = emptyList()
        set(value) {
            field = value
            notifyDataSetChanged()
        }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OperationViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.operation_recycler_item, parent, false)
        return OperationViewHolder(view)
    }

    override fun onBindViewHolder(holder: OperationViewHolder, position: Int) {
        holder.bind(data[position], onItemClick)
    }

    override fun getItemCount(): Int = data.size

    class OperationViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val iconView: ImageView = itemView.findViewById(R.id.operation_icon)
        private val titleView: TextView = itemView.findViewById(R.id.operation_title)
        private val amountView: TextView = itemView.findViewById(R.id.operation_amount)

        fun bind(item: OperationItem, onItemClick: (OperationItem) -> Unit) {
            iconView.setImageResource(
                when (item.operationType) {
                    OperationType.INCOME -> R.drawable.income_icon
                    OperationType.OUTCOME -> R.drawable.spending_icon
                }
            )
            titleView.text = item.operationTitle
            amountView.text = item.operationSum.toString()
            itemView.setOnClickListener { onItemClick(item) }
        }
    }
}