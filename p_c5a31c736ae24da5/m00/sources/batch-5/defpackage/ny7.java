package defpackage;

import com.facebook.react.fabric.ViewTransitionSnapshotManager;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class ny7 implements Runnable {
    public final /* synthetic */ int A;
    public final /* synthetic */ int x;
    public final /* synthetic */ ViewTransitionSnapshotManager y;
    public final /* synthetic */ int z;

    public /* synthetic */ ny7(ViewTransitionSnapshotManager viewTransitionSnapshotManager, int i, int i2, int i3) {
        this.x = i3;
        this.y = viewTransitionSnapshotManager;
        this.z = i;
        this.A = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.x;
        int i2 = this.A;
        int i3 = this.z;
        ViewTransitionSnapshotManager viewTransitionSnapshotManager = this.y;
        switch (i) {
            case 0:
                ViewTransitionSnapshotManager.a(viewTransitionSnapshotManager, i3, i2);
                break;
            default:
                ViewTransitionSnapshotManager.c(viewTransitionSnapshotManager, i3, i2);
                break;
        }
    }
}
