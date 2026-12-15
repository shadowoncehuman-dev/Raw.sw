package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class vx1 implements Executor {
    public final /* synthetic */ int x;
    public final /* synthetic */ Object y;

    public /* synthetic */ vx1(int i, Object obj) {
        this.x = i;
        this.y = obj;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        int i = this.x;
        Object obj = this.y;
        switch (i) {
            case 0:
                ((p57) obj).c(runnable);
                break;
            case 1:
                sq7.S(((l74) obj).l, runnable);
                break;
            default:
                ((a55) obj).a.post(runnable);
                break;
        }
    }
}
