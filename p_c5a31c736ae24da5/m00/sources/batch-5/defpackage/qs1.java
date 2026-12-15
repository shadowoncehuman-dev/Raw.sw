package defpackage;

import android.database.Cursor;
import android.os.Build;
import android.text.TextUtils;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.TreeMap;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class qs1 implements Runnable {
    public static final String z = fa2.r("EnqueueRunnable");
    public final i58 x;
    public final d68 y;

    public qs1(i58 i58Var) {
        d68 d68Var = new d68(1);
        this.x = i58Var;
        this.y = d68Var;
    }

    /* JADX WARN: Code duplicated, block: B:109:0x0278 */
    /* JADX WARN: Code duplicated, block: B:115:0x0291 */
    /* JADX WARN: Code duplicated, block: B:117:0x0295 */
    /* JADX WARN: Code duplicated, block: B:126:0x02e3 */
    /* JADX WARN: Code duplicated, block: B:133:0x030d */
    /* JADX WARN: Code duplicated, block: B:173:0x033a */
    /* JADX WARN: Code duplicated, block: B:78:0x0183 */
    /* JADX WARN: Code duplicated, block: B:87:0x01a2 */
    /* JADX WARN: Code duplicated, block: B:90:0x01ab */
    /* JADX WARN: Code duplicated, block: B:91:0x01ad */
    /* JADX WARN: Code duplicated, block: B:94:0x01c2 */
    /* JADX WARN: Instruction removed from duplicated block: B:115:0x0291, please report this as an issue */
    public static boolean a(i58 i58Var) throws Throwable {
        boolean z2;
        boolean z3;
        boolean z4;
        List<nx4> list;
        Throwable th;
        boolean z5;
        boolean z6;
        boolean z7;
        y58 y58Var;
        UUID uuid;
        boolean z8;
        boolean z9;
        b68 b68VarB;
        boolean z10;
        o58 o58Var;
        boolean z11;
        WorkDatabase_Impl workDatabase_Impl;
        d68 d68VarC;
        String string;
        Iterator it;
        s58 s58VarZ;
        r58 r58Var;
        WorkDatabase_Impl workDatabase_Impl2;
        c68 c68Var;
        WorkDatabase_Impl workDatabase_Impl3;
        int i;
        wd1 wd1Var;
        be1 be1VarW;
        WorkDatabase_Impl workDatabase_Impl4;
        String str;
        i58Var.getClass();
        HashSet hashSetB = i58.b(i58Var);
        o58 o58Var2 = i58Var.a;
        List list2 = i58Var.c;
        String[] strArr = (String[]) hashSetB.toArray(new String[0]);
        String str2 = i58Var.b;
        ((ck4) o58Var2.b.g).getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        WorkDatabase workDatabase = o58Var2.c;
        boolean z12 = strArr != null && strArr.length > 0;
        if (z12) {
            int length = strArr.length;
            int i2 = 0;
            z3 = false;
            z4 = false;
            z2 = true;
            while (true) {
                if (i2 < length) {
                    String str3 = strArr[i2];
                    y58 y58VarH = workDatabase.B().h(str3);
                    if (y58VarH == null) {
                        fa2.m().k(z, "Prerequisite " + str3 + " doesn't exist; not enqueuing");
                        z7 = true;
                    } else {
                        int i3 = y58VarH.b;
                        z2 &= i3 == 3;
                        if (i3 == 4) {
                            z4 = true;
                        } else if (i3 == 6) {
                            z3 = true;
                        }
                        i2++;
                    }
                }
                z6 = false;
                i58Var.f = z7;
                return z6;
            }
        }
        z2 = true;
        z3 = false;
        z4 = false;
        boolean zIsEmpty = TextUtils.isEmpty(str2);
        if (!zIsEmpty && !z12) {
            WorkDatabase_Impl workDatabase_Impl5 = workDatabase.B().a;
            TreeMap treeMap = i66.F;
            th = null;
            i66 i66VarC = j93.c(1, "SELECT id, state FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)");
            if (str2 == null) {
                i66VarC.k(1);
            } else {
                i66VarC.u(1, str2);
            }
            workDatabase_Impl5.b();
            Cursor cursorZ = g07.z(workDatabase_Impl5, i66VarC);
            try {
                ArrayList arrayList = new ArrayList(cursorZ.getCount());
                while (cursorZ.moveToNext()) {
                    String string2 = cursorZ.isNull(0) ? null : cursorZ.getString(0);
                    int iU = qs5.u(cursorZ.getInt(1));
                    string2.getClass();
                    x58 x58Var = new x58();
                    List list3 = list2;
                    x58Var.a = string2;
                    x58Var.b = iU;
                    arrayList.add(x58Var);
                    list2 = list3;
                }
                list = list2;
                cursorZ.close();
                i66VarC.p();
                if (!arrayList.isEmpty()) {
                    Iterator it2 = arrayList.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            int i4 = ((x58) it2.next()).b;
                            if (i4 == 1 || i4 == 2) {
                                z7 = true;
                                z6 = false;
                                i58Var.f = z7;
                                return z6;
                            }
                        } else {
                            new rc0(o58Var2, str2, 1).run();
                            b68 b68VarB2 = workDatabase.B();
                            Iterator it3 = arrayList.iterator();
                            while (it3.hasNext()) {
                                String str4 = ((x58) it3.next()).a;
                                WorkDatabase_Impl workDatabase_Impl6 = b68VarB2.a;
                                workDatabase_Impl6.b();
                                ml mlVar = b68VarB2.c;
                                aj2 aj2VarA = mlVar.a();
                                if (str4 == null) {
                                    aj2VarA.k(1);
                                } else {
                                    aj2VarA.u(1, str4);
                                }
                                workDatabase_Impl6.c();
                                try {
                                    aj2VarA.i();
                                    workDatabase_Impl6.u();
                                    workDatabase_Impl6.h();
                                    mlVar.d(aj2VarA);
                                    b68VarB2 = b68VarB2;
                                } catch (Throwable th2) {
                                    workDatabase_Impl6.h();
                                    mlVar.d(aj2VarA);
                                    throw th2;
                                }
                            }
                            z5 = true;
                        }
                    }
                }
                for (nx4 nx4Var : list) {
                    y58Var = nx4Var.b;
                    uuid = nx4Var.a;
                    if (z12 || z2) {
                        y58Var.n = jCurrentTimeMillis;
                    } else if (z4) {
                        y58Var.b = 4;
                    } else if (z3) {
                        y58Var.b = 6;
                    } else {
                        y58Var.b = 5;
                    }
                    z8 = z5;
                    if (y58Var.b == 1) {
                        z9 = true;
                    } else {
                        z9 = z8;
                    }
                    b68VarB = workDatabase.B();
                    z10 = z9;
                    o58Var2.e.getClass();
                    o58Var = o58Var2;
                    try {
                        if (Build.VERSION.SDK_INT < 26) {
                            rr0 rr0Var = y58Var.j;
                            str = y58Var.c;
                            z11 = zIsEmpty;
                            if (t73.d(str, ConstraintTrackingWorker.class.getName()) && (rr0Var.d || rr0Var.e)) {
                                j18 j18Var = new j18(11);
                                j18Var.B(y58Var.e.a);
                                ((HashMap) j18Var.y).put("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME", str);
                                a21 a21Var = new a21((HashMap) j18Var.y);
                                a21.b(a21Var);
                                String name = ConstraintTrackingWorker.class.getName();
                                String str5 = y58Var.a;
                                int i5 = y58Var.b;
                                String str6 = y58Var.d;
                                a21 a21Var2 = y58Var.f;
                                long j = y58Var.g;
                                long j2 = y58Var.h;
                                long j3 = y58Var.i;
                                rr0 rr0Var2 = y58Var.j;
                                int i6 = y58Var.k;
                                int i7 = y58Var.l;
                                long j4 = y58Var.m;
                                long j5 = y58Var.n;
                                long j6 = y58Var.o;
                                long j7 = y58Var.p;
                                boolean z13 = y58Var.q;
                                int i8 = y58Var.r;
                                int i9 = y58Var.s;
                                int i10 = y58Var.t;
                                long j8 = y58Var.u;
                                int i11 = y58Var.v;
                                int i12 = y58Var.w;
                                str5.getClass();
                                if (i5 == 0) {
                                    throw th;
                                }
                                str6.getClass();
                                a21Var2.getClass();
                                rr0Var2.getClass();
                                if (i7 == 0) {
                                    throw th;
                                }
                                if (i8 == 0) {
                                    throw th;
                                }
                                y58Var = new y58(str5, i5, name, str6, a21Var, a21Var2, j, j2, j3, rr0Var2, i6, i7, j4, j5, j6, j7, z13, i8, i9, i10, j8, i11, i12);
                            }
                            workDatabase_Impl = b68VarB.a;
                            workDatabase_Impl.b();
                            workDatabase_Impl.c();
                            try {
                                b68VarB.b.f(y58Var);
                                workDatabase_Impl.u();
                                workDatabase_Impl.h();
                                if (z12) {
                                    for (String str7 : strArr) {
                                        String string3 = uuid.toString();
                                        string3.getClass();
                                        wd1Var = new wd1(string3, str7);
                                        be1VarW = workDatabase.w();
                                        workDatabase_Impl4 = (WorkDatabase_Impl) be1VarW.y;
                                        workDatabase_Impl4.b();
                                        workDatabase_Impl4.c();
                                        try {
                                            ((ae1) be1VarW.z).f(wd1Var);
                                            workDatabase_Impl4.u();
                                            workDatabase_Impl4.h();
                                        } catch (Throwable th3) {
                                            workDatabase_Impl4.h();
                                            throw th3;
                                        }
                                    }
                                }
                                d68VarC = workDatabase.C();
                                string = uuid.toString();
                                string.getClass();
                                Set set = nx4Var.c;
                                d68VarC.getClass();
                                set.getClass();
                                it = set.iterator();
                                while (it.hasNext()) {
                                    c68Var = new c68((String) it.next(), string);
                                    workDatabase_Impl3 = (WorkDatabase_Impl) d68VarC.y;
                                    workDatabase_Impl3.b();
                                    workDatabase_Impl3.c();
                                    try {
                                        ((ae1) d68VarC.z).f(c68Var);
                                        workDatabase_Impl3.u();
                                        workDatabase_Impl3.h();
                                    } catch (Throwable th4) {
                                        workDatabase_Impl3.h();
                                        throw th4;
                                    }
                                }
                                if (!z11) {
                                    s58VarZ = workDatabase.z();
                                    String string4 = uuid.toString();
                                    string4.getClass();
                                    r58Var = new r58(str2, string4);
                                    workDatabase_Impl2 = (WorkDatabase_Impl) s58VarZ.y;
                                    workDatabase_Impl2.b();
                                    workDatabase_Impl2.c();
                                    try {
                                        ((ae1) s58VarZ.z).f(r58Var);
                                        workDatabase_Impl2.u();
                                        workDatabase_Impl2.h();
                                    } catch (Throwable th5) {
                                        workDatabase_Impl2.h();
                                        throw th5;
                                    }
                                }
                                z5 = z10;
                                o58Var2 = o58Var;
                                zIsEmpty = z11;
                                jCurrentTimeMillis = jCurrentTimeMillis;
                            } catch (Throwable th6) {
                                workDatabase_Impl.h();
                                throw th6;
                            }
                        } else {
                            z11 = zIsEmpty;
                        }
                        b68VarB.b.f(y58Var);
                        workDatabase_Impl.u();
                        workDatabase_Impl.h();
                        if (z12) {
                            while (i < r2) {
                                String string5 = uuid.toString();
                                string5.getClass();
                                wd1Var = new wd1(string5, str7);
                                be1VarW = workDatabase.w();
                                workDatabase_Impl4 = (WorkDatabase_Impl) be1VarW.y;
                                workDatabase_Impl4.b();
                                workDatabase_Impl4.c();
                                try {
                                    ((ae1) be1VarW.z).f(wd1Var);
                                    workDatabase_Impl4.u();
                                    workDatabase_Impl4.h();
                                } catch (Throwable th7) {
                                    workDatabase_Impl4.h();
                                    throw th7;
                                }
                            }
                        }
                        d68VarC = workDatabase.C();
                        string = uuid.toString();
                        string.getClass();
                        Set set2 = nx4Var.c;
                        d68VarC.getClass();
                        set2.getClass();
                        it = set2.iterator();
                        while (it.hasNext()) {
                            c68Var = new c68((String) it.next(), string);
                            workDatabase_Impl3 = (WorkDatabase_Impl) d68VarC.y;
                            workDatabase_Impl3.b();
                            workDatabase_Impl3.c();
                            try {
                                ((ae1) d68VarC.z).f(c68Var);
                                workDatabase_Impl3.u();
                                workDatabase_Impl3.h();
                            } catch (Throwable th8) {
                                workDatabase_Impl3.h();
                                throw th8;
                            }
                        }
                        if (!z11) {
                            s58VarZ = workDatabase.z();
                            String string6 = uuid.toString();
                            string6.getClass();
                            r58Var = new r58(str2, string6);
                            workDatabase_Impl2 = (WorkDatabase_Impl) s58VarZ.y;
                            workDatabase_Impl2.b();
                            workDatabase_Impl2.c();
                            try {
                                ((ae1) s58VarZ.z).f(r58Var);
                                workDatabase_Impl2.u();
                                workDatabase_Impl2.h();
                            } catch (Throwable th9) {
                                workDatabase_Impl2.h();
                                throw th9;
                            }
                        }
                        z5 = z10;
                        o58Var2 = o58Var;
                        zIsEmpty = z11;
                        jCurrentTimeMillis = jCurrentTimeMillis;
                    } catch (Throwable th10) {
                        workDatabase_Impl.h();
                        throw th10;
                    }
                    workDatabase_Impl = b68VarB.a;
                    workDatabase_Impl.b();
                    workDatabase_Impl.c();
                }
                z6 = z5;
                z7 = true;
                i58Var.f = z7;
                return z6;
            } catch (Throwable th11) {
                cursorZ.close();
                i66VarC.p();
                throw th11;
            }
        }
        list = list2;
        th = null;
        z5 = false;
        while (r9.hasNext()) {
            y58Var = nx4Var.b;
            uuid = nx4Var.a;
            if (z12) {
                y58Var.n = jCurrentTimeMillis;
            } else {
                y58Var.n = jCurrentTimeMillis;
            }
            z8 = z5;
            if (y58Var.b == 1) {
                z9 = true;
            } else {
                z9 = z8;
            }
            b68VarB = workDatabase.B();
            z10 = z9;
            o58Var2.e.getClass();
            o58Var = o58Var2;
            try {
                if (Build.VERSION.SDK_INT < 26) {
                    rr0 rr0Var3 = y58Var.j;
                    str = y58Var.c;
                    z11 = zIsEmpty;
                    if (t73.d(str, ConstraintTrackingWorker.class.getName())) {
                    }
                    workDatabase_Impl = b68VarB.a;
                    workDatabase_Impl.b();
                    workDatabase_Impl.c();
                    try {
                        b68VarB.b.f(y58Var);
                        workDatabase_Impl.u();
                        workDatabase_Impl.h();
                        if (z12) {
                            while (i < r2) {
                                String string7 = uuid.toString();
                                string7.getClass();
                                wd1Var = new wd1(string7, str7);
                                be1VarW = workDatabase.w();
                                workDatabase_Impl4 = (WorkDatabase_Impl) be1VarW.y;
                                workDatabase_Impl4.b();
                                workDatabase_Impl4.c();
                                try {
                                    ((ae1) be1VarW.z).f(wd1Var);
                                    workDatabase_Impl4.u();
                                    workDatabase_Impl4.h();
                                } catch (Throwable th12) {
                                    workDatabase_Impl4.h();
                                    throw th12;
                                }
                            }
                        }
                        d68VarC = workDatabase.C();
                        string = uuid.toString();
                        string.getClass();
                        Set set3 = nx4Var.c;
                        d68VarC.getClass();
                        set3.getClass();
                        it = set3.iterator();
                        while (it.hasNext()) {
                            c68Var = new c68((String) it.next(), string);
                            workDatabase_Impl3 = (WorkDatabase_Impl) d68VarC.y;
                            workDatabase_Impl3.b();
                            workDatabase_Impl3.c();
                            try {
                                ((ae1) d68VarC.z).f(c68Var);
                                workDatabase_Impl3.u();
                                workDatabase_Impl3.h();
                            } catch (Throwable th13) {
                                workDatabase_Impl3.h();
                                throw th13;
                            }
                        }
                        if (!z11) {
                            s58VarZ = workDatabase.z();
                            String string8 = uuid.toString();
                            string8.getClass();
                            r58Var = new r58(str2, string8);
                            workDatabase_Impl2 = (WorkDatabase_Impl) s58VarZ.y;
                            workDatabase_Impl2.b();
                            workDatabase_Impl2.c();
                            try {
                                ((ae1) s58VarZ.z).f(r58Var);
                                workDatabase_Impl2.u();
                                workDatabase_Impl2.h();
                            } catch (Throwable th14) {
                                workDatabase_Impl2.h();
                                throw th14;
                            }
                        }
                        z5 = z10;
                        o58Var2 = o58Var;
                        zIsEmpty = z11;
                        jCurrentTimeMillis = jCurrentTimeMillis;
                    } catch (Throwable th15) {
                        workDatabase_Impl.h();
                        throw th15;
                    }
                } else {
                    z11 = zIsEmpty;
                }
                b68VarB.b.f(y58Var);
                workDatabase_Impl.u();
                workDatabase_Impl.h();
                if (z12) {
                    while (i < r2) {
                        String string9 = uuid.toString();
                        string9.getClass();
                        wd1Var = new wd1(string9, str7);
                        be1VarW = workDatabase.w();
                        workDatabase_Impl4 = (WorkDatabase_Impl) be1VarW.y;
                        workDatabase_Impl4.b();
                        workDatabase_Impl4.c();
                        try {
                            ((ae1) be1VarW.z).f(wd1Var);
                            workDatabase_Impl4.u();
                            workDatabase_Impl4.h();
                        } catch (Throwable th16) {
                            workDatabase_Impl4.h();
                            throw th16;
                        }
                    }
                }
                d68VarC = workDatabase.C();
                string = uuid.toString();
                string.getClass();
                Set set4 = nx4Var.c;
                d68VarC.getClass();
                set4.getClass();
                it = set4.iterator();
                while (it.hasNext()) {
                    c68Var = new c68((String) it.next(), string);
                    workDatabase_Impl3 = (WorkDatabase_Impl) d68VarC.y;
                    workDatabase_Impl3.b();
                    workDatabase_Impl3.c();
                    try {
                        ((ae1) d68VarC.z).f(c68Var);
                        workDatabase_Impl3.u();
                        workDatabase_Impl3.h();
                    } catch (Throwable th17) {
                        workDatabase_Impl3.h();
                        throw th17;
                    }
                }
                if (!z11) {
                    s58VarZ = workDatabase.z();
                    String string10 = uuid.toString();
                    string10.getClass();
                    r58Var = new r58(str2, string10);
                    workDatabase_Impl2 = (WorkDatabase_Impl) s58VarZ.y;
                    workDatabase_Impl2.b();
                    workDatabase_Impl2.c();
                    try {
                        ((ae1) s58VarZ.z).f(r58Var);
                        workDatabase_Impl2.u();
                        workDatabase_Impl2.h();
                    } catch (Throwable th18) {
                        workDatabase_Impl2.h();
                        throw th18;
                    }
                }
                z5 = z10;
                o58Var2 = o58Var;
                zIsEmpty = z11;
                jCurrentTimeMillis = jCurrentTimeMillis;
            } catch (Throwable th19) {
                workDatabase_Impl.h();
                throw th19;
            }
            workDatabase_Impl = b68VarB.a;
            workDatabase_Impl.b();
            workDatabase_Impl.c();
        }
        z6 = z5;
        z7 = true;
        i58Var.f = z7;
        return z6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z2;
        d68 d68Var = this.y;
        i58 i58Var = this.x;
        try {
            i58Var.getClass();
            o58 o58Var = i58Var.a;
            HashSet hashSet = new HashSet();
            hashSet.addAll(i58Var.d);
            HashSet hashSetB = i58.b(i58Var);
            Iterator it = hashSet.iterator();
            while (true) {
                if (!it.hasNext()) {
                    hashSet.removeAll(i58Var.d);
                    z2 = false;
                    break;
                } else if (hashSetB.contains((String) it.next())) {
                    z2 = true;
                    break;
                }
            }
            if (z2) {
                throw new IllegalStateException("WorkContinuation has cycles (" + i58Var + ")");
            }
            WorkDatabase workDatabase = o58Var.c;
            workDatabase.c();
            try {
                xq7.h(workDatabase, o58Var.b, i58Var);
                boolean zA = a(i58Var);
                workDatabase.u();
                workDatabase.h();
                if (zA) {
                    sz4.a(o58Var.a, RescheduleReceiver.class, true);
                    td6.b(o58Var.b, o58Var.c, o58Var.e);
                }
                d68Var.z(d68.A);
            } catch (Throwable th) {
                workDatabase.h();
                throw th;
            }
        } catch (Throwable th2) {
            d68Var.z(new tx4(th2));
        }
    }
}
