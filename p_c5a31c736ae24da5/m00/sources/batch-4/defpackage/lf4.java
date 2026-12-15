package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class lf4 extends ru4 {
    public final hf4 k;
    public String l;
    public final LinkedHashMap m;
    public final LinkedHashMap n;
    public Function2 o;
    public final ArrayList p;

    public lf4(hf4 hf4Var, boolean z) {
        ih7 ih7VarConverters;
        super((hf4Var == null || (ih7VarConverters = hf4Var.converters()) == null) ? null : new gc4(hl0.T(new ih7[]{ih7VarConverters, kh7.a})));
        this.k = hf4Var;
        this.m = new LinkedHashMap();
        this.n = new LinkedHashMap();
        this.p = new ArrayList();
    }

    public final void k(String str) {
        this.l = str;
    }

    public final void l(t62 t62Var) {
        this.o = t62Var;
    }

    public final mf4 m() {
        String str;
        String simpleName = this.l;
        if (simpleName != null) {
            str = simpleName;
        } else {
            hf4 hf4Var = this.k;
            if (hf4Var != null) {
                simpleName = hf4Var.getClass().getSimpleName();
                str = simpleName;
            } else {
                str = null;
            }
        }
        if (str == null) {
            p70.s("Required value was null.");
            return null;
        }
        return new mf4(str, e(), this.m, this.n, this.o, this.p);
    }

    public final ArrayList n() {
        return this.p;
    }

    public final LinkedHashMap o() {
        return this.n;
    }

    public final hf4 p() {
        return this.k;
    }

    public final void q(xw7 xw7Var) {
        String str = xw7Var.d;
        LinkedHashMap linkedHashMap = this.m;
        if (linkedHashMap.containsKey(str)) {
            p70.q(dr0.j("The module definition defines more than one view with name ", str, "."));
            return;
        }
        linkedHashMap.put(str, xw7Var);
        if (linkedHashMap.containsKey("DEFAULT_MODULE_VIEW")) {
            return;
        }
        linkedHashMap.put("DEFAULT_MODULE_VIEW", xw7Var);
    }

    public lf4(hf4 hf4Var) {
        this(hf4Var, false);
    }
}
