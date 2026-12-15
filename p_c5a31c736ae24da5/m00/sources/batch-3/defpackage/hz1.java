package defpackage;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Environment;
import android.os.StatFs;
import android.view.View;
import expo.modules.filesystem.CreateOptions;
import expo.modules.filesystem.FileInfo;
import expo.modules.filesystem.FileMode;
import expo.modules.filesystem.FileSystemFile;
import expo.modules.filesystem.FileSystemPath;
import expo.modules.filesystem.InfoOptions;
import expo.modules.filesystem.RelocationOptions;
import expo.modules.image.ExpoImageViewWrapper;
import expo.modules.image.Image;
import expo.modules.kotlin.sharedobjects.SharedRef;
import expo.modules.notifications.service.NotificationsService;
import java.math.BigInteger;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class hz1 implements Function1 {
    public final /* synthetic */ int x;

    public /* synthetic */ hz1(int i) {
        this.x = i;
    }

    public final Object invoke(Object obj) {
        boolean z = true;
        switch (this.x) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                Object[] objArr = (Object[]) obj;
                objArr.getClass();
                return Integer.valueOf(((Drawable) ((SharedRef) ((Image) objArr[0])).z).getIntrinsicWidth());
            case NotificationsService.ERROR_CODE /* 1 */:
                Object[] objArr2 = (Object[]) obj;
                objArr2.getClass();
                return Integer.valueOf(((Drawable) ((SharedRef) ((Image) objArr2[0])).z).getIntrinsicHeight());
            case 2:
                Object[] objArr3 = (Object[]) obj;
                objArr3.getClass();
                Object obj2 = ((SharedRef) ((Image) objArr3[0])).z;
                if (!(obj2 instanceof an2) && !(obj2 instanceof bn2) && !(obj2 instanceof p) && !(obj2 instanceof l18)) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 3:
                ((Object[]) obj).getClass();
                return null;
            case 4:
                Object[] objArr4 = (Object[]) obj;
                objArr4.getClass();
                ((ExpoImageViewWrapper) objArr4[0]).setLockResource$expo_image_release(false);
                return Unit.INSTANCE;
            case 5:
                Object[] objArr5 = (Object[]) obj;
                objArr5.getClass();
                ExpoImageViewWrapper expoImageViewWrapper = (ExpoImageViewWrapper) objArr5[0];
                expoImageViewWrapper.setShouldRerender$expo_image_release(true);
                ExpoImageViewWrapper.rerenderIfNeeded$expo_image_release$default(expoImageViewWrapper, false, true, 1, null);
                return Unit.INSTANCE;
            case 6:
                Object[] objArr6 = (Object[]) obj;
                objArr6.getClass();
                ((ExpoImageViewWrapper) objArr6[0]).setIsAnimating(true);
                return Unit.INSTANCE;
            case 7:
                Object[] objArr7 = (Object[]) obj;
                objArr7.getClass();
                ((ExpoImageViewWrapper) objArr7[0]).setIsAnimating(false);
                return Unit.INSTANCE;
            case 8:
                Object[] objArr8 = (Object[]) obj;
                objArr8.getClass();
                ((ExpoImageViewWrapper) objArr8[0]).setLockResource$expo_image_release(true);
                return Unit.INSTANCE;
            case 9:
                View view = (View) obj;
                view.getClass();
                ExpoImageViewWrapper expoImageViewWrapper2 = (ExpoImageViewWrapper) view;
                if (expoImageViewWrapper2.isAttachedToWindow()) {
                    expoImageViewWrapper2.addOnAttachStateChangeListener(new jz1(0, expoImageViewWrapper2, expoImageViewWrapper2));
                } else {
                    expoImageViewWrapper2.onViewDestroys();
                }
                return Unit.INSTANCE;
            case 10:
                View view2 = (View) obj;
                view2.getClass();
                ExpoImageViewWrapper.rerenderIfNeeded$expo_image_release$default((ExpoImageViewWrapper) view2, false, false, 3, null);
                return Unit.INSTANCE;
            case 11:
                ((Object[]) obj).getClass();
                Uri uri = sz1.b;
                if (uri != null) {
                    return uri.toString();
                }
                return null;
            case 12:
                ((Object[]) obj).getClass();
                sz1.b = null;
                return Unit.INSTANCE;
            case 13:
                ((Object[]) obj).getClass();
                StatFs statFs = new StatFs(Environment.getDataDirectory().getAbsolutePath());
                double dDoubleValue = BigInteger.valueOf(statFs.getBlockCountLong()).multiply(BigInteger.valueOf(statFs.getBlockSizeLong())).doubleValue();
                double dPow = Math.pow(2.0d, 53.0d) - 1.0d;
                if (dDoubleValue > dPow) {
                    dDoubleValue = dPow;
                }
                return Double.valueOf(dDoubleValue);
            case 14:
                ((Object[]) obj).getClass();
                StatFs statFs2 = new StatFs(Environment.getDataDirectory().getAbsolutePath());
                double dDoubleValue2 = BigInteger.valueOf(statFs2.getAvailableBlocksLong()).multiply(BigInteger.valueOf(statFs2.getBlockSizeLong())).doubleValue();
                double dPow2 = Math.pow(2.0d, 53.0d) - 1.0d;
                if (dDoubleValue2 > dPow2) {
                    dDoubleValue2 = dPow2;
                }
                return Double.valueOf(dDoubleValue2);
            case 15:
                Object[] objArr9 = (Object[]) obj;
                objArr9.getClass();
                return new FileSystemFile((Uri) objArr9[0]);
            case 16:
                Object[] objArr10 = (Object[]) obj;
                objArr10.getClass();
                return ((FileSystemFile) objArr10[0]).W0();
            case 17:
                Object[] objArr11 = (Object[]) obj;
                objArr11.getClass();
                return ((FileSystemFile) objArr11[0]).P0();
            case 18:
                Object[] objArr12 = (Object[]) obj;
                objArr12.getClass();
                return ((FileSystemFile) objArr12[0]).Q0();
            case 19:
                Object[] objArr13 = (Object[]) obj;
                objArr13.getClass();
                Object obj3 = objArr13[0];
                InfoOptions infoOptions = (InfoOptions) objArr13[1];
                FileSystemFile fileSystemFile = (FileSystemFile) obj3;
                fileSystemFile.N0();
                fileSystemFile.M0(s42.x);
                if (!fileSystemFile.H0().exists()) {
                    return new FileInfo(false, q23.L(fileSystemFile.H0().b().toString()), null, null, null, null, 60, null);
                }
                String strL = q23.L(fileSystemFile.H0().b().toString());
                Long lValueOf = fileSystemFile.H0().exists() ? Long.valueOf(fileSystemFile.H0().length()) : null;
                fileSystemFile.N0();
                FileInfo fileInfo = new FileInfo(true, strL, null, lValueOf, fileSystemFile.H0().l(), fileSystemFile.H0().getCreationTime(), 4, null);
                if (infoOptions != null && t73.d(infoOptions.getMd5(), Boolean.TRUE)) {
                    fileInfo.setMd5(fileSystemFile.T0("MD5"));
                }
                return fileInfo;
            case 20:
                Object[] objArr14 = (Object[]) obj;
                objArr14.getClass();
                qj8.z(new q62((FileSystemFile) objArr14[0], (FileSystemPath) objArr14[1], (RelocationOptions) objArr14[2], null, 0));
                return Unit.INSTANCE;
            case 21:
                Object[] objArr15 = (Object[]) obj;
                objArr15.getClass();
                qj8.z(new q62((FileSystemFile) objArr15[0], (FileSystemPath) objArr15[1], (RelocationOptions) objArr15[2], null, 1));
                return Unit.INSTANCE;
            case 22:
                Object[] objArr16 = (Object[]) obj;
                objArr16.getClass();
                ((FileSystemFile) objArr16[0]).G0();
                return Unit.INSTANCE;
            case 23:
                Object[] objArr17 = (Object[]) obj;
                objArr17.getClass();
                ((FileSystemFile) objArr17[0]).L0((String) objArr17[1]);
                return Unit.INSTANCE;
            case 24:
                Object[] objArr18 = (Object[]) obj;
                objArr18.getClass();
                return ((FileSystemFile) objArr18[0]).V0((FileMode) objArr18[1]);
            case 25:
                Object[] objArr19 = (Object[]) obj;
                objArr19.getClass();
                ((FileSystemFile) objArr19[0]).getClass();
                return Unit.INSTANCE;
            case 26:
                Object[] objArr20 = (Object[]) obj;
                objArr20.getClass();
                Object obj4 = objArr20[0];
                CreateOptions createOptions = (CreateOptions) objArr20[1];
                FileSystemFile fileSystemFile2 = (FileSystemFile) obj4;
                if (createOptions == null) {
                    createOptions = new CreateOptions(false, false, false, 7, null);
                }
                fileSystemFile2.R0(createOptions);
                return Unit.INSTANCE;
            case 27:
                Object[] objArr21 = (Object[]) obj;
                objArr21.getClass();
                return Boolean.valueOf(((FileSystemFile) objArr21[0]).U0());
            case 28:
                Object[] objArr22 = (Object[]) obj;
                objArr22.getClass();
                FileSystemFile fileSystemFile3 = (FileSystemFile) objArr22[0];
                fileSystemFile3.N0();
                return fileSystemFile3.H0().l();
            default:
                Object[] objArr23 = (Object[]) obj;
                objArr23.getClass();
                FileSystemFile fileSystemFile4 = (FileSystemFile) objArr23[0];
                fileSystemFile4.N0();
                return fileSystemFile4.H0().l();
        }
    }
}
