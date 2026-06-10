package br.com.apprh.domain.model

import java.time.LocalTime

data class ShuttleStop(
    val id: String,
    val referencePoint: String,  // Ponto / Referência
    val neighborhood: String,    // Bairro
    val city: String,            // Cidade
    val scheduledTime: LocalTime,
    val isUserStop: Boolean = false,
    val isDestination: Boolean = false
)

data class ShuttleRoute(
    val id: String,
    val lineName: String,
    val lineCode: String,
    val driverName: String,
    val vehiclePlate: String,
    val vehicleType: String,     // "Táxi" ou "Ônibus"
    val capacity: Int,
    val occupancy: Int,
    val shift: String,           // Ex: "07:00 às 15:00 / Sexta"
    val stops: List<ShuttleStop>
)

enum class ShuttleStatus {
    IN_TRANSIT_TO_USER,
    AT_USER_STOP,
    CHECKED_IN,
    COMPLETED
}

data class ShuttleSchedule(
    val lineCode: String,
    val departureTime: LocalTime,
    val isReturn: Boolean
)
