package defpackage;

import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class wy5 extends qy5 implements aa3 {
    public final nf2 a;

    public wy5(nf2 nf2Var) {
        nf2Var.getClass();
        this.a = nf2Var;
    }

    public final cy5 a(nf2 nf2Var) {
        nf2Var.getClass();
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof wy5) {
            return t73.d(this.a, ((wy5) obj).a);
        }
        return false;
    }

    public final /* bridge */ /* synthetic */ Collection getAnnotations() {
        return dr1.x;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return wy5.class.getName() + ": " + this.a;
    }
}
