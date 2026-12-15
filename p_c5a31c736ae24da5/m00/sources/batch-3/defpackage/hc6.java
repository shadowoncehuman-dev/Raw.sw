package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class hc6 extends ic6 implements Iterator {
    public gc6 x;
    public boolean y = true;
    public final /* synthetic */ jc6 z;

    public hc6(jc6 jc6Var) {
        this.z = jc6Var;
    }

    @Override // defpackage.ic6
    public final void a(gc6 gc6Var) {
        gc6 gc6Var2 = this.x;
        if (gc6Var == gc6Var2) {
            gc6 gc6Var3 = gc6Var2.A;
            this.x = gc6Var3;
            this.y = gc6Var3 == null;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.y) {
            return this.z.x != null;
        }
        gc6 gc6Var = this.x;
        return (gc6Var == null || gc6Var.z == null) ? false : true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.y) {
            this.y = false;
            this.x = this.z.x;
        } else {
            gc6 gc6Var = this.x;
            this.x = gc6Var != null ? gc6Var.z : null;
        }
        return this.x;
    }
}
