package defpackage;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class s05 implements ParameterizedType, Type {
    public final Class x;
    public final Type y;
    public final Type[] z;

    public s05(Class cls, Type type, ArrayList arrayList) {
        this.x = cls;
        this.y = type;
        this.z = (Type[]) arrayList.toArray(new Type[0]);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ParameterizedType)) {
            return false;
        }
        ParameterizedType parameterizedType = (ParameterizedType) obj;
        return this.x.equals(parameterizedType.getRawType()) && t73.d(this.y, parameterizedType.getOwnerType()) && Arrays.equals(this.z, parameterizedType.getActualTypeArguments());
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type[] getActualTypeArguments() {
        return this.z;
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type getOwnerType() {
        return this.y;
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type getRawType() {
        return this.x;
    }

    @Override // java.lang.reflect.Type
    public final String getTypeName() {
        StringBuilder sb = new StringBuilder();
        Class cls = this.x;
        Type type = this.y;
        if (type != null) {
            sb.append(hj7.b(type));
            sb.append("$");
            sb.append(cls.getSimpleName());
        } else {
            sb.append(hj7.b(cls));
        }
        Type[] typeArr = this.z;
        if (typeArr.length != 0) {
            zk.h0(typeArr, sb, ", ", "<", ">", "...", r05.x);
        }
        return sb.toString();
    }

    public final int hashCode() {
        int iHashCode = this.x.hashCode();
        Type type = this.y;
        return Arrays.hashCode(this.z) ^ (iHashCode ^ (type != null ? type.hashCode() : 0));
    }

    public final String toString() {
        return getTypeName();
    }
}
