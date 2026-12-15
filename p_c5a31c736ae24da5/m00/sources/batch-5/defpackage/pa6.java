package defpackage;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class pa6 extends pb6 {
    public final /* synthetic */ int l;
    public float m;
    public final float n;
    public final /* synthetic */ sa6 o;
    public final Object p;

    public pa6(sa6 sa6Var, float f, float f2) {
        this.l = 1;
        this.o = sa6Var;
        this.p = new RectF();
        this.m = f;
        this.n = f2;
    }

    public final void M(String str) {
        String str2;
        int i = this.l;
        Object obj = this.p;
        sa6 sa6Var = this.o;
        switch (i) {
            case 0:
                if (sa6Var.T0()) {
                    Path path = new Path();
                    str2 = str;
                    ((qa6) sa6Var.A).d.getTextPath(str2, 0, str.length(), this.m, this.n, path);
                    ((Path) obj).addPath(path);
                } else {
                    str2 = str;
                }
                this.m = ((qa6) sa6Var.A).d.measureText(str2) + this.m;
                break;
            default:
                if (sa6Var.T0()) {
                    Rect rect = new Rect();
                    ((qa6) sa6Var.A).d.getTextBounds(str, 0, str.length(), rect);
                    RectF rectF = new RectF(rect);
                    rectF.offset(this.m, this.n);
                    ((RectF) obj).union(rectF);
                }
                this.m = ((qa6) sa6Var.A).d.measureText(str) + this.m;
                break;
        }
    }

    public final boolean m(da6 da6Var) {
        switch (this.l) {
            case 0:
                if (!(da6Var instanceof ea6)) {
                    return true;
                }
                Log.w("SVGAndroidRenderer", "Using <textPath> elements in a clip path is not supported.");
                return false;
            default:
                if (!(da6Var instanceof ea6)) {
                    return true;
                }
                ea6 ea6Var = (ea6) da6Var;
                q96 q96VarE = ((s96) da6Var).a.e(ea6Var.n);
                if (q96VarE == null) {
                    sa6.N("TextPath path reference '%s' not found", ea6Var.n);
                    return false;
                }
                c96 c96Var = (c96) q96VarE;
                Path path = (Path) new ma6(c96Var.o).c;
                Matrix matrix = ((s86) c96Var).n;
                if (matrix != null) {
                    path.transform(matrix);
                }
                RectF rectF = new RectF();
                path.computeBounds(rectF, true);
                ((RectF) this.p).union(rectF);
                return false;
        }
    }

    public pa6(sa6 sa6Var, float f, float f2, Path path) {
        this.l = 0;
        this.o = sa6Var;
        this.m = f;
        this.n = f2;
        this.p = path;
    }
}
