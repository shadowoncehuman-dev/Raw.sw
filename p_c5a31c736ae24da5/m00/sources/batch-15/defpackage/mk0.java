package defpackage;

import android.util.Pair;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class mk0 {
    public static final byte[] a = {0, 0, 0, 1};
    public static final String[] b = {"", "A", "B", "C"};
    public static final Pattern c = Pattern.compile("^\\D?(\\d+)$");

    public static String a(int i, boolean z, int i2, int i3, int[] iArr, int i4) {
        Object[] objArr = {b[i], Integer.valueOf(i2), Integer.valueOf(i3), Character.valueOf(z ? 'H' : 'L'), Integer.valueOf(i4)};
        String str = sq7.a;
        StringBuilder sb = new StringBuilder(String.format(Locale.US, "hvc1.%s%d.%X.%c%d", objArr));
        int length = iArr.length;
        while (length > 0 && iArr[length - 1] == 0) {
            length--;
        }
        for (int i5 = 0; i5 < length; i5++) {
            sb.append(String.format(".%02X", Integer.valueOf(iArr[i5])));
        }
        return sb.toString();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:163:0x0253 */
    /* JADX WARN: Code duplicated, block: B:324:0x0431 */
    /* JADX WARN: Code duplicated, block: B:527:0x0704 */
    /* JADX WARN: Code duplicated, block: B:85:0x016b */
    /* JADX WARN: Code duplicated, block: B:88:0x0176 */
    public static Pair b(ue2 ue2Var) {
        byte b2;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        Integer num;
        byte b3;
        Integer num2;
        byte b4;
        byte b5;
        Integer num3 = 1;
        String str = ue2Var.k;
        String str2 = ue2Var.k;
        if (str == null) {
            return null;
        }
        String[] strArrSplit = str.split("\\.");
        if ("video/dolby-vision".equals(ue2Var.n)) {
            if (strArrSplit.length < 3) {
                bv0.v("Ignoring malformed Dolby Vision codec string: ", str2, "CodecSpecificDataUtil");
                return null;
            }
            Matcher matcher = c.matcher(strArrSplit[1]);
            if (!matcher.matches()) {
                bv0.v("Ignoring malformed Dolby Vision codec string: ", str2, "CodecSpecificDataUtil");
                return null;
            }
            String strGroup = matcher.group(1);
            if (strGroup != null) {
                switch (strGroup.hashCode()) {
                    case 1536:
                        num = 16;
                        if (!strGroup.equals("00")) {
                            b3 = -1;
                        } else {
                            b3 = 0;
                        }
                        break;
                    case 1537:
                        if (!strGroup.equals("01")) {
                            num = 16;
                            b3 = -1;
                        } else {
                            num = 16;
                            b3 = 1;
                        }
                        break;
                    case 1538:
                        if (!strGroup.equals("02")) {
                            num = 16;
                            b3 = -1;
                        } else {
                            num = 16;
                            b3 = 2;
                        }
                        break;
                    case 1539:
                        if (!strGroup.equals("03")) {
                            num = 16;
                            b3 = -1;
                        } else {
                            num = 16;
                            b3 = 3;
                        }
                        break;
                    case 1540:
                        if (!strGroup.equals("04")) {
                            num = 16;
                            b3 = -1;
                        } else {
                            num = 16;
                            b3 = 4;
                        }
                        break;
                    case 1541:
                        if (!strGroup.equals("05")) {
                            num = 16;
                            b3 = -1;
                        } else {
                            num = 16;
                            b3 = 5;
                        }
                        break;
                    case 1542:
                        if (!strGroup.equals("06")) {
                            num = 16;
                            b3 = -1;
                        } else {
                            num = 16;
                            b3 = 6;
                        }
                        break;
                    case 1543:
                        if (!strGroup.equals("07")) {
                            num = 16;
                            b3 = -1;
                        } else {
                            num = 16;
                            b3 = 7;
                        }
                        break;
                    case 1544:
                        if (!strGroup.equals("08")) {
                            num = 16;
                            b3 = -1;
                        } else {
                            num = 16;
                            b3 = 8;
                        }
                        break;
                    case 1545:
                        if (!strGroup.equals("09")) {
                            num = 16;
                            b3 = -1;
                        } else {
                            num = 16;
                            b3 = 9;
                        }
                        break;
                    case 1567:
                        if (!strGroup.equals("10")) {
                            num = 16;
                            b3 = -1;
                        } else {
                            num = 16;
                            b3 = 10;
                        }
                        break;
                    default:
                        num = 16;
                        b3 = -1;
                        break;
                }
                switch (b3) {
                    case 0:
                        num2 = num3;
                        break;
                    case 1:
                        num2 = 2;
                        break;
                    case 2:
                        num2 = 4;
                        break;
                    case 3:
                        num2 = 8;
                        break;
                    case 4:
                        num2 = num;
                        break;
                    case 5:
                        num2 = 32;
                        break;
                    case 6:
                        num2 = 64;
                        break;
                    case 7:
                        num2 = 128;
                        break;
                    case 8:
                        num2 = 256;
                        break;
                    case 9:
                        num2 = 512;
                        break;
                    case 10:
                        num2 = 1024;
                        break;
                    default:
                        num2 = null;
                        break;
                }
            } else {
                num = 16;
                num2 = null;
            }
            if (num2 == null) {
                bv0.v("Unknown Dolby Vision profile string: ", strGroup, "CodecSpecificDataUtil");
                return null;
            }
            String str3 = strArrSplit[2];
            if (str3 != null) {
                switch (str3.hashCode()) {
                    case 1537:
                        if (!str3.equals("01")) {
                            b4 = -1;
                        } else {
                            b4 = 0;
                        }
                        break;
                    case 1538:
                        if (!str3.equals("02")) {
                            b4 = -1;
                        } else {
                            b4 = 1;
                        }
                        break;
                    case 1539:
                        if (!str3.equals("03")) {
                            b4 = -1;
                        } else {
                            b4 = 2;
                        }
                        break;
                    case 1540:
                        if (!str3.equals("04")) {
                            b4 = -1;
                        } else {
                            b4 = 3;
                        }
                        break;
                    case 1541:
                        if (!str3.equals("05")) {
                            b4 = -1;
                        } else {
                            b4 = 4;
                        }
                        break;
                    case 1542:
                        if (!str3.equals("06")) {
                            b4 = -1;
                        } else {
                            b4 = 5;
                        }
                        break;
                    case 1543:
                        if (!str3.equals("07")) {
                            b4 = -1;
                        } else {
                            b4 = 6;
                        }
                        break;
                    case 1544:
                        if (!str3.equals("08")) {
                            b4 = -1;
                        } else {
                            b4 = 7;
                        }
                        break;
                    case 1545:
                        if (!str3.equals("09")) {
                            b4 = -1;
                        } else {
                            b4 = 8;
                        }
                        break;
                    case 1567:
                        if (!str3.equals("10")) {
                            b4 = -1;
                        } else {
                            b4 = 9;
                        }
                        break;
                    case 1568:
                        if (!str3.equals("11")) {
                            b4 = -1;
                        } else {
                            b4 = 10;
                        }
                        break;
                    case 1569:
                        if (!str3.equals("12")) {
                            b4 = -1;
                        } else {
                            b5 = 11;
                            b4 = b5;
                        }
                        break;
                    case 1570:
                        if (!str3.equals("13")) {
                            b4 = -1;
                        } else {
                            b5 = 12;
                            b4 = b5;
                        }
                        break;
                    default:
                        b4 = -1;
                        break;
                }
                switch (b4) {
                    case 0:
                        break;
                    case 1:
                        num3 = 2;
                        break;
                    case 2:
                        num3 = 4;
                        break;
                    case 3:
                        num3 = 8;
                        break;
                    case 4:
                        num3 = num;
                        break;
                    case 5:
                        num3 = 32;
                        break;
                    case 6:
                        num3 = 64;
                        break;
                    case 7:
                        num3 = 128;
                        break;
                    case 8:
                        num3 = 256;
                        break;
                    case 9:
                        num3 = 512;
                        break;
                    case 10:
                        num3 = 1024;
                        break;
                    case 11:
                        num3 = 2048;
                        break;
                    case 12:
                        num3 = 4096;
                        break;
                    default:
                        num3 = null;
                        break;
                }
            } else {
                num3 = null;
            }
            if (num3 != null) {
                return new Pair(num2, num3);
            }
            bv0.v("Unknown Dolby Vision level string: ", str3, "CodecSpecificDataUtil");
            return null;
        }
        String str4 = strArrSplit[0];
        str4.getClass();
        switch (str4) {
            case "ac-4":
                b2 = 0;
                break;
            case "apv1":
                b2 = 1;
                break;
            case "av01":
                b2 = 2;
                break;
            case "avc1":
                b2 = 3;
                break;
            case "avc2":
                b2 = 4;
                break;
            case "hev1":
                b2 = 5;
                break;
            case "hvc1":
                b2 = 6;
                break;
            case "iamf":
                b2 = 7;
                break;
            case "mp4a":
                b2 = 8;
                break;
            case "s263":
                b2 = 9;
                break;
            case "vp09":
                b2 = 10;
                break;
            default:
                b2 = -1;
                break;
        }
        int i13 = 8192;
        switch (b2) {
            case 0:
                if (strArrSplit.length != 4) {
                    bv0.v("Ignoring malformed AC-4 codec string: ", str2, "CodecSpecificDataUtil");
                    return null;
                }
                try {
                    int i14 = Integer.parseInt(strArrSplit[1]);
                    int i15 = Integer.parseInt(strArrSplit[2]);
                    int i16 = Integer.parseInt(strArrSplit[3]);
                    if (i14 != 0) {
                        if (i14 != 1) {
                            if (i14 != 2) {
                                i = -1;
                            } else if (i15 == 1) {
                                i = 1026;
                            } else if (i15 == 2) {
                                i = 1028;
                            } else {
                                i = -1;
                            }
                        } else if (i15 == 0) {
                            i = 513;
                        } else if (i15 == 1) {
                            i = 514;
                        } else {
                            i = -1;
                        }
                    } else if (i15 == 0) {
                        i = 257;
                    } else {
                        i = -1;
                    }
                    if (i == -1) {
                        q40.I("CodecSpecificDataUtil", "Unknown AC-4 profile: " + i14 + "." + i15);
                        return null;
                    }
                    if (i16 == 0) {
                        i2 = 1;
                    } else if (i16 == 1) {
                        i2 = 2;
                    } else if (i16 == 2) {
                        i2 = 4;
                    } else if (i16 != 3) {
                        i2 = i16 != 4 ? -1 : 16;
                    } else {
                        i2 = 8;
                    }
                    if (i2 != -1) {
                        return new Pair(Integer.valueOf(i), Integer.valueOf(i2));
                    }
                    bv0.t("Unknown AC-4 level: ", i16, "CodecSpecificDataUtil");
                    return null;
                } catch (NumberFormatException unused) {
                    bv0.v("Ignoring malformed AC-4 codec string: ", str2, "CodecSpecificDataUtil");
                    return null;
                }
            case 1:
                if (strArrSplit.length < 4) {
                    bv0.v("Ignoring malformed APV codec string: ", str2, "CodecSpecificDataUtil");
                    return null;
                }
                try {
                    int i17 = Integer.parseInt(strArrSplit[1].substring(4));
                    int i18 = Integer.parseInt(strArrSplit[2].substring(4));
                    int i19 = Integer.parseInt(strArrSplit[3].substring(4));
                    if (i17 == 33) {
                        i13 = 1;
                    } else if (i17 != 44) {
                        bv0.t("Ignoring invalid APV profile: ", i17, "CodecSpecificDataUtil");
                        return null;
                    }
                    int i20 = (i18 / 30) * 2;
                    if (i18 % 30 == 0) {
                        i20--;
                    }
                    return new Pair(Integer.valueOf(i13), Integer.valueOf((256 << (i20 - 1)) | (1 << i19)));
                } catch (NumberFormatException e) {
                    q40.J("CodecSpecificDataUtil", "Ignoring malformed APV codec string: " + str2, e);
                    return null;
                }
            case 2:
                sl0 sl0Var = ue2Var.D;
                if (strArrSplit.length < 4) {
                    bv0.v("Ignoring malformed AV1 codec string: ", str2, "CodecSpecificDataUtil");
                    return null;
                }
                try {
                    int i21 = Integer.parseInt(strArrSplit[1]);
                    int i22 = Integer.parseInt(strArrSplit[2].substring(0, 2));
                    int i23 = Integer.parseInt(strArrSplit[3]);
                    if (i21 != 0) {
                        bv0.t("Unknown AV1 profile: ", i21, "CodecSpecificDataUtil");
                        return null;
                    }
                    if (i23 != 8 && i23 != 10) {
                        bv0.t("Unknown AV1 bit depth: ", i23, "CodecSpecificDataUtil");
                        return null;
                    }
                    int i24 = i23 == 8 ? 1 : (sl0Var == null || !(sl0Var.d != null || (i3 = sl0Var.c) == 7 || i3 == 6)) ? 2 : 4096;
                    switch (i22) {
                        case 0:
                            i4 = -1;
                            i5 = 1;
                            break;
                        case 1:
                            i4 = -1;
                            i5 = 2;
                            break;
                        case 2:
                            i4 = -1;
                            i5 = 4;
                            break;
                        case 3:
                            i5 = 8;
                            i4 = -1;
                            break;
                        case 4:
                            i5 = 16;
                            i4 = -1;
                            break;
                        case 5:
                            i5 = 32;
                            i4 = -1;
                            break;
                        case 6:
                            i5 = 64;
                            i4 = -1;
                            break;
                        case 7:
                            i5 = 128;
                            i4 = -1;
                            break;
                        case 8:
                            i5 = 256;
                            i4 = -1;
                            break;
                        case 9:
                            i5 = 512;
                            i4 = -1;
                            break;
                        case 10:
                            i5 = 1024;
                            i4 = -1;
                            break;
                        case 11:
                            i5 = 2048;
                            i4 = -1;
                            break;
                        case 12:
                            i5 = 4096;
                            i4 = -1;
                            break;
                        case 13:
                            i5 = 8192;
                            i4 = -1;
                            break;
                        case 14:
                            i5 = 16384;
                            i4 = -1;
                            break;
                        case 15:
                            i5 = 32768;
                            i4 = -1;
                            break;
                        case 16:
                            i5 = 65536;
                            i4 = -1;
                            break;
                        case 17:
                            i5 = 131072;
                            i4 = -1;
                            break;
                        case 18:
                            i5 = 262144;
                            i4 = -1;
                            break;
                        case 19:
                            i5 = 524288;
                            i4 = -1;
                            break;
                        case 20:
                            i5 = 1048576;
                            i4 = -1;
                            break;
                        case 21:
                            i5 = 2097152;
                            i4 = -1;
                            break;
                        case 22:
                            i5 = 4194304;
                            i4 = -1;
                            break;
                        case 23:
                            i5 = 8388608;
                            i4 = -1;
                            break;
                        default:
                            i4 = -1;
                            i5 = -1;
                            break;
                    }
                    if (i5 != i4) {
                        return new Pair(Integer.valueOf(i24), Integer.valueOf(i5));
                    }
                    bv0.t("Unknown AV1 level: ", i22, "CodecSpecificDataUtil");
                    return null;
                } catch (NumberFormatException unused2) {
                    bv0.v("Ignoring malformed AV1 codec string: ", str2, "CodecSpecificDataUtil");
                    return null;
                }
            case 3:
            case 4:
                if (strArrSplit.length < 2) {
                    bv0.v("Ignoring malformed AVC codec string: ", str2, "CodecSpecificDataUtil");
                    return null;
                }
                try {
                    if (strArrSplit[1].length() == 6) {
                        i6 = Integer.parseInt(strArrSplit[1].substring(0, 2), 16);
                        i7 = Integer.parseInt(strArrSplit[1].substring(4), 16);
                    } else {
                        if (strArrSplit.length < 3) {
                            q40.I("CodecSpecificDataUtil", "Ignoring malformed AVC codec string: " + str2);
                            return null;
                        }
                        i6 = Integer.parseInt(strArrSplit[1]);
                        i7 = Integer.parseInt(strArrSplit[2]);
                    }
                    if (i6 == 66) {
                        i8 = -1;
                        i9 = 1;
                    } else if (i6 == 77) {
                        i8 = -1;
                        i9 = 2;
                    } else if (i6 == 88) {
                        i8 = -1;
                        i9 = 4;
                    } else if (i6 == 100) {
                        i9 = 8;
                        i8 = -1;
                    } else if (i6 == 110) {
                        i9 = 16;
                        i8 = -1;
                    } else if (i6 == 122) {
                        i9 = 32;
                        i8 = -1;
                    } else if (i6 != 244) {
                        i8 = -1;
                        i9 = -1;
                    } else {
                        i9 = 64;
                        i8 = -1;
                    }
                    if (i9 == i8) {
                        bv0.t("Unknown AVC profile: ", i6, "CodecSpecificDataUtil");
                        return null;
                    }
                    switch (i7) {
                        case 10:
                            i10 = 1;
                            break;
                        case 11:
                            i10 = 4;
                            break;
                        case 12:
                            i10 = 8;
                            break;
                        case 13:
                            i10 = 16;
                            break;
                        default:
                            switch (i7) {
                                case 20:
                                    i10 = 32;
                                    break;
                                case 21:
                                    i10 = 64;
                                    break;
                                case 22:
                                    i10 = 128;
                                    break;
                                default:
                                    switch (i7) {
                                        case 30:
                                            i10 = 256;
                                            break;
                                        case 31:
                                            i10 = 512;
                                            break;
                                        case 32:
                                            i10 = 1024;
                                            break;
                                        default:
                                            switch (i7) {
                                                case 40:
                                                    i10 = 2048;
                                                    break;
                                                case 41:
                                                    i10 = 4096;
                                                    break;
                                                case 42:
                                                    i10 = 8192;
                                                    break;
                                                default:
                                                    switch (i7) {
                                                        case 50:
                                                            i10 = 16384;
                                                            break;
                                                        case 51:
                                                            i10 = 32768;
                                                            break;
                                                        case 52:
                                                            i10 = 65536;
                                                            break;
                                                        default:
                                                            i10 = -1;
                                                            break;
                                                    }
                                                    break;
                                            }
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    if (i10 != -1) {
                        return new Pair(Integer.valueOf(i9), Integer.valueOf(i10));
                    }
                    bv0.t("Unknown AVC level: ", i7, "CodecSpecificDataUtil");
                    return null;
                } catch (NumberFormatException unused3) {
                    bv0.v("Ignoring malformed AVC codec string: ", str2, "CodecSpecificDataUtil");
                    return null;
                }
            case 5:
            case 6:
                return c(str2, strArrSplit, ue2Var.D);
            case 7:
                if (strArrSplit.length < 4) {
                    bv0.v("Ignoring malformed IAMF codec string: ", str2, "CodecSpecificDataUtil");
                    return null;
                }
                try {
                    int i25 = 1 << (Integer.parseInt(strArrSplit[1]) + 16);
                    String str5 = strArrSplit[3];
                    str5.getClass();
                    switch (str5) {
                        case "Opus":
                            i11 = 1;
                            break;
                        case "fLaC":
                            i11 = 4;
                            break;
                        case "ipcm":
                            i11 = 8;
                            break;
                        case "mp4a":
                            i11 = 2;
                            break;
                        default:
                            q40.I("CodecSpecificDataUtil", "Ignoring unknown codec identifier for IAMF auxiliary profile: " + strArrSplit[3]);
                            return null;
                    }
                    return new Pair(Integer.valueOf(i25 | 16777216 | i11), 0);
                } catch (NumberFormatException e2) {
                    q40.J("CodecSpecificDataUtil", "Ignoring malformed primary profile in IAMF codec string: " + strArrSplit[1], e2);
                    return null;
                }
            case 8:
                if (strArrSplit.length != 3) {
                    bv0.v("Ignoring malformed MP4A codec string: ", str2, "CodecSpecificDataUtil");
                    return null;
                }
                try {
                    if ("audio/mp4a-latm".equals(je4.f(Integer.parseInt(strArrSplit[1], 16)))) {
                        int i26 = Integer.parseInt(strArrSplit[2]);
                        int i27 = 17;
                        if (i26 != 17) {
                            i27 = 20;
                            if (i26 != 20) {
                                i27 = 23;
                                if (i26 != 23) {
                                    i27 = 29;
                                    if (i26 != 29) {
                                        i27 = 39;
                                        if (i26 != 39) {
                                            i27 = 42;
                                            if (i26 != 42) {
                                                switch (i26) {
                                                    case 1:
                                                        i27 = 1;
                                                        break;
                                                    case 2:
                                                        i27 = 2;
                                                        break;
                                                    case 3:
                                                        i27 = 3;
                                                        break;
                                                    case 4:
                                                        i27 = 4;
                                                        break;
                                                    case 5:
                                                        i27 = 5;
                                                        break;
                                                    case 6:
                                                        i27 = 6;
                                                        break;
                                                    default:
                                                        i27 = -1;
                                                        break;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        if (i27 != -1) {
                            return new Pair(Integer.valueOf(i27), 0);
                        }
                    }
                } catch (NumberFormatException unused4) {
                    bv0.v("Ignoring malformed MP4A codec string: ", str2, "CodecSpecificDataUtil");
                }
                return null;
            case 9:
                Pair pair = new Pair(num3, num3);
                if (strArrSplit.length < 3) {
                    bv0.v("Ignoring malformed H263 codec string: ", str2, "CodecSpecificDataUtil");
                    return pair;
                }
                try {
                    return new Pair(Integer.valueOf(Integer.parseInt(strArrSplit[1])), Integer.valueOf(Integer.parseInt(strArrSplit[2])));
                } catch (NumberFormatException unused5) {
                    bv0.v("Ignoring malformed H263 codec string: ", str2, "CodecSpecificDataUtil");
                    return pair;
                }
            case 10:
                if (strArrSplit.length < 3) {
                    bv0.v("Ignoring malformed VP9 codec string: ", str2, "CodecSpecificDataUtil");
                    return null;
                }
                try {
                    int i28 = Integer.parseInt(strArrSplit[1]);
                    int i29 = Integer.parseInt(strArrSplit[2]);
                    if (i28 == 0) {
                        i12 = 1;
                    } else if (i28 == 1) {
                        i12 = 2;
                    } else if (i28 != 2) {
                        i12 = i28 != 3 ? -1 : 8;
                    } else {
                        i12 = 4;
                    }
                    if (i12 == -1) {
                        bv0.t("Unknown VP9 profile: ", i28, "CodecSpecificDataUtil");
                        return null;
                    }
                    if (i29 == 10) {
                        i13 = 1;
                    } else if (i29 == 11) {
                        i13 = 2;
                    } else if (i29 == 20) {
                        i13 = 4;
                    } else if (i29 == 21) {
                        i13 = 8;
                    } else if (i29 == 30) {
                        i13 = 16;
                    } else if (i29 == 31) {
                        i13 = 32;
                    } else if (i29 == 40) {
                        i13 = 64;
                    } else if (i29 == 41) {
                        i13 = 128;
                    } else if (i29 == 50) {
                        i13 = 256;
                    } else if (i29 != 51) {
                        switch (i29) {
                            case 60:
                                i13 = 2048;
                                break;
                            case 61:
                                i13 = 4096;
                                break;
                            case 62:
                                break;
                            default:
                                i13 = -1;
                                break;
                        }
                    } else {
                        i13 = 512;
                    }
                    if (i13 != -1) {
                        return new Pair(Integer.valueOf(i12), Integer.valueOf(i13));
                    }
                    bv0.t("Unknown VP9 level: ", i29, "CodecSpecificDataUtil");
                    return null;
                } catch (NumberFormatException unused6) {
                    bv0.v("Ignoring malformed VP9 codec string: ", str2, "CodecSpecificDataUtil");
                    return null;
                }
            default:
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0052 */
    public static Pair c(String str, String[] strArr, sl0 sl0Var) {
        int i;
        Integer num;
        if (strArr.length < 4) {
            bv0.v("Ignoring malformed HEVC codec string: ", str, "CodecSpecificDataUtil");
            return null;
        }
        Matcher matcher = c.matcher(strArr[1]);
        if (!matcher.matches()) {
            bv0.v("Ignoring malformed HEVC codec string: ", str, "CodecSpecificDataUtil");
            return null;
        }
        String strGroup = matcher.group(1);
        if ("1".equals(strGroup)) {
            i = 1;
        } else if ("2".equals(strGroup)) {
            i = (sl0Var == null || sl0Var.c != 6) ? 2 : 4096;
        } else {
            if (!"6".equals(strGroup)) {
                bv0.v("Unknown HEVC profile string: ", strGroup, "CodecSpecificDataUtil");
                return null;
            }
            i = 6;
        }
        String str2 = strArr[3];
        if (str2 != null) {
            switch (str2) {
                case "H30":
                    num = 2;
                    break;
                case "H60":
                    num = 8;
                    break;
                case "H63":
                    num = 32;
                    break;
                case "H90":
                    num = 128;
                    break;
                case "H93":
                    num = 512;
                    break;
                case "L30":
                    num = 1;
                    break;
                case "L60":
                    num = 4;
                    break;
                case "L63":
                    num = 16;
                    break;
                case "L90":
                    num = 64;
                    break;
                case "L93":
                    num = 256;
                    break;
                case "H120":
                    num = 2048;
                    break;
                case "H123":
                    num = 8192;
                    break;
                case "H150":
                    num = 32768;
                    break;
                case "H153":
                    num = 131072;
                    break;
                case "H156":
                    num = 524288;
                    break;
                case "H180":
                    num = 2097152;
                    break;
                case "H183":
                    num = 8388608;
                    break;
                case "H186":
                    num = 33554432;
                    break;
                case "L120":
                    num = 1024;
                    break;
                case "L123":
                    num = 4096;
                    break;
                case "L150":
                    num = 16384;
                    break;
                case "L153":
                    num = 65536;
                    break;
                case "L156":
                    num = 262144;
                    break;
                case "L180":
                    num = 1048576;
                    break;
                case "L183":
                    num = 4194304;
                    break;
                case "L186":
                    num = 16777216;
                    break;
                default:
                    num = null;
                    break;
            }
        } else {
            num = null;
        }
        if (num != null) {
            return new Pair(Integer.valueOf(i), num);
        }
        bv0.v("Unknown HEVC level string: ", str2, "CodecSpecificDataUtil");
        return null;
    }
}
