package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class hb1 extends ko8 {
    public final boolean A;
    public final Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code duplicated, block: B:13:0x001e */
    public hb1(ut6 ut6Var, boolean z, boolean z2) {
        Object obj;
        Boolean bool;
        Boolean bool2;
        super(ut6Var);
        uf2 uf2Var = ut6Var.c;
        int i = ut6Var.a;
        Object obj2 = uf2.s0;
        Object obj3 = null;
        if (i == 2) {
            if (z) {
                sf2 sf2Var = uf2Var.h0;
                if (sf2Var != null) {
                    obj = sf2Var.j;
                    if (obj != obj2) {
                        obj3 = obj;
                    } else if (sf2Var != null) {
                        obj3 = sf2Var.i;
                    }
                }
            } else {
                sf2 sf2Var2 = uf2Var.h0;
                if (sf2Var2 != null) {
                    obj3 = sf2Var2.g;
                }
            }
        } else if (z) {
            sf2 sf2Var3 = uf2Var.h0;
            if (sf2Var3 != null) {
                obj = sf2Var3.h;
                if (obj != obj2) {
                    obj3 = obj;
                } else if (sf2Var3 != null) {
                    obj3 = sf2Var3.g;
                }
            }
        } else {
            sf2 sf2Var4 = uf2Var.h0;
            if (sf2Var4 != null) {
                obj3 = sf2Var4.i;
            }
        }
        this.z = obj3;
        boolean zBooleanValue = true;
        if (i == 2) {
            if (z) {
                sf2 sf2Var5 = uf2Var.h0;
                if (sf2Var5 != null && (bool2 = sf2Var5.l) != null) {
                    zBooleanValue = bool2.booleanValue();
                }
            } else {
                sf2 sf2Var6 = uf2Var.h0;
                if (sf2Var6 != null && (bool = sf2Var6.m) != null) {
                    zBooleanValue = bool.booleanValue();
                }
            }
        }
        this.A = zBooleanValue;
        if (z2) {
            if (z) {
                sf2 sf2Var7 = uf2Var.h0;
            } else {
                uf2Var.getClass();
            }
        }
    }
}
