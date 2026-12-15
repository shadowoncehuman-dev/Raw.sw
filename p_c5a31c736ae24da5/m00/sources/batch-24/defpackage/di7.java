package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class di7 {
    public final ai7 a;
    public final ib3 b;

    public di7(ai7 ai7Var, ib3 ib3Var) {
        ai7Var.getClass();
        ib3Var.getClass();
        this.a = ai7Var;
        this.b = ib3Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof di7)) {
            return false;
        }
        di7 di7Var = (di7) obj;
        return t73.d(di7Var.a, this.a) && t73.d(di7Var.b, this.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode();
        return this.b.hashCode() + (iHashCode * 31) + iHashCode;
    }

    public final String toString() {
        return "DataToEraseUpperBound(typeParameter=" + this.a + ", typeAttr=" + this.b + ')';
    }
}
