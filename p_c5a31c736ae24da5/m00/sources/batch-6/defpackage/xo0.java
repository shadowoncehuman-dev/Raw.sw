package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class xo0 {
    public final zu0 a;
    public final zu0 b;
    public final zu0 c;
    public final zu0 d;

    public xo0(zu0 zu0Var, zu0 zu0Var2, zu0 zu0Var3, zu0 zu0Var4) {
        this.a = zu0Var;
        this.b = zu0Var2;
        this.c = zu0Var3;
        this.d = zu0Var4;
    }

    public final boolean a() {
        zu0 zu0Var = this.a;
        if (zu0Var.a > 0.0f || zu0Var.b > 0.0f) {
            return true;
        }
        zu0 zu0Var2 = this.b;
        if (zu0Var2.a > 0.0f || zu0Var2.b > 0.0f) {
            return true;
        }
        zu0 zu0Var3 = this.c;
        return zu0Var3.a > 0.0f || zu0Var3.b > 0.0f || this.d.a > 0.0f;
    }

    public final boolean b() {
        zu0 zu0Var = this.b;
        zu0 zu0Var2 = this.a;
        return zu0Var2.equals(zu0Var) && zu0Var2.equals(this.c) && zu0Var2.equals(this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xo0)) {
            return false;
        }
        xo0 xo0Var = (xo0) obj;
        return this.a.equals(xo0Var.a) && this.b.equals(xo0Var.b) && this.c.equals(xo0Var.c) && this.d.equals(xo0Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ComputedBorderRadius(topLeft=" + this.a + ", topRight=" + this.b + ", bottomLeft=" + this.c + ", bottomRight=" + this.d + ")";
    }
}
