package defpackage;

import android.graphics.Color;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class as5 extends CharacterStyle implements UpdateAppearance, mt5 {
    public final float x;

    public as5(float f) {
        this.x = f;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.getClass();
        float fAlpha = Color.alpha(textPaint.getColor());
        float f = this.x;
        textPaint.setAlpha(vl8.K(fAlpha * f));
        int i = textPaint.bgColor;
        if (i != 0) {
            textPaint.bgColor = Color.argb(vl8.K(Color.alpha(i) * f), Color.red(textPaint.bgColor), Color.green(textPaint.bgColor), Color.blue(textPaint.bgColor));
        }
    }
}
