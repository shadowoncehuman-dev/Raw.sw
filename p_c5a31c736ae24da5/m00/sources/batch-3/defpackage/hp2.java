package defpackage;

import android.graphics.PointF;
import expo.modules.notifications.service.NotificationsService;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class hp2 extends hl3 {
    public final /* synthetic */ int i;
    public final Object j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hp2(int i, List list) {
        super(list);
        this.i = i;
        switch (i) {
            case NotificationsService.ERROR_CODE /* 1 */:
                super(list);
                this.j = new PointF();
                break;
            case 2:
                super(list);
                this.j = new ld6();
                break;
            default:
                int iMax = 0;
                for (int i2 = 0; i2 < list.size(); i2++) {
                    gp2 gp2Var = (gp2) ((gl3) list.get(i2)).b;
                    if (gp2Var != null) {
                        iMax = Math.max(iMax, gp2Var.b.length);
                    }
                }
                this.j = new gp2(new float[iMax], new int[iMax]);
                break;
        }
    }

    @Override // defpackage.tx
    public final Object f(gl3 gl3Var, float f) {
        Object obj;
        float f2;
        int i = this.i;
        Object obj2 = this.j;
        switch (i) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                gp2 gp2Var = (gp2) obj2;
                gp2 gp2Var2 = (gp2) gl3Var.b;
                gp2 gp2Var3 = (gp2) gl3Var.c;
                int[] iArr = gp2Var.b;
                float[] fArr = gp2Var.a;
                boolean zEquals = gp2Var2.equals(gp2Var3);
                int[] iArr2 = gp2Var2.b;
                if (zEquals || f <= 0.0f) {
                    gp2Var.a(gp2Var2);
                } else if (f >= 1.0f) {
                    gp2Var.a(gp2Var3);
                } else {
                    int length = iArr2.length;
                    int[] iArr3 = gp2Var3.b;
                    if (length != iArr3.length) {
                        StringBuilder sb = new StringBuilder("Cannot interpolate between gradients. Lengths vary (");
                        sb.append(iArr2.length);
                        sb.append(" vs ");
                        p70.s(dr0.l(sb, iArr3.length, ")"));
                        return null;
                    }
                    for (int i2 = 0; i2 < iArr2.length; i2++) {
                        fArr[i2] = le4.f(gp2Var2.a[i2], gp2Var3.a[i2], f);
                        iArr[i2] = x78.j(f, iArr2[i2], iArr3[i2]);
                    }
                    for (int length2 = iArr2.length; length2 < fArr.length; length2++) {
                        fArr[length2] = fArr[iArr2.length - 1];
                        iArr[length2] = iArr[iArr2.length - 1];
                    }
                }
                return gp2Var;
            case NotificationsService.ERROR_CODE /* 1 */:
                return l(gl3Var, f, f, f);
            default:
                ld6 ld6Var = (ld6) obj2;
                Object obj3 = gl3Var.b;
                if (obj3 == null || (obj = gl3Var.c) == null) {
                    a66.m("Missing values for keyframe.");
                    return null;
                }
                ld6 ld6Var2 = (ld6) obj3;
                ld6 ld6Var3 = (ld6) obj;
                s58 s58Var = this.e;
                if (s58Var != null) {
                    f2 = f;
                    ld6 ld6Var4 = (ld6) s58Var.k(gl3Var.g, gl3Var.h.floatValue(), ld6Var2, ld6Var3, f2, d(), this.d);
                    if (ld6Var4 != null) {
                        return ld6Var4;
                    }
                } else {
                    f2 = f;
                }
                float f3 = le4.f(ld6Var2.a, ld6Var3.a, f2);
                float f4 = le4.f(ld6Var2.b, ld6Var3.b, f2);
                ld6Var.a = f3;
                ld6Var.b = f4;
                return ld6Var;
        }
    }

    @Override // defpackage.tx
    public /* bridge */ /* synthetic */ Object g(gl3 gl3Var, float f, float f2, float f3) {
        switch (this.i) {
            case NotificationsService.ERROR_CODE /* 1 */:
                return l(gl3Var, f, f2, f3);
            default:
                return super.g(gl3Var, f, f2, f3);
        }
    }

    public PointF l(gl3 gl3Var, float f, float f2, float f3) {
        Object obj;
        PointF pointF;
        PointF pointF2 = (PointF) this.j;
        Object obj2 = gl3Var.b;
        if (obj2 == null || (obj = gl3Var.c) == null) {
            a66.m("Missing values for keyframe.");
            return null;
        }
        PointF pointF3 = (PointF) obj2;
        PointF pointF4 = (PointF) obj;
        s58 s58Var = this.e;
        if (s58Var != null && (pointF = (PointF) s58Var.k(gl3Var.g, gl3Var.h.floatValue(), pointF3, pointF4, f, d(), this.d)) != null) {
            return pointF;
        }
        float f4 = pointF3.x;
        float fA = dr0.a(pointF4.x, f4, f2, f4);
        float f5 = pointF3.y;
        pointF2.set(fA, dr0.a(pointF4.y, f5, f3, f5));
        return pointF2;
    }
}
