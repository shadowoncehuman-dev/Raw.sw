package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class bc8 implements vb8 {
    @Override // defpackage.vb8
    public final Boolean b() {
        return Boolean.FALSE;
    }

    @Override // defpackage.vb8
    public final Iterator d() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return obj instanceof bc8;
    }

    @Override // defpackage.vb8
    public final Double g() {
        return Double.valueOf(Double.NaN);
    }

    @Override // defpackage.vb8
    public final vb8 h(String str, fk6 fk6Var, ArrayList arrayList) {
        throw new IllegalStateException("Undefined has no function ".concat(str));
    }

    @Override // defpackage.vb8
    public final String j() {
        return "undefined";
    }

    @Override // defpackage.vb8
    public final vb8 k() {
        return vb8.p;
    }
}
