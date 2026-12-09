package com.example.moments.core.extension

import java.text.NumberFormat
import java.util.Locale

fun Long.toRupiah():
    String = "Rp" + NumberFormat
        .getInstance(Locale("id", "ID"))
        .format(this)