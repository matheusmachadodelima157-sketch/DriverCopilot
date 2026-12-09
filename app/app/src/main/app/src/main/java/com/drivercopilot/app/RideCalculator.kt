package com.drivercopilot.app

data class RideDecision(
    val netProfit: Double,
    val status: String
)

data class BankSplit(
    val installment: Double,
    val insuranceAndMaint: Double,
    val fuelReserve: Double,
    val freeProfit: Double
)

object RideCalculator {
    fun evaluateRide(
        fare: Double,
        kmTotal: Double,
        costPerKm: Double,
        minProfitPerKm: Double = 0.60
    ): RideDecision {
        if (kmTotal <= 0.0) return RideDecision(0.0, "ANALISAR")
        val tripCost = kmTotal * costPerKm
        val netProfit = fare - tripCost
        val profitPerKm = netProfit / kmTotal

        val status = when {
            netProfit > 0 && profitPerKm >= minProfitPerKm -> "ACEITA"
            netProfit > 0 -> "ANALISAR"
            else -> "RECUSA"
        }
        return RideDecision(netProfit = netProfit, status = status)
    }

    fun splitDailyNet(netAfterExpenses: Double): BankSplit {
        val safeNet = if (netAfterExpenses > 0.0) netAfterExpenses else 0.0
        return BankSplit(
            installment = safeNet * 0.30,
            insuranceAndMaint = safeNet * 0.15,
            fuelReserve = safeNet * 0.25,
            freeProfit = safeNet * 0.30
        )
    }
}
