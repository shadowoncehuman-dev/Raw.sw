package defpackage;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import com.facebook.imageutils.JfifUtil;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ci1 implements i21 {
    public final int A;
    public Object B;
    public final Resources.Theme x;
    public final Resources y;
    public final bi1 z;

    public ci1(Resources.Theme theme, Resources resources, bi1 bi1Var, int i) {
        this.x = theme;
        this.y = resources;
        this.z = bi1Var;
        this.A = i;
    }

    @Override // defpackage.i21
    public final Class b() {
        switch (this.z.a) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                return AssetFileDescriptor.class;
            case 1:
                return Drawable.class;
            default:
                return InputStream.class;
        }
    }

    @Override // defpackage.i21
    public final void c() {
        Object obj = this.B;
        if (obj != null) {
            try {
                switch (this.z.a) {
                    case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                        ((AssetFileDescriptor) obj).close();
                        break;
                    case 1:
                        break;
                    default:
                        ((InputStream) obj).close();
                        break;
                }
            } catch (IOException unused) {
            }
        }
    }

    @Override // defpackage.i21
    public final void d(ib5 ib5Var, h21 h21Var) {
        Object objOpenRawResourceFd;
        try {
            bi1 bi1Var = this.z;
            Resources.Theme theme = this.x;
            Resources resources = this.y;
            int i = this.A;
            switch (bi1Var.a) {
                case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                    objOpenRawResourceFd = resources.openRawResourceFd(i);
                    break;
                case 1:
                    Context context = bi1Var.b;
                    objOpenRawResourceFd = u53.q(context, context, i, theme);
                    break;
                default:
                    objOpenRawResourceFd = resources.openRawResource(i);
                    break;
            }
            this.B = objOpenRawResourceFd;
            h21Var.s(objOpenRawResourceFd);
        } catch (Resources.NotFoundException e) {
            h21Var.e(e);
        }
    }

    @Override // defpackage.i21
    public final u21 f() {
        return u21.x;
    }

    @Override // defpackage.i21
    public final void cancel() {
    }
}
