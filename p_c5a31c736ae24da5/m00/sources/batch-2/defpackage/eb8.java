package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class eb8 implements vb8 {
    public final vb8 x;
    public final String y;

    public eb8(String str) {
        this.x = vb8.p;
        this.y = str;
    }

    public final Boolean b() {
        throw new IllegalStateException("Control is not a boolean");
    }

    public final Iterator d() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof eb8)) {
            return false;
        }
        eb8 eb8Var = (eb8) obj;
        return this.y.equals(eb8Var.y) && this.x.equals(eb8Var.x);
    }

    public final Double g() {
        throw new IllegalStateException("Control is not a double");
    }

    public final vb8 h(String str, fk6 fk6Var, ArrayList arrayList) {
        throw new IllegalStateException("Control does not have functions");
    }

    public final int hashCode() {
        return this.x.hashCode() + (this.y.hashCode() * 31);
    }

    public final String j() {
        throw new IllegalStateException("Control is not a String");
    }

    public final vb8 k() {
        return new eb8(this.y, this.x.k());
    }

    public eb8(String str, vb8 vb8Var) {
        this.x = vb8Var;
        this.y = str;
    }
}
