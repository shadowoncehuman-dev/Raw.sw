package defpackage;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.PriorityQueue;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class fl8 extends ag8 {
    public o22 A;
    public p07 B;
    public final CopyOnWriteArraySet C;
    public boolean D;
    public final AtomicReference E;
    public final Object F;
    public boolean G;
    public int H;
    public bk8 I;
    public bk8 J;
    public PriorityQueue K;
    public boolean L;
    public uj8 M;
    public final AtomicLong N;
    public long O;
    public final fv6 P;
    public boolean Q;
    public bk8 R;
    public dl8 S;
    public bk8 T;
    public final fv6 U;

    public fl8(ni8 ni8Var) {
        super(ni8Var);
        this.C = new CopyOnWriteArraySet();
        this.F = new Object();
        this.G = false;
        this.H = 1;
        this.Q = true;
        this.U = new fv6(this);
        this.E = new AtomicReference();
        this.M = uj8.c;
        this.O = -1L;
        this.N = new AtomicLong(0L);
        this.P = new fv6(ni8Var);
    }

    public final void A1(Bundle bundle, int i, long j) {
        Boolean bool;
        String string;
        pj8 pj8Var;
        Boolean bool2;
        ni8 ni8Var = (ni8) ((ko8) this).y;
        h1();
        uj8 uj8Var = uj8.c;
        sj8[] sj8VarArr = rj8.y.x;
        int length = sj8VarArr.length;
        int i2 = 0;
        while (true) {
            bool = null;
            if (i2 >= length) {
                string = null;
                break;
            }
            String str = sj8VarArr[i2].x;
            if (bundle.containsKey(str) && (string = bundle.getString(str)) != null) {
                if (string.equals("granted")) {
                    bool2 = Boolean.TRUE;
                } else {
                    bool2 = string.equals("denied") ? Boolean.FALSE : null;
                }
                if (bool2 == null) {
                    break;
                }
            }
            i2++;
        }
        if (string != null) {
            yg8 yg8Var = ni8Var.C;
            ni8.g(yg8Var);
            yg8Var.I.c(string, "Ignoring invalid consent setting");
            yg8 yg8Var2 = ni8Var.C;
            ni8.g(yg8Var2);
            yg8Var2.I.b("Valid consent values are 'granted', 'denied'");
        }
        ii8 ii8Var = ni8Var.D;
        ni8.g(ii8Var);
        boolean zM1 = ii8Var.m1();
        uj8 uj8VarB = uj8.b(i, bundle);
        Iterator it = uj8VarB.a.values().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            pj8Var = pj8.y;
            if (!zHasNext) {
                break;
            } else if (((pj8) it.next()) != pj8Var) {
                C1(uj8VarB, zM1);
                break;
            }
        }
        gc8 gc8VarC = gc8.c(i, bundle);
        Iterator it2 = gc8VarC.e.values().iterator();
        while (it2.hasNext()) {
            if (((pj8) it2.next()) != pj8Var) {
                B1(gc8VarC, zM1);
                break;
            }
        }
        if (bundle != null) {
            int iOrdinal = uj8.d(bundle.getString("ad_personalization")).ordinal();
            if (iOrdinal == 2) {
                bool = Boolean.FALSE;
            } else if (iOrdinal == 3) {
                bool = Boolean.TRUE;
            }
        }
        if (bool != null) {
            String str2 = i == -30 ? "tcf" : "app";
            if (zM1) {
                r1(j, bool.toString(), str2, "allow_personalized_ads");
            } else {
                q1(str2, "allow_personalized_ads", bool.toString(), false, j);
            }
        }
    }

    public final void B1(gc8 gc8Var, boolean z) {
        e98 e98Var = new e98(this, 12, gc8Var);
        if (z) {
            f1();
            e98Var.run();
        } else {
            ii8 ii8Var = ((ni8) ((ko8) this).y).D;
            ni8.g(ii8Var);
            ii8Var.p1(e98Var);
        }
    }

    public final void C1(uj8 uj8Var, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        uj8 uj8Var2;
        h1();
        int i = uj8Var.b;
        if (i != -10) {
            pj8 pj8Var = (pj8) uj8Var.a.get(sj8.y);
            if (pj8Var == null) {
                pj8Var = pj8.y;
            }
            pj8 pj8Var2 = pj8.y;
            if (pj8Var == pj8Var2) {
                pj8 pj8Var3 = (pj8) uj8Var.a.get(sj8.z);
                if (pj8Var3 == null) {
                    pj8Var3 = pj8Var2;
                }
                if (pj8Var3 == pj8Var2) {
                    yg8 yg8Var = ((ni8) ((ko8) this).y).C;
                    ni8.g(yg8Var);
                    yg8Var.I.b("Ignoring empty consent settings");
                    return;
                }
            }
        }
        synchronized (this.F) {
            try {
                z2 = false;
                if (uj8.l(i, this.M.b)) {
                    uj8 uj8Var3 = this.M;
                    EnumMap enumMap = uj8Var.a;
                    sj8[] sj8VarArr = (sj8[]) enumMap.keySet().toArray(new sj8[0]);
                    int length = sj8VarArr.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length) {
                            z3 = false;
                            break;
                        }
                        sj8 sj8Var = sj8VarArr[i2];
                        pj8 pj8Var4 = (pj8) enumMap.get(sj8Var);
                        pj8 pj8Var5 = (pj8) uj8Var3.a.get(sj8Var);
                        pj8 pj8Var6 = pj8.A;
                        if (pj8Var4 == pj8Var6 && pj8Var5 != pj8Var6) {
                            z3 = true;
                            break;
                        }
                        i2++;
                    }
                    sj8 sj8Var2 = sj8.z;
                    if (uj8Var.i(sj8Var2) && !this.M.i(sj8Var2)) {
                        z2 = true;
                    }
                    uj8Var = uj8Var.k(this.M);
                    this.M = uj8Var;
                    z4 = z2;
                    z2 = true;
                } else {
                    z3 = false;
                    z4 = false;
                }
                uj8Var2 = uj8Var;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!z2) {
            yg8 yg8Var2 = ((ni8) ((ko8) this).y).C;
            ni8.g(yg8Var2);
            yg8Var2.J.c(uj8Var2, "Ignoring lower-priority consent settings, proposed settings");
            return;
        }
        long andIncrement = this.N.getAndIncrement();
        if (z3) {
            this.E.set(null);
            vk8 vk8Var = new vk8(this, uj8Var2, andIncrement, z4, 0);
            if (z) {
                f1();
                vk8Var.run();
                return;
            } else {
                ii8 ii8Var = ((ni8) ((ko8) this).y).D;
                ni8.g(ii8Var);
                ii8Var.r1(vk8Var);
                return;
            }
        }
        vk8 vk8Var2 = new vk8(this, uj8Var2, andIncrement, z4, 1);
        if (z) {
            f1();
            vk8Var2.run();
        } else if (i == 30 || i == -10) {
            ii8 ii8Var2 = ((ni8) ((ko8) this).y).D;
            ni8.g(ii8Var2);
            ii8Var2.r1(vk8Var2);
        } else {
            ii8 ii8Var3 = ((ni8) ((ko8) this).y).D;
            ni8.g(ii8Var3);
            ii8Var3.p1(vk8Var2);
        }
    }

    public final void D1() {
        mq8.a();
        ni8 ni8Var = (ni8) ((ko8) this).y;
        qb8 qb8Var = ni8Var.A;
        ii8 ii8Var = ni8Var.D;
        yg8 yg8Var = ni8Var.C;
        if (qb8Var.q1(null, xf8.Q0)) {
            ni8.g(ii8Var);
            if (ii8Var.m1()) {
                ni8.g(yg8Var);
                yg8Var.D.b("Cannot get trigger URIs from analytics worker thread");
                return;
            }
            if (xe4.i()) {
                ni8.g(yg8Var);
                yg8Var.D.b("Cannot get trigger URIs from main thread");
                return;
            }
            h1();
            ni8.g(yg8Var);
            yg8Var.L.b("Getting trigger URIs (FE)");
            AtomicReference atomicReference = new AtomicReference();
            ni8.g(ii8Var);
            ii8Var.q1(atomicReference, 10000L, "get trigger URIs", new ok8(this, atomicReference, 5, false));
            List list = (List) atomicReference.get();
            if (list == null) {
                ni8.g(yg8Var);
                yg8Var.F.b("Timed out waiting for get trigger URIs");
            } else {
                ni8.g(ii8Var);
                ii8Var.p1(new e98(this, list, 14, false));
            }
        }
    }

    public final PriorityQueue E1() {
        if (this.K == null) {
            this.K = new PriorityQueue(Comparator.comparing(bl8.a, y94.A));
        }
        return this.K;
    }

    public final void F1() {
        ao8 ao8Var;
        f1();
        this.L = false;
        if (E1().isEmpty() || this.G || (ao8Var = (ao8) E1().poll()) == null) {
            return;
        }
        ni8 ni8Var = (ni8) ((ko8) this).y;
        qp8 qp8Var = ni8Var.F;
        ni8.e(qp8Var);
        z34 z34VarA1 = qp8Var.A1();
        if (z34VarA1 != null) {
            this.G = true;
            yg8 yg8Var = ni8Var.C;
            ni8.g(yg8Var);
            a20 a20Var = yg8Var.L;
            String str = ao8Var.x;
            a20Var.c(str, "Registering trigger URI");
            et3 et3VarE = z34VarA1.e(Uri.parse(str));
            if (et3VarE != null) {
                et3VarE.h(new jl2(et3VarE, 0, new ca7(this, ao8Var)), new h30(3, this));
            } else {
                this.G = false;
                E1().add(ao8Var);
            }
        }
    }

    public final boolean j1() {
        return false;
    }

    public final void k1(uj8 uj8Var) {
        f1();
        boolean z = (uj8Var.i(sj8.z) && uj8Var.i(sj8.y)) || ((ni8) ((ko8) this).y).j().p1();
        ni8 ni8Var = (ni8) ((ko8) this).y;
        ii8 ii8Var = ni8Var.D;
        ni8.g(ii8Var);
        ii8Var.f1();
        if (z != ni8Var.W) {
            ii8 ii8Var2 = ni8Var.D;
            ni8.g(ii8Var2);
            ii8Var2.f1();
            ni8Var.W = z;
            ph8 ph8Var = ((ni8) ((ko8) this).y).B;
            ni8.e(ph8Var);
            ph8Var.f1();
            Boolean boolValueOf = ph8Var.k1().contains("measurement_enabled_from_api") ? Boolean.valueOf(ph8Var.k1().getBoolean("measurement_enabled_from_api", true)) : null;
            if (!z || boolValueOf == null || boolValueOf.booleanValue()) {
                x1(false, Boolean.valueOf(z));
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0055, code lost:
    
        if (r14 > 500) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x008c, code lost:
    
        if (r3 > 500) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void l1(java.lang.String r13, java.lang.String r14, android.os.Bundle r15, boolean r16, boolean r17, long r18) {
        /*
            Method dump skipped, instruction units count: 468
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fl8.l1(java.lang.String, java.lang.String, android.os.Bundle, boolean, boolean, long):void");
    }

    public final void m1() {
        String str;
        int i;
        int i2;
        int i3;
        int i4;
        xn8 xn8Var;
        xn8 xn8Var2;
        fl8 fl8Var;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        String strA;
        qi2 qi2Var;
        em7 em7VarH;
        tk8 tk8Var;
        l06 l06Var;
        i33 i33VarJ;
        tk8 tk8Var2;
        f1();
        ni8 ni8Var = (ni8) ((ko8) this).y;
        yg8 yg8Var = ni8Var.C;
        s9 s9Var = ni8Var.H;
        ni8.g(yg8Var);
        yg8Var.K.b("Handle tcf update.");
        ph8 ph8Var = ni8Var.B;
        ni8.e(ph8Var);
        SharedPreferences sharedPreferencesL1 = ph8Var.l1();
        HashMap map = new HashMap();
        wf8 wf8Var = xf8.Z0;
        int i10 = 2;
        if (((Boolean) wf8Var.a(null)).booleanValue()) {
            g06 g06Var = zn8.a;
            sk8 sk8Var = sk8.y;
            yn8 yn8Var = yn8.x;
            AbstractMap.SimpleImmutableEntry simpleImmutableEntry = new AbstractMap.SimpleImmutableEntry(sk8Var, yn8Var);
            sk8 sk8Var2 = sk8.z;
            yn8 yn8Var2 = yn8.y;
            AbstractMap.SimpleImmutableEntry simpleImmutableEntry2 = new AbstractMap.SimpleImmutableEntry(sk8Var2, yn8Var2);
            sk8 sk8Var3 = sk8.A;
            AbstractMap.SimpleImmutableEntry simpleImmutableEntry3 = new AbstractMap.SimpleImmutableEntry(sk8Var3, yn8Var);
            sk8 sk8Var4 = sk8.B;
            AbstractMap.SimpleImmutableEntry simpleImmutableEntry4 = new AbstractMap.SimpleImmutableEntry(sk8Var4, yn8Var);
            sk8 sk8Var5 = sk8.C;
            List listAsList = Arrays.asList(simpleImmutableEntry, simpleImmutableEntry2, simpleImmutableEntry3, simpleImmutableEntry4, new AbstractMap.SimpleImmutableEntry(sk8Var5, yn8Var2), new AbstractMap.SimpleImmutableEntry(sk8.D, yn8Var2), new AbstractMap.SimpleImmutableEntry(sk8.E, yn8Var2));
            qi2 qi2Var2 = new qi2(listAsList != null ? listAsList.size() : 4);
            qi2Var2.S(listAsList);
            l06 l06VarH = qi2Var2.h(true);
            int i11 = s33.z;
            xq6 xq6Var = new xq6("CH");
            char[] cArr = new char[5];
            boolean zContains = sharedPreferencesL1.contains("IABTCF_TCString");
            try {
                i5 = sharedPreferencesL1.getInt("IABTCF_CmpSdkID", -1);
            } catch (ClassCastException unused) {
                i5 = -1;
            }
            try {
                i6 = sharedPreferencesL1.getInt("IABTCF_PolicyVersion", -1);
            } catch (ClassCastException unused2) {
                i6 = -1;
            }
            try {
                i7 = sharedPreferencesL1.getInt("IABTCF_gdprApplies", -1);
            } catch (ClassCastException unused3) {
                i7 = -1;
            }
            int i12 = i6;
            try {
                i8 = sharedPreferencesL1.getInt("IABTCF_PurposeOneTreatment", -1);
            } catch (ClassCastException unused4) {
                i8 = -1;
            }
            try {
                i9 = sharedPreferencesL1.getInt("IABTCF_EnableAdvertiserConsentMode", -1);
                while (true) {
                    boolean zHasNext = em7VarH.hasNext();
                    tk8Var = tk8.B;
                    l06Var = l06VarH;
                    if (!zHasNext) {
                        break;
                    }
                    sk8 sk8Var6 = (sk8) em7VarH.next();
                    em7 em7Var = em7VarH;
                    int iA = sk8Var6.a();
                    String str2 = strA;
                    int i13 = i8;
                    StringBuilder sb = new StringBuilder(String.valueOf(iA).length() + 28);
                    sb.append("IABTCF_PublisherRestrictions");
                    sb.append(iA);
                    String strA2 = zn8.a(sharedPreferencesL1, sb.toString());
                    if (TextUtils.isEmpty(strA2) || strA2.length() < 755) {
                        tk8Var2 = tk8Var;
                    } else {
                        int iDigit = Character.digit(strA2.charAt(754), 10);
                        tk8Var2 = tk8.y;
                        if (iDigit >= 0 && iDigit <= tk8.values().length && iDigit != 0) {
                            if (iDigit == 1) {
                                tk8Var = tk8.z;
                            } else if (iDigit == i10) {
                                tk8Var = tk8.A;
                            }
                            tk8Var2 = tk8Var;
                        }
                    }
                    qi2Var.Q(sk8Var6, tk8Var2);
                    em7VarH = em7Var;
                    l06VarH = l06Var;
                    i8 = i13;
                    strA = str2;
                    i10 = 2;
                }
            } catch (ClassCastException unused5) {
                i9 = -1;
            }
            strA = zn8.a(sharedPreferencesL1, "IABTCF_PublisherCC");
            int i14 = i5;
            qi2Var = new qi2(4);
            s33 s33VarC = l06VarH.y;
            if (s33VarC == null) {
                s33VarC = l06VarH.c();
                l06VarH.y = s33VarC;
            }
            em7VarH = s33VarC.h();
            int i15 = i8;
            String str3 = strA;
            l06 l06VarH2 = qi2Var.h(true);
            String strA3 = zn8.a(sharedPreferencesL1, "IABTCF_PurposeConsents");
            String strA4 = zn8.a(sharedPreferencesL1, "IABTCF_VendorConsents");
            boolean z = !TextUtils.isEmpty(strA4) && strA4.length() >= 755 && strA4.charAt(754) == '1';
            String strA5 = zn8.a(sharedPreferencesL1, "IABTCF_PurposeLegitimateInterests");
            String strA6 = zn8.a(sharedPreferencesL1, "IABTCF_VendorLegitimateInterests");
            boolean z2 = !TextUtils.isEmpty(strA6) && strA6.length() >= 755 && strA6.charAt(754) == '1';
            cArr[0] = '2';
            if (zContains) {
                tk8 tk8Var3 = (tk8) l06VarH2.get(sk8Var);
                tk8 tk8Var4 = (tk8) l06VarH2.get(sk8Var3);
                tk8 tk8Var5 = (tk8) l06VarH2.get(sk8Var4);
                tk8 tk8Var6 = (tk8) l06VarH2.get(sk8Var5);
                qi2 qi2Var3 = new qi2(4);
                qi2Var3.Q("Version", "2");
                boolean z3 = z;
                qi2Var3.Q("VendorConsent", true != z ? "0" : "1");
                boolean z4 = z2;
                qi2Var3.Q("VendorLegitimateInterest", true != z2 ? "0" : "1");
                qi2Var3.Q("gdprApplies", i7 != 1 ? "0" : "1");
                qi2Var3.Q("EnableAdvertiserConsentMode", i9 != 1 ? "0" : "1");
                qi2Var3.Q("PolicyVersion", String.valueOf(i12));
                qi2Var3.Q("CmpSdkID", String.valueOf(i14));
                qi2Var3.Q("PurposeOneTreatment", i15 != 1 ? "0" : "1");
                qi2Var3.Q("PublisherCC", str3);
                qi2Var3.Q("PublisherRestrictions1", String.valueOf(tk8Var3 != null ? tk8Var3.a() : tk8Var.a()));
                qi2Var3.Q("PublisherRestrictions3", String.valueOf(tk8Var4 != null ? tk8Var4.a() : tk8Var.a()));
                qi2Var3.Q("PublisherRestrictions4", String.valueOf(tk8Var5 != null ? tk8Var5.a() : tk8Var.a()));
                qi2Var3.Q("PublisherRestrictions7", String.valueOf(tk8Var6 != null ? tk8Var6.a() : tk8Var.a()));
                qi2Var3.S(l06.f(4, new Object[]{"Purpose1", zn8.d(sk8Var, strA3, strA5), "Purpose3", zn8.d(sk8Var3, strA3, strA5), "Purpose4", zn8.d(sk8Var4, strA3, strA5), "Purpose7", zn8.d(sk8Var5, strA3, strA5)}, null).entrySet());
                int i16 = i9;
                int i17 = i7;
                i33VarJ = qi2Var3.T(l06.f(5, new Object[]{"AuthorizePurpose1", true != zn8.b(sk8Var, l06Var, l06VarH2, xq6Var, cArr, i16, i17, i15, str3, strA3, strA5, z3, z4) ? "0" : "1", "AuthorizePurpose3", true != zn8.b(sk8Var3, l06Var, l06VarH2, xq6Var, cArr, i16, i17, i15, str3, strA3, strA5, z3, z4) ? "0" : "1", "AuthorizePurpose4", true != zn8.b(sk8Var4, l06Var, l06VarH2, xq6Var, cArr, i16, i17, i15, str3, strA3, strA5, z3, z4) ? "0" : "1", "AuthorizePurpose7", true != zn8.b(sk8Var5, l06Var, l06VarH2, xq6Var, cArr, i16, i17, i15, str3, strA3, strA5, z3, z4) ? "0" : "1", "PurposeDiagnostics", new String(cArr)}, null)).j();
            } else {
                i33VarJ = l06.D;
            }
            xn8Var = new xn8(i33VarJ);
            str = "";
        } else {
            String strA7 = zn8.a(sharedPreferencesL1, "IABTCF_VendorConsents");
            str = "";
            if (!str.equals(strA7) && strA7.length() > 754) {
                map.put("GoogleConsent", String.valueOf(strA7.charAt(754)));
            }
            try {
                i = sharedPreferencesL1.getInt("IABTCF_gdprApplies", -1);
            } catch (ClassCastException unused6) {
                i = -1;
            }
            if (i != -1) {
                map.put("gdprApplies", String.valueOf(i));
            }
            try {
                i2 = sharedPreferencesL1.getInt("IABTCF_EnableAdvertiserConsentMode", -1);
            } catch (ClassCastException unused7) {
                i2 = -1;
            }
            if (i2 != -1) {
                map.put("EnableAdvertiserConsentMode", String.valueOf(i2));
            }
            try {
                i3 = sharedPreferencesL1.getInt("IABTCF_PolicyVersion", -1);
            } catch (ClassCastException unused8) {
                i3 = -1;
            }
            if (i3 != -1) {
                map.put("PolicyVersion", String.valueOf(i3));
            }
            String strA8 = zn8.a(sharedPreferencesL1, "IABTCF_PurposeConsents");
            if (!str.equals(strA8)) {
                map.put("PurposeConsents", strA8);
            }
            try {
                i4 = sharedPreferencesL1.getInt("IABTCF_CmpSdkID", -1);
            } catch (ClassCastException unused9) {
                i4 = -1;
            }
            if (i4 != -1) {
                map.put("CmpSdkID", String.valueOf(i4));
            }
            xn8Var = new xn8(map);
        }
        ni8.g(yg8Var);
        a20 a20Var = yg8Var.L;
        a20Var.c(xn8Var, "Tcf preferences read");
        if (!ni8Var.A.q1(null, wf8Var)) {
            if (ph8Var.o1(xn8Var)) {
                Bundle bundleB = xn8Var.b();
                ni8.g(yg8Var);
                a20Var.c(bundleB, "Consent generated from Tcf");
                if (bundleB != Bundle.EMPTY) {
                    s9Var.getClass();
                    A1(bundleB, -30, System.currentTimeMillis());
                }
                Bundle bundle = new Bundle();
                bundle.putString("_tcfd", xn8Var.c());
                n1("auto", "_tcf", bundle);
                return;
            }
            return;
        }
        ph8Var.f1();
        String string = ph8Var.k1().getString("stored_tcf_param", str);
        HashMap map2 = new HashMap();
        if (TextUtils.isEmpty(string)) {
            xn8Var2 = new xn8(map2);
        } else {
            for (String str4 : string.split(";")) {
                String[] strArrSplit = str4.split("=");
                if (strArrSplit.length >= 2 && zn8.a.contains(strArrSplit[0])) {
                    map2.put(strArrSplit[0], strArrSplit[1]);
                }
            }
            xn8Var2 = new xn8(map2);
        }
        if (ph8Var.o1(xn8Var)) {
            Bundle bundleB2 = xn8Var.b();
            ni8.g(yg8Var);
            a20Var.c(bundleB2, "Consent generated from Tcf");
            if (bundleB2 != Bundle.EMPTY) {
                s9Var.getClass();
                fl8Var = this;
                fl8Var.A1(bundleB2, -30, System.currentTimeMillis());
            } else {
                fl8Var = this;
            }
            Bundle bundle2 = new Bundle();
            HashMap map3 = xn8Var2.a;
            String str5 = (map3.isEmpty() || ((String) map3.get("Version")) != null) ? "0" : "1";
            Bundle bundleB3 = xn8Var.b();
            Bundle bundleB4 = xn8Var2.b();
            bundle2.putString("_tcfm", str5.concat((bundleB3.size() == bundleB4.size() && Objects.equals(bundleB3.getString("ad_storage"), bundleB4.getString("ad_storage")) && Objects.equals(bundleB3.getString("ad_personalization"), bundleB4.getString("ad_personalization")) && Objects.equals(bundleB3.getString("ad_user_data"), bundleB4.getString("ad_user_data"))) ? "0" : "1"));
            String str6 = (String) xn8Var.a.get("PurposeDiagnostics");
            if (TextUtils.isEmpty(str6)) {
                str6 = "200000";
            }
            bundle2.putString("_tcfd2", str6);
            bundle2.putString("_tcfd", xn8Var.c());
            fl8Var.n1("auto", "_tcf", bundle2);
        }
    }

    public final void n1(String str, String str2, Bundle bundle) {
        f1();
        ((ni8) ((ko8) this).y).H.getClass();
        o1(System.currentTimeMillis(), bundle, str, str2);
    }

    public final void o1(long j, Bundle bundle, String str, String str2) {
        f1();
        boolean z = true;
        if (this.B != null && !qp8.E1(str2)) {
            z = false;
        }
        p1(str, str2, j, bundle, true, z, true);
    }

    /* JADX WARN: Code duplicated, block: B:194:0x050c */
    /* JADX WARN: Code duplicated, block: B:225:0x0518 */
    public final void p1(String str, String str2, long j, Bundle bundle, boolean z, boolean z2, boolean z3) {
        fl8 fl8Var;
        qp8 qp8Var;
        ph8 ph8Var;
        boolean z4;
        qp8 qp8Var2;
        long j2;
        boolean zA;
        long j3;
        int i;
        boolean zN1;
        RemoteException e;
        Iterator it;
        ni8 ni8Var;
        Bundle[] bundleArr;
        int i2;
        lq7.i(str);
        lq7.l(bundle);
        f1();
        h1();
        ni8 ni8Var2 = (ni8) ((ko8) this).y;
        boolean zA2 = ni8Var2.a();
        wn8 wn8Var = ni8Var2.E;
        qb8 qb8Var = ni8Var2.A;
        Context context = ni8Var2.x;
        qp8 qp8Var3 = ni8Var2.F;
        yg8 yg8Var = ni8Var2.C;
        if (!zA2) {
            ni8.g(yg8Var);
            yg8Var.K.b("Event not sent since app measurement is disabled");
            return;
        }
        List list = ni8Var2.l().I;
        if (list != null && !list.contains(str2)) {
            ni8.g(yg8Var);
            yg8Var.K.d(str2, str, "Dropping non-safelisted event. event name, origin");
            return;
        }
        if (!this.D) {
            this.D = true;
            try {
                try {
                    (!ni8Var2.y ? Class.forName("com.google.android.gms.tagmanager.TagManagerService", true, context.getClassLoader()) : Class.forName("com.google.android.gms.tagmanager.TagManagerService")).getDeclaredMethod("initialize", Context.class).invoke(null, context);
                } catch (Exception e2) {
                    ni8.g(yg8Var);
                    yg8Var.G.c(e2, "Failed to invoke Tag Manager's initialize() method");
                }
            } catch (ClassNotFoundException unused) {
                ni8.g(yg8Var);
                yg8Var.J.b("Tag Manager is not found and thus will not be used");
            }
        }
        qg8 qg8Var = ni8Var2.G;
        ph8 ph8Var2 = ni8Var2.B;
        s9 s9Var = ni8Var2.H;
        if (!qb8Var.q1(null, xf8.f1) && "_cmp".equals(str2) && bundle.containsKey("gclid")) {
            String string = bundle.getString("gclid");
            s9Var.getClass();
            fl8Var = this;
            fl8Var.r1(System.currentTimeMillis(), string, "auto", "_lgclid");
        } else {
            fl8Var = this;
        }
        if (!z || qp8.H[0].equals(str2)) {
            qp8Var = qp8Var3;
            ph8Var = ph8Var2;
        } else {
            ni8.e(qp8Var3);
            ni8.e(ph8Var2);
            ph8Var = ph8Var2;
            qp8Var = qp8Var3;
            qp8Var.r1(bundle, ph8Var.W.V());
        }
        fv6 fv6Var = fl8Var.U;
        if (!z3 && !"_iap".equals(str2)) {
            ni8.e(qp8Var);
            int i3 = 2;
            if (!qp8Var.g2("event", str2)) {
                i2 = 40;
            } else if (qp8Var.i2("event", sn2.d, sn2.e, str2)) {
                ((ni8) ((ko8) qp8Var).y).getClass();
                i2 = 40;
                if (qp8Var.j2("event", 40, str2)) {
                    i3 = 0;
                }
            } else {
                i3 = 13;
                i2 = 40;
            }
            if (i3 != 0) {
                ni8.g(yg8Var);
                yg8Var.F.c(qg8Var.a(str2), "Invalid public event name. Event will not be logged (FE)");
                ni8.e(qp8Var);
                qp8.w1(fv6Var, null, i3, "_ev", qp8.l1(str2, i2, true), str2 != null ? str2.length() : 0);
                return;
            }
        }
        wl8 wl8Var = ni8Var2.I;
        ni8.f(wl8Var);
        pl8 pl8VarM1 = wl8Var.m1(false);
        if (pl8VarM1 != null && !bundle.containsKey("_sc")) {
            pl8VarM1.d = true;
        }
        qp8.X1(pl8VarM1, bundle, z && !z3);
        boolean zEquals = "am".equals(str);
        boolean zE1 = qp8.E1(str2);
        if (z) {
            z4 = zEquals;
            if (fl8Var.B != null && !zE1) {
                if (!z4) {
                    ni8.g(yg8Var);
                    yg8Var.K.d(qg8Var.a(str2), qg8Var.e(bundle), "Passing event to registered event handler (FE)");
                    lq7.l(fl8Var.B);
                    p07 p07Var = fl8Var.B;
                    p07Var.getClass();
                    try {
                        xd8 xd8Var = (xd8) ((ie8) p07Var.x);
                        Parcel parcelI = xd8Var.I();
                        parcelI.writeString(str);
                        parcelI.writeString(str2);
                        yc8.b(parcelI, bundle);
                        parcelI.writeLong(j);
                        xd8Var.J(parcelI, 1);
                        return;
                    } catch (RemoteException e3) {
                        ni8 ni8Var3 = ((AppMeasurementDynamiteService) p07Var.y).g;
                        if (ni8Var3 != null) {
                            yg8 yg8Var2 = ni8Var3.C;
                            ni8.g(yg8Var2);
                            yg8Var2.G.c(e3, "Event interceptor threw exception");
                            return;
                        }
                        return;
                    }
                }
                z4 = true;
            }
        } else {
            z4 = zEquals;
        }
        if (ni8Var2.c()) {
            ni8.e(qp8Var);
            ni8 ni8Var4 = (ni8) ((ko8) qp8Var).y;
            int iK2 = qp8Var.k2(str2);
            if (iK2 != 0) {
                ni8.g(yg8Var);
                yg8Var.F.c(qg8Var.a(str2), "Invalid event name. Event will not be logged (FE)");
                String strL1 = qp8.l1(str2, 40, true);
                int length = str2 != null ? str2.length() : 0;
                ni8.e(qp8Var);
                qp8.w1(fv6Var, null, iK2, "_ev", strL1, length);
                return;
            }
            Bundle bundleO1 = qp8Var.o1(str2, bundle, Collections.unmodifiableList(Arrays.asList("_o", "_sn", "_sc", "_si")), z3);
            lq7.l(bundleO1);
            ni8.f(wl8Var);
            qp8 qp8Var4 = qp8Var;
            if (wl8Var.m1(false) == null || !"_ae".equals(str2)) {
                qp8Var2 = qp8Var4;
                j2 = 0;
            } else {
                ni8.f(wn8Var);
                x40 x40Var = wn8Var.D;
                j2 = 0;
                ((ni8) ((ko8) ((wn8) x40Var.A)).y).H.getClass();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                long j4 = jElapsedRealtime - x40Var.y;
                x40Var.y = jElapsedRealtime;
                qp8Var2 = qp8Var4;
                if (j4 > 0) {
                    qp8Var2.N1(bundleO1, j4);
                }
            }
            if (!"auto".equals(str) && "_ssr".equals(str2)) {
                String string2 = bundleO1.getString("_ffr");
                int i4 = l17.a;
                if (string2 == null || string2.trim().isEmpty()) {
                    string2 = null;
                } else if (string2 != null) {
                    string2 = string2.trim();
                }
                ph8 ph8Var3 = ni8Var4.B;
                ni8.e(ph8Var3);
                if (Objects.equals(string2, ph8Var3.T.A())) {
                    yg8 yg8Var3 = ni8Var4.C;
                    ni8.g(yg8Var3);
                    yg8Var3.K.b("Not logging duplicate session_start_with_rollout event");
                    return;
                } else {
                    ph8 ph8Var4 = ni8Var4.B;
                    ni8.e(ph8Var4);
                    ph8Var4.T.B(string2);
                }
            } else if ("_ae".equals(str2)) {
                ph8 ph8Var5 = ni8Var4.B;
                ni8.e(ph8Var5);
                String strA = ph8Var5.T.A();
                if (!TextUtils.isEmpty(strA)) {
                    bundleO1.putString("_ffr", strA);
                }
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(bundleO1);
            if (qb8Var.q1(null, xf8.U0)) {
                ni8.f(wn8Var);
                wn8Var.f1();
                zA = wn8Var.B;
            } else {
                ni8.e(ph8Var);
                zA = ph8Var.Q.a();
            }
            ni8.e(ph8Var);
            if (ph8Var.N.d() > j2 && ph8Var.q1(j) && zA) {
                ni8.g(yg8Var);
                yg8Var.L.b("Current session is expired, remove the session number, ID, and engagement time");
                s9Var.getClass();
                j3 = j2;
                i = 0;
                r1(System.currentTimeMillis(), null, "auto", "_sid");
                r1(System.currentTimeMillis(), null, "auto", "_sno");
                r1(System.currentTimeMillis(), null, "auto", "_se");
                ph8Var.O.h(j3);
            } else {
                j3 = j2;
                i = 0;
            }
            if (bundleO1.getLong("extend_session", j3) == 1) {
                ni8.g(yg8Var);
                yg8Var.L.b("EXTEND_SESSION param attached: initiate a new session or extend the current active session");
                ni8.f(wn8Var);
                wn8Var.C.d(j);
            }
            ArrayList arrayList2 = new ArrayList(bundleO1.keySet());
            Collections.sort(arrayList2);
            int size = arrayList2.size();
            for (int i5 = i; i5 < size; i5++) {
                String str3 = (String) arrayList2.get(i5);
                if (str3 != null) {
                    ni8.e(qp8Var2);
                    Object obj = bundleO1.get(str3);
                    if (obj instanceof Bundle) {
                        Bundle[] bundleArr2 = new Bundle[1];
                        bundleArr2[i] = (Bundle) obj;
                        bundleArr = bundleArr2;
                    } else if (obj instanceof Parcelable[]) {
                        Parcelable[] parcelableArr = (Parcelable[]) obj;
                        bundleArr = (Bundle[]) Arrays.copyOf(parcelableArr, parcelableArr.length, Bundle[].class);
                    } else if (obj instanceof ArrayList) {
                        ArrayList arrayList3 = (ArrayList) obj;
                        bundleArr = (Bundle[]) arrayList3.toArray(new Bundle[arrayList3.size()]);
                    } else {
                        bundleArr = null;
                    }
                    if (bundleArr != null) {
                        bundleO1.putParcelableArray(str3, bundleArr);
                    }
                }
            }
            int i6 = i;
            while (i6 < arrayList.size()) {
                Bundle bundleH1 = (Bundle) arrayList.get(i6);
                String str4 = i6 != 0 ? "_ep" : str2;
                bundleH1.putString("_o", str);
                qp8 qp8Var5 = qp8Var2;
                if (z2) {
                    bundleH1 = qp8Var5.H1(bundleH1);
                }
                Bundle bundle2 = bundleH1;
                uc8 uc8Var = new uc8(str4, new sc8(bundle2), str, j);
                bn8 bn8VarJ = ni8Var2.j();
                bn8VarJ.getClass();
                bn8VarJ.f1();
                bn8VarJ.h1();
                bn8VarJ.s1();
                og8 og8VarI = ((ni8) ((ko8) bn8VarJ).y).i();
                og8VarI.getClass();
                Parcel parcelObtain = Parcel.obtain();
                j98.b(uc8Var, parcelObtain, i);
                byte[] bArrMarshall = parcelObtain.marshall();
                parcelObtain.recycle();
                if (bArrMarshall.length > 131072) {
                    yg8 yg8Var4 = ((ni8) ((ko8) og8VarI).y).C;
                    ni8.g(yg8Var4);
                    yg8Var4.E.b("Event is too long for local database. Sending event directly to service");
                    zN1 = false;
                } else {
                    zN1 = og8VarI.n1(bArrMarshall, 0);
                }
                bn8VarJ.u1(new wq5(bn8VarJ, bn8VarJ.w1(true), zN1, uc8Var, 5));
                if (!z4) {
                    Iterator it2 = this.C.iterator();
                    while (it2.hasNext()) {
                        aq8 aq8Var = (aq8) it2.next();
                        Bundle bundle3 = new Bundle(bundle2);
                        aq8Var.getClass();
                        try {
                            xd8 xd8Var2 = (xd8) aq8Var.a;
                            Parcel parcelI2 = xd8Var2.I();
                            parcelI2.writeString(str);
                            try {
                                parcelI2.writeString(str2);
                                yc8.b(parcelI2, bundle3);
                                parcelI2.writeLong(j);
                                it = it2;
                                try {
                                    xd8Var2.J(parcelI2, 1);
                                } catch (RemoteException e4) {
                                    e = e4;
                                    ni8Var = aq8Var.b.g;
                                    if (ni8Var != null) {
                                        yg8 yg8Var5 = ni8Var.C;
                                        ni8.g(yg8Var5);
                                        yg8Var5.G.c(e, "Event listener threw exception");
                                    }
                                }
                            } catch (RemoteException e5) {
                                e = e5;
                                it = it2;
                                ni8Var = aq8Var.b.g;
                                if (ni8Var != null) {
                                    yg8 yg8Var6 = ni8Var.C;
                                    ni8.g(yg8Var6);
                                    yg8Var6.G.c(e, "Event listener threw exception");
                                }
                                it2 = it;
                            }
                        } catch (RemoteException e6) {
                            e = e6;
                        }
                        it2 = it;
                    }
                }
                i6++;
                qp8Var2 = qp8Var5;
                i = 0;
            }
            ni8.f(wl8Var);
            if (wl8Var.m1(false) == null || !"_ae".equals(str2)) {
                return;
            }
            ni8.f(wn8Var);
            s9Var.getClass();
            wn8Var.D.a(true, true, SystemClock.elapsedRealtime());
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0021 */
    public final void q1(String str, String str2, Object obj, boolean z, long j) {
        int iL2;
        int length;
        ni8 ni8Var = (ni8) ((ko8) this).y;
        if (z) {
            qp8 qp8Var = ni8Var.F;
            ni8.e(qp8Var);
            iL2 = qp8Var.l2(str2);
        } else {
            qp8 qp8Var2 = ni8Var.F;
            ni8.e(qp8Var2);
            if (!qp8Var2.g2("user property", str2)) {
                iL2 = 6;
            } else if (qp8Var2.i2("user property", un2.d, null, str2)) {
                ((ni8) ((ko8) qp8Var2).y).getClass();
                if (qp8Var2.j2("user property", 24, str2)) {
                    iL2 = 0;
                } else {
                    iL2 = 6;
                }
            } else {
                iL2 = 15;
            }
        }
        fv6 fv6Var = this.U;
        if (iL2 != 0) {
            ni8.e(ni8Var.F);
            String strL1 = qp8.l1(str2, 24, true);
            length = str2 != null ? str2.length() : 0;
            ni8.e(ni8Var.F);
            qp8.w1(fv6Var, null, iL2, "_ev", strL1, length);
            return;
        }
        String str3 = str == null ? "app" : str;
        if (obj == null) {
            ii8 ii8Var = ni8Var.D;
            ni8.g(ii8Var);
            ii8Var.p1(new uc7(this, str3, str2, null, j, 2));
            return;
        }
        qp8 qp8Var3 = ni8Var.F;
        qp8 qp8Var4 = ni8Var.F;
        ni8.e(qp8Var3);
        int iT1 = qp8Var3.t1(obj, str2);
        if (iT1 != 0) {
            ni8.e(qp8Var4);
            String strL2 = qp8.l1(str2, 24, true);
            length = ((obj instanceof String) || (obj instanceof CharSequence)) ? obj.toString().length() : 0;
            ni8.e(qp8Var4);
            qp8.w1(fv6Var, null, iT1, "_ev", strL2, length);
            return;
        }
        ni8.e(qp8Var4);
        Object objU1 = qp8Var4.u1(obj, str2);
        if (objU1 != null) {
            ii8 ii8Var2 = ni8Var.D;
            ni8.g(ii8Var2);
            ii8Var2.p1(new uc7(this, str3, str2, objU1, j, 2));
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0055 */
    /* JADX WARN: Code duplicated, block: B:17:0x0057 */
    /* JADX WARN: Code duplicated, block: B:18:0x0064 */
    public final void r1(long j, Object obj, String str, String str2) {
        String str3;
        boolean zN1;
        Object objValueOf = obj;
        ni8 ni8Var = (ni8) ((ko8) this).y;
        lq7.i(str);
        lq7.i(str2);
        f1();
        h1();
        if ("allow_personalized_ads".equals(str2)) {
            String str4 = "_npa";
            if (objValueOf instanceof String) {
                String str5 = (String) objValueOf;
                if (!TextUtils.isEmpty(str5)) {
                    long j2 = true != "false".equals(str5.toLowerCase(Locale.ENGLISH)) ? 0L : 1L;
                    objValueOf = Long.valueOf(j2);
                    ph8 ph8Var = ni8Var.B;
                    ni8.e(ph8Var);
                    ph8Var.K.B(j2 == 1 ? "true" : "false");
                } else if (objValueOf == null) {
                    ph8 ph8Var2 = ni8Var.B;
                    ni8.e(ph8Var2);
                    ph8Var2.K.B("unset");
                } else {
                    str4 = str2;
                }
            } else if (objValueOf == null) {
                ph8 ph8Var3 = ni8Var.B;
                ni8.e(ph8Var3);
                ph8Var3.K.B("unset");
            } else {
                str4 = str2;
            }
            yg8 yg8Var = ni8Var.C;
            ni8.g(yg8Var);
            yg8Var.L.d("non_personalized_ads(_npa)", objValueOf, "Setting user property(FE)");
            str3 = str4;
        } else {
            str3 = str2;
        }
        Object obj2 = objValueOf;
        if (!ni8Var.a()) {
            yg8 yg8Var2 = ni8Var.C;
            ni8.g(yg8Var2);
            yg8Var2.L.b("User property not set since app measurement is disabled");
            return;
        }
        if (ni8Var.c()) {
            kp8 kp8Var = new kp8(j, obj2, str3, str);
            bn8 bn8VarJ = ni8Var.j();
            bn8VarJ.f1();
            bn8VarJ.h1();
            bn8VarJ.s1();
            og8 og8VarI = ((ni8) ((ko8) bn8VarJ).y).i();
            og8VarI.getClass();
            Parcel parcelObtain = Parcel.obtain();
            j98.c(kp8Var, parcelObtain);
            byte[] bArrMarshall = parcelObtain.marshall();
            parcelObtain.recycle();
            if (bArrMarshall.length > 131072) {
                yg8 yg8Var3 = ((ni8) ((ko8) og8VarI).y).C;
                ni8.g(yg8Var3);
                yg8Var3.E.b("User property too long for local database. Sending directly to service");
                zN1 = false;
            } else {
                zN1 = og8VarI.n1(bArrMarshall, 1);
            }
            bn8VarJ.u1(new wq5(bn8VarJ, bn8VarJ.w1(true), zN1, kp8Var, 4));
        }
    }

    public final void s1() {
        f1();
        h1();
        ni8 ni8Var = (ni8) ((ko8) this).y;
        if (ni8Var.c()) {
            qb8 qb8Var = ni8Var.A;
            ((ni8) ((ko8) qb8Var).y).getClass();
            Boolean boolS1 = qb8Var.s1("google_analytics_deferred_deep_link_enabled");
            if (boolS1 != null && boolS1.booleanValue()) {
                yg8 yg8Var = ni8Var.C;
                ni8.g(yg8Var);
                yg8Var.K.b("Deferred Deep Link feature enabled.");
                ii8 ii8Var = ni8Var.D;
                ni8.g(ii8Var);
                ii8Var.p1(new zj8(this, 2));
            }
            bn8 bn8VarJ = ni8Var.j();
            bn8VarJ.f1();
            bn8VarJ.h1();
            uq8 uq8VarW1 = bn8VarJ.w1(true);
            bn8VarJ.s1();
            ni8 ni8Var2 = (ni8) ((ko8) bn8VarJ).y;
            ni8Var2.A.q1(null, xf8.b1);
            ni8Var2.i().n1(new byte[0], 3);
            bn8VarJ.u1(new dm8(bn8VarJ, uq8VarW1, 1));
            this.Q = false;
            ph8 ph8Var = ni8Var.B;
            ni8.e(ph8Var);
            ph8Var.f1();
            String string = ph8Var.k1().getString("previous_os_version", null);
            ((ni8) ((ko8) ph8Var).y).k().i1();
            String str = Build.VERSION.RELEASE;
            if (!TextUtils.isEmpty(str) && !str.equals(string)) {
                SharedPreferences.Editor editorEdit = ph8Var.k1().edit();
                editorEdit.putString("previous_os_version", str);
                editorEdit.apply();
            }
            if (TextUtils.isEmpty(string)) {
                return;
            }
            ni8Var.k().i1();
            if (string.equals(str)) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("_po", string);
            n1("auto", "_ou", bundle);
        }
    }

    public final void t1(Bundle bundle, long j) {
        ni8 ni8Var = (ni8) ((ko8) this).y;
        lq7.l(bundle);
        Bundle bundle2 = new Bundle(bundle);
        if (!TextUtils.isEmpty(bundle2.getString("app_id"))) {
            yg8 yg8Var = ni8Var.C;
            ni8.g(yg8Var);
            yg8Var.G.b("Package name should be null when calling setConditionalUserProperty");
        }
        bundle2.remove("app_id");
        ek8.P(bundle2, "app_id", String.class, null);
        ek8.P(bundle2, "origin", String.class, null);
        ek8.P(bundle2, "name", String.class, null);
        ek8.P(bundle2, "value", Object.class, null);
        ek8.P(bundle2, "trigger_event_name", String.class, null);
        ek8.P(bundle2, "trigger_timeout", Long.class, 0L);
        ek8.P(bundle2, "timed_out_event_name", String.class, null);
        ek8.P(bundle2, "timed_out_event_params", Bundle.class, null);
        ek8.P(bundle2, "triggered_event_name", String.class, null);
        ek8.P(bundle2, "triggered_event_params", Bundle.class, null);
        ek8.P(bundle2, "time_to_live", Long.class, 0L);
        ek8.P(bundle2, "expired_event_name", String.class, null);
        ek8.P(bundle2, "expired_event_params", Bundle.class, null);
        lq7.i(bundle2.getString("name"));
        lq7.i(bundle2.getString("origin"));
        lq7.l(bundle2.get("value"));
        bundle2.putLong("creation_timestamp", j);
        String string = bundle2.getString("name");
        Object obj = bundle2.get("value");
        qp8 qp8Var = ni8Var.F;
        qg8 qg8Var = ni8Var.G;
        yg8 yg8Var2 = ni8Var.C;
        ni8.e(qp8Var);
        if (qp8Var.l2(string) != 0) {
            ni8.g(yg8Var2);
            yg8Var2.D.c(qg8Var.c(string), "Invalid conditional user property name");
            return;
        }
        ni8.e(qp8Var);
        if (qp8Var.t1(obj, string) != 0) {
            ni8.g(yg8Var2);
            yg8Var2.D.d(qg8Var.c(string), obj, "Invalid conditional user property value");
            return;
        }
        Object objU1 = qp8Var.u1(obj, string);
        if (objU1 == null) {
            ni8.g(yg8Var2);
            yg8Var2.D.d(qg8Var.c(string), obj, "Unable to normalize conditional user property value");
            return;
        }
        ek8.O(bundle2, objU1);
        long j2 = bundle2.getLong("trigger_timeout");
        if (!TextUtils.isEmpty(bundle2.getString("trigger_event_name")) && (j2 > 15552000000L || j2 < 1)) {
            ni8.g(yg8Var2);
            yg8Var2.D.d(qg8Var.c(string), Long.valueOf(j2), "Invalid conditional user property timeout");
            return;
        }
        long j3 = bundle2.getLong("time_to_live");
        if (j3 > 15552000000L || j3 < 1) {
            ni8.g(yg8Var2);
            yg8Var2.D.d(qg8Var.c(string), Long.valueOf(j3), "Invalid conditional user property time to live");
        } else {
            ii8 ii8Var = ni8Var.D;
            ni8.g(ii8Var);
            ii8Var.p1(new pk8(this, bundle2, 0));
        }
    }

    public final void u1(String str, String str2, Bundle bundle) {
        ni8 ni8Var = (ni8) ((ko8) this).y;
        ni8Var.H.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        lq7.i(str);
        Bundle bundle2 = new Bundle();
        bundle2.putString("name", str);
        bundle2.putLong("creation_timestamp", jCurrentTimeMillis);
        if (str2 != null) {
            bundle2.putString("expired_event_name", str2);
            bundle2.putBundle("expired_event_params", bundle);
        }
        ii8 ii8Var = ni8Var.D;
        ni8.g(ii8Var);
        ii8Var.p1(new pk8(this, bundle2, 1));
    }

    public final String v1() {
        ni8 ni8Var = (ni8) ((ko8) this).y;
        try {
            return to.H(ni8Var.x, ni8Var.M);
        } catch (IllegalStateException e) {
            yg8 yg8Var = ni8Var.C;
            ni8.g(yg8Var);
            yg8Var.D.c(e, "getGoogleAppId failed with exception");
            return null;
        }
    }

    public final void w1(uj8 uj8Var, long j, boolean z) {
        int i = uj8Var.b;
        f1();
        h1();
        ni8 ni8Var = (ni8) ((ko8) this).y;
        ph8 ph8Var = ni8Var.B;
        yg8 yg8Var = ni8Var.C;
        ni8.e(ph8Var);
        uj8 uj8VarN1 = ph8Var.n1();
        if (j <= this.O && uj8.l(uj8VarN1.b, i)) {
            ni8.g(yg8Var);
            yg8Var.J.c(uj8Var, "Dropped out-of-date consent setting, proposed settings");
            return;
        }
        ph8 ph8Var2 = ni8Var.B;
        ni8.e(ph8Var2);
        ph8Var2.f1();
        if (!uj8.l(i, ph8Var2.k1().getInt("consent_source", 100))) {
            ni8.g(yg8Var);
            yg8Var.J.c(Integer.valueOf(i), "Lower precedence consent source ignored, proposed source");
            return;
        }
        SharedPreferences.Editor editorEdit = ph8Var2.k1().edit();
        editorEdit.putString("consent_settings", uj8Var.g());
        editorEdit.putInt("consent_source", i);
        editorEdit.apply();
        ni8.g(yg8Var);
        yg8Var.L.c(uj8Var, "Setting storage consent(FE)");
        this.O = j;
        if (ni8Var.j().q1()) {
            bn8 bn8VarJ = ni8Var.j();
            bn8VarJ.f1();
            bn8VarJ.h1();
            bn8VarJ.u1(new um8(bn8VarJ, 2));
        } else {
            bn8 bn8VarJ2 = ni8Var.j();
            bn8VarJ2.f1();
            bn8VarJ2.h1();
            if (bn8VarJ2.p1()) {
                bn8VarJ2.u1(new dm8(bn8VarJ2, bn8VarJ2.w1(false)));
            }
        }
        if (z) {
            ni8Var.j().k1(new AtomicReference());
        }
    }

    public final void x1(boolean z, Boolean bool) {
        f1();
        h1();
        ni8 ni8Var = (ni8) ((ko8) this).y;
        yg8 yg8Var = ni8Var.C;
        ni8.g(yg8Var);
        yg8Var.K.c(bool, "Setting app measurement enabled (FE)");
        ph8 ph8Var = ni8Var.B;
        ni8.e(ph8Var);
        ph8Var.f1();
        SharedPreferences.Editor editorEdit = ph8Var.k1().edit();
        if (bool != null) {
            editorEdit.putBoolean("measurement_enabled", bool.booleanValue());
        } else {
            editorEdit.remove("measurement_enabled");
        }
        editorEdit.apply();
        if (z) {
            ph8Var.f1();
            SharedPreferences.Editor editorEdit2 = ph8Var.k1().edit();
            if (bool != null) {
                editorEdit2.putBoolean("measurement_enabled_from_api", bool.booleanValue());
            } else {
                editorEdit2.remove("measurement_enabled_from_api");
            }
            editorEdit2.apply();
        }
        ii8 ii8Var = ni8Var.D;
        ni8.g(ii8Var);
        ii8Var.f1();
        if (ni8Var.W || !(bool == null || bool.booleanValue())) {
            y1();
        }
    }

    public final void y1() {
        f1();
        ni8 ni8Var = (ni8) ((ko8) this).y;
        ph8 ph8Var = ni8Var.B;
        yg8 yg8Var = ni8Var.C;
        s9 s9Var = ni8Var.H;
        ni8.e(ph8Var);
        String strA = ph8Var.K.A();
        if (strA != null) {
            if ("unset".equals(strA)) {
                s9Var.getClass();
                r1(System.currentTimeMillis(), null, "app", "_npa");
            } else {
                Long lValueOf = Long.valueOf(true != "true".equals(strA) ? 0L : 1L);
                s9Var.getClass();
                r1(System.currentTimeMillis(), lValueOf, "app", "_npa");
            }
        }
        if (!ni8Var.a() || !this.Q) {
            ni8.g(yg8Var);
            yg8Var.K.b("Updating Scion state (FE)");
            bn8 bn8VarJ = ni8Var.j();
            bn8VarJ.f1();
            bn8VarJ.h1();
            bn8VarJ.u1(new dm8(bn8VarJ, bn8VarJ.w1(true), 3));
            return;
        }
        ni8.g(yg8Var);
        yg8Var.K.b("Recording app launch after enabling measurement for the first time (FE)");
        s1();
        wn8 wn8Var = ni8Var.E;
        ni8.f(wn8Var);
        wn8Var.C.c();
        ii8 ii8Var = ni8Var.D;
        ni8.g(ii8Var);
        ii8Var.p1(new zj8(this, 1));
    }

    public final void z1() {
        ni8 ni8Var = (ni8) ((ko8) this).y;
        if (!(ni8Var.x.getApplicationContext() instanceof Application) || this.A == null) {
            return;
        }
        ((Application) ni8Var.x.getApplicationContext()).unregisterActivityLifecycleCallbacks(this.A);
    }
}
