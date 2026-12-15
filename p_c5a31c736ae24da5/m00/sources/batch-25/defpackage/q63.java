package defpackage;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class q63 implements eh7 {
    public final Set a;
    public final z47 b;

    public q63(Set set) {
        zg7.y.getClass();
        zg7 zg7Var = zg7.z;
        zg7Var.getClass();
        l70.H(au1.a(vt1.INTEGER_LITERAL_TYPE_SCOPE, true, new String[]{"unknown integer literal type"}), zg7Var, this, dr1.x, false);
        this.b = new z47(new tu7(27, this));
        this.a = set;
    }

    public final li0 a() {
        return null;
    }

    public final Collection b() {
        return (List) this.b.getValue();
    }

    public final boolean c() {
        return false;
    }

    public final gn3 g() {
        throw null;
    }

    public final List getParameters() {
        return dr1.x;
    }

    public final String toString() {
        return "IntegerLiteralType".concat("[" + gl0.H0(this.a, ",", null, null, qc.W, 30) + ']');
    }
}
