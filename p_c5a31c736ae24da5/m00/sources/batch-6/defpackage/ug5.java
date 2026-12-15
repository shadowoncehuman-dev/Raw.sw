package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ug5 implements ur7 {
    public boolean a = false;
    public boolean b = false;
    public j32 c;
    public final tg5 d;

    public ug5(tg5 tg5Var) {
        this.d = tg5Var;
    }

    public final ur7 b(String str) {
        if (this.a) {
            throw new zr1("Cannot encode a second value in the ValueEncoderContext");
        }
        this.a = true;
        this.d.f(this.c, str, this.b);
        return this;
    }

    public final ur7 c(boolean z) {
        if (this.a) {
            throw new zr1("Cannot encode a second value in the ValueEncoderContext");
        }
        this.a = true;
        this.d.b(this.c, z ? 1 : 0, this.b);
        return this;
    }
}
