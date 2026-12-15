package defpackage;

import android.app.ActivityManager;
import android.app.AlarmManager;
import android.app.ApplicationExitInfo;
import android.app.PendingIntent;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteAccessPermException;
import android.database.sqlite.SQLiteCantOpenDatabaseException;
import android.database.sqlite.SQLiteConstraintException;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteDiskIOException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteTableLockedException;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import androidx.work.impl.utils.ForceStopRunnable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class rd2 implements Runnable {
    public static final String B = fa2.r("ForceStopRunnable");
    public static final long C = 315360000000L;
    public int A = 0;
    public final Context x;
    public final o58 y;
    public final jm4 z;

    public rd2(Context context, o58 o58Var) {
        this.x = context.getApplicationContext();
        this.y = o58Var;
        this.z = o58Var.g;
    }

    public static void c(Context context) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        int i = Build.VERSION.SDK_INT >= 31 ? 167772160 : 134217728;
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(context, (Class<?>) ForceStopRunnable.BroadcastReceiver.class));
        intent.setAction("ACTION_FORCE_STOP_RESCHEDULE");
        PendingIntent broadcast = PendingIntent.getBroadcast(context, -1, intent, i);
        long jCurrentTimeMillis = System.currentTimeMillis() + C;
        if (alarmManager != null) {
            alarmManager.setExact(0, jCurrentTimeMillis, broadcast);
        }
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0218 */
    /* JADX WARN: Code duplicated, block: B:109:0x0230 */
    /* JADX WARN: Code duplicated, block: B:145:? */
    public final void a() {
        int i;
        boolean z;
        Throwable e;
        jm4 jm4Var = this.z;
        o58 o58Var = this.y;
        WorkDatabase workDatabase = o58Var.c;
        hp0 hp0Var = o58Var.b;
        jm4 jm4Var2 = o58Var.g;
        WorkDatabase workDatabase2 = o58Var.c;
        String str = t57.C;
        Context context = this.x;
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        ArrayList<JobInfo> arrayListB = t57.b(context, jobScheduler);
        r57 r57VarY = workDatabase.y();
        r57VarY.getClass();
        TreeMap treeMap = i66.F;
        i66 i66VarC = j93.c(0, "SELECT DISTINCT work_spec_id FROM SystemIdInfo");
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) r57VarY.y;
        workDatabase_Impl.b();
        Cursor cursorZ = g07.z(workDatabase_Impl, i66VarC);
        try {
            ArrayList arrayList = new ArrayList(cursorZ.getCount());
            while (cursorZ.moveToNext()) {
                arrayList.add(cursorZ.isNull(0) ? null : cursorZ.getString(0));
            }
            cursorZ.close();
            i66VarC.p();
            HashSet hashSet = new HashSet(arrayListB != null ? arrayListB.size() : 0);
            if (arrayListB != null && !arrayListB.isEmpty()) {
                for (JobInfo jobInfo : arrayListB) {
                    m58 m58VarF = t57.f(jobInfo);
                    if (m58VarF != null) {
                        hashSet.add(m58VarF.a);
                    } else {
                        t57.a(jobScheduler, jobInfo.getId());
                    }
                }
            }
            Iterator it = arrayList.iterator();
            while (true) {
                i = 1;
                if (it.hasNext()) {
                    if (!hashSet.contains((String) it.next())) {
                        fa2.m().a(t57.C, "Reconciling jobs");
                        z = true;
                        break;
                    }
                } else {
                    z = false;
                    break;
                }
            }
            if (z) {
                workDatabase.c();
                try {
                    b68 b68VarB = workDatabase.B();
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        b68VarB.i(-1L, (String) it2.next());
                    }
                    workDatabase.u();
                    workDatabase.h();
                } catch (Throwable th) {
                    workDatabase.h();
                    throw th;
                }
            }
            b68 b68VarB2 = workDatabase2.B();
            t58 t58VarA = workDatabase2.A();
            workDatabase2.c();
            try {
                ArrayList arrayListD = b68VarB2.d();
                boolean zIsEmpty = arrayListD.isEmpty();
                if (!zIsEmpty) {
                    Iterator it3 = arrayListD.iterator();
                    while (it3.hasNext()) {
                        String str2 = ((y58) it3.next()).a;
                        b68VarB2.m(i, str2);
                        b68VarB2.n(-512, str2);
                        b68VarB2.i(-1L, str2);
                        i = 1;
                    }
                }
                WorkDatabase_Impl workDatabase_Impl2 = (WorkDatabase_Impl) t58VarA.y;
                workDatabase_Impl2.b();
                ml mlVar = (ml) t58VarA.A;
                aj2 aj2VarA = mlVar.a();
                workDatabase_Impl2.c();
                try {
                    aj2VarA.i();
                    workDatabase_Impl2.u();
                    workDatabase_Impl2.h();
                    mlVar.d(aj2VarA);
                    workDatabase2.u();
                    workDatabase2.h();
                    boolean z2 = !zIsEmpty || z;
                    Long lG0 = ((WorkDatabase) jm4Var2.y).x().G0("reschedule_needed");
                    String str3 = B;
                    if (lG0 != null && lG0.longValue() == 1) {
                        fa2.m().a(str3, "Rescheduling Workers.");
                        o58Var.d();
                        jm4Var2.getClass();
                        ((WorkDatabase) jm4Var2.y).x().K0(new aa5("reschedule_needed", 0L));
                        return;
                    }
                    try {
                        int i2 = Build.VERSION.SDK_INT;
                        int i3 = i2 >= 31 ? 570425344 : 536870912;
                        Intent intent = new Intent();
                        intent.setComponent(new ComponentName(context, (Class<?>) ForceStopRunnable.BroadcastReceiver.class));
                        intent.setAction("ACTION_FORCE_STOP_RESCHEDULE");
                        PendingIntent broadcast = PendingIntent.getBroadcast(context, -1, intent, i3);
                        if (i2 < 30) {
                            if (broadcast == null) {
                                c(context);
                                fa2.m().a(str3, "Application was force-stopped, rescheduling.");
                                o58Var.d();
                                ((ck4) hp0Var.g).getClass();
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                jm4Var.getClass();
                                ((WorkDatabase) jm4Var.y).x().K0(new aa5("last_force_stop_ms", Long.valueOf(jCurrentTimeMillis)));
                                return;
                            }
                            if (z2) {
                                fa2.m().a(str3, "Found unfinished work, scheduling it.");
                                td6.b(hp0Var, workDatabase2, o58Var.e);
                            }
                        }
                        if (broadcast != null) {
                            broadcast.cancel();
                        }
                        List listN = m5.n((ActivityManager) context.getSystemService("activity"));
                        if (listN != null && !listN.isEmpty()) {
                            Long lG1 = ((WorkDatabase) jm4Var.y).x().G0("last_force_stop_ms");
                            long jLongValue = lG1 != null ? lG1.longValue() : 0L;
                            for (int i4 = 0; i4 < listN.size(); i4++) {
                                ApplicationExitInfo applicationExitInfoE = m5.e(listN.get(i4));
                                if (m5.b(applicationExitInfoE) == 10 && m5.d(applicationExitInfoE) >= jLongValue) {
                                    fa2.m().a(str3, "Application was force-stopped, rescheduling.");
                                    o58Var.d();
                                    ((ck4) hp0Var.g).getClass();
                                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                                    jm4Var.getClass();
                                    ((WorkDatabase) jm4Var.y).x().K0(new aa5("last_force_stop_ms", Long.valueOf(jCurrentTimeMillis2)));
                                    return;
                                }
                            }
                        }
                        if (z2) {
                            fa2.m().a(str3, "Found unfinished work, scheduling it.");
                            td6.b(hp0Var, workDatabase2, o58Var.e);
                        }
                    } catch (IllegalArgumentException e2) {
                        e = e2;
                        if (fa2.m().x <= 5) {
                            Log.w(str3, "Ignoring exception", e);
                        }
                    } catch (SecurityException e3) {
                        e = e3;
                        if (fa2.m().x <= 5) {
                            Log.w(str3, "Ignoring exception", e);
                        }
                    }
                } catch (Throwable th2) {
                    workDatabase_Impl2.h();
                    mlVar.d(aj2VarA);
                    throw th2;
                }
            } catch (Throwable th3) {
                workDatabase2.h();
                throw th3;
            }
        } catch (Throwable th4) {
            cursorZ.close();
            i66VarC.p();
            throw th4;
        }
    }

    public final boolean b() {
        hp0 hp0Var = this.y.b;
        hp0Var.getClass();
        boolean zIsEmpty = TextUtils.isEmpty(null);
        String str = B;
        if (zIsEmpty) {
            fa2.m().a(str, "The default process name was not specified.");
            return true;
        }
        boolean zA = qb5.a(this.x, hp0Var);
        fa2.m().a(str, "Is default app process = " + zA);
        return zA;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context = this.x;
        String str = B;
        o58 o58Var = this.y;
        try {
            if (!b()) {
                o58Var.c();
                return;
            }
            while (true) {
                try {
                    v05.T(context);
                    fa2.m().a(str, "Performing cleanup operations.");
                    try {
                        a();
                        o58Var.c();
                        return;
                    } catch (SQLiteAccessPermException | SQLiteCantOpenDatabaseException | SQLiteConstraintException | SQLiteDatabaseCorruptException | SQLiteDatabaseLockedException | SQLiteDiskIOException | SQLiteTableLockedException e) {
                        int i = this.A + 1;
                        this.A = i;
                        if (i >= 3) {
                            String str2 = xq7.C(context) ? "The file system on the device is in a bad state. WorkManager cannot access the app's internal data store." : "WorkManager can't be accessed from direct boot, because credential encrypted storage isn't accessible.\nDon't access or initialise WorkManager from directAware components. See https://developer.android.com/training/articles/direct-boot";
                            fa2.m().l(str, str2, e);
                            IllegalStateException illegalStateException = new IllegalStateException(str2, e);
                            o58Var.b.getClass();
                            throw illegalStateException;
                        }
                        long j = ((long) i) * 300;
                        String str3 = "Retrying after " + j;
                        if (fa2.m().x <= 3) {
                            Log.d(str, str3, e);
                        }
                        try {
                            Thread.sleep(((long) this.A) * 300);
                        } catch (InterruptedException unused) {
                        }
                    }
                } catch (SQLiteException e2) {
                    fa2.m().k(str, "Unexpected SQLite exception during migrations");
                    IllegalStateException illegalStateException2 = new IllegalStateException("Unexpected SQLite exception during migrations", e2);
                    o58Var.b.getClass();
                    throw illegalStateException2;
                }
            }
        } catch (Throwable th) {
            o58Var.c();
            throw th;
        }
    }
}
