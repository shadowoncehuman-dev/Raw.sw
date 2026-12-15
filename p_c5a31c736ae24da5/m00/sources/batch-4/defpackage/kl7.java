package defpackage;

import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class kl7 extends qc1 {
    public final Object a;
    public final hh7 b;
    public final WeakReference c;
    public Object d;

    public kl7(Object obj, hh7 hh7Var, mh mhVar) {
        hh7Var.getClass();
        this.a = obj;
        this.b = hh7Var;
        this.c = new WeakReference(mhVar);
    }

    public final Object a() throws rv1 {
        if (this.d == null) {
            mh mhVar = (mh) this.c.get();
            if (mhVar == null) {
                throw new rv1("The converter context has been lost", null);
            }
            this.d = this.b.b(this.a, mhVar, true);
        }
        Object obj = this.d;
        obj.getClass();
        return obj;
    }
}
