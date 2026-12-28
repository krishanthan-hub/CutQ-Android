package com.cutq.lk.data.model

data class Saloon(
    val id: String = "",
    val name: String = "",
    val address: String = "",
    val city: String = "",
    val phone: String = "",
    val rating: Double = 0.0,
    val openTime: String = "",
    val closeTime: String = "",
    val isOpen: Boolean = false,
    val distance: String = "",
    val priceFrom: String = "",
    val services: List<Service> = emptyList(),
    val serviceCategories: List<ServiceCategory> = emptyList(),
    val lat: Double = 0.0,
    val lng: Double = 0.0,
    val bannerResName: String = ""
)