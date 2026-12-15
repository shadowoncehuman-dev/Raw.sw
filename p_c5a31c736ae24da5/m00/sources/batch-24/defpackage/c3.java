package defpackage;

import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class c3 extends d3 implements RandomAccess {
    public final d3 x;
    public final int y;
    public final int z;

    public c3(d3 d3Var, int i, int i2) {
        this.x = d3Var;
        this.y = i;
        g07.e(i, i2, d3Var.a());
        this.z = i2 - i;
    }

    @Override // defpackage.d3
    public final int a() {
        return this.z;
    }

    @Override // java.util.List
    public final Object get(int i) {
        int i2 = this.z;
        if (i < 0 || i >= i2) {
            jf4.k(bv0.f("index: ", i, i2, ", size: "));
            return null;
        }
        return this.x.get(this.y + i);
    }

    @Override // defpackage.d3, java.util.List
    public final List subList(int i, int i2) {
        g07.e(i, i2, this.z);
        int i3 = this.y;
        return new c3(this.x, i + i3, i3 + i2);
    }
}
