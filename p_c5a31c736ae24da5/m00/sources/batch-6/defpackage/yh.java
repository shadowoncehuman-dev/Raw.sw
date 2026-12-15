package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.Serializable;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class yh {
    public final Object a;
    public Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public Object h;
    public final Object i;

    public yh(df1 df1Var, wi4 wi4Var, f51 f51Var, ki7 ki7Var, et7 et7Var, g00 g00Var, pf1 pf1Var, oc7 oc7Var, List list) {
        wi4Var.getClass();
        f51Var.getClass();
        et7Var.getClass();
        g00Var.getClass();
        list.getClass();
        this.a = df1Var;
        this.b = wi4Var;
        this.c = f51Var;
        this.d = ki7Var;
        this.e = et7Var;
        this.f = g00Var;
        this.g = pf1Var;
        this.h = new oc7(this, oc7Var, list, "Deserializer for \"" + f51Var.getName() + '\"', pf1Var != null ? pf1Var.k() : "[container not found]");
        this.i = new ea4(this);
    }

    public yh a(f51 f51Var, List list, wi4 wi4Var, ki7 ki7Var, et7 et7Var, g00 g00Var) {
        list.getClass();
        wi4Var.getClass();
        et7Var.getClass();
        g00Var.getClass();
        df1 df1Var = (df1) this.a;
        int i = g00Var.b;
        if ((i != 1 || g00Var.c < 4) && i <= 1) {
            et7Var = (et7) this.e;
        }
        return new yh(df1Var, wi4Var, f51Var, ki7Var, et7Var, g00Var, (pf1) this.g, (oc7) this.h, list);
    }

    public void c(int i, int i2, Intent intent) {
        ir3 ir3Var;
        String str = (String) ((HashMap) this.c).get(Integer.valueOf(i));
        if (str == null) {
            return;
        }
        uh uhVar = (uh) ((HashMap) this.f).get(str);
        HashMap map = (HashMap) this.g;
        vh vhVar = (vh) ((HashMap) this.e).get(str);
        vq3 vq3Var = (vhVar == null || (ir3Var = vhVar.a) == null) ? null : ir3Var.d;
        if ((uhVar != null ? uhVar.b : null) != null && ((ArrayList) this.h).contains(str)) {
            Object obj = map.get(str);
            obj.getClass();
            uhVar.b.h(uhVar.c.b((Serializable) obj, i2, intent));
            ((ArrayList) this.h).remove(str);
            return;
        }
        if (vq3Var == null || vq3Var.compareTo(vq3.A) < 0 || uhVar == null || !((ArrayList) this.h).contains(str)) {
            ((Bundle) this.i).putParcelable(str, new h7(i2, intent));
            return;
        }
        Object obj2 = map.get(str);
        obj2.getClass();
        Serializable serializable = (Serializable) obj2;
        uhVar.a.i(serializable, uhVar.c.b(serializable, i2, intent));
        ((ArrayList) this.h).remove(str);
    }

    public re d() {
        Activity activityD = ((mh) this.a).d();
        re reVar = activityD instanceof re ? (re) activityD : null;
        if (reVar != null) {
            return reVar;
        }
        p70.s("Current Activity is not available at the moment");
        return null;
    }

    public void e(pu puVar, int i) {
        byte[] bArr;
        long j;
        st stVar;
        String str;
        st stVar2;
        int i2;
        IOException e;
        ud0 ud0VarK;
        String str2;
        Integer numValueOf;
        oc7 oc7Var;
        yh yhVar = this;
        pu puVar2 = puVar;
        byte[] bArr2 = puVar2.b;
        b86 b86Var = (b86) yhVar.f;
        kf7 kf7VarA = ((kd4) yhVar.b).a(puVar2.a);
        long jMax = 0;
        while (((Boolean) b86Var.B(new zp7(yhVar, puVar2, 0))).booleanValue()) {
            Iterable iterable = (Iterable) b86Var.B(new zp7(yhVar, puVar2, 1));
            if (!iterable.iterator().hasNext()) {
                return;
            }
            if (kf7VarA == null) {
                f66.k("Uploader", "Unknown backend for %s, deleting event batch for it...", puVar2);
                stVar2 = new st(3, -1L);
                bArr = bArr2;
                j = jMax;
                i2 = 2;
            } else {
                ArrayList<xt> arrayList = new ArrayList();
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(((hu) it.next()).c);
                }
                if (bArr2 != null) {
                    b86 b86Var2 = (b86) yhVar.i;
                    Objects.requireNonNull(b86Var2);
                    xi0 xi0Var = (xi0) b86Var.B(new yp7(b86Var2, 0));
                    sa6 sa6Var = new sa6(2);
                    sa6Var.D = new HashMap();
                    sa6Var.B = Long.valueOf(((ck4) yhVar.g).i());
                    sa6Var.C = Long.valueOf(((ck4) yhVar.h).i());
                    sa6Var.y = "GDT_CLIENT_METRICS";
                    yr1 yr1Var = new yr1("proto");
                    xi0Var.getClass();
                    zu4 zu4Var = lg5.a;
                    zu4Var.getClass();
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        zu4Var.c(xi0Var, byteArrayOutputStream);
                    } catch (IOException unused) {
                    }
                    sa6Var.A = new qr1(yr1Var, byteArrayOutputStream.toByteArray());
                    arrayList.add(((vd0) kf7VarA).a(sa6Var.x()));
                }
                vd0 vd0Var = (vd0) kf7VarA;
                HashMap map = new HashMap();
                for (xt xtVar : arrayList) {
                    String str3 = xtVar.a;
                    if (map.containsKey(str3)) {
                        ((List) map.get(str3)).add(xtVar);
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(xtVar);
                        map.put(str3, arrayList2);
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                for (Map.Entry entry : map.entrySet()) {
                    xt xtVar2 = (xt) ((List) entry.getValue()).get(0);
                    lh5 lh5Var = lh5.x;
                    long jI = vd0Var.f.i();
                    long jI2 = vd0Var.e.i();
                    ut utVar = new ut(new rt(Integer.valueOf(xtVar2.b("sdk-version")), xtVar2.a("model"), xtVar2.a("hardware"), xtVar2.a("device"), xtVar2.a("product"), xtVar2.a("os-uild"), xtVar2.a("manufacturer"), xtVar2.a("fingerprint"), xtVar2.a("locale"), xtVar2.a("country"), xtVar2.a("mcc_mnc"), xtVar2.a("application_build")));
                    try {
                        numValueOf = Integer.valueOf(Integer.parseInt((String) entry.getKey()));
                        str2 = null;
                    } catch (NumberFormatException unused2) {
                        str2 = (String) entry.getKey();
                        numValueOf = null;
                    }
                    ArrayList arrayList4 = new ArrayList();
                    for (xt xtVar3 : (List) entry.getValue()) {
                        byte[] bArr3 = bArr2;
                        qr1 qr1Var = xtVar3.c;
                        yr1 yr1Var2 = qr1Var.a;
                        byte[] bArr4 = qr1Var.b;
                        long j2 = jMax;
                        if (yr1Var2.equals(new yr1("proto"))) {
                            oc7Var = new oc7(1);
                            oc7Var.e = bArr4;
                        } else {
                            if (yr1Var2.equals(new yr1("json"))) {
                                String str4 = new String(bArr4, Charset.forName("UTF-8"));
                                oc7 oc7Var2 = new oc7(1);
                                oc7Var2.f = str4;
                                oc7Var = oc7Var2;
                            } else {
                                String strR = f66.r("CctTransportBackend");
                                if (Log.isLoggable(strR, 5)) {
                                    Log.w(strR, "Received event of unsupported encoding " + yr1Var2 + ". Skipping...");
                                }
                            }
                            bArr2 = bArr3;
                            jMax = j2;
                        }
                        oc7Var.b = Long.valueOf(xtVar3.d);
                        oc7Var.d = Long.valueOf(xtVar3.e);
                        String str5 = (String) xtVar3.f.get("tz-offset");
                        oc7Var.g = Long.valueOf(str5 == null ? 0L : Long.valueOf(str5).longValue());
                        oc7Var.h = new gu((nm4) nm4.x.get(xtVar3.b("net-type")), (mm4) mm4.x.get(xtVar3.b("mobile-subtype")));
                        Integer num = xtVar3.b;
                        if (num != null) {
                            oc7Var.c = num;
                        }
                        String strConcat = ((Long) oc7Var.b) == null ? " eventTimeMs" : "";
                        if (((Long) oc7Var.d) == null) {
                            strConcat = strConcat.concat(" eventUptimeMs");
                        }
                        if (((Long) oc7Var.g) == null) {
                            strConcat = strConcat.concat(" timezoneOffsetSeconds");
                        }
                        if (!strConcat.isEmpty()) {
                            a66.m("Missing required properties:".concat(strConcat));
                            return;
                        } else {
                            arrayList4.add(new du(((Long) oc7Var.b).longValue(), (Integer) oc7Var.c, ((Long) oc7Var.d).longValue(), (byte[]) oc7Var.e, (String) oc7Var.f, ((Long) oc7Var.g).longValue(), (gu) oc7Var.h));
                            bArr2 = bArr3;
                            jMax = j2;
                        }
                    }
                    arrayList3.add(new eu(jI, jI2, utVar, numValueOf, str2, arrayList4));
                }
                bArr = bArr2;
                j = jMax;
                tt ttVar = new tt(arrayList3);
                URL urlB = vd0Var.d;
                if (bArr != null) {
                    try {
                        b90 b90VarA = b90.a(bArr);
                        String str6 = b90VarA.b;
                        if (str6 == null) {
                            str6 = null;
                        }
                        urlB = vd0.b(b90VarA.a);
                        str = str6;
                    } catch (IllegalArgumentException unused3) {
                        stVar = new st(3, -1L);
                    }
                } else {
                    str = null;
                }
                try {
                    n21 n21Var = new n21(urlB, ttVar, str);
                    js jsVar = new js(3, vd0Var);
                    int i3 = 5;
                    do {
                        ud0VarK = jsVar.k(n21Var);
                        URL url = (URL) ud0VarK.z;
                        if (url != null) {
                            f66.k("CctTransportBackend", "Following redirect to: %s", url);
                            n21Var = new n21(url, (tt) n21Var.y, (String) n21Var.z);
                        } else {
                            n21Var = null;
                        }
                        if (n21Var == null) {
                            break;
                        } else {
                            i3--;
                        }
                    } while (i3 >= 1);
                    int i4 = ud0VarK.x;
                    if (i4 == 200) {
                        stVar2 = new st(1, ud0VarK.y);
                    } else {
                        if (i4 >= 500 || i4 == 404) {
                            stVar = new st(2, -1L);
                        } else if (i4 == 400) {
                            try {
                                stVar = new st(4, -1L);
                            } catch (IOException e2) {
                                e = e2;
                                f66.l("CctTransportBackend", "Could not make request to the backend", e);
                                i2 = 2;
                                stVar2 = new st(2, -1L);
                            }
                        } else {
                            stVar = new st(3, -1L);
                        }
                        stVar2 = stVar;
                    }
                    i2 = 2;
                } catch (IOException e3) {
                    e = e3;
                }
            }
            int i5 = stVar2.a;
            if (i5 == i2) {
                b86Var.B(new cd1(this, iterable, puVar, j));
                ((n21) this.d).E(puVar, i + 1, true);
                return;
            }
            yhVar = this;
            puVar2 = puVar;
            long j3 = j;
            b86Var.B(new m60(yhVar, 23, iterable));
            if (i5 == 1) {
                jMax = Math.max(j3, stVar2.b);
                if (bArr != null) {
                    b86Var.B(new k84(19, yhVar));
                }
            } else {
                if (i5 == 4) {
                    HashMap map2 = new HashMap();
                    Iterator it2 = iterable.iterator();
                    while (it2.hasNext()) {
                        String str7 = ((hu) it2.next()).c.a;
                        if (map2.containsKey(str7)) {
                            map2.put(str7, Integer.valueOf(((Integer) map2.get(str7)).intValue() + 1));
                        } else {
                            map2.put(str7, 1);
                        }
                    }
                    b86Var.B(new m60(yhVar, 24, map2));
                }
                jMax = j3;
            }
            bArr2 = bArr;
        }
        b86Var.B(new y76(jMax, yhVar, puVar2));
    }

    public void f(int i, oh ohVar, Serializable serializable) {
        Bundle bundleExtra;
        int i2;
        IntentSender.SendIntentException e;
        int i3;
        serializable.getClass();
        Intent intentA = ohVar.a(d(), serializable);
        if (intentA.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
            bundleExtra = intentA.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            intentA.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
        } else {
            bundleExtra = null;
        }
        Bundle bundle = bundleExtra;
        String action = intentA.getAction();
        if (action == null) {
            i2 = i;
        } else {
            int iHashCode = action.hashCode();
            if (iHashCode != -1837081951) {
                if (iHashCode == -591152331 && action.equals("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST")) {
                    Parcelable parcelableExtra = Build.VERSION.SDK_INT >= 33 ? (Parcelable) o5.r(intentA) : intentA.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
                    parcelableExtra.getClass();
                    v63 v63Var = (v63) parcelableExtra;
                    try {
                        i3 = i;
                        try {
                            d().startIntentSenderForResult(v63Var.x, i3, v63Var.y, v63Var.z, v63Var.A, 0, bundle);
                            return;
                        } catch (IntentSender.SendIntentException e2) {
                            e = e2;
                            new Handler(Looper.getMainLooper()).post(new th(this, i3, e, 0));
                            return;
                        }
                    } catch (IntentSender.SendIntentException e3) {
                        e = e3;
                        i3 = i;
                    }
                }
                i2 = i;
            } else {
                i2 = i;
                if (action.equals("androidx.activity.result.contract.action.REQUEST_PERMISSIONS")) {
                    String[] stringArrayExtra = intentA.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
                    if (stringArrayExtra == null) {
                        stringArrayExtra = new String[0];
                    }
                    lq7.G(d(), stringArrayExtra, i2);
                    return;
                }
            }
        }
        d().startActivityForResult(intentA, i2, bundle);
    }

    public xh g(String str, gr3 gr3Var, oh ohVar, ph phVar) {
        int i;
        HashMap map = (HashMap) this.e;
        HashMap map2 = (HashMap) this.c;
        ir3 ir3VarJ = gr3Var.j();
        ((HashMap) this.f).put(str, new uh(phVar, null, ohVar));
        HashMap map3 = (HashMap) this.d;
        if (map3.get(str) == null) {
            int iNextInt = ((Random) this.b).nextInt(2147418112);
            while (true) {
                i = iNextInt + 65536;
                if (!map2.containsKey(Integer.valueOf(i))) {
                    break;
                }
                iNextInt = ((Random) this.b).nextInt(2147418112);
            }
            map2.put(Integer.valueOf(i), str);
            map3.put(str, Integer.valueOf(i));
        }
        rh rhVar = new rh(this, 0, str);
        vh vhVar = (vh) map.get(str);
        if (vhVar == null) {
            vhVar = new vh(ir3VarJ);
        }
        vhVar.a.a(rhVar);
        vhVar.b.add(rhVar);
        map.put(str, vhVar);
        return new xh(ohVar, this, str, phVar);
    }

    public void h(re reVar) {
        LinkedHashMap linkedHashMap;
        z47 z47Var = (z47) new n21(reVar).z;
        ArrayList<String> stringArrayList = ((Bundle) z47Var.getValue()).getStringArrayList("launchedKeys");
        if (stringArrayList != null) {
            this.h = stringArrayList;
        }
        Bundle bundle = ((Bundle) z47Var.getValue()).getBundle("keyToParamsForFallbackCallback");
        LinkedHashMap linkedHashMap2 = null;
        if (bundle != null) {
            Set<String> setKeySet = bundle.keySet();
            setKeySet.getClass();
            int iQ = y14.Q(il0.j0(setKeySet, 10));
            if (iQ < 16) {
                iQ = 16;
            }
            linkedHashMap = new LinkedHashMap(iQ);
            for (Object obj : setKeySet) {
                String str = (String) obj;
                Serializable serializableQ = Build.VERSION.SDK_INT >= 33 ? o5.q(str, bundle) : bundle.getSerializable(str);
                if (serializableQ == null) {
                    a66.m(dr0.j("For a key '", str, "' there should be a serializable class available"));
                    return;
                }
                linkedHashMap.put(obj, serializableQ);
            }
        } else {
            linkedHashMap = null;
        }
        if (linkedHashMap != null) {
            ((HashMap) this.g).putAll(linkedHashMap);
        }
        Bundle bundle2 = ((Bundle) z47Var.getValue()).getBundle("pendingResult");
        if (bundle2 != null) {
            ((Bundle) this.i).putAll(bundle2);
        }
        Bundle bundle3 = (Bundle) z47Var.getValue();
        Serializable serializableP = Build.VERSION.SDK_INT >= 33 ? o5.p(bundle3) : bundle3.getSerializable("random");
        if (serializableP != null) {
            this.b = (Random) serializableP;
        }
        Bundle bundle4 = ((Bundle) z47Var.getValue()).getBundle("keyToRequestCode");
        if (bundle4 != null) {
            Set<String> setKeySet2 = bundle4.keySet();
            setKeySet2.getClass();
            int iQ2 = y14.Q(il0.j0(setKeySet2, 10));
            linkedHashMap2 = new LinkedHashMap(iQ2 >= 16 ? iQ2 : 16);
            for (Object obj2 : setKeySet2) {
                linkedHashMap2.put(obj2, Integer.valueOf(bundle4.getInt((String) obj2)));
            }
        }
        if (linkedHashMap2 != null) {
            for (Map.Entry entry : linkedHashMap2.entrySet()) {
                String str2 = (String) entry.getKey();
                int iIntValue = ((Number) entry.getValue()).intValue();
                ((HashMap) this.d).put(str2, Integer.valueOf(iIntValue));
                ((HashMap) this.c).put(Integer.valueOf(iIntValue), str2);
            }
        }
    }

    public yh(Context context, kd4 kd4Var, b86 b86Var, n21 n21Var, Executor executor, b86 b86Var2, ck4 ck4Var, ck4 ck4Var2, b86 b86Var3) {
        this.a = context;
        this.b = kd4Var;
        this.c = b86Var;
        this.d = n21Var;
        this.e = executor;
        this.f = b86Var2;
        this.g = ck4Var;
        this.h = ck4Var2;
        this.i = b86Var3;
    }

    public yh(mh mhVar) {
        this.a = mhVar;
        this.b = new Random();
        this.c = new HashMap();
        this.d = new HashMap();
        this.e = new HashMap();
        this.h = new ArrayList();
        this.f = new HashMap();
        this.g = new HashMap();
        this.i = new Bundle();
    }
}
