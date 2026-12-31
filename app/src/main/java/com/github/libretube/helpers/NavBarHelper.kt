package com.github.libretube.helpers

import android.content.Context
import android.view.MenuInflater
import android.view.MenuItem
import android.widget.PopupMenu
import androidx.core.view.isGone
import androidx.core.view.iterator
import com.github.libretube.R
import com.github.libretube.constants.PreferenceKeys
import com.github.libretube.ui.dialogs.NavBarItem
import com.google.android.material.bottomnavigation.BottomNavigationView

object NavBarHelper {
    private const val SEPARATOR = ","

    // VI-018 fixes the four visible destinations. Legacy hide/reorder values
    // are retained on disk, but must not hide Music or reorder the approved UI.
    fun hasTabs(): Boolean = true

    fun getNavBarItemPreference(context: Context): List<Pair<Int, Boolean>> =
        getDefaultNavBarItems(context).map { it.itemId to it.isVisible }

    private fun getDefaultNavBarItems(context: Context): List<MenuItem> {
        val popup = PopupMenu(context, null)
        MenuInflater(context).inflate(R.menu.bottom_menu, popup.menu)
        return popup.menu.iterator().asSequence().toList()
    }

    // Retain this method for callers of the legacy dialog. The customization
    // entry is no longer exposed; no user data needs to be deleted.
    fun setNavBarItemsPreference(context: Context, items: List<NavBarItem>) {
        val defaults = getDefaultNavBarItems(context)
        val values = items.mapNotNull { item ->
            val index = defaults.indexOfFirst { it.itemId == item.itemId }
            if (index < 0) null else if (item.isVisible) index.toString() else "-$index"
        }
        PreferenceHelper.putString(PreferenceKeys.NAVBAR_ITEMS, values.joinToString(SEPARATOR))
    }

    fun applyNavBarStyle(bottomNav: BottomNavigationView): Int {
        bottomNav.menu.clear()
        bottomNav.inflateMenu(R.menu.bottom_menu)
        bottomNav.isGone = false
        return getStartFragmentId(bottomNav.context)
    }

    fun getStartFragmentId(context: Context): Int {
        val savedIndex = PreferenceHelper.getInt(PreferenceKeys.START_FRAGMENT, Int.MAX_VALUE)
        return getDefaultNavBarItems(context).getOrNull(savedIndex)?.itemId ?: R.id.homeFragment
    }

    fun setStartFragment(context: Context, itemId: Int) {
        val index = getDefaultNavBarItems(context).indexOfFirst { it.itemId == itemId }
        if (index >= 0) PreferenceHelper.putInt(PreferenceKeys.START_FRAGMENT, index)
    }

    fun getNavBarItemTitle(context: Context, menuItemId: Int): String? =
        getDefaultNavBarItems(context).firstOrNull { it.itemId == menuItemId }?.title?.toString()
}
