package com.truecaller.android.sdk.oAuth;

import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a {
    public static a b;
    public yw a;

    /* JADX WARN: Code duplicated, block: B:22:0x005b */
    /* JADX WARN: Code duplicated, block: B:23:0x005d */
    /* JADX WARN: Code duplicated, block: B:44:0x00ab */
    /* JADX WARN: Code duplicated, block: B:45:0x00ad */
    /* JADX WARN: Code duplicated, block: B:66:0x00fb */
    /* JADX WARN: Code duplicated, block: B:67:0x00fd */
    /* JADX WARN: Code duplicated, block: B:71:0x0104 */
    public static a a(TcSdkOptions tcSdkOptions) {
        boolean z;
        yw xs7Var;
        boolean z2;
        boolean z3;
        boolean z4;
        a aVar = new a();
        Context context = tcSdkOptions.context;
        Intent intentA = kn6.a(context, "com.truecaller.android.sdk.intent.action.v1.oAuth");
        if (intentA != null) {
            String str = intentA.getPackage();
            Objects.requireNonNull(str);
            try {
                Cursor cursorQuery = context.getContentResolver().query(Uri.parse("content://" + str + ".TcInfoContentProvider/tcAccountState"), null, null, null, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            z2 = cursorQuery.getInt(0) == 1;
                            cursorQuery.close();
                        } else {
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                            z2 = true;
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
                } else {
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    z2 = true;
                }
            } catch (Exception unused) {
            }
            if (z2) {
                String str2 = intentA.getPackage();
                Objects.requireNonNull(str2);
                try {
                    Cursor cursorQuery2 = context.getContentResolver().query(Uri.parse("content://" + str2 + ".TcInfoContentProvider/tcOAuth"), null, null, null, null);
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
                        } catch (Throwable th3) {
                            try {
                                cursorQuery2.close();
                                throw th3;
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                                throw th3;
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
                if (z3) {
                    String str3 = intentA.getPackage();
                    Objects.requireNonNull(str3);
                    try {
                        Cursor cursorQuery3 = context.getContentResolver().query(Uri.parse("content://" + str3 + ".TcInfoContentProvider/tcOAuthBlacklistedDevice"), null, null, null, null);
                        if (cursorQuery3 != null) {
                            try {
                                if (cursorQuery3.moveToFirst()) {
                                    z4 = cursorQuery3.getInt(0) == 1;
                                    cursorQuery3.close();
                                } else {
                                    if (cursorQuery3 != null) {
                                        cursorQuery3.close();
                                    }
                                    z4 = true;
                                }
                            } catch (Throwable th5) {
                                try {
                                    cursorQuery3.close();
                                    throw th5;
                                } catch (Throwable th6) {
                                    th5.addSuppressed(th6);
                                    throw th5;
                                }
                            }
                        } else {
                            if (cursorQuery3 != null) {
                                cursorQuery3.close();
                            }
                            z4 = true;
                        }
                    } catch (Exception unused3) {
                    }
                    z = z4;
                }
            }
        }
        int i = tcSdkOptions.sdkFlag;
        sw swVar = new sw(i, tcSdkOptions.sdkOptionsDataBundle);
        if (z) {
            xs7Var = new fr4(tcSdkOptions.context, tcSdkOptions.clientId, tcSdkOptions.callback, swVar);
        } else {
            xs7Var = (i & 64) == 64 ? new xs7(tcSdkOptions.context, tcSdkOptions.clientId, tcSdkOptions.callback, false) : null;
        }
        aVar.a = xs7Var;
        b = aVar;
        return aVar;
    }
}
