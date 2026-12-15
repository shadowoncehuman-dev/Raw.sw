package defpackage;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class lv extends l0 implements w33 {
    public final y A;
    public final /* synthetic */ int B;
    public final int x;
    public final int y;
    public final int z;

    public lv(int i, int i2, int i3, y yVar) {
        if (yVar == null) {
            of7.p("'obj' cannot be null");
            throw null;
        }
        if (i2 == 0 || (i2 & 192) != i2) {
            p70.s(pa3.g(i2, "invalid tag class: "));
            throw null;
        }
        this.x = i;
        this.y = i2;
        this.z = i3;
        this.A = yVar;
    }

    public final boolean g(l0 l0Var) {
        if (!(l0Var instanceof lv)) {
            return false;
        }
        lv lvVar = (lv) l0Var;
        if (this.z != lvVar.z || this.y != lvVar.y) {
            return false;
        }
        if (this.x != lvVar.x && o() != lvVar.o()) {
            return false;
        }
        l0 l0VarB = this.A.b();
        l0 l0VarB2 = lvVar.A.b();
        if (l0VarB == l0VarB2) {
            return true;
        }
        if (o()) {
            return l0VarB.g(l0VarB2);
        }
        try {
            return Arrays.equals(l(), lvVar.l());
        } catch (IOException unused) {
            return false;
        }
    }

    public final void h(no2 no2Var, boolean z) {
        int i = this.B;
        int i2 = this.z;
        int i3 = this.y;
        y yVar = this.A;
        switch (i) {
            case 0:
                l0 l0VarB = yVar.b();
                boolean zO = o();
                if (z) {
                    if (zO || l0VarB.i()) {
                        i3 |= 32;
                    }
                    no2Var.l0(i3, i2);
                }
                if (!zO) {
                    l0VarB.h(no2Var, false);
                } else {
                    no2Var.f0(128);
                    l0VarB.h(no2Var, true);
                    no2Var.f0(0);
                    no2Var.f0(0);
                }
                break;
            case 1:
                l0 l0VarM = yVar.b().m();
                boolean zO2 = o();
                if (z) {
                    if (zO2 || l0VarM.i()) {
                        i3 |= 32;
                    }
                    no2Var.l0(i3, i2);
                }
                if (zO2) {
                    no2Var.h0(l0VarM.j(true));
                }
                l0VarM.h(no2Var.U(), zO2);
                break;
            default:
                l0 l0VarN = yVar.b().n();
                boolean zO3 = o();
                if (z) {
                    if (zO3 || l0VarN.i()) {
                        i3 |= 32;
                    }
                    no2Var.l0(i3, i2);
                }
                if (zO3) {
                    no2Var.h0(l0VarN.j(true));
                }
                l0VarN.h(no2Var.V(), zO3);
                break;
        }
    }

    public final int hashCode() {
        return this.A.b().hashCode() ^ (((this.y * 7919) ^ this.z) ^ (o() ? 15 : 240));
    }

    public final boolean i() {
        int i = this.B;
        y yVar = this.A;
        switch (i) {
            case 0:
                return o() || yVar.b().i();
            case 1:
                return o() || yVar.b().m().i();
            default:
                return o() || yVar.b().n().i();
        }
    }

    public final int j(boolean z) {
        int i = this.B;
        int i2 = this.z;
        y yVar = this.A;
        switch (i) {
            case 0:
                l0 l0VarB = yVar.b();
                boolean zO = o();
                int iJ = l0VarB.j(zO);
                if (zO) {
                    iJ += 3;
                }
                return iJ + (z ? no2.Y(i2) : 0);
            case 1:
                l0 l0VarM = yVar.b().m();
                boolean zO2 = o();
                int iJ2 = l0VarM.j(zO2);
                if (zO2) {
                    iJ2 += no2.W(iJ2);
                }
                return iJ2 + (z ? no2.Y(i2) : 0);
            default:
                l0 l0VarN = yVar.b().n();
                boolean zO3 = o();
                int iJ3 = l0VarN.j(zO3);
                if (zO3) {
                    iJ3 += no2.W(iJ3);
                }
                return iJ3 + (z ? no2.Y(i2) : 0);
        }
    }

    public l0 m() {
        switch (this.B) {
            case 1:
                return this;
            default:
                return new lv(this.x, this.y, this.z, this.A, 1);
        }
    }

    public l0 n() {
        switch (this.B) {
            case 1:
            case 2:
                return this;
            default:
                return new lv(this.x, this.y, this.z, this.A, 2);
        }
    }

    public final boolean o() {
        int i = this.x;
        return i == 1 || i == 3;
    }

    public final String toString() {
        return e74.p(this.y, this.z) + this.A;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lv(int i, int i2, int i3, y yVar, int i4) {
        this(i, i2, i3, yVar);
        this.B = i4;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public lv(boolean z, int i, y yVar, int i2) {
        this(z ? 1 : 2, 128, i, yVar);
        this.B = i2;
    }

    public final l0 f() {
        return this;
    }
}
