package expo.modules.image;

import android.content.Context;
import com.bumptech.glide.a;
import com.bumptech.glide.module.AppGlideModule;
import defpackage.e06;
import defpackage.x10;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lexpo/modules/image/ExpoImageAppGlideModule;", "Lcom/bumptech/glide/module/AppGlideModule;", "<init>", "()V", "expo-image_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ExpoImageAppGlideModule extends AppGlideModule {
    public final void O(Context context, a aVar, e06 e06Var) {
        ArrayList arrayListE = e06Var.e();
        x10 x10Var = aVar.y;
        c71 c71Var = aVar.B;
        h80 h80Var = new h80(context, arrayListE, x10Var, c71Var);
        e06Var.i("legacy_prepend_all", InputStream.class, bn2.class, new zu(arrayListE, h80Var, c71Var));
        e06Var.i("legacy_prepend_all", ByteBuffer.class, bn2.class, h80Var);
    }

    public final void d0(Context context, vn2 vn2Var) {
        context.getClass();
        vn2Var.i = new z98(17, new k66(context));
        vn2Var.l = 6;
    }
}
