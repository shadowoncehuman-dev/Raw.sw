package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class zi6 extends ii6 {
    public final /* synthetic */ AtomicReferenceArray g;

    public zi6(long j, zi6 zi6Var, int i) {
        super(j, zi6Var, i);
        this.g = new AtomicReferenceArray(yi6.f);
    }

    public final int k() {
        return yi6.f;
    }

    public final void l(int i, fv0 fv0Var) {
        this.g.set(i, yi6.e);
        m();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + ((ii6) this).e + ", hashCode=" + hashCode() + ']';
    }
}
