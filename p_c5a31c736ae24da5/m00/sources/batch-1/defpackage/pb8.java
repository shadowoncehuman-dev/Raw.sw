package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class pb8 implements vb8, nb8 {
    public final HashMap x = new HashMap();

    @Override // defpackage.nb8
    public final vb8 a(String str) {
        HashMap map = this.x;
        return map.containsKey(str) ? (vb8) map.get(str) : vb8.p;
    }

    @Override // defpackage.vb8
    public final Boolean b() {
        return Boolean.TRUE;
    }

    @Override // defpackage.vb8
    public final Iterator d() {
        return new mb8(this.x.keySet().iterator());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof pb8) {
            return this.x.equals(((pb8) obj).x);
        }
        return false;
    }

    @Override // defpackage.nb8
    public final void f(String str, vb8 vb8Var) {
        HashMap map = this.x;
        if (vb8Var == null) {
            map.remove(str);
        } else {
            map.put(str, vb8Var);
        }
    }

    @Override // defpackage.vb8
    public final Double g() {
        return Double.valueOf(Double.NaN);
    }

    @Override // defpackage.vb8
    public vb8 h(String str, fk6 fk6Var, ArrayList arrayList) {
        return "toString".equals(str) ? new ac8(toString()) : nb8.c(this, new ac8(str), fk6Var, arrayList);
    }

    public final int hashCode() {
        return this.x.hashCode();
    }

    @Override // defpackage.nb8
    public final boolean i(String str) {
        return this.x.containsKey(str);
    }

    @Override // defpackage.vb8
    public final String j() {
        return "[object Object]";
    }

    @Override // defpackage.vb8
    public final vb8 k() {
        pb8 pb8Var = new pb8();
        for (Map.Entry entry : this.x.entrySet()) {
            boolean z = entry.getValue() instanceof nb8;
            HashMap map = pb8Var.x;
            if (z) {
                map.put((String) entry.getKey(), (vb8) entry.getValue());
            } else {
                map.put((String) entry.getKey(), ((vb8) entry.getValue()).k());
            }
        }
        return pb8Var;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("{");
        HashMap map = this.x;
        if (!map.isEmpty()) {
            for (String str : map.keySet()) {
                sb.append(String.format("%s: %s,", str, map.get(str)));
            }
            sb.deleteCharAt(sb.lastIndexOf(","));
        }
        sb.append("}");
        return sb.toString();
    }
}
