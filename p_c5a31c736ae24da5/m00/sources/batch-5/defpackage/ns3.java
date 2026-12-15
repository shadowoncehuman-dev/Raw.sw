package defpackage;

import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ns3 implements su {
    public final e33 a;
    public final int b;

    public ns3(int i, g06 g06Var) {
        this.b = i;
        this.a = g06Var;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static ns3 b(int i, y05 y05Var) {
        String str;
        su q07Var;
        String str2;
        int i2 = 4;
        ek8.f(4, "initialCapacity");
        Object[] objArrCopyOf = new Object[4];
        int i3 = y05Var.c;
        int iA = -2;
        int i4 = 0;
        while (y05Var.a() > 8) {
            int iO = y05Var.o();
            int iO2 = y05Var.b + y05Var.o();
            y05Var.M(iO2);
            if (iO != 1414744396) {
                wu wuVar = null;
                switch (iO) {
                    case 1718776947:
                        if (iA != 2) {
                            if (iA == 1) {
                                int iT = y05Var.t();
                                if (iT == 1) {
                                    str = "audio/raw";
                                } else if (iT == 85) {
                                    str = "audio/mpeg";
                                } else if (iT == 255) {
                                    str = "audio/mp4a-latm";
                                } else if (iT != 8192) {
                                    str = iT != 8193 ? null : "audio/vnd.dts";
                                } else {
                                    str = "audio/ac3";
                                }
                                if (str != null) {
                                    int iT2 = y05Var.t();
                                    int iO3 = y05Var.o();
                                    y05Var.O(6);
                                    int iT3 = y05Var.t();
                                    String str3 = sq7.a;
                                    int iB = sq7.B(iT3, ByteOrder.LITTLE_ENDIAN);
                                    int iT4 = y05Var.a() > 0 ? y05Var.t() : 0;
                                    te2 te2Var = new te2();
                                    te2Var.m = je4.p(str);
                                    te2Var.E = iT2;
                                    te2Var.F = iO3;
                                    if (str.equals("audio/raw") && iB != 0) {
                                        te2Var.G = iB;
                                    }
                                    if (str.equals("audio/mp4a-latm") && iT4 > 0) {
                                        byte[] bArr = new byte[iT4];
                                        y05Var.k(bArr, 0, iT4);
                                        te2Var.p = e33.o(bArr);
                                    }
                                    q07Var = new q07(new ue2(te2Var));
                                } else {
                                    bv0.t("Ignoring track with unsupported format tag ", iT, "StreamFormatChunk");
                                }
                            } else {
                                q40.I("StreamFormatChunk", "Ignoring strf box for unsupported track type: ".concat(sq7.F(iA)));
                            }
                            q07Var = wuVar;
                            break;
                        } else {
                            y05Var.O(i2);
                            int iO4 = y05Var.o();
                            int iO5 = y05Var.o();
                            y05Var.O(i2);
                            int iO6 = y05Var.o();
                            switch (iO6) {
                                case 808802372:
                                case 877677894:
                                case 1145656883:
                                case 1145656920:
                                case 1482049860:
                                case 1684633208:
                                case 2021026148:
                                    str2 = "video/mp4v-es";
                                    break;
                                case 826496577:
                                case 828601953:
                                case 875967048:
                                    str2 = "video/avc";
                                    break;
                                case 842289229:
                                    str2 = "video/mp42";
                                    break;
                                case 859066445:
                                    str2 = "video/mp43";
                                    break;
                                case 1196444237:
                                case 1735420525:
                                    str2 = "video/mjpeg";
                                    break;
                                default:
                                    str2 = null;
                                    break;
                            }
                            if (str2 != null) {
                                te2 te2Var2 = new te2();
                                te2Var2.t = iO4;
                                te2Var2.u = iO5;
                                te2Var2.m = je4.p(str2);
                                q07Var = new q07(new ue2(te2Var2));
                            } else {
                                bv0.t("Ignoring track with unsupported compression ", iO6, "StreamFormatChunk");
                                q07Var = wuVar;
                            }
                        }
                        break;
                    case 1751742049:
                        int iO7 = y05Var.o();
                        y05Var.O(8);
                        int iO8 = y05Var.o();
                        int iO9 = y05Var.o();
                        y05Var.O(i2);
                        y05Var.o();
                        y05Var.O(12);
                        q07Var = new vu(iO7, iO8, iO9);
                        break;
                    case 1752331379:
                        int iO10 = y05Var.o();
                        y05Var.O(12);
                        y05Var.o();
                        int iO11 = y05Var.o();
                        int iO12 = y05Var.o();
                        y05Var.O(i2);
                        int iO13 = y05Var.o();
                        int iO14 = y05Var.o();
                        y05Var.O(i2);
                        wuVar = new wu(iO10, iO11, iO12, iO13, iO14, y05Var.o());
                        q07Var = wuVar;
                        break;
                    case 1852994675:
                        q07Var = new t07(y05Var.y(y05Var.a(), StandardCharsets.UTF_8));
                        break;
                    default:
                        q07Var = wuVar;
                        break;
                }
            } else {
                q07Var = b(y05Var.o(), y05Var);
            }
            if (q07Var != null) {
                if (q07Var.getType() == 1752331379) {
                    iA = ((wu) q07Var).a();
                }
                int i5 = i4 + 1;
                int iB2 = x23.b(objArrCopyOf.length, i5);
                if (iB2 > objArrCopyOf.length) {
                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, iB2);
                }
                objArrCopyOf[i4] = q07Var;
                i4 = i5;
            }
            y05Var.N(iO2);
            y05Var.M(i3);
            i2 = 4;
        }
        return new ns3(i, e33.i(i4, objArrCopyOf));
    }

    public final su a(Class cls) {
        c33 c33VarM = this.a.m(0);
        while (c33VarM.hasNext()) {
            su suVar = (su) c33VarM.next();
            if (suVar.getClass() == cls) {
                return suVar;
            }
        }
        return null;
    }

    @Override // defpackage.su
    public final int getType() {
        return this.b;
    }
}
