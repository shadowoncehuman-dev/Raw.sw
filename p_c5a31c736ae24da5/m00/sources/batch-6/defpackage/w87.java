package defpackage;

import android.content.Context;
import android.text.TextPaint;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class w87 {
    public float c;
    public float d;
    public final WeakReference f;
    public o87 g;
    public final TextPaint a = new TextPaint(1);
    public final gg0 b = new gg0(1, this);
    public boolean e = true;

    public w87(v87 v87Var) {
        this.f = new WeakReference(null);
        this.f = new WeakReference(v87Var);
    }

    public final void a(String str) {
        TextPaint textPaint = this.a;
        this.c = str == null ? 0.0f : textPaint.measureText((CharSequence) str, 0, str.length());
        this.d = str != null ? Math.abs(textPaint.getFontMetrics().ascent) : 0.0f;
        this.e = false;
    }

    public final void b(o87 o87Var, Context context) {
        if (this.g != o87Var) {
            this.g = o87Var;
            WeakReference weakReference = this.f;
            if (o87Var != null) {
                TextPaint textPaint = this.a;
                gg0 gg0Var = this.b;
                o87Var.e(context, textPaint, gg0Var);
                v87 v87Var = (v87) weakReference.get();
                if (v87Var != null) {
                    textPaint.drawableState = v87Var.getState();
                }
                o87Var.d(context, textPaint, gg0Var);
                this.e = true;
            }
            v87 v87Var2 = (v87) weakReference.get();
            if (v87Var2 != null) {
                v87Var2.a();
                v87Var2.onStateChange(v87Var2.getState());
            }
        }
    }
}
