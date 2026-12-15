package defpackage;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.deviceinfo.DeviceInfoModule;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ns5 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ ps5 B;
    public final Rect x;
    public boolean y = false;
    public int z = 0;
    public int A = 0;

    public ns5(ps5 ps5Var) {
        this.B = ps5Var;
        sn2.t(ps5Var.getContext().getApplicationContext());
        this.x = new Rect();
    }

    public static WritableMap a(double d, double d2, double d3, double d4) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        WritableMap writableMapCreateMap2 = Arguments.createMap();
        writableMapCreateMap2.putDouble("height", d4);
        writableMapCreateMap2.putDouble("screenX", d2);
        writableMapCreateMap2.putDouble("width", d3);
        writableMapCreateMap2.putDouble("screenY", d);
        writableMapCreateMap.putMap("endCoordinates", writableMapCreateMap2);
        writableMapCreateMap.putString("easing", "keyboard");
        writableMapCreateMap.putDouble("duration", 0.0d);
        return writableMapCreateMap;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0137 */
    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        DeviceInfoModule deviceInfoModule;
        String str;
        double d;
        WritableMap writableMapCreateMap;
        ps5 ps5Var = this.B;
        if (ps5Var.h() && ps5Var.k()) {
            View rootView = ps5Var.getRootView();
            Rect rect = this.x;
            rootView.getWindowVisibleDisplayFrame(rect);
            View rootView2 = ps5Var.getRootView();
            WeakHashMap weakHashMap = nw7.a;
            h48 h48VarA = gw7.a(rootView2);
            boolean z = true;
            if (h48VarA != null) {
                e48 e48Var = h48VarA.a;
                boolean zT = e48Var.t(8);
                n53 n53VarH = e48Var.h(519);
                if (zT) {
                    int i = e48Var.h(8).d - n53VarH.d;
                    if (!this.y || i != this.z) {
                        this.y = true;
                        this.z = i;
                        ViewGroup.LayoutParams layoutParams = ps5Var.getRootView().getLayoutParams();
                        sn2.a(layoutParams instanceof WindowManager.LayoutParams);
                        WritableMap writableMapA = a(ak4.A(((WindowManager.LayoutParams) layoutParams).softInputMode == 48 ? rect.bottom - i : rect.bottom), ak4.A(rect.left), ak4.A(rect.width()), ak4.A(i));
                        if (ps5Var.i()) {
                            ps5Var.getCurrentReactContext().emitDeviceEvent("keyboardDidShow", writableMapA);
                        }
                    }
                } else if (this.y) {
                    this.y = false;
                    this.z = 0;
                    WritableMap writableMapA2 = a(ak4.A(rect.bottom + n53VarH.d), 0.0d, ak4.A(rect.width()), 0.0d);
                    if (ps5Var.i()) {
                        ps5Var.getCurrentReactContext().emitDeviceEvent("keyboardDidHide", writableMapA2);
                    }
                }
            }
            int rotation = ((WindowManager) ps5Var.getContext().getSystemService("window")).getDefaultDisplay().getRotation();
            if (this.A != rotation) {
                this.A = rotation;
                sn2.s(ps5Var.getContext().getApplicationContext());
                if (rotation != 0) {
                    if (rotation == 1) {
                        str = "landscape-primary";
                        d = -90.0d;
                    } else if (rotation == 2) {
                        str = "portrait-secondary";
                        d = 180.0d;
                    } else if (rotation == 3) {
                        str = "landscape-secondary";
                        d = 90.0d;
                    }
                    writableMapCreateMap = Arguments.createMap();
                    writableMapCreateMap.putString("name", str);
                    writableMapCreateMap.putDouble("rotationDegrees", d);
                    writableMapCreateMap.putBoolean("isLandscape", z);
                    if (ps5Var.i()) {
                        ps5Var.getCurrentReactContext().emitDeviceEvent("namedOrientationDidChange", writableMapCreateMap);
                    }
                } else {
                    str = "portrait-primary";
                    d = 0.0d;
                }
                z = false;
                writableMapCreateMap = Arguments.createMap();
                writableMapCreateMap.putString("name", str);
                writableMapCreateMap.putDouble("rotationDegrees", d);
                writableMapCreateMap.putBoolean("isLandscape", z);
                if (ps5Var.i()) {
                    ps5Var.getCurrentReactContext().emitDeviceEvent("namedOrientationDidChange", writableMapCreateMap);
                }
            }
            ReactContext currentReactContext = ps5Var.getCurrentReactContext();
            if (currentReactContext == null || (deviceInfoModule = (DeviceInfoModule) currentReactContext.getNativeModule(DeviceInfoModule.class)) == null) {
                return;
            }
            deviceInfoModule.emitUpdateDimensionsEvent();
        }
    }
}
