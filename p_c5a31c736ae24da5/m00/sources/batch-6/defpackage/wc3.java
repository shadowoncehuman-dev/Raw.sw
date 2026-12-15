package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class wc3 extends nd3 implements Iterable {
    public final ArrayList x = new ArrayList();

    public final boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof wc3) && ((wc3) obj).x.equals(this.x);
        }
        return true;
    }

    public final int hashCode() {
        return this.x.hashCode();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.x.iterator();
    }
}
