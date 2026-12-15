package defpackage;

import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class xm8 {
    public final b57 a;

    public xm8(ro8 ro8Var, ro8 ro8Var2) {
        this.a = new b57(ro8Var, ro8Var2);
    }

    public static void a(hl8 hl8Var, b57 b57Var, Object obj, Object obj2) {
        sl8.b(hl8Var, (ro8) b57Var.x, 1, obj);
        sl8.b(hl8Var, (ro8) b57Var.y, 2, obj2);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x011b */
    /* JADX WARN: Code duplicated, block: B:44:0x0128 */
    /* JADX WARN: Code duplicated, block: B:46:0x012c */
    /* JADX WARN: Code duplicated, block: B:47:0x013c */
    /* JADX WARN: Code duplicated, block: B:48:0x014d */
    /* JADX WARN: Code duplicated, block: B:49:0x0154 */
    /* JADX WARN: Code duplicated, block: B:51:0x015c */
    /* JADX WARN: Code duplicated, block: B:53:0x0160 */
    /* JADX WARN: Code duplicated, block: B:54:0x016d */
    /* JADX WARN: Code duplicated, block: B:55:0x017a */
    /* JADX WARN: Code duplicated, block: B:56:0x0186 */
    /* JADX WARN: Code duplicated, block: B:58:0x018a */
    /* JADX WARN: Code duplicated, block: B:60:0x0198 */
    /* JADX WARN: Code duplicated, block: B:61:0x01a0 */
    /* JADX WARN: Code duplicated, block: B:62:0x01ad */
    /* JADX WARN: Code duplicated, block: B:63:0x01b6 */
    /* JADX WARN: Code duplicated, block: B:65:0x01ba */
    /* JADX WARN: Code duplicated, block: B:66:0x01c5 */
    /* JADX WARN: Code duplicated, block: B:67:0x01cc */
    /* JADX WARN: Code duplicated, block: B:68:0x01d3 */
    /* JADX WARN: Code duplicated, block: B:69:0x01d9 */
    /* JADX WARN: Code duplicated, block: B:70:0x01df */
    /* JADX WARN: Code duplicated, block: B:71:0x01eb */
    /* JADX WARN: Code duplicated, block: B:72:0x01f6 */
    /* JADX WARN: Code duplicated, block: B:73:0x0201 */
    /* JADX WARN: Code duplicated, block: B:74:0x0208 */
    public static int b(b57 b57Var, Object obj, Object obj2) {
        int iA;
        int iC;
        int iR;
        int i;
        int iR2;
        int iC2;
        int iR3;
        ro8 ro8Var = (ro8) b57Var.x;
        ro8 ro8Var2 = (ro8) b57Var.y;
        int i2 = sl8.c;
        int iA2 = 8;
        int iR4 = hl8.r(8);
        ro8 ro8Var3 = ro8.A;
        if (ro8Var == ro8Var3) {
            Charset charset = jm8.a;
            iR4 += iR4;
        }
        to8 to8Var = to8.x;
        switch (ro8Var.ordinal()) {
            case 0:
                ((Double) obj).getClass();
                iA = 8;
                i = iA + iR4;
                iR2 = hl8.r(16);
                if (ro8Var2 == ro8Var3) {
                    Charset charset2 = jm8.a;
                    iR2 += iR2;
                }
                switch (ro8Var2.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        return iA2 + iR2 + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iA2 = 4;
                        return iA2 + iR2 + i;
                    case 2:
                        iA2 = hl8.a(((Long) obj2).longValue());
                        return iA2 + iR2 + i;
                    case 3:
                        iA2 = hl8.a(((Long) obj2).longValue());
                        return iA2 + iR2 + i;
                    case 4:
                        iA2 = hl8.a(((Integer) obj2).intValue());
                        return iA2 + iR2 + i;
                    case 5:
                        ((Long) obj2).getClass();
                        return iA2 + iR2 + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iA2 = 4;
                        return iA2 + iR2 + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        iA2 = 1;
                        return iA2 + iR2 + i;
                    case 8:
                        if (obj2 instanceof el8) {
                            iC2 = ((el8) obj2).c();
                            iR3 = hl8.r(iC2);
                            iA2 = iR3 + iC2;
                        } else {
                            iA2 = hl8.b((String) obj2);
                        }
                        return iA2 + iR2 + i;
                    case 9:
                        iA2 = ((bm8) ((uk8) obj2)).j();
                        return iA2 + iR2 + i;
                    case 10:
                        iC2 = ((bm8) ((uk8) obj2)).j();
                        iR3 = hl8.r(iC2);
                        iA2 = iR3 + iC2;
                        return iA2 + iR2 + i;
                    case 11:
                        if (obj2 instanceof el8) {
                            iC2 = ((el8) obj2).c();
                            iR3 = hl8.r(iC2);
                        } else {
                            iC2 = ((byte[]) obj2).length;
                            iR3 = hl8.r(iC2);
                        }
                        iA2 = iR3 + iC2;
                        return iA2 + iR2 + i;
                    case 12:
                        iA2 = hl8.r(((Integer) obj2).intValue());
                        return iA2 + iR2 + i;
                    case 13:
                        if (obj2 instanceof em8) {
                            iA2 = hl8.a(((em8) obj2).a());
                        } else {
                            iA2 = hl8.a(((Integer) obj2).intValue());
                        }
                        return iA2 + iR2 + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iA2 = 4;
                        return iA2 + iR2 + i;
                    case 15:
                        ((Long) obj2).getClass();
                        return iA2 + iR2 + i;
                    case 16:
                        int iIntValue = ((Integer) obj2).intValue();
                        iA2 = hl8.r((iIntValue >> 31) ^ (iIntValue + iIntValue));
                        return iA2 + iR2 + i;
                    case 17:
                        long jLongValue = ((Long) obj2).longValue();
                        iA2 = hl8.a((jLongValue >> 63) ^ (jLongValue + jLongValue));
                        return iA2 + iR2 + i;
                    default:
                        of7.n("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 1:
                ((Float) obj).getClass();
                iA = 4;
                i = iA + iR4;
                iR2 = hl8.r(16);
                if (ro8Var2 == ro8Var3) {
                    Charset charset3 = jm8.a;
                    iR2 += iR2;
                }
                switch (ro8Var2.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        return iA2 + iR2 + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iA2 = 4;
                        return iA2 + iR2 + i;
                    case 2:
                        iA2 = hl8.a(((Long) obj2).longValue());
                        return iA2 + iR2 + i;
                    case 3:
                        iA2 = hl8.a(((Long) obj2).longValue());
                        return iA2 + iR2 + i;
                    case 4:
                        iA2 = hl8.a(((Integer) obj2).intValue());
                        return iA2 + iR2 + i;
                    case 5:
                        ((Long) obj2).getClass();
                        return iA2 + iR2 + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iA2 = 4;
                        return iA2 + iR2 + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        iA2 = 1;
                        return iA2 + iR2 + i;
                    case 8:
                        if (obj2 instanceof el8) {
                            iC2 = ((el8) obj2).c();
                            iR3 = hl8.r(iC2);
                            iA2 = iR3 + iC2;
                        } else {
                            iA2 = hl8.b((String) obj2);
                        }
                        return iA2 + iR2 + i;
                    case 9:
                        iA2 = ((bm8) ((uk8) obj2)).j();
                        return iA2 + iR2 + i;
                    case 10:
                        iC2 = ((bm8) ((uk8) obj2)).j();
                        iR3 = hl8.r(iC2);
                        iA2 = iR3 + iC2;
                        return iA2 + iR2 + i;
                    case 11:
                        if (obj2 instanceof el8) {
                            iC2 = ((el8) obj2).c();
                            iR3 = hl8.r(iC2);
                        } else {
                            iC2 = ((byte[]) obj2).length;
                            iR3 = hl8.r(iC2);
                        }
                        iA2 = iR3 + iC2;
                        return iA2 + iR2 + i;
                    case 12:
                        iA2 = hl8.r(((Integer) obj2).intValue());
                        return iA2 + iR2 + i;
                    case 13:
                        if (obj2 instanceof em8) {
                            iA2 = hl8.a(((em8) obj2).a());
                        } else {
                            iA2 = hl8.a(((Integer) obj2).intValue());
                        }
                        return iA2 + iR2 + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iA2 = 4;
                        return iA2 + iR2 + i;
                    case 15:
                        ((Long) obj2).getClass();
                        return iA2 + iR2 + i;
                    case 16:
                        int iIntValue2 = ((Integer) obj2).intValue();
                        iA2 = hl8.r((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2));
                        return iA2 + iR2 + i;
                    case 17:
                        long jLongValue2 = ((Long) obj2).longValue();
                        iA2 = hl8.a((jLongValue2 >> 63) ^ (jLongValue2 + jLongValue2));
                        return iA2 + iR2 + i;
                    default:
                        of7.n("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 2:
                iA = hl8.a(((Long) obj).longValue());
                i = iA + iR4;
                iR2 = hl8.r(16);
                if (ro8Var2 == ro8Var3) {
                    Charset charset4 = jm8.a;
                    iR2 += iR2;
                }
                switch (ro8Var2.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        return iA2 + iR2 + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iA2 = 4;
                        return iA2 + iR2 + i;
                    case 2:
                        iA2 = hl8.a(((Long) obj2).longValue());
                        return iA2 + iR2 + i;
                    case 3:
                        iA2 = hl8.a(((Long) obj2).longValue());
                        return iA2 + iR2 + i;
                    case 4:
                        iA2 = hl8.a(((Integer) obj2).intValue());
                        return iA2 + iR2 + i;
                    case 5:
                        ((Long) obj2).getClass();
                        return iA2 + iR2 + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iA2 = 4;
                        return iA2 + iR2 + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        iA2 = 1;
                        return iA2 + iR2 + i;
                    case 8:
                        if (obj2 instanceof el8) {
                            iC2 = ((el8) obj2).c();
                            iR3 = hl8.r(iC2);
                            iA2 = iR3 + iC2;
                        } else {
                            iA2 = hl8.b((String) obj2);
                        }
                        return iA2 + iR2 + i;
                    case 9:
                        iA2 = ((bm8) ((uk8) obj2)).j();
                        return iA2 + iR2 + i;
                    case 10:
                        iC2 = ((bm8) ((uk8) obj2)).j();
                        iR3 = hl8.r(iC2);
                        iA2 = iR3 + iC2;
                        return iA2 + iR2 + i;
                    case 11:
                        if (obj2 instanceof el8) {
                            iC2 = ((el8) obj2).c();
                            iR3 = hl8.r(iC2);
                        } else {
                            iC2 = ((byte[]) obj2).length;
                            iR3 = hl8.r(iC2);
                        }
                        iA2 = iR3 + iC2;
                        return iA2 + iR2 + i;
                    case 12:
                        iA2 = hl8.r(((Integer) obj2).intValue());
                        return iA2 + iR2 + i;
                    case 13:
                        if (obj2 instanceof em8) {
                            iA2 = hl8.a(((em8) obj2).a());
                        } else {
                            iA2 = hl8.a(((Integer) obj2).intValue());
                        }
                        return iA2 + iR2 + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iA2 = 4;
                        return iA2 + iR2 + i;
                    case 15:
                        ((Long) obj2).getClass();
                        return iA2 + iR2 + i;
                    case 16:
                        int iIntValue3 = ((Integer) obj2).intValue();
                        iA2 = hl8.r((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
                        return iA2 + iR2 + i;
                    case 17:
                        long jLongValue3 = ((Long) obj2).longValue();
                        iA2 = hl8.a((jLongValue3 >> 63) ^ (jLongValue3 + jLongValue3));
                        return iA2 + iR2 + i;
                    default:
                        of7.n("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 3:
                iA = hl8.a(((Long) obj).longValue());
                i = iA + iR4;
                iR2 = hl8.r(16);
                if (ro8Var2 == ro8Var3) {
                    Charset charset5 = jm8.a;
                    iR2 += iR2;
                }
                switch (ro8Var2.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        return iA2 + iR2 + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iA2 = 4;
                        return iA2 + iR2 + i;
                    case 2:
                        iA2 = hl8.a(((Long) obj2).longValue());
                        return iA2 + iR2 + i;
                    case 3:
                        iA2 = hl8.a(((Long) obj2).longValue());
                        return iA2 + iR2 + i;
                    case 4:
                        iA2 = hl8.a(((Integer) obj2).intValue());
                        return iA2 + iR2 + i;
                    case 5:
                        ((Long) obj2).getClass();
                        return iA2 + iR2 + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iA2 = 4;
                        return iA2 + iR2 + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        iA2 = 1;
                        return iA2 + iR2 + i;
                    case 8:
                        if (obj2 instanceof el8) {
                            iC2 = ((el8) obj2).c();
                            iR3 = hl8.r(iC2);
                            iA2 = iR3 + iC2;
                        } else {
                            iA2 = hl8.b((String) obj2);
                        }
                        return iA2 + iR2 + i;
                    case 9:
                        iA2 = ((bm8) ((uk8) obj2)).j();
                        return iA2 + iR2 + i;
                    case 10:
                        iC2 = ((bm8) ((uk8) obj2)).j();
                        iR3 = hl8.r(iC2);
                        iA2 = iR3 + iC2;
                        return iA2 + iR2 + i;
                    case 11:
                        if (obj2 instanceof el8) {
                            iC2 = ((el8) obj2).c();
                            iR3 = hl8.r(iC2);
                        } else {
                            iC2 = ((byte[]) obj2).length;
                            iR3 = hl8.r(iC2);
                        }
                        iA2 = iR3 + iC2;
                        return iA2 + iR2 + i;
                    case 12:
                        iA2 = hl8.r(((Integer) obj2).intValue());
                        return iA2 + iR2 + i;
                    case 13:
                        if (obj2 instanceof em8) {
                            iA2 = hl8.a(((em8) obj2).a());
                        } else {
                            iA2 = hl8.a(((Integer) obj2).intValue());
                        }
                        return iA2 + iR2 + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iA2 = 4;
                        return iA2 + iR2 + i;
                    case 15:
                        ((Long) obj2).getClass();
                        return iA2 + iR2 + i;
                    case 16:
                        int iIntValue4 = ((Integer) obj2).intValue();
                        iA2 = hl8.r((iIntValue4 >> 31) ^ (iIntValue4 + iIntValue4));
                        return iA2 + iR2 + i;
                    case 17:
                        long jLongValue4 = ((Long) obj2).longValue();
                        iA2 = hl8.a((jLongValue4 >> 63) ^ (jLongValue4 + jLongValue4));
                        return iA2 + iR2 + i;
                    default:
                        of7.n("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 4:
                iA = hl8.a(((Integer) obj).intValue());
                i = iA + iR4;
                iR2 = hl8.r(16);
                if (ro8Var2 == ro8Var3) {
                    Charset charset6 = jm8.a;
                    iR2 += iR2;
                }
                switch (ro8Var2.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        return iA2 + iR2 + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iA2 = 4;
                        return iA2 + iR2 + i;
                    case 2:
                        iA2 = hl8.a(((Long) obj2).longValue());
                        return iA2 + iR2 + i;
                    case 3:
                        iA2 = hl8.a(((Long) obj2).longValue());
                        return iA2 + iR2 + i;
                    case 4:
                        iA2 = hl8.a(((Integer) obj2).intValue());
                        return iA2 + iR2 + i;
                    case 5:
                        ((Long) obj2).getClass();
                        return iA2 + iR2 + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iA2 = 4;
                        return iA2 + iR2 + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        iA2 = 1;
                        return iA2 + iR2 + i;
                    case 8:
                        if (obj2 instanceof el8) {
                            iC2 = ((el8) obj2).c();
                            iR3 = hl8.r(iC2);
                            iA2 = iR3 + iC2;
                        } else {
                            iA2 = hl8.b((String) obj2);
                        }
                        return iA2 + iR2 + i;
                    case 9:
                        iA2 = ((bm8) ((uk8) obj2)).j();
                        return iA2 + iR2 + i;
                    case 10:
                        iC2 = ((bm8) ((uk8) obj2)).j();
                        iR3 = hl8.r(iC2);
                        iA2 = iR3 + iC2;
                        return iA2 + iR2 + i;
                    case 11:
                        if (obj2 instanceof el8) {
                            iC2 = ((el8) obj2).c();
                            iR3 = hl8.r(iC2);
                        } else {
                            iC2 = ((byte[]) obj2).length;
                            iR3 = hl8.r(iC2);
                        }
                        iA2 = iR3 + iC2;
                        return iA2 + iR2 + i;
                    case 12:
                        iA2 = hl8.r(((Integer) obj2).intValue());
                        return iA2 + iR2 + i;
                    case 13:
                        if (obj2 instanceof em8) {
                            iA2 = hl8.a(((em8) obj2).a());
                        } else {
                            iA2 = hl8.a(((Integer) obj2).intValue());
                        }
                        return iA2 + iR2 + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iA2 = 4;
                        return iA2 + iR2 + i;
                    case 15:
                        ((Long) obj2).getClass();
                        return iA2 + iR2 + i;
                    case 16:
                        int iIntValue5 = ((Integer) obj2).intValue();
                        iA2 = hl8.r((iIntValue5 >> 31) ^ (iIntValue5 + iIntValue5));
                        return iA2 + iR2 + i;
                    case 17:
                        long jLongValue5 = ((Long) obj2).longValue();
                        iA2 = hl8.a((jLongValue5 >> 63) ^ (jLongValue5 + jLongValue5));
                        return iA2 + iR2 + i;
                    default:
                        of7.n("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 5:
                ((Long) obj).getClass();
                iA = 8;
                i = iA + iR4;
                iR2 = hl8.r(16);
                if (ro8Var2 == ro8Var3) {
                    Charset charset7 = jm8.a;
                    iR2 += iR2;
                }
                switch (ro8Var2.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        return iA2 + iR2 + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iA2 = 4;
                        return iA2 + iR2 + i;
                    case 2:
                        iA2 = hl8.a(((Long) obj2).longValue());
                        return iA2 + iR2 + i;
                    case 3:
                        iA2 = hl8.a(((Long) obj2).longValue());
                        return iA2 + iR2 + i;
                    case 4:
                        iA2 = hl8.a(((Integer) obj2).intValue());
                        return iA2 + iR2 + i;
                    case 5:
                        ((Long) obj2).getClass();
                        return iA2 + iR2 + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iA2 = 4;
                        return iA2 + iR2 + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        iA2 = 1;
                        return iA2 + iR2 + i;
                    case 8:
                        if (obj2 instanceof el8) {
                            iC2 = ((el8) obj2).c();
                            iR3 = hl8.r(iC2);
                            iA2 = iR3 + iC2;
                        } else {
                            iA2 = hl8.b((String) obj2);
                        }
                        return iA2 + iR2 + i;
                    case 9:
                        iA2 = ((bm8) ((uk8) obj2)).j();
                        return iA2 + iR2 + i;
                    case 10:
                        iC2 = ((bm8) ((uk8) obj2)).j();
                        iR3 = hl8.r(iC2);
                        iA2 = iR3 + iC2;
                        return iA2 + iR2 + i;
                    case 11:
                        if (obj2 instanceof el8) {
                            iC2 = ((el8) obj2).c();
                            iR3 = hl8.r(iC2);
                        } else {
                            iC2 = ((byte[]) obj2).length;
                            iR3 = hl8.r(iC2);
                        }
                        iA2 = iR3 + iC2;
                        return iA2 + iR2 + i;
                    case 12:
                        iA2 = hl8.r(((Integer) obj2).intValue());
                        return iA2 + iR2 + i;
                    case 13:
                        if (obj2 instanceof em8) {
                            iA2 = hl8.a(((em8) obj2).a());
                        } else {
                            iA2 = hl8.a(((Integer) obj2).intValue());
                        }
                        return iA2 + iR2 + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iA2 = 4;
                        return iA2 + iR2 + i;
                    case 15:
                        ((Long) obj2).getClass();
                        return iA2 + iR2 + i;
                    case 16:
                        int iIntValue6 = ((Integer) obj2).intValue();
                        iA2 = hl8.r((iIntValue6 >> 31) ^ (iIntValue6 + iIntValue6));
                        return iA2 + iR2 + i;
                    case 17:
                        long jLongValue6 = ((Long) obj2).longValue();
                        iA2 = hl8.a((jLongValue6 >> 63) ^ (jLongValue6 + jLongValue6));
                        return iA2 + iR2 + i;
                    default:
                        of7.n("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 6:
                ((Integer) obj).getClass();
                iA = 4;
                i = iA + iR4;
                iR2 = hl8.r(16);
                if (ro8Var2 == ro8Var3) {
                    Charset charset8 = jm8.a;
                    iR2 += iR2;
                }
                switch (ro8Var2.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        return iA2 + iR2 + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iA2 = 4;
                        return iA2 + iR2 + i;
                    case 2:
                        iA2 = hl8.a(((Long) obj2).longValue());
                        return iA2 + iR2 + i;
                    case 3:
                        iA2 = hl8.a(((Long) obj2).longValue());
                        return iA2 + iR2 + i;
                    case 4:
                        iA2 = hl8.a(((Integer) obj2).intValue());
                        return iA2 + iR2 + i;
                    case 5:
                        ((Long) obj2).getClass();
                        return iA2 + iR2 + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iA2 = 4;
                        return iA2 + iR2 + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        iA2 = 1;
                        return iA2 + iR2 + i;
                    case 8:
                        if (obj2 instanceof el8) {
                            iC2 = ((el8) obj2).c();
                            iR3 = hl8.r(iC2);
                            iA2 = iR3 + iC2;
                        } else {
                            iA2 = hl8.b((String) obj2);
                        }
                        return iA2 + iR2 + i;
                    case 9:
                        iA2 = ((bm8) ((uk8) obj2)).j();
                        return iA2 + iR2 + i;
                    case 10:
                        iC2 = ((bm8) ((uk8) obj2)).j();
                        iR3 = hl8.r(iC2);
                        iA2 = iR3 + iC2;
                        return iA2 + iR2 + i;
                    case 11:
                        if (obj2 instanceof el8) {
                            iC2 = ((el8) obj2).c();
                            iR3 = hl8.r(iC2);
                        } else {
                            iC2 = ((byte[]) obj2).length;
                            iR3 = hl8.r(iC2);
                        }
                        iA2 = iR3 + iC2;
                        return iA2 + iR2 + i;
                    case 12:
                        iA2 = hl8.r(((Integer) obj2).intValue());
                        return iA2 + iR2 + i;
                    case 13:
                        if (obj2 instanceof em8) {
                            iA2 = hl8.a(((em8) obj2).a());
                        } else {
                            iA2 = hl8.a(((Integer) obj2).intValue());
                        }
                        return iA2 + iR2 + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iA2 = 4;
                        return iA2 + iR2 + i;
                    case 15:
                        ((Long) obj2).getClass();
                        return iA2 + iR2 + i;
                    case 16:
                        int iIntValue7 = ((Integer) obj2).intValue();
                        iA2 = hl8.r((iIntValue7 >> 31) ^ (iIntValue7 + iIntValue7));
                        return iA2 + iR2 + i;
                    case 17:
                        long jLongValue7 = ((Long) obj2).longValue();
                        iA2 = hl8.a((jLongValue7 >> 63) ^ (jLongValue7 + jLongValue7));
                        return iA2 + iR2 + i;
                    default:
                        of7.n("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 7:
                ((Boolean) obj).getClass();
                iA = 1;
                i = iA + iR4;
                iR2 = hl8.r(16);
                if (ro8Var2 == ro8Var3) {
                    Charset charset9 = jm8.a;
                    iR2 += iR2;
                }
                switch (ro8Var2.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        return iA2 + iR2 + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iA2 = 4;
                        return iA2 + iR2 + i;
                    case 2:
                        iA2 = hl8.a(((Long) obj2).longValue());
                        return iA2 + iR2 + i;
                    case 3:
                        iA2 = hl8.a(((Long) obj2).longValue());
                        return iA2 + iR2 + i;
                    case 4:
                        iA2 = hl8.a(((Integer) obj2).intValue());
                        return iA2 + iR2 + i;
                    case 5:
                        ((Long) obj2).getClass();
                        return iA2 + iR2 + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iA2 = 4;
                        return iA2 + iR2 + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        iA2 = 1;
                        return iA2 + iR2 + i;
                    case 8:
                        if (obj2 instanceof el8) {
                            iC2 = ((el8) obj2).c();
                            iR3 = hl8.r(iC2);
                            iA2 = iR3 + iC2;
                        } else {
                            iA2 = hl8.b((String) obj2);
                        }
                        return iA2 + iR2 + i;
                    case 9:
                        iA2 = ((bm8) ((uk8) obj2)).j();
                        return iA2 + iR2 + i;
                    case 10:
                        iC2 = ((bm8) ((uk8) obj2)).j();
                        iR3 = hl8.r(iC2);
                        iA2 = iR3 + iC2;
                        return iA2 + iR2 + i;
                    case 11:
                        if (obj2 instanceof el8) {
                            iC2 = ((el8) obj2).c();
                            iR3 = hl8.r(iC2);
                        } else {
                            iC2 = ((byte[]) obj2).length;
                            iR3 = hl8.r(iC2);
                        }
                        iA2 = iR3 + iC2;
                        return iA2 + iR2 + i;
                    case 12:
                        iA2 = hl8.r(((Integer) obj2).intValue());
                        return iA2 + iR2 + i;
                    case 13:
                        if (obj2 instanceof em8) {
                            iA2 = hl8.a(((em8) obj2).a());
                        } else {
                            iA2 = hl8.a(((Integer) obj2).intValue());
                        }
                        return iA2 + iR2 + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iA2 = 4;
                        return iA2 + iR2 + i;
                    case 15:
                        ((Long) obj2).getClass();
                        return iA2 + iR2 + i;
                    case 16:
                        int iIntValue8 = ((Integer) obj2).intValue();
                        iA2 = hl8.r((iIntValue8 >> 31) ^ (iIntValue8 + iIntValue8));
                        return iA2 + iR2 + i;
                    case 17:
                        long jLongValue8 = ((Long) obj2).longValue();
                        iA2 = hl8.a((jLongValue8 >> 63) ^ (jLongValue8 + jLongValue8));
                        return iA2 + iR2 + i;
                    default:
                        of7.n("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 8:
                if (obj instanceof el8) {
                    iC = ((el8) obj).c();
                    iR = hl8.r(iC);
                    iA = iC + iR;
                } else {
                    iA = hl8.b((String) obj);
                }
                i = iA + iR4;
                iR2 = hl8.r(16);
                if (ro8Var2 == ro8Var3) {
                    Charset charset10 = jm8.a;
                    iR2 += iR2;
                }
                switch (ro8Var2.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        return iA2 + iR2 + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iA2 = 4;
                        return iA2 + iR2 + i;
                    case 2:
                        iA2 = hl8.a(((Long) obj2).longValue());
                        return iA2 + iR2 + i;
                    case 3:
                        iA2 = hl8.a(((Long) obj2).longValue());
                        return iA2 + iR2 + i;
                    case 4:
                        iA2 = hl8.a(((Integer) obj2).intValue());
                        return iA2 + iR2 + i;
                    case 5:
                        ((Long) obj2).getClass();
                        return iA2 + iR2 + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iA2 = 4;
                        return iA2 + iR2 + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        iA2 = 1;
                        return iA2 + iR2 + i;
                    case 8:
                        if (obj2 instanceof el8) {
                            iC2 = ((el8) obj2).c();
                            iR3 = hl8.r(iC2);
                            iA2 = iR3 + iC2;
                        } else {
                            iA2 = hl8.b((String) obj2);
                        }
                        return iA2 + iR2 + i;
                    case 9:
                        iA2 = ((bm8) ((uk8) obj2)).j();
                        return iA2 + iR2 + i;
                    case 10:
                        iC2 = ((bm8) ((uk8) obj2)).j();
                        iR3 = hl8.r(iC2);
                        iA2 = iR3 + iC2;
                        return iA2 + iR2 + i;
                    case 11:
                        if (obj2 instanceof el8) {
                            iC2 = ((el8) obj2).c();
                            iR3 = hl8.r(iC2);
                        } else {
                            iC2 = ((byte[]) obj2).length;
                            iR3 = hl8.r(iC2);
                        }
                        iA2 = iR3 + iC2;
                        return iA2 + iR2 + i;
                    case 12:
                        iA2 = hl8.r(((Integer) obj2).intValue());
                        return iA2 + iR2 + i;
                    case 13:
                        if (obj2 instanceof em8) {
                            iA2 = hl8.a(((em8) obj2).a());
                        } else {
                            iA2 = hl8.a(((Integer) obj2).intValue());
                        }
                        return iA2 + iR2 + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iA2 = 4;
                        return iA2 + iR2 + i;
                    case 15:
                        ((Long) obj2).getClass();
                        return iA2 + iR2 + i;
                    case 16:
                        int iIntValue9 = ((Integer) obj2).intValue();
                        iA2 = hl8.r((iIntValue9 >> 31) ^ (iIntValue9 + iIntValue9));
                        return iA2 + iR2 + i;
                    case 17:
                        long jLongValue9 = ((Long) obj2).longValue();
                        iA2 = hl8.a((jLongValue9 >> 63) ^ (jLongValue9 + jLongValue9));
                        return iA2 + iR2 + i;
                    default:
                        of7.n("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 9:
                iA = ((bm8) ((uk8) obj)).j();
                i = iA + iR4;
                iR2 = hl8.r(16);
                if (ro8Var2 == ro8Var3) {
                    Charset charset11 = jm8.a;
                    iR2 += iR2;
                }
                switch (ro8Var2.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        return iA2 + iR2 + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iA2 = 4;
                        return iA2 + iR2 + i;
                    case 2:
                        iA2 = hl8.a(((Long) obj2).longValue());
                        return iA2 + iR2 + i;
                    case 3:
                        iA2 = hl8.a(((Long) obj2).longValue());
                        return iA2 + iR2 + i;
                    case 4:
                        iA2 = hl8.a(((Integer) obj2).intValue());
                        return iA2 + iR2 + i;
                    case 5:
                        ((Long) obj2).getClass();
                        return iA2 + iR2 + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iA2 = 4;
                        return iA2 + iR2 + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        iA2 = 1;
                        return iA2 + iR2 + i;
                    case 8:
                        if (obj2 instanceof el8) {
                            iC2 = ((el8) obj2).c();
                            iR3 = hl8.r(iC2);
                            iA2 = iR3 + iC2;
                        } else {
                            iA2 = hl8.b((String) obj2);
                        }
                        return iA2 + iR2 + i;
                    case 9:
                        iA2 = ((bm8) ((uk8) obj2)).j();
                        return iA2 + iR2 + i;
                    case 10:
                        iC2 = ((bm8) ((uk8) obj2)).j();
                        iR3 = hl8.r(iC2);
                        iA2 = iR3 + iC2;
                        return iA2 + iR2 + i;
                    case 11:
                        if (obj2 instanceof el8) {
                            iC2 = ((el8) obj2).c();
                            iR3 = hl8.r(iC2);
                        } else {
                            iC2 = ((byte[]) obj2).length;
                            iR3 = hl8.r(iC2);
                        }
                        iA2 = iR3 + iC2;
                        return iA2 + iR2 + i;
                    case 12:
                        iA2 = hl8.r(((Integer) obj2).intValue());
                        return iA2 + iR2 + i;
                    case 13:
                        if (obj2 instanceof em8) {
                            iA2 = hl8.a(((em8) obj2).a());
                        } else {
                            iA2 = hl8.a(((Integer) obj2).intValue());
                        }
                        return iA2 + iR2 + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iA2 = 4;
                        return iA2 + iR2 + i;
                    case 15:
                        ((Long) obj2).getClass();
                        return iA2 + iR2 + i;
                    case 16:
                        int iIntValue10 = ((Integer) obj2).intValue();
                        iA2 = hl8.r((iIntValue10 >> 31) ^ (iIntValue10 + iIntValue10));
                        return iA2 + iR2 + i;
                    case 17:
                        long jLongValue10 = ((Long) obj2).longValue();
                        iA2 = hl8.a((jLongValue10 >> 63) ^ (jLongValue10 + jLongValue10));
                        return iA2 + iR2 + i;
                    default:
                        of7.n("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 10:
                iC = ((bm8) ((uk8) obj)).j();
                iR = hl8.r(iC);
                iA = iC + iR;
                i = iA + iR4;
                iR2 = hl8.r(16);
                if (ro8Var2 == ro8Var3) {
                    Charset charset12 = jm8.a;
                    iR2 += iR2;
                }
                switch (ro8Var2.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        return iA2 + iR2 + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iA2 = 4;
                        return iA2 + iR2 + i;
                    case 2:
                        iA2 = hl8.a(((Long) obj2).longValue());
                        return iA2 + iR2 + i;
                    case 3:
                        iA2 = hl8.a(((Long) obj2).longValue());
                        return iA2 + iR2 + i;
                    case 4:
                        iA2 = hl8.a(((Integer) obj2).intValue());
                        return iA2 + iR2 + i;
                    case 5:
                        ((Long) obj2).getClass();
                        return iA2 + iR2 + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iA2 = 4;
                        return iA2 + iR2 + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        iA2 = 1;
                        return iA2 + iR2 + i;
                    case 8:
                        if (obj2 instanceof el8) {
                            iC2 = ((el8) obj2).c();
                            iR3 = hl8.r(iC2);
                            iA2 = iR3 + iC2;
                        } else {
                            iA2 = hl8.b((String) obj2);
                        }
                        return iA2 + iR2 + i;
                    case 9:
                        iA2 = ((bm8) ((uk8) obj2)).j();
                        return iA2 + iR2 + i;
                    case 10:
                        iC2 = ((bm8) ((uk8) obj2)).j();
                        iR3 = hl8.r(iC2);
                        iA2 = iR3 + iC2;
                        return iA2 + iR2 + i;
                    case 11:
                        if (obj2 instanceof el8) {
                            iC2 = ((el8) obj2).c();
                            iR3 = hl8.r(iC2);
                        } else {
                            iC2 = ((byte[]) obj2).length;
                            iR3 = hl8.r(iC2);
                        }
                        iA2 = iR3 + iC2;
                        return iA2 + iR2 + i;
                    case 12:
                        iA2 = hl8.r(((Integer) obj2).intValue());
                        return iA2 + iR2 + i;
                    case 13:
                        if (obj2 instanceof em8) {
                            iA2 = hl8.a(((em8) obj2).a());
                        } else {
                            iA2 = hl8.a(((Integer) obj2).intValue());
                        }
                        return iA2 + iR2 + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iA2 = 4;
                        return iA2 + iR2 + i;
                    case 15:
                        ((Long) obj2).getClass();
                        return iA2 + iR2 + i;
                    case 16:
                        int iIntValue11 = ((Integer) obj2).intValue();
                        iA2 = hl8.r((iIntValue11 >> 31) ^ (iIntValue11 + iIntValue11));
                        return iA2 + iR2 + i;
                    case 17:
                        long jLongValue11 = ((Long) obj2).longValue();
                        iA2 = hl8.a((jLongValue11 >> 63) ^ (jLongValue11 + jLongValue11));
                        return iA2 + iR2 + i;
                    default:
                        of7.n("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 11:
                if (obj instanceof el8) {
                    iC = ((el8) obj).c();
                    iR = hl8.r(iC);
                } else {
                    iC = ((byte[]) obj).length;
                    iR = hl8.r(iC);
                }
                iA = iC + iR;
                i = iA + iR4;
                iR2 = hl8.r(16);
                if (ro8Var2 == ro8Var3) {
                    Charset charset13 = jm8.a;
                    iR2 += iR2;
                }
                switch (ro8Var2.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        return iA2 + iR2 + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iA2 = 4;
                        return iA2 + iR2 + i;
                    case 2:
                        iA2 = hl8.a(((Long) obj2).longValue());
                        return iA2 + iR2 + i;
                    case 3:
                        iA2 = hl8.a(((Long) obj2).longValue());
                        return iA2 + iR2 + i;
                    case 4:
                        iA2 = hl8.a(((Integer) obj2).intValue());
                        return iA2 + iR2 + i;
                    case 5:
                        ((Long) obj2).getClass();
                        return iA2 + iR2 + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iA2 = 4;
                        return iA2 + iR2 + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        iA2 = 1;
                        return iA2 + iR2 + i;
                    case 8:
                        if (obj2 instanceof el8) {
                            iC2 = ((el8) obj2).c();
                            iR3 = hl8.r(iC2);
                            iA2 = iR3 + iC2;
                        } else {
                            iA2 = hl8.b((String) obj2);
                        }
                        return iA2 + iR2 + i;
                    case 9:
                        iA2 = ((bm8) ((uk8) obj2)).j();
                        return iA2 + iR2 + i;
                    case 10:
                        iC2 = ((bm8) ((uk8) obj2)).j();
                        iR3 = hl8.r(iC2);
                        iA2 = iR3 + iC2;
                        return iA2 + iR2 + i;
                    case 11:
                        if (obj2 instanceof el8) {
                            iC2 = ((el8) obj2).c();
                            iR3 = hl8.r(iC2);
                        } else {
                            iC2 = ((byte[]) obj2).length;
                            iR3 = hl8.r(iC2);
                        }
                        iA2 = iR3 + iC2;
                        return iA2 + iR2 + i;
                    case 12:
                        iA2 = hl8.r(((Integer) obj2).intValue());
                        return iA2 + iR2 + i;
                    case 13:
                        if (obj2 instanceof em8) {
                            iA2 = hl8.a(((em8) obj2).a());
                        } else {
                            iA2 = hl8.a(((Integer) obj2).intValue());
                        }
                        return iA2 + iR2 + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iA2 = 4;
                        return iA2 + iR2 + i;
                    case 15:
                        ((Long) obj2).getClass();
                        return iA2 + iR2 + i;
                    case 16:
                        int iIntValue12 = ((Integer) obj2).intValue();
                        iA2 = hl8.r((iIntValue12 >> 31) ^ (iIntValue12 + iIntValue12));
                        return iA2 + iR2 + i;
                    case 17:
                        long jLongValue12 = ((Long) obj2).longValue();
                        iA2 = hl8.a((jLongValue12 >> 63) ^ (jLongValue12 + jLongValue12));
                        return iA2 + iR2 + i;
                    default:
                        of7.n("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 12:
                iA = hl8.r(((Integer) obj).intValue());
                i = iA + iR4;
                iR2 = hl8.r(16);
                if (ro8Var2 == ro8Var3) {
                    Charset charset14 = jm8.a;
                    iR2 += iR2;
                }
                switch (ro8Var2.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        return iA2 + iR2 + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iA2 = 4;
                        return iA2 + iR2 + i;
                    case 2:
                        iA2 = hl8.a(((Long) obj2).longValue());
                        return iA2 + iR2 + i;
                    case 3:
                        iA2 = hl8.a(((Long) obj2).longValue());
                        return iA2 + iR2 + i;
                    case 4:
                        iA2 = hl8.a(((Integer) obj2).intValue());
                        return iA2 + iR2 + i;
                    case 5:
                        ((Long) obj2).getClass();
                        return iA2 + iR2 + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iA2 = 4;
                        return iA2 + iR2 + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        iA2 = 1;
                        return iA2 + iR2 + i;
                    case 8:
                        if (obj2 instanceof el8) {
                            iC2 = ((el8) obj2).c();
                            iR3 = hl8.r(iC2);
                            iA2 = iR3 + iC2;
                        } else {
                            iA2 = hl8.b((String) obj2);
                        }
                        return iA2 + iR2 + i;
                    case 9:
                        iA2 = ((bm8) ((uk8) obj2)).j();
                        return iA2 + iR2 + i;
                    case 10:
                        iC2 = ((bm8) ((uk8) obj2)).j();
                        iR3 = hl8.r(iC2);
                        iA2 = iR3 + iC2;
                        return iA2 + iR2 + i;
                    case 11:
                        if (obj2 instanceof el8) {
                            iC2 = ((el8) obj2).c();
                            iR3 = hl8.r(iC2);
                        } else {
                            iC2 = ((byte[]) obj2).length;
                            iR3 = hl8.r(iC2);
                        }
                        iA2 = iR3 + iC2;
                        return iA2 + iR2 + i;
                    case 12:
                        iA2 = hl8.r(((Integer) obj2).intValue());
                        return iA2 + iR2 + i;
                    case 13:
                        if (obj2 instanceof em8) {
                            iA2 = hl8.a(((em8) obj2).a());
                        } else {
                            iA2 = hl8.a(((Integer) obj2).intValue());
                        }
                        return iA2 + iR2 + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iA2 = 4;
                        return iA2 + iR2 + i;
                    case 15:
                        ((Long) obj2).getClass();
                        return iA2 + iR2 + i;
                    case 16:
                        int iIntValue13 = ((Integer) obj2).intValue();
                        iA2 = hl8.r((iIntValue13 >> 31) ^ (iIntValue13 + iIntValue13));
                        return iA2 + iR2 + i;
                    case 17:
                        long jLongValue13 = ((Long) obj2).longValue();
                        iA2 = hl8.a((jLongValue13 >> 63) ^ (jLongValue13 + jLongValue13));
                        return iA2 + iR2 + i;
                    default:
                        of7.n("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 13:
                iA = obj instanceof em8 ? hl8.a(((em8) obj).a()) : hl8.a(((Integer) obj).intValue());
                i = iA + iR4;
                iR2 = hl8.r(16);
                if (ro8Var2 == ro8Var3) {
                    Charset charset15 = jm8.a;
                    iR2 += iR2;
                }
                switch (ro8Var2.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        return iA2 + iR2 + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iA2 = 4;
                        return iA2 + iR2 + i;
                    case 2:
                        iA2 = hl8.a(((Long) obj2).longValue());
                        return iA2 + iR2 + i;
                    case 3:
                        iA2 = hl8.a(((Long) obj2).longValue());
                        return iA2 + iR2 + i;
                    case 4:
                        iA2 = hl8.a(((Integer) obj2).intValue());
                        return iA2 + iR2 + i;
                    case 5:
                        ((Long) obj2).getClass();
                        return iA2 + iR2 + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iA2 = 4;
                        return iA2 + iR2 + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        iA2 = 1;
                        return iA2 + iR2 + i;
                    case 8:
                        if (obj2 instanceof el8) {
                            iC2 = ((el8) obj2).c();
                            iR3 = hl8.r(iC2);
                            iA2 = iR3 + iC2;
                        } else {
                            iA2 = hl8.b((String) obj2);
                        }
                        return iA2 + iR2 + i;
                    case 9:
                        iA2 = ((bm8) ((uk8) obj2)).j();
                        return iA2 + iR2 + i;
                    case 10:
                        iC2 = ((bm8) ((uk8) obj2)).j();
                        iR3 = hl8.r(iC2);
                        iA2 = iR3 + iC2;
                        return iA2 + iR2 + i;
                    case 11:
                        if (obj2 instanceof el8) {
                            iC2 = ((el8) obj2).c();
                            iR3 = hl8.r(iC2);
                        } else {
                            iC2 = ((byte[]) obj2).length;
                            iR3 = hl8.r(iC2);
                        }
                        iA2 = iR3 + iC2;
                        return iA2 + iR2 + i;
                    case 12:
                        iA2 = hl8.r(((Integer) obj2).intValue());
                        return iA2 + iR2 + i;
                    case 13:
                        if (obj2 instanceof em8) {
                            iA2 = hl8.a(((em8) obj2).a());
                        } else {
                            iA2 = hl8.a(((Integer) obj2).intValue());
                        }
                        return iA2 + iR2 + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iA2 = 4;
                        return iA2 + iR2 + i;
                    case 15:
                        ((Long) obj2).getClass();
                        return iA2 + iR2 + i;
                    case 16:
                        int iIntValue14 = ((Integer) obj2).intValue();
                        iA2 = hl8.r((iIntValue14 >> 31) ^ (iIntValue14 + iIntValue14));
                        return iA2 + iR2 + i;
                    case 17:
                        long jLongValue14 = ((Long) obj2).longValue();
                        iA2 = hl8.a((jLongValue14 >> 63) ^ (jLongValue14 + jLongValue14));
                        return iA2 + iR2 + i;
                    default:
                        of7.n("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 14:
                ((Integer) obj).getClass();
                iA = 4;
                i = iA + iR4;
                iR2 = hl8.r(16);
                if (ro8Var2 == ro8Var3) {
                    Charset charset16 = jm8.a;
                    iR2 += iR2;
                }
                switch (ro8Var2.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        return iA2 + iR2 + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iA2 = 4;
                        return iA2 + iR2 + i;
                    case 2:
                        iA2 = hl8.a(((Long) obj2).longValue());
                        return iA2 + iR2 + i;
                    case 3:
                        iA2 = hl8.a(((Long) obj2).longValue());
                        return iA2 + iR2 + i;
                    case 4:
                        iA2 = hl8.a(((Integer) obj2).intValue());
                        return iA2 + iR2 + i;
                    case 5:
                        ((Long) obj2).getClass();
                        return iA2 + iR2 + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iA2 = 4;
                        return iA2 + iR2 + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        iA2 = 1;
                        return iA2 + iR2 + i;
                    case 8:
                        if (obj2 instanceof el8) {
                            iC2 = ((el8) obj2).c();
                            iR3 = hl8.r(iC2);
                            iA2 = iR3 + iC2;
                        } else {
                            iA2 = hl8.b((String) obj2);
                        }
                        return iA2 + iR2 + i;
                    case 9:
                        iA2 = ((bm8) ((uk8) obj2)).j();
                        return iA2 + iR2 + i;
                    case 10:
                        iC2 = ((bm8) ((uk8) obj2)).j();
                        iR3 = hl8.r(iC2);
                        iA2 = iR3 + iC2;
                        return iA2 + iR2 + i;
                    case 11:
                        if (obj2 instanceof el8) {
                            iC2 = ((el8) obj2).c();
                            iR3 = hl8.r(iC2);
                        } else {
                            iC2 = ((byte[]) obj2).length;
                            iR3 = hl8.r(iC2);
                        }
                        iA2 = iR3 + iC2;
                        return iA2 + iR2 + i;
                    case 12:
                        iA2 = hl8.r(((Integer) obj2).intValue());
                        return iA2 + iR2 + i;
                    case 13:
                        if (obj2 instanceof em8) {
                            iA2 = hl8.a(((em8) obj2).a());
                        } else {
                            iA2 = hl8.a(((Integer) obj2).intValue());
                        }
                        return iA2 + iR2 + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iA2 = 4;
                        return iA2 + iR2 + i;
                    case 15:
                        ((Long) obj2).getClass();
                        return iA2 + iR2 + i;
                    case 16:
                        int iIntValue15 = ((Integer) obj2).intValue();
                        iA2 = hl8.r((iIntValue15 >> 31) ^ (iIntValue15 + iIntValue15));
                        return iA2 + iR2 + i;
                    case 17:
                        long jLongValue15 = ((Long) obj2).longValue();
                        iA2 = hl8.a((jLongValue15 >> 63) ^ (jLongValue15 + jLongValue15));
                        return iA2 + iR2 + i;
                    default:
                        of7.n("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 15:
                ((Long) obj).getClass();
                iA = 8;
                i = iA + iR4;
                iR2 = hl8.r(16);
                if (ro8Var2 == ro8Var3) {
                    Charset charset17 = jm8.a;
                    iR2 += iR2;
                }
                switch (ro8Var2.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        return iA2 + iR2 + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iA2 = 4;
                        return iA2 + iR2 + i;
                    case 2:
                        iA2 = hl8.a(((Long) obj2).longValue());
                        return iA2 + iR2 + i;
                    case 3:
                        iA2 = hl8.a(((Long) obj2).longValue());
                        return iA2 + iR2 + i;
                    case 4:
                        iA2 = hl8.a(((Integer) obj2).intValue());
                        return iA2 + iR2 + i;
                    case 5:
                        ((Long) obj2).getClass();
                        return iA2 + iR2 + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iA2 = 4;
                        return iA2 + iR2 + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        iA2 = 1;
                        return iA2 + iR2 + i;
                    case 8:
                        if (obj2 instanceof el8) {
                            iC2 = ((el8) obj2).c();
                            iR3 = hl8.r(iC2);
                            iA2 = iR3 + iC2;
                        } else {
                            iA2 = hl8.b((String) obj2);
                        }
                        return iA2 + iR2 + i;
                    case 9:
                        iA2 = ((bm8) ((uk8) obj2)).j();
                        return iA2 + iR2 + i;
                    case 10:
                        iC2 = ((bm8) ((uk8) obj2)).j();
                        iR3 = hl8.r(iC2);
                        iA2 = iR3 + iC2;
                        return iA2 + iR2 + i;
                    case 11:
                        if (obj2 instanceof el8) {
                            iC2 = ((el8) obj2).c();
                            iR3 = hl8.r(iC2);
                        } else {
                            iC2 = ((byte[]) obj2).length;
                            iR3 = hl8.r(iC2);
                        }
                        iA2 = iR3 + iC2;
                        return iA2 + iR2 + i;
                    case 12:
                        iA2 = hl8.r(((Integer) obj2).intValue());
                        return iA2 + iR2 + i;
                    case 13:
                        if (obj2 instanceof em8) {
                            iA2 = hl8.a(((em8) obj2).a());
                        } else {
                            iA2 = hl8.a(((Integer) obj2).intValue());
                        }
                        return iA2 + iR2 + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iA2 = 4;
                        return iA2 + iR2 + i;
                    case 15:
                        ((Long) obj2).getClass();
                        return iA2 + iR2 + i;
                    case 16:
                        int iIntValue16 = ((Integer) obj2).intValue();
                        iA2 = hl8.r((iIntValue16 >> 31) ^ (iIntValue16 + iIntValue16));
                        return iA2 + iR2 + i;
                    case 17:
                        long jLongValue16 = ((Long) obj2).longValue();
                        iA2 = hl8.a((jLongValue16 >> 63) ^ (jLongValue16 + jLongValue16));
                        return iA2 + iR2 + i;
                    default:
                        of7.n("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 16:
                int iIntValue17 = ((Integer) obj).intValue();
                iA = hl8.r((iIntValue17 >> 31) ^ (iIntValue17 + iIntValue17));
                i = iA + iR4;
                iR2 = hl8.r(16);
                if (ro8Var2 == ro8Var3) {
                    Charset charset18 = jm8.a;
                    iR2 += iR2;
                }
                switch (ro8Var2.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        return iA2 + iR2 + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iA2 = 4;
                        return iA2 + iR2 + i;
                    case 2:
                        iA2 = hl8.a(((Long) obj2).longValue());
                        return iA2 + iR2 + i;
                    case 3:
                        iA2 = hl8.a(((Long) obj2).longValue());
                        return iA2 + iR2 + i;
                    case 4:
                        iA2 = hl8.a(((Integer) obj2).intValue());
                        return iA2 + iR2 + i;
                    case 5:
                        ((Long) obj2).getClass();
                        return iA2 + iR2 + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iA2 = 4;
                        return iA2 + iR2 + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        iA2 = 1;
                        return iA2 + iR2 + i;
                    case 8:
                        if (obj2 instanceof el8) {
                            iC2 = ((el8) obj2).c();
                            iR3 = hl8.r(iC2);
                            iA2 = iR3 + iC2;
                        } else {
                            iA2 = hl8.b((String) obj2);
                        }
                        return iA2 + iR2 + i;
                    case 9:
                        iA2 = ((bm8) ((uk8) obj2)).j();
                        return iA2 + iR2 + i;
                    case 10:
                        iC2 = ((bm8) ((uk8) obj2)).j();
                        iR3 = hl8.r(iC2);
                        iA2 = iR3 + iC2;
                        return iA2 + iR2 + i;
                    case 11:
                        if (obj2 instanceof el8) {
                            iC2 = ((el8) obj2).c();
                            iR3 = hl8.r(iC2);
                        } else {
                            iC2 = ((byte[]) obj2).length;
                            iR3 = hl8.r(iC2);
                        }
                        iA2 = iR3 + iC2;
                        return iA2 + iR2 + i;
                    case 12:
                        iA2 = hl8.r(((Integer) obj2).intValue());
                        return iA2 + iR2 + i;
                    case 13:
                        if (obj2 instanceof em8) {
                            iA2 = hl8.a(((em8) obj2).a());
                        } else {
                            iA2 = hl8.a(((Integer) obj2).intValue());
                        }
                        return iA2 + iR2 + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iA2 = 4;
                        return iA2 + iR2 + i;
                    case 15:
                        ((Long) obj2).getClass();
                        return iA2 + iR2 + i;
                    case 16:
                        int iIntValue18 = ((Integer) obj2).intValue();
                        iA2 = hl8.r((iIntValue18 >> 31) ^ (iIntValue18 + iIntValue18));
                        return iA2 + iR2 + i;
                    case 17:
                        long jLongValue17 = ((Long) obj2).longValue();
                        iA2 = hl8.a((jLongValue17 >> 63) ^ (jLongValue17 + jLongValue17));
                        return iA2 + iR2 + i;
                    default:
                        of7.n("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 17:
                long jLongValue18 = ((Long) obj).longValue();
                iA = hl8.a((jLongValue18 >> 63) ^ (jLongValue18 + jLongValue18));
                i = iA + iR4;
                iR2 = hl8.r(16);
                if (ro8Var2 == ro8Var3) {
                    Charset charset19 = jm8.a;
                    iR2 += iR2;
                }
                switch (ro8Var2.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        return iA2 + iR2 + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iA2 = 4;
                        return iA2 + iR2 + i;
                    case 2:
                        iA2 = hl8.a(((Long) obj2).longValue());
                        return iA2 + iR2 + i;
                    case 3:
                        iA2 = hl8.a(((Long) obj2).longValue());
                        return iA2 + iR2 + i;
                    case 4:
                        iA2 = hl8.a(((Integer) obj2).intValue());
                        return iA2 + iR2 + i;
                    case 5:
                        ((Long) obj2).getClass();
                        return iA2 + iR2 + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iA2 = 4;
                        return iA2 + iR2 + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        iA2 = 1;
                        return iA2 + iR2 + i;
                    case 8:
                        if (obj2 instanceof el8) {
                            iC2 = ((el8) obj2).c();
                            iR3 = hl8.r(iC2);
                            iA2 = iR3 + iC2;
                        } else {
                            iA2 = hl8.b((String) obj2);
                        }
                        return iA2 + iR2 + i;
                    case 9:
                        iA2 = ((bm8) ((uk8) obj2)).j();
                        return iA2 + iR2 + i;
                    case 10:
                        iC2 = ((bm8) ((uk8) obj2)).j();
                        iR3 = hl8.r(iC2);
                        iA2 = iR3 + iC2;
                        return iA2 + iR2 + i;
                    case 11:
                        if (obj2 instanceof el8) {
                            iC2 = ((el8) obj2).c();
                            iR3 = hl8.r(iC2);
                        } else {
                            iC2 = ((byte[]) obj2).length;
                            iR3 = hl8.r(iC2);
                        }
                        iA2 = iR3 + iC2;
                        return iA2 + iR2 + i;
                    case 12:
                        iA2 = hl8.r(((Integer) obj2).intValue());
                        return iA2 + iR2 + i;
                    case 13:
                        if (obj2 instanceof em8) {
                            iA2 = hl8.a(((em8) obj2).a());
                        } else {
                            iA2 = hl8.a(((Integer) obj2).intValue());
                        }
                        return iA2 + iR2 + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iA2 = 4;
                        return iA2 + iR2 + i;
                    case 15:
                        ((Long) obj2).getClass();
                        return iA2 + iR2 + i;
                    case 16:
                        int iIntValue19 = ((Integer) obj2).intValue();
                        iA2 = hl8.r((iIntValue19 >> 31) ^ (iIntValue19 + iIntValue19));
                        return iA2 + iR2 + i;
                    case 17:
                        long jLongValue19 = ((Long) obj2).longValue();
                        iA2 = hl8.a((jLongValue19 >> 63) ^ (jLongValue19 + jLongValue19));
                        return iA2 + iR2 + i;
                    default:
                        of7.n("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            default:
                of7.n("There is no way to get here, but the compiler thinks otherwise.");
                return 0;
        }
    }
}
