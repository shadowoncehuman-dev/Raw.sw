package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class pb0 extends h4 {
    public final /* synthetic */ qb0 E;

    public pb0(qb0 qb0Var) {
        this.E = qb0Var;
    }

    public final String g() {
        nb0 nb0Var = (nb0) this.E.x.get();
        if (nb0Var == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return "tag=[" + nb0Var.a + "]";
    }
}
