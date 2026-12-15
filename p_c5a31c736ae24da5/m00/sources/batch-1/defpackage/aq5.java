package defpackage;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.views.text.PreparedLayout;
import com.facebook.react.views.text.PreparedLayoutTextView;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class aq5 extends ClickableSpan implements mt5 {
    public final int x;

    public aq5(int i) {
        this.x = i;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        PreparedLayout preparedLayout;
        view.getClass();
        Context context = view.getContext();
        context.getClass();
        ReactContext reactContext = (ReactContext) context;
        if (view instanceof PreparedLayoutTextView) {
            preparedLayout = ((PreparedLayoutTextView) view).getPreparedLayout();
        } else {
            preparedLayout = view instanceof hu5 ? ((hu5) view).getPreparedLayout() : null;
        }
        if (preparedLayout == null) {
            return;
        }
        t73.n(reactContext).e(new c77(t73.r(reactContext), preparedLayout.d[this.x], 1));
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.getClass();
    }
}
