package defpackage;

import java.io.Serializable;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class d implements WildcardType, Serializable {
    public final Type x;
    public final Type y;

    public d(Type[] typeArr, Type[] typeArr2) {
        q23.h(typeArr2.length <= 1);
        q23.h(typeArr.length == 1);
        if (typeArr2.length != 1) {
            Objects.requireNonNull(typeArr[0]);
            hl0.l(typeArr[0]);
            this.y = null;
            this.x = hl0.j(typeArr[0]);
            return;
        }
        Objects.requireNonNull(typeArr2[0]);
        hl0.l(typeArr2[0]);
        q23.h(typeArr[0] == Object.class);
        this.y = hl0.j(typeArr2[0]);
        this.x = Object.class;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof WildcardType) && hl0.G(this, (WildcardType) obj);
    }

    @Override // java.lang.reflect.WildcardType
    public final Type[] getLowerBounds() {
        Type type = this.y;
        return type != null ? new Type[]{type} : hl0.d;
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
            return "? super " + hl0.f0(type);
        }
        Type type2 = this.x;
        if (type2 == Object.class) {
            return "?";
        }
        return "? extends " + hl0.f0(type2);
    }
}
