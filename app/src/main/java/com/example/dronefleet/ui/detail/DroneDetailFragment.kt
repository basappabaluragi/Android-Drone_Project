package com.example.dronefleet.ui.detail

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.example.dronefleet.DroneApplication
import com.example.dronefleet.data.model.Drone
import com.example.dronefleet.utils.DroneUtils

class DroneDetailFragment : Fragment() {

    private val viewModel: DroneDetailViewModel by viewModels {
        DroneDetailViewModelFactory((requireActivity().application as DroneApplication).repository)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return ComposeView(requireContext()).apply {
            setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed)
            setContent {
                MaterialTheme(
                    colorScheme = lightColorScheme(
                        primary = Color(0xFF6200EE),
                        background = Color(0xFFF5F7FB),
                        surface = Color(0xFFFFFFFF),
                        onBackground = Color(0xFF1A1C1E),
                        onSurface = Color(0xFF1A1C1E)
                    )
                ) {
                    DroneDetailScreen(
                        viewModel = viewModel,
                        onBackClick = { findNavController().popBackStack() }
                    )
                }
            }
        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val droneId = arguments?.getString("droneId").orEmpty()
        viewModel.loadDrone(droneId)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DroneDetailScreen(
    viewModel: DroneDetailViewModel,
    onBackClick: () -> Unit
) {
    val droneState by viewModel.drone.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Drone Details",
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp,
                        color = Color(0xFF1A1C1E)
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            painter = painterResource(id = android.R.drawable.ic_menu_revert),
                            contentDescription = "Back",
                            tint = Color(0xFF1A1C1E)
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFFF5F7FB)
                )
            )
        },
        containerColor = Color(0xFFF5F7FB)
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            val drone = droneState
            if (drone == null) {
                CircularProgressIndicator(
                    modifier = Modifier.align(Alignment.Center),
                    color = Color(0xFF6200EE)
                )
            } else {
                AnimatedVisibility(
                    visible = true,
                    enter = fadeIn() + slideInVertically(initialOffsetY = { 40 })
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .verticalScroll(rememberScrollState())
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        HeroCard(drone)
                        SpecsCard(drone)
                    }
                }
            }
        }
    }
}

@Composable
fun HeroCard(drone: Drone) {
    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, Color(0xFFE0E4EC), RoundedCornerShape(20.dp))
    ) {
        Column(
            modifier = Modifier.padding(20.dp)
        ) {
            Text(
                text = drone.droneName,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1A1C1E)
            )
            Text(
                text = "Drone ID: ${drone.droneId}",
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF6200EE),
                modifier = Modifier.padding(top = 4.dp)
            )

            HorizontalDivider(
                color = Color(0xFFE0E4EC),
                modifier = Modifier.padding(vertical = 16.dp)
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "Status",
                        fontSize = 12.sp,
                        color = Color(0xFF5F6368)
                    )
                    
                    val (statusBg, statusText) = when (drone.status.lowercase()) {
                        "flying" -> Pair(Color(0xFFE8F5E9), Color(0xFF4CAF50))
                        "idle" -> Pair(Color(0xFFF5F5F5), Color(0xFF9E9E9E))
                        "charging" -> Pair(Color(0xFFFFF8E1), Color(0xFFFFB300))
                        else -> Pair(Color(0xFFF5F5F5), Color(0xFF9E9E9E))
                    }

                    Box(
                        modifier = Modifier
                            .padding(top = 4.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(statusBg)
                            .padding(horizontal = 12.dp, vertical = 4.dp)
                    ) {
                        Text(
                            text = drone.status,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = statusText
                        )
                    }
                }

                Column(horizontalAlignment = Alignment.End) {
                    Text(
                        text = "Battery",
                        fontSize = 12.sp,
                        color = Color(0xFF5F6368)
                    )

                    val batteryStateText = DroneUtils.getBatteryStatusLabel(drone.battery)
                    val batteryColor = when (batteryStateText) {
                        "Healthy" -> Color(0xFF2E7D32)
                        "Warning" -> Color(0xFFEF6C00)
                        "Critical" -> Color(0xFFC62828)
                        else -> Color(0xFF2E7D32)
                    }

                    Text(
                        text = "${drone.battery}% ($batteryStateText)",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = batteryColor,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                    
                    Spacer(modifier = Modifier.height(4.dp))
                    LinearProgressIndicator(
                        progress = { drone.battery / 100f },
                        color = batteryColor,
                        trackColor = Color(0xFFE0E0E0),
                        modifier = Modifier
                            .width(80.dp)
                            .height(6.dp)
                            .clip(RoundedCornerShape(3.dp))
                    )
                }
            }
        }
    }
}

@Composable
fun SpecsCard(drone: Drone) {
    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, Color(0xFFE0E4EC), RoundedCornerShape(20.dp))
    ) {
        Column(
            modifier = Modifier.padding(20.dp)
        ) {
            SpecRow(
                iconId = android.R.drawable.ic_menu_myplaces,
                label = "Location",
                value = drone.location
            )
            HorizontalDivider(color = Color(0xFFE0E4EC), modifier = Modifier.padding(vertical = 12.dp))
            
            SpecRow(
                iconId = android.R.drawable.ic_menu_compass,
                label = "Speed",
                value = DroneUtils.formatSpeed(drone.speed)
            )
            HorizontalDivider(color = Color(0xFFE0E4EC), modifier = Modifier.padding(vertical = 12.dp))
            
            SpecRow(
                iconId = android.R.drawable.ic_menu_sort_by_size,
                label = "Altitude",
                value = DroneUtils.formatAltitude(drone.altitude)
            )
            HorizontalDivider(color = Color(0xFFE0E4EC), modifier = Modifier.padding(vertical = 12.dp))
            
            SpecRow(
                iconId = android.R.drawable.ic_menu_recent_history,
                label = "Last Updated",
                value = DroneUtils.formatLastUpdated(drone.lastUpdated)
            )
        }
    }
}

@Composable
fun SpecRow(iconId: Int, label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            painter = painterResource(id = iconId),
            contentDescription = label,
            tint = Color(0xFF6200EE),
            modifier = Modifier.size(24.dp)
        )
        Column(
            modifier = Modifier
                .padding(start = 16.dp)
                .weight(1f)
        ) {
            Text(
                text = label,
                fontSize = 12.sp,
                color = Color(0xFF5F6368)
            )
            Text(
                text = value,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1A1C1E)
            )
        }
    }
}
