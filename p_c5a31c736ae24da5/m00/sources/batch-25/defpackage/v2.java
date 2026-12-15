package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class v2 implements Iterator, ni3 {
    public int x;
    public Object y;

    public abstract void a();

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.x;
        if (i == 0) {
            this.x = 3;
            a();
            return this.x == 1;
        }
        if (i == 1) {
            return true;
        }
        if (i == 2) {
            return false;
        }
        p70.s("hasNext called when the iterator is in the FAILED state.");
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.x;
        if (i == 1) {
            this.x = 0;
            return this.y;
        }
        if (i != 2) {
            this.x = 3;
            a();
            if (this.x == 1) {
                this.x = 0;
                return this.y;
            }
        }
        of7.c();
        return null;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
