package defpackage;

import androidx.work.impl.WorkDatabase;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class l58 {
    public final fk6 a;
    public final sb5 b;
    public final b68 c;

    static {
        fa2.r("WMFgUpdater");
    }

    public l58(WorkDatabase workDatabase, sb5 sb5Var, fk6 fk6Var) {
        this.b = sb5Var;
        this.a = fk6Var;
        this.c = workDatabase.B();
    }
}
