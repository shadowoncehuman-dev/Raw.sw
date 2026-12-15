package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class kd6 extends oc8 {
    public static final kd6 h = new kd6(0);
    public static final kd6 i = new kd6(1);
    public static final kd6 j = new kd6(2);
    public static final kd6 k = new kd6(3);
    public static final kd6 l = new kd6(4);
    public static final kd6 m = new kd6(5);
    public final /* synthetic */ int g;

    public /* synthetic */ kd6(int i2) {
        this.g = i2;
    }

    @Override // defpackage.oc8
    public final void s(Matrix matrix, Rect rect, int i2, int i3, float f, float f2, float f3, float f4) {
        float fWidth;
        float f5;
        switch (this.g) {
            case 0:
                matrix.getClass();
                rect.getClass();
                float fMin = Math.min(f3, f4);
                float f6 = fMin <= 1.0f ? fMin : 1.0f;
                float f7 = rect.left;
                float f8 = rect.top;
                matrix.setScale(f6, f6);
                matrix.postTranslate(Math.round(f7), Math.round(f8));
                break;
            case 1:
                matrix.setTranslate((int) (((rect.width() - i2) * 0.5f) + rect.left + 0.5f), (int) (((rect.height() - i3) * 0.5f) + rect.top + 0.5f));
                break;
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                if (f4 > f3) {
                    fWidth = ((rect.width() - (i2 * f4)) * 0.5f) + rect.left;
                    f5 = rect.top;
                    f3 = f4;
                } else {
                    float f9 = rect.left;
                    float fHeight = ((rect.height() - (i3 * f3)) * 0.5f) + rect.top;
                    fWidth = f9;
                    f5 = fHeight;
                }
                matrix.setScale(f3, f3);
                matrix.postTranslate((int) (fWidth + 0.5f), (int) (f5 + 0.5f));
                break;
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                float fMin2 = Math.min(Math.min(f3, f4), 1.0f);
                float fWidth2 = ((rect.width() - (i2 * fMin2)) * 0.5f) + rect.left;
                float fHeight2 = ((rect.height() - (i3 * fMin2)) * 0.5f) + rect.top;
                matrix.setScale(fMin2, fMin2);
                matrix.postTranslate((int) (fWidth2 + 0.5f), (int) (fHeight2 + 0.5f));
                break;
            case ma5.LONG_FIELD_NUMBER /* 4 */:
                float fMin3 = Math.min(f3, f4);
                float fWidth3 = ((rect.width() - (i2 * fMin3)) * 0.5f) + rect.left;
                float fHeight3 = ((rect.height() - (i3 * fMin3)) * 0.5f) + rect.top;
                matrix.setScale(fMin3, fMin3);
                matrix.postTranslate((int) (fWidth3 + 0.5f), (int) (fHeight3 + 0.5f));
                break;
            default:
                float f10 = rect.left;
                float f11 = rect.top;
                matrix.setScale(f3, f4);
                matrix.postTranslate((int) (f10 + 0.5f), (int) (f11 + 0.5f));
                break;
        }
    }

    public String toString() {
        switch (this.g) {
            case 0:
                return "start_inside";
            default:
                return super.toString();
        }
    }
}
