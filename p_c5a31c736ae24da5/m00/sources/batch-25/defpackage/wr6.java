package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class wr6 implements Iterator {
    public static final wr6 y = new wr6(0);
    public final /* synthetic */ int x;

    public /* synthetic */ wr6(int i) {
        this.x = i;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.x) {
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.x) {
            case 0:
                throw new NoSuchElementException();
            default:
                throw new NoSuchElementException();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.x) {
            case 0:
                throw new IllegalStateException();
            default:
                throw new UnsupportedOperationException();
        }
    }
}
