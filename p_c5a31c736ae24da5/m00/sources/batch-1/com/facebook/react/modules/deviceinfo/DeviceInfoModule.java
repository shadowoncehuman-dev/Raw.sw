package com.facebook.react.modules.deviceinfo;

import android.app.Activity;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.View;
import com.facebook.fbreact.specs.NativeDeviceInfoSpec;
import com.facebook.imageutils.JfifUtil;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.views.view.WindowUtilKt;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@iq5(name = "DeviceInfo")
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000 $2\u00020\u00012\u00020\u0002:\u0001%B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0001¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u0011\u001a\u00020\tH\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001b\u0010\u0019J\r\u0010\u001c\u001a\u00020\u0017¢\u0006\u0004\b\u001c\u0010\u0019J\u000f\u0010\u001d\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001d\u0010\u0019R\u0016\u0010\u001f\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010\"\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006&"}, d2 = {"Lcom/facebook/react/modules/deviceinfo/DeviceInfoModule;", "Lcom/facebook/fbreact/specs/NativeDeviceInfoSpec;", "Lcom/facebook/react/bridge/LifecycleEventListener;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "Landroid/util/DisplayMetrics;", "displayMetrics", "Lcom/facebook/react/bridge/WritableMap;", "getPhysicalPixelsWritableMap", "(Landroid/util/DisplayMetrics;)Lcom/facebook/react/bridge/WritableMap;", "getWindowDisplayMetrics$ReactAndroid", "()Landroid/util/DisplayMetrics;",
    "getWindowDisplayMetrics", "getDisplayMetricsWritableMap$ReactAndroid", "()Lcom/facebook/react/bridge/WritableMap;", "getDisplayMetricsWritableMap", "", "", "", "getTypedExportedConstants", "()Ljava/util/Map;", "", "onHostResume", "()V", "onHostPause", "onHostDestroy", "emitUpdateDimensionsEvent", "invalidate", "", "fontScale", "F", "Lcom/facebook/react/bridge/ReadableMap;", "previousDisplayMetrics", "Lcom/facebook/react/bridge/ReadableMap;", "Companion", "wg1", "ReactAndroid"}, k = 1, mv = {2, 2, JfifUtil.MARKER_ESCAPE_BYTE}, xi = 48)
public final class DeviceInfoModule extends NativeDeviceInfoSpec implements LifecycleEventListener {
    public static final wg1 Companion = new wg1();
    public static final String NAME = "DeviceInfo";
    private float fontScale;
    private ReadableMap previousDisplayMetrics;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceInfoModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        reactApplicationContext.getClass();
        this.fontScale = reactApplicationContext.getResources().getConfiguration().fontScale;
        sn2.t(reactApplicationContext);
        reactApplicationContext.addLifecycleEventListener(this);
    }

    private final WritableMap getPhysicalPixelsWritableMap(DisplayMetrics displayMetrics) {
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        writableNativeMap.putInt("width", displayMetrics.widthPixels);
        writableNativeMap.putInt("height", displayMetrics.heightPixels);
        writableNativeMap.putDouble("scale", displayMetrics.density);
        writableNativeMap.putDouble("fontScale", this.fontScale);
        writableNativeMap.putDouble("densityDpi", displayMetrics.densityDpi);
        return writableNativeMap;
    }

    public final void emitUpdateDimensionsEvent() {
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        if (!reactApplicationContext.hasActiveReactInstance()) {
            ReactSoftExceptionLogger.logSoftException("DeviceInfo", new ReactNoCrashSoftException("No active CatalystInstance, cannot emitUpdateDimensionsEvent"));
            return;
        }
        WritableMap displayMetricsWritableMap$ReactAndroid = getDisplayMetricsWritableMap$ReactAndroid();
        ReadableMap readableMap = this.previousDisplayMetrics;
        if (readableMap == null) {
            this.previousDisplayMetrics = displayMetricsWritableMap$ReactAndroid.copy();
        } else {
            if (t73.d(displayMetricsWritableMap$ReactAndroid, readableMap)) {
                return;
            }
            this.previousDisplayMetrics = displayMetricsWritableMap$ReactAndroid.copy();
            reactApplicationContext.emitDeviceEvent("didUpdateDimensions", displayMetricsWritableMap$ReactAndroid);
        }
    }

    public final WritableMap getDisplayMetricsWritableMap$ReactAndroid() {
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        writableNativeMap.putMap("windowPhysicalPixels", getPhysicalPixelsWritableMap(getWindowDisplayMetrics$ReactAndroid()));
        writableNativeMap.putMap("screenPhysicalPixels", getPhysicalPixelsWritableMap(sn2.n()));
        return writableNativeMap;
    }

    @Override // com.facebook.fbreact.specs.NativeDeviceInfoSpec
    public Map<String, Object> getTypedExportedConstants() {
        WritableMap displayMetricsWritableMap$ReactAndroid = getDisplayMetricsWritableMap$ReactAndroid();
        this.previousDisplayMetrics = displayMetricsWritableMap$ReactAndroid.copy();
        return x14.U(new Pair[]{new Pair("Dimensions", displayMetricsWritableMap$ReactAndroid.toHashMap()), new Pair("isEdgeToEdge", Boolean.valueOf(WindowUtilKt.isEdgeToEdgeFeatureFlagOn()))});
    }

    public final DisplayMetrics getWindowDisplayMetrics$ReactAndroid() {
        q48 q48Var;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        displayMetrics.setTo(getReactApplicationContext().getResources().getDisplayMetrics());
        Activity currentActivity = getReactApplicationContext().getCurrentActivity();
        if (currentActivity != null) {
            try {
                o48.a.getClass();
                n48 n48Var = n48.a;
                p48 p48Var = n48.b;
                p48Var.getClass();
                int i = Build.VERSION.SDK_INT;
                if (i >= 34) {
                    q48Var = s9.L;
                } else {
                    q48Var = i >= 30 ? wo4.J : v60.L;
                }
                r40 r40Var = q48Var.c(currentActivity, p48Var.b).a;
                Rect rect = new Rect(r40Var.a, r40Var.b, r40Var.c, r40Var.d);
                if (WindowUtilKt.isEdgeToEdgeFeatureFlagOn()) {
                    displayMetrics.widthPixels = rect.width();
                    displayMetrics.heightPixels = rect.height();
                    return displayMetrics;
                }
                View decorView = currentActivity.getWindow().getDecorView();
                WeakHashMap weakHashMap = nw7.a;
                h48 h48VarA = gw7.a(decorView);
                if (h48VarA != null) {
                    n53 n53VarH = h48VarA.a.h(647);
                    n53VarH.getClass();
                    displayMetrics.widthPixels = rect.width() - (n53VarH.a + n53VarH.c);
                    displayMetrics.heightPixels = rect.height() - (n53VarH.b + n53VarH.d);
                }
            } catch (NoSuchMethodError e) {
                ReactSoftExceptionLogger.logSoftException("DeviceInfo", new ReactNoCrashSoftException("WindowMetrics API is unavailable; falling back to resource display metrics.", e));
                return displayMetrics;
            }
        }
        return displayMetrics;
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void invalidate() {
        super.invalidate();
        getReactApplicationContext().removeLifecycleEventListener(this);
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostResume() {
        Configuration configuration;
        Resources resources = getReactApplicationContext().getResources();
        Float fValueOf = (resources == null || (configuration = resources.getConfiguration()) == null) ? null : Float.valueOf(configuration.fontScale);
        if (fValueOf == null || t73.b(this.fontScale, fValueOf)) {
            return;
        }
        this.fontScale = fValueOf.floatValue();
        emitUpdateDimensionsEvent();
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostDestroy() {
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostPause() {
    }
}
