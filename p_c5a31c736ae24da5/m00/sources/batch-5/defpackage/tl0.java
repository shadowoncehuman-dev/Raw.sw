package defpackage;

import android.graphics.PointF;
import java.util.List;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class tl0 extends hl3 {
    public final /* synthetic */ int i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tl0(int i, List list) {
        super(list);
        this.i = i;
    }

    public final Object f(gl3 gl3Var, float f) {
        int i;
        int iIntValue;
        Integer num;
        Object obj;
        switch (this.i) {
            case 0:
                return Integer.valueOf(l(gl3Var, f));
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                Object obj2 = gl3Var.b;
                if (obj2 == null) {
                    a66.m("Missing values for keyframe.");
                    return null;
                }
                Object obj3 = gl3Var.c;
                if (obj3 == null) {
                    if (gl3Var.k == 784923401) {
                        gl3Var.k = ((Integer) obj2).intValue();
                    }
                    i = gl3Var.k;
                } else {
                    if (gl3Var.l == 784923401) {
                        gl3Var.l = ((Integer) obj3).intValue();
                    }
                    i = gl3Var.l;
                }
                int i2 = i;
                s58 s58Var = ((tx) this).e;
                if (s58Var == null || (num = (Integer) s58Var.k(gl3Var.g, gl3Var.h.floatValue(), (Integer) obj2, Integer.valueOf(i2), f, d(), ((tx) this).d)) == null) {
                    if (gl3Var.k == 784923401) {
                        gl3Var.k = ((Integer) obj2).intValue();
                    }
                    int i3 = gl3Var.k;
                    PointF pointF = le4.a;
                    iIntValue = (int) ((f * (i2 - i3)) + i3);
                } else {
                    iIntValue = num.intValue();
                }
                return Integer.valueOf(iIntValue);
            default:
                Object obj4 = gl3Var.b;
                s58 s58Var2 = ((tx) this).e;
                if (s58Var2 == null) {
                    return (f != 1.0f || (obj = gl3Var.c) == null) ? (mk1) obj4 : (mk1) obj;
                }
                float f2 = gl3Var.g;
                Float f3 = gl3Var.h;
                float fFloatValue = f3 == null ? Float.MAX_VALUE : f3.floatValue();
                mk1 mk1Var = (mk1) obj4;
                Object obj5 = gl3Var.c;
                return (mk1) s58Var2.k(f2, fFloatValue, mk1Var, obj5 == null ? mk1Var : (mk1) obj5, f, c(), ((tx) this).d);
        }
    }

    public int l(gl3 gl3Var, float f) {
        float f2;
        Float f3;
        Object obj = gl3Var.b;
        Object obj2 = gl3Var.b;
        if (obj == null || gl3Var.c == null) {
            a66.m("Missing values for keyframe.");
            return 0;
        }
        s58 s58Var = ((tx) this).e;
        if (s58Var == null || (f3 = gl3Var.h) == null) {
            f2 = f;
        } else {
            f2 = f;
            Integer num = (Integer) s58Var.k(gl3Var.g, f3.floatValue(), (Integer) obj2, (Integer) gl3Var.c, f2, d(), ((tx) this).d);
            if (num != null) {
                return num.intValue();
            }
        }
        return x78.j(le4.b(f2, 0.0f, 1.0f), ((Integer) obj2).intValue(), ((Integer) gl3Var.c).intValue());
    }
}
