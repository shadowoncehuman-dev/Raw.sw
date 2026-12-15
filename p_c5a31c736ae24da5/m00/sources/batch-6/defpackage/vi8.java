package defpackage;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class vi8 implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ jj8 e;

    public /* synthetic */ vi8(jj8 jj8Var, String str, String str2, String str3, int i) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = jj8Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i = this.a;
        String str = this.d;
        String str2 = this.c;
        String str3 = this.b;
        jj8 jj8Var = this.e;
        switch (i) {
            case 0:
                jj8Var.g.x();
                ec8 ec8Var = jj8Var.g.z;
                fp8.R(ec8Var);
                return ec8Var.c2(str3, str2, str);
            case 1:
                jj8Var.g.x();
                ec8 ec8Var2 = jj8Var.g.z;
                fp8.R(ec8Var2);
                return ec8Var2.c2(str3, str2, str);
            case 2:
                jj8Var.g.x();
                ec8 ec8Var3 = jj8Var.g.z;
                fp8.R(ec8Var3);
                return ec8Var3.g2(str3, str2, str);
            default:
                jj8Var.g.x();
                ec8 ec8Var4 = jj8Var.g.z;
                fp8.R(ec8Var4);
                return ec8Var4.g2(str3, str2, str);
        }
    }
}
