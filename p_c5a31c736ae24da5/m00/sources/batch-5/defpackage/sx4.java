package defpackage;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class sx4 {
    public static final Map a = x14.U(new Pair[]{new Pair(new Pair("appStartup", "timeToInteractive"), "expo.app_startup.tti"), new Pair(new Pair("appStartup", "timeToFirstRender"), "expo.app_startup.ttr"), new Pair(new Pair("appStartup", "coldLaunchTime"), "expo.app_startup.cold_launch_time"), new Pair(new Pair("appStartup", "warmLaunchTime"), "expo.app_startup.warm_launch_time"), new Pair(new Pair("appStartup", "bundleLoadTime"), "expo.app_startup.bundle_load_time"), new Pair(new Pair("appStartup", "loadTime"), "expo.app_startup.load_time"), new Pair(new Pair("appStartup", "launchTime"), "expo.app_startup.launch_time"), new Pair(new Pair("updates", "updateDownloadTime"), "expo.updates.download_time"), new Pair(new Pair("navigation", "cold_ttr"), "expo.navigation.cold_ttr"), new Pair(new Pair("navigation", "warm_ttr"), "expo.navigation.warm_ttr"), new Pair(new Pair("navigation", "tti"), "expo.navigation.tti")});

    /* JADX WARN: Multi-variable type inference failed */
    public static final tr4 a(md3 md3Var) {
        md3Var.getClass();
        if (!(md3Var instanceof ce3)) {
            if (!(md3Var instanceof me3)) {
                if (md3Var instanceof ge3) {
                    ArrayList arrayList = new ArrayList();
                    for (Map.Entry entry : ((Map) md3Var).entrySet()) {
                        String str = (String) entry.getKey();
                        tr4 tr4VarA = a((md3) entry.getValue());
                        if (tr4VarA != null) {
                            arrayList.add(new js4(str, tr4VarA));
                        }
                    }
                    return new rr4(arrayList);
                }
                if (!(md3Var instanceof vc3)) {
                    c82.b();
                    return null;
                }
                Iterable iterable = (Iterable) md3Var;
                ArrayList arrayList2 = new ArrayList(il0.j0(iterable, 10));
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    tr4 tr4VarA2 = a((md3) it.next());
                    if (tr4VarA2 != null) {
                        arrayList2.add(tr4VarA2);
                    }
                }
                return new mr4(arrayList2);
            }
            me3 me3Var = (me3) md3Var;
            x43 x43Var = od3.a;
            Boolean boolB = e17.b(me3Var.a());
            if (boolB != null) {
                return new nr4(boolB.booleanValue());
            }
            if (me3Var.b()) {
                return new sr4(me3Var.a());
            }
            Long lF = od3.f(me3Var);
            if (lF != null) {
                return new qr4(lF.longValue());
            }
            Double dW = s17.W(me3Var.a());
            if (dW != null) {
                double dDoubleValue = dW.doubleValue();
                if (Math.abs(dDoubleValue) <= Double.MAX_VALUE) {
                    return new pr4(dDoubleValue);
                }
            }
        }
        return null;
    }

    public static final Pair b(ge3 ge3Var) {
        ge3Var.getClass();
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Map.Entry entry : ge3Var.entrySet()) {
            String str = (String) entry.getKey();
            tr4 tr4VarA = a((md3) entry.getValue());
            if (tr4VarA != null) {
                arrayList.add(new xr4(str, tr4VarA));
            } else {
                i++;
            }
        }
        return new Pair(arrayList, Integer.valueOf(i));
    }

    public static final ds4 c(ju1 ju1Var, String str) throws ParseException {
        ju1Var.getClass();
        ss4 ss4VarD = d(ju1Var, str);
        kt4 kt4Var = new kt4();
        List<yo1> list = ju1Var.b;
        ArrayList arrayList = new ArrayList(il0.j0(list, 10));
        for (yo1 yo1Var : list) {
            yo1Var.getClass();
            String str2 = yo1Var.d;
            wr4 wr4Var = xr4.Companion;
            String str3 = yo1Var.a;
            wr4Var.getClass();
            ArrayList arrayListV = hl0.V(new xr4[]{wr4.a("session.id", str3)});
            String str4 = yo1Var.f;
            if (str4 != null) {
                arrayListV.add(wr4.a("expo.route_name", str4));
            }
            String str5 = yo1Var.g;
            if (str5 != null) {
                arrayListV.add(wr4.a("expo.update_id", str5));
            }
            ge3 ge3Var = yo1Var.h;
            if (ge3Var != null) {
                arrayListV.add(wr4.a("expo.custom_params", ge3Var.toString()));
            }
            String strI = (String) a.get(new Pair(yo1Var.c, str2));
            if (strI == null) {
                strI = dr0.i("expo.unknown.", str2);
            }
            String str6 = strI;
            db7 db7Var = eb7.a;
            String str7 = yo1Var.b;
            str7.getClass();
            Object obj = eb7.a.get();
            obj.getClass();
            Date date = ((SimpleDateFormat) obj).parse(str7);
            arrayList.add(new vs4(str6, new gs4(hl0.S(new as4(date != null ? date.getTime() * 1000000 : 0L, yo1Var.e, arrayListV)))));
        }
        return new ds4(ss4VarD, hl0.S(new qt4(kt4Var, arrayList)));
    }

    public static final ss4 d(ju1 ju1Var, String str) {
        String str2;
        String str3;
        ju1Var.getClass();
        wr4 wr4Var = xr4.Companion;
        id4 id4Var = ju1Var.a;
        String str4 = id4Var.b;
        dd4 dd4Var = id4Var.f;
        wr4Var.getClass();
        ArrayList arrayListV = hl0.V(new xr4[]{wr4.a("service.name", str4), wr4.a("os.type", "linux"), wr4.a("telemetry.sdk.name", "expo-observe"), wr4.a("telemetry.sdk.language", "kotlin"), wr4.a("expo.sdk.version", id4Var.l), wr4.a("expo.react_native.version", id4Var.m), wr4.a("expo.eas_client.id", str)});
        String str5 = id4Var.c;
        if (str5 != null) {
            arrayListV.add(wr4.a("service.version", str5));
        }
        String str6 = id4Var.h;
        if (str6 != null) {
            arrayListV.add(wr4.a("os.name", str6));
        }
        String str7 = id4Var.i;
        if (str7 != null) {
            arrayListV.add(wr4.a("os.version", str7));
        }
        String str8 = id4Var.k;
        if (str8 != null) {
            arrayListV.add(wr4.a("device.model.name", str8));
        }
        String str9 = id4Var.j;
        if (str9 != null) {
            arrayListV.add(wr4.a("device.model.identifier", str9));
        }
        String str10 = id4Var.g;
        if (str10 != null) {
            arrayListV.add(wr4.a("browser.language", str10));
        }
        String str11 = id4Var.n;
        if (str11 != null) {
            arrayListV.add(wr4.a("telemetry.sdk.version", str11));
        }
        String str12 = id4Var.a;
        if (str12 != null) {
            arrayListV.add(wr4.a("expo.app.name", str12));
        }
        String str13 = id4Var.d;
        if (str13 != null) {
            arrayListV.add(wr4.a("expo.app.build_number", str13));
        }
        if (dd4Var != null && (str3 = dd4Var.a) != null) {
            arrayListV.add(wr4.a("expo.app.update_id", str3));
            arrayListV.add(wr4.a("expo.app.updates.id", str3));
        }
        if (dd4Var != null) {
            Map map = dd4Var.c;
            String str14 = map != null ? (String) map.get("expo-channel-name") : null;
            if (str14 != null) {
                arrayListV.add(wr4.a("expo.app.updates.channel", str14));
            }
        }
        if (dd4Var != null && (str2 = dd4Var.b) != null) {
            arrayListV.add(wr4.a("expo.app.updates.runtime_version", str2));
        }
        String str15 = id4Var.o;
        if (str15 != null) {
            arrayListV.add(wr4.a("expo.environment", str15));
        }
        String str16 = id4Var.e;
        if (str16 != null) {
            arrayListV.add(wr4.a("expo.eas_build.id", str16));
        }
        return new ss4(arrayListV);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x009e */
    /* JADX WARN: Code duplicated, block: B:35:0x00c8 */
    public static final zt4 e(ht6 ht6Var) {
        Object z46Var;
        Object z46Var2;
        vc3 vc3Var;
        String strA;
        long j;
        List list;
        cu4 cu4Var;
        Long lF;
        ht6Var.getClass();
        long j2 = 1000000;
        long j3 = j93.j(ht6Var.h, 0L, 9223372036854L) * 1000000;
        long jMax = Math.max(j3, j93.j(ht6Var.i, 0L, 9223372036854L) * 1000000);
        wr4 wr4Var = xr4.Companion;
        String str = ht6Var.b;
        wr4Var.getClass();
        ArrayList arrayListV = hl0.V(new xr4[]{wr4.a("session.id", str)});
        String str2 = ht6Var.l;
        if (str2 != null) {
            try {
                rc3 rc3Var = sc3.d;
                rc3Var.getClass();
                z46Var = (ge3) rc3Var.b(ge3.Companion.serializer(), str2);
            } catch (Throwable th) {
                z46Var = new z46(th);
            }
            if (z46Var instanceof z46) {
                z46Var = null;
            }
            ge3 ge3Var = (ge3) z46Var;
            if (ge3Var != null) {
                arrayListV.addAll((Collection) b(ge3Var).x);
            }
        }
        String str3 = ht6Var.m;
        dr1 dr1Var = dr1.x;
        if (str3 != null) {
            try {
                rc3 rc3Var2 = sc3.d;
                rc3Var2.getClass();
                z46Var2 = (vc3) rc3Var2.b(vc3.Companion.serializer(), str3);
            } catch (Throwable th2) {
                z46Var2 = new z46(th2);
            }
            if (z46Var2 instanceof z46) {
                z46Var2 = null;
            }
            vc3Var = (vc3) z46Var2;
            if (vc3Var == null) {
                vc3Var = new vc3(dr1Var);
            }
        } else {
            vc3Var = new vc3(dr1Var);
        }
        List<md3> listX0 = gl0.X0(32, vc3Var);
        ArrayList arrayList = new ArrayList();
        for (md3 md3Var : listX0) {
            ge3 ge3Var2 = md3Var instanceof ge3 ? (ge3) md3Var : null;
            if (ge3Var2 == null) {
                j = j2;
                cu4Var = null;
            } else {
                Object obj = ge3Var2.get("name");
                me3 me3Var = obj instanceof me3 ? (me3) obj : null;
                if (me3Var == null) {
                    j = j2;
                    cu4Var = null;
                } else {
                    if (!me3Var.b()) {
                        me3Var = null;
                    }
                    if (me3Var == null || (strA = me3Var.a()) == null) {
                        j = j2;
                        cu4Var = null;
                    } else {
                        Object obj2 = ge3Var2.get("attributes");
                        j = j2;
                        ge3 ge3Var3 = obj2 instanceof ge3 ? (ge3) obj2 : null;
                        if (ge3Var3 == null || (list = (List) b(ge3Var3).x) == null) {
                            list = dr1Var;
                        }
                        Object obj3 = ge3Var2.get("timeMs");
                        me3 me3Var2 = obj3 instanceof me3 ? (me3) obj3 : null;
                        cu4Var = new cu4((me3Var2 == null || (lF = od3.f(me3Var2)) == null) ? j3 : j93.j(lF.longValue(), 0L, 9223372036854L) * j, strA, list);
                    }
                }
            }
            if (cu4Var != null) {
                arrayList.add(cu4Var);
            }
            j2 = j;
        }
        String str4 = ht6Var.c;
        String str5 = ht6Var.d;
        String str6 = ht6Var.e;
        String str7 = ht6Var.f;
        int i = ht6Var.g;
        int iMax = Math.max(0, vc3Var.x.size() - 32);
        Integer num = ht6Var.j;
        return new zt4(str4, str5, str6, str7, i, j3, jMax, arrayListV, arrayList, iMax, num != null ? new fu4(num.intValue(), ht6Var.k) : null);
    }
}
