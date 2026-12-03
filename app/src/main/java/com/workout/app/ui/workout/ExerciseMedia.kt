package com.workout.app.ui.workout

import com.workout.app.R

// How to add or replace an exercise picture:
//  1. Supported formats: .jpg, .png, .webp, .gif (animated GIF/WebP play). Video (.mp4) is not supported.
//  2. Name it ex_<id>_<name> using only lowercase letters, digits and "_" (e.g. ex_25_basic_kegel.gif)
//     and copy it into app/src/main/res/drawable/.
//  3. Replacing: delete the old file with the same name first (e.g. ex_25_basic_kegel.xml), because two
//     files with the same name and different extensions fail the build. Nothing below needs to change.
//  4. New exercise: add a line "<id> -> R.drawable.<file name without extension>" below.
// Still simple placeholder drawings (.xml): 24 Squat Hold with Pulses, 25 Basic Kegel, 26 Quick Flicks, 27 Long Holds.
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
        34 -> R.drawable.ex_34_cat_cow
        35 -> R.drawable.ex_35_childs_pose
        36 -> R.drawable.ex_36_cobra_stretch
        37 -> R.drawable.ex_37_knee_to_chest
        38 -> R.drawable.ex_38_supine_spinal_twist
        39 -> R.drawable.ex_39_thread_the_needle
        40 -> R.drawable.ex_40_camel_pose
        41 -> R.drawable.ex_41_plow_pose
        42 -> R.drawable.ex_42_shoulder_stand
        43 -> R.drawable.ex_43_wide_leg_forward_bend
        44 -> R.drawable.ex_44_reclined_hero_pose
        else -> null
    }
}
