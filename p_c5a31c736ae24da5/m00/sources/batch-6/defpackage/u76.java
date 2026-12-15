package defpackage;

import android.content.ContentResolver;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import com.facebook.react.bridge.ReactApplicationContext;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class u76 implements ol7 {
    public final ReactApplicationContext x;
    public final Uri y;
    public final nu0 z;

    public u76(ReactApplicationContext reactApplicationContext, Uri uri) {
        uri.getClass();
        this.x = reactApplicationContext;
        this.y = uri;
        this.z = new nu0(this, reactApplicationContext);
    }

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

    public final Uri b() {
        return this.y;
    }

    public final ol7 c(String str) {
        Uri uriO0;
        ko8 ko8VarC0 = o().C0(str);
        if (ko8VarC0 == null || (uriO0 = ko8VarC0.O0()) == null) {
            return null;
        }
        return new u76(this.x, uriO0);
    }

    public final OutputStream d(boolean z) throws FileNotFoundException {
        String str = z ? "wa" : "w";
        ContentResolver contentResolver = this.x.getContentResolver();
        Uri uri = this.y;
        OutputStream outputStreamOpenOutputStream = contentResolver.openOutputStream(uri, str);
        if (outputStreamOpenOutputStream != null) {
            return outputStreamOpenOutputStream;
        }
        a66.m(d37.j(uri, "Unable to open output stream for URI: "));
        return null;
    }

    public final boolean delete() {
        return o().E0();
    }

    public final List e() {
        ko8[] ko8VarArrU0 = o().U0();
        if (ko8VarArrU0 == null) {
            return dr1.x;
        }
        ArrayList arrayList = new ArrayList(ko8VarArrU0.length);
        for (ko8 ko8Var : ko8VarArrU0) {
            Uri uriO0 = ko8Var.O0();
            uriO0.getClass();
            arrayList.add(new u76(this.x, uriO0));
        }
        return arrayList;
    }

    public final boolean exists() {
        return o().F0();
    }

    public final tn2 f() {
        return this.z;
    }

    public final Uri g(mh mhVar) {
        return this.y;
    }

    public final Long getCreationTime() {
        return null;
    }

    public final String getFileName() {
        return o().L0();
    }

    public final String getType() {
        return o().N0();
    }

    public final Object h(jg1 jg1Var, f72 f72Var) {
        return f().s(jg1Var, f72Var);
    }

    public final ol7 i(String str, String str2) {
        Uri uriO0;
        str2.getClass();
        ko8 ko8VarD0 = o().D0(str, str2);
        if (ko8VarD0 == null || (uriO0 = ko8VarD0.O0()) == null) {
            return null;
        }
        return new u76(this.x, uriO0);
    }

    public final boolean isDirectory() {
        return o().P0();
    }

    public final boolean isFile() {
        return o().Q0();
    }

    public final boolean j() {
        return qx4.k(o());
    }

    public final dj6 k() {
        return new cl(3, new rl(this, null, 1));
    }

    public final Long l() {
        return Long.valueOf(o().S0());
    }

    public final long length() {
        return o().T0();
    }

    public final u76 m(String str) {
        ko8 ko8Var;
        ko8[] ko8VarArrU0 = o().U0();
        int length = ko8VarArrU0.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                ko8Var = null;
                break;
            }
            ko8Var = ko8VarArrU0[i];
            if (str.equals(ko8Var.L0())) {
                break;
            }
            i++;
        }
        if (ko8Var == null) {
            return null;
        }
        Uri uriO0 = ko8Var.O0();
        uriO0.getClass();
        return new u76(this.x, uriO0);
    }

    public final InputStream n() throws FileNotFoundException {
        ContentResolver contentResolver = this.x.getContentResolver();
        Uri uri = this.y;
        InputStream inputStreamOpenInputStream = contentResolver.openInputStream(uri);
        if (inputStreamOpenInputStream != null) {
            return inputStreamOpenInputStream;
        }
        a66.m(d37.j(uri, "Unable to open input stream for URI: "));
        return null;
    }

    public final ko8 o() {
        Uri uri = this.y;
        List<String> pathSegments = uri.getPathSegments();
        pathSegments.getClass();
        String str = (String) gl0.E0(0, pathSegments);
        if (str == null) {
            str = "tree";
        }
        boolean zEquals = str.equals("document");
        ReactApplicationContext reactApplicationContext = this.x;
        if (!zEquals) {
            return ko8.I0(reactApplicationContext, uri);
        }
        gq6 gq6Var = new gq6(null);
        gq6Var.A = reactApplicationContext;
        gq6Var.B = uri;
        return gq6Var;
    }
}
