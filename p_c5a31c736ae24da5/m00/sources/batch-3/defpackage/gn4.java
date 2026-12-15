package defpackage;

import expo.modules.appmetrics.networkrequests.NetworkRequestFilter;
import expo.modules.appmetrics.networkrequests.NetworkRequestObserver;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.WeakHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class gn4 implements w63 {
    public static final z47 b = new z47(new uk3(7));
    public final in4 a;

    public gn4(in4 in4Var) {
        this.a = in4Var;
    }

    public final m46 a(vv5 vv5Var) throws IOException {
        ArrayList<NetworkRequestObserver> arrayList;
        IOException e;
        m46 m46VarB;
        g30 g30Var;
        sa6 sa6Var = vv5Var.e;
        sa6Var.getClass();
        if (((fr2) sa6Var.A).a("Expo-AppMetrics-Skip") != null) {
            nc1 nc1VarS0 = sa6Var.s0();
            ((rr5) nc1VarS0.A).S("Expo-AppMetrics-Skip");
            return vv5Var.b(nc1VarS0.c());
        }
        if (s9.class.cast(((Map) sa6Var.C).get(s9.class)) != null) {
            return vv5Var.b(sa6Var);
        }
        UUID uuidRandomUUID = UUID.randomUUID();
        Date date = new Date();
        long jNanoTime = System.nanoTime();
        nc1 nc1VarS1 = sa6Var.s0();
        nc1VarS1.q(s9.class, s9.y);
        sa6 sa6VarC = nc1VarS1.c();
        in4 in4Var = this.a;
        uuidRandomUUID.getClass();
        String str = ((jv2) sa6Var.y).i;
        String str2 = (String) sa6Var.z;
        str2.getClass();
        in4Var.getClass();
        synchronized (in4Var.a) {
            ml0.p0(in4Var.c, new w53(13));
            ArrayList arrayList2 = in4Var.c;
            arrayList = new ArrayList();
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                NetworkRequestObserver networkRequestObserver = (NetworkRequestObserver) ((WeakReference) it.next()).get();
                if (networkRequestObserver != null) {
                    arrayList.add(networkRequestObserver);
                }
            }
        }
        for (NetworkRequestObserver networkRequestObserver2 : arrayList) {
            if (networkRequestObserver2.D0(str, str2)) {
                networkRequestObserver2.m0("requestStarted", x14.U(new Pair[]{new Pair("id", uuidRandomUUID.toString()), new Pair("url", str), new Pair("method", str2), new Pair("startedAt", eb7.a(date))}));
                uuidRandomUUID = uuidRandomUUID;
                sa6Var = sa6Var;
            }
        }
        UUID uuid = uuidRandomUUID;
        sa6 sa6Var2 = sa6Var;
        IOException iOException = null;
        try {
            m46VarB = vv5Var.b(sa6VarC);
            o46 o46Var = m46VarB.D;
            try {
                if (o46Var != null) {
                    uuidRandomUUID = uuid;
                    sa6Var = sa6Var2;
                    g30Var = new g30(o46Var, new fn4(this, uuidRandomUUID, sa6Var, m46VarB, vv5Var, date, jNanoTime));
                } else {
                    uuidRandomUUID = uuid;
                    sa6Var = sa6Var2;
                    g30Var = null;
                }
                if (g30Var != null) {
                    k46 k46VarP = m46VarB.p();
                    k46VarP.g = g30Var;
                    m46VarB = k46VarP.a();
                }
            } catch (IOException e2) {
                e = e2;
                m46VarB = null;
                g30Var = null;
                iOException = e;
            }
        } catch (IOException e3) {
            e = e3;
            uuidRandomUUID = uuid;
            sa6Var = sa6Var2;
        }
        if (iOException != null || g30Var == null) {
            b(uuidRandomUUID, sa6Var, m46VarB, vv5Var.a, date, jNanoTime, iOException);
        }
        if (iOException != null) {
            throw iOException;
        }
        m46VarB.getClass();
        return m46VarB;
    }

    /* JADX WARN: Code duplicated, block: B:130:0x01e9 */
    /* JADX WARN: Code duplicated, block: B:172:0x0268 */
    /* JADX WARN: Code duplicated, block: B:173:0x026b */
    /* JADX WARN: Code duplicated, block: B:39:0x00fe */
    /* JADX WARN: Code duplicated, block: B:41:0x0104 */
    /* JADX WARN: Code duplicated, block: B:44:0x0111 */
    /* JADX WARN: Code duplicated, block: B:46:0x0114 */
    /* JADX WARN: Code duplicated, block: B:47:0x0119 */
    /* JADX WARN: Code duplicated, block: B:59:0x0144 */
    public final void b(UUID uuid, sa6 sa6Var, m46 m46Var, ya0 ya0Var, Date date, long j, IOException iOException) {
        cn4 cn4Var;
        List listP0;
        k26 k26Var;
        Long lValueOf;
        long jLongValue;
        long jContentLength;
        Long lValueOf2;
        Long l;
        Long lValueOf3;
        xm4 xm4Var;
        Date date2;
        Date date3;
        Date date4;
        Date date5;
        String str;
        boolean z;
        jn4 jn4Var;
        ArrayList arrayList;
        String strB;
        vg5 vg5Var;
        Date date6;
        Long lValueOf4;
        Long l2;
        long jNanoTime = System.nanoTime() - j;
        double d = jNanoTime / 1.0E9d;
        Date date7 = new Date((jNanoTime / 1000000) + date.getTime());
        WeakHashMap weakHashMap = dn4.c;
        synchronized (weakHashMap) {
            cn4Var = (cn4) weakHashMap.remove(ya0Var);
        }
        boolean z2 = ((qv5) ya0Var).M;
        sa6Var.getClass();
        jv2 jv2Var = (jv2) sa6Var.y;
        if (m46Var != null) {
            ArrayList arrayList2 = new ArrayList();
            m46 m46Var2 = m46Var;
            for (m46 m46Var3 = m46Var.G; m46Var3 != null; m46Var3 = m46Var3.G) {
                String str2 = ((jv2) m46Var3.x.y).i;
                String str3 = ((jv2) m46Var2.x.y).i;
                int i = m46Var3.A;
                long j2 = m46Var3.I;
                arrayList2.add(new ym4(str2, str3, i, j2 > 0 ? Long.valueOf(j2) : null));
                m46Var2 = m46Var3;
            }
            listP0 = gl0.P0(arrayList2);
        } else {
            listP0 = dr1.x;
        }
        List list = listP0;
        int length = jv2Var.b().length();
        String strD = jv2Var.d();
        long jH = lq7.H((fr2) sa6Var.A) + ((long) (((String) sa6Var.z).length() + 1 + length + (strD != null ? strD.length() + 1 : 0) + 11));
        long jH2 = m46Var != null ? lq7.H(m46Var.C) + ((long) (m46Var.z.length() + String.valueOf(m46Var.A).length() + m46Var.y.x.length() + 1 + 1 + 2)) : 0L;
        if (m46Var == null && iOException == null) {
            lValueOf2 = null;
        } else {
            if (cn4Var == null || (l = cn4Var.o) == null) {
                k26Var = (k26) sa6Var.B;
                if (k26Var != null) {
                    jContentLength = k26Var.contentLength();
                    lValueOf = Long.valueOf(jContentLength);
                    if (jContentLength <= 0) {
                        lValueOf = null;
                    }
                } else {
                    lValueOf = null;
                }
                if (lValueOf != null) {
                    jLongValue = lValueOf.longValue();
                } else {
                    jLongValue = 0;
                }
            } else {
                if (l.longValue() <= 0) {
                    l = null;
                }
                if (l != null) {
                    jLongValue = l.longValue();
                } else {
                    k26Var = (k26) sa6Var.B;
                    if (k26Var != null) {
                        jContentLength = k26Var.contentLength();
                        lValueOf = Long.valueOf(jContentLength);
                        if (jContentLength <= 0) {
                            lValueOf = null;
                        }
                    } else {
                        lValueOf = null;
                    }
                    if (lValueOf != null) {
                        jLongValue = lValueOf.longValue();
                    } else {
                        jLongValue = 0;
                    }
                }
            }
            lValueOf2 = Long.valueOf(jH + jLongValue);
        }
        if (m46Var != null) {
            if (cn4Var == null || (l2 = cn4Var.p) == null) {
                o46 o46Var = m46Var.D;
                if (o46Var != null) {
                    long jQ = o46Var.q();
                    Long lValueOf5 = Long.valueOf(jQ);
                    if (jQ >= 0) {
                        lValueOf4 = lValueOf5;
                    } else {
                        lValueOf4 = null;
                    }
                } else {
                    lValueOf4 = null;
                }
            } else {
                lValueOf4 = Long.valueOf(l2.longValue());
            }
            lValueOf3 = lValueOf4 != null ? Long.valueOf(lValueOf4.longValue() + jH2) : null;
        } else {
            lValueOf3 = null;
        }
        if (m46Var != null) {
            boolean z3 = m46Var.F != null;
            xm4Var = (z3 && (m46Var.E != null)) ? xm4.A : z3 ? xm4.z : xm4.y;
        } else {
            xm4Var = null;
        }
        Date date8 = (cn4Var == null || (date6 = cn4Var.a) == null) ? date : date6;
        Date date9 = cn4Var != null ? cn4Var.b : null;
        Date date10 = cn4Var != null ? cn4Var.c : null;
        Date date11 = cn4Var != null ? cn4Var.d : null;
        Date date12 = cn4Var != null ? cn4Var.e : null;
        Date date13 = cn4Var != null ? cn4Var.f : null;
        Date date14 = cn4Var != null ? cn4Var.g : null;
        if (cn4Var != null && (date = cn4Var.h) != null) {
            date2 = date;
        } else if (cn4Var != null) {
            Date date15 = cn4Var.j;
            date2 = date15;
        } else {
            date2 = null;
        }
        if (cn4Var != null && (date = cn4Var.k) != null) {
            date3 = date;
        } else if (cn4Var != null) {
            Date date16 = cn4Var.i;
            date3 = date16;
        } else {
            date3 = null;
        }
        Date date17 = cn4Var != null ? cn4Var.l : null;
        if (cn4Var == null || (date4 = cn4Var.n) == null) {
            date4 = cn4Var != null ? cn4Var.m : null;
            if (date4 == null) {
                date5 = date7;
            } else {
                date5 = date4;
            }
        } else {
            date5 = date4;
        }
        zm4 zm4Var = new zm4(date8, date9, date10, date11, date12, date13, date14, date2, date3, date17, date5, cn4Var != null ? cn4Var.n : null, d);
        IOException iOException2 = iOException == null ? cn4Var != null ? cn4Var.q : null : iOException;
        String str4 = jv2Var.i;
        String str5 = (String) sa6Var.z;
        Integer numValueOf = m46Var != null ? Integer.valueOf(m46Var.A) : null;
        String str6 = (m46Var == null || (vg5Var = m46Var.y) == null) ? null : vg5Var.x;
        if (iOException2 != null) {
            String localizedMessage = iOException2.getLocalizedMessage();
            if (localizedMessage == null && (localizedMessage = iOException2.getMessage()) == null) {
                localizedMessage = iOException2.getClass().getSimpleName();
            }
            str = localizedMessage;
        } else {
            str = null;
        }
        String name = iOException2 != null ? iOException2.getClass().getName() : null;
        if (!z2) {
            z = false;
        } else if (iOException2 != null) {
            z = true;
        } else if ((m46Var != null ? m46Var.A : 0) < 400) {
            z = true;
        } else {
            z = false;
        }
        an4 an4Var = new an4(uuid, str4, str5, numValueOf, str6, lValueOf2, lValueOf3, zm4Var, xm4Var, str, z, name, list);
        in4 in4Var = this.a;
        in4Var.getClass();
        synchronized (in4Var.a) {
            try {
                in4Var.b.addLast(an4Var);
                while (true) {
                    dk dkVar = in4Var.b;
                    if (dkVar.z <= 200) {
                        break;
                    } else {
                        in4Var.e.remove(((an4) dkVar.removeFirst()).a);
                    }
                }
                if (in4Var.d != null) {
                    in4Var.e.add(an4Var.a);
                }
                ml0.p0(in4Var.c, new w53(12));
                jn4Var = in4Var.d;
                ArrayList arrayList3 = in4Var.c;
                arrayList = new ArrayList();
                Iterator it = arrayList3.iterator();
                while (it.hasNext()) {
                    NetworkRequestObserver networkRequestObserver = (NetworkRequestObserver) ((WeakReference) it.next()).get();
                    if (networkRequestObserver != null) {
                        arrayList.add(networkRequestObserver);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (jn4Var != null) {
            sn4 sn4Var = (sn4) jn4Var.d;
            String str7 = an4Var.b;
            String str8 = an4Var.c;
            str8.getClass();
            if (sn4Var.a ? ((NetworkRequestFilter) sn4Var.d.getValue()).matches(str7, str8) : false) {
                qj8.q((nv0) jn4Var.c, null, null, new ii(an4Var, jn4Var, null, 24), 3);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            NetworkRequestObserver networkRequestObserver2 = (NetworkRequestObserver) it2.next();
            if (networkRequestObserver2.D0(an4Var.b, an4Var.c)) {
                Pair pair = new Pair("id", an4Var.a.toString());
                Pair pair2 = new Pair("url", an4Var.b);
                Pair pair3 = new Pair("method", an4Var.c);
                Pair pair4 = new Pair("statusCode", an4Var.d);
                Pair pair5 = new Pair("networkProtocol", an4Var.e);
                Pair pair6 = new Pair("requestBytesSent", an4Var.f);
                Pair pair7 = new Pair("responseBytesReceived", an4Var.g);
                Pair pair8 = new Pair("errorDescription", an4Var.j);
                zm4 zm4Var2 = an4Var.h;
                Pair pair9 = new Pair("startedAt", eb7.a(zm4Var2.a));
                Iterator it3 = it2;
                Pair pair10 = new Pair("completedAt", eb7.a(zm4Var2.k));
                Pair pair11 = new Pair("totalDuration", Double.valueOf(zm4Var2.m));
                List list2 = an4Var.m;
                ArrayList arrayList4 = new ArrayList(il0.j0(list2, 10));
                Iterator it4 = list2.iterator();
                while (it4.hasNext()) {
                    ym4 ym4Var = (ym4) it4.next();
                    Iterator it5 = it4;
                    an4 an4Var2 = an4Var;
                    Pair pair12 = pair11;
                    Pair pair13 = new Pair("fromUrl", ym4Var.a);
                    Pair pair14 = pair2;
                    Pair pair15 = new Pair("toUrl", ym4Var.b);
                    Pair pair16 = new Pair("statusCode", Integer.valueOf(ym4Var.c));
                    Long l3 = ym4Var.d;
                    Pair pair17 = pair3;
                    Pair pair18 = pair4;
                    if (l3 != null) {
                        long jLongValue2 = l3.longValue();
                        db7 db7Var = eb7.a;
                        strB = eb7.b(new Date(jLongValue2));
                    } else {
                        strB = null;
                    }
                    arrayList4.add(x14.U(new Pair[]{pair13, pair15, pair16, new Pair("respondedAt", strB)}));
                    it4 = it5;
                    pair2 = pair14;
                    pair3 = pair17;
                    pair4 = pair18;
                    pair11 = pair12;
                    an4Var = an4Var2;
                }
                networkRequestObserver2.m0("requestCompleted", x14.U(new Pair[]{pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, pair9, pair10, pair11, new Pair("redirects", arrayList4)}));
                it2 = it3;
            }
        }
    }
}
