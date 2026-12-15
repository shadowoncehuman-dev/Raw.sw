package defpackage;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class yq7 implements GenericArrayType {
    public final Type x;

    public yq7(Type type) {
        this.x = type;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof GenericArrayType) && vl8.h(this, (GenericArrayType) obj);
    }

    @Override // java.lang.reflect.GenericArrayType
    public final Type getGenericComponentType() {
        return this.x;
    }

    public final int hashCode() {
        return this.x.hashCode();
    }

    public final String toString() {
        return vl8.R(this.x) + "[]";
    }
}
