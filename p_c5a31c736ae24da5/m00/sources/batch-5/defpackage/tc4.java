package defpackage;

import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class tc4 implements ud6 {
    public static final int[] n = new int[0];
    public static final Unsafe o = zm7.i();
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final t3 e;
    public final boolean f;
    public final int[] g;
    public final int h;
    public final int i;
    public final go4 j;
    public final qs3 k;
    public final am7 l;
    public final p14 m;

    public tc4(int[] iArr, Object[] objArr, int i, int i2, t3 t3Var, int[] iArr2, int i3, int i4, go4 go4Var, qs3 qs3Var, am7 am7Var, s02 s02Var, p14 p14Var) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.f = t3Var instanceof yl2;
        this.g = iArr2;
        this.h = i3;
        this.i = i4;
        this.j = go4Var;
        this.k = qs3Var;
        this.l = am7Var;
        this.e = t3Var;
        this.m = p14Var;
    }

    public static Field F(String str, Class cls) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            StringBuilder sbN = bv0.n("Field ", str, " for ");
            sbN.append(cls.getName());
            sbN.append(" not found. Known fields are ");
            sbN.append(Arrays.toString(declaredFields));
            throw new RuntimeException(sbN.toString());
        }
    }

    public static int K(int i) {
        return (i & 267386880) >>> 20;
    }

    public static boolean p(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof yl2) {
            return ((yl2) obj).g();
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:120:0x025b */
    /* JADX WARN: Code duplicated, block: B:121:0x025e */
    /* JADX WARN: Code duplicated, block: B:124:0x0275 */
    /* JADX WARN: Code duplicated, block: B:125:0x0278 */
    /* JADX WARN: Code duplicated, block: B:162:0x0334 */
    /* JADX WARN: Code duplicated, block: B:177:0x037e */
    /* JADX WARN: Code duplicated, block: B:180:0x0388 */
    /* JADX WARN: Code duplicated, block: B:183:0x0398 */
    public static tc4 w(wl5 wl5Var, go4 go4Var, qs3 qs3Var, am7 am7Var, s02 s02Var, p14 p14Var) {
        int i;
        int iCharAt;
        int i2;
        int i3;
        int i4;
        int[] iArr;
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
        int i18;
        int i19;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int i20;
        int i21;
        int i22;
        int i23;
        Field fieldF;
        char cCharAt9;
        int i24;
        int i25;
        int i26;
        Object obj;
        Field fieldF2;
        int i27;
        Object obj2;
        Field fieldF3;
        int i28;
        char cCharAt10;
        int i29;
        char cCharAt11;
        int i30;
        char cCharAt12;
        int i31;
        char cCharAt13;
        String str = wl5Var.b;
        int length = str.length();
        int i32 = 55296;
        if (str.charAt(0) >= 55296) {
            int i33 = 1;
            while (true) {
                i = i33 + 1;
                if (str.charAt(i33) < 55296) {
                    break;
                }
                i33 = i;
            }
        } else {
            i = 1;
        }
        int i34 = i + 1;
        int iCharAt2 = str.charAt(i);
        if (iCharAt2 >= 55296) {
            int i35 = iCharAt2 & 8191;
            int i36 = 13;
            while (true) {
                i31 = i34 + 1;
                cCharAt13 = str.charAt(i34);
                if (cCharAt13 < 55296) {
                    break;
                }
                i35 |= (cCharAt13 & 8191) << i36;
                i36 += 13;
                i34 = i31;
            }
            iCharAt2 = i35 | (cCharAt13 << i36);
            i34 = i31;
        }
        if (iCharAt2 == 0) {
            i3 = 0;
            i6 = 0;
            iCharAt = 0;
            i2 = 0;
            i5 = 0;
            i7 = 0;
            iArr = n;
            i4 = 0;
        } else {
            int i37 = i34 + 1;
            int iCharAt3 = str.charAt(i34);
            if (iCharAt3 >= 55296) {
                int i38 = iCharAt3 & 8191;
                int i39 = 13;
                while (true) {
                    i15 = i37 + 1;
                    cCharAt8 = str.charAt(i37);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i38 |= (cCharAt8 & 8191) << i39;
                    i39 += 13;
                    i37 = i15;
                }
                iCharAt3 = i38 | (cCharAt8 << i39);
                i37 = i15;
            }
            int i40 = i37 + 1;
            int iCharAt4 = str.charAt(i37);
            if (iCharAt4 >= 55296) {
                int i41 = iCharAt4 & 8191;
                int i42 = 13;
                while (true) {
                    i14 = i40 + 1;
                    cCharAt7 = str.charAt(i40);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i41 |= (cCharAt7 & 8191) << i42;
                    i42 += 13;
                    i40 = i14;
                }
                iCharAt4 = i41 | (cCharAt7 << i42);
                i40 = i14;
            }
            int i43 = i40 + 1;
            int iCharAt5 = str.charAt(i40);
            if (iCharAt5 >= 55296) {
                int i44 = iCharAt5 & 8191;
                int i45 = 13;
                while (true) {
                    i13 = i43 + 1;
                    cCharAt6 = str.charAt(i43);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i44 |= (cCharAt6 & 8191) << i45;
                    i45 += 13;
                    i43 = i13;
                }
                iCharAt5 = i44 | (cCharAt6 << i45);
                i43 = i13;
            }
            int i46 = i43 + 1;
            int iCharAt6 = str.charAt(i43);
            if (iCharAt6 >= 55296) {
                int i47 = iCharAt6 & 8191;
                int i48 = 13;
                while (true) {
                    i12 = i46 + 1;
                    cCharAt5 = str.charAt(i46);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i47 |= (cCharAt5 & 8191) << i48;
                    i48 += 13;
                    i46 = i12;
                }
                iCharAt6 = i47 | (cCharAt5 << i48);
                i46 = i12;
            }
            int i49 = i46 + 1;
            iCharAt = str.charAt(i46);
            if (iCharAt >= 55296) {
                int i50 = iCharAt & 8191;
                int i51 = 13;
                while (true) {
                    i11 = i49 + 1;
                    cCharAt4 = str.charAt(i49);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i50 |= (cCharAt4 & 8191) << i51;
                    i51 += 13;
                    i49 = i11;
                }
                iCharAt = i50 | (cCharAt4 << i51);
                i49 = i11;
            }
            int i52 = i49 + 1;
            int iCharAt7 = str.charAt(i49);
            if (iCharAt7 >= 55296) {
                int i53 = iCharAt7 & 8191;
                int i54 = 13;
                while (true) {
                    i10 = i52 + 1;
                    cCharAt3 = str.charAt(i52);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i53 |= (cCharAt3 & 8191) << i54;
                    i54 += 13;
                    i52 = i10;
                }
                iCharAt7 = i53 | (cCharAt3 << i54);
                i52 = i10;
            }
            int i55 = i52 + 1;
            int iCharAt8 = str.charAt(i52);
            if (iCharAt8 >= 55296) {
                int i56 = iCharAt8 & 8191;
                int i57 = 13;
                while (true) {
                    i9 = i55 + 1;
                    cCharAt2 = str.charAt(i55);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i56 |= (cCharAt2 & 8191) << i57;
                    i57 += 13;
                    i55 = i9;
                }
                iCharAt8 = i56 | (cCharAt2 << i57);
                i55 = i9;
            }
            int i58 = i55 + 1;
            int iCharAt9 = str.charAt(i55);
            if (iCharAt9 >= 55296) {
                int i59 = iCharAt9 & 8191;
                int i60 = 13;
                while (true) {
                    i8 = i58 + 1;
                    cCharAt = str.charAt(i58);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i59 |= (cCharAt & 8191) << i60;
                    i60 += 13;
                    i58 = i8;
                }
                iCharAt9 = i59 | (cCharAt << i60);
                i58 = i8;
            }
            int[] iArr2 = new int[iCharAt9 + iCharAt7 + iCharAt8];
            int i61 = (iCharAt3 * 2) + iCharAt4;
            int i62 = iCharAt7;
            i2 = iCharAt5;
            i3 = i62;
            i4 = iCharAt3;
            i34 = i58;
            iArr = iArr2;
            i5 = iCharAt6;
            i6 = i61;
            i7 = iCharAt9;
        }
        Unsafe unsafe = o;
        Object[] objArr = wl5Var.c;
        Class<?> cls = wl5Var.a.getClass();
        int[] iArr3 = new int[iCharAt * 3];
        Object[] objArr2 = new Object[iCharAt * 2];
        int i63 = i7 + i3;
        int i64 = i63;
        int i65 = i7;
        int i66 = 0;
        int i67 = 0;
        while (i34 < length) {
            int i68 = i34 + 1;
            int iCharAt10 = str.charAt(i34);
            if (iCharAt10 >= i32) {
                int i69 = iCharAt10 & 8191;
                int i70 = i68;
                int i71 = 13;
                while (true) {
                    i30 = i70 + 1;
                    cCharAt12 = str.charAt(i70);
                    i16 = length;
                    if (cCharAt12 < 55296) {
                        break;
                    }
                    i69 |= (cCharAt12 & 8191) << i71;
                    i71 += 13;
                    i70 = i30;
                    length = i16;
                }
                iCharAt10 = i69 | (cCharAt12 << i71);
                i17 = i30;
            } else {
                i16 = length;
                i17 = i68;
            }
            int i72 = i17 + 1;
            int iCharAt11 = str.charAt(i17);
            Object[] objArr3 = objArr;
            char c = 55296;
            if (iCharAt11 >= 55296) {
                int i73 = iCharAt11 & 8191;
                int i74 = 13;
                while (true) {
                    i29 = i72 + 1;
                    cCharAt11 = str.charAt(i72);
                    if (cCharAt11 < c) {
                        break;
                    }
                    i73 |= (cCharAt11 & 8191) << i74;
                    i74 += 13;
                    i72 = i29;
                    c = 55296;
                }
                iCharAt11 = i73 | (cCharAt11 << i74);
                i72 = i29;
            }
            int i75 = iCharAt11 & 255;
            int i76 = iCharAt10;
            if ((iCharAt11 & 1024) != 0) {
                iArr[i66] = i67;
                i66++;
            }
            int[] iArr4 = iArr3;
            if (i75 >= 51) {
                int i77 = i72 + 1;
                int iCharAt12 = str.charAt(i72);
                char c2 = 55296;
                if (iCharAt12 >= 55296) {
                    int i78 = iCharAt12 & 8191;
                    int i79 = 13;
                    while (true) {
                        i28 = i77 + 1;
                        cCharAt10 = str.charAt(i77);
                        if (cCharAt10 < c2) {
                            break;
                        }
                        i78 |= (cCharAt10 & 8191) << i79;
                        i79 += 13;
                        i77 = i28;
                        c2 = 55296;
                    }
                    iCharAt12 = i78 | (cCharAt10 << i79);
                    i77 = i28;
                }
                int i80 = i75 - 51;
                int i81 = i77;
                if (i80 == 9 || i80 == 17) {
                    i25 = i6 + 1;
                    objArr2[((i67 / 3) * 2) + 1] = objArr3[i6];
                } else {
                    if (i80 == 12 && (bv0.a(wl5Var.a(), 1) || (iCharAt11 & 2048) != 0)) {
                        i25 = i6 + 1;
                        objArr2[((i67 / 3) * 2) + 1] = objArr3[i6];
                    }
                    i26 = iCharAt12 * 2;
                    obj = objArr3[i26];
                    if (obj instanceof Field) {
                        fieldF2 = (Field) obj;
                    } else {
                        fieldF2 = F((String) obj, cls);
                        objArr3[i26] = fieldF2;
                    }
                    int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldF2);
                    i27 = i26 + 1;
                    obj2 = objArr3[i27];
                    if (obj2 instanceof Field) {
                        fieldF3 = (Field) obj2;
                    } else {
                        fieldF3 = F((String) obj2, cls);
                        objArr3[i27] = fieldF3;
                    }
                    int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldF3);
                    int i82 = i4;
                    iObjectFieldOffset2 = iObjectFieldOffset4;
                    i23 = iObjectFieldOffset3;
                    i18 = i82;
                    i22 = i6;
                    i20 = i81;
                    i21 = 0;
                    cls = cls;
                }
                i6 = i25;
                i26 = iCharAt12 * 2;
                obj = objArr3[i26];
                if (obj instanceof Field) {
                    fieldF2 = (Field) obj;
                } else {
                    fieldF2 = F((String) obj, cls);
                    objArr3[i26] = fieldF2;
                }
                int iObjectFieldOffset5 = (int) unsafe.objectFieldOffset(fieldF2);
                i27 = i26 + 1;
                obj2 = objArr3[i27];
                if (obj2 instanceof Field) {
                    fieldF3 = (Field) obj2;
                } else {
                    fieldF3 = F((String) obj2, cls);
                    objArr3[i27] = fieldF3;
                }
                int iObjectFieldOffset6 = (int) unsafe.objectFieldOffset(fieldF3);
                int i83 = i4;
                iObjectFieldOffset2 = iObjectFieldOffset6;
                i23 = iObjectFieldOffset5;
                i18 = i83;
                i22 = i6;
                i20 = i81;
                i21 = 0;
                cls = cls;
            } else {
                int i84 = i6 + 1;
                Field fieldF4 = F((String) objArr3[i6], cls);
                if (i75 == 9 || i75 == 17) {
                    i18 = i4;
                    objArr2[((i67 / 3) * 2) + 1] = fieldF4.getType();
                } else {
                    if (i75 == 27 || i75 == 49) {
                        i18 = i4;
                        i24 = i6 + 2;
                        objArr2[((i67 / 3) * 2) + 1] = objArr3[i84];
                    } else if (i75 == 12 || i75 == 30 || i75 == 44) {
                        i18 = i4;
                        if (wl5Var.a() == 1 || (iCharAt11 & 2048) != 0) {
                            i24 = i6 + 2;
                            objArr2[((i67 / 3) * 2) + 1] = objArr3[i84];
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldF4);
                        if ((iCharAt11 & 4096) != 0 || i75 > 17) {
                            iObjectFieldOffset2 = 1048575;
                            i20 = i72;
                            i21 = 0;
                        } else {
                            int i85 = i72 + 1;
                            int iCharAt13 = str.charAt(i72);
                            if (iCharAt13 >= 55296) {
                                int i86 = iCharAt13 & 8191;
                                int i87 = 13;
                                while (true) {
                                    i20 = i85 + 1;
                                    cCharAt9 = str.charAt(i85);
                                    if (cCharAt9 < 55296) {
                                        break;
                                    }
                                    i86 |= (cCharAt9 & 8191) << i87;
                                    i87 += 13;
                                    i85 = i20;
                                }
                                iCharAt13 = i86 | (cCharAt9 << i87);
                            } else {
                                i20 = i85;
                            }
                            int i88 = (iCharAt13 / 32) + (i18 * 2);
                            Object obj3 = objArr3[i88];
                            if (obj3 instanceof Field) {
                                fieldF = (Field) obj3;
                            } else {
                                fieldF = F((String) obj3, cls);
                                objArr3[i88] = fieldF;
                            }
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldF);
                            i21 = iCharAt13 % 32;
                        }
                        if (i75 >= 18 || i75 > 49) {
                            i22 = i19;
                            i23 = iObjectFieldOffset;
                        } else {
                            iArr[i64] = iObjectFieldOffset;
                            i22 = i19;
                            i23 = iObjectFieldOffset;
                            i64++;
                        }
                    } else {
                        if (i75 == 50) {
                            int i89 = i65 + 1;
                            iArr[i65] = i67;
                            int i90 = (i67 / 3) * 2;
                            int i91 = i6 + 2;
                            objArr2[i90] = objArr3[i84];
                            if ((iCharAt11 & 2048) != 0) {
                                i19 = i6 + 3;
                                objArr2[i90 + 1] = objArr3[i91];
                                i18 = i4;
                                i65 = i89;
                            } else {
                                i19 = i91;
                                i65 = i89;
                                i18 = i4;
                            }
                        } else {
                            i18 = i4;
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldF4);
                        if ((iCharAt11 & 4096) != 0) {
                            iObjectFieldOffset2 = 1048575;
                            i20 = i72;
                            i21 = 0;
                        } else {
                            iObjectFieldOffset2 = 1048575;
                            i20 = i72;
                            i21 = 0;
                        }
                        if (i75 >= 18) {
                            i22 = i19;
                            i23 = iObjectFieldOffset;
                        } else {
                            i22 = i19;
                            i23 = iObjectFieldOffset;
                        }
                    }
                    i19 = i24;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldF4);
                    if ((iCharAt11 & 4096) != 0) {
                        iObjectFieldOffset2 = 1048575;
                        i20 = i72;
                        i21 = 0;
                    } else {
                        iObjectFieldOffset2 = 1048575;
                        i20 = i72;
                        i21 = 0;
                    }
                    if (i75 >= 18) {
                        i22 = i19;
                        i23 = iObjectFieldOffset;
                    } else {
                        i22 = i19;
                        i23 = iObjectFieldOffset;
                    }
                }
                i19 = i84;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldF4);
                if ((iCharAt11 & 4096) != 0) {
                    iObjectFieldOffset2 = 1048575;
                    i20 = i72;
                    i21 = 0;
                } else {
                    iObjectFieldOffset2 = 1048575;
                    i20 = i72;
                    i21 = 0;
                }
                if (i75 >= 18) {
                    i22 = i19;
                    i23 = iObjectFieldOffset;
                } else {
                    i22 = i19;
                    i23 = iObjectFieldOffset;
                }
            }
            int i92 = i67 + 1;
            iArr4[i67] = i76;
            int i93 = i67 + 2;
            String str2 = str;
            iArr4[i92] = ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | ((iCharAt11 & 2048) != 0 ? Integer.MIN_VALUE : 0) | (i75 << 20) | i23;
            i67 += 3;
            iArr4[i93] = (i21 << 20) | iObjectFieldOffset2;
            cls = cls;
            objArr = objArr3;
            str = str2;
            length = i16;
            i4 = i18;
            i34 = i20;
            i32 = 55296;
            i6 = i22;
            iArr3 = iArr4;
        }
        return new tc4(iArr3, objArr2, i2, i5, wl5Var.a, iArr, i7, i63, go4Var, qs3Var, am7Var, s02Var, p14Var);
    }

    public static long x(int i) {
        return i & 1048575;
    }

    public static int y(long j, Object obj) {
        return ((Integer) zm7.c.h(j, obj)).intValue();
    }

    public static long z(long j, Object obj) {
        return ((Long) zm7.c.h(j, obj)).longValue();
    }

    public final int A(int i) {
        if (i < this.c || i > this.d) {
            return -1;
        }
        int[] iArr = this.a;
        int length = (iArr.length / 3) - 1;
        int i2 = 0;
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

    public final void B(Object obj, long j, tk0 tk0Var, ud6 ud6Var, r02 r02Var) throws a {
        int iU;
        this.k.getClass();
        y63 y63VarA = qs3.a(j, obj);
        sk0 sk0Var = tk0Var.a;
        int i = tk0Var.b;
        if ((i & 7) != 3) {
            throw k83.b();
        }
        do {
            yl2 yl2VarA = ud6Var.a();
            tk0Var.b(yl2VarA, ud6Var, r02Var);
            ud6Var.c(yl2VarA);
            ((sg5) y63VarA).add(yl2VarA);
            if (sk0Var.c() || tk0Var.d != 0) {
                return;
            } else {
                iU = sk0Var.u();
            }
        } while (iU == i);
        tk0Var.d = iU;
    }

    public final void C(Object obj, int i, tk0 tk0Var, ud6 ud6Var, r02 r02Var) throws k83 {
        int iU;
        this.k.getClass();
        y63 y63VarA = qs3.a(i & 1048575, obj);
        sk0 sk0Var = tk0Var.a;
        int i2 = tk0Var.b;
        if ((i2 & 7) != 2) {
            throw k83.b();
        }
        do {
            yl2 yl2VarA = ud6Var.a();
            tk0Var.c(yl2VarA, ud6Var, r02Var);
            ud6Var.c(yl2VarA);
            ((sg5) y63VarA).add(yl2VarA);
            if (sk0Var.c() || tk0Var.d != 0) {
                return;
            } else {
                iU = sk0Var.u();
            }
        } while (iU == i2);
        tk0Var.d = iU;
    }

    public final void D(int i, tk0 tk0Var, Object obj) throws a {
        if ((536870912 & i) != 0) {
            tk0Var.w(2);
            zm7.o(i & 1048575, obj, tk0Var.a.t());
        } else if (!this.f) {
            zm7.o(i & 1048575, obj, tk0Var.e());
        } else {
            tk0Var.w(2);
            zm7.o(i & 1048575, obj, tk0Var.a.s());
        }
    }

    public final void E(int i, tk0 tk0Var, Object obj) throws a {
        boolean z = (536870912 & i) != 0;
        qs3 qs3Var = this.k;
        if (z) {
            qs3Var.getClass();
            tk0Var.s(qs3.a(i & 1048575, obj), true);
        } else {
            qs3Var.getClass();
            tk0Var.s(qs3.a(i & 1048575, obj), false);
        }
    }

    public final void G(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j = 1048575 & i2;
        if (j == 1048575) {
            return;
        }
        zm7.m(j, obj, (1 << (i2 >>> 20)) | zm7.c.f(j, obj));
    }

    public final void H(int i, int i2, Object obj) {
        zm7.m(this.a[i2 + 2] & 1048575, obj, i);
    }

    public final void I(Object obj, int i, t3 t3Var) {
        o.putObject(obj, L(i) & 1048575, t3Var);
        G(i, obj);
    }

    public final void J(Object obj, int i, int i2, t3 t3Var) {
        o.putObject(obj, L(i2) & 1048575, t3Var);
        H(i, i2, obj);
    }

    public final int L(int i) {
        return this.a[i + 1];
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:117:0x035a */
    /* JADX WARN: Code duplicated, block: B:122:0x0367 */
    /* JADX WARN: Code duplicated, block: B:124:0x037a */
    /* JADX WARN: Code duplicated, block: B:125:0x038a */
    /* JADX WARN: Code duplicated, block: B:127:0x0394 */
    /* JADX WARN: Code duplicated, block: B:129:0x039e */
    /* JADX WARN: Code duplicated, block: B:130:0x03ac */
    /* JADX WARN: Code duplicated, block: B:131:0x03b9 */
    /* JADX WARN: Code duplicated, block: B:133:0x03be */
    /* JADX WARN: Code duplicated, block: B:135:0x03cb */
    /* JADX WARN: Code duplicated, block: B:136:0x03d3 */
    /* JADX WARN: Code duplicated, block: B:137:0x03e2 */
    /* JADX WARN: Code duplicated, block: B:138:0x03ee */
    /* JADX WARN: Code duplicated, block: B:140:0x03f3 */
    /* JADX WARN: Code duplicated, block: B:141:0x03fe */
    /* JADX WARN: Code duplicated, block: B:142:0x0405 */
    /* JADX WARN: Code duplicated, block: B:143:0x040e */
    /* JADX WARN: Code duplicated, block: B:144:0x0415 */
    /* JADX WARN: Code duplicated, block: B:145:0x041d */
    /* JADX WARN: Code duplicated, block: B:146:0x042a */
    /* JADX WARN: Code duplicated, block: B:147:0x0436 */
    /* JADX WARN: Code duplicated, block: B:148:0x0442 */
    /* JADX WARN: Code duplicated, block: B:149:0x044a */
    /* JADX WARN: Code duplicated, block: B:278:0x0363 */
    public final void M(Object obj, pm4 pm4Var) {
        int i;
        int i2;
        int i3;
        boolean z;
        int iJ;
        int size;
        int i4;
        int iA;
        int i5;
        int i6;
        int iH;
        int iJ2;
        int size2;
        int i7;
        tc4 tc4Var = this;
        int[] iArr = tc4Var.a;
        int length = iArr.length;
        Unsafe unsafe = o;
        int i8 = 1048575;
        int i9 = 1048575;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            int iL = tc4Var.L(i10);
            int i12 = iArr[i10];
            int iK = K(iL);
            int i13 = 1;
            if (iK <= 17) {
                int i14 = iArr[i10 + 2];
                int i15 = i14 & i8;
                if (i15 != i9) {
                    i11 = i15 == i8 ? 0 : unsafe.getInt(obj, i15);
                    i9 = i15;
                }
                i = 1 << (i14 >>> 20);
            } else {
                i = 0;
            }
            long j = iL & i8;
            switch (iK) {
                case 0:
                    if (tc4Var.o(obj, i10, i9, i11, i)) {
                        double d = zm7.c.d(j, obj);
                        vk0 vk0Var = (vk0) pm4Var.y;
                        vk0Var.getClass();
                        vk0Var.t(i12, Double.doubleToRawLongBits(d));
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                    if (tc4Var.o(obj, i10, i9, i11, i)) {
                        float fE = zm7.c.e(j, obj);
                        vk0 vk0Var2 = (vk0) pm4Var.y;
                        vk0Var2.getClass();
                        vk0Var2.r(i12, Float.floatToRawIntBits(fE));
                    }
                    tc4Var = this;
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 2:
                    if (tc4Var.o(obj, i10, i9, i11, i)) {
                        ((vk0) pm4Var.y).E(i12, unsafe.getLong(obj, j));
                    }
                    tc4Var = this;
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 3:
                    if (tc4Var.o(obj, i10, i9, i11, i)) {
                        ((vk0) pm4Var.y).E(i12, unsafe.getLong(obj, j));
                    }
                    tc4Var = this;
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 4:
                    if (tc4Var.o(obj, i10, i9, i11, i)) {
                        ((vk0) pm4Var.y).v(i12, unsafe.getInt(obj, j));
                    }
                    tc4Var = this;
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 5:
                    if (tc4Var.o(obj, i10, i9, i11, i)) {
                        ((vk0) pm4Var.y).t(i12, unsafe.getLong(obj, j));
                    }
                    tc4Var = this;
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 6:
                    if (tc4Var.o(obj, i10, i9, i11, i)) {
                        ((vk0) pm4Var.y).r(i12, unsafe.getInt(obj, j));
                    }
                    tc4Var = this;
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 7:
                    if (tc4Var.o(obj, i10, i9, i11, i)) {
                        ((vk0) pm4Var.y).o(i12, zm7.c.c(j, obj));
                    }
                    tc4Var = this;
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 8:
                    if (tc4Var.o(obj, i10, i9, i11, i)) {
                        Object object = unsafe.getObject(obj, j);
                        if (object instanceof String) {
                            ((vk0) pm4Var.y).z(i12, (String) object);
                        } else {
                            ((vk0) pm4Var.y).p(i12, (u80) object);
                        }
                    }
                    tc4Var = this;
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 9:
                    if (tc4Var.o(obj, i10, i9, i11, i)) {
                        ((vk0) pm4Var.y).y(i12, (t3) unsafe.getObject(obj, j), tc4Var.m(i10));
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 10:
                    if (tc4Var.o(obj, i10, i9, i11, i)) {
                        ((vk0) pm4Var.y).p(i12, (u80) unsafe.getObject(obj, j));
                    }
                    tc4Var = this;
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 11:
                    if (tc4Var.o(obj, i10, i9, i11, i)) {
                        ((vk0) pm4Var.y).C(i12, unsafe.getInt(obj, j));
                    }
                    tc4Var = this;
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 12:
                    if (tc4Var.o(obj, i10, i9, i11, i)) {
                        ((vk0) pm4Var.y).v(i12, unsafe.getInt(obj, j));
                    }
                    tc4Var = this;
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 13:
                    if (tc4Var.o(obj, i10, i9, i11, i)) {
                        ((vk0) pm4Var.y).r(i12, unsafe.getInt(obj, j));
                    }
                    tc4Var = this;
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 14:
                    if (tc4Var.o(obj, i10, i9, i11, i)) {
                        ((vk0) pm4Var.y).t(i12, unsafe.getLong(obj, j));
                    }
                    tc4Var = this;
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 15:
                    if (tc4Var.o(obj, i10, i9, i11, i)) {
                        int i16 = unsafe.getInt(obj, j);
                        ((vk0) pm4Var.y).C(i12, (i16 >> 31) ^ (i16 << 1));
                    }
                    tc4Var = this;
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 16:
                    if (tc4Var.o(obj, i10, i9, i11, i)) {
                        long j2 = unsafe.getLong(obj, j);
                        ((vk0) pm4Var.y).E(i12, (j2 >> 63) ^ (j2 << 1));
                    }
                    tc4Var = this;
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 17:
                    if (tc4Var.o(obj, i10, i9, i11, i)) {
                        pm4Var.v(i12, unsafe.getObject(obj, j), tc4Var.m(i10));
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 18:
                    i9 = i9;
                    i11 = i11;
                    xd6.n(iArr[i10], (List) unsafe.getObject(obj, j), pm4Var, false);
                    i9 = i9;
                    i11 = i11;
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 19:
                    i9 = i9;
                    i11 = i11;
                    xd6.r(iArr[i10], (List) unsafe.getObject(obj, j), pm4Var, false);
                    i9 = i9;
                    i11 = i11;
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 20:
                    i9 = i9;
                    i11 = i11;
                    xd6.t(iArr[i10], (List) unsafe.getObject(obj, j), pm4Var, false);
                    i9 = i9;
                    i11 = i11;
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 21:
                    i9 = i9;
                    i11 = i11;
                    xd6.z(iArr[i10], (List) unsafe.getObject(obj, j), pm4Var, false);
                    i9 = i9;
                    i11 = i11;
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 22:
                    i9 = i9;
                    i11 = i11;
                    xd6.s(iArr[i10], (List) unsafe.getObject(obj, j), pm4Var, false);
                    i9 = i9;
                    i11 = i11;
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 23:
                    i9 = i9;
                    i11 = i11;
                    xd6.q(iArr[i10], (List) unsafe.getObject(obj, j), pm4Var, false);
                    i9 = i9;
                    i11 = i11;
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 24:
                    i9 = i9;
                    i11 = i11;
                    xd6.p(iArr[i10], (List) unsafe.getObject(obj, j), pm4Var, false);
                    i9 = i9;
                    i11 = i11;
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 25:
                    i9 = i9;
                    i11 = i11;
                    xd6.m(iArr[i10], (List) unsafe.getObject(obj, j), pm4Var, false);
                    i9 = i9;
                    i11 = i11;
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 26:
                    i2 = i9;
                    i3 = i11;
                    int i17 = iArr[i10];
                    List list = (List) unsafe.getObject(obj, j);
                    Class cls = xd6.a;
                    if (list != null && !list.isEmpty()) {
                        pm4Var.getClass();
                        for (int i18 = 0; i18 < list.size(); i18++) {
                            ((vk0) pm4Var.y).z(i17, (String) list.get(i18));
                        }
                    }
                    i9 = i2;
                    i11 = i3;
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 27:
                    i2 = i9;
                    i3 = i11;
                    int i19 = iArr[i10];
                    List list2 = (List) unsafe.getObject(obj, j);
                    ud6 ud6VarM = tc4Var.m(i10);
                    Class cls2 = xd6.a;
                    if (list2 != null && !list2.isEmpty()) {
                        pm4Var.getClass();
                        for (int i20 = 0; i20 < list2.size(); i20++) {
                            ((vk0) pm4Var.y).y(i19, (t3) list2.get(i20), ud6VarM);
                        }
                    }
                    i9 = i2;
                    i11 = i3;
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 28:
                    i2 = i9;
                    i3 = i11;
                    int i21 = iArr[i10];
                    List list3 = (List) unsafe.getObject(obj, j);
                    Class cls3 = xd6.a;
                    if (list3 != null && !list3.isEmpty()) {
                        pm4Var.getClass();
                        for (int i22 = 0; i22 < list3.size(); i22++) {
                            ((vk0) pm4Var.y).p(i21, (u80) list3.get(i22));
                        }
                    }
                    i9 = i2;
                    i11 = i3;
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 29:
                    z = false;
                    xd6.y(iArr[i10], (List) unsafe.getObject(obj, j), pm4Var, false);
                    i9 = i9;
                    i11 = i11;
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 30:
                    z = false;
                    xd6.o(iArr[i10], (List) unsafe.getObject(obj, j), pm4Var, false);
                    i9 = i9;
                    i11 = i11;
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 31:
                    z = false;
                    xd6.u(iArr[i10], (List) unsafe.getObject(obj, j), pm4Var, false);
                    i9 = i9;
                    i11 = i11;
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 32:
                    z = false;
                    xd6.v(iArr[i10], (List) unsafe.getObject(obj, j), pm4Var, false);
                    i9 = i9;
                    i11 = i11;
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 33:
                    z = false;
                    xd6.w(iArr[i10], (List) unsafe.getObject(obj, j), pm4Var, false);
                    i9 = i9;
                    i11 = i11;
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 34:
                    z = false;
                    xd6.x(iArr[i10], (List) unsafe.getObject(obj, j), pm4Var, false);
                    i9 = i9;
                    i11 = i11;
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 35:
                    i2 = i9;
                    i3 = i11;
                    xd6.n(iArr[i10], (List) unsafe.getObject(obj, j), pm4Var, true);
                    i9 = i2;
                    i11 = i3;
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 36:
                    i2 = i9;
                    i3 = i11;
                    xd6.r(iArr[i10], (List) unsafe.getObject(obj, j), pm4Var, true);
                    i9 = i2;
                    i11 = i3;
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 37:
                    i2 = i9;
                    i3 = i11;
                    xd6.t(iArr[i10], (List) unsafe.getObject(obj, j), pm4Var, true);
                    i9 = i2;
                    i11 = i3;
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 38:
                    i2 = i9;
                    i3 = i11;
                    xd6.z(iArr[i10], (List) unsafe.getObject(obj, j), pm4Var, true);
                    i9 = i2;
                    i11 = i3;
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 39:
                    i2 = i9;
                    i3 = i11;
                    xd6.s(iArr[i10], (List) unsafe.getObject(obj, j), pm4Var, true);
                    i9 = i2;
                    i11 = i3;
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 40:
                    i2 = i9;
                    i3 = i11;
                    xd6.q(iArr[i10], (List) unsafe.getObject(obj, j), pm4Var, true);
                    i9 = i2;
                    i11 = i3;
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 41:
                    i2 = i9;
                    i3 = i11;
                    xd6.p(iArr[i10], (List) unsafe.getObject(obj, j), pm4Var, true);
                    i9 = i2;
                    i11 = i3;
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 42:
                    i2 = i9;
                    i3 = i11;
                    xd6.m(iArr[i10], (List) unsafe.getObject(obj, j), pm4Var, true);
                    i9 = i2;
                    i11 = i3;
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 43:
                    i2 = i9;
                    i3 = i11;
                    xd6.y(iArr[i10], (List) unsafe.getObject(obj, j), pm4Var, true);
                    i9 = i2;
                    i11 = i3;
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 44:
                    i2 = i9;
                    i3 = i11;
                    xd6.o(iArr[i10], (List) unsafe.getObject(obj, j), pm4Var, true);
                    i9 = i2;
                    i11 = i3;
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 45:
                    i2 = i9;
                    i3 = i11;
                    xd6.u(iArr[i10], (List) unsafe.getObject(obj, j), pm4Var, true);
                    i9 = i2;
                    i11 = i3;
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 46:
                    i2 = i9;
                    i3 = i11;
                    xd6.v(iArr[i10], (List) unsafe.getObject(obj, j), pm4Var, true);
                    i9 = i2;
                    i11 = i3;
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 47:
                    i2 = i9;
                    i3 = i11;
                    xd6.w(iArr[i10], (List) unsafe.getObject(obj, j), pm4Var, true);
                    i9 = i2;
                    i11 = i3;
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 48:
                    i2 = i9;
                    i3 = i11;
                    xd6.x(iArr[i10], (List) unsafe.getObject(obj, j), pm4Var, true);
                    i9 = i2;
                    i11 = i3;
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 49:
                    i2 = i9;
                    i3 = i11;
                    int i23 = iArr[i10];
                    List list4 = (List) unsafe.getObject(obj, j);
                    ud6 ud6VarM2 = tc4Var.m(i10);
                    Class cls4 = xd6.a;
                    if (list4 != null && !list4.isEmpty()) {
                        pm4Var.getClass();
                        for (int i24 = 0; i24 < list4.size(); i24++) {
                            pm4Var.v(i23, list4.get(i24), ud6VarM2);
                        }
                    }
                    i9 = i2;
                    i11 = i3;
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 50:
                    Object object2 = unsafe.getObject(obj, j);
                    if (object2 != null) {
                        int i25 = 2;
                        Object obj2 = tc4Var.b[(i10 / 3) * 2];
                        tc4Var.m.getClass();
                        n21 n21Var = ((n14) obj2).a;
                        b58 b58Var = (b58) n21Var.y;
                        b58 b58Var2 = (b58) n21Var.x;
                        vk0 vk0Var3 = (vk0) pm4Var.y;
                        vk0Var3.getClass();
                        Iterator it = ((o14) object2).entrySet().iterator();
                        while (it.hasNext()) {
                            Map.Entry entry = (Map.Entry) it.next();
                            vk0Var3.B(i12, i25);
                            int i26 = i25;
                            Object key = entry.getKey();
                            int i27 = i13;
                            Object value = entry.getValue();
                            int i28 = p32.c;
                            int iH2 = vk0.h(i27);
                            int i29 = i9;
                            v48 v48Var = b58.A;
                            if (b58Var2 == v48Var) {
                                iH2 *= 2;
                            }
                            int i30 = i11;
                            switch (b58Var2.ordinal()) {
                                case 0:
                                    ((Double) key).getClass();
                                    iJ = 8;
                                    i6 = iJ + iH2;
                                    iH = vk0.h(i26);
                                    if (b58Var == v48Var) {
                                        iH *= 2;
                                    }
                                    switch (b58Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iJ2 = 8;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key2 = entry.getKey();
                                            Object value2 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key2);
                                            p32.b(vk0Var3, b58Var, i26, value2);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                                            ((Float) value).getClass();
                                            iJ2 = 4;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key3 = entry.getKey();
                                            Object value3 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key3);
                                            p32.b(vk0Var3, b58Var, i26, value3);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 2:
                                            i6 = i6;
                                            iJ2 = vk0.j(((Long) value).longValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key4 = entry.getKey();
                                            Object value4 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key4);
                                            p32.b(vk0Var3, b58Var, i26, value4);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 3:
                                            i6 = i6;
                                            iJ2 = vk0.j(((Long) value).longValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key5 = entry.getKey();
                                            Object value5 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key5);
                                            p32.b(vk0Var3, b58Var, i26, value5);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 4:
                                            i6 = i6;
                                            iJ2 = vk0.j(((Integer) value).intValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key6 = entry.getKey();
                                            Object value6 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key6);
                                            p32.b(vk0Var3, b58Var, i26, value6);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iJ2 = 8;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key7 = entry.getKey();
                                            Object value7 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key7);
                                            p32.b(vk0Var3, b58Var, i26, value7);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iJ2 = 4;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key8 = entry.getKey();
                                            Object value8 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key8);
                                            p32.b(vk0Var3, b58Var, i26, value8);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 7:
                                            i6 = i6;
                                            ((Boolean) value).getClass();
                                            iJ2 = i27;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key9 = entry.getKey();
                                            Object value9 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key9);
                                            p32.b(vk0Var3, b58Var, i26, value9);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 8:
                                            i6 = i6;
                                            if (value instanceof u80) {
                                                size2 = ((u80) value).size();
                                                i7 = vk0.i(size2);
                                                iJ2 = size2 + i7;
                                            } else {
                                                iJ2 = vk0.g((String) value);
                                            }
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key10 = entry.getKey();
                                            Object value10 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key10);
                                            p32.b(vk0Var3, b58Var, i26, value10);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 9:
                                            i6 = i6;
                                            iJ2 = ((yl2) ((t3) value)).a(null);
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11 = entry.getKey();
                                            Object value11 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11);
                                            p32.b(vk0Var3, b58Var, i26, value11);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 10:
                                            i6 = i6;
                                            size2 = ((yl2) ((t3) value)).a(null);
                                            i7 = vk0.i(size2);
                                            iJ2 = size2 + i7;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key12 = entry.getKey();
                                            Object value12 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key12);
                                            p32.b(vk0Var3, b58Var, i26, value12);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 11:
                                            i6 = i6;
                                            if (value instanceof u80) {
                                                size2 = ((u80) value).size();
                                                i7 = vk0.i(size2);
                                            } else {
                                                size2 = ((byte[]) value).length;
                                                i7 = vk0.i(size2);
                                            }
                                            iJ2 = size2 + i7;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key13 = entry.getKey();
                                            Object value13 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key13);
                                            p32.b(vk0Var3, b58Var, i26, value13);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 12:
                                            i6 = i6;
                                            iJ2 = vk0.i(((Integer) value).intValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key14 = entry.getKey();
                                            Object value14 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key14);
                                            p32.b(vk0Var3, b58Var, i26, value14);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 13:
                                            i6 = i6;
                                            iJ2 = vk0.j(((Integer) value).intValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key15 = entry.getKey();
                                            Object value15 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key15);
                                            p32.b(vk0Var3, b58Var, i26, value15);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iJ2 = 4;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key16 = entry.getKey();
                                            Object value16 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key16);
                                            p32.b(vk0Var3, b58Var, i26, value16);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iJ2 = 8;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key17 = entry.getKey();
                                            Object value17 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key17);
                                            p32.b(vk0Var3, b58Var, i26, value17);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 16:
                                            int iIntValue = ((Integer) value).intValue();
                                            iJ2 = vk0.i((iIntValue >> 31) ^ (iIntValue << 1));
                                            i6 = i6;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key18 = entry.getKey();
                                            Object value18 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key18);
                                            p32.b(vk0Var3, b58Var, i26, value18);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 17:
                                            long jLongValue = ((Long) value).longValue();
                                            iJ2 = vk0.j((jLongValue << i27) ^ (jLongValue >> 63));
                                            i6 = i6;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key19 = entry.getKey();
                                            Object value19 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key19);
                                            p32.b(vk0Var3, b58Var, i26, value19);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        default:
                                            of7.n("There is no way to get here, but the compiler thinks otherwise.");
                                            break;
                                    }
                                    break;
                                case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                                    ((Float) key).getClass();
                                    iJ = 4;
                                    i6 = iJ + iH2;
                                    iH = vk0.h(i26);
                                    if (b58Var == v48Var) {
                                        iH *= 2;
                                    }
                                    switch (b58Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iJ2 = 8;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key110 = entry.getKey();
                                            Object value110 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key110);
                                            p32.b(vk0Var3, b58Var, i26, value110);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                                            ((Float) value).getClass();
                                            iJ2 = 4;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111 = entry.getKey();
                                            Object value111 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111);
                                            p32.b(vk0Var3, b58Var, i26, value111);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 2:
                                            i6 = i6;
                                            iJ2 = vk0.j(((Long) value).longValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key112 = entry.getKey();
                                            Object value112 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key112);
                                            p32.b(vk0Var3, b58Var, i26, value112);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 3:
                                            i6 = i6;
                                            iJ2 = vk0.j(((Long) value).longValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key113 = entry.getKey();
                                            Object value113 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key113);
                                            p32.b(vk0Var3, b58Var, i26, value113);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 4:
                                            i6 = i6;
                                            iJ2 = vk0.j(((Integer) value).intValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key114 = entry.getKey();
                                            Object value114 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key114);
                                            p32.b(vk0Var3, b58Var, i26, value114);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iJ2 = 8;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key115 = entry.getKey();
                                            Object value115 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key115);
                                            p32.b(vk0Var3, b58Var, i26, value115);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iJ2 = 4;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key116 = entry.getKey();
                                            Object value116 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key116);
                                            p32.b(vk0Var3, b58Var, i26, value116);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 7:
                                            i6 = i6;
                                            ((Boolean) value).getClass();
                                            iJ2 = i27;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key117 = entry.getKey();
                                            Object value117 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key117);
                                            p32.b(vk0Var3, b58Var, i26, value117);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 8:
                                            i6 = i6;
                                            if (value instanceof u80) {
                                                size2 = ((u80) value).size();
                                                i7 = vk0.i(size2);
                                                iJ2 = size2 + i7;
                                            } else {
                                                iJ2 = vk0.g((String) value);
                                            }
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key118 = entry.getKey();
                                            Object value118 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key118);
                                            p32.b(vk0Var3, b58Var, i26, value118);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 9:
                                            i6 = i6;
                                            iJ2 = ((yl2) ((t3) value)).a(null);
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key119 = entry.getKey();
                                            Object value119 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key119);
                                            p32.b(vk0Var3, b58Var, i26, value119);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 10:
                                            i6 = i6;
                                            size2 = ((yl2) ((t3) value)).a(null);
                                            i7 = vk0.i(size2);
                                            iJ2 = size2 + i7;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1110 = entry.getKey();
                                            Object value1110 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1110);
                                            p32.b(vk0Var3, b58Var, i26, value1110);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 11:
                                            i6 = i6;
                                            if (value instanceof u80) {
                                                size2 = ((u80) value).size();
                                                i7 = vk0.i(size2);
                                            } else {
                                                size2 = ((byte[]) value).length;
                                                i7 = vk0.i(size2);
                                            }
                                            iJ2 = size2 + i7;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111 = entry.getKey();
                                            Object value1111 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111);
                                            p32.b(vk0Var3, b58Var, i26, value1111);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 12:
                                            i6 = i6;
                                            iJ2 = vk0.i(((Integer) value).intValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1112 = entry.getKey();
                                            Object value1112 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1112);
                                            p32.b(vk0Var3, b58Var, i26, value1112);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 13:
                                            i6 = i6;
                                            iJ2 = vk0.j(((Integer) value).intValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1113 = entry.getKey();
                                            Object value1113 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1113);
                                            p32.b(vk0Var3, b58Var, i26, value1113);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iJ2 = 4;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1114 = entry.getKey();
                                            Object value1114 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1114);
                                            p32.b(vk0Var3, b58Var, i26, value1114);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iJ2 = 8;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1115 = entry.getKey();
                                            Object value1115 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1115);
                                            p32.b(vk0Var3, b58Var, i26, value1115);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 16:
                                            int iIntValue2 = ((Integer) value).intValue();
                                            iJ2 = vk0.i((iIntValue2 >> 31) ^ (iIntValue2 << 1));
                                            i6 = i6;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1116 = entry.getKey();
                                            Object value1116 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1116);
                                            p32.b(vk0Var3, b58Var, i26, value1116);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 17:
                                            long jLongValue2 = ((Long) value).longValue();
                                            iJ2 = vk0.j((jLongValue2 << i27) ^ (jLongValue2 >> 63));
                                            i6 = i6;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1117 = entry.getKey();
                                            Object value1117 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1117);
                                            p32.b(vk0Var3, b58Var, i26, value1117);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        default:
                                            of7.n("There is no way to get here, but the compiler thinks otherwise.");
                                            break;
                                    }
                                    break;
                                case 2:
                                    it = it;
                                    iJ = vk0.j(((Long) key).longValue());
                                    i6 = iJ + iH2;
                                    iH = vk0.h(i26);
                                    if (b58Var == v48Var) {
                                        iH *= 2;
                                    }
                                    switch (b58Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iJ2 = 8;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1118 = entry.getKey();
                                            Object value1118 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1118);
                                            p32.b(vk0Var3, b58Var, i26, value1118);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                                            ((Float) value).getClass();
                                            iJ2 = 4;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1119 = entry.getKey();
                                            Object value1119 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1119);
                                            p32.b(vk0Var3, b58Var, i26, value1119);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 2:
                                            i6 = i6;
                                            iJ2 = vk0.j(((Long) value).longValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11110 = entry.getKey();
                                            Object value11110 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11110);
                                            p32.b(vk0Var3, b58Var, i26, value11110);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 3:
                                            i6 = i6;
                                            iJ2 = vk0.j(((Long) value).longValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111 = entry.getKey();
                                            Object value11111 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111);
                                            p32.b(vk0Var3, b58Var, i26, value11111);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 4:
                                            i6 = i6;
                                            iJ2 = vk0.j(((Integer) value).intValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11112 = entry.getKey();
                                            Object value11112 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11112);
                                            p32.b(vk0Var3, b58Var, i26, value11112);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iJ2 = 8;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11113 = entry.getKey();
                                            Object value11113 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11113);
                                            p32.b(vk0Var3, b58Var, i26, value11113);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iJ2 = 4;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11114 = entry.getKey();
                                            Object value11114 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11114);
                                            p32.b(vk0Var3, b58Var, i26, value11114);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 7:
                                            i6 = i6;
                                            ((Boolean) value).getClass();
                                            iJ2 = i27;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11115 = entry.getKey();
                                            Object value11115 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11115);
                                            p32.b(vk0Var3, b58Var, i26, value11115);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 8:
                                            i6 = i6;
                                            if (value instanceof u80) {
                                                size2 = ((u80) value).size();
                                                i7 = vk0.i(size2);
                                                iJ2 = size2 + i7;
                                            } else {
                                                iJ2 = vk0.g((String) value);
                                            }
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11116 = entry.getKey();
                                            Object value11116 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11116);
                                            p32.b(vk0Var3, b58Var, i26, value11116);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 9:
                                            i6 = i6;
                                            iJ2 = ((yl2) ((t3) value)).a(null);
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11117 = entry.getKey();
                                            Object value11117 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11117);
                                            p32.b(vk0Var3, b58Var, i26, value11117);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 10:
                                            i6 = i6;
                                            size2 = ((yl2) ((t3) value)).a(null);
                                            i7 = vk0.i(size2);
                                            iJ2 = size2 + i7;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11118 = entry.getKey();
                                            Object value11118 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11118);
                                            p32.b(vk0Var3, b58Var, i26, value11118);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 11:
                                            i6 = i6;
                                            if (value instanceof u80) {
                                                size2 = ((u80) value).size();
                                                i7 = vk0.i(size2);
                                            } else {
                                                size2 = ((byte[]) value).length;
                                                i7 = vk0.i(size2);
                                            }
                                            iJ2 = size2 + i7;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11119 = entry.getKey();
                                            Object value11119 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11119);
                                            p32.b(vk0Var3, b58Var, i26, value11119);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 12:
                                            i6 = i6;
                                            iJ2 = vk0.i(((Integer) value).intValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111110 = entry.getKey();
                                            Object value111110 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111110);
                                            p32.b(vk0Var3, b58Var, i26, value111110);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 13:
                                            i6 = i6;
                                            iJ2 = vk0.j(((Integer) value).intValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111111 = entry.getKey();
                                            Object value111111 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111111);
                                            p32.b(vk0Var3, b58Var, i26, value111111);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iJ2 = 4;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111112 = entry.getKey();
                                            Object value111112 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111112);
                                            p32.b(vk0Var3, b58Var, i26, value111112);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iJ2 = 8;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111113 = entry.getKey();
                                            Object value111113 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111113);
                                            p32.b(vk0Var3, b58Var, i26, value111113);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 16:
                                            int iIntValue3 = ((Integer) value).intValue();
                                            iJ2 = vk0.i((iIntValue3 >> 31) ^ (iIntValue3 << 1));
                                            i6 = i6;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111114 = entry.getKey();
                                            Object value111114 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111114);
                                            p32.b(vk0Var3, b58Var, i26, value111114);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 17:
                                            long jLongValue3 = ((Long) value).longValue();
                                            iJ2 = vk0.j((jLongValue3 << i27) ^ (jLongValue3 >> 63));
                                            i6 = i6;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111115 = entry.getKey();
                                            Object value111115 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111115);
                                            p32.b(vk0Var3, b58Var, i26, value111115);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        default:
                                            of7.n("There is no way to get here, but the compiler thinks otherwise.");
                                            break;
                                    }
                                    break;
                                case 3:
                                    it = it;
                                    iJ = vk0.j(((Long) key).longValue());
                                    i6 = iJ + iH2;
                                    iH = vk0.h(i26);
                                    if (b58Var == v48Var) {
                                        iH *= 2;
                                    }
                                    switch (b58Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iJ2 = 8;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111116 = entry.getKey();
                                            Object value111116 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111116);
                                            p32.b(vk0Var3, b58Var, i26, value111116);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                                            ((Float) value).getClass();
                                            iJ2 = 4;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111117 = entry.getKey();
                                            Object value111117 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111117);
                                            p32.b(vk0Var3, b58Var, i26, value111117);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 2:
                                            i6 = i6;
                                            iJ2 = vk0.j(((Long) value).longValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111118 = entry.getKey();
                                            Object value111118 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111118);
                                            p32.b(vk0Var3, b58Var, i26, value111118);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 3:
                                            i6 = i6;
                                            iJ2 = vk0.j(((Long) value).longValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111119 = entry.getKey();
                                            Object value111119 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111119);
                                            p32.b(vk0Var3, b58Var, i26, value111119);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 4:
                                            i6 = i6;
                                            iJ2 = vk0.j(((Integer) value).intValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111110 = entry.getKey();
                                            Object value1111110 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111110);
                                            p32.b(vk0Var3, b58Var, i26, value1111110);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iJ2 = 8;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111111 = entry.getKey();
                                            Object value1111111 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111111);
                                            p32.b(vk0Var3, b58Var, i26, value1111111);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iJ2 = 4;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111112 = entry.getKey();
                                            Object value1111112 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111112);
                                            p32.b(vk0Var3, b58Var, i26, value1111112);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 7:
                                            i6 = i6;
                                            ((Boolean) value).getClass();
                                            iJ2 = i27;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111113 = entry.getKey();
                                            Object value1111113 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111113);
                                            p32.b(vk0Var3, b58Var, i26, value1111113);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 8:
                                            i6 = i6;
                                            if (value instanceof u80) {
                                                size2 = ((u80) value).size();
                                                i7 = vk0.i(size2);
                                                iJ2 = size2 + i7;
                                            } else {
                                                iJ2 = vk0.g((String) value);
                                            }
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111114 = entry.getKey();
                                            Object value1111114 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111114);
                                            p32.b(vk0Var3, b58Var, i26, value1111114);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 9:
                                            i6 = i6;
                                            iJ2 = ((yl2) ((t3) value)).a(null);
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111115 = entry.getKey();
                                            Object value1111115 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111115);
                                            p32.b(vk0Var3, b58Var, i26, value1111115);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 10:
                                            i6 = i6;
                                            size2 = ((yl2) ((t3) value)).a(null);
                                            i7 = vk0.i(size2);
                                            iJ2 = size2 + i7;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111116 = entry.getKey();
                                            Object value1111116 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111116);
                                            p32.b(vk0Var3, b58Var, i26, value1111116);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 11:
                                            i6 = i6;
                                            if (value instanceof u80) {
                                                size2 = ((u80) value).size();
                                                i7 = vk0.i(size2);
                                            } else {
                                                size2 = ((byte[]) value).length;
                                                i7 = vk0.i(size2);
                                            }
                                            iJ2 = size2 + i7;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111117 = entry.getKey();
                                            Object value1111117 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111117);
                                            p32.b(vk0Var3, b58Var, i26, value1111117);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 12:
                                            i6 = i6;
                                            iJ2 = vk0.i(((Integer) value).intValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111118 = entry.getKey();
                                            Object value1111118 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111118);
                                            p32.b(vk0Var3, b58Var, i26, value1111118);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 13:
                                            i6 = i6;
                                            iJ2 = vk0.j(((Integer) value).intValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111119 = entry.getKey();
                                            Object value1111119 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111119);
                                            p32.b(vk0Var3, b58Var, i26, value1111119);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iJ2 = 4;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111110 = entry.getKey();
                                            Object value11111110 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111110);
                                            p32.b(vk0Var3, b58Var, i26, value11111110);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iJ2 = 8;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111111 = entry.getKey();
                                            Object value11111111 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111111);
                                            p32.b(vk0Var3, b58Var, i26, value11111111);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 16:
                                            int iIntValue4 = ((Integer) value).intValue();
                                            iJ2 = vk0.i((iIntValue4 >> 31) ^ (iIntValue4 << 1));
                                            i6 = i6;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111112 = entry.getKey();
                                            Object value11111112 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111112);
                                            p32.b(vk0Var3, b58Var, i26, value11111112);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 17:
                                            long jLongValue4 = ((Long) value).longValue();
                                            iJ2 = vk0.j((jLongValue4 << i27) ^ (jLongValue4 >> 63));
                                            i6 = i6;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111113 = entry.getKey();
                                            Object value11111113 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111113);
                                            p32.b(vk0Var3, b58Var, i26, value11111113);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        default:
                                            of7.n("There is no way to get here, but the compiler thinks otherwise.");
                                            break;
                                    }
                                    break;
                                case 4:
                                    it = it;
                                    iJ = vk0.j(((Integer) key).intValue());
                                    i6 = iJ + iH2;
                                    iH = vk0.h(i26);
                                    if (b58Var == v48Var) {
                                        iH *= 2;
                                    }
                                    switch (b58Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iJ2 = 8;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111114 = entry.getKey();
                                            Object value11111114 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111114);
                                            p32.b(vk0Var3, b58Var, i26, value11111114);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                                            ((Float) value).getClass();
                                            iJ2 = 4;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111115 = entry.getKey();
                                            Object value11111115 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111115);
                                            p32.b(vk0Var3, b58Var, i26, value11111115);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 2:
                                            i6 = i6;
                                            iJ2 = vk0.j(((Long) value).longValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111116 = entry.getKey();
                                            Object value11111116 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111116);
                                            p32.b(vk0Var3, b58Var, i26, value11111116);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 3:
                                            i6 = i6;
                                            iJ2 = vk0.j(((Long) value).longValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111117 = entry.getKey();
                                            Object value11111117 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111117);
                                            p32.b(vk0Var3, b58Var, i26, value11111117);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 4:
                                            i6 = i6;
                                            iJ2 = vk0.j(((Integer) value).intValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111118 = entry.getKey();
                                            Object value11111118 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111118);
                                            p32.b(vk0Var3, b58Var, i26, value11111118);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iJ2 = 8;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111119 = entry.getKey();
                                            Object value11111119 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111119);
                                            p32.b(vk0Var3, b58Var, i26, value11111119);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iJ2 = 4;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111111110 = entry.getKey();
                                            Object value111111110 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111111110);
                                            p32.b(vk0Var3, b58Var, i26, value111111110);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 7:
                                            i6 = i6;
                                            ((Boolean) value).getClass();
                                            iJ2 = i27;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111111111 = entry.getKey();
                                            Object value111111111 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111111111);
                                            p32.b(vk0Var3, b58Var, i26, value111111111);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 8:
                                            i6 = i6;
                                            if (value instanceof u80) {
                                                size2 = ((u80) value).size();
                                                i7 = vk0.i(size2);
                                                iJ2 = size2 + i7;
                                            } else {
                                                iJ2 = vk0.g((String) value);
                                            }
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111111112 = entry.getKey();
                                            Object value111111112 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111111112);
                                            p32.b(vk0Var3, b58Var, i26, value111111112);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 9:
                                            i6 = i6;
                                            iJ2 = ((yl2) ((t3) value)).a(null);
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111111113 = entry.getKey();
                                            Object value111111113 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111111113);
                                            p32.b(vk0Var3, b58Var, i26, value111111113);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 10:
                                            i6 = i6;
                                            size2 = ((yl2) ((t3) value)).a(null);
                                            i7 = vk0.i(size2);
                                            iJ2 = size2 + i7;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111111114 = entry.getKey();
                                            Object value111111114 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111111114);
                                            p32.b(vk0Var3, b58Var, i26, value111111114);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 11:
                                            i6 = i6;
                                            if (value instanceof u80) {
                                                size2 = ((u80) value).size();
                                                i7 = vk0.i(size2);
                                            } else {
                                                size2 = ((byte[]) value).length;
                                                i7 = vk0.i(size2);
                                            }
                                            iJ2 = size2 + i7;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111111115 = entry.getKey();
                                            Object value111111115 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111111115);
                                            p32.b(vk0Var3, b58Var, i26, value111111115);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 12:
                                            i6 = i6;
                                            iJ2 = vk0.i(((Integer) value).intValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111111116 = entry.getKey();
                                            Object value111111116 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111111116);
                                            p32.b(vk0Var3, b58Var, i26, value111111116);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 13:
                                            i6 = i6;
                                            iJ2 = vk0.j(((Integer) value).intValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111111117 = entry.getKey();
                                            Object value111111117 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111111117);
                                            p32.b(vk0Var3, b58Var, i26, value111111117);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iJ2 = 4;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111111118 = entry.getKey();
                                            Object value111111118 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111111118);
                                            p32.b(vk0Var3, b58Var, i26, value111111118);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iJ2 = 8;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111111119 = entry.getKey();
                                            Object value111111119 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111111119);
                                            p32.b(vk0Var3, b58Var, i26, value111111119);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 16:
                                            int iIntValue5 = ((Integer) value).intValue();
                                            iJ2 = vk0.i((iIntValue5 >> 31) ^ (iIntValue5 << 1));
                                            i6 = i6;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111111110 = entry.getKey();
                                            Object value1111111110 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111111110);
                                            p32.b(vk0Var3, b58Var, i26, value1111111110);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 17:
                                            long jLongValue5 = ((Long) value).longValue();
                                            iJ2 = vk0.j((jLongValue5 << i27) ^ (jLongValue5 >> 63));
                                            i6 = i6;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111111111 = entry.getKey();
                                            Object value1111111111 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111111111);
                                            p32.b(vk0Var3, b58Var, i26, value1111111111);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        default:
                                            of7.n("There is no way to get here, but the compiler thinks otherwise.");
                                            break;
                                    }
                                    break;
                                case 5:
                                    ((Long) key).getClass();
                                    iJ = 8;
                                    i6 = iJ + iH2;
                                    iH = vk0.h(i26);
                                    if (b58Var == v48Var) {
                                        iH *= 2;
                                    }
                                    switch (b58Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iJ2 = 8;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111111112 = entry.getKey();
                                            Object value1111111112 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111111112);
                                            p32.b(vk0Var3, b58Var, i26, value1111111112);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                                            ((Float) value).getClass();
                                            iJ2 = 4;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111111113 = entry.getKey();
                                            Object value1111111113 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111111113);
                                            p32.b(vk0Var3, b58Var, i26, value1111111113);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 2:
                                            i6 = i6;
                                            iJ2 = vk0.j(((Long) value).longValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111111114 = entry.getKey();
                                            Object value1111111114 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111111114);
                                            p32.b(vk0Var3, b58Var, i26, value1111111114);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 3:
                                            i6 = i6;
                                            iJ2 = vk0.j(((Long) value).longValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111111115 = entry.getKey();
                                            Object value1111111115 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111111115);
                                            p32.b(vk0Var3, b58Var, i26, value1111111115);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 4:
                                            i6 = i6;
                                            iJ2 = vk0.j(((Integer) value).intValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111111116 = entry.getKey();
                                            Object value1111111116 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111111116);
                                            p32.b(vk0Var3, b58Var, i26, value1111111116);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iJ2 = 8;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111111117 = entry.getKey();
                                            Object value1111111117 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111111117);
                                            p32.b(vk0Var3, b58Var, i26, value1111111117);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iJ2 = 4;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111111118 = entry.getKey();
                                            Object value1111111118 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111111118);
                                            p32.b(vk0Var3, b58Var, i26, value1111111118);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 7:
                                            i6 = i6;
                                            ((Boolean) value).getClass();
                                            iJ2 = i27;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111111119 = entry.getKey();
                                            Object value1111111119 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111111119);
                                            p32.b(vk0Var3, b58Var, i26, value1111111119);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 8:
                                            i6 = i6;
                                            if (value instanceof u80) {
                                                size2 = ((u80) value).size();
                                                i7 = vk0.i(size2);
                                                iJ2 = size2 + i7;
                                            } else {
                                                iJ2 = vk0.g((String) value);
                                            }
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111111110 = entry.getKey();
                                            Object value11111111110 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111111110);
                                            p32.b(vk0Var3, b58Var, i26, value11111111110);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 9:
                                            i6 = i6;
                                            iJ2 = ((yl2) ((t3) value)).a(null);
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111111111 = entry.getKey();
                                            Object value11111111111 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111111111);
                                            p32.b(vk0Var3, b58Var, i26, value11111111111);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 10:
                                            i6 = i6;
                                            size2 = ((yl2) ((t3) value)).a(null);
                                            i7 = vk0.i(size2);
                                            iJ2 = size2 + i7;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111111112 = entry.getKey();
                                            Object value11111111112 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111111112);
                                            p32.b(vk0Var3, b58Var, i26, value11111111112);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 11:
                                            i6 = i6;
                                            if (value instanceof u80) {
                                                size2 = ((u80) value).size();
                                                i7 = vk0.i(size2);
                                            } else {
                                                size2 = ((byte[]) value).length;
                                                i7 = vk0.i(size2);
                                            }
                                            iJ2 = size2 + i7;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111111113 = entry.getKey();
                                            Object value11111111113 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111111113);
                                            p32.b(vk0Var3, b58Var, i26, value11111111113);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 12:
                                            i6 = i6;
                                            iJ2 = vk0.i(((Integer) value).intValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111111114 = entry.getKey();
                                            Object value11111111114 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111111114);
                                            p32.b(vk0Var3, b58Var, i26, value11111111114);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 13:
                                            i6 = i6;
                                            iJ2 = vk0.j(((Integer) value).intValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111111115 = entry.getKey();
                                            Object value11111111115 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111111115);
                                            p32.b(vk0Var3, b58Var, i26, value11111111115);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iJ2 = 4;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111111116 = entry.getKey();
                                            Object value11111111116 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111111116);
                                            p32.b(vk0Var3, b58Var, i26, value11111111116);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iJ2 = 8;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111111117 = entry.getKey();
                                            Object value11111111117 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111111117);
                                            p32.b(vk0Var3, b58Var, i26, value11111111117);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 16:
                                            int iIntValue6 = ((Integer) value).intValue();
                                            iJ2 = vk0.i((iIntValue6 >> 31) ^ (iIntValue6 << 1));
                                            i6 = i6;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111111118 = entry.getKey();
                                            Object value11111111118 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111111118);
                                            p32.b(vk0Var3, b58Var, i26, value11111111118);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 17:
                                            long jLongValue6 = ((Long) value).longValue();
                                            iJ2 = vk0.j((jLongValue6 << i27) ^ (jLongValue6 >> 63));
                                            i6 = i6;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111111119 = entry.getKey();
                                            Object value11111111119 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111111119);
                                            p32.b(vk0Var3, b58Var, i26, value11111111119);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        default:
                                            of7.n("There is no way to get here, but the compiler thinks otherwise.");
                                            break;
                                    }
                                    break;
                                case 6:
                                    ((Integer) key).getClass();
                                    iJ = 4;
                                    i6 = iJ + iH2;
                                    iH = vk0.h(i26);
                                    if (b58Var == v48Var) {
                                        iH *= 2;
                                    }
                                    switch (b58Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iJ2 = 8;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111111111110 = entry.getKey();
                                            Object value111111111110 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111111111110);
                                            p32.b(vk0Var3, b58Var, i26, value111111111110);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                                            ((Float) value).getClass();
                                            iJ2 = 4;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111111111111 = entry.getKey();
                                            Object value111111111111 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111111111111);
                                            p32.b(vk0Var3, b58Var, i26, value111111111111);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 2:
                                            i6 = i6;
                                            iJ2 = vk0.j(((Long) value).longValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111111111112 = entry.getKey();
                                            Object value111111111112 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111111111112);
                                            p32.b(vk0Var3, b58Var, i26, value111111111112);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 3:
                                            i6 = i6;
                                            iJ2 = vk0.j(((Long) value).longValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111111111113 = entry.getKey();
                                            Object value111111111113 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111111111113);
                                            p32.b(vk0Var3, b58Var, i26, value111111111113);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 4:
                                            i6 = i6;
                                            iJ2 = vk0.j(((Integer) value).intValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111111111114 = entry.getKey();
                                            Object value111111111114 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111111111114);
                                            p32.b(vk0Var3, b58Var, i26, value111111111114);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iJ2 = 8;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111111111115 = entry.getKey();
                                            Object value111111111115 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111111111115);
                                            p32.b(vk0Var3, b58Var, i26, value111111111115);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iJ2 = 4;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111111111116 = entry.getKey();
                                            Object value111111111116 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111111111116);
                                            p32.b(vk0Var3, b58Var, i26, value111111111116);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 7:
                                            i6 = i6;
                                            ((Boolean) value).getClass();
                                            iJ2 = i27;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111111111117 = entry.getKey();
                                            Object value111111111117 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111111111117);
                                            p32.b(vk0Var3, b58Var, i26, value111111111117);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 8:
                                            i6 = i6;
                                            if (value instanceof u80) {
                                                size2 = ((u80) value).size();
                                                i7 = vk0.i(size2);
                                                iJ2 = size2 + i7;
                                            } else {
                                                iJ2 = vk0.g((String) value);
                                            }
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111111111118 = entry.getKey();
                                            Object value111111111118 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111111111118);
                                            p32.b(vk0Var3, b58Var, i26, value111111111118);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 9:
                                            i6 = i6;
                                            iJ2 = ((yl2) ((t3) value)).a(null);
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111111111119 = entry.getKey();
                                            Object value111111111119 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111111111119);
                                            p32.b(vk0Var3, b58Var, i26, value111111111119);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 10:
                                            i6 = i6;
                                            size2 = ((yl2) ((t3) value)).a(null);
                                            i7 = vk0.i(size2);
                                            iJ2 = size2 + i7;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111111111110 = entry.getKey();
                                            Object value1111111111110 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111111111110);
                                            p32.b(vk0Var3, b58Var, i26, value1111111111110);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 11:
                                            i6 = i6;
                                            if (value instanceof u80) {
                                                size2 = ((u80) value).size();
                                                i7 = vk0.i(size2);
                                            } else {
                                                size2 = ((byte[]) value).length;
                                                i7 = vk0.i(size2);
                                            }
                                            iJ2 = size2 + i7;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111111111111 = entry.getKey();
                                            Object value1111111111111 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111111111111);
                                            p32.b(vk0Var3, b58Var, i26, value1111111111111);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 12:
                                            i6 = i6;
                                            iJ2 = vk0.i(((Integer) value).intValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111111111112 = entry.getKey();
                                            Object value1111111111112 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111111111112);
                                            p32.b(vk0Var3, b58Var, i26, value1111111111112);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 13:
                                            i6 = i6;
                                            iJ2 = vk0.j(((Integer) value).intValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111111111113 = entry.getKey();
                                            Object value1111111111113 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111111111113);
                                            p32.b(vk0Var3, b58Var, i26, value1111111111113);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iJ2 = 4;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111111111114 = entry.getKey();
                                            Object value1111111111114 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111111111114);
                                            p32.b(vk0Var3, b58Var, i26, value1111111111114);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iJ2 = 8;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111111111115 = entry.getKey();
                                            Object value1111111111115 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111111111115);
                                            p32.b(vk0Var3, b58Var, i26, value1111111111115);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 16:
                                            int iIntValue7 = ((Integer) value).intValue();
                                            iJ2 = vk0.i((iIntValue7 >> 31) ^ (iIntValue7 << 1));
                                            i6 = i6;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111111111116 = entry.getKey();
                                            Object value1111111111116 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111111111116);
                                            p32.b(vk0Var3, b58Var, i26, value1111111111116);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 17:
                                            long jLongValue7 = ((Long) value).longValue();
                                            iJ2 = vk0.j((jLongValue7 << i27) ^ (jLongValue7 >> 63));
                                            i6 = i6;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111111111117 = entry.getKey();
                                            Object value1111111111117 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111111111117);
                                            p32.b(vk0Var3, b58Var, i26, value1111111111117);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        default:
                                            of7.n("There is no way to get here, but the compiler thinks otherwise.");
                                            break;
                                    }
                                    break;
                                case 7:
                                    it = it;
                                    ((Boolean) key).getClass();
                                    iJ = i27;
                                    i6 = iJ + iH2;
                                    iH = vk0.h(i26);
                                    if (b58Var == v48Var) {
                                        iH *= 2;
                                    }
                                    switch (b58Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iJ2 = 8;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111111111118 = entry.getKey();
                                            Object value1111111111118 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111111111118);
                                            p32.b(vk0Var3, b58Var, i26, value1111111111118);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                                            ((Float) value).getClass();
                                            iJ2 = 4;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111111111119 = entry.getKey();
                                            Object value1111111111119 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111111111119);
                                            p32.b(vk0Var3, b58Var, i26, value1111111111119);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 2:
                                            i6 = i6;
                                            iJ2 = vk0.j(((Long) value).longValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111111111110 = entry.getKey();
                                            Object value11111111111110 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111111111110);
                                            p32.b(vk0Var3, b58Var, i26, value11111111111110);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 3:
                                            i6 = i6;
                                            iJ2 = vk0.j(((Long) value).longValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111111111111 = entry.getKey();
                                            Object value11111111111111 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111111111111);
                                            p32.b(vk0Var3, b58Var, i26, value11111111111111);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 4:
                                            i6 = i6;
                                            iJ2 = vk0.j(((Integer) value).intValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111111111112 = entry.getKey();
                                            Object value11111111111112 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111111111112);
                                            p32.b(vk0Var3, b58Var, i26, value11111111111112);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iJ2 = 8;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111111111113 = entry.getKey();
                                            Object value11111111111113 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111111111113);
                                            p32.b(vk0Var3, b58Var, i26, value11111111111113);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iJ2 = 4;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111111111114 = entry.getKey();
                                            Object value11111111111114 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111111111114);
                                            p32.b(vk0Var3, b58Var, i26, value11111111111114);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 7:
                                            i6 = i6;
                                            ((Boolean) value).getClass();
                                            iJ2 = i27;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111111111115 = entry.getKey();
                                            Object value11111111111115 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111111111115);
                                            p32.b(vk0Var3, b58Var, i26, value11111111111115);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 8:
                                            i6 = i6;
                                            if (value instanceof u80) {
                                                size2 = ((u80) value).size();
                                                i7 = vk0.i(size2);
                                                iJ2 = size2 + i7;
                                            } else {
                                                iJ2 = vk0.g((String) value);
                                            }
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111111111116 = entry.getKey();
                                            Object value11111111111116 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111111111116);
                                            p32.b(vk0Var3, b58Var, i26, value11111111111116);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 9:
                                            i6 = i6;
                                            iJ2 = ((yl2) ((t3) value)).a(null);
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111111111117 = entry.getKey();
                                            Object value11111111111117 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111111111117);
                                            p32.b(vk0Var3, b58Var, i26, value11111111111117);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 10:
                                            i6 = i6;
                                            size2 = ((yl2) ((t3) value)).a(null);
                                            i7 = vk0.i(size2);
                                            iJ2 = size2 + i7;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111111111118 = entry.getKey();
                                            Object value11111111111118 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111111111118);
                                            p32.b(vk0Var3, b58Var, i26, value11111111111118);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 11:
                                            i6 = i6;
                                            if (value instanceof u80) {
                                                size2 = ((u80) value).size();
                                                i7 = vk0.i(size2);
                                            } else {
                                                size2 = ((byte[]) value).length;
                                                i7 = vk0.i(size2);
                                            }
                                            iJ2 = size2 + i7;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111111111119 = entry.getKey();
                                            Object value11111111111119 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111111111119);
                                            p32.b(vk0Var3, b58Var, i26, value11111111111119);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 12:
                                            i6 = i6;
                                            iJ2 = vk0.i(((Integer) value).intValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111111111111110 = entry.getKey();
                                            Object value111111111111110 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111111111111110);
                                            p32.b(vk0Var3, b58Var, i26, value111111111111110);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 13:
                                            i6 = i6;
                                            iJ2 = vk0.j(((Integer) value).intValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111111111111111 = entry.getKey();
                                            Object value111111111111111 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111111111111111);
                                            p32.b(vk0Var3, b58Var, i26, value111111111111111);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iJ2 = 4;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111111111111112 = entry.getKey();
                                            Object value111111111111112 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111111111111112);
                                            p32.b(vk0Var3, b58Var, i26, value111111111111112);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iJ2 = 8;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111111111111113 = entry.getKey();
                                            Object value111111111111113 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111111111111113);
                                            p32.b(vk0Var3, b58Var, i26, value111111111111113);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 16:
                                            int iIntValue8 = ((Integer) value).intValue();
                                            iJ2 = vk0.i((iIntValue8 >> 31) ^ (iIntValue8 << 1));
                                            i6 = i6;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111111111111114 = entry.getKey();
                                            Object value111111111111114 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111111111111114);
                                            p32.b(vk0Var3, b58Var, i26, value111111111111114);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 17:
                                            long jLongValue8 = ((Long) value).longValue();
                                            iJ2 = vk0.j((jLongValue8 << i27) ^ (jLongValue8 >> 63));
                                            i6 = i6;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111111111111115 = entry.getKey();
                                            Object value111111111111115 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111111111111115);
                                            p32.b(vk0Var3, b58Var, i26, value111111111111115);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        default:
                                            of7.n("There is no way to get here, but the compiler thinks otherwise.");
                                            break;
                                    }
                                    break;
                                case 8:
                                    it = it;
                                    if (key instanceof u80) {
                                        size = ((u80) key).size();
                                        i4 = vk0.i(size);
                                        iJ = size + i4;
                                    } else {
                                        iJ = vk0.g((String) key);
                                    }
                                    i6 = iJ + iH2;
                                    iH = vk0.h(i26);
                                    if (b58Var == v48Var) {
                                        iH *= 2;
                                    }
                                    switch (b58Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iJ2 = 8;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111111111111116 = entry.getKey();
                                            Object value111111111111116 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111111111111116);
                                            p32.b(vk0Var3, b58Var, i26, value111111111111116);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                                            ((Float) value).getClass();
                                            iJ2 = 4;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111111111111117 = entry.getKey();
                                            Object value111111111111117 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111111111111117);
                                            p32.b(vk0Var3, b58Var, i26, value111111111111117);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 2:
                                            i6 = i6;
                                            iJ2 = vk0.j(((Long) value).longValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111111111111118 = entry.getKey();
                                            Object value111111111111118 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111111111111118);
                                            p32.b(vk0Var3, b58Var, i26, value111111111111118);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 3:
                                            i6 = i6;
                                            iJ2 = vk0.j(((Long) value).longValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111111111111119 = entry.getKey();
                                            Object value111111111111119 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111111111111119);
                                            p32.b(vk0Var3, b58Var, i26, value111111111111119);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 4:
                                            i6 = i6;
                                            iJ2 = vk0.j(((Integer) value).intValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111111111111110 = entry.getKey();
                                            Object value1111111111111110 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111111111111110);
                                            p32.b(vk0Var3, b58Var, i26, value1111111111111110);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iJ2 = 8;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111111111111111 = entry.getKey();
                                            Object value1111111111111111 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111111111111111);
                                            p32.b(vk0Var3, b58Var, i26, value1111111111111111);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iJ2 = 4;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111111111111112 = entry.getKey();
                                            Object value1111111111111112 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111111111111112);
                                            p32.b(vk0Var3, b58Var, i26, value1111111111111112);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 7:
                                            i6 = i6;
                                            ((Boolean) value).getClass();
                                            iJ2 = i27;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111111111111113 = entry.getKey();
                                            Object value1111111111111113 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111111111111113);
                                            p32.b(vk0Var3, b58Var, i26, value1111111111111113);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 8:
                                            i6 = i6;
                                            if (value instanceof u80) {
                                                size2 = ((u80) value).size();
                                                i7 = vk0.i(size2);
                                                iJ2 = size2 + i7;
                                            } else {
                                                iJ2 = vk0.g((String) value);
                                            }
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111111111111114 = entry.getKey();
                                            Object value1111111111111114 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111111111111114);
                                            p32.b(vk0Var3, b58Var, i26, value1111111111111114);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 9:
                                            i6 = i6;
                                            iJ2 = ((yl2) ((t3) value)).a(null);
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111111111111115 = entry.getKey();
                                            Object value1111111111111115 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111111111111115);
                                            p32.b(vk0Var3, b58Var, i26, value1111111111111115);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 10:
                                            i6 = i6;
                                            size2 = ((yl2) ((t3) value)).a(null);
                                            i7 = vk0.i(size2);
                                            iJ2 = size2 + i7;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111111111111116 = entry.getKey();
                                            Object value1111111111111116 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111111111111116);
                                            p32.b(vk0Var3, b58Var, i26, value1111111111111116);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 11:
                                            i6 = i6;
                                            if (value instanceof u80) {
                                                size2 = ((u80) value).size();
                                                i7 = vk0.i(size2);
                                            } else {
                                                size2 = ((byte[]) value).length;
                                                i7 = vk0.i(size2);
                                            }
                                            iJ2 = size2 + i7;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111111111111117 = entry.getKey();
                                            Object value1111111111111117 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111111111111117);
                                            p32.b(vk0Var3, b58Var, i26, value1111111111111117);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 12:
                                            i6 = i6;
                                            iJ2 = vk0.i(((Integer) value).intValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111111111111118 = entry.getKey();
                                            Object value1111111111111118 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111111111111118);
                                            p32.b(vk0Var3, b58Var, i26, value1111111111111118);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 13:
                                            i6 = i6;
                                            iJ2 = vk0.j(((Integer) value).intValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111111111111119 = entry.getKey();
                                            Object value1111111111111119 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111111111111119);
                                            p32.b(vk0Var3, b58Var, i26, value1111111111111119);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iJ2 = 4;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111111111111110 = entry.getKey();
                                            Object value11111111111111110 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111111111111110);
                                            p32.b(vk0Var3, b58Var, i26, value11111111111111110);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iJ2 = 8;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111111111111111 = entry.getKey();
                                            Object value11111111111111111 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111111111111111);
                                            p32.b(vk0Var3, b58Var, i26, value11111111111111111);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 16:
                                            int iIntValue9 = ((Integer) value).intValue();
                                            iJ2 = vk0.i((iIntValue9 >> 31) ^ (iIntValue9 << 1));
                                            i6 = i6;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111111111111112 = entry.getKey();
                                            Object value11111111111111112 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111111111111112);
                                            p32.b(vk0Var3, b58Var, i26, value11111111111111112);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 17:
                                            long jLongValue9 = ((Long) value).longValue();
                                            iJ2 = vk0.j((jLongValue9 << i27) ^ (jLongValue9 >> 63));
                                            i6 = i6;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111111111111113 = entry.getKey();
                                            Object value11111111111111113 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111111111111113);
                                            p32.b(vk0Var3, b58Var, i26, value11111111111111113);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        default:
                                            of7.n("There is no way to get here, but the compiler thinks otherwise.");
                                            break;
                                    }
                                    break;
                                case 9:
                                    iA = ((yl2) ((t3) key)).a(null);
                                    iJ = iA;
                                    i6 = iJ + iH2;
                                    iH = vk0.h(i26);
                                    if (b58Var == v48Var) {
                                        iH *= 2;
                                    }
                                    switch (b58Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iJ2 = 8;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111111111111114 = entry.getKey();
                                            Object value11111111111111114 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111111111111114);
                                            p32.b(vk0Var3, b58Var, i26, value11111111111111114);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                                            ((Float) value).getClass();
                                            iJ2 = 4;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111111111111115 = entry.getKey();
                                            Object value11111111111111115 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111111111111115);
                                            p32.b(vk0Var3, b58Var, i26, value11111111111111115);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 2:
                                            i6 = i6;
                                            iJ2 = vk0.j(((Long) value).longValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111111111111116 = entry.getKey();
                                            Object value11111111111111116 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111111111111116);
                                            p32.b(vk0Var3, b58Var, i26, value11111111111111116);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 3:
                                            i6 = i6;
                                            iJ2 = vk0.j(((Long) value).longValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111111111111117 = entry.getKey();
                                            Object value11111111111111117 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111111111111117);
                                            p32.b(vk0Var3, b58Var, i26, value11111111111111117);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 4:
                                            i6 = i6;
                                            iJ2 = vk0.j(((Integer) value).intValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111111111111118 = entry.getKey();
                                            Object value11111111111111118 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111111111111118);
                                            p32.b(vk0Var3, b58Var, i26, value11111111111111118);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iJ2 = 8;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111111111111119 = entry.getKey();
                                            Object value11111111111111119 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111111111111119);
                                            p32.b(vk0Var3, b58Var, i26, value11111111111111119);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iJ2 = 4;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111111111111111110 = entry.getKey();
                                            Object value111111111111111110 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111111111111111110);
                                            p32.b(vk0Var3, b58Var, i26, value111111111111111110);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 7:
                                            i6 = i6;
                                            ((Boolean) value).getClass();
                                            iJ2 = i27;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111111111111111111 = entry.getKey();
                                            Object value111111111111111111 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111111111111111111);
                                            p32.b(vk0Var3, b58Var, i26, value111111111111111111);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 8:
                                            i6 = i6;
                                            if (value instanceof u80) {
                                                size2 = ((u80) value).size();
                                                i7 = vk0.i(size2);
                                                iJ2 = size2 + i7;
                                            } else {
                                                iJ2 = vk0.g((String) value);
                                            }
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111111111111111112 = entry.getKey();
                                            Object value111111111111111112 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111111111111111112);
                                            p32.b(vk0Var3, b58Var, i26, value111111111111111112);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 9:
                                            i6 = i6;
                                            iJ2 = ((yl2) ((t3) value)).a(null);
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111111111111111113 = entry.getKey();
                                            Object value111111111111111113 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111111111111111113);
                                            p32.b(vk0Var3, b58Var, i26, value111111111111111113);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 10:
                                            i6 = i6;
                                            size2 = ((yl2) ((t3) value)).a(null);
                                            i7 = vk0.i(size2);
                                            iJ2 = size2 + i7;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111111111111111114 = entry.getKey();
                                            Object value111111111111111114 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111111111111111114);
                                            p32.b(vk0Var3, b58Var, i26, value111111111111111114);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 11:
                                            i6 = i6;
                                            if (value instanceof u80) {
                                                size2 = ((u80) value).size();
                                                i7 = vk0.i(size2);
                                            } else {
                                                size2 = ((byte[]) value).length;
                                                i7 = vk0.i(size2);
                                            }
                                            iJ2 = size2 + i7;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111111111111111115 = entry.getKey();
                                            Object value111111111111111115 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111111111111111115);
                                            p32.b(vk0Var3, b58Var, i26, value111111111111111115);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 12:
                                            i6 = i6;
                                            iJ2 = vk0.i(((Integer) value).intValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111111111111111116 = entry.getKey();
                                            Object value111111111111111116 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111111111111111116);
                                            p32.b(vk0Var3, b58Var, i26, value111111111111111116);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 13:
                                            i6 = i6;
                                            iJ2 = vk0.j(((Integer) value).intValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111111111111111117 = entry.getKey();
                                            Object value111111111111111117 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111111111111111117);
                                            p32.b(vk0Var3, b58Var, i26, value111111111111111117);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iJ2 = 4;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111111111111111118 = entry.getKey();
                                            Object value111111111111111118 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111111111111111118);
                                            p32.b(vk0Var3, b58Var, i26, value111111111111111118);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iJ2 = 8;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111111111111111119 = entry.getKey();
                                            Object value111111111111111119 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111111111111111119);
                                            p32.b(vk0Var3, b58Var, i26, value111111111111111119);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 16:
                                            int iIntValue10 = ((Integer) value).intValue();
                                            iJ2 = vk0.i((iIntValue10 >> 31) ^ (iIntValue10 << 1));
                                            i6 = i6;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111111111111111110 = entry.getKey();
                                            Object value1111111111111111110 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111111111111111110);
                                            p32.b(vk0Var3, b58Var, i26, value1111111111111111110);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 17:
                                            long jLongValue10 = ((Long) value).longValue();
                                            iJ2 = vk0.j((jLongValue10 << i27) ^ (jLongValue10 >> 63));
                                            i6 = i6;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111111111111111111 = entry.getKey();
                                            Object value1111111111111111111 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111111111111111111);
                                            p32.b(vk0Var3, b58Var, i26, value1111111111111111111);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        default:
                                            of7.n("There is no way to get here, but the compiler thinks otherwise.");
                                            break;
                                    }
                                    break;
                                case 10:
                                    int iA2 = ((yl2) ((t3) key)).a(null);
                                    iA = iA2 + vk0.i(iA2);
                                    iJ = iA;
                                    i6 = iJ + iH2;
                                    iH = vk0.h(i26);
                                    if (b58Var == v48Var) {
                                        iH *= 2;
                                    }
                                    switch (b58Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iJ2 = 8;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111111111111111112 = entry.getKey();
                                            Object value1111111111111111112 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111111111111111112);
                                            p32.b(vk0Var3, b58Var, i26, value1111111111111111112);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                                            ((Float) value).getClass();
                                            iJ2 = 4;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111111111111111113 = entry.getKey();
                                            Object value1111111111111111113 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111111111111111113);
                                            p32.b(vk0Var3, b58Var, i26, value1111111111111111113);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 2:
                                            i6 = i6;
                                            iJ2 = vk0.j(((Long) value).longValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111111111111111114 = entry.getKey();
                                            Object value1111111111111111114 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111111111111111114);
                                            p32.b(vk0Var3, b58Var, i26, value1111111111111111114);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 3:
                                            i6 = i6;
                                            iJ2 = vk0.j(((Long) value).longValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111111111111111115 = entry.getKey();
                                            Object value1111111111111111115 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111111111111111115);
                                            p32.b(vk0Var3, b58Var, i26, value1111111111111111115);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 4:
                                            i6 = i6;
                                            iJ2 = vk0.j(((Integer) value).intValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111111111111111116 = entry.getKey();
                                            Object value1111111111111111116 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111111111111111116);
                                            p32.b(vk0Var3, b58Var, i26, value1111111111111111116);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iJ2 = 8;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111111111111111117 = entry.getKey();
                                            Object value1111111111111111117 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111111111111111117);
                                            p32.b(vk0Var3, b58Var, i26, value1111111111111111117);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iJ2 = 4;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111111111111111118 = entry.getKey();
                                            Object value1111111111111111118 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111111111111111118);
                                            p32.b(vk0Var3, b58Var, i26, value1111111111111111118);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 7:
                                            i6 = i6;
                                            ((Boolean) value).getClass();
                                            iJ2 = i27;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111111111111111119 = entry.getKey();
                                            Object value1111111111111111119 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111111111111111119);
                                            p32.b(vk0Var3, b58Var, i26, value1111111111111111119);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 8:
                                            i6 = i6;
                                            if (value instanceof u80) {
                                                size2 = ((u80) value).size();
                                                i7 = vk0.i(size2);
                                                iJ2 = size2 + i7;
                                            } else {
                                                iJ2 = vk0.g((String) value);
                                            }
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111111111111111110 = entry.getKey();
                                            Object value11111111111111111110 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111111111111111110);
                                            p32.b(vk0Var3, b58Var, i26, value11111111111111111110);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 9:
                                            i6 = i6;
                                            iJ2 = ((yl2) ((t3) value)).a(null);
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111111111111111111 = entry.getKey();
                                            Object value11111111111111111111 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111111111111111111);
                                            p32.b(vk0Var3, b58Var, i26, value11111111111111111111);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 10:
                                            i6 = i6;
                                            size2 = ((yl2) ((t3) value)).a(null);
                                            i7 = vk0.i(size2);
                                            iJ2 = size2 + i7;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111111111111111112 = entry.getKey();
                                            Object value11111111111111111112 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111111111111111112);
                                            p32.b(vk0Var3, b58Var, i26, value11111111111111111112);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 11:
                                            i6 = i6;
                                            if (value instanceof u80) {
                                                size2 = ((u80) value).size();
                                                i7 = vk0.i(size2);
                                            } else {
                                                size2 = ((byte[]) value).length;
                                                i7 = vk0.i(size2);
                                            }
                                            iJ2 = size2 + i7;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111111111111111113 = entry.getKey();
                                            Object value11111111111111111113 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111111111111111113);
                                            p32.b(vk0Var3, b58Var, i26, value11111111111111111113);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 12:
                                            i6 = i6;
                                            iJ2 = vk0.i(((Integer) value).intValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111111111111111114 = entry.getKey();
                                            Object value11111111111111111114 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111111111111111114);
                                            p32.b(vk0Var3, b58Var, i26, value11111111111111111114);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 13:
                                            i6 = i6;
                                            iJ2 = vk0.j(((Integer) value).intValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111111111111111115 = entry.getKey();
                                            Object value11111111111111111115 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111111111111111115);
                                            p32.b(vk0Var3, b58Var, i26, value11111111111111111115);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iJ2 = 4;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111111111111111116 = entry.getKey();
                                            Object value11111111111111111116 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111111111111111116);
                                            p32.b(vk0Var3, b58Var, i26, value11111111111111111116);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iJ2 = 8;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111111111111111117 = entry.getKey();
                                            Object value11111111111111111117 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111111111111111117);
                                            p32.b(vk0Var3, b58Var, i26, value11111111111111111117);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 16:
                                            int iIntValue11 = ((Integer) value).intValue();
                                            iJ2 = vk0.i((iIntValue11 >> 31) ^ (iIntValue11 << 1));
                                            i6 = i6;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111111111111111118 = entry.getKey();
                                            Object value11111111111111111118 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111111111111111118);
                                            p32.b(vk0Var3, b58Var, i26, value11111111111111111118);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 17:
                                            long jLongValue11 = ((Long) value).longValue();
                                            iJ2 = vk0.j((jLongValue11 << i27) ^ (jLongValue11 >> 63));
                                            i6 = i6;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111111111111111119 = entry.getKey();
                                            Object value11111111111111111119 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111111111111111119);
                                            p32.b(vk0Var3, b58Var, i26, value11111111111111111119);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        default:
                                            of7.n("There is no way to get here, but the compiler thinks otherwise.");
                                            break;
                                    }
                                    break;
                                case 11:
                                    it = it;
                                    if (key instanceof u80) {
                                        size = ((u80) key).size();
                                        i4 = vk0.i(size);
                                    } else {
                                        size = ((byte[]) key).length;
                                        i4 = vk0.i(size);
                                    }
                                    iJ = size + i4;
                                    i6 = iJ + iH2;
                                    iH = vk0.h(i26);
                                    if (b58Var == v48Var) {
                                        iH *= 2;
                                    }
                                    switch (b58Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iJ2 = 8;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111111111111111111110 = entry.getKey();
                                            Object value111111111111111111110 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111111111111111111110);
                                            p32.b(vk0Var3, b58Var, i26, value111111111111111111110);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                                            ((Float) value).getClass();
                                            iJ2 = 4;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111111111111111111111 = entry.getKey();
                                            Object value111111111111111111111 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111111111111111111111);
                                            p32.b(vk0Var3, b58Var, i26, value111111111111111111111);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 2:
                                            i6 = i6;
                                            iJ2 = vk0.j(((Long) value).longValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111111111111111111112 = entry.getKey();
                                            Object value111111111111111111112 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111111111111111111112);
                                            p32.b(vk0Var3, b58Var, i26, value111111111111111111112);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 3:
                                            i6 = i6;
                                            iJ2 = vk0.j(((Long) value).longValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111111111111111111113 = entry.getKey();
                                            Object value111111111111111111113 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111111111111111111113);
                                            p32.b(vk0Var3, b58Var, i26, value111111111111111111113);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 4:
                                            i6 = i6;
                                            iJ2 = vk0.j(((Integer) value).intValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111111111111111111114 = entry.getKey();
                                            Object value111111111111111111114 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111111111111111111114);
                                            p32.b(vk0Var3, b58Var, i26, value111111111111111111114);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iJ2 = 8;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111111111111111111115 = entry.getKey();
                                            Object value111111111111111111115 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111111111111111111115);
                                            p32.b(vk0Var3, b58Var, i26, value111111111111111111115);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iJ2 = 4;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111111111111111111116 = entry.getKey();
                                            Object value111111111111111111116 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111111111111111111116);
                                            p32.b(vk0Var3, b58Var, i26, value111111111111111111116);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 7:
                                            i6 = i6;
                                            ((Boolean) value).getClass();
                                            iJ2 = i27;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111111111111111111117 = entry.getKey();
                                            Object value111111111111111111117 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111111111111111111117);
                                            p32.b(vk0Var3, b58Var, i26, value111111111111111111117);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 8:
                                            i6 = i6;
                                            if (value instanceof u80) {
                                                size2 = ((u80) value).size();
                                                i7 = vk0.i(size2);
                                                iJ2 = size2 + i7;
                                            } else {
                                                iJ2 = vk0.g((String) value);
                                            }
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111111111111111111118 = entry.getKey();
                                            Object value111111111111111111118 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111111111111111111118);
                                            p32.b(vk0Var3, b58Var, i26, value111111111111111111118);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 9:
                                            i6 = i6;
                                            iJ2 = ((yl2) ((t3) value)).a(null);
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111111111111111111119 = entry.getKey();
                                            Object value111111111111111111119 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111111111111111111119);
                                            p32.b(vk0Var3, b58Var, i26, value111111111111111111119);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 10:
                                            i6 = i6;
                                            size2 = ((yl2) ((t3) value)).a(null);
                                            i7 = vk0.i(size2);
                                            iJ2 = size2 + i7;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111111111111111111110 = entry.getKey();
                                            Object value1111111111111111111110 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111111111111111111110);
                                            p32.b(vk0Var3, b58Var, i26, value1111111111111111111110);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 11:
                                            i6 = i6;
                                            if (value instanceof u80) {
                                                size2 = ((u80) value).size();
                                                i7 = vk0.i(size2);
                                            } else {
                                                size2 = ((byte[]) value).length;
                                                i7 = vk0.i(size2);
                                            }
                                            iJ2 = size2 + i7;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111111111111111111111 = entry.getKey();
                                            Object value1111111111111111111111 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111111111111111111111);
                                            p32.b(vk0Var3, b58Var, i26, value1111111111111111111111);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 12:
                                            i6 = i6;
                                            iJ2 = vk0.i(((Integer) value).intValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111111111111111111112 = entry.getKey();
                                            Object value1111111111111111111112 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111111111111111111112);
                                            p32.b(vk0Var3, b58Var, i26, value1111111111111111111112);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 13:
                                            i6 = i6;
                                            iJ2 = vk0.j(((Integer) value).intValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111111111111111111113 = entry.getKey();
                                            Object value1111111111111111111113 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111111111111111111113);
                                            p32.b(vk0Var3, b58Var, i26, value1111111111111111111113);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iJ2 = 4;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111111111111111111114 = entry.getKey();
                                            Object value1111111111111111111114 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111111111111111111114);
                                            p32.b(vk0Var3, b58Var, i26, value1111111111111111111114);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iJ2 = 8;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111111111111111111115 = entry.getKey();
                                            Object value1111111111111111111115 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111111111111111111115);
                                            p32.b(vk0Var3, b58Var, i26, value1111111111111111111115);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 16:
                                            int iIntValue12 = ((Integer) value).intValue();
                                            iJ2 = vk0.i((iIntValue12 >> 31) ^ (iIntValue12 << 1));
                                            i6 = i6;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111111111111111111116 = entry.getKey();
                                            Object value1111111111111111111116 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111111111111111111116);
                                            p32.b(vk0Var3, b58Var, i26, value1111111111111111111116);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 17:
                                            long jLongValue12 = ((Long) value).longValue();
                                            iJ2 = vk0.j((jLongValue12 << i27) ^ (jLongValue12 >> 63));
                                            i6 = i6;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111111111111111111117 = entry.getKey();
                                            Object value1111111111111111111117 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111111111111111111117);
                                            p32.b(vk0Var3, b58Var, i26, value1111111111111111111117);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        default:
                                            of7.n("There is no way to get here, but the compiler thinks otherwise.");
                                            break;
                                    }
                                    break;
                                case 12:
                                    it = it;
                                    iJ = vk0.i(((Integer) key).intValue());
                                    i6 = iJ + iH2;
                                    iH = vk0.h(i26);
                                    if (b58Var == v48Var) {
                                        iH *= 2;
                                    }
                                    switch (b58Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iJ2 = 8;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111111111111111111118 = entry.getKey();
                                            Object value1111111111111111111118 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111111111111111111118);
                                            p32.b(vk0Var3, b58Var, i26, value1111111111111111111118);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                                            ((Float) value).getClass();
                                            iJ2 = 4;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111111111111111111119 = entry.getKey();
                                            Object value1111111111111111111119 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111111111111111111119);
                                            p32.b(vk0Var3, b58Var, i26, value1111111111111111111119);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 2:
                                            i6 = i6;
                                            iJ2 = vk0.j(((Long) value).longValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111111111111111111110 = entry.getKey();
                                            Object value11111111111111111111110 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111111111111111111110);
                                            p32.b(vk0Var3, b58Var, i26, value11111111111111111111110);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 3:
                                            i6 = i6;
                                            iJ2 = vk0.j(((Long) value).longValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111111111111111111111 = entry.getKey();
                                            Object value11111111111111111111111 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111111111111111111111);
                                            p32.b(vk0Var3, b58Var, i26, value11111111111111111111111);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 4:
                                            i6 = i6;
                                            iJ2 = vk0.j(((Integer) value).intValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111111111111111111112 = entry.getKey();
                                            Object value11111111111111111111112 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111111111111111111112);
                                            p32.b(vk0Var3, b58Var, i26, value11111111111111111111112);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iJ2 = 8;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111111111111111111113 = entry.getKey();
                                            Object value11111111111111111111113 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111111111111111111113);
                                            p32.b(vk0Var3, b58Var, i26, value11111111111111111111113);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iJ2 = 4;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111111111111111111114 = entry.getKey();
                                            Object value11111111111111111111114 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111111111111111111114);
                                            p32.b(vk0Var3, b58Var, i26, value11111111111111111111114);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 7:
                                            i6 = i6;
                                            ((Boolean) value).getClass();
                                            iJ2 = i27;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111111111111111111115 = entry.getKey();
                                            Object value11111111111111111111115 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111111111111111111115);
                                            p32.b(vk0Var3, b58Var, i26, value11111111111111111111115);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 8:
                                            i6 = i6;
                                            if (value instanceof u80) {
                                                size2 = ((u80) value).size();
                                                i7 = vk0.i(size2);
                                                iJ2 = size2 + i7;
                                            } else {
                                                iJ2 = vk0.g((String) value);
                                            }
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111111111111111111116 = entry.getKey();
                                            Object value11111111111111111111116 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111111111111111111116);
                                            p32.b(vk0Var3, b58Var, i26, value11111111111111111111116);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 9:
                                            i6 = i6;
                                            iJ2 = ((yl2) ((t3) value)).a(null);
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111111111111111111117 = entry.getKey();
                                            Object value11111111111111111111117 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111111111111111111117);
                                            p32.b(vk0Var3, b58Var, i26, value11111111111111111111117);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 10:
                                            i6 = i6;
                                            size2 = ((yl2) ((t3) value)).a(null);
                                            i7 = vk0.i(size2);
                                            iJ2 = size2 + i7;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111111111111111111118 = entry.getKey();
                                            Object value11111111111111111111118 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111111111111111111118);
                                            p32.b(vk0Var3, b58Var, i26, value11111111111111111111118);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 11:
                                            i6 = i6;
                                            if (value instanceof u80) {
                                                size2 = ((u80) value).size();
                                                i7 = vk0.i(size2);
                                            } else {
                                                size2 = ((byte[]) value).length;
                                                i7 = vk0.i(size2);
                                            }
                                            iJ2 = size2 + i7;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111111111111111111119 = entry.getKey();
                                            Object value11111111111111111111119 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111111111111111111119);
                                            p32.b(vk0Var3, b58Var, i26, value11111111111111111111119);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 12:
                                            i6 = i6;
                                            iJ2 = vk0.i(((Integer) value).intValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111111111111111111111110 = entry.getKey();
                                            Object value111111111111111111111110 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111111111111111111111110);
                                            p32.b(vk0Var3, b58Var, i26, value111111111111111111111110);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 13:
                                            i6 = i6;
                                            iJ2 = vk0.j(((Integer) value).intValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111111111111111111111111 = entry.getKey();
                                            Object value111111111111111111111111 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111111111111111111111111);
                                            p32.b(vk0Var3, b58Var, i26, value111111111111111111111111);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iJ2 = 4;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111111111111111111111112 = entry.getKey();
                                            Object value111111111111111111111112 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111111111111111111111112);
                                            p32.b(vk0Var3, b58Var, i26, value111111111111111111111112);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iJ2 = 8;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111111111111111111111113 = entry.getKey();
                                            Object value111111111111111111111113 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111111111111111111111113);
                                            p32.b(vk0Var3, b58Var, i26, value111111111111111111111113);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 16:
                                            int iIntValue13 = ((Integer) value).intValue();
                                            iJ2 = vk0.i((iIntValue13 >> 31) ^ (iIntValue13 << 1));
                                            i6 = i6;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111111111111111111111114 = entry.getKey();
                                            Object value111111111111111111111114 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111111111111111111111114);
                                            p32.b(vk0Var3, b58Var, i26, value111111111111111111111114);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 17:
                                            long jLongValue13 = ((Long) value).longValue();
                                            iJ2 = vk0.j((jLongValue13 << i27) ^ (jLongValue13 >> 63));
                                            i6 = i6;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111111111111111111111115 = entry.getKey();
                                            Object value111111111111111111111115 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111111111111111111111115);
                                            p32.b(vk0Var3, b58Var, i26, value111111111111111111111115);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        default:
                                            of7.n("There is no way to get here, but the compiler thinks otherwise.");
                                            break;
                                    }
                                    break;
                                case 13:
                                    it = it;
                                    iJ = vk0.j(((Integer) key).intValue());
                                    i6 = iJ + iH2;
                                    iH = vk0.h(i26);
                                    if (b58Var == v48Var) {
                                        iH *= 2;
                                    }
                                    switch (b58Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iJ2 = 8;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111111111111111111111116 = entry.getKey();
                                            Object value111111111111111111111116 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111111111111111111111116);
                                            p32.b(vk0Var3, b58Var, i26, value111111111111111111111116);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                                            ((Float) value).getClass();
                                            iJ2 = 4;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111111111111111111111117 = entry.getKey();
                                            Object value111111111111111111111117 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111111111111111111111117);
                                            p32.b(vk0Var3, b58Var, i26, value111111111111111111111117);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 2:
                                            i6 = i6;
                                            iJ2 = vk0.j(((Long) value).longValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111111111111111111111118 = entry.getKey();
                                            Object value111111111111111111111118 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111111111111111111111118);
                                            p32.b(vk0Var3, b58Var, i26, value111111111111111111111118);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 3:
                                            i6 = i6;
                                            iJ2 = vk0.j(((Long) value).longValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111111111111111111111119 = entry.getKey();
                                            Object value111111111111111111111119 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111111111111111111111119);
                                            p32.b(vk0Var3, b58Var, i26, value111111111111111111111119);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 4:
                                            i6 = i6;
                                            iJ2 = vk0.j(((Integer) value).intValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111111111111111111111110 = entry.getKey();
                                            Object value1111111111111111111111110 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111111111111111111111110);
                                            p32.b(vk0Var3, b58Var, i26, value1111111111111111111111110);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iJ2 = 8;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111111111111111111111111 = entry.getKey();
                                            Object value1111111111111111111111111 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111111111111111111111111);
                                            p32.b(vk0Var3, b58Var, i26, value1111111111111111111111111);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iJ2 = 4;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111111111111111111111112 = entry.getKey();
                                            Object value1111111111111111111111112 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111111111111111111111112);
                                            p32.b(vk0Var3, b58Var, i26, value1111111111111111111111112);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 7:
                                            i6 = i6;
                                            ((Boolean) value).getClass();
                                            iJ2 = i27;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111111111111111111111113 = entry.getKey();
                                            Object value1111111111111111111111113 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111111111111111111111113);
                                            p32.b(vk0Var3, b58Var, i26, value1111111111111111111111113);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 8:
                                            i6 = i6;
                                            if (value instanceof u80) {
                                                size2 = ((u80) value).size();
                                                i7 = vk0.i(size2);
                                                iJ2 = size2 + i7;
                                            } else {
                                                iJ2 = vk0.g((String) value);
                                            }
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111111111111111111111114 = entry.getKey();
                                            Object value1111111111111111111111114 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111111111111111111111114);
                                            p32.b(vk0Var3, b58Var, i26, value1111111111111111111111114);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 9:
                                            i6 = i6;
                                            iJ2 = ((yl2) ((t3) value)).a(null);
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111111111111111111111115 = entry.getKey();
                                            Object value1111111111111111111111115 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111111111111111111111115);
                                            p32.b(vk0Var3, b58Var, i26, value1111111111111111111111115);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 10:
                                            i6 = i6;
                                            size2 = ((yl2) ((t3) value)).a(null);
                                            i7 = vk0.i(size2);
                                            iJ2 = size2 + i7;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111111111111111111111116 = entry.getKey();
                                            Object value1111111111111111111111116 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111111111111111111111116);
                                            p32.b(vk0Var3, b58Var, i26, value1111111111111111111111116);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 11:
                                            i6 = i6;
                                            if (value instanceof u80) {
                                                size2 = ((u80) value).size();
                                                i7 = vk0.i(size2);
                                            } else {
                                                size2 = ((byte[]) value).length;
                                                i7 = vk0.i(size2);
                                            }
                                            iJ2 = size2 + i7;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111111111111111111111117 = entry.getKey();
                                            Object value1111111111111111111111117 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111111111111111111111117);
                                            p32.b(vk0Var3, b58Var, i26, value1111111111111111111111117);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 12:
                                            i6 = i6;
                                            iJ2 = vk0.i(((Integer) value).intValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111111111111111111111118 = entry.getKey();
                                            Object value1111111111111111111111118 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111111111111111111111118);
                                            p32.b(vk0Var3, b58Var, i26, value1111111111111111111111118);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 13:
                                            i6 = i6;
                                            iJ2 = vk0.j(((Integer) value).intValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111111111111111111111119 = entry.getKey();
                                            Object value1111111111111111111111119 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111111111111111111111119);
                                            p32.b(vk0Var3, b58Var, i26, value1111111111111111111111119);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iJ2 = 4;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111111111111111111111110 = entry.getKey();
                                            Object value11111111111111111111111110 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111111111111111111111110);
                                            p32.b(vk0Var3, b58Var, i26, value11111111111111111111111110);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iJ2 = 8;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111111111111111111111111 = entry.getKey();
                                            Object value11111111111111111111111111 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111111111111111111111111);
                                            p32.b(vk0Var3, b58Var, i26, value11111111111111111111111111);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 16:
                                            int iIntValue14 = ((Integer) value).intValue();
                                            iJ2 = vk0.i((iIntValue14 >> 31) ^ (iIntValue14 << 1));
                                            i6 = i6;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111111111111111111111112 = entry.getKey();
                                            Object value11111111111111111111111112 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111111111111111111111112);
                                            p32.b(vk0Var3, b58Var, i26, value11111111111111111111111112);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 17:
                                            long jLongValue14 = ((Long) value).longValue();
                                            iJ2 = vk0.j((jLongValue14 << i27) ^ (jLongValue14 >> 63));
                                            i6 = i6;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111111111111111111111113 = entry.getKey();
                                            Object value11111111111111111111111113 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111111111111111111111113);
                                            p32.b(vk0Var3, b58Var, i26, value11111111111111111111111113);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        default:
                                            of7.n("There is no way to get here, but the compiler thinks otherwise.");
                                            break;
                                    }
                                    break;
                                case 14:
                                    ((Integer) key).getClass();
                                    iJ = 4;
                                    i6 = iJ + iH2;
                                    iH = vk0.h(i26);
                                    if (b58Var == v48Var) {
                                        iH *= 2;
                                    }
                                    switch (b58Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iJ2 = 8;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111111111111111111111114 = entry.getKey();
                                            Object value11111111111111111111111114 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111111111111111111111114);
                                            p32.b(vk0Var3, b58Var, i26, value11111111111111111111111114);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                                            ((Float) value).getClass();
                                            iJ2 = 4;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111111111111111111111115 = entry.getKey();
                                            Object value11111111111111111111111115 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111111111111111111111115);
                                            p32.b(vk0Var3, b58Var, i26, value11111111111111111111111115);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 2:
                                            i6 = i6;
                                            iJ2 = vk0.j(((Long) value).longValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111111111111111111111116 = entry.getKey();
                                            Object value11111111111111111111111116 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111111111111111111111116);
                                            p32.b(vk0Var3, b58Var, i26, value11111111111111111111111116);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 3:
                                            i6 = i6;
                                            iJ2 = vk0.j(((Long) value).longValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111111111111111111111117 = entry.getKey();
                                            Object value11111111111111111111111117 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111111111111111111111117);
                                            p32.b(vk0Var3, b58Var, i26, value11111111111111111111111117);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 4:
                                            i6 = i6;
                                            iJ2 = vk0.j(((Integer) value).intValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111111111111111111111118 = entry.getKey();
                                            Object value11111111111111111111111118 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111111111111111111111118);
                                            p32.b(vk0Var3, b58Var, i26, value11111111111111111111111118);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iJ2 = 8;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111111111111111111111119 = entry.getKey();
                                            Object value11111111111111111111111119 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111111111111111111111119);
                                            p32.b(vk0Var3, b58Var, i26, value11111111111111111111111119);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iJ2 = 4;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111111111111111111111111110 = entry.getKey();
                                            Object value111111111111111111111111110 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111111111111111111111111110);
                                            p32.b(vk0Var3, b58Var, i26, value111111111111111111111111110);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 7:
                                            i6 = i6;
                                            ((Boolean) value).getClass();
                                            iJ2 = i27;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111111111111111111111111111 = entry.getKey();
                                            Object value111111111111111111111111111 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111111111111111111111111111);
                                            p32.b(vk0Var3, b58Var, i26, value111111111111111111111111111);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 8:
                                            i6 = i6;
                                            if (value instanceof u80) {
                                                size2 = ((u80) value).size();
                                                i7 = vk0.i(size2);
                                                iJ2 = size2 + i7;
                                            } else {
                                                iJ2 = vk0.g((String) value);
                                            }
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111111111111111111111111112 = entry.getKey();
                                            Object value111111111111111111111111112 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111111111111111111111111112);
                                            p32.b(vk0Var3, b58Var, i26, value111111111111111111111111112);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 9:
                                            i6 = i6;
                                            iJ2 = ((yl2) ((t3) value)).a(null);
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111111111111111111111111113 = entry.getKey();
                                            Object value111111111111111111111111113 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111111111111111111111111113);
                                            p32.b(vk0Var3, b58Var, i26, value111111111111111111111111113);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 10:
                                            i6 = i6;
                                            size2 = ((yl2) ((t3) value)).a(null);
                                            i7 = vk0.i(size2);
                                            iJ2 = size2 + i7;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111111111111111111111111114 = entry.getKey();
                                            Object value111111111111111111111111114 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111111111111111111111111114);
                                            p32.b(vk0Var3, b58Var, i26, value111111111111111111111111114);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 11:
                                            i6 = i6;
                                            if (value instanceof u80) {
                                                size2 = ((u80) value).size();
                                                i7 = vk0.i(size2);
                                            } else {
                                                size2 = ((byte[]) value).length;
                                                i7 = vk0.i(size2);
                                            }
                                            iJ2 = size2 + i7;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111111111111111111111111115 = entry.getKey();
                                            Object value111111111111111111111111115 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111111111111111111111111115);
                                            p32.b(vk0Var3, b58Var, i26, value111111111111111111111111115);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 12:
                                            i6 = i6;
                                            iJ2 = vk0.i(((Integer) value).intValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111111111111111111111111116 = entry.getKey();
                                            Object value111111111111111111111111116 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111111111111111111111111116);
                                            p32.b(vk0Var3, b58Var, i26, value111111111111111111111111116);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 13:
                                            i6 = i6;
                                            iJ2 = vk0.j(((Integer) value).intValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111111111111111111111111117 = entry.getKey();
                                            Object value111111111111111111111111117 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111111111111111111111111117);
                                            p32.b(vk0Var3, b58Var, i26, value111111111111111111111111117);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iJ2 = 4;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111111111111111111111111118 = entry.getKey();
                                            Object value111111111111111111111111118 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111111111111111111111111118);
                                            p32.b(vk0Var3, b58Var, i26, value111111111111111111111111118);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iJ2 = 8;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111111111111111111111111119 = entry.getKey();
                                            Object value111111111111111111111111119 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111111111111111111111111119);
                                            p32.b(vk0Var3, b58Var, i26, value111111111111111111111111119);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 16:
                                            int iIntValue15 = ((Integer) value).intValue();
                                            iJ2 = vk0.i((iIntValue15 >> 31) ^ (iIntValue15 << 1));
                                            i6 = i6;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111111111111111111111111110 = entry.getKey();
                                            Object value1111111111111111111111111110 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111111111111111111111111110);
                                            p32.b(vk0Var3, b58Var, i26, value1111111111111111111111111110);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 17:
                                            long jLongValue15 = ((Long) value).longValue();
                                            iJ2 = vk0.j((jLongValue15 << i27) ^ (jLongValue15 >> 63));
                                            i6 = i6;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111111111111111111111111111 = entry.getKey();
                                            Object value1111111111111111111111111111 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111111111111111111111111111);
                                            p32.b(vk0Var3, b58Var, i26, value1111111111111111111111111111);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        default:
                                            of7.n("There is no way to get here, but the compiler thinks otherwise.");
                                            break;
                                    }
                                    break;
                                case 15:
                                    ((Long) key).getClass();
                                    iJ = 8;
                                    i6 = iJ + iH2;
                                    iH = vk0.h(i26);
                                    if (b58Var == v48Var) {
                                        iH *= 2;
                                    }
                                    switch (b58Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iJ2 = 8;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111111111111111111111111112 = entry.getKey();
                                            Object value1111111111111111111111111112 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111111111111111111111111112);
                                            p32.b(vk0Var3, b58Var, i26, value1111111111111111111111111112);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                                            ((Float) value).getClass();
                                            iJ2 = 4;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111111111111111111111111113 = entry.getKey();
                                            Object value1111111111111111111111111113 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111111111111111111111111113);
                                            p32.b(vk0Var3, b58Var, i26, value1111111111111111111111111113);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 2:
                                            i6 = i6;
                                            iJ2 = vk0.j(((Long) value).longValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111111111111111111111111114 = entry.getKey();
                                            Object value1111111111111111111111111114 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111111111111111111111111114);
                                            p32.b(vk0Var3, b58Var, i26, value1111111111111111111111111114);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 3:
                                            i6 = i6;
                                            iJ2 = vk0.j(((Long) value).longValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111111111111111111111111115 = entry.getKey();
                                            Object value1111111111111111111111111115 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111111111111111111111111115);
                                            p32.b(vk0Var3, b58Var, i26, value1111111111111111111111111115);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 4:
                                            i6 = i6;
                                            iJ2 = vk0.j(((Integer) value).intValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111111111111111111111111116 = entry.getKey();
                                            Object value1111111111111111111111111116 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111111111111111111111111116);
                                            p32.b(vk0Var3, b58Var, i26, value1111111111111111111111111116);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iJ2 = 8;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111111111111111111111111117 = entry.getKey();
                                            Object value1111111111111111111111111117 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111111111111111111111111117);
                                            p32.b(vk0Var3, b58Var, i26, value1111111111111111111111111117);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iJ2 = 4;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111111111111111111111111118 = entry.getKey();
                                            Object value1111111111111111111111111118 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111111111111111111111111118);
                                            p32.b(vk0Var3, b58Var, i26, value1111111111111111111111111118);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 7:
                                            i6 = i6;
                                            ((Boolean) value).getClass();
                                            iJ2 = i27;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111111111111111111111111119 = entry.getKey();
                                            Object value1111111111111111111111111119 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111111111111111111111111119);
                                            p32.b(vk0Var3, b58Var, i26, value1111111111111111111111111119);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 8:
                                            i6 = i6;
                                            if (value instanceof u80) {
                                                size2 = ((u80) value).size();
                                                i7 = vk0.i(size2);
                                                iJ2 = size2 + i7;
                                            } else {
                                                iJ2 = vk0.g((String) value);
                                            }
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111111111111111111111111110 = entry.getKey();
                                            Object value11111111111111111111111111110 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111111111111111111111111110);
                                            p32.b(vk0Var3, b58Var, i26, value11111111111111111111111111110);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 9:
                                            i6 = i6;
                                            iJ2 = ((yl2) ((t3) value)).a(null);
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111111111111111111111111111 = entry.getKey();
                                            Object value11111111111111111111111111111 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111111111111111111111111111);
                                            p32.b(vk0Var3, b58Var, i26, value11111111111111111111111111111);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 10:
                                            i6 = i6;
                                            size2 = ((yl2) ((t3) value)).a(null);
                                            i7 = vk0.i(size2);
                                            iJ2 = size2 + i7;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111111111111111111111111112 = entry.getKey();
                                            Object value11111111111111111111111111112 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111111111111111111111111112);
                                            p32.b(vk0Var3, b58Var, i26, value11111111111111111111111111112);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 11:
                                            i6 = i6;
                                            if (value instanceof u80) {
                                                size2 = ((u80) value).size();
                                                i7 = vk0.i(size2);
                                            } else {
                                                size2 = ((byte[]) value).length;
                                                i7 = vk0.i(size2);
                                            }
                                            iJ2 = size2 + i7;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111111111111111111111111113 = entry.getKey();
                                            Object value11111111111111111111111111113 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111111111111111111111111113);
                                            p32.b(vk0Var3, b58Var, i26, value11111111111111111111111111113);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 12:
                                            i6 = i6;
                                            iJ2 = vk0.i(((Integer) value).intValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111111111111111111111111114 = entry.getKey();
                                            Object value11111111111111111111111111114 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111111111111111111111111114);
                                            p32.b(vk0Var3, b58Var, i26, value11111111111111111111111111114);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 13:
                                            i6 = i6;
                                            iJ2 = vk0.j(((Integer) value).intValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111111111111111111111111115 = entry.getKey();
                                            Object value11111111111111111111111111115 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111111111111111111111111115);
                                            p32.b(vk0Var3, b58Var, i26, value11111111111111111111111111115);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iJ2 = 4;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111111111111111111111111116 = entry.getKey();
                                            Object value11111111111111111111111111116 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111111111111111111111111116);
                                            p32.b(vk0Var3, b58Var, i26, value11111111111111111111111111116);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iJ2 = 8;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111111111111111111111111117 = entry.getKey();
                                            Object value11111111111111111111111111117 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111111111111111111111111117);
                                            p32.b(vk0Var3, b58Var, i26, value11111111111111111111111111117);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 16:
                                            int iIntValue16 = ((Integer) value).intValue();
                                            iJ2 = vk0.i((iIntValue16 >> 31) ^ (iIntValue16 << 1));
                                            i6 = i6;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111111111111111111111111118 = entry.getKey();
                                            Object value11111111111111111111111111118 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111111111111111111111111118);
                                            p32.b(vk0Var3, b58Var, i26, value11111111111111111111111111118);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 17:
                                            long jLongValue16 = ((Long) value).longValue();
                                            iJ2 = vk0.j((jLongValue16 << i27) ^ (jLongValue16 >> 63));
                                            i6 = i6;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111111111111111111111111119 = entry.getKey();
                                            Object value11111111111111111111111111119 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111111111111111111111111119);
                                            p32.b(vk0Var3, b58Var, i26, value11111111111111111111111111119);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        default:
                                            of7.n("There is no way to get here, but the compiler thinks otherwise.");
                                            break;
                                    }
                                    break;
                                case 16:
                                    int iIntValue17 = ((Integer) key).intValue();
                                    i5 = vk0.i((iIntValue17 << 1) ^ (iIntValue17 >> 31));
                                    it = it;
                                    iJ = i5;
                                    i6 = iJ + iH2;
                                    iH = vk0.h(i26);
                                    if (b58Var == v48Var) {
                                        iH *= 2;
                                    }
                                    switch (b58Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iJ2 = 8;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111111111111111111111111111110 = entry.getKey();
                                            Object value111111111111111111111111111110 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111111111111111111111111111110);
                                            p32.b(vk0Var3, b58Var, i26, value111111111111111111111111111110);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                                            ((Float) value).getClass();
                                            iJ2 = 4;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111111111111111111111111111111 = entry.getKey();
                                            Object value111111111111111111111111111111 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111111111111111111111111111111);
                                            p32.b(vk0Var3, b58Var, i26, value111111111111111111111111111111);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 2:
                                            i6 = i6;
                                            iJ2 = vk0.j(((Long) value).longValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111111111111111111111111111112 = entry.getKey();
                                            Object value111111111111111111111111111112 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111111111111111111111111111112);
                                            p32.b(vk0Var3, b58Var, i26, value111111111111111111111111111112);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 3:
                                            i6 = i6;
                                            iJ2 = vk0.j(((Long) value).longValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111111111111111111111111111113 = entry.getKey();
                                            Object value111111111111111111111111111113 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111111111111111111111111111113);
                                            p32.b(vk0Var3, b58Var, i26, value111111111111111111111111111113);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 4:
                                            i6 = i6;
                                            iJ2 = vk0.j(((Integer) value).intValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111111111111111111111111111114 = entry.getKey();
                                            Object value111111111111111111111111111114 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111111111111111111111111111114);
                                            p32.b(vk0Var3, b58Var, i26, value111111111111111111111111111114);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iJ2 = 8;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111111111111111111111111111115 = entry.getKey();
                                            Object value111111111111111111111111111115 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111111111111111111111111111115);
                                            p32.b(vk0Var3, b58Var, i26, value111111111111111111111111111115);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iJ2 = 4;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111111111111111111111111111116 = entry.getKey();
                                            Object value111111111111111111111111111116 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111111111111111111111111111116);
                                            p32.b(vk0Var3, b58Var, i26, value111111111111111111111111111116);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 7:
                                            i6 = i6;
                                            ((Boolean) value).getClass();
                                            iJ2 = i27;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111111111111111111111111111117 = entry.getKey();
                                            Object value111111111111111111111111111117 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111111111111111111111111111117);
                                            p32.b(vk0Var3, b58Var, i26, value111111111111111111111111111117);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 8:
                                            i6 = i6;
                                            if (value instanceof u80) {
                                                size2 = ((u80) value).size();
                                                i7 = vk0.i(size2);
                                                iJ2 = size2 + i7;
                                            } else {
                                                iJ2 = vk0.g((String) value);
                                            }
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111111111111111111111111111118 = entry.getKey();
                                            Object value111111111111111111111111111118 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111111111111111111111111111118);
                                            p32.b(vk0Var3, b58Var, i26, value111111111111111111111111111118);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 9:
                                            i6 = i6;
                                            iJ2 = ((yl2) ((t3) value)).a(null);
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111111111111111111111111111119 = entry.getKey();
                                            Object value111111111111111111111111111119 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111111111111111111111111111119);
                                            p32.b(vk0Var3, b58Var, i26, value111111111111111111111111111119);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 10:
                                            i6 = i6;
                                            size2 = ((yl2) ((t3) value)).a(null);
                                            i7 = vk0.i(size2);
                                            iJ2 = size2 + i7;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111111111111111111111111111110 = entry.getKey();
                                            Object value1111111111111111111111111111110 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111111111111111111111111111110);
                                            p32.b(vk0Var3, b58Var, i26, value1111111111111111111111111111110);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 11:
                                            i6 = i6;
                                            if (value instanceof u80) {
                                                size2 = ((u80) value).size();
                                                i7 = vk0.i(size2);
                                            } else {
                                                size2 = ((byte[]) value).length;
                                                i7 = vk0.i(size2);
                                            }
                                            iJ2 = size2 + i7;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111111111111111111111111111111 = entry.getKey();
                                            Object value1111111111111111111111111111111 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111111111111111111111111111111);
                                            p32.b(vk0Var3, b58Var, i26, value1111111111111111111111111111111);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 12:
                                            i6 = i6;
                                            iJ2 = vk0.i(((Integer) value).intValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111111111111111111111111111112 = entry.getKey();
                                            Object value1111111111111111111111111111112 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111111111111111111111111111112);
                                            p32.b(vk0Var3, b58Var, i26, value1111111111111111111111111111112);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 13:
                                            i6 = i6;
                                            iJ2 = vk0.j(((Integer) value).intValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111111111111111111111111111113 = entry.getKey();
                                            Object value1111111111111111111111111111113 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111111111111111111111111111113);
                                            p32.b(vk0Var3, b58Var, i26, value1111111111111111111111111111113);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iJ2 = 4;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111111111111111111111111111114 = entry.getKey();
                                            Object value1111111111111111111111111111114 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111111111111111111111111111114);
                                            p32.b(vk0Var3, b58Var, i26, value1111111111111111111111111111114);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iJ2 = 8;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111111111111111111111111111115 = entry.getKey();
                                            Object value1111111111111111111111111111115 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111111111111111111111111111115);
                                            p32.b(vk0Var3, b58Var, i26, value1111111111111111111111111111115);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 16:
                                            int iIntValue18 = ((Integer) value).intValue();
                                            iJ2 = vk0.i((iIntValue18 >> 31) ^ (iIntValue18 << 1));
                                            i6 = i6;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111111111111111111111111111116 = entry.getKey();
                                            Object value1111111111111111111111111111116 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111111111111111111111111111116);
                                            p32.b(vk0Var3, b58Var, i26, value1111111111111111111111111111116);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 17:
                                            long jLongValue17 = ((Long) value).longValue();
                                            iJ2 = vk0.j((jLongValue17 << i27) ^ (jLongValue17 >> 63));
                                            i6 = i6;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111111111111111111111111111117 = entry.getKey();
                                            Object value1111111111111111111111111111117 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111111111111111111111111111117);
                                            p32.b(vk0Var3, b58Var, i26, value1111111111111111111111111111117);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        default:
                                            of7.n("There is no way to get here, but the compiler thinks otherwise.");
                                            break;
                                    }
                                    break;
                                case 17:
                                    long jLongValue18 = ((Long) key).longValue();
                                    i5 = vk0.j((jLongValue18 << i27) ^ (jLongValue18 >> 63));
                                    it = it;
                                    iJ = i5;
                                    i6 = iJ + iH2;
                                    iH = vk0.h(i26);
                                    if (b58Var == v48Var) {
                                        iH *= 2;
                                    }
                                    switch (b58Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iJ2 = 8;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111111111111111111111111111118 = entry.getKey();
                                            Object value1111111111111111111111111111118 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111111111111111111111111111118);
                                            p32.b(vk0Var3, b58Var, i26, value1111111111111111111111111111118);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                                            ((Float) value).getClass();
                                            iJ2 = 4;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key1111111111111111111111111111119 = entry.getKey();
                                            Object value1111111111111111111111111111119 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key1111111111111111111111111111119);
                                            p32.b(vk0Var3, b58Var, i26, value1111111111111111111111111111119);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 2:
                                            i6 = i6;
                                            iJ2 = vk0.j(((Long) value).longValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111111111111111111111111111110 = entry.getKey();
                                            Object value11111111111111111111111111111110 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111111111111111111111111111110);
                                            p32.b(vk0Var3, b58Var, i26, value11111111111111111111111111111110);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 3:
                                            i6 = i6;
                                            iJ2 = vk0.j(((Long) value).longValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111111111111111111111111111111 = entry.getKey();
                                            Object value11111111111111111111111111111111 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111111111111111111111111111111);
                                            p32.b(vk0Var3, b58Var, i26, value11111111111111111111111111111111);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 4:
                                            i6 = i6;
                                            iJ2 = vk0.j(((Integer) value).intValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111111111111111111111111111112 = entry.getKey();
                                            Object value11111111111111111111111111111112 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111111111111111111111111111112);
                                            p32.b(vk0Var3, b58Var, i26, value11111111111111111111111111111112);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iJ2 = 8;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111111111111111111111111111113 = entry.getKey();
                                            Object value11111111111111111111111111111113 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111111111111111111111111111113);
                                            p32.b(vk0Var3, b58Var, i26, value11111111111111111111111111111113);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iJ2 = 4;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111111111111111111111111111114 = entry.getKey();
                                            Object value11111111111111111111111111111114 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111111111111111111111111111114);
                                            p32.b(vk0Var3, b58Var, i26, value11111111111111111111111111111114);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 7:
                                            i6 = i6;
                                            ((Boolean) value).getClass();
                                            iJ2 = i27;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111111111111111111111111111115 = entry.getKey();
                                            Object value11111111111111111111111111111115 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111111111111111111111111111115);
                                            p32.b(vk0Var3, b58Var, i26, value11111111111111111111111111111115);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 8:
                                            i6 = i6;
                                            if (value instanceof u80) {
                                                size2 = ((u80) value).size();
                                                i7 = vk0.i(size2);
                                                iJ2 = size2 + i7;
                                            } else {
                                                iJ2 = vk0.g((String) value);
                                            }
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111111111111111111111111111116 = entry.getKey();
                                            Object value11111111111111111111111111111116 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111111111111111111111111111116);
                                            p32.b(vk0Var3, b58Var, i26, value11111111111111111111111111111116);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 9:
                                            i6 = i6;
                                            iJ2 = ((yl2) ((t3) value)).a(null);
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111111111111111111111111111117 = entry.getKey();
                                            Object value11111111111111111111111111111117 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111111111111111111111111111117);
                                            p32.b(vk0Var3, b58Var, i26, value11111111111111111111111111111117);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 10:
                                            i6 = i6;
                                            size2 = ((yl2) ((t3) value)).a(null);
                                            i7 = vk0.i(size2);
                                            iJ2 = size2 + i7;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111111111111111111111111111118 = entry.getKey();
                                            Object value11111111111111111111111111111118 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111111111111111111111111111118);
                                            p32.b(vk0Var3, b58Var, i26, value11111111111111111111111111111118);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 11:
                                            i6 = i6;
                                            if (value instanceof u80) {
                                                size2 = ((u80) value).size();
                                                i7 = vk0.i(size2);
                                            } else {
                                                size2 = ((byte[]) value).length;
                                                i7 = vk0.i(size2);
                                            }
                                            iJ2 = size2 + i7;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key11111111111111111111111111111119 = entry.getKey();
                                            Object value11111111111111111111111111111119 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key11111111111111111111111111111119);
                                            p32.b(vk0Var3, b58Var, i26, value11111111111111111111111111111119);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 12:
                                            i6 = i6;
                                            iJ2 = vk0.i(((Integer) value).intValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111111111111111111111111111111110 = entry.getKey();
                                            Object value111111111111111111111111111111110 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111111111111111111111111111111110);
                                            p32.b(vk0Var3, b58Var, i26, value111111111111111111111111111111110);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 13:
                                            i6 = i6;
                                            iJ2 = vk0.j(((Integer) value).intValue());
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111111111111111111111111111111111 = entry.getKey();
                                            Object value111111111111111111111111111111111 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111111111111111111111111111111111);
                                            p32.b(vk0Var3, b58Var, i26, value111111111111111111111111111111111);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iJ2 = 4;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111111111111111111111111111111112 = entry.getKey();
                                            Object value111111111111111111111111111111112 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111111111111111111111111111111112);
                                            p32.b(vk0Var3, b58Var, i26, value111111111111111111111111111111112);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iJ2 = 8;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111111111111111111111111111111113 = entry.getKey();
                                            Object value111111111111111111111111111111113 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111111111111111111111111111111113);
                                            p32.b(vk0Var3, b58Var, i26, value111111111111111111111111111111113);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 16:
                                            int iIntValue19 = ((Integer) value).intValue();
                                            iJ2 = vk0.i((iIntValue19 >> 31) ^ (iIntValue19 << 1));
                                            i6 = i6;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111111111111111111111111111111114 = entry.getKey();
                                            Object value111111111111111111111111111111114 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111111111111111111111111111111114);
                                            p32.b(vk0Var3, b58Var, i26, value111111111111111111111111111111114);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        case 17:
                                            long jLongValue19 = ((Long) value).longValue();
                                            iJ2 = vk0.j((jLongValue19 << i27) ^ (jLongValue19 >> 63));
                                            i6 = i6;
                                            vk0Var3.D(iJ2 + iH + i6);
                                            Object key111111111111111111111111111111115 = entry.getKey();
                                            Object value111111111111111111111111111111115 = entry.getValue();
                                            p32.b(vk0Var3, b58Var2, i27, key111111111111111111111111111111115);
                                            p32.b(vk0Var3, b58Var, i26, value111111111111111111111111111111115);
                                            i25 = i26;
                                            i9 = i29;
                                            it = it;
                                            i11 = i30;
                                            i13 = 1;
                                            break;
                                        default:
                                            of7.n("There is no way to get here, but the compiler thinks otherwise.");
                                            break;
                                    }
                                    break;
                                default:
                                    of7.n("There is no way to get here, but the compiler thinks otherwise.");
                                    break;
                            }
                        }
                    }
                    i2 = i9;
                    i3 = i11;
                    i9 = i2;
                    i11 = i3;
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 51:
                    if (tc4Var.q(i12, i10, obj)) {
                        double dDoubleValue = ((Double) zm7.c.h(j, obj)).doubleValue();
                        vk0 vk0Var4 = (vk0) pm4Var.y;
                        vk0Var4.getClass();
                        vk0Var4.t(i12, Double.doubleToRawLongBits(dDoubleValue));
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 52:
                    if (tc4Var.q(i12, i10, obj)) {
                        float fFloatValue = ((Float) zm7.c.h(j, obj)).floatValue();
                        vk0 vk0Var5 = (vk0) pm4Var.y;
                        vk0Var5.getClass();
                        vk0Var5.r(i12, Float.floatToRawIntBits(fFloatValue));
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 53:
                    if (tc4Var.q(i12, i10, obj)) {
                        ((vk0) pm4Var.y).E(i12, z(j, obj));
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 54:
                    if (tc4Var.q(i12, i10, obj)) {
                        ((vk0) pm4Var.y).E(i12, z(j, obj));
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 55:
                    if (tc4Var.q(i12, i10, obj)) {
                        ((vk0) pm4Var.y).v(i12, y(j, obj));
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 56:
                    if (tc4Var.q(i12, i10, obj)) {
                        ((vk0) pm4Var.y).t(i12, z(j, obj));
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 57:
                    if (tc4Var.q(i12, i10, obj)) {
                        ((vk0) pm4Var.y).r(i12, y(j, obj));
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 58:
                    if (tc4Var.q(i12, i10, obj)) {
                        ((vk0) pm4Var.y).o(i12, ((Boolean) zm7.c.h(j, obj)).booleanValue());
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 59:
                    if (tc4Var.q(i12, i10, obj)) {
                        Object object3 = unsafe.getObject(obj, j);
                        if (object3 instanceof String) {
                            ((vk0) pm4Var.y).z(i12, (String) object3);
                        } else {
                            ((vk0) pm4Var.y).p(i12, (u80) object3);
                        }
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 60:
                    if (tc4Var.q(i12, i10, obj)) {
                        ((vk0) pm4Var.y).y(i12, (t3) unsafe.getObject(obj, j), tc4Var.m(i10));
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 61:
                    if (tc4Var.q(i12, i10, obj)) {
                        ((vk0) pm4Var.y).p(i12, (u80) unsafe.getObject(obj, j));
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 62:
                    if (tc4Var.q(i12, i10, obj)) {
                        ((vk0) pm4Var.y).C(i12, y(j, obj));
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 63:
                    if (tc4Var.q(i12, i10, obj)) {
                        ((vk0) pm4Var.y).v(i12, y(j, obj));
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 64:
                    if (tc4Var.q(i12, i10, obj)) {
                        ((vk0) pm4Var.y).r(i12, y(j, obj));
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 65:
                    if (tc4Var.q(i12, i10, obj)) {
                        ((vk0) pm4Var.y).t(i12, z(j, obj));
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 66:
                    if (tc4Var.q(i12, i10, obj)) {
                        int iY = y(j, obj);
                        ((vk0) pm4Var.y).C(i12, (iY >> 31) ^ (iY << 1));
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 67:
                    if (tc4Var.q(i12, i10, obj)) {
                        long jZ = z(j, obj);
                        ((vk0) pm4Var.y).E(i12, (jZ << 1) ^ (jZ >> 63));
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 68:
                    if (tc4Var.q(i12, i10, obj)) {
                        pm4Var.v(i12, unsafe.getObject(obj, j), tc4Var.m(i10));
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                default:
                    i10 += 3;
                    i8 = 1048575;
                    break;
            }
            return;
        }
        ((cm7) tc4Var.l).getClass();
        ((yl2) obj).unknownFields.d(pm4Var);
    }

    @Override // defpackage.ud6
    public final yl2 a() {
        this.j.getClass();
        return ((yl2) this.e).i();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:11:0x0025 */
    @Override // defpackage.ud6
    public final void b(Object obj, Object obj2) {
        Object obj3;
        if (!p(obj)) {
            p70.s(pa3.h(obj, "Mutating immutable message: "));
            return;
        }
        obj2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i >= iArr.length) {
                xd6.k(this.l, obj, obj2);
                return;
            }
            int iL = L(i);
            long j = 1048575 & iL;
            int i2 = iArr[i];
            switch (K(iL)) {
                case 0:
                    if (!n(i, obj2)) {
                        obj3 = obj;
                    } else {
                        ym7 ym7Var = zm7.c;
                        obj3 = obj;
                        ym7Var.l(obj3, j, ym7Var.d(j, obj2));
                        G(i, obj3);
                    }
                    break;
                case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                    if (n(i, obj2)) {
                        ym7 ym7Var2 = zm7.c;
                        ym7Var2.m(obj, j, ym7Var2.e(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 2:
                    if (n(i, obj2)) {
                        zm7.n(j, zm7.c.g(j, obj2), obj);
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 3:
                    if (n(i, obj2)) {
                        zm7.n(j, zm7.c.g(j, obj2), obj);
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 4:
                    if (n(i, obj2)) {
                        zm7.m(j, obj, zm7.c.f(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 5:
                    if (n(i, obj2)) {
                        zm7.n(j, zm7.c.g(j, obj2), obj);
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 6:
                    if (n(i, obj2)) {
                        zm7.m(j, obj, zm7.c.f(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 7:
                    if (n(i, obj2)) {
                        ym7 ym7Var3 = zm7.c;
                        ym7Var3.j(obj, j, ym7Var3.c(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 8:
                    if (n(i, obj2)) {
                        zm7.o(j, obj, zm7.c.h(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 9:
                    s(obj, i, obj2);
                    obj3 = obj;
                    break;
                case 10:
                    if (n(i, obj2)) {
                        zm7.o(j, obj, zm7.c.h(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 11:
                    if (n(i, obj2)) {
                        zm7.m(j, obj, zm7.c.f(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 12:
                    if (n(i, obj2)) {
                        zm7.m(j, obj, zm7.c.f(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 13:
                    if (n(i, obj2)) {
                        zm7.m(j, obj, zm7.c.f(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 14:
                    if (n(i, obj2)) {
                        zm7.n(j, zm7.c.g(j, obj2), obj);
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 15:
                    if (n(i, obj2)) {
                        zm7.m(j, obj, zm7.c.f(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 16:
                    if (n(i, obj2)) {
                        zm7.n(j, zm7.c.g(j, obj2), obj);
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 17:
                    s(obj, i, obj2);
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
                    this.k.getClass();
                    ym7 ym7Var4 = zm7.c;
                    y63 y63VarC = (y63) ym7Var4.h(j, obj);
                    y63 y63Var = (y63) ym7Var4.h(j, obj2);
                    int i3 = ((sg5) y63VarC).z;
                    int i4 = ((sg5) y63Var).z;
                    if (i3 > 0 && i4 > 0) {
                        if (!((sg5) y63VarC).x) {
                            y63VarC = ((sg5) y63VarC).c(i4 + i3);
                        }
                        ((sg5) y63VarC).addAll(y63Var);
                    }
                    if (i3 > 0) {
                        y63Var = y63VarC;
                    }
                    zm7.o(j, obj, y63Var);
                    obj3 = obj;
                    break;
                case 50:
                    Class cls = xd6.a;
                    ym7 ym7Var5 = zm7.c;
                    Object objH = ym7Var5.h(j, obj);
                    Object objH2 = ym7Var5.h(j, obj2);
                    this.m.getClass();
                    zm7.o(j, obj, p14.a(objH, objH2));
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
                    if (q(i2, i, obj2)) {
                        zm7.o(j, obj, zm7.c.h(j, obj2));
                        H(i2, i, obj);
                    }
                    obj3 = obj;
                    break;
                case 60:
                    t(obj, i, obj2);
                    obj3 = obj;
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (q(i2, i, obj2)) {
                        zm7.o(j, obj, zm7.c.h(j, obj2));
                        H(i2, i, obj);
                    }
                    obj3 = obj;
                    break;
                case 68:
                    t(obj, i, obj2);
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

    /* JADX WARN: Code duplicated, block: B:27:0x0080 */
    /* JADX WARN: Code duplicated, block: B:29:0x0086 */
    /* JADX WARN: Code duplicated, block: B:43:0x0093 */
    @Override // defpackage.ud6
    public final void c(Object obj) {
        if (p(obj)) {
            if (obj instanceof yl2) {
                yl2 yl2Var = (yl2) obj;
                yl2Var.k(Integer.MAX_VALUE);
                ((t3) yl2Var).memoizedHashCode = 0;
                yl2Var.h();
            }
            int[] iArr = this.a;
            int length = iArr.length;
            for (int i = 0; i < length; i += 3) {
                int iL = L(i);
                long j = 1048575 & iL;
                int iK = K(iL);
                if (iK != 9) {
                    if (iK != 60 && iK != 68) {
                        switch (iK) {
                            case 17:
                                if (n(i, obj)) {
                                    m(i).c(o.getObject(obj, j));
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
                                this.k.getClass();
                                sg5 sg5Var = (sg5) ((y63) zm7.c.h(j, obj));
                                if (sg5Var.x) {
                                    sg5Var.x = false;
                                }
                                break;
                            case 50:
                                Unsafe unsafe = o;
                                Object object = unsafe.getObject(obj, j);
                                if (object != null) {
                                    this.m.getClass();
                                    ((o14) object).x = false;
                                    unsafe.putObject(obj, j, object);
                                }
                                break;
                        }
                    } else if (q(iArr[i], i, obj)) {
                        m(i).c(o.getObject(obj, j));
                    }
                } else if (n(i, obj)) {
                    m(i).c(o.getObject(obj, j));
                }
            }
            ((cm7) this.l).getClass();
            bm7 bm7Var = ((yl2) obj).unknownFields;
            if (bm7Var.e) {
                bm7Var.e = false;
            }
        }
    }

    @Override // defpackage.ud6
    public final boolean d(Object obj) {
        int i;
        int i2;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        while (i5 < this.h) {
            int i6 = this.g[i5];
            int[] iArr = this.a;
            int i7 = iArr[i6];
            int iL = L(i6);
            int i8 = iArr[i6 + 2];
            int i9 = i8 & 1048575;
            int i10 = 1 << (i8 >>> 20);
            if (i9 != i3) {
                if (i9 != 1048575) {
                    i4 = o.getInt(obj, i9);
                }
                i2 = i4;
                i = i9;
            } else {
                int i11 = i4;
                i = i3;
                i2 = i11;
            }
            if ((268435456 & iL) == 0 || o(obj, i6, i, i2, i10)) {
                int iK = K(iL);
                if (iK == 9 || iK == 17) {
                    if (o(obj, i6, i, i2, i10)) {
                        if (!m(i6).d(zm7.c.h(iL & 1048575, obj))) {
                        }
                    } else {
                        continue;
                    }
                    i5++;
                    i3 = i;
                    i4 = i2;
                } else {
                    if (iK != 27) {
                        if (iK == 60 || iK == 68) {
                            if (q(i7, i6, obj)) {
                                if (!m(i6).d(zm7.c.h(iL & 1048575, obj))) {
                                }
                            } else {
                                continue;
                            }
                            i5++;
                            i3 = i;
                            i4 = i2;
                        } else if (iK != 49) {
                            if (iK != 50) {
                                continue;
                            } else {
                                Object objH = zm7.c.h(iL & 1048575, obj);
                                this.m.getClass();
                                o14 o14Var = (o14) objH;
                                if (o14Var.isEmpty()) {
                                    continue;
                                } else {
                                    if (((b58) ((n14) this.b[(i6 / 3) * 2]).a.y).x != d58.G) {
                                        continue;
                                    } else {
                                        ud6 ud6VarA = null;
                                        for (Object obj2 : o14Var.values()) {
                                            if (ud6VarA == null) {
                                                ud6VarA = rg5.c.a(obj2.getClass());
                                            }
                                            if (!ud6VarA.d(obj2)) {
                                            }
                                        }
                                    }
                                }
                            }
                            i5++;
                            i3 = i;
                            i4 = i2;
                        }
                    }
                    List list = (List) zm7.c.h(iL & 1048575, obj);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        ud6 ud6VarM = m(i6);
                        for (int i12 = 0; i12 < list.size(); i12++) {
                            if (ud6VarM.d(list.get(i12))) {
                            }
                        }
                    }
                    i5++;
                    i3 = i;
                    i4 = i2;
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003d */
    @Override // defpackage.ud6
    public final boolean e(yl2 yl2Var, yl2 yl2Var2) {
        int[] iArr = this.a;
        int length = iArr.length;
        int i = 0;
        while (true) {
            boolean zL = true;
            if (i < length) {
                int iL = L(i);
                long j = iL & 1048575;
                switch (K(iL)) {
                    case 0:
                        if (!j(yl2Var, yl2Var2, i)) {
                            zL = false;
                        } else {
                            ym7 ym7Var = zm7.c;
                            if (Double.doubleToLongBits(ym7Var.d(j, yl2Var)) != Double.doubleToLongBits(ym7Var.d(j, yl2Var2))) {
                                zL = false;
                            }
                        }
                        break;
                    case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                        if (!j(yl2Var, yl2Var2, i)) {
                            zL = false;
                        } else {
                            ym7 ym7Var2 = zm7.c;
                            if (Float.floatToIntBits(ym7Var2.e(j, yl2Var)) != Float.floatToIntBits(ym7Var2.e(j, yl2Var2))) {
                                zL = false;
                            }
                        }
                        break;
                    case 2:
                        if (!j(yl2Var, yl2Var2, i)) {
                            zL = false;
                        } else {
                            ym7 ym7Var3 = zm7.c;
                            if (ym7Var3.g(j, yl2Var) != ym7Var3.g(j, yl2Var2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 3:
                        if (!j(yl2Var, yl2Var2, i)) {
                            zL = false;
                        } else {
                            ym7 ym7Var4 = zm7.c;
                            if (ym7Var4.g(j, yl2Var) != ym7Var4.g(j, yl2Var2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 4:
                        if (!j(yl2Var, yl2Var2, i)) {
                            zL = false;
                        } else {
                            ym7 ym7Var5 = zm7.c;
                            if (ym7Var5.f(j, yl2Var) != ym7Var5.f(j, yl2Var2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 5:
                        if (!j(yl2Var, yl2Var2, i)) {
                            zL = false;
                        } else {
                            ym7 ym7Var6 = zm7.c;
                            if (ym7Var6.g(j, yl2Var) != ym7Var6.g(j, yl2Var2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 6:
                        if (!j(yl2Var, yl2Var2, i)) {
                            zL = false;
                        } else {
                            ym7 ym7Var7 = zm7.c;
                            if (ym7Var7.f(j, yl2Var) != ym7Var7.f(j, yl2Var2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 7:
                        if (!j(yl2Var, yl2Var2, i)) {
                            zL = false;
                        } else {
                            ym7 ym7Var8 = zm7.c;
                            if (ym7Var8.c(j, yl2Var) != ym7Var8.c(j, yl2Var2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 8:
                        if (!j(yl2Var, yl2Var2, i)) {
                            zL = false;
                        } else {
                            ym7 ym7Var9 = zm7.c;
                            if (!xd6.l(ym7Var9.h(j, yl2Var), ym7Var9.h(j, yl2Var2))) {
                                zL = false;
                            }
                        }
                        break;
                    case 9:
                        if (!j(yl2Var, yl2Var2, i)) {
                            zL = false;
                        } else {
                            ym7 ym7Var10 = zm7.c;
                            if (!xd6.l(ym7Var10.h(j, yl2Var), ym7Var10.h(j, yl2Var2))) {
                                zL = false;
                            }
                        }
                        break;
                    case 10:
                        if (!j(yl2Var, yl2Var2, i)) {
                            zL = false;
                        } else {
                            ym7 ym7Var11 = zm7.c;
                            if (!xd6.l(ym7Var11.h(j, yl2Var), ym7Var11.h(j, yl2Var2))) {
                                zL = false;
                            }
                        }
                        break;
                    case 11:
                        if (!j(yl2Var, yl2Var2, i)) {
                            zL = false;
                        } else {
                            ym7 ym7Var12 = zm7.c;
                            if (ym7Var12.f(j, yl2Var) != ym7Var12.f(j, yl2Var2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 12:
                        if (!j(yl2Var, yl2Var2, i)) {
                            zL = false;
                        } else {
                            ym7 ym7Var13 = zm7.c;
                            if (ym7Var13.f(j, yl2Var) != ym7Var13.f(j, yl2Var2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 13:
                        if (!j(yl2Var, yl2Var2, i)) {
                            zL = false;
                        } else {
                            ym7 ym7Var14 = zm7.c;
                            if (ym7Var14.f(j, yl2Var) != ym7Var14.f(j, yl2Var2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 14:
                        if (!j(yl2Var, yl2Var2, i)) {
                            zL = false;
                        } else {
                            ym7 ym7Var15 = zm7.c;
                            if (ym7Var15.g(j, yl2Var) != ym7Var15.g(j, yl2Var2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 15:
                        if (!j(yl2Var, yl2Var2, i)) {
                            zL = false;
                        } else {
                            ym7 ym7Var16 = zm7.c;
                            if (ym7Var16.f(j, yl2Var) != ym7Var16.f(j, yl2Var2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 16:
                        if (!j(yl2Var, yl2Var2, i)) {
                            zL = false;
                        } else {
                            ym7 ym7Var17 = zm7.c;
                            if (ym7Var17.g(j, yl2Var) != ym7Var17.g(j, yl2Var2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 17:
                        if (!j(yl2Var, yl2Var2, i)) {
                            zL = false;
                        } else {
                            ym7 ym7Var18 = zm7.c;
                            if (!xd6.l(ym7Var18.h(j, yl2Var), ym7Var18.h(j, yl2Var2))) {
                                zL = false;
                            }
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
                        ym7 ym7Var19 = zm7.c;
                        zL = xd6.l(ym7Var19.h(j, yl2Var), ym7Var19.h(j, yl2Var2));
                        break;
                    case 50:
                        ym7 ym7Var20 = zm7.c;
                        zL = xd6.l(ym7Var20.h(j, yl2Var), ym7Var20.h(j, yl2Var2));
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
                        long j2 = iArr[i + 2] & 1048575;
                        ym7 ym7Var21 = zm7.c;
                        if (ym7Var21.f(j2, yl2Var) != ym7Var21.f(j2, yl2Var2) || !xd6.l(ym7Var21.h(j, yl2Var), ym7Var21.h(j, yl2Var2))) {
                            zL = false;
                        }
                        break;
                }
                if (zL) {
                    i += 3;
                }
            } else {
                cm7 cm7Var = (cm7) this.l;
                cm7Var.getClass();
                bm7 bm7Var = yl2Var.unknownFields;
                cm7Var.getClass();
                if (bm7Var.equals(yl2Var2.unknownFields)) {
                    return true;
                }
            }
        }
        return false;
    }

    /*  JADX ERROR: Type inference failed
        ooo0oOOo0o0Oo.oOooOO00oo0: Type inference error: updates count limit reached with updateSeq = 18681. Try increasing type updates limit count.
        	at Oo00oo0OoO0o00.O00oOoOoO0oo.o0o0oOO0O00O00o(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:52)
        	at Oo00oo0OoO0o00.O00oOoOoO0oo.o00O0Oo0o0O(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:9)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.O0ooOOOO00OOOOO(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:26)
        */
    @Override // defpackage.ud6
    public final void f(java.lang.Object r19, defpackage.tk0 r20, defpackage.r02 r21) {
        /*
            Method dump skipped, instruction units count: 1868
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tc4.f(java.lang.Object, tk0, r02):void");
    }

    @Override // defpackage.ud6
    public final void g(Object obj, pm4 pm4Var) {
        pm4Var.getClass();
        M(obj, pm4Var);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00e1 */
    @Override // defpackage.ud6
    public final int h(yl2 yl2Var) {
        int i;
        int iB;
        int i2;
        int[] iArr = this.a;
        int length = iArr.length;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4 += 3) {
            int iL = L(i4);
            int i5 = iArr[i4];
            long j = 1048575 & iL;
            int i6 = 1237;
            int iHashCode = 37;
            switch (K(iL)) {
                case 0:
                    i = i3 * 53;
                    iB = a73.b(Double.doubleToLongBits(zm7.c.d(j, yl2Var)));
                    i3 = iB + i;
                    break;
                case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                    i = i3 * 53;
                    iB = Float.floatToIntBits(zm7.c.e(j, yl2Var));
                    i3 = iB + i;
                    break;
                case 2:
                    i = i3 * 53;
                    iB = a73.b(zm7.c.g(j, yl2Var));
                    i3 = iB + i;
                    break;
                case 3:
                    i = i3 * 53;
                    iB = a73.b(zm7.c.g(j, yl2Var));
                    i3 = iB + i;
                    break;
                case 4:
                    i = i3 * 53;
                    iB = zm7.c.f(j, yl2Var);
                    i3 = iB + i;
                    break;
                case 5:
                    i = i3 * 53;
                    iB = a73.b(zm7.c.g(j, yl2Var));
                    i3 = iB + i;
                    break;
                case 6:
                    i = i3 * 53;
                    iB = zm7.c.f(j, yl2Var);
                    i3 = iB + i;
                    break;
                case 7:
                    i2 = i3 * 53;
                    boolean zC = zm7.c.c(j, yl2Var);
                    Charset charset = a73.a;
                    if (zC) {
                        i6 = 1231;
                    }
                    i3 = i6 + i2;
                    break;
                case 8:
                    i = i3 * 53;
                    iB = ((String) zm7.c.h(j, yl2Var)).hashCode();
                    i3 = iB + i;
                    break;
                case 9:
                    Object objH = zm7.c.h(j, yl2Var);
                    if (objH != null) {
                        iHashCode = objH.hashCode();
                    }
                    i3 = (i3 * 53) + iHashCode;
                    break;
                case 10:
                    i = i3 * 53;
                    iB = zm7.c.h(j, yl2Var).hashCode();
                    i3 = iB + i;
                    break;
                case 11:
                    i = i3 * 53;
                    iB = zm7.c.f(j, yl2Var);
                    i3 = iB + i;
                    break;
                case 12:
                    i = i3 * 53;
                    iB = zm7.c.f(j, yl2Var);
                    i3 = iB + i;
                    break;
                case 13:
                    i = i3 * 53;
                    iB = zm7.c.f(j, yl2Var);
                    i3 = iB + i;
                    break;
                case 14:
                    i = i3 * 53;
                    iB = a73.b(zm7.c.g(j, yl2Var));
                    i3 = iB + i;
                    break;
                case 15:
                    i = i3 * 53;
                    iB = zm7.c.f(j, yl2Var);
                    i3 = iB + i;
                    break;
                case 16:
                    i = i3 * 53;
                    iB = a73.b(zm7.c.g(j, yl2Var));
                    i3 = iB + i;
                    break;
                case 17:
                    Object objH2 = zm7.c.h(j, yl2Var);
                    if (objH2 != null) {
                        iHashCode = objH2.hashCode();
                    }
                    i3 = (i3 * 53) + iHashCode;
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
                    i = i3 * 53;
                    iB = zm7.c.h(j, yl2Var).hashCode();
                    i3 = iB + i;
                    break;
                case 50:
                    i = i3 * 53;
                    iB = zm7.c.h(j, yl2Var).hashCode();
                    i3 = iB + i;
                    break;
                case 51:
                    if (q(i5, i4, yl2Var)) {
                        i = i3 * 53;
                        iB = a73.b(Double.doubleToLongBits(((Double) zm7.c.h(j, yl2Var)).doubleValue()));
                        i3 = iB + i;
                    }
                    break;
                case 52:
                    if (q(i5, i4, yl2Var)) {
                        i = i3 * 53;
                        iB = Float.floatToIntBits(((Float) zm7.c.h(j, yl2Var)).floatValue());
                        i3 = iB + i;
                    }
                    break;
                case 53:
                    if (q(i5, i4, yl2Var)) {
                        i = i3 * 53;
                        iB = a73.b(z(j, yl2Var));
                        i3 = iB + i;
                    }
                    break;
                case 54:
                    if (q(i5, i4, yl2Var)) {
                        i = i3 * 53;
                        iB = a73.b(z(j, yl2Var));
                        i3 = iB + i;
                    }
                    break;
                case 55:
                    if (q(i5, i4, yl2Var)) {
                        i = i3 * 53;
                        iB = y(j, yl2Var);
                        i3 = iB + i;
                    }
                    break;
                case 56:
                    if (q(i5, i4, yl2Var)) {
                        i = i3 * 53;
                        iB = a73.b(z(j, yl2Var));
                        i3 = iB + i;
                    }
                    break;
                case 57:
                    if (q(i5, i4, yl2Var)) {
                        i = i3 * 53;
                        iB = y(j, yl2Var);
                        i3 = iB + i;
                    }
                    break;
                case 58:
                    if (q(i5, i4, yl2Var)) {
                        i2 = i3 * 53;
                        boolean zBooleanValue = ((Boolean) zm7.c.h(j, yl2Var)).booleanValue();
                        Charset charset2 = a73.a;
                        if (zBooleanValue) {
                            i6 = 1231;
                        }
                        i3 = i6 + i2;
                    }
                    break;
                case 59:
                    if (q(i5, i4, yl2Var)) {
                        i = i3 * 53;
                        iB = ((String) zm7.c.h(j, yl2Var)).hashCode();
                        i3 = iB + i;
                    }
                    break;
                case 60:
                    if (q(i5, i4, yl2Var)) {
                        i = i3 * 53;
                        iB = zm7.c.h(j, yl2Var).hashCode();
                        i3 = iB + i;
                    }
                    break;
                case 61:
                    if (q(i5, i4, yl2Var)) {
                        i = i3 * 53;
                        iB = zm7.c.h(j, yl2Var).hashCode();
                        i3 = iB + i;
                    }
                    break;
                case 62:
                    if (q(i5, i4, yl2Var)) {
                        i = i3 * 53;
                        iB = y(j, yl2Var);
                        i3 = iB + i;
                    }
                    break;
                case 63:
                    if (q(i5, i4, yl2Var)) {
                        i = i3 * 53;
                        iB = y(j, yl2Var);
                        i3 = iB + i;
                    }
                    break;
                case 64:
                    if (q(i5, i4, yl2Var)) {
                        i = i3 * 53;
                        iB = y(j, yl2Var);
                        i3 = iB + i;
                    }
                    break;
                case 65:
                    if (q(i5, i4, yl2Var)) {
                        i = i3 * 53;
                        iB = a73.b(z(j, yl2Var));
                        i3 = iB + i;
                    }
                    break;
                case 66:
                    if (q(i5, i4, yl2Var)) {
                        i = i3 * 53;
                        iB = y(j, yl2Var);
                        i3 = iB + i;
                    }
                    break;
                case 67:
                    if (q(i5, i4, yl2Var)) {
                        i = i3 * 53;
                        iB = a73.b(z(j, yl2Var));
                        i3 = iB + i;
                    }
                    break;
                case 68:
                    if (q(i5, i4, yl2Var)) {
                        i = i3 * 53;
                        iB = zm7.c.h(j, yl2Var).hashCode();
                        i3 = iB + i;
                    }
                    break;
            }
        }
        ((cm7) this.l).getClass();
        return yl2Var.unknownFields.hashCode() + (i3 * 53);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:129:0x0320 */
    /* JADX WARN: Code duplicated, block: B:134:0x032d */
    /* JADX WARN: Code duplicated, block: B:135:0x033f */
    /* JADX WARN: Code duplicated, block: B:136:0x0350 */
    /* JADX WARN: Code duplicated, block: B:138:0x0359 */
    /* JADX WARN: Code duplicated, block: B:140:0x0362 */
    /* JADX WARN: Code duplicated, block: B:141:0x036f */
    /* JADX WARN: Code duplicated, block: B:142:0x037b */
    /* JADX WARN: Code duplicated, block: B:144:0x037f */
    /* JADX WARN: Code duplicated, block: B:146:0x038c */
    /* JADX WARN: Code duplicated, block: B:147:0x0394 */
    /* JADX WARN: Code duplicated, block: B:148:0x03a2 */
    /* JADX WARN: Code duplicated, block: B:149:0x03ac */
    /* JADX WARN: Code duplicated, block: B:151:0x03b0 */
    /* JADX WARN: Code duplicated, block: B:152:0x03bb */
    /* JADX WARN: Code duplicated, block: B:153:0x03c2 */
    /* JADX WARN: Code duplicated, block: B:154:0x03ca */
    /* JADX WARN: Code duplicated, block: B:155:0x03d0 */
    /* JADX WARN: Code duplicated, block: B:156:0x03d7 */
    /* JADX WARN: Code duplicated, block: B:157:0x03e3 */
    /* JADX WARN: Code duplicated, block: B:158:0x03ee */
    /* JADX WARN: Code duplicated, block: B:159:0x03f9 */
    /* JADX WARN: Code duplicated, block: B:160:0x0400 */
    /* JADX WARN: Code duplicated, block: B:217:0x05fe */
    /* JADX WARN: Code duplicated, block: B:353:0x0329 */
    @Override // defpackage.ud6
    public final int i(yl2 yl2Var) {
        int i;
        int iH;
        int iH2;
        int iH3;
        int iJ;
        int iH4;
        int iJ2;
        int iH5;
        int iH6;
        int iF;
        int iC;
        int i2;
        int i3;
        int iH7;
        int size;
        int i4;
        int iH8;
        int iH9;
        int size2;
        int iH10;
        int i5;
        int iA;
        int i6;
        int iJ3;
        int size3;
        int i7;
        int i8;
        b58 b58Var;
        int iH11;
        int iJ4;
        int size4;
        int i9;
        int iH12;
        int iH13;
        int iH14;
        int iJ5;
        int iH15;
        int iJ6;
        int iH16;
        int i10;
        tc4 tc4Var = this;
        yl2 yl2Var2 = yl2Var;
        Unsafe unsafe = o;
        int i11 = 1048575;
        int i12 = 1048575;
        int i13 = 0;
        int i14 = 0;
        int iF2 = 0;
        while (true) {
            int[] iArr = tc4Var.a;
            if (i13 >= iArr.length) {
                ((cm7) tc4Var.l).getClass();
                return yl2Var2.unknownFields.b() + iF2;
            }
            int iL = tc4Var.L(i13);
            int iK = K(iL);
            int i15 = iArr[i13];
            int i16 = iArr[i13 + 2];
            int i17 = i16 & i11;
            int i18 = 1;
            if (iK <= 17) {
                if (i17 != i12) {
                    i14 = i17 == i11 ? 0 : unsafe.getInt(yl2Var2, i17);
                    i12 = i17;
                }
                i = 1 << (i16 >>> 20);
            } else {
                i = 0;
            }
            long j = iL & i11;
            if (iK >= q32.y.x) {
                int i19 = q32.z.x;
            }
            char c = '?';
            switch (iK) {
                case 0:
                    if (tc4Var.o(yl2Var2, i13, i12, i14, i)) {
                        iH = vk0.h(i15) + 8;
                        iF2 += iH;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                    if (tc4Var.o(yl2Var2, i13, i12, i14, i)) {
                        iH2 = vk0.h(i15);
                        iH6 = iH2 + 4;
                        iF2 += iH6;
                    }
                    tc4Var = this;
                    yl2Var2 = yl2Var;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 2:
                    if (tc4Var.o(yl2Var2, i13, i12, i14, i)) {
                        long j2 = unsafe.getLong(yl2Var2, j);
                        iH3 = vk0.h(i15);
                        iJ = vk0.j(j2);
                        iF2 += iJ + iH3;
                    }
                    tc4Var = this;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 3:
                    if (tc4Var.o(yl2Var2, i13, i12, i14, i)) {
                        long j3 = unsafe.getLong(yl2Var2, j);
                        iH3 = vk0.h(i15);
                        iJ = vk0.j(j3);
                        iF2 += iJ + iH3;
                    }
                    tc4Var = this;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 4:
                    if (tc4Var.o(yl2Var2, i13, i12, i14, i)) {
                        int i20 = unsafe.getInt(yl2Var2, j);
                        iH4 = vk0.h(i15);
                        iJ2 = vk0.j(i20);
                        iF = iJ2 + iH4;
                        iF2 += iF;
                    }
                    tc4Var = this;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 5:
                    if (tc4Var.o(yl2Var2, i13, i12, i14, i)) {
                        iH5 = vk0.h(i15);
                        iH6 = iH5 + 8;
                        iF2 += iH6;
                    }
                    tc4Var = this;
                    yl2Var2 = yl2Var;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 6:
                    if (tc4Var.o(yl2Var2, i13, i12, i14, i)) {
                        iH2 = vk0.h(i15);
                        iH6 = iH2 + 4;
                        iF2 += iH6;
                    }
                    tc4Var = this;
                    yl2Var2 = yl2Var;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 7:
                    if (tc4Var.o(yl2Var2, i13, i12, i14, i)) {
                        iH6 = vk0.h(i15) + 1;
                        iF2 += iH6;
                    }
                    tc4Var = this;
                    yl2Var2 = yl2Var;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 8:
                    if (tc4Var.o(yl2Var2, i13, i12, i14, i)) {
                        Object object = unsafe.getObject(yl2Var2, j);
                        iF2 = (object instanceof u80 ? vk0.f(i15, (u80) object) : vk0.g((String) object) + vk0.h(i15)) + iF2;
                    }
                    tc4Var = this;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 9:
                    if (tc4Var.o(yl2Var2, i13, i12, i14, i)) {
                        Object object2 = unsafe.getObject(yl2Var2, j);
                        ud6 ud6VarM = tc4Var.m(i13);
                        Class cls = xd6.a;
                        int iH17 = vk0.h(i15);
                        int iA2 = ((t3) object2).a(ud6VarM);
                        iF2 += vk0.i(iA2) + iA2 + iH17;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 10:
                    if (tc4Var.o(yl2Var2, i13, i12, i14, i)) {
                        iF = vk0.f(i15, (u80) unsafe.getObject(yl2Var2, j));
                        iF2 += iF;
                    }
                    tc4Var = this;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 11:
                    if (tc4Var.o(yl2Var2, i13, i12, i14, i)) {
                        int i21 = unsafe.getInt(yl2Var2, j);
                        iH4 = vk0.h(i15);
                        iJ2 = vk0.i(i21);
                        iF = iJ2 + iH4;
                        iF2 += iF;
                    }
                    tc4Var = this;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 12:
                    if (tc4Var.o(yl2Var2, i13, i12, i14, i)) {
                        int i22 = unsafe.getInt(yl2Var2, j);
                        iH4 = vk0.h(i15);
                        iJ2 = vk0.j(i22);
                        iF = iJ2 + iH4;
                        iF2 += iF;
                    }
                    tc4Var = this;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 13:
                    if (tc4Var.o(yl2Var2, i13, i12, i14, i)) {
                        iH2 = vk0.h(i15);
                        iH6 = iH2 + 4;
                        iF2 += iH6;
                    }
                    tc4Var = this;
                    yl2Var2 = yl2Var;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 14:
                    if (tc4Var.o(yl2Var2, i13, i12, i14, i)) {
                        iH5 = vk0.h(i15);
                        iH6 = iH5 + 8;
                        iF2 += iH6;
                    }
                    tc4Var = this;
                    yl2Var2 = yl2Var;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 15:
                    if (tc4Var.o(yl2Var2, i13, i12, i14, i)) {
                        int i23 = unsafe.getInt(yl2Var2, j);
                        iH4 = vk0.h(i15);
                        iJ2 = vk0.i((i23 >> 31) ^ (i23 << 1));
                        iF = iJ2 + iH4;
                        iF2 += iF;
                    }
                    tc4Var = this;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 16:
                    if (tc4Var.o(yl2Var2, i13, i12, i14, i)) {
                        long j4 = unsafe.getLong(yl2Var2, j);
                        iH3 = vk0.h(i15);
                        iJ = vk0.j((j4 >> 63) ^ (j4 << 1));
                        iF2 += iJ + iH3;
                    }
                    tc4Var = this;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 17:
                    if (tc4Var.o(yl2Var2, i13, i12, i14, i)) {
                        iH = ((t3) unsafe.getObject(yl2Var2, j)).a(tc4Var.m(i13)) + (vk0.h(i15) * 2);
                        iF2 += iH;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 18:
                    iC = xd6.c(i15, (List) unsafe.getObject(yl2Var2, j));
                    iF2 += iC;
                    i12 = i12;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 19:
                    iC = xd6.b(i15, (List) unsafe.getObject(yl2Var2, j));
                    iF2 += iC;
                    i12 = i12;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 20:
                    i12 = i12;
                    i2 = i14;
                    i3 = 0;
                    List list = (List) unsafe.getObject(yl2Var2, j);
                    Class cls2 = xd6.a;
                    if (list.size() == 0) {
                        iH7 = i3;
                    } else {
                        iH7 = (vk0.h(i15) * list.size()) + xd6.e(list);
                    }
                    iF2 += iH7;
                    i14 = i2;
                    i12 = i12;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 21:
                    i12 = i12;
                    i2 = i14;
                    i3 = 0;
                    List list2 = (List) unsafe.getObject(yl2Var2, j);
                    Class cls3 = xd6.a;
                    size = list2.size();
                    if (size == 0) {
                        iH7 = i3;
                    } else {
                        i4 = xd6.i(list2);
                        iH8 = vk0.h(i15);
                        iH7 = (iH8 * size) + i4;
                    }
                    iF2 += iH7;
                    i14 = i2;
                    i12 = i12;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 22:
                    i12 = i12;
                    i2 = i14;
                    i3 = 0;
                    List list3 = (List) unsafe.getObject(yl2Var2, j);
                    Class cls4 = xd6.a;
                    size = list3.size();
                    if (size == 0) {
                        iH7 = i3;
                    } else {
                        i4 = xd6.d(list3);
                        iH8 = vk0.h(i15);
                        iH7 = (iH8 * size) + i4;
                    }
                    iF2 += iH7;
                    i14 = i2;
                    i12 = i12;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 23:
                    iC = xd6.c(i15, (List) unsafe.getObject(yl2Var2, j));
                    iF2 += iC;
                    i12 = i12;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 24:
                    iC = xd6.b(i15, (List) unsafe.getObject(yl2Var2, j));
                    iF2 += iC;
                    i12 = i12;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 25:
                    i12 = i12;
                    i2 = i14;
                    List list4 = (List) unsafe.getObject(yl2Var2, j);
                    Class cls5 = xd6.a;
                    int size5 = list4.size();
                    iF2 += size5 == 0 ? 0 : (vk0.h(i15) + 1) * size5;
                    i14 = i2;
                    i12 = i12;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 26:
                    i12 = i12;
                    i2 = i14;
                    i3 = 0;
                    List list5 = (List) unsafe.getObject(yl2Var2, j);
                    Class cls6 = xd6.a;
                    int size6 = list5.size();
                    if (size6 == 0) {
                        iH7 = i3;
                    } else {
                        iH7 = vk0.h(i15) * size6;
                        for (int i24 = 0; i24 < size6; i24++) {
                            Object obj = list5.get(i24);
                            if (obj instanceof u80) {
                                int size7 = ((u80) obj).size();
                                iH7 = vk0.i(size7) + size7 + iH7;
                            } else {
                                iH7 = vk0.g((String) obj) + iH7;
                            }
                        }
                    }
                    iF2 += iH7;
                    i14 = i2;
                    i12 = i12;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 27:
                    i12 = i12;
                    i2 = i14;
                    List list6 = (List) unsafe.getObject(yl2Var2, j);
                    ud6 ud6VarM2 = tc4Var.m(i13);
                    Class cls7 = xd6.a;
                    int size8 = list6.size();
                    if (size8 == 0) {
                        iH9 = 0;
                    } else {
                        iH9 = vk0.h(i15) * size8;
                        for (int i25 = 0; i25 < size8; i25++) {
                            int iA3 = ((t3) list6.get(i25)).a(ud6VarM2);
                            iH9 += vk0.i(iA3) + iA3;
                        }
                    }
                    iF2 += iH9;
                    i14 = i2;
                    i12 = i12;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 28:
                    i12 = i12;
                    i2 = i14;
                    i3 = 0;
                    List list7 = (List) unsafe.getObject(yl2Var2, j);
                    Class cls8 = xd6.a;
                    int size9 = list7.size();
                    if (size9 == 0) {
                        iH7 = i3;
                    } else {
                        iH7 = vk0.h(i15) * size9;
                        for (int i26 = 0; i26 < list7.size(); i26++) {
                            int size10 = ((u80) list7.get(i26)).size();
                            iH7 += vk0.i(size10) + size10;
                        }
                    }
                    iF2 += iH7;
                    i14 = i2;
                    i12 = i12;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 29:
                    i12 = i12;
                    i2 = i14;
                    i3 = 0;
                    List list8 = (List) unsafe.getObject(yl2Var2, j);
                    Class cls9 = xd6.a;
                    size = list8.size();
                    if (size == 0) {
                        iH7 = i3;
                    } else {
                        i4 = xd6.h(list8);
                        iH8 = vk0.h(i15);
                        iH7 = (iH8 * size) + i4;
                    }
                    iF2 += iH7;
                    i14 = i2;
                    i12 = i12;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 30:
                    i12 = i12;
                    i2 = i14;
                    i3 = 0;
                    List list9 = (List) unsafe.getObject(yl2Var2, j);
                    Class cls10 = xd6.a;
                    size = list9.size();
                    if (size == 0) {
                        iH7 = i3;
                    } else {
                        i4 = xd6.a(list9);
                        iH8 = vk0.h(i15);
                        iH7 = (iH8 * size) + i4;
                    }
                    iF2 += iH7;
                    i14 = i2;
                    i12 = i12;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 31:
                    iC = xd6.b(i15, (List) unsafe.getObject(yl2Var2, j));
                    iF2 += iC;
                    i12 = i12;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 32:
                    iC = xd6.c(i15, (List) unsafe.getObject(yl2Var2, j));
                    iF2 += iC;
                    i12 = i12;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 33:
                    i12 = i12;
                    i2 = i14;
                    i3 = 0;
                    List list10 = (List) unsafe.getObject(yl2Var2, j);
                    Class cls11 = xd6.a;
                    size = list10.size();
                    if (size == 0) {
                        iH7 = i3;
                    } else {
                        i4 = xd6.f(list10);
                        iH8 = vk0.h(i15);
                        iH7 = (iH8 * size) + i4;
                    }
                    iF2 += iH7;
                    i14 = i2;
                    i12 = i12;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 34:
                    i12 = i12;
                    i2 = i14;
                    i3 = 0;
                    List list11 = (List) unsafe.getObject(yl2Var2, j);
                    Class cls12 = xd6.a;
                    size = list11.size();
                    if (size == 0) {
                        iH7 = i3;
                    } else {
                        i4 = xd6.g(list11);
                        iH8 = vk0.h(i15);
                        iH7 = (iH8 * size) + i4;
                    }
                    iF2 += iH7;
                    i14 = i2;
                    i12 = i12;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 35:
                    i12 = i12;
                    i2 = i14;
                    List list12 = (List) unsafe.getObject(yl2Var2, j);
                    Class cls13 = xd6.a;
                    size2 = list12.size() * 8;
                    if (size2 > 0) {
                        iH10 = vk0.h(i15);
                        i5 = vk0.i(size2);
                        iF2 += i5 + iH10 + size2;
                    }
                    i14 = i2;
                    i12 = i12;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 36:
                    i12 = i12;
                    i2 = i14;
                    List list13 = (List) unsafe.getObject(yl2Var2, j);
                    Class cls14 = xd6.a;
                    size2 = list13.size() * 4;
                    if (size2 > 0) {
                        iH10 = vk0.h(i15);
                        i5 = vk0.i(size2);
                        iF2 += i5 + iH10 + size2;
                    }
                    i14 = i2;
                    i12 = i12;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 37:
                    i12 = i12;
                    i2 = i14;
                    size2 = xd6.e((List) unsafe.getObject(yl2Var2, j));
                    if (size2 > 0) {
                        iH10 = vk0.h(i15);
                        i5 = vk0.i(size2);
                        iF2 += i5 + iH10 + size2;
                    }
                    i14 = i2;
                    i12 = i12;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 38:
                    i12 = i12;
                    i2 = i14;
                    size2 = xd6.i((List) unsafe.getObject(yl2Var2, j));
                    if (size2 > 0) {
                        iH10 = vk0.h(i15);
                        i5 = vk0.i(size2);
                        iF2 += i5 + iH10 + size2;
                    }
                    i14 = i2;
                    i12 = i12;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 39:
                    i12 = i12;
                    i2 = i14;
                    size2 = xd6.d((List) unsafe.getObject(yl2Var2, j));
                    if (size2 > 0) {
                        iH10 = vk0.h(i15);
                        i5 = vk0.i(size2);
                        iF2 += i5 + iH10 + size2;
                    }
                    i14 = i2;
                    i12 = i12;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 40:
                    i12 = i12;
                    i2 = i14;
                    List list14 = (List) unsafe.getObject(yl2Var2, j);
                    Class cls15 = xd6.a;
                    size2 = list14.size() * 8;
                    if (size2 > 0) {
                        iH10 = vk0.h(i15);
                        i5 = vk0.i(size2);
                        iF2 += i5 + iH10 + size2;
                    }
                    i14 = i2;
                    i12 = i12;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 41:
                    i12 = i12;
                    i2 = i14;
                    List list15 = (List) unsafe.getObject(yl2Var2, j);
                    Class cls16 = xd6.a;
                    size2 = list15.size() * 4;
                    if (size2 > 0) {
                        iH10 = vk0.h(i15);
                        i5 = vk0.i(size2);
                        iF2 += i5 + iH10 + size2;
                    }
                    i14 = i2;
                    i12 = i12;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 42:
                    i12 = i12;
                    i2 = i14;
                    List list16 = (List) unsafe.getObject(yl2Var2, j);
                    Class cls17 = xd6.a;
                    size2 = list16.size();
                    if (size2 > 0) {
                        iH10 = vk0.h(i15);
                        i5 = vk0.i(size2);
                        iF2 += i5 + iH10 + size2;
                    }
                    i14 = i2;
                    i12 = i12;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 43:
                    i12 = i12;
                    i2 = i14;
                    size2 = xd6.h((List) unsafe.getObject(yl2Var2, j));
                    if (size2 > 0) {
                        iH10 = vk0.h(i15);
                        i5 = vk0.i(size2);
                        iF2 += i5 + iH10 + size2;
                    }
                    i14 = i2;
                    i12 = i12;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 44:
                    i12 = i12;
                    i2 = i14;
                    size2 = xd6.a((List) unsafe.getObject(yl2Var2, j));
                    if (size2 > 0) {
                        iH10 = vk0.h(i15);
                        i5 = vk0.i(size2);
                        iF2 += i5 + iH10 + size2;
                    }
                    i14 = i2;
                    i12 = i12;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 45:
                    i12 = i12;
                    i2 = i14;
                    List list17 = (List) unsafe.getObject(yl2Var2, j);
                    Class cls18 = xd6.a;
                    size2 = list17.size() * 4;
                    if (size2 > 0) {
                        iH10 = vk0.h(i15);
                        i5 = vk0.i(size2);
                        iF2 += i5 + iH10 + size2;
                    }
                    i14 = i2;
                    i12 = i12;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 46:
                    i12 = i12;
                    i2 = i14;
                    List list18 = (List) unsafe.getObject(yl2Var2, j);
                    Class cls19 = xd6.a;
                    size2 = list18.size() * 8;
                    if (size2 > 0) {
                        iH10 = vk0.h(i15);
                        i5 = vk0.i(size2);
                        iF2 += i5 + iH10 + size2;
                    }
                    i14 = i2;
                    i12 = i12;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 47:
                    i12 = i12;
                    i2 = i14;
                    size2 = xd6.f((List) unsafe.getObject(yl2Var2, j));
                    if (size2 > 0) {
                        iH10 = vk0.h(i15);
                        i5 = vk0.i(size2);
                        iF2 += i5 + iH10 + size2;
                    }
                    i14 = i2;
                    i12 = i12;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 48:
                    i12 = i12;
                    i2 = i14;
                    size2 = xd6.g((List) unsafe.getObject(yl2Var2, j));
                    if (size2 > 0) {
                        iH10 = vk0.h(i15);
                        i5 = vk0.i(size2);
                        iF2 += i5 + iH10 + size2;
                    }
                    i14 = i2;
                    i12 = i12;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 49:
                    i12 = i12;
                    i2 = i14;
                    List list19 = (List) unsafe.getObject(yl2Var2, j);
                    ud6 ud6VarM3 = tc4Var.m(i13);
                    Class cls20 = xd6.a;
                    int size11 = list19.size();
                    if (size11 == 0) {
                        iA = 0;
                    } else {
                        iA = 0;
                        for (int i27 = 0; i27 < size11; i27++) {
                            iA += ((t3) list19.get(i27)).a(ud6VarM3) + (vk0.h(i15) * 2);
                        }
                    }
                    iF2 += iA;
                    i14 = i2;
                    i12 = i12;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 50:
                    Object object3 = unsafe.getObject(yl2Var2, j);
                    Object obj2 = tc4Var.b[(i13 / 3) * 2];
                    tc4Var.m.getClass();
                    o14 o14Var = (o14) object3;
                    n14 n14Var = (n14) obj2;
                    if (o14Var.isEmpty()) {
                        i6 = 0;
                    } else {
                        i6 = 0;
                        for (Map.Entry entry : o14Var.entrySet()) {
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            n14Var.getClass();
                            int iH18 = vk0.h(i15);
                            n21 n21Var = n14Var.a;
                            char c2 = c;
                            b58 b58Var2 = (b58) n21Var.x;
                            int i28 = p32.c;
                            int iH19 = vk0.h(i18);
                            int i29 = i18;
                            v48 v48Var = b58.A;
                            if (b58Var2 == v48Var) {
                                iH19 *= 2;
                            }
                            int i30 = i12;
                            switch (b58Var2.ordinal()) {
                                case 0:
                                    ((Double) key).getClass();
                                    iJ3 = 8;
                                    i8 = iJ3 + iH19;
                                    b58Var = (b58) n21Var.y;
                                    iH11 = vk0.h(2);
                                    if (b58Var == v48Var) {
                                        iH11 *= 2;
                                    }
                                    switch (b58Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iJ4 = 8;
                                            int i31 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31) + i31 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                                            ((Float) value).getClass();
                                            iJ4 = 4;
                                            int i32 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i32) + i32 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 2:
                                            iJ4 = vk0.j(((Long) value).longValue());
                                            int i33 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i33) + i33 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 3:
                                            iJ4 = vk0.j(((Long) value).longValue());
                                            int i34 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i34) + i34 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 4:
                                            iJ4 = vk0.j(((Integer) value).intValue());
                                            int i35 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i35) + i35 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iJ4 = 8;
                                            int i36 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i36) + i36 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iJ4 = 4;
                                            int i37 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i37) + i37 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iJ4 = i29;
                                            int i38 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i38) + i38 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 8:
                                            if (value instanceof u80) {
                                                size4 = ((u80) value).size();
                                                i9 = vk0.i(size4);
                                                iJ4 = size4 + i9;
                                            } else {
                                                iJ4 = vk0.g((String) value);
                                            }
                                            int i39 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i39) + i39 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 9:
                                            iJ4 = ((yl2) ((t3) value)).a(null);
                                            int i310 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i310) + i310 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 10:
                                            size4 = ((yl2) ((t3) value)).a(null);
                                            i9 = vk0.i(size4);
                                            iJ4 = size4 + i9;
                                            int i311 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311) + i311 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 11:
                                            if (value instanceof u80) {
                                                size4 = ((u80) value).size();
                                                i9 = vk0.i(size4);
                                            } else {
                                                size4 = ((byte[]) value).length;
                                                i9 = vk0.i(size4);
                                            }
                                            iJ4 = size4 + i9;
                                            int i312 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i312) + i312 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 12:
                                            iJ4 = vk0.i(((Integer) value).intValue());
                                            int i313 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i313) + i313 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 13:
                                            iJ4 = vk0.j(((Integer) value).intValue());
                                            int i314 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i314) + i314 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iJ4 = 4;
                                            int i315 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i315) + i315 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iJ4 = 8;
                                            int i316 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i316) + i316 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 16:
                                            int iIntValue = ((Integer) value).intValue();
                                            iJ4 = vk0.i((iIntValue >> 31) ^ (iIntValue << 1));
                                            int i317 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i317) + i317 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 17:
                                            long jLongValue = ((Long) value).longValue();
                                            iJ4 = vk0.j((jLongValue << i29) ^ (jLongValue >> c2));
                                            int i318 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i318) + i318 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        default:
                                            of7.n("There is no way to get here, but the compiler thinks otherwise.");
                                            return 0;
                                    }
                                    break;
                                case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                                    ((Float) key).getClass();
                                    iJ3 = 4;
                                    i8 = iJ3 + iH19;
                                    b58Var = (b58) n21Var.y;
                                    iH11 = vk0.h(2);
                                    if (b58Var == v48Var) {
                                        iH11 *= 2;
                                    }
                                    switch (b58Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iJ4 = 8;
                                            int i319 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i319) + i319 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                                            ((Float) value).getClass();
                                            iJ4 = 4;
                                            int i3110 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3110) + i3110 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 2:
                                            iJ4 = vk0.j(((Long) value).longValue());
                                            int i3111 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111) + i3111 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 3:
                                            iJ4 = vk0.j(((Long) value).longValue());
                                            int i3112 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3112) + i3112 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 4:
                                            iJ4 = vk0.j(((Integer) value).intValue());
                                            int i3113 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3113) + i3113 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iJ4 = 8;
                                            int i3114 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3114) + i3114 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iJ4 = 4;
                                            int i3115 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3115) + i3115 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iJ4 = i29;
                                            int i3116 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3116) + i3116 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 8:
                                            if (value instanceof u80) {
                                                size4 = ((u80) value).size();
                                                i9 = vk0.i(size4);
                                                iJ4 = size4 + i9;
                                            } else {
                                                iJ4 = vk0.g((String) value);
                                            }
                                            int i3117 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3117) + i3117 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 9:
                                            iJ4 = ((yl2) ((t3) value)).a(null);
                                            int i3118 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3118) + i3118 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 10:
                                            size4 = ((yl2) ((t3) value)).a(null);
                                            i9 = vk0.i(size4);
                                            iJ4 = size4 + i9;
                                            int i3119 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3119) + i3119 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 11:
                                            if (value instanceof u80) {
                                                size4 = ((u80) value).size();
                                                i9 = vk0.i(size4);
                                            } else {
                                                size4 = ((byte[]) value).length;
                                                i9 = vk0.i(size4);
                                            }
                                            iJ4 = size4 + i9;
                                            int i31110 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31110) + i31110 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 12:
                                            iJ4 = vk0.i(((Integer) value).intValue());
                                            int i31111 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111) + i31111 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 13:
                                            iJ4 = vk0.j(((Integer) value).intValue());
                                            int i31112 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31112) + i31112 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iJ4 = 4;
                                            int i31113 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31113) + i31113 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iJ4 = 8;
                                            int i31114 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31114) + i31114 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 16:
                                            int iIntValue2 = ((Integer) value).intValue();
                                            iJ4 = vk0.i((iIntValue2 >> 31) ^ (iIntValue2 << 1));
                                            int i31115 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31115) + i31115 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 17:
                                            long jLongValue2 = ((Long) value).longValue();
                                            iJ4 = vk0.j((jLongValue2 << i29) ^ (jLongValue2 >> c2));
                                            int i31116 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31116) + i31116 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        default:
                                            of7.n("There is no way to get here, but the compiler thinks otherwise.");
                                            return 0;
                                    }
                                    break;
                                case 2:
                                    i14 = i14;
                                    iJ3 = vk0.j(((Long) key).longValue());
                                    i8 = iJ3 + iH19;
                                    b58Var = (b58) n21Var.y;
                                    iH11 = vk0.h(2);
                                    if (b58Var == v48Var) {
                                        iH11 *= 2;
                                    }
                                    switch (b58Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iJ4 = 8;
                                            int i31117 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31117) + i31117 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                                            ((Float) value).getClass();
                                            iJ4 = 4;
                                            int i31118 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31118) + i31118 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 2:
                                            iJ4 = vk0.j(((Long) value).longValue());
                                            int i31119 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31119) + i31119 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 3:
                                            iJ4 = vk0.j(((Long) value).longValue());
                                            int i311110 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311110) + i311110 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 4:
                                            iJ4 = vk0.j(((Integer) value).intValue());
                                            int i311111 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111) + i311111 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iJ4 = 8;
                                            int i311112 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311112) + i311112 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iJ4 = 4;
                                            int i311113 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311113) + i311113 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iJ4 = i29;
                                            int i311114 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311114) + i311114 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 8:
                                            if (value instanceof u80) {
                                                size4 = ((u80) value).size();
                                                i9 = vk0.i(size4);
                                                iJ4 = size4 + i9;
                                            } else {
                                                iJ4 = vk0.g((String) value);
                                            }
                                            int i311115 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311115) + i311115 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 9:
                                            iJ4 = ((yl2) ((t3) value)).a(null);
                                            int i311116 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311116) + i311116 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 10:
                                            size4 = ((yl2) ((t3) value)).a(null);
                                            i9 = vk0.i(size4);
                                            iJ4 = size4 + i9;
                                            int i311117 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311117) + i311117 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 11:
                                            if (value instanceof u80) {
                                                size4 = ((u80) value).size();
                                                i9 = vk0.i(size4);
                                            } else {
                                                size4 = ((byte[]) value).length;
                                                i9 = vk0.i(size4);
                                            }
                                            iJ4 = size4 + i9;
                                            int i311118 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311118) + i311118 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 12:
                                            iJ4 = vk0.i(((Integer) value).intValue());
                                            int i311119 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311119) + i311119 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 13:
                                            iJ4 = vk0.j(((Integer) value).intValue());
                                            int i3111110 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111110) + i3111110 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iJ4 = 4;
                                            int i3111111 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111111) + i3111111 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iJ4 = 8;
                                            int i3111112 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111112) + i3111112 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 16:
                                            int iIntValue3 = ((Integer) value).intValue();
                                            iJ4 = vk0.i((iIntValue3 >> 31) ^ (iIntValue3 << 1));
                                            int i3111113 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111113) + i3111113 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 17:
                                            long jLongValue3 = ((Long) value).longValue();
                                            iJ4 = vk0.j((jLongValue3 << i29) ^ (jLongValue3 >> c2));
                                            int i3111114 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111114) + i3111114 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        default:
                                            of7.n("There is no way to get here, but the compiler thinks otherwise.");
                                            return 0;
                                    }
                                    break;
                                case 3:
                                    i14 = i14;
                                    iJ3 = vk0.j(((Long) key).longValue());
                                    i8 = iJ3 + iH19;
                                    b58Var = (b58) n21Var.y;
                                    iH11 = vk0.h(2);
                                    if (b58Var == v48Var) {
                                        iH11 *= 2;
                                    }
                                    switch (b58Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iJ4 = 8;
                                            int i3111115 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111115) + i3111115 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                                            ((Float) value).getClass();
                                            iJ4 = 4;
                                            int i3111116 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111116) + i3111116 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 2:
                                            iJ4 = vk0.j(((Long) value).longValue());
                                            int i3111117 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111117) + i3111117 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 3:
                                            iJ4 = vk0.j(((Long) value).longValue());
                                            int i3111118 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111118) + i3111118 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 4:
                                            iJ4 = vk0.j(((Integer) value).intValue());
                                            int i3111119 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111119) + i3111119 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iJ4 = 8;
                                            int i31111110 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111110) + i31111110 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iJ4 = 4;
                                            int i31111111 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111111) + i31111111 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iJ4 = i29;
                                            int i31111112 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111112) + i31111112 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 8:
                                            if (value instanceof u80) {
                                                size4 = ((u80) value).size();
                                                i9 = vk0.i(size4);
                                                iJ4 = size4 + i9;
                                            } else {
                                                iJ4 = vk0.g((String) value);
                                            }
                                            int i31111113 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111113) + i31111113 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 9:
                                            iJ4 = ((yl2) ((t3) value)).a(null);
                                            int i31111114 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111114) + i31111114 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 10:
                                            size4 = ((yl2) ((t3) value)).a(null);
                                            i9 = vk0.i(size4);
                                            iJ4 = size4 + i9;
                                            int i31111115 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111115) + i31111115 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 11:
                                            if (value instanceof u80) {
                                                size4 = ((u80) value).size();
                                                i9 = vk0.i(size4);
                                            } else {
                                                size4 = ((byte[]) value).length;
                                                i9 = vk0.i(size4);
                                            }
                                            iJ4 = size4 + i9;
                                            int i31111116 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111116) + i31111116 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 12:
                                            iJ4 = vk0.i(((Integer) value).intValue());
                                            int i31111117 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111117) + i31111117 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 13:
                                            iJ4 = vk0.j(((Integer) value).intValue());
                                            int i31111118 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111118) + i31111118 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iJ4 = 4;
                                            int i31111119 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111119) + i31111119 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iJ4 = 8;
                                            int i311111110 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111110) + i311111110 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 16:
                                            int iIntValue4 = ((Integer) value).intValue();
                                            iJ4 = vk0.i((iIntValue4 >> 31) ^ (iIntValue4 << 1));
                                            int i311111111 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111111) + i311111111 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 17:
                                            long jLongValue4 = ((Long) value).longValue();
                                            iJ4 = vk0.j((jLongValue4 << i29) ^ (jLongValue4 >> c2));
                                            int i311111112 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111112) + i311111112 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        default:
                                            of7.n("There is no way to get here, but the compiler thinks otherwise.");
                                            return 0;
                                    }
                                    break;
                                case 4:
                                    i14 = i14;
                                    iJ3 = vk0.j(((Integer) key).intValue());
                                    i8 = iJ3 + iH19;
                                    b58Var = (b58) n21Var.y;
                                    iH11 = vk0.h(2);
                                    if (b58Var == v48Var) {
                                        iH11 *= 2;
                                    }
                                    switch (b58Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iJ4 = 8;
                                            int i311111113 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111113) + i311111113 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                                            ((Float) value).getClass();
                                            iJ4 = 4;
                                            int i311111114 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111114) + i311111114 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 2:
                                            iJ4 = vk0.j(((Long) value).longValue());
                                            int i311111115 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111115) + i311111115 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 3:
                                            iJ4 = vk0.j(((Long) value).longValue());
                                            int i311111116 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111116) + i311111116 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 4:
                                            iJ4 = vk0.j(((Integer) value).intValue());
                                            int i311111117 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111117) + i311111117 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iJ4 = 8;
                                            int i311111118 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111118) + i311111118 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iJ4 = 4;
                                            int i311111119 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111119) + i311111119 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iJ4 = i29;
                                            int i3111111110 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111111110) + i3111111110 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 8:
                                            if (value instanceof u80) {
                                                size4 = ((u80) value).size();
                                                i9 = vk0.i(size4);
                                                iJ4 = size4 + i9;
                                            } else {
                                                iJ4 = vk0.g((String) value);
                                            }
                                            int i3111111111 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111111111) + i3111111111 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 9:
                                            iJ4 = ((yl2) ((t3) value)).a(null);
                                            int i3111111112 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111111112) + i3111111112 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 10:
                                            size4 = ((yl2) ((t3) value)).a(null);
                                            i9 = vk0.i(size4);
                                            iJ4 = size4 + i9;
                                            int i3111111113 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111111113) + i3111111113 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 11:
                                            if (value instanceof u80) {
                                                size4 = ((u80) value).size();
                                                i9 = vk0.i(size4);
                                            } else {
                                                size4 = ((byte[]) value).length;
                                                i9 = vk0.i(size4);
                                            }
                                            iJ4 = size4 + i9;
                                            int i3111111114 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111111114) + i3111111114 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 12:
                                            iJ4 = vk0.i(((Integer) value).intValue());
                                            int i3111111115 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111111115) + i3111111115 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 13:
                                            iJ4 = vk0.j(((Integer) value).intValue());
                                            int i3111111116 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111111116) + i3111111116 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iJ4 = 4;
                                            int i3111111117 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111111117) + i3111111117 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iJ4 = 8;
                                            int i3111111118 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111111118) + i3111111118 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 16:
                                            int iIntValue5 = ((Integer) value).intValue();
                                            iJ4 = vk0.i((iIntValue5 >> 31) ^ (iIntValue5 << 1));
                                            int i3111111119 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111111119) + i3111111119 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 17:
                                            long jLongValue5 = ((Long) value).longValue();
                                            iJ4 = vk0.j((jLongValue5 << i29) ^ (jLongValue5 >> c2));
                                            int i31111111110 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111111110) + i31111111110 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        default:
                                            of7.n("There is no way to get here, but the compiler thinks otherwise.");
                                            return 0;
                                    }
                                    break;
                                case 5:
                                    ((Long) key).getClass();
                                    iJ3 = 8;
                                    i8 = iJ3 + iH19;
                                    b58Var = (b58) n21Var.y;
                                    iH11 = vk0.h(2);
                                    if (b58Var == v48Var) {
                                        iH11 *= 2;
                                    }
                                    switch (b58Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iJ4 = 8;
                                            int i31111111111 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111111111) + i31111111111 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                                            ((Float) value).getClass();
                                            iJ4 = 4;
                                            int i31111111112 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111111112) + i31111111112 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 2:
                                            iJ4 = vk0.j(((Long) value).longValue());
                                            int i31111111113 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111111113) + i31111111113 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 3:
                                            iJ4 = vk0.j(((Long) value).longValue());
                                            int i31111111114 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111111114) + i31111111114 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 4:
                                            iJ4 = vk0.j(((Integer) value).intValue());
                                            int i31111111115 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111111115) + i31111111115 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iJ4 = 8;
                                            int i31111111116 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111111116) + i31111111116 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iJ4 = 4;
                                            int i31111111117 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111111117) + i31111111117 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iJ4 = i29;
                                            int i31111111118 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111111118) + i31111111118 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 8:
                                            if (value instanceof u80) {
                                                size4 = ((u80) value).size();
                                                i9 = vk0.i(size4);
                                                iJ4 = size4 + i9;
                                            } else {
                                                iJ4 = vk0.g((String) value);
                                            }
                                            int i31111111119 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111111119) + i31111111119 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 9:
                                            iJ4 = ((yl2) ((t3) value)).a(null);
                                            int i311111111110 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111111110) + i311111111110 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 10:
                                            size4 = ((yl2) ((t3) value)).a(null);
                                            i9 = vk0.i(size4);
                                            iJ4 = size4 + i9;
                                            int i311111111111 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111111111) + i311111111111 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 11:
                                            if (value instanceof u80) {
                                                size4 = ((u80) value).size();
                                                i9 = vk0.i(size4);
                                            } else {
                                                size4 = ((byte[]) value).length;
                                                i9 = vk0.i(size4);
                                            }
                                            iJ4 = size4 + i9;
                                            int i311111111112 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111111112) + i311111111112 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 12:
                                            iJ4 = vk0.i(((Integer) value).intValue());
                                            int i311111111113 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111111113) + i311111111113 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 13:
                                            iJ4 = vk0.j(((Integer) value).intValue());
                                            int i311111111114 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111111114) + i311111111114 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iJ4 = 4;
                                            int i311111111115 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111111115) + i311111111115 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iJ4 = 8;
                                            int i311111111116 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111111116) + i311111111116 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 16:
                                            int iIntValue6 = ((Integer) value).intValue();
                                            iJ4 = vk0.i((iIntValue6 >> 31) ^ (iIntValue6 << 1));
                                            int i311111111117 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111111117) + i311111111117 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 17:
                                            long jLongValue6 = ((Long) value).longValue();
                                            iJ4 = vk0.j((jLongValue6 << i29) ^ (jLongValue6 >> c2));
                                            int i311111111118 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111111118) + i311111111118 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        default:
                                            of7.n("There is no way to get here, but the compiler thinks otherwise.");
                                            return 0;
                                    }
                                    break;
                                case 6:
                                    ((Integer) key).getClass();
                                    iJ3 = 4;
                                    i8 = iJ3 + iH19;
                                    b58Var = (b58) n21Var.y;
                                    iH11 = vk0.h(2);
                                    if (b58Var == v48Var) {
                                        iH11 *= 2;
                                    }
                                    switch (b58Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iJ4 = 8;
                                            int i311111111119 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111111119) + i311111111119 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                                            ((Float) value).getClass();
                                            iJ4 = 4;
                                            int i3111111111110 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111111111110) + i3111111111110 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 2:
                                            iJ4 = vk0.j(((Long) value).longValue());
                                            int i3111111111111 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111111111111) + i3111111111111 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 3:
                                            iJ4 = vk0.j(((Long) value).longValue());
                                            int i3111111111112 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111111111112) + i3111111111112 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 4:
                                            iJ4 = vk0.j(((Integer) value).intValue());
                                            int i3111111111113 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111111111113) + i3111111111113 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iJ4 = 8;
                                            int i3111111111114 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111111111114) + i3111111111114 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iJ4 = 4;
                                            int i3111111111115 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111111111115) + i3111111111115 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iJ4 = i29;
                                            int i3111111111116 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111111111116) + i3111111111116 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 8:
                                            if (value instanceof u80) {
                                                size4 = ((u80) value).size();
                                                i9 = vk0.i(size4);
                                                iJ4 = size4 + i9;
                                            } else {
                                                iJ4 = vk0.g((String) value);
                                            }
                                            int i3111111111117 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111111111117) + i3111111111117 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 9:
                                            iJ4 = ((yl2) ((t3) value)).a(null);
                                            int i3111111111118 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111111111118) + i3111111111118 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 10:
                                            size4 = ((yl2) ((t3) value)).a(null);
                                            i9 = vk0.i(size4);
                                            iJ4 = size4 + i9;
                                            int i3111111111119 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111111111119) + i3111111111119 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 11:
                                            if (value instanceof u80) {
                                                size4 = ((u80) value).size();
                                                i9 = vk0.i(size4);
                                            } else {
                                                size4 = ((byte[]) value).length;
                                                i9 = vk0.i(size4);
                                            }
                                            iJ4 = size4 + i9;
                                            int i31111111111110 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111111111110) + i31111111111110 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 12:
                                            iJ4 = vk0.i(((Integer) value).intValue());
                                            int i31111111111111 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111111111111) + i31111111111111 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 13:
                                            iJ4 = vk0.j(((Integer) value).intValue());
                                            int i31111111111112 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111111111112) + i31111111111112 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iJ4 = 4;
                                            int i31111111111113 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111111111113) + i31111111111113 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iJ4 = 8;
                                            int i31111111111114 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111111111114) + i31111111111114 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 16:
                                            int iIntValue7 = ((Integer) value).intValue();
                                            iJ4 = vk0.i((iIntValue7 >> 31) ^ (iIntValue7 << 1));
                                            int i31111111111115 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111111111115) + i31111111111115 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 17:
                                            long jLongValue7 = ((Long) value).longValue();
                                            iJ4 = vk0.j((jLongValue7 << i29) ^ (jLongValue7 >> c2));
                                            int i31111111111116 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111111111116) + i31111111111116 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        default:
                                            of7.n("There is no way to get here, but the compiler thinks otherwise.");
                                            return 0;
                                    }
                                    break;
                                case 7:
                                    i14 = i14;
                                    ((Boolean) key).getClass();
                                    iJ3 = i29;
                                    i8 = iJ3 + iH19;
                                    b58Var = (b58) n21Var.y;
                                    iH11 = vk0.h(2);
                                    if (b58Var == v48Var) {
                                        iH11 *= 2;
                                    }
                                    switch (b58Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iJ4 = 8;
                                            int i31111111111117 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111111111117) + i31111111111117 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                                            ((Float) value).getClass();
                                            iJ4 = 4;
                                            int i31111111111118 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111111111118) + i31111111111118 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 2:
                                            iJ4 = vk0.j(((Long) value).longValue());
                                            int i31111111111119 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111111111119) + i31111111111119 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 3:
                                            iJ4 = vk0.j(((Long) value).longValue());
                                            int i311111111111110 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111111111110) + i311111111111110 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 4:
                                            iJ4 = vk0.j(((Integer) value).intValue());
                                            int i311111111111111 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111111111111) + i311111111111111 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iJ4 = 8;
                                            int i311111111111112 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111111111112) + i311111111111112 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iJ4 = 4;
                                            int i311111111111113 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111111111113) + i311111111111113 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iJ4 = i29;
                                            int i311111111111114 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111111111114) + i311111111111114 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 8:
                                            if (value instanceof u80) {
                                                size4 = ((u80) value).size();
                                                i9 = vk0.i(size4);
                                                iJ4 = size4 + i9;
                                            } else {
                                                iJ4 = vk0.g((String) value);
                                            }
                                            int i311111111111115 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111111111115) + i311111111111115 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 9:
                                            iJ4 = ((yl2) ((t3) value)).a(null);
                                            int i311111111111116 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111111111116) + i311111111111116 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 10:
                                            size4 = ((yl2) ((t3) value)).a(null);
                                            i9 = vk0.i(size4);
                                            iJ4 = size4 + i9;
                                            int i311111111111117 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111111111117) + i311111111111117 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 11:
                                            if (value instanceof u80) {
                                                size4 = ((u80) value).size();
                                                i9 = vk0.i(size4);
                                            } else {
                                                size4 = ((byte[]) value).length;
                                                i9 = vk0.i(size4);
                                            }
                                            iJ4 = size4 + i9;
                                            int i311111111111118 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111111111118) + i311111111111118 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 12:
                                            iJ4 = vk0.i(((Integer) value).intValue());
                                            int i311111111111119 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111111111119) + i311111111111119 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 13:
                                            iJ4 = vk0.j(((Integer) value).intValue());
                                            int i3111111111111110 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111111111111110) + i3111111111111110 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iJ4 = 4;
                                            int i3111111111111111 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111111111111111) + i3111111111111111 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iJ4 = 8;
                                            int i3111111111111112 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111111111111112) + i3111111111111112 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 16:
                                            int iIntValue8 = ((Integer) value).intValue();
                                            iJ4 = vk0.i((iIntValue8 >> 31) ^ (iIntValue8 << 1));
                                            int i3111111111111113 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111111111111113) + i3111111111111113 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 17:
                                            long jLongValue8 = ((Long) value).longValue();
                                            iJ4 = vk0.j((jLongValue8 << i29) ^ (jLongValue8 >> c2));
                                            int i3111111111111114 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111111111111114) + i3111111111111114 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        default:
                                            of7.n("There is no way to get here, but the compiler thinks otherwise.");
                                            return 0;
                                    }
                                    break;
                                case 8:
                                    i14 = i14;
                                    if (key instanceof u80) {
                                        size3 = ((u80) key).size();
                                        i7 = vk0.i(size3);
                                        iJ3 = i7 + size3;
                                    } else {
                                        iJ3 = vk0.g((String) key);
                                    }
                                    i8 = iJ3 + iH19;
                                    b58Var = (b58) n21Var.y;
                                    iH11 = vk0.h(2);
                                    if (b58Var == v48Var) {
                                        iH11 *= 2;
                                    }
                                    switch (b58Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iJ4 = 8;
                                            int i3111111111111115 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111111111111115) + i3111111111111115 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                                            ((Float) value).getClass();
                                            iJ4 = 4;
                                            int i3111111111111116 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111111111111116) + i3111111111111116 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 2:
                                            iJ4 = vk0.j(((Long) value).longValue());
                                            int i3111111111111117 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111111111111117) + i3111111111111117 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 3:
                                            iJ4 = vk0.j(((Long) value).longValue());
                                            int i3111111111111118 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111111111111118) + i3111111111111118 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 4:
                                            iJ4 = vk0.j(((Integer) value).intValue());
                                            int i3111111111111119 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111111111111119) + i3111111111111119 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iJ4 = 8;
                                            int i31111111111111110 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111111111111110) + i31111111111111110 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iJ4 = 4;
                                            int i31111111111111111 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111111111111111) + i31111111111111111 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iJ4 = i29;
                                            int i31111111111111112 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111111111111112) + i31111111111111112 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 8:
                                            if (value instanceof u80) {
                                                size4 = ((u80) value).size();
                                                i9 = vk0.i(size4);
                                                iJ4 = size4 + i9;
                                            } else {
                                                iJ4 = vk0.g((String) value);
                                            }
                                            int i31111111111111113 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111111111111113) + i31111111111111113 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 9:
                                            iJ4 = ((yl2) ((t3) value)).a(null);
                                            int i31111111111111114 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111111111111114) + i31111111111111114 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 10:
                                            size4 = ((yl2) ((t3) value)).a(null);
                                            i9 = vk0.i(size4);
                                            iJ4 = size4 + i9;
                                            int i31111111111111115 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111111111111115) + i31111111111111115 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 11:
                                            if (value instanceof u80) {
                                                size4 = ((u80) value).size();
                                                i9 = vk0.i(size4);
                                            } else {
                                                size4 = ((byte[]) value).length;
                                                i9 = vk0.i(size4);
                                            }
                                            iJ4 = size4 + i9;
                                            int i31111111111111116 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111111111111116) + i31111111111111116 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 12:
                                            iJ4 = vk0.i(((Integer) value).intValue());
                                            int i31111111111111117 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111111111111117) + i31111111111111117 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 13:
                                            iJ4 = vk0.j(((Integer) value).intValue());
                                            int i31111111111111118 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111111111111118) + i31111111111111118 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iJ4 = 4;
                                            int i31111111111111119 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111111111111119) + i31111111111111119 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iJ4 = 8;
                                            int i311111111111111110 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111111111111110) + i311111111111111110 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 16:
                                            int iIntValue9 = ((Integer) value).intValue();
                                            iJ4 = vk0.i((iIntValue9 >> 31) ^ (iIntValue9 << 1));
                                            int i311111111111111111 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111111111111111) + i311111111111111111 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 17:
                                            long jLongValue9 = ((Long) value).longValue();
                                            iJ4 = vk0.j((jLongValue9 << i29) ^ (jLongValue9 >> c2));
                                            int i311111111111111112 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111111111111112) + i311111111111111112 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        default:
                                            of7.n("There is no way to get here, but the compiler thinks otherwise.");
                                            return 0;
                                    }
                                    break;
                                case 9:
                                    i14 = i14;
                                    iJ3 = ((yl2) ((t3) key)).a(null);
                                    i8 = iJ3 + iH19;
                                    b58Var = (b58) n21Var.y;
                                    iH11 = vk0.h(2);
                                    if (b58Var == v48Var) {
                                        iH11 *= 2;
                                    }
                                    switch (b58Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iJ4 = 8;
                                            int i311111111111111113 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111111111111113) + i311111111111111113 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                                            ((Float) value).getClass();
                                            iJ4 = 4;
                                            int i311111111111111114 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111111111111114) + i311111111111111114 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 2:
                                            iJ4 = vk0.j(((Long) value).longValue());
                                            int i311111111111111115 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111111111111115) + i311111111111111115 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 3:
                                            iJ4 = vk0.j(((Long) value).longValue());
                                            int i311111111111111116 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111111111111116) + i311111111111111116 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 4:
                                            iJ4 = vk0.j(((Integer) value).intValue());
                                            int i311111111111111117 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111111111111117) + i311111111111111117 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iJ4 = 8;
                                            int i311111111111111118 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111111111111118) + i311111111111111118 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iJ4 = 4;
                                            int i311111111111111119 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111111111111119) + i311111111111111119 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iJ4 = i29;
                                            int i3111111111111111110 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111111111111111110) + i3111111111111111110 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 8:
                                            if (value instanceof u80) {
                                                size4 = ((u80) value).size();
                                                i9 = vk0.i(size4);
                                                iJ4 = size4 + i9;
                                            } else {
                                                iJ4 = vk0.g((String) value);
                                            }
                                            int i3111111111111111111 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111111111111111111) + i3111111111111111111 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 9:
                                            iJ4 = ((yl2) ((t3) value)).a(null);
                                            int i3111111111111111112 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111111111111111112) + i3111111111111111112 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 10:
                                            size4 = ((yl2) ((t3) value)).a(null);
                                            i9 = vk0.i(size4);
                                            iJ4 = size4 + i9;
                                            int i3111111111111111113 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111111111111111113) + i3111111111111111113 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 11:
                                            if (value instanceof u80) {
                                                size4 = ((u80) value).size();
                                                i9 = vk0.i(size4);
                                            } else {
                                                size4 = ((byte[]) value).length;
                                                i9 = vk0.i(size4);
                                            }
                                            iJ4 = size4 + i9;
                                            int i3111111111111111114 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111111111111111114) + i3111111111111111114 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 12:
                                            iJ4 = vk0.i(((Integer) value).intValue());
                                            int i3111111111111111115 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111111111111111115) + i3111111111111111115 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 13:
                                            iJ4 = vk0.j(((Integer) value).intValue());
                                            int i3111111111111111116 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111111111111111116) + i3111111111111111116 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iJ4 = 4;
                                            int i3111111111111111117 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111111111111111117) + i3111111111111111117 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iJ4 = 8;
                                            int i3111111111111111118 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111111111111111118) + i3111111111111111118 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 16:
                                            int iIntValue10 = ((Integer) value).intValue();
                                            iJ4 = vk0.i((iIntValue10 >> 31) ^ (iIntValue10 << 1));
                                            int i3111111111111111119 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111111111111111119) + i3111111111111111119 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 17:
                                            long jLongValue10 = ((Long) value).longValue();
                                            iJ4 = vk0.j((jLongValue10 << i29) ^ (jLongValue10 >> c2));
                                            int i31111111111111111110 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111111111111111110) + i31111111111111111110 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        default:
                                            of7.n("There is no way to get here, but the compiler thinks otherwise.");
                                            return 0;
                                    }
                                    break;
                                case 10:
                                    i14 = i14;
                                    int iA4 = ((yl2) ((t3) key)).a(null);
                                    iJ3 = vk0.i(iA4) + iA4;
                                    i8 = iJ3 + iH19;
                                    b58Var = (b58) n21Var.y;
                                    iH11 = vk0.h(2);
                                    if (b58Var == v48Var) {
                                        iH11 *= 2;
                                    }
                                    switch (b58Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iJ4 = 8;
                                            int i31111111111111111111 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111111111111111111) + i31111111111111111111 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                                            ((Float) value).getClass();
                                            iJ4 = 4;
                                            int i31111111111111111112 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111111111111111112) + i31111111111111111112 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 2:
                                            iJ4 = vk0.j(((Long) value).longValue());
                                            int i31111111111111111113 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111111111111111113) + i31111111111111111113 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 3:
                                            iJ4 = vk0.j(((Long) value).longValue());
                                            int i31111111111111111114 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111111111111111114) + i31111111111111111114 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 4:
                                            iJ4 = vk0.j(((Integer) value).intValue());
                                            int i31111111111111111115 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111111111111111115) + i31111111111111111115 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iJ4 = 8;
                                            int i31111111111111111116 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111111111111111116) + i31111111111111111116 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iJ4 = 4;
                                            int i31111111111111111117 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111111111111111117) + i31111111111111111117 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iJ4 = i29;
                                            int i31111111111111111118 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111111111111111118) + i31111111111111111118 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 8:
                                            if (value instanceof u80) {
                                                size4 = ((u80) value).size();
                                                i9 = vk0.i(size4);
                                                iJ4 = size4 + i9;
                                            } else {
                                                iJ4 = vk0.g((String) value);
                                            }
                                            int i31111111111111111119 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111111111111111119) + i31111111111111111119 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 9:
                                            iJ4 = ((yl2) ((t3) value)).a(null);
                                            int i311111111111111111110 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111111111111111110) + i311111111111111111110 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 10:
                                            size4 = ((yl2) ((t3) value)).a(null);
                                            i9 = vk0.i(size4);
                                            iJ4 = size4 + i9;
                                            int i311111111111111111111 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111111111111111111) + i311111111111111111111 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 11:
                                            if (value instanceof u80) {
                                                size4 = ((u80) value).size();
                                                i9 = vk0.i(size4);
                                            } else {
                                                size4 = ((byte[]) value).length;
                                                i9 = vk0.i(size4);
                                            }
                                            iJ4 = size4 + i9;
                                            int i311111111111111111112 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111111111111111112) + i311111111111111111112 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 12:
                                            iJ4 = vk0.i(((Integer) value).intValue());
                                            int i311111111111111111113 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111111111111111113) + i311111111111111111113 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 13:
                                            iJ4 = vk0.j(((Integer) value).intValue());
                                            int i311111111111111111114 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111111111111111114) + i311111111111111111114 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iJ4 = 4;
                                            int i311111111111111111115 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111111111111111115) + i311111111111111111115 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iJ4 = 8;
                                            int i311111111111111111116 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111111111111111116) + i311111111111111111116 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 16:
                                            int iIntValue11 = ((Integer) value).intValue();
                                            iJ4 = vk0.i((iIntValue11 >> 31) ^ (iIntValue11 << 1));
                                            int i311111111111111111117 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111111111111111117) + i311111111111111111117 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 17:
                                            long jLongValue11 = ((Long) value).longValue();
                                            iJ4 = vk0.j((jLongValue11 << i29) ^ (jLongValue11 >> c2));
                                            int i311111111111111111118 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111111111111111118) + i311111111111111111118 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        default:
                                            of7.n("There is no way to get here, but the compiler thinks otherwise.");
                                            return 0;
                                    }
                                    break;
                                case 11:
                                    i14 = i14;
                                    if (key instanceof u80) {
                                        size3 = ((u80) key).size();
                                        i7 = vk0.i(size3);
                                    } else {
                                        size3 = ((byte[]) key).length;
                                        i7 = vk0.i(size3);
                                    }
                                    iJ3 = i7 + size3;
                                    i8 = iJ3 + iH19;
                                    b58Var = (b58) n21Var.y;
                                    iH11 = vk0.h(2);
                                    if (b58Var == v48Var) {
                                        iH11 *= 2;
                                    }
                                    switch (b58Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iJ4 = 8;
                                            int i311111111111111111119 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111111111111111119) + i311111111111111111119 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                                            ((Float) value).getClass();
                                            iJ4 = 4;
                                            int i3111111111111111111110 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111111111111111111110) + i3111111111111111111110 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 2:
                                            iJ4 = vk0.j(((Long) value).longValue());
                                            int i3111111111111111111111 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111111111111111111111) + i3111111111111111111111 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 3:
                                            iJ4 = vk0.j(((Long) value).longValue());
                                            int i3111111111111111111112 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111111111111111111112) + i3111111111111111111112 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 4:
                                            iJ4 = vk0.j(((Integer) value).intValue());
                                            int i3111111111111111111113 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111111111111111111113) + i3111111111111111111113 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iJ4 = 8;
                                            int i3111111111111111111114 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111111111111111111114) + i3111111111111111111114 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iJ4 = 4;
                                            int i3111111111111111111115 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111111111111111111115) + i3111111111111111111115 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iJ4 = i29;
                                            int i3111111111111111111116 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111111111111111111116) + i3111111111111111111116 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 8:
                                            if (value instanceof u80) {
                                                size4 = ((u80) value).size();
                                                i9 = vk0.i(size4);
                                                iJ4 = size4 + i9;
                                            } else {
                                                iJ4 = vk0.g((String) value);
                                            }
                                            int i3111111111111111111117 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111111111111111111117) + i3111111111111111111117 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 9:
                                            iJ4 = ((yl2) ((t3) value)).a(null);
                                            int i3111111111111111111118 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111111111111111111118) + i3111111111111111111118 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 10:
                                            size4 = ((yl2) ((t3) value)).a(null);
                                            i9 = vk0.i(size4);
                                            iJ4 = size4 + i9;
                                            int i3111111111111111111119 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111111111111111111119) + i3111111111111111111119 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 11:
                                            if (value instanceof u80) {
                                                size4 = ((u80) value).size();
                                                i9 = vk0.i(size4);
                                            } else {
                                                size4 = ((byte[]) value).length;
                                                i9 = vk0.i(size4);
                                            }
                                            iJ4 = size4 + i9;
                                            int i31111111111111111111110 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111111111111111111110) + i31111111111111111111110 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 12:
                                            iJ4 = vk0.i(((Integer) value).intValue());
                                            int i31111111111111111111111 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111111111111111111111) + i31111111111111111111111 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 13:
                                            iJ4 = vk0.j(((Integer) value).intValue());
                                            int i31111111111111111111112 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111111111111111111112) + i31111111111111111111112 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iJ4 = 4;
                                            int i31111111111111111111113 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111111111111111111113) + i31111111111111111111113 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iJ4 = 8;
                                            int i31111111111111111111114 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111111111111111111114) + i31111111111111111111114 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 16:
                                            int iIntValue12 = ((Integer) value).intValue();
                                            iJ4 = vk0.i((iIntValue12 >> 31) ^ (iIntValue12 << 1));
                                            int i31111111111111111111115 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111111111111111111115) + i31111111111111111111115 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 17:
                                            long jLongValue12 = ((Long) value).longValue();
                                            iJ4 = vk0.j((jLongValue12 << i29) ^ (jLongValue12 >> c2));
                                            int i31111111111111111111116 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111111111111111111116) + i31111111111111111111116 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        default:
                                            of7.n("There is no way to get here, but the compiler thinks otherwise.");
                                            return 0;
                                    }
                                    break;
                                case 12:
                                    i14 = i14;
                                    iJ3 = vk0.i(((Integer) key).intValue());
                                    i8 = iJ3 + iH19;
                                    b58Var = (b58) n21Var.y;
                                    iH11 = vk0.h(2);
                                    if (b58Var == v48Var) {
                                        iH11 *= 2;
                                    }
                                    switch (b58Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iJ4 = 8;
                                            int i31111111111111111111117 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111111111111111111117) + i31111111111111111111117 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                                            ((Float) value).getClass();
                                            iJ4 = 4;
                                            int i31111111111111111111118 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111111111111111111118) + i31111111111111111111118 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 2:
                                            iJ4 = vk0.j(((Long) value).longValue());
                                            int i31111111111111111111119 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111111111111111111119) + i31111111111111111111119 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 3:
                                            iJ4 = vk0.j(((Long) value).longValue());
                                            int i311111111111111111111110 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111111111111111111110) + i311111111111111111111110 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 4:
                                            iJ4 = vk0.j(((Integer) value).intValue());
                                            int i311111111111111111111111 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111111111111111111111) + i311111111111111111111111 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iJ4 = 8;
                                            int i311111111111111111111112 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111111111111111111112) + i311111111111111111111112 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iJ4 = 4;
                                            int i311111111111111111111113 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111111111111111111113) + i311111111111111111111113 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iJ4 = i29;
                                            int i311111111111111111111114 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111111111111111111114) + i311111111111111111111114 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 8:
                                            if (value instanceof u80) {
                                                size4 = ((u80) value).size();
                                                i9 = vk0.i(size4);
                                                iJ4 = size4 + i9;
                                            } else {
                                                iJ4 = vk0.g((String) value);
                                            }
                                            int i311111111111111111111115 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111111111111111111115) + i311111111111111111111115 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 9:
                                            iJ4 = ((yl2) ((t3) value)).a(null);
                                            int i311111111111111111111116 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111111111111111111116) + i311111111111111111111116 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 10:
                                            size4 = ((yl2) ((t3) value)).a(null);
                                            i9 = vk0.i(size4);
                                            iJ4 = size4 + i9;
                                            int i311111111111111111111117 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111111111111111111117) + i311111111111111111111117 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 11:
                                            if (value instanceof u80) {
                                                size4 = ((u80) value).size();
                                                i9 = vk0.i(size4);
                                            } else {
                                                size4 = ((byte[]) value).length;
                                                i9 = vk0.i(size4);
                                            }
                                            iJ4 = size4 + i9;
                                            int i311111111111111111111118 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111111111111111111118) + i311111111111111111111118 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 12:
                                            iJ4 = vk0.i(((Integer) value).intValue());
                                            int i311111111111111111111119 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111111111111111111119) + i311111111111111111111119 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 13:
                                            iJ4 = vk0.j(((Integer) value).intValue());
                                            int i3111111111111111111111110 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111111111111111111111110) + i3111111111111111111111110 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iJ4 = 4;
                                            int i3111111111111111111111111 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111111111111111111111111) + i3111111111111111111111111 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iJ4 = 8;
                                            int i3111111111111111111111112 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111111111111111111111112) + i3111111111111111111111112 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 16:
                                            int iIntValue13 = ((Integer) value).intValue();
                                            iJ4 = vk0.i((iIntValue13 >> 31) ^ (iIntValue13 << 1));
                                            int i3111111111111111111111113 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111111111111111111111113) + i3111111111111111111111113 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 17:
                                            long jLongValue13 = ((Long) value).longValue();
                                            iJ4 = vk0.j((jLongValue13 << i29) ^ (jLongValue13 >> c2));
                                            int i3111111111111111111111114 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111111111111111111111114) + i3111111111111111111111114 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        default:
                                            of7.n("There is no way to get here, but the compiler thinks otherwise.");
                                            return 0;
                                    }
                                    break;
                                case 13:
                                    i14 = i14;
                                    iJ3 = vk0.j(((Integer) key).intValue());
                                    i8 = iJ3 + iH19;
                                    b58Var = (b58) n21Var.y;
                                    iH11 = vk0.h(2);
                                    if (b58Var == v48Var) {
                                        iH11 *= 2;
                                    }
                                    switch (b58Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iJ4 = 8;
                                            int i3111111111111111111111115 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111111111111111111111115) + i3111111111111111111111115 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                                            ((Float) value).getClass();
                                            iJ4 = 4;
                                            int i3111111111111111111111116 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111111111111111111111116) + i3111111111111111111111116 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 2:
                                            iJ4 = vk0.j(((Long) value).longValue());
                                            int i3111111111111111111111117 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111111111111111111111117) + i3111111111111111111111117 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 3:
                                            iJ4 = vk0.j(((Long) value).longValue());
                                            int i3111111111111111111111118 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111111111111111111111118) + i3111111111111111111111118 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 4:
                                            iJ4 = vk0.j(((Integer) value).intValue());
                                            int i3111111111111111111111119 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111111111111111111111119) + i3111111111111111111111119 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iJ4 = 8;
                                            int i31111111111111111111111110 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111111111111111111111110) + i31111111111111111111111110 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iJ4 = 4;
                                            int i31111111111111111111111111 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111111111111111111111111) + i31111111111111111111111111 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iJ4 = i29;
                                            int i31111111111111111111111112 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111111111111111111111112) + i31111111111111111111111112 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 8:
                                            if (value instanceof u80) {
                                                size4 = ((u80) value).size();
                                                i9 = vk0.i(size4);
                                                iJ4 = size4 + i9;
                                            } else {
                                                iJ4 = vk0.g((String) value);
                                            }
                                            int i31111111111111111111111113 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111111111111111111111113) + i31111111111111111111111113 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 9:
                                            iJ4 = ((yl2) ((t3) value)).a(null);
                                            int i31111111111111111111111114 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111111111111111111111114) + i31111111111111111111111114 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 10:
                                            size4 = ((yl2) ((t3) value)).a(null);
                                            i9 = vk0.i(size4);
                                            iJ4 = size4 + i9;
                                            int i31111111111111111111111115 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111111111111111111111115) + i31111111111111111111111115 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 11:
                                            if (value instanceof u80) {
                                                size4 = ((u80) value).size();
                                                i9 = vk0.i(size4);
                                            } else {
                                                size4 = ((byte[]) value).length;
                                                i9 = vk0.i(size4);
                                            }
                                            iJ4 = size4 + i9;
                                            int i31111111111111111111111116 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111111111111111111111116) + i31111111111111111111111116 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 12:
                                            iJ4 = vk0.i(((Integer) value).intValue());
                                            int i31111111111111111111111117 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111111111111111111111117) + i31111111111111111111111117 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 13:
                                            iJ4 = vk0.j(((Integer) value).intValue());
                                            int i31111111111111111111111118 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111111111111111111111118) + i31111111111111111111111118 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iJ4 = 4;
                                            int i31111111111111111111111119 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111111111111111111111119) + i31111111111111111111111119 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iJ4 = 8;
                                            int i311111111111111111111111110 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111111111111111111111110) + i311111111111111111111111110 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 16:
                                            int iIntValue14 = ((Integer) value).intValue();
                                            iJ4 = vk0.i((iIntValue14 >> 31) ^ (iIntValue14 << 1));
                                            int i311111111111111111111111111 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111111111111111111111111) + i311111111111111111111111111 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 17:
                                            long jLongValue14 = ((Long) value).longValue();
                                            iJ4 = vk0.j((jLongValue14 << i29) ^ (jLongValue14 >> c2));
                                            int i311111111111111111111111112 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111111111111111111111112) + i311111111111111111111111112 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        default:
                                            of7.n("There is no way to get here, but the compiler thinks otherwise.");
                                            return 0;
                                    }
                                    break;
                                case 14:
                                    ((Integer) key).getClass();
                                    iJ3 = 4;
                                    i8 = iJ3 + iH19;
                                    b58Var = (b58) n21Var.y;
                                    iH11 = vk0.h(2);
                                    if (b58Var == v48Var) {
                                        iH11 *= 2;
                                    }
                                    switch (b58Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iJ4 = 8;
                                            int i311111111111111111111111113 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111111111111111111111113) + i311111111111111111111111113 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                                            ((Float) value).getClass();
                                            iJ4 = 4;
                                            int i311111111111111111111111114 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111111111111111111111114) + i311111111111111111111111114 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 2:
                                            iJ4 = vk0.j(((Long) value).longValue());
                                            int i311111111111111111111111115 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111111111111111111111115) + i311111111111111111111111115 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 3:
                                            iJ4 = vk0.j(((Long) value).longValue());
                                            int i311111111111111111111111116 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111111111111111111111116) + i311111111111111111111111116 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 4:
                                            iJ4 = vk0.j(((Integer) value).intValue());
                                            int i311111111111111111111111117 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111111111111111111111117) + i311111111111111111111111117 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iJ4 = 8;
                                            int i311111111111111111111111118 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111111111111111111111118) + i311111111111111111111111118 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iJ4 = 4;
                                            int i311111111111111111111111119 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111111111111111111111119) + i311111111111111111111111119 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iJ4 = i29;
                                            int i3111111111111111111111111110 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111111111111111111111111110) + i3111111111111111111111111110 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 8:
                                            if (value instanceof u80) {
                                                size4 = ((u80) value).size();
                                                i9 = vk0.i(size4);
                                                iJ4 = size4 + i9;
                                            } else {
                                                iJ4 = vk0.g((String) value);
                                            }
                                            int i3111111111111111111111111111 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111111111111111111111111111) + i3111111111111111111111111111 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 9:
                                            iJ4 = ((yl2) ((t3) value)).a(null);
                                            int i3111111111111111111111111112 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111111111111111111111111112) + i3111111111111111111111111112 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 10:
                                            size4 = ((yl2) ((t3) value)).a(null);
                                            i9 = vk0.i(size4);
                                            iJ4 = size4 + i9;
                                            int i3111111111111111111111111113 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111111111111111111111111113) + i3111111111111111111111111113 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 11:
                                            if (value instanceof u80) {
                                                size4 = ((u80) value).size();
                                                i9 = vk0.i(size4);
                                            } else {
                                                size4 = ((byte[]) value).length;
                                                i9 = vk0.i(size4);
                                            }
                                            iJ4 = size4 + i9;
                                            int i3111111111111111111111111114 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111111111111111111111111114) + i3111111111111111111111111114 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 12:
                                            iJ4 = vk0.i(((Integer) value).intValue());
                                            int i3111111111111111111111111115 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111111111111111111111111115) + i3111111111111111111111111115 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 13:
                                            iJ4 = vk0.j(((Integer) value).intValue());
                                            int i3111111111111111111111111116 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111111111111111111111111116) + i3111111111111111111111111116 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iJ4 = 4;
                                            int i3111111111111111111111111117 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111111111111111111111111117) + i3111111111111111111111111117 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iJ4 = 8;
                                            int i3111111111111111111111111118 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111111111111111111111111118) + i3111111111111111111111111118 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 16:
                                            int iIntValue15 = ((Integer) value).intValue();
                                            iJ4 = vk0.i((iIntValue15 >> 31) ^ (iIntValue15 << 1));
                                            int i3111111111111111111111111119 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111111111111111111111111119) + i3111111111111111111111111119 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 17:
                                            long jLongValue15 = ((Long) value).longValue();
                                            iJ4 = vk0.j((jLongValue15 << i29) ^ (jLongValue15 >> c2));
                                            int i31111111111111111111111111110 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111111111111111111111111110) + i31111111111111111111111111110 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        default:
                                            of7.n("There is no way to get here, but the compiler thinks otherwise.");
                                            return 0;
                                    }
                                    break;
                                case 15:
                                    ((Long) key).getClass();
                                    iJ3 = 8;
                                    i8 = iJ3 + iH19;
                                    b58Var = (b58) n21Var.y;
                                    iH11 = vk0.h(2);
                                    if (b58Var == v48Var) {
                                        iH11 *= 2;
                                    }
                                    switch (b58Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iJ4 = 8;
                                            int i31111111111111111111111111111 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111111111111111111111111111) + i31111111111111111111111111111 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                                            ((Float) value).getClass();
                                            iJ4 = 4;
                                            int i31111111111111111111111111112 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111111111111111111111111112) + i31111111111111111111111111112 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 2:
                                            iJ4 = vk0.j(((Long) value).longValue());
                                            int i31111111111111111111111111113 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111111111111111111111111113) + i31111111111111111111111111113 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 3:
                                            iJ4 = vk0.j(((Long) value).longValue());
                                            int i31111111111111111111111111114 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111111111111111111111111114) + i31111111111111111111111111114 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 4:
                                            iJ4 = vk0.j(((Integer) value).intValue());
                                            int i31111111111111111111111111115 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111111111111111111111111115) + i31111111111111111111111111115 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iJ4 = 8;
                                            int i31111111111111111111111111116 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111111111111111111111111116) + i31111111111111111111111111116 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iJ4 = 4;
                                            int i31111111111111111111111111117 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111111111111111111111111117) + i31111111111111111111111111117 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iJ4 = i29;
                                            int i31111111111111111111111111118 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111111111111111111111111118) + i31111111111111111111111111118 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 8:
                                            if (value instanceof u80) {
                                                size4 = ((u80) value).size();
                                                i9 = vk0.i(size4);
                                                iJ4 = size4 + i9;
                                            } else {
                                                iJ4 = vk0.g((String) value);
                                            }
                                            int i31111111111111111111111111119 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111111111111111111111111119) + i31111111111111111111111111119 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 9:
                                            iJ4 = ((yl2) ((t3) value)).a(null);
                                            int i311111111111111111111111111110 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111111111111111111111111110) + i311111111111111111111111111110 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 10:
                                            size4 = ((yl2) ((t3) value)).a(null);
                                            i9 = vk0.i(size4);
                                            iJ4 = size4 + i9;
                                            int i311111111111111111111111111111 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111111111111111111111111111) + i311111111111111111111111111111 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 11:
                                            if (value instanceof u80) {
                                                size4 = ((u80) value).size();
                                                i9 = vk0.i(size4);
                                            } else {
                                                size4 = ((byte[]) value).length;
                                                i9 = vk0.i(size4);
                                            }
                                            iJ4 = size4 + i9;
                                            int i311111111111111111111111111112 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111111111111111111111111112) + i311111111111111111111111111112 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 12:
                                            iJ4 = vk0.i(((Integer) value).intValue());
                                            int i311111111111111111111111111113 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111111111111111111111111113) + i311111111111111111111111111113 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 13:
                                            iJ4 = vk0.j(((Integer) value).intValue());
                                            int i311111111111111111111111111114 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111111111111111111111111114) + i311111111111111111111111111114 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iJ4 = 4;
                                            int i311111111111111111111111111115 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111111111111111111111111115) + i311111111111111111111111111115 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iJ4 = 8;
                                            int i311111111111111111111111111116 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111111111111111111111111116) + i311111111111111111111111111116 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 16:
                                            int iIntValue16 = ((Integer) value).intValue();
                                            iJ4 = vk0.i((iIntValue16 >> 31) ^ (iIntValue16 << 1));
                                            int i311111111111111111111111111117 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111111111111111111111111117) + i311111111111111111111111111117 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 17:
                                            long jLongValue16 = ((Long) value).longValue();
                                            iJ4 = vk0.j((jLongValue16 << i29) ^ (jLongValue16 >> c2));
                                            int i311111111111111111111111111118 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111111111111111111111111118) + i311111111111111111111111111118 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        default:
                                            of7.n("There is no way to get here, but the compiler thinks otherwise.");
                                            return 0;
                                    }
                                    break;
                                case 16:
                                    int iIntValue17 = ((Integer) key).intValue();
                                    iJ3 = vk0.i((iIntValue17 >> 31) ^ (iIntValue17 << 1));
                                    i14 = i14;
                                    i8 = iJ3 + iH19;
                                    b58Var = (b58) n21Var.y;
                                    iH11 = vk0.h(2);
                                    if (b58Var == v48Var) {
                                        iH11 *= 2;
                                    }
                                    switch (b58Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iJ4 = 8;
                                            int i311111111111111111111111111119 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111111111111111111111111119) + i311111111111111111111111111119 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                                            ((Float) value).getClass();
                                            iJ4 = 4;
                                            int i3111111111111111111111111111110 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111111111111111111111111111110) + i3111111111111111111111111111110 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 2:
                                            iJ4 = vk0.j(((Long) value).longValue());
                                            int i3111111111111111111111111111111 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111111111111111111111111111111) + i3111111111111111111111111111111 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 3:
                                            iJ4 = vk0.j(((Long) value).longValue());
                                            int i3111111111111111111111111111112 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111111111111111111111111111112) + i3111111111111111111111111111112 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 4:
                                            iJ4 = vk0.j(((Integer) value).intValue());
                                            int i3111111111111111111111111111113 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111111111111111111111111111113) + i3111111111111111111111111111113 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iJ4 = 8;
                                            int i3111111111111111111111111111114 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111111111111111111111111111114) + i3111111111111111111111111111114 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iJ4 = 4;
                                            int i3111111111111111111111111111115 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111111111111111111111111111115) + i3111111111111111111111111111115 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iJ4 = i29;
                                            int i3111111111111111111111111111116 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111111111111111111111111111116) + i3111111111111111111111111111116 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 8:
                                            if (value instanceof u80) {
                                                size4 = ((u80) value).size();
                                                i9 = vk0.i(size4);
                                                iJ4 = size4 + i9;
                                            } else {
                                                iJ4 = vk0.g((String) value);
                                            }
                                            int i3111111111111111111111111111117 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111111111111111111111111111117) + i3111111111111111111111111111117 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 9:
                                            iJ4 = ((yl2) ((t3) value)).a(null);
                                            int i3111111111111111111111111111118 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111111111111111111111111111118) + i3111111111111111111111111111118 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 10:
                                            size4 = ((yl2) ((t3) value)).a(null);
                                            i9 = vk0.i(size4);
                                            iJ4 = size4 + i9;
                                            int i3111111111111111111111111111119 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111111111111111111111111111119) + i3111111111111111111111111111119 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 11:
                                            if (value instanceof u80) {
                                                size4 = ((u80) value).size();
                                                i9 = vk0.i(size4);
                                            } else {
                                                size4 = ((byte[]) value).length;
                                                i9 = vk0.i(size4);
                                            }
                                            iJ4 = size4 + i9;
                                            int i31111111111111111111111111111110 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111111111111111111111111111110) + i31111111111111111111111111111110 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 12:
                                            iJ4 = vk0.i(((Integer) value).intValue());
                                            int i31111111111111111111111111111111 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111111111111111111111111111111) + i31111111111111111111111111111111 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 13:
                                            iJ4 = vk0.j(((Integer) value).intValue());
                                            int i31111111111111111111111111111112 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111111111111111111111111111112) + i31111111111111111111111111111112 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iJ4 = 4;
                                            int i31111111111111111111111111111113 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111111111111111111111111111113) + i31111111111111111111111111111113 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iJ4 = 8;
                                            int i31111111111111111111111111111114 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111111111111111111111111111114) + i31111111111111111111111111111114 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 16:
                                            int iIntValue18 = ((Integer) value).intValue();
                                            iJ4 = vk0.i((iIntValue18 >> 31) ^ (iIntValue18 << 1));
                                            int i31111111111111111111111111111115 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111111111111111111111111111115) + i31111111111111111111111111111115 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 17:
                                            long jLongValue17 = ((Long) value).longValue();
                                            iJ4 = vk0.j((jLongValue17 << i29) ^ (jLongValue17 >> c2));
                                            int i31111111111111111111111111111116 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111111111111111111111111111116) + i31111111111111111111111111111116 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        default:
                                            of7.n("There is no way to get here, but the compiler thinks otherwise.");
                                            return 0;
                                    }
                                    break;
                                case 17:
                                    long jLongValue18 = ((Long) key).longValue();
                                    iJ3 = vk0.j((jLongValue18 << i29) ^ (jLongValue18 >> c2));
                                    i14 = i14;
                                    i8 = iJ3 + iH19;
                                    b58Var = (b58) n21Var.y;
                                    iH11 = vk0.h(2);
                                    if (b58Var == v48Var) {
                                        iH11 *= 2;
                                    }
                                    switch (b58Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iJ4 = 8;
                                            int i31111111111111111111111111111117 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111111111111111111111111111117) + i31111111111111111111111111111117 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                                            ((Float) value).getClass();
                                            iJ4 = 4;
                                            int i31111111111111111111111111111118 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111111111111111111111111111118) + i31111111111111111111111111111118 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 2:
                                            iJ4 = vk0.j(((Long) value).longValue());
                                            int i31111111111111111111111111111119 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i31111111111111111111111111111119) + i31111111111111111111111111111119 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 3:
                                            iJ4 = vk0.j(((Long) value).longValue());
                                            int i311111111111111111111111111111110 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111111111111111111111111111110) + i311111111111111111111111111111110 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 4:
                                            iJ4 = vk0.j(((Integer) value).intValue());
                                            int i311111111111111111111111111111111 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111111111111111111111111111111) + i311111111111111111111111111111111 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iJ4 = 8;
                                            int i311111111111111111111111111111112 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111111111111111111111111111112) + i311111111111111111111111111111112 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iJ4 = 4;
                                            int i311111111111111111111111111111113 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111111111111111111111111111113) + i311111111111111111111111111111113 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iJ4 = i29;
                                            int i311111111111111111111111111111114 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111111111111111111111111111114) + i311111111111111111111111111111114 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 8:
                                            if (value instanceof u80) {
                                                size4 = ((u80) value).size();
                                                i9 = vk0.i(size4);
                                                iJ4 = size4 + i9;
                                            } else {
                                                iJ4 = vk0.g((String) value);
                                            }
                                            int i311111111111111111111111111111115 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111111111111111111111111111115) + i311111111111111111111111111111115 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 9:
                                            iJ4 = ((yl2) ((t3) value)).a(null);
                                            int i311111111111111111111111111111116 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111111111111111111111111111116) + i311111111111111111111111111111116 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 10:
                                            size4 = ((yl2) ((t3) value)).a(null);
                                            i9 = vk0.i(size4);
                                            iJ4 = size4 + i9;
                                            int i311111111111111111111111111111117 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111111111111111111111111111117) + i311111111111111111111111111111117 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 11:
                                            if (value instanceof u80) {
                                                size4 = ((u80) value).size();
                                                i9 = vk0.i(size4);
                                            } else {
                                                size4 = ((byte[]) value).length;
                                                i9 = vk0.i(size4);
                                            }
                                            iJ4 = size4 + i9;
                                            int i311111111111111111111111111111118 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111111111111111111111111111118) + i311111111111111111111111111111118 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 12:
                                            iJ4 = vk0.i(((Integer) value).intValue());
                                            int i311111111111111111111111111111119 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i311111111111111111111111111111119) + i311111111111111111111111111111119 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 13:
                                            iJ4 = vk0.j(((Integer) value).intValue());
                                            int i3111111111111111111111111111111110 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111111111111111111111111111111110) + i3111111111111111111111111111111110 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iJ4 = 4;
                                            int i3111111111111111111111111111111111 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111111111111111111111111111111111) + i3111111111111111111111111111111111 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iJ4 = 8;
                                            int i3111111111111111111111111111111112 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111111111111111111111111111111112) + i3111111111111111111111111111111112 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 16:
                                            int iIntValue19 = ((Integer) value).intValue();
                                            iJ4 = vk0.i((iIntValue19 >> 31) ^ (iIntValue19 << 1));
                                            int i3111111111111111111111111111111113 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111111111111111111111111111111113) + i3111111111111111111111111111111113 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        case 17:
                                            long jLongValue19 = ((Long) value).longValue();
                                            iJ4 = vk0.j((jLongValue19 << i29) ^ (jLongValue19 >> c2));
                                            int i3111111111111111111111111111111114 = iJ4 + iH11 + i8;
                                            i6 += vk0.i(i3111111111111111111111111111111114) + i3111111111111111111111111111111114 + iH18;
                                            i14 = i14;
                                            c = c2;
                                            i18 = i29;
                                            i12 = i30;
                                            break;
                                        default:
                                            of7.n("There is no way to get here, but the compiler thinks otherwise.");
                                            return 0;
                                    }
                                    break;
                                default:
                                    of7.n("There is no way to get here, but the compiler thinks otherwise.");
                                    return 0;
                            }
                        }
                    }
                    i12 = i12;
                    i2 = i14;
                    iF2 += i6;
                    i14 = i2;
                    i12 = i12;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 51:
                    if (tc4Var.q(i15, i13, yl2Var2)) {
                        iH12 = vk0.h(i15);
                        iH16 = iH12 + 8;
                        iF2 += iH16;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 52:
                    if (tc4Var.q(i15, i13, yl2Var2)) {
                        iH13 = vk0.h(i15);
                        iH16 = iH13 + 4;
                        iF2 += iH16;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 53:
                    if (tc4Var.q(i15, i13, yl2Var2)) {
                        long jZ = z(j, yl2Var2);
                        iH14 = vk0.h(i15);
                        iJ5 = vk0.j(jZ);
                        i10 = iJ5 + iH14;
                        iF2 += i10;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 54:
                    if (tc4Var.q(i15, i13, yl2Var2)) {
                        long jZ2 = z(j, yl2Var2);
                        iH14 = vk0.h(i15);
                        iJ5 = vk0.j(jZ2);
                        i10 = iJ5 + iH14;
                        iF2 += i10;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 55:
                    if (tc4Var.q(i15, i13, yl2Var2)) {
                        int iY = y(j, yl2Var2);
                        iH15 = vk0.h(i15);
                        iJ6 = vk0.j(iY);
                        iH16 = iJ6 + iH15;
                        iF2 += iH16;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 56:
                    if (tc4Var.q(i15, i13, yl2Var2)) {
                        iH12 = vk0.h(i15);
                        iH16 = iH12 + 8;
                        iF2 += iH16;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 57:
                    if (tc4Var.q(i15, i13, yl2Var2)) {
                        iH13 = vk0.h(i15);
                        iH16 = iH13 + 4;
                        iF2 += iH16;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 58:
                    if (tc4Var.q(i15, i13, yl2Var2)) {
                        iH16 = vk0.h(i15) + 1;
                        iF2 += iH16;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 59:
                    if (tc4Var.q(i15, i13, yl2Var2)) {
                        Object object4 = unsafe.getObject(yl2Var2, j);
                        iF2 = (object4 instanceof u80 ? vk0.f(i15, (u80) object4) : vk0.g((String) object4) + vk0.h(i15)) + iF2;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 60:
                    if (tc4Var.q(i15, i13, yl2Var2)) {
                        Object object5 = unsafe.getObject(yl2Var2, j);
                        ud6 ud6VarM4 = tc4Var.m(i13);
                        Class cls21 = xd6.a;
                        int iH20 = vk0.h(i15);
                        int iA5 = ((t3) object5).a(ud6VarM4);
                        i10 = vk0.i(iA5) + iA5 + iH20;
                        iF2 += i10;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 61:
                    if (tc4Var.q(i15, i13, yl2Var2)) {
                        iH16 = vk0.f(i15, (u80) unsafe.getObject(yl2Var2, j));
                        iF2 += iH16;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 62:
                    if (tc4Var.q(i15, i13, yl2Var2)) {
                        int iY2 = y(j, yl2Var2);
                        iH15 = vk0.h(i15);
                        iJ6 = vk0.i(iY2);
                        iH16 = iJ6 + iH15;
                        iF2 += iH16;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 63:
                    if (tc4Var.q(i15, i13, yl2Var2)) {
                        int iY3 = y(j, yl2Var2);
                        iH15 = vk0.h(i15);
                        iJ6 = vk0.j(iY3);
                        iH16 = iJ6 + iH15;
                        iF2 += iH16;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 64:
                    if (tc4Var.q(i15, i13, yl2Var2)) {
                        iH13 = vk0.h(i15);
                        iH16 = iH13 + 4;
                        iF2 += iH16;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 65:
                    if (tc4Var.q(i15, i13, yl2Var2)) {
                        iH12 = vk0.h(i15);
                        iH16 = iH12 + 8;
                        iF2 += iH16;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 66:
                    if (tc4Var.q(i15, i13, yl2Var2)) {
                        int iY4 = y(j, yl2Var2);
                        iH15 = vk0.h(i15);
                        iJ6 = vk0.i((iY4 >> 31) ^ (iY4 << 1));
                        iH16 = iJ6 + iH15;
                        iF2 += iH16;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 67:
                    if (tc4Var.q(i15, i13, yl2Var2)) {
                        long jZ3 = z(j, yl2Var2);
                        iH14 = vk0.h(i15);
                        iJ5 = vk0.j((jZ3 << 1) ^ (jZ3 >> 63));
                        i10 = iJ5 + iH14;
                        iF2 += i10;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 68:
                    if (tc4Var.q(i15, i13, yl2Var2)) {
                        iH16 = ((t3) unsafe.getObject(yl2Var2, j)).a(tc4Var.m(i13)) + (vk0.h(i15) * 2);
                        iF2 += iH16;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                default:
                    i13 += 3;
                    i11 = 1048575;
                    break;
            }
        }
    }

    public final boolean j(yl2 yl2Var, yl2 yl2Var2, int i) {
        return n(i, yl2Var) == n(i, yl2Var2);
    }

    public final void k(Object obj, int i, Object obj2) {
        int i2 = this.a[i];
        if (zm7.c.h(L(i) & 1048575, obj) == null) {
            return;
        }
        l(i);
    }

    public final void l(int i) {
        if (this.b[((i / 3) * 2) + 1] == null) {
            return;
        }
        q80.b();
    }

    public final ud6 m(int i) {
        int i2 = (i / 3) * 2;
        Object[] objArr = this.b;
        ud6 ud6Var = (ud6) objArr[i2];
        if (ud6Var != null) {
            return ud6Var;
        }
        ud6 ud6VarA = rg5.c.a((Class) objArr[i2 + 1]);
        objArr[i2] = ud6VarA;
        return ud6VarA;
    }

    /* JADX WARN: Code duplicated, block: B:69:0x0110 */
    /* JADX WARN: Code duplicated, block: B:70:0x0111 */
    public final boolean n(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j = i2 & 1048575;
        if (j != 1048575) {
            if (((1 << (i2 >>> 20)) & zm7.c.f(j, obj)) != 0) {
                return true;
            }
            return false;
        }
        int iL = L(i);
        long j2 = iL & 1048575;
        switch (K(iL)) {
            case 0:
                if (Double.doubleToRawLongBits(zm7.c.d(j2, obj)) != 0) {
                    return true;
                }
                return false;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                if (Float.floatToRawIntBits(zm7.c.e(j2, obj)) != 0) {
                    return true;
                }
                return false;
            case 2:
                if (zm7.c.g(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 3:
                if (zm7.c.g(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 4:
                if (zm7.c.f(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 5:
                if (zm7.c.g(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 6:
                if (zm7.c.f(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 7:
                return zm7.c.c(j2, obj);
            case 8:
                Object objH = zm7.c.h(j2, obj);
                if (objH instanceof String) {
                    return !((String) objH).isEmpty();
                }
                if (objH instanceof u80) {
                    return !u80.z.equals(objH);
                }
                a66.i();
                return false;
            case 9:
                if (zm7.c.h(j2, obj) != null) {
                    return true;
                }
                return false;
            case 10:
                return !u80.z.equals(zm7.c.h(j2, obj));
            case 11:
                if (zm7.c.f(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 12:
                if (zm7.c.f(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 13:
                if (zm7.c.f(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 14:
                if (zm7.c.g(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 15:
                if (zm7.c.f(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 16:
                if (zm7.c.g(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 17:
                if (zm7.c.h(j2, obj) != null) {
                    return true;
                }
                return false;
            default:
                a66.i();
                return false;
        }
    }

    public final boolean o(Object obj, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return n(i, obj);
        }
        return (i3 & i4) != 0;
    }

    public final boolean q(int i, int i2, Object obj) {
        return zm7.c.f((long) (this.a[i2 + 2] & 1048575), obj) == i;
    }

    public final void r(Object obj, int i, Object obj2, r02 r02Var, tk0 tk0Var) throws a {
        long jL = L(i) & 1048575;
        Object objH = zm7.c.h(jL, obj);
        p14 p14Var = this.m;
        if (objH == null) {
            p14Var.getClass();
            objH = o14.y.b();
            zm7.o(jL, obj, objH);
        } else {
            p14Var.getClass();
            if (!((o14) objH).x) {
                o14 o14VarB = o14.y.b();
                p14.a(o14VarB, objH);
                zm7.o(jL, obj, o14VarB);
                objH = o14VarB;
            }
        }
        p14Var.getClass();
        o14 o14Var = (o14) objH;
        n21 n21Var = ((n14) obj2).a;
        tk0Var.w(2);
        sk0 sk0Var = tk0Var.a;
        int iE = sk0Var.e(sk0Var.v());
        Object obj3 = n21Var.z;
        Object objI = "";
        Object objI2 = obj3;
        while (true) {
            try {
                int iA = tk0Var.a();
                if (iA == Integer.MAX_VALUE || sk0Var.c()) {
                    break;
                }
                try {
                    if (iA == 1) {
                        objI = tk0Var.i((b58) n21Var.x, null, null);
                    } else if (iA == 2) {
                        objI2 = tk0Var.i((b58) n21Var.y, obj3.getClass(), r02Var);
                    } else if (!tk0Var.x()) {
                        throw new k83("Unable to parse map entry.");
                    }
                } catch (a unused) {
                    if (!tk0Var.x()) {
                        throw new k83("Unable to parse map entry.");
                    }
                }
            } catch (Throwable th) {
                sk0Var.d(iE);
                throw th;
            }
        }
        o14Var.put(objI, objI2);
        sk0Var.d(iE);
    }

    public final void s(Object obj, int i, Object obj2) {
        if (n(i, obj2)) {
            long jL = L(i) & 1048575;
            Unsafe unsafe = o;
            Object object = unsafe.getObject(obj2, jL);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.a[i] + " is present but null: " + obj2);
            }
            ud6 ud6VarM = m(i);
            if (!n(i, obj)) {
                if (p(object)) {
                    yl2 yl2VarA = ud6VarM.a();
                    ud6VarM.b(yl2VarA, object);
                    unsafe.putObject(obj, jL, yl2VarA);
                } else {
                    unsafe.putObject(obj, jL, object);
                }
                G(i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, jL);
            if (!p(object2)) {
                yl2 yl2VarA2 = ud6VarM.a();
                ud6VarM.b(yl2VarA2, object2);
                unsafe.putObject(obj, jL, yl2VarA2);
                object2 = yl2VarA2;
            }
            ud6VarM.b(object2, object);
        }
    }

    public final void t(Object obj, int i, Object obj2) {
        int[] iArr = this.a;
        int i2 = iArr[i];
        if (q(i2, i, obj2)) {
            long jL = L(i) & 1048575;
            Unsafe unsafe = o;
            Object object = unsafe.getObject(obj2, jL);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + iArr[i] + " is present but null: " + obj2);
            }
            ud6 ud6VarM = m(i);
            if (!q(i2, i, obj)) {
                if (p(object)) {
                    yl2 yl2VarA = ud6VarM.a();
                    ud6VarM.b(yl2VarA, object);
                    unsafe.putObject(obj, jL, yl2VarA);
                } else {
                    unsafe.putObject(obj, jL, object);
                }
                H(i2, i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, jL);
            if (!p(object2)) {
                yl2 yl2VarA2 = ud6VarM.a();
                ud6VarM.b(yl2VarA2, object2);
                unsafe.putObject(obj, jL, yl2VarA2);
                object2 = yl2VarA2;
            }
            ud6VarM.b(object2, object);
        }
    }

    public final Object u(int i, Object obj) {
        ud6 ud6VarM = m(i);
        long jL = L(i) & 1048575;
        if (!n(i, obj)) {
            return ud6VarM.a();
        }
        Object object = o.getObject(obj, jL);
        if (p(object)) {
            return object;
        }
        yl2 yl2VarA = ud6VarM.a();
        if (object != null) {
            ud6VarM.b(yl2VarA, object);
        }
        return yl2VarA;
    }

    public final Object v(int i, int i2, Object obj) {
        ud6 ud6VarM = m(i2);
        if (!q(i, i2, obj)) {
            return ud6VarM.a();
        }
        Object object = o.getObject(obj, L(i2) & 1048575);
        if (p(object)) {
            return object;
        }
        yl2 yl2VarA = ud6VarM.a();
        if (object != null) {
            ud6VarM.b(yl2VarA, object);
        }
        return yl2VarA;
    }
}
