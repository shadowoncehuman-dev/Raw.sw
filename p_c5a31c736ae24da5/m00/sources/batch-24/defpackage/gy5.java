package defpackage;

import io.sentry.a2;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class gy5 extends zy5 {
    public final Type a;
    public final zy5 b;
    public final dr1 c;

    /* JADX WARN: Multi-variable type inference failed */
    public gy5(Type type) {
        zy5 xy5Var;
        zy5 xy5Var2;
        this.a = type;
        if (!(type instanceof GenericArrayType)) {
            if (type instanceof Class) {
                Class cls = (Class) type;
                if (cls.isArray()) {
                    Class<?> componentType = cls.getComponentType();
                    componentType.getClass();
                    xy5Var = componentType.isPrimitive() ? new xy5(componentType) : ((componentType instanceof GenericArrayType) || componentType.isArray()) ? new gy5(componentType) : componentType instanceof WildcardType ? new cz5((WildcardType) componentType) : new oy5(componentType);
                }
            }
            a2.g(type.getClass(), "): ", type, "Not an array type (");
            throw null;
        }
        Type genericComponentType = ((GenericArrayType) type).getGenericComponentType();
        genericComponentType.getClass();
        boolean z = genericComponentType instanceof Class;
        if (z) {
            Class cls2 = (Class) genericComponentType;
            xy5Var2 = cls2.isPrimitive() ? new xy5(cls2) : xy5Var2;
            this.b = xy5Var2;
            this.c = dr1.x;
        }
        xy5Var = ((genericComponentType instanceof GenericArrayType) || (z && ((Class) genericComponentType).isArray())) ? new gy5(genericComponentType) : genericComponentType instanceof WildcardType ? new cz5((WildcardType) genericComponentType) : new oy5(genericComponentType);
        xy5Var2 = xy5Var;
        this.b = xy5Var2;
        this.c = dr1.x;
    }

    @Override // defpackage.zy5
    public final Type b() {
        return this.a;
    }

    @Override // defpackage.aa3
    public final Collection getAnnotations() {
        return this.c;
    }
}
