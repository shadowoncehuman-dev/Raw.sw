package defpackage;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class bm2 implements GenericArrayType, Type {
    public final Type x;

    public bm2(Type type) {
        type.getClass();
        this.x = type;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof GenericArrayType) {
            return t73.d(this.x, ((GenericArrayType) obj).getGenericComponentType());
        }
        return false;
    }

    @Override // java.lang.reflect.GenericArrayType
    public final Type getGenericComponentType() {
        return this.x;
    }

    @Override // java.lang.reflect.Type
    public final String getTypeName() {
        return hj7.b(this.x) + "[]";
    }

    public final int hashCode() {
        return this.x.hashCode();
    }

    public final String toString() {
        return getTypeName();
    }
}
