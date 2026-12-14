package com.example.library.audit

import com.facesdk.facerecognitionsdk.kit.FaceLimits

/**
 * Library borrowing: the numbers that decide what counts as a pass.
 * These are starting points. Tune them on photos from the devices you will really use.
 */
object Policy {
    const val MATCH = 0.78f
    const val LIVENESS = 0.50f
    const val COOLDOWN_SEC = 10
    const val MAX_FAILS = 3
    const val FRAME_GAP_MS = 600L
    const val NOUN = "borrower"
    const val ID_LABEL = "card no."

    val limits = FaceLimits(match = MATCH, liveness = LIVENESS)
}
