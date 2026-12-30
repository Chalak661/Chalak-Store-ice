
# Chalak Store Pro - ProGuard Rules

# Keep application classes
-keep class com.chalak.store.** { *; }

# Keep JSON classes
-keep class org.json.** { *; }

# Keep annotations
-keepattributes *Annotation*

# Keep generic signatures
-keepattributes Signature

# Keep source file information
-keepattributes SourceFile,LineNumberTable
