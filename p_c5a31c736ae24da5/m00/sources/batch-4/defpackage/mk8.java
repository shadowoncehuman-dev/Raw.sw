package defpackage;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class mk8 implements Runnable {
    public final /* synthetic */ Bundle A;
    public final /* synthetic */ boolean B;
    public final /* synthetic */ boolean C;
    public final /* synthetic */ boolean D;
    public final /* synthetic */ fl8 E;
    public final /* synthetic */ String x;
    public final /* synthetic */ String y;
    public final /* synthetic */ long z;

    public mk8(fl8 fl8Var, String str, String str2, long j, Bundle bundle, boolean z, boolean z2, boolean z3) {
        this.x = str;
        this.y = str2;
        this.z = j;
        this.A = bundle;
        this.B = z;
        this.C = z2;
        this.D = z3;
        this.E = fl8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.E.p1(this.x, this.y, this.z, this.A, this.B, this.C, this.D);
    }
}
