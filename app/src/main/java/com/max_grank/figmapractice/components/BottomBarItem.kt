package com.max_grank.figmapractice.components

import com.max_grank.figmapractice.R

sealed class BottomBarItem(val icon: Int) {
    object Home: BottomBarItem(icon = R.drawable.ic_home)
    object Note: BottomBarItem(icon = R.drawable.ic_event_note)
    object Message: BottomBarItem(icon = R.drawable.ic_message)
    object Person: BottomBarItem(icon = R.drawable.ic_person)
}