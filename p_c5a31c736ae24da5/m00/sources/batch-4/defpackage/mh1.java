package defpackage;

import com.facebook.react.modules.dialog.DialogModule;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class mh1 {
    public final lg2 a;
    public o9 b;
    public final /* synthetic */ DialogModule c;

    public mh1(DialogModule dialogModule, lg2 lg2Var) {
        this.c = dialogModule;
        this.a = lg2Var;
    }

    public final void a() {
        o9 o9Var;
        if (DialogModule.access$isInForeground$p(this.c) && (o9Var = (o9) this.a.D("com.facebook.catalyst.react.dialog.DialogModule")) != null && ((uf2) o9Var).x >= 7) {
            o9Var.a0(false, false);
        }
    }
}
