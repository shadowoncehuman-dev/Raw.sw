package defpackage;

import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.jni.decorators.JSDecoratorsBridgingObject;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class od5 {
    public final String a;
    public final u47 b;
    public final u47 c;

    public od5(String str, u47 u47Var, u47 u47Var2) {
        this.a = str;
        this.b = u47Var;
        this.c = u47Var2;
    }

    public final void a(mh mhVar, JSDecoratorsBridgingObject jSDecoratorsBridgingObject) {
        ExpectedType[] expectedTypeArr;
        ExpectedType[] expectedTypeArr2;
        mhVar.getClass();
        u47 u47Var = this.b;
        nd5 nd5Var = u47Var != null ? new nd5(this, mhVar, 0) : null;
        u47 u47Var2 = this.c;
        nd5 nd5Var2 = u47Var2 != null ? new nd5(this, mhVar, 1) : null;
        boolean z = u47Var != null && u47Var.d();
        if (u47Var == null || (expectedTypeArr = (ExpectedType[]) u47Var.c().toArray(new ExpectedType[0])) == null) {
            expectedTypeArr = new ExpectedType[0];
        }
        ExpectedType[] expectedTypeArr3 = expectedTypeArr;
        boolean z2 = u47Var2 != null && u47Var2.d();
        if (u47Var2 == null || (expectedTypeArr2 = (ExpectedType[]) u47Var2.c().toArray(new ExpectedType[0])) == null) {
            expectedTypeArr2 = new ExpectedType[0];
        }
        jSDecoratorsBridgingObject.registerProperty(this.a, z, expectedTypeArr3, nd5Var, z2, expectedTypeArr2, nd5Var2);
    }
}
