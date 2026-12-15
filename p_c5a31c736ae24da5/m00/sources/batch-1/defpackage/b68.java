package defpackage;

import android.database.Cursor;
import androidx.work.impl.WorkDatabase_Impl;
import java.util.ArrayList;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b68 {
    public final WorkDatabase_Impl a;
    public final ae1 b;
    public final ml c;
    public final ml d;
    public final ml e;
    public final ml f;
    public final a68 g;
    public final a68 h;
    public final a68 i;
    public final ml j;
    public final ml k;
    public final ml l;
    public final ml m;
    public final ml n;

    public b68(WorkDatabase_Impl workDatabase_Impl) {
        this.a = workDatabase_Impl;
        this.b = new ae1(workDatabase_Impl, false, 5);
        new z58(workDatabase_Impl);
        this.c = new ml(workDatabase_Impl, 26);
        this.d = new ml(workDatabase_Impl, 27);
        this.e = new ml(workDatabase_Impl, 28);
        this.f = new ml(workDatabase_Impl, 29);
        this.g = new a68(workDatabase_Impl, 0);
        this.h = new a68(workDatabase_Impl, 1);
        this.i = new a68(workDatabase_Impl, 2);
        this.j = new ml(workDatabase_Impl, 18);
        new ml(workDatabase_Impl, 19);
        this.k = new ml(workDatabase_Impl, 20);
        this.l = new ml(workDatabase_Impl, 21);
        this.m = new ml(workDatabase_Impl, 22);
        new ml(workDatabase_Impl, 23);
        new ml(workDatabase_Impl, 24);
        this.n = new ml(workDatabase_Impl, 25);
    }

    public final ArrayList a() throws Throwable {
        Throwable th;
        i66 i66Var;
        TreeMap treeMap = i66.F;
        i66 i66VarC = j93.c(1, "SELECT * FROM workspec WHERE state=0 ORDER BY last_enqueue_time LIMIT ?");
        i66VarC.h(1, 200L);
        WorkDatabase_Impl workDatabase_Impl = this.a;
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
            int iN12 = f66.n(cursorZ, "backoff_delay_duration");
            int iN13 = f66.n(cursorZ, "last_enqueue_time");
            int iN14 = f66.n(cursorZ, "minimum_retention_duration");
            i66Var = i66VarC;
            try {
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
                    i = i3;
                    int i4 = iN15;
                    long j7 = cursorZ.getLong(i4);
                    iN15 = i4;
                    int i5 = iN16;
                    boolean z = cursorZ.getInt(i5) != 0;
                    iN16 = i5;
                    int i6 = iN17;
                    int iT = qs5.t(cursorZ.getInt(i6));
                    iN17 = i6;
                    int i7 = iN18;
                    int i8 = cursorZ.getInt(i7);
                    iN18 = i7;
                    int i9 = iN19;
                    int i10 = cursorZ.getInt(i9);
                    iN19 = i9;
                    int i11 = iN20;
                    long j8 = cursorZ.getLong(i11);
                    iN20 = i11;
                    int i12 = iN21;
                    int i13 = cursorZ.getInt(i12);
                    iN21 = i12;
                    int i14 = iN22;
                    int i15 = cursorZ.getInt(i14);
                    iN22 = i14;
                    int i16 = iN23;
                    int iS = qs5.s(cursorZ.getInt(i16));
                    iN23 = i16;
                    int i17 = iN24;
                    boolean z2 = cursorZ.getInt(i17) != 0;
                    iN24 = i17;
                    int i18 = iN25;
                    boolean z3 = cursorZ.getInt(i18) != 0;
                    iN25 = i18;
                    int i19 = iN26;
                    boolean z4 = cursorZ.getInt(i19) != 0;
                    iN26 = i19;
                    int i20 = iN27;
                    boolean z5 = cursorZ.getInt(i20) != 0;
                    iN27 = i20;
                    int i21 = iN28;
                    long j9 = cursorZ.getLong(i21);
                    iN28 = i21;
                    int i22 = iN29;
                    long j10 = cursorZ.getLong(i22);
                    iN29 = i22;
                    int i23 = iN30;
                    if (!cursorZ.isNull(i23)) {
                        blob = cursorZ.getBlob(i23);
                    }
                    iN30 = i23;
                    arrayList.add(new y58(string, iU, string2, string3, a21VarA, a21VarA2, j, j2, j3, new rr0(iS, z2, z3, z4, z5, j9, j10, qs5.e(blob)), i2, iR, j4, j5, j6, j7, z, iT, i8, i10, j8, i13, i15));
                }
                cursorZ.close();
                i66Var.p();
                return arrayList;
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

    public final ArrayList b(int i) throws Throwable {
        Throwable th;
        i66 i66Var;
        TreeMap treeMap = i66.F;
        i66 i66VarC = j93.c(1, "SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 ORDER BY last_enqueue_time LIMIT (SELECT MAX(?-COUNT(*), 0) FROM workspec WHERE schedule_requested_at<>-1 AND LENGTH(content_uri_triggers)=0 AND state NOT IN (2, 3, 5))");
        i66VarC.h(1, i);
        WorkDatabase_Impl workDatabase_Impl = this.a;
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
            int iN12 = f66.n(cursorZ, "backoff_delay_duration");
            int iN13 = f66.n(cursorZ, "last_enqueue_time");
            int iN14 = f66.n(cursorZ, "minimum_retention_duration");
            i66Var = i66VarC;
            try {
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
                int i2 = iN14;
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
                    int i3 = cursorZ.getInt(iN10);
                    int iR = qs5.r(cursorZ.getInt(iN11));
                    long j4 = cursorZ.getLong(iN12);
                    long j5 = cursorZ.getLong(iN13);
                    int i4 = i2;
                    long j6 = cursorZ.getLong(i4);
                    i2 = i4;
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
                    arrayList.add(new y58(string, iU, string2, string3, a21VarA, a21VarA2, j, j2, j3, new rr0(iS, z2, z3, z4, z5, j9, j10, qs5.e(blob)), i3, iR, j4, j5, j6, j7, z, iT, i9, i11, j8, i14, i16));
                }
                cursorZ.close();
                i66Var.p();
                return arrayList;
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

    public final ArrayList c() throws Throwable {
        Throwable th;
        i66 i66Var;
        TreeMap treeMap = i66.F;
        i66 i66VarC = j93.c(0, "SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 AND LENGTH(content_uri_triggers)<>0 ORDER BY last_enqueue_time");
        WorkDatabase_Impl workDatabase_Impl = this.a;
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
            int iN12 = f66.n(cursorZ, "backoff_delay_duration");
            int iN13 = f66.n(cursorZ, "last_enqueue_time");
            int iN14 = f66.n(cursorZ, "minimum_retention_duration");
            i66Var = i66VarC;
            try {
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
                    i = i3;
                    int i4 = iN15;
                    long j7 = cursorZ.getLong(i4);
                    iN15 = i4;
                    int i5 = iN16;
                    boolean z = cursorZ.getInt(i5) != 0;
                    iN16 = i5;
                    int i6 = iN17;
                    int iT = qs5.t(cursorZ.getInt(i6));
                    iN17 = i6;
                    int i7 = iN18;
                    int i8 = cursorZ.getInt(i7);
                    iN18 = i7;
                    int i9 = iN19;
                    int i10 = cursorZ.getInt(i9);
                    iN19 = i9;
                    int i11 = iN20;
                    long j8 = cursorZ.getLong(i11);
                    iN20 = i11;
                    int i12 = iN21;
                    int i13 = cursorZ.getInt(i12);
                    iN21 = i12;
                    int i14 = iN22;
                    int i15 = cursorZ.getInt(i14);
                    iN22 = i14;
                    int i16 = iN23;
                    int iS = qs5.s(cursorZ.getInt(i16));
                    iN23 = i16;
                    int i17 = iN24;
                    boolean z2 = cursorZ.getInt(i17) != 0;
                    iN24 = i17;
                    int i18 = iN25;
                    boolean z3 = cursorZ.getInt(i18) != 0;
                    iN25 = i18;
                    int i19 = iN26;
                    boolean z4 = cursorZ.getInt(i19) != 0;
                    iN26 = i19;
                    int i20 = iN27;
                    boolean z5 = cursorZ.getInt(i20) != 0;
                    iN27 = i20;
                    int i21 = iN28;
                    long j9 = cursorZ.getLong(i21);
                    iN28 = i21;
                    int i22 = iN29;
                    long j10 = cursorZ.getLong(i22);
                    iN29 = i22;
                    int i23 = iN30;
                    if (!cursorZ.isNull(i23)) {
                        blob = cursorZ.getBlob(i23);
                    }
                    iN30 = i23;
                    arrayList.add(new y58(string, iU, string2, string3, a21VarA, a21VarA2, j, j2, j3, new rr0(iS, z2, z3, z4, z5, j9, j10, qs5.e(blob)), i2, iR, j4, j5, j6, j7, z, iT, i8, i10, j8, i13, i15));
                }
                cursorZ.close();
                i66Var.p();
                return arrayList;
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

    public final ArrayList d() throws Throwable {
        Throwable th;
        i66 i66Var;
        TreeMap treeMap = i66.F;
        i66 i66VarC = j93.c(0, "SELECT * FROM workspec WHERE state=1");
        WorkDatabase_Impl workDatabase_Impl = this.a;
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
            int iN12 = f66.n(cursorZ, "backoff_delay_duration");
            int iN13 = f66.n(cursorZ, "last_enqueue_time");
            int iN14 = f66.n(cursorZ, "minimum_retention_duration");
            i66Var = i66VarC;
            try {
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
                    i = i3;
                    int i4 = iN15;
                    long j7 = cursorZ.getLong(i4);
                    iN15 = i4;
                    int i5 = iN16;
                    boolean z = cursorZ.getInt(i5) != 0;
                    iN16 = i5;
                    int i6 = iN17;
                    int iT = qs5.t(cursorZ.getInt(i6));
                    iN17 = i6;
                    int i7 = iN18;
                    int i8 = cursorZ.getInt(i7);
                    iN18 = i7;
                    int i9 = iN19;
                    int i10 = cursorZ.getInt(i9);
                    iN19 = i9;
                    int i11 = iN20;
                    long j8 = cursorZ.getLong(i11);
                    iN20 = i11;
                    int i12 = iN21;
                    int i13 = cursorZ.getInt(i12);
                    iN21 = i12;
                    int i14 = iN22;
                    int i15 = cursorZ.getInt(i14);
                    iN22 = i14;
                    int i16 = iN23;
                    int iS = qs5.s(cursorZ.getInt(i16));
                    iN23 = i16;
                    int i17 = iN24;
                    boolean z2 = cursorZ.getInt(i17) != 0;
                    iN24 = i17;
                    int i18 = iN25;
                    boolean z3 = cursorZ.getInt(i18) != 0;
                    iN25 = i18;
                    int i19 = iN26;
                    boolean z4 = cursorZ.getInt(i19) != 0;
                    iN26 = i19;
                    int i20 = iN27;
                    boolean z5 = cursorZ.getInt(i20) != 0;
                    iN27 = i20;
                    int i21 = iN28;
                    long j9 = cursorZ.getLong(i21);
                    iN28 = i21;
                    int i22 = iN29;
                    long j10 = cursorZ.getLong(i22);
                    iN29 = i22;
                    int i23 = iN30;
                    if (!cursorZ.isNull(i23)) {
                        blob = cursorZ.getBlob(i23);
                    }
                    iN30 = i23;
                    arrayList.add(new y58(string, iU, string2, string3, a21VarA, a21VarA2, j, j2, j3, new rr0(iS, z2, z3, z4, z5, j9, j10, qs5.e(blob)), i2, iR, j4, j5, j6, j7, z, iT, i8, i10, j8, i13, i15));
                }
                cursorZ.close();
                i66Var.p();
                return arrayList;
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

    public final ArrayList e() throws Throwable {
        Throwable th;
        i66 i66Var;
        TreeMap treeMap = i66.F;
        i66 i66VarC = j93.c(0, "SELECT * FROM workspec WHERE state=0 AND schedule_requested_at<>-1");
        WorkDatabase_Impl workDatabase_Impl = this.a;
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
            int iN12 = f66.n(cursorZ, "backoff_delay_duration");
            int iN13 = f66.n(cursorZ, "last_enqueue_time");
            int iN14 = f66.n(cursorZ, "minimum_retention_duration");
            i66Var = i66VarC;
            try {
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
                    i = i3;
                    int i4 = iN15;
                    long j7 = cursorZ.getLong(i4);
                    iN15 = i4;
                    int i5 = iN16;
                    boolean z = cursorZ.getInt(i5) != 0;
                    iN16 = i5;
                    int i6 = iN17;
                    int iT = qs5.t(cursorZ.getInt(i6));
                    iN17 = i6;
                    int i7 = iN18;
                    int i8 = cursorZ.getInt(i7);
                    iN18 = i7;
                    int i9 = iN19;
                    int i10 = cursorZ.getInt(i9);
                    iN19 = i9;
                    int i11 = iN20;
                    long j8 = cursorZ.getLong(i11);
                    iN20 = i11;
                    int i12 = iN21;
                    int i13 = cursorZ.getInt(i12);
                    iN21 = i12;
                    int i14 = iN22;
                    int i15 = cursorZ.getInt(i14);
                    iN22 = i14;
                    int i16 = iN23;
                    int iS = qs5.s(cursorZ.getInt(i16));
                    iN23 = i16;
                    int i17 = iN24;
                    boolean z2 = cursorZ.getInt(i17) != 0;
                    iN24 = i17;
                    int i18 = iN25;
                    boolean z3 = cursorZ.getInt(i18) != 0;
                    iN25 = i18;
                    int i19 = iN26;
                    boolean z4 = cursorZ.getInt(i19) != 0;
                    iN26 = i19;
                    int i20 = iN27;
                    boolean z5 = cursorZ.getInt(i20) != 0;
                    iN27 = i20;
                    int i21 = iN28;
                    long j9 = cursorZ.getLong(i21);
                    iN28 = i21;
                    int i22 = iN29;
                    long j10 = cursorZ.getLong(i22);
                    iN29 = i22;
                    int i23 = iN30;
                    if (!cursorZ.isNull(i23)) {
                        blob = cursorZ.getBlob(i23);
                    }
                    iN30 = i23;
                    arrayList.add(new y58(string, iU, string2, string3, a21VarA, a21VarA2, j, j2, j3, new rr0(iS, z2, z3, z4, z5, j9, j10, qs5.e(blob)), i2, iR, j4, j5, j6, j7, z, iT, i8, i10, j8, i13, i15));
                }
                cursorZ.close();
                i66Var.p();
                return arrayList;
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

    public final int f(String str) {
        TreeMap treeMap = i66.F;
        i66 i66VarC = j93.c(1, "SELECT state FROM workspec WHERE id=?");
        if (str == null) {
            i66VarC.k(1);
        } else {
            i66VarC.u(1, str);
        }
        WorkDatabase_Impl workDatabase_Impl = this.a;
        workDatabase_Impl.b();
        Cursor cursorZ = g07.z(workDatabase_Impl, i66VarC);
        try {
            int iU = 0;
            if (cursorZ.moveToFirst()) {
                Integer numValueOf = cursorZ.isNull(0) ? null : Integer.valueOf(cursorZ.getInt(0));
                if (numValueOf != null) {
                    iU = qs5.u(numValueOf.intValue());
                }
            }
            return iU;
        } finally {
            cursorZ.close();
            i66VarC.p();
        }
    }

    public final ArrayList g(String str) {
        TreeMap treeMap = i66.F;
        i66 i66VarC = j93.c(1, "SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM workname WHERE name=?)");
        if (str == null) {
            i66VarC.k(1);
        } else {
            i66VarC.u(1, str);
        }
        WorkDatabase_Impl workDatabase_Impl = this.a;
        workDatabase_Impl.b();
        Cursor cursorZ = g07.z(workDatabase_Impl, i66VarC);
        try {
            ArrayList arrayList = new ArrayList(cursorZ.getCount());
            while (cursorZ.moveToNext()) {
                arrayList.add(cursorZ.isNull(0) ? null : cursorZ.getString(0));
            }
            return arrayList;
        } finally {
            cursorZ.close();
            i66VarC.p();
        }
    }

    public final y58 h(String str) throws Throwable {
        Throwable th;
        i66 i66Var;
        TreeMap treeMap = i66.F;
        i66 i66VarC = j93.c(1, "SELECT * FROM workspec WHERE id=?");
        if (str == null) {
            i66VarC.k(1);
        } else {
            i66VarC.u(1, str);
        }
        WorkDatabase_Impl workDatabase_Impl = this.a;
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
            int iN12 = f66.n(cursorZ, "backoff_delay_duration");
            int iN13 = f66.n(cursorZ, "last_enqueue_time");
            int iN14 = f66.n(cursorZ, "minimum_retention_duration");
            i66Var = i66VarC;
            try {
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
                y58 y58Var = null;
                byte[] blob = null;
                if (cursorZ.moveToFirst()) {
                    String string = cursorZ.isNull(iN) ? null : cursorZ.getString(iN);
                    int iU = qs5.u(cursorZ.getInt(iN2));
                    String string2 = cursorZ.isNull(iN3) ? null : cursorZ.getString(iN3);
                    String string3 = cursorZ.isNull(iN4) ? null : cursorZ.getString(iN4);
                    a21 a21VarA = a21.a(cursorZ.isNull(iN5) ? null : cursorZ.getBlob(iN5));
                    a21 a21VarA2 = a21.a(cursorZ.isNull(iN6) ? null : cursorZ.getBlob(iN6));
                    long j = cursorZ.getLong(iN7);
                    long j2 = cursorZ.getLong(iN8);
                    long j3 = cursorZ.getLong(iN9);
                    int i = cursorZ.getInt(iN10);
                    int iR = qs5.r(cursorZ.getInt(iN11));
                    long j4 = cursorZ.getLong(iN12);
                    long j5 = cursorZ.getLong(iN13);
                    long j6 = cursorZ.getLong(iN14);
                    long j7 = cursorZ.getLong(iN15);
                    boolean z = cursorZ.getInt(iN16) != 0;
                    int iT = qs5.t(cursorZ.getInt(iN17));
                    int i2 = cursorZ.getInt(iN18);
                    int i3 = cursorZ.getInt(iN19);
                    long j8 = cursorZ.getLong(iN20);
                    int i4 = cursorZ.getInt(iN21);
                    int i5 = cursorZ.getInt(iN22);
                    int iS = qs5.s(cursorZ.getInt(iN23));
                    boolean z2 = cursorZ.getInt(iN24) != 0;
                    boolean z3 = cursorZ.getInt(iN25) != 0;
                    boolean z4 = cursorZ.getInt(iN26) != 0;
                    boolean z5 = cursorZ.getInt(iN27) != 0;
                    long j9 = cursorZ.getLong(iN28);
                    long j10 = cursorZ.getLong(iN29);
                    if (!cursorZ.isNull(iN30)) {
                        blob = cursorZ.getBlob(iN30);
                    }
                    y58Var = new y58(string, iU, string2, string3, a21VarA, a21VarA2, j, j2, j3, new rr0(iS, z2, z3, z4, z5, j9, j10, qs5.e(blob)), i, iR, j4, j5, j6, j7, z, iT, i2, i3, j8, i4, i5);
                }
                cursorZ.close();
                i66Var.p();
                return y58Var;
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

    public final void i(long j, String str) {
        WorkDatabase_Impl workDatabase_Impl = this.a;
        workDatabase_Impl.b();
        ml mlVar = this.l;
        aj2 aj2VarA = mlVar.a();
        aj2VarA.h(1, j);
        if (str == null) {
            aj2VarA.k(2);
        } else {
            aj2VarA.u(2, str);
        }
        workDatabase_Impl.c();
        try {
            aj2VarA.i();
            workDatabase_Impl.u();
        } finally {
            workDatabase_Impl.h();
            mlVar.d(aj2VarA);
        }
    }

    public final void j(int i, String str) {
        WorkDatabase_Impl workDatabase_Impl = this.a;
        workDatabase_Impl.b();
        ml mlVar = this.k;
        aj2 aj2VarA = mlVar.a();
        if (str == null) {
            aj2VarA.k(1);
        } else {
            aj2VarA.u(1, str);
        }
        aj2VarA.h(2, i);
        workDatabase_Impl.c();
        try {
            aj2VarA.i();
            workDatabase_Impl.u();
        } finally {
            workDatabase_Impl.h();
            mlVar.d(aj2VarA);
        }
    }

    public final void k(long j, String str) {
        WorkDatabase_Impl workDatabase_Impl = this.a;
        workDatabase_Impl.b();
        a68 a68Var = this.h;
        aj2 aj2VarA = a68Var.a();
        aj2VarA.h(1, j);
        if (str == null) {
            aj2VarA.k(2);
        } else {
            aj2VarA.u(2, str);
        }
        workDatabase_Impl.c();
        try {
            aj2VarA.i();
            workDatabase_Impl.u();
        } finally {
            workDatabase_Impl.h();
            a68Var.d(aj2VarA);
        }
    }

    public final void l(String str, a21 a21Var) throws Throwable {
        WorkDatabase_Impl workDatabase_Impl = this.a;
        workDatabase_Impl.b();
        a68 a68Var = this.g;
        aj2 aj2VarA = a68Var.a();
        byte[] bArrB = a21.b(a21Var);
        if (bArrB == null) {
            aj2VarA.k(1);
        } else {
            aj2VarA.X(bArrB, 1);
        }
        if (str == null) {
            aj2VarA.k(2);
        } else {
            aj2VarA.u(2, str);
        }
        workDatabase_Impl.c();
        try {
            aj2VarA.i();
            workDatabase_Impl.u();
        } finally {
            workDatabase_Impl.h();
            a68Var.d(aj2VarA);
        }
    }

    public final void m(int i, String str) {
        WorkDatabase_Impl workDatabase_Impl = this.a;
        workDatabase_Impl.b();
        ml mlVar = this.d;
        aj2 aj2VarA = mlVar.a();
        aj2VarA.h(1, qs5.P(i));
        if (str == null) {
            aj2VarA.k(2);
        } else {
            aj2VarA.u(2, str);
        }
        workDatabase_Impl.c();
        try {
            aj2VarA.i();
            workDatabase_Impl.u();
        } finally {
            workDatabase_Impl.h();
            mlVar.d(aj2VarA);
        }
    }

    public final void n(int i, String str) {
        WorkDatabase_Impl workDatabase_Impl = this.a;
        workDatabase_Impl.b();
        ml mlVar = this.n;
        aj2 aj2VarA = mlVar.a();
        aj2VarA.h(1, i);
        if (str == null) {
            aj2VarA.k(2);
        } else {
            aj2VarA.u(2, str);
        }
        workDatabase_Impl.c();
        try {
            aj2VarA.i();
            workDatabase_Impl.u();
        } finally {
            workDatabase_Impl.h();
            mlVar.d(aj2VarA);
        }
    }
}
