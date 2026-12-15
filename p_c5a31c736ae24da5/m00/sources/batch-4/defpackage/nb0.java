package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class nb0 {
    public Object a;
    public qb0 b;
    public m36 c;
    public boolean d;

    public final void finalize() {
        m36 m36Var;
        qb0 qb0Var = this.b;
        if (qb0Var != null) {
            pb0 pb0Var = qb0Var.y;
            if (!pb0Var.isDone()) {
                pb0Var.k(new ob0("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.a));
            }
        }
        if (this.d || (m36Var = this.c) == null) {
            return;
        }
        m36Var.j(null);
    }
}
