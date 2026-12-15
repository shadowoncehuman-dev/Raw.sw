package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.facebook.imageutils.JfifUtil;
import com.facebook.imageutils.TiffUtil;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import expo.modules.filesystem.DownloadTaskOptions;
import expo.modules.filesystem.FileSystemDownloadTask;
import expo.modules.filesystem.FileSystemFile;
import expo.modules.filesystem.FileSystemPath;
import expo.modules.filesystem.FileSystemUploadTask;
import expo.modules.filesystem.FileSystemWatcher;
import expo.modules.filesystem.UploadTaskOptions;
import expo.modules.filesystem.WatchOptions;
import expo.modules.font.FontFaceRecord;
import expo.modules.font.RenderToImageOptions;
import expo.modules.imagemanipulator.ImageLoadOptions;
import expo.modules.imagemanipulator.ImageManipulatorContext;
import expo.modules.imagemanipulator.ImageRef;
import expo.modules.kotlin.sharedobjects.SharedRef;
import expo.modules.kotlin.types.EitherOfThree;
import java.net.URI;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b72 implements pj2 {
    public final /* synthetic */ int x;
    public static final b72 y = new b72(0);
    public static final b72 z = new b72(1);
    public static final b72 A = new b72(2);
    public static final b72 B = new b72(3);
    public static final b72 C = new b72(4);
    public static final b72 D = new b72(5);
    public static final b72 E = new b72(6);
    public static final b72 F = new b72(7);
    public static final b72 G = new b72(8);
    public static final b72 H = new b72(9);
    public static final b72 I = new b72(10);
    public static final b72 J = new b72(11);
    public static final b72 K = new b72(12);
    public static final b72 L = new b72(13);
    public static final b72 M = new b72(14);
    public static final b72 N = new b72(15);
    public static final b72 O = new b72(16);
    public static final b72 P = new b72(17);
    public static final b72 Q = new b72(18);
    public static final b72 R = new b72(19);
    public static final b72 S = new b72(20);
    public static final b72 T = new b72(21);
    public static final b72 U = new b72(22);
    public static final b72 V = new b72(23);
    public static final b72 W = new b72(24);
    public static final b72 X = new b72(25);
    public static final b72 Y = new b72(26);
    public static final b72 Z = new b72(27);
    public static final b72 a0 = new b72(28);
    public static final b72 b0 = new b72(29);

    public /* synthetic */ b72(int i) {
        this.x = i;
    }

    public final Object invoke() {
        switch (this.x) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                return iz5.d(FileSystemUploadTask.class);
            case 1:
                return iz5.d(String.class);
            case 2:
                return iz5.d(FileSystemFile.class);
            case TiffUtil.TIFF_TYPE_SHORT /* 3 */:
                return iz5.d(UploadTaskOptions.class);
            case 4:
                return iz5.d(FileSystemUploadTask.class);
            case 5:
                return iz5.b(DownloadTaskOptions.class);
            case 6:
                return iz5.d(FileSystemDownloadTask.class);
            case 7:
                return iz5.d(URI.class);
            case 8:
                return iz5.d(FileSystemPath.class);
            case 9:
                return iz5.b(DownloadTaskOptions.class);
            case 10:
                return iz5.d(FileSystemDownloadTask.class);
            case 11:
                return iz5.d(URI.class);
            case 12:
                return iz5.d(FileSystemPath.class);
            case 13:
                return iz5.d(String.class);
            case 14:
                return iz5.d(FileSystemDownloadTask.class);
            case 15:
                return iz5.d(FileSystemDownloadTask.class);
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                return iz5.d(Uri.class);
            case 17:
                return iz5.b(WatchOptions.class);
            case 18:
                return iz5.d(FileSystemWatcher.class);
            case 19:
                return iz5.d(FileSystemWatcher.class);
            case 20:
                return iz5.d(String.class);
            case 21:
                return iz5.d(String.class);
            case 22:
                return iz5.d(String.class);
            case 23:
                lk3 lk3Var = lk3.c;
                return iz5.e(List.class, ek8.s(iz5.d(FontFaceRecord.class)));
            case 24:
                return iz5.d(String.class);
            case 25:
                return iz5.d(RenderToImageOptions.class);
            case 26:
                return iz5.d(ImageManipulatorContext.class);
            case 27:
                return iz5.d(ImageRef.class);
            case 28:
                lk3 lk3Var2 = lk3.c;
                lk3[] lk3VarArr = {ek8.s(iz5.d(Uri.class)), ek8.s(iz5.e(SharedRef.class, ek8.s(iz5.d(Bitmap.class)))), ek8.s(iz5.e(SharedRef.class, ek8.s(iz5.d(Drawable.class))))};
                jz5 jz5Var = iz5.a;
                return jz5Var.j(jz5Var.b(EitherOfThree.class), zk.x0(lk3VarArr), false);
            default:
                return iz5.b(ImageLoadOptions.class);
        }
    }
}
