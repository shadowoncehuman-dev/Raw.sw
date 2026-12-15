package defpackage;

import java.lang.reflect.Type;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class li7 {
    public final Class a;
    public final Type b;
    public final int c;

    public li7(Type type) {
        Objects.requireNonNull(type);
        Type typeJ = hl0.j(type);
        this.b = typeJ;
        this.a = hl0.L(typeJ);
        this.c = typeJ.hashCode();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof li7) {
            return hl0.G(this.b, ((li7) obj).b);
        }
        return false;
    }

    public final int hashCode() {
        return this.c;
    }

    public final String toString() {
        return hl0.f0(this.b);
    }
}
