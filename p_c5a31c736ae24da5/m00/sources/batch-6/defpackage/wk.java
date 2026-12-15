package defpackage;

import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.DynamicFromObject;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.exception.DynamicCastException;
import expo.modules.kotlin.exception.UnexpectedException;
import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.jni.SingleType;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class wk extends no1 {
    public final /* synthetic */ int a;
    public final lh7 b;
    public final hh7 c;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [dr1] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v10, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.util.List] */
    public wk(kh7 kh7Var, lh7 lh7Var, int i) {
        ?? arrayList;
        this.a = i;
        dm5 dm5Var = dm5.a;
        ?? arrayList2 = dr1.x;
        int i2 = 0;
        lh7Var.getClass();
        switch (i) {
            case 1:
                this.b = lh7Var;
                em5 em5Var = lh7Var.a;
                if (!(em5Var instanceof cm5)) {
                    if (em5Var instanceof bm5) {
                        ArrayList arrayList3 = ((bm5) em5Var).d;
                        arrayList2 = new ArrayList(il0.j0(arrayList3, 10));
                        for (Object obj : arrayList3) {
                            int i3 = i2 + 1;
                            if (i2 < 0) {
                                hl0.c0();
                                throw null;
                            }
                            arrayList2.add(new lh7((em5) obj, new kp(i2, 2, lh7Var)));
                            i2 = i3;
                        }
                    } else if (!t73.d(em5Var, dm5Var)) {
                        c82.b();
                        throw null;
                    }
                }
                Object objB0 = gl0.B0(arrayList2);
                if (objB0 != null) {
                    this.c = kh7Var.a((lh7) objB0);
                    return;
                } else {
                    p70.s("The list type should contain the type of elements.");
                    throw null;
                }
            case 2:
                this.b = lh7Var;
                em5 em5Var2 = lh7Var.a;
                if (em5Var2 instanceof cm5) {
                    arrayList = arrayList2;
                } else if (em5Var2 instanceof bm5) {
                    ArrayList arrayList4 = ((bm5) em5Var2).d;
                    arrayList = new ArrayList(il0.j0(arrayList4, 10));
                    int i4 = 0;
                    for (Object obj2 : arrayList4) {
                        int i5 = i4 + 1;
                        if (i4 < 0) {
                            hl0.c0();
                            throw null;
                        }
                        arrayList.add(new lh7((em5) obj2, new kp(i4, 2, lh7Var)));
                        i4 = i5;
                    }
                } else {
                    if (!t73.d(em5Var2, dm5Var)) {
                        c82.b();
                        throw null;
                    }
                    arrayList = arrayList2;
                }
                boolean zD = t73.d(((lh7) gl0.B0(arrayList)).a.a(), String.class);
                lh7 lh7Var2 = this.b;
                if (!zD) {
                    em5 em5Var3 = lh7Var2.a;
                    if (!(em5Var3 instanceof cm5)) {
                        if (em5Var3 instanceof bm5) {
                            ArrayList arrayList5 = ((bm5) em5Var3).d;
                            arrayList2 = new ArrayList(il0.j0(arrayList5, 10));
                            for (Object obj3 : arrayList5) {
                                int i6 = i2 + 1;
                                if (i2 < 0) {
                                    hl0.c0();
                                    throw null;
                                }
                                arrayList2.add(new lh7((em5) obj3, new kp(i2, 2, lh7Var2)));
                                i2 = i6;
                            }
                        } else if (!t73.d(em5Var3, dm5Var)) {
                            c82.b();
                            throw null;
                        }
                    }
                    a66.c(gl0.B0(arrayList2), ".", "The map key type should be String, but received ");
                    throw null;
                }
                em5 em5Var4 = lh7Var2.a;
                if (!(em5Var4 instanceof cm5)) {
                    if (em5Var4 instanceof bm5) {
                        ArrayList arrayList6 = ((bm5) em5Var4).d;
                        arrayList2 = new ArrayList(il0.j0(arrayList6, 10));
                        for (Object obj4 : arrayList6) {
                            int i7 = i2 + 1;
                            if (i2 < 0) {
                                hl0.c0();
                                throw null;
                            }
                            arrayList2.add(new lh7((em5) obj4, new kp(i2, 2, lh7Var2)));
                            i2 = i7;
                        }
                    } else if (!t73.d(em5Var4, dm5Var)) {
                        c82.b();
                        throw null;
                    }
                }
                Object objE0 = gl0.E0(1, arrayList2);
                if (objE0 != null) {
                    this.c = kh7Var.a((lh7) objE0);
                    return;
                } else {
                    p70.s("The map type should contain the key type.");
                    throw null;
                }
            case 3:
                this.b = lh7Var;
                em5 em5Var5 = lh7Var.a;
                if (!(em5Var5 instanceof cm5)) {
                    if (em5Var5 instanceof bm5) {
                        ArrayList arrayList7 = ((bm5) em5Var5).d;
                        arrayList2 = new ArrayList(il0.j0(arrayList7, 10));
                        for (Object obj5 : arrayList7) {
                            int i8 = i2 + 1;
                            if (i2 < 0) {
                                hl0.c0();
                                throw null;
                            }
                            arrayList2.add(new lh7((em5) obj5, new kp(i2, 2, lh7Var)));
                            i2 = i8;
                        }
                    } else if (!t73.d(em5Var5, dm5Var)) {
                        c82.b();
                        throw null;
                    }
                }
                Object objB1 = gl0.B0(arrayList2);
                if (objB1 != null) {
                    this.c = kh7Var.a((lh7) objB1);
                    return;
                } else {
                    p70.s("The set type should contain the type of elements.");
                    throw null;
                }
            default:
                this.b = lh7Var;
                em5 em5Var6 = lh7Var.a;
                if (!(em5Var6 instanceof cm5)) {
                    if (em5Var6 instanceof bm5) {
                        ArrayList arrayList8 = ((bm5) em5Var6).d;
                        arrayList2 = new ArrayList(il0.j0(arrayList8, 10));
                        for (Object obj6 : arrayList8) {
                            int i9 = i2 + 1;
                            if (i2 < 0) {
                                hl0.c0();
                                throw null;
                            }
                            arrayList2.add(new lh7((em5) obj6, new kp(i2, 2, lh7Var)));
                            i2 = i9;
                        }
                    } else if (!t73.d(em5Var6, dm5Var)) {
                        c82.b();
                        throw null;
                    }
                }
                Object objD0 = gl0.D0(arrayList2);
                if (objD0 != null) {
                    this.c = kh7Var.a((lh7) objD0);
                    return;
                } else {
                    p70.s("The array type should contain the type of the elements.");
                    throw null;
                }
        }
    }

    public final boolean a() {
        switch (this.a) {
            case 0:
                return this.c.a();
            case 1:
                return this.c.a();
            case 2:
                return this.c.a();
            default:
                return false;
        }
    }

    public final ExpectedType c() {
        int i = this.a;
        hh7 hh7Var = this.c;
        switch (i) {
            case 0:
                ExpectedType expectedTypeC = hh7Var.c();
                expectedTypeC.getClass();
                return new ExpectedType(new SingleType[]{new SingleType(aw0.N, new ExpectedType[]{expectedTypeC})});
            case 1:
                ExpectedType expectedTypeC2 = hh7Var.c();
                expectedTypeC2.getClass();
                return new ExpectedType(new SingleType[]{new SingleType(aw0.O, new ExpectedType[]{expectedTypeC2})});
            case 2:
                ExpectedType expectedTypeC3 = hh7Var.c();
                expectedTypeC3.getClass();
                return new ExpectedType(new SingleType[]{new SingleType(aw0.P, new ExpectedType[]{expectedTypeC3})});
            default:
                ExpectedType expectedTypeC4 = hh7Var.c();
                expectedTypeC4.getClass();
                return new ExpectedType(new SingleType[]{new SingleType(aw0.O, new ExpectedType[]{expectedTypeC4})});
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [dr1] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v8, types: [java.util.ArrayList] */
    public final Object e(Object obj, mh mhVar, boolean z) throws dl0 {
        CodedException unexpectedException;
        CodedException codedException;
        CodedException unexpectedException2;
        CodedException codedException2;
        CodedException unexpectedException3;
        CodedException codedException3;
        CodedException unexpectedException4;
        CodedException codedException4;
        int i = this.a;
        dm5 dm5Var = dm5.a;
        int i2 = 0;
        lh7 lh7Var = this.b;
        hh7 hh7Var = this.c;
        ?? arrayList = dr1.x;
        switch (i) {
            case 0:
                if (hh7Var.a() && !z) {
                    return (Object[]) obj;
                }
                Object[] objArr = (Object[]) obj;
                ArrayList arrayList2 = new ArrayList(objArr.length);
                for (Object obj2 : objArr) {
                    try {
                        arrayList2.add(hh7Var.b(obj2, mhVar, z));
                    } catch (Throwable th) {
                        if (th instanceof CodedException) {
                            codedException = (CodedException) th;
                        } else {
                            if (th instanceof ok0) {
                                ok0 ok0Var = (ok0) th;
                                unexpectedException = new CodedException("ERR_UNSPECIFIED_ANDROID_EXCEPTION", ok0Var.getMessage(), ok0Var.getCause());
                            } else {
                                unexpectedException = new UnexpectedException(th);
                            }
                            codedException = unexpectedException;
                        }
                        em5 em5Var = lh7Var.a;
                        if (!(em5Var instanceof cm5)) {
                            if (em5Var instanceof bm5) {
                                ArrayList arrayList3 = ((bm5) em5Var).d;
                                arrayList = new ArrayList(il0.j0(arrayList3, 10));
                                for (Object obj3 : arrayList3) {
                                    int i3 = i2 + 1;
                                    if (i2 < 0) {
                                        hl0.c0();
                                        throw null;
                                    }
                                    arrayList.add(new lh7((em5) obj3, new kp(i2, 2, lh7Var)));
                                    i2 = i3;
                                }
                            } else if (!t73.d(em5Var, dm5Var)) {
                                c82.b();
                                return null;
                            }
                        }
                        lh7 lh7Var2 = (lh7) gl0.B0(arrayList);
                        obj2.getClass();
                        throw new dl0(lh7Var, lh7Var2, iz5.a.b(obj2.getClass()), codedException);
                    }
                }
                return arrayList2.toArray(new Object[0]);
            case 1:
                if (hh7Var.a() && !z) {
                    return (List) obj;
                }
                List list = (List) obj;
                ArrayList arrayList4 = new ArrayList(il0.j0(list, 10));
                for (Object obj4 : list) {
                    try {
                        arrayList4.add(hh7Var.b(obj4, mhVar, z));
                    } catch (Throwable th2) {
                        if (th2 instanceof CodedException) {
                            codedException2 = (CodedException) th2;
                        } else {
                            if (th2 instanceof ok0) {
                                ok0 ok0Var2 = (ok0) th2;
                                unexpectedException2 = new CodedException("ERR_UNSPECIFIED_ANDROID_EXCEPTION", ok0Var2.getMessage(), ok0Var2.getCause());
                            } else {
                                unexpectedException2 = new UnexpectedException(th2);
                            }
                            codedException2 = unexpectedException2;
                        }
                        em5 em5Var2 = lh7Var.a;
                        if (!(em5Var2 instanceof cm5)) {
                            if (em5Var2 instanceof bm5) {
                                ArrayList arrayList5 = ((bm5) em5Var2).d;
                                arrayList = new ArrayList(il0.j0(arrayList5, 10));
                                for (Object obj5 : arrayList5) {
                                    int i4 = i2 + 1;
                                    if (i2 < 0) {
                                        hl0.c0();
                                        throw null;
                                    }
                                    arrayList.add(new lh7((em5) obj5, new kp(i2, 2, lh7Var)));
                                    i2 = i4;
                                }
                            } else if (!t73.d(em5Var2, dm5Var)) {
                                c82.b();
                                return null;
                            }
                        }
                        lh7 lh7Var3 = (lh7) gl0.B0(arrayList);
                        obj4.getClass();
                        throw new dl0(lh7Var, lh7Var3, iz5.a.b(obj4.getClass()), codedException2);
                    }
                }
                return arrayList4;
            case 2:
                if (hh7Var.a() && !z) {
                    return (Map) obj;
                }
                Map map = (Map) obj;
                LinkedHashMap linkedHashMap = new LinkedHashMap(y14.Q(map.size()));
                for (Map.Entry entry : map.entrySet()) {
                    Object key = entry.getKey();
                    Object value = entry.getValue();
                    try {
                        linkedHashMap.put(key, hh7Var.b(value, mhVar, z));
                    } catch (Throwable th3) {
                        if (th3 instanceof CodedException) {
                            codedException3 = (CodedException) th3;
                        } else {
                            if (th3 instanceof ok0) {
                                ok0 ok0Var3 = (ok0) th3;
                                unexpectedException3 = new CodedException("ERR_UNSPECIFIED_ANDROID_EXCEPTION", ok0Var3.getMessage(), ok0Var3.getCause());
                            } else {
                                unexpectedException3 = new UnexpectedException(th3);
                            }
                            codedException3 = unexpectedException3;
                        }
                        em5 em5Var3 = lh7Var.a;
                        if (!(em5Var3 instanceof cm5)) {
                            if (em5Var3 instanceof bm5) {
                                ArrayList arrayList6 = ((bm5) em5Var3).d;
                                arrayList = new ArrayList(il0.j0(arrayList6, 10));
                                for (Object obj6 : arrayList6) {
                                    int i5 = i2 + 1;
                                    if (i2 < 0) {
                                        hl0.c0();
                                        throw null;
                                    }
                                    arrayList.add(new lh7((em5) obj6, new kp(i2, 2, lh7Var)));
                                    i2 = i5;
                                }
                            } else if (!t73.d(em5Var3, dm5Var)) {
                                c82.b();
                                return null;
                            }
                        }
                        lh7 lh7Var4 = (lh7) arrayList.get(1);
                        value.getClass();
                        throw new dl0(lh7Var, lh7Var4, iz5.a.b(value.getClass()), codedException3);
                    }
                }
                return linkedHashMap;
            default:
                if (hh7Var.a() && !z) {
                    return gl0.f1((List) obj);
                }
                List list2 = (List) obj;
                ArrayList arrayList7 = new ArrayList(il0.j0(list2, 10));
                for (Object obj7 : list2) {
                    try {
                        arrayList7.add(hh7Var.b(obj7, mhVar, z));
                    } catch (Throwable th4) {
                        if (th4 instanceof CodedException) {
                            codedException4 = (CodedException) th4;
                        } else {
                            if (th4 instanceof ok0) {
                                ok0 ok0Var4 = (ok0) th4;
                                unexpectedException4 = new CodedException("ERR_UNSPECIFIED_ANDROID_EXCEPTION", ok0Var4.getMessage(), ok0Var4.getCause());
                            } else {
                                unexpectedException4 = new UnexpectedException(th4);
                            }
                            codedException4 = unexpectedException4;
                        }
                        em5 em5Var4 = lh7Var.a;
                        if (!(em5Var4 instanceof cm5)) {
                            if (em5Var4 instanceof bm5) {
                                ArrayList arrayList8 = ((bm5) em5Var4).d;
                                arrayList = new ArrayList(il0.j0(arrayList8, 10));
                                for (Object obj8 : arrayList8) {
                                    int i6 = i2 + 1;
                                    if (i2 < 0) {
                                        hl0.c0();
                                        throw null;
                                    }
                                    arrayList.add(new lh7((em5) obj8, new kp(i2, 2, lh7Var)));
                                    i2 = i6;
                                }
                            } else if (!t73.d(em5Var4, dm5Var)) {
                                c82.b();
                                return null;
                            }
                        }
                        lh7 lh7Var5 = (lh7) gl0.B0(arrayList);
                        obj7.getClass();
                        throw new dl0(lh7Var, lh7Var5, iz5.a.b(obj7.getClass()), codedException4);
                    }
                }
                return gl0.f1(arrayList7);
        }
    }

    /* JADX WARN: Code duplicated, block: B:185:0x0371 */
    /* JADX WARN: Code duplicated, block: B:186:0x0374 */
    /* JADX WARN: Code duplicated, block: B:188:0x037c */
    /* JADX WARN: Code duplicated, block: B:189:0x037f */
    /* JADX WARN: Code duplicated, block: B:191:0x0387 */
    /* JADX WARN: Code duplicated, block: B:192:0x038a */
    /* JADX WARN: Code duplicated, block: B:194:0x0392 */
    /* JADX WARN: Code duplicated, block: B:195:0x0395 */
    /* JADX WARN: Code duplicated, block: B:197:0x039d */
    /* JADX WARN: Code duplicated, block: B:198:0x03a0 */
    /* JADX WARN: Code duplicated, block: B:200:0x03a8 */
    /* JADX WARN: Code duplicated, block: B:201:0x03ab */
    /* JADX WARN: Code duplicated, block: B:203:0x03b3 */
    /* JADX WARN: Code duplicated, block: B:204:0x03b6 */
    /* JADX WARN: Code duplicated, block: B:206:0x03be */
    /* JADX WARN: Code duplicated, block: B:209:0x03d0 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [dr1] */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v10, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r10v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r10v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v8, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r10v9, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r13v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    public final Object f(Dynamic dynamic, mh mhVar, boolean z) throws Throwable {
        Throwable th;
        ?? r13;
        ?? arrayList;
        Class clsA;
        Object[] objArr;
        int size;
        int i;
        Dynamic dynamic2;
        CodedException unexpectedException;
        CodedException codedException;
        int i2 = this.a;
        dm5 dm5Var = dm5.a;
        lh7 lh7Var = this.b;
        hh7 hh7Var = this.c;
        ?? arrayList2 = dr1.x;
        Throwable th2 = null;
        switch (i2) {
            case 0:
                ReadableArray readableArrayAsArray = dynamic.asArray();
                if (readableArrayAsArray == null) {
                    throw new DynamicCastException(iz5.a.b(ReadableArray.class));
                }
                int size2 = readableArrayAsArray.size();
                em5 em5Var = lh7Var.a;
                if (!(em5Var instanceof cm5)) {
                    if (em5Var instanceof bm5) {
                        ArrayList arrayList3 = ((bm5) em5Var).d;
                        arrayList = new ArrayList(il0.j0(arrayList3, 10));
                        int i3 = 0;
                        for (Object obj : arrayList3) {
                            int i4 = i3 + 1;
                            if (i3 < 0) {
                                Throwable th3 = th2;
                                hl0.c0();
                                throw th3;
                            }
                            arrayList.add(new lh7((em5) obj, new kp(i3, 2, lh7Var)));
                            i3 = i4;
                            th2 = th2;
                        }
                    } else {
                        th = null;
                        if (!t73.d(em5Var, dm5Var)) {
                            c82.b();
                            return null;
                        }
                        r13 = arrayList2;
                    }
                    clsA = ((lh7) gl0.B0(r13)).a.a();
                    clsA.getClass();
                    if (clsA.equals(Integer.TYPE)) {
                        clsA = Integer.class;
                    } else if (clsA.equals(Long.TYPE)) {
                        clsA = Long.class;
                    } else if (clsA.equals(Double.TYPE)) {
                        clsA = Double.class;
                    } else if (clsA.equals(Float.TYPE)) {
                        clsA = Float.class;
                    } else if (clsA.equals(Boolean.TYPE)) {
                        clsA = Boolean.class;
                    } else if (clsA.equals(Byte.TYPE)) {
                        clsA = Byte.class;
                    } else if (clsA.equals(Short.TYPE)) {
                        clsA = Short.class;
                    } else if (clsA.equals(Character.TYPE)) {
                        clsA = Character.class;
                    }
                    Object objNewInstance = Array.newInstance((Class<?>) clsA, size2);
                    objNewInstance.getClass();
                    objArr = (Object[]) objNewInstance;
                    size = readableArrayAsArray.size();
                    for (i = 0; i < size; i++) {
                        dynamic2 = readableArrayAsArray.getDynamic(i);
                        try {
                            Object objB = hh7Var.b(dynamic2, mhVar, z);
                            dynamic2.recycle();
                            objArr[i] = objB;
                        } catch (Throwable th4) {
                            try {
                                CodedException codedException2 = th4 instanceof CodedException ? (CodedException) th4 : th4 instanceof ok0 ? new CodedException("ERR_UNSPECIFIED_ANDROID_EXCEPTION", ((ok0) th4).getMessage(), ((ok0) th4).getCause()) : new UnexpectedException(th4);
                                em5 em5Var2 = lh7Var.a;
                                if (!(em5Var2 instanceof cm5)) {
                                    if (em5Var2 instanceof bm5) {
                                        ArrayList arrayList4 = ((bm5) em5Var2).d;
                                        arrayList2 = new ArrayList(il0.j0(arrayList4, 10));
                                        int i5 = 0;
                                        for (Object obj2 : arrayList4) {
                                            int i6 = i5 + 1;
                                            if (i5 < 0) {
                                                hl0.c0();
                                                throw th;
                                            }
                                            arrayList2.add(new lh7((em5) obj2, new kp(i5, 2, lh7Var)));
                                            i5 = i6;
                                        }
                                    } else if (!t73.d(em5Var2, dm5Var)) {
                                        throw new dp4();
                                    }
                                }
                                throw new dl0(lh7Var, (lh7) gl0.B0(arrayList2), dynamic2.getType(), codedException2);
                            } catch (Throwable th5) {
                                dynamic2.recycle();
                                throw th5;
                            }
                        }
                    }
                    return objArr;
                }
                arrayList = arrayList2;
                th = th2;
                r13 = arrayList;
                clsA = ((lh7) gl0.B0(r13)).a.a();
                clsA.getClass();
                if (clsA.equals(Integer.TYPE)) {
                    clsA = Integer.class;
                } else if (clsA.equals(Long.TYPE)) {
                    clsA = Long.class;
                } else if (clsA.equals(Double.TYPE)) {
                    clsA = Double.class;
                } else if (clsA.equals(Float.TYPE)) {
                    clsA = Float.class;
                } else if (clsA.equals(Boolean.TYPE)) {
                    clsA = Boolean.class;
                } else if (clsA.equals(Byte.TYPE)) {
                    clsA = Byte.class;
                } else if (clsA.equals(Short.TYPE)) {
                    clsA = Short.class;
                } else if (clsA.equals(Character.TYPE)) {
                    clsA = Character.class;
                }
                Object objNewInstance2 = Array.newInstance((Class<?>) clsA, size2);
                objNewInstance2.getClass();
                objArr = (Object[]) objNewInstance2;
                size = readableArrayAsArray.size();
                while (i < size) {
                    dynamic2 = readableArrayAsArray.getDynamic(i);
                    try {
                        Object objB2 = hh7Var.b(dynamic2, mhVar, z);
                        dynamic2.recycle();
                        objArr[i] = objB2;
                    } catch (Throwable th6) {
                        try {
                            CodedException codedException3 = th6 instanceof CodedException ? (CodedException) th6 : th6 instanceof ok0 ? new CodedException("ERR_UNSPECIFIED_ANDROID_EXCEPTION", ((ok0) th6).getMessage(), ((ok0) th6).getCause()) : new UnexpectedException(th6);
                            em5 em5Var3 = lh7Var.a;
                            if (!(em5Var3 instanceof cm5)) {
                                if (em5Var3 instanceof bm5) {
                                    ArrayList arrayList5 = ((bm5) em5Var3).d;
                                    arrayList2 = new ArrayList(il0.j0(arrayList5, 10));
                                    int i7 = 0;
                                    for (Object obj3 : arrayList5) {
                                        int i8 = i7 + 1;
                                        if (i7 < 0) {
                                            hl0.c0();
                                            throw th;
                                        }
                                        arrayList2.add(new lh7((em5) obj3, new kp(i7, 2, lh7Var)));
                                        i7 = i8;
                                    }
                                } else if (!t73.d(em5Var3, dm5Var)) {
                                    throw new dp4();
                                }
                            }
                            throw new dl0(lh7Var, (lh7) gl0.B0(arrayList2), dynamic2.getType(), codedException3);
                        } catch (Throwable th7) {
                            dynamic2.recycle();
                            throw th7;
                        }
                    }
                }
                return objArr;
            case 1:
                if (dynamic.getType() != ReadableType.Array) {
                    try {
                        return hl0.S(hh7Var.b(dynamic, mhVar, z));
                    } catch (Throwable th8) {
                        if (th8 instanceof CodedException) {
                            codedException = (CodedException) th8;
                        } else {
                            if (th8 instanceof ok0) {
                                ok0 ok0Var = (ok0) th8;
                                unexpectedException = new CodedException("ERR_UNSPECIFIED_ANDROID_EXCEPTION", ok0Var.getMessage(), ok0Var.getCause());
                            } else {
                                unexpectedException = new UnexpectedException(th8);
                            }
                            codedException = unexpectedException;
                        }
                        em5 em5Var4 = lh7Var.a;
                        if (!(em5Var4 instanceof cm5)) {
                            if (em5Var4 instanceof bm5) {
                                ArrayList arrayList6 = ((bm5) em5Var4).d;
                                arrayList2 = new ArrayList(il0.j0(arrayList6, 10));
                                int i9 = 0;
                                for (Object obj4 : arrayList6) {
                                    int i10 = i9 + 1;
                                    if (i9 < 0) {
                                        hl0.c0();
                                        throw null;
                                    }
                                    arrayList2.add(new lh7((em5) obj4, new kp(i9, 2, lh7Var)));
                                    i9 = i10;
                                }
                            } else if (!t73.d(em5Var4, dm5Var)) {
                                c82.b();
                                return null;
                            }
                        }
                        throw new dl0(lh7Var, (lh7) gl0.B0(arrayList2), iz5.a.b(dynamic.getClass()), codedException);
                    }
                }
                ReadableArray readableArrayAsArray2 = dynamic.asArray();
                if (readableArrayAsArray2 == null) {
                    throw new DynamicCastException(iz5.a.b(ReadableArray.class));
                }
                int size3 = readableArrayAsArray2.size();
                ArrayList arrayList7 = new ArrayList(size3);
                for (int i11 = 0; i11 < size3; i11++) {
                    Dynamic dynamic3 = readableArrayAsArray2.getDynamic(i11);
                    try {
                        Object objB3 = hh7Var.b(dynamic3, mhVar, z);
                        dynamic3.recycle();
                        arrayList7.add(objB3);
                    } catch (Throwable th9) {
                        try {
                            CodedException codedException4 = th9 instanceof CodedException ? (CodedException) th9 : th9 instanceof ok0 ? new CodedException("ERR_UNSPECIFIED_ANDROID_EXCEPTION", ((ok0) th9).getMessage(), ((ok0) th9).getCause()) : new UnexpectedException(th9);
                            em5 em5Var5 = lh7Var.a;
                            if (!(em5Var5 instanceof cm5)) {
                                if (em5Var5 instanceof bm5) {
                                    ArrayList arrayList8 = ((bm5) em5Var5).d;
                                    arrayList2 = new ArrayList(il0.j0(arrayList8, 10));
                                    int i12 = 0;
                                    for (Object obj5 : arrayList8) {
                                        int i13 = i12 + 1;
                                        if (i12 < 0) {
                                            hl0.c0();
                                            throw null;
                                        }
                                        arrayList2.add(new lh7((em5) obj5, new kp(i12, 2, lh7Var)));
                                        i12 = i13;
                                    }
                                } else if (!t73.d(em5Var5, dm5Var)) {
                                    throw new dp4();
                                }
                            }
                            throw new dl0(lh7Var, (lh7) gl0.B0(arrayList2), dynamic3.getType(), codedException4);
                        } catch (Throwable th10) {
                            dynamic3.recycle();
                            throw th10;
                        }
                    }
                }
                return arrayList7;
            case 2:
                ReadableMap readableMapAsMap = dynamic.asMap();
                if (readableMapAsMap == null) {
                    throw new DynamicCastException(iz5.a.b(ReadableMap.class));
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Iterator entryIterator = readableMapAsMap.getEntryIterator();
                while (entryIterator.hasNext()) {
                    Map.Entry entry = (Map.Entry) entryIterator.next();
                    String str = (String) entry.getKey();
                    DynamicFromObject dynamicFromObject = new DynamicFromObject(entry.getValue());
                    try {
                        linkedHashMap.put(str, hh7Var.b(dynamicFromObject, mhVar, z));
                        dynamicFromObject.recycle();
                    } catch (Throwable th11) {
                        try {
                            CodedException codedException5 = th11 instanceof CodedException ? (CodedException) th11 : th11 instanceof ok0 ? new CodedException("ERR_UNSPECIFIED_ANDROID_EXCEPTION", ((ok0) th11).getMessage(), ((ok0) th11).getCause()) : new UnexpectedException(th11);
                            em5 em5Var6 = lh7Var.a;
                            if (!(em5Var6 instanceof cm5)) {
                                if (em5Var6 instanceof bm5) {
                                    ArrayList arrayList9 = ((bm5) em5Var6).d;
                                    arrayList2 = new ArrayList(il0.j0(arrayList9, 10));
                                    int i14 = 0;
                                    for (Object obj6 : arrayList9) {
                                        int i15 = i14 + 1;
                                        if (i14 < 0) {
                                            hl0.c0();
                                            throw null;
                                        }
                                        arrayList2.add(new lh7((em5) obj6, new kp(i14, 2, lh7Var)));
                                        i14 = i15;
                                    }
                                } else if (!t73.d(em5Var6, dm5Var)) {
                                    throw new dp4();
                                }
                            }
                            throw new dl0(lh7Var, (lh7) arrayList2.get(1), dynamicFromObject.getType(), codedException5);
                        } catch (Throwable th12) {
                            dynamicFromObject.recycle();
                            throw th12;
                        }
                    }
                }
                return linkedHashMap;
            default:
                ReadableArray readableArrayAsArray3 = dynamic.asArray();
                if (readableArrayAsArray3 == null) {
                    throw new DynamicCastException(iz5.a.b(ReadableArray.class));
                }
                int size4 = readableArrayAsArray3.size();
                ArrayList arrayList10 = new ArrayList(size4);
                for (int i16 = 0; i16 < size4; i16++) {
                    Dynamic dynamic4 = readableArrayAsArray3.getDynamic(i16);
                    try {
                        Object objB4 = hh7Var.b(dynamic4, mhVar, z);
                        dynamic4.recycle();
                        arrayList10.add(objB4);
                    } catch (Throwable th13) {
                        try {
                            CodedException codedException6 = th13 instanceof CodedException ? (CodedException) th13 : th13 instanceof ok0 ? new CodedException("ERR_UNSPECIFIED_ANDROID_EXCEPTION", ((ok0) th13).getMessage(), ((ok0) th13).getCause()) : new UnexpectedException(th13);
                            em5 em5Var7 = lh7Var.a;
                            if (!(em5Var7 instanceof cm5)) {
                                if (em5Var7 instanceof bm5) {
                                    ArrayList arrayList11 = ((bm5) em5Var7).d;
                                    arrayList2 = new ArrayList(il0.j0(arrayList11, 10));
                                    int i17 = 0;
                                    for (Object obj7 : arrayList11) {
                                        int i18 = i17 + 1;
                                        if (i17 < 0) {
                                            hl0.c0();
                                            throw null;
                                        }
                                        arrayList2.add(new lh7((em5) obj7, new kp(i17, 2, lh7Var)));
                                        i17 = i18;
                                    }
                                } else if (!t73.d(em5Var7, dm5Var)) {
                                    throw new dp4();
                                }
                            }
                            throw new dl0(lh7Var, (lh7) gl0.B0(arrayList2), dynamic4.getType(), codedException6);
                        } catch (Throwable th14) {
                            dynamic4.recycle();
                            throw th14;
                        }
                    }
                }
                return gl0.f1(arrayList10);
        }
    }
}
