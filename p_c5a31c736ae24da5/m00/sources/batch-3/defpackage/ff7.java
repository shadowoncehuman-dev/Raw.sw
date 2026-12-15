package defpackage;

import android.animation.TimeInterpolator;
import android.util.AndroidRuntimeException;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class ff7 extends ze7 {
    public int e0;
    public ze7[] h0;
    public ArrayList c0 = new ArrayList();
    public boolean d0 = true;
    public boolean f0 = false;
    public int g0 = 0;

    @Override // defpackage.ze7
    public final void A(View view) {
        super.A(view);
        int size = this.c0.size();
        for (int i = 0; i < size; i++) {
            ((ze7) this.c0.get(i)).A(view);
        }
    }

    @Override // defpackage.ze7
    public final void B() {
        this.V = 0L;
        ef7 ef7Var = new ef7(this, 0);
        for (int i = 0; i < this.c0.size(); i++) {
            ze7 ze7Var = (ze7) this.c0.get(i);
            ze7Var.a(ef7Var);
            ze7Var.B();
            long j = ze7Var.V;
            boolean z = this.d0;
            long j2 = this.V;
            if (z) {
                this.V = Math.max(j2, j);
            } else {
                ze7Var.X = j2;
                this.V = j2 + j;
            }
        }
    }

    @Override // defpackage.ze7
    public final ze7 C(ye7 ye7Var) {
        super.C(ye7Var);
        return this;
    }

    @Override // defpackage.ze7
    public final void D(View view) {
        for (int i = 0; i < this.c0.size(); i++) {
            ((ze7) this.c0.get(i)).D(view);
        }
        this.C.remove(view);
    }

    @Override // defpackage.ze7
    public final void E(View view) {
        super.E(view);
        ze7[] ze7VarArr = this.h0;
        this.h0 = null;
        if (ze7VarArr == null) {
            ze7VarArr = new ze7[this.c0.size()];
        }
        ze7[] ze7VarArr2 = (ze7[]) this.c0.toArray(ze7VarArr);
        int size = this.c0.size();
        for (int i = 0; i < size; i++) {
            ze7VarArr2[i].E(view);
        }
        Arrays.fill(ze7VarArr2, (Object) null);
        this.h0 = ze7VarArr2;
    }

    @Override // defpackage.ze7
    public final void F() {
        ArrayList arrayList;
        if (this.c0.isEmpty()) {
            O();
            n();
            return;
        }
        ef7 ef7Var = new ef7();
        ef7Var.b = this;
        Iterator it = this.c0.iterator();
        while (it.hasNext()) {
            ((ze7) it.next()).a(ef7Var);
        }
        this.e0 = this.c0.size();
        if (this.d0) {
            Iterator it2 = this.c0.iterator();
            while (it2.hasNext()) {
                ((ze7) it2.next()).F();
            }
            return;
        }
        int i = 1;
        while (true) {
            int size = this.c0.size();
            arrayList = this.c0;
            if (i >= size) {
                break;
            }
            ((ze7) arrayList.get(i - 1)).a(new ef7((ze7) this.c0.get(i), 2));
            i++;
        }
        ze7 ze7Var = (ze7) arrayList.get(0);
        if (ze7Var != null) {
            ze7Var.F();
        }
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00c7 */
    /* JADX WARN: Code duplicated, block: B:63:0x00d7 */
    /* JADX WARN: Code duplicated, block: B:74:? */
    @Override // defpackage.ze7
    public final void H(long j, long j2) {
        long j3;
        long j4 = this.V;
        long j5 = 0;
        if (this.G != null) {
            if (j < 0 && j2 < 0) {
                return;
            }
            if (j > j4 && j2 > j4) {
                return;
            }
        }
        boolean z = j < j2;
        if ((j >= 0 && j2 < 0) || (j <= j4 && j2 > j4)) {
            this.P = false;
            z(this, a66.y, z);
        }
        if (!this.d0) {
            int size = 1;
            while (true) {
                int size2 = this.c0.size();
                ArrayList arrayList = this.c0;
                if (size >= size2) {
                    size = arrayList.size();
                    break;
                } else if (((ze7) arrayList.get(size)).X > j2) {
                    break;
                } else {
                    size++;
                }
            }
            int i = size - 1;
            if (j >= j2) {
                while (true) {
                    if (i < this.c0.size()) {
                        ze7 ze7Var = (ze7) this.c0.get(i);
                        long j6 = ze7Var.X;
                        j3 = j5;
                        long j7 = j - j6;
                        if (j7 < j3) {
                            break;
                        }
                        ze7Var.H(j7, j2 - j6);
                        i++;
                        j5 = j3;
                    }
                }
            } else {
                j3 = 0;
                while (i >= 0) {
                    ze7 ze7Var2 = (ze7) this.c0.get(i);
                    long j8 = ze7Var2.X;
                    long j9 = j - j8;
                    ze7Var2.H(j9, j2 - j8);
                    if (j9 >= 0) {
                        break;
                    } else {
                        i--;
                    }
                }
            }
            if (this.G != null) {
                if ((j > j4 || j2 > j4) && (j >= 0 || j2 < j3)) {
                    return;
                }
                if (j > j4) {
                    this.P = true;
                }
                z(this, a66.z, z);
            }
        }
        for (int i2 = 0; i2 < this.c0.size(); i2++) {
            ((ze7) this.c0.get(i2)).H(j, j2);
        }
        j3 = j5;
        if (this.G != null) {
            if (j > j4) {
                return;
            } else {
                return;
            }
            if (j > j4) {
                this.P = true;
            }
            z(this, a66.z, z);
        }
    }

    @Override // defpackage.ze7
    public final void J(t78 t78Var) {
        this.g0 |= 8;
        int size = this.c0.size();
        for (int i = 0; i < size; i++) {
            ((ze7) this.c0.get(i)).J(t78Var);
        }
    }

    @Override // defpackage.ze7
    public final void L(dk4 dk4Var) {
        super.L(dk4Var);
        this.g0 |= 4;
        if (this.c0 != null) {
            for (int i = 0; i < this.c0.size(); i++) {
                ((ze7) this.c0.get(i)).L(dk4Var);
            }
        }
    }

    @Override // defpackage.ze7
    public final void M(fa2 fa2Var) {
        this.T = fa2Var;
        this.g0 |= 2;
        int size = this.c0.size();
        for (int i = 0; i < size; i++) {
            ((ze7) this.c0.get(i)).M(fa2Var);
        }
    }

    @Override // defpackage.ze7
    public final void N(long j) {
        this.y = j;
    }

    @Override // defpackage.ze7
    public final String P(String str) {
        String strP = super.P(str);
        for (int i = 0; i < this.c0.size(); i++) {
            StringBuilder sbO = pa3.o(strP, "\n");
            sbO.append(((ze7) this.c0.get(i)).P(str.concat("  ")));
            strP = sbO.toString();
        }
        return strP;
    }

    public final void Q(ze7 ze7Var) {
        this.c0.add(ze7Var);
        ze7Var.G = this;
        long j = this.z;
        if (j >= 0) {
            ze7Var.I(j);
        }
        if ((this.g0 & 1) != 0) {
            ze7Var.K(this.A);
        }
        if ((this.g0 & 2) != 0) {
            ze7Var.M(this.T);
        }
        if ((this.g0 & 4) != 0) {
            ze7Var.L(this.U);
        }
        if ((this.g0 & 8) != 0) {
            ze7Var.J(null);
        }
    }

    public final ze7 R(int i) {
        if (i < 0 || i >= this.c0.size()) {
            return null;
        }
        return (ze7) this.c0.get(i);
    }

    @Override // defpackage.ze7
    /* JADX INFO: renamed from: S, reason: from bridge method before code generation */
    public final void I(long j) {
        ArrayList arrayList;
        this.z = j;
        if (j < 0 || (arrayList = this.c0) == null) {
            return;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((ze7) this.c0.get(i)).I(j);
        }
    }

    @Override // defpackage.ze7
    /* JADX INFO: renamed from: T, reason: from bridge method before code generation */
    public final void K(TimeInterpolator timeInterpolator) {
        this.g0 |= 1;
        ArrayList arrayList = this.c0;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((ze7) this.c0.get(i)).K(timeInterpolator);
            }
        }
        this.A = timeInterpolator;
    }

    public final void U(int i) {
        if (i == 0) {
            this.d0 = true;
        } else {
            if (i != 1) {
                throw new AndroidRuntimeException(pa3.g(i, "Invalid parameter for TransitionSet ordering: "));
            }
            this.d0 = false;
        }
    }

    @Override // defpackage.ze7
    public final void b(View view) {
        for (int i = 0; i < this.c0.size(); i++) {
            ((ze7) this.c0.get(i)).b(view);
        }
        this.C.add(view);
    }

    @Override // defpackage.ze7
    public final void cancel() {
        super.cancel();
        ze7[] ze7VarArr = this.h0;
        this.h0 = null;
        if (ze7VarArr == null) {
            ze7VarArr = new ze7[this.c0.size()];
        }
        ze7[] ze7VarArr2 = (ze7[]) this.c0.toArray(ze7VarArr);
        int size = this.c0.size();
        for (int i = 0; i < size; i++) {
            ze7VarArr2[i].cancel();
        }
        Arrays.fill(ze7VarArr2, (Object) null);
        this.h0 = ze7VarArr2;
    }

    @Override // defpackage.ze7
    public final void d(hf7 hf7Var) {
        View view = hf7Var.b;
        if (x(view)) {
            for (ze7 ze7Var : this.c0) {
                if (ze7Var.x(view)) {
                    ze7Var.d(hf7Var);
                    hf7Var.c.add(ze7Var);
                }
            }
        }
    }

    @Override // defpackage.ze7
    public final void f(hf7 hf7Var) {
        super.f(hf7Var);
        int size = this.c0.size();
        for (int i = 0; i < size; i++) {
            ((ze7) this.c0.get(i)).f(hf7Var);
        }
    }

    @Override // defpackage.ze7
    public final void g(hf7 hf7Var) {
        View view = hf7Var.b;
        if (x(view)) {
            for (ze7 ze7Var : this.c0) {
                if (ze7Var.x(view)) {
                    ze7Var.g(hf7Var);
                    hf7Var.c.add(ze7Var);
                }
            }
        }
    }

    @Override // defpackage.ze7
    /* JADX INFO: renamed from: k, reason: from bridge method before code generation */
    public final ze7 clone() {
        ff7 ff7Var = (ff7) super.clone();
        ff7Var.c0 = new ArrayList();
        int size = this.c0.size();
        for (int i = 0; i < size; i++) {
            ze7 ze7VarClone = ((ze7) this.c0.get(i)).clone();
            ff7Var.c0.add(ze7VarClone);
            ze7VarClone.G = ff7Var;
        }
        return ff7Var;
    }

    @Override // defpackage.ze7
    public final void m(ViewGroup viewGroup, fk6 fk6Var, fk6 fk6Var2, ArrayList arrayList, ArrayList arrayList2) {
        long j = this.y;
        int size = this.c0.size();
        for (int i = 0; i < size; i++) {
            ze7 ze7Var = (ze7) this.c0.get(i);
            if (j > 0 && (this.d0 || i == 0)) {
                long j2 = ze7Var.y;
                if (j2 > 0) {
                    ze7Var.N(j2 + j);
                } else {
                    ze7Var.N(j);
                }
            }
            ze7Var.m(viewGroup, fk6Var, fk6Var2, arrayList, arrayList2);
        }
    }

    @Override // defpackage.ze7
    public final void o() {
        for (int i = 0; i < this.c0.size(); i++) {
            ((ze7) this.c0.get(i)).o();
        }
        super.o();
    }

    @Override // defpackage.ze7
    public final boolean u() {
        for (int i = 0; i < this.c0.size(); i++) {
            if (((ze7) this.c0.get(i)).u()) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.ze7
    public final boolean v() {
        int size = this.c0.size();
        for (int i = 0; i < size; i++) {
            if (!((ze7) this.c0.get(i)).v()) {
                return false;
            }
        }
        return true;
    }
}
