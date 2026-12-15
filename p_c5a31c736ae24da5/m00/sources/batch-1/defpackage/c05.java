package defpackage;

import android.util.Log;
import com.facebook.imageutils.JfifUtil;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.exception.DynamicCastException;
import expo.modules.kotlin.exception.UnexpectedException;
import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.jni.SingleType;
import expo.modules.kotlin.records.Record;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class c05 extends no1 {
    public final /* synthetic */ int a;
    public final lh7 b;
    public final Object c;

    /* JADX WARN: Code duplicated, block: B:23:0x0074 */
    /* JADX WARN: Code duplicated, block: B:26:0x0083 */
    /* JADX WARN: Code duplicated, block: B:28:0x0087 */
    /* JADX WARN: Code duplicated, block: B:31:0x009f */
    /* JADX WARN: Code duplicated, block: B:33:0x00a7 */
    /* JADX WARN: Code duplicated, block: B:36:0x00bc */
    /* JADX WARN: Code duplicated, block: B:40:0x00c8 */
    /* JADX WARN: Code duplicated, block: B:42:0x00db */
    /* JADX WARN: Code duplicated, block: B:44:0x00e1 */
    /* JADX WARN: Code duplicated, block: B:46:0x00e5 */
    /* JADX WARN: Code duplicated, block: B:56:0x00b8 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [dr1] */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.util.List] */
    public c05(kh7 kh7Var, lh7 lh7Var, int i) throws Throwable {
        y73 y73Var;
        Throwable th;
        ?? r6;
        ?? arrayList;
        Object objE0;
        hh7 hh7VarA;
        lh7 lh7Var2;
        em5 em5Var;
        Object objE1;
        int i2;
        int i3;
        this.a = i;
        lh7Var.getClass();
        switch (i) {
            case 1:
                this.b = lh7Var;
                em5 em5Var2 = lh7Var.a;
                if (em5Var2.b() != null) {
                    y73Var = new y73(kh7Var, lh7Var, 0);
                } else {
                    Log.w("ExpoModulesCore", "Introspectable data is missing for " + em5Var2.a() + ". Falling back to reflection-based conversion, which may have performance implications. To fix this, ensure that the Record class is properly annotated with expo.modules.kotlin.types.Introspectable and that the necessary metadata is available at runtime.");
                    y73Var = new y73(kh7Var, lh7Var, 1);
                }
                this.c = y73Var;
                return;
            default:
                this.b = lh7Var;
                em5 em5Var3 = lh7Var.a;
                boolean z = em5Var3 instanceof cm5;
                dm5 dm5Var = dm5.a;
                ?? arrayList2 = dr1.x;
                if (!z) {
                    if (em5Var3 instanceof bm5) {
                        ArrayList arrayList3 = ((bm5) em5Var3).d;
                        arrayList = new ArrayList(il0.j0(arrayList3, 10));
                        int i4 = 0;
                        for (Object obj : arrayList3) {
                            int i5 = i4 + 1;
                            if (i4 < 0) {
                                hl0.c0();
                                throw null;
                            }
                            arrayList.add(new lh7((em5) obj, new kp(i4, 2, lh7Var)));
                            i4 = i5;
                        }
                    } else {
                        th = null;
                        if (!t73.d(em5Var3, dm5Var)) {
                            c82.b();
                            throw null;
                        }
                        r6 = arrayList2;
                    }
                    objE0 = gl0.E0(0, r6);
                    if (objE0 != null) {
                        p70.s("The pair type should contain the type of the first parameter.");
                        throw th;
                    }
                    hh7VarA = kh7Var.a((lh7) objE0);
                    lh7Var2 = this.b;
                    em5Var = lh7Var2.a;
                    if (!(em5Var instanceof cm5)) {
                        if (em5Var instanceof bm5) {
                            ArrayList arrayList4 = ((bm5) em5Var).d;
                            arrayList2 = new ArrayList(il0.j0(arrayList4, 10));
                            i2 = 0;
                            for (Object obj2 : arrayList4) {
                                i3 = i2 + 1;
                                if (i2 >= 0) {
                                    hl0.c0();
                                    throw th;
                                }
                                arrayList2.add(new lh7((em5) obj2, new kp(i2, 2, lh7Var2)));
                                i2 = i3;
                            }
                        } else if (!t73.d(em5Var, dm5Var)) {
                            c82.b();
                            throw th;
                        }
                    }
                    objE1 = gl0.E0(1, arrayList2);
                    if (objE1 != null) {
                        this.c = hl0.T(new hh7[]{hh7VarA, kh7Var.a((lh7) objE1)});
                        return;
                    } else {
                        p70.s("The pair type should contain the type of the second parameter.");
                        throw th;
                    }
                }
                arrayList = arrayList2;
                th = null;
                r6 = arrayList;
                objE0 = gl0.E0(0, r6);
                if (objE0 != null) {
                    p70.s("The pair type should contain the type of the first parameter.");
                    throw th;
                }
                hh7VarA = kh7Var.a((lh7) objE0);
                lh7Var2 = this.b;
                em5Var = lh7Var2.a;
                if (!(em5Var instanceof cm5)) {
                    if (em5Var instanceof bm5) {
                        ArrayList arrayList5 = ((bm5) em5Var).d;
                        arrayList2 = new ArrayList(il0.j0(arrayList5, 10));
                        i2 = 0;
                        while (r6.hasNext()) {
                            i3 = i2 + 1;
                            if (i2 >= 0) {
                                hl0.c0();
                                throw th;
                            }
                            arrayList2.add(new lh7((em5) obj2, new kp(i2, 2, lh7Var2)));
                            i2 = i3;
                        }
                    } else if (!t73.d(em5Var, dm5Var)) {
                        c82.b();
                        throw th;
                    }
                }
                objE1 = gl0.E0(1, arrayList2);
                if (objE1 != null) {
                    this.c = hl0.T(new hh7[]{hh7VarA, kh7Var.a((lh7) objE1)});
                    return;
                } else {
                    p70.s("The pair type should contain the type of the second parameter.");
                    throw th;
                }
        }
    }

    @Override // defpackage.jp4, defpackage.hh7
    public final boolean a() {
        switch (this.a) {
        }
        return false;
    }

    @Override // defpackage.hh7
    public final ExpectedType c() {
        switch (this.a) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                return new ExpectedType(new SingleType[]{new SingleType(aw0.I, null)});
            default:
                return new ExpectedType(new aw0[]{aw0.J});
        }
    }

    @Override // defpackage.no1
    public final Object e(Object obj, mh mhVar, boolean z) {
        switch (this.a) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                if (!(obj instanceof ReadableArray)) {
                    return (Pair) obj;
                }
                ReadableArray readableArray = (ReadableArray) obj;
                return new Pair(g(mhVar, readableArray, 0, z), g(mhVar, readableArray, 1, z));
            default:
                ko8 ko8Var = (ko8) this.c;
                if (obj instanceof ReadableMap) {
                    return ko8Var.B0((ReadableMap) obj, mhVar, z);
                }
                return obj instanceof Map ? ko8Var.A0((Map) obj, mhVar, z) : (Record) obj;
        }
    }

    @Override // defpackage.no1
    public final Object f(Dynamic dynamic, mh mhVar, boolean z) throws ew5, DynamicCastException {
        CodedException unexpectedException;
        switch (this.a) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                ReadableArray readableArrayAsArray = dynamic.asArray();
                if (readableArrayAsArray != null) {
                    return new Pair(g(mhVar, readableArrayAsArray, 0, z), g(mhVar, readableArrayAsArray, 1, z));
                }
                throw new DynamicCastException(iz5.a.b(ReadableArray.class));
            default:
                try {
                    ReadableMap readableMapAsMap = dynamic.asMap();
                    if (readableMapAsMap != null) {
                        return ((ko8) this.c).B0(readableMapAsMap, mhVar, z);
                    }
                    throw new DynamicCastException(iz5.a.b(ReadableMap.class));
                } catch (Throwable th) {
                    if (th instanceof CodedException) {
                        unexpectedException = (CodedException) th;
                    } else if (th instanceof ok0) {
                        ok0 ok0Var = (ok0) th;
                        unexpectedException = new CodedException("ERR_UNSPECIFIED_ANDROID_EXCEPTION", ok0Var.getMessage(), ok0Var.getCause());
                    } else {
                        unexpectedException = new UnexpectedException(th);
                    }
                    lh7 lh7Var = this.b;
                    lh7Var.getClass();
                    throw new ew5("Cannot create a record of the type: '" + lh7Var + "'.", unexpectedException);
                }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [dr1] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.util.ArrayList] */
    public Object g(mh mhVar, ReadableArray readableArray, int i, boolean z) {
        Dynamic dynamic = readableArray.getDynamic(i);
        try {
            Object objB = ((hh7) ((List) this.c).get(i)).b(dynamic, mhVar, z);
            dynamic.recycle();
            return objB;
        } catch (Throwable th) {
            try {
                CodedException codedException = th instanceof CodedException ? (CodedException) th : th instanceof ok0 ? new CodedException("ERR_UNSPECIFIED_ANDROID_EXCEPTION", ((ok0) th).getMessage(), ((ok0) th).getCause()) : new UnexpectedException(th);
                lh7 lh7Var = this.b;
                em5 em5Var = lh7Var.a;
                boolean z2 = em5Var instanceof cm5;
                ?? arrayList = dr1.x;
                if (!z2) {
                    if (em5Var instanceof bm5) {
                        ArrayList arrayList2 = ((bm5) em5Var).d;
                        arrayList = new ArrayList(il0.j0(arrayList2, 10));
                        int i2 = 0;
                        for (Object obj : arrayList2) {
                            int i3 = i2 + 1;
                            if (i2 < 0) {
                                hl0.c0();
                                throw null;
                            }
                            arrayList.add(new lh7((em5) obj, new kp(i2, 2, lh7Var)));
                            i2 = i3;
                        }
                    } else if (!t73.d(em5Var, dm5.a)) {
                        throw new dp4();
                    }
                }
                throw new dl0(lh7Var, (lh7) arrayList.get(i), dynamic.getType(), codedException);
            } catch (Throwable th2) {
                dynamic.recycle();
                throw th2;
            }
        }
    }
}
