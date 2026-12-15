package defpackage;

import android.app.Activity;
import android.app.Notification;
import android.app.RemoteInput;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.BlendMode;
import android.graphics.BlendModeColorFilter;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Insets;
import android.graphics.Paint;
import android.graphics.RenderEffect;
import android.view.ViewGroup;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class yi {
    public static ColorFilter a(int i, Object obj) {
        return new BlendModeColorFilter(i, (BlendMode) obj);
    }

    public static RenderEffect b(ColorMatrix colorMatrix, RenderEffect renderEffect) {
        if (renderEffect == null) {
            RenderEffect renderEffectCreateColorFilterEffect = RenderEffect.createColorFilterEffect(new ColorMatrixColorFilter(colorMatrix));
            renderEffectCreateColorFilterEffect.getClass();
            return renderEffectCreateColorFilterEffect;
        }
        RenderEffect renderEffectE = n82.e(new ColorMatrixColorFilter(colorMatrix), renderEffect);
        renderEffectE.getClass();
        return renderEffectE;
    }

    public static ColorMatrix c(float f) {
        float f2 = ((-(f / 2.0f)) + 0.5f) * 255.0f;
        return new ColorMatrix(new float[]{f, 0.0f, 0.0f, 0.0f, f2, 0.0f, f, 0.0f, 0.0f, f2, 0.0f, 0.0f, f, 0.0f, f2, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
    }

    public static ColorMatrix d(float f) {
        float f2 = 1.0f - f;
        float f3 = 0.7152f - (f2 * 0.7152f);
        float f4 = 0.0722f - (f2 * 0.0722f);
        float f5 = 0.2126f - (f2 * 0.2126f);
        return new ColorMatrix(new float[]{(0.7874f * f2) + 0.2126f, f3, f4, 0.0f, 0.0f, f5, (0.2848f * f2) + 0.7152f, f4, 0.0f, 0.0f, f5, f3, (f2 * 0.9278f) + 0.0722f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
    }

    public static ColorMatrix e(float f) {
        double radians = Math.toRadians(f);
        float fCos = (float) Math.cos(radians);
        float fSin = (float) Math.sin(radians);
        float f2 = 0.715f - (fCos * 0.715f);
        float f3 = fSin * 0.715f;
        float f4 = 0.072f - (fCos * 0.072f);
        float f5 = 0.213f - (fCos * 0.213f);
        return new ColorMatrix(new float[]{((fCos * 0.787f) + 0.213f) - (fSin * 0.213f), f2 - f3, (fSin * 0.928f) + f4, 0.0f, 0.0f, (0.143f * fSin) + f5, (0.14f * fSin) + (0.285f * fCos) + 0.715f, f4 - (0.283f * fSin), 0.0f, 0.0f, f5 - (0.787f * fSin), f2 + f3, (fSin * 0.072f) + (fCos * 0.928f) + 0.072f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
    }

    public static ColorMatrix f(float f) {
        float f2 = 1.0f - (2.0f * f);
        float f3 = f * 255.0f;
        return new ColorMatrix(new float[]{f2, 0.0f, 0.0f, 0.0f, f3, 0.0f, f2, 0.0f, 0.0f, f3, 0.0f, 0.0f, f2, 0.0f, f3, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
    }

    public static ColorMatrix g(float f) {
        float f2 = 1.0f - f;
        return new ColorMatrix(new float[]{(0.607f * f2) + 0.393f, 0.769f - (f2 * 0.769f), 0.189f - (f2 * 0.189f), 0.0f, 0.0f, 0.349f - (f2 * 0.349f), (0.314f * f2) + 0.686f, 0.168f - (f2 * 0.168f), 0.0f, 0.0f, 0.272f - (f2 * 0.272f), 0.534f - (f2 * 0.534f), (f2 * 0.869f) + 0.131f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
    }

    public static String h(Context context) {
        return context.getOpPackageName();
    }

    public static Object i(int i) {
        switch (bv0.y(i)) {
            case 0:
                return BlendMode.CLEAR;
            case 1:
                return BlendMode.SRC;
            case 2:
                return BlendMode.DST;
            case 3:
                return BlendMode.SRC_OVER;
            case 4:
                return BlendMode.DST_OVER;
            case 5:
                return BlendMode.SRC_IN;
            case 6:
                return BlendMode.DST_IN;
            case 7:
                return BlendMode.SRC_OUT;
            case 8:
                return BlendMode.DST_OUT;
            case 9:
                return BlendMode.SRC_ATOP;
            case 10:
                return BlendMode.DST_ATOP;
            case 11:
                return BlendMode.XOR;
            case 12:
                return BlendMode.PLUS;
            case 13:
                return BlendMode.MODULATE;
            case 14:
                return BlendMode.SCREEN;
            case 15:
                return BlendMode.OVERLAY;
            case 16:
                return BlendMode.DARKEN;
            case 17:
                return BlendMode.LIGHTEN;
            case 18:
                return BlendMode.COLOR_DODGE;
            case 19:
                return BlendMode.COLOR_BURN;
            case 20:
                return BlendMode.HARD_LIGHT;
            case 21:
                return BlendMode.SOFT_LIGHT;
            case 22:
                return BlendMode.DIFFERENCE;
            case 23:
                return BlendMode.EXCLUSION;
            case 24:
                return BlendMode.MULTIPLY;
            case 25:
                return BlendMode.HUE;
            case 26:
                return BlendMode.SATURATION;
            case 27:
                return BlendMode.COLOR;
            case 28:
                return BlendMode.LUMINOSITY;
            default:
                return null;
        }
    }

    public static Insets j(int i, int i2, int i3, int i4) {
        return Insets.of(i, i2, i3, i4);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final RenderEffect k(ReadableArray readableArray) {
        RenderEffect renderEffectW;
        RenderEffect renderEffectA;
        if (readableArray == null) {
            return null;
        }
        int size = readableArray.size();
        RenderEffect renderEffectB = null;
        for (int i = 0; i < size; i++) {
            ReadableMap map = readableArray.getMap(i);
            if (map == null) {
                a66.m("Required value was null.");
                return null;
            }
            Map.Entry entry = (Map.Entry) map.getEntryIterator().next();
            String str = (String) entry.getKey();
            float f = 0.0f;
            switch (str.hashCode()) {
                case -2114203985:
                    if (!str.equals("saturate")) {
                        p70.s("Invalid filter name: ".concat(str));
                        return null;
                    }
                    Object value = entry.getValue();
                    value.getClass();
                    float fDoubleValue = (float) ((Double) value).doubleValue();
                    ColorMatrix colorMatrix = new ColorMatrix();
                    colorMatrix.setSaturation(fDoubleValue);
                    renderEffectB = b(colorMatrix, renderEffectB);
                    break;
                    break;
                case -1267206133:
                    if (!str.equals("opacity")) {
                        p70.s("Invalid filter name: ".concat(str));
                        return null;
                    }
                    Object value2 = entry.getValue();
                    value2.getClass();
                    float fDoubleValue2 = (float) ((Double) value2).doubleValue();
                    ColorMatrix colorMatrix2 = new ColorMatrix();
                    colorMatrix2.setScale(1.0f, 1.0f, 1.0f, fDoubleValue2);
                    renderEffectB = b(colorMatrix2, renderEffectB);
                    break;
                    break;
                case -1183703082:
                    if (!str.equals("invert")) {
                        p70.s("Invalid filter name: ".concat(str));
                        return null;
                    }
                    Object value3 = entry.getValue();
                    value3.getClass();
                    renderEffectB = b(f((float) ((Double) value3).doubleValue()), renderEffectB);
                    break;
                    break;
                case -905411385:
                    if (!str.equals("grayscale")) {
                        p70.s("Invalid filter name: ".concat(str));
                        return null;
                    }
                    Object value4 = entry.getValue();
                    value4.getClass();
                    renderEffectB = b(d((float) ((Double) value4).doubleValue()), renderEffectB);
                    break;
                    break;
                case -566947070:
                    if (!str.equals("contrast")) {
                        p70.s("Invalid filter name: ".concat(str));
                        return null;
                    }
                    Object value5 = entry.getValue();
                    value5.getClass();
                    renderEffectB = b(c((float) ((Double) value5).doubleValue()), renderEffectB);
                    break;
                    break;
                case 3027047:
                    if (!str.equals("blur")) {
                        p70.s("Invalid filter name: ".concat(str));
                        return null;
                    }
                    Object value6 = entry.getValue();
                    value6.getClass();
                    float fDoubleValue3 = (float) ((Double) value6).doubleValue();
                    if (fDoubleValue3 <= 0.5d) {
                        renderEffectB = null;
                    } else {
                        float fE = ak4.E(fDoubleValue3);
                        f = fE > 0.5f ? (fE - 0.5f) / 0.57735f : 0.0f;
                        if (renderEffectB == null) {
                            n82.g();
                            renderEffectB = n82.b(f, f);
                        } else {
                            n82.g();
                            renderEffectB = n82.c(f, f, renderEffectB);
                        }
                    }
                    break;
                    break;
                case 109324790:
                    if (!str.equals("sepia")) {
                        p70.s("Invalid filter name: ".concat(str));
                        return null;
                    }
                    Object value7 = entry.getValue();
                    value7.getClass();
                    renderEffectB = b(g((float) ((Double) value7).doubleValue()), renderEffectB);
                    break;
                    break;
                case 648162385:
                    if (!str.equals("brightness")) {
                        p70.s("Invalid filter name: ".concat(str));
                        return null;
                    }
                    Object value8 = entry.getValue();
                    value8.getClass();
                    float fDoubleValue4 = (float) ((Double) value8).doubleValue();
                    ColorMatrix colorMatrix3 = new ColorMatrix();
                    colorMatrix3.setScale(fDoubleValue4, fDoubleValue4, fDoubleValue4, 1.0f);
                    renderEffectB = b(colorMatrix3, renderEffectB);
                    break;
                    break;
                case 650888307:
                    if (!str.equals("hueRotate")) {
                        p70.s("Invalid filter name: ".concat(str));
                        return null;
                    }
                    Object value9 = entry.getValue();
                    value9.getClass();
                    renderEffectB = b(e((float) ((Double) value9).doubleValue()), renderEffectB);
                    break;
                    break;
                case 906978543:
                    if (!str.equals("dropShadow")) {
                        p70.s("Invalid filter name: ".concat(str));
                        return null;
                    }
                    Object value10 = entry.getValue();
                    value10.getClass();
                    ReadableMap readableMap = (ReadableMap) value10;
                    float fE2 = ak4.E((float) readableMap.getDouble("offsetX"));
                    float fE3 = ak4.E((float) readableMap.getDouble("offsetY"));
                    int i2 = readableMap.hasKey("color") ? readableMap.getInt("color") : -16777216;
                    if (readableMap.hasKey("standardDeviation")) {
                        float fE4 = ak4.E((float) readableMap.getDouble("standardDeviation"));
                        if (fE4 > 0.5f) {
                            f = (fE4 - 0.5f) / 0.57735f;
                        }
                    }
                    if (renderEffectB == null) {
                        renderEffectA = n82.a();
                        renderEffectA.getClass();
                        renderEffectW = n82.w(fE2, fE3);
                        renderEffectW.getClass();
                    } else {
                        RenderEffect renderEffectF = n82.f(renderEffectB);
                        renderEffectF.getClass();
                        RenderEffect renderEffectX = n82.x(fE2, fE3, renderEffectB);
                        renderEffectX.getClass();
                        renderEffectW = renderEffectX;
                        renderEffectA = renderEffectF;
                    }
                    RenderEffect renderEffectD = n82.d(new BlendModeColorFilter(i2, BlendMode.SRC_IN), renderEffectW);
                    renderEffectD.getClass();
                    n82.g();
                    RenderEffect renderEffectC = n82.c(f, f, renderEffectD);
                    renderEffectC.getClass();
                    BlendMode blendMode = BlendMode.SRC_OVER;
                    renderEffectB = RenderEffect.createBlendModeEffect(renderEffectC, renderEffectA, BlendMode.SRC_OVER);
                    renderEffectB.getClass();
                    break;
                    break;
                default:
                    p70.s("Invalid filter name: ".concat(str));
                    return null;
            }
        }
        return renderEffectB;
    }

    public static void l(Resources.Theme theme) {
        theme.rebase();
    }

    public static final void m(Activity activity, a aVar) {
        activity.registerActivityLifecycleCallbacks(aVar);
    }

    public static void n(Notification.Builder builder, boolean z) {
        builder.setAllowSystemGeneratedContextualActions(z);
    }

    public static void o(Paint paint, Object obj) {
        paint.setBlendMode((BlendMode) obj);
    }

    public static void p(Notification.Builder builder) {
        builder.setBubbleMetadata(null);
    }

    public static void q(Notification.Action.Builder builder) {
        builder.setContextual(false);
    }

    public static void r(RemoteInput.Builder builder) {
        builder.setEditChoicesBeforeSending(0);
    }

    public static void s(ViewGroup viewGroup, boolean z) {
        viewGroup.suppressLayout(z);
    }
}
