package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class vh4 extends v3 implements vs3 {
    public final vs3 B;
    public final rr5 C;

    public vh4(vs3 vs3Var, rr5 rr5Var) {
        vs3Var.getClass();
        this.B = vs3Var;
        this.C = rr5Var;
    }

    public final Map c() {
        return new w14(this.B.asMap(), new k84(2, this));
    }

    public final void clear() {
        this.B.clear();
    }

    public final Collection d() {
        return new u3(0, this);
    }

    public final Set e() {
        return this.B.keySet();
    }

    public final Iterator f() {
        return new c93(this.B.a().iterator(), new pm4(20, this.C));
    }

    public final Collection get(Object obj) {
        return e74.E((List) this.B.get(obj), new d74(this.C, obj, 21, false));
    }

    public final boolean remove(Object obj, Object obj2) {
        return get(obj).remove(obj2);
    }

    public final int size() {
        return this.B.size();
    }
}
