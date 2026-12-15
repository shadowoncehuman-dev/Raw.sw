package defpackage;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.SystemAlarmService;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class g9 {
    public static final String a = fa2.r("Alarms");

    public static void a(Context context, m58 m58Var, int i) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        String str = mm0.C;
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_DELAY_MET");
        mm0.d(intent, m58Var);
        PendingIntent service = PendingIntent.getService(context, i, intent, 603979776);
        if (service == null || alarmManager == null) {
            return;
        }
        fa2.m().a(a, "Cancelling existing alarm with (workSpecId, systemId) (" + m58Var + ", " + i + ")");
        alarmManager.cancel(service);
    }

    public static void b(Context context, WorkDatabase workDatabase, m58 m58Var, long j) {
        r57 r57VarY = workDatabase.y();
        q57 q57VarF = r57VarY.F(m58Var);
        if (q57VarF != null) {
            int i = q57VarF.c;
            a(context, m58Var, i);
            AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
            String str = mm0.C;
            Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
            intent.setAction("ACTION_DELAY_MET");
            mm0.d(intent, m58Var);
            PendingIntent service = PendingIntent.getService(context, i, intent, 201326592);
            if (alarmManager != null) {
                f9.a(alarmManager, 0, j, service);
                return;
            }
            return;
        }
        Object objT = workDatabase.t(new l60(1, new no2(workDatabase)));
        objT.getClass();
        int iIntValue = ((Number) objT).intValue();
        r57VarY.I(new q57(m58Var.a, m58Var.b, iIntValue));
        AlarmManager alarmManager2 = (AlarmManager) context.getSystemService("alarm");
        String str2 = mm0.C;
        Intent intent2 = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent2.setAction("ACTION_DELAY_MET");
        mm0.d(intent2, m58Var);
        PendingIntent service2 = PendingIntent.getService(context, iIntValue, intent2, 201326592);
        if (alarmManager2 != null) {
            f9.a(alarmManager2, 0, j, service2);
        }
    }
}
