package io.sentry.android.core;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.LocaleList;
import android.os.StatFs;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import io.sentry.ILogger;
import io.sentry.m5;
import io.sentry.r5;
import io.sentry.r6;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class y0 {
    public static volatile y0 i;
    public static final io.sentry.util.a j = new io.sentry.util.a();
    public final Context a;
    public final SentryAndroidOptions b;
    public final o0 c;
    public final Boolean d;
    public final r0 e;
    public final r0 f;
    public final io.sentry.protocol.q g;
    public final Long h;

    /* JADX INFO: Removed unreachable split cross block B:125:0x0149 */
    /* JADX WARN: Code duplicated, block: B:61:0x010a */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v20, types: [java.io.Serializable, java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16, types: [java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r6v19, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v25 */
    /* JADX WARN: Type inference failed for: r6v26 */
    /* JADX WARN: Type inference failed for: r6v27 */
    /* JADX WARN: Type inference failed for: r6v28 */
    /* JADX WARN: Type inference failed for: r6v29 */
    /* JADX WARN: Type inference failed for: r6v30 */
    /* JADX WARN: Type inference failed for: r6v31 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.String] */
    public y0(Context context, SentryAndroidOptions sentryAndroidOptions) {
        String str;
        r0 r0Var;
        r0 r0Var2;
        Bundle bundle;
        Process process;
        Throwable th;
        Process processExec;
        Process process2;
        Process process3;
        boolean z;
        boolean z2;
        this.a = context;
        this.b = sentryAndroidOptions;
        this.c = new o0(sentryAndroidOptions.getLogger());
        io.sentry.android.core.internal.util.g.c.a();
        io.sentry.protocol.q qVar = new io.sentry.protocol.q();
        qVar.x = "Android";
        qVar.y = Build.VERSION.RELEASE;
        qVar.A = Build.DISPLAY;
        ILogger logger = sentryAndroidOptions.getLogger();
        String property = System.getProperty("os.version");
        File file = new File("/proc/version");
        String str2 = property;
        if (file.canRead()) {
            try {
                BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
                try {
                    String line = bufferedReader.readLine();
                    bufferedReader.close();
                    str2 = line;
                } catch (Throwable th2) {
                    try {
                        bufferedReader.close();
                        throw th2;
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                        throw th2;
                    }
                }
            } catch (IOException e) {
                logger.m(r5.ERROR, "Exception while attempting to read kernel information", e);
                str2 = property;
            }
        }
        if (str2 != 0) {
            qVar.B = str2;
        }
        boolean z3 = false;
        if (sentryAndroidOptions.isEnableRootCheck()) {
            io.sentry.android.core.internal.util.l lVar = new io.sentry.android.core.internal.util.l(this.a, sentryAndroidOptions.getLogger(), this.c);
            lVar.b.getClass();
            String str3 = Build.TAGS;
            if (str3 == null || !str3.contains("test-keys")) {
                String[] strArr = lVar.d;
                int length = strArr.length;
                int i2 = 0;
                str2 = str2;
                while (true) {
                    ILogger iLogger = lVar.c;
                    if (i2 >= length) {
                        process = "su";
                        try {
                            try {
                                processExec = lVar.f.exec(new String[]{"/system/xbin/which", "su"});
                                try {
                                    BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(processExec.getInputStream(), io.sentry.android.core.internal.util.l.g));
                                    try {
                                        z = bufferedReader2.readLine() != null;
                                        bufferedReader2.close();
                                        processExec.destroy();
                                        str2 = processExec;
                                    } catch (Throwable th4) {
                                        try {
                                            bufferedReader2.close();
                                            throw th4;
                                        } catch (Throwable th5) {
                                            th4.addSuppressed(th5);
                                            throw th4;
                                        }
                                    }
                                } catch (IOException unused) {
                                    iLogger.t(r5.DEBUG, "SU isn't found on this Device.", new Object[0]);
                                    process3 = processExec;
                                    process2 = processExec;
                                    if (processExec != null) {
                                        process2.destroy();
                                        process3 = process2;
                                    }
                                    z = false;
                                    str2 = process3;
                                } catch (Throwable th6) {
                                    th = th6;
                                    iLogger.m(r5.DEBUG, "Error when trying to check if SU exists.", th);
                                    process3 = processExec;
                                    process2 = processExec;
                                    if (processExec != null) {
                                        process2.destroy();
                                        process3 = process2;
                                    }
                                    z = false;
                                    str2 = process3;
                                }
                            } catch (Throwable th7) {
                                if (process != 0) {
                                    process.destroy();
                                }
                                throw th7;
                            }
                        } catch (IOException unused2) {
                            processExec = null;
                        } catch (Throwable th8) {
                            th = th8;
                            processExec = null;
                        }
                        if (!z) {
                            io.sentry.util.c.s(iLogger, "The ILogger object is required.");
                            PackageManager packageManager = lVar.a.getPackageManager();
                            if (packageManager == null) {
                                z2 = false;
                                process = str2;
                                break;
                            }
                            str2 = lVar.e;
                            int length2 = str2.length;
                            int i3 = 0;
                            while (true) {
                                if (i3 >= length2) {
                                    z2 = false;
                                    process = str2;
                                    break;
                                } else {
                                    String str4 = str2[i3];
                                    try {
                                        if (Build.VERSION.SDK_INT >= 33) {
                                            packageManager.getPackageInfo(str4, o5.f());
                                        } else {
                                            packageManager.getPackageInfo(str4, 0);
                                        }
                                    } catch (PackageManager.NameNotFoundException unused3) {
                                        i3++;
                                    }
                                }
                            }
                        }
                    } else {
                        String str5 = strArr[i2];
                        try {
                            if (!new File(str5).exists()) {
                                i2++;
                                str2 = str2;
                            }
                        } catch (RuntimeException e2) {
                            str2 = "Error when trying to check if root file %s exists.";
                            iLogger.k(r5.ERROR, e2, "Error when trying to check if root file %s exists.", str5);
                        }
                    }
                    z2 = true;
                    process = str2;
                    break;
                }
                qVar.C = Boolean.valueOf(z2);
            } else {
                z2 = true;
                process = str2;
                qVar.C = Boolean.valueOf(z2);
            }
        }
        this.g = qVar;
        this.d = this.c.a();
        ILogger logger2 = sentryAndroidOptions.getLogger();
        try {
            PackageInfo packageInfoI = s0.i(context, this.c);
            PackageManager packageManager2 = context.getPackageManager();
            if (packageInfoI == null || packageManager2 == null) {
                r0Var = null;
            } else {
                str = packageInfoI.packageName;
                try {
                    String installerPackageName = packageManager2.getInstallerPackageName(str);
                    r0Var = new r0(installerPackageName == null, installerPackageName);
                } catch (IllegalArgumentException unused4) {
                    logger2.t(r5.DEBUG, "%s package isn't installed.", str);
                    r0Var = null;
                }
            }
        } catch (IllegalArgumentException unused5) {
            str = null;
        }
        this.e = r0Var;
        o0 o0Var = this.c;
        o0Var.getClass();
        ApplicationInfo applicationInfo = Build.VERSION.SDK_INT >= 33 ? (ApplicationInfo) s0.d.c(context) : (ApplicationInfo) s0.e.c(context);
        PackageInfo packageInfoI2 = s0.i(context, o0Var);
        if (packageInfoI2 != null) {
            ?? r0 = packageInfoI2.splitNames;
            if (applicationInfo != null && (bundle = applicationInfo.metaData) != null) {
                z3 = bundle.getBoolean("com.android.vending.splits.required");
            }
            r0Var2 = new r0(z3, r0);
        } else {
            r0Var2 = null;
        }
        this.f = r0Var2;
        ActivityManager.MemoryInfo memoryInfoG = s0.g(context, sentryAndroidOptions.getLogger());
        if (memoryInfoG != null) {
            this.h = Long.valueOf(memoryInfoG.totalMem);
        } else {
            this.h = null;
        }
    }

    public static Float b(Intent intent, r6 r6Var) {
        try {
            int intExtra = intent.getIntExtra("level", -1);
            int intExtra2 = intent.getIntExtra("scale", -1);
            if (intExtra != -1 && intExtra2 != -1) {
                return Float.valueOf((intExtra / intExtra2) * 100.0f);
            }
            return null;
        } catch (Throwable th) {
            r6Var.getLogger().m(r5.ERROR, "Error getting device battery level.", th);
            return null;
        }
    }

    public static y0 c(Context context, SentryAndroidOptions sentryAndroidOptions) {
        if (i == null) {
            io.sentry.util.a aVar = j;
            aVar.e();
            try {
                if (i == null) {
                    Context applicationContext = context.getApplicationContext();
                    if (applicationContext != null) {
                        context = applicationContext;
                    }
                    i = new y0(context, sentryAndroidOptions);
                }
                aVar.close();
            } catch (Throwable th) {
                try {
                    aVar.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        return i;
    }

    public static Boolean d(Intent intent, r6 r6Var) {
        try {
            int intExtra = intent.getIntExtra("plugged", -1);
            boolean z = true;
            if (intExtra != 1 && intExtra != 2) {
                z = false;
            }
            return Boolean.valueOf(z);
        } catch (Throwable th) {
            r6Var.getLogger().m(r5.ERROR, "Error getting device charging state.", th);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0244 */
    /* JADX WARN: Code duplicated, block: B:104:0x024e */
    /* JADX WARN: Code duplicated, block: B:105:0x0250 */
    /* JADX WARN: Code duplicated, block: B:106:0x0255 */
    /* JADX WARN: Code duplicated, block: B:109:0x025a */
    /* JADX WARN: Code duplicated, block: B:111:0x025e */
    /* JADX WARN: Code duplicated, block: B:112:0x025f */
    /* JADX WARN: Code duplicated, block: B:119:0x0275 */
    /* JADX WARN: Code duplicated, block: B:122:0x0285 */
    /* JADX WARN: Code duplicated, block: B:125:0x029c */
    /* JADX WARN: Code duplicated, block: B:139:0x02dc */
    /* JADX WARN: Code duplicated, block: B:156:0x0125 */
    /* JADX WARN: Code duplicated, block: B:162:0x029f */
    /* JADX WARN: Code duplicated, block: B:169:0x0282 */
    /* JADX WARN: Code duplicated, block: B:26:0x0094 */
    /* JADX WARN: Code duplicated, block: B:33:0x00ae */
    /* JADX WARN: Code duplicated, block: B:40:0x00f4 */
    /* JADX WARN: Code duplicated, block: B:42:0x0106 */
    /* JADX WARN: Code duplicated, block: B:44:0x0112 */
    /* JADX WARN: Code duplicated, block: B:45:0x011b */
    /* JADX WARN: Code duplicated, block: B:55:0x0141 */
    /* JADX WARN: Code duplicated, block: B:58:0x0153 */
    /* JADX WARN: Code duplicated, block: B:65:0x0188 */
    /* JADX WARN: Code duplicated, block: B:66:0x018d */
    /* JADX WARN: Code duplicated, block: B:68:0x0193 */
    /* JADX WARN: Code duplicated, block: B:71:0x01a8 */
    /* JADX WARN: Code duplicated, block: B:75:0x01bd */
    /* JADX WARN: Code duplicated, block: B:79:0x01d2 */
    /* JADX WARN: Code duplicated, block: B:80:0x01d4 */
    /* JADX WARN: Code duplicated, block: B:81:0x01d6 */
    /* JADX WARN: Code duplicated, block: B:82:0x01d9 */
    /* JADX WARN: Code duplicated, block: B:89:0x01ff */
    public final io.sentry.protocol.h a(boolean z, boolean z2) {
        Throwable th;
        io.sentry.protocol.g gVar;
        Boolean bool;
        DisplayMetrics displayMetrics;
        Date date;
        TimeZone timeZone;
        String strA;
        Locale locale;
        ArrayList arrayListA;
        boolean zIsCollectExternalStorageContext;
        IntentFilter intentFilter;
        Intent intentRegisterReceiver;
        int i2;
        Boolean bool2;
        ActivityManager.MemoryInfo memoryInfoG;
        File dataDirectory;
        File externalFilesDir;
        StatFs statFs;
        Long lValueOf;
        File[] externalFilesDirs;
        File file;
        String absolutePath;
        int length;
        int i3;
        StatFs statFs2;
        Long lValueOf2;
        Long lValueOf3;
        Float fValueOf;
        int intExtra;
        LocaleList locales;
        Locale locale2;
        Context context = this.a;
        io.sentry.protocol.h hVar = new io.sentry.protocol.h();
        hVar.y = Build.MANUFACTURER;
        hVar.z = Build.BRAND;
        SentryAndroidOptions sentryAndroidOptions = this.b;
        hVar.A = s0.f(sentryAndroidOptions.getLogger());
        hVar.B = Build.MODEL;
        hVar.C = Build.ID;
        hVar.D = Build.SUPPORTED_ABIS;
        this.c.getClass();
        if (Build.VERSION.SDK_INT >= 31) {
            hVar.e0 = Build.SOC_MANUFACTURER + " " + Build.SOC_MODEL;
        }
        Long lValueOf4 = null;
        try {
            int i4 = context.getResources().getConfiguration().orientation;
            try {
                try {
                    if (i4 == 1) {
                        gVar = io.sentry.protocol.g.PORTRAIT;
                    } else if (i4 != 2) {
                        gVar = null;
                    } else {
                        gVar = io.sentry.protocol.g.LANDSCAPE;
                    }
                    if (gVar == null) {
                        try {
                            sentryAndroidOptions.getLogger().t(r5.INFO, "No device orientation available (ORIENTATION_SQUARE|ORIENTATION_UNDEFINED)", new Object[0]);
                            gVar = null;
                        } catch (Throwable th2) {
                            th = th2;
                            sentryAndroidOptions.getLogger().m(r5.ERROR, "Error getting device orientation.", th);
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    gVar = null;
                    sentryAndroidOptions.getLogger().m(r5.ERROR, "Error getting device orientation.", th);
                    hVar.H = gVar;
                    bool = this.d;
                    if (bool != null) {
                        hVar.I = bool;
                    }
                    ILogger logger = sentryAndroidOptions.getLogger();
                    try {
                        displayMetrics = context.getResources().getDisplayMetrics();
                    } catch (Throwable th4) {
                        logger.m(r5.ERROR, "Error getting DisplayMetrics.", th4);
                        displayMetrics = null;
                    }
                    if (displayMetrics != null) {
                        hVar.R = Integer.valueOf(displayMetrics.widthPixels);
                        hVar.S = Integer.valueOf(displayMetrics.heightPixels);
                        hVar.T = Float.valueOf(displayMetrics.density);
                        hVar.U = Integer.valueOf(displayMetrics.densityDpi);
                    }
                    try {
                        date = new Date(System.currentTimeMillis() - SystemClock.elapsedRealtime());
                    } catch (IllegalArgumentException e) {
                        sentryAndroidOptions.getLogger().k(r5.ERROR, e, "Error getting the device's boot time.", new Object[0]);
                        date = null;
                    }
                    hVar.V = date;
                    if (Build.VERSION.SDK_INT >= 33) {
                        locales = context.getResources().getConfiguration().getLocales();
                        if (locales.isEmpty()) {
                            timeZone = TimeZone.getDefault();
                        } else {
                            locale2 = locales.get(0);
                            if (locale2.getUnicodeLocaleType("tz") != null) {
                                timeZone = Calendar.getInstance(locale2).getTimeZone();
                            } else {
                                timeZone = TimeZone.getDefault();
                            }
                        }
                    } else {
                        timeZone = TimeZone.getDefault();
                    }
                    hVar.W = timeZone;
                    if (hVar.X == null) {
                        try {
                            strA = e1.a(context);
                        } catch (Throwable th5) {
                            sentryAndroidOptions.getLogger().m(r5.ERROR, "Error getting installationId.", th5);
                            strA = null;
                        }
                        hVar.X = strA;
                    }
                    locale = Locale.getDefault();
                    if (hVar.Y == null) {
                        hVar.Y = locale.toString();
                    }
                    arrayListA = io.sentry.android.core.internal.util.g.c.a();
                    if (!arrayListA.isEmpty()) {
                        hVar.c0 = Double.valueOf(((Integer) Collections.max(arrayListA)).doubleValue());
                        hVar.b0 = Integer.valueOf(arrayListA.size());
                    }
                    hVar.J = this.h;
                    if (z) {
                        zIsCollectExternalStorageContext = sentryAndroidOptions.isCollectExternalStorageContext();
                        intentFilter = new IntentFilter("android.intent.action.BATTERY_CHANGED");
                        if (Build.VERSION.SDK_INT >= 33) {
                            intentRegisterReceiver = m5.c(context, null, intentFilter, null);
                        } else {
                            intentRegisterReceiver = context.registerReceiver(null, intentFilter, null, null);
                        }
                        if (intentRegisterReceiver != null) {
                            hVar.E = b(intentRegisterReceiver, sentryAndroidOptions);
                            hVar.F = d(intentRegisterReceiver, sentryAndroidOptions);
                            try {
                                intExtra = intentRegisterReceiver.getIntExtra("temperature", -1);
                                if (intExtra != -1) {
                                    fValueOf = Float.valueOf(intExtra / 10.0f);
                                } else {
                                    fValueOf = null;
                                }
                            } catch (Throwable th6) {
                                sentryAndroidOptions.getLogger().m(r5.ERROR, "Error getting battery temperature.", th6);
                            }
                            hVar.a0 = fValueOf;
                        }
                        i2 = x0.a[sentryAndroidOptions.getConnectionStatusProvider().b0().ordinal()];
                        if (i2 != 1) {
                            bool2 = Boolean.FALSE;
                        } else if (i2 != 2) {
                            bool2 = null;
                        } else {
                            bool2 = Boolean.TRUE;
                        }
                        hVar.G = bool2;
                        memoryInfoG = s0.g(context, sentryAndroidOptions.getLogger());
                        if (memoryInfoG != null) {
                            hVar.K = Long.valueOf(memoryInfoG.availMem);
                            hVar.M = Boolean.valueOf(memoryInfoG.lowMemory);
                        }
                        dataDirectory = Environment.getDataDirectory();
                        if (dataDirectory != null) {
                            statFs2 = new StatFs(dataDirectory.getPath());
                            try {
                                lValueOf2 = Long.valueOf(statFs2.getBlockCountLong() * statFs2.getBlockSizeLong());
                            } catch (Throwable th7) {
                                sentryAndroidOptions.getLogger().m(r5.ERROR, "Error getting total internal storage amount.", th7);
                                lValueOf2 = null;
                            }
                            hVar.N = lValueOf2;
                            try {
                                lValueOf3 = Long.valueOf(statFs2.getAvailableBlocksLong() * statFs2.getBlockSizeLong());
                            } catch (Throwable th8) {
                                sentryAndroidOptions.getLogger().m(r5.ERROR, "Error getting unused internal storage amount.", th8);
                                lValueOf3 = null;
                            }
                            hVar.O = lValueOf3;
                        }
                        if (zIsCollectExternalStorageContext) {
                            externalFilesDir = context.getExternalFilesDir(null);
                            try {
                                externalFilesDirs = context.getExternalFilesDirs(null);
                                if (externalFilesDirs != null) {
                                    if (externalFilesDir != null) {
                                        absolutePath = externalFilesDir.getAbsolutePath();
                                    } else {
                                        absolutePath = null;
                                    }
                                    length = externalFilesDirs.length;
                                    i3 = 0;
                                    while (true) {
                                        if (i3 >= length) {
                                            file = externalFilesDirs[i3];
                                            if (file != null) {
                                                if (absolutePath != null) {
                                                    break;
                                                }
                                            }
                                            i3++;
                                        }
                                    }
                                    if (file != null) {
                                        statFs = new StatFs(file.getPath());
                                    } else {
                                        statFs = null;
                                    }
                                    if (statFs != null) {
                                        try {
                                            lValueOf = Long.valueOf(statFs.getBlockCountLong() * statFs.getBlockSizeLong());
                                        } catch (Throwable th9) {
                                            sentryAndroidOptions.getLogger().m(r5.ERROR, "Error getting total external storage amount.", th9);
                                            lValueOf = null;
                                        }
                                        hVar.P = lValueOf;
                                        try {
                                            lValueOf4 = Long.valueOf(statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong());
                                        } catch (Throwable th10) {
                                            sentryAndroidOptions.getLogger().m(r5.ERROR, "Error getting unused external storage amount.", th10);
                                        }
                                        hVar.Q = lValueOf4;
                                    }
                                } else {
                                    sentryAndroidOptions.getLogger().t(r5.INFO, "Not possible to read getExternalFilesDirs", new Object[0]);
                                }
                                file = null;
                                if (file != null) {
                                    statFs = new StatFs(file.getPath());
                                } else {
                                    statFs = null;
                                }
                            } catch (Throwable unused) {
                                sentryAndroidOptions.getLogger().t(r5.INFO, "Not possible to read external files directory", new Object[0]);
                            }
                            if (statFs != null) {
                                try {
                                    lValueOf = Long.valueOf(statFs.getBlockCountLong() * statFs.getBlockSizeLong());
                                } catch (Throwable th11) {
                                    sentryAndroidOptions.getLogger().m(r5.ERROR, "Error getting total external storage amount.", th11);
                                    lValueOf = null;
                                }
                                hVar.P = lValueOf;
                                try {
                                    lValueOf4 = Long.valueOf(statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong());
                                } catch (Throwable th12) {
                                    sentryAndroidOptions.getLogger().m(r5.ERROR, "Error getting unused external storage amount.", th12);
                                }
                                hVar.Q = lValueOf4;
                            }
                        }
                        if (hVar.Z == null) {
                            hVar.Z = sentryAndroidOptions.getConnectionStatusProvider().z();
                        }
                    }
                    return hVar;
                }
                displayMetrics = context.getResources().getDisplayMetrics();
            } catch (Throwable th13) {
                logger.m(r5.ERROR, "Error getting DisplayMetrics.", th13);
                displayMetrics = null;
            }
        } catch (Throwable th14) {
            th = th14;
        }
        hVar.H = gVar;
        bool = this.d;
        if (bool != null) {
            hVar.I = bool;
        }
        ILogger logger2 = sentryAndroidOptions.getLogger();
        if (displayMetrics != null) {
            hVar.R = Integer.valueOf(displayMetrics.widthPixels);
            hVar.S = Integer.valueOf(displayMetrics.heightPixels);
            hVar.T = Float.valueOf(displayMetrics.density);
            hVar.U = Integer.valueOf(displayMetrics.densityDpi);
        }
        try {
            date = new Date(System.currentTimeMillis() - SystemClock.elapsedRealtime());
        } catch (IllegalArgumentException e2) {
            sentryAndroidOptions.getLogger().k(r5.ERROR, e2, "Error getting the device's boot time.", new Object[0]);
            date = null;
        }
        hVar.V = date;
        if (Build.VERSION.SDK_INT >= 33) {
            locales = context.getResources().getConfiguration().getLocales();
            if (locales.isEmpty()) {
                locale2 = locales.get(0);
                if (locale2.getUnicodeLocaleType("tz") != null) {
                    timeZone = Calendar.getInstance(locale2).getTimeZone();
                } else {
                    timeZone = TimeZone.getDefault();
                }
            } else {
                timeZone = TimeZone.getDefault();
            }
        } else {
            timeZone = TimeZone.getDefault();
        }
        hVar.W = timeZone;
        if (hVar.X == null) {
            try {
                strA = e1.a(context);
            } catch (Throwable th15) {
                sentryAndroidOptions.getLogger().m(r5.ERROR, "Error getting installationId.", th15);
                strA = null;
            }
            hVar.X = strA;
        }
        locale = Locale.getDefault();
        if (hVar.Y == null) {
            hVar.Y = locale.toString();
        }
        arrayListA = io.sentry.android.core.internal.util.g.c.a();
        if (!arrayListA.isEmpty()) {
            hVar.c0 = Double.valueOf(((Integer) Collections.max(arrayListA)).doubleValue());
            hVar.b0 = Integer.valueOf(arrayListA.size());
        }
        hVar.J = this.h;
        if (z && sentryAndroidOptions.isCollectAdditionalContext()) {
            zIsCollectExternalStorageContext = sentryAndroidOptions.isCollectExternalStorageContext();
            intentFilter = new IntentFilter("android.intent.action.BATTERY_CHANGED");
            if (Build.VERSION.SDK_INT >= 33) {
                intentRegisterReceiver = m5.c(context, null, intentFilter, null);
            } else {
                intentRegisterReceiver = context.registerReceiver(null, intentFilter, null, null);
            }
            if (intentRegisterReceiver != null) {
                hVar.E = b(intentRegisterReceiver, sentryAndroidOptions);
                hVar.F = d(intentRegisterReceiver, sentryAndroidOptions);
                try {
                    intExtra = intentRegisterReceiver.getIntExtra("temperature", -1);
                    if (intExtra != -1) {
                        fValueOf = Float.valueOf(intExtra / 10.0f);
                    } else {
                        fValueOf = null;
                    }
                } catch (Throwable th16) {
                    sentryAndroidOptions.getLogger().m(r5.ERROR, "Error getting battery temperature.", th16);
                }
                hVar.a0 = fValueOf;
            }
            i2 = x0.a[sentryAndroidOptions.getConnectionStatusProvider().b0().ordinal()];
            if (i2 != 1) {
                bool2 = Boolean.FALSE;
            } else if (i2 != 2) {
                bool2 = null;
            } else {
                bool2 = Boolean.TRUE;
            }
            hVar.G = bool2;
            memoryInfoG = s0.g(context, sentryAndroidOptions.getLogger());
            if (memoryInfoG != null && z2) {
                hVar.K = Long.valueOf(memoryInfoG.availMem);
                hVar.M = Boolean.valueOf(memoryInfoG.lowMemory);
            }
            dataDirectory = Environment.getDataDirectory();
            if (dataDirectory != null) {
                statFs2 = new StatFs(dataDirectory.getPath());
                try {
                    lValueOf2 = Long.valueOf(statFs2.getBlockCountLong() * statFs2.getBlockSizeLong());
                } catch (Throwable th17) {
                    sentryAndroidOptions.getLogger().m(r5.ERROR, "Error getting total internal storage amount.", th17);
                    lValueOf2 = null;
                }
                hVar.N = lValueOf2;
                try {
                    lValueOf3 = Long.valueOf(statFs2.getAvailableBlocksLong() * statFs2.getBlockSizeLong());
                } catch (Throwable th18) {
                    sentryAndroidOptions.getLogger().m(r5.ERROR, "Error getting unused internal storage amount.", th18);
                    lValueOf3 = null;
                }
                hVar.O = lValueOf3;
            }
            if (zIsCollectExternalStorageContext) {
                externalFilesDir = context.getExternalFilesDir(null);
                try {
                    externalFilesDirs = context.getExternalFilesDirs(null);
                    if (externalFilesDirs != null) {
                        if (externalFilesDir != null) {
                            absolutePath = externalFilesDir.getAbsolutePath();
                        } else {
                            absolutePath = null;
                        }
                        length = externalFilesDirs.length;
                        i3 = 0;
                        while (true) {
                            if (i3 >= length) {
                                file = externalFilesDirs[i3];
                                if (file != null) {
                                    if (absolutePath != null || absolutePath.isEmpty() || !file.getAbsolutePath().contains(absolutePath)) {
                                        break;
                                        break;
                                        break;
                                    }
                                }
                                i3++;
                            }
                        }
                        if (file != null) {
                            statFs = new StatFs(file.getPath());
                        } else {
                            statFs = null;
                        }
                        if (statFs != null) {
                            try {
                                lValueOf = Long.valueOf(statFs.getBlockCountLong() * statFs.getBlockSizeLong());
                            } catch (Throwable th19) {
                                sentryAndroidOptions.getLogger().m(r5.ERROR, "Error getting total external storage amount.", th19);
                                lValueOf = null;
                            }
                            hVar.P = lValueOf;
                            try {
                                lValueOf4 = Long.valueOf(statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong());
                            } catch (Throwable th110) {
                                sentryAndroidOptions.getLogger().m(r5.ERROR, "Error getting unused external storage amount.", th110);
                            }
                            hVar.Q = lValueOf4;
                        }
                    } else {
                        sentryAndroidOptions.getLogger().t(r5.INFO, "Not possible to read getExternalFilesDirs", new Object[0]);
                    }
                    file = null;
                    if (file != null) {
                        statFs = new StatFs(file.getPath());
                    } else {
                        statFs = null;
                    }
                } catch (Throwable unused2) {
                    sentryAndroidOptions.getLogger().t(r5.INFO, "Not possible to read external files directory", new Object[0]);
                }
                if (statFs != null) {
                    try {
                        lValueOf = Long.valueOf(statFs.getBlockCountLong() * statFs.getBlockSizeLong());
                    } catch (Throwable th111) {
                        sentryAndroidOptions.getLogger().m(r5.ERROR, "Error getting total external storage amount.", th111);
                        lValueOf = null;
                    }
                    hVar.P = lValueOf;
                    try {
                        lValueOf4 = Long.valueOf(statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong());
                    } catch (Throwable th112) {
                        sentryAndroidOptions.getLogger().m(r5.ERROR, "Error getting unused external storage amount.", th112);
                    }
                    hVar.Q = lValueOf4;
                }
            }
            if (hVar.Z == null) {
                hVar.Z = sentryAndroidOptions.getConnectionStatusProvider().z();
            }
        }
        return hVar;
    }
}
