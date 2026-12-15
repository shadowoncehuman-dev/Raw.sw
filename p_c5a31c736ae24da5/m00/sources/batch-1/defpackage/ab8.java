package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ab8 implements vb8 {
    public final boolean x;

    public ab8(Boolean bool) {
        this.x = bool == null ? false : bool.booleanValue();
    }

    @Override // defpackage.vb8
    public final Boolean b() {
        return Boolean.valueOf(this.x);
    }

    @Override // defpackage.vb8
    public final Iterator d() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ab8) && this.x == ((ab8) obj).x;
    }

    @Override // defpackage.vb8
    public final Double g() {
        return Double.valueOf(true != this.x ? 0.0d : 1.0d);
    }

    @Override // defpackage.vb8
    public final vb8 h(String str, fk6 fk6Var, ArrayList arrayList) {
        boolean zEquals = "toString".equals(str);
        boolean z = this.x;
        if (zEquals) {
            return new ac8(Boolean.toString(z));
        }
        of7.i(Boolean.toString(z), ".", str, " is not a function.");
        return null;
    }

    public final int hashCode() {
        return Boolean.valueOf(this.x).hashCode();
    }

    @Override // defpackage.vb8
    public final String j() {
        return Boolean.toString(this.x);
    }

    @Override // defpackage.vb8
    public final vb8 k() {
        return new ab8(Boolean.valueOf(this.x));
    }

    public final String toString() {
        return String.valueOf(this.x);
    }
}
