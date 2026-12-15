package defpackage;

import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class kz4 {
    public static final fz4 a;
    public static final fz4 b;
    public static final fz4 c;
    public static final fz4 d;
    public static final fz4 e;
    public static final fz4 f;
    public static final fz4 g;
    public static final fz4 h;
    public static final fz4 i;
    public static final fz4 j;
    public static final fz4 k;
    public static final fz4 l;
    public static final bj2 m;
    public static final bj2 n;
    public static final bj2 o;
    public static final bj2 p;

    static {
        Class cls = Integer.TYPE;
        a = new fz4(new k66(cls), false, null);
        b = new fz4(new k66(cls), true, null);
        Class cls2 = Long.TYPE;
        c = new fz4(new k66(cls2), false, null);
        d = new fz4(new k66(cls2), true, null);
        Class cls3 = Float.TYPE;
        e = new fz4(new k66(cls3), false, null);
        f = new fz4(new k66(cls3), true, null);
        Short.TYPE.getClass();
        Class cls4 = Double.TYPE;
        g = new fz4(new k66(cls4), false, null);
        h = new fz4(new k66(cls4), true, null);
        i = new fz4(new k66(String.class), false, null);
        j = new fz4(new k66(String.class), true, null);
        Class cls5 = Boolean.TYPE;
        k = new fz4(new k66(cls5), false, null);
        l = new fz4(new k66(cls5), true, null);
        m = z90.a(new w53(18));
        n = z90.a(new w53(19));
        o = z90.a(new w53(20));
        p = z90.a(new w53(21));
    }

    public static final fz4 a(Class cls, boolean z, zy4 zy4Var) {
        Object objPutIfAbsent;
        if (zy4Var == null) {
            return z ? (fz4) n.i(cls) : (fz4) m.i(cls);
        }
        iz4 iz4Var = new iz4(z, zy4Var);
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) o.i(cls);
        Object fz4Var = concurrentHashMap.get(iz4Var);
        if (fz4Var == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(iz4Var, (fz4Var = new fz4(new k66(cls), z, zy4Var)))) != null) {
            fz4Var = objPutIfAbsent;
        }
        return (fz4) fz4Var;
    }

    public static final ez4 b(Class cls, boolean z, List list) {
        Object objPutIfAbsent;
        list.getClass();
        jz4 jz4Var = new jz4(z, list);
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) p.i(cls);
        Object ez4Var = concurrentHashMap.get(jz4Var);
        if (ez4Var == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(jz4Var, (ez4Var = new ez4(new k66(cls), z, list)))) != null) {
            ez4Var = objPutIfAbsent;
        }
        return (ez4) ez4Var;
    }
}
