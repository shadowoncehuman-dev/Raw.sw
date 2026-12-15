package defpackage;

import android.graphics.Rect;
import expo.modules.notifications.service.NotificationsService;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class fz3 {
    public static final s58 a = s58.n("w", "h", "ip", "op", "fr", "v", "layers", "assets", "fonts", "chars", "markers");
    public static final s58 b = s58.n("id", "layers", "w", "h", "p", "u");
    public static final s58 c = s58.n("list");
    public static final s58 d = s58.n("cm", "tm", "dr");

    /* JADX WARN: Failed to find 'out' block for switch in B:6:0x0047. Please report as an issue. */
    public static zy3 a(af3 af3Var) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float fC = cr7.c();
        ky3 ky3Var = new ky3();
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        rt6 rt6Var = new rt6(0);
        zy3 zy3Var = new zy3();
        af3Var.l();
        int iNextDouble = 0;
        int iNextDouble2 = 0;
        float fNextDouble = 0.0f;
        float fNextDouble2 = 0.0f;
        float fNextDouble3 = 0.0f;
        while (af3Var.hasNext()) {
            float f6 = fC;
            switch (af3Var.w(a)) {
                case NotificationsService.SUCCESS_CODE /* 0 */:
                    f = fNextDouble;
                    iNextDouble = (int) af3Var.nextDouble();
                    fNextDouble = f;
                    break;
                case NotificationsService.ERROR_CODE /* 1 */:
                    iNextDouble2 = (int) af3Var.nextDouble();
                    fC = f6;
                    fNextDouble2 = fNextDouble2;
                    break;
                case 2:
                    fNextDouble2 = (float) af3Var.nextDouble();
                    fNextDouble3 = fNextDouble3;
                    break;
                case 3:
                    fNextDouble3 = ((float) af3Var.nextDouble()) - 0.01f;
                    fC = f6;
                    fNextDouble2 = fNextDouble2;
                    break;
                case 4:
                    fNextDouble = (float) af3Var.nextDouble();
                    fNextDouble2 = fNextDouble2;
                    fNextDouble3 = fNextDouble3;
                    break;
                case 5:
                    f = fNextDouble;
                    f2 = fNextDouble2;
                    f3 = fNextDouble3;
                    String[] strArrSplit = af3Var.nextString().split("\\.");
                    int i = Integer.parseInt(strArrSplit[0]);
                    int i2 = Integer.parseInt(strArrSplit[1]);
                    int i3 = Integer.parseInt(strArrSplit[2]);
                    if (i < 4 || (i <= 4 && (i2 < 4 || (i2 <= 4 && i3 < 0)))) {
                        zy3Var.a("Lottie only supports bodymovin >= 4.4.0");
                    }
                    fNextDouble2 = f2;
                    fNextDouble3 = f3;
                    fNextDouble = f;
                    break;
                case 6:
                    f = fNextDouble;
                    f2 = fNextDouble2;
                    f3 = fNextDouble3;
                    af3Var.t0();
                    int i4 = 0;
                    while (af3Var.hasNext()) {
                        mo3 mo3VarA = no3.a(af3Var, zy3Var);
                        if (mo3VarA.e == 3) {
                            i4++;
                        }
                        arrayList.add(mo3VarA);
                        ky3Var.e(mo3VarA.d, mo3VarA);
                        if (i4 > 4) {
                            mx3.b("You have " + i4 + " images. Lottie should primarily be used with shapes. If you are using Adobe Illustrator, convert the Illustrator layers to shape layers.");
                        }
                    }
                    af3Var.n0();
                    fNextDouble2 = f2;
                    fNextDouble3 = f3;
                    fNextDouble = f;
                    break;
                case 7:
                    f = fNextDouble;
                    f2 = fNextDouble2;
                    f3 = fNextDouble3;
                    af3Var.t0();
                    while (af3Var.hasNext()) {
                        ArrayList arrayList3 = new ArrayList();
                        ky3 ky3Var2 = new ky3();
                        af3Var.l();
                        String strNextString = null;
                        String strNextString2 = null;
                        String strNextString3 = null;
                        int iNextInt = 0;
                        int iNextInt2 = 0;
                        while (af3Var.hasNext()) {
                            int iW = af3Var.w(b);
                            if (iW == 0) {
                                strNextString = af3Var.nextString();
                            } else if (iW == 1) {
                                af3Var.t0();
                                while (af3Var.hasNext()) {
                                    mo3 mo3VarA2 = no3.a(af3Var, zy3Var);
                                    ky3Var2.e(mo3VarA2.d, mo3VarA2);
                                    arrayList3.add(mo3VarA2);
                                }
                                af3Var.n0();
                            } else if (iW == 2) {
                                iNextInt = af3Var.nextInt();
                            } else if (iW == 3) {
                                iNextInt2 = af3Var.nextInt();
                            } else if (iW == 4) {
                                strNextString2 = af3Var.nextString();
                            } else if (iW != 5) {
                                af3Var.B();
                                af3Var.x();
                            } else {
                                strNextString3 = af3Var.nextString();
                            }
                        }
                        af3Var.j();
                        if (strNextString2 != null) {
                            map2.put(strNextString, new rz3(iNextInt, strNextString, iNextInt2, strNextString2, strNextString3));
                        } else {
                            map.put(strNextString, arrayList3);
                        }
                    }
                    af3Var.n0();
                    fNextDouble2 = f2;
                    fNextDouble3 = f3;
                    fNextDouble = f;
                    break;
                case 8:
                    f = fNextDouble;
                    f2 = fNextDouble2;
                    float f7 = fNextDouble3;
                    af3Var.l();
                    while (af3Var.hasNext()) {
                        if (af3Var.w(c) != 0) {
                            af3Var.B();
                            af3Var.x();
                        } else {
                            af3Var.t0();
                            while (af3Var.hasNext()) {
                                s58 s58Var = vc2.a;
                                af3Var.l();
                                String strNextString4 = null;
                                String strNextString5 = null;
                                String strNextString6 = null;
                                while (af3Var.hasNext()) {
                                    int iW2 = af3Var.w(vc2.a);
                                    if (iW2 != 0) {
                                        float f8 = f7;
                                        if (iW2 == 1) {
                                            strNextString5 = af3Var.nextString();
                                        } else if (iW2 == 2) {
                                            strNextString6 = af3Var.nextString();
                                        } else if (iW2 != 3) {
                                            af3Var.B();
                                            af3Var.x();
                                        } else {
                                            af3Var.nextDouble();
                                        }
                                        f7 = f8;
                                    } else {
                                        strNextString4 = af3Var.nextString();
                                    }
                                }
                                af3Var.j();
                                map3.put(strNextString5, new mc2(strNextString4, strNextString5, strNextString6));
                                f7 = f7;
                            }
                            af3Var.n0();
                        }
                    }
                    f3 = f7;
                    af3Var.j();
                    fNextDouble2 = f2;
                    fNextDouble3 = f3;
                    fNextDouble = f;
                    break;
                case 9:
                    f = fNextDouble;
                    f2 = fNextDouble2;
                    f4 = fNextDouble3;
                    af3Var.t0();
                    while (af3Var.hasNext()) {
                        s58 s58Var2 = pc2.a;
                        ArrayList arrayList4 = new ArrayList();
                        af3Var.l();
                        double dNextDouble = 0.0d;
                        String strNextString7 = null;
                        String strNextString8 = null;
                        char cCharAt = 0;
                        while (af3Var.hasNext()) {
                            int iW3 = af3Var.w(pc2.a);
                            if (iW3 == 0) {
                                cCharAt = af3Var.nextString().charAt(0);
                            } else if (iW3 == 1) {
                                af3Var.nextDouble();
                            } else if (iW3 == 2) {
                                dNextDouble = af3Var.nextDouble();
                            } else if (iW3 == 3) {
                                strNextString7 = af3Var.nextString();
                            } else if (iW3 == 4) {
                                strNextString8 = af3Var.nextString();
                            } else if (iW3 != 5) {
                                af3Var.B();
                                af3Var.x();
                            } else {
                                af3Var.l();
                                while (af3Var.hasNext()) {
                                    if (af3Var.w(pc2.b) != 0) {
                                        af3Var.B();
                                        af3Var.x();
                                    } else {
                                        af3Var.t0();
                                        while (af3Var.hasNext()) {
                                            arrayList4.add((hm6) xs0.a(af3Var, zy3Var));
                                        }
                                        af3Var.n0();
                                    }
                                }
                                af3Var.j();
                            }
                        }
                        af3Var.j();
                        oc2 oc2Var = new oc2(arrayList4, cCharAt, dNextDouble, strNextString7, strNextString8);
                        rt6Var.c(oc2Var.hashCode(), oc2Var);
                    }
                    af3Var.n0();
                    f3 = f4;
                    fNextDouble2 = f2;
                    fNextDouble3 = f3;
                    fNextDouble = f;
                    break;
                case 10:
                    af3Var.t0();
                    while (af3Var.hasNext()) {
                        af3Var.l();
                        String strNextString9 = null;
                        float fNextDouble4 = 0.0f;
                        float fNextDouble5 = 0.0f;
                        while (af3Var.hasNext()) {
                            int iW4 = af3Var.w(d);
                            if (iW4 != 0) {
                                f5 = fNextDouble;
                                if (iW4 == 1) {
                                    fNextDouble4 = (float) af3Var.nextDouble();
                                } else if (iW4 != 2) {
                                    af3Var.B();
                                    af3Var.x();
                                } else {
                                    fNextDouble5 = (float) af3Var.nextDouble();
                                }
                                fNextDouble = f5;
                                fNextDouble2 = fNextDouble2;
                            } else {
                                f5 = fNextDouble;
                                strNextString9 = af3Var.nextString();
                            }
                            fNextDouble = f5;
                        }
                        af3Var.j();
                        arrayList2.add(new z14(strNextString9, fNextDouble4, fNextDouble5));
                        fNextDouble3 = fNextDouble3;
                        fNextDouble2 = fNextDouble2;
                        fNextDouble = fNextDouble;
                    }
                    f = fNextDouble;
                    f2 = fNextDouble2;
                    f4 = fNextDouble3;
                    af3Var.n0();
                    f3 = f4;
                    fNextDouble2 = f2;
                    fNextDouble3 = f3;
                    fNextDouble = f;
                    break;
                default:
                    af3Var.B();
                    af3Var.x();
                    f = fNextDouble;
                    f2 = fNextDouble2;
                    f3 = fNextDouble3;
                    fNextDouble2 = f2;
                    fNextDouble3 = f3;
                    fNextDouble = f;
                    break;
            }
        }
        float f9 = fC;
        Rect rect = new Rect(0, 0, (int) (iNextDouble * f9), (int) (iNextDouble2 * f9));
        float fC2 = cr7.c();
        zy3Var.k = rect;
        zy3Var.l = fNextDouble2;
        zy3Var.m = fNextDouble3;
        zy3Var.n = fNextDouble;
        zy3Var.j = arrayList;
        zy3Var.i = ky3Var;
        zy3Var.c = map;
        zy3Var.d = map2;
        zy3Var.e = fC2;
        zy3Var.h = rt6Var;
        zy3Var.f = map3;
        zy3Var.g = arrayList2;
        return zy3Var;
    }
}
