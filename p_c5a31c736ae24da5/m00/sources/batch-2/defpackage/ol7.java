package defpackage;

import android.net.Uri;
import android.os.ParcelFileDescriptor;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public interface ol7 {
    ParcelFileDescriptor a(String str);

    Uri b();

    ol7 c(String str);

    OutputStream d(boolean z);

    boolean delete();

    List e();

    boolean exists();

    tn2 f();

    Uri g(mh mhVar);

    Long getCreationTime();

    String getFileName();

    String getType();

    Object h(jg1 jg1Var, f72 f72Var);

    ol7 i(String str, String str2);

    boolean isDirectory();

    boolean isFile();

    boolean j();

    dj6 k();

    Long l();

    long length();

    InputStream n();
}
