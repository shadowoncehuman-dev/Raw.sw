package defpackage;

import com.facebook.react.bridge.WritableNativeMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class wl6 {
    public final /* synthetic */ int a = 1;
    public boolean b;
    public float c;
    public float d;
    public float e;
    public float f;
    public Object g;

    public wl6(boolean z) {
        this.b = z;
    }

    public static void e(wl6 wl6Var, float f, Integer num, Integer num2, Integer num3, Integer num4, int i) {
        float fT;
        if ((i & 2) != 0) {
            num = null;
        }
        if ((i & 4) != 0) {
            num2 = null;
        }
        if ((i & 8) != 0) {
            num3 = null;
        }
        if ((i & 16) != 0) {
            num4 = null;
        }
        if (num != null) {
            wl6Var.getClass();
            fT = ve2.t(num.intValue(), f);
        } else {
            fT = wl6Var.c;
        }
        float fT2 = num2 != null ? ve2.t(num2.intValue(), f) : wl6Var.d;
        float fT3 = num3 != null ? ve2.t(num3.intValue(), f) : wl6Var.e;
        float fT4 = num4 != null ? ve2.t(num4.intValue(), f) : wl6Var.f;
        if (Math.abs(wl6Var.c - fT) >= 0.1f || Math.abs(wl6Var.d - fT2) >= 0.1f || Math.abs(wl6Var.e - fT3) >= 0.1f || Math.abs(wl6Var.f - fT4) >= 0.1f) {
            wl6Var.c = fT;
            wl6Var.d = fT2;
            wl6Var.e = fT3;
            wl6Var.f = fT4;
            WritableNativeMap writableNativeMap = new WritableNativeMap();
            if (wl6Var.b) {
                writableNativeMap.putDouble("frameWidth", fT);
                writableNativeMap.putDouble("frameHeight", fT2);
            }
            writableNativeMap.putDouble("contentOffsetX", fT3);
            writableNativeMap.putDouble("contentOffsetY", fT4);
            zz6 zz6Var = (zz6) wl6Var.g;
            if (zz6Var != null) {
                zz6Var.updateState(writableNativeMap);
            }
        }
    }

    public int a() {
        float f = !Float.isNaN(this.c) ? this.c : 14.0f;
        return (int) (this.b ? Math.ceil(ak4.F(f, d())) : Math.ceil(ak4.E(f)));
    }

    public float b() {
        if (Float.isNaN(this.e)) {
            return Float.NaN;
        }
        boolean z = this.b;
        float f = this.e;
        return (z ? ak4.F(f, d()) : ak4.E(f)) / a();
    }

    public float c() {
        if (!Float.isNaN(this.d)) {
            boolean z = this.b;
            float f = this.d;
            float F = z ? ak4.F(f, d()) : ak4.E(f);
            if (Float.isNaN(Float.NaN) || Float.NaN <= F) {
                return F;
            }
        }
        return Float.NaN;
    }

    public float d() {
        if (Float.isNaN(this.f)) {
            return 0.0f;
        }
        return this.f;
    }

    public String toString() {
        switch (this.a) {
            case 1:
                return n17.T("\n        TextAttributes {\n          getAllowFontScaling(): " + this.b + "\n          getFontSize(): " + this.c + "\n          getEffectiveFontSize(): " + a() + "\n          getHeightOfTallestInlineViewOrImage(): NaN\n          getLetterSpacing(): " + this.e + "\n          getEffectiveLetterSpacing(): " + b() + "\n          getLineHeight(): " + this.d + "\n          getEffectiveLineHeight(): " + c() + "\n          getTextTransform(): " + ((u97) this.g) + "\n          getMaxFontSizeMultiplier(): " + this.f + "\n          getEffectiveMaxFontSizeMultiplier(): " + d() + "\n        }\n      ");
            default:
                return super.toString();
        }
    }

    public /* synthetic */ wl6() {
    }
}
