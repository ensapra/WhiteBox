# Applied to every app that uses WhiteBox.
# The engine looks its classes up by name and ships its own copies of Android's hidden classes
# (android.**, com.android.**, mirror.**). R8 must keep them whole, or it rewrites calls to those
# stand-ins and the real framework classes are never reached (installs fail with
# "parser apk error").
-keep class com.ensapra.whitebox.** { *; }
-keep class black.** { *; }
-keep class me.weishu.reflection.** { *; }
-keep class mirror.** { *; }
-keep class android.** { *; }
-keep class com.android.** { *; }
-keep @com.ensapra.whitebox.reflection.annotation.BClass class * { *; }
-keep @com.ensapra.whitebox.reflection.annotation.BClassName class * { *; }
-keep @com.ensapra.whitebox.reflection.annotation.BClassNameNotProcess class * { *; }
-dontwarn **
