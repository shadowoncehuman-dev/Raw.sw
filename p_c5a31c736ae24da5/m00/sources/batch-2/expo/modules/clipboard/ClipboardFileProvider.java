package expo.modules.clipboard;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.webkit.MimeTypeMap;
import defpackage.t78;
import java.io.File;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ClipboardFileProvider extends ContentProvider {
    public final String[] x = {"_display_name", "_size"};
    public yi0 y;
    public static final File z = new File("/");
    public static final HashMap A = new HashMap();

    @Override // android.content.ContentProvider
    public final void attachInfo(Context context, ProviderInfo providerInfo) {
        context.getClass();
        providerInfo.getClass();
        super.attachInfo(context, providerInfo);
        String str = providerInfo.authority;
        str.getClass();
        this.y = t78.B(context, str);
    }

    @Override // android.content.ContentProvider
    public final int delete(Uri uri, String str, String[] strArr) {
        uri.getClass();
        throw new UnsupportedOperationException("This is a read-only provider");
    }

    @Override // android.content.ContentProvider
    public final String getType(Uri uri) {
        uri.getClass();
        yi0 yi0Var = this.y;
        if (yi0Var == null) {
            t73.J("strategy");
            throw null;
        }
        File fileA = yi0Var.a(uri);
        String name = fileA.getName();
        name.getClass();
        int iU0 = m17.u0(name, '.', 0, 6);
        if (iU0 < 0) {
            return "application/octet-stream";
        }
        String name2 = fileA.getName();
        name2.getClass();
        String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(name2.substring(iU0 + 1));
        return mimeTypeFromExtension != null ? mimeTypeFromExtension : "application/octet-stream";
    }

    @Override // android.content.ContentProvider
    public final Uri insert(Uri uri, ContentValues contentValues) {
        uri.getClass();
        throw new UnsupportedOperationException("This is a read-only provider");
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    public final ParcelFileDescriptor openFile(Uri uri, String str) {
        uri.getClass();
        str.getClass();
        if (!"r".equals(str)) {
            p70.s("mode must be \"r\"");
            return null;
        }
        yi0 yi0Var = this.y;
        if (yi0Var != null) {
            return ParcelFileDescriptor.open(yi0Var.a(uri), 268435456);
        }
        t73.J("strategy");
        throw null;
    }

    @Override // android.content.ContentProvider
    public final Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        int i;
        uri.getClass();
        if (strArr == null) {
            strArr = this.x;
        }
        yi0 yi0Var = this.y;
        if (yi0Var == null) {
            t73.J("strategy");
            throw null;
        }
        File fileA = yi0Var.a(uri);
        String[] strArr3 = new String[strArr.length];
        Object[] objArr = new Object[strArr.length];
        int i2 = 0;
        for (String str3 : strArr) {
            if (t73.d(str3, "_display_name")) {
                strArr3[i2] = "_display_name";
                i = i2 + 1;
                objArr[i2] = fileA.getName();
            } else {
                if (t73.d(str3, "_size")) {
                    strArr3[i2] = "_size";
                    i = i2 + 1;
                    objArr[i2] = Long.valueOf(fileA.length());
                }
            }
            i2 = i;
        }
        String[] strArr4 = (String[]) Arrays.copyOf(strArr3, i2);
        Object[] objArrCopyOf = Arrays.copyOf(objArr, i2);
        MatrixCursor matrixCursor = new MatrixCursor(strArr4, 1);
        matrixCursor.addRow(objArrCopyOf);
        return matrixCursor;
    }

    @Override // android.content.ContentProvider
    public final int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        uri.getClass();
        throw new UnsupportedOperationException("This is a read-only provider");
    }
}
