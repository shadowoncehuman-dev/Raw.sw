package defpackage;

import android.graphics.Matrix;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class r86 extends q96 implements o96 {
    public List h = new ArrayList();
    public Boolean i;
    public Matrix j;
    public int k;
    public String l;

    public final List a() {
        return this.h;
    }

    public final void f(s96 s96Var) throws va6 {
        if (s96Var instanceof j96) {
            this.h.add(s96Var);
            return;
        }
        throw new va6("Gradient elements cannot contain " + s96Var + " elements.");
    }
}
