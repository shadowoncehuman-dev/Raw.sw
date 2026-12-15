package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.util.Log;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class k03 extends ex {
    public final /* synthetic */ z32 a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ Uri c;

    public k03(z32 z32Var, Context context, Uri uri) {
        this.a = z32Var;
        this.b = context;
        this.c = uri;
    }

    public final void c(v21 v21Var) {
        this.a.invoke(null);
    }

    public final void e(v21 v21Var) {
        Log.e("ImageLoader", d37.j(this.c, "[RNScreens] Error loading image: "), ((n1) v21Var).d());
        this.a.invoke(null);
    }

    public final void f(n1 n1Var) throws IOException {
        Bitmap bitmap;
        if (n1Var.g()) {
            s71 s71Var = (s71) n1Var.a();
            BitmapDrawable bitmapDrawable = null;
            if (s71Var == null) {
                this.a.invoke(null);
                return;
            }
            Context context = this.b;
            try {
                bk0 bk0Var = (bk0) s71Var.J();
                if ((bk0Var instanceof t71) && (bitmap = ((t71) bk0Var).B) != null) {
                    Bitmap.Config config = bitmap.getConfig();
                    if (config == null) {
                        config = Bitmap.Config.ARGB_8888;
                    }
                    Bitmap bitmapCopy = bitmap.copy(config, false);
                    if (bitmapCopy != null) {
                        Resources resources = context.getResources();
                        resources.getClass();
                        bitmapDrawable = new BitmapDrawable(resources, bitmapCopy);
                    }
                }
                s71Var.close();
                this.a.invoke(bitmapDrawable);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    qj8.f(s71Var, th);
                    throw th2;
                }
            }
        }
    }
}
