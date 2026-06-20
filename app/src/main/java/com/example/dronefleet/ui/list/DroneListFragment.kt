package com.example.dronefleet.ui.list

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.widget.PopupMenu
import androidx.core.widget.doAfterTextChanged
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.dronefleet.DroneApplication
import com.example.dronefleet.R
import com.example.dronefleet.data.model.Drone
import com.example.dronefleet.databinding.FragmentDroneListBinding
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class DroneListFragment : Fragment() {

    private var _binding: FragmentDroneListBinding? = null
    private val binding get() = _binding!!

    private val viewModel: DroneListViewModel by viewModels {
        DroneListViewModelFactory((requireActivity().application as DroneApplication).repository)
    }

    private lateinit var adapter: DroneListAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDroneListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        setupSearch()
        setupFilters()
        setupSort()
        setupSwipeRefresh()
        observeViewModel()
    }

    private fun setupRecyclerView() {
        adapter = DroneListAdapter { drone ->
            val bundle = Bundle().apply {
                putString("droneId", drone.droneId)
            }
            findNavController().navigate(
                R.id.action_droneListFragment_to_droneDetailFragment,
                bundle
            )
        }
        binding.rvDrones.layoutManager = LinearLayoutManager(requireContext())
        binding.rvDrones.adapter = adapter
    }

    private fun setupSearch() {
        binding.etSearch.doAfterTextChanged { text ->
            viewModel.setSearchQuery(text?.toString().orEmpty())
        }
    }

    private fun setupFilters() {
        binding.chipGroupFilter.setOnCheckedStateChangeListener { _, checkedIds ->
            val status = when (checkedIds.firstOrNull()) {
                R.id.chipFlying -> "Flying"
                R.id.chipIdle -> "Idle"
                R.id.chipCharging -> "Charging"
                else -> "All"
            }
            viewModel.setFilterStatus(status)
        }
    }

    private fun setupSort() {
        binding.btnSort.setOnClickListener { v ->
            val popup = PopupMenu(requireContext(), v)
            popup.menuInflater.inflate(R.menu.menu_sort, popup.menu)
            popup.setOnMenuItemClickListener { item ->
                android.util.Log.d("DroneFleet", "Menu item clicked: ${item.title} (${item.itemId})")
                when (item.itemId) {
                    R.id.sort_high_to_low -> {
                        android.util.Log.d("DroneFleet", "Setting sort: HighToLow")
                        viewModel.setSortOrder("HighToLow")
                        true
                    }
                    R.id.sort_low_to_high -> {
                        android.util.Log.d("DroneFleet", "Setting sort: LowToHigh")
                        viewModel.setSortOrder("LowToHigh")
                        true
                    }
                    else -> false
                }
            }
            popup.show()
        }
    }

    private fun setupSwipeRefresh() {
        binding.swipeRefresh.setOnRefreshListener {
            viewModel.refresh()
        }
    }

    private fun observeViewModel() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                // Observe filtered list
                launch {
                    viewModel.filteredDrones.collectLatest { list ->
                        adapter.submitList(list)
                        updateEmptyState(list)
                    }
                }

                // Observe dashboard statistics
                launch {
                    viewModel.dashboardStats.collectLatest { stats ->
                        binding.tvStatTotalCount.text = stats.total.toString()
                        binding.tvStatFlyingCount.text = stats.flying.toString()
                        binding.tvStatIdleCount.text = stats.idle.toString()
                        binding.tvStatChargingCount.text = stats.charging.toString()
                    }
                }

                // Observe refreshing state
                launch {
                    viewModel.isRefreshing.collectLatest { isRefreshing ->
                        binding.swipeRefresh.isRefreshing = isRefreshing
                    }
                }
            }
        }
    }

    private fun updateEmptyState(list: List<Drone>) {
        if (list.isEmpty()) {
            binding.layoutEmpty.visibility = View.VISIBLE
            binding.swipeRefresh.visibility = View.GONE
            
            // Customize error message depending on context
            val query = viewModel.searchQuery.value
            if (query.isNotEmpty()) {
                binding.tvEmptyMessage.text = getString(R.string.no_drones_found)
            } else {
                binding.tvEmptyMessage.text = getString(R.string.empty_list)
            }
        } else {
            binding.layoutEmpty.visibility = View.GONE
            binding.swipeRefresh.visibility = View.VISIBLE
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
