package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class s1 implements i37 {
    public final /* synthetic */ b45 a;
    public final /* synthetic */ String b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ int e;
    public final /* synthetic */ t1 f;

    public s1(t1 t1Var, b45 b45Var, String str, Object obj, Object obj2, int i) {
        this.f = t1Var;
        this.a = b45Var;
        this.b = str;
        this.c = obj;
        this.d = obj2;
        this.e = i;
    }

    public final Object get() {
        c23 c23Var;
        String str;
        t1 t1Var = this.f;
        b45 b45Var = this.a;
        String str2 = this.b;
        Object obj = this.c;
        Object obj2 = this.d;
        int i = this.e;
        d23 d23Var = (d23) obj;
        t13 t13Var = ((c45) t1Var).j;
        int iY = bv0.y(i);
        if (iY == 0) {
            c23Var = c23.y;
        } else if (iY == 1) {
            c23Var = c23.z;
        } else {
            if (iY != 2) {
                if (i == 1) {
                    str = "FULL_FETCH";
                } else if (i != 2) {
                    str = i != 3 ? "null" : "BITMAP_MEMORY_CACHE";
                } else {
                    str = "DISK_CACHE";
                }
                throw new RuntimeException("Cache level" + str + "is not supported. ");
            }
            c23Var = c23.A;
        }
        c23 c23Var2 = c23Var;
        synchronized (b45Var) {
        }
        return t13Var.a(d23Var, obj2, c23Var2, null, str2);
    }

    public final String toString() {
        t58 t58VarE0 = hl0.e0(this);
        t58VarE0.p(this.c.toString(), "request");
        return t58VarE0.toString();
    }
}
