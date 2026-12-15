package defpackage;

import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.webkit.MimeTypeMap;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ma3 extends File implements ol7 {
    public final Uri x;
    public final mu0 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ma3(Uri uri) {
        super(URI.create(uri.toString()));
        uri.getClass();
        this.x = uri;
        this.y = new mu0(this, 2);
    }

    public final ParcelFileDescriptor a(String str) {
        Object z46Var;
        int i;
        try {
            if (str.equals("r")) {
                i = 268435456;
            } else {
                if (!str.equals("w")) {
                    return null;
                }
                i = 738197504;
            }
            z46Var = ParcelFileDescriptor.open(this, i);
        } catch (Throwable th) {
            z46Var = new z46(th);
        }
        return (ParcelFileDescriptor) (z46Var instanceof z46 ? null : z46Var);
    }

    public final Uri b() {
        return this.x;
    }

    public final ol7 c(String str) {
        File file = new File(this, str);
        file.mkdir();
        return new ma3(Uri.fromFile(file));
    }

    public final OutputStream d(boolean z) {
        return new FileOutputStream(this, z);
    }

    public final List e() {
        File[] fileArrListFiles = listFiles();
        if (fileArrListFiles == null) {
            return dr1.x;
        }
        ArrayList arrayList = new ArrayList(fileArrListFiles.length);
        for (File file : fileArrListFiles) {
            file.getClass();
            arrayList.add(new ma3(Uri.fromFile(file)));
        }
        return arrayList;
    }

    public final tn2 f() {
        return this.y;
    }

    public final Uri g(mh mhVar) {
        Uri uriD = b52.d(mhVar.i().getApplication(), this, mhVar.i().getApplication().getPackageName() + ".FileSystemFileProvider");
        uriD.getClass();
        return uriD;
    }

    public final Long getCreationTime() throws IOException {
        if (Build.VERSION.SDK_INT < 26) {
            return null;
        }
        String path = getPath();
        path.getClass();
        Path path2 = Paths.get(path, new String[0]);
        path2.getClass();
        BasicFileAttributes attributes = Files.readAttributes(path2, (Class<BasicFileAttributes>) BasicFileAttributes.class, (LinkOption[]) Arrays.copyOf(new LinkOption[0], 0));
        attributes.getClass();
        int i = yn1.A;
        return Long.valueOf(yn1.d(ak4.D(attributes.creationTime().toMillis(), bo1.A)));
    }

    public final String getFileName() {
        return getName();
    }

    public final String getType() {
        String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(getPath());
        if (fileExtensionFromUrl == null) {
            return null;
        }
        MimeTypeMap singleton = MimeTypeMap.getSingleton();
        String lowerCase = fileExtensionFromUrl.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        return singleton.getMimeTypeFromExtension(lowerCase);
    }

    public final Object h(jg1 jg1Var, f72 f72Var) {
        return f().s(jg1Var, f72Var);
    }

    public final ol7 i(String str, String str2) throws IOException {
        str2.getClass();
        File file = new File(this, str2);
        file.createNewFile();
        return new ma3(Uri.fromFile(file));
    }

    public final boolean j() {
        File[] fileArrListFiles;
        if (isDirectory() && (fileArrListFiles = listFiles()) != null) {
            for (File file : fileArrListFiles) {
                file.getClass();
                k82.K(file);
            }
        }
        return delete();
    }

    public final dj6 k() {
        return new se7(new b82(this, h82.x, null), new w53(5));
    }

    public final /* bridge */ /* synthetic */ Long l() {
        return Long.valueOf(lastModified());
    }

    public final ol7 m() {
        Uri uriFromFile;
        File parentFile = getParentFile();
        if (parentFile == null || (uriFromFile = Uri.fromFile(parentFile)) == null) {
            return null;
        }
        return new ma3(uriFromFile);
    }

    public final InputStream n() {
        return new FileInputStream(this);
    }
}
