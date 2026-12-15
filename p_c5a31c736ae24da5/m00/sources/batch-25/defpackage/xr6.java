package defpackage;

import java.util.AbstractList;
import java.util.ConcurrentModificationException;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class xr6 implements Iterator {
    public boolean x;
    public final int y;
    public final /* synthetic */ yr6 z;

    public xr6(yr6 yr6Var) {
        this.z = yr6Var;
        this.y = ((AbstractList) yr6Var).modCount;
    }

    public final void a() {
        yr6 yr6Var = this.z;
        int i = ((AbstractList) yr6Var).modCount;
        int i2 = this.y;
        if (i == i2) {
            return;
        }
        throw new ConcurrentModificationException("ModCount: " + ((AbstractList) yr6Var).modCount + "; expected: " + i2);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.x;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.x) {
            of7.c();
            return null;
        }
        this.x = true;
        a();
        return this.z.y;
    }

    @Override // java.util.Iterator
    public final void remove() {
        a();
        this.z.clear();
    }
}
