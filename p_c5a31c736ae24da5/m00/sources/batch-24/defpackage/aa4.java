package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class aa4 implements pj2 {
    public final zf1 A;
    public final /* synthetic */ int x;
    public final ea4 y;
    public final if5 z;

    public /* synthetic */ aa4(ea4 ea4Var, if5 if5Var, zf1 zf1Var, int i) {
        this.x = i;
        this.y = ea4Var;
        this.z = if5Var;
        this.A = zf1Var;
    }

    @Override // defpackage.pj2
    public final Object invoke() {
        int i = this.x;
        zf1 zf1Var = this.A;
        if5 if5Var = this.z;
        ea4 ea4Var = this.y;
        switch (i) {
            case BinaryTag.BOOLEAN /* 0 */:
                iw3 iw3Var = (iw3) ((df1) ea4Var.a.a).a;
                aa4 aa4Var = new aa4(ea4Var, if5Var, zf1Var, 2);
                iw3Var.getClass();
                return new fw3(iw3Var, aa4Var);
            case 1:
                iw3 iw3Var2 = (iw3) ((df1) ea4Var.a.a).a;
                aa4 aa4Var2 = new aa4(ea4Var, if5Var, zf1Var, 3);
                iw3Var2.getClass();
                return new fw3(iw3Var2, aa4Var2);
            case BinaryTag.INT /* 2 */:
                yh yhVar = ea4Var.a;
                jg5 jg5VarA = ea4Var.a((f51) yhVar.c);
                jg5VarA.getClass();
                kc kcVar = (kc) ((df1) yhVar.a).e;
                vn3 returnType = zf1Var.getReturnType();
                returnType.getClass();
                return (pq0) kcVar.h(jg5VarA, if5Var, returnType);
            default:
                yh yhVar2 = ea4Var.a;
                jg5 jg5VarA2 = ea4Var.a((f51) yhVar2.c);
                jg5VarA2.getClass();
                kc kcVar2 = (kc) ((df1) yhVar2.a).e;
                vn3 returnType2 = zf1Var.getReturnType();
                returnType2.getClass();
                return (pq0) kcVar2.d(jg5VarA2, if5Var, returnType2);
        }
    }
}
