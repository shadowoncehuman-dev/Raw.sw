package defpackage;

import android.graphics.RectF;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class at0 extends yk2 implements fk2 {
    public static final at0 x = new at0(5, q23.class, "calcXTranslation", "calcXTranslation(FLandroid/graphics/RectF;Landroid/graphics/RectF;ZZ)F", 1);

    @Override // defpackage.fk2
    public final Object a(Object obj, Object obj2, Object obj3, Object obj4, Serializable serializable) {
        float fFloatValue = ((Number) obj).floatValue();
        RectF rectF = (RectF) obj2;
        RectF rectF2 = (RectF) obj3;
        boolean zBooleanValue = ((Boolean) obj4).booleanValue();
        boolean zBooleanValue2 = ((Boolean) serializable).booleanValue();
        rectF.getClass();
        rectF2.getClass();
        float fWidth = rectF.width();
        float fWidth2 = rectF2.width();
        if (zBooleanValue) {
            if (zBooleanValue2) {
                fFloatValue = 100.0f - fFloatValue;
            }
            fFloatValue = (fFloatValue / 100.0f) * (fWidth2 - fWidth);
        } else if (zBooleanValue2) {
            fFloatValue = (fWidth2 - fWidth) - fFloatValue;
        }
        return Float.valueOf(fFloatValue);
    }
}
