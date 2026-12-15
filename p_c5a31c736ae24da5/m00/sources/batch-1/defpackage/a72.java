package defpackage;

import android.net.Uri;
import com.facebook.imageutils.JfifUtil;
import com.facebook.imageutils.TiffUtil;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import expo.modules.filesystem.CreateOptions;
import expo.modules.filesystem.FileSystemDirectory;
import expo.modules.filesystem.FileSystemFileHandle;
import expo.modules.filesystem.FileSystemPath;
import expo.modules.filesystem.RelocationOptions;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a72 implements pj2 {
    public final /* synthetic */ int x;
    public static final a72 y = new a72(0);
    public static final a72 z = new a72(1);
    public static final a72 A = new a72(2);
    public static final a72 B = new a72(3);
    public static final a72 C = new a72(4);
    public static final a72 D = new a72(5);
    public static final a72 E = new a72(6);
    public static final a72 F = new a72(7);
    public static final a72 G = new a72(8);
    public static final a72 H = new a72(9);
    public static final a72 I = new a72(10);
    public static final a72 J = new a72(11);
    public static final a72 K = new a72(12);
    public static final a72 L = new a72(13);
    public static final a72 M = new a72(14);
    public static final a72 N = new a72(15);
    public static final a72 O = new a72(16);
    public static final a72 P = new a72(17);
    public static final a72 Q = new a72(18);
    public static final a72 R = new a72(19);
    public static final a72 S = new a72(20);
    public static final a72 T = new a72(21);
    public static final a72 U = new a72(22);
    public static final a72 V = new a72(23);
    public static final a72 W = new a72(24);
    public static final a72 X = new a72(25);
    public static final a72 Y = new a72(26);
    public static final a72 Z = new a72(27);
    public static final a72 a0 = new a72(28);
    public static final a72 b0 = new a72(29);

    public /* synthetic */ a72(int i) {
        this.x = i;
    }

    public final Object invoke() {
        switch (this.x) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                return iz5.d(FileSystemFileHandle.class);
            case 1:
                return iz5.d(byte[].class);
            case 2:
                return iz5.d(FileSystemFileHandle.class);
            case TiffUtil.TIFF_TYPE_SHORT /* 3 */:
                return iz5.d(Long.TYPE);
            case 4:
                return iz5.d(Uri.class);
            case 5:
                return iz5.d(FileSystemDirectory.class);
            case 6:
                return iz5.d(FileSystemPath.class);
            case 7:
                return iz5.b(RelocationOptions.class);
            case 8:
                return iz5.d(FileSystemDirectory.class);
            case 9:
                return iz5.d(FileSystemPath.class);
            case 10:
                return iz5.b(RelocationOptions.class);
            case 11:
                return iz5.d(FileSystemDirectory.class);
            case 12:
                return iz5.d(String.class);
            case 13:
                return iz5.b(String.class);
            case 14:
                return iz5.d(FileSystemDirectory.class);
            case 15:
                return iz5.d(FileSystemDirectory.class);
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                return iz5.d(FileSystemPath.class);
            case 17:
                return iz5.b(RelocationOptions.class);
            case 18:
                return iz5.d(FileSystemDirectory.class);
            case 19:
                return iz5.d(FileSystemDirectory.class);
            case 20:
                return iz5.d(FileSystemPath.class);
            case 21:
                return iz5.b(RelocationOptions.class);
            case 22:
                return iz5.d(FileSystemDirectory.class);
            case 23:
                return iz5.d(String.class);
            case 24:
                return iz5.d(FileSystemDirectory.class);
            case 25:
                return iz5.d(FileSystemDirectory.class);
            case 26:
                return iz5.d(FileSystemDirectory.class);
            case 27:
                return iz5.b(CreateOptions.class);
            case 28:
                return iz5.d(FileSystemDirectory.class);
            default:
                return iz5.d(String.class);
        }
    }
}
