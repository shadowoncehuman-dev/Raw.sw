package defpackage;

import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.sharedobjects.SharedRef;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class zn6 extends jp4 {
    public final lh7 a;
    public final a80 b;

    public zn6(lh7 lh7Var) {
        lh7Var.getClass();
        this.a = lh7Var;
        this.b = new a80(2);
    }

    public final boolean a() {
        this.b.getClass();
        return false;
    }

    public final ExpectedType c() {
        return this.b.c();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [dr1] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.ArrayList] */
    public final Object d(Object obj, mh mhVar, boolean z) throws f43 {
        boolean zIsAssignableFrom;
        a80 a80Var = this.b;
        a80Var.getClass();
        SharedRef sharedRef = (SharedRef) a80Var.d(obj, mhVar, z);
        lh7 lh7Var = this.a;
        boolean zD = t73.d(lh7Var.a.a(), SharedRef.class);
        em5 em5Var = lh7Var.a;
        if (zD) {
            boolean z2 = em5Var instanceof cm5;
            dm5 dm5Var = dm5.a;
            ?? arrayList = dr1.x;
            if (!z2) {
                if (em5Var instanceof bm5) {
                    ArrayList arrayList2 = ((bm5) em5Var).d;
                    arrayList = new ArrayList(il0.j0(arrayList2, 10));
                    int i = 0;
                    for (Object obj2 : arrayList2) {
                        int i2 = i + 1;
                        if (i < 0) {
                            hl0.c0();
                            throw null;
                        }
                        arrayList.add(new lh7((em5) obj2, new kp(i, 2, lh7Var)));
                        i = i2;
                    }
                } else if (!t73.d(em5Var, dm5Var)) {
                    c82.b();
                    return null;
                }
            }
            lh7 lh7Var2 = (lh7) gl0.B0(arrayList);
            zIsAssignableFrom = t73.d(lh7Var2.a, dm5Var) ? true : lh7Var2.a.a().isAssignableFrom(sharedRef.z.getClass());
        } else {
            zIsAssignableFrom = em5Var.a().isAssignableFrom(sharedRef.getClass());
        }
        if (zIsAssignableFrom) {
            return sharedRef;
        }
        throw new f43("Cannot convert received '" + sharedRef.getClass() + "' to the '" + lh7Var + "', because of the inner ref type mismatch", null);
    }
}
