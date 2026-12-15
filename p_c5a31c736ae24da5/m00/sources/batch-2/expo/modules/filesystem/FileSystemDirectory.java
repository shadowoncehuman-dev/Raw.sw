package expo.modules.filesystem;

import android.net.Uri;
import defpackage.ol7;
import java.io.File;
import java.io.IOException;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lexpo/modules/filesystem/FileSystemDirectory;", "Lexpo/modules/filesystem/FileSystemPath;", "expo-file-system_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FileSystemDirectory extends FileSystemPath {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileSystemDirectory(Uri uri) {
        super(uri);
        uri.getClass();
    }

    @Override // expo.modules.filesystem.FileSystemPath
    public final void N0() throws s83 {
        if (H0().exists() && !H0().isDirectory()) {
            throw new s83("A file with the same name already exists in the folder location", null);
        }
    }

    public final long O0() throws s83 {
        M0(s42.x);
        N0();
        long length = 0;
        for (ol7 ol7Var : new a92(H0().k(), true, new ul(23))) {
            ol7Var.getClass();
            length += ol7Var.length();
        }
        return length;
    }

    public final void P0(String str) throws IOException, bl7 {
        q23.N(str);
        if (q23.y(this.z)) {
            return;
        }
        Uri uri = this.z;
        uri.getClass();
        if (t73.d(uri.getScheme(), "asset")) {
            return;
        }
        File canonicalFile = I0().getCanonicalFile();
        File parentFile = new File(canonicalFile, str).getCanonicalFile().getParentFile();
        if (!t73.d(parentFile != null ? parentFile.getCanonicalPath() : null, canonicalFile.getCanonicalPath())) {
            throw new bl7("child path escapes parent directory");
        }
    }
}
