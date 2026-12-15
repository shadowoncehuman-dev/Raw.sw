package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class q66 implements Iterator {
    public final p66 x;
    public r80 y;
    public int z;

    public q66(r66 r66Var) {
        p66 p66Var = new p66(r66Var);
        this.x = p66Var;
        this.y = new r80(p66Var.next());
        this.z = r66Var.y;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.z > 0;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.y.hasNext()) {
            this.y = new r80(this.x.next());
        }
        this.z--;
        return Byte.valueOf(this.y.a());
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
