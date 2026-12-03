package com.workout.app.data.database

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import androidx.room.*
import androidx.sqlite.db.SupportSQLiteDatabase
import com.workout.app.data.dao.ExerciseDao
import com.workout.app.data.dao.WorkoutDao
import com.workout.app.data.model.Exercise
import com.workout.app.data.model.WorkoutSession
import com.workout.app.data.model.WorkoutSet

@Database(
    entities = [Exercise::class, WorkoutSession::class, WorkoutSet::class],
    version = 9,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun exerciseDao(): ExerciseDao
    abstract fun workoutDao(): WorkoutDao

    companion object {
        @Volatile private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val db = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "workout.db"
                ).fallbackToDestructiveMigration()
                .addCallback(object : Callback() {
                    override fun onOpen(db: SupportSQLiteDatabase) {
                        super.onOpen(db)
                        // Upsert on every open so new and edited exercises reach existing installs (the table holds no user data).
                        seedExercises().forEach { exercise ->
                            val values = ContentValues().apply {
                                put("id", exercise.id)
                                put("name", exercise.name)
                                put("category", exercise.category)
                                put("description", exercise.description)
                                put("targetMuscles", exercise.targetMuscles)
                                put("exerciseType", exercise.exerciseType)
                                put("defaultSets", exercise.defaultSets)
                                put("defaultReps", exercise.defaultReps)
                                put("defaultDurationSeconds", exercise.defaultDurationSeconds)
                                put("contractSeconds", exercise.contractSeconds)
                                put("releaseSeconds", exercise.releaseSeconds)
                                put("restBetweenSetsSeconds", exercise.restBetweenSetsSeconds)
                                put("tips", exercise.tips)
                            }
                            db.insert("exercises", SQLiteDatabase.CONFLICT_REPLACE, values)
                        }
                    }
                }).build()
                INSTANCE = db
                db
            }
        }

        private fun seedExercises(): List<Exercise> = listOf(

            // ── PUSH-UPS ──────────────────────────────────────────────

            Exercise(
                id = 1,
                name = "Standard Push-Up",
                category = "push_ups",
                description = "Start in a high plank with hands shoulder-width apart. Lower your chest to the floor keeping elbows at 45°, then push explosively back up to the start.",
                targetMuscles = "Chest, Shoulders, Triceps",
                exerciseType = "REPS",
                defaultSets = 3,
                defaultReps = 12,
                restBetweenSetsSeconds = 60,
                tips = "Keep your body in a straight line from head to heels. Don't let your hips sag or pike up."
            ),
            Exercise(
                id = 2,
                name = "Wide-Grip Push-Up",
                category = "push_ups",
                description = "Set up like a standard push-up but with hands wider than shoulder-width. Lower your chest toward the floor, feeling a deeper stretch across the chest, then press back up.",
                targetMuscles = "Chest (outer), Shoulders, Triceps",
                exerciseType = "REPS",
                defaultSets = 3,
                defaultReps = 12,
                restBetweenSetsSeconds = 60,
                tips = "Don't let elbows flare past 70° from your body. Control the descent for maximum chest activation."
            ),
            Exercise(
                id = 3,
                name = "Diamond Push-Up",
                category = "push_ups",
                description = "Place hands close together under your chest with index fingers and thumbs touching to form a diamond shape. Lower your chest to your hands, keeping elbows tight to your sides, then push back up.",
                targetMuscles = "Triceps, Inner Chest, Shoulders",
                exerciseType = "REPS",
                defaultSets = 3,
                defaultReps = 10,
                restBetweenSetsSeconds = 60,
                tips = "Keep elbows tracking straight back, not flaring out. This is the hardest push-up variation — slow the descent."
            ),

            // ── BACK & POSTURE ────────────────────────────────────────

            Exercise(
                id = 4,
                name = "Superman Hold",
                category = "back",
                description = "Lie face down with arms extended forward. Simultaneously lift your arms, chest, and legs off the floor. Hold at the top, then lower back down with control.",
                targetMuscles = "Lower Back, Glutes, Hamstrings",
                exerciseType = "TIMED",
                defaultSets = 3,
                defaultDurationSeconds = 30,
                restBetweenSetsSeconds = 45,
                tips = "Keep your neck neutral — look at the floor, not forward. Squeeze your glutes at the top of each hold."
            ),
            Exercise(
                id = 5,
                name = "Isometric Wiper",
                category = "core",
                description = "Hold a forearm plank position with feet together. Brace your core and obliques as if resisting a force trying to rotate your hips side to side. Hold the entire time without moving.",
                targetMuscles = "Core, Obliques, Lower Back",
                exerciseType = "TIMED",
                defaultSets = 3,
                defaultDurationSeconds = 30,
                restBetweenSetsSeconds = 45,
                tips = "Breathe steadily and brace like you're expecting a punch. Don't hold your breath."
            ),
            Exercise(
                id = 6,
                name = "Reverse Snow Angels",
                category = "back",
                description = "Lie face down with arms extended at your sides. Keeping arms just off the floor, sweep them in an arc above your head like a snow angel, then reverse back to start.",
                targetMuscles = "Upper Back, Rear Deltoids, Lower Traps",
                exerciseType = "REPS",
                defaultSets = 3,
                defaultReps = 12,
                restBetweenSetsSeconds = 45,
                tips = "Keep your arms as straight as possible and maintain them just off the floor throughout the entire movement."
            ),
            Exercise(
                id = 7,
                name = "Bird Dog Crunches",
                category = "back",
                description = "Start on all fours. Extend your right arm forward and left leg back simultaneously, then crunch them together under your body. Alternate sides each rep.",
                targetMuscles = "Core, Lower Back, Glutes",
                exerciseType = "REPS",
                defaultSets = 3,
                defaultReps = 10,
                restBetweenSetsSeconds = 45,
                tips = "Keep your hips level throughout — imagine balancing a glass of water on your lower back. Move slowly and controlled."
            ),
            Exercise(
                id = 8,
                name = "Wall Angels",
                category = "back",
                description = "Stand with your back flat against a wall, arms in a goalpost position (elbows at 90°). Slowly slide your arms up overhead while keeping your entire back, arms, and hands in contact with the wall, then lower back down.",
                targetMuscles = "Shoulders, Upper Back, Chest (stretch)",
                exerciseType = "REPS",
                defaultSets = 3,
                defaultReps = 12,
                restBetweenSetsSeconds = 45,
                tips = "If your lower back arches off the wall, engage your core more. Keep every contact point on the wall the entire time."
            ),

            // ── CORE & ABS ────────────────────────────────────────────

            Exercise(
                id = 9,
                name = "Plank",
                category = "core",
                description = "Hold a forearm plank with your body in a straight line from head to heels. Brace your core, squeeze your glutes, and breathe steadily for the full duration.",
                targetMuscles = "Core, Shoulders, Glutes",
                exerciseType = "TIMED",
                defaultSets = 3,
                defaultDurationSeconds = 45,
                restBetweenSetsSeconds = 60,
                tips = "Squeeze your glutes and brace your abs like you're bracing for a punch. Don't let your hips sag or pike."
            ),
            Exercise(
                id = 10,
                name = "Crunches",
                category = "abs",
                description = "Lie on your back with knees bent and feet flat. Place hands behind your head. Contract your abs to lift your shoulders off the floor, then lower back down with control.",
                targetMuscles = "Abs, Core",
                exerciseType = "REPS",
                defaultSets = 3,
                defaultReps = 15,
                restBetweenSetsSeconds = 45,
                tips = "Keep your lower back pressed to the floor throughout. Focus on the contraction — how high you come up matters less."
            ),
            Exercise(
                id = 11,
                name = "Bicycle Crunches",
                category = "abs",
                description = "Lie on your back with hands behind your head. Bring one knee toward your chest while rotating the opposite elbow to meet it, then alternate sides in a smooth cycling motion.",
                targetMuscles = "Abs, Obliques, Hip Flexors",
                exerciseType = "REPS",
                defaultSets = 3,
                defaultReps = 20,
                restBetweenSetsSeconds = 45,
                tips = "Slow and controlled beats fast and sloppy every time. Aim for full rotation with each rep."
            ),
            Exercise(
                id = 12,
                name = "Leg Raises",
                category = "abs",
                description = "Lie flat on your back with arms at your sides. Keeping legs straight, raise them to 90° then lower slowly back down, stopping just before they touch the floor.",
                targetMuscles = "Lower Abs, Hip Flexors, Core",
                exerciseType = "REPS",
                defaultSets = 3,
                defaultReps = 12,
                restBetweenSetsSeconds = 60,
                tips = "Press your lower back firmly into the floor throughout. If it lifts, bend your knees slightly until you build more strength."
            ),
            Exercise(
                id = 13,
                name = "Russian Twists",
                category = "abs",
                description = "Sit with knees bent and lean back slightly so your torso is at 45°. Rotate your torso from side to side, touching the floor next to your hip on each side.",
                targetMuscles = "Obliques, Core, Hip Flexors",
                exerciseType = "REPS",
                defaultSets = 3,
                defaultReps = 20,
                restBetweenSetsSeconds = 45,
                tips = "Keep your chest tall and spine long — don't round your back. Lift your feet off the floor to increase difficulty."
            ),
            Exercise(
                id = 14,
                name = "Mountain Climbers",
                category = "core",
                description = "Start in a high plank. Drive one knee toward your chest, then quickly switch legs in a running motion. Keep your core tight and hips level throughout.",
                targetMuscles = "Core, Shoulders, Hip Flexors, Glutes",
                exerciseType = "TIMED",
                defaultSets = 3,
                defaultDurationSeconds = 30,
                restBetweenSetsSeconds = 45,
                tips = "Keep your hips level and don't let them bounce up and down. Maintain a tight core for the full duration."
            ),
            Exercise(
                id = 15,
                name = "Flutter Kicks",
                category = "abs",
                description = "Lie on your back with hands under your hips. Lift both legs a few inches off the floor and alternate kicking them up and down in small, rapid movements.",
                targetMuscles = "Lower Abs, Hip Flexors, Core",
                exerciseType = "TIMED",
                defaultSets = 3,
                defaultDurationSeconds = 30,
                restBetweenSetsSeconds = 45,
                tips = "Keep legs low to maximize core engagement. Press your lower back into the floor and don't hold your breath."
            ),
            Exercise(
                id = 16,
                name = "Plank Shoulder Taps",
                category = "core",
                description = "Start in a high plank. Lift one hand and tap the opposite shoulder, then alternate. Resist the urge to rotate your hips — keep them as square to the floor as possible.",
                targetMuscles = "Core, Shoulders, Obliques",
                exerciseType = "REPS",
                defaultSets = 3,
                defaultReps = 20,
                restBetweenSetsSeconds = 45,
                tips = "Widen your feet slightly for more stability. The goal is zero hip rotation — go slow if needed to achieve this."
            ),

            // ── GLUTES & LOWER BODY ───────────────────────────────────

            Exercise(
                id = 17,
                name = "Single-Leg Glute Bridge",
                category = "lower_body",
                description = "Lie on your back with one knee bent and foot flat. Extend the other leg straight. Drive through your planted heel to lift your hips, squeezing your glute at the top, then lower. Complete all reps on one side before switching.",
                targetMuscles = "Glutes, Hamstrings, Core",
                exerciseType = "REPS",
                defaultSets = 3,
                defaultReps = 12,
                restBetweenSetsSeconds = 45,
                tips = "Keep your hips level — don't let the non-working side drop. Squeeze the working glute hard at the top."
            ),
            Exercise(
                id = 18,
                name = "Glute Bridges",
                category = "lower_body",
                description = "Lie on your back with knees bent and feet flat on the floor. Drive through your heels to lift your hips until your body forms a straight line from knees to shoulders. Squeeze at the top, then lower.",
                targetMuscles = "Glutes, Hamstrings, Lower Back",
                exerciseType = "REPS",
                defaultSets = 3,
                defaultReps = 15,
                restBetweenSetsSeconds = 45,
                tips = "Drive through your heels, not your toes. Squeeze your glutes hard at the top and hold for 1 second."
            ),
            Exercise(
                id = 19,
                name = "Fire Hydrants",
                category = "lower_body",
                description = "Start on all fours with knees hip-width apart. Keeping your knee bent at 90°, lift one knee out to the side as high as you can without rotating your torso. Lower back down and repeat.",
                targetMuscles = "Glutes, Hip Abductors",
                exerciseType = "REPS",
                defaultSets = 3,
                defaultReps = 15,
                restBetweenSetsSeconds = 45,
                tips = "Keep your core tight and don't rotate your torso as you lift. The movement should come entirely from the hip."
            ),
            Exercise(
                id = 20,
                name = "Squat Pulses",
                category = "lower_body",
                description = "Lower into a squat position until thighs are parallel to the floor. Stay in the lower half of the range and perform small, rapid up-and-down pulses for the full duration.",
                targetMuscles = "Quads, Glutes, Hamstrings",
                exerciseType = "TIMED",
                defaultSets = 3,
                defaultDurationSeconds = 30,
                restBetweenSetsSeconds = 45,
                tips = "Stay in the lower half of the squat range — resist coming back up to standing. Keep chest tall and knees tracking over toes."
            ),
            Exercise(
                id = 21,
                name = "Frog Pumps",
                category = "lower_body",
                description = "Lie on your back with the soles of your feet pressed together (butterfly position). Drive your hips up toward the ceiling, squeezing your glutes at the top, then lower back down and repeat.",
                targetMuscles = "Glutes, Inner Thighs",
                exerciseType = "REPS",
                defaultSets = 3,
                defaultReps = 20,
                restBetweenSetsSeconds = 45,
                tips = "Drive through your heels and squeeze your glutes at the top of each rep. The frog position increases glute activation."
            ),
            Exercise(
                id = 22,
                name = "Lunges",
                category = "lower_body",
                description = "Stand tall and step one foot forward. Lower your back knee toward the floor until both legs form 90° angles, then push through your front heel to return to standing. Alternate legs each rep.",
                targetMuscles = "Quads, Glutes, Hamstrings",
                exerciseType = "REPS",
                defaultSets = 3,
                defaultReps = 12,
                restBetweenSetsSeconds = 60,
                tips = "Keep your front knee directly above your front ankle — never past your toes. Take a long enough step forward."
            ),
            Exercise(
                id = 23,
                name = "Wall Sit",
                category = "lower_body",
                description = "Stand with your back flat against a wall. Slide down until your knees are at 90° and thighs are parallel to the floor — like sitting in an invisible chair. Hold for the full duration.",
                targetMuscles = "Quads, Glutes, Hamstrings, Calves",
                exerciseType = "TIMED",
                defaultSets = 3,
                defaultDurationSeconds = 45,
                restBetweenSetsSeconds = 60,
                tips = "Keep your back flat against the wall and don't rest your hands on your thighs. Keep weight in your heels."
            ),
            Exercise(
                id = 24,
                name = "Squat Hold with Pulses",
                category = "lower_body",
                description = "Descend into a squat and hold at the bottom. Add small upward pulses every few seconds while maintaining the hold position throughout the duration.",
                targetMuscles = "Quads, Glutes, Hamstrings",
                exerciseType = "TIMED",
                defaultSets = 3,
                defaultDurationSeconds = 30,
                restBetweenSetsSeconds = 45,
                tips = "Keep your chest up and weight in your heels. The isometric hold itself builds strength — the pulses add intensity."
            ),

            // ── KEGEL / PELVIC FLOOR ──────────────────────────────────

            Exercise(
                id = 25,
                name = "Basic Kegel",
                category = "kegel",
                description = "Squeeze your pelvic floor muscles (as if stopping the flow of urine), hold for 5 seconds, then fully and completely release for 5 seconds. The release is just as important as the squeeze.",
                targetMuscles = "Pelvic Floor",
                exerciseType = "CONTRACTION",
                defaultSets = 3,
                defaultReps = 10,
                contractSeconds = 5,
                releaseSeconds = 5,
                restBetweenSetsSeconds = 60,
                tips = "Don't hold your breath. Imagine lifting and squeezing inward, not bearing down. Keep your abs, glutes, and thighs relaxed."
            ),
            Exercise(
                id = 26,
                name = "Quick Flicks",
                category = "kegel",
                description = "Rapidly squeeze and release your pelvic floor muscles in sharp 1-second bursts. This trains the fast-twitch fibers responsible for quick stabilizing control.",
                targetMuscles = "Pelvic Floor",
                exerciseType = "CONTRACTION",
                defaultSets = 3,
                defaultReps = 15,
                contractSeconds = 1,
                releaseSeconds = 1,
                restBetweenSetsSeconds = 45,
                tips = "Each contraction should be a clear, crisp squeeze and a clear, full release. Quality over speed."
            ),
            Exercise(
                id = 27,
                name = "Long Holds",
                category = "kegel",
                description = "Squeeze your pelvic floor muscles and hold for a full 10 seconds, then take 10 seconds to slowly and completely release. Builds muscular endurance.",
                targetMuscles = "Pelvic Floor",
                exerciseType = "CONTRACTION",
                defaultSets = 3,
                defaultReps = 8,
                contractSeconds = 10,
                releaseSeconds = 10,
                restBetweenSetsSeconds = 90,
                tips = "Breathe normally throughout — don't hold your breath during the hold. The slow release is often the harder part."
            ),

            // ── INNER THIGHS ──────────────────────────────────────────

            Exercise(
                id = 29,
                name = "Butterfly Beats",
                category = "lower_body",
                description = "Sit on the floor with the soles of your feet pressed together and knees out to the sides. Rapidly flap your knees up and down like butterfly wings for the full duration, feeling your inner thighs working.",
                targetMuscles = "Inner Thighs, Hip Adductors, Groin",
                exerciseType = "TIMED",
                defaultSets = 3,
                defaultDurationSeconds = 30,
                restBetweenSetsSeconds = 45,
                tips = "Keep your spine tall and don't round your lower back. The faster the flaps, the more your adductors work."
            ),

            // ── DIAMOND ───────────────────────────────────────────────

            Exercise(
                id = 31,
                name = "Diamond Raise",
                category = "lower_body",
                description = "Lie on your back with the soles of your feet pressed together in a diamond shape. Drive your hips upward, squeezing your glutes and inner thighs at the top, then lower back down with control.",
                targetMuscles = "Glutes, Inner Thighs, Hip Adductors",
                exerciseType = "REPS",
                defaultSets = 3,
                defaultReps = 15,
                restBetweenSetsSeconds = 45,
                tips = "Keep the soles of your feet pressed together throughout. Squeeze your glutes hard at the top of each raise."
            ),

            // ── KEGEL COMBINATIONS ────────────────────────────────────

            Exercise(
                id = 32,
                name = "Plank Kegel",
                category = "kegel",
                description = "Hold a forearm plank position. While maintaining the plank, squeeze your pelvic floor muscles and hold for the contraction duration, then fully release before your next rep. Keep breathing throughout.",
                targetMuscles = "Pelvic Floor, Core, Shoulders",
                exerciseType = "CONTRACTION",
                defaultSets = 3,
                defaultReps = 10,
                contractSeconds = 5,
                releaseSeconds = 5,
                restBetweenSetsSeconds = 60,
                tips = "Don't hold your breath while squeezing — that's the biggest challenge of this exercise. Brace your core for the plank, then layer the pelvic squeeze on top."
            ),
            Exercise(
                id = 33,
                name = "Sit Butterfly",
                category = "lower_body",
                description = "Sit on the floor with the soles of your feet pressed together and knees dropped out to the sides. Hold this butterfly position, gently pressing your knees toward the floor and sitting tall for the full duration.",
                targetMuscles = "Inner Thighs, Hip Adductors, Groin, Hips",
                exerciseType = "TIMED",
                defaultSets = 3,
                defaultDurationSeconds = 30,
                restBetweenSetsSeconds = 30,
                tips = "Don't force your knees down — use gentle gravity. Sit tall with a long spine rather than rounding your lower back."
            ),

            // ── KEGEL MOVEMENT ────────────────────────────────────────

            Exercise(
                id = 30,
                name = "Kneeling Raise Thrust",
                category = "kegel",
                description = "Start in a kneeling position. Raise your hips and thrust forward while simultaneously engaging your pelvic floor muscles. Lower back to the start with a controlled release.",
                targetMuscles = "Pelvic Floor, Glutes, Hip Flexors",
                exerciseType = "CONTRACTION",
                defaultSets = 3,
                defaultReps = 10,
                contractSeconds = 3,
                releaseSeconds = 3,
                restBetweenSetsSeconds = 60,
                tips = "Squeeze your pelvic floor at the top of each thrust. Keep your core braced throughout the movement."
            ),

            // ── BACK STRETCHES ────────────────────────────────────────

            Exercise(
                id = 34,
                name = "Cat-Cow",
                category = "back_stretch",
                description = "Start on all fours with wrists under shoulders and knees under hips. Inhale as you drop your belly and lift your chest and tailbone (cow), then exhale as you round your spine toward the ceiling and tuck your chin (cat). Flow slowly between the two.",
                targetMuscles = "Spine, Lower Back, Upper Back, Neck",
                exerciseType = "TIMED",
                defaultSets = 2,
                defaultDurationSeconds = 45,
                restBetweenSetsSeconds = 15,
                tips = "Move with your breath — one full breath per cat-cow cycle. Let the movement start from your pelvis and ripple up the spine."
            ),
            Exercise(
                id = 35,
                name = "Child's Pose",
                category = "back_stretch",
                description = "Kneel with big toes touching and knees apart. Sit your hips back toward your heels and walk your hands forward, lowering your chest toward the floor. Rest your forehead down and breathe into your back.",
                targetMuscles = "Lower Back, Lats, Hips",
                exerciseType = "TIMED",
                defaultSets = 2,
                defaultDurationSeconds = 45,
                restBetweenSetsSeconds = 15,
                tips = "Reach your fingertips forward while sinking your hips back to lengthen the whole spine. Breathe deeply into your lower ribs."
            ),
            Exercise(
                id = 36,
                name = "Cobra Stretch",
                category = "back_stretch",
                description = "Lie face down with hands under your shoulders. Press through your palms to gently lift your chest off the floor, keeping your hips grounded and elbows slightly bent. Hold and breathe.",
                targetMuscles = "Lower Back, Abs, Chest",
                exerciseType = "TIMED",
                defaultSets = 2,
                defaultDurationSeconds = 30,
                restBetweenSetsSeconds = 15,
                tips = "Only rise as high as is comfortable — no pinching in the lower back. Keep your shoulders down away from your ears."
            ),
            Exercise(
                id = 37,
                name = "Knee-to-Chest Stretch",
                category = "back_stretch",
                description = "Lie on your back with legs extended. Draw one knee into your chest, clasping your hands around your shin, while the other leg stays straight on the floor. Hold and breathe. Do the first set on the left, the second on the right.",
                targetMuscles = "Lower Back, Glutes",
                exerciseType = "TIMED",
                defaultSets = 2,
                defaultDurationSeconds = 30,
                restBetweenSetsSeconds = 15,
                tips = "Keep your head and shoulders relaxed on the floor and the straight leg pressing gently down. Pull the knee in a little deeper with each exhale."
            ),
            Exercise(
                id = 38,
                name = "Supine Spinal Twist",
                category = "back_stretch",
                description = "Lie on your back with arms out in a T. Bend one knee and let it fall across your body toward the floor while turning your head the opposite way. Do the first set on the left, the second on the right.",
                targetMuscles = "Lower Back, Obliques, Glutes",
                exerciseType = "TIMED",
                defaultSets = 2,
                defaultDurationSeconds = 30,
                restBetweenSetsSeconds = 10,
                tips = "Keep both shoulders on the floor — it's fine if the knee doesn't reach the ground. Relax deeper with every exhale."
            ),
            Exercise(
                id = 39,
                name = "Thread the Needle",
                category = "back_stretch",
                description = "Start on all fours. Slide one arm under your body along the floor, palm up, lowering that shoulder and the side of your head to the mat. Hold, then return. Do the first set on the left, the second on the right.",
                targetMuscles = "Upper Back, Shoulders, Neck",
                exerciseType = "TIMED",
                defaultSets = 2,
                defaultDurationSeconds = 30,
                restBetweenSetsSeconds = 10,
                tips = "Keep your hips stacked over your knees so the twist comes from your upper back. Press the top hand into the floor to deepen it."
            ),
            Exercise(
                id = 40,
                name = "Camel Pose",
                category = "back_stretch",
                description = "Kneel with knees hip-width apart and hands on your lower back. Push your hips forward and lift your chest as you arch back, reaching your hands to your heels if you can. Hold, then come up slowly, chest first.",
                targetMuscles = "Spine, Chest, Hip Flexors, Abs",
                exerciseType = "TIMED",
                defaultSets = 2,
                defaultDurationSeconds = 20,
                restBetweenSetsSeconds = 20,
                tips = "Keep your hips stacked over your knees. If your heels are out of reach, keep your hands on your lower back. Skip it if you have lower back pain."
            ),
            Exercise(
                id = 41,
                name = "Plow Pose",
                category = "back_stretch",
                description = "Lie on your back with arms by your sides. Lift your legs and hips overhead and lower your toes to the floor behind your head, supporting your back with your hands if needed. Hold, then roll down slowly one vertebra at a time.",
                targetMuscles = "Spine, Hamstrings, Shoulders, Neck",
                exerciseType = "TIMED",
                defaultSets = 2,
                defaultDurationSeconds = 20,
                restBetweenSetsSeconds = 20,
                tips = "Never turn your head while in the pose. If your toes don't reach the floor, keep your hands on your back. Skip it if you have neck problems."
            ),
            Exercise(
                id = 42,
                name = "Shoulder Stand",
                category = "back_stretch",
                description = "Lie on your back with a folded blanket under your shoulders. Lift your legs and hips toward the ceiling and support your back with your hands, elbows on the floor, until your body is a straight vertical line. Hold, then lower slowly.",
                targetMuscles = "Shoulders, Upper Back, Core, Neck",
                exerciseType = "TIMED",
                defaultSets = 2,
                defaultDurationSeconds = 30,
                restBetweenSetsSeconds = 20,
                tips = "Weight goes on your shoulders, not your neck — the blanket helps. Never turn your head. Skip it if you have neck problems or high blood pressure."
            ),
            Exercise(
                id = 43,
                name = "Wide-Legged Forward Bend",
                category = "back_stretch",
                description = "Stand with feet wide apart and parallel. Hinge forward from your hips with a long spine and place your hands on the floor, walking them back between your feet as you lower the crown of your head toward the mat. Hold and breathe.",
                targetMuscles = "Hamstrings, Inner Thighs, Spine",
                exerciseType = "TIMED",
                defaultSets = 2,
                defaultDurationSeconds = 30,
                restBetweenSetsSeconds = 15,
                tips = "Bend your knees slightly if your hamstrings are tight — the head doesn't need to touch the floor. Come up slowly to avoid dizziness."
            ),
            Exercise(
                id = 44,
                name = "Reclined Hero Pose",
                category = "back_stretch",
                description = "Kneel and sit between your heels with your feet beside your hips. Lean back onto your hands, then your forearms, and lie all the way down if comfortable. Hold, then come up using your hands.",
                targetMuscles = "Quads, Hip Flexors, Abs, Lower Back",
                exerciseType = "TIMED",
                defaultSets = 2,
                defaultDurationSeconds = 30,
                restBetweenSetsSeconds = 15,
                tips = "Keep your knees together and stop at your forearms if you feel strain. Skip it if you have knee pain."
            )
        )
    }
}
