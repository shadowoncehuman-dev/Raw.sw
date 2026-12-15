package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class r94 implements i21 {
    public static final String[] A = {"_data"};
    public final /* synthetic */ int x;
    public final Object y;
    public Object z;

    public /* synthetic */ r94(Object obj, int i, Object obj2) {
        this.x = i;
        this.y = obj;
        this.z = obj2;
    }

    public final Class b() {
        switch (this.x) {
            case 0:
                return File.class;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                return ((x70) this.z).b();
            case 2:
            default:
                return InputStream.class;
        }
    }

    public final void c() {
        switch (this.x) {
            case 0:
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                break;
            case 2:
                try {
                    ((ByteArrayInputStream) this.z).close();
                } catch (IOException unused) {
                    return;
                }
                break;
            default:
                try {
                    FileInputStream fileInputStream = (FileInputStream) this.z;
                    if (fileInputStream != null) {
                        fileInputStream.close();
                    }
                    break;
                } catch (Exception unused2) {
                }
                this.z = null;
                break;
        }
    }

    public final void cancel() {
        int i = this.x;
    }

    public final void d(ib5 ib5Var, h21 h21Var) {
        int i = this.x;
        Object obj = this.y;
        switch (i) {
            case 0:
                Cursor cursorQuery = ((Context) obj).getContentResolver().query((Uri) this.z, A, null, null, null);
                String string = null;
                if (cursorQuery != null) {
                    try {
                        string = cursorQuery.moveToFirst() ? cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data")) : null;
                        cursorQuery.close();
                    } catch (Throwable th) {
                        cursorQuery.close();
                        throw th;
                    }
                    break;
                }
                if (!TextUtils.isEmpty(string)) {
                    h21Var.s(new File(string));
                    return;
                }
                h21Var.e(new FileNotFoundException("Failed to find file path for: " + ((Uri) this.z)));
                return;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                h21Var.s(((x70) this.z).x((byte[]) obj));
                return;
            case 2:
                try {
                    ByteArrayInputStream byteArrayInputStreamL = s9.L((String) obj);
                    this.z = byteArrayInputStreamL;
                    h21Var.s(byteArrayInputStreamL);
                    return;
                } catch (IllegalArgumentException e) {
                    h21Var.e(e);
                    return;
                }
            default:
                ib5Var.getClass();
                try {
                    FileInputStream fileInputStream = new FileInputStream((File) obj);
                    this.z = fileInputStream;
                    h21Var.s(fileInputStream);
                    return;
                } catch (Exception e2) {
                    h21Var.e(e2);
                    return;
                }
        }
    }

    public final u21 f() {
        int i = this.x;
        return u21.x;
    }

    public r94(File file) {
        this.x = 3;
        this.y = file;
    }

    public r94(String str, s9 s9Var) {
        this.x = 2;
        this.y = str;
    }

    private final void a() {
    }

    private final void e() {
    }

    private final void g() {
    }

    private final void h() {
    }

    private final void i() {
    }

    private final void j() {
    }
}
