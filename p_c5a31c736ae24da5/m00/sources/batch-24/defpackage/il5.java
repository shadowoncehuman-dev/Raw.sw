package defpackage;

import android.util.Log;
import com.facebook.react.bridge.GuardedAsyncTask;
import com.facebook.react.bridge.ReactApplicationContext;
import fr.greweb.reactnativeviewshot.NativeRNViewShotSpec;
import java.io.File;
import java.io.FilenameFilter;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class il5 extends GuardedAsyncTask implements FilenameFilter {
    public final File a;
    public final File b;

    public il5(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.a = reactApplicationContext.getCacheDir();
        this.b = reactApplicationContext.getExternalCacheDir();
    }

    public final void a(File file) {
        File[] fileArrListFiles = file.listFiles(this);
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                if (file2.delete()) {
                    Log.d(NativeRNViewShotSpec.NAME, "deleted file: " + file2.getAbsolutePath());
                }
            }
        }
    }

    @Override // java.io.FilenameFilter
    public final boolean accept(File file, String str) {
        return str.startsWith("ReactNative-snapshot-image");
    }

    public final void doInBackgroundGuarded(Object[] objArr) {
        File file = this.a;
        if (file != null) {
            a(file);
        }
        File file2 = this.b;
        if (file2 != null) {
            a(file2);
        }
    }
}
