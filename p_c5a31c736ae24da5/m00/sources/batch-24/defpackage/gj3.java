package defpackage;

import java.lang.reflect.Type;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class gj3 implements Type {
    public final Type[] x;
    public final int y;

    public gj3(Type[] typeArr) {
        this.x = typeArr;
        this.y = Arrays.hashCode(typeArr);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof gj3) {
            return Arrays.equals(this.x, ((gj3) obj).x);
        }
        return false;
    }

    @Override // java.lang.reflect.Type
    public final String getTypeName() {
        return zk.k0(this.x, ", ", "[", "]", null, 56);
    }

    public final int hashCode() {
        return this.y;
    }

    public final String toString() {
        return getTypeName();
    }
}
