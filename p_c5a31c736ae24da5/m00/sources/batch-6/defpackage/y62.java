package defpackage;

import expo.modules.filesystem.CreateOptions;
import expo.modules.filesystem.FileMode;
import expo.modules.filesystem.FileSystemFile;
import expo.modules.filesystem.FileSystemFileHandle;
import expo.modules.filesystem.FileSystemPath;
import expo.modules.filesystem.InfoOptions;
import expo.modules.filesystem.RelocationOptions;
import expo.modules.filesystem.WriteOptions;
import expo.modules.kotlin.jni.NativeArrayBuffer;
import expo.modules.kotlin.types.Either;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class y62 implements pj2 {
    public final /* synthetic */ int x;
    public static final y62 y = new y62(0);
    public static final y62 z = new y62(1);
    public static final y62 A = new y62(2);
    public static final y62 B = new y62(3);
    public static final y62 C = new y62(4);
    public static final y62 D = new y62(5);
    public static final y62 E = new y62(6);
    public static final y62 F = new y62(7);
    public static final y62 G = new y62(8);
    public static final y62 H = new y62(9);
    public static final y62 I = new y62(10);
    public static final y62 J = new y62(11);
    public static final y62 K = new y62(12);
    public static final y62 L = new y62(13);
    public static final y62 M = new y62(14);
    public static final y62 N = new y62(15);
    public static final y62 O = new y62(16);
    public static final y62 P = new y62(17);
    public static final y62 Q = new y62(18);
    public static final y62 R = new y62(19);
    public static final y62 S = new y62(20);
    public static final y62 T = new y62(21);
    public static final y62 U = new y62(22);
    public static final y62 V = new y62(23);
    public static final y62 W = new y62(24);
    public static final y62 X = new y62(25);
    public static final y62 Y = new y62(26);
    public static final y62 Z = new y62(27);
    public static final y62 a0 = new y62(28);
    public static final y62 b0 = new y62(29);

    public /* synthetic */ y62(int i) {
        this.x = i;
    }

    public final Object invoke() {
        int i = this.x;
        Class cls = Long.TYPE;
        switch (i) {
            case 0:
                return iz5.b(WriteOptions.class);
            case 1:
                return iz5.d(FileSystemFile.class);
            case 2:
                return iz5.d(FileSystemFile.class);
            case 3:
                return iz5.d(FileSystemFile.class);
            case 4:
                return iz5.d(FileSystemFile.class);
            case 5:
                return iz5.b(InfoOptions.class);
            case 6:
                return iz5.d(FileSystemFile.class);
            case 7:
                return iz5.d(FileSystemFile.class);
            case 8:
                return iz5.d(FileSystemPath.class);
            case 9:
                return iz5.b(RelocationOptions.class);
            case 10:
                return iz5.d(FileSystemFile.class);
            case 11:
                return iz5.d(FileSystemPath.class);
            case 12:
                return iz5.b(RelocationOptions.class);
            case 13:
                return iz5.d(FileSystemFile.class);
            case 14:
                return iz5.d(String.class);
            case 15:
                return iz5.d(FileSystemFile.class);
            case 16:
                return iz5.b(FileMode.class);
            case 17:
                return iz5.d(FileSystemFile.class);
            case 18:
                return iz5.d(FileSystemFile.class);
            case 19:
                return iz5.b(CreateOptions.class);
            case 20:
                return iz5.d(FileSystemFile.class);
            case 21:
                lk3 lk3Var = lk3.c;
                return iz5.f(Either.class, ek8.s(iz5.d(String.class)), ek8.s(iz5.d(NativeArrayBuffer.class)));
            case 22:
                return iz5.d(FileSystemFile.class);
            case 23:
                return iz5.b(FileMode.class);
            case 24:
                return iz5.d(FileSystemFileHandle.class);
            case 25:
                return iz5.d(cls);
            case 26:
                return iz5.d(FileSystemFileHandle.class);
            case 27:
                return iz5.d(byte[].class);
            case 28:
                return iz5.d(FileSystemFileHandle.class);
            default:
                return iz5.d(cls);
        }
    }
}
