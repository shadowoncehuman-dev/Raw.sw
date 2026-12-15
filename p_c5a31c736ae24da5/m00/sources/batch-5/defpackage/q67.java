package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class q67 {
    public static final q67 c = new q67("", Integer.MIN_VALUE);
    public final String a;
    public final int b;

    public q67(String str, int i) {
        str.getClass();
        this.a = str;
        this.b = i;
    }

    public final boolean a() {
        return this == c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q67)) {
            return false;
        }
        q67 q67Var = (q67) obj;
        return t73.d(this.a, q67Var.a) && this.b == q67Var.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "TabsNavigationState(selectedScreenKey=" + this.a + ", provenance=" + this.b + ")";
    }
}
