package defpackage;

import android.content.res.AssetManager;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class iz0 extends MetricAffectingSpan implements mt5 {
    public static final /* synthetic */ int E = 0;
    public final String A;
    public final String B;
    public final AssetManager C;
    public final int D;
    public final int x;
    public final int y;
    public final String z;

    public iz0(int i, int i2, String str, String str2, String str3, AssetManager assetManager, int i3) {
        this.x = i;
        this.y = i2;
        this.z = str;
        this.A = str2;
        this.B = str3;
        this.C = assetManager;
        this.D = i3;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.getClass();
        uo4.c(textPaint, this.x, this.y, this.z, this.A, this.B, this.C, this.D);
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint textPaint) {
        textPaint.getClass();
        uo4.c(textPaint, this.x, this.y, this.z, this.A, this.B, this.C, this.D);
    }
}
