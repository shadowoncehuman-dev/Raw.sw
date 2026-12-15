package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ow5 implements ws0 {
    public final /* synthetic */ int a = 0;
    public final String b;
    public final ya c;
    public final boolean d;
    public final fb e;
    public final Object f;

    public ow5(String str, ya yaVar, ya yaVar2, db dbVar, boolean z) {
        this.b = str;
        this.c = yaVar;
        this.e = yaVar2;
        this.f = dbVar;
        this.d = z;
    }

    public final hs0 a(oz3 oz3Var, zy3 zy3Var, ux uxVar) {
        switch (this.a) {
            case 0:
                return new nw5(oz3Var, uxVar, this);
            default:
                return new y16(oz3Var, uxVar, this);
        }
    }

    public String toString() {
        switch (this.a) {
            case 0:
                return "RectangleShape{position=" + this.e + ", size=" + ((fb) this.f) + '}';
            default:
                return super.toString();
        }
    }

    public ow5(String str, fb fbVar, xa xaVar, ya yaVar, boolean z) {
        this.b = str;
        this.e = fbVar;
        this.f = xaVar;
        this.c = yaVar;
        this.d = z;
    }
}
