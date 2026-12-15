package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.facebook.imageutils.JfifUtil;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class cn2 extends sl1 {
    public final /* synthetic */ int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cn2(int i, Drawable drawable) {
        super(drawable);
        this.y = i;
    }

    @Override // defpackage.p36
    public final Class a() {
        switch (this.y) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                return bn2.class;
            default:
                return this.x.getClass();
        }
    }

    @Override // defpackage.p36
    public final int e() {
        int i = this.y;
        Drawable drawable = this.x;
        switch (i) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                hn2 hn2Var = (hn2) ((bn2) drawable).x.b;
                sy6 sy6Var = hn2Var.a;
                return (sy6Var.j.length * 4) + sy6Var.d.limit() + sy6Var.i.length + hn2Var.n;
            default:
                return Math.max(1, drawable.getIntrinsicHeight() * drawable.getIntrinsicWidth() * 4);
        }
    }

    @Override // defpackage.sl1, defpackage.u43
    public void initialize() {
        switch (this.y) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                ((hn2) ((bn2) this.x).x.b).l.prepareToDraw();
                break;
            default:
                super.initialize();
                break;
        }
    }

    @Override // defpackage.p36
    public final void recycle() {
        c71 c71Var;
        c71 c71Var2;
        c71 c71Var3;
        switch (this.y) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                bn2 bn2Var = (bn2) this.x;
                bn2Var.stop();
                bn2Var.A = true;
                hn2 hn2Var = (hn2) bn2Var.x.b;
                z26 z26Var = hn2Var.d;
                hn2Var.c.clear();
                Bitmap bitmap = hn2Var.l;
                if (bitmap != null) {
                    hn2Var.e.g(bitmap);
                    hn2Var.l = null;
                }
                hn2Var.f = false;
                fn2 fn2Var = hn2Var.i;
                if (fn2Var != null) {
                    z26Var.k(fn2Var);
                    hn2Var.i = null;
                }
                fn2 fn2Var2 = hn2Var.k;
                if (fn2Var2 != null) {
                    z26Var.k(fn2Var2);
                    hn2Var.k = null;
                }
                fn2 fn2Var3 = hn2Var.m;
                if (fn2Var3 != null) {
                    z26Var.k(fn2Var3);
                    hn2Var.m = null;
                }
                sy6 sy6Var = hn2Var.a;
                be1 be1Var = sy6Var.c;
                sy6Var.l = null;
                byte[] bArr = sy6Var.i;
                if (bArr != null && (c71Var3 = (c71) be1Var.z) != null) {
                    c71Var3.m(bArr);
                }
                int[] iArr = sy6Var.j;
                if (iArr != null && (c71Var2 = (c71) be1Var.z) != null) {
                    c71Var2.m(iArr);
                }
                Bitmap bitmap2 = sy6Var.m;
                if (bitmap2 != null) {
                    ((x10) be1Var.y).g(bitmap2);
                }
                sy6Var.m = null;
                sy6Var.d = null;
                sy6Var.s = null;
                byte[] bArr2 = sy6Var.e;
                if (bArr2 != null && (c71Var = (c71) be1Var.z) != null) {
                    c71Var.m(bArr2);
                }
                hn2Var.j = true;
                break;
        }
    }

    private final void b() {
    }
}
