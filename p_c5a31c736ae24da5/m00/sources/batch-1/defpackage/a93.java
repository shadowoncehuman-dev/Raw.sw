package defpackage;

import android.graphics.Bitmap;
import com.facebook.imagepipeline.nativecode.NativeBlurFilter;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a93 extends jy {
    public final int c;
    public qp6 d;

    public a93(int i) {
        if (i > 0) {
            this.c = i;
        } else {
            p70.s("Failed requirement.");
            throw null;
        }
    }

    @Override // defpackage.jy, defpackage.g95
    public final ja0 b() {
        if (this.d == null) {
            this.d = new qp6(String.format(null, "i%dr%d", Arrays.copyOf(new Object[]{2, Integer.valueOf(this.c)}, 2)));
        }
        return this.d;
    }

    @Override // defpackage.jy
    public final void c(Bitmap bitmap) {
        NativeBlurFilter.a(this.c, bitmap);
    }
}
