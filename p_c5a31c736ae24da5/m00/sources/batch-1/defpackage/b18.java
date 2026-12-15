package defpackage;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b18 extends WeakReference {
    public final int a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b18(Object obj, ReferenceQueue referenceQueue) {
        super(obj, referenceQueue);
        referenceQueue.getClass();
        this.a = obj != null ? obj.hashCode() : 0;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof b18) {
            return this == obj || t73.d(get(), ((b18) obj).get());
        }
        return false;
    }

    public final int hashCode() {
        return this.a;
    }

    public b18(Object obj) {
        super(obj);
        this.a = obj != null ? obj.hashCode() : 0;
    }
}
