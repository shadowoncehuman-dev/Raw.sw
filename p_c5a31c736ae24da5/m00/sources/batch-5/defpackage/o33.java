package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class o33 extends s33 {
    public final /* synthetic */ int A;
    public final /* synthetic */ p33 B;

    public /* synthetic */ o33(p33 p33Var, int i) {
        this.A = i;
        this.B = p33Var;
    }

    public final int b(int i, Object[] objArr) {
        return a().b(i, objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        int i = this.A;
        p33 p33Var = this.B;
        switch (i) {
            case 0:
                if (obj instanceof pu4) {
                    pu4 pu4Var = (pu4) obj;
                    if (pu4Var.a() > 0) {
                        if (((m06) p33Var).B.b(pu4Var.a) == pu4Var.a()) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return ((m06) p33Var).contains(obj);
        }
    }

    public final boolean g() {
        switch (this.A) {
            case 0:
                return false;
            default:
                return true;
        }
    }

    public final em7 h() {
        return a().m(0);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        switch (this.A) {
            case 0:
                return this.B.hashCode();
            default:
                return super.hashCode();
        }
    }

    public final e33 l() {
        return new m43(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        int i = this.A;
        p33 p33Var = this.B;
        switch (i) {
            case 0:
                return p33Var.i().size();
            default:
                return ((m06) p33Var).B.c;
        }
    }
}
