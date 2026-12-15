package defpackage;

import android.content.ContentResolver;
import android.graphics.Bitmap;
import java.io.ByteArrayOutputStream;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class uo0 extends oz2 {
    public final /* synthetic */ Bitmap d;
    public final /* synthetic */ sw e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uo0(File file, Bitmap bitmap, sw swVar, int i, int i2) {
        super(i, i2, file);
        this.d = bitmap;
        this.e = swVar;
    }

    public final Object a(ContentResolver contentResolver, k54 k54Var) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        this.d.compress(Bitmap.CompressFormat.JPEG, this.e.y, byteArrayOutputStream);
        return byteArrayOutputStream;
    }
}
