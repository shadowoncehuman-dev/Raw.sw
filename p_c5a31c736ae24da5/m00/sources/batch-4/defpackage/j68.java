package defpackage;

import com.swmansion.worklets.WorkletsModule;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class j68 implements Runnable {
    public final /* synthetic */ int x;
    public final /* synthetic */ WorkletsModule y;

    public /* synthetic */ j68(WorkletsModule workletsModule, int i) {
        this.x = i;
        this.y = workletsModule;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.x;
        WorkletsModule workletsModule = this.y;
        switch (i) {
            case 0:
                WorkletsModule.b(workletsModule);
                break;
            default:
                WorkletsModule.a(workletsModule);
                break;
        }
    }
}
