package defpackage;

import android.graphics.Bitmap;
import android.util.SparseArray;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class j71 implements Runnable {
    public final int A;
    public final /* synthetic */ k71 B;
    public final a10 x;
    public final j10 y;
    public final int z;

    public j71(k71 k71Var, a10 a10Var, j10 j10Var, int i, int i2) {
        this.B = k71Var;
        this.x = a10Var;
        this.y = j10Var;
        this.z = i;
        this.A = i2;
    }

    public final boolean a(int i, int i2) {
        s71 s71VarM;
        k71 k71Var = this.B;
        a10 a10Var = this.x;
        int i3 = 2;
        try {
            if (i2 == 1) {
                s71VarM = this.y.m();
            } else {
                if (i2 != 2) {
                    return false;
                }
                try {
                    s71VarM = ((k45) k71Var.y).a(a10Var.k, a10Var.l, (Bitmap.Config) k71Var.A);
                    i3 = -1;
                } catch (RuntimeException e) {
                    k71Var.getClass();
                    g12.p(k71.class, "Failed to create frame bitmap", e);
                    return false;
                }
            }
            s71 s71Var = s71VarM;
            boolean zB = b(i, s71Var, i2);
            s71.w(s71Var);
            return (zB || i3 == -1) ? zB : a(i, i3);
        } catch (Throwable th) {
            s71.w(null);
            throw th;
        }
    }

    public final boolean b(int i, s71 s71Var, int i2) {
        if (!s71.Z(s71Var) || s71Var == null || !((hb) this.B.z).w(i, (Bitmap) s71Var.J())) {
            return false;
        }
        this.B.getClass();
        g12.n("Frame %d ready.", Integer.valueOf(i), k71.class);
        synchronized (((SparseArray) this.B.C)) {
            this.y.g(i, s71Var);
        }
        return true;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            if (this.y.e(this.z)) {
                this.B.getClass();
                g12.n("Frame %d is cached already.", Integer.valueOf(this.z), k71.class);
                k71 k71Var = this.B;
                synchronized (((SparseArray) k71Var.C)) {
                    ((SparseArray) k71Var.C).remove(this.A);
                }
                return;
            }
            boolean zA = a(this.z, 1);
            k71 k71Var2 = this.B;
            if (zA) {
                k71Var2.getClass();
                g12.n("Prepared frame %d.", Integer.valueOf(this.z), k71.class);
            } else {
                k71Var2.getClass();
                Object[] objArr = {Integer.valueOf(this.z)};
                g12.a.getClass();
                if (vo4.l(6)) {
                    vo4.o(k71.class.getSimpleName(), 6, g12.k("Could not prepare frame %d.", Arrays.copyOf(objArr, 1)));
                }
            }
            k71 k71Var3 = this.B;
            synchronized (((SparseArray) k71Var3.C)) {
                ((SparseArray) k71Var3.C).remove(this.A);
            }
        } catch (Throwable th) {
            k71 k71Var4 = this.B;
            synchronized (((SparseArray) k71Var4.C)) {
                ((SparseArray) k71Var4.C).remove(this.A);
                throw th;
            }
        }
    }
}
