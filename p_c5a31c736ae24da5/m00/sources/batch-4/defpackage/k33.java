package defpackage;

import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class k33 extends em7 {
    public em7 A;
    public final em7 y;
    public Object z;

    public k33(g33 g33Var) {
        super(0);
        l06 l06Var = g33Var.B;
        s33 s33VarB = ((i33) l06Var).x;
        if (s33VarB == null) {
            s33VarB = l06Var.b();
            ((i33) l06Var).x = s33VarB;
        }
        this.y = s33VarB.h();
        this.z = null;
        this.A = d93.B;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.A.hasNext() || this.y.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.A.hasNext()) {
            Map.Entry entry = (Map.Entry) this.y.next();
            this.z = entry.getKey();
            this.A = ((y23) entry.getValue()).h();
        }
        Object obj = this.z;
        Objects.requireNonNull(obj);
        return new z23(obj, this.A.next());
    }
}
