package br.com.apprh.presentation.screens.fretado

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import br.com.apprh.domain.model.*
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.time.LocalTime
import javax.inject.Inject

data class FretadoUiState(
    val route: ShuttleRoute,
    val status: ShuttleStatus,
    val etaMinutes: Int,
    val isCheckedIn: Boolean,
    val schedules: List<ShuttleSchedule>
)

@HiltViewModel
class FretadoViewModel @Inject constructor() : ViewModel() {

    // Rota real baseada no formato do documento Grupo Multi / Industrial
    private val mockRoute = ShuttleRoute(
        id = "route_extrema01",
        lineName = "Extrema 01",
        lineCode = "EX01",
        driverName = "Carlos Eduardo Santos",
        vehiclePlate = "BWK-4521",
        vehicleType = "Táxi",
        capacity = 3,
        occupancy = 2,
        shift = "07:00 às 15:00 / Sexta",
        stops = listOf(
            ShuttleStop(
                id = "s1",
                referencePoint = "Restaurante Caipira — Ponto de Ônibus",
                neighborhood = "Centro",
                city = "Extrema, MG",
                scheduledTime = LocalTime.of(5, 50)
            ),
            ShuttleStop(
                id = "s2",
                referencePoint = "Praça do Godoi",
                neighborhood = "Godoy",
                city = "Extrema, MG",
                scheduledTime = LocalTime.of(6, 9),
                isUserStop = true
            ),
            ShuttleStop(
                id = "s3",
                referencePoint = "Saída do Posto Faisão",
                neighborhood = "Fernão Dias",
                city = "Extrema, MG",
                scheduledTime = LocalTime.of(6, 20)
            ),
            ShuttleStop(
                id = "s4",
                referencePoint = "Portaria Principal",
                neighborhood = "Industrial",
                city = "Extrema, MG",
                scheduledTime = LocalTime.of(6, 30),
                isDestination = true
            )
        )
    )

    private val mockSchedules = listOf(
        ShuttleSchedule("EX01", LocalTime.of(5, 50), false),
        ShuttleSchedule("EX01", LocalTime.of(15, 30), true)
    )

    private val _state = MutableStateFlow(
        FretadoUiState(
            route = mockRoute,
            status = ShuttleStatus.IN_TRANSIT_TO_USER,
            etaMinutes = 6,
            isCheckedIn = false,
            schedules = mockSchedules
        )
    )
    val state: StateFlow<FretadoUiState> = _state.asStateFlow()

    init {
        viewModelScope.launch {
            while (true) {
                delay(5_000L)
                val s = _state.value
                if (s.status == ShuttleStatus.IN_TRANSIT_TO_USER) {
                    val newEta = s.etaMinutes - 1
                    if (newEta <= 0) {
                        _state.update { it.copy(status = ShuttleStatus.AT_USER_STOP, etaMinutes = 0) }
                    } else {
                        _state.update { it.copy(etaMinutes = newEta) }
                    }
                }
            }
        }
    }

    fun onCheckIn() {
        _state.update { it.copy(isCheckedIn = true, status = ShuttleStatus.CHECKED_IN) }
    }
}
