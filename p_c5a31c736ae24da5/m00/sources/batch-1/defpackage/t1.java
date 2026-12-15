package defpackage;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class t1 {
    public static final r1 g = new r1();
    public static final NullPointerException h = new NullPointerException("No image request was specified!");
    public static final AtomicLong i = new AtomicLong();
    public Object a;
    public d23 b;
    public d23 c;
    public wt0 d;
    public boolean e;
    public bm1 f;

    public final void a() {
        this.a = null;
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = false;
        this.f = null;
    }

    public final i37 b(b45 b45Var, String str) {
        t1 t1Var;
        b45 b45Var2;
        String str2;
        i37 i43Var;
        d23 d23Var = this.b;
        if (d23Var != null) {
            t1Var = this;
            b45Var2 = b45Var;
            str2 = str;
            i43Var = new s1(t1Var, b45Var2, str2, d23Var, this.a, 1);
        } else {
            t1Var = this;
            b45Var2 = b45Var;
            str2 = str;
            i43Var = null;
        }
        if (i43Var != null && t1Var.c != null) {
            ArrayList arrayList = new ArrayList(2);
            arrayList.add(i43Var);
            arrayList.add(new s1(t1Var, b45Var2, str2, t1Var.c, t1Var.a, 1));
            i43Var = new i43(arrayList);
        }
        return i43Var == null ? new d31(0) : i43Var;
    }
}
