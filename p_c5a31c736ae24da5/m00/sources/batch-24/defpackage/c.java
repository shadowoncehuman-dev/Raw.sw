package defpackage;

import java.io.Serializable;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class c implements ParameterizedType, Serializable {
    public final Type x;
    public final Type y;
    public final Type[] z;

    public c(Type type, Type type2, Type... typeArr) {
        Objects.requireNonNull(type2);
        if (type2 instanceof Class) {
            Class cls = (Class) type2;
            boolean z = true;
            boolean z2 = Modifier.isStatic(cls.getModifiers()) || cls.getEnclosingClass() == null;
            if (type == null && !z2) {
                z = false;
            }
            q23.h(z);
        }
        this.x = type == null ? null : hl0.j(type);
        this.y = hl0.j(type2);
        Type[] typeArr2 = (Type[]) typeArr.clone();
        this.z = typeArr2;
        int length = typeArr2.length;
        for (int i = 0; i < length; i++) {
            Objects.requireNonNull(this.z[i]);
            hl0.l(this.z[i]);
            Type[] typeArr3 = this.z;
            typeArr3[i] = hl0.j(typeArr3[i]);
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ParameterizedType) && hl0.G(this, (ParameterizedType) obj);
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type[] getActualTypeArguments() {
        return (Type[]) this.z.clone();
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type getOwnerType() {
        return this.x;
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type getRawType() {
        return this.y;
    }

    public final int hashCode() {
        int iHashCode = Arrays.hashCode(this.z) ^ this.y.hashCode();
        Type type = this.x;
        return (type != null ? type.hashCode() : 0) ^ iHashCode;
    }

    public final String toString() {
        Type[] typeArr = this.z;
        int length = typeArr.length;
        Type type = this.y;
        if (length == 0) {
            return hl0.f0(type);
        }
        StringBuilder sb = new StringBuilder((length + 1) * 30);
        sb.append(hl0.f0(type));
        sb.append("<");
        sb.append(hl0.f0(typeArr[0]));
        for (int i = 1; i < length; i++) {
            sb.append(", ");
            sb.append(hl0.f0(typeArr[i]));
        }
        sb.append(">");
        return sb.toString();
    }
}
