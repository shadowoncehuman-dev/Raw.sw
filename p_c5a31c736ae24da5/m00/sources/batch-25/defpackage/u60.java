package defpackage;

import java.util.Map;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class u60 implements rc {
    public final gn3 a;
    public final nf2 b;
    public final Map c;
    public final Lazy d;

    public u60(gn3 gn3Var, nf2 nf2Var, Map map) {
        gn3Var.getClass();
        nf2Var.getClass();
        this.a = gn3Var;
        this.b = nf2Var;
        this.c = map;
        this.d = ej2.A(fq3.y, new o4(4, this));
    }

    public final dt6 e() {
        return dt6.l;
    }

    public final nf2 f() {
        return this.b;
    }

    public final Map g() {
        return this.c;
    }

    public final vn3 getType() {
        Object value = this.d.getValue();
        value.getClass();
        return (vn3) value;
    }
}
