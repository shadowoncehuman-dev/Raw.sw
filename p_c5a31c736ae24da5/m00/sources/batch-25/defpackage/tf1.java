package defpackage;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class tf1 implements pj2 {
    public final /* synthetic */ int x;
    public final pj2 y;

    public /* synthetic */ tf1(int i, pj2 pj2Var) {
        this.x = i;
        this.y = pj2Var;
    }

    public final Object invoke() {
        int i = this.x;
        pj2 pj2Var = this.y;
        switch (i) {
            case 0:
                return gl0.f1((Iterable) pj2Var.invoke());
            default:
                ja4 ja4Var = (ja4) pj2Var.invoke();
                return ja4Var instanceof zp3 ? ((zp3) ja4Var).h() : ja4Var;
        }
    }
}
