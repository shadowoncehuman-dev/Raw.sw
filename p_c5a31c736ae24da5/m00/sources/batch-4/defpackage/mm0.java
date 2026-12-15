package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class mm0 implements lw1 {
    public static final String C = fa2.r("CommandHandler");
    public final ck4 A;
    public final dz6 B;
    public final Context x;
    public final HashMap y = new HashMap();
    public final Object z = new Object();

    public mm0(Context context, ck4 ck4Var, dz6 dz6Var) {
        this.x = context;
        this.A = ck4Var;
        this.B = dz6Var;
    }

    public static m58 c(Intent intent) {
        return new m58(intent.getStringExtra("KEY_WORKSPEC_ID"), intent.getIntExtra("KEY_WORKSPEC_GENERATION", 0));
    }

    public static void d(Intent intent, m58 m58Var) {
        intent.putExtra("KEY_WORKSPEC_ID", m58Var.a);
        intent.putExtra("KEY_WORKSPEC_GENERATION", m58Var.b);
    }

    public final void a(Intent intent, int i, g57 g57Var) {
        List<cz6> listJ;
        String action = intent.getAction();
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action)) {
            fa2.m().a(C, "Handling constraints changed " + intent);
            Context context = this.x;
            tr0 tr0Var = new tr0(context, this.A, i, g57Var);
            ArrayList<y58> arrayListE = g57Var.B.c.B().e();
            String str = br0.a;
            Iterator it = arrayListE.iterator();
            boolean z = false;
            boolean z2 = false;
            boolean z3 = false;
            boolean z4 = false;
            while (it.hasNext()) {
                rr0 rr0Var = ((y58) it.next()).j;
                z |= rr0Var.d;
                z2 |= rr0Var.b;
                z3 |= rr0Var.e;
                z4 |= rr0Var.a != 1;
                if (z && z2 && z3 && z4) {
                    break;
                }
            }
            String str2 = ConstraintProxyUpdateReceiver.a;
            Intent intent2 = new Intent("androidx.work.impl.background.systemalarm.UpdateProxies");
            intent2.setComponent(new ComponentName(context, (Class<?>) ConstraintProxyUpdateReceiver.class));
            intent2.putExtra("KEY_BATTERY_NOT_LOW_PROXY_ENABLED", z).putExtra("KEY_BATTERY_CHARGING_PROXY_ENABLED", z2).putExtra("KEY_STORAGE_NOT_LOW_PROXY_ENABLED", z3).putExtra("KEY_NETWORK_STATE_PROXY_ENABLED", z4);
            context.sendBroadcast(intent2);
            ArrayList<y58> arrayList = new ArrayList(arrayListE.size());
            tr0Var.a.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            for (y58 y58Var : arrayListE) {
                if (jCurrentTimeMillis >= y58Var.a() && (!y58Var.b() || tr0Var.c.a(y58Var))) {
                    arrayList.add(y58Var);
                }
            }
            for (y58 y58Var2 : arrayList) {
                String str3 = y58Var2.a;
                m58 m58VarR = hm5.R(y58Var2);
                Intent intent3 = new Intent(context, (Class<?>) SystemAlarmService.class);
                intent3.setAction("ACTION_DELAY_MET");
                d(intent3, m58VarR);
                fa2.m().a(tr0.d, "Creating a delay_met command for workSpec with id (" + str3 + ")");
                ((h30) g57Var.y.A).execute(new tg(g57Var, intent3, tr0Var.b, 2));
            }
            return;
        }
        if ("ACTION_RESCHEDULE".equals(action)) {
            fa2.m().a(C, "Handling reschedule " + intent + ", " + i);
            g57Var.B.d();
            return;
        }
        Bundle extras = intent.getExtras();
        String[] strArr = {"KEY_WORKSPEC_ID"};
        if (extras == null || extras.isEmpty() || extras.get(strArr[0]) == null) {
            fa2.m().k(C, "Invalid request for " + action + " , requires KEY_WORKSPEC_ID .");
            return;
        }
        if ("ACTION_SCHEDULE_WORK".equals(action)) {
            Context context2 = this.x;
            m58 m58VarC = c(intent);
            fa2 fa2VarM = fa2.m();
            String str4 = C;
            fa2VarM.a(str4, "Handling schedule work for " + m58VarC);
            WorkDatabase workDatabase = g57Var.B.c;
            workDatabase.c();
            try {
                y58 y58VarH = workDatabase.B().h(m58VarC.a);
                if (y58VarH == null) {
                    fa2.m().s(str4, "Skipping scheduling " + m58VarC + " because it's no longer in the DB");
                    return;
                }
                if (d37.a(y58VarH.b)) {
                    fa2.m().s(str4, "Skipping scheduling " + m58VarC + "because it is finished.");
                    return;
                }
                long jA = y58VarH.a();
                if (y58VarH.b()) {
                    fa2.m().a(str4, "Opportunistically setting an alarm for " + m58VarC + "at " + jA);
                    g9.b(context2, workDatabase, m58VarC, jA);
                    Intent intent4 = new Intent(context2, (Class<?>) SystemAlarmService.class);
                    intent4.setAction("ACTION_CONSTRAINTS_CHANGED");
                    ((h30) g57Var.y.A).execute(new tg(g57Var, intent4, i, 2));
                } else {
                    fa2.m().a(str4, "Setting up Alarms for " + m58VarC + "at " + jA);
                    g9.b(context2, workDatabase, m58VarC, jA);
                }
                workDatabase.u();
                return;
            } finally {
                workDatabase.h();
            }
        }
        if ("ACTION_DELAY_MET".equals(action)) {
            synchronized (this.z) {
                try {
                    m58 m58VarC2 = c(intent);
                    fa2 fa2VarM2 = fa2.m();
                    String str5 = C;
                    fa2VarM2.a(str5, "Handing delay met for " + m58VarC2);
                    if (this.y.containsKey(m58VarC2)) {
                        fa2.m().a(str5, "WorkSpec " + m58VarC2 + " is is already being handled for ACTION_DELAY_MET");
                    } else {
                        yc1 yc1Var = new yc1(this.x, i, g57Var, this.B.p(m58VarC2));
                        this.y.put(m58VarC2, yc1Var);
                        yc1Var.e();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return;
        }
        if (!"ACTION_STOP_WORK".equals(action)) {
            if (!"ACTION_EXECUTION_COMPLETED".equals(action)) {
                fa2.m().s(C, "Ignoring intent " + intent);
                return;
            }
            m58 m58VarC3 = c(intent);
            boolean z5 = intent.getExtras().getBoolean("KEY_NEEDS_RESCHEDULE");
            fa2.m().a(C, "Handling onExecutionCompleted " + intent + ", " + i);
            b(m58VarC3, z5);
            return;
        }
        dz6 dz6Var = this.B;
        Bundle extras2 = intent.getExtras();
        String string = extras2.getString("KEY_WORKSPEC_ID");
        if (extras2.containsKey("KEY_WORKSPEC_GENERATION")) {
            int i2 = extras2.getInt("KEY_WORKSPEC_GENERATION");
            ArrayList arrayList2 = new ArrayList(1);
            cz6 cz6VarI = dz6Var.i(new m58(string, i2));
            listJ = arrayList2;
            if (cz6VarI != null) {
                arrayList2.add(cz6VarI);
                listJ = arrayList2;
            }
        } else {
            listJ = dz6Var.j(string);
        }
        for (cz6 cz6Var : listJ) {
            fa2.m().a(C, "Handing stopWork work for " + string);
            b57 b57Var = g57Var.G;
            b57Var.getClass();
            cz6Var.getClass();
            b57Var.A(cz6Var, -512);
            m58 m58Var = cz6Var.a;
            Context context3 = this.x;
            WorkDatabase workDatabase2 = g57Var.B.c;
            String str6 = g9.a;
            r57 r57VarY = workDatabase2.y();
            q57 q57VarF = r57VarY.F(m58Var);
            if (q57VarF != null) {
                g9.a(context3, m58Var, q57VarF.c);
                fa2.m().a(g9.a, "Removing SystemIdInfo for workSpecId (" + m58Var + ")");
                String str7 = m58Var.a;
                int i3 = m58Var.b;
                WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) r57VarY.y;
                workDatabase_Impl.b();
                ml mlVar = (ml) r57VarY.A;
                aj2 aj2VarA = mlVar.a();
                if (str7 == null) {
                    aj2VarA.k(1);
                } else {
                    aj2VarA.u(1, str7);
                }
                aj2VarA.h(2, i3);
                workDatabase_Impl.c();
                try {
                    aj2VarA.i();
                    workDatabase_Impl.u();
                    workDatabase_Impl.h();
                    mlVar.d(aj2VarA);
                } catch (Throwable th2) {
                    workDatabase_Impl.h();
                    mlVar.d(aj2VarA);
                    throw th2;
                }
            }
            g57Var.b(m58Var, false);
        }
    }

    public final void b(m58 m58Var, boolean z) {
        synchronized (this.z) {
            try {
                yc1 yc1Var = (yc1) this.y.remove(m58Var);
                this.B.i(m58Var);
                if (yc1Var != null) {
                    yc1Var.f(z);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
