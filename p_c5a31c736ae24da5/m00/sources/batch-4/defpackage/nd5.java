package defpackage;

import expo.modules.kotlin.jni.JNIFunctionBody;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class nd5 implements JNIFunctionBody {
    public final /* synthetic */ int x;
    public final /* synthetic */ od5 y;
    public final /* synthetic */ mh z;

    public /* synthetic */ nd5(od5 od5Var, mh mhVar, int i) {
        this.x = i;
        this.y = od5Var;
        this.z = mhVar;
    }

    public final Object invoke(Object[] objArr) {
        int i = this.x;
        mh mhVar = this.z;
        od5 od5Var = this.y;
        switch (i) {
            case 0:
                objArr.getClass();
                return uo4.h(2, od5Var.b.g(objArr, mhVar));
            default:
                objArr.getClass();
                od5Var.c.g(objArr, mhVar);
                return null;
        }
    }
}
