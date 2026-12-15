package defpackage;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class cz5 extends zy5 {
    public final WildcardType a;

    public cz5(WildcardType wildcardType) {
        this.a = wildcardType;
    }

    @Override // defpackage.zy5
    public final Type b() {
        return this.a;
    }

    public final zy5 c() {
        WildcardType wildcardType = this.a;
        Type[] upperBounds = wildcardType.getUpperBounds();
        Type[] lowerBounds = wildcardType.getLowerBounds();
        if (upperBounds.length > 1 || lowerBounds.length > 1) {
            of7.m(wildcardType, "Wildcard types with many bounds are not yet supported: ");
            return null;
        }
        if (lowerBounds.length == 1) {
            Object objP0 = zk.p0(lowerBounds);
            objP0.getClass();
            Type type = (Type) objP0;
            boolean z = type instanceof Class;
            if (z) {
                Class cls = (Class) type;
                if (cls.isPrimitive()) {
                    return new xy5(cls);
                }
            }
            if ((type instanceof GenericArrayType) || (z && ((Class) type).isArray())) {
                return new gy5(type);
            }
            return type instanceof WildcardType ? new cz5((WildcardType) type) : new oy5(type);
        }
        if (upperBounds.length == 1) {
            Type type2 = (Type) zk.p0(upperBounds);
            if (!t73.d(type2, Object.class)) {
                type2.getClass();
                boolean z2 = type2 instanceof Class;
                if (z2) {
                    Class cls2 = (Class) type2;
                    if (cls2.isPrimitive()) {
                        return new xy5(cls2);
                    }
                }
                if ((type2 instanceof GenericArrayType) || (z2 && ((Class) type2).isArray())) {
                    return new gy5(type2);
                }
                return type2 instanceof WildcardType ? new cz5((WildcardType) type2) : new oy5(type2);
            }
        }
        return null;
    }

    @Override // defpackage.aa3
    public final Collection getAnnotations() {
        return dr1.x;
    }
}
