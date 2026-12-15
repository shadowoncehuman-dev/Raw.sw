package defpackage;

import com.facebook.imageutils.JfifUtil;
import com.facebook.react.bridge.Dynamic;
import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.jni.SingleType;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class br4 implements hh7 {
    public final /* synthetic */ int a = 0;
    public final hh7 b;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [dr1] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.ArrayList] */
    public br4(kh7 kh7Var, lh7 lh7Var) {
        lh7Var.getClass();
        em5 em5Var = lh7Var.a;
        boolean z = em5Var instanceof cm5;
        ?? arrayList = dr1.x;
        if (!z) {
            if (em5Var instanceof bm5) {
                ArrayList arrayList2 = ((bm5) em5Var).d;
                arrayList = new ArrayList(il0.j0(arrayList2, 10));
                int i = 0;
                for (Object obj : arrayList2) {
                    int i2 = i + 1;
                    if (i < 0) {
                        hl0.c0();
                        throw null;
                    }
                    arrayList.add(new lh7((em5) obj, new kp(i, 2, lh7Var)));
                    i = i2;
                }
            } else if (!t73.d(em5Var, dm5.a)) {
                c82.b();
                throw null;
            }
        }
        Object objB0 = gl0.B0(arrayList);
        if (objB0 == null) {
            p70.s("The ValueOrUndefined type should contain the argument type.");
            throw null;
        }
        this.b = kh7Var.a((lh7) objB0);
    }

    @Override // defpackage.hh7
    public final boolean a() {
        switch (this.a) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                return this.b.a();
            default:
                return false;
        }
    }

    @Override // defpackage.hh7
    public final Object b(Object obj, mh mhVar, boolean z) {
        boolean z2;
        int i = this.a;
        hh7 hh7Var = this.b;
        switch (i) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                mhVar.getClass();
                if (obj == null || (((z2 = obj instanceof Dynamic)) && ((Dynamic) obj).isNull())) {
                    return null;
                }
                return (!hh7Var.a() || z || z2) ? hh7Var.b(obj, mhVar, z) : obj;
            default:
                mhVar.getClass();
                return obj instanceof wr7 ? wr7.a : new xr7(hh7Var.b(obj, mhVar, false));
        }
    }

    @Override // defpackage.hh7
    public final ExpectedType c() {
        int i = this.a;
        hh7 hh7Var = this.b;
        switch (i) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                return new ExpectedType(new SingleType[]{new SingleType(aw0.U, new ExpectedType[]{hh7Var.c()})});
            default:
                return new ExpectedType(new SingleType[]{new SingleType(aw0.V, new ExpectedType[]{hh7Var.c()})});
        }
    }

    public br4(hh7 hh7Var) {
        this.b = hh7Var;
    }
}
