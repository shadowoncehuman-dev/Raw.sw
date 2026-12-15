package defpackage;

import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class f06 extends i33 {
    public static final f06 F = new f06();
    public final transient Object A;
    public final transient Object[] B;
    public final transient int C;
    public final transient int D;
    public final transient f06 E;

    public f06(int i, Object[] objArr) {
        this.B = objArr;
        this.D = i;
        this.C = 0;
        int i2 = i >= 2 ? s33.i(i) : 0;
        Object objG = l06.g(objArr, i, i2, 0);
        if (objG instanceof Object[]) {
            throw ((h33) ((Object[]) objG)[2]).a();
        }
        this.A = objG;
        Object objG2 = l06.g(objArr, i, i2, 1);
        if (objG2 instanceof Object[]) {
            throw ((h33) ((Object[]) objG2)[2]).a();
        }
        this.E = new f06(objG2, objArr, i, this);
    }

    @Override // defpackage.i33
    public final i06 b() {
        return new i06(this, this.B, this.C, this.D);
    }

    @Override // defpackage.i33
    public final j06 c() {
        return new j06(this, new k06(this.B, this.C, this.D));
    }

    @Override // defpackage.i33
    public final y23 d() {
        throw new AssertionError("should never be called");
    }

    @Override // defpackage.i33
    /* JADX INFO: renamed from: e */
    public final y23 values() {
        f06 f06Var = this.E;
        s33 s33Var = f06Var.y;
        if (s33Var != null) {
            return s33Var;
        }
        j06 j06VarC = f06Var.c();
        f06Var.y = j06VarC;
        return j06VarC;
    }

    @Override // defpackage.i33, java.util.Map
    public final Object get(Object obj) {
        Object objH = l06.h(this.A, this.B, this.D, this.C, obj);
        if (objH == null) {
            return null;
        }
        return objH;
    }

    @Override // java.util.Map
    public final int size() {
        return this.D;
    }

    @Override // defpackage.i33, java.util.Map
    public final Collection values() {
        f06 f06Var = this.E;
        s33 s33Var = f06Var.y;
        if (s33Var != null) {
            return s33Var;
        }
        j06 j06VarC = f06Var.c();
        f06Var.y = j06VarC;
        return j06VarC;
    }

    public f06() {
        this.A = null;
        this.B = new Object[0];
        this.C = 0;
        this.D = 0;
        this.E = this;
    }

    public f06(Object obj, Object[] objArr, int i, f06 f06Var) {
        this.A = obj;
        this.B = objArr;
        this.C = 1;
        this.D = i;
        this.E = f06Var;
    }
}
