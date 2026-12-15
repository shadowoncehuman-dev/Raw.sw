package defpackage;

import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class eb2 extends l70 {
    public final /* synthetic */ int e;

    public /* synthetic */ eb2(int i) {
        this.e = i;
    }

    @Override // defpackage.l70
    public void Q(mm2 mm2Var, ReadableMap readableMap) {
        switch (this.e) {
            case 0:
                fb2 fb2Var = (fb2) mm2Var;
                super.Q(fb2Var, readableMap);
                if (readableMap.hasKey("numberOfPointers")) {
                    fb2Var.R = readableMap.getInt("numberOfPointers");
                }
                if (readableMap.hasKey("direction")) {
                    fb2Var.S = readableMap.getInt("direction");
                }
                break;
            case 1:
            case 3:
            case 6:
            case 7:
            default:
                super.Q(mm2Var, readableMap);
                break;
            case 2:
                ey3 ey3Var = (ey3) mm2Var;
                super.Q(ey3Var, readableMap);
                if (readableMap.hasKey("minDurationMs")) {
                    ey3Var.R = readableMap.getInt("minDurationMs");
                }
                if (readableMap.hasKey("maxDist")) {
                    ey3Var.T = ak4.E((float) readableMap.getDouble("maxDist"));
                }
                if (readableMap.hasKey("numberOfPointers")) {
                    ey3Var.U = readableMap.getInt("numberOfPointers");
                }
                break;
            case 4:
                fl4 fl4Var = (fl4) mm2Var;
                super.Q(fl4Var, readableMap);
                if (readableMap.hasKey("shouldActivateOnStart")) {
                    fl4Var.S = readableMap.getBoolean("shouldActivateOnStart");
                }
                if (readableMap.hasKey("disallowInterruption")) {
                    fl4Var.T = readableMap.getBoolean("disallowInterruption");
                }
                if (readableMap.hasKey("yieldsToContinuousGestures")) {
                    fl4Var.U = readableMap.getBoolean("yieldsToContinuousGestures");
                }
                if (readableMap.hasKey("delaysChildPressedState")) {
                    fl4Var.V = Boolean.valueOf(readableMap.getBoolean("delaysChildPressedState"));
                }
                break;
            case 5:
                d05 d05Var = (d05) mm2Var;
                super.Q(d05Var, readableMap);
                if (readableMap.hasKey("activeOffsetXStart")) {
                    d05Var.Y = ak4.E((float) readableMap.getDouble("activeOffsetXStart"));
                    d05Var.W = true;
                }
                if (readableMap.hasKey("activeOffsetXEnd")) {
                    d05Var.Z = ak4.E((float) readableMap.getDouble("activeOffsetXEnd"));
                    d05Var.W = true;
                }
                if (readableMap.hasKey("failOffsetXStart")) {
                    d05Var.a0 = ak4.E((float) readableMap.getDouble("failOffsetXStart"));
                    d05Var.W = true;
                }
                if (readableMap.hasKey("failOffsetXEnd")) {
                    d05Var.b0 = ak4.E((float) readableMap.getDouble("failOffsetXEnd"));
                    d05Var.W = true;
                }
                if (readableMap.hasKey("activeOffsetYStart")) {
                    d05Var.c0 = ak4.E((float) readableMap.getDouble("activeOffsetYStart"));
                    d05Var.W = true;
                }
                if (readableMap.hasKey("activeOffsetYEnd")) {
                    d05Var.d0 = ak4.E((float) readableMap.getDouble("activeOffsetYEnd"));
                    d05Var.W = true;
                }
                if (readableMap.hasKey("failOffsetYStart")) {
                    d05Var.e0 = ak4.E((float) readableMap.getDouble("failOffsetYStart"));
                    d05Var.W = true;
                }
                if (readableMap.hasKey("failOffsetYEnd")) {
                    d05Var.f0 = ak4.E((float) readableMap.getDouble("failOffsetYEnd"));
                    d05Var.W = true;
                }
                if (readableMap.hasKey("minVelocity")) {
                    d05Var.i0 = ak4.E((float) readableMap.getDouble("minVelocity"));
                    d05Var.W = true;
                }
                if (readableMap.hasKey("minVelocityX")) {
                    d05Var.g0 = ak4.E((float) readableMap.getDouble("minVelocityX"));
                    d05Var.W = true;
                }
                if (readableMap.hasKey("minVelocityY")) {
                    d05Var.h0 = ak4.E((float) readableMap.getDouble("minVelocityY"));
                    d05Var.W = true;
                }
                if (readableMap.hasKey("minDist")) {
                    d05Var.V = ak4.E((float) readableMap.getDouble("minDist"));
                    d05Var.X = true;
                } else if (d05Var.W && !d05Var.X) {
                    d05Var.V = Float.MAX_VALUE;
                }
                if (readableMap.hasKey("minPointers")) {
                    d05Var.j0 = readableMap.getInt("minPointers");
                }
                if (readableMap.hasKey("maxPointers")) {
                    d05Var.k0 = readableMap.getInt("maxPointers");
                }
                if (readableMap.hasKey("avgTouches")) {
                    d05Var.s0 = readableMap.getBoolean("avgTouches");
                }
                if (readableMap.hasKey("activateAfterLongPress")) {
                    d05Var.t0 = readableMap.getInt("activateAfterLongPress");
                }
                break;
            case 8:
                g77 g77Var = (g77) mm2Var;
                super.Q(g77Var, readableMap);
                if (readableMap.hasKey("numberOfTaps")) {
                    g77Var.W = readableMap.getInt("numberOfTaps");
                }
                if (readableMap.hasKey("maxDurationMs")) {
                    g77Var.U = readableMap.getInt("maxDurationMs");
                }
                if (readableMap.hasKey("maxDelayMs")) {
                    g77Var.V = readableMap.getInt("maxDelayMs");
                }
                if (readableMap.hasKey("maxDeltaX")) {
                    g77Var.R = ak4.E((float) readableMap.getDouble("maxDeltaX"));
                }
                if (readableMap.hasKey("maxDeltaY")) {
                    g77Var.S = ak4.E((float) readableMap.getDouble("maxDeltaY"));
                }
                if (readableMap.hasKey("maxDist")) {
                    g77Var.T = ak4.E((float) readableMap.getDouble("maxDist"));
                }
                if (readableMap.hasKey("minPointers")) {
                    g77Var.X = readableMap.getInt("minPointers");
                }
                break;
        }
    }

    @Override // defpackage.l70
    public final mm2 e(ReactApplicationContext reactApplicationContext) {
        switch (this.e) {
            case 0:
                return new fb2();
            case 1:
                return new vt2();
            case 2:
                reactApplicationContext.getClass();
                return new ey3(reactApplicationContext);
            case 3:
                return new b14();
            case 4:
                return new fl4();
            case 5:
                return new d05(reactApplicationContext);
            case 6:
                return new z35();
            case 7:
                return new t66();
            default:
                return new g77();
        }
    }

    @Override // defpackage.l70
    public final nm2 g(mm2 mm2Var) {
        switch (this.e) {
            case 0:
                return new gb2((fb2) mm2Var);
            case 1:
                return new wt2((vt2) mm2Var);
            case 2:
                return new fy3((ey3) mm2Var);
            case 3:
                return new c14((b14) mm2Var);
            case 4:
                return new yj4((fl4) mm2Var);
            case 5:
                return new e05((d05) mm2Var);
            case 6:
                return new a45((z35) mm2Var);
            case 7:
                return new a45((t66) mm2Var);
            default:
                return new gb2((g77) mm2Var);
        }
    }

    @Override // defpackage.l70
    public final String p() {
        switch (this.e) {
            case 0:
                return "FlingGestureHandler";
            case 1:
                return "HoverGestureHandler";
            case 2:
                return "LongPressGestureHandler";
            case 3:
                return "ManualGestureHandler";
            case 4:
                return "NativeViewGestureHandler";
            case 5:
                return "PanGestureHandler";
            case 6:
                return "PinchGestureHandler";
            case 7:
                return "RotationGestureHandler";
            default:
                return "TapGestureHandler";
        }
    }

    @Override // defpackage.l70
    public final Class r() {
        switch (this.e) {
            case 0:
                return fb2.class;
            case 1:
                return vt2.class;
            case 2:
                return ey3.class;
            case 3:
                return b14.class;
            case 4:
                return fl4.class;
            case 5:
                return d05.class;
            case 6:
                return z35.class;
            case 7:
                return t66.class;
            default:
                return g77.class;
        }
    }
}
