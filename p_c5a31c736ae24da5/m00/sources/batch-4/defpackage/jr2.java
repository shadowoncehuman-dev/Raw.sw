package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class jr2 implements Runnable {
    public final /* synthetic */ int x;
    public final /* synthetic */ kr2 y;
    public final /* synthetic */ int z;

    public /* synthetic */ jr2(kr2 kr2Var, int i, int i2) {
        this.x = i2;
        this.y = kr2Var;
        this.z = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.x;
        int i2 = this.z;
        kr2 kr2Var = this.y;
        switch (i) {
            case 0:
                Iterator it = kr2Var.b.iterator();
                while (it.hasNext()) {
                    ((lr2) it.next()).b(i2);
                }
                break;
            default:
                kr2Var.b(i2);
                break;
        }
    }
}
