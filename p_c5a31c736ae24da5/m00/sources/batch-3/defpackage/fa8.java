package defpackage;

import expo.modules.notifications.service.NotificationsService;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class fa8 implements Runnable {
    public final /* synthetic */ gf8 A;
    public final /* synthetic */ int x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ long z;

    public fa8(wl8 wl8Var, pl8 pl8Var, long j) {
        this.x = 2;
        this.y = pl8Var;
        this.z = j;
        Objects.requireNonNull(wl8Var);
        this.A = wl8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.x;
        long j = this.z;
        Object obj = this.y;
        gf8 gf8Var = this.A;
        switch (i) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                fe8 fe8Var = (fe8) gf8Var;
                String str = (String) obj;
                fe8Var.f1();
                lq7.i(str);
                ok okVar = fe8Var.A;
                if (okVar.isEmpty()) {
                    fe8Var.B = j;
                }
                Integer num = (Integer) okVar.get(str);
                if (num != null) {
                    okVar.put(str, Integer.valueOf(num.intValue() + 1));
                } else if (((np6) okVar).z < 100) {
                    okVar.put(str, 1);
                    fe8Var.z.put(str, Long.valueOf(j));
                } else {
                    yg8 yg8Var = ((ni8) ((ko8) fe8Var).y).C;
                    ni8.g(yg8Var);
                    yg8Var.G.b("Too many ads visible");
                }
                break;
            case NotificationsService.ERROR_CODE /* 1 */:
                fe8 fe8Var2 = (fe8) gf8Var;
                String str2 = (String) obj;
                fe8Var2.f1();
                lq7.i(str2);
                ok okVar2 = fe8Var2.A;
                Integer num2 = (Integer) okVar2.get(str2);
                ni8 ni8Var = (ni8) ((ko8) fe8Var2).y;
                if (num2 == null) {
                    yg8 yg8Var2 = ni8Var.C;
                    ni8.g(yg8Var2);
                    yg8Var2.D.c(str2, "Call to endAdUnitExposure for unknown ad unit id");
                } else {
                    wl8 wl8Var = ni8Var.I;
                    yg8 yg8Var3 = ni8Var.C;
                    ni8.f(wl8Var);
                    pl8 pl8VarM1 = wl8Var.m1(false);
                    int iIntValue = num2.intValue() - 1;
                    if (iIntValue != 0) {
                        okVar2.put(str2, Integer.valueOf(iIntValue));
                    } else {
                        okVar2.remove(str2);
                        ok okVar3 = fe8Var2.z;
                        Long l = (Long) okVar3.get(str2);
                        if (l == null) {
                            ni8.g(yg8Var3);
                            yg8Var3.D.b("First ad unit exposure time was never set");
                        } else {
                            long jLongValue = j - l.longValue();
                            okVar3.remove(str2);
                            fe8Var2.l1(str2, jLongValue, pl8VarM1);
                        }
                        if (okVar2.isEmpty()) {
                            long j2 = fe8Var2.B;
                            if (j2 != 0) {
                                fe8Var2.k1(j - j2, pl8VarM1);
                                fe8Var2.B = 0L;
                            } else {
                                ni8.g(yg8Var3);
                                yg8Var3.D.b("First ad exposure time was never set");
                            }
                        }
                    }
                }
                break;
            default:
                wl8 wl8Var2 = (wl8) gf8Var;
                wl8Var2.k1((pl8) obj, false, j);
                wl8Var2.C = null;
                bn8 bn8VarJ = ((ni8) ((ko8) wl8Var2).y).j();
                bn8VarJ.f1();
                bn8VarJ.h1();
                bn8VarJ.u1(new e98(bn8VarJ, null));
                break;
        }
    }

    public /* synthetic */ fa8(fe8 fe8Var, String str, long j, int i) {
        this.x = i;
        this.y = str;
        this.z = j;
        this.A = fe8Var;
    }
}
