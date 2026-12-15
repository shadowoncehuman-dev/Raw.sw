package defpackage;

import java.util.Iterator;
import java.util.Stack;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class p66 implements Iterator {
    public final Stack x = new Stack();
    public tt3 y;

    public p66(w80 w80Var) {
        while (w80Var instanceof r66) {
            r66 r66Var = (r66) w80Var;
            this.x.push(r66Var);
            w80Var = r66Var.z;
        }
        this.y = (tt3) w80Var;
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final tt3 next() {
        tt3 tt3Var;
        tt3 tt3Var2 = this.y;
        tt3 tt3Var3 = null;
        if (tt3Var2 == null) {
            of7.c();
            return null;
        }
        do {
            Stack stack = this.x;
            if (!stack.isEmpty()) {
                w80 w80Var = ((r66) stack.pop()).A;
                while (w80Var instanceof r66) {
                    r66 r66Var = (r66) w80Var;
                    stack.push(r66Var);
                    w80Var = r66Var.z;
                }
                tt3Var = (tt3) w80Var;
            }
            this.y = tt3Var3;
            return tt3Var2;
        } while (tt3Var.y.length == 0);
        tt3Var3 = tt3Var;
        this.y = tt3Var3;
        return tt3Var2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.y != null;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
