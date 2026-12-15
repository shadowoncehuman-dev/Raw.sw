package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class pq1 {
    public int a = 1;
    public final sd4 b;
    public sd4 c;
    public sd4 d;
    public int e;
    public int f;

    public pq1(sd4 sd4Var) {
        this.b = sd4Var;
        this.c = sd4Var;
    }

    public final void a() {
        this.a = 1;
        this.c = this.b;
        this.f = 0;
    }

    public final boolean b() {
        pd4 pd4VarB = this.c.b.b();
        int iA = pd4VarB.a(6);
        return !(iA == 0 || ((ByteBuffer) ((j14) pd4VarB).A).get(iA + ((j14) pd4VarB).x) == 0) || this.e == 65039;
    }
}
