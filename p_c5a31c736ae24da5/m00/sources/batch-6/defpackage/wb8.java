package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class wb8 implements vb8 {
    public final String x;
    public final ArrayList y;

    public wb8(String str, ArrayList arrayList) {
        this.x = str;
        ArrayList arrayList2 = new ArrayList();
        this.y = arrayList2;
        arrayList2.addAll(arrayList);
    }

    public final Boolean b() {
        throw new IllegalStateException("Statement cannot be cast as Boolean");
    }

    public final Iterator d() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wb8)) {
            return false;
        }
        wb8 wb8Var = (wb8) obj;
        String str = wb8Var.x;
        String str2 = this.x;
        if (str2 == null ? str == null : str2.equals(str)) {
            return this.y.equals(wb8Var.y);
        }
        return false;
    }

    public final Double g() {
        throw new IllegalStateException("Statement cannot be cast as Double");
    }

    public final vb8 h(String str, fk6 fk6Var, ArrayList arrayList) {
        throw new IllegalStateException("Statement is not an evaluated entity");
    }

    public final int hashCode() {
        String str = this.x;
        return this.y.hashCode() + ((str != null ? str.hashCode() : 0) * 31);
    }

    public final String j() {
        throw new IllegalStateException("Statement cannot be cast as String");
    }

    public final vb8 k() {
        return this;
    }
}
