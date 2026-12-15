package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class x82 implements Iterator, ni3 {
    public final Iterator x;
    public final y82 y;
    public Object z;

    public x82(Iterator it, y82 y82Var) {
        it.getClass();
        this.x = it;
        this.y = y82Var;
        while (it.hasNext()) {
            Object next = it.next();
            this.z = next;
            if (this.y.a(next)) {
                return;
            }
        }
        this.z = null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.z != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object next;
        Object obj = this.z;
        obj.getClass();
        do {
            Iterator it = this.x;
            if (!it.hasNext()) {
                this.z = null;
                return obj;
            }
            next = it.next();
            this.z = next;
        } while (!this.y.a(next));
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
