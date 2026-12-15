package defpackage;

import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class ck3 extends yj3 implements jj3, ki3 {
    public static final /* synthetic */ wj3[] F = {iz5.a.f(new vd5(ck3.class, "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/PropertySetterDescriptor;", 0))};
    public final gz5 D = vj8.t(null, new bk3(this, 0));
    public final Lazy E = ej2.A(fq3.y, new bk3(this, 1));

    public final boolean equals(Object obj) {
        return (obj instanceof ck3) && t73.d(w(), ((ck3) obj).w());
    }

    @Override // defpackage.jh3
    public final String getName() {
        return d37.k(new StringBuilder("<set-"), w().E, '>');
    }

    public final int hashCode() {
        return w().hashCode();
    }

    @Override // defpackage.mh3
    public final sb0 o() {
        return (sb0) this.E.getValue();
    }

    @Override // defpackage.mh3
    public final fb0 r() {
        wj3 wj3Var = F[0];
        Object objInvoke = this.D.invoke();
        objInvoke.getClass();
        return (yd5) objInvoke;
    }

    public final String toString() {
        return "setter of " + w();
    }

    @Override // defpackage.yj3
    public final ld5 v() {
        wj3 wj3Var = F[0];
        Object objInvoke = this.D.invoke();
        objInvoke.getClass();
        return (yd5) objInvoke;
    }
}
