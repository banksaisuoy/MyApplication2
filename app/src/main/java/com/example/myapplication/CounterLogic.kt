package com.example.myapplication

class CounterLogic {
    private var count = 0

    fun increment(): Int {
        count++
        return count
    }

    fun getCount(): Int {
        return count
    }
}
