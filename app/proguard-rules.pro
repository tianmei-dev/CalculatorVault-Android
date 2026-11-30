# CalculatorVault Release R8 rules (Full Mode default).
# Prefer SDK consumer rules; only keep what this app requires for callbacks / native crash / analytics.

# Crash mapping readability (Bugly / store crash deobfuscation).
-keepattributes SourceFile,LineNumberTable
-renamesourcefileattribute SourceFile
-keepattributes *Annotation*,Signature,InnerClasses,EnclosingMethod

# Native methods (Bugly crash native bridge).
-keepclasseswithmembernames class * {
    native <methods>;
}

# WeChat OpenSDK — callback activity package/class name is fixed by WeChat.
-keep class com.tencent.mm.opensdk.** { *; }
-keep class com.aurora.calculatorvault.wxapi.WXEntryActivity { *; }

# Umeng U-App / ASMS — reflection entry points used by the SDK.
-keep class com.umeng.** { *; }
-keep class org.repackage.** { *; }
-keepclassmembers class * {
    public <init>(org.json.JSONObject);
}

# Bugly CrashReport.
-keep class com.tencent.bugly.** { *; }

# Room entities / DAOs are covered by androidx.room consumer rules.
# Aurora HTTP (JSONObject hand-parse), admin login, and payment APIs do not use
# reflective field mapping — no extra model keeps required.
