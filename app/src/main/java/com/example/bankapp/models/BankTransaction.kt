package com.example.bankapp.models

data class BankTransaction(
    val description : String,
    val category : String,
    val amount : Double,
    val time : String
)

val bankTransactions = listOf(
    BankTransaction("Pago supermercado", "Alimentos", 45.20, "10:15 AM"),
    BankTransaction("Gasolina", "Transporte", 30.00, "08:30 AM"),
    BankTransaction("Cine", "Entretenimiento", 12.50, "08:00 PM"),
    BankTransaction("Restaurante", "Comida", 28.75, "01:45 PM"),
    BankTransaction("Farmacia", "Salud", 15.90, "05:20 PM"),
    BankTransaction("Pago luz", "Servicios", 60.00, "09:00 AM"),
    BankTransaction("Suscripción Netflix", "Entretenimiento", 9.99, "09:00 PM"),
    BankTransaction("Taxi", "Transporte", 18.00, "11:10 AM"),
    BankTransaction("Compra ropa", "Compras", 80.00, "04:30 PM"),
    BankTransaction("Pago agua", "Servicios", 25.00, "08:00 AM"),
    BankTransaction("Libros", "Educación", 22.50, "02:00 PM"),
    BankTransaction("Café", "Comida", 4.20, "09:30 AM"),
    BankTransaction("Gimnasio", "Salud", 35.00, "06:00 PM"),
    BankTransaction("Donación", "Otros", 10.00, "12:00 PM"),
    BankTransaction("Pago internet", "Servicios", 40.00, "07:45 AM")
)
