package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ce2 {
    public final boolean a;
    public final List b;
    public final boolean c;
    public final int d;
    public final float e;
    public final Integer f;

    public ce2(boolean z, List list, boolean z2, int i, float f, Integer num) {
        list.getClass();
        this.a = z;
        this.b = list;
        this.c = z2;
        this.d = i;
        this.e = f;
        this.f = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ce2)) {
            return false;
        }
        ce2 ce2Var = (ce2) obj;
        return this.a == ce2Var.a && t73.d(this.b, ce2Var.b) && this.c == ce2Var.c && this.d == ce2Var.d && Float.compare(this.e, ce2Var.e) == 0 && t73.d(this.f, ce2Var.f);
    }

    public final int hashCode() {
        int iB = dr0.b(this.e, d37.d(this.d, bv0.c(d37.g(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31), 31);
        Integer num = this.f;
        return iB + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return "FormSheetConfig(isOpen=" + this.a + ", detents=" + this.b + ", prefersGrabberVisible=" + this.c + ", initialDetentIndex=" + this.d + ", preferredCornerRadius=" + this.e + ", nativeContainerBackgroundColor=" + this.f + ")";
    }
}
