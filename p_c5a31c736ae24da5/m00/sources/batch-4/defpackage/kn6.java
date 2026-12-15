package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.database.Cursor;
import android.net.Uri;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class kn6 {
    public static final ArrayList a;

    static {
        ArrayList arrayList = new ArrayList();
        a = arrayList;
        arrayList.add(new in6());
        arrayList.add(new jn6());
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00a3 */
    /* JADX WARN: Code duplicated, block: B:37:0x00a5 */
    public static Intent a(Context context, String str) {
        Signature[] signatureArrQ;
        for (hn6 hn6Var : a) {
            Intent intentAddCategory = new Intent(str).setPackage(hn6Var.a()).addCategory("android.intent.category.DEFAULT");
            ResolveInfo resolveInfoResolveActivity = context.getPackageManager().resolveActivity(intentAddCategory, 0);
            if (resolveInfoResolveActivity != null && (signatureArrQ = to.q(context, resolveInfoResolveActivity.activityInfo.packageName)) != null) {
                for (Signature signature : signatureArrQ) {
                    String strU = to.u(signature.toByteArray());
                    if (strU != null && hn6.a.contains(strU)) {
                        if (str.equals("com.truecaller.android.sdk.intent.action.v2.oAuth")) {
                            String strA = hn6Var.a();
                            boolean z = true;
                            try {
                                Cursor cursorQuery = context.getContentResolver().query(Uri.parse("content://" + strA + ".TcInfoContentProvider/tcOAuthPopup"), null, null, null, null);
                                if (cursorQuery != null) {
                                    try {
                                        if (cursorQuery.moveToFirst()) {
                                            boolean z2 = cursorQuery.getInt(0) == 1;
                                            cursorQuery.close();
                                            z = z2;
                                        } else if (cursorQuery != null) {
                                            cursorQuery.close();
                                        }
                                    } catch (Throwable th) {
                                        try {
                                            cursorQuery.close();
                                            throw th;
                                        } catch (Throwable th2) {
                                            th.addSuppressed(th2);
                                            throw th;
                                        }
                                    }
                                } else if (cursorQuery != null) {
                                    cursorQuery.close();
                                }
                            } catch (Exception unused) {
                            }
                            if (!z) {
                                intentAddCategory.setAction("com.truecaller.android.sdk.intent.action.v1.oAuth");
                            }
                        }
                        return intentAddCategory;
                    }
                }
            }
        }
        return null;
    }
}
