package defpackage;

import android.content.ContentResolver;
import android.database.Cursor;
import android.graphics.Rect;
import android.media.ExifInterface;
import android.net.Uri;
import android.provider.MediaStore;
import com.facebook.imageutils.JfifUtil;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class kv3 extends ov3 implements va7 {
    public static final String[] d = {"_id", "_data"};
    public static final String[] e = {"_data"};
    public static final Rect f = new Rect(0, 0, 512, 384);
    public static final Rect g = new Rect(0, 0, 96, 96);
    public final ContentResolver c;

    public kv3(Executor executor, be1 be1Var, ContentResolver contentResolver) {
        super(executor, be1Var);
        this.c = contentResolver;
    }

    @Override // defpackage.va7
    public final boolean a(k36 k36Var) {
        Rect rect = f;
        return qs5.v(rect.width(), rect.height(), k36Var);
    }

    public final or1 d(d23 d23Var) {
        k36 k36Var;
        Cursor cursorQuery;
        or1 or1VarF;
        int autoRotateAngleFromOrientation;
        Uri uri = d23Var.b;
        Uri uri2 = dq7.a;
        String string = uri.toString();
        if ((!string.startsWith(MediaStore.Images.Media.EXTERNAL_CONTENT_URI.toString()) && !string.startsWith(MediaStore.Images.Media.INTERNAL_CONTENT_URI.toString())) || (k36Var = d23Var.h) == null || (cursorQuery = this.c.query(uri, d, null, null, null)) == null) {
            return null;
        }
        try {
            if (!cursorQuery.moveToFirst() || (or1VarF = f(k36Var, cursorQuery.getLong(cursorQuery.getColumnIndex("_id")))) == null) {
                cursorQuery.close();
                return null;
            }
            int columnIndex = cursorQuery.getColumnIndex("_data");
            if (columnIndex >= 0) {
                String string2 = cursorQuery.getString(columnIndex);
                if (string2 != null) {
                    try {
                        autoRotateAngleFromOrientation = JfifUtil.getAutoRotateAngleFromOrientation(new ExifInterface(string2).getAttributeInt("Orientation", 1));
                    } catch (IOException e2) {
                        g12.d(kv3.class, e2, "Unable to retrieve thumbnail rotation for %s", new Object[]{string2});
                        autoRotateAngleFromOrientation = 0;
                    }
                } else {
                    autoRotateAngleFromOrientation = 0;
                }
                or1VarF.z = autoRotateAngleFromOrientation;
            }
            cursorQuery.close();
            return or1VarF;
        } catch (Throwable th) {
            cursorQuery.close();
            throw th;
        }
    }

    public final String e() {
        return "LocalContentUriThumbnailFetchProducer";
    }

    public final or1 f(k36 k36Var, long j) {
        int i;
        Cursor cursorQueryMiniThumbnail;
        int columnIndex;
        Rect rect = g;
        if (qs5.v(rect.width(), rect.height(), k36Var)) {
            i = 3;
        } else {
            Rect rect2 = f;
            i = qs5.v(rect2.width(), rect2.height(), k36Var) ? 1 : 0;
        }
        if (i == 0 || (cursorQueryMiniThumbnail = MediaStore.Images.Thumbnails.queryMiniThumbnail(this.c, j, i, e)) == null) {
            return null;
        }
        try {
            if (cursorQueryMiniThumbnail.moveToFirst() && (columnIndex = cursorQueryMiniThumbnail.getColumnIndex("_data")) >= 0) {
                String string = cursorQueryMiniThumbnail.getString(columnIndex);
                string.getClass();
                if (new File(string).exists()) {
                    return c(new FileInputStream(string), (int) new File(string).length());
                }
            }
            return null;
        } finally {
            cursorQueryMiniThumbnail.close();
        }
    }
}
