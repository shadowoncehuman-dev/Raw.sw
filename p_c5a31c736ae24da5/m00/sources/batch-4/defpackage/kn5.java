package defpackage;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.facebook.react.bridge.ReactContext;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class kn5 extends ClickableSpan implements mt5 {
    public final int x;
    public boolean y;
    public int z;

    public kn5(int i) {
        this.x = i;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        view.getClass();
        Context context = view.getContext();
        context.getClass();
        ReactContext reactContext = (ReactContext) context;
        t73.n(reactContext).e(new c77(t73.r(reactContext), this.x, 1));
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.getClass();
        if (this.y) {
            textPaint.bgColor = this.z;
        }
    }
}
