package defpackage;

import android.graphics.PointF;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class h97 extends s58 {
    public final /* synthetic */ qz3 A;
    public final /* synthetic */ s58 B;
    public final /* synthetic */ mk1 C;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h97(qz3 qz3Var, s58 s58Var, mk1 mk1Var) {
        super(19);
        this.A = qz3Var;
        this.B = s58Var;
        this.C = mk1Var;
    }

    @Override // defpackage.s58
    public final Object j(qz3 qz3Var) {
        float f = qz3Var.a;
        float f2 = qz3Var.b;
        String str = ((mk1) qz3Var.f).a;
        String str2 = ((mk1) qz3Var.g).a;
        float f3 = qz3Var.c;
        float f4 = qz3Var.d;
        float f5 = qz3Var.e;
        qz3 qz3Var2 = this.A;
        qz3Var2.a = f;
        qz3Var2.b = f2;
        qz3Var2.f = str;
        qz3Var2.g = str2;
        qz3Var2.c = f3;
        qz3Var2.d = f4;
        qz3Var2.e = f5;
        String str3 = (String) ((sp6) this.B.z);
        mk1 mk1Var = (mk1) (qz3Var.d == 1.0f ? qz3Var.g : qz3Var.f);
        String str4 = mk1Var.b;
        float f6 = mk1Var.c;
        int i = mk1Var.d;
        int i2 = mk1Var.e;
        float f7 = mk1Var.f;
        float f8 = mk1Var.g;
        int i3 = mk1Var.h;
        int i4 = mk1Var.i;
        float f9 = mk1Var.j;
        boolean z = mk1Var.k;
        PointF pointF = mk1Var.l;
        PointF pointF2 = mk1Var.m;
        mk1 mk1Var2 = this.C;
        mk1Var2.a = str3;
        mk1Var2.b = str4;
        mk1Var2.c = f6;
        mk1Var2.d = i;
        mk1Var2.e = i2;
        mk1Var2.f = f7;
        mk1Var2.g = f8;
        mk1Var2.h = i3;
        mk1Var2.i = i4;
        mk1Var2.j = f9;
        mk1Var2.k = z;
        mk1Var2.l = pointF;
        mk1Var2.m = pointF2;
        return mk1Var2;
    }
}
