package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class zr6 implements Iterator, ni3 {
    public final /* synthetic */ int x = 1;
    public final Iterator y;

    public zr6(Object[] objArr) {
        objArr.getClass();
        this.y = new a3(objArr);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.x;
        Iterator it = this.y;
        switch (i) {
            case 0:
                return ((a3) it).hasNext();
            default:
                return it.hasNext();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.x;
        Iterator it = this.y;
        switch (i) {
            case 0:
                return ((a3) it).next();
            default:
                Object obj = ((b18) it.next()).get();
                if (obj != null) {
                    return obj;
                }
                a66.k("The next element was garbage collected.");
                return null;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.x) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                this.y.remove();
                return;
        }
    }

    public zr6(Iterator it) {
        this.y = it;
    }
}
