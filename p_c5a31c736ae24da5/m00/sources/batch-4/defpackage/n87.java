package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class n87 extends u53 {
    public final /* synthetic */ Context p;
    public final /* synthetic */ TextPaint q;
    public final /* synthetic */ u53 r;
    public final /* synthetic */ o87 s;

    public n87(o87 o87Var, Context context, TextPaint textPaint, u53 u53Var) {
        this.s = o87Var;
        this.p = context;
        this.q = textPaint;
        this.r = u53Var;
    }

    public final void A(int i) {
        this.r.A(i);
    }

    public final void B(Typeface typeface, boolean z) {
        this.s.f(this.p, this.q, typeface);
        this.r.B(typeface, z);
    }
}
