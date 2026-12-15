package defpackage;

import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class m33 extends em7 {
    public final /* synthetic */ Iterator A;
    public int y;
    public Object z;

    public m33(em7 em7Var) {
        super(0);
        this.A = em7Var;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.y > 0 || this.A.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.y <= 0) {
            pu4 pu4Var = (pu4) this.A.next();
            this.z = pu4Var.a;
            this.y = pu4Var.a();
        }
        this.y--;
        Object obj = this.z;
        Objects.requireNonNull(obj);
        return obj;
    }
}
