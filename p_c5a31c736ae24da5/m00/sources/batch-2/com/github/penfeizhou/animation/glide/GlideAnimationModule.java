package com.github.penfeizhou.animation.glide;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.a;
import defpackage.d80;
import defpackage.e06;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class GlideAnimationModule extends un2 {
    public final void O(Context context, a aVar, e06 e06Var) {
        d80 d80Var = new d80(0);
        e06Var.i("legacy_prepend_all", InputStream.class, gi2.class, new m10(3, d80Var));
        e06Var.i("legacy_prepend_all", ByteBuffer.class, gi2.class, d80Var);
        e06Var.k(gi2.class, Drawable.class, new uo4(25));
        e06Var.k(gi2.class, Bitmap.class, new j18(16, aVar.y));
    }
}
