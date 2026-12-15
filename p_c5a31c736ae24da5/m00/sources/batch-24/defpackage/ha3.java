package defpackage;

import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ha3 {
    public final zq4 a;
    public final Collection b;
    public final boolean c;

    public ha3(zq4 zq4Var, Collection collection) {
        this(zq4Var, collection, zq4Var.a == yq4.z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ha3)) {
            return false;
        }
        ha3 ha3Var = (ha3) obj;
        return t73.d(this.a, ha3Var.a) && t73.d(this.b, ha3Var.b) && this.c == ha3Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "JavaDefaultQualifiers(nullabilityQualifier=" + this.a + ", qualifierApplicabilityTypes=" + this.b + ", definitelyNotNull=" + this.c + ')';
    }

    public ha3(zq4 zq4Var, Collection collection, boolean z) {
        collection.getClass();
        this.a = zq4Var;
        this.b = collection;
        this.c = z;
    }
}
