package defpackage;

import android.graphics.PointF;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class hv6 extends tx {
    public final PointF i;
    public final PointF j;
    public final ob2 k;
    public final ob2 l;
    public s58 m;
    public s58 n;

    public hv6(ob2 ob2Var, ob2 ob2Var2) {
        super(Collections.EMPTY_LIST);
        this.i = new PointF();
        this.j = new PointF();
        this.k = ob2Var;
        this.l = ob2Var2;
        i(this.d);
    }

    @Override // defpackage.tx
    public final Object e() {
        return l();
    }

    @Override // defpackage.tx
    public final /* bridge */ /* synthetic */ Object f(gl3 gl3Var, float f) {
        return l();
    }

    @Override // defpackage.tx
    public final void i(float f) {
        ob2 ob2Var = this.k;
        ob2Var.i(f);
        ob2 ob2Var2 = this.l;
        ob2Var2.i(f);
        this.i.set(((Float) ob2Var.e()).floatValue(), ((Float) ob2Var2.e()).floatValue());
        int i = 0;
        while (true) {
            ArrayList arrayList = this.a;
            if (i >= arrayList.size()) {
                return;
            }
            ((qx) arrayList.get(i)).a();
            i++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0039 */
    public final PointF l() {
        Float f;
        Float f2 = null;
        if (this.m != null) {
            ob2 ob2Var = this.k;
            gl3 gl3VarJ = ob2Var.c.j();
            if (gl3VarJ != null) {
                Float f3 = gl3VarJ.h;
                s58 s58Var = this.m;
                float f4 = gl3VarJ.g;
                f = (Float) s58Var.k(f4, f3 == null ? f4 : f3.floatValue(), (Float) gl3VarJ.b, (Float) gl3VarJ.c, ob2Var.c(), ob2Var.d(), ob2Var.d);
            } else {
                f = null;
            }
        } else {
            f = null;
        }
        if (this.n != null) {
            ob2 ob2Var2 = this.l;
            gl3 gl3VarJ2 = ob2Var2.c.j();
            if (gl3VarJ2 != null) {
                Float f5 = gl3VarJ2.h;
                s58 s58Var2 = this.n;
                float f6 = gl3VarJ2.g;
                f2 = (Float) s58Var2.k(f6, f5 == null ? f6 : f5.floatValue(), (Float) gl3VarJ2.b, (Float) gl3VarJ2.c, ob2Var2.c(), ob2Var2.d(), ob2Var2.d);
            }
        }
        PointF pointF = this.i;
        PointF pointF2 = this.j;
        if (f == null) {
            pointF2.set(pointF.x, 0.0f);
        } else {
            pointF2.set(f.floatValue(), 0.0f);
        }
        if (f2 == null) {
            pointF2.set(pointF2.x, pointF.y);
            return pointF2;
        }
        pointF2.set(pointF2.x, f2.floatValue());
        return pointF2;
    }
}
