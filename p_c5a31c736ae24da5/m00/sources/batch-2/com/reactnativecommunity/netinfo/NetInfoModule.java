package com.reactnativecommunity.netinfo;

import android.content.Context;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.os.Build;
import android.os.Handler;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class NetInfoModule extends NativeRNCNetInfoSpec {
    private fm4 implementation;

    public NetInfoModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.implementation = new fm4(reactApplicationContext);
    }

    @Override // com.reactnativecommunity.netinfo.NativeRNCNetInfoSpec
    @ReactMethod
    public void addListener(String str) {
        fm4 fm4Var = this.implementation;
        fm4Var.c++;
        ((gq0) fm4Var.a).e = true;
    }

    @Override // com.reactnativecommunity.netinfo.NativeRNCNetInfoSpec
    @ReactMethod
    public void getCurrentState(String str, Promise promise) {
        promise.resolve(this.implementation.a.a(str));
    }

    @Override // com.reactnativecommunity.netinfo.NativeRNCNetInfoSpec
    public String getName() {
        return NativeRNCNetInfoSpec.NAME;
    }

    public void initialize() {
        fm4 fm4Var = this.implementation;
        lm4 lm4Var = fm4Var.a;
        ConnectivityManager connectivityManager = ((gq0) lm4Var).a;
        try {
            lm4Var.k = connectivityManager.getActiveNetwork();
            lm4Var.d(0);
            connectivityManager.registerDefaultNetworkCallback(lm4Var.j);
        } catch (SecurityException unused) {
        }
        u9 u9Var = fm4Var.b;
        u9Var.getClass();
        if (u9.b()) {
            t9 t9Var = (t9) u9Var.z;
            if (!t9Var.a) {
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("com.amazon.tv.networkmonitor.INTERNET_DOWN");
                intentFilter.addAction("com.amazon.tv.networkmonitor.INTERNET_UP");
                Context context = (Context) u9Var.x;
                if (Build.VERSION.SDK_INT < 34 || context.getApplicationInfo().targetSdkVersion < 34) {
                    context.registerReceiver(t9Var, intentFilter);
                } else {
                    b02.v(context, t9Var, intentFilter, 4);
                }
                t9Var.a = true;
            }
            if (u9Var.y) {
                return;
            }
            Handler handler = new Handler();
            u9Var.C = handler;
            u9Var.y = true;
            handler.post((c7) u9Var.B);
        }
    }

    public void onCatalystInstanceDestroy() {
        fm4 fm4Var = this.implementation;
        lm4 lm4Var = fm4Var.a;
        u9 u9Var = fm4Var.b;
        u9Var.getClass();
        if (u9.b()) {
            if (u9Var.y) {
                u9Var.y = false;
                ((Handler) u9Var.C).removeCallbacksAndMessages(null);
                u9Var.C = null;
            }
            t9 t9Var = (t9) u9Var.z;
            if (t9Var.a) {
                ((Context) u9Var.x).unregisterReceiver(t9Var);
                t9Var.a = false;
            }
        }
        lm4Var.getClass();
        try {
            ((gq0) lm4Var).a.unregisterNetworkCallback(lm4Var.j);
        } catch (IllegalArgumentException | SecurityException unused) {
        }
        ((gq0) lm4Var).e = false;
    }

    @Override // com.reactnativecommunity.netinfo.NativeRNCNetInfoSpec
    @ReactMethod
    public void removeListeners(double d) {
        fm4 fm4Var = this.implementation;
        int i = (int) (((double) fm4Var.c) - d);
        fm4Var.c = i;
        if (i == 0) {
            ((gq0) fm4Var.a).e = false;
        }
    }

    @Override // com.reactnativecommunity.netinfo.NativeRNCNetInfoSpec
    @ReactMethod
    public void configure(ReadableMap readableMap) {
    }
}
