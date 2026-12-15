package defpackage;

import java.io.File;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class c21 implements k21, h21 {
    public int A = -1;
    public rk3 B;
    public List C;
    public int D;
    public volatile cf4 E;
    public File F;
    public final List x;
    public final r51 y;
    public final j21 z;

    public c21(List list, r51 r51Var, j21 j21Var) {
        this.x = list;
        this.y = r51Var;
        this.z = j21Var;
    }

    @Override // defpackage.k21
    public final boolean b() {
        while (true) {
            List list = this.C;
            boolean z = false;
            if (list != null && this.D < list.size()) {
                this.E = null;
                while (!z && this.D < this.C.size()) {
                    List list2 = this.C;
                    int i = this.D;
                    this.D = i + 1;
                    df4 df4Var = (df4) list2.get(i);
                    File file = this.F;
                    r51 r51Var = this.y;
                    this.E = df4Var.b(file, r51Var.e, r51Var.f, r51Var.i);
                    if (this.E != null && this.y.c(this.E.c.b()) != null) {
                        this.E.c.d(this.y.o, this);
                        z = true;
                    }
                }
                return z;
            }
            int i2 = this.A + 1;
            this.A = i2;
            if (i2 >= this.x.size()) {
                return false;
            }
            rk3 rk3Var = (rk3) this.x.get(this.A);
            r51 r51Var2 = this.y;
            File fileP = r51Var2.h.a().P(new d21(rk3Var, r51Var2.n));
            this.F = fileP;
            if (fileP != null) {
                this.B = rk3Var;
                this.C = this.y.c.a().f(fileP);
                this.D = 0;
            }
        }
    }

    @Override // defpackage.k21
    public final void cancel() {
        cf4 cf4Var = this.E;
        if (cf4Var != null) {
            cf4Var.c.cancel();
        }
    }

    @Override // defpackage.h21
    public final void e(Exception exc) {
        this.z.a(this.B, exc, this.E.c, u21.z);
    }

    @Override // defpackage.h21
    public final void s(Object obj) {
        this.z.c(this.B, obj, this.E.c, u21.z, this.B);
    }
}
