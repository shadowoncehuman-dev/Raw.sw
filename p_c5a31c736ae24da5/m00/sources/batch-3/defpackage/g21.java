package defpackage;

import android.net.Uri;
import android.util.Base64;
import expo.modules.notifications.service.NotificationsService;
import java.io.ByteArrayInputStream;
import java.io.FileInputStream;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class g21 extends ov3 {
    public final /* synthetic */ int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g21(Executor executor, be1 be1Var, int i) {
        super(executor, be1Var);
        this.c = i;
    }

    @Override // defpackage.ov3
    public final or1 d(d23 d23Var) {
        boolean zEquals;
        byte[] bytes;
        switch (this.c) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                String string = d23Var.b.toString();
                q58.s(Boolean.valueOf(string.substring(0, 5).equals("data:")));
                int iIndexOf = string.indexOf(44);
                String strSubstring = string.substring(iIndexOf + 1, string.length());
                String strSubstring2 = string.substring(0, iIndexOf);
                if (strSubstring2.contains(";")) {
                    String[] strArrSplit = strSubstring2.split(";");
                    zEquals = strArrSplit[strArrSplit.length - 1].equals("base64");
                } else {
                    zEquals = false;
                }
                if (zEquals) {
                    bytes = Base64.decode(strSubstring, 0);
                } else {
                    String strDecode = Uri.decode(strSubstring);
                    strDecode.getClass();
                    bytes = strDecode.getBytes();
                }
                return c(new ByteArrayInputStream(bytes), bytes.length);
            default:
                d23Var.getClass();
                return c(new FileInputStream(d23Var.b().toString()), (int) d23Var.b().length());
        }
    }

    @Override // defpackage.ov3
    public final String e() {
        switch (this.c) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                return "DataFetchProducer";
            default:
                return "LocalFileFetchProducer";
        }
    }
}
