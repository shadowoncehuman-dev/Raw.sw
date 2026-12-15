package defpackage;

import java.io.IOException;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ko0 implements g94, xm1 {
    public final /* synthetic */ mo0 A;
    public final Object x;
    public qi2 y;
    public wm1 z;

    public ko0(mo0 mo0Var, Object obj) {
        this.A = mo0Var;
        this.y = mo0Var.k(null);
        this.z = new wm1(((xx) mo0Var).A.c, 0, null);
        this.x = obj;
    }

    @Override // defpackage.xm1
    public final void K(int i, z84 z84Var) {
        if (a(i, z84Var)) {
            this.z.e();
        }
    }

    public final void P(int i, z84 z84Var, au3 au3Var, b64 b64Var, int i2) {
        if (a(i, z84Var)) {
            qi2 qi2Var = this.y;
            b64 b64VarB = b(b64Var, z84Var);
            qi2Var.getClass();
            qi2Var.m(new c94(qi2Var, au3Var, b64VarB, i2));
        }
    }

    public final boolean a(int i, z84 z84Var) {
        z84 z84VarY;
        Object obj = this.x;
        mo0 mo0Var = this.A;
        if (z84Var != null) {
            z84VarY = mo0Var.y(obj, z84Var);
            if (z84VarY == null) {
                return false;
            }
        } else {
            z84VarY = null;
        }
        int iA = mo0Var.A(i, obj);
        qi2 qi2Var = this.y;
        if (qi2Var.y != iA || !Objects.equals((z84) qi2Var.z, z84VarY)) {
            this.y = new qi2((CopyOnWriteArrayList) ((xx) mo0Var).z.A, iA, z84VarY);
        }
        wm1 wm1Var = this.z;
        if (wm1Var.a == iA && Objects.equals(wm1Var.b, z84VarY)) {
            return true;
        }
        this.z = new wm1(((xx) mo0Var).A.c, iA, z84VarY);
        return true;
    }

    public final b64 b(b64 b64Var, z84 z84Var) {
        long j = b64Var.f;
        mo0 mo0Var = this.A;
        Object obj = this.x;
        long jZ = mo0Var.z(j, obj);
        long j2 = b64Var.g;
        long jZ2 = mo0Var.z(j2, obj);
        return (jZ == j && jZ2 == j2) ? b64Var : new b64(b64Var.a, b64Var.b, b64Var.c, b64Var.d, b64Var.e, jZ, jZ2);
    }

    @Override // defpackage.xm1
    public final void h(int i, z84 z84Var, Exception exc) {
        if (a(i, z84Var)) {
            this.z.d(exc);
        }
    }

    public final void i(int i, z84 z84Var, b64 b64Var) {
        if (a(i, z84Var)) {
            qi2 qi2Var = this.y;
            b64 b64VarB = b(b64Var, z84Var);
            qi2Var.getClass();
            qi2Var.m(new m60(qi2Var, 16, b64VarB));
        }
    }

    public final void j(int i, z84 z84Var, b64 b64Var) {
        if (a(i, z84Var)) {
            qi2 qi2Var = this.y;
            b64 b64VarB = b(b64Var, z84Var);
            z84 z84Var2 = (z84) qi2Var.z;
            z84Var2.getClass();
            qi2Var.m(new fm(qi2Var, z84Var2, b64VarB, 8));
        }
    }

    @Override // defpackage.xm1
    public final void m(int i, z84 z84Var, int i2) {
        if (a(i, z84Var)) {
            this.z.c(i2);
        }
    }

    public final void r(int i, z84 z84Var, au3 au3Var, b64 b64Var) {
        if (a(i, z84Var)) {
            qi2 qi2Var = this.y;
            b64 b64VarB = b(b64Var, z84Var);
            qi2Var.getClass();
            qi2Var.m(new d94(qi2Var, au3Var, b64VarB, 1));
        }
    }

    @Override // defpackage.xm1
    public final void t(int i, z84 z84Var, s9 s9Var) {
        if (a(i, z84Var)) {
            this.z.a(s9Var);
        }
    }

    public final void v(int i, z84 z84Var, au3 au3Var, b64 b64Var) {
        if (a(i, z84Var)) {
            qi2 qi2Var = this.y;
            b64 b64VarB = b(b64Var, z84Var);
            qi2Var.getClass();
            qi2Var.m(new d94(qi2Var, au3Var, b64VarB, 0));
        }
    }

    public final void x(int i, z84 z84Var, au3 au3Var, b64 b64Var, IOException iOException, boolean z) {
        if (a(i, z84Var)) {
            qi2 qi2Var = this.y;
            b64 b64VarB = b(b64Var, z84Var);
            qi2Var.getClass();
            qi2Var.m(new e94(qi2Var, au3Var, b64VarB, iOException, z));
        }
    }

    @Override // defpackage.xm1
    public final void z(int i, z84 z84Var) {
        if (a(i, z84Var)) {
            this.z.b();
        }
    }
}
