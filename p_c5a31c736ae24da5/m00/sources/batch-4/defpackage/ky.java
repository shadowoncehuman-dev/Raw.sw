package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class ky {
    public static final t33 m;
    public static final Object n;
    public final d23 a;
    public final String b;
    public final xb5 c;
    public final Object d;
    public final c23 e;
    public final HashMap f;
    public boolean g;
    public gb5 h;
    public boolean i;
    public boolean j;
    public final ArrayList k;
    public final v13 l;

    static {
        int i = t33.x;
        HashSet hashSet = new HashSet(2);
        Collections.addAll(hashSet, "id", "uri_source");
        m = new t33(hashSet);
        n = new Object();
    }

    public ky(d23 d23Var, String str, String str2, HashMap map, xb5 xb5Var, Object obj, c23 c23Var, boolean z, boolean z2, gb5 gb5Var, v13 v13Var) {
        this.a = d23Var;
        this.b = str;
        HashMap map2 = new HashMap();
        this.f = map2;
        map2.put("id", str);
        map2.put("uri_source", d23Var == null ? "null-request" : d23Var.b);
        i(map);
        this.c = xb5Var;
        this.d = obj == null ? n : obj;
        this.e = c23Var;
        this.g = z;
        this.h = gb5Var;
        this.i = z2;
        this.j = false;
        this.k = new ArrayList();
        this.l = v13Var;
    }

    public static void b(ArrayList arrayList) {
        if (arrayList == null) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((ly) it.next()).b();
        }
    }

    public static void c(ArrayList arrayList) {
        if (arrayList == null) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((ly) it.next()).c();
        }
    }

    public static void d(ArrayList arrayList) {
        if (arrayList == null) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((ly) it.next()).d();
        }
    }

    public final void a(ly lyVar) {
        boolean z;
        synchronized (this) {
            this.k.add(lyVar);
            z = this.j;
        }
        if (z) {
            lyVar.a();
        }
    }

    public final void e() {
        ArrayList arrayList;
        synchronized (this) {
            if (this.j) {
                arrayList = null;
            } else {
                this.j = true;
                arrayList = new ArrayList(this.k);
            }
        }
        if (arrayList == null) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((ly) it.next()).a();
        }
    }

    public final synchronized boolean f() {
        return this.i;
    }

    public final synchronized boolean g() {
        return this.g;
    }

    public final void h(Object obj, String str) {
        if (m.contains(str)) {
            return;
        }
        this.f.put(str, obj);
    }

    public final void i(Map map) {
        if (map == null) {
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            h(entry.getValue(), (String) entry.getKey());
        }
    }

    public final void j(String str, String str2) {
        HashMap map = this.f;
        map.put("origin", str);
        map.put("origin_sub", str2);
    }

    public ky(d23 d23Var, String str, xb5 xb5Var, Object obj, c23 c23Var, boolean z, boolean z2, gb5 gb5Var, v13 v13Var) {
        this(d23Var, str, null, null, xb5Var, obj, c23Var, z, z2, gb5Var, v13Var);
    }
}
