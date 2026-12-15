package defpackage;

import java.util.Date;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class gd3 implements ur1 {
    public static final dd3 e = new dd3(0);
    public static final ed3 f = new ed3(0);
    public static final ed3 g = new ed3(1);
    public static final fd3 h = new fd3();
    public final HashMap a;
    public final HashMap b;
    public final dd3 c;
    public boolean d;

    public gd3() {
        HashMap map = new HashMap();
        this.a = map;
        HashMap map2 = new HashMap();
        this.b = map2;
        this.c = e;
        this.d = false;
        map2.put(String.class, f);
        map.remove(String.class);
        map2.put(Boolean.class, g);
        map.remove(Boolean.class);
        map2.put(Date.class, h);
        map.remove(Date.class);
    }

    public final ur1 a(Class cls, tu4 tu4Var) {
        this.a.put(cls, tu4Var);
        this.b.remove(cls);
        return this;
    }
}
