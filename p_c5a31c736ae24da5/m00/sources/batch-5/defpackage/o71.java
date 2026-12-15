package defpackage;

import android.graphics.Matrix;
import android.graphics.PointF;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.bridge.Dynamic;
import java.io.File;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class o71 implements mg0, zt0, yn0, x93, cs7, qt0, d00, ou4, sr7 {
    public static int M;
    public static o71 y;
    public final /* synthetic */ int x;
    public static final o71 z = new o71(1);
    public static final o71 A = new o71(2);
    public static final o71 B = new o71(3);
    public static final o71 C = new o71(4);
    public static final o71 D = new o71(5);
    public static final o71 E = new o71(6);
    public static final o71 F = new o71(7);
    public static final o71 G = new o71(8);
    public static final o71 H = new o71(9);
    public static final /* synthetic */ o71 I = new o71(10);
    public static final zr0 J = new zr0("PackageViewDescriptorFactory", 1);
    public static final o71 K = new o71(11);
    public static final o71 L = new o71(12);
    public static final /* synthetic */ o71 N = new o71(13);

    public /* synthetic */ o71(int i) {
        this.x = i;
    }

    public static final ug0 a(o71 o71Var, String str) {
        ug0 ug0Var = new ug0(str);
        ug0.d.put(str, ug0Var);
        return ug0Var;
    }

    public static final boolean c(int i) {
        PointF pointF = om2.p;
        return i == 3 || i == 1 || i == 5;
    }

    public static final boolean e(mm2 mm2Var, mm2 mm2Var2) {
        PointF pointF = om2.p;
        mm2Var.getClass();
        mm2Var2.getClass();
        int[] iArr = mm2Var.a;
        int length = iArr.length;
        for (int i = 0; i < length; i++) {
            if (iArr[i] != -1 && mm2Var2.a[i] != -1) {
                if (mm2Var == mm2Var2 || mm2Var.H(mm2Var2) || mm2Var2.H(mm2Var)) {
                    return false;
                }
                if (mm2Var == mm2Var2) {
                    return true;
                }
                if (mm2Var.M || mm2Var.h == 4) {
                    return mm2Var.F(mm2Var2);
                }
                return true;
            }
        }
        return false;
    }

    public static final boolean h(mm2 mm2Var, mm2 mm2Var2) {
        qj5 qj5Var;
        int[] iArr;
        PointF pointF = om2.p;
        if (mm2Var != mm2Var2) {
            mm2Var.getClass();
            mm2Var2.getClass();
            if (mm2Var2 != mm2Var && (qj5Var = mm2Var.H) != null && (iArr = (int[]) qj5Var.a.get(mm2Var.d)) != null) {
                for (int i : iArr) {
                    if (i == mm2Var2.d) {
                        return true;
                    }
                }
            }
            if (mm2Var2.I(mm2Var)) {
                return true;
            }
        }
        return false;
    }

    public static final boolean j(View view, float[] fArr) {
        PointF pointF = om2.p;
        return (!(view instanceof ViewGroup) || (view.getBackground() != null) || (view.getParent() instanceof lj5)) && q(view, fArr[0], fArr[1]);
    }

    public static r10 n(d23 d23Var) {
        d23Var.getClass();
        return new r10(d23Var.b.toString(), d23Var.h, d23Var.i, d23Var.g, null, null);
    }

    public static qp6 o(d23 d23Var, Uri uri) {
        d23Var.getClass();
        return new qp6(uri.toString());
    }

    public static r10 p(d23 d23Var) {
        ja0 ja0Var;
        String name;
        g95 g95Var = d23Var.p;
        if (g95Var != null) {
            ja0 ja0VarB = g95Var.b();
            name = g95Var.getClass().getName();
            ja0Var = ja0VarB;
        } else {
            ja0Var = null;
            name = null;
        }
        return new r10(d23Var.b.toString(), d23Var.h, d23Var.i, d23Var.g, ja0Var, name);
    }

    public static boolean q(View view, float f, float f2) {
        return 0.0f <= f && f <= ((float) view.getWidth()) && 0.0f <= f2 && f2 <= ((float) view.getHeight());
    }

    public static pq3 r(Dynamic dynamic, boolean z2) {
        dynamic.getClass();
        int i = oq3.a[dynamic.getType().ordinal()];
        if (i == 1) {
            double dAsDouble = dynamic.asDouble();
            if (dAsDouble >= 0.0d || z2) {
                return new pq3((float) dAsDouble, qq3.x);
            }
        } else {
            if (i != 2) {
                g12.s("ReactNative", "Unsupported type for radius property: " + dynamic.getType());
                return null;
            }
            String strAsString = dynamic.asString();
            if (strAsString == null || !u17.a0(strAsString, "%", false)) {
                g12.s("ReactNative", "Invalid string value: " + strAsString);
                return null;
            }
            try {
                float f = Float.parseFloat(strAsString.substring(0, strAsString.length() - 1));
                if (f >= 0.0f || z2) {
                    return new pq3(f, qq3.y);
                }
            } catch (NumberFormatException unused) {
                g12.s("ReactNative", "Invalid percentage format: ".concat(strAsString));
                return null;
            }
        }
        return null;
    }

    public static dt6 s(db0 db0Var) {
        while (db0Var instanceof fb0) {
            fb0 fb0Var = (fb0) db0Var;
            if (fb0Var.k() != 2) {
                break;
            }
            Collection collectionI = fb0Var.i();
            collectionI.getClass();
            db0Var = (fb0) gl0.S0(collectionI);
            if (db0Var == null) {
                return null;
            }
        }
        return db0Var.e();
    }

    public static void t(float f, float f2, ViewGroup viewGroup, View view, PointF pointF) {
        pointF.getClass();
        float scrollX = (f + viewGroup.getScrollX()) - view.getLeft();
        float scrollY = (f2 + viewGroup.getScrollY()) - view.getTop();
        Matrix matrix = view.getMatrix();
        if (!matrix.isIdentity()) {
            float[] fArr = om2.q;
            fArr[0] = scrollX;
            fArr[1] = scrollY;
            Matrix matrix2 = om2.r;
            matrix.invert(matrix2);
            matrix2.mapPoints(fArr);
            float f3 = fArr[0];
            scrollY = fArr[1];
            scrollX = f3;
        }
        pointF.set(scrollX, scrollY);
    }

    public Object A0(se3 se3Var, float f) {
        boolean z2 = se3Var.p() == 1;
        if (z2) {
            se3Var.t0();
        }
        float fNextDouble = (float) se3Var.nextDouble();
        float fNextDouble2 = (float) se3Var.nextDouble();
        while (se3Var.hasNext()) {
            se3Var.x();
        }
        if (z2) {
            se3Var.n0();
        }
        return new ld6((fNextDouble / 100.0f) * f, (fNextDouble2 / 100.0f) * f);
    }

    public Object S(Object obj) {
        switch (this.x) {
            case 5:
                return uo4.h(2, obj);
            case 6:
                File file = (File) obj;
                if (file == null) {
                    return null;
                }
                String absolutePath = file.getAbsolutePath();
                absolutePath.getClass();
                return absolutePath;
            default:
                gm5 gm5Var = (gm5) obj;
                if (gm5Var != null) {
                    return gm5Var.a();
                }
                return null;
        }
    }

    public Object d(sa6 sa6Var) {
        Object objN = sa6Var.n(new nh5(mr3.class, Executor.class));
        objN.getClass();
        return to.h((Executor) objN);
    }

    public Object f(p77 p77Var) throws IOException {
        if (p77Var.g()) {
            return (Bundle) p77Var.e();
        }
        if (Log.isLoggable("Rpc", 3)) {
            Log.d("Rpc", "Error making request: ".concat(String.valueOf(p77Var.d())));
        }
        throw new IOException("SERVICE_NOT_AVAILABLE", p77Var.d());
    }

    @Override // defpackage.sr7
    public int g(Object obj) {
        return ((bk0) obj).r0();
    }

    public i56 getReturnType() {
        switch (this.x) {
            case 5:
                return i56.y;
            case 6:
                return i56.B;
            default:
                return i56.E;
        }
    }

    public Object i(Object obj) {
        return (o46) obj;
    }

    public boolean k(f51 f51Var, f51 f51Var2, boolean z2) {
        if ((f51Var instanceof if4) && (f51Var2 instanceof if4)) {
            return t73.d(((if4) f51Var).o(), ((if4) f51Var2).o());
        }
        if ((f51Var instanceof ai7) && (f51Var2 instanceof ai7)) {
            return l((ai7) f51Var, (ai7) f51Var2, z2, d1.G);
        }
        if (!(f51Var instanceof db0) || !(f51Var2 instanceof db0)) {
            return ((f51Var instanceof oz4) && (f51Var2 instanceof oz4)) ? t73.d(((pz4) ((oz4) f51Var)).C, ((pz4) ((oz4) f51Var2)).C) : t73.d(f51Var, f51Var2);
        }
        db0 db0Var = (db0) f51Var;
        db0 db0Var2 = (db0) f51Var2;
        if (!db0Var.equals(db0Var2)) {
            if (t73.d(db0Var.getName(), db0Var2.getName()) && ((!(db0Var instanceof z94) || !(db0Var2 instanceof z94) || ((z94) db0Var).A() == ((z94) db0Var2).A()) && ((!t73.d(db0Var.h(), db0Var2.h()) || (z2 && t73.d(s(db0Var), s(db0Var2)))) && !ye1.n(db0Var) && !ye1.n(db0Var2)))) {
                f51 f51VarH = db0Var.h();
                f51 f51VarH2 = db0Var2.h();
                if (((f51VarH instanceof fb0) || (f51VarH2 instanceof fb0)) ? false : k(f51VarH, f51VarH2, z2)) {
                    xy4 xy4Var = new xy4(new dk8(db0Var, db0Var2, z2));
                    if (xy4Var.m(db0Var, db0Var2, null, true).b() != 1 || xy4Var.m(db0Var2, db0Var, null, true).b() != 1) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public boolean l(ai7 ai7Var, ai7 ai7Var2, boolean z2, Function2 function2) {
        ai7Var.getClass();
        ai7Var2.getClass();
        if (ai7Var.equals(ai7Var2)) {
            return true;
        }
        if (t73.d(ai7Var.h(), ai7Var2.h())) {
            return false;
        }
        f51 f51VarH = ai7Var.h();
        f51 f51VarH2 = ai7Var2.h();
        return (((f51VarH instanceof fb0) || (f51VarH2 instanceof fb0)) ? ((Boolean) function2.invoke(f51VarH, f51VarH2)).booleanValue() : k(f51VarH, f51VarH2, z2)) && ai7Var.getIndex() == ai7Var2.getIndex();
    }

    public synchronized ug0 m(String str) {
        ug0 ug0Var;
        String strConcat;
        try {
            str.getClass();
            LinkedHashMap linkedHashMap = ug0.d;
            ug0Var = (ug0) linkedHashMap.get(str);
            if (ug0Var == null) {
                if (u17.h0(str, "TLS_", false)) {
                    strConcat = "SSL_".concat(str.substring(4));
                } else {
                    strConcat = u17.h0(str, "SSL_", false) ? "TLS_".concat(str.substring(4)) : str;
                }
                ug0Var = (ug0) linkedHashMap.get(strConcat);
                if (ug0Var == null) {
                    ug0Var = new ug0(str);
                }
                linkedHashMap.put(str, ug0Var);
            }
        } catch (Throwable th) {
            throw th;
        }
        return ug0Var;
    }

    public Object t0() {
        return new ArrayDeque();
    }

    public long b(long j) {
        return j;
    }
}
