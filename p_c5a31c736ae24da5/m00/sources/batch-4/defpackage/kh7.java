package defpackage;

import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.view.View;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import expo.modules.kotlin.jni.ArrayBuffer;
import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.jni.JavaScriptArrayBuffer;
import expo.modules.kotlin.jni.JavaScriptFunction;
import expo.modules.kotlin.jni.JavaScriptObject;
import expo.modules.kotlin.jni.JavaScriptValue;
import expo.modules.kotlin.jni.NativeArrayBuffer;
import expo.modules.kotlin.jni.worklets.Serializable;
import expo.modules.kotlin.jni.worklets.Worklet;
import expo.modules.kotlin.records.Record;
import expo.modules.kotlin.sharedobjects.SharedObject;
import expo.modules.kotlin.sharedobjects.SharedRef;
import expo.modules.kotlin.types.Either;
import expo.modules.kotlin.types.EitherOfFour;
import expo.modules.kotlin.types.EitherOfThree;
import expo.modules.kotlin.types.ValueOrUndefined;
import java.io.File;
import java.net.URI;
import java.net.URL;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class kh7 implements ih7 {
    public static final kh7 a = new kh7();
    public static final Map b;
    public static final Map c;
    public static final LinkedHashMap d;

    static {
        aw0 aw0Var = aw0.B;
        jh7 jh7Var = new jh7(new ExpectedType(new aw0[]{aw0Var}), 0);
        aw0 aw0Var2 = aw0.C;
        jh7 jh7Var2 = new jh7(new ExpectedType(new aw0[]{aw0Var2}), 1);
        aw0 aw0Var3 = aw0.A;
        jh7 jh7Var3 = new jh7(new ExpectedType(new aw0[]{aw0Var3}), 2);
        aw0 aw0Var4 = aw0.D;
        jh7 jh7Var4 = new jh7(new ExpectedType(new aw0[]{aw0Var4}), 3);
        aw0 aw0Var5 = aw0.E;
        jh7 jh7Var5 = new jh7(new ExpectedType(new aw0[]{aw0Var5}), 4);
        a80 a80Var = new a80(1);
        Map mapU = x14.U(new Pair[]{new Pair(Integer.TYPE, jh7Var), new Pair(Integer.class, jh7Var), new Pair(Long.TYPE, jh7Var2), new Pair(Long.class, jh7Var2), new Pair(Double.TYPE, jh7Var3), new Pair(Double.class, jh7Var3), new Pair(Float.TYPE, jh7Var4), new Pair(Float.class, jh7Var4), new Pair(Boolean.TYPE, jh7Var5), new Pair(Boolean.class, jh7Var5), new Pair(String.class, new jh7(new ExpectedType(new aw0[]{aw0.F}), 5)), new Pair(ReadableArray.class, new jh7(new ExpectedType(new aw0[]{aw0.I}), 6)), new Pair(ReadableMap.class, new jh7(new ExpectedType(new aw0[]{aw0.J}), 7)), new Pair(byte[].class, new a80(0)), new Pair(JavaScriptValue.class, new jh7(new ExpectedType(new aw0[]{aw0.H}), 9)), new Pair(JavaScriptObject.class, new jh7(new ExpectedType(new aw0[]{aw0.G}), 10)), new Pair(JavaScriptArrayBuffer.class, new jh7(new ExpectedType(new aw0[]{aw0.W}), 11)), new Pair(ArrayBuffer.class, new jh7(new ExpectedType(new aw0[]{aw0.Z}), 12)), new Pair(NativeArrayBuffer.class, new jh7(new ExpectedType(new aw0[]{aw0.X}), 13)), new Pair(Serializable.class, a80Var), new Pair(Worklet.class, new wa3(a80Var)), new Pair(e63.class, new vz(f63.x)), new Pair(a63.class, new vz(b63.x)), new Pair(c63.class, new vz(d63.x)), new Pair(vk7.class, new vz(wk7.x)), new Pair(xk7.class, new vz(yk7.x)), new Pair(rk7.class, new vz(sk7.x)), new Pair(tk7.class, new vz(uk7.x)), new Pair(ib2.class, new vz(jb2.x)), new Pair(kb2.class, new vz(lb2.x)), new Pair(tz.class, new vz(uz.x)), new Pair(xz.class, new vz(yz.x)), new Pair(si7.class, new ui7(new kj6(13))), new Pair(URL.class, new qd(8)), new Pair(Uri.class, new qd(9)), new Pair(URI.class, new qd(5)), new Pair(File.class, new qd(4)), new Pair(yn1.class, new qd(3)), new Pair(Object.class, new qd(0)), new Pair(Color.class, new qd(1)), new Pair(Unit.class, new a80(3)), new Pair(ev5.class, new qd(7)), new Pair(Dynamic.class, new jh7(new ExpectedType(new aw0[]{aw0.z}), 8))});
        if (Build.VERSION.SDK_INT >= 26) {
            mapU = x14.W(mapU, x14.U(new Pair[]{new Pair(gu5.f(), new qd(6)), new Pair(gu5.B(), new qd(2))}));
        }
        b = mapU;
        c = x14.U(new Pair[]{new Pair(int[].class, new jh7(q40.o(aw0Var), 14)), new Pair(long[].class, new jh7(q40.o(aw0Var2), 15)), new Pair(double[].class, new jh7(q40.o(aw0Var3), 16)), new Pair(float[].class, new jh7(q40.o(aw0Var4), 17)), new Pair(boolean[].class, new jh7(q40.o(aw0Var5), 18))});
        d = new LinkedHashMap();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4, types: [dr1] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.util.ArrayList] */
    public final hh7 a(lh7 lh7Var) throws te4 {
        boolean zIsEmpty;
        lh7Var.getClass();
        em5 em5Var = lh7Var.a;
        hh7 wkVar = (hh7) b.get(em5Var.a());
        if (wkVar == null) {
            Class clsA = em5Var.a();
            if (clsA.isArray() || Object[].class.isAssignableFrom(clsA)) {
                Class clsA2 = em5Var.a();
                if (t73.d(clsA2, boolean[].class) || t73.d(clsA2, byte[].class) || t73.d(clsA2, char[].class) || t73.d(clsA2, short[].class) || t73.d(clsA2, int[].class) || t73.d(clsA2, long[].class) || t73.d(clsA2, float[].class) || t73.d(clsA2, double[].class)) {
                    boolean z = em5Var instanceof cm5;
                    ?? arrayList = dr1.x;
                    if (!z) {
                        if (em5Var instanceof bm5) {
                            ArrayList arrayList2 = ((bm5) em5Var).d;
                            arrayList = new ArrayList(il0.j0(arrayList2, 10));
                            int i = 0;
                            for (Object obj : arrayList2) {
                                int i2 = i + 1;
                                if (i < 0) {
                                    hl0.c0();
                                    throw null;
                                }
                                arrayList.add(new lh7((em5) obj, new kp(i, 2, lh7Var)));
                                i = i2;
                            }
                        } else if (!em5Var.equals(dm5.a)) {
                            c82.b();
                            return null;
                        }
                    }
                    zIsEmpty = arrayList.isEmpty();
                } else {
                    zIsEmpty = false;
                }
                if (zIsEmpty) {
                    wkVar = (hh7) c.get(em5Var.a());
                    if (wkVar == null) {
                        throw new te4(lh7Var);
                    }
                } else {
                    wkVar = new wk(this, lh7Var, 0);
                }
            } else if (List.class.isAssignableFrom(clsA)) {
                wkVar = new wk(this, lh7Var, 1);
            } else if (Map.class.isAssignableFrom(clsA)) {
                wkVar = new wk(this, lh7Var, 2);
            } else if (Pair.class.isAssignableFrom(clsA)) {
                wkVar = new c05(this, lh7Var, 0);
            } else if (Set.class.isAssignableFrom(clsA)) {
                wkVar = new wk(this, lh7Var, 3);
            } else if (clsA.isEnum()) {
                wkVar = new ys1(clsA);
            } else {
                LinkedHashMap linkedHashMap = d;
                hh7 hh7Var = (hh7) linkedHashMap.get(clsA);
                if (hh7Var != null) {
                    wkVar = hh7Var;
                } else if (Record.class.isAssignableFrom(clsA)) {
                    c05 c05Var = new c05(this, lh7Var, 1);
                    linkedHashMap.put(clsA, c05Var);
                    wkVar = c05Var;
                } else if (View.class.isAssignableFrom(clsA)) {
                    wkVar = new wa3(lh7Var, 1);
                } else if (SharedRef.class.isAssignableFrom(clsA)) {
                    wkVar = new zn6(lh7Var);
                } else if (SharedObject.class.isAssignableFrom(clsA)) {
                    wkVar = new a80(2);
                } else if (JavaScriptFunction.class.isAssignableFrom(clsA)) {
                    wkVar = new wa3(lh7Var, 0);
                } else if (ValueOrUndefined.class.isAssignableFrom(clsA)) {
                    wkVar = new br4(this, lh7Var);
                } else {
                    Class clsA3 = em5Var.a();
                    if (!Either.class.isAssignableFrom(clsA3)) {
                        wkVar = null;
                    } else if (EitherOfFour.class.isAssignableFrom(clsA3)) {
                        wkVar = new np1(this, lh7Var);
                    } else {
                        wkVar = EitherOfThree.class.isAssignableFrom(clsA3) ? new op1(this, lh7Var) : new pp1(this, lh7Var);
                    }
                    if (wkVar == null) {
                        throw new te4(lh7Var);
                    }
                }
            }
        }
        return em5Var.isNullable() ? new br4(wkVar) : wkVar;
    }
}
