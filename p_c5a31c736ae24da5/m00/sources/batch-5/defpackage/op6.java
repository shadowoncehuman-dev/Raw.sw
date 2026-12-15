package defpackage;

import android.os.ConditionVariable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class op6 extends Thread {
    public final /* synthetic */ ConditionVariable x;
    public final /* synthetic */ pp6 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public op6(pp6 pp6Var, ConditionVariable conditionVariable) {
        super("ExoPlayer:SimpleCacheInit");
        this.y = pp6Var;
        this.x = conditionVariable;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        synchronized (this.y) {
            this.x.open();
            pp6.a(this.y);
            this.y.b.getClass();
        }
    }
}
