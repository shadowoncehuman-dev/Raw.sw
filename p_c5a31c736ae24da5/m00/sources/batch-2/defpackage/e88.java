package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class e88 {
    public final de a;
    public final v22 b;

    public /* synthetic */ e88(de deVar, v22 v22Var) {
        this.a = deVar;
        this.b = v22Var;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof e88)) {
            return false;
        }
        e88 e88Var = (e88) obj;
        return ek8.n(this.a, e88Var.a) && ek8.n(this.b, e88Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        be1 be1Var = new be1(25, this);
        be1Var.d(this.a, "key");
        be1Var.d(this.b, "feature");
        return be1Var.toString();
    }
}
