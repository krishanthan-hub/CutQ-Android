package com.cutq.lk.data.model

object SaloonData {

    val saloons = listOf(

        // ── SALOON 1: Saloon Mirror ──
        Saloon(
            id = "saloon_mirror",
            name = "Saloon Mirror",
            address = "15/A Kawdana Rd, Dehiwala",
            city = "Dehiwala",
            phone = "+94715394410",
            rating = 4.0,
            openTime = "10:00 AM",
            closeTime = "10:00 PM",
            isOpen = true,
            distance = "1.2 km",
            priceFrom = "LKR 300",
            lat = 6.8464,
            lng = 79.8708,
            services = listOf(
                Service("sm_s1", "Hair Cut", 30, 300, "Hair Cut"),
                Service("sm_s2", "Shaving", 20, 200, "Shaving"),
                Service("sm_s3", "Massage", 45, 500, "Massage"),
                Service("sm_s4", "Wedding Makeover", 120, 5000, "Special")
            ),
            serviceCategories = listOf(
                ServiceCategory(
                    id = "sm_cat1",
                    name = "Hair Cut",
                    services = listOf(
                        Service("sm_s1", "Hair Cut", 30, 300),
                        Service("sm_s2", "Shaving", 20, 200)
                    )
                ),
                ServiceCategory(
                    id = "sm_cat2",
                    name = "Massage",
                    services = listOf(
                        Service("sm_s3", "Massage", 45, 500)
                    )
                ),
                ServiceCategory(
                    id = "sm_cat3",
                    name = "Special",
                    services = listOf(
                        Service("sm_s4", "Wedding Makeover", 120, 5000)
                    )
                )
            )
        ),

        // ── SALOON 2: Paul Saloon ──
        Saloon(
            id = "paul_saloon",
            name = "Paul Saloon",
            address = "257d Galle Rd, Colombo 06",
            city = "Colombo",
            phone = "+94757221450",
            rating = 4.3,
            openTime = "08:30 AM",
            closeTime = "08:30 PM",
            isOpen = true,
            distance = "3.5 km",
            priceFrom = "LKR 400",
            lat = 6.8740368,
            lng = 79.8615638,
            services = listOf(
                Service("ps_s1", "Hair Cut", 30, 600, "Hair Cut"),
                Service("ps_s2", "Outline", 20, 400, "Hair Cut"),
                Service("ps_s3", "Hair Wash", 20, 400, "Hair Cut"),
                Service("ps_s4", "Hair Straightening", 60, 500, "Hair Cut"),
                Service("ps_s5", "Beard Cut", 20, 500, "Beard Shaving"),
                Service("ps_s6", "Beard Trimming", 20, 400, "Beard Shaving"),
                Service("ps_s7", "Clean Shaving", 15, 400, "Beard Shaving"),
                Service("ps_s8", "Black Hena", 45, 900, "Hair Color"),
                Service("ps_s9", "Black Dye", 45, 1000, "Hair Color"),
                Service("ps_s10", "Cologne Massage", 30, 500, "Massage"),
                Service("ps_s11", "Tonic Massage", 30, 600, "Massage"),
                Service("ps_s12", "Axe Oil Massage", 30, 600, "Massage"),
                Service("ps_s13", "Oil Massage", 30, 500, "Massage"),
                Service("ps_s14", "Vitamin E Massage", 30, 600, "Massage"),
                Service("ps_s15", "Face Massage", 30, 500, "Massage"),
                Service("ps_s16", "Clean Up", 45, 1000, "Facial"),
                Service("ps_s17", "Dust Clean", 30, 500, "Facial"),
                Service("ps_s18", "Scrub", 30, 500, "Facial"),
                Service("ps_s19", "Facial", 60, 2500, "Facial"),
                Service("ps_s20", "Gold Facial", 90, 6000, "Facial")
            ),
            serviceCategories = listOf(
                ServiceCategory(
                    id = "ps_cat1",
                    name = "✂Hair Cut",
                    services = listOf(
                        Service("ps_s1", "Hair Cut", 30, 600),
                        Service("ps_s2", "Outline", 20, 400),
                        Service("ps_s3", "Hair Wash", 20, 400),
                        Service("ps_s4", "Hair Straightening", 60, 500)
                    )
                ),
                ServiceCategory(
                    id = "ps_cat2",
                    name = "Beard Shaving",
                    services = listOf(
                        Service("ps_s5", "Beard Cut", 20, 500),
                        Service("ps_s6", "Beard Trimming", 20, 400),
                        Service("ps_s7", "Clean Shaving", 15, 400)
                    )
                ),
                ServiceCategory(
                    id = "ps_cat3",
                    name = "Hair Color",
                    services = listOf(
                        Service("ps_s8", "Black Hena", 45, 900),
                        Service("ps_s9", "Black Dye", 45, 1000)
                    )
                ),
                ServiceCategory(
                    id = "ps_cat4",
                    name = "Massage",
                    services = listOf(
                        Service("ps_s10", "Cologne Massage", 30, 500),
                        Service("ps_s11", "Tonic Massage", 30, 600),
                        Service("ps_s12", "Axe Oil Massage", 30, 600),
                        Service("ps_s13", "Oil Massage", 30, 500),
                        Service("ps_s14", "Vitamin E Massage", 30, 600),
                        Service("ps_s15", "Face Massage", 30, 500)
                    )
                ),
                ServiceCategory(
                    id = "ps_cat5",
                    name = "Facial",
                    services = listOf(
                        Service("ps_s16", "Clean Up", 45, 1000),
                        Service("ps_s17", "Dust Clean", 30, 500),
                        Service("ps_s18", "Scrub", 30, 500),
                        Service("ps_s19", "Facial", 60, 2500),
                        Service("ps_s20", "Gold Facial", 90, 6000)
                    )
                )
            )
        )
    )

    fun getSaloonById(id: String): Saloon? =
        saloons.find { it.id == id }

    fun getSaloonsByCity(city: String): List<Saloon> =
        saloons.filter { it.city == city }

    fun getOpenSaloons(): List<Saloon> =
        saloons.filter { it.isOpen }
}