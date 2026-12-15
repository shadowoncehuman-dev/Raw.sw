package defpackage;

import android.os.FileObserver;
import expo.modules.filesystem.FileSystemWatcher;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class r72 extends FileObserver {
    public final /* synthetic */ FileSystemWatcher a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r72(File file, FileSystemWatcher fileSystemWatcher) {
        super(file, 4034);
        this.a = fileSystemWatcher;
    }

    @Override // android.os.FileObserver
    public final void onEvent(int i, String str) {
        FileSystemWatcher.D0(this.a, i, str);
    }
}
