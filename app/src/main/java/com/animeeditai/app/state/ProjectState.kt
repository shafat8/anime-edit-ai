package com.animeeditai.app.state

import android.net.Uri
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf

/**
 * Holds the in-progress project's selections across screens.
 *
 * This is a pragmatic singleton for the current build milestone (wiring up
 * real pickers end-to-end). Once storage/project-manager work begins, this
 * should become a proper ViewModel backed by the `storage` module so
 * projects survive process death and can be listed/resumed from Home.
 */
object ProjectState {
    val selectedClips = mutableStateListOf<Uri>()
    var selectedSong = mutableStateOf<Uri?>(null)
    var prompt = mutableStateOf("")
    var selectedPresetName = mutableStateOf<String?>(null)

    fun reset() {
        selectedClips.clear()
        selectedSong.value = null
        prompt.value = ""
        selectedPresetName.value = null
    }
}
