package defpackage;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class vb1 extends ud7 {
    public final boolean J;
    public final boolean K;
    public final boolean L;
    public final boolean M;
    public final boolean N;
    public final boolean O;
    public final boolean P;
    public final SparseArray Q;
    public final SparseBooleanArray R;

    public vb1(wb1 wb1Var) {
        e(wb1Var);
        this.J = wb1Var.w0;
        this.K = wb1Var.x0;
        this.L = wb1Var.y0;
        this.M = wb1Var.z0;
        this.N = wb1Var.A0;
        this.O = wb1Var.B0;
        this.P = wb1Var.C0;
        SparseArray sparseArray = wb1Var.D0;
        SparseArray sparseArray2 = new SparseArray();
        for (int i = 0; i < sparseArray.size(); i++) {
            sparseArray2.put(sparseArray.keyAt(i), new HashMap((Map) sparseArray.valueAt(i)));
        }
        this.Q = sparseArray2;
        this.R = wb1Var.E0.clone();
    }

    @Override // defpackage.ud7
    public final ud7 a(rd7 rd7Var) {
        this.H.put(rd7Var.a, rd7Var);
        return this;
    }

    @Override // defpackage.ud7
    public final vd7 b() {
        return new wb1(this);
    }

    @Override // defpackage.ud7
    public final ud7 c() {
        super.c();
        return this;
    }

    @Override // defpackage.ud7
    public final ud7 d(int i) {
        super.d(i);
        return this;
    }

    @Override // defpackage.ud7
    public final ud7 g() {
        this.C = -3;
        return this;
    }

    @Override // defpackage.ud7
    public final ud7 h(int i, int i2) {
        this.a = i;
        this.b = i2;
        return this;
    }

    @Override // defpackage.ud7
    public final ud7 i(rd7 rd7Var) {
        super.i(rd7Var);
        return this;
    }

    @Override // defpackage.ud7
    public final ud7 j() {
        super.j();
        return this;
    }

    @Override // defpackage.ud7
    public final ud7 k(String[] strArr) {
        super.k(strArr);
        return this;
    }

    @Override // defpackage.ud7
    public final ud7 l() {
        super.l();
        return this;
    }

    @Override // defpackage.ud7
    public final ud7 m(int i, boolean z) {
        super.m(i, z);
        return this;
    }

    public final void n(Set set) {
        this.I.clear();
        this.I.addAll(set);
    }

    public vb1() {
        this.Q = new SparseArray();
        this.R = new SparseBooleanArray();
        this.J = true;
        this.K = true;
        this.L = true;
        this.M = true;
        this.N = true;
        this.O = true;
        this.P = true;
    }
}
