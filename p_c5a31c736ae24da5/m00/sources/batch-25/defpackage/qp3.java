package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class qp3 {
    public final vn3 a;
    public final List b;
    public final ArrayList c;
    public final List d;

    public qp3(vn3 vn3Var, List list, ArrayList arrayList, List list2) {
        this.a = vn3Var;
        this.b = list;
        this.c = arrayList;
        this.d = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qp3)) {
            return false;
        }
        qp3 qp3Var = (qp3) obj;
        return this.a.equals(qp3Var.a) && this.b.equals(qp3Var.b) && this.c.equals(qp3Var.c) && this.d.equals(qp3Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + bv0.c((this.c.hashCode() + d37.g(this.a.hashCode() * 961, 31, this.b)) * 31, 31, false);
    }

    public final String toString() {
        return "MethodSignatureData(returnType=" + this.a + ", receiverType=null, valueParameters=" + this.b + ", typeParameters=" + this.c + ", hasStableParameterNames=false, errors=" + this.d + ')';
    }
}
