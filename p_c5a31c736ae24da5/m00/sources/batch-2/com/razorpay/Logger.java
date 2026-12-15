package com.razorpay;

import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class Logger {
    private static final String l$1_I$l$ = "com.razorpay.checkout";

    public static void d(String str) {
        if (ConfigDroid.DEBUG.booleanValue()) {
            Log.d(l$1_I$l$, str);
        }
    }

    public static void e(String str) {
        Log.e(l$1_I$l$, str);
    }

    public static void i(String str) {
        Log.i(l$1_I$l$, str);
    }

    public static void v(String str) {
        Log.v(l$1_I$l$, str);
    }

    public static void w(String str) {
        Log.w(l$1_I$l$, str);
    }

    public static void e(String str, Throwable th) {
        Log.e(l$1_I$l$, str, th);
    }

    public static void i(String str, Throwable th) {
        Log.e(l$1_I$l$, str, th);
    }

    public static void v(String str, Throwable th) {
        Log.v(l$1_I$l$, str, th);
    }

    public static void w(String str, Throwable th) {
        Log.w(l$1_I$l$, str, th);
    }

    public static void d(String str, Throwable th) {
        if (ConfigDroid.DEBUG.booleanValue()) {
            Log.d(l$1_I$l$, str, th);
        }
    }
}
