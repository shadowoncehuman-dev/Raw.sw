package com.bumptech.glide.integration.avif;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import com.bumptech.glide.a;
import defpackage.un2;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class AvifGlideModule extends un2 {
    @Override // defpackage.un2
    public final void O(Context context, a aVar, e06 e06Var) {
        xu xuVar = new xu(aVar.y);
        e06Var.i("Bitmap", ByteBuffer.class, Bitmap.class, xuVar);
        e06Var.i("BitmapDrawable", ByteBuffer.class, BitmapDrawable.class, new e10(context.getResources(), xuVar));
        t36 zuVar = new zu(e06Var.e(), xuVar, aVar.B);
        e06Var.i("Bitmap", InputStream.class, Bitmap.class, zuVar);
        e06Var.i("BitmapDrawable", InputStream.class, BitmapDrawable.class, new e10(context.getResources(), zuVar));
    }
}
