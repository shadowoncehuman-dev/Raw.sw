package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class bs7 extends es7 implements f05 {
    public final int D;
    public final boolean E;
    public final boolean F;
    public final boolean G;
    public final vn3 H;
    public final bs7 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bs7(db0 db0Var, bs7 bs7Var, int i, cd cdVar, vi4 vi4Var, vn3 vn3Var, boolean z, boolean z2, boolean z3, vn3 vn3Var2, dt6 dt6Var) {
        super(db0Var, cdVar, vi4Var, vn3Var, dt6Var);
        db0Var.getClass();
        cdVar.getClass();
        vi4Var.getClass();
        vn3Var.getClass();
        dt6Var.getClass();
        this.D = i;
        this.E = z;
        this.F = z2;
        this.G = z3;
        this.H = vn3Var2;
        this.I = bs7Var == null ? this : bs7Var;
    }

    @Override // defpackage.ds7
    public final /* bridge */ /* synthetic */ pq0 G() {
        return null;
    }

    @Override // defpackage.f51
    public final Object H(j51 j51Var, Object obj) {
        return j51Var.d(this, obj);
    }

    @Override // defpackage.ds7
    public final boolean T() {
        return false;
    }

    @Override // defpackage.j27
    public final h51 d(ji7 ji7Var) {
        ji7Var.getClass();
        if (ji7Var.a.e()) {
            return this;
        }
        p70.b();
        return null;
    }

    @Override // defpackage.k51
    public final bf1 getVisibility() {
        bf1 bf1Var = cf1.f;
        bf1Var.getClass();
        return bf1Var;
    }

    @Override // defpackage.db0
    public final Collection i() {
        Collection collectionI = h().i();
        collectionI.getClass();
        ArrayList arrayList = new ArrayList(il0.j0(collectionI, 10));
        Iterator it = collectionI.iterator();
        while (it.hasNext()) {
            arrayList.add((bs7) ((db0) it.next()).K().get(this.D));
        }
        return arrayList;
    }

    public bs7 j1(wk2 wk2Var, vi4 vi4Var, int i) {
        cd annotations = getAnnotations();
        annotations.getClass();
        vn3 type = getType();
        type.getClass();
        return new bs7(wk2Var, null, i, annotations, vi4Var, type, k1(), this.F, this.G, this.H, dt6.l);
    }

    public final boolean k1() {
        return this.E && ((fb0) h()).k() != 2;
    }

    @Override // defpackage.i51, defpackage.f51
    /* JADX INFO: renamed from: l1, reason: from bridge method before code generation */
    public final db0 h() {
        f51 f51VarH = super.h();
        f51VarH.getClass();
        return (db0) f51VarH;
    }

    @Override // defpackage.i51
    /* JADX INFO: renamed from: m1, reason: merged with bridge method [inline-methods] */
    public final bs7 a() {
        bs7 bs7Var = this.I;
        return bs7Var == this ? this : bs7Var.a();
    }
}
