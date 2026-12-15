package defpackage;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.webkit.MimeTypeMap;
import com.facebook.react.bridge.ReactApplicationContext;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class et0 implements ol7 {
    public final ReactApplicationContext x;
    public final Uri y;
    public final mu0 z;

    public et0(ReactApplicationContext reactApplicationContext, Uri uri) {
        uri.getClass();
        this.x = reactApplicationContext;
        this.y = uri;
        this.z = new mu0(this, 1);
    }

    @Override // defpackage.ol7
    public final ParcelFileDescriptor a(String str) {
        Object z46Var;
        try {
            z46Var = this.x.getContentResolver().openFileDescriptor(this.y, str);
        } catch (Throwable th) {
            z46Var = new z46(th);
        }
        if (z46Var instanceof z46) {
            z46Var = null;
        }
        return (ParcelFileDescriptor) z46Var;
    }

    @Override // defpackage.ol7
    public final Uri b() {
        return this.y;
    }

    @Override // defpackage.ol7
    public final ol7 c(String str) {
        throw new UnsupportedOperationException(d37.j(this.y, "Cannot create directories in generic content provider: "));
    }

    @Override // defpackage.ol7
    public final OutputStream d(boolean z) throws FileNotFoundException, tv1 {
        ContentResolver contentResolver = this.x.getContentResolver();
        Uri uri = this.y;
        OutputStream outputStreamOpenOutputStream = contentResolver.openOutputStream(uri);
        if (outputStreamOpenOutputStream != null) {
            return outputStreamOpenOutputStream;
        }
        throw new tv1(d37.j(uri, "Unable to open output stream for URI: "), null);
    }

    @Override // defpackage.ol7
    public final boolean delete() {
        throw new UnsupportedOperationException(d37.j(this.y, "Cannot delete from generic content provider: "));
    }

    @Override // defpackage.ol7
    public final List e() {
        return dr1.x;
    }

    @Override // defpackage.ol7
    public final boolean exists() {
        Object z46Var;
        try {
            InputStream inputStreamOpenInputStream = this.x.getContentResolver().openInputStream(this.y);
            if (inputStreamOpenInputStream != null) {
                try {
                    z46Var = Boolean.TRUE;
                    inputStreamOpenInputStream.close();
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        qj8.f(inputStreamOpenInputStream, th);
                        throw th2;
                    }
                }
            } else {
                z46Var = null;
            }
        } catch (Throwable th3) {
            z46Var = new z46(th3);
        }
        Boolean bool = (Boolean) (z46Var instanceof z46 ? null : z46Var);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @Override // defpackage.ol7
    public final tn2 f() {
        return this.z;
    }

    @Override // defpackage.ol7
    public final Uri g(mh mhVar) {
        return this.y;
    }

    @Override // defpackage.ol7
    public final Long getCreationTime() {
        return null;
    }

    @Override // defpackage.ol7
    public final String getFileName() {
        String strM = m("_display_name");
        return strM == null ? this.y.getLastPathSegment() : strM;
    }

    @Override // defpackage.ol7
    public final String getType() {
        ContentResolver contentResolver = this.x.getContentResolver();
        Uri uri = this.y;
        String type = contentResolver.getType(uri);
        if (type != null) {
            return type;
        }
        String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(uri.toString());
        if (fileExtensionFromUrl == null || fileExtensionFromUrl.length() == 0) {
            fileExtensionFromUrl = null;
        }
        if (fileExtensionFromUrl == null) {
            return null;
        }
        MimeTypeMap singleton = MimeTypeMap.getSingleton();
        String lowerCase = fileExtensionFromUrl.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        return singleton.getMimeTypeFromExtension(lowerCase);
    }

    @Override // defpackage.ol7
    public final Object h(jg1 jg1Var, f72 f72Var) {
        f().s(jg1Var, f72Var);
        throw null;
    }

    @Override // defpackage.ol7
    public final ol7 i(String str, String str2) {
        str2.getClass();
        throw new UnsupportedOperationException(d37.j(this.y, "Cannot create files in generic content provider: "));
    }

    @Override // defpackage.ol7
    public final boolean isDirectory() {
        return false;
    }

    @Override // defpackage.ol7
    public final boolean isFile() {
        return exists();
    }

    @Override // defpackage.ol7
    public final boolean j() {
        throw new UnsupportedOperationException(d37.j(this.y, "Cannot delete from generic content provider: "));
    }

    @Override // defpackage.ol7
    public final dj6 k() {
        return new cl(5, this);
    }

    @Override // defpackage.ol7
    public final Long l() {
        return null;
    }

    @Override // defpackage.ol7
    public final long length() {
        Object z46Var;
        Long lZ;
        String strM = m("_size");
        if (strM != null && (lZ = t17.Z(strM)) != null) {
            return lZ.longValue();
        }
        try {
            InputStream inputStreamN = n();
            try {
                byte[] bArr = new byte[8192];
                long j = 0;
                while (true) {
                    int i = inputStreamN.read(bArr);
                    if (i == -1) {
                        break;
                    }
                    j += (long) i;
                }
                inputStreamN.close();
                z46Var = Long.valueOf(j);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    qj8.f(inputStreamN, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            z46Var = new z46(th3);
        }
        if (z46Var instanceof z46) {
            z46Var = null;
        }
        Long l = (Long) z46Var;
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003b */
    public final String m(String str) {
        Object z46Var;
        try {
            Cursor cursorQuery = this.x.getContentResolver().query(this.y, new String[]{str}, null, null, null);
            if (cursorQuery != null) {
                try {
                    Cursor cursor = cursorQuery.moveToFirst() ? cursorQuery : null;
                    if (cursor != null) {
                        int columnIndex = cursor.getColumnIndex(str);
                        Integer numValueOf = Integer.valueOf(columnIndex);
                        if (columnIndex < 0) {
                            numValueOf = null;
                        }
                        if (numValueOf != null) {
                            z46Var = cursor.getString(numValueOf.intValue());
                        } else {
                            z46Var = null;
                        }
                    } else {
                        z46Var = null;
                    }
                    cursorQuery.close();
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        qj8.f(cursorQuery, th);
                        throw th2;
                    }
                }
            } else {
                z46Var = null;
            }
        } catch (Throwable th3) {
            z46Var = new z46(th3);
        }
        return (String) (z46Var instanceof z46 ? null : z46Var);
    }

    @Override // defpackage.ol7
    public final InputStream n() throws FileNotFoundException, tv1 {
        ContentResolver contentResolver = this.x.getContentResolver();
        Uri uri = this.y;
        InputStream inputStreamOpenInputStream = contentResolver.openInputStream(uri);
        if (inputStreamOpenInputStream != null) {
            return inputStreamOpenInputStream;
        }
        throw new tv1(d37.j(uri, "Unable to open input stream for URI: "), null);
    }
}
