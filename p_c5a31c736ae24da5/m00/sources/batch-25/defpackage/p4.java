package defpackage;

import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class p4 implements eh7 {
    public final /* synthetic */ bg1 a;

    public p4(bg1 bg1Var) {
        this.a = bg1Var;
    }

    public final li0 a() {
        return this.a;
    }

    public final Collection b() {
        Collection collectionB = this.a.l1().L().b();
        collectionB.getClass();
        return collectionB;
    }

    public final boolean c() {
        return true;
    }

    public final gn3 g() {
        return af1.e(this.a);
    }

    public final List getParameters() {
        List list = this.a.N;
        if (list != null) {
            return list;
        }
        t73.J("typeConstructorParameters");
        throw null;
    }

    public final String toString() {
        return "[typealias " + this.a.getName().b() + ']';
    }
}
