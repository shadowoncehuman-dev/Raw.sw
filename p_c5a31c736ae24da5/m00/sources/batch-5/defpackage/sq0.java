package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class sq0 {
    public int b;
    public boolean c;
    public final or0 d;
    public final int e;
    public sq0 f;
    public ts6 i;
    public HashSet a = null;
    public int g = 0;
    public int h = Integer.MIN_VALUE;

    public sq0(or0 or0Var, int i) {
        this.d = or0Var;
        this.e = i;
    }

    public final void a(sq0 sq0Var, int i) {
        b(sq0Var, i, Integer.MIN_VALUE, false);
    }

    public final boolean b(sq0 sq0Var, int i, int i2, boolean z) {
        if (sq0Var == null) {
            j();
            return true;
        }
        if (!z && !i(sq0Var)) {
            return false;
        }
        this.f = sq0Var;
        if (sq0Var.a == null) {
            sq0Var.a = new HashSet();
        }
        HashSet hashSet = this.f.a;
        if (hashSet != null) {
            hashSet.add(this);
        }
        this.g = i;
        this.h = i2;
        return true;
    }

    public final void c(int i, v28 v28Var, ArrayList arrayList) {
        HashSet hashSet = this.a;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                ej2.k(((sq0) it.next()).d, i, arrayList, v28Var);
            }
        }
    }

    public final int d() {
        if (this.c) {
            return this.b;
        }
        return 0;
    }

    public final int e() {
        sq0 sq0Var;
        if (this.d.g0 == 8) {
            return 0;
        }
        int i = this.h;
        return (i == Integer.MIN_VALUE || (sq0Var = this.f) == null || sq0Var.d.g0 != 8) ? this.g : i;
    }

    public final sq0 f() {
        int i = this.e;
        int iY = bv0.y(i);
        or0 or0Var = this.d;
        switch (iY) {
            case 0:
            case 5:
            case 6:
            case 7:
            case 8:
                return null;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                return or0Var.K;
            case 2:
                return or0Var.L;
            case 3:
                return or0Var.I;
            case 4:
                return or0Var.J;
            default:
                p70.g(bv0.x(i));
                return null;
        }
    }

    public final boolean g() {
        HashSet hashSet = this.a;
        if (hashSet == null) {
            return false;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            if (((sq0) it.next()).f().h()) {
                return true;
            }
        }
        return false;
    }

    public final boolean h() {
        return this.f != null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:46:0x0061 */
    public final boolean i(sq0 sq0Var) {
        if (sq0Var != null) {
            or0 or0Var = sq0Var.d;
            int i = sq0Var.e;
            int i2 = this.e;
            if (i != i2) {
                switch (bv0.y(i2)) {
                    case 0:
                    case 7:
                    case 8:
                        break;
                    case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                    case 3:
                        boolean z = i == 2 || i == 4;
                        if (!(or0Var instanceof zp2)) {
                            return z;
                        }
                        if (z || i == 8) {
                            return true;
                        }
                        break;
                    case 2:
                    case 4:
                        boolean z2 = i == 3 || i == 5;
                        if (!(or0Var instanceof zp2)) {
                            return z2;
                        }
                        if (z2 || i == 9) {
                            return true;
                        }
                        break;
                    case 5:
                        if (i != 2 && i != 4) {
                            return true;
                        }
                        break;
                    case 6:
                        if (i != 6 && i != 8 && i != 9) {
                            return true;
                        }
                        break;
                    default:
                        p70.g(bv0.x(i2));
                        return false;
                }
            } else if (i2 != 6 || (or0Var.E && this.d.E)) {
                return true;
            }
        }
        return false;
    }

    public final void j() {
        HashSet hashSet;
        sq0 sq0Var = this.f;
        if (sq0Var != null && (hashSet = sq0Var.a) != null) {
            hashSet.remove(this);
            if (this.f.a.size() == 0) {
                this.f.a = null;
            }
        }
        this.a = null;
        this.f = null;
        this.g = 0;
        this.h = Integer.MIN_VALUE;
        this.c = false;
        this.b = 0;
    }

    public final void k() {
        ts6 ts6Var = this.i;
        if (ts6Var == null) {
            this.i = new ts6(1);
        } else {
            ts6Var.c();
        }
    }

    public final void l(int i) {
        this.b = i;
        this.c = true;
    }

    public final String toString() {
        return this.d.h0 + ":" + bv0.x(this.e);
    }
}
