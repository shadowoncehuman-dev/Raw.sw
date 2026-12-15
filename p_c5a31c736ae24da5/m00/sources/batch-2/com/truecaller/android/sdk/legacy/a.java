package com.truecaller.android.sdk.legacy;

import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a {
    public static a b;
    public h87 a;

    /* JADX WARN: Code duplicated, block: B:37:0x00be */
    /* JADX WARN: Code duplicated, block: B:38:0x00c0 */
    /* JADX WARN: Code duplicated, block: B:42:0x00c7 */
    public static a a(TruecallerSdkScope truecallerSdkScope) {
        boolean z;
        h87 ws7Var;
        boolean z2;
        boolean z3;
        a aVar = new a();
        Context context = truecallerSdkScope.context;
        Intent intentA = gn6.a(context, "com.truecaller.android.sdk.intent.action.v1.SHARE_PROFILE");
        if (intentA != null) {
            String str = intentA.getPackage();
            Objects.requireNonNull(str);
            try {
                Cursor cursorQuery = context.getContentResolver().query(Uri.parse("content://" + str + ".TcInfoContentProvider/tcAccountState"), null, null, null, null);
                if (cursorQuery == null) {
                    cursorQuery = context.getContentResolver().query(Uri.parse("content://" + str + ".TcAccountStateProvider/tcAccountState"), null, null, null, null);
                }
                if (cursorQuery == null || !cursorQuery.moveToFirst()) {
                    z2 = true;
                } else {
                    z2 = cursorQuery.getInt(0) == 1;
                    cursorQuery.close();
                }
            } catch (Exception unused) {
            }
            if (z2) {
                String str2 = intentA.getPackage();
                Objects.requireNonNull(str2);
                try {
                    Cursor cursorQuery2 = context.getContentResolver().query(Uri.parse("content://" + str2 + ".TcInfoContentProvider/tc1Tap"), null, null, null, null);
                    if (cursorQuery2 != null) {
                        try {
                            if (cursorQuery2.moveToFirst()) {
                                z3 = cursorQuery2.getInt(0) == 1;
                                cursorQuery2.close();
                            } else {
                                if (cursorQuery2 != null) {
                                    cursorQuery2.close();
                                }
                                z3 = true;
                            }
                        } catch (Throwable th) {
                            try {
                                cursorQuery2.close();
                                throw th;
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                                throw th;
                            }
                        }
                    } else {
                        if (cursorQuery2 != null) {
                            cursorQuery2.close();
                        }
                        z3 = true;
                    }
                } catch (Exception unused2) {
                }
                z = z3;
            }
        }
        int i = truecallerSdkScope.sdkFlag;
        qv4 qv4Var = new qv4(i, truecallerSdkScope.consentTitleOption, truecallerSdkScope.customDataBundle);
        if (z) {
            ws7Var = new bg7(truecallerSdkScope.context, truecallerSdkScope.partnerKey, truecallerSdkScope.callback, qv4Var);
        } else {
            ws7Var = (i & 32) == 32 ? new ws7(truecallerSdkScope.context, truecallerSdkScope.partnerKey, truecallerSdkScope.callback, false) : null;
        }
        aVar.a = ws7Var;
        b = aVar;
        return aVar;
    }
}
