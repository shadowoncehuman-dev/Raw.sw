package defpackage;

import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class w73 {
    public final String a;
    public final lh7 b;
    public final Function2 c;
    public final hh7 d;
    public final boolean e;

    public w73(String str, lh7 lh7Var, Function2 function2, hh7 hh7Var, boolean z) {
        str.getClass();
        hh7Var.getClass();
        this.a = str;
        this.b = lh7Var;
        this.c = function2;
        this.d = hh7Var;
        this.e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof w73) {
            w73 w73Var = (w73) obj;
            if (t73.d(this.a, w73Var.a) && this.b == w73Var.b && this.c.equals(w73Var.c) && t73.d(this.d, w73Var.d) && this.e == w73Var.e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PropertyDescriptor(key=");
        sb.append(this.a);
        sb.append(", typeDescriptor=");
        sb.append(this.b);
        sb.append(", setter=");
        sb.append(this.c);
        sb.append(", typeConverter=");
        sb.append(this.d);
        sb.append(", isRequired=");
        return bv0.k(sb, this.e, ")");
    }
}
