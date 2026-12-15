package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class zu1 extends bv1 {
    public final /* synthetic */ dv1 A;
    public final xc0 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zu1(dv1 dv1Var, long j, xc0 xc0Var) {
        super(j);
        this.A = dv1Var;
        this.z = xc0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.z.E(this.A, Unit.INSTANCE);
    }

    public final String toString() {
        return super.toString() + this.z;
    }
}
