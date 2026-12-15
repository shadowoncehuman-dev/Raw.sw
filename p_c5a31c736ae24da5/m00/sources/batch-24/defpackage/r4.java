package defpackage;

import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class r4 implements eh7 {
    public int a;
    public final cw3 b;

    public r4(iw3 iw3Var) {
        iw3Var.getClass();
        this.b = new cw3(iw3Var, new o4(1, this), new c1(5, this));
    }

    public abstract Collection e();

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof eh7) && obj.hashCode() == hashCode()) {
            eh7 eh7Var = (eh7) obj;
            if (eh7Var.getParameters().size() == getParameters().size()) {
                li0 li0VarA = a();
                li0 li0VarA2 = eh7Var.a();
                if (li0VarA2 == null || au1.f(li0VarA) || ye1.n(li0VarA) || au1.f(li0VarA2) || ye1.n(li0VarA2)) {
                    return false;
                }
                return j(li0VarA2);
            }
        }
        return false;
    }

    public abstract vn3 f();

    public abstract vo4 h();

    public final int hashCode() {
        int i = this.a;
        if (i != 0) {
            return i;
        }
        li0 li0VarA = a();
        int iIdentityHashCode = (au1.f(li0VarA) || ye1.n(li0VarA)) ? System.identityHashCode(this) : ye1.g(li0VarA).a.hashCode();
        this.a = iIdentityHashCode;
        return iIdentityHashCode;
    }

    @Override // defpackage.eh7
    /* JADX INFO: renamed from: i, reason: from bridge method before code generation */
    public final List b() {
        return ((q4) this.b.invoke()).b;
    }

    public abstract boolean j(li0 li0Var);

    public List k(List list) {
        return list;
    }
}
