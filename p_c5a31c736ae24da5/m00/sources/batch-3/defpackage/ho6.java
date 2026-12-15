package defpackage;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import expo.modules.notifications.service.NotificationsService;
import expo.modules.sharing.SharingOptions;
import java.io.File;
import java.net.URLConnection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ho6 implements Function2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ jo6 y;

    public /* synthetic */ ho6(jo6 jo6Var, int i) {
        this.x = i;
        this.y = jo6Var;
    }

    public final Object invoke(Object obj, Object obj2) throws fo6, eo6, go6 {
        cd5 cd5Var;
        int i = this.x;
        jo6 jo6Var = this.y;
        switch (i) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                Object[] objArr = (Object[]) obj;
                cd5 cd5Var2 = (cd5) obj2;
                objArr.getClass();
                cd5Var2.getClass();
                Object obj3 = objArr[0];
                SharingOptions sharingOptions = (SharingOptions) objArr[1];
                String str = (String) obj3;
                if (jo6Var.a != null) {
                    throw new fo6("Another share request is being processed now.", null);
                }
                try {
                    File fileA = jo6.a(jo6Var, str);
                    Uri uriD = b52.d(jo6Var.b(), fileA, jo6Var.b().getApplicationInfo().packageName + ".SharingFileProvider");
                    String mimeType = sharingOptions.getMimeType();
                    if (mimeType == null && (mimeType = URLConnection.guessContentTypeFromName(fileA.getName())) == null) {
                        mimeType = "*/*";
                    }
                    uriD.getClass();
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.putExtra("android.intent.extra.STREAM", uriD);
                    intent.setTypeAndNormalize(mimeType);
                    intent.addFlags(1);
                    Intent intentCreateChooser = Intent.createChooser(intent, sharingOptions.getDialogTitle());
                    List<ResolveInfo> listQueryIntentActivities = jo6Var.b().getPackageManager().queryIntentActivities(intentCreateChooser, 65536);
                    listQueryIntentActivities.getClass();
                    Iterator<T> it = listQueryIntentActivities.iterator();
                    while (it.hasNext()) {
                        jo6Var.b().grantUriPermission(((ResolveInfo) it.next()).activityInfo.packageName, uriD, 1);
                    }
                    jo6Var.a = cd5Var2;
                    jo6Var.getAppContext().i().startActivityForResult(intentCreateChooser, 8524);
                    return Unit.INSTANCE;
                } catch (a83 e) {
                    throw new go6(e.getMessage(), e.getCause());
                } catch (Exception e2) {
                    throw new eo6(dr0.i("Failed to share the file: ", e2.getMessage()), e2.getCause());
                }
            default:
                jw4 jw4Var = (jw4) obj2;
                ((Activity) obj).getClass();
                jw4Var.getClass();
                if (jw4Var.a == 8524 && (cd5Var = jo6Var.a) != null) {
                    cd5Var.resolve(null);
                    jo6Var.a = null;
                }
                return Unit.INSTANCE;
        }
    }
}
