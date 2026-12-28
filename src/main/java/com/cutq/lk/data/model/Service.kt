package com.cutq.lk.data.model

data class Service(
    val id: String = "",
    val name: String = "",
    val duration: Int = 0,
    val price: Int = 0,
    val category: String = ""
)

data class ServiceCategory(
    val id: String = "",
    val name: String = "",
    val services: List<Service> = emptyList()
)