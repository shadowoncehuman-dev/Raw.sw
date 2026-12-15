package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class in1 implements dj6, nn1 {
    public final dj6 a;
    public final int b;

    public in1(dj6 dj6Var, int i) {
        dj6Var.getClass();
        this.a = dj6Var;
        this.b = i;
        if (i >= 0) {
            return;
        }
        p70.d(i, 46, "count must be non-negative, but was ");
        throw null;
    }

    @Override // defpackage.nn1
    public final dj6 a(int i) {
        int i2 = this.b + i;
        return i2 < 0 ? new in1(this, i) : new in1(this.a, i2);
    }

    @Override // defpackage.dj6
    public final Iterator iterator() {
        return new hn1(this);
    }
}
