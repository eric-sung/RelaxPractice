package com.relaxpractice.constants

object AppConstants {
    // Breathing exercise constants
    const val MAX_BREATHING_CYCLES = 50
    const val INHALE_DURATION = 4000
    const val HOLD_DURATION = 2000
    const val EXHALE_DURATION = 6000
    const val COUNTDOWN_INHALE = 4
    const val COUNTDOWN_HOLD = 2
    const val COUNTDOWN_EXHALE = 6

    // Validation constants
    const val MIN_SLEEP_HOURS = 0f
    const val MAX_SLEEP_HOURS = 24f
    const val MIN_CAFFEINE_INTAKE = 0
    const val MIN_INTENSITY = 1
    const val MAX_INTENSITY = 10
    const val MIN_STRESS_LEVEL = 0
    const val MAX_STRESS_LEVEL = 10

    // Duration mapping constants
    const val DURATION_UNDER_5_MIN = 3
    const val DURATION_5_TO_15_MIN = 10
    const val DURATION_15_TO_30_MIN = 22
    const val DURATION_30_TO_60_MIN = 45
    const val DURATION_1_TO_2_HOURS = 90
    const val DURATION_2_TO_4_HOURS = 180
    const val DURATION_OVER_4_HOURS = 240
}
