package defpackage;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class oy5 extends zy5 {
    public final Type a;
    public final ea3 b;

    public oy5(Type type) {
        ea3 my5Var;
        type.getClass();
        this.a = type;
        if (type instanceof Class) {
            my5Var = new my5((Class) type);
        } else if (type instanceof TypeVariable) {
            my5Var = new az5((TypeVariable) type);
        } else {
            if (!(type instanceof ParameterizedType)) {
                jf4.f(type.getClass(), "): ", type, "Not a classifier type (");
                throw null;
            }
            Type rawType = ((ParameterizedType) type).getRawType();
            rawType.getClass();
            my5Var = new my5((Class) rawType);
        }
        this.b = my5Var;
    }

    public final cy5 a(nf2 nf2Var) {
        nf2Var.getClass();
        return null;
    }

    public final Type b() {
        return this.a;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0037 */
    /* JADX WARN: Code duplicated, block: B:21:0x005a */
    public final ArrayList c() {
        aa3 gy5Var;
        aa3 xy5Var;
        List<Type> listC = by5.c(this.a);
        ArrayList arrayList = new ArrayList(il0.j0(listC, 10));
        for (Type type : listC) {
            type.getClass();
            boolean z = type instanceof Class;
            if (z) {
                Class cls = (Class) type;
                if (cls.isPrimitive()) {
                    xy5Var = new xy5(cls);
                } else {
                    if (!(type instanceof GenericArrayType) || (z && ((Class) type).isArray())) {
                        gy5Var = new gy5(type);
                    } else {
                        gy5Var = type instanceof WildcardType ? new cz5((WildcardType) type) : new oy5(type);
                    }
                    xy5Var = gy5Var;
                }
            } else {
                if (type instanceof GenericArrayType) {
                    gy5Var = new gy5(type);
                } else {
                    gy5Var = new gy5(type);
                }
                xy5Var = gy5Var;
            }
            arrayList.add(xy5Var);
        }
        return arrayList;
    }

    public final boolean d() {
        Type type = this.a;
        if (type instanceof Class) {
            TypeVariable[] typeParameters = ((Class) type).getTypeParameters();
            typeParameters.getClass();
            if (!(typeParameters.length == 0)) {
                return true;
            }
        }
        return false;
    }

    public final Collection getAnnotations() {
        return dr1.x;
    }
}
