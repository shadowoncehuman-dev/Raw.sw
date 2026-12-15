package androidx.work;

import android.content.Context;
import defpackage.jt3;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class Worker extends jt3 {
    public ol6 B;

    public Worker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    @Override // defpackage.jt3
    public final et3 b() {
        ol6 ol6Var = new ol6();
        this.y.c.execute(new d97(this, ol6Var));
        return ol6Var;
    }

    @Override // defpackage.jt3
    public final ol6 d() {
        this.B = new ol6();
        this.y.c.execute(new d97(4, this));
        return this.B;
    }

    public abstract ht3 f();
}
