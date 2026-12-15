package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class x43 extends t75 {
    public final boolean l;

    public x43(String str, y43 y43Var) {
        super(str, y43Var, 1);
        this.l = true;
    }

    @Override // defpackage.t75
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof x43) {
            pj6 pj6Var = (pj6) obj;
            if (this.a.equals(pj6Var.a())) {
                x43 x43Var = (x43) obj;
                if (x43Var.l && Arrays.equals((pj6[]) this.j.getValue(), (pj6[]) x43Var.j.getValue())) {
                    int iD = pj6Var.d();
                    int i = this.c;
                    if (i == iD) {
                        for (int i2 = 0; i2 < i; i2++) {
                            if (t73.d(g(i2).a(), pj6Var.g(i2).a()) && t73.d(g(i2).k(), pj6Var.g(i2).k())) {
                            }
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // defpackage.t75
    public final int hashCode() {
        return super.hashCode() * 31;
    }

    @Override // defpackage.t75
    public final boolean isInline() {
        return this.l;
    }
}
