package defpackage;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import com.facebook.react.bridge.ReactApplicationContext;
import expo.modules.filesystem.FilePreviewOptions;
import expo.modules.filesystem.FileSystemFile;
import expo.modules.filesystem.FileSystemPath;
import expo.modules.filesystem.FileSystemWatcher;
import expo.modules.filesystem.PathInfo;
import expo.modules.filesystem.WatchOptions;
import expo.modules.filesystem.WriteOptions;
import expo.modules.kotlin.services.FilePermissionService;
import expo.modules.kotlin.types.Either;
import java.io.File;
import java.net.URI;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class x62 implements Function1 {
    public final /* synthetic */ int x;
    public final /* synthetic */ d72 y;

    public /* synthetic */ x62(d72 d72Var, int i) {
        this.x = i;
        this.y = d72Var;
    }

    public final Object invoke(Object obj) throws x42, z42, qv1 {
        int i = this.x;
        boolean z = false;
        d72 d72Var = this.y;
        switch (i) {
            case 0:
                Object[] objArr = (Object[]) obj;
                objArr.getClass();
                String str = (String) objArr[0];
                xe1 xe1Var = d72Var.a;
                xe1Var.getClass();
                str.getClass();
                ya0 ya0Var = (ya0) xe1Var.a.remove(str);
                if (ya0Var != null) {
                    ((qv5) ya0Var).cancel();
                }
                return Unit.INSTANCE;
            case 1:
                Object[] objArr2 = (Object[]) obj;
                objArr2.getClass();
                File file = new File((URI) objArr2[0]);
                d72Var.getAppContext().e();
                ReactApplicationContext reactApplicationContextF = d72Var.getAppContext().b.f();
                if (reactApplicationContextF == null) {
                    of7.o();
                    return null;
                }
                String path = file.getPath();
                path.getClass();
                return (FilePermissionService.d(reactApplicationContextF, path).contains(s42.x) && file.exists()) ? new PathInfo(file.exists(), Boolean.valueOf(file.isDirectory())) : new PathInfo(false, null);
            case 2:
                ((Object[]) obj).getClass();
                return Long.valueOf(d72Var.getAppContext().h().getTotalSpace());
            case 3:
                ((Object[]) obj).getClass();
                return Long.valueOf(d72Var.getAppContext().h().getFreeSpace());
            case 4:
                Object[] objArr3 = (Object[]) obj;
                objArr3.getClass();
                Object obj2 = objArr3[0];
                FilePreviewOptions filePreviewOptions = (FilePreviewOptions) objArr3[1];
                FileSystemFile fileSystemFile = (FileSystemFile) obj2;
                fileSystemFile.N0();
                if (fileSystemFile.U0()) {
                    Uri uriO0 = fileSystemFile.O0();
                    String mimeType = filePreviewOptions != null ? filePreviewOptions.getMimeType() : null;
                    if (mimeType == null) {
                        mimeType = fileSystemFile.H0().getType();
                    }
                    if (mimeType != null) {
                        Intent intent = new Intent("android.intent.action.VIEW");
                        intent.setDataAndTypeAndNormalize(uriO0, mimeType);
                        intent.addFlags(1);
                        ReactApplicationContext reactApplicationContextF2 = d72Var.getAppContext().b.f();
                        if (reactApplicationContextF2 == null) {
                            throw new qv1();
                        }
                        List<ResolveInfo> listQueryIntentActivities = reactApplicationContextF2.getPackageManager().queryIntentActivities(intent, 65536);
                        listQueryIntentActivities.getClass();
                        z = !listQueryIntentActivities.isEmpty();
                    }
                }
                return Boolean.valueOf(z);
            case 5:
                Object[] objArr4 = (Object[]) obj;
                objArr4.getClass();
                Object obj3 = objArr4[0];
                FilePreviewOptions filePreviewOptions2 = (FilePreviewOptions) objArr4[1];
                FileSystemFile fileSystemFile2 = (FileSystemFile) obj3;
                fileSystemFile2.N0();
                if (!fileSystemFile2.U0()) {
                    Uri uri = ((FileSystemPath) fileSystemFile2).z;
                    uri.getClass();
                    throw new x42("File does not exist: '" + uri + "'", null);
                }
                Uri uriO1 = fileSystemFile2.O0();
                String mimeType2 = filePreviewOptions2 != null ? filePreviewOptions2.getMimeType() : null;
                if (mimeType2 == null) {
                    mimeType2 = fileSystemFile2.H0().getType();
                }
                if (mimeType2 == null) {
                    throw new z42(null, null);
                }
                Intent intent2 = new Intent("android.intent.action.VIEW");
                intent2.setDataAndTypeAndNormalize(uriO1, mimeType2);
                intent2.addFlags(1);
                ReactApplicationContext reactApplicationContextF3 = d72Var.getAppContext().b.f();
                if (reactApplicationContextF3 == null) {
                    throw new qv1();
                }
                List<ResolveInfo> listQueryIntentActivities2 = reactApplicationContextF3.getPackageManager().queryIntentActivities(intent2, 65536);
                listQueryIntentActivities2.getClass();
                if (listQueryIntentActivities2.isEmpty()) {
                    throw new z42(mimeType2, null);
                }
                ReactApplicationContext reactApplicationContextF4 = d72Var.getAppContext().b.f();
                if (reactApplicationContextF4 == null) {
                    throw new qv1();
                }
                List<ResolveInfo> listQueryIntentActivities3 = reactApplicationContextF4.getPackageManager().queryIntentActivities(intent2, 65536);
                listQueryIntentActivities3.getClass();
                for (ResolveInfo resolveInfo : listQueryIntentActivities3) {
                    ReactApplicationContext reactApplicationContextF5 = d72Var.getAppContext().b.f();
                    if (reactApplicationContextF5 == null) {
                        throw new qv1();
                    }
                    reactApplicationContextF5.grantUriPermission(resolveInfo.activityInfo.packageName, uriO1, 1);
                }
                try {
                    d72Var.getAppContext().i().startActivity(intent2);
                    return Unit.INSTANCE;
                } catch (ActivityNotFoundException e) {
                    throw new z42(mimeType2, e);
                }
            case 6:
                Object[] objArr5 = (Object[]) obj;
                objArr5.getClass();
                d72.a(d72Var, (FileSystemFile) objArr5[0], (Either) objArr5[1], (WriteOptions) objArr5[2]);
                return Unit.INSTANCE;
            default:
                Object[] objArr6 = (Object[]) obj;
                objArr6.getClass();
                return new FileSystemWatcher(d72Var.getAppContext(), (Uri) objArr6[0], (WatchOptions) objArr6[1]);
        }
    }
}
