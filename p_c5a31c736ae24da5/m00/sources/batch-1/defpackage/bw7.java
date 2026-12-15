package defpackage;

import android.text.TextUtils;
import android.view.View;
import com.facebook.imageutils.JfifUtil;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class bw7 extends j14 {
    public final /* synthetic */ int B;

    public bw7(int i, Class cls, int i2, int i3, int i4) {
        this.B = i4;
        ((j14) this).x = i;
        ((j14) this).A = cls;
        ((j14) this).z = i2;
        ((j14) this).y = i3;
    }

    public final Object c(View view) {
        switch (this.B) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                return Boolean.valueOf(iw7.c(view));
            case 1:
                return iw7.a(view);
            case 2:
                return kw7.b(view);
            default:
                return Boolean.valueOf(iw7.b(view));
        }
    }

    public final void d(View view, Object obj) {
        switch (this.B) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                iw7.f(view, ((Boolean) obj).booleanValue());
                break;
            case 1:
                iw7.e(view, (CharSequence) obj);
                break;
            case 2:
                kw7.c(view, (CharSequence) obj);
                break;
            default:
                iw7.d(view, ((Boolean) obj).booleanValue());
                break;
        }
    }

    public final boolean h(Object obj, Object obj2) {
        boolean zEquals;
        switch (this.B) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                Boolean bool = (Boolean) obj;
                Boolean bool2 = (Boolean) obj2;
                return !((bool != null && bool.booleanValue()) == (bool2 != null && bool2.booleanValue()));
            case 1:
                zEquals = TextUtils.equals((CharSequence) obj, (CharSequence) obj2);
                break;
            case 2:
                zEquals = TextUtils.equals((CharSequence) obj, (CharSequence) obj2);
                break;
            default:
                Boolean bool3 = (Boolean) obj;
                Boolean bool4 = (Boolean) obj2;
                return !((bool3 != null && bool3.booleanValue()) == (bool4 != null && bool4.booleanValue()));
        }
        return !zEquals;
    }
}
