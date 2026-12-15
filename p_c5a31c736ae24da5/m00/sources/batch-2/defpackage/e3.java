package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class e3 implements Iterator {
    public final /* synthetic */ uh4 B;
    public final /* synthetic */ int C;
    public final Iterator x;
    public Object y = null;
    public Collection z = null;
    public Iterator A = e93.x;

    public e3(uh4 uh4Var, int i) {
        this.C = i;
        this.B = uh4Var;
        this.x = uh4Var.B.entrySet().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.x.hasNext() || this.A.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.A.hasNext()) {
            Map.Entry entry = (Map.Entry) this.x.next();
            this.y = entry.getKey();
            Collection collection = (Collection) entry.getValue();
            this.z = collection;
            this.A = collection.iterator();
        }
        Object obj = this.y;
        Object next = this.A.next();
        switch (this.C) {
            case 0:
                return next;
            default:
                return new z23(obj, next);
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.A.remove();
        Collection collection = this.z;
        Objects.requireNonNull(collection);
        if (collection.isEmpty()) {
            this.x.remove();
        }
        this.B.C--;
    }
}
