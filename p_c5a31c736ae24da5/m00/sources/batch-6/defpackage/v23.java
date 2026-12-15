package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class v23 extends qi2 {
    public final qi2 Q(Object obj, Object obj2) {
        super.Q(obj, obj2);
        return this;
    }

    public final qi2 S(Iterable iterable) {
        super.S(iterable);
        return this;
    }

    public final qi2 T(Map map) {
        S(((i33) map).entrySet());
        return this;
    }

    /* JADX INFO: renamed from: f0, reason: from bridge method before code generation */
    public final f06 j() {
        if (((qi2) this).y == 0) {
            return f06.F;
        }
        return new f06(((qi2) this).y, (Object[]) ((qi2) this).z);
    }

    public final void g0(md7 md7Var, String str) {
        super.Q(md7Var, str);
    }

    public final i33 i() {
        throw new UnsupportedOperationException("Not supported for bimaps");
    }
}
