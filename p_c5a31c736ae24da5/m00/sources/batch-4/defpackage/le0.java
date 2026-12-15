package defpackage;

import android.graphics.PointF;
import android.graphics.Rect;
import android.util.Property;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class le0 extends Property {
    public final /* synthetic */ int a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ le0(Class cls, String str, int i) {
        super(cls, str);
        this.a = i;
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        switch (this.a) {
            case 0:
                return null;
            case 1:
                return null;
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                return null;
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                return null;
            case ma5.LONG_FIELD_NUMBER /* 4 */:
                return null;
            case ma5.STRING_FIELD_NUMBER /* 5 */:
                return Float.valueOf(((t47) obj).W);
            case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                return Float.valueOf(ty7.a.p((View) obj));
            default:
                return ((View) obj).getClipBounds();
        }
    }

    @Override // android.util.Property
    public final void set(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                oe0 oe0Var = (oe0) obj;
                PointF pointF = (PointF) obj2;
                oe0Var.getClass();
                oe0Var.a = Math.round(pointF.x);
                int iRound = Math.round(pointF.y);
                oe0Var.b = iRound;
                int i = oe0Var.f + 1;
                oe0Var.f = i;
                if (i == oe0Var.g) {
                    ty7.a(oe0Var.e, oe0Var.a, iRound, oe0Var.c, oe0Var.d);
                    oe0Var.f = 0;
                    oe0Var.g = 0;
                }
                break;
            case 1:
                oe0 oe0Var2 = (oe0) obj;
                PointF pointF2 = (PointF) obj2;
                oe0Var2.getClass();
                oe0Var2.c = Math.round(pointF2.x);
                int iRound2 = Math.round(pointF2.y);
                oe0Var2.d = iRound2;
                int i2 = oe0Var2.g + 1;
                oe0Var2.g = i2;
                if (oe0Var2.f == i2) {
                    ty7.a(oe0Var2.e, oe0Var2.a, oe0Var2.b, oe0Var2.c, iRound2);
                    oe0Var2.f = 0;
                    oe0Var2.g = 0;
                }
                break;
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                View view = (View) obj;
                PointF pointF3 = (PointF) obj2;
                ty7.a(view, view.getLeft(), view.getTop(), Math.round(pointF3.x), Math.round(pointF3.y));
                break;
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                View view2 = (View) obj;
                PointF pointF4 = (PointF) obj2;
                ty7.a(view2, Math.round(pointF4.x), Math.round(pointF4.y), view2.getRight(), view2.getBottom());
                break;
            case ma5.LONG_FIELD_NUMBER /* 4 */:
                View view3 = (View) obj;
                PointF pointF5 = (PointF) obj2;
                int iRound3 = Math.round(pointF5.x);
                int iRound4 = Math.round(pointF5.y);
                ty7.a(view3, iRound3, iRound4, view3.getWidth() + iRound3, view3.getHeight() + iRound4);
                break;
            case ma5.STRING_FIELD_NUMBER /* 5 */:
                ((t47) obj).setThumbPosition(((Float) obj2).floatValue());
                break;
            case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                float fFloatValue = ((Float) obj2).floatValue();
                ty7.a.A((View) obj, fFloatValue);
                break;
            default:
                ((View) obj).setClipBounds((Rect) obj2);
                break;
        }
    }
}
