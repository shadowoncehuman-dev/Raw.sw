package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class da6 extends n96 {
    @Override // defpackage.n96, defpackage.o96
    public final void f(s96 s96Var) throws va6 {
        if (s96Var instanceof ca6) {
            this.i.add(s96Var);
            return;
        }
        throw new va6("Text content elements cannot contain " + s96Var + " elements.");
    }
}
