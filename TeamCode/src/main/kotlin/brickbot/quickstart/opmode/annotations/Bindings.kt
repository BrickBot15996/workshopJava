package brickbot.quickstart.opmode.annotations

import brickbot.quickstart.recordautonomous.Bindings
import kotlin.reflect.KClass

@Retention(AnnotationRetention.RUNTIME)
@Target(AnnotationTarget.CLASS)
annotation class Bindings(
    val bindings: KClass<out Bindings>
)