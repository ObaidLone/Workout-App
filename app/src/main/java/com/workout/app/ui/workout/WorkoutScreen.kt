package com.workout.app.ui.workout

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.workout.app.ui.home.toTimeString
import com.workout.app.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExerciseDetailScreen(
    exerciseId: Int,
    onBack: () -> Unit,
    onNext: (() -> Unit)? = null
) {
    val app = LocalContext.current.applicationContext as android.app.Application
    val vm: WorkoutViewModel = viewModel(factory = WorkoutViewModel.factory(app, exerciseId))
    val state by vm.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(state.isFinished) {
        if (state.isFinished) {
            onNext?.invoke() ?: onBack()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(state.exercise?.name ?: "Loading…", maxLines = 1) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.Close, "Back")
                    }
                },
                actions = {
                    if (state.hasStarted) {
                        Text(
                            state.sessionDurationSeconds.toTimeString(),
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                            modifier = Modifier.padding(end = 16.dp)
                        )
                    }
                }
            )
        }
    ) { padding ->
        if (!state.hasStarted) {
            IdleContent(
                state = state,
                exerciseId = exerciseId,
                onStart = vm::onStart,
                onBack = onBack,
                onNext = onNext,
                modifier = Modifier.padding(padding)
            )
        } else {
            ActiveContent(
                state = state,
                vm = vm,
                modifier = Modifier.padding(padding)
            )
        }
    }
}

// ── Idle screen: video placeholder + info + Start button ──────────
@Composable
private fun IdleContent(
    state: WorkoutUiState,
    exerciseId: Int,
    onStart: () -> Unit,
    onBack: () -> Unit,
    onNext: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val exercise = state.exercise
    val drawableRes = ExerciseMedia.drawableRes(exerciseId)

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp, vertical = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Exercise image / GIF
        val imageLoader = (LocalContext.current.applicationContext as com.workout.app.WorkoutApp).gifImageLoader

        if (drawableRes != null) {
            AsyncImage(
                model = drawableRes,
                imageLoader = imageLoader,
                contentDescription = exercise?.name,
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(210.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(MaterialTheme.colorScheme.surfaceVariant)
            )
        } else {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(210.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(WorkoutPurple.copy(alpha = 0.07f))
                    .border(1.dp, WorkoutPurple.copy(alpha = 0.18f), RoundedCornerShape(16.dp)),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(
                        Icons.Default.PlayArrow,
                        null,
                        tint = WorkoutPurple.copy(alpha = 0.45f),
                        modifier = Modifier.size(64.dp)
                    )
                    Spacer(Modifier.height(6.dp))
                    Text(
                        "Video coming soon",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.38f)
                    )
                }
            }
        }

        Spacer(Modifier.height(20.dp))

        if (exercise != null) {
            // Description
            Text(
                exercise.description,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.75f),
                textAlign = TextAlign.Center
            )

            Spacer(Modifier.height(20.dp))

            // Volume info chips
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                color = MaterialTheme.colorScheme.surfaceVariant
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 16.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    VolumeChip("Sets", "${exercise.defaultSets}")
                    when (exercise.exerciseType) {
                        "CONTRACTION" -> {
                            VolumeChip("Hold", "${exercise.contractSeconds}s")
                            VolumeChip("Release", "${exercise.releaseSeconds}s")
                        }
                        "TIMED" -> VolumeChip("Duration", "${exercise.defaultDurationSeconds}s")
                        else    -> VolumeChip("Reps", "${exercise.defaultReps}")
                    }
                }
            }

            Spacer(Modifier.height(12.dp))

            Text(
                "Targets: ${exercise.targetMuscles}",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f),
                textAlign = TextAlign.Center
            )

            if (exercise.tips.isNotBlank()) {
                Spacer(Modifier.height(12.dp))
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(10.dp),
                    color = WorkoutPurple.copy(alpha = 0.06f)
                ) {
                    Text(
                        "💡 ${exercise.tips}",
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.padding(12.dp),
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.65f)
                    )
                }
            }
        }

        Spacer(Modifier.weight(1f))

        // Start button (full width)
        Button(
            onClick = onStart,
            modifier = Modifier.fillMaxWidth().height(52.dp),
            shape = RoundedCornerShape(14.dp),
            enabled = exercise != null
        ) {
            Icon(Icons.Default.PlayArrow, null, modifier = Modifier.size(18.dp))
            Spacer(Modifier.width(6.dp))
            Text("Start Exercise", style = MaterialTheme.typography.titleMedium)
        }

        Spacer(Modifier.height(10.dp))

        // Back / Next row
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedButton(
                onClick = onBack,
                modifier = Modifier.weight(1f).height(48.dp),
                shape = RoundedCornerShape(14.dp)
            ) {
                Text("Back")
            }
            if (onNext != null) {
                Button(
                    onClick = onNext,
                    modifier = Modifier.weight(1f).height(48.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.secondaryContainer,
                        contentColor = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                ) {
                    Text("Next")
                    Spacer(Modifier.width(4.dp))
                    Icon(Icons.Default.KeyboardArrowRight, null, modifier = Modifier.size(18.dp))
                }
            }
        }
    }
}

@Composable
private fun VolumeChip(label: String, value: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(value, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = WorkoutPurple)
        Text(label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
    }
}

// ── Active screen: timer + controls ───────────────────────────────
@Composable
private fun ActiveContent(
    state: WorkoutUiState,
    vm: WorkoutViewModel,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        SetRepProgress(state)

        when (state.exercise?.exerciseType) {
            "CONTRACTION" -> ContractionCircle(state)
            "TIMED"       -> TimedExerciseDisplay(state)
            else          -> RepsExerciseDisplay(state, onComplete = vm::onCompleteSet)
        }

        PauseSkipRow(isPaused = state.isPaused, onPauseToggle = vm::onPauseToggle, onSkip = vm::onSkip)

        OutlinedButton(
            onClick = vm::onStop,
            modifier = Modifier.fillMaxWidth().height(48.dp),
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.outlinedButtonColors(contentColor = MaterialTheme.colorScheme.error)
        ) {
            Text("Stop Workout")
        }

        BottomSection(state)
    }
}

// ── Animated breathing circle for CONTRACTION exercises ───────────
@Composable
private fun ContractionCircle(state: WorkoutUiState) {
    val phaseColor by animateColorAsState(
        targetValue = when (state.phase) {
            WorkoutPhase.SQUEEZE -> SqueezePurple
            WorkoutPhase.RELAX   -> RelaxCyan
            WorkoutPhase.REST    -> RestGreen
            WorkoutPhase.PREPARE -> PrepareAmber
            else                 -> WorkoutPurple
        },
        animationSpec = tween(900, easing = EaseInOutCubic)
    )

    val outerScale by animateFloatAsState(
        targetValue = when (state.phase) {
            WorkoutPhase.SQUEEZE -> 0.55f
            WorkoutPhase.RELAX   -> 1.00f
            WorkoutPhase.REST    -> 0.75f
            else                 -> 0.80f
        },
        animationSpec = tween(
            durationMillis = when (state.phase) {
                WorkoutPhase.SQUEEZE, WorkoutPhase.RELAX -> 1200
                else -> 600
            },
            easing = EaseInOutSine
        )
    )

    val phaseLabel = when (state.phase) {
        WorkoutPhase.PREPARE  -> "GET READY"
        WorkoutPhase.SQUEEZE  -> "SQUEEZE"
        WorkoutPhase.RELAX    -> "RELAX"
        WorkoutPhase.REST     -> "REST"
        WorkoutPhase.COMPLETE -> "DONE"
    }

    val instruction = when (state.phase) {
        WorkoutPhase.SQUEEZE -> "Hold your inner core tight"
        WorkoutPhase.RELAX   -> "Fully release and breathe"
        WorkoutPhase.REST    -> "Rest — great work on that set"
        WorkoutPhase.PREPARE -> "Prepare yourself…"
        else                 -> ""
    }

    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            modifier = Modifier
                .size(260.dp)
                .scale(outerScale)
                .clip(CircleShape)
                .background(phaseColor.copy(alpha = 0.15f))
                .border(2.dp, phaseColor.copy(alpha = 0.4f), CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Box(
                modifier = Modifier
                    .size(170.dp)
                    .clip(CircleShape)
                    .background(phaseColor.copy(alpha = 0.35f)),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(state.phaseSecondsRemaining.toString(), fontSize = 42.sp, fontWeight = FontWeight.Bold, color = Color.White)
                    Text(phaseLabel, style = MaterialTheme.typography.labelMedium, color = Color.White.copy(alpha = 0.9f), letterSpacing = 2.sp)
                }
            }
        }
        Spacer(Modifier.height(16.dp))
        Text(instruction, style = MaterialTheme.typography.bodyLarge, color = phaseColor, textAlign = TextAlign.Center, fontWeight = FontWeight.Medium)
        Spacer(Modifier.height(12.dp))
        RepDots(current = state.currentRep, total = state.totalReps, activeColor = phaseColor)
    }
}

// ── Countdown ring for TIMED exercises ───────────────────────────
@Composable
private fun TimedExerciseDisplay(state: WorkoutUiState) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        CircularProgressIndicator(
            progress = { state.phaseProgress },
            modifier = Modifier.size(200.dp),
            strokeWidth = 10.dp,
            color = WorkoutPurple,
            trackColor = WorkoutPurple.copy(alpha = 0.1f)
        )
        Spacer(Modifier.height(-216.dp))
        Box(Modifier.size(200.dp), contentAlignment = Alignment.Center) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(state.phaseSecondsRemaining.toString(), fontSize = 52.sp, fontWeight = FontWeight.Bold, color = WorkoutPurple)
                Text("seconds", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
            }
        }
        Spacer(Modifier.height(16.dp))
        Text(
            state.exercise?.description ?: "",
            style = MaterialTheme.typography.bodyMedium,
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
        )
    }
}

// ── Rep counter for REPS exercises ────────────────────────────────
@Composable
private fun RepsExerciseDisplay(state: WorkoutUiState, onComplete: () -> Unit) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text("${state.totalReps}", fontSize = 80.sp, fontWeight = FontWeight.Bold, color = WorkoutPurple)
        Text("reps", style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
        Spacer(Modifier.height(16.dp))
        Text(
            state.exercise?.tips ?: "",
            style = MaterialTheme.typography.bodyMedium,
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
        )
        Spacer(Modifier.height(24.dp))
        Button(
            onClick = onComplete,
            modifier = Modifier.fillMaxWidth().height(52.dp),
            shape = RoundedCornerShape(14.dp)
        ) {
            Text("Set Complete ✓", style = MaterialTheme.typography.titleMedium)
        }
    }
}

// ── Set/Rep progress chips ─────────────────────────────────────────
@Composable
private fun SetRepProgress(state: WorkoutUiState) {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
        StatChip("Set", "${state.currentSet} / ${state.totalSets}")
        if (state.exercise?.exerciseType == "CONTRACTION") {
            StatChip("Rep", "${state.currentRep} / ${state.totalReps}")
        }
        StatChip("Done", "${state.totalSetsCompleted} sets")
    }
}

@Composable
private fun StatChip(label: String, value: String) {
    Surface(shape = RoundedCornerShape(10.dp), color = WorkoutPurple.copy(alpha = 0.08f)) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
        ) {
            Text(value, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = WorkoutPurple)
            Text(label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
        }
    }
}

// ── Pause / Skip row ──────────────────────────────────────────────
@Composable
private fun PauseSkipRow(isPaused: Boolean, onPauseToggle: () -> Unit, onSkip: () -> Unit) {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        FilledTonalButton(onClick = onPauseToggle, modifier = Modifier.weight(1f)) {
            Icon(if (isPaused) Icons.Default.PlayArrow else Icons.Default.Pause, null, modifier = Modifier.size(18.dp))
            Spacer(Modifier.width(6.dp))
            Text(if (isPaused) "Resume" else "Pause")
        }
        FilledTonalButton(onClick = onSkip, modifier = Modifier.weight(1f)) {
            Icon(Icons.Default.SkipNext, null, modifier = Modifier.size(18.dp))
            Spacer(Modifier.width(6.dp))
            Text("Skip")
        }
    }
}

// ── Rest card / tips strip ────────────────────────────────────────
@Composable
private fun BottomSection(state: WorkoutUiState) {
    when (state.phase) {
        WorkoutPhase.REST -> {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = RestGreen.copy(alpha = 0.1f)),
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Rest", style = MaterialTheme.typography.titleMedium, color = RestGreen, fontWeight = FontWeight.Bold)
                    Text("Next set starts soon", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
                }
            }
        }
        else -> {
            val tips = state.exercise?.tips ?: ""
            if (tips.isNotBlank() && state.phase != WorkoutPhase.PREPARE) {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant
                ) {
                    Text("💡 $tips", style = MaterialTheme.typography.bodySmall, modifier = Modifier.padding(12.dp), color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f))
                }
            }
        }
    }
}

// ── Rep dot progress indicator ────────────────────────────────────
@Composable
private fun RepDots(current: Int, total: Int, activeColor: Color) {
    if (total > 20) {
        Text("Rep $current of $total", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
        return
    }
    Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
        repeat(total) { i ->
            Box(
                modifier = Modifier
                    .size(if (i == current - 1) 10.dp else 7.dp)
                    .clip(CircleShape)
                    .background(
                        when {
                            i < current - 1  -> activeColor.copy(alpha = 0.4f)
                            i == current - 1 -> activeColor
                            else             -> activeColor.copy(alpha = 0.15f)
                        }
                    )
            )
        }
    }
}
