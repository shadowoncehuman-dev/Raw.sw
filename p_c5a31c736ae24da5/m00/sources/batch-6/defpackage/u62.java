package defpackage;

import android.net.Uri;
import expo.modules.filesystem.DownloadOptions;
import expo.modules.filesystem.FilePreviewOptions;
import expo.modules.filesystem.FileSystemDownloadTask;
import expo.modules.filesystem.FileSystemFile;
import expo.modules.filesystem.FileSystemPath;
import expo.modules.filesystem.FileSystemUploadTask;
import expo.modules.filesystem.FileSystemWatcher;
import expo.modules.filesystem.PickFileOptions;
import expo.modules.filesystem.RelocationOptions;
import expo.modules.filesystem.WriteOptions;
import expo.modules.kotlin.jni.NativeArrayBuffer;
import expo.modules.kotlin.types.Either;
import java.net.URI;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class u62 implements pj2 {
    public final /* synthetic */ int x;
    public static final u62 y = new u62(0);
    public static final u62 z = new u62(1);
    public static final u62 A = new u62(2);
    public static final u62 B = new u62(3);
    public static final u62 C = new u62(4);
    public static final u62 D = new u62(5);
    public static final u62 E = new u62(6);
    public static final u62 F = new u62(7);
    public static final u62 G = new u62(8);
    public static final u62 H = new u62(9);
    public static final u62 I = new u62(10);
    public static final u62 J = new u62(11);
    public static final u62 K = new u62(12);
    public static final u62 L = new u62(13);
    public static final u62 M = new u62(14);
    public static final u62 N = new u62(15);
    public static final u62 O = new u62(16);
    public static final u62 P = new u62(17);
    public static final u62 Q = new u62(18);
    public static final u62 R = new u62(19);
    public static final u62 S = new u62(20);
    public static final u62 T = new u62(21);
    public static final u62 U = new u62(22);
    public static final u62 V = new u62(23);
    public static final u62 W = new u62(24);
    public static final u62 X = new u62(25);
    public static final u62 Y = new u62(26);
    public static final u62 Z = new u62(27);
    public static final u62 a0 = new u62(28);
    public static final u62 b0 = new u62(29);

    public /* synthetic */ u62(int i) {
        this.x = i;
    }

    public final Object invoke() {
        switch (this.x) {
            case 0:
                return iz5.d(FileSystemUploadTask.class);
            case 1:
                return iz5.d(FileSystemDownloadTask.class);
            case 2:
                return iz5.d(FileSystemWatcher.class);
            case 3:
                return iz5.d(URI.class);
            case 4:
                return iz5.d(FileSystemPath.class);
            case 5:
                return iz5.b(DownloadOptions.class);
            case 6:
                return iz5.b(String.class);
            case 7:
                return iz5.b(Uri.class);
            case 8:
                return iz5.b(PickFileOptions.class);
            case 9:
                return iz5.d(String.class);
            case 10:
                return iz5.d(URI.class);
            case 11:
                return iz5.d(FileSystemFile.class);
            case 12:
                return iz5.b(FilePreviewOptions.class);
            case 13:
                return iz5.d(FileSystemFile.class);
            case 14:
                return iz5.b(FilePreviewOptions.class);
            case 15:
                return iz5.d(Uri.class);
            case 16:
                return iz5.d(FileSystemFile.class);
            case 17:
                return iz5.d(String.class);
            case 18:
                return iz5.d(FileSystemFile.class);
            case 19:
                return iz5.d(FileSystemPath.class);
            case 20:
                return iz5.b(RelocationOptions.class);
            case 21:
                return iz5.d(FileSystemFile.class);
            case 22:
                return iz5.d(FileSystemPath.class);
            case 23:
                return iz5.d(FileSystemFile.class);
            case 24:
                return iz5.b(RelocationOptions.class);
            case 25:
                lk3 lk3Var = lk3.c;
                return iz5.f(Either.class, ek8.s(iz5.d(String.class)), ek8.s(iz5.d(NativeArrayBuffer.class)));
            case 26:
                return iz5.b(WriteOptions.class);
            case 27:
                return iz5.d(FileSystemFile.class);
            case 28:
                return iz5.d(FileSystemFile.class);
            default:
                return iz5.d(FileSystemFile.class);
        }
    }
}
