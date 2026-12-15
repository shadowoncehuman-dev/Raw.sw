package io.sentry.cache.tape;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class d implements Iterator {
    public final i x;
    public final /* synthetic */ e y;

    public d(e eVar, i iVar) {
        this.y = eVar;
        this.x = iVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.x.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return this.y.z.h((byte[]) this.x.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.x.remove();
    }
}
