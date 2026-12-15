package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class za5 extends el0 {
    public final ya5 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public za5(ek3 ek3Var) {
        super(ek3Var);
        ek3Var.getClass();
        this.b = new ya5(ek3Var.d());
    }

    @Override // defpackage.el0, defpackage.ek3
    public final void a(sr1 sr1Var, Object obj) {
        int iH = h(obj);
        ya5 ya5Var = this.b;
        io0 io0VarD = sr1Var.D(ya5Var, iH);
        o(io0VarD, obj, iH);
        io0VarD.a(ya5Var);
    }

    @Override // defpackage.j1, defpackage.ek3
    public final Object c(d61 d61Var) {
        return i(d61Var);
    }

    @Override // defpackage.ek3
    public final pj6 d() {
        return this.b;
    }

    @Override // defpackage.j1
    public final Object e() {
        return (xa5) k(n());
    }

    @Override // defpackage.j1
    public final int f(Object obj) {
        xa5 xa5Var = (xa5) obj;
        xa5Var.getClass();
        return xa5Var.d();
    }

    @Override // defpackage.j1
    public final Iterator g(Object obj) {
        throw new IllegalStateException("This method lead to boxing and must not be used, use writeContents instead");
    }

    @Override // defpackage.j1
    public final Object l(Object obj) {
        xa5 xa5Var = (xa5) obj;
        xa5Var.getClass();
        return xa5Var.a();
    }

    @Override // defpackage.el0
    public final void m(Object obj, int i, Object obj2) {
        ((xa5) obj).getClass();
        throw new IllegalStateException("This method lead to boxing and must not be used, use Builder.append instead");
    }

    public abstract Object n();

    public abstract void o(io0 io0Var, Object obj, int i);
}
