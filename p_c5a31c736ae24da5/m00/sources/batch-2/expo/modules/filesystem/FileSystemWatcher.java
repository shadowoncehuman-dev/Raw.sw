package expo.modules.filesystem;

import android.net.Uri;
import android.os.FileObserver;
import com.facebook.react.bridge.ReactApplicationContext;
import defpackage.dr0;
import expo.modules.kotlin.services.FilePermissionService;
import expo.modules.kotlin.sharedobjects.SharedObject;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006¨\u0006\u0007"}, d2 = {"Lexpo/modules/filesystem/FileSystemWatcher;", "Lexpo/modules/kotlin/sharedobjects/SharedObject;", "o72", "p72", "n72", "q72", "u53", "expo-file-system_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FileSystemWatcher extends SharedObject {
    public final File A;
    public final Uri B;
    public final long C;
    public final boolean D;
    public final Object E;
    public FileObserver F;
    public ny6 G;
    public final LinkedHashMap H;
    public final ArrayList I;
    public final nt0 z;

    /* JADX WARN: Illegal instructions before constructor call */
    public FileSystemWatcher(mh mhVar, Uri uri, WatchOptions watchOptions) throws q08, s08, r08, t08 {
        long jD;
        mhVar.getClass();
        uri.getClass();
        r04 r04Var = mhVar.b;
        super(r04Var);
        this.z = mhVar.f;
        if (watchOptions != null) {
            long debounce = watchOptions.getDebounce();
            int i = yn1.A;
            jD = ak4.D(debounce, bo1.A);
        } else {
            jD = t72.a;
        }
        this.C = jD;
        this.E = new Object();
        this.H = new LinkedHashMap();
        this.I = new ArrayList();
        if (!t73.d(uri.getScheme(), "file")) {
            String string = uri.toString();
            string.getClass();
            throw new t08("Cannot watch path '" + string + "'. Only local file:// paths are supported.", null);
        }
        String path = uri.getPath();
        if (path == null) {
            String string2 = uri.toString();
            string2.getClass();
            throw new s08("Cannot start watching path '" + string2 + "'", null);
        }
        File file = new File(path);
        this.A = file;
        if (!file.exists()) {
            throw new q08(dr0.j("Path does not exist: '", path, "'"), null);
        }
        if (!file.canRead()) {
            throw new r08(path);
        }
        ReactApplicationContext reactApplicationContextF = r04Var.f();
        if (reactApplicationContextF == null) {
            of7.o();
            throw null;
        }
        mhVar.e();
        String path2 = file.getPath();
        path2.getClass();
        if (!FilePermissionService.d(reactApplicationContextF, path2).contains(s42.x)) {
            throw new r08(path);
        }
        this.B = Uri.fromFile(file);
        this.D = file.isDirectory();
    }

    public static final void D0(FileSystemWatcher fileSystemWatcher, int i, String str) {
        q72 q72Var = new q72(i, str);
        if (i == 0) {
            return;
        }
        if (u53.h(i, 1024) || u53.h(i, 2048)) {
            WatchEventType watchEventType = u53.h(i, 1024) ? WatchEventType.DELETED : WatchEventType.RENAMED;
            String string = fileSystemWatcher.B.toString();
            string.getClass();
            fileSystemWatcher.m0("change", new WatchEventPayload(watchEventType, string, fileSystemWatcher.D, i, null, null));
            fileSystemWatcher.G0();
            return;
        }
        File file = fileSystemWatcher.A;
        boolean zIsDirectory = fileSystemWatcher.D;
        file.getClass();
        if (u53.h(i, 1073741824)) {
            zIsDirectory = true;
        } else if (str != null) {
            zIsDirectory = new File(file, str).isDirectory();
        }
        synchronized (fileSystemWatcher.E) {
            try {
                if (u53.h(i, 64) && str != null) {
                    fileSystemWatcher.I.add(new p72(str, zIsDirectory));
                }
                LinkedHashMap linkedHashMap = fileSystemWatcher.H;
                Object arrayList = linkedHashMap.get(str);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(str, arrayList);
                }
                ((List) arrayList).add(new o72(q72Var, zIsDirectory));
                ny6 ny6Var = fileSystemWatcher.G;
                if (ny6Var != null) {
                    ny6Var.i(null);
                }
                fileSystemWatcher.G = qj8.q(fileSystemWatcher.z, null, null, new z7(6, null, fileSystemWatcher), 3);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static int F0(String str, ArrayList arrayList) {
        Object next;
        Iterator it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!t73.d(((n72) next).a, str));
        n72 n72Var = (n72) next;
        if (n72Var != null) {
            return n72Var.b;
        }
        return 0;
    }

    public final String E0(String str) {
        if (str == null) {
            String string = this.B.toString();
            string.getClass();
            return string;
        }
        String string2 = Uri.fromFile(new File(this.A, str)).toString();
        string2.getClass();
        return string2;
    }

    public final void G0() {
        FileObserver fileObserver = this.F;
        if (fileObserver != null) {
            fileObserver.stopWatching();
        }
        this.F = null;
        synchronized (this.E) {
            try {
                ny6 ny6Var = this.G;
                if (ny6Var != null) {
                    ny6Var.i(null);
                }
                this.G = null;
                this.H.clear();
                this.I.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
