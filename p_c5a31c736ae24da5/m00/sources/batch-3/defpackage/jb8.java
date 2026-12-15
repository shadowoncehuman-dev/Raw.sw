package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class jb8 implements vb8, nb8 {
    public final String x;
    public final HashMap y = new HashMap();

    public jb8(String str) {
        this.x = str;
    }

    public final vb8 a(String str) {
        HashMap map = this.y;
        return map.containsKey(str) ? (vb8) map.get(str) : vb8.p;
    }

    public final Boolean b() {
        return Boolean.TRUE;
    }

    public final Iterator d() {
        return new mb8(this.y.keySet().iterator());
    }

    public abstract vb8 e(fk6 fk6Var, List list);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jb8)) {
            return false;
        }
        jb8 jb8Var = (jb8) obj;
        String str = this.x;
        if (str != null) {
            return str.equals(jb8Var.x);
        }
        return false;
    }

    public final void f(String str, vb8 vb8Var) {
        HashMap map = this.y;
        if (vb8Var == null) {
            map.remove(str);
        } else {
            map.put(str, vb8Var);
        }
    }

    public final Double g() {
        return Double.valueOf(Double.NaN);
    }

    public final vb8 h(String str, fk6 fk6Var, ArrayList arrayList) {
        return "toString".equals(str) ? new ac8(this.x) : nb8.c(this, new ac8(str), fk6Var, arrayList);
    }

    public final int hashCode() {
        String str = this.x;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public final boolean i(String str) {
        return this.y.containsKey(str);
    }

    public final String j() {
        return this.x;
    }

    public vb8 k() {
        return this;
    }
}
