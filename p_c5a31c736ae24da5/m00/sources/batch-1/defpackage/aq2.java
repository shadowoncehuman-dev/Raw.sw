package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class aq2 extends w28 {
    @Override // defpackage.yd1
    public final void a(yd1 yd1Var) {
        ee1 ee1Var = this.h;
        if (ee1Var.c && !ee1Var.j) {
            ee1Var.d((int) ((((ee1) ee1Var.l.get(0)).g * ((zp2) this.b).q0) + 0.5f));
        }
    }

    @Override // defpackage.w28
    public final void d() {
        or0 or0Var = this.b;
        zp2 zp2Var = (zp2) or0Var;
        int i = zp2Var.r0;
        int i2 = zp2Var.s0;
        int i3 = zp2Var.u0;
        ee1 ee1Var = this.h;
        if (i3 == 1) {
            if (i != -1) {
                ee1Var.l.add(or0Var.T.d.h);
                this.b.T.d.h.k.add(ee1Var);
                ee1Var.f = i;
            } else if (i2 != -1) {
                ee1Var.l.add(or0Var.T.d.i);
                this.b.T.d.i.k.add(ee1Var);
                ee1Var.f = -i2;
            } else {
                ee1Var.b = true;
                ee1Var.l.add(or0Var.T.d.i);
                this.b.T.d.i.k.add(ee1Var);
            }
            m(this.b.d.h);
            m(this.b.d.i);
            return;
        }
        if (i != -1) {
            ee1Var.l.add(or0Var.T.e.h);
            this.b.T.e.h.k.add(ee1Var);
            ee1Var.f = i;
        } else if (i2 != -1) {
            ee1Var.l.add(or0Var.T.e.i);
            this.b.T.e.i.k.add(ee1Var);
            ee1Var.f = -i2;
        } else {
            ee1Var.b = true;
            ee1Var.l.add(or0Var.T.e.i);
            this.b.T.e.i.k.add(ee1Var);
        }
        m(this.b.e.h);
        m(this.b.e.i);
    }

    @Override // defpackage.w28
    public final void e() {
        or0 or0Var = this.b;
        int i = ((zp2) or0Var).u0;
        ee1 ee1Var = this.h;
        if (i == 1) {
            or0Var.Y = ee1Var.g;
        } else {
            or0Var.Z = ee1Var.g;
        }
    }

    @Override // defpackage.w28
    public final void f() {
        this.h.c();
    }

    @Override // defpackage.w28
    public final boolean k() {
        return false;
    }

    public final void m(ee1 ee1Var) {
        ee1 ee1Var2 = this.h;
        ee1Var2.k.add(ee1Var);
        ee1Var.l.add(ee1Var2);
    }
}
