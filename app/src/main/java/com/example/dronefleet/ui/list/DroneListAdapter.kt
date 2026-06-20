package com.example.dronefleet.ui.list

import android.content.res.ColorStateList
import android.graphics.drawable.GradientDrawable
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.dronefleet.R
import com.example.dronefleet.data.model.Drone
import com.example.dronefleet.databinding.ItemDroneBinding
import com.example.dronefleet.utils.DroneUtils

class DroneListAdapter(
    private val onItemClick: (Drone) -> Unit
) : ListAdapter<Drone, DroneListAdapter.DroneViewHolder>(DroneDiffCallback) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DroneViewHolder {
        val binding = ItemDroneBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return DroneViewHolder(binding, onItemClick)
    }

    override fun onBindViewHolder(holder: DroneViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class DroneViewHolder(
        private val binding: ItemDroneBinding,
        private val onItemClick: (Drone) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(drone: Drone) {
            binding.tvDroneName.text = drone.droneName
            binding.tvDroneId.text = drone.droneId
            binding.tvLocation.text = drone.location
            binding.tvStatus.text = drone.status

            val context = binding.root.context

            // Configure Status Badge styling dynamically using GradientDrawable for rounded corners
            val (statusBgColor, statusTextColor) = when (drone.status.lowercase()) {
                "flying" -> Pair(R.color.status_flying_bg, R.color.status_flying)
                "idle" -> Pair(R.color.status_idle_bg, R.color.status_idle)
                "charging" -> Pair(R.color.status_charging_bg, R.color.status_charging)
                else -> Pair(R.color.status_idle_bg, R.color.status_idle)
            }

            val density = context.resources.displayMetrics.density
            val radius = 12f * density // 12dp rounded corner
            
            val badgeDrawable = GradientDrawable().apply {
                shape = GradientDrawable.RECTANGLE
                cornerRadius = radius
                setColor(ContextCompat.getColor(context, statusBgColor))
            }
            binding.tvStatus.background = badgeDrawable
            binding.tvStatus.setTextColor(ContextCompat.getColor(context, statusTextColor))

            // Configure Battery level styling dynamically
            binding.tvBatteryPercent.text = "${drone.battery}%"
            binding.pbBattery.progress = drone.battery

            val batteryColor = DroneUtils.getBatteryColorRes(drone.battery)
            val colorVal = ContextCompat.getColor(context, batteryColor)
            binding.tvBatteryPercent.setTextColor(colorVal)
            binding.pbBattery.progressTintList = ColorStateList.valueOf(colorVal)

            binding.root.setOnClickListener {
                onItemClick(drone)
            }
        }
    }

    companion object DroneDiffCallback : DiffUtil.ItemCallback<Drone>() {
        override fun areItemsTheSame(oldItem: Drone, newItem: Drone): Boolean {
            return oldItem.droneId == newItem.droneId
        }

        override fun areContentsTheSame(oldItem: Drone, newItem: Drone): Boolean {
            return oldItem == newItem
        }
    }
}
