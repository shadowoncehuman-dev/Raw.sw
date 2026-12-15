package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import java.lang.ref.WeakReference;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d10 implements nv0 {
    public final Bitmap A;
    public final float[] B;
    public final int C;
    public final int D;
    public final int E;
    public final boolean F;
    public final int G;
    public final int H;
    public final int I;
    public final int J;
    public final boolean K;
    public final boolean L;
    public final wx0 M;
    public final Bitmap.CompressFormat N;
    public final int O;
    public final Uri P;
    public hc3 Q;
    public final Context x;
    public final WeakReference y;
    public final Uri z;

    public d10(Context context, WeakReference weakReference, Uri uri, Bitmap bitmap, float[] fArr, int i, int i2, int i3, boolean z, int i4, int i5, int i6, int i7, boolean z2, boolean z3, wx0 wx0Var, Bitmap.CompressFormat compressFormat, int i8, Uri uri2) {
        fArr.getClass();
        wx0Var.getClass();
        compressFormat.getClass();
        this.x = context;
        this.y = weakReference;
        this.z = uri;
        this.A = bitmap;
        this.B = fArr;
        this.C = i;
        this.D = i2;
        this.E = i3;
        this.F = z;
        this.G = i4;
        this.H = i5;
        this.I = i6;
        this.J = i7;
        this.K = z2;
        this.L = z3;
        this.M = wx0Var;
        this.N = compressFormat;
        this.O = i8;
        this.P = uri2;
        this.Q = qx4.a();
    }

    public static final Object b(d10 d10Var, b10 b10Var, i47 i47Var) {
        ra1 ra1Var = xj1.a;
        Object objF = qj8.F(n04.a, new c10(d10Var, b10Var, null, 0), i47Var);
        return objF == ov0.x ? objF : Unit.INSTANCE;
    }

    public final fv0 a() {
        ra1 ra1Var = xj1.a;
        return n04.a.plus(this.Q);
    }
}
