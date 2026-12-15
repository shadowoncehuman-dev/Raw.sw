package defpackage;

import android.graphics.Paint;
import android.graphics.Typeface;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class qa6 {
    public final k96 a;
    public boolean b;
    public boolean c;
    public final Paint d;
    public final Paint e;
    public k86 f;
    public k86 g;
    public boolean h;

    public qa6(qa6 qa6Var) {
        this.b = qa6Var.b;
        this.c = qa6Var.c;
        this.d = new Paint(qa6Var.d);
        this.e = new Paint(qa6Var.e);
        k86 k86Var = qa6Var.f;
        if (k86Var != null) {
            this.f = new k86(k86Var);
        }
        k86 k86Var2 = qa6Var.g;
        if (k86Var2 != null) {
            this.g = new k86(k86Var2);
        }
        this.h = qa6Var.h;
        try {
            this.a = (k96) qa6Var.a.clone();
        } catch (CloneNotSupportedException e) {
            Log.e("SVGAndroidRenderer", "Unexpected clone error", e);
            this.a = k96.a();
        }
    }

    public qa6() {
        Paint paint = new Paint();
        this.d = paint;
        paint.setFlags(193);
        paint.setHinting(0);
        paint.setStyle(Paint.Style.FILL);
        Typeface typeface = Typeface.DEFAULT;
        paint.setTypeface(typeface);
        Paint paint2 = new Paint();
        this.e = paint2;
        paint2.setFlags(193);
        paint2.setHinting(0);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setTypeface(typeface);
        this.a = k96.a();
    }
}
