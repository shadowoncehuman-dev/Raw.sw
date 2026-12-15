package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.util.TypedValue;
import com.facebook.animated.gif.GifImage;
import com.facebook.common.time.RealtimeSinceBootClock;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class i71 implements ql1 {
    public final Object A;
    public Object B;
    public final Object C;
    public final Object D;
    public final Object E;
    public Object F;
    public final Object G;
    public final Object H;
    public final Object I;
    public final boolean x;
    public final boolean y;
    public final Object z;

    public i71(Context context, q55 q55Var) {
        wo4 wo4Var = new wo4(29);
        this.z = context;
        this.A = q55Var;
        t78.g(q55Var.K());
        this.B = "";
        this.C = wo4Var;
        this.D = new Bundle();
        this.E = new Bundle();
        c33 c33Var = e33.y;
        g06 g06Var = g06.B;
        this.G = g06Var;
        this.H = g06Var;
        this.x = true;
        this.y = true;
        this.I = g06Var;
    }

    public t64 a() {
        Context context = (Context) this.z;
        Object obj = t64.b;
        int iIntValue = ((Integer) l74.C.get()).intValue();
        if (Build.VERSION.SDK_INT < 27) {
            iIntValue = Math.max(iIntValue, (int) TypedValue.applyDimension(1, 320.0f, context.getResources().getDisplayMetrics()));
        }
        n10 n10Var = (n10) this.F;
        if (n10Var == null) {
            z zVar = new z();
            zVar.c = context;
            zVar.a = -1;
            zVar.a = iIntValue;
            zVar.b = true;
            this.F = new d68(new y21(zVar));
        } else {
            this.F = new sw(iIntValue, 20, n10Var);
        }
        return new t64(context, (String) this.B, (q55) this.A, (g06) this.G, (g06) this.H, (g06) this.I, (wo4) this.C, (Bundle) this.D, (Bundle) this.E, (n10) this.F, this.x, this.y);
    }

    @Override // defpackage.ql1
    public Drawable b(bk0 bk0Var) {
        GifImage gifImage;
        fk6 fk6Var;
        j10 ra4Var;
        k71 k71Var;
        fa2 fa2Var = null;
        if (!(bk0Var instanceof ak0)) {
            return null;
        }
        ak0 ak0Var = (ak0) bk0Var;
        synchronized (ak0Var) {
            fk6 fk6Var2 = ak0Var.A;
            gifImage = fk6Var2 == null ? null : (GifImage) fk6Var2.y;
        }
        synchronized (ak0Var) {
            fk6Var = ak0Var.A;
        }
        fk6Var.getClass();
        Bitmap.Config config = gifImage != null ? gifImage.a : null;
        l71 l71Var = (l71) this.F;
        GifImage gifImage2 = (GifImage) fk6Var.y;
        gifImage2.getClass();
        ib ibVarM = ((jb) this.z).m(fk6Var, new Rect(0, 0, gifImage2.k(), gifImage2.h()));
        pm4 pm4Var = new pm4(3, ibVarM);
        Integer num = 2;
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            ra4Var = new ra4(1);
        } else if (iIntValue == 1) {
            ra4Var = new cj2(c(fk6Var), true);
        } else if (iIntValue == 2) {
            ra4Var = new cj2(c(fk6Var), false);
        } else if (iIntValue != 3) {
            ra4Var = new ra4(1);
        } else {
            sw swVar = new sw((char) 0, 11);
            swVar.y = -1;
            ra4Var = swVar;
        }
        hb hbVar = new hb(ra4Var, ibVarM, ((Boolean) l71Var.b).booleanValue());
        Integer num2 = 3;
        int iIntValue2 = num2.intValue();
        if (iIntValue2 > 0) {
            fa2Var = new fa2(iIntValue2, false);
            k45 k45Var = (k45) this.D;
            if (config == null) {
                config = Bitmap.Config.ARGB_8888;
            }
            k71Var = new k71(k45Var, hbVar, config, (uj6) this.B);
        } else {
            k71Var = null;
        }
        a10 a10Var = new a10((k45) this.D, ra4Var, pm4Var, hbVar, ((Boolean) l71Var.b).booleanValue(), ((Boolean) l71Var.b).booleanValue() ? new wh2((String) fk6Var.x, pm4Var, hbVar, new th2((k45) this.D, ((Number) ((l71) this.H).b).intValue(), ((Number) ((l71) this.I).b).intValue(), this.x, this.y), ((Boolean) ((l71) this.G).b).booleanValue()) : fa2Var, k71Var);
        return new gb(new wb(a10Var, a10Var, (RealtimeSinceBootClock) this.C, (qk7) this.A));
    }

    public r57 c(fk6 fk6Var) {
        return new r57(new cc(fk6Var.hashCode(), false), (uv0) this.E);
    }

    @Override // defpackage.ql1
    public boolean j(bk0 bk0Var) {
        return bk0Var instanceof ak0;
    }

    public i71(j18 j18Var, qk7 qk7Var, uj6 uj6Var, RealtimeSinceBootClock realtimeSinceBootClock, k45 k45Var, uv0 uv0Var, mb mbVar, mb mbVar2, l71 l71Var, l71 l71Var2, l71 l71Var3, l71 l71Var4, boolean z, boolean z2) {
        j18Var.getClass();
        this.z = j18Var;
        this.A = qk7Var;
        this.B = uj6Var;
        this.C = realtimeSinceBootClock;
        this.D = k45Var;
        this.E = uv0Var;
        this.F = l71Var;
        this.G = l71Var2;
        this.H = l71Var3;
        this.I = l71Var4;
        this.x = z;
        this.y = z2;
    }
}
