package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class dx implements w21 {
    public f31 A;
    public final boolean x;
    public final ArrayList y = new ArrayList(1);
    public int z;

    public dx(boolean z) {
        this.x = z;
    }

    public final void a(int i) {
        f31 f31Var = this.A;
        String str = sq7.a;
        for (int i2 = 0; i2 < this.z; i2++) {
            h71 h71Var = (h71) this.y.get(i2);
            boolean z = this.x;
            synchronized (h71Var) {
                g06 g06Var = h71.p;
                if (z && (f31Var.i & 8) != 8) {
                    h71Var.i += (long) i;
                }
            }
        }
    }

    public final void c() {
        f31 f31Var = this.A;
        String str = sq7.a;
        for (int i = 0; i < this.z; i++) {
            h71 h71Var = (h71) this.y.get(i);
            boolean z = this.x;
            synchronized (h71Var) {
                try {
                    g06 g06Var = h71.p;
                    if (z && (f31Var.i & 8) != 8) {
                        t78.s(h71Var.g > 0);
                        h71Var.d.getClass();
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        int i2 = (int) (jElapsedRealtime - h71Var.h);
                        h71Var.j += (long) i2;
                        long j = h71Var.k;
                        long j2 = h71Var.i;
                        h71Var.k = j + j2;
                        if (i2 > 0) {
                            h71Var.f.a((j2 * 8000.0f) / i2, (int) Math.sqrt(j2));
                            if (h71Var.j >= 2000 || h71Var.k >= 524288) {
                                h71Var.l = (long) h71Var.f.k();
                            }
                            h71Var.b(h71Var.i, h71Var.l, i2);
                            h71Var.h = jElapsedRealtime;
                            h71Var.i = 0L;
                        }
                        h71Var.g--;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.A = null;
    }

    public final void g() {
        for (int i = 0; i < this.z; i++) {
            ((h71) this.y.get(i)).getClass();
        }
    }

    public final void j(f31 f31Var) {
        this.A = f31Var;
        for (int i = 0; i < this.z; i++) {
            h71 h71Var = (h71) this.y.get(i);
            boolean z = this.x;
            synchronized (h71Var) {
                try {
                    g06 g06Var = h71.p;
                    if (z && (f31Var.i & 8) != 8) {
                        if (h71Var.g == 0) {
                            h71Var.d.getClass();
                            h71Var.h = SystemClock.elapsedRealtime();
                        }
                        h71Var.g++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // defpackage.w21
    public final void w(h71 h71Var) {
        h71Var.getClass();
        ArrayList arrayList = this.y;
        if (arrayList.contains(h71Var)) {
            return;
        }
        arrayList.add(h71Var);
        this.z++;
    }
}
