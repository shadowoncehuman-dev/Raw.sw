package expo.modules.filesystem;

import android.content.pm.ProviderInfo;
import android.net.Uri;
import android.os.Build;
import android.provider.DocumentsContract;
import com.facebook.react.bridge.ReactApplicationContext;
import defpackage.d37;
import defpackage.dr0;
import defpackage.et0;
import defpackage.ol7;
import expo.modules.kotlin.services.FilePermissionService;
import expo.modules.kotlin.sharedobjects.SharedObject;
import java.io.File;
import java.io.IOException;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lexpo/modules/filesystem/FileSystemPath;", "Lexpo/modules/kotlin/sharedobjects/SharedObject;", "expo-file-system_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class FileSystemPath extends SharedObject {
    public ol7 A;
    public Uri z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileSystemPath(Uri uri) {
        super(null);
        uri.getClass();
        this.z = uri;
    }

    public final boolean D0(s42 s42Var) {
        s42Var.getClass();
        if (q23.y(this.z)) {
            try {
                File fileJ0 = J0();
                if (fileJ0 == null) {
                    return true;
                }
                String path = fileJ0.getPath();
                path.getClass();
                return E0(path, s42Var);
            } catch (IOException unused) {
                return false;
            }
        }
        Uri uri = this.z;
        uri.getClass();
        if (t73.d(uri.getScheme(), "asset")) {
            return true;
        }
        String path2 = I0().getPath();
        path2.getClass();
        return E0(path2, s42Var);
    }

    public final boolean E0(String str, s42 s42Var) {
        EnumSet enumSetNoneOf;
        ReactApplicationContext reactApplicationContextF;
        mh mhVarU0 = u0();
        if (mhVarU0 != null) {
            mhVarU0.e();
            mh mhVarU1 = u0();
            if (mhVarU1 == null || (reactApplicationContextF = mhVarU1.b.f()) == null) {
                of7.o();
                return false;
            }
            enumSetNoneOf = FilePermissionService.d(reactApplicationContextF, str);
        } else {
            enumSetNoneOf = EnumSet.noneOf(s42.class);
        }
        return enumSetNoneOf.contains(s42Var);
    }

    public final Object F0(FileSystemPath fileSystemPath, RelocationOptions relocationOptions, i47 i47Var) {
        N0();
        fileSystemPath.N0();
        M0(s42.x);
        fileSystemPath.M0(s42.y);
        ra1 ra1Var = xj1.a;
        Object objF = qj8.F(m91.x, new f72(this, fileSystemPath, relocationOptions, null, 0), i47Var);
        return objF == ov0.x ? objF : Unit.INSTANCE;
    }

    public final void G0() throws cl7 {
        M0(s42.y);
        if (!H0().exists()) {
            throw new cl7(pa3.j("uri '", "' does not exist", H0().b()));
        }
        if (H0().isDirectory()) {
            if (!H0().j()) {
                throw new cl7(pa3.j("failed to delete '", "'", H0().b()));
            }
        } else if (!H0().delete()) {
            throw new cl7(pa3.j("failed to delete '", "'", H0().b()));
        }
    }

    public final ol7 H0() {
        ReactApplicationContext reactApplicationContextF;
        ol7 slVar;
        ol7 ol7Var = this.A;
        if (t73.d(ol7Var != null ? ol7Var.b() : null, this.z)) {
            return ol7Var;
        }
        mh mhVarU0 = u0();
        if (mhVarU0 == null || (reactApplicationContextF = mhVarU0.b.f()) == null) {
            of7.o();
            return null;
        }
        Uri uri = this.z;
        uri.getClass();
        if (q23.y(uri) && (DocumentsContract.isDocumentUri(reactApplicationContextF, uri) || DocumentsContract.isTreeUri(uri))) {
            slVar = new u76(reactApplicationContextF, this.z);
        } else {
            boolean zY = q23.y(this.z);
            Uri uri2 = this.z;
            if (zY) {
                slVar = new et0(reactApplicationContextF, uri2);
            } else {
                uri2.getClass();
                slVar = t73.d(uri2.getScheme(), "asset") ? new sl(reactApplicationContextF, this.z) : new ma3(this.z);
            }
        }
        this.A = slVar;
        return slVar;
    }

    public final File I0() throws Exception {
        if (q23.y(this.z)) {
            throw new Exception(d37.j(this.z, "This method cannot be used with content URIs: "));
        }
        Object objH0 = H0();
        objH0.getClass();
        return (File) objH0;
    }

    public final File J0() {
        ReactApplicationContext reactApplicationContextF;
        String authority;
        String strH0;
        ProviderInfo providerInfoResolveContentProvider;
        Object next;
        boolean zD;
        mh mhVarU0 = u0();
        if (mhVarU0 == null || (reactApplicationContextF = mhVarU0.b.f()) == null || (authority = this.z.getAuthority()) == null || (providerInfoResolveContentProvider = reactApplicationContextF.getPackageManager().resolveContentProvider((strH0 = m17.H0(authority, '@')), 0)) == null || !t73.d(providerInfoResolveContentProvider.packageName, reactApplicationContextF.getPackageName())) {
            return null;
        }
        List<String> pathSegments = this.z.getPathSegments();
        if (pathSegments.size() < 2) {
            return null;
        }
        String str = (String) gl0.B0(pathSegments);
        on1 on1Var = new on1(new a92(new se7(new cl(1, hl0.T(new File[]{reactApplicationContextF.getFilesDir(), reactApplicationContextF.getCacheDir()})), new tw0(gl0.H0(gl0.x0(1, pathSegments), "/", null, null, null, 62), 2)), true, new ul(24)));
        do {
            if (!on1Var.hasNext()) {
                next = null;
                break;
            }
            next = on1Var.next();
            File file = (File) ((Pair) next).y;
            file.getClass();
            str.getClass();
            try {
                List<String> pathSegments2 = b52.d(reactApplicationContextF, file, strH0).getPathSegments();
                pathSegments2.getClass();
                zD = t73.d(gl0.D0(pathSegments2), str);
            } catch (IllegalArgumentException unused) {
                zD = false;
            }
        } while (!zD);
        Pair pair = (Pair) next;
        if (pair != null) {
            return (File) pair.y;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public final Object K0(FileSystemPath fileSystemPath, RelocationOptions relocationOptions, tt0 tt0Var) {
        g72 g72Var;
        FileSystemPath fileSystemPath2;
        if (tt0Var instanceof g72) {
            g72Var = (g72) tt0Var;
            int i = g72Var.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                g72Var.z = i - Integer.MIN_VALUE;
            } else {
                g72Var = new g72(this, tt0Var);
            }
        } else {
            g72Var = new g72(this, tt0Var);
        }
        Object objF = g72Var.x;
        int i2 = g72Var.z;
        if (i2 == 0) {
            tn2.C(objF);
            N0();
            fileSystemPath.N0();
            s42 s42Var = s42.y;
            M0(s42Var);
            fileSystemPath.M0(s42Var);
            ra1 ra1Var = xj1.a;
            m91 m91Var = m91.x;
            fileSystemPath2 = this;
            f72 f72Var = new f72(fileSystemPath2, fileSystemPath, relocationOptions, null, 1);
            g72Var.z = 1;
            objF = qj8.F(m91Var, f72Var, g72Var);
            ov0 ov0Var = ov0.x;
            if (objF == ov0Var) {
                return ov0Var;
            }
        } else {
            if (i2 != 1) {
                a66.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            tn2.C(objF);
            fileSystemPath2 = this;
        }
        fileSystemPath2.z = (Uri) objF;
        return Unit.INSTANCE;
    }

    public final void L0(String str) throws IOException, bl7 {
        str.getClass();
        N0();
        M0(s42.y);
        q23.N(str);
        File parentFile = I0().getParentFile();
        if (parentFile == null) {
            throw new bl7("parent directory does not exist");
        }
        String canonicalPath = parentFile.getCanonicalPath();
        File file = new File(parentFile, str);
        File parentFile2 = file.getCanonicalFile().getParentFile();
        if (!t73.d(parentFile2 != null ? parentFile2.getCanonicalPath() : null, canonicalPath)) {
            throw new bl7("child path escapes parent directory");
        }
        if (Build.VERSION.SDK_INT >= 26) {
            Path path = I0().toPath();
            path.getClass();
            Path path2 = file.toPath();
            path2.getClass();
            Files.move(path, path2, (CopyOption[]) Arrays.copyOf(new CopyOption[0], 0)).getClass();
        } else {
            k82.J(I0(), file, false, 6);
            I0().delete();
        }
        String string = this.z.toString();
        string.getClass();
        String string2 = Uri.parse(string.substring(0, m17.u0(m17.P0(string, new char[]{'/'}), '/', 0, 6) + 1)).buildUpon().appendPath(str).build().toString();
        string2.getClass();
        if (this instanceof FileSystemDirectory) {
            string2 = string2.concat("/");
        }
        Uri uri = Uri.parse(string2);
        uri.getClass();
        this.z = uri;
    }

    public final void M0(s42 s42Var) {
        s42Var.getClass();
        if (!D0(s42Var)) {
            throw new j83(dr0.j("Missing '", s42Var.name(), "' permission for accessing the file."), null);
        }
    }

    public abstract void N0();
}
