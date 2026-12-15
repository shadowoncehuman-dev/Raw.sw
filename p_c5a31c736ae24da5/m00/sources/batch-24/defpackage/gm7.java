package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class gm7 implements Iterator {
    public final /* synthetic */ int x = 0;
    public Iterator y;

    public gm7(sc8 sc8Var) {
        this.y = sc8Var.x.keySet().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.x) {
            case BinaryTag.BOOLEAN /* 0 */:
                break;
        }
        return this.y.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.x) {
            case BinaryTag.BOOLEAN /* 0 */:
                break;
        }
        return (String) this.y.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.x) {
            case BinaryTag.BOOLEAN /* 0 */:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException("Remove not supported");
        }
    }

    public /* synthetic */ gm7() {
    }
}
