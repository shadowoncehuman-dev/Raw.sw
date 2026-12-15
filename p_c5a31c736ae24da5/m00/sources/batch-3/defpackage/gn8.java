package defpackage;

import expo.modules.notifications.service.NotificationsService;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class gn8 implements pn8 {
    public static final int[] j = new int[0];
    public static final Unsafe k = lo8.l();
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final uk8 e;
    public final int[] f;
    public final int g;
    public final int h;
    public final xe4 i;

    public gn8(int[] iArr, Object[] objArr, int i, int i2, uk8 uk8Var, int[] iArr2, int i3, int i4, xe4 xe4Var, yk4 yk4Var) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.f = iArr2;
        this.g = i3;
        this.h = i4;
        this.i = xe4Var;
        this.e = uk8Var;
    }

    public static int F(int i) {
        return (i >>> 20) & 255;
    }

    public static boolean j(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof bm8) {
            return ((bm8) obj).e();
        }
        return true;
    }

    public static int k(long j2, Object obj) {
        return ((Integer) lo8.j(j2, obj)).intValue();
    }

    public static long l(long j2, Object obj) {
        return ((Long) lo8.j(j2, obj)).longValue();
    }

    public static final int s(byte[] bArr, int i, int i2, ro8 ro8Var, Class cls, yk8 yk8Var) {
        ro8 ro8Var2 = ro8.z;
        switch (ro8Var.ordinal()) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                int i3 = i + 8;
                yk8Var.c = Double.valueOf(Double.longBitsToDouble(vl8.X(bArr, i)));
                return i3;
            case NotificationsService.ERROR_CODE /* 1 */:
                int i4 = i + 4;
                yk8Var.c = Float.valueOf(Float.intBitsToFloat(vl8.W(bArr, i)));
                return i4;
            case 2:
            case 3:
                int iV = vl8.V(bArr, i, yk8Var);
                yk8Var.c = Long.valueOf(yk8Var.b);
                return iV;
            case 4:
            case 12:
            case 13:
                int iS = vl8.S(bArr, i, yk8Var);
                yk8Var.c = Integer.valueOf(yk8Var.a);
                return iS;
            case 5:
            case 15:
                int i5 = i + 8;
                yk8Var.c = Long.valueOf(vl8.X(bArr, i));
                return i5;
            case 6:
            case 14:
                int i6 = i + 4;
                yk8Var.c = Integer.valueOf(vl8.W(bArr, i));
                return i6;
            case 7:
                int iV2 = vl8.V(bArr, i, yk8Var);
                yk8Var.c = Boolean.valueOf(yk8Var.b != 0);
                return iV2;
            case 8:
                return vl8.Y(bArr, i, yk8Var);
            case 9:
            default:
                of7.n("unsupported field type.");
                return 0;
            case 10:
                pn8 pn8VarA = ln8.c.a(cls);
                bm8 bm8VarA = pn8VarA.a();
                int iA0 = vl8.a0(bm8VarA, pn8VarA, bArr, i, i2, yk8Var);
                pn8VarA.g(bm8VarA);
                yk8Var.c = bm8VarA;
                return iA0;
            case 11:
                return vl8.Z(bArr, i, yk8Var);
            case 16:
                int iS2 = vl8.S(bArr, i, yk8Var);
                yk8Var.c = Integer.valueOf(hl0.h0(yk8Var.a));
                return iS2;
            case 17:
                int iV3 = vl8.V(bArr, i, yk8Var);
                yk8Var.c = Long.valueOf(hl0.i0(yk8Var.b));
                return iV3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:125:0x0274 */
    /* JADX WARN: Code duplicated, block: B:126:0x0277 */
    /* JADX WARN: Code duplicated, block: B:129:0x0290 */
    /* JADX WARN: Code duplicated, block: B:130:0x0293 */
    /* JADX WARN: Code duplicated, block: B:171:0x035d */
    /* JADX WARN: Code duplicated, block: B:186:0x03ab */
    /* JADX WARN: Code duplicated, block: B:189:0x03b5 */
    public static gn8 u(nn8 nn8Var, xe4 xe4Var, yk4 yk4Var) {
        int i;
        int iCharAt;
        int i2;
        int[] iArr;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        char cCharAt;
        int i9;
        char cCharAt2;
        int i10;
        char cCharAt3;
        int i11;
        char cCharAt4;
        int i12;
        char cCharAt5;
        int i13;
        char cCharAt6;
        int i14;
        char cCharAt7;
        int i15;
        char cCharAt8;
        int i16;
        int i17;
        Object[] objArr;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        Field fieldV;
        char cCharAt9;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        Object obj;
        Field fieldV2;
        int i28;
        Object obj2;
        Field fieldV3;
        int i29;
        char cCharAt10;
        int i30;
        char cCharAt11;
        int i31;
        char cCharAt12;
        int i32;
        char cCharAt13;
        if (!(nn8Var instanceof nn8)) {
            q80.b();
            return null;
        }
        String str = nn8Var.b;
        int length = str.length();
        int i33 = 55296;
        if (str.charAt(0) >= 55296) {
            int i34 = 1;
            while (true) {
                i = i34 + 1;
                if (str.charAt(i34) < 55296) {
                    break;
                }
                i34 = i;
            }
        } else {
            i = 1;
        }
        int i35 = i + 1;
        int iCharAt2 = str.charAt(i);
        if (iCharAt2 >= 55296) {
            int i36 = iCharAt2 & 8191;
            int i37 = 13;
            while (true) {
                i32 = i35 + 1;
                cCharAt13 = str.charAt(i35);
                if (cCharAt13 < 55296) {
                    break;
                }
                i36 |= (cCharAt13 & 8191) << i37;
                i37 += 13;
                i35 = i32;
            }
            iCharAt2 = i36 | (cCharAt13 << i37);
            i35 = i32;
        }
        if (iCharAt2 == 0) {
            i4 = 0;
            i6 = 0;
            iCharAt = 0;
            i3 = 0;
            i5 = 0;
            i7 = 0;
            iArr = j;
            i2 = 0;
        } else {
            int i38 = i35 + 1;
            int iCharAt3 = str.charAt(i35);
            if (iCharAt3 >= 55296) {
                int i39 = iCharAt3 & 8191;
                int i40 = 13;
                while (true) {
                    i15 = i38 + 1;
                    cCharAt8 = str.charAt(i38);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i39 |= (cCharAt8 & 8191) << i40;
                    i40 += 13;
                    i38 = i15;
                }
                iCharAt3 = i39 | (cCharAt8 << i40);
                i38 = i15;
            }
            int i41 = i38 + 1;
            int iCharAt4 = str.charAt(i38);
            if (iCharAt4 >= 55296) {
                int i42 = iCharAt4 & 8191;
                int i43 = 13;
                while (true) {
                    i14 = i41 + 1;
                    cCharAt7 = str.charAt(i41);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i42 |= (cCharAt7 & 8191) << i43;
                    i43 += 13;
                    i41 = i14;
                }
                iCharAt4 = i42 | (cCharAt7 << i43);
                i41 = i14;
            }
            int i44 = i41 + 1;
            int iCharAt5 = str.charAt(i41);
            if (iCharAt5 >= 55296) {
                int i45 = iCharAt5 & 8191;
                int i46 = 13;
                while (true) {
                    i13 = i44 + 1;
                    cCharAt6 = str.charAt(i44);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i45 |= (cCharAt6 & 8191) << i46;
                    i46 += 13;
                    i44 = i13;
                }
                iCharAt5 = i45 | (cCharAt6 << i46);
                i44 = i13;
            }
            int i47 = i44 + 1;
            int iCharAt6 = str.charAt(i44);
            if (iCharAt6 >= 55296) {
                int i48 = iCharAt6 & 8191;
                int i49 = 13;
                while (true) {
                    i12 = i47 + 1;
                    cCharAt5 = str.charAt(i47);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i48 |= (cCharAt5 & 8191) << i49;
                    i49 += 13;
                    i47 = i12;
                }
                iCharAt6 = i48 | (cCharAt5 << i49);
                i47 = i12;
            }
            int i50 = i47 + 1;
            iCharAt = str.charAt(i47);
            if (iCharAt >= 55296) {
                int i51 = iCharAt & 8191;
                int i52 = 13;
                while (true) {
                    i11 = i50 + 1;
                    cCharAt4 = str.charAt(i50);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i51 |= (cCharAt4 & 8191) << i52;
                    i52 += 13;
                    i50 = i11;
                }
                iCharAt = i51 | (cCharAt4 << i52);
                i50 = i11;
            }
            int i53 = i50 + 1;
            int iCharAt7 = str.charAt(i50);
            if (iCharAt7 >= 55296) {
                int i54 = iCharAt7 & 8191;
                int i55 = 13;
                while (true) {
                    i10 = i53 + 1;
                    cCharAt3 = str.charAt(i53);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i54 |= (cCharAt3 & 8191) << i55;
                    i55 += 13;
                    i53 = i10;
                }
                iCharAt7 = i54 | (cCharAt3 << i55);
                i53 = i10;
            }
            int i56 = i53 + 1;
            int iCharAt8 = str.charAt(i53);
            if (iCharAt8 >= 55296) {
                int i57 = iCharAt8 & 8191;
                int i58 = 13;
                while (true) {
                    i9 = i56 + 1;
                    cCharAt2 = str.charAt(i56);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i57 |= (cCharAt2 & 8191) << i58;
                    i58 += 13;
                    i56 = i9;
                }
                iCharAt8 = i57 | (cCharAt2 << i58);
                i56 = i9;
            }
            int i59 = i56 + 1;
            int iCharAt9 = str.charAt(i56);
            if (iCharAt9 >= 55296) {
                int i60 = iCharAt9 & 8191;
                int i61 = 13;
                while (true) {
                    i8 = i59 + 1;
                    cCharAt = str.charAt(i59);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i60 |= (cCharAt & 8191) << i61;
                    i61 += 13;
                    i59 = i8;
                }
                iCharAt9 = i60 | (cCharAt << i61);
                i59 = i8;
            }
            int i62 = iCharAt3 + iCharAt3 + iCharAt4;
            i2 = iCharAt3;
            i35 = i59;
            iArr = new int[iCharAt9 + iCharAt7 + iCharAt8];
            int i63 = iCharAt7;
            i3 = iCharAt5;
            i4 = i63;
            i5 = iCharAt6;
            i6 = i62;
            i7 = iCharAt9;
        }
        Unsafe unsafe = k;
        Object[] objArr2 = nn8Var.c;
        Class<?> cls = nn8Var.a.getClass();
        int i64 = i7 + i4;
        int i65 = iCharAt + iCharAt;
        int[] iArr2 = new int[iCharAt * 3];
        Object[] objArr3 = new Object[i65];
        int i66 = i64;
        int i67 = i7;
        int i68 = 0;
        int i69 = 0;
        while (i35 < length) {
            int i70 = i35 + 1;
            int iCharAt10 = str.charAt(i35);
            if (iCharAt10 >= i33) {
                int i71 = iCharAt10 & 8191;
                int i72 = i70;
                int i73 = 13;
                while (true) {
                    i31 = i72 + 1;
                    cCharAt12 = str.charAt(i72);
                    i16 = length;
                    if (cCharAt12 < 55296) {
                        break;
                    }
                    i71 |= (cCharAt12 & 8191) << i73;
                    i73 += 13;
                    i72 = i31;
                    length = i16;
                }
                iCharAt10 = i71 | (cCharAt12 << i73);
                i17 = i31;
            } else {
                i16 = length;
                i17 = i70;
            }
            int i74 = i17 + 1;
            int iCharAt11 = str.charAt(i17);
            Object[] objArr4 = objArr2;
            char c = 55296;
            if (iCharAt11 >= 55296) {
                int i75 = iCharAt11 & 8191;
                int i76 = 13;
                while (true) {
                    i30 = i74 + 1;
                    cCharAt11 = str.charAt(i74);
                    if (cCharAt11 < c) {
                        break;
                    }
                    i75 |= (cCharAt11 & 8191) << i76;
                    i76 += 13;
                    i74 = i30;
                    c = 55296;
                }
                iCharAt11 = i75 | (cCharAt11 << i76);
                i74 = i30;
            }
            if ((iCharAt11 & 1024) != 0) {
                iArr[i68] = i69;
                i68++;
            }
            int i77 = iCharAt11 & 255;
            int i78 = iCharAt10;
            int i79 = iCharAt11 & 2048;
            if (i77 >= 51) {
                int i80 = i74 + 1;
                int iCharAt12 = str.charAt(i74);
                char c2 = 55296;
                if (iCharAt12 >= 55296) {
                    int i81 = iCharAt12 & 8191;
                    int i82 = i80;
                    int i83 = 13;
                    while (true) {
                        i29 = i82 + 1;
                        cCharAt10 = str.charAt(i82);
                        if (cCharAt10 < c2) {
                            break;
                        }
                        i81 |= (cCharAt10 & 8191) << i83;
                        i83 += 13;
                        i82 = i29;
                        c2 = 55296;
                    }
                    iCharAt12 = i81 | (cCharAt10 << i83);
                    i24 = i29;
                } else {
                    i24 = i80;
                }
                int i84 = i24;
                int i85 = i77 - 51;
                int i86 = iCharAt12;
                if (i85 == 9 || i85 == 17) {
                    i25 = i6 + 1;
                    int i87 = i69 / 3;
                    objArr3[i87 + i87 + 1] = objArr4[i6];
                } else {
                    if (i85 != 12) {
                        i26 = i79;
                    } else if (nn8Var.a() == 1 || i79 != 0) {
                        i25 = i6 + 1;
                        int i88 = i69 / 3;
                        objArr3[i88 + i88 + 1] = objArr4[i6];
                    } else {
                        i26 = 0;
                    }
                    i27 = i86 + i86;
                    i79 = i26;
                    obj = objArr4[i27];
                    if (obj instanceof Field) {
                        fieldV2 = (Field) obj;
                    } else {
                        fieldV2 = v((String) obj, cls);
                        objArr4[i27] = fieldV2;
                    }
                    int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldV2);
                    i28 = i27 + 1;
                    obj2 = objArr4[i28];
                    if (obj2 instanceof Field) {
                        fieldV3 = (Field) obj2;
                    } else {
                        fieldV3 = v((String) obj2, cls);
                        objArr4[i28] = fieldV3;
                    }
                    i19 = i84;
                    i22 = iObjectFieldOffset3;
                    i18 = 55296;
                    objArr = objArr3;
                    i2 = i2;
                    cls = cls;
                    i21 = 0;
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldV3);
                }
                i6 = i25;
                i26 = i79;
                i27 = i86 + i86;
                i79 = i26;
                obj = objArr4[i27];
                if (obj instanceof Field) {
                    fieldV2 = (Field) obj;
                } else {
                    fieldV2 = v((String) obj, cls);
                    objArr4[i27] = fieldV2;
                }
                int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldV2);
                i28 = i27 + 1;
                obj2 = objArr4[i28];
                if (obj2 instanceof Field) {
                    fieldV3 = (Field) obj2;
                } else {
                    fieldV3 = v((String) obj2, cls);
                    objArr4[i28] = fieldV3;
                }
                i19 = i84;
                i22 = iObjectFieldOffset4;
                i18 = 55296;
                objArr = objArr3;
                i2 = i2;
                cls = cls;
                i21 = 0;
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldV3);
            } else {
                int i89 = i6 + 1;
                Field fieldV4 = v((String) objArr4[i6], cls);
                objArr = objArr3;
                if (i77 == 9 || i77 == 17) {
                    int i90 = i69 / 3;
                    objArr[i90 + i90 + 1] = fieldV4.getType();
                } else {
                    if (i77 != 27) {
                        if (i77 == 49) {
                            i6 += 2;
                            i23 = 1;
                        } else if (i77 == 12 || i77 == 30 || i77 == 44) {
                            i2 = i2;
                            if (nn8Var.a() == 1 || i79 != 0) {
                                i6 += 2;
                                int i91 = i69 / 3;
                                objArr[i91 + i91 + 1] = objArr4[i89];
                                cls = cls;
                            } else {
                                cls = cls;
                                i6 = i89;
                                i79 = 0;
                            }
                        } else if (i77 == 50) {
                            int i92 = i6 + 2;
                            i67++;
                            iArr[i67] = i69;
                            int i93 = i69 / 3;
                            int i94 = i93 + i93;
                            objArr[i94] = objArr4[i89];
                            if (i79 != 0) {
                                i6 += 3;
                                objArr[i94 + 1] = objArr4[i92];
                            } else {
                                i6 = i92;
                                i79 = 0;
                            }
                            i2 = i2;
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldV4);
                        iObjectFieldOffset2 = 1048575;
                        if ((iCharAt11 & 4096) != 0 || i77 > 17) {
                            i18 = 55296;
                            i19 = i74;
                            i20 = 0;
                        } else {
                            int i95 = i74 + 1;
                            int iCharAt13 = str.charAt(i74);
                            if (iCharAt13 >= 55296) {
                                int i96 = iCharAt13 & 8191;
                                int i97 = 13;
                                while (true) {
                                    i19 = i95 + 1;
                                    cCharAt9 = str.charAt(i95);
                                    if (cCharAt9 < 55296) {
                                        break;
                                    }
                                    i96 |= (cCharAt9 & 8191) << i97;
                                    i97 += 13;
                                    i95 = i19;
                                }
                                iCharAt13 = i96 | (cCharAt9 << i97);
                            } else {
                                i19 = i95;
                            }
                            int i98 = (iCharAt13 / 32) + i2 + i2;
                            Object obj3 = objArr4[i98];
                            if (obj3 instanceof Field) {
                                fieldV = (Field) obj3;
                            } else {
                                fieldV = v((String) obj3, cls);
                                objArr4[i98] = fieldV;
                            }
                            i20 = iCharAt13 % 32;
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldV);
                            i18 = 55296;
                        }
                        if (i77 >= 18 && i77 <= 49) {
                            iArr[i66] = iObjectFieldOffset;
                            i66++;
                        }
                        i21 = i20;
                        i22 = iObjectFieldOffset;
                    } else {
                        i23 = 1;
                        i6 += 2;
                    }
                    int i99 = i69 / 3;
                    objArr[i99 + i99 + i23] = objArr4[i89];
                    cls = cls;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldV4);
                    iObjectFieldOffset2 = 1048575;
                    if ((iCharAt11 & 4096) != 0) {
                        i18 = 55296;
                        i19 = i74;
                        i20 = 0;
                    } else {
                        i18 = 55296;
                        i19 = i74;
                        i20 = 0;
                    }
                    if (i77 >= 18) {
                        iArr[i66] = iObjectFieldOffset;
                        i66++;
                    }
                    i21 = i20;
                    i22 = iObjectFieldOffset;
                }
                cls = cls;
                i6 = i89;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldV4);
                iObjectFieldOffset2 = 1048575;
                if ((iCharAt11 & 4096) != 0) {
                    i18 = 55296;
                    i19 = i74;
                    i20 = 0;
                } else {
                    i18 = 55296;
                    i19 = i74;
                    i20 = 0;
                }
                if (i77 >= 18) {
                    iArr[i66] = iObjectFieldOffset;
                    i66++;
                }
                i21 = i20;
                i22 = iObjectFieldOffset;
            }
            int i100 = i79;
            int i101 = i69 + 1;
            iArr2[i69] = i78;
            int i102 = i69 + 2;
            String str2 = str;
            iArr2[i101] = ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | (i100 != 0 ? Integer.MIN_VALUE : 0) | (i77 << 20) | i22;
            i69 += 3;
            iArr2[i102] = (i21 << 20) | iObjectFieldOffset2;
            cls = cls;
            objArr2 = objArr4;
            i33 = i18;
            length = i16;
            objArr3 = objArr;
            i2 = i2;
            i35 = i19;
            str = str2;
        }
        return new gn8(iArr2, objArr3, i3, i5, nn8Var.a, iArr, i7, i64, xe4Var, yk4Var);
    }

    public static Field v(String str, Class cls) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException e) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String string = Arrays.toString(declaredFields);
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 11 + name.length() + 29 + String.valueOf(string).length());
            dr0.s(sb, "Field ", str, " for ", name);
            a66.h(bv0.j(sb, " not found. Known fields are ", string), e);
            return null;
        }
    }

    public final Object A(int i, Object obj) {
        pn8 pn8VarY = y(i);
        int iE = E(i) & 1048575;
        if (!o(i, obj)) {
            return pn8VarY.a();
        }
        Object object = k.getObject(obj, iE);
        if (j(object)) {
            return object;
        }
        bm8 bm8VarA = pn8VarY.a();
        if (object != null) {
            pn8VarY.c(bm8VarA, object);
        }
        return bm8VarA;
    }

    public final void B(Object obj, int i, Object obj2) {
        k.putObject(obj, E(i) & 1048575, obj2);
        p(i, obj);
    }

    public final Object C(int i, int i2, Object obj) {
        pn8 pn8VarY = y(i2);
        if (!q(i, i2, obj)) {
            return pn8VarY.a();
        }
        Object object = k.getObject(obj, E(i2) & 1048575);
        if (j(object)) {
            return object;
        }
        bm8 bm8VarA = pn8VarY.a();
        if (object != null) {
            pn8VarY.c(bm8VarA, object);
        }
        return bm8VarA;
    }

    public final void D(Object obj, int i, Object obj2, int i2) {
        k.putObject(obj, E(i2) & 1048575, obj2);
        lo8.g(this.a[i2 + 2] & 1048575, obj, i);
    }

    public final int E(int i) {
        return this.a[i + 1];
    }

    @Override // defpackage.pn8
    public final bm8 a() {
        return (bm8) ((bm8) this.e).n(4);
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00db */
    @Override // defpackage.pn8
    public final int b(bm8 bm8Var) {
        int i;
        long jDoubleToLongBits;
        int i2;
        int iFloatToIntBits;
        int i3;
        int i4;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i5 >= iArr.length) {
                return bm8Var.zzc.hashCode() + (i6 * 53);
            }
            int iE = E(i5);
            int i7 = 1048575 & iE;
            int iF = F(iE);
            int i8 = iArr[i5];
            long j2 = i7;
            int i9 = 1237;
            int iHashCode = 37;
            switch (iF) {
                case NotificationsService.SUCCESS_CODE /* 0 */:
                    i = i6 * 53;
                    jDoubleToLongBits = Double.doubleToLongBits(lo8.c.e1(j2, bm8Var));
                    Charset charset = jm8.a;
                    i6 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case NotificationsService.ERROR_CODE /* 1 */:
                    i2 = i6 * 53;
                    iFloatToIntBits = Float.floatToIntBits(lo8.c.c1(j2, bm8Var));
                    i6 = iFloatToIntBits + i2;
                    break;
                case 2:
                    i = i6 * 53;
                    jDoubleToLongBits = lo8.h(j2, bm8Var);
                    Charset charset2 = jm8.a;
                    i6 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 3:
                    i = i6 * 53;
                    jDoubleToLongBits = lo8.h(j2, bm8Var);
                    Charset charset3 = jm8.a;
                    i6 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 4:
                    i2 = i6 * 53;
                    iFloatToIntBits = lo8.f(j2, bm8Var);
                    i6 = iFloatToIntBits + i2;
                    break;
                case 5:
                    i = i6 * 53;
                    jDoubleToLongBits = lo8.h(j2, bm8Var);
                    Charset charset4 = jm8.a;
                    i6 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 6:
                    i2 = i6 * 53;
                    iFloatToIntBits = lo8.f(j2, bm8Var);
                    i6 = iFloatToIntBits + i2;
                    break;
                case 7:
                    i3 = i6 * 53;
                    boolean zA1 = lo8.c.a1(j2, bm8Var);
                    Charset charset5 = jm8.a;
                    if (zA1) {
                        i9 = 1231;
                    }
                    i6 = i9 + i3;
                    break;
                case 8:
                    i2 = i6 * 53;
                    iFloatToIntBits = ((String) lo8.j(j2, bm8Var)).hashCode();
                    i6 = iFloatToIntBits + i2;
                    break;
                case 9:
                    i4 = i6 * 53;
                    Object objJ = lo8.j(j2, bm8Var);
                    if (objJ != null) {
                        iHashCode = objJ.hashCode();
                    }
                    i6 = i4 + iHashCode;
                    break;
                case 10:
                    i2 = i6 * 53;
                    iFloatToIntBits = lo8.j(j2, bm8Var).hashCode();
                    i6 = iFloatToIntBits + i2;
                    break;
                case 11:
                    i2 = i6 * 53;
                    iFloatToIntBits = lo8.f(j2, bm8Var);
                    i6 = iFloatToIntBits + i2;
                    break;
                case 12:
                    i2 = i6 * 53;
                    iFloatToIntBits = lo8.f(j2, bm8Var);
                    i6 = iFloatToIntBits + i2;
                    break;
                case 13:
                    i2 = i6 * 53;
                    iFloatToIntBits = lo8.f(j2, bm8Var);
                    i6 = iFloatToIntBits + i2;
                    break;
                case 14:
                    i = i6 * 53;
                    jDoubleToLongBits = lo8.h(j2, bm8Var);
                    Charset charset6 = jm8.a;
                    i6 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 15:
                    i2 = i6 * 53;
                    iFloatToIntBits = lo8.f(j2, bm8Var);
                    i6 = iFloatToIntBits + i2;
                    break;
                case 16:
                    i = i6 * 53;
                    jDoubleToLongBits = lo8.h(j2, bm8Var);
                    Charset charset7 = jm8.a;
                    i6 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 17:
                    i4 = i6 * 53;
                    Object objJ2 = lo8.j(j2, bm8Var);
                    if (objJ2 != null) {
                        iHashCode = objJ2.hashCode();
                    }
                    i6 = i4 + iHashCode;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i2 = i6 * 53;
                    iFloatToIntBits = lo8.j(j2, bm8Var).hashCode();
                    i6 = iFloatToIntBits + i2;
                    break;
                case 50:
                    i2 = i6 * 53;
                    iFloatToIntBits = lo8.j(j2, bm8Var).hashCode();
                    i6 = iFloatToIntBits + i2;
                    break;
                case 51:
                    if (q(i8, i5, bm8Var)) {
                        i = i6 * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(((Double) lo8.j(j2, bm8Var)).doubleValue());
                        Charset charset8 = jm8.a;
                        i6 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 52:
                    if (q(i8, i5, bm8Var)) {
                        i2 = i6 * 53;
                        iFloatToIntBits = Float.floatToIntBits(((Float) lo8.j(j2, bm8Var)).floatValue());
                        i6 = iFloatToIntBits + i2;
                    }
                    break;
                case 53:
                    if (q(i8, i5, bm8Var)) {
                        i = i6 * 53;
                        jDoubleToLongBits = l(j2, bm8Var);
                        Charset charset9 = jm8.a;
                        i6 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 54:
                    if (q(i8, i5, bm8Var)) {
                        i = i6 * 53;
                        jDoubleToLongBits = l(j2, bm8Var);
                        Charset charset10 = jm8.a;
                        i6 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 55:
                    if (q(i8, i5, bm8Var)) {
                        i2 = i6 * 53;
                        iFloatToIntBits = k(j2, bm8Var);
                        i6 = iFloatToIntBits + i2;
                    }
                    break;
                case 56:
                    if (q(i8, i5, bm8Var)) {
                        i = i6 * 53;
                        jDoubleToLongBits = l(j2, bm8Var);
                        Charset charset11 = jm8.a;
                        i6 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 57:
                    if (q(i8, i5, bm8Var)) {
                        i2 = i6 * 53;
                        iFloatToIntBits = k(j2, bm8Var);
                        i6 = iFloatToIntBits + i2;
                    }
                    break;
                case 58:
                    if (q(i8, i5, bm8Var)) {
                        i3 = i6 * 53;
                        boolean zBooleanValue = ((Boolean) lo8.j(j2, bm8Var)).booleanValue();
                        Charset charset12 = jm8.a;
                        if (zBooleanValue) {
                            i9 = 1231;
                        }
                        i6 = i9 + i3;
                    }
                    break;
                case 59:
                    if (q(i8, i5, bm8Var)) {
                        i2 = i6 * 53;
                        iFloatToIntBits = ((String) lo8.j(j2, bm8Var)).hashCode();
                        i6 = iFloatToIntBits + i2;
                    }
                    break;
                case 60:
                    if (q(i8, i5, bm8Var)) {
                        i2 = i6 * 53;
                        iFloatToIntBits = lo8.j(j2, bm8Var).hashCode();
                        i6 = iFloatToIntBits + i2;
                    }
                    break;
                case 61:
                    if (q(i8, i5, bm8Var)) {
                        i2 = i6 * 53;
                        iFloatToIntBits = lo8.j(j2, bm8Var).hashCode();
                        i6 = iFloatToIntBits + i2;
                    }
                    break;
                case 62:
                    if (q(i8, i5, bm8Var)) {
                        i2 = i6 * 53;
                        iFloatToIntBits = k(j2, bm8Var);
                        i6 = iFloatToIntBits + i2;
                    }
                    break;
                case 63:
                    if (q(i8, i5, bm8Var)) {
                        i2 = i6 * 53;
                        iFloatToIntBits = k(j2, bm8Var);
                        i6 = iFloatToIntBits + i2;
                    }
                    break;
                case 64:
                    if (q(i8, i5, bm8Var)) {
                        i2 = i6 * 53;
                        iFloatToIntBits = k(j2, bm8Var);
                        i6 = iFloatToIntBits + i2;
                    }
                    break;
                case 65:
                    if (q(i8, i5, bm8Var)) {
                        i = i6 * 53;
                        jDoubleToLongBits = l(j2, bm8Var);
                        Charset charset13 = jm8.a;
                        i6 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 66:
                    if (q(i8, i5, bm8Var)) {
                        i2 = i6 * 53;
                        iFloatToIntBits = k(j2, bm8Var);
                        i6 = iFloatToIntBits + i2;
                    }
                    break;
                case 67:
                    if (q(i8, i5, bm8Var)) {
                        i = i6 * 53;
                        jDoubleToLongBits = l(j2, bm8Var);
                        Charset charset14 = jm8.a;
                        i6 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 68:
                    if (q(i8, i5, bm8Var)) {
                        i2 = i6 * 53;
                        iFloatToIntBits = lo8.j(j2, bm8Var).hashCode();
                        i6 = iFloatToIntBits + i2;
                    }
                    break;
            }
            i5 += 3;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:9:0x0022 */
    @Override // defpackage.pn8
    public final void c(Object obj, Object obj2) {
        Object obj3;
        if (!j(obj)) {
            p70.s("Mutating immutable message: ".concat(String.valueOf(obj)));
            return;
        }
        obj2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i >= iArr.length) {
                rn8.b(obj, obj2);
                return;
            }
            int iE = E(i);
            int i2 = iE & 1048575;
            int iF = F(iE);
            int i3 = iArr[i];
            long j2 = i2;
            switch (iF) {
                case NotificationsService.SUCCESS_CODE /* 0 */:
                    if (!o(i, obj2)) {
                        obj3 = obj;
                    } else {
                        ko8 ko8Var = lo8.c;
                        obj3 = obj;
                        ko8Var.g1(obj3, j2, ko8Var.e1(j2, obj2));
                        p(i, obj3);
                    }
                    break;
                case NotificationsService.ERROR_CODE /* 1 */:
                    if (o(i, obj2)) {
                        ko8 ko8Var2 = lo8.c;
                        ko8Var2.d1(obj, j2, ko8Var2.c1(j2, obj2));
                        p(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 2:
                    if (o(i, obj2)) {
                        lo8.i(j2, lo8.h(j2, obj2), obj);
                        p(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 3:
                    if (o(i, obj2)) {
                        lo8.i(j2, lo8.h(j2, obj2), obj);
                        p(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 4:
                    if (o(i, obj2)) {
                        lo8.g(j2, obj, lo8.f(j2, obj2));
                        p(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 5:
                    if (o(i, obj2)) {
                        lo8.i(j2, lo8.h(j2, obj2), obj);
                        p(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 6:
                    if (o(i, obj2)) {
                        lo8.g(j2, obj, lo8.f(j2, obj2));
                        p(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 7:
                    if (o(i, obj2)) {
                        ko8 ko8Var3 = lo8.c;
                        ko8Var3.b1(obj, j2, ko8Var3.a1(j2, obj2));
                        p(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 8:
                    if (o(i, obj2)) {
                        lo8.k(j2, obj, lo8.j(j2, obj2));
                        p(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 9:
                    w(obj, i, obj2);
                    obj3 = obj;
                    break;
                case 10:
                    if (o(i, obj2)) {
                        lo8.k(j2, obj, lo8.j(j2, obj2));
                        p(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 11:
                    if (o(i, obj2)) {
                        lo8.g(j2, obj, lo8.f(j2, obj2));
                        p(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 12:
                    if (o(i, obj2)) {
                        lo8.g(j2, obj, lo8.f(j2, obj2));
                        p(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 13:
                    if (o(i, obj2)) {
                        lo8.g(j2, obj, lo8.f(j2, obj2));
                        p(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 14:
                    if (o(i, obj2)) {
                        lo8.i(j2, lo8.h(j2, obj2), obj);
                        p(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 15:
                    if (o(i, obj2)) {
                        lo8.g(j2, obj, lo8.f(j2, obj2));
                        p(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 16:
                    if (o(i, obj2)) {
                        lo8.i(j2, lo8.h(j2, obj2), obj);
                        p(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 17:
                    w(obj, i, obj2);
                    obj3 = obj;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    im8 im8VarO0 = (im8) lo8.j(j2, obj);
                    im8 im8Var = (im8) lo8.j(j2, obj2);
                    int size = im8VarO0.size();
                    int size2 = im8Var.size();
                    if (size > 0 && size2 > 0) {
                        if (!((wk8) im8VarO0).x) {
                            im8VarO0 = im8VarO0.o0(size2 + size);
                        }
                        im8VarO0.addAll(im8Var);
                    }
                    if (size > 0) {
                        im8Var = im8VarO0;
                    }
                    lo8.k(j2, obj, im8Var);
                    obj3 = obj;
                    break;
                case 50:
                    xe4 xe4Var = rn8.a;
                    lo8.k(j2, obj, ta4.k(lo8.j(j2, obj), lo8.j(j2, obj2)));
                    obj3 = obj;
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (q(i3, i, obj2)) {
                        lo8.k(j2, obj, lo8.j(j2, obj2));
                        lo8.g(iArr[i + 2] & 1048575, obj, i3);
                    }
                    obj3 = obj;
                    break;
                case 60:
                    x(obj, i, obj2);
                    obj3 = obj;
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (q(i3, i, obj2)) {
                        lo8.k(j2, obj, lo8.j(j2, obj2));
                        lo8.g(iArr[i + 2] & 1048575, obj, i3);
                    }
                    obj3 = obj;
                    break;
                case 68:
                    x(obj, i, obj2);
                    obj3 = obj;
                    break;
                default:
                    obj3 = obj;
                    break;
            }
            i += 3;
            obj = obj3;
        }
    }

    @Override // defpackage.pn8
    public final boolean d(bm8 bm8Var, bm8 bm8Var2) {
        boolean zA;
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i < iArr.length) {
                int iE = E(i);
                long j2 = iE & 1048575;
                switch (F(iE)) {
                    case NotificationsService.SUCCESS_CODE /* 0 */:
                        if (m(bm8Var, bm8Var2, i)) {
                            ko8 ko8Var = lo8.c;
                            if (Double.doubleToLongBits(ko8Var.e1(j2, bm8Var)) == Double.doubleToLongBits(ko8Var.e1(j2, bm8Var2))) {
                                continue;
                                i += 3;
                            }
                        }
                        break;
                    case NotificationsService.ERROR_CODE /* 1 */:
                        if (m(bm8Var, bm8Var2, i)) {
                            ko8 ko8Var2 = lo8.c;
                            if (Float.floatToIntBits(ko8Var2.c1(j2, bm8Var)) == Float.floatToIntBits(ko8Var2.c1(j2, bm8Var2))) {
                                continue;
                                i += 3;
                            }
                        }
                        break;
                    case 2:
                        if (m(bm8Var, bm8Var2, i) && lo8.h(j2, bm8Var) == lo8.h(j2, bm8Var2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 3:
                        if (m(bm8Var, bm8Var2, i) && lo8.h(j2, bm8Var) == lo8.h(j2, bm8Var2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 4:
                        if (m(bm8Var, bm8Var2, i) && lo8.f(j2, bm8Var) == lo8.f(j2, bm8Var2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 5:
                        if (m(bm8Var, bm8Var2, i) && lo8.h(j2, bm8Var) == lo8.h(j2, bm8Var2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 6:
                        if (m(bm8Var, bm8Var2, i) && lo8.f(j2, bm8Var) == lo8.f(j2, bm8Var2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 7:
                        if (m(bm8Var, bm8Var2, i)) {
                            ko8 ko8Var3 = lo8.c;
                            if (ko8Var3.a1(j2, bm8Var) == ko8Var3.a1(j2, bm8Var2)) {
                                continue;
                                i += 3;
                            }
                        }
                        break;
                    case 8:
                        if (m(bm8Var, bm8Var2, i) && rn8.a(lo8.j(j2, bm8Var), lo8.j(j2, bm8Var2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 9:
                        if (m(bm8Var, bm8Var2, i) && rn8.a(lo8.j(j2, bm8Var), lo8.j(j2, bm8Var2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 10:
                        if (m(bm8Var, bm8Var2, i) && rn8.a(lo8.j(j2, bm8Var), lo8.j(j2, bm8Var2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 11:
                        if (m(bm8Var, bm8Var2, i) && lo8.f(j2, bm8Var) == lo8.f(j2, bm8Var2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 12:
                        if (m(bm8Var, bm8Var2, i) && lo8.f(j2, bm8Var) == lo8.f(j2, bm8Var2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 13:
                        if (m(bm8Var, bm8Var2, i) && lo8.f(j2, bm8Var) == lo8.f(j2, bm8Var2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 14:
                        if (m(bm8Var, bm8Var2, i) && lo8.h(j2, bm8Var) == lo8.h(j2, bm8Var2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 15:
                        if (m(bm8Var, bm8Var2, i) && lo8.f(j2, bm8Var) == lo8.f(j2, bm8Var2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 16:
                        if (m(bm8Var, bm8Var2, i) && lo8.h(j2, bm8Var) == lo8.h(j2, bm8Var2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 17:
                        if (m(bm8Var, bm8Var2, i) && rn8.a(lo8.j(j2, bm8Var), lo8.j(j2, bm8Var2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                    case 32:
                    case 33:
                    case 34:
                    case 35:
                    case 36:
                    case 37:
                    case 38:
                    case 39:
                    case 40:
                    case 41:
                    case 42:
                    case 43:
                    case 44:
                    case 45:
                    case 46:
                    case 47:
                    case 48:
                    case 49:
                        zA = rn8.a(lo8.j(j2, bm8Var), lo8.j(j2, bm8Var2));
                        break;
                    case 50:
                        zA = rn8.a(lo8.j(j2, bm8Var), lo8.j(j2, bm8Var2));
                        break;
                    case 51:
                    case 52:
                    case 53:
                    case 54:
                    case 55:
                    case 56:
                    case 57:
                    case 58:
                    case 59:
                    case 60:
                    case 61:
                    case 62:
                    case 63:
                    case 64:
                    case 65:
                    case 66:
                    case 67:
                    case 68:
                        long j3 = iArr[i + 2] & 1048575;
                        if (lo8.f(j3, bm8Var) == lo8.f(j3, bm8Var2) && rn8.a(lo8.j(j2, bm8Var), lo8.j(j2, bm8Var2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    default:
                        continue;
                        i += 3;
                        break;
                }
                if (zA) {
                    i += 3;
                }
            } else if (bm8Var.zzc.equals(bm8Var2.zzc)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.pn8
    public final void e(Object obj, jv6 jv6Var) throws jl8 {
        int i;
        Unsafe unsafe = k;
        int i2 = 1048575;
        int i3 = 0;
        int i4 = 0;
        int i5 = 1048575;
        while (true) {
            int[] iArr = this.a;
            if (i3 >= iArr.length) {
                ((bm8) obj).zzc.b(jv6Var);
                return;
            }
            int iE = E(i3);
            int iF = F(iE);
            int i6 = iArr[i3];
            if (iF <= 17) {
                int i7 = iArr[i3 + 2];
                int i8 = i7 & i2;
                if (i8 != i5) {
                    i4 = i8 == i2 ? 0 : unsafe.getInt(obj, i8);
                    i5 = i8;
                }
                i = 1 << (i7 >>> 20);
            } else {
                i = 0;
            }
            long j2 = iE & i2;
            switch (iF) {
                case NotificationsService.SUCCESS_CODE /* 0 */:
                    if (n(obj, i3, i5, i4, i)) {
                        ((hl8) jv6Var.x).h(i6, Double.doubleToRawLongBits(lo8.c.e1(j2, obj)));
                    }
                    break;
                case NotificationsService.ERROR_CODE /* 1 */:
                    if (n(obj, i3, i5, i4, i)) {
                        ((hl8) jv6Var.x).f(i6, Float.floatToRawIntBits(lo8.c.c1(j2, obj)));
                    }
                    break;
                case 2:
                    if (n(obj, i3, i5, i4, i)) {
                        ((hl8) jv6Var.x).g(i6, unsafe.getLong(obj, j2));
                    }
                    break;
                case 3:
                    if (n(obj, i3, i5, i4, i)) {
                        ((hl8) jv6Var.x).g(i6, unsafe.getLong(obj, j2));
                    }
                    break;
                case 4:
                    if (n(obj, i3, i5, i4, i)) {
                        ((hl8) jv6Var.x).d(i6, unsafe.getInt(obj, j2));
                    }
                    break;
                case 5:
                    if (n(obj, i3, i5, i4, i)) {
                        ((hl8) jv6Var.x).h(i6, unsafe.getLong(obj, j2));
                    }
                    break;
                case 6:
                    if (n(obj, i3, i5, i4, i)) {
                        ((hl8) jv6Var.x).f(i6, unsafe.getInt(obj, j2));
                    }
                    break;
                case 7:
                    if (n(obj, i3, i5, i4, i)) {
                        boolean zA1 = lo8.c.a1(j2, obj);
                        hl8 hl8Var = (hl8) jv6Var.x;
                        hl8Var.l(i6 << 3);
                        hl8Var.j(zA1 ? (byte) 1 : (byte) 0);
                    }
                    break;
                case 8:
                    if (n(obj, i3, i5, i4, i)) {
                        Object object = unsafe.getObject(obj, j2);
                        if (object instanceof String) {
                            hl8 hl8Var2 = (hl8) jv6Var.x;
                            hl8Var2.l((i6 << 3) | 2);
                            hl8Var2.q((String) object);
                        } else {
                            hl8 hl8Var3 = (hl8) jv6Var.x;
                            hl8Var3.l((i6 << 3) | 2);
                            hl8Var3.i((el8) object);
                        }
                    }
                    break;
                case 9:
                    if (n(obj, i3, i5, i4, i)) {
                        jv6Var.j(i6, unsafe.getObject(obj, j2), y(i3));
                    }
                    break;
                case 10:
                    if (n(obj, i3, i5, i4, i)) {
                        el8 el8Var = (el8) unsafe.getObject(obj, j2);
                        hl8 hl8Var4 = (hl8) jv6Var.x;
                        hl8Var4.l((i6 << 3) | 2);
                        hl8Var4.i(el8Var);
                    }
                    break;
                case 11:
                    if (n(obj, i3, i5, i4, i)) {
                        ((hl8) jv6Var.x).e(i6, unsafe.getInt(obj, j2));
                    }
                    break;
                case 12:
                    if (n(obj, i3, i5, i4, i)) {
                        ((hl8) jv6Var.x).d(i6, unsafe.getInt(obj, j2));
                    }
                    break;
                case 13:
                    if (n(obj, i3, i5, i4, i)) {
                        ((hl8) jv6Var.x).f(i6, unsafe.getInt(obj, j2));
                    }
                    break;
                case 14:
                    if (n(obj, i3, i5, i4, i)) {
                        ((hl8) jv6Var.x).h(i6, unsafe.getLong(obj, j2));
                    }
                    break;
                case 15:
                    if (n(obj, i3, i5, i4, i)) {
                        int i9 = unsafe.getInt(obj, j2);
                        ((hl8) jv6Var.x).e(i6, (i9 >> 31) ^ (i9 + i9));
                    }
                    break;
                case 16:
                    if (n(obj, i3, i5, i4, i)) {
                        long j3 = unsafe.getLong(obj, j2);
                        ((hl8) jv6Var.x).g(i6, (j3 >> 63) ^ (j3 + j3));
                    }
                    break;
                case 17:
                    if (n(obj, i3, i5, i4, i)) {
                        jv6Var.k(i6, unsafe.getObject(obj, j2), y(i3));
                    }
                    break;
                case 18:
                    rn8.c(iArr[i3], (List) unsafe.getObject(obj, j2), jv6Var, false);
                    break;
                case 19:
                    rn8.d(iArr[i3], (List) unsafe.getObject(obj, j2), jv6Var, false);
                    break;
                case 20:
                    rn8.e(iArr[i3], (List) unsafe.getObject(obj, j2), jv6Var, false);
                    break;
                case 21:
                    rn8.f(iArr[i3], (List) unsafe.getObject(obj, j2), jv6Var, false);
                    break;
                case 22:
                    rn8.j(iArr[i3], (List) unsafe.getObject(obj, j2), jv6Var, false);
                    break;
                case 23:
                    rn8.h(iArr[i3], (List) unsafe.getObject(obj, j2), jv6Var, false);
                    break;
                case 24:
                    rn8.m(iArr[i3], (List) unsafe.getObject(obj, j2), jv6Var, false);
                    break;
                case 25:
                    rn8.p(iArr[i3], (List) unsafe.getObject(obj, j2), jv6Var, false);
                    break;
                case 26:
                    int i10 = iArr[i3];
                    List list = (List) unsafe.getObject(obj, j2);
                    xe4 xe4Var = rn8.a;
                    if (list != null && !list.isEmpty()) {
                        jv6Var.getClass();
                        for (int i11 = 0; i11 < list.size(); i11++) {
                            hl8 hl8Var5 = (hl8) jv6Var.x;
                            String str = (String) list.get(i11);
                            hl8Var5.l((i10 << 3) | 2);
                            hl8Var5.q(str);
                        }
                    }
                    break;
                case 27:
                    int i12 = iArr[i3];
                    List list2 = (List) unsafe.getObject(obj, j2);
                    pn8 pn8VarY = y(i3);
                    xe4 xe4Var2 = rn8.a;
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i13 = 0; i13 < list2.size(); i13++) {
                            jv6Var.j(i12, list2.get(i13), pn8VarY);
                        }
                    }
                    break;
                case 28:
                    int i14 = iArr[i3];
                    List list3 = (List) unsafe.getObject(obj, j2);
                    xe4 xe4Var3 = rn8.a;
                    if (list3 != null && !list3.isEmpty()) {
                        jv6Var.getClass();
                        for (int i15 = 0; i15 < list3.size(); i15++) {
                            hl8 hl8Var6 = (hl8) jv6Var.x;
                            el8 el8Var2 = (el8) list3.get(i15);
                            hl8Var6.l((i14 << 3) | 2);
                            hl8Var6.i(el8Var2);
                        }
                    }
                    break;
                case 29:
                    rn8.k(iArr[i3], (List) unsafe.getObject(obj, j2), jv6Var, false);
                    break;
                case 30:
                    rn8.o(iArr[i3], (List) unsafe.getObject(obj, j2), jv6Var, false);
                    break;
                case 31:
                    rn8.n(iArr[i3], (List) unsafe.getObject(obj, j2), jv6Var, false);
                    break;
                case 32:
                    rn8.i(iArr[i3], (List) unsafe.getObject(obj, j2), jv6Var, false);
                    break;
                case 33:
                    rn8.l(iArr[i3], (List) unsafe.getObject(obj, j2), jv6Var, false);
                    break;
                case 34:
                    rn8.g(iArr[i3], (List) unsafe.getObject(obj, j2), jv6Var, false);
                    break;
                case 35:
                    rn8.c(iArr[i3], (List) unsafe.getObject(obj, j2), jv6Var, true);
                    break;
                case 36:
                    rn8.d(iArr[i3], (List) unsafe.getObject(obj, j2), jv6Var, true);
                    break;
                case 37:
                    rn8.e(iArr[i3], (List) unsafe.getObject(obj, j2), jv6Var, true);
                    break;
                case 38:
                    rn8.f(iArr[i3], (List) unsafe.getObject(obj, j2), jv6Var, true);
                    break;
                case 39:
                    rn8.j(iArr[i3], (List) unsafe.getObject(obj, j2), jv6Var, true);
                    break;
                case 40:
                    rn8.h(iArr[i3], (List) unsafe.getObject(obj, j2), jv6Var, true);
                    break;
                case 41:
                    rn8.m(iArr[i3], (List) unsafe.getObject(obj, j2), jv6Var, true);
                    break;
                case 42:
                    rn8.p(iArr[i3], (List) unsafe.getObject(obj, j2), jv6Var, true);
                    break;
                case 43:
                    rn8.k(iArr[i3], (List) unsafe.getObject(obj, j2), jv6Var, true);
                    break;
                case 44:
                    rn8.o(iArr[i3], (List) unsafe.getObject(obj, j2), jv6Var, true);
                    break;
                case 45:
                    rn8.n(iArr[i3], (List) unsafe.getObject(obj, j2), jv6Var, true);
                    break;
                case 46:
                    rn8.i(iArr[i3], (List) unsafe.getObject(obj, j2), jv6Var, true);
                    break;
                case 47:
                    rn8.l(iArr[i3], (List) unsafe.getObject(obj, j2), jv6Var, true);
                    break;
                case 48:
                    rn8.g(iArr[i3], (List) unsafe.getObject(obj, j2), jv6Var, true);
                    break;
                case 49:
                    int i16 = iArr[i3];
                    List list4 = (List) unsafe.getObject(obj, j2);
                    pn8 pn8VarY2 = y(i3);
                    xe4 xe4Var4 = rn8.a;
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i17 = 0; i17 < list4.size(); i17++) {
                            jv6Var.k(i16, list4.get(i17), pn8VarY2);
                        }
                    }
                    break;
                case 50:
                    Object object2 = unsafe.getObject(obj, j2);
                    if (object2 != null) {
                        int i18 = i3 / 3;
                        b57 b57Var = ((xm8) this.b[i18 + i18]).a;
                        jv6Var.getClass();
                        for (Map.Entry entry : ((ym8) object2).entrySet()) {
                            hl8 hl8Var7 = (hl8) jv6Var.x;
                            hl8Var7.c(i6, 2);
                            hl8Var7.l(xm8.b(b57Var, entry.getKey(), entry.getValue()));
                            xm8.a(hl8Var7, b57Var, entry.getKey(), entry.getValue());
                        }
                    }
                    break;
                case 51:
                    if (q(i6, i3, obj)) {
                        ((hl8) jv6Var.x).h(i6, Double.doubleToRawLongBits(((Double) lo8.j(j2, obj)).doubleValue()));
                    }
                    break;
                case 52:
                    if (q(i6, i3, obj)) {
                        ((hl8) jv6Var.x).f(i6, Float.floatToRawIntBits(((Float) lo8.j(j2, obj)).floatValue()));
                    }
                    break;
                case 53:
                    if (q(i6, i3, obj)) {
                        ((hl8) jv6Var.x).g(i6, l(j2, obj));
                    }
                    break;
                case 54:
                    if (q(i6, i3, obj)) {
                        ((hl8) jv6Var.x).g(i6, l(j2, obj));
                    }
                    break;
                case 55:
                    if (q(i6, i3, obj)) {
                        ((hl8) jv6Var.x).d(i6, k(j2, obj));
                    }
                    break;
                case 56:
                    if (q(i6, i3, obj)) {
                        ((hl8) jv6Var.x).h(i6, l(j2, obj));
                    }
                    break;
                case 57:
                    if (q(i6, i3, obj)) {
                        ((hl8) jv6Var.x).f(i6, k(j2, obj));
                    }
                    break;
                case 58:
                    if (q(i6, i3, obj)) {
                        boolean zBooleanValue = ((Boolean) lo8.j(j2, obj)).booleanValue();
                        hl8 hl8Var8 = (hl8) jv6Var.x;
                        hl8Var8.l(i6 << 3);
                        hl8Var8.j(zBooleanValue ? (byte) 1 : (byte) 0);
                    }
                    break;
                case 59:
                    if (q(i6, i3, obj)) {
                        Object object3 = unsafe.getObject(obj, j2);
                        if (object3 instanceof String) {
                            hl8 hl8Var9 = (hl8) jv6Var.x;
                            hl8Var9.l((i6 << 3) | 2);
                            hl8Var9.q((String) object3);
                        } else {
                            hl8 hl8Var10 = (hl8) jv6Var.x;
                            hl8Var10.l((i6 << 3) | 2);
                            hl8Var10.i((el8) object3);
                        }
                    }
                    break;
                case 60:
                    if (q(i6, i3, obj)) {
                        jv6Var.j(i6, unsafe.getObject(obj, j2), y(i3));
                    }
                    break;
                case 61:
                    if (q(i6, i3, obj)) {
                        el8 el8Var3 = (el8) unsafe.getObject(obj, j2);
                        hl8 hl8Var11 = (hl8) jv6Var.x;
                        hl8Var11.l((i6 << 3) | 2);
                        hl8Var11.i(el8Var3);
                    }
                    break;
                case 62:
                    if (q(i6, i3, obj)) {
                        ((hl8) jv6Var.x).e(i6, k(j2, obj));
                    }
                    break;
                case 63:
                    if (q(i6, i3, obj)) {
                        ((hl8) jv6Var.x).d(i6, k(j2, obj));
                    }
                    break;
                case 64:
                    if (q(i6, i3, obj)) {
                        ((hl8) jv6Var.x).f(i6, k(j2, obj));
                    }
                    break;
                case 65:
                    if (q(i6, i3, obj)) {
                        ((hl8) jv6Var.x).h(i6, l(j2, obj));
                    }
                    break;
                case 66:
                    if (q(i6, i3, obj)) {
                        int iK = k(j2, obj);
                        ((hl8) jv6Var.x).e(i6, (iK >> 31) ^ (iK + iK));
                    }
                    break;
                case 67:
                    if (q(i6, i3, obj)) {
                        long jL = l(j2, obj);
                        ((hl8) jv6Var.x).g(i6, (jL >> 63) ^ (jL + jL));
                    }
                    break;
                case 68:
                    if (q(i6, i3, obj)) {
                        jv6Var.k(i6, unsafe.getObject(obj, j2), y(i3));
                    }
                    break;
            }
            i3 += 3;
            i2 = 1048575;
        }
    }

    @Override // defpackage.pn8
    public final boolean f(Object obj) {
        int i;
        int i2;
        int i3 = 0;
        int i4 = 0;
        int i5 = 1048575;
        while (i4 < this.g) {
            int i6 = this.f[i4];
            int[] iArr = this.a;
            int i7 = iArr[i6];
            int iE = E(i6);
            int i8 = iArr[i6 + 2];
            int i9 = i8 & 1048575;
            int i10 = 1 << (i8 >>> 20);
            if (i9 != i5) {
                if (i9 != 1048575) {
                    i3 = k.getInt(obj, i9);
                }
                i2 = i3;
                i = i9;
            } else {
                int i11 = i3;
                i = i5;
                i2 = i11;
            }
            if ((268435456 & iE) == 0 || n(obj, i6, i, i2, i10)) {
                int iF = F(iE);
                if (iF != 9 && iF != 17) {
                    if (iF != 27) {
                        if (iF == 60 || iF == 68) {
                            if (!q(i7, i6, obj) || y(i6).f(lo8.j(iE & 1048575, obj))) {
                                i4++;
                                i5 = i;
                                i3 = i2;
                            }
                        } else if (iF != 49) {
                            if (iF != 50) {
                                continue;
                            } else {
                                ym8 ym8Var = (ym8) lo8.j(iE & 1048575, obj);
                                if (ym8Var.isEmpty()) {
                                    continue;
                                } else {
                                    int i12 = i6 / 3;
                                    if (((ro8) ((xm8) this.b[i12 + i12]).a.y).x == to8.F) {
                                        pn8 pn8VarA = null;
                                        for (Object obj2 : ym8Var.values()) {
                                            if (pn8VarA == null) {
                                                pn8VarA = ln8.c.a(obj2.getClass());
                                            }
                                            if (!pn8VarA.f(obj2)) {
                                            }
                                        }
                                    } else {
                                        continue;
                                    }
                                }
                            }
                            i4++;
                            i5 = i;
                            i3 = i2;
                        }
                    }
                    List list = (List) lo8.j(iE & 1048575, obj);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        pn8 pn8VarY = y(i6);
                        for (int i13 = 0; i13 < list.size(); i13++) {
                            if (pn8VarY.f(list.get(i13))) {
                            }
                        }
                    }
                    i4++;
                    i5 = i;
                    i3 = i2;
                } else if (!n(obj, i6, i, i2, i10) || y(i6).f(lo8.j(iE & 1048575, obj))) {
                    i4++;
                    i5 = i;
                    i3 = i2;
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0071 */
    /* JADX WARN: Code duplicated, block: B:30:0x0077 */
    /* JADX WARN: Code duplicated, block: B:44:0x0084 */
    @Override // defpackage.pn8
    public final void g(Object obj) {
        if (!j(obj)) {
            return;
        }
        if (obj instanceof bm8) {
            bm8 bm8Var = (bm8) obj;
            bm8Var.i();
            ((uk8) bm8Var).zza = 0;
            bm8Var.f();
        }
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i >= iArr.length) {
                this.i.getClass();
                co8 co8Var = ((bm8) obj).zzc;
                if (co8Var.e) {
                    co8Var.e = false;
                    return;
                }
                return;
            }
            int iE = E(i);
            int i2 = 1048575 & iE;
            int iF = F(iE);
            long j2 = i2;
            if (iF != 9) {
                if (iF != 60 && iF != 68) {
                    switch (iF) {
                        case 17:
                            if (o(i, obj)) {
                                y(i).g(k.getObject(obj, j2));
                            }
                            break;
                        case 18:
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                        case 40:
                        case 41:
                        case 42:
                        case 43:
                        case 44:
                        case 45:
                        case 46:
                        case 47:
                        case 48:
                        case 49:
                            wk8 wk8Var = (wk8) ((im8) lo8.j(j2, obj));
                            if (wk8Var.x) {
                                wk8Var.x = false;
                            }
                            break;
                        case 50:
                            Unsafe unsafe = k;
                            Object object = unsafe.getObject(obj, j2);
                            if (object != null) {
                                ((ym8) object).x = false;
                                unsafe.putObject(obj, j2, object);
                            }
                            break;
                    }
                } else if (q(iArr[i], i, obj)) {
                    y(i).g(k.getObject(obj, j2));
                }
            } else if (o(i, obj)) {
                y(i).g(k.getObject(obj, j2));
            }
            i += 3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:186:0x0491 */
    /* JADX WARN: Code duplicated, block: B:218:0x057f */
    /* JADX WARN: Code duplicated, block: B:221:0x058d */
    /* JADX WARN: Code duplicated, block: B:35:0x00ad */
    /* JADX WARN: Code duplicated, block: B:38:0x00bb */
    /* JADX WARN: Code duplicated, block: B:85:0x01d5 */
    @Override // defpackage.pn8
    public final int h(uk8 uk8Var) {
        int i;
        int iR;
        int iA;
        int iR2;
        int iC;
        int iR3;
        int iB;
        int i2;
        int iR4;
        int iY;
        int i3;
        int iB2;
        int iR5;
        int size;
        int iR6;
        int iR7;
        int iR8;
        int iR9;
        int size2;
        int iR10;
        int iB3;
        int iR11;
        int iA2;
        int iR12;
        int iC2;
        int iK;
        int iR13;
        Unsafe unsafe = k;
        int i4 = 1048575;
        int i5 = 1048575;
        int i6 = 0;
        int i7 = 0;
        int iO = 0;
        while (true) {
            int[] iArr = this.a;
            if (i6 >= iArr.length) {
                return ((bm8) uk8Var).zzc.c() + iO;
            }
            int iE = E(i6);
            int iF = F(iE);
            int i8 = iArr[i6];
            int i9 = iArr[i6 + 2];
            int i10 = i9 & i4;
            if (iF <= 17) {
                if (i10 != i5) {
                    i7 = i10 == i4 ? 0 : unsafe.getInt(uk8Var, i10);
                    i5 = i10;
                }
                i = 1 << (i9 >>> 20);
            } else {
                i = 0;
            }
            int i11 = iE & i4;
            if (iF >= ul8.y.x) {
                ul8.z.getClass();
            }
            long j2 = i11;
            switch (iF) {
                case NotificationsService.SUCCESS_CODE /* 0 */:
                    if (n(uk8Var, i6, i5, i7, i)) {
                        iO = d37.o(i8 << 3, 8, iO);
                    }
                    break;
                case NotificationsService.ERROR_CODE /* 1 */:
                    if (n(uk8Var, i6, i5, i7, i)) {
                        iO = d37.o(i8 << 3, 4, iO);
                    }
                    break;
                case 2:
                    if (n(uk8Var, i6, i5, i7, i)) {
                        long j3 = unsafe.getLong(uk8Var, j2);
                        iR = hl8.r(i8 << 3);
                        iA = hl8.a(j3);
                        iY = iA + iR;
                        iO += iY;
                    }
                    break;
                case 3:
                    if (n(uk8Var, i6, i5, i7, i)) {
                        long j4 = unsafe.getLong(uk8Var, j2);
                        iR = hl8.r(i8 << 3);
                        iA = hl8.a(j4);
                        iY = iA + iR;
                        iO += iY;
                    }
                    break;
                case 4:
                    if (n(uk8Var, i6, i5, i7, i)) {
                        long j5 = unsafe.getInt(uk8Var, j2);
                        iR = hl8.r(i8 << 3);
                        iA = hl8.a(j5);
                        iY = iA + iR;
                        iO += iY;
                    }
                    break;
                case 5:
                    if (n(uk8Var, i6, i5, i7, i)) {
                        iO = d37.o(i8 << 3, 8, iO);
                    }
                    break;
                case 6:
                    if (n(uk8Var, i6, i5, i7, i)) {
                        iO = d37.o(i8 << 3, 4, iO);
                    }
                    break;
                case 7:
                    if (n(uk8Var, i6, i5, i7, i)) {
                        iO = d37.o(i8 << 3, 1, iO);
                    }
                    break;
                case 8:
                    if (n(uk8Var, i6, i5, i7, i)) {
                        int i12 = i8 << 3;
                        Object object = unsafe.getObject(uk8Var, j2);
                        if (object instanceof el8) {
                            iR2 = hl8.r(i12);
                            iC = ((el8) object).c();
                            iO = d37.e(iC, iC, iR2, iO);
                        } else {
                            iR = hl8.r(i12);
                            iA = hl8.b((String) object);
                            iY = iA + iR;
                            iO += iY;
                        }
                    }
                    break;
                case 9:
                    if (n(uk8Var, i6, i5, i7, i)) {
                        Object object2 = unsafe.getObject(uk8Var, j2);
                        pn8 pn8VarY = y(i6);
                        xe4 xe4Var = rn8.a;
                        iR3 = hl8.r(i8 << 3);
                        iB = ((uk8) object2).b(pn8VarY);
                        iO = d37.e(iB, iB, iR3, iO);
                    }
                    break;
                case 10:
                    if (n(uk8Var, i6, i5, i7, i)) {
                        el8 el8Var = (el8) unsafe.getObject(uk8Var, j2);
                        iR2 = hl8.r(i8 << 3);
                        iC = el8Var.c();
                        iO = d37.e(iC, iC, iR2, iO);
                    }
                    break;
                case 11:
                    if (n(uk8Var, i6, i5, i7, i)) {
                        i2 = unsafe.getInt(uk8Var, j2);
                        iR4 = hl8.r(i8 << 3);
                        iO = d37.o(i2, iR4, iO);
                    }
                    break;
                case 12:
                    if (n(uk8Var, i6, i5, i7, i)) {
                        long j6 = unsafe.getInt(uk8Var, j2);
                        iR = hl8.r(i8 << 3);
                        iA = hl8.a(j6);
                        iY = iA + iR;
                        iO += iY;
                    }
                    break;
                case 13:
                    if (n(uk8Var, i6, i5, i7, i)) {
                        iO = d37.o(i8 << 3, 4, iO);
                    }
                    break;
                case 14:
                    if (n(uk8Var, i6, i5, i7, i)) {
                        iO = d37.o(i8 << 3, 8, iO);
                    }
                    break;
                case 15:
                    if (n(uk8Var, i6, i5, i7, i)) {
                        int i13 = unsafe.getInt(uk8Var, j2);
                        iR4 = hl8.r(i8 << 3);
                        i2 = (i13 >> 31) ^ (i13 + i13);
                        iO = d37.o(i2, iR4, iO);
                    }
                    break;
                case 16:
                    if (n(uk8Var, i6, i5, i7, i)) {
                        long j7 = unsafe.getLong(uk8Var, j2);
                        iR = hl8.r(i8 << 3);
                        iA = hl8.a((j7 >> 63) ^ (j7 + j7));
                        iY = iA + iR;
                        iO += iY;
                    }
                    break;
                case 17:
                    if (n(uk8Var, i6, i5, i7, i)) {
                        uk8 uk8Var2 = (uk8) unsafe.getObject(uk8Var, j2);
                        pn8 pn8VarY2 = y(i6);
                        int iR14 = hl8.r(i8 << 3);
                        i3 = iR14 + iR14;
                        iB2 = uk8Var2.b(pn8VarY2);
                        iY = iB2 + i3;
                        iO += iY;
                    }
                    break;
                case 18:
                    iY = rn8.y(i8, (List) unsafe.getObject(uk8Var, j2));
                    iO += iY;
                    break;
                case 19:
                    iY = rn8.x(i8, (List) unsafe.getObject(uk8Var, j2));
                    iO += iY;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(uk8Var, j2);
                    xe4 xe4Var2 = rn8.a;
                    if (list.size() == 0) {
                        iR5 = 0;
                    } else {
                        iR5 = (hl8.r(i8 << 3) * list.size()) + rn8.q(list);
                    }
                    iO += iR5;
                    break;
                case 21:
                    List list2 = (List) unsafe.getObject(uk8Var, j2);
                    xe4 xe4Var3 = rn8.a;
                    size = list2.size();
                    if (size == 0) {
                        iR8 = 0;
                    } else {
                        iR6 = rn8.r(list2);
                        iR7 = hl8.r(i8 << 3);
                        iR8 = (iR7 * size) + iR6;
                    }
                    iO += iR8;
                    break;
                case 22:
                    List list3 = (List) unsafe.getObject(uk8Var, j2);
                    xe4 xe4Var4 = rn8.a;
                    size = list3.size();
                    if (size == 0) {
                        iR8 = 0;
                    } else {
                        iR6 = rn8.u(list3);
                        iR7 = hl8.r(i8 << 3);
                        iR8 = (iR7 * size) + iR6;
                    }
                    iO += iR8;
                    break;
                case 23:
                    iY = rn8.y(i8, (List) unsafe.getObject(uk8Var, j2));
                    iO += iY;
                    break;
                case 24:
                    iY = rn8.x(i8, (List) unsafe.getObject(uk8Var, j2));
                    iO += iY;
                    break;
                case 25:
                    List list4 = (List) unsafe.getObject(uk8Var, j2);
                    xe4 xe4Var5 = rn8.a;
                    int size3 = list4.size();
                    if (size3 == 0) {
                        iR5 = 0;
                    } else {
                        iR5 = (hl8.r(i8 << 3) + 1) * size3;
                    }
                    iO += iR5;
                    break;
                case 26:
                    List list5 = (List) unsafe.getObject(uk8Var, j2);
                    xe4 xe4Var6 = rn8.a;
                    int size4 = list5.size();
                    if (size4 == 0) {
                        iR8 = 0;
                    } else {
                        iR8 = hl8.r(i8 << 3) * size4;
                        for (int i14 = 0; i14 < size4; i14++) {
                            Object obj = list5.get(i14);
                            if (obj instanceof el8) {
                                int iC3 = ((el8) obj).c();
                                iR8 = d37.o(iC3, iC3, iR8);
                            } else {
                                iR8 = hl8.b((String) obj) + iR8;
                            }
                        }
                    }
                    iO += iR8;
                    break;
                case 27:
                    List list6 = (List) unsafe.getObject(uk8Var, j2);
                    pn8 pn8VarY3 = y(i6);
                    xe4 xe4Var7 = rn8.a;
                    int size5 = list6.size();
                    if (size5 == 0) {
                        iR9 = 0;
                    } else {
                        iR9 = hl8.r(i8 << 3) * size5;
                        for (int i15 = 0; i15 < size5; i15++) {
                            int iB4 = ((uk8) list6.get(i15)).b(pn8VarY3);
                            iR9 = d37.o(iB4, iB4, iR9);
                        }
                    }
                    iO += iR9;
                    break;
                case 28:
                    List list7 = (List) unsafe.getObject(uk8Var, j2);
                    xe4 xe4Var8 = rn8.a;
                    int size6 = list7.size();
                    if (size6 == 0) {
                        iR8 = 0;
                    } else {
                        iR8 = hl8.r(i8 << 3) * size6;
                        for (int i16 = 0; i16 < list7.size(); i16++) {
                            int iC4 = ((el8) list7.get(i16)).c();
                            iR8 = d37.o(iC4, iC4, iR8);
                        }
                    }
                    iO += iR8;
                    break;
                case 29:
                    List list8 = (List) unsafe.getObject(uk8Var, j2);
                    xe4 xe4Var9 = rn8.a;
                    size = list8.size();
                    if (size == 0) {
                        iR8 = 0;
                    } else {
                        iR6 = rn8.v(list8);
                        iR7 = hl8.r(i8 << 3);
                        iR8 = (iR7 * size) + iR6;
                    }
                    iO += iR8;
                    break;
                case 30:
                    List list9 = (List) unsafe.getObject(uk8Var, j2);
                    xe4 xe4Var10 = rn8.a;
                    size = list9.size();
                    if (size == 0) {
                        iR8 = 0;
                    } else {
                        iR6 = rn8.t(list9);
                        iR7 = hl8.r(i8 << 3);
                        iR8 = (iR7 * size) + iR6;
                    }
                    iO += iR8;
                    break;
                case 31:
                    iY = rn8.x(i8, (List) unsafe.getObject(uk8Var, j2));
                    iO += iY;
                    break;
                case 32:
                    iY = rn8.y(i8, (List) unsafe.getObject(uk8Var, j2));
                    iO += iY;
                    break;
                case 33:
                    List list10 = (List) unsafe.getObject(uk8Var, j2);
                    xe4 xe4Var11 = rn8.a;
                    size = list10.size();
                    if (size == 0) {
                        iR8 = 0;
                    } else {
                        iR6 = rn8.w(list10);
                        iR7 = hl8.r(i8 << 3);
                        iR8 = (iR7 * size) + iR6;
                    }
                    iO += iR8;
                    break;
                case 34:
                    List list11 = (List) unsafe.getObject(uk8Var, j2);
                    xe4 xe4Var12 = rn8.a;
                    size = list11.size();
                    if (size == 0) {
                        iR8 = 0;
                    } else {
                        iR6 = rn8.s(list11);
                        iR7 = hl8.r(i8 << 3);
                        iR8 = (iR7 * size) + iR6;
                    }
                    iO += iR8;
                    break;
                case 35:
                    List list12 = (List) unsafe.getObject(uk8Var, j2);
                    xe4 xe4Var13 = rn8.a;
                    size2 = list12.size() * 8;
                    if (size2 > 0) {
                        iR10 = hl8.r(i8 << 3);
                        iO = d37.e(size2, iR10, size2, iO);
                    }
                    break;
                case 36:
                    List list13 = (List) unsafe.getObject(uk8Var, j2);
                    xe4 xe4Var14 = rn8.a;
                    size2 = list13.size() * 4;
                    if (size2 > 0) {
                        iR10 = hl8.r(i8 << 3);
                        iO = d37.e(size2, iR10, size2, iO);
                    }
                    break;
                case 37:
                    size2 = rn8.q((List) unsafe.getObject(uk8Var, j2));
                    if (size2 > 0) {
                        iR10 = hl8.r(i8 << 3);
                        iO = d37.e(size2, iR10, size2, iO);
                    }
                    break;
                case 38:
                    size2 = rn8.r((List) unsafe.getObject(uk8Var, j2));
                    if (size2 > 0) {
                        iR10 = hl8.r(i8 << 3);
                        iO = d37.e(size2, iR10, size2, iO);
                    }
                    break;
                case 39:
                    size2 = rn8.u((List) unsafe.getObject(uk8Var, j2));
                    if (size2 > 0) {
                        iR10 = hl8.r(i8 << 3);
                        iO = d37.e(size2, iR10, size2, iO);
                    }
                    break;
                case 40:
                    List list14 = (List) unsafe.getObject(uk8Var, j2);
                    xe4 xe4Var15 = rn8.a;
                    size2 = list14.size() * 8;
                    if (size2 > 0) {
                        iR10 = hl8.r(i8 << 3);
                        iO = d37.e(size2, iR10, size2, iO);
                    }
                    break;
                case 41:
                    List list15 = (List) unsafe.getObject(uk8Var, j2);
                    xe4 xe4Var16 = rn8.a;
                    size2 = list15.size() * 4;
                    if (size2 > 0) {
                        iR10 = hl8.r(i8 << 3);
                        iO = d37.e(size2, iR10, size2, iO);
                    }
                    break;
                case 42:
                    List list16 = (List) unsafe.getObject(uk8Var, j2);
                    xe4 xe4Var17 = rn8.a;
                    size2 = list16.size();
                    if (size2 > 0) {
                        iR10 = hl8.r(i8 << 3);
                        iO = d37.e(size2, iR10, size2, iO);
                    }
                    break;
                case 43:
                    size2 = rn8.v((List) unsafe.getObject(uk8Var, j2));
                    if (size2 > 0) {
                        iR10 = hl8.r(i8 << 3);
                        iO = d37.e(size2, iR10, size2, iO);
                    }
                    break;
                case 44:
                    size2 = rn8.t((List) unsafe.getObject(uk8Var, j2));
                    if (size2 > 0) {
                        iR10 = hl8.r(i8 << 3);
                        iO = d37.e(size2, iR10, size2, iO);
                    }
                    break;
                case 45:
                    List list17 = (List) unsafe.getObject(uk8Var, j2);
                    xe4 xe4Var18 = rn8.a;
                    size2 = list17.size() * 4;
                    if (size2 > 0) {
                        iR10 = hl8.r(i8 << 3);
                        iO = d37.e(size2, iR10, size2, iO);
                    }
                    break;
                case 46:
                    List list18 = (List) unsafe.getObject(uk8Var, j2);
                    xe4 xe4Var19 = rn8.a;
                    size2 = list18.size() * 8;
                    if (size2 > 0) {
                        iR10 = hl8.r(i8 << 3);
                        iO = d37.e(size2, iR10, size2, iO);
                    }
                    break;
                case 47:
                    size2 = rn8.w((List) unsafe.getObject(uk8Var, j2));
                    if (size2 > 0) {
                        iR10 = hl8.r(i8 << 3);
                        iO = d37.e(size2, iR10, size2, iO);
                    }
                    break;
                case 48:
                    size2 = rn8.s((List) unsafe.getObject(uk8Var, j2));
                    if (size2 > 0) {
                        iR10 = hl8.r(i8 << 3);
                        iO = d37.e(size2, iR10, size2, iO);
                    }
                    break;
                case 49:
                    List list19 = (List) unsafe.getObject(uk8Var, j2);
                    pn8 pn8VarY4 = y(i6);
                    xe4 xe4Var20 = rn8.a;
                    int size7 = list19.size();
                    if (size7 == 0) {
                        iB3 = 0;
                    } else {
                        iB3 = 0;
                        for (int i17 = 0; i17 < size7; i17++) {
                            uk8 uk8Var3 = (uk8) list19.get(i17);
                            int iR15 = hl8.r(i8 << 3);
                            iB3 += uk8Var3.b(pn8VarY4) + iR15 + iR15;
                        }
                    }
                    iO += iB3;
                    break;
                case 50:
                    int i18 = i6 / 3;
                    ym8 ym8Var = (ym8) unsafe.getObject(uk8Var, j2);
                    xm8 xm8Var = (xm8) this.b[i18 + i18];
                    if (ym8Var.isEmpty()) {
                        iR8 = 0;
                    } else {
                        iR8 = 0;
                        for (Map.Entry entry : ym8Var.entrySet()) {
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            b57 b57Var = xm8Var.a;
                            int iR16 = hl8.r(i8 << 3);
                            int iB5 = xm8.b(b57Var, key, value);
                            iR8 = d37.e(iB5, iB5, iR16, iR8);
                        }
                    }
                    iO += iR8;
                    break;
                case 51:
                    if (q(i8, i6, uk8Var)) {
                        iO = d37.o(i8 << 3, 8, iO);
                    }
                    break;
                case 52:
                    if (q(i8, i6, uk8Var)) {
                        iO = d37.o(i8 << 3, 4, iO);
                    }
                    break;
                case 53:
                    if (q(i8, i6, uk8Var)) {
                        long jL = l(j2, uk8Var);
                        iR11 = hl8.r(i8 << 3);
                        iA2 = hl8.a(jL);
                        iO += iA2 + iR11;
                    }
                    break;
                case 54:
                    if (q(i8, i6, uk8Var)) {
                        long jL2 = l(j2, uk8Var);
                        iR11 = hl8.r(i8 << 3);
                        iA2 = hl8.a(jL2);
                        iO += iA2 + iR11;
                    }
                    break;
                case 55:
                    if (q(i8, i6, uk8Var)) {
                        long jK = k(j2, uk8Var);
                        iR11 = hl8.r(i8 << 3);
                        iA2 = hl8.a(jK);
                        iO += iA2 + iR11;
                    }
                    break;
                case 56:
                    if (q(i8, i6, uk8Var)) {
                        iO = d37.o(i8 << 3, 8, iO);
                    }
                    break;
                case 57:
                    if (q(i8, i6, uk8Var)) {
                        iO = d37.o(i8 << 3, 4, iO);
                    }
                    break;
                case 58:
                    if (q(i8, i6, uk8Var)) {
                        iO = d37.o(i8 << 3, 1, iO);
                    }
                    break;
                case 59:
                    if (q(i8, i6, uk8Var)) {
                        int i19 = i8 << 3;
                        Object object3 = unsafe.getObject(uk8Var, j2);
                        if (object3 instanceof el8) {
                            iR12 = hl8.r(i19);
                            iC2 = ((el8) object3).c();
                            iO = d37.e(iC2, iC2, iR12, iO);
                        } else {
                            iR11 = hl8.r(i19);
                            iA2 = hl8.b((String) object3);
                            iO += iA2 + iR11;
                        }
                    }
                    break;
                case 60:
                    if (q(i8, i6, uk8Var)) {
                        Object object4 = unsafe.getObject(uk8Var, j2);
                        pn8 pn8VarY5 = y(i6);
                        xe4 xe4Var21 = rn8.a;
                        iR3 = hl8.r(i8 << 3);
                        iB = ((uk8) object4).b(pn8VarY5);
                        iO = d37.e(iB, iB, iR3, iO);
                    }
                    break;
                case 61:
                    if (q(i8, i6, uk8Var)) {
                        el8 el8Var2 = (el8) unsafe.getObject(uk8Var, j2);
                        iR12 = hl8.r(i8 << 3);
                        iC2 = el8Var2.c();
                        iO = d37.e(iC2, iC2, iR12, iO);
                    }
                    break;
                case 62:
                    if (q(i8, i6, uk8Var)) {
                        iK = k(j2, uk8Var);
                        iR13 = hl8.r(i8 << 3);
                        iO = d37.o(iK, iR13, iO);
                    }
                    break;
                case 63:
                    if (q(i8, i6, uk8Var)) {
                        long jK2 = k(j2, uk8Var);
                        iR11 = hl8.r(i8 << 3);
                        iA2 = hl8.a(jK2);
                        iO += iA2 + iR11;
                    }
                    break;
                case 64:
                    if (q(i8, i6, uk8Var)) {
                        iO = d37.o(i8 << 3, 4, iO);
                    }
                    break;
                case 65:
                    if (q(i8, i6, uk8Var)) {
                        iO = d37.o(i8 << 3, 8, iO);
                    }
                    break;
                case 66:
                    if (q(i8, i6, uk8Var)) {
                        int iK2 = k(j2, uk8Var);
                        iR13 = hl8.r(i8 << 3);
                        iK = (iK2 >> 31) ^ (iK2 + iK2);
                        iO = d37.o(iK, iR13, iO);
                    }
                    break;
                case 67:
                    if (q(i8, i6, uk8Var)) {
                        long jL3 = l(j2, uk8Var);
                        iR11 = hl8.r(i8 << 3);
                        iA2 = hl8.a((jL3 >> 63) ^ (jL3 + jL3));
                        iO += iA2 + iR11;
                    }
                    break;
                case 68:
                    if (q(i8, i6, uk8Var)) {
                        uk8 uk8Var4 = (uk8) unsafe.getObject(uk8Var, j2);
                        pn8 pn8VarY6 = y(i6);
                        int iR17 = hl8.r(i8 << 3);
                        i3 = iR17 + iR17;
                        iB2 = uk8Var4.b(pn8VarY6);
                        iY = iB2 + i3;
                        iO += iY;
                    }
                    break;
            }
            i6 += 3;
            i4 = 1048575;
        }
    }

    @Override // defpackage.pn8
    public final void i(Object obj, byte[] bArr, int i, int i2, yk8 yk8Var) {
        t(obj, bArr, i, i2, 0, yk8Var);
    }

    public final boolean m(bm8 bm8Var, bm8 bm8Var2, int i) {
        return o(i, bm8Var) == o(i, bm8Var2);
    }

    public final boolean n(Object obj, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return o(i, obj);
        }
        return (i3 & i4) != 0;
    }

    /* JADX WARN: Code duplicated, block: B:72:0x00f5 */
    /* JADX WARN: Code duplicated, block: B:73:0x00f6 */
    public final boolean o(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j2 = i2 & 1048575;
        if (j2 != 1048575) {
            if (((1 << (i2 >>> 20)) & lo8.f(j2, obj)) != 0) {
                return true;
            }
            return false;
        }
        int iE = E(i);
        long j3 = iE & 1048575;
        switch (F(iE)) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                if (Double.doubleToRawLongBits(lo8.c.e1(j3, obj)) != 0) {
                    return true;
                }
                return false;
            case NotificationsService.ERROR_CODE /* 1 */:
                if (Float.floatToRawIntBits(lo8.c.c1(j3, obj)) != 0) {
                    return true;
                }
                return false;
            case 2:
                if (lo8.h(j3, obj) != 0) {
                    return true;
                }
                return false;
            case 3:
                if (lo8.h(j3, obj) != 0) {
                    return true;
                }
                return false;
            case 4:
                if (lo8.f(j3, obj) != 0) {
                    return true;
                }
                return false;
            case 5:
                if (lo8.h(j3, obj) != 0) {
                    return true;
                }
                return false;
            case 6:
                if (lo8.f(j3, obj) != 0) {
                    return true;
                }
                return false;
            case 7:
                return lo8.c.a1(j3, obj);
            case 8:
                Object objJ = lo8.j(j3, obj);
                if (objJ instanceof String) {
                    if (((String) objJ).isEmpty()) {
                        return false;
                    }
                    return true;
                }
                if (!(objJ instanceof el8)) {
                    a66.i();
                    return false;
                }
                if (el8.z.equals(objJ)) {
                    return false;
                }
                return true;
            case 9:
                if (lo8.j(j3, obj) != null) {
                    return true;
                }
                return false;
            case 10:
                if (el8.z.equals(lo8.j(j3, obj))) {
                    return false;
                }
                return true;
            case 11:
                if (lo8.f(j3, obj) != 0) {
                    return true;
                }
                return false;
            case 12:
                if (lo8.f(j3, obj) != 0) {
                    return true;
                }
                return false;
            case 13:
                if (lo8.f(j3, obj) != 0) {
                    return true;
                }
                return false;
            case 14:
                if (lo8.h(j3, obj) != 0) {
                    return true;
                }
                return false;
            case 15:
                if (lo8.f(j3, obj) != 0) {
                    return true;
                }
                return false;
            case 16:
                if (lo8.h(j3, obj) != 0) {
                    return true;
                }
                return false;
            case 17:
                if (lo8.j(j3, obj) != null) {
                    return true;
                }
                return false;
            default:
                a66.i();
                return false;
        }
    }

    public final void p(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j2 = 1048575 & i2;
        if (j2 == 1048575) {
            return;
        }
        lo8.g(j2, obj, (1 << (i2 >>> 20)) | lo8.f(j2, obj));
    }

    public final boolean q(int i, int i2, Object obj) {
        return lo8.f((long) (this.a[i2 + 2] & 1048575), obj) == i;
    }

    public final int r(int i, int i2) {
        int[] iArr = this.a;
        int length = (iArr.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = iArr[i4];
            if (i == i5) {
                return i4;
            }
            if (i < i5) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    /*  JADX ERROR: Type inference failed
        ooo0oOOo0o0Oo.oOooOO00oo0: Type inference error: updates count limit reached with updateSeq = 39201. Try increasing type updates limit count.
        	at Oo00oo0OoO0o00.O00oOoOoO0oo.o0o0oOO0O00O00o(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:52)
        	at Oo00oo0OoO0o00.O00oOoOoO0oo.o00O0Oo0o0O(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:9)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.O0ooOOOO00OOOOO(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:26)
        */
    public final int t(java.lang.Object r42, byte[] r43, int r44, int r45, int r46, yk8 r47) {
        /*
            Method dump skipped, instruction units count: 3920
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gn8.t(java.lang.Object, byte[], int, int, int, yk8):int");
    }

    public final void w(Object obj, int i, Object obj2) {
        if (o(i, obj2)) {
            int iE = E(i) & 1048575;
            Unsafe unsafe = k;
            long j2 = iE;
            Object object = unsafe.getObject(obj2, j2);
            if (object == null) {
                int i2 = this.a[i];
                String string = obj2.toString();
                StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 38 + string.length());
                sb.append("Source subfield ");
                sb.append(i2);
                sb.append(" is present but null: ");
                sb.append(string);
                throw new IllegalStateException(sb.toString());
            }
            pn8 pn8VarY = y(i);
            if (!o(i, obj)) {
                if (j(object)) {
                    bm8 bm8VarA = pn8VarY.a();
                    pn8VarY.c(bm8VarA, object);
                    unsafe.putObject(obj, j2, bm8VarA);
                } else {
                    unsafe.putObject(obj, j2, object);
                }
                p(i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, j2);
            if (!j(object2)) {
                bm8 bm8VarA2 = pn8VarY.a();
                pn8VarY.c(bm8VarA2, object2);
                unsafe.putObject(obj, j2, bm8VarA2);
                object2 = bm8VarA2;
            }
            pn8VarY.c(object2, object);
        }
    }

    public final void x(Object obj, int i, Object obj2) {
        int[] iArr = this.a;
        int i2 = iArr[i];
        if (q(i2, i, obj2)) {
            int iE = E(i) & 1048575;
            Unsafe unsafe = k;
            long j2 = iE;
            Object object = unsafe.getObject(obj2, j2);
            if (object == null) {
                int i3 = iArr[i];
                String string = obj2.toString();
                StringBuilder sb = new StringBuilder(String.valueOf(i3).length() + 38 + string.length());
                sb.append("Source subfield ");
                sb.append(i3);
                sb.append(" is present but null: ");
                sb.append(string);
                throw new IllegalStateException(sb.toString());
            }
            pn8 pn8VarY = y(i);
            if (!q(i2, i, obj)) {
                if (j(object)) {
                    bm8 bm8VarA = pn8VarY.a();
                    pn8VarY.c(bm8VarA, object);
                    unsafe.putObject(obj, j2, bm8VarA);
                } else {
                    unsafe.putObject(obj, j2, object);
                }
                lo8.g(iArr[i + 2] & 1048575, obj, i2);
                return;
            }
            Object object2 = unsafe.getObject(obj, j2);
            if (!j(object2)) {
                bm8 bm8VarA2 = pn8VarY.a();
                pn8VarY.c(bm8VarA2, object2);
                unsafe.putObject(obj, j2, bm8VarA2);
                object2 = bm8VarA2;
            }
            pn8VarY.c(object2, object);
        }
    }

    public final pn8 y(int i) {
        int i2 = i / 3;
        int i3 = i2 + i2;
        Object[] objArr = this.b;
        pn8 pn8Var = (pn8) objArr[i3];
        if (pn8Var != null) {
            return pn8Var;
        }
        pn8 pn8VarA = ln8.c.a((Class) objArr[i3 + 1]);
        objArr[i3] = pn8VarA;
        return pn8VarA;
    }

    public final pf8 z(int i) {
        int i2 = i / 3;
        return (pf8) this.b[i2 + i2 + 1];
    }
}
