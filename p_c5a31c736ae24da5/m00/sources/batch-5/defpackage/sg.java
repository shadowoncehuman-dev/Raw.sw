package defpackage;

import android.graphics.Typeface;
import android.os.Build;
import android.widget.TextView;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class sg extends ve2 {
    public final /* synthetic */ int p;
    public final /* synthetic */ int q;
    public final /* synthetic */ WeakReference r;
    public final /* synthetic */ xg s;

    public sg(xg xgVar, int i, int i2, WeakReference weakReference) {
        this.s = xgVar;
        this.p = i;
        this.q = i2;
        this.r = weakReference;
    }

    public final void s(Typeface typeface) {
        int i;
        if (Build.VERSION.SDK_INT >= 28 && (i = this.p) != -1) {
            typeface = wg.a(typeface, i, (this.q & 2) != 0);
        }
        xg xgVar = this.s;
        if (xgVar.m) {
            xgVar.l = typeface;
            TextView textView = (TextView) this.r.get();
            if (textView != null) {
                boolean zIsAttachedToWindow = textView.isAttachedToWindow();
                int i2 = xgVar.j;
                if (zIsAttachedToWindow) {
                    textView.post(new tg(textView, typeface, i2, 0));
                } else {
                    textView.setTypeface(typeface, i2);
                }
            }
        }
    }

    public final void r(int i) {
    }
}
