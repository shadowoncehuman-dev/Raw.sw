package defpackage;

import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableMap;
import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.exception.UnexpectedException;
import expo.modules.kotlin.records.Record;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class y73 extends ko8 {
    public final z47 A;
    public final /* synthetic */ int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y73(kh7 kh7Var, lh7 lh7Var, int i) {
        super(kh7Var, lh7Var);
        this.z = i;
        lh7Var.getClass();
        switch (i) {
            case 1:
                super(kh7Var, lh7Var);
                this.A = new z47(new kh(lh7Var, 13, kh7Var));
                break;
            default:
                this.A = new z47(new kh(this, 6, kh7Var));
                break;
        }
    }

    public final Record A0(Map map, mh mhVar, boolean z) throws IllegalAccessException, i32, n32 {
        CodedException unexpectedException;
        Iterator it;
        CodedException unexpectedException2;
        int i = this.z;
        Class cls = Double.TYPE;
        Class cls2 = Float.TYPE;
        Class cls3 = Long.TYPE;
        Class cls4 = Integer.TYPE;
        z47 z47Var = this.A;
        switch (i) {
            case 0:
                Object objD = M0(yh7.t(((lh7) ((ko8) this).y).a.a())).d();
                for (w73 w73Var : (List) z47Var.getValue()) {
                    String str = w73Var.a;
                    lh7 lh7Var = w73Var.b;
                    if (map.containsKey(str)) {
                        Object objValueOf = map.get(str);
                        if (objValueOf instanceof Number) {
                            Class clsA = lh7Var.a.a();
                            if (t73.d(clsA, cls4)) {
                                objValueOf = Integer.valueOf(((Number) objValueOf).intValue());
                            } else if (t73.d(clsA, cls3)) {
                                objValueOf = Long.valueOf(((Number) objValueOf).longValue());
                            } else if (t73.d(clsA, cls2)) {
                                objValueOf = Float.valueOf(((Number) objValueOf).floatValue());
                            } else {
                                objValueOf = t73.d(clsA, cls) ? Double.valueOf(((Number) objValueOf).doubleValue()) : (Number) objValueOf;
                            }
                        }
                        try {
                            w73Var.c.invoke(objD, w73Var.d.b(objValueOf, mhVar, z));
                        } catch (Throwable th) {
                            if (th instanceof CodedException) {
                                unexpectedException = (CodedException) th;
                            } else if (th instanceof ok0) {
                                ok0 ok0Var = (ok0) th;
                                unexpectedException = new CodedException("ERR_UNSPECIFIED_ANDROID_EXCEPTION", ok0Var.getMessage(), ok0Var.getCause());
                            } else {
                                unexpectedException = new UnexpectedException(th);
                            }
                            throw new i32(w73Var.a, lh7Var, objValueOf, unexpectedException);
                        }
                    } else if (w73Var.e) {
                        throw new n32(str);
                    }
                }
                objD.getClass();
                return (Record) objD;
            default:
                lh7 lh7Var2 = (lh7) ((ko8) this).y;
                Object objD2 = M0(yh7.t(lh7Var2.a.a())).d();
                Iterator it2 = ((Map) z47Var.getValue()).entrySet().iterator();
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) it2.next();
                    oj3 oj3Var = (oj3) entry.getKey();
                    pz5 pz5Var = (pz5) entry.getValue();
                    Object obj = pz5Var.b;
                    if (map.containsKey(obj)) {
                        Object objValueOf2 = map.get(obj);
                        if (objValueOf2 instanceof Number) {
                            zh3 zh3VarL = oj3Var.getReturnType().l();
                            jz5 jz5Var = iz5.a;
                            it = it2;
                            if (t73.d(zh3VarL, jz5Var.b(cls4))) {
                                objValueOf2 = Integer.valueOf(((Number) objValueOf2).intValue());
                            } else if (t73.d(zh3VarL, jz5Var.b(cls3))) {
                                objValueOf2 = Long.valueOf(((Number) objValueOf2).longValue());
                            } else if (t73.d(zh3VarL, jz5Var.b(cls2))) {
                                objValueOf2 = Float.valueOf(((Number) objValueOf2).floatValue());
                            } else {
                                objValueOf2 = t73.d(zh3VarL, jz5Var.b(cls)) ? Double.valueOf(((Number) objValueOf2).doubleValue()) : (Number) objValueOf2;
                            }
                        } else {
                            it = it2;
                        }
                        Field fieldO = oc8.o(oj3Var);
                        fieldO.getClass();
                        try {
                            Object objB = pz5Var.a.b(objValueOf2, mhVar, z);
                            fieldO.setAccessible(true);
                            fieldO.set(objD2, objB);
                        } catch (Throwable th2) {
                            if (th2 instanceof CodedException) {
                                unexpectedException2 = (CodedException) th2;
                            } else if (th2 instanceof ok0) {
                                ok0 ok0Var2 = (ok0) th2;
                                unexpectedException2 = new CodedException("ERR_UNSPECIFIED_ANDROID_EXCEPTION", ok0Var2.getMessage(), ok0Var2.getCause());
                            } else {
                                unexpectedException2 = new UnexpectedException(th2);
                            }
                            throw new i32(oj3Var.getName(), oj3Var.getReturnType(), lh7Var2, unexpectedException2);
                        }
                    } else {
                        if (pz5Var.c) {
                            throw new n32(oj3Var);
                        }
                        it = it2;
                    }
                    it2 = it;
                }
                objD2.getClass();
                return (Record) objD2;
        }
    }

    public final Record B0(ReadableMap readableMap, mh mhVar, boolean z) throws n32 {
        int i = this.z;
        z47 z47Var = this.A;
        switch (i) {
            case 0:
                lh7 lh7Var = (lh7) ((ko8) this).y;
                Object objD = M0(yh7.t(lh7Var.a.a())).d();
                for (w73 w73Var : (List) z47Var.getValue()) {
                    String str = w73Var.a;
                    if (readableMap.hasKey(str)) {
                        Dynamic dynamic = readableMap.getDynamic(str);
                        try {
                            try {
                                w73Var.c.invoke(objD, w73Var.d.b(dynamic, mhVar, z));
                                dynamic.recycle();
                            } catch (Throwable th) {
                                dynamic.recycle();
                                throw th;
                            }
                        } catch (Throwable th2) {
                            throw new i32(w73Var.a, w73Var.b, lh7Var, th2 instanceof CodedException ? (CodedException) th2 : th2 instanceof ok0 ? new CodedException("ERR_UNSPECIFIED_ANDROID_EXCEPTION", ((ok0) th2).getMessage(), ((ok0) th2).getCause()) : new UnexpectedException(th2));
                        }
                    } else if (w73Var.e) {
                        throw new n32(str);
                    }
                }
                objD.getClass();
                return (Record) objD;
            default:
                lh7 lh7Var2 = (lh7) ((ko8) this).y;
                Object objD2 = M0(yh7.t(lh7Var2.a.a())).d();
                for (Map.Entry entry : ((Map) z47Var.getValue()).entrySet()) {
                    oj3 oj3Var = (oj3) entry.getKey();
                    pz5 pz5Var = (pz5) entry.getValue();
                    String str2 = pz5Var.b;
                    if (readableMap.hasKey(str2)) {
                        Dynamic dynamic2 = readableMap.getDynamic(str2);
                        try {
                            Field fieldO = oc8.o(oj3Var);
                            fieldO.getClass();
                            try {
                                Object objB = pz5Var.a.b(dynamic2, mhVar, z);
                                fieldO.setAccessible(true);
                                fieldO.set(objD2, objB);
                                dynamic2.recycle();
                            } catch (Throwable th3) {
                                throw new i32(oj3Var.getName(), oj3Var.getReturnType(), lh7Var2, th3 instanceof CodedException ? (CodedException) th3 : th3 instanceof ok0 ? new CodedException("ERR_UNSPECIFIED_ANDROID_EXCEPTION", ((ok0) th3).getMessage(), ((ok0) th3).getCause()) : new UnexpectedException(th3));
                            }
                        } catch (Throwable th4) {
                            dynamic2.recycle();
                            throw th4;
                        }
                    } else if (pz5Var.c) {
                        throw new n32(oj3Var);
                    }
                }
                objD2.getClass();
                return (Record) objD2;
        }
    }
}
