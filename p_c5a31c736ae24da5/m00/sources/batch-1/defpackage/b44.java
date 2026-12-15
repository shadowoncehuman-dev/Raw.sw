package defpackage;

import android.adservices.measurement.MeasurementManager;
import android.net.Uri;
import android.view.InputEvent;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class b44 {
    public final MeasurementManager a;

    public b44(MeasurementManager measurementManager) {
        measurementManager.getClass();
        this.a = measurementManager;
    }

    public static Object b(b44 b44Var, rd1 rd1Var, rt0<? super Unit> rt0Var) {
        new xc0(1, ej2.u(rt0Var)).u();
        MeasurementManager measurementManager = b44Var.a;
        throw null;
    }

    public static Object d(b44 b44Var, rt0<? super Integer> rt0Var) {
        xc0 xc0Var = new xc0(1, ej2.u(rt0Var));
        xc0Var.u();
        b44Var.a.getMeasurementApiStatus(new wj(2), new ut0(xc0Var));
        return xc0Var.s();
    }

    public static Object g(b44 b44Var, gt6 gt6Var, rt0<? super Unit> rt0Var) {
        li liVar = new li(20, null, b44Var);
        yd6 yd6Var = new yd6(rt0Var, rt0Var.getContext());
        Object objU = qx4.U(yd6Var, true, yd6Var, liVar);
        return objU == ov0.x ? objU : Unit.INSTANCE;
    }

    public static Object h(b44 b44Var, Uri uri, InputEvent inputEvent, rt0<? super Unit> rt0Var) {
        xc0 xc0Var = new xc0(1, ej2.u(rt0Var));
        xc0Var.u();
        b44Var.a.registerSource(uri, inputEvent, new wj(2), new ut0(xc0Var));
        Object objS = xc0Var.s();
        return objS == ov0.x ? objS : Unit.INSTANCE;
    }

    public static Object j(b44 b44Var, Uri uri, rt0<? super Unit> rt0Var) {
        xc0 xc0Var = new xc0(1, ej2.u(rt0Var));
        xc0Var.u();
        is.j(b44Var.a, uri, new wj(2), new ut0(xc0Var));
        Object objS = xc0Var.s();
        return objS == ov0.x ? objS : Unit.INSTANCE;
    }

    public static Object l(b44 b44Var, x18 x18Var, rt0<? super Unit> rt0Var) {
        new xc0(1, ej2.u(rt0Var)).u();
        MeasurementManager measurementManager = b44Var.a;
        throw null;
    }

    public static Object n(b44 b44Var, y18 y18Var, rt0<? super Unit> rt0Var) {
        new xc0(1, ej2.u(rt0Var)).u();
        MeasurementManager measurementManager = b44Var.a;
        throw null;
    }

    public Object a(rd1 rd1Var, rt0<? super Unit> rt0Var) {
        return b(this, rd1Var, rt0Var);
    }

    public Object c(rt0<? super Integer> rt0Var) {
        return d(this, rt0Var);
    }

    public Object e(gt6 gt6Var, rt0<? super Unit> rt0Var) {
        return g(this, gt6Var, rt0Var);
    }

    public Object f(Uri uri, InputEvent inputEvent, rt0<? super Unit> rt0Var) {
        return h(this, uri, inputEvent, rt0Var);
    }

    public Object i(Uri uri, rt0<? super Unit> rt0Var) {
        return j(this, uri, rt0Var);
    }

    public Object k(x18 x18Var, rt0<? super Unit> rt0Var) {
        return l(this, x18Var, rt0Var);
    }

    public Object m(y18 y18Var, rt0<? super Unit> rt0Var) {
        return n(this, y18Var, rt0Var);
    }
}
