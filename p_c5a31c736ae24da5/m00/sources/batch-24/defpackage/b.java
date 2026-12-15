package defpackage;

import java.io.Serializable;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class b implements GenericArrayType, Serializable {
    public final Type x;

    public b(Type type) {
        Objects.requireNonNull(type);
        this.x = hl0.j(type);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof GenericArrayType) && hl0.G(this, (GenericArrayType) obj);
    }

    @Override // java.lang.reflect.GenericArrayType
    public final Type getGenericComponentType() {
        return this.x;
    }

    public final int hashCode() {
        return this.x.hashCode();
    }

    public final String toString() {
        return hl0.f0(this.x) + "[]";
    }
}
