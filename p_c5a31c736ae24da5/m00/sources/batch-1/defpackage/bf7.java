package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class bf7 extends af7 {
    public final /* synthetic */ ok a;
    public final /* synthetic */ cf7 b;

    public bf7(cf7 cf7Var, ok okVar) {
        this.b = cf7Var;
        this.a = okVar;
    }

    @Override // defpackage.af7, defpackage.ye7
    public final void c(ze7 ze7Var) {
        ((ArrayList) this.a.get(this.b.y)).remove(ze7Var);
        ze7Var.C(this);
    }
}
