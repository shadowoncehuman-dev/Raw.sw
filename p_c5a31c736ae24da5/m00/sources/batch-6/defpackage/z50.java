package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class z50 {
    public final k45 a;
    public final hb b;
    public final fa2 c;
    public final pm4 d;
    public final boolean e;
    public final int f;
    public final boolean g;
    public volatile s71 h;
    public final ConcurrentHashMap i;
    public volatile int j;
    public volatile boolean k;
    public final fa2 l;
    public int m;
    public volatile Map n;
    public volatile Set o;

    public z50(k45 k45Var, hb hbVar, fa2 fa2Var, pm4 pm4Var, int i, boolean z, boolean z2) {
        this.a = k45Var;
        this.b = hbVar;
        this.c = fa2Var;
        this.d = pm4Var;
        this.e = z;
        int iE = (e(pm4Var) * i) / 1000;
        iE = iE < 1 ? 1 : iE;
        this.f = iE;
        this.g = z2 && pm4Var.p() == 1;
        this.i = new ConcurrentHashMap();
        this.l = new fa2(pm4Var.p(), false);
        this.m = -1;
        this.n = er1.x;
        this.o = ir1.x;
        b(e(pm4Var));
        this.j = (int) (iE * 0.5f);
    }

    public static int e(pm4 pm4Var) {
        long jP = 1000 / ((long) (((ib) pm4Var.y).f / pm4Var.p()));
        if (jP < 1) {
            jP = 1;
        }
        return (int) jP;
    }

    public final void a() {
        s71.w(this.h);
        this.h = null;
        Collection collectionValues = this.i.values();
        collectionValues.getClass();
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            ((y50) it.next()).a.close();
        }
        this.i.clear();
        this.m = -1;
    }

    public final void b(int i) {
        pm4 pm4Var = this.d;
        int i2 = ((ib) pm4Var.y).f;
        int iR = pm4Var.r();
        if (iR < 1) {
            iR = 1;
        }
        int i3 = i2 * iR;
        fa2 fa2Var = this.c;
        int iP = this.d.p();
        int iE = e(this.d);
        if (i > iE) {
            i = iE;
        }
        int i4 = i >= 1 ? i : 1;
        int i5 = fa2Var.x;
        if (i4 > i5) {
            i4 = i5;
        }
        float f = (i3 / 1000.0f) * i4;
        if (f < 0.0f) {
            f = 0.0f;
        }
        float f2 = iP;
        if (f > f2) {
            f = f2;
        }
        float f3 = f2 / f;
        int i6 = 0;
        l63 l63VarY = j93.Y(0, iP);
        int iQ = y14.Q(il0.j0(l63VarY, 10));
        if (iQ < 16) {
            iQ = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iQ);
        Iterator it = l63VarY.iterator();
        while (true) {
            k63 k63Var = (k63) it;
            if (!k63Var.z) {
                this.n = linkedHashMap;
                this.o = gl0.f1(this.n.values());
                return;
            } else {
                Object next = k63Var.next();
                int iIntValue = ((Number) next).intValue();
                if (((int) (iIntValue % f3)) == 0) {
                    i6 = iIntValue;
                }
                linkedHashMap.put(next, Integer.valueOf(i6));
            }
        }
    }

    public final xb c(int i) {
        xb xbVar;
        fa2 fa2Var = this.l;
        Iterator it = new l63(0, fa2Var.x, 1).iterator();
        do {
            k63 k63Var = (k63) it;
            xbVar = null;
            if (!k63Var.z) {
                break;
            }
            int iN = fa2Var.n(i - k63Var.nextInt());
            y50 y50Var = (y50) this.i.get(Integer.valueOf(iN));
            if (y50Var != null) {
                if (y50Var.b || !y50Var.a.K()) {
                    y50Var = null;
                }
                if (y50Var != null) {
                    xbVar = new xb(iN, y50Var.a);
                }
            }
        } while (xbVar == null);
        return xbVar;
    }

    public final s58 d(int i) {
        xb xbVarC = c(i);
        if (xbVarC == null) {
            return new s58(null, 14, ci2.z);
        }
        s71 s71VarE = xbVarC.y.e();
        this.m = xbVarC.x;
        return new s58(s71VarE, 14, ci2.y);
    }

    public final void f(int i, int i2) {
        if ((this.e && (i == 0 || i2 == 0)) || this.k) {
            return;
        }
        this.k = true;
        hc.a.execute(new x50(this, i, i2, 0));
    }

    public final void g(int i, s71 s71Var) throws IOException {
        s71 s71VarP;
        xb xbVarC = c(i);
        hb hbVar = this.b;
        if (xbVarC != null && (s71VarP = xbVarC.y.p()) != null) {
            try {
                int i2 = xbVarC.x;
                if (i2 < i) {
                    Bitmap bitmap = (Bitmap) s71VarP.J();
                    if (s71Var.K() && !s71Var.J().equals(bitmap)) {
                        Canvas canvas = new Canvas((Bitmap) s71Var.J());
                        canvas.drawColor(0, PorterDuff.Mode.CLEAR);
                        canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                    }
                    Iterator it = new l63(i2 + 1, i, 1).iterator();
                    while (((k63) it).z) {
                        hbVar.w(((k63) it).nextInt(), (Bitmap) s71Var.J());
                    }
                    s71VarP.close();
                    return;
                }
                s71VarP.close();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    qj8.f(s71VarP, th);
                    throw th2;
                }
            }
        }
        if (s71Var.K()) {
            new Canvas((Bitmap) s71Var.J()).drawColor(0, PorterDuff.Mode.CLEAR);
        }
        Iterator it2 = new l63(0, i, 1).iterator();
        while (true) {
            k63 k63Var = (k63) it2;
            if (!k63Var.z) {
                return;
            } else {
                hbVar.w(k63Var.nextInt(), (Bitmap) s71Var.J());
            }
        }
    }
}
