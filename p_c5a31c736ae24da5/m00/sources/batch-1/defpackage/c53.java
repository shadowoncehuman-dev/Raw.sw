package defpackage;

import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class c53 implements ps3, u05 {
    public final List x;
    public final t05 y;

    public c53(List list, t05 t05Var) {
        Objects.requireNonNull(list, "value must not be null");
        this.x = list;
        Objects.requireNonNull(t05Var, "params must not be null");
        this.y = t05Var;
    }

    @Override // defpackage.u05
    public final t05 a() {
        return this.y;
    }

    @Override // defpackage.qg7
    public final Object get() {
        return this.x;
    }

    @Override // defpackage.qg7
    public final StringBuilder l(StringBuilder sb) {
        sb.append('(');
        String str = "";
        for (y83 y83Var : this.x) {
            sb.append(str);
            y83Var.l(sb);
            str = " ";
        }
        sb.append(')');
        this.y.a(sb);
        return sb;
    }
}
