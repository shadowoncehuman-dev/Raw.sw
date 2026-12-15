package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class c17 implements y83 {
    public final String x;
    public final t05 y;

    public c17(String str, t05 t05Var) {
        Objects.requireNonNull(str, "value must not be null");
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt < ' ' || cCharAt >= 127) {
                jf4.m("Invalid character in String at position %d: '%c' (0x%04x)", new Object[]{Integer.valueOf(i), Character.valueOf(cCharAt), Integer.valueOf(cCharAt)});
                throw null;
            }
        }
        this.x = str;
        Objects.requireNonNull(t05Var, "params must not be null");
        this.y = t05Var;
    }

    public static c17 b(String str) {
        return new c17(str, t05.y);
    }

    @Override // defpackage.u05
    public final t05 a() {
        return this.y;
    }

    @Override // defpackage.y83
    public final y83 c(t05 t05Var) {
        return t05Var.x.isEmpty() ? this : new c17(this.x, t05Var);
    }

    @Override // defpackage.qg7
    public final Object get() {
        return this.x;
    }

    @Override // defpackage.qg7
    public final StringBuilder l(StringBuilder sb) {
        sb.append('\"');
        int i = 0;
        while (true) {
            String str = this.x;
            if (i >= str.length()) {
                sb.append('\"');
                this.y.a(sb);
                return sb;
            }
            char cCharAt = str.charAt(i);
            if (cCharAt == '\\' || cCharAt == '\"') {
                sb.append('\\');
            }
            sb.append(cCharAt);
            i++;
        }
    }
}
