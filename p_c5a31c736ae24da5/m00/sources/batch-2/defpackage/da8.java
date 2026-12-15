package defpackage;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class da8 implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ md8 b;

    public /* synthetic */ da8(md8 md8Var, int i) {
        this.a = i;
        this.b = md8Var;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ Object call() {
        int i = this.a;
        md8 md8Var = this.b;
        switch (i) {
            case 0:
                return new hk8(md8Var.c);
            default:
                return new hk8(md8Var.d);
        }
    }
}
