package com.example.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AccountBalanceWallet
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.BrightnessMedium
import androidx.compose.material.icons.outlined.CompassCalibration
import androidx.compose.material.icons.outlined.Diversity1
import androidx.compose.material.icons.outlined.Explore
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.FlightTakeoff
import androidx.compose.material.icons.outlined.Groups
import androidx.compose.material.icons.outlined.Healing
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.Payments
import androidx.compose.material.icons.outlined.SelfImprovement
import androidx.compose.material.icons.outlined.Spa
import androidx.compose.material.icons.outlined.VolunteerActivism
import androidx.compose.material.icons.outlined.WbTwilight
import androidx.compose.material.icons.outlined.WorkOutline
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector

data class CategoryVisualStyle(
    val icon: ImageVector,
    val tintLight: Color,
    val containerLight: Color,
    val tintDark: Color,
    val containerDark: Color
)

@Composable
fun categoryVisualStyle(iconKey: String): CategoryVisualStyle = when (iconKey) {
    "rizq" -> CategoryVisualStyle(
        icon = Icons.Outlined.AccountBalanceWallet,
        tintLight = Color(0xFF0B5D3E),
        containerLight = Color(0xFFDDF1E7),
        tintDark = Color(0xFF7AD6AE),
        containerDark = Color(0xFF143C2C)
    )
    "relief" -> CategoryVisualStyle(
        icon = Icons.Outlined.Spa,
        tintLight = Color(0xFF28606E),
        containerLight = Color(0xFFDFEDF0),
        tintDark = Color(0xFF91C6D3),
        containerDark = Color(0xFF18363E)
    )
    "parents" -> CategoryVisualStyle(
        icon = Icons.Outlined.VolunteerActivism,
        tintLight = Color(0xFF8C6226),
        containerLight = Color(0xFFF6EBD2),
        tintDark = Color(0xFFE7C782),
        containerDark = Color(0xFF3A2D15)
    )
    "children" -> CategoryVisualStyle(
        icon = Icons.Outlined.Groups,
        tintLight = Color(0xFF2F6950),
        containerLight = Color(0xFFE0EFE7),
        tintDark = Color(0xFF8DD1B3),
        containerDark = Color(0xFF1A3A2D)
    )
    "tranquility" -> CategoryVisualStyle(
        icon = Icons.Outlined.SelfImprovement,
        tintLight = Color(0xFF375C6B),
        containerLight = Color(0xFFE1ECEF),
        tintDark = Color(0xFF9BC2D0),
        containerDark = Color(0xFF1D353E)
    )
    "travel" -> CategoryVisualStyle(
        icon = Icons.Outlined.FlightTakeoff,
        tintLight = Color(0xFF1D6257),
        containerLight = Color(0xFFDCEEEB),
        tintDark = Color(0xFF80CCC0),
        containerDark = Color(0xFF153934)
    )
    "work" -> CategoryVisualStyle(
        icon = Icons.Outlined.WorkOutline,
        tintLight = Color(0xFF7A6128),
        containerLight = Color(0xFFF3ECD8),
        tintDark = Color(0xFFE1C98B),
        containerDark = Color(0xFF352C17)
    )
    "repentance" -> CategoryVisualStyle(
        icon = Icons.Outlined.AutoAwesome,
        tintLight = Color(0xFF0E5E44),
        containerLight = Color(0xFFDDF0E8),
        tintDark = Color(0xFF7CD4B6),
        containerDark = Color(0xFF143C2E)
    )
    "healing" -> CategoryVisualStyle(
        icon = Icons.Outlined.Healing,
        tintLight = Color(0xFF2C675E),
        containerLight = Color(0xFFDFEFEA),
        tintDark = Color(0xFF87CFC3),
        containerDark = Color(0xFF163B35)
    )
    "marriage" -> CategoryVisualStyle(
        icon = Icons.Outlined.Diversity1,
        tintLight = Color(0xFF8A5D41),
        containerLight = Color(0xFFF5E8DF),
        tintDark = Color(0xFFE2B89B),
        containerDark = Color(0xFF3A291F)
    )
    "debt" -> CategoryVisualStyle(
        icon = Icons.Outlined.Payments,
        tintLight = Color(0xFF7F6422),
        containerLight = Color(0xFFF5EDD4),
        tintDark = Color(0xFFE5CA80),
        containerDark = Color(0xFF382E14)
    )
    "guidance" -> CategoryVisualStyle(
        icon = Icons.Outlined.Explore,
        tintLight = Color(0xFF195842),
        containerLight = Color(0xFFDDEEE6),
        tintDark = Color(0xFF79CCA9),
        containerDark = Color(0xFF14392C)
    )
    "morning_evening" -> CategoryVisualStyle(
        icon = Icons.Outlined.WbTwilight,
        tintLight = Color(0xFF916724),
        containerLight = Color(0xFFF8EED5),
        tintDark = Color(0xFFEBC97E),
        containerDark = Color(0xFF3B2E13)
    )
    "dunya_akhirah" -> CategoryVisualStyle(
        icon = Icons.Outlined.MenuBook,
        tintLight = Color(0xFF0B5D3E),
        containerLight = Color(0xFFD9EFE5),
        tintDark = Color(0xFF6ECFA6),
        containerDark = Color(0xFF113B2A)
    )
    else -> CategoryVisualStyle(
        icon = Icons.Outlined.FavoriteBorder,
        tintLight = Color(0xFF0B5D3E),
        containerLight = Color(0xFFD9EFE5),
        tintDark = Color(0xFF6ECFA6),
        containerDark = Color(0xFF113B2A)
    )
}
