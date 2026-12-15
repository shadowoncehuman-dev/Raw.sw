package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class lj6 implements Iterator, ni3 {
    public final /* synthetic */ int x;
    public final Object y;
    public boolean z = true;

    public /* synthetic */ lj6(int i, Object obj) {
        this.x = i;
        this.y = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.x) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.z;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.x;
        Object obj = this.y;
        switch (i) {
            case 0:
                if (this.z) {
                    this.z = false;
                    return obj;
                }
                of7.c();
                return null;
            case 1:
                if (this.z) {
                    this.z = false;
                    return obj;
                }
                of7.c();
                return null;
            default:
                if (this.z) {
                    this.z = false;
                    return ((lx4) obj).x;
                }
                of7.c();
                return null;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.x) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }
}
