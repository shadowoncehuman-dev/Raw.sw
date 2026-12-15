package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class hy3 implements Iterator, ni3 {
    public long A;
    public final long x;
    public final long y;
    public boolean z;

    public hy3(long j, long j2, long j3) {
        this.x = j3;
        this.y = j2;
        boolean z = false;
        if (j3 <= 0 ? j >= j2 : j <= j2) {
            z = true;
        }
        this.z = z;
        this.A = z ? j : j2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.z;
    }

    @Override // java.util.Iterator
    public final Object next() {
        long j = this.A;
        if (j != this.y) {
            this.A = this.x + j;
        } else {
            if (!this.z) {
                of7.c();
                return null;
            }
            this.z = false;
        }
        return Long.valueOf(j);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
