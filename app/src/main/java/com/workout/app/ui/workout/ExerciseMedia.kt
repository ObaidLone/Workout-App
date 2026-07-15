package com.workout.app.ui.workout

import com.workout.app.R

object ExerciseMedia {
    fun drawableRes(exerciseId: Int): Int? = when (exerciseId) {
        1  -> R.drawable.ex_01_standard_push_up
        2  -> R.drawable.ex_02_wide_grip_push_up
        3  -> R.drawable.ex_03_diamond_push_up
        4  -> R.drawable.ex_04_superman_hold
        5  -> R.drawable.ex_05_isometric_wiper
        6  -> R.drawable.ex_06_reverse_snow_angels
        7  -> R.drawable.ex_07_bird_dog_crunches
        8  -> R.drawable.ex_08_wall_angels
        9  -> R.drawable.ex_09_plank
        10 -> R.drawable.ex_10_crunches
        11 -> R.drawable.ex_11_bicycle_crunches
        12 -> R.drawable.ex_12_leg_raises
        13 -> R.drawable.ex_13_russian_twists
        14 -> R.drawable.ex_14_mountain_climbers
        15 -> R.drawable.ex_15_flutter_kicks
        16 -> R.drawable.ex_16_plank_shoulder_taps
        17 -> R.drawable.ex_17_single_leg_glute_bridge
        18 -> R.drawable.ex_18_glute_bridges
        19 -> R.drawable.ex_19_fire_hydrants
        20 -> R.drawable.ex_20_squat_pulses
        21 -> R.drawable.ex_21_frog_pumps
        22 -> R.drawable.ex_22_lunges
        23 -> R.drawable.ex_23_wall_sit
        24 -> R.drawable.ex_24_squat_hold_with_pulses
        25 -> R.drawable.ex_25_basic_kegel
        26 -> R.drawable.ex_26_quick_flicks
        27 -> R.drawable.ex_27_long_holds
        29 -> R.drawable.ex_29_butterfly_beats
        30 -> R.drawable.ex_30_kneeling_raise_thrust
        31 -> R.drawable.ex_31_diamond_raise
        32 -> R.drawable.ex_32_plank_kegel
        33 -> R.drawable.ex_33_sit_butterfly
        else -> null
    }
}
