package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class hn1 implements Iterator, ni3 {
    public final /* synthetic */ int x = 0;
    public final Iterator y;
    public int z;

    public hn1(in1 in1Var) {
        this.y = in1Var.a.iterator();
        this.z = in1Var.b;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.x;
        Iterator it = this.y;
        switch (i) {
            case BinaryTag.BOOLEAN /* 0 */:
                break;
            default:
                return it.hasNext();
        }
        while (this.z > 0 && it.hasNext()) {
            it.next();
            this.z--;
        }
        return it.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.x;
        Iterator it = this.y;
        switch (i) {
            case BinaryTag.BOOLEAN /* 0 */:
                break;
            default:
                int i2 = this.z;
                this.z = i2 + 1;
                if (i2 >= 0) {
                    return new o43(i2, it.next());
                }
                hl0.c0();
                throw null;
        }
        while (this.z > 0 && it.hasNext()) {
            it.next();
            this.z--;
        }
        return it.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.x) {
            case BinaryTag.BOOLEAN /* 0 */:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public hn1(Iterator it) {
        it.getClass();
        this.y = it;
    }
}
