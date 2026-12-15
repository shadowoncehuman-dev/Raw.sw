package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class m30 implements y83 {
    public static final m30 A;
    public static final m30 z;
    public final boolean x;
    public final t05 y;

    static {
        t05 t05Var = t05.y;
        z = new m30(true, t05Var);
        A = new m30(false, t05Var);
    }

    public m30(boolean z2, t05 t05Var) {
        this.x = z2;
        Objects.requireNonNull(t05Var, "params must not be null");
        this.y = t05Var;
    }

    public final t05 a() {
        return this.y;
    }

    public final y83 c(t05 t05Var) {
        return t05Var.x.isEmpty() ? this : new m30(this.x, t05Var);
    }

    public final Object get() {
        return Boolean.valueOf(this.x);
    }

    public final StringBuilder l(StringBuilder sb) {
        sb.append(this.x ? "?1" : "?0");
        this.y.a(sb);
        return sb;
    }
}
