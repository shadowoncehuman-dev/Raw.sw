package defpackage;

import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class na0 {
    public final String a;
    public final List b;
    public final LinkedHashMap c;
    public final LinkedHashMap d;
    public final boolean e;
    public final boolean f;

    public na0(String str, List list, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, boolean z, boolean z2) {
        this.a = str;
        this.b = list;
        this.c = linkedHashMap;
        this.d = linkedHashMap2;
        this.e = z;
        this.f = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof na0)) {
            return false;
        }
        na0 na0Var = (na0) obj;
        return this.a.equals(na0Var.a) && this.b.equals(na0Var.b) && this.c.equals(na0Var.c) && this.d.equals(na0Var.d) && this.e == na0Var.e && this.f == na0Var.f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f) + bv0.c((this.d.hashCode() + ((this.c.hashCode() + d37.g(this.a.hashCode() * 31, 31, this.b)) * 31)) * 31, 31, this.e);
    }

    public final String toString() {
        return "CacheVariant(storageKey=" + this.a + ", varyHeaders=" + this.b + ", varyValues=" + this.c + ", identityValues=" + this.d + ", allowsAuthorizedReuse=" + this.e + ", cacheable=" + this.f + ")";
    }
}
