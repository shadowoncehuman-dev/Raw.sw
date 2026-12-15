package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class sa8 implements Iterator {
    public final /* synthetic */ Iterator x;
    public final /* synthetic */ Iterator y;

    public sa8(wa8 wa8Var, Iterator it, Iterator it2) {
        this.x = it;
        this.y = it2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.x.hasNext()) {
            return true;
        }
        return this.y.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        Iterator it = this.x;
        if (it.hasNext()) {
            return new ac8(((Integer) it.next()).toString());
        }
        Iterator it2 = this.y;
        if (it2.hasNext()) {
            return new ac8((String) it2.next());
        }
        of7.c();
        return null;
    }
}
