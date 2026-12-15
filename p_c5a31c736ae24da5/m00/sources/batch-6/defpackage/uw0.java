package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class uw0 extends q58 {
    public final /* synthetic */ int e;

    public /* synthetic */ uw0(int i) {
        this.e = i;
    }

    public final String D() {
        switch (this.e) {
            case 0:
                return "INSERT OR REPLACE INTO `crash_reports` (`id`,`sessionId`,`payload`,`createdAt`) VALUES (?,?,?,?)";
            case 1:
                return "INSERT OR IGNORE INTO `logs` (`id`,`sessionId`,`timestamp`,`name`,`body`,`severity`,`attributes`,`droppedAttributesCount`) VALUES (nullif(?, 0),?,?,?,?,?,?,?)";
            case 2:
                return "INSERT OR IGNORE INTO `metrics` (`id`,`sessionId`,`timestamp`,`category`,`name`,`value`,`routeName`,`updateId`,`params`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?)";
            case 3:
                return "INSERT OR IGNORE INTO `sessions` (`id`,`startTimestamp`,`endTimestamp`,`isActive`,`environment`,`appName`,`appIdentifier`,`appVersion`,`appBuildNumber`,`appUpdateId`,`appUpdateRuntimeVersion`,`appUpdateRequestHeaders`,`appEasBuildId`,`deviceOs`,`deviceOsVersion`,`deviceModel`,`deviceName`,`expoSdkVersion`,`reactNativeVersion`,`clientVersion`,`languageTag`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            default:
                return "INSERT OR ABORT INTO `spans` (`id`,`sessionId`,`traceId`,`spanId`,`parentSpanId`,`name`,`kind`,`startTimestampMs`,`endTimestampMs`,`statusCode`,`statusMessage`,`attributes`,`events`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    public final void p(j86 j86Var, Object obj) {
        switch (this.e) {
            case 0:
                ww0 ww0Var = (ww0) obj;
                j86Var.getClass();
                j86Var.N(1, ww0Var.a);
                String str = ww0Var.b;
                if (str == null) {
                    j86Var.k(2);
                } else {
                    j86Var.N(2, str);
                }
                j86Var.N(3, ww0Var.c);
                j86Var.N(4, ww0Var.d);
                break;
            case 1:
                ex3 ex3Var = (ex3) obj;
                j86Var.getClass();
                j86Var.h(1, ex3Var.a);
                j86Var.N(2, ex3Var.b);
                j86Var.N(3, ex3Var.c);
                j86Var.N(4, ex3Var.d);
                String str2 = ex3Var.e;
                if (str2 == null) {
                    j86Var.k(5);
                } else {
                    j86Var.N(5, str2);
                }
                j86Var.N(6, ex3Var.f);
                String str3 = ex3Var.g;
                if (str3 == null) {
                    j86Var.k(7);
                } else {
                    j86Var.N(7, str3);
                }
                j86Var.h(8, ex3Var.h);
                break;
            case 2:
                zd4 zd4Var = (zd4) obj;
                j86Var.getClass();
                j86Var.h(1, zd4Var.a);
                j86Var.N(2, zd4Var.b);
                j86Var.N(3, zd4Var.c);
                j86Var.N(4, zd4Var.d);
                j86Var.N(5, zd4Var.e);
                j86Var.R(zd4Var.f);
                String str4 = zd4Var.g;
                if (str4 == null) {
                    j86Var.k(7);
                } else {
                    j86Var.N(7, str4);
                }
                String str5 = zd4Var.h;
                if (str5 == null) {
                    j86Var.k(8);
                } else {
                    j86Var.N(8, str5);
                }
                String str6 = zd4Var.i;
                if (str6 != null) {
                    j86Var.N(9, str6);
                } else {
                    j86Var.k(9);
                }
                break;
            case 3:
                ik6 ik6Var = (ik6) obj;
                j86Var.getClass();
                j86Var.N(1, ik6Var.a);
                j86Var.N(2, ik6Var.b);
                String str7 = ik6Var.c;
                if (str7 == null) {
                    j86Var.k(3);
                } else {
                    j86Var.N(3, str7);
                }
                j86Var.h(4, ik6Var.d ? 1L : 0L);
                String str8 = ik6Var.e;
                if (str8 == null) {
                    j86Var.k(5);
                } else {
                    j86Var.N(5, str8);
                }
                String str9 = ik6Var.f;
                if (str9 == null) {
                    j86Var.k(6);
                } else {
                    j86Var.N(6, str9);
                }
                String str10 = ik6Var.g;
                if (str10 == null) {
                    j86Var.k(7);
                } else {
                    j86Var.N(7, str10);
                }
                String str11 = ik6Var.h;
                if (str11 == null) {
                    j86Var.k(8);
                } else {
                    j86Var.N(8, str11);
                }
                String str12 = ik6Var.i;
                if (str12 == null) {
                    j86Var.k(9);
                } else {
                    j86Var.N(9, str12);
                }
                String str13 = ik6Var.j;
                if (str13 == null) {
                    j86Var.k(10);
                } else {
                    j86Var.N(10, str13);
                }
                String str14 = ik6Var.k;
                if (str14 == null) {
                    j86Var.k(11);
                } else {
                    j86Var.N(11, str14);
                }
                String str15 = ik6Var.l;
                if (str15 == null) {
                    j86Var.k(12);
                } else {
                    j86Var.N(12, str15);
                }
                String str16 = ik6Var.m;
                if (str16 == null) {
                    j86Var.k(13);
                } else {
                    j86Var.N(13, str16);
                }
                String str17 = ik6Var.n;
                if (str17 == null) {
                    j86Var.k(14);
                } else {
                    j86Var.N(14, str17);
                }
                String str18 = ik6Var.o;
                if (str18 == null) {
                    j86Var.k(15);
                } else {
                    j86Var.N(15, str18);
                }
                String str19 = ik6Var.p;
                if (str19 == null) {
                    j86Var.k(16);
                } else {
                    j86Var.N(16, str19);
                }
                String str20 = ik6Var.q;
                if (str20 == null) {
                    j86Var.k(17);
                } else {
                    j86Var.N(17, str20);
                }
                String str21 = ik6Var.r;
                if (str21 == null) {
                    j86Var.k(18);
                } else {
                    j86Var.N(18, str21);
                }
                String str22 = ik6Var.s;
                if (str22 == null) {
                    j86Var.k(19);
                } else {
                    j86Var.N(19, str22);
                }
                String str23 = ik6Var.t;
                if (str23 == null) {
                    j86Var.k(20);
                } else {
                    j86Var.N(20, str23);
                }
                String str24 = ik6Var.u;
                if (str24 != null) {
                    j86Var.N(21, str24);
                } else {
                    j86Var.k(21);
                }
                break;
            default:
                ht6 ht6Var = (ht6) obj;
                j86Var.getClass();
                ht6Var.getClass();
                j86Var.h(1, ht6Var.a);
                j86Var.N(2, ht6Var.b);
                j86Var.N(3, ht6Var.c);
                j86Var.N(4, ht6Var.d);
                String str25 = ht6Var.e;
                if (str25 == null) {
                    j86Var.k(5);
                } else {
                    j86Var.N(5, str25);
                }
                j86Var.N(6, ht6Var.f);
                j86Var.h(7, ht6Var.g);
                j86Var.h(8, ht6Var.h);
                j86Var.h(9, ht6Var.i);
                Integer num = ht6Var.j;
                if (num == null) {
                    j86Var.k(10);
                } else {
                    j86Var.h(10, num.intValue());
                }
                String str26 = ht6Var.k;
                if (str26 == null) {
                    j86Var.k(11);
                } else {
                    j86Var.N(11, str26);
                }
                String str27 = ht6Var.l;
                if (str27 == null) {
                    j86Var.k(12);
                } else {
                    j86Var.N(12, str27);
                }
                String str28 = ht6Var.m;
                if (str28 != null) {
                    j86Var.N(13, str28);
                } else {
                    j86Var.k(13);
                }
                break;
        }
    }
}
