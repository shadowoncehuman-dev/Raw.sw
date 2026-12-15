package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class qo0 extends ux {
    public tx D;
    public final ArrayList E;
    public final RectF F;
    public final RectF G;
    public final RectF H;
    public final ov4 I;
    public final sw J;
    public float K;
    public boolean L;
    public final mn1 M;

    public qo0(oz3 oz3Var, mo3 mo3Var, List list, zy3 zy3Var) {
        ux uxVar;
        ux qo0Var;
        String str;
        super(oz3Var, mo3Var);
        this.E = new ArrayList();
        this.F = new RectF();
        this.G = new RectF();
        this.H = new RectF();
        this.I = new ov4();
        this.J = new sw(15, (byte) 0);
        this.L = true;
        ya yaVar = mo3Var.s;
        if (yaVar != null) {
            ob2 ob2VarH1 = yaVar.h1();
            this.D = ob2VarH1;
            e(ob2VarH1);
            this.D.a(this);
        } else {
            this.D = null;
        }
        ky3 ky3Var = new ky3(zy3Var.j.size());
        ux uxVar2 = null;
        for (int size = list.size() - 1; size >= 0; size--) {
            mo3 mo3Var2 = (mo3) list.get(size);
            int iY = bv0.y(mo3Var2.e);
            if (iY == 0) {
                qo0Var = new qo0(oz3Var, mo3Var2, (List) zy3Var.c.get(mo3Var2.g), zy3Var);
            } else if (iY == 1) {
                qo0Var = new ss6(oz3Var, mo3Var2);
            } else if (iY == 2) {
                qo0Var = new zz2(oz3Var, mo3Var2);
            } else if (iY == 3) {
                qo0Var = new sq4(oz3Var, mo3Var2);
            } else if (iY == 4) {
                qo0Var = new km6(oz3Var, mo3Var2, this, zy3Var);
            } else if (iY != 5) {
                switch (mo3Var2.e) {
                    case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                        str = "PRE_COMP";
                        break;
                    case 2:
                        str = "SOLID";
                        break;
                    case 3:
                        str = "IMAGE";
                        break;
                    case 4:
                        str = "NULL";
                        break;
                    case 5:
                        str = "SHAPE";
                        break;
                    case 6:
                        str = "TEXT";
                        break;
                    case 7:
                        str = "UNKNOWN";
                        break;
                    default:
                        str = "null";
                        break;
                }
                mx3.b("Unknown layer type ".concat(str));
                qo0Var = null;
            } else {
                qo0Var = new j97(oz3Var, mo3Var2);
            }
            if (qo0Var != null) {
                ky3Var.e(qo0Var.p.d, qo0Var);
                if (uxVar2 != null) {
                    uxVar2.s = qo0Var;
                    uxVar2 = null;
                } else {
                    this.E.add(0, qo0Var);
                    int iY2 = bv0.y(mo3Var2.u);
                    if (iY2 == 1 || iY2 == 2) {
                        uxVar2 = qo0Var;
                    }
                }
            }
        }
        for (int i = 0; i < ky3Var.f(); i++) {
            ux uxVar3 = (ux) ky3Var.b(ky3Var.d(i));
            if (uxVar3 != null && (uxVar = (ux) ky3Var.b(uxVar3.p.f)) != null) {
                uxVar3.t = uxVar;
            }
        }
        k71 k71Var = ((ux) this).p.x;
        if (k71Var != null) {
            this.M = new mn1(this, this, k71Var);
        }
    }

    public final void d(RectF rectF, Matrix matrix, boolean z) {
        super.d(rectF, matrix, z);
        ArrayList arrayList = this.E;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            RectF rectF2 = this.F;
            rectF2.set(0.0f, 0.0f, 0.0f, 0.0f);
            ((ux) arrayList.get(size)).d(rectF2, ((ux) this).n, true);
            rectF.union(rectF2);
        }
    }

    public final void f(s58 s58Var, Object obj) {
        super.f(s58Var, obj);
        if (obj == uz3.C) {
            nr7 nr7Var = new nr7(s58Var, null);
            this.D = nr7Var;
            nr7Var.a(this);
            e(this.D);
            return;
        }
        mn1 mn1Var = this.M;
        if (obj == 5 && mn1Var != null) {
            mn1Var.c.j(s58Var);
            return;
        }
        if (obj == uz3.E && mn1Var != null) {
            mn1Var.c(s58Var);
            return;
        }
        if (obj == uz3.F && mn1Var != null) {
            mn1Var.e.j(s58Var);
            return;
        }
        if (obj == uz3.G && mn1Var != null) {
            mn1Var.f.j(s58Var);
        } else {
            if (obj != uz3.H || mn1Var == null) {
                return;
            }
            mn1Var.g.j(s58Var);
        }
    }

    public final void k(Canvas canvas, Matrix matrix, int i, jn1 jn1Var) {
        Canvas canvasE;
        boolean z = false;
        mn1 mn1Var = this.M;
        boolean z2 = (jn1Var == null && mn1Var == null) ? false : true;
        oz3 oz3Var = ((ux) this).o;
        boolean z3 = oz3Var.R;
        ArrayList<ux> arrayList = this.E;
        if ((z3 && arrayList.size() > 1 && i != 255) || (z2 && oz3Var.S)) {
            z = true;
        }
        int i2 = z ? 255 : i;
        if (mn1Var != null) {
            jn1Var = mn1Var.b(matrix, i2);
        }
        boolean z4 = this.L;
        mo3 mo3Var = ((ux) this).p;
        RectF rectF = this.G;
        if (z4 || !"__container".equals(mo3Var.c)) {
            rectF.set(0.0f, 0.0f, mo3Var.o, mo3Var.p);
            matrix.mapRect(rectF);
        } else {
            rectF.setEmpty();
            for (ux uxVar : arrayList) {
                RectF rectF2 = this.H;
                uxVar.d(rectF2, matrix, true);
                rectF.union(rectF2);
            }
        }
        ov4 ov4Var = this.I;
        if (z) {
            sw swVar = this.J;
            swVar.z = null;
            swVar.y = i;
            if (jn1Var != null) {
                if (Color.alpha(jn1Var.d) > 0) {
                    swVar.z = jn1Var;
                } else {
                    swVar.z = null;
                }
                jn1Var = null;
            }
            canvasE = ov4Var.e(canvas, rectF, swVar);
        } else {
            canvasE = canvas;
        }
        canvas.save();
        if (canvas.clipRect(rectF)) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((ux) arrayList.get(size)).h(canvasE, matrix, i2, jn1Var);
            }
        }
        if (z) {
            ov4Var.c();
        }
        canvas.restore();
    }

    public final void p(xk3 xk3Var, int i, ArrayList arrayList, xk3 xk3Var2) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList2 = this.E;
            if (i2 >= arrayList2.size()) {
                return;
            }
            ((ux) arrayList2.get(i2)).c(xk3Var, i, arrayList, xk3Var2);
            i2++;
        }
    }

    public final void q(boolean z) {
        super.q(z);
        Iterator it = this.E.iterator();
        while (it.hasNext()) {
            ((ux) it.next()).q(z);
        }
    }

    public final void r(float f) {
        this.K = f;
        super.r(f);
        tx txVar = this.D;
        mo3 mo3Var = ((ux) this).p;
        if (txVar != null) {
            zy3 zy3Var = ((ux) this).o.x;
            f = ((((Float) txVar.e()).floatValue() * mo3Var.b.n) - mo3Var.b.l) / ((zy3Var.m - zy3Var.l) + 0.01f);
        }
        if (this.D == null) {
            float f2 = mo3Var.n;
            zy3 zy3Var2 = mo3Var.b;
            f -= f2 / (zy3Var2.m - zy3Var2.l);
        }
        if (mo3Var.m != 0.0f && !"__container".equals(mo3Var.c)) {
            f /= mo3Var.m;
        }
        ArrayList arrayList = this.E;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((ux) arrayList.get(size)).r(f);
        }
    }
}
