package defpackage;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class kv extends o0 {
    public final void h(no2 no2Var, boolean z) {
        no2Var.k0(z, 49, this.x);
    }

    public final int j(boolean z) {
        int iJ = z ? 4 : 3;
        for (y yVar : this.x) {
            iJ += yVar.b().j(true);
        }
        return iJ;
    }
}
