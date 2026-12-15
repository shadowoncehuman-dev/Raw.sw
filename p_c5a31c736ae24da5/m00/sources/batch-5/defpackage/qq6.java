package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class qq6 implements tc6 {
    public int x;
    public boolean y;
    public final /* synthetic */ sq6 z;

    public qq6(sq6 sq6Var) {
        this.z = sq6Var;
    }

    public final void a() {
        if (this.y) {
            return;
        }
        sq6 sq6Var = this.z;
        sq6Var.B.q(je4.i(sq6Var.G.n), sq6Var.G, 0, null, 0L);
        this.y = true;
    }

    public final void b() throws IOException {
        sq6 sq6Var = this.z;
        if (sq6Var.H) {
            return;
        }
        sq6Var.F.b();
    }

    public final boolean h() {
        return this.z.I;
    }

    public final int l(long j) {
        a();
        if (j <= 0 || this.x == 2) {
            return 0;
        }
        this.x = 2;
        return 1;
    }

    public final int o(d68 d68Var, i61 i61Var, int i) {
        a();
        sq6 sq6Var = this.z;
        boolean z = sq6Var.I;
        if (z && sq6Var.J == null) {
            this.x = 2;
        }
        int i2 = this.x;
        if (i2 == 2) {
            i61Var.a(4);
            return -4;
        }
        if ((i & 2) != 0 || i2 == 0) {
            d68Var.z = sq6Var.G;
            this.x = 1;
            return -5;
        }
        if (!z) {
            return -3;
        }
        sq6Var.J.getClass();
        i61Var.a(1);
        i61Var.D = 0L;
        if ((i & 4) == 0) {
            i61Var.z(sq6Var.K);
            i61Var.B.put(sq6Var.J, 0, sq6Var.K);
        }
        if ((i & 1) == 0) {
            this.x = 2;
        }
        return -4;
    }
}
