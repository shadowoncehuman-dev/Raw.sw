package defpackage;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class xs0 {
    public static final s58 a = s58.n(new String[]{"ty", "d"});

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:124:0x01de */
    /* JADX WARN: Code duplicated, block: B:16:0x0041 */
    /* JADX WARN: Code duplicated, block: B:445:0x0772 */
    public static ws0 a(af3 af3Var, zy3 zy3Var) {
        String strNextString;
        ws0 xg0Var;
        ws0 fm6Var;
        ws0 hm6Var;
        ws0 lp2Var;
        int i;
        int i2;
        af3Var.l();
        int iNextInt = 2;
        while (true) {
            if (!af3Var.hasNext()) {
                strNextString = null;
                break;
            }
            int iW = af3Var.w(a);
            if (iW == 0) {
                strNextString = af3Var.nextString();
                break;
            }
            if (iW != 1) {
                af3Var.B();
                af3Var.x();
            } else {
                iNextInt = af3Var.nextInt();
            }
        }
        if (strNextString == null) {
            return null;
        }
        boolean zI = false;
        boolean zI2 = false;
        int i3 = 0;
        int i4 = 3;
        switch (strNextString) {
            case "el":
                s58 s58Var = yg0.a;
                boolean z = iNextInt == 3;
                boolean zI3 = false;
                String strNextString2 = null;
                fb fbVarB = null;
                xa xaVarC = null;
                while (af3Var.hasNext()) {
                    int iW2 = af3Var.w(yg0.a);
                    if (iW2 == 0) {
                        strNextString2 = af3Var.nextString();
                    } else if (iW2 == 1) {
                        fbVarB = ab.b(af3Var, zy3Var);
                    } else if (iW2 == 2) {
                        xaVarC = ek8.C(af3Var, zy3Var);
                    } else if (iW2 == 3) {
                        zI3 = af3Var.i();
                    } else if (iW2 != 4) {
                        af3Var.B();
                        af3Var.x();
                    } else {
                        z = af3Var.nextInt() == 3;
                    }
                }
                xg0Var = new xg0(strNextString2, fbVarB, xaVarC, z, zI3);
                fm6Var = xg0Var;
                while (af3Var.hasNext()) {
                    af3Var.x();
                }
                af3Var.j();
                return fm6Var;
            case "fl":
                s58 s58Var2 = gm6.a;
                int iNextInt2 = 1;
                boolean zI4 = false;
                boolean zI5 = false;
                xa xaVar = null;
                String strNextString3 = null;
                xa xaVarV = null;
                while (af3Var.hasNext()) {
                    int iW3 = af3Var.w(gm6.a);
                    if (iW3 == 0) {
                        strNextString3 = af3Var.nextString();
                    } else if (iW3 == 1) {
                        xaVarV = ek8.v(af3Var, zy3Var);
                    } else if (iW3 == 2) {
                        xaVar = ek8.y(af3Var, zy3Var);
                    } else if (iW3 == 3) {
                        zI4 = af3Var.i();
                    } else if (iW3 == 4) {
                        iNextInt2 = af3Var.nextInt();
                    } else if (iW3 != 5) {
                        af3Var.B();
                        af3Var.x();
                    } else {
                        zI5 = af3Var.i();
                    }
                }
                if (xaVar == null) {
                    xaVar = new xa(2, Collections.singletonList(new gl3(100)));
                }
                fm6Var = new fm6(strNextString3, zI4, iNextInt2 == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD, xaVarV, xaVar, zI5);
                while (af3Var.hasNext()) {
                    af3Var.x();
                }
                af3Var.j();
                return fm6Var;
            case "gf":
                s58 s58Var3 = kp2.a;
                Path.FillType fillType = Path.FillType.WINDING;
                int i5 = 0;
                boolean zI6 = false;
                xa xaVar2 = null;
                String strNextString4 = null;
                xa xaVarX = null;
                xa xaVarC2 = null;
                xa xaVarC3 = null;
                while (af3Var.hasNext()) {
                    switch (af3Var.w(kp2.a)) {
                        case 0:
                            strNextString4 = af3Var.nextString();
                            break;
                        case 1:
                            af3Var.l();
                            int iNextInt3 = -1;
                            while (af3Var.hasNext()) {
                                int iW4 = af3Var.w(kp2.b);
                                if (iW4 == 0) {
                                    iNextInt3 = af3Var.nextInt();
                                } else if (iW4 != 1) {
                                    af3Var.B();
                                    af3Var.x();
                                } else {
                                    xaVarX = ek8.x(af3Var, zy3Var, iNextInt3);
                                }
                            }
                            af3Var.j();
                            break;
                        case 2:
                            xaVar2 = ek8.y(af3Var, zy3Var);
                            break;
                        case 3:
                            i5 = af3Var.nextInt() != 1 ? 2 : 1;
                            break;
                        case 4:
                            xaVarC2 = ek8.C(af3Var, zy3Var);
                            break;
                        case 5:
                            xaVarC3 = ek8.C(af3Var, zy3Var);
                            break;
                        case 6:
                            fillType = af3Var.nextInt() == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
                            break;
                        case 7:
                            zI6 = af3Var.i();
                            break;
                        default:
                            af3Var.B();
                            af3Var.x();
                            break;
                    }
                }
                if (xaVar2 == null) {
                    xaVar2 = new xa(2, Collections.singletonList(new gl3(100)));
                }
                fm6Var = new ip2(strNextString4, i5, fillType, xaVarX, xaVar2, xaVarC2, xaVarC3, zI6);
                while (af3Var.hasNext()) {
                    af3Var.x();
                }
                af3Var.j();
                return fm6Var;
            case "gr":
                s58 s58Var4 = im6.a;
                ArrayList arrayList = new ArrayList();
                String strNextString5 = null;
                while (af3Var.hasNext()) {
                    int iW5 = af3Var.w(im6.a);
                    if (iW5 == 0) {
                        strNextString5 = af3Var.nextString();
                    } else if (iW5 == 1) {
                        zI = af3Var.i();
                    } else if (iW5 != 2) {
                        af3Var.x();
                    } else {
                        af3Var.t0();
                        while (af3Var.hasNext()) {
                            ws0 ws0VarA = a(af3Var, zy3Var);
                            if (ws0VarA != null) {
                                arrayList.add(ws0VarA);
                            }
                        }
                        af3Var.n0();
                    }
                }
                hm6Var = new hm6(strNextString5, arrayList, zI);
                fm6Var = hm6Var;
                while (af3Var.hasNext()) {
                    af3Var.x();
                }
                af3Var.j();
                return fm6Var;
            case "gs":
                s58 s58Var5 = np2.a;
                ArrayList arrayList2 = new ArrayList();
                int i6 = 0;
                int i7 = 0;
                int i8 = 0;
                boolean zI7 = false;
                xa xaVar3 = null;
                String strNextString6 = null;
                xa xaVarX2 = null;
                xa xaVarC4 = null;
                xa xaVarC5 = null;
                ya yaVarW = null;
                ya yaVar = null;
                float fNextDouble = 0.0f;
                while (af3Var.hasNext()) {
                    switch (af3Var.w(np2.a)) {
                        case 0:
                            strNextString6 = af3Var.nextString();
                            break;
                        case 1:
                            af3Var.l();
                            int iNextInt4 = -1;
                            while (af3Var.hasNext()) {
                                int iW6 = af3Var.w(np2.b);
                                if (iW6 == 0) {
                                    iNextInt4 = af3Var.nextInt();
                                } else if (iW6 != 1) {
                                    af3Var.B();
                                    af3Var.x();
                                } else {
                                    xaVarX2 = ek8.x(af3Var, zy3Var, iNextInt4);
                                }
                            }
                            af3Var.j();
                            break;
                        case 2:
                            xaVar3 = ek8.y(af3Var, zy3Var);
                            break;
                        case 3:
                            i6 = af3Var.nextInt() != 1 ? 2 : 1;
                            break;
                        case 4:
                            xaVarC4 = ek8.C(af3Var, zy3Var);
                            break;
                        case 5:
                            xaVarC5 = ek8.C(af3Var, zy3Var);
                            break;
                        case 6:
                            yaVarW = ek8.w(af3Var, zy3Var, true);
                            break;
                        case 7:
                            i7 = bv0.A(3)[af3Var.nextInt() - 1];
                            break;
                        case 8:
                            i8 = bv0.A(3)[af3Var.nextInt() - 1];
                            break;
                        case 9:
                            fNextDouble = (float) af3Var.nextDouble();
                            break;
                        case 10:
                            zI7 = af3Var.i();
                            break;
                        case 11:
                            af3Var.t0();
                            while (af3Var.hasNext()) {
                                af3Var.l();
                                String strNextString7 = null;
                                ya yaVarW2 = null;
                                while (af3Var.hasNext()) {
                                    int iW7 = af3Var.w(np2.c);
                                    if (iW7 == 0) {
                                        strNextString7 = af3Var.nextString();
                                    } else if (iW7 != 1) {
                                        af3Var.B();
                                        af3Var.x();
                                    } else {
                                        yaVarW2 = ek8.w(af3Var, zy3Var, true);
                                    }
                                }
                                af3Var.j();
                                if (strNextString7.equals("o")) {
                                    yaVar = yaVarW2;
                                } else if (strNextString7.equals("d") || strNextString7.equals("g")) {
                                    zy3Var.o = true;
                                    arrayList2.add(yaVarW2);
                                }
                            }
                            af3Var.n0();
                            if (arrayList2.size() == 1) {
                                arrayList2.add((ya) arrayList2.get(0));
                            }
                            break;
                        default:
                            af3Var.B();
                            af3Var.x();
                            break;
                    }
                }
                if (xaVar3 == null) {
                    xaVar3 = new xa(2, Collections.singletonList(new gl3(100)));
                }
                lp2Var = new lp2(strNextString6, i6, xaVarX2, xaVar3, xaVarC4, xaVarC5, yaVarW, i7, i8, fNextDouble, arrayList2, yaVar, zI7);
                fm6Var = lp2Var;
                while (af3Var.hasNext()) {
                    af3Var.x();
                }
                af3Var.j();
                return fm6Var;
            case "mm":
                s58 s58Var6 = fc4.a;
                boolean zI8 = false;
                String strNextString8 = null;
                while (af3Var.hasNext()) {
                    int iW8 = af3Var.w(fc4.a);
                    if (iW8 == 0) {
                        strNextString8 = af3Var.nextString();
                    } else if (iW8 == 1) {
                        int iNextInt5 = af3Var.nextInt();
                        if (iNextInt5 != 1) {
                            if (iNextInt5 == 2) {
                                i3 = 2;
                            } else if (iNextInt5 == 3) {
                                i3 = 3;
                            } else if (iNextInt5 == 4) {
                                i3 = 4;
                            } else if (iNextInt5 == 5) {
                                i3 = 5;
                            }
                        }
                        i3 = 1;
                    } else if (iW8 != 2) {
                        af3Var.B();
                        af3Var.x();
                    } else {
                        zI8 = af3Var.i();
                    }
                }
                dc4 dc4Var = new dc4(strNextString8, i3, zI8);
                zy3Var.a("Animation contains merge paths. Merge paths are only supported on KitKat+ and must be manually enabled by calling enableMergePathsForKitKatAndAbove().");
                fm6Var = dc4Var;
                while (af3Var.hasNext()) {
                    af3Var.x();
                }
                af3Var.j();
                return fm6Var;
            case "rc":
                s58 s58Var7 = pw5.a;
                boolean zI9 = false;
                String strNextString9 = null;
                fb fbVarB2 = null;
                xa xaVarC6 = null;
                ya yaVarW3 = null;
                while (af3Var.hasNext()) {
                    int iW9 = af3Var.w(pw5.a);
                    if (iW9 == 0) {
                        strNextString9 = af3Var.nextString();
                    } else if (iW9 == 1) {
                        fbVarB2 = ab.b(af3Var, zy3Var);
                    } else if (iW9 == 2) {
                        xaVarC6 = ek8.C(af3Var, zy3Var);
                    } else if (iW9 == 3) {
                        yaVarW3 = ek8.w(af3Var, zy3Var, true);
                    } else if (iW9 != 4) {
                        af3Var.x();
                    } else {
                        zI9 = af3Var.i();
                    }
                }
                lp2Var = new ow5(strNextString9, fbVarB2, xaVarC6, yaVarW3, zI9);
                fm6Var = lp2Var;
                while (af3Var.hasNext()) {
                    af3Var.x();
                }
                af3Var.j();
                return fm6Var;
            case "rd":
                s58 s58Var8 = e76.a;
                String strNextString10 = null;
                ya yaVarW4 = null;
                while (af3Var.hasNext()) {
                    int iW10 = af3Var.w(e76.a);
                    if (iW10 == 0) {
                        strNextString10 = af3Var.nextString();
                    } else if (iW10 == 1) {
                        yaVarW4 = ek8.w(af3Var, zy3Var, true);
                    } else if (iW10 != 2) {
                        af3Var.x();
                    } else {
                        zI2 = af3Var.i();
                    }
                }
                if (zI2) {
                    fm6Var = null;
                } else {
                    fm6Var = new b76(strNextString10, yaVarW4);
                }
                while (af3Var.hasNext()) {
                    af3Var.x();
                }
                af3Var.j();
                return fm6Var;
            case "rp":
                s58 s58Var9 = z16.a;
                boolean zI10 = false;
                String strNextString11 = null;
                ya yaVarW5 = null;
                ya yaVarW6 = null;
                db dbVarC = null;
                while (af3Var.hasNext()) {
                    int iW11 = af3Var.w(z16.a);
                    if (iW11 == 0) {
                        strNextString11 = af3Var.nextString();
                    } else if (iW11 == 1) {
                        yaVarW5 = ek8.w(af3Var, zy3Var, false);
                    } else if (iW11 == 2) {
                        yaVarW6 = ek8.w(af3Var, zy3Var, false);
                    } else if (iW11 == 3) {
                        dbVarC = eb.c(af3Var, zy3Var);
                    } else if (iW11 != 4) {
                        af3Var.x();
                    } else {
                        zI10 = af3Var.i();
                    }
                }
                lp2Var = new ow5(strNextString11, yaVarW5, yaVarW6, dbVarC, zI10);
                fm6Var = lp2Var;
                while (af3Var.hasNext()) {
                    af3Var.x();
                }
                af3Var.j();
                return fm6Var;
            case "sh":
                s58 s58Var10 = tm6.a;
                int iNextInt6 = 0;
                boolean zI11 = false;
                xa xaVar4 = null;
                String strNextString12 = null;
                while (af3Var.hasNext()) {
                    int iW12 = af3Var.w(tm6.a);
                    if (iW12 == 0) {
                        strNextString12 = af3Var.nextString();
                    } else if (iW12 == 1) {
                        iNextInt6 = af3Var.nextInt();
                    } else if (iW12 == 2) {
                        xaVar4 = new xa(5, jl3.a(af3Var, zy3Var, cr7.c(), em6.x, false));
                    } else if (iW12 != 3) {
                        af3Var.x();
                    } else {
                        zI11 = af3Var.i();
                    }
                }
                hm6Var = new sm6(strNextString12, iNextInt6, xaVar4, zI11);
                fm6Var = hm6Var;
                while (af3Var.hasNext()) {
                    af3Var.x();
                }
                af3Var.j();
                return fm6Var;
            case "sr":
                s58 s58Var11 = e85.a;
                boolean z2 = iNextInt == 3;
                int i9 = 0;
                boolean zI12 = false;
                String strNextString13 = null;
                ya yaVarW7 = null;
                fb fbVarB3 = null;
                ya yaVarW8 = null;
                ya yaVarW9 = null;
                ya yaVarW10 = null;
                ya yaVarW11 = null;
                ya yaVarW12 = null;
                while (af3Var.hasNext()) {
                    switch (af3Var.w(e85.a)) {
                        case 0:
                            strNextString13 = af3Var.nextString();
                            break;
                        case 1:
                            int iNextInt7 = af3Var.nextInt();
                            int[] iArrA = bv0.A(2);
                            int length = iArrA.length;
                            int i10 = 0;
                            while (true) {
                                if (i10 >= length) {
                                    i9 = 0;
                                }
                                int i11 = iArrA[i10];
                                if (i11 == 1) {
                                    i = 1;
                                } else {
                                    if (i11 != 2) {
                                        throw null;
                                    }
                                    i = 2;
                                }
                                if (i == iNextInt7) {
                                    i9 = i11;
                                }
                                i10++;
                                break;
                                break;
                            }
                            break;
                        case 2:
                            yaVarW7 = ek8.w(af3Var, zy3Var, false);
                            break;
                        case 3:
                            fbVarB3 = ab.b(af3Var, zy3Var);
                            break;
                        case 4:
                            yaVarW8 = ek8.w(af3Var, zy3Var, false);
                            break;
                        case 5:
                            yaVarW10 = ek8.w(af3Var, zy3Var, true);
                            break;
                        case 6:
                            yaVarW12 = ek8.w(af3Var, zy3Var, false);
                            break;
                        case 7:
                            yaVarW9 = ek8.w(af3Var, zy3Var, true);
                            break;
                        case 8:
                            yaVarW11 = ek8.w(af3Var, zy3Var, false);
                            break;
                        case 9:
                            zI12 = af3Var.i();
                            break;
                        case 10:
                            z2 = af3Var.nextInt() == 3;
                            break;
                        default:
                            af3Var.B();
                            af3Var.x();
                            break;
                    }
                }
                lp2Var = new d85(strNextString13, i9, yaVarW7, fbVarB3, yaVarW8, yaVarW9, yaVarW10, yaVarW11, yaVarW12, zI12, z2);
                fm6Var = lp2Var;
                while (af3Var.hasNext()) {
                    af3Var.x();
                }
                af3Var.j();
                return fm6Var;
            case "st":
                s58 s58Var12 = vm6.a;
                ArrayList arrayList3 = new ArrayList();
                int i12 = 0;
                int i13 = 0;
                boolean zI13 = false;
                xa xaVar5 = null;
                String strNextString14 = null;
                ya yaVar2 = null;
                xa xaVarV2 = null;
                ya yaVarW13 = null;
                float fNextDouble2 = 0.0f;
                while (af3Var.hasNext()) {
                    switch (af3Var.w(vm6.a)) {
                        case 0:
                            strNextString14 = af3Var.nextString();
                            continue;
                        case 1:
                            xaVarV2 = ek8.v(af3Var, zy3Var);
                            continue;
                        case 2:
                            yaVarW13 = ek8.w(af3Var, zy3Var, true);
                            continue;
                        case 3:
                            xaVar5 = ek8.y(af3Var, zy3Var);
                            continue;
                        case 4:
                            i12 = bv0.A(i4)[af3Var.nextInt() - 1];
                            continue;
                        case 5:
                            i13 = bv0.A(i4)[af3Var.nextInt() - 1];
                            continue;
                        case 6:
                            i2 = i4;
                            fNextDouble2 = (float) af3Var.nextDouble();
                            break;
                        case 7:
                            zI13 = af3Var.i();
                            continue;
                        case 8:
                            af3Var.t0();
                            while (af3Var.hasNext()) {
                                af3Var.l();
                                ya yaVarW14 = null;
                                String strNextString15 = null;
                                while (af3Var.hasNext()) {
                                    int i14 = i4;
                                    int iW13 = af3Var.w(vm6.b);
                                    if (iW13 == 0) {
                                        strNextString15 = af3Var.nextString();
                                    } else if (iW13 != 1) {
                                        af3Var.B();
                                        af3Var.x();
                                    } else {
                                        yaVarW14 = ek8.w(af3Var, zy3Var, true);
                                    }
                                    i4 = i14;
                                }
                                int i15 = i4;
                                af3Var.j();
                                strNextString15.getClass();
                                switch (strNextString15) {
                                    case "d":
                                    case "g":
                                        zy3Var.o = true;
                                        arrayList3.add(yaVarW14);
                                        break;
                                    case "o":
                                        yaVar2 = yaVarW14;
                                        break;
                                }
                                i4 = i15;
                            }
                            i2 = i4;
                            af3Var.n0();
                            if (arrayList3.size() == 1) {
                                arrayList3.add((ya) arrayList3.get(0));
                            }
                            break;
                        default:
                            af3Var.x();
                            continue;
                    }
                    i4 = i2;
                }
                if (xaVar5 == null) {
                    xaVar5 = new xa(2, Collections.singletonList(new gl3(100)));
                }
                fm6Var = new um6(strNextString14, yaVar2, arrayList3, xaVarV2, xaVar5, yaVarW13, i12 == 0 ? 1 : i12, i13 == 0 ? 1 : i13, fNextDouble2, zI13);
                while (af3Var.hasNext()) {
                    af3Var.x();
                }
                af3Var.j();
                return fm6Var;
            case "tm":
                s58 s58Var13 = xm6.a;
                int i16 = 0;
                boolean zI14 = false;
                String strNextString16 = null;
                ya yaVarW15 = null;
                ya yaVarW16 = null;
                ya yaVarW17 = null;
                while (af3Var.hasNext()) {
                    int iW14 = af3Var.w(xm6.a);
                    if (iW14 == 0) {
                        yaVarW15 = ek8.w(af3Var, zy3Var, false);
                    } else if (iW14 == 1) {
                        yaVarW16 = ek8.w(af3Var, zy3Var, false);
                    } else if (iW14 == 2) {
                        yaVarW17 = ek8.w(af3Var, zy3Var, false);
                    } else if (iW14 == 3) {
                        strNextString16 = af3Var.nextString();
                    } else if (iW14 == 4) {
                        int iNextInt8 = af3Var.nextInt();
                        if (iNextInt8 == 1) {
                            i16 = 1;
                        } else {
                            if (iNextInt8 != 2) {
                                p70.s(pa3.g(iNextInt8, "Unknown trim path type "));
                                return null;
                            }
                            i16 = 2;
                        }
                    } else if (iW14 != 5) {
                        af3Var.x();
                    } else {
                        zI14 = af3Var.i();
                    }
                }
                xg0Var = new wm6(strNextString16, i16, yaVarW15, yaVarW16, yaVarW17, zI14);
                fm6Var = xg0Var;
                while (af3Var.hasNext()) {
                    af3Var.x();
                }
                af3Var.j();
                return fm6Var;
            case "tr":
                fm6Var = eb.c(af3Var, zy3Var);
                while (af3Var.hasNext()) {
                    af3Var.x();
                }
                af3Var.j();
                return fm6Var;
            default:
                mx3.b("Unknown shape type ".concat(strNextString));
                fm6Var = null;
                while (af3Var.hasNext()) {
                    af3Var.x();
                }
                af3Var.j();
                return fm6Var;
        }
    }
}
