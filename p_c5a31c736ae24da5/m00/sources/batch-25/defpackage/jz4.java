package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class jz4 {
    public final boolean a;
    public final List b;

    public jz4(boolean z, List list) {
        list.getClass();
        this.a = z;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jz4)) {
            return false;
        }
        jz4 jz4Var = (jz4) obj;
        return this.a == jz4Var.a && t73.d(this.b, jz4Var.b);
    }

    public final int hashCode() {
        return d37.g(Boolean.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        return "ParameterizedKey(isNullable=" + this.a + ", parameters=" + this.b + ", introspection=null)";
    }
}
