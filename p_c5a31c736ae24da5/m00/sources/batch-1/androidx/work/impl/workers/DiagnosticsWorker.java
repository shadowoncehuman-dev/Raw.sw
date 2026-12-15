package androidx.work.impl.workers;

import android.content.Context;
import android.database.Cursor;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import com.facebook.imageutils.JfifUtil;
import defpackage.a21;
import defpackage.b68;
import defpackage.ck4;
import defpackage.g07;
import java.util.ArrayList;
import java.util.TreeMap;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/work/impl/workers/DiagnosticsWorker;", "Landroidx/work/Worker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "parameters", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "work-runtime_release"}, k = 1, mv = {1, 8, JfifUtil.MARKER_ESCAPE_BYTE}, xi = 48)
public final class DiagnosticsWorker extends Worker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiagnosticsWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
    }

    @Override // androidx.work.Worker
    public final ht3 f() throws Throwable {
        Throwable th;
        i66 i66Var;
        r57 r57Var;
        s58 s58Var;
        d68 d68Var;
        o58 o58VarA = o58.a(this.x);
        o58VarA.getClass();
        WorkDatabase workDatabase = o58VarA.c;
        workDatabase.getClass();
        b68 b68VarB = workDatabase.B();
        s58 s58VarZ = workDatabase.z();
        d68 d68VarC = workDatabase.C();
        r57 r57VarY = workDatabase.y();
        ((ck4) o58VarA.b.g).getClass();
        long jCurrentTimeMillis = System.currentTimeMillis() - 86400000;
        b68VarB.getClass();
        TreeMap treeMap = i66.F;
        i66 i66VarC = j93.c(1, "SELECT * FROM workspec WHERE last_enqueue_time >= ? AND state IN (2, 3, 5) ORDER BY last_enqueue_time DESC");
        i66VarC.h(1, jCurrentTimeMillis);
        WorkDatabase_Impl workDatabase_Impl = b68VarB.a;
        workDatabase_Impl.b();
        Cursor cursorZ = g07.z(workDatabase_Impl, i66VarC);
        try {
            int iN = f66.n(cursorZ, "id");
            int iN2 = f66.n(cursorZ, "state");
            int iN3 = f66.n(cursorZ, "worker_class_name");
            int iN4 = f66.n(cursorZ, "input_merger_class_name");
            int iN5 = f66.n(cursorZ, "input");
            int iN6 = f66.n(cursorZ, "output");
            int iN7 = f66.n(cursorZ, "initial_delay");
            int iN8 = f66.n(cursorZ, "interval_duration");
            int iN9 = f66.n(cursorZ, "flex_duration");
            int iN10 = f66.n(cursorZ, "run_attempt_count");
            int iN11 = f66.n(cursorZ, "backoff_policy");
            i66Var = i66VarC;
            try {
                int iN12 = f66.n(cursorZ, "backoff_delay_duration");
                int iN13 = f66.n(cursorZ, "last_enqueue_time");
                int iN14 = f66.n(cursorZ, "minimum_retention_duration");
                int iN15 = f66.n(cursorZ, "schedule_requested_at");
                int iN16 = f66.n(cursorZ, "run_in_foreground");
                int iN17 = f66.n(cursorZ, "out_of_quota_policy");
                int iN18 = f66.n(cursorZ, "period_count");
                int iN19 = f66.n(cursorZ, "generation");
                int iN20 = f66.n(cursorZ, "next_schedule_time_override");
                int iN21 = f66.n(cursorZ, "next_schedule_time_override_generation");
                int iN22 = f66.n(cursorZ, "stop_reason");
                int iN23 = f66.n(cursorZ, "required_network_type");
                int iN24 = f66.n(cursorZ, "requires_charging");
                int iN25 = f66.n(cursorZ, "requires_device_idle");
                int iN26 = f66.n(cursorZ, "requires_battery_not_low");
                int iN27 = f66.n(cursorZ, "requires_storage_not_low");
                int iN28 = f66.n(cursorZ, "trigger_content_update_delay");
                int iN29 = f66.n(cursorZ, "trigger_max_content_delay");
                int iN30 = f66.n(cursorZ, "content_uri_triggers");
                int i = iN14;
                ArrayList arrayList = new ArrayList(cursorZ.getCount());
                while (cursorZ.moveToNext()) {
                    byte[] blob = null;
                    String string = cursorZ.isNull(iN) ? null : cursorZ.getString(iN);
                    int iU = qs5.u(cursorZ.getInt(iN2));
                    String string2 = cursorZ.isNull(iN3) ? null : cursorZ.getString(iN3);
                    String string3 = cursorZ.isNull(iN4) ? null : cursorZ.getString(iN4);
                    a21 a21VarA = a21.a(cursorZ.isNull(iN5) ? null : cursorZ.getBlob(iN5));
                    a21 a21VarA2 = a21.a(cursorZ.isNull(iN6) ? null : cursorZ.getBlob(iN6));
                    long j = cursorZ.getLong(iN7);
                    long j2 = cursorZ.getLong(iN8);
                    long j3 = cursorZ.getLong(iN9);
                    int i2 = cursorZ.getInt(iN10);
                    int iR = qs5.r(cursorZ.getInt(iN11));
                    long j4 = cursorZ.getLong(iN12);
                    long j5 = cursorZ.getLong(iN13);
                    int i3 = i;
                    long j6 = cursorZ.getLong(i3);
                    int i4 = iN10;
                    int i5 = iN15;
                    long j7 = cursorZ.getLong(i5);
                    iN15 = i5;
                    int i6 = iN16;
                    boolean z = cursorZ.getInt(i6) != 0;
                    iN16 = i6;
                    int i7 = iN17;
                    int iT = qs5.t(cursorZ.getInt(i7));
                    iN17 = i7;
                    int i8 = iN18;
                    int i9 = cursorZ.getInt(i8);
                    iN18 = i8;
                    int i10 = iN19;
                    int i11 = cursorZ.getInt(i10);
                    iN19 = i10;
                    int i12 = iN20;
                    long j8 = cursorZ.getLong(i12);
                    iN20 = i12;
                    int i13 = iN21;
                    int i14 = cursorZ.getInt(i13);
                    iN21 = i13;
                    int i15 = iN22;
                    int i16 = cursorZ.getInt(i15);
                    iN22 = i15;
                    int i17 = iN23;
                    int iS = qs5.s(cursorZ.getInt(i17));
                    iN23 = i17;
                    int i18 = iN24;
                    boolean z2 = cursorZ.getInt(i18) != 0;
                    iN24 = i18;
                    int i19 = iN25;
                    boolean z3 = cursorZ.getInt(i19) != 0;
                    iN25 = i19;
                    int i20 = iN26;
                    boolean z4 = cursorZ.getInt(i20) != 0;
                    iN26 = i20;
                    int i21 = iN27;
                    boolean z5 = cursorZ.getInt(i21) != 0;
                    iN27 = i21;
                    int i22 = iN28;
                    long j9 = cursorZ.getLong(i22);
                    iN28 = i22;
                    int i23 = iN29;
                    long j10 = cursorZ.getLong(i23);
                    iN29 = i23;
                    int i24 = iN30;
                    if (!cursorZ.isNull(i24)) {
                        blob = cursorZ.getBlob(i24);
                    }
                    iN30 = i24;
                    arrayList.add(new y58(string, iU, string2, string3, a21VarA, a21VarA2, j, j2, j3, new rr0(iS, z2, z3, z4, z5, j9, j10, qs5.e(blob)), i2, iR, j4, j5, j6, j7, z, iT, i9, i11, j8, i14, i16));
                    iN10 = i4;
                    i = i3;
                }
                cursorZ.close();
                i66Var.p();
                ArrayList arrayListD = b68VarB.d();
                ArrayList arrayListA = b68VarB.a();
                if (arrayList.isEmpty()) {
                    r57Var = r57VarY;
                    s58Var = s58VarZ;
                    d68Var = d68VarC;
                } else {
                    fa2 fa2VarM = fa2.m();
                    String str = fh1.a;
                    fa2VarM.p(str, "Recently completed work:\n\n");
                    r57Var = r57VarY;
                    s58Var = s58VarZ;
                    d68Var = d68VarC;
                    fa2.m().p(str, fh1.a(s58Var, d68Var, r57Var, arrayList));
                }
                if (!arrayListD.isEmpty()) {
                    fa2 fa2VarM2 = fa2.m();
                    String str2 = fh1.a;
                    fa2VarM2.p(str2, "Running work:\n\n");
                    fa2.m().p(str2, fh1.a(s58Var, d68Var, r57Var, arrayListD));
                }
                if (!arrayListA.isEmpty()) {
                    fa2 fa2VarM3 = fa2.m();
                    String str3 = fh1.a;
                    fa2VarM3.p(str3, "Enqueued work:\n\n");
                    fa2.m().p(str3, fh1.a(s58Var, d68Var, r57Var, arrayListA));
                }
                return new ht3(a21.c);
            } catch (Throwable th2) {
                th = th2;
                cursorZ.close();
                i66Var.p();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            i66Var = i66VarC;
        }
    }
}
