package br.com.apprh.presentation.designsystem.theme

import androidx.compose.ui.graphics.Color

// === MULTILASER BRAND BLUE ===
val MultiBlue900 = Color(0xFF002B80)
val MultiBlue800 = Color(0xFF003DA6)
val MultiBlue700 = Color(0xFF0047BF)
val MultiBlue600 = Color(0xFF0050D3)
val MultiBlue500 = Color(0xFF0052CC)  // Primary brand color
val MultiBlue400 = Color(0xFF1A66D9)
val MultiBlue300 = Color(0xFF3D80E5)
val MultiBlue200 = Color(0xFF80AEED)
val MultiBlue100 = Color(0xFFCCDEF8)
val MultiBlue50  = Color(0xFFE6EFFE)

// === ROXO — Gente & Gestão / Comunicados (Multilaser brand) ===
val MultiPurple700 = Color(0xFF3B0764)
val MultiPurple600 = Color(0xFF4C1D95)
val MultiPurple500 = Color(0xFF5B21B6)  // Cor Gente & Gestão
val MultiPurple400 = Color(0xFF7C3AED)
val MultiPurple300 = Color(0xFFA78BFA)
val MultiPurple100 = Color(0xFFEDE9FE)

// === ACCENT — azul vivo (highlights) ===
val RhNeon500 = Color(0xFF1A8FFF)
val RhNeon400 = Color(0xFF4DABFF)
val RhNeon300 = Color(0xFF80C4FF)
val RhNeon200 = Color(0xFFB3DAFF)

// === NEUTRAL ===
val RhGray950 = Color(0xFF030712)
val RhGray900 = Color(0xFF111827)
val RhGray800 = Color(0xFF1F2937)
val RhGray700 = Color(0xFF374151)
val RhGray600 = Color(0xFF4B5563)
val RhGray500 = Color(0xFF6B7280)
val RhGray400 = Color(0xFF9CA3AF)
val RhGray300 = Color(0xFFD1D5DB)
val RhGray200 = Color(0xFFE5E7EB)
val RhGray100 = Color(0xFFF3F4F6)
val RhGray50  = Color(0xFFF9FAFB)
val RhWhite   = Color(0xFFFFFFFF)

// === SEMANTIC ===
val RhSuccess500 = Color(0xFF10B981)
val RhSuccess100 = Color(0xFFD1FAE5)
val RhWarning500 = Color(0xFFF59E0B)
val RhWarning100 = Color(0xFFFEF3C7)
val RhError500   = Color(0xFFEF4444)
val RhError100   = Color(0xFFFEE2E2)
val RhInfo500    = Color(0xFF0EA5E9)
val RhInfo100    = Color(0xFFE0F2FE)

// === GLASSMORPHISM ===
val GlassDark    = Color(0x1AFFFFFF)
val GlassLight   = Color(0x33FFFFFF)
val GlassBorder  = Color(0x26FFFFFF)
val GlassNavy    = Color(0x1A0052CC)

// === GRADIENT STOPS ===
val GradientStart = MultiBlue700
val GradientMid   = MultiBlue500
val GradientEnd   = RhNeon500

// === DARK THEME ===
val DarkBackground      = Color(0xFF001A52)
val DarkSurface         = Color(0xFF002266)
val DarkSurfaceVariant  = Color(0xFF002B80)
val DarkOnBackground    = RhWhite
val DarkOnSurface       = RhGray100
val DarkPrimary         = MultiBlue300
val DarkOnPrimary       = RhWhite
val DarkSecondary       = RhNeon400
val DarkOnSecondary     = Color(0xFF001A52)
val DarkOutline         = Color(0xFF2255AA)

// === LIGHT THEME ===
val LightBackground     = RhGray50
val LightSurface        = RhWhite
val LightSurfaceVariant = RhGray100
val LightOnBackground   = RhGray900
val LightOnSurface      = RhGray800
val LightPrimary        = MultiBlue500
val LightOnPrimary      = RhWhite
val LightSecondary      = RhNeon500
val LightOnSecondary    = RhWhite
val LightOutline        = RhGray300

// === BACKWARDS COMPAT ALIASES ===
val RhNavy900 = DarkBackground
val RhNavy800 = DarkSurface
val RhNavy700 = DarkSurfaceVariant
val RhNavy600 = MultiBlue700
val RhNavy500 = MultiBlue500
val RhNavy400 = MultiBlue400
val RhNavy300 = MultiBlue300
val RhNavy200 = MultiBlue200
val RhNavy100 = MultiBlue100
val RhNavy50  = MultiBlue50
