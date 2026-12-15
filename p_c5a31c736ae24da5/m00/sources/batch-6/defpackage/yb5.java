package defpackage;

import android.content.ContentResolver;
import android.os.Build;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class yb5 implements pj2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ zb5 y;

    public /* synthetic */ yb5(zb5 zb5Var, int i) {
        this.x = i;
        this.y = zb5Var;
    }

    public final Object invoke() throws Throwable {
        i36 i36VarA;
        boolean z = true;
        switch (this.x) {
            case 0:
                zb5 zb5Var = this.y;
                ej2.z();
                return new p8((ub5) zb5Var.o.getValue());
            case 1:
                zb5 zb5Var2 = this.y;
                ej2.z();
                return new p8((ub5) zb5Var2.t.getValue());
            case 2:
                zb5 zb5Var3 = this.y;
                ej2.z();
                ub5 ub5Var = (ub5) zb5Var3.q.getValue();
                ub5Var.getClass();
                ej2.z();
                wb5 wb5Var = zb5Var3.b;
                wb5Var.getClass();
                return zb5Var3.e(new z51(wb5Var.a, (ExecutorService) ((r57) wb5Var.f).z, wb5Var.b, wb5Var.c, wb5Var.d, wb5Var.e, ub5Var, wb5Var.q, wb5Var.p));
            case 3:
                zb5 zb5Var4 = this.y;
                ej2.z();
                wb5 wb5Var2 = zb5Var4.b;
                ub5 ub5Var2 = (ub5) zb5Var4.q.getValue();
                ca7 ca7Var = zb5Var4.e;
                wb5Var2.getClass();
                ub5Var2.getClass();
                ca7Var.getClass();
                return new ba7(ub5Var2, ca7Var);
            case 4:
                zb5 zb5Var5 = this.y;
                ej2.z();
                wb5 wb5Var3 = zb5Var5.b;
                ub5 ub5Var3 = (ub5) zb5Var5.o.getValue();
                wb5Var3.getClass();
                ub5Var3.getClass();
                return new p8(ub5Var3, 2);
            case 5:
                zb5 zb5Var6 = this.y;
                ej2.z();
                v05 v05Var = zb5Var6.c;
                synchronized (zb5Var6) {
                    try {
                        v05Var.getClass();
                        ej2.z();
                        wb5 wb5Var4 = zb5Var6.b;
                        wb5Var4.getClass();
                        p8 p8Var = new p8(zb5Var6.g(new pi1(wb5Var4.j, wb5Var4.a, v05Var, 2)), 0);
                        wb5 wb5Var5 = zb5Var6.b;
                        if (!zb5Var6.d || zb5Var6.f == il1.z) {
                            z = false;
                        }
                        i36VarA = wb5Var5.a(p8Var, z, zb5Var6.h);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return i36VarA;
            case 6:
                zb5 zb5Var7 = this.y;
                ej2.z();
                wb5 wb5Var6 = zb5Var7.b;
                ub5 ub5Var4 = (ub5) zb5Var7.s.getValue();
                wb5Var6.getClass();
                ub5Var4.getClass();
                return new p8(ub5Var4, 2);
            case 7:
                zb5 zb5Var8 = this.y;
                ej2.z();
                wb5 wb5Var7 = zb5Var8.b;
                ExecutorService executorService = (ExecutorService) ((r57) wb5Var7.f).y;
                be1 be1Var = wb5Var7.j;
                executorService.getClass();
                be1Var.getClass();
                s10 s10VarG = zb5Var8.g(new g21(executorService, be1Var, 1));
                ca7 ca7Var2 = zb5Var8.e;
                wb5Var7.getClass();
                ca7Var2.getClass();
                return new ba7(s10VarG, ca7Var2);
            case 8:
                zb5 zb5Var9 = this.y;
                ej2.z();
                wb5 wb5Var8 = zb5Var9.b;
                s10 s10VarG2 = zb5Var9.g(new jv3((ExecutorService) ((r57) wb5Var8.f).y, wb5Var8.j, wb5Var8.g, 0));
                ca7 ca7Var3 = zb5Var9.e;
                wb5Var8.getClass();
                ca7Var3.getClass();
                return new ba7(s10VarG2, ca7Var3);
            case 9:
                zb5 zb5Var10 = this.y;
                wb5 wb5Var9 = zb5Var10.b;
                ExecutorService executorService2 = (ExecutorService) ((r57) wb5Var9.f).y;
                be1 be1Var2 = wb5Var9.j;
                executorService2.getClass();
                be1Var2.getClass();
                return zb5Var10.f(new g21(executorService2, be1Var2, 1), new va7[]{new mv3((ExecutorService) ((r57) wb5Var9.f).y, wb5Var9.j, wb5Var9.g)});
            case 10:
                zb5 zb5Var11 = this.y;
                wb5 wb5Var10 = zb5Var11.b;
                return zb5Var11.e(new ba7((ExecutorService) ((r57) wb5Var10.f).y, 2, wb5Var10.g));
            case 11:
                zb5 zb5Var12 = this.y;
                wb5 wb5Var11 = zb5Var12.b;
                jv3 jv3Var = new jv3((ExecutorService) ((r57) wb5Var11.f).y, wb5Var11.j, wb5Var11.g, 0);
                wb5Var11.getClass();
                qw1 qw1Var = wb5Var11.f;
                ExecutorService executorService3 = (ExecutorService) ((r57) qw1Var).y;
                be1 be1Var3 = wb5Var11.j;
                ContentResolver contentResolver = wb5Var11.g;
                return zb5Var12.f(jv3Var, new va7[]{new kv3(executorService3, be1Var3, contentResolver), new mv3((ExecutorService) ((r57) qw1Var).y, be1Var3, contentResolver)});
            case 12:
                zb5 zb5Var13 = this.y;
                if (Build.VERSION.SDK_INT < 29) {
                    throw new Throwable("Unreachable exception. Just to make linter happy for the lazy block.");
                }
                wb5 wb5Var12 = zb5Var13.b;
                Boolean bool = Boolean.FALSE;
                return zb5Var13.e(new qv3((ExecutorService) ((r57) wb5Var12.f).A, wb5Var12.g, bool, bool));
            case 13:
                zb5 zb5Var14 = this.y;
                wb5 wb5Var13 = zb5Var14.b;
                return zb5Var14.f(new jv3((ExecutorService) ((r57) wb5Var13.f).y, wb5Var13.j, wb5Var13.g, 1), new va7[]{new mv3((ExecutorService) ((r57) wb5Var13.f).y, wb5Var13.j, wb5Var13.g)});
            case 14:
                zb5 zb5Var15 = this.y;
                wb5 wb5Var14 = zb5Var15.b;
                return zb5Var15.f(new iv3((ExecutorService) ((r57) wb5Var14.f).y, wb5Var14.j, wb5Var14.h), new va7[]{new mv3((ExecutorService) ((r57) wb5Var14.f).y, wb5Var14.j, wb5Var14.g)});
            case 15:
                zb5 zb5Var16 = this.y;
                wb5 wb5Var15 = zb5Var16.b;
                return zb5Var16.f(new iv3((ExecutorService) ((r57) wb5Var15.f).y, wb5Var15.j, wb5Var15.i), new va7[]{new mv3((ExecutorService) ((r57) wb5Var15.f).y, wb5Var15.j, wb5Var15.g)});
            case 16:
                zb5 zb5Var17 = this.y;
                wb5 wb5Var16 = zb5Var17.b;
                i36 i36VarA2 = wb5Var16.a(new p8(new g21(jc0.x, wb5Var16.j, 0), 0), true, zb5Var17.h);
                ej2.z();
                wb5Var16.getClass();
                return zb5Var17.e(new z51(wb5Var16.a, (ExecutorService) ((r57) wb5Var16.f).z, wb5Var16.b, wb5Var16.c, wb5Var16.d, wb5Var16.e, i36VarA2, wb5Var16.q, wb5Var16.p));
            default:
                zb5 zb5Var18 = this.y;
                ej2.z();
                return new p8((ub5) zb5Var18.s.getValue());
        }
    }
}
