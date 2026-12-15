package defpackage;

import android.net.Uri;
import com.canhub.cropper.CropImageActivity;
import expo.modules.kotlin.jni.JavaCallback;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class d70 extends yk2 implements Function1 {
    public final /* synthetic */ int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d70(int i, Object obj, Class cls, String str, String str2, int i2, int i3) {
        super(i, obj, cls, str, str2, i2);
        this.x = i3;
    }

    public final Object invoke(Object obj) throws IOException {
        switch (this.x) {
            case 0:
                String str = (String) obj;
                str.getClass();
                ((h70) ((hb0) this).receiver).getClass();
                return h70.a(str);
            case 1:
                ix0 ix0Var = (ix0) obj;
                ix0Var.getClass();
                CropImageActivity cropImageActivity = (CropImageActivity) ((hb0) this).receiver;
                int i = CropImageActivity.d0;
                cropImageActivity.getClass();
                int iOrdinal = ix0Var.ordinal();
                if (iOrdinal == 0) {
                    File fileCreateTempFile = File.createTempFile("tmp_image_file", ".png", cropImageActivity.getCacheDir());
                    fileCreateTempFile.createNewFile();
                    fileCreateTempFile.deleteOnExit();
                    Uri uriK = ua1.k(cropImageActivity, fileCreateTempFile);
                    cropImageActivity.a0 = uriK;
                    cropImageActivity.c0.a(uriK);
                } else {
                    if (iOrdinal != 1) {
                        c82.b();
                        return null;
                    }
                    cropImageActivity.b0.a("image/*");
                }
                return Unit.INSTANCE;
            case 2:
                return g07.y((rt0) obj, ((sk6) ((hb0) this).receiver).b.x().a, new w53(9), true, false);
            case 3:
                return g07.y((rt0) obj, ((sk6) ((hb0) this).receiver).b.y().a, new w53(10), true, false);
            case 4:
                vi4 vi4Var = (vi4) obj;
                vi4Var.getClass();
                return ((nf1) ((hb0) this).receiver).x0(vi4Var);
            case 5:
                bo3 bo3Var = (bo3) obj;
                bo3Var.getClass();
                return new lf1((nf1) ((hb0) this).receiver, bo3Var);
            case 6:
                ((Set) obj).getClass();
                t83 t83Var = (t83) ((hb0) this).receiver;
                ReentrantLock reentrantLock = t83Var.d;
                reentrantLock.lock();
                try {
                    List listB1 = gl0.b1(t83Var.c.values());
                    reentrantLock.unlock();
                    Iterator it = listB1.iterator();
                    if (!it.hasNext()) {
                        return Unit.INSTANCE;
                    }
                    ((lv4) it.next()).getClass();
                    throw null;
                } catch (Throwable th) {
                    reentrantLock.unlock();
                    throw th;
                }
            case 7:
                ((ac3) ((hb0) this).receiver).s((Throwable) obj);
                return Unit.INSTANCE;
            case 8:
                zn3 zn3Var = (zn3) obj;
                zn3Var.getClass();
                return ((ao3) ((hb0) this).receiver).a(zn3Var);
            case 9:
                vi4 vi4Var2 = (vi4) obj;
                vi4Var2.getClass();
                return ((fp3) ((hb0) this).receiver).N(vi4Var2);
            case 10:
                vi4 vi4Var3 = (vi4) obj;
                vi4Var3.getClass();
                return ((fp3) ((hb0) this).receiver).O(vi4Var3);
            case 11:
                ((JavaCallback) ((hb0) this).receiver).f(obj);
                return Unit.INSTANCE;
            default:
                ((cd5) ((hb0) this).receiver).resolve(obj);
                return Unit.INSTANCE;
        }
    }
}
