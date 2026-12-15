package defpackage;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class to3 extends n0 {
    public byte[] y;

    public final void h(no2 no2Var, boolean z) {
        byte[] bArr;
        synchronized (this) {
            bArr = this.y;
        }
        if (bArr != null) {
            no2Var.j0(48, z, bArr);
        } else {
            super.n().h(no2Var, z);
        }
    }

    @Override // defpackage.n0
    public final int hashCode() {
        x();
        return super.hashCode();
    }

    @Override // defpackage.n0, java.lang.Iterable
    public final Iterator iterator() {
        x();
        return super.iterator();
    }

    public final int j(boolean z) {
        byte[] bArr;
        synchronized (this) {
            bArr = this.y;
        }
        return bArr != null ? no2.X(bArr.length, z) : super.n().j(z);
    }

    @Override // defpackage.n0
    public final l0 m() {
        x();
        return super.m();
    }

    @Override // defpackage.n0
    public final l0 n() {
        x();
        return super.n();
    }

    @Override // defpackage.n0
    public final y s(int i) {
        x();
        return this.x[i];
    }

    @Override // defpackage.n0
    public final int size() {
        x();
        return this.x.length;
    }

    @Override // defpackage.n0
    public final v t() {
        return ((n0) n()).t();
    }

    @Override // defpackage.n0
    public final i0 u() {
        return ((n0) n()).u();
    }

    @Override // defpackage.n0
    public final o0 v() {
        return ((n0) n()).v();
    }

    public final synchronized void x() {
        z zVar;
        if (this.y != null) {
            byte[] bArr = this.y;
            d0 d0Var = new d0(new ByteArrayInputStream(bArr), bArr.length, true);
            try {
                l0 l0VarB = d0Var.B();
                if (l0VarB == null) {
                    zVar = new z(0);
                } else {
                    z zVar2 = new z(0, false);
                    do {
                        zVar2.d(l0VarB);
                        l0VarB = d0Var.B();
                    } while (l0VarB != null);
                    zVar = zVar2;
                }
                d0Var.close();
                this.x = zVar.f();
                this.y = null;
            } catch (IOException e) {
                throw new k0("malformed ASN.1: " + e, e);
            }
        }
    }
}
