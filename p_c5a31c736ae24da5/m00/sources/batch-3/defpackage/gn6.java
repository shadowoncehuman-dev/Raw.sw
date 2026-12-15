package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.database.Cursor;
import android.net.Uri;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class gn6 {
    public static final ArrayList a;

    static {
        ArrayList arrayList = new ArrayList();
        a = arrayList;
        arrayList.add(new cn6());
        arrayList.add(new en6());
        arrayList.add(new dn6());
        arrayList.add(new fn6());
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00ac */
    /* JADX WARN: Code duplicated, block: B:38:0x00ae */
    public static Intent a(Context context, String str) {
        Iterator it = a.iterator();
        while (true) {
            PackageInfo packageInfo = null;
            if (!it.hasNext()) {
                return null;
            }
            bn6 bn6Var = (bn6) it.next();
            Intent intentAddCategory = new Intent(str).setPackage(bn6Var.a()).addCategory("android.intent.category.DEFAULT");
            ResolveInfo resolveInfoResolveActivity = context.getPackageManager().resolveActivity(intentAddCategory, 0);
            if (resolveInfoResolveActivity != null) {
                try {
                    packageInfo = context.getPackageManager().getPackageInfo(resolveInfoResolveActivity.activityInfo.packageName, 64);
                } catch (PackageManager.NameNotFoundException unused) {
                }
                if (packageInfo == null) {
                    continue;
                } else {
                    for (Signature signature : packageInfo.signatures) {
                        String strM = qj8.m(signature.toByteArray());
                        if (strM != null && bn6.a.contains(strM)) {
                            if (str.equals("com.truecaller.android.sdk.intent.action.v3.SHARE_PROFILE")) {
                                String strA = bn6Var.a();
                                boolean z = true;
                                try {
                                    Cursor cursorQuery = context.getContentResolver().query(Uri.parse("content://" + strA + ".TcInfoContentProvider/tcBottomSheet"), null, null, null, null);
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
                                } catch (Exception unused2) {
                                }
                                if (!z) {
                                    intentAddCategory.setAction("com.truecaller.android.sdk.intent.action.v1.SHARE_PROFILE");
                                }
                            }
                            return intentAddCategory;
                        }
                    }
                }
            }
        }
    }
}
