package defpackage;

import expo.modules.kotlin.jni.JNIFunctionBody;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class t92 implements c37, JNIFunctionBody {
    public final /* synthetic */ int x;
    public final /* synthetic */ String y;

    public /* synthetic */ t92(String str, int i) {
        this.x = i;
        this.y = str;
    }

    public or8 G(Object obj) {
        int i = this.x;
        String str = this.y;
        sc7 sc7Var = (sc7) obj;
        switch (i) {
            case 0:
                sc7Var.getClass();
                or8 or8VarD = sc7Var.d(new pc7("S", str));
                sc7Var.f();
                return or8VarD;
            default:
                sc7Var.getClass();
                or8 or8VarD2 = sc7Var.d(new pc7("U", str));
                sc7Var.f();
                return or8VarD2;
        }
    }

    public Object invoke(Object[] objArr) {
        objArr.getClass();
        return this.y;
    }
}
