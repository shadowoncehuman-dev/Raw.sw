package defpackage;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ai8 extends oo8 implements ob8 {
    public final ok B;
    public final ok C;
    public final ok D;
    public final ok E;
    public final ok F;
    public final ok G;
    public final th8 H;
    public final ax5 I;
    public final ok J;
    public final ok K;
    public final ok L;

    public ai8(fp8 fp8Var) {
        super(fp8Var);
        this.B = new ok(0);
        this.C = new ok(0);
        this.D = new ok(0);
        this.E = new ok(0);
        this.F = new ok(0);
        this.J = new ok(0);
        this.K = new ok(0);
        this.L = new ok(0);
        this.G = new ok(0);
        this.H = new th8(this);
        this.I = new ax5(this);
    }

    public static final ok q1(pg8 pg8Var) {
        ok okVar = new ok(0);
        for (xg8 xg8Var : pg8Var.s()) {
            okVar.put(xg8Var.o(), xg8Var.p());
        }
        return okVar;
    }

    public static final sj8 r1(int i) {
        int i2 = i - 1;
        if (i2 == 1) {
            return sj8.y;
        }
        if (i2 == 2) {
            return sj8.z;
        }
        if (i2 == 3) {
            return sj8.A;
        }
        if (i2 != 4) {
            return null;
        }
        return sj8.B;
    }

    public final boolean A1(String str, sj8 sj8Var) {
        f1();
        m1(str);
        gg8 gg8VarB1 = B1(str);
        if (gg8VarB1 == null) {
            return false;
        }
        for (uf8 uf8Var : gg8VarB1.o()) {
            if (sj8Var == r1(uf8Var.o())) {
                return uf8Var.p() == 2;
            }
        }
        return false;
    }

    public final gg8 B1(String str) {
        f1();
        m1(str);
        pg8 pg8VarS1 = s1(str);
        if (pg8VarS1 == null || !pg8VarS1.A()) {
            return null;
        }
        return pg8VarS1.B();
    }

    @Override // defpackage.ob8
    public final String S(String str, String str2) {
        f1();
        m1(str);
        Map map = (Map) this.B.get(str);
        if (map != null) {
            return (String) map.get(str2);
        }
        return null;
    }

    public final pj8 k1(String str, sj8 sj8Var) {
        f1();
        m1(str);
        gg8 gg8VarB1 = B1(str);
        if (gg8VarB1 != null) {
            for (uf8 uf8Var : gg8VarB1.t()) {
                if (r1(uf8Var.o()) == sj8Var) {
                    int iP = uf8Var.p() - 1;
                    if (iP == 1) {
                        return pj8.B;
                    }
                    if (iP != 2) {
                        break;
                    }
                    return pj8.A;
                }
            }
        }
        return pj8.y;
    }

    public final boolean l1(String str) {
        f1();
        m1(str);
        gg8 gg8VarB1 = B1(str);
        if (gg8VarB1 == null) {
            return false;
        }
        for (uf8 uf8Var : gg8VarB1.o()) {
            if (uf8Var.o() == 3 && uf8Var.q() == 3) {
                return true;
            }
        }
        return false;
    }

    public final void m1(String str) {
        h1();
        f1();
        lq7.i(str);
        ok okVar = this.F;
        if (okVar.get(str) == null) {
            ec8 ec8Var = this.z.z;
            fp8.R(ec8Var);
            zu4 zu4VarM2 = ec8Var.m2(str);
            ok okVar2 = this.L;
            ok okVar3 = this.K;
            ok okVar4 = this.J;
            ok okVar5 = this.B;
            if (zu4VarM2 != null) {
                ng8 ng8Var = (ng8) p1(str, (byte[]) zu4VarM2.z).h();
                n1(str, ng8Var);
                okVar5.put(str, q1((pg8) ng8Var.d()));
                okVar.put(str, (pg8) ng8Var.d());
                o1(str, (pg8) ng8Var.d());
                okVar4.put(str, ((pg8) ng8Var.y).z());
                okVar3.put(str, (String) zu4VarM2.y);
                okVar2.put(str, (String) zu4VarM2.A);
                return;
            }
            okVar5.put(str, null);
            this.D.put(str, null);
            this.C.put(str, null);
            this.E.put(str, null);
            okVar.put(str, null);
            okVar4.put(str, null);
            okVar3.put(str, null);
            okVar2.put(str, null);
            this.G.put(str, null);
        }
    }

    public final void n1(String str, ng8 ng8Var) {
        ni8 ni8Var = (ni8) this.y;
        HashSet hashSet = new HashSet();
        ok okVar = new ok(0);
        ok okVar2 = new ok(0);
        ok okVar3 = new ok(0);
        Iterator it = Collections.unmodifiableList(((pg8) ng8Var.y).y()).iterator();
        while (it.hasNext()) {
            hashSet.add(((ig8) it.next()).o());
        }
        for (int i = 0; i < ((pg8) ng8Var.y).t(); i++) {
            kg8 kg8Var = (kg8) ((pg8) ng8Var.y).u(i).h();
            if (kg8Var.g().isEmpty()) {
                yg8 yg8Var = ni8Var.C;
                ni8.g(yg8Var);
                yg8Var.G.b("EventConfig contained null event name");
            } else {
                String strG = kg8Var.g();
                String strI = to.I(kg8Var.g(), sn2.d, sn2.f);
                if (!TextUtils.isEmpty(strI)) {
                    kg8Var.b();
                    ((lg8) kg8Var.y).v(strI);
                    ng8Var.b();
                    ((pg8) ng8Var.y).G(i, (lg8) kg8Var.d());
                }
                if (((lg8) kg8Var.y).p() && ((lg8) kg8Var.y).q()) {
                    okVar.put(strG, Boolean.TRUE);
                }
                if (((lg8) kg8Var.y).r() && ((lg8) kg8Var.y).s()) {
                    okVar2.put(kg8Var.g(), Boolean.TRUE);
                }
                if (((lg8) kg8Var.y).t()) {
                    if (((lg8) kg8Var.y).u() < 2 || ((lg8) kg8Var.y).u() > 65535) {
                        yg8 yg8Var2 = ni8Var.C;
                        ni8.g(yg8Var2);
                        yg8Var2.G.d(kg8Var.g(), Integer.valueOf(((lg8) kg8Var.y).u()), "Invalid sampling rate. Event name, sample rate");
                    } else {
                        okVar3.put(kg8Var.g(), Integer.valueOf(((lg8) kg8Var.y).u()));
                    }
                }
            }
        }
        this.C.put(str, hashSet);
        this.D.put(str, okVar);
        this.E.put(str, okVar2);
        this.G.put(str, okVar3);
    }

    public final void o1(String str, pg8 pg8Var) {
        if (pg8Var.x() == 0) {
            th8 th8Var = this.H;
            th8Var.getClass();
            str.getClass();
            synchronized (((wo4) th8Var.g)) {
                jm4 jm4Var = (jm4) th8Var.f;
                jm4Var.getClass();
                if (((LinkedHashMap) jm4Var.y).remove(str) != null) {
                    th8Var.c--;
                }
            }
            return;
        }
        ni8 ni8Var = (ni8) this.y;
        yg8 yg8Var = ni8Var.C;
        ni8.g(yg8Var);
        yg8Var.L.c(Integer.valueOf(pg8Var.x()), "EES programs found");
        ij8 ij8Var = (ij8) pg8Var.w().get(0);
        try {
            md8 md8Var = new md8();
            ((bo2) md8Var.a.B).a.put("internal.remoteConfig", new vh8(this, str, 2));
            ((bo2) md8Var.a.B).a.put("internal.appMetadata", new vh8(this, str, 0));
            ((bo2) md8Var.a.B).a.put("internal.logger", new xi1(2, this));
            md8Var.b(ij8Var);
            this.H.m(str, md8Var);
            yg8 yg8Var2 = ni8Var.C;
            ni8.g(yg8Var2);
            yg8Var2.L.d(str, Integer.valueOf(ij8Var.p().p()), "EES program loaded for appId, activities");
            for (ej8 ej8Var : ij8Var.p().o()) {
                yg8 yg8Var3 = ni8Var.C;
                ni8.g(yg8Var3);
                yg8Var3.L.c(ej8Var.o(), "EES program activity");
            }
        } catch (ee8 unused) {
            yg8 yg8Var4 = ((ni8) this.y).C;
            ni8.g(yg8Var4);
            yg8Var4.D.c(str, "Failed to load EES program. appId");
        }
    }

    public final pg8 p1(String str, byte[] bArr) {
        ni8 ni8Var = (ni8) this.y;
        if (bArr == null) {
            return pg8.F();
        }
        try {
            pg8 pg8Var = (pg8) ((ng8) dh8.T1(pg8.E(), bArr)).d();
            yg8 yg8Var = ni8Var.C;
            ni8.g(yg8Var);
            yg8Var.L.d(pg8Var.o() ? Long.valueOf(pg8Var.p()) : null, pg8Var.q() ? pg8Var.r() : null, "Parsed config. version, gmp_app_id");
            return pg8Var;
        } catch (RuntimeException e) {
            yg8 yg8Var2 = ni8Var.C;
            ni8.g(yg8Var2);
            yg8Var2.G.d(yg8.o1(str), e, "Unable to merge remote config. appId");
            return pg8.F();
        } catch (lm8 e2) {
            yg8 yg8Var3 = ni8Var.C;
            ni8.g(yg8Var3);
            yg8Var3.G.d(yg8.o1(str), e2, "Unable to merge remote config. appId");
            return pg8.F();
        }
    }

    public final pg8 s1(String str) {
        h1();
        f1();
        lq7.i(str);
        m1(str);
        return (pg8) this.F.get(str);
    }

    public final String t1(String str) {
        f1();
        m1(str);
        return (String) this.J.get(str);
    }

    public final void u1(String str, String str2, String str3, byte[] bArr) throws Throwable {
        Throwable th;
        SQLiteDatabase sQLiteDatabase;
        RuntimeException e;
        ng8 ng8Var;
        byte[] bArrA;
        Iterator it;
        int i;
        boolean z;
        h1();
        f1();
        lq7.i(str);
        ng8 ng8Var2 = (ng8) p1(str, bArr).h();
        n1(str, ng8Var2);
        o1(str, (pg8) ng8Var2.d());
        pg8 pg8Var = (pg8) ng8Var2.d();
        ok okVar = this.F;
        okVar.put(str, pg8Var);
        this.J.put(str, ((pg8) ng8Var2.y).z());
        this.K.put(str, str2);
        this.L.put(str, str3);
        this.B.put(str, q1((pg8) ng8Var2.d()));
        fp8 fp8Var = this.z;
        ec8 ec8Var = fp8Var.z;
        fp8.R(ec8Var);
        ArrayList<jf8> arrayList = new ArrayList(Collections.unmodifiableList(((pg8) ng8Var2.y).v()));
        ni8 ni8Var = (ni8) ec8Var.y;
        int i2 = 0;
        while (i2 < arrayList.size()) {
            if8 if8Var = (if8) ((jf8) arrayList.get(i2)).h();
            ok okVar2 = okVar;
            if (((jf8) if8Var.y).u() != 0) {
                int i3 = 0;
                while (i3 < ((jf8) if8Var.y).u()) {
                    kf8 kf8Var = (kf8) ((jf8) if8Var.y).v(i3).h();
                    kf8 kf8Var2 = (kf8) kf8Var.clone();
                    fp8 fp8Var2 = fp8Var;
                    ng8 ng8Var3 = ng8Var2;
                    String strI = to.I(((lf8) kf8Var.y).q(), sn2.d, sn2.f);
                    if (strI != null) {
                        kf8Var2.b();
                        ((lf8) kf8Var2.y).B(strI);
                        z = true;
                    } else {
                        z = false;
                    }
                    int i4 = 0;
                    while (i4 < ((lf8) kf8Var.y).s()) {
                        nf8 nf8VarT = ((lf8) kf8Var.y).t(i4);
                        boolean z2 = z;
                        kf8 kf8Var3 = kf8Var;
                        String strI2 = to.I(nf8VarT.v(), tn2.c, tn2.d);
                        if (strI2 != null) {
                            mf8 mf8Var = (mf8) nf8VarT.h();
                            mf8Var.b();
                            ((nf8) mf8Var.y).x(strI2);
                            nf8 nf8Var = (nf8) mf8Var.d();
                            kf8Var2.b();
                            ((lf8) kf8Var2.y).C(i4, nf8Var);
                            z = true;
                        } else {
                            z = z2;
                        }
                        i4++;
                        kf8Var = kf8Var3;
                    }
                    if (z) {
                        if8Var.b();
                        ((jf8) if8Var.y).x(i3, (lf8) kf8Var2.d());
                        arrayList.set(i2, (jf8) if8Var.d());
                    }
                    i3++;
                    fp8Var = fp8Var2;
                    ng8Var2 = ng8Var3;
                }
            }
            ng8 ng8Var4 = ng8Var2;
            fp8 fp8Var3 = fp8Var;
            if (((jf8) if8Var.y).r() != 0) {
                for (int i5 = 0; i5 < ((jf8) if8Var.y).r(); i5++) {
                    sf8 sf8VarS = ((jf8) if8Var.y).s(i5);
                    String strI3 = to.I(sf8VarS.q(), un2.d, un2.e);
                    if (strI3 != null) {
                        rf8 rf8Var = (rf8) sf8VarS.h();
                        rf8Var.b();
                        ((sf8) rf8Var.y).x(strI3);
                        if8Var.b();
                        ((jf8) if8Var.y).w(i5, (sf8) rf8Var.d());
                        arrayList.set(i2, (jf8) if8Var.d());
                    }
                }
            }
            i2++;
            okVar = okVar2;
            fp8Var = fp8Var3;
            ng8Var2 = ng8Var4;
        }
        ng8 ng8Var5 = ng8Var2;
        ok okVar3 = okVar;
        fp8 fp8Var4 = fp8Var;
        ec8Var.h1();
        ec8Var.f1();
        lq7.i(str);
        SQLiteDatabase sQLiteDatabaseV1 = ec8Var.V1();
        sQLiteDatabaseV1.beginTransaction();
        try {
            ec8Var.h1();
            ec8Var.f1();
            lq7.i(str);
            SQLiteDatabase sQLiteDatabaseV2 = ec8Var.V1();
            sQLiteDatabaseV2.delete("property_filters", "app_id=?", new String[]{str});
            sQLiteDatabaseV2.delete("event_filters", "app_id=?", new String[]{str});
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                try {
                    jf8 jf8Var = (jf8) it2.next();
                    ec8Var.h1();
                    ec8Var.f1();
                    lq7.i(str);
                    lq7.l(jf8Var);
                    if (jf8Var.o()) {
                        int iP = jf8Var.p();
                        Iterator it3 = jf8Var.t().iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                if (!((lf8) it3.next()).o()) {
                                    yg8 yg8Var = ni8Var.C;
                                    ni8.g(yg8Var);
                                    yg8Var.G.d(yg8.o1(str), Integer.valueOf(iP), "Event filter with no ID. Audience definition ignored. appId, audienceId");
                                    break;
                                }
                            } else {
                                Iterator it4 = jf8Var.q().iterator();
                                while (true) {
                                    if (!it4.hasNext()) {
                                        Iterator it5 = jf8Var.t().iterator();
                                        while (true) {
                                            jf8 jf8Var2 = jf8Var;
                                            String str4 = "audience_id";
                                            sQLiteDatabase = sQLiteDatabaseV1;
                                            String str5 = "app_id";
                                            if (!it5.hasNext()) {
                                                it = it2;
                                                i = iP;
                                                for (sf8 sf8Var : jf8Var2.q()) {
                                                    ec8Var.h1();
                                                    ec8Var.f1();
                                                    lq7.i(str);
                                                    lq7.l(sf8Var);
                                                    if (sf8Var.q().isEmpty()) {
                                                        yg8 yg8Var2 = ni8Var.C;
                                                        ni8.g(yg8Var2);
                                                        yg8Var2.G.e(yg8.o1(str), Integer.valueOf(i), String.valueOf(sf8Var.o() ? Integer.valueOf(sf8Var.p()) : null), "Property filter had no property name. Audience definition ignored. appId, audienceId, filterId");
                                                    } else {
                                                        byte[] bArrA2 = sf8Var.a();
                                                        ContentValues contentValues = new ContentValues();
                                                        contentValues.put(str5, str);
                                                        String str6 = str5;
                                                        contentValues.put(str4, Integer.valueOf(i));
                                                        contentValues.put("filter_id", sf8Var.o() ? Integer.valueOf(sf8Var.p()) : null);
                                                        String str7 = str4;
                                                        contentValues.put("property_name", sf8Var.q());
                                                        contentValues.put("session_scoped", sf8Var.u() ? Boolean.valueOf(sf8Var.v()) : null);
                                                        contentValues.put("data", bArrA2);
                                                        try {
                                                            if (ec8Var.V1().insertWithOnConflict("property_filters", null, contentValues, 5) == -1) {
                                                                yg8 yg8Var3 = ni8Var.C;
                                                                ni8.g(yg8Var3);
                                                                yg8Var3.D.c(yg8.o1(str), "Failed to insert property filter (got -1). appId");
                                                            } else {
                                                                str5 = str6;
                                                                str4 = str7;
                                                            }
                                                        } catch (SQLiteException e2) {
                                                            yg8 yg8Var4 = ni8Var.C;
                                                            ni8.g(yg8Var4);
                                                            yg8Var4.D.d(yg8.o1(str), e2, "Error storing property filter. appId");
                                                        }
                                                    }
                                                }
                                                break;
                                            }
                                            lf8 lf8Var = (lf8) it5.next();
                                            ec8Var.h1();
                                            ec8Var.f1();
                                            lq7.i(str);
                                            lq7.l(lf8Var);
                                            if (lf8Var.q().isEmpty()) {
                                                yg8 yg8Var5 = ni8Var.C;
                                                ni8.g(yg8Var5);
                                                yg8Var5.G.e(yg8.o1(str), Integer.valueOf(iP), String.valueOf(lf8Var.o() ? Integer.valueOf(lf8Var.p()) : null), "Event filter had no event name. Audience definition ignored. appId, audienceId, filterId");
                                                it = it2;
                                                i = iP;
                                            } else {
                                                it = it2;
                                                byte[] bArrA3 = lf8Var.a();
                                                i = iP;
                                                ContentValues contentValues2 = new ContentValues();
                                                contentValues2.put("app_id", str);
                                                contentValues2.put("audience_id", Integer.valueOf(i));
                                                contentValues2.put("filter_id", lf8Var.o() ? Integer.valueOf(lf8Var.p()) : null);
                                                contentValues2.put("event_name", lf8Var.q());
                                                contentValues2.put("session_scoped", lf8Var.y() ? Boolean.valueOf(lf8Var.z()) : null);
                                                contentValues2.put("data", bArrA3);
                                                try {
                                                    if (ec8Var.V1().insertWithOnConflict("event_filters", null, contentValues2, 5) == -1) {
                                                        yg8 yg8Var6 = ni8Var.C;
                                                        ni8.g(yg8Var6);
                                                        yg8Var6.D.c(yg8.o1(str), "Failed to insert event filter (got -1). appId");
                                                    }
                                                    jf8Var = jf8Var2;
                                                    sQLiteDatabaseV1 = sQLiteDatabase;
                                                    it2 = it;
                                                    iP = i;
                                                } catch (SQLiteException e3) {
                                                    yg8 yg8Var7 = ni8Var.C;
                                                    ni8.g(yg8Var7);
                                                    yg8Var7.D.d(yg8.o1(str), e3, "Error storing event filter. appId");
                                                }
                                            }
                                            ec8Var.h1();
                                            ec8Var.f1();
                                            lq7.i(str);
                                            SQLiteDatabase sQLiteDatabaseV3 = ec8Var.V1();
                                            sQLiteDatabaseV3.delete("property_filters", "app_id=? and audience_id=?", new String[]{str, String.valueOf(i)});
                                            sQLiteDatabaseV3.delete("event_filters", "app_id=? and audience_id=?", new String[]{str, String.valueOf(i)});
                                            break;
                                        }
                                        sQLiteDatabaseV1 = sQLiteDatabase;
                                        it2 = it;
                                        break;
                                    }
                                    if (!((sf8) it4.next()).o()) {
                                        yg8 yg8Var8 = ni8Var.C;
                                        ni8.g(yg8Var8);
                                        yg8Var8.G.d(yg8.o1(str), Integer.valueOf(iP), "Property filter with no ID. Audience definition ignored. appId, audienceId");
                                        break;
                                    }
                                }
                            }
                        }
                    } else {
                        yg8 yg8Var9 = ni8Var.C;
                        ni8.g(yg8Var9);
                        yg8Var9.G.c(yg8.o1(str), "Audience with no ID. appId");
                    }
                } catch (Throwable th2) {
                    th = th2;
                    sQLiteDatabase.endTransaction();
                    throw th;
                }
            }
            sQLiteDatabase = sQLiteDatabaseV1;
            ArrayList arrayList2 = new ArrayList();
            for (jf8 jf8Var3 : arrayList) {
                arrayList2.add(jf8Var3.o() ? Integer.valueOf(jf8Var3.p()) : null);
            }
            lq7.i(str);
            ec8Var.h1();
            ec8Var.f1();
            SQLiteDatabase sQLiteDatabaseV4 = ec8Var.V1();
            try {
                long jQ1 = ec8Var.Q1("select count(1) from audience_filter_values where app_id=?", new String[]{str});
                int iMax = Math.max(0, Math.min(2000, ni8Var.A.o1(str, xf8.U)));
                if (jQ1 > iMax) {
                    ArrayList arrayList3 = new ArrayList();
                    int i6 = 0;
                    while (true) {
                        if (i6 >= arrayList2.size()) {
                            String strJoin = TextUtils.join(",", arrayList3);
                            StringBuilder sb = new StringBuilder(String.valueOf(strJoin).length() + 2);
                            sb.append("(");
                            sb.append(strJoin);
                            sb.append(")");
                            String string = sb.toString();
                            StringBuilder sb2 = new StringBuilder(string.length() + 140);
                            sb2.append("audience_id in (select audience_id from audience_filter_values where app_id=? and audience_id not in ");
                            sb2.append(string);
                            sb2.append(" order by rowid desc limit -1 offset ?)");
                            sQLiteDatabaseV4.delete("audience_filter_values", sb2.toString(), new String[]{str, Integer.toString(iMax)});
                            break;
                        }
                        Integer num = (Integer) arrayList2.get(i6);
                        if (num == null) {
                            break;
                        }
                        arrayList3.add(Integer.toString(num.intValue()));
                        i6++;
                    }
                }
            } catch (SQLiteException e4) {
                yg8 yg8Var10 = ni8Var.C;
                ni8.g(yg8Var10);
                yg8Var10.D.d(yg8.o1(str), e4, "Database error querying filters. appId");
            }
            sQLiteDatabase.setTransactionSuccessful();
            sQLiteDatabase.endTransaction();
            try {
                ng8Var5.b();
                ng8Var = ng8Var5;
                try {
                    ((pg8) ng8Var.y).H();
                    bArrA = ((pg8) ng8Var.d()).a();
                } catch (RuntimeException e5) {
                    e = e5;
                    yg8 yg8Var11 = ((ni8) this.y).C;
                    ni8.g(yg8Var11);
                    yg8Var11.G.d(yg8.o1(str), e, "Unable to serialize reduced-size config. Storing full config instead. appId");
                    bArrA = bArr;
                }
            } catch (RuntimeException e6) {
                e = e6;
                ng8Var = ng8Var5;
            }
            ec8 ec8Var2 = fp8Var4.z;
            fp8.R(ec8Var2);
            ni8 ni8Var2 = (ni8) ec8Var2.y;
            lq7.i(str);
            ec8Var2.f1();
            ec8Var2.h1();
            ContentValues contentValues3 = new ContentValues();
            contentValues3.put("remote_config", bArrA);
            contentValues3.put("config_last_modified_time", str2);
            contentValues3.put("e_tag", str3);
            try {
                if (ec8Var2.V1().update("apps", contentValues3, "app_id = ?", new String[]{str}) == 0) {
                    yg8 yg8Var12 = ni8Var2.C;
                    ni8.g(yg8Var12);
                    yg8Var12.D.c(yg8.o1(str), "Failed to update remote config (got 0). appId");
                }
            } catch (SQLiteException e7) {
                yg8 yg8Var13 = ni8Var2.C;
                ni8.g(yg8Var13);
                yg8Var13.D.d(yg8.o1(str), e7, "Error storing remote config. appId");
            }
            ng8Var.b();
            ((pg8) ng8Var.y).I();
            okVar3.put(str, (pg8) ng8Var.d());
        } catch (Throwable th3) {
            th = th3;
            sQLiteDatabase = sQLiteDatabaseV1;
        }
    }

    public final boolean v1(String str, String str2) {
        Boolean bool;
        f1();
        m1(str);
        if ("1".equals(S(str, "measurement.upload.blacklist_internal")) && qp8.E1(str2)) {
            return true;
        }
        if ("1".equals(S(str, "measurement.upload.blacklist_public")) && qp8.e2(str2)) {
            return true;
        }
        Map map = (Map) this.D.get(str);
        if (map == null || (bool = (Boolean) map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final boolean w1(String str, String str2) {
        Boolean bool;
        f1();
        m1(str);
        if ("ecommerce_purchase".equals(str2) || "purchase".equals(str2) || "refund".equals(str2)) {
            return true;
        }
        Map map = (Map) this.E.get(str);
        if (map == null || (bool = (Boolean) map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final int x1(String str, String str2) {
        Integer num;
        f1();
        m1(str);
        Map map = (Map) this.G.get(str);
        if (map == null || (num = (Integer) map.get(str2)) == null) {
            return 1;
        }
        return num.intValue();
    }

    public final boolean y1(String str) {
        f1();
        m1(str);
        ok okVar = this.C;
        if (okVar.get(str) != null) {
            return ((Set) okVar.get(str)).contains("os_version") || ((Set) okVar.get(str)).contains("device_info");
        }
        return false;
    }

    public final boolean z1(String str) {
        f1();
        m1(str);
        ok okVar = this.C;
        return okVar.get(str) != null && ((Set) okVar.get(str)).contains("app_instance_id");
    }

    @Override // defpackage.oo8
    public final void j1() {
    }
}
