package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class j1 implements ek3 {
    @Override // defpackage.ek3
    public Object c(d61 d61Var) {
        return i(d61Var);
    }

    public abstract Object e();

    public abstract int f(Object obj);

    public abstract Iterator g(Object obj);

    public abstract int h(Object obj);

    public final Object i(d61 d61Var) {
        Object objE = e();
        int iF = f(objE);
        ho0 ho0VarB = d61Var.b(d());
        while (true) {
            int iH = ho0VarB.h(d());
            if (iH == -1) {
                ho0VarB.a(d());
                return l(objE);
            }
            j(ho0VarB, iH + iF, objE);
        }
    }

    public abstract void j(ho0 ho0Var, int i, Object obj);

    public abstract Object k(Object obj);

    public abstract Object l(Object obj);
}
