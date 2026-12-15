package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ls2 extends wx {
    public final List A;
    public final long B;

    public ls2(long j, List list) {
        super(0L, list.size() - 1);
        this.B = j;
        this.A = list;
    }

    public final long b() {
        a();
        return this.B + ((ys2) this.A.get((int) this.z)).B;
    }

    public final long e() {
        a();
        ys2 ys2Var = (ys2) this.A.get((int) this.z);
        return this.B + ys2Var.B + ys2Var.z;
    }
}
