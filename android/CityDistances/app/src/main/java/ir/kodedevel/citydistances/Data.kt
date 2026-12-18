package ir.kodedevel.citydistances

//Qom, Hamadan, Tehran, Shiraz
private val arak = arrayOf(0, 132, 191, 282, 681)
//Arak, Hamedan, Tehran, Shiraz
private val qom = arrayOf(132, 0, 298, 149, 705)
//Arak, Qom, Tehran, Shiraz
private val hamadan = arrayOf(191, 298, 0, 318, 881)
//Arak, Qom, Hamedan, Shiraz
private val tehran = arrayOf(282, 149, 318, 0, 844)
//Arak, Qom, Hamedan, Tehran
private val shiraz = arrayOf(681, 705, 881, 844, 0)

val distances = arrayOf(arak, qom, hamadan, tehran, shiraz)

val cities = arrayOf("Arak", "Qom", "Hamadan", "Tehran", "Shiraz")
