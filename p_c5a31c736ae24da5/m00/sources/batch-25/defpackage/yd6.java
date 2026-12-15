package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class yd6 extends k1 implements pv0 {
    public final rt0 C;

    public yd6(rt0 rt0Var, fv0 fv0Var) {
        super(fv0Var, true);
        this.C = rt0Var;
    }

    public final boolean M() {
        return true;
    }

    public void d(Object obj) {
        qs5.J(ej2.u(this.C), ve2.w(obj));
    }

    public void g(Object obj) {
        this.C.resumeWith(ve2.w(obj));
    }

    public final pv0 getCallerFrame() {
        rt0 rt0Var = this.C;
        if (rt0Var instanceof pv0) {
            return (pv0) rt0Var;
        }
        return null;
    }

    public void i0() {
    }
}
