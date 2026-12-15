package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class vp2 {
    public final ThreadLocal a;
    public final ConcurrentHashMap b;
    public final jm4 c;
    public final fl0 d;
    public final List e;
    public final boolean f;
    public final List g;
    public final List h;
    public final List i;

    public vp2() {
        jw1 jw1Var = jw1.z;
        Map map = Collections.EMPTY_MAP;
        List list = Collections.EMPTY_LIST;
        this.a = new ThreadLocal();
        this.b = new ConcurrentHashMap();
        jm4 jm4Var = new jm4(9, (byte) 0);
        this.c = jm4Var;
        this.f = true;
        this.g = list;
        this.h = list;
        this.i = list;
        ArrayList arrayList = new ArrayList();
        arrayList.add(vg7.z);
        arrayList.add(xu4.b);
        arrayList.add(jw1Var);
        arrayList.addAll(list);
        arrayList.add(vg7.p);
        arrayList.add(vg7.g);
        arrayList.add(vg7.d);
        arrayList.add(vg7.e);
        arrayList.add(vg7.f);
        er4 er4Var = vg7.k;
        arrayList.add(new vz5(Long.TYPE, Long.class, er4Var));
        arrayList.add(new vz5(Double.TYPE, Double.class, new er4(1)));
        arrayList.add(new vz5(Float.TYPE, Float.class, new er4(2)));
        arrayList.add(er4.b);
        arrayList.add(vg7.h);
        arrayList.add(vg7.i);
        arrayList.add(new tg7(AtomicLong.class, new qv6(new qv6(er4Var, 1), 3), 0));
        arrayList.add(new tg7(AtomicLongArray.class, new qv6(new qv6(er4Var, 2), 3), 0));
        arrayList.add(vg7.j);
        arrayList.add(vg7.l);
        arrayList.add(vg7.q);
        arrayList.add(vg7.r);
        arrayList.add(new tg7(BigDecimal.class, vg7.m, 0));
        arrayList.add(new tg7(BigInteger.class, vg7.n, 0));
        arrayList.add(new tg7(qo3.class, vg7.o, 0));
        arrayList.add(vg7.s);
        arrayList.add(vg7.t);
        arrayList.add(vg7.v);
        arrayList.add(vg7.w);
        arrayList.add(vg7.y);
        arrayList.add(vg7.u);
        arrayList.add(vg7.b);
        arrayList.add(pv6.e);
        arrayList.add(vg7.x);
        if (rv6.a) {
            arrayList.add(rv6.c);
            arrayList.add(rv6.b);
            arrayList.add(rv6.d);
        }
        arrayList.add(vk.d);
        arrayList.add(vg7.a);
        arrayList.add(new fl0(jm4Var, 0));
        arrayList.add(new fl0(jm4Var, 2));
        fl0 fl0Var = new fl0(jm4Var, 1);
        this.d = fl0Var;
        arrayList.add(fl0Var);
        arrayList.add(vg7.A);
        arrayList.add(new vz5(jm4Var, jw1Var, fl0Var));
        this.e = Collections.unmodifiableList(arrayList);
    }

    public static void a(double d) {
        if (Double.isNaN(d) || Double.isInfinite(d)) {
            throw new IllegalArgumentException(d + " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
        }
    }

    public final Object b(Reader reader, Class cls) {
        EOFException e;
        Object objA;
        li7 li7Var = new li7(cls);
        re3 re3Var = new re3(reader);
        boolean z = true;
        re3Var.y = true;
        try {
            try {
                try {
                    re3Var.o0();
                    try {
                        objA = c(li7Var).a(re3Var);
                        re3Var.y = false;
                    } catch (EOFException e2) {
                        e = e2;
                        z = false;
                        if (!z) {
                            throw new te3(e);
                        }
                        re3Var.y = false;
                        objA = null;
                    }
                } catch (EOFException e3) {
                    e = e3;
                }
                if (objA != null) {
                    try {
                        if (re3Var.o0() != 10) {
                            throw new te3("JSON document was not fully consumed.");
                        }
                    } catch (v04 e4) {
                        throw new te3(e4);
                    } catch (IOException e5) {
                        throw new wd3(e5);
                    }
                }
                if (cls == Integer.TYPE) {
                    cls = Integer.class;
                } else if (cls == Float.TYPE) {
                    cls = Float.class;
                } else if (cls == Byte.TYPE) {
                    cls = Byte.class;
                } else if (cls == Double.TYPE) {
                    cls = Double.class;
                } else if (cls == Long.TYPE) {
                    cls = Long.class;
                } else if (cls == Character.TYPE) {
                    cls = Character.class;
                } else if (cls == Boolean.TYPE) {
                    cls = Boolean.class;
                } else if (cls == Short.TYPE) {
                    cls = Short.class;
                } else if (cls == Void.TYPE) {
                    cls = Void.class;
                }
                return cls.cast(objA);
            } catch (IOException e6) {
                throw new te3(e6);
            } catch (AssertionError e7) {
                throw new AssertionError("AssertionError (GSON 2.10.1): " + e7.getMessage(), e7);
            } catch (IllegalStateException e8) {
                throw new te3(e8);
            }
        } catch (Throwable th) {
            re3Var.y = false;
            throw th;
        }
    }

    public final rg7 c(li7 li7Var) {
        boolean z;
        ConcurrentHashMap concurrentHashMap = this.b;
        rg7 rg7Var = (rg7) concurrentHashMap.get(li7Var);
        if (rg7Var != null) {
            return rg7Var;
        }
        ThreadLocal threadLocal = this.a;
        Map map = (Map) threadLocal.get();
        if (map == null) {
            map = new HashMap();
            threadLocal.set(map);
            z = true;
        } else {
            rg7 rg7Var2 = (rg7) map.get(li7Var);
            if (rg7Var2 != null) {
                return rg7Var2;
            }
            z = false;
        }
        try {
            up2 up2Var = new up2();
            up2Var.a = null;
            map.put(li7Var, up2Var);
            Iterator it = this.e.iterator();
            rg7 rg7VarA = null;
            while (it.hasNext()) {
                rg7VarA = ((sg7) it.next()).a(this, li7Var);
                if (rg7VarA != null) {
                    if (up2Var.a != null) {
                        throw new AssertionError("Delegate is already set");
                    }
                    up2Var.a = rg7VarA;
                    map.put(li7Var, rg7VarA);
                    break;
                }
            }
            if (z) {
                threadLocal.remove();
            }
            if (rg7VarA == null) {
                c82.k(li7Var, "GSON (2.10.1) cannot handle ");
                return null;
            }
            if (z) {
                concurrentHashMap.putAll(map);
            }
            return rg7VarA;
        } catch (Throwable th) {
            if (z) {
                threadLocal.remove();
            }
            throw th;
        }
    }

    public final String toString() {
        return "{serializeNulls:false,factories:" + this.e + ",instanceCreators:" + this.c + "}";
    }
}
