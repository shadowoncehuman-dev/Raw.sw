package defpackage;

import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class z67 {
    public static final /* synthetic */ wj3[] k;
    public final z97 a;
    public final pj2 b;
    public Drawable f;
    public boolean g;
    public Drawable i;
    public final y67 c = new y67(this, 0);
    public final y67 d = new y67(this);
    public final y67 e = new y67(this, 2);
    public final hd5 h = new hd5();
    public a77 j = a77.y;

    static {
        ji4 ji4Var = new ji4(z67.class, "drawableResourceName", "getDrawableResourceName()Ljava/lang/String;", 0);
        jz5 jz5Var = iz5.a;
        k = new wj3[]{jz5Var.d(ji4Var), pa3.e(z67.class, "tinting", "getTinting()Lcom/swmansion/rnscreens/gamma/tabs/screen/TabsScreenIconTinting;", 0, jz5Var), pa3.e(z67.class, "imageUri", "getImageUri()Ljava/lang/String;", 0, jz5Var)};
    }

    public z67(z97 z97Var, pj2 pj2Var) {
        this.a = z97Var;
        this.b = pj2Var;
    }

    public final void a() {
        this.j = b();
        Drawable ap4Var = this.i;
        if (ap4Var == null) {
            ap4Var = null;
        } else if (b() == a77.A) {
            ap4Var = new ap4(ap4Var);
        }
        if (ap4Var != this.f) {
            this.f = ap4Var;
            this.b.invoke();
        }
    }

    public final a77 b() {
        wj3 wj3Var = k[1];
        y67 y67Var = this.d;
        y67Var.getClass();
        wj3Var.getClass();
        return (a77) ((bv4) y67Var).a;
    }

    public final void c() {
        if (this.g) {
            this.g = false;
            wj3[] wj3VarArr = k;
            wj3VarArr[0].getClass();
            String str = (String) ((bv4) this.c).a;
            wj3 wj3Var = wj3VarArr[2];
            y67 y67Var = this.e;
            y67Var.getClass();
            wj3Var.getClass();
            this.h.a(this.a, str, (String) ((bv4) y67Var).a, new ow6(4, this));
        }
    }
}
