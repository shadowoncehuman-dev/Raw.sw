package defpackage;

import java.lang.reflect.Type;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class zy5 implements aa3 {
    @Override // defpackage.aa3
    public cy5 a(nf2 nf2Var) {
        Object next;
        nf2Var.getClass();
        Iterator it = getAnnotations().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (t73.d(by5.a(yh7.q(yh7.m(((cy5) next).a))).a(), nf2Var)) {
                return (cy5) next;
            }
        }
        next = null;
        return (cy5) next;
    }

    public abstract Type b();

    public final boolean equals(Object obj) {
        return (obj instanceof zy5) && t73.d(b(), ((zy5) obj).b());
    }

    public final int hashCode() {
        return b().hashCode();
    }

    public final String toString() {
        return getClass().getName() + ": " + b();
    }
}
