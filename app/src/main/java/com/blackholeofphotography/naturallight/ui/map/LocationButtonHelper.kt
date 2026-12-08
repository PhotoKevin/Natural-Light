package com.blackholeofphotography.naturallight.ui.map

import androidx.core.locationbutton.LocationButton
import androidx.core.locationbutton.OnPermissionResultListener

class LocationButtonHelper {
    companion object {
        fun setOnPermission(locationButton: LocationButton, listener: OnPermissionResultListener) {
            locationButton.setOnPermissionResultListener(listener)
        }
    }
}