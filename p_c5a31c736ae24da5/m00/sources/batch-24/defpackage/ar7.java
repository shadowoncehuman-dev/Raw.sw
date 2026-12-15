package defpackage;

import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ar7 implements WildcardType {
    public final Type x;
    public final Type y;

    public ar7(Type[] typeArr, Type[] typeArr2) {
        if (typeArr2.length > 1) {
            a66.i();
            throw null;
        }
        if (typeArr.length != 1) {
            a66.i();
            throw null;
        }
        if (typeArr2.length != 1) {
            typeArr[0].getClass();
            vl8.b(typeArr[0]);
            this.y = null;
            this.x = typeArr[0];
            return;
        }
        typeArr2[0].getClass();
        vl8.b(typeArr2[0]);
        if (typeArr[0] != Object.class) {
            a66.i();
            throw null;
        }
        this.y = typeArr2[0];
        this.x = Object.class;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof WildcardType) && vl8.h(this, (WildcardType) obj);
    }

    @Override // java.lang.reflect.WildcardType
    public final Type[] getLowerBounds() {
        Type type = this.y;
        return type != null ? new Type[]{type} : vl8.b;
    }

    @Override // java.lang.reflect.WildcardType
    public final Type[] getUpperBounds() {
        return new Type[]{this.x};
    }

    public final int hashCode() {
        Type type = this.y;
        return (this.x.hashCode() + 31) ^ (type != null ? type.hashCode() + 31 : 1);
    }

    public final String toString() {
        Type type = this.y;
        if (type != null) {
            return "? super " + vl8.R(type);
        }
        Type type2 = this.x;
        if (type2 == Object.class) {
            return "?";
        }
        return "? extends " + vl8.R(type2);
    }
}
