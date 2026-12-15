package defpackage;

import android.os.CountDownTimer;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class dz2 extends CountDownTimer {
    public final /* synthetic */ t58 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dz2(long j, t58 t58Var) {
        super(j, 1000L);
        this.a = t58Var;
    }

    @Override // android.os.CountDownTimer
    public final void onFinish() {
        this.a.W();
    }

    @Override // android.os.CountDownTimer
    public final void onTick(long j) {
    }
}
