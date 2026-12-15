package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class lx4 extends nk {
    public final fd x;
    public final int y;

    public lx4(int i, fd fdVar) {
        this.x = fdVar;
        this.y = i;
    }

    @Override // defpackage.nk
    public final int a() {
        return 1;
    }

    @Override // defpackage.nk
    public final void b(int i, fd fdVar) {
        throw new IllegalStateException();
    }

    @Override // defpackage.nk
    public final Object get(int i) {
        if (i == this.y) {
            return this.x;
        }
        return null;
    }

    @Override // defpackage.nk, java.lang.Iterable
    public final Iterator iterator() {
        return new lj6(2, this);
    }
}
