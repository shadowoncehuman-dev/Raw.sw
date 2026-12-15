package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.os.Build;
import android.util.Pair;
import android.util.Range;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class l44 {
    public final String a;
    public final String b;
    public final String c;
    public final MediaCodecInfo.CodecCapabilities d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public int j;
    public int k;
    public float l;

    public l44(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        str.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = codecCapabilities;
        this.g = z;
        this.e = z4;
        this.f = z5;
        this.h = z6;
        this.i = je4.o(str2);
        this.l = -3.4028235E38f;
        this.j = -1;
        this.k = -1;
    }

    public static boolean a(MediaCodecInfo.VideoCapabilities videoCapabilities, int i, int i2, double d) {
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        Point point = new Point(sq7.g(i, widthAlignment) * widthAlignment, sq7.g(i2, heightAlignment) * heightAlignment);
        int i3 = point.x;
        int i4 = point.y;
        if (d == -1.0d || d < 1.0d) {
            return videoCapabilities.isSizeSupported(i3, i4);
        }
        double dFloor = Math.floor(d);
        if (!videoCapabilities.areSizeAndRateSupported(i3, i4, dFloor)) {
            return false;
        }
        Range<Double> achievableFrameRatesFor = videoCapabilities.getAchievableFrameRatesFor(i3, i4);
        return achievableFrameRatesFor == null || dFloor <= ((Double) achievableFrameRatesFor.getUpper()).doubleValue();
    }

    /* JADX WARN: Code duplicated, block: B:32:0x006c */
    public static l44 i(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2, boolean z3) {
        boolean z4;
        boolean z5 = codecCapabilities != null && codecCapabilities.isFeatureSupported("adaptive-playback");
        if (codecCapabilities != null) {
            codecCapabilities.isFeatureSupported("tunneled-playback");
        }
        boolean z6 = codecCapabilities != null && codecCapabilities.isFeatureSupported("secure-playback");
        if (Build.VERSION.SDK_INT < 35 || codecCapabilities == null || !codecCapabilities.isFeatureSupported("detached-surface")) {
            z4 = false;
        } else {
            String str4 = Build.MANUFACTURER;
            if (str4.equals("Xiaomi") || str4.equals("OPPO") || str4.equals("realme") || str4.equals("motorola") || str4.equals("LENOVO")) {
                z4 = false;
            } else {
                z4 = true;
            }
        }
        return new l44(str, str2, str3, codecCapabilities, z, z2, z3, z5, z6, z4);
    }

    public final k61 b(ue2 ue2Var, ue2 ue2Var2) {
        ue2 ue2Var3;
        ue2 ue2Var4;
        int i;
        String str = ue2Var.n;
        sl0 sl0Var = ue2Var.D;
        String str2 = ue2Var2.n;
        sl0 sl0Var2 = ue2Var2.D;
        int i2 = !Objects.equals(str, str2) ? 8 : 0;
        if (this.i) {
            if (ue2Var.z != ue2Var2.z) {
                i2 |= 1024;
            }
            boolean z = (ue2Var.u == ue2Var2.u && ue2Var.v == ue2Var2.v) ? false : true;
            if (!this.e && z) {
                i2 |= 512;
            }
            if ((!sl0.e(sl0Var) || !sl0.e(sl0Var2)) && !Objects.equals(sl0Var, sl0Var2)) {
                i2 |= 2048;
            }
            if (Build.MODEL.startsWith("SM-T230") && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(this.a) && !ue2Var.b(ue2Var2)) {
                i2 |= 2;
            }
            int i3 = ue2Var.w;
            if (i3 != -1 && (i = ue2Var.x) != -1 && i3 == ue2Var2.w && i == ue2Var2.x && z) {
                i2 |= 2;
            }
            if (i2 == 0 && Objects.equals(ue2Var2.n, "video/dolby-vision")) {
                Pair pairB = mk0.b(ue2Var);
                Pair pairB2 = mk0.b(ue2Var2);
                if (pairB == null || pairB2 == null || !((Integer) pairB.first).equals(pairB2.first)) {
                    i2 |= 2;
                }
            }
            if (i2 == 0) {
                return new k61(this.a, ue2Var, ue2Var2, ue2Var.b(ue2Var2) ? 3 : 2, 0);
            }
            ue2Var3 = ue2Var;
            ue2Var4 = ue2Var2;
        } else {
            ue2Var3 = ue2Var;
            ue2Var4 = ue2Var2;
            if (ue2Var3.F != ue2Var4.F) {
                i2 |= 4096;
            }
            if (ue2Var3.G != ue2Var4.G) {
                i2 |= 8192;
            }
            if (ue2Var3.H != ue2Var4.H) {
                i2 |= 16384;
            }
            String str3 = this.b;
            if (i2 == 0 && (str3.equals("audio/mp4a-latm") || str3.equals("audio/ac4"))) {
                Pair pairB3 = mk0.b(ue2Var3);
                Pair pairB4 = mk0.b(ue2Var4);
                if (pairB3 != null && pairB4 != null) {
                    int iIntValue = ((Integer) pairB3.first).intValue();
                    int iIntValue2 = ((Integer) pairB4.first).intValue();
                    if (iIntValue == 42 && iIntValue2 == 42) {
                        return new k61(this.a, ue2Var3, ue2Var4, 3, 0);
                    }
                    if (str3.equals("audio/ac4") && pairB3.equals(pairB4)) {
                        return new k61(this.a, ue2Var3, ue2Var4, 3, 0);
                    }
                }
            }
            if (i2 == 0 && (str3.equals("audio/eac3-joc") || str3.equals("audio/eac3"))) {
                return new k61(this.a, ue2Var3, ue2Var4, 3, 0);
            }
            if (!ue2Var3.b(ue2Var4)) {
                i2 |= 32;
            }
            if ("audio/opus".equals(str3)) {
                i2 |= 2;
            }
            if (i2 == 0) {
                return new k61(this.a, ue2Var3, ue2Var4, 1, 0);
            }
        }
        return new k61(this.a, ue2Var3, ue2Var4, 0, i2);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x004e */
    /* JADX WARN: Code duplicated, block: B:19:0x006c */
    /* JADX WARN: Code duplicated, block: B:22:0x0077 */
    /* JADX WARN: Code duplicated, block: B:25:0x0080 */
    /* JADX WARN: Code duplicated, block: B:26:0x0082 */
    /* JADX WARN: Code duplicated, block: B:29:0x0089 */
    /* JADX WARN: Code duplicated, block: B:30:0x008b */
    /* JADX WARN: Code duplicated, block: B:33:0x0094 */
    /* JADX WARN: Code duplicated, block: B:36:0x0099 */
    /* JADX WARN: Code duplicated, block: B:38:0x009c */
    /* JADX WARN: Code duplicated, block: B:46:0x00b0 */
    /* JADX WARN: Code duplicated, block: B:48:0x00b4 */
    /* JADX WARN: Code duplicated, block: B:50:0x00b8 */
    /* JADX WARN: Code duplicated, block: B:53:0x00c0 */
    /* JADX WARN: Code duplicated, block: B:56:0x00c5 */
    /* JADX WARN: Code duplicated, block: B:59:0x00d0 */
    /* JADX WARN: Code duplicated, block: B:62:0x00d5 */
    /* JADX WARN: Code duplicated, block: B:65:0x00e5 */
    /* JADX WARN: Code duplicated, block: B:67:0x00ef */
    /* JADX WARN: Code duplicated, block: B:70:0x0114 */
    /* JADX WARN: Code duplicated, block: B:72:0x011a */
    /* JADX WARN: Code duplicated, block: B:91:0x013c */
    /* JADX WARN: Instruction removed from duplicated block: B:17:0x004e, please report this as an issue */
    public final boolean c(Context context, ue2 ue2Var, boolean z) {
        int iIntValue;
        int iIntValue2;
        boolean zEquals;
        String str;
        MediaCodecInfo.CodecCapabilities codecCapabilities;
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        int length;
        int i;
        MediaCodecInfo.CodecProfileLevel codecProfileLevel;
        int maxInputChannelCount;
        int i2;
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr2;
        MediaCodecInfo.AudioCapabilities audioCapabilities;
        Pair pairB = mk0.b(ue2Var);
        String str2 = ue2Var.n;
        byte b = -1;
        String str3 = this.c;
        if (str2 != null && str2.equals("video/mv-hevc")) {
            String strP = je4.p(str3);
            if (!strP.equals("video/mv-hevc")) {
                if (strP.equals("video/hevc")) {
                    HashMap map = s44.a;
                    String strO = ej2.o(ue2Var.q);
                    if (strO == null) {
                        pairB = null;
                    } else {
                        String strTrim = strO.trim();
                        String str4 = sq7.a;
                        pairB = mk0.c(strO, strTrim.split("\\.", -1), ue2Var.D);
                    }
                }
                if (pairB != null) {
                    iIntValue = ((Integer) pairB.first).intValue();
                    iIntValue2 = ((Integer) pairB.second).intValue();
                    zEquals = "video/dolby-vision".equals(str2);
                    str = this.b;
                    if (zEquals) {
                        str.getClass();
                        switch (str.hashCode()) {
                            case -1662735862:
                                if (str.equals("video/av01")) {
                                    b = 0;
                                }
                                break;
                            case -1662541442:
                                if (str.equals("video/hevc")) {
                                    b = 1;
                                }
                                break;
                            case 1331836730:
                                if (str.equals("video/avc")) {
                                    b = 2;
                                }
                                break;
                        }
                        switch (b) {
                            case 0:
                            case 1:
                                iIntValue = 2;
                                break;
                            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                                iIntValue = 8;
                                break;
                        }
                        iIntValue2 = 0;
                    }
                    if (this.i) {
                        codecCapabilities = this.d;
                        if (codecCapabilities != null) {
                            codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
                        } else {
                            codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
                        }
                        if (str.equals("audio/ac4")) {
                            if (codecCapabilities != null) {
                                maxInputChannelCount = 2;
                            } else {
                                maxInputChannelCount = 2;
                            }
                            if (maxInputChannelCount > 18) {
                            }
                            if (context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
                                codecProfileLevelArr2 = new MediaCodecInfo.CodecProfileLevel[]{s44.b(1026, i2)};
                            } else {
                                codecProfileLevelArr2 = new MediaCodecInfo.CodecProfileLevel[]{s44.b(257, i2), s44.b(513, i2), s44.b(514, i2), s44.b(1026, i2), s44.b(1028, i2)};
                            }
                            codecProfileLevelArr = codecProfileLevelArr2;
                        }
                        length = codecProfileLevelArr.length;
                        for (i = 0; i < length; i++) {
                            codecProfileLevel = codecProfileLevelArr[i];
                            if (codecProfileLevel.profile != iIntValue) {
                            }
                        }
                        h("codec.profileLevel, " + ue2Var.k + ", " + str3);
                        return false;
                    }
                    codecCapabilities = this.d;
                    if (codecCapabilities != null) {
                        codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
                    } else {
                        codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
                    }
                    if (str.equals("audio/ac4")) {
                        if (codecCapabilities != null) {
                            maxInputChannelCount = 2;
                        } else {
                            maxInputChannelCount = 2;
                        }
                        if (maxInputChannelCount > 18) {
                        }
                        if (context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
                            codecProfileLevelArr2 = new MediaCodecInfo.CodecProfileLevel[]{s44.b(1026, i2)};
                        } else {
                            codecProfileLevelArr2 = new MediaCodecInfo.CodecProfileLevel[]{s44.b(257, i2), s44.b(513, i2), s44.b(514, i2), s44.b(1026, i2), s44.b(1028, i2)};
                        }
                        codecProfileLevelArr = codecProfileLevelArr2;
                    }
                    length = codecProfileLevelArr.length;
                    while (i < length) {
                        codecProfileLevel = codecProfileLevelArr[i];
                        if (codecProfileLevel.profile != iIntValue) {
                        }
                    }
                    h("codec.profileLevel, " + ue2Var.k + ", " + str3);
                    return false;
                }
            }
        } else if (pairB != null) {
            iIntValue = ((Integer) pairB.first).intValue();
            iIntValue2 = ((Integer) pairB.second).intValue();
            zEquals = "video/dolby-vision".equals(str2);
            str = this.b;
            if (zEquals) {
                str.getClass();
                switch (str.hashCode()) {
                    case -1662735862:
                        if (str.equals("video/av01")) {
                            b = 0;
                        }
                        break;
                    case -1662541442:
                        if (str.equals("video/hevc")) {
                            b = 1;
                        }
                        break;
                    case 1331836730:
                        if (str.equals("video/avc")) {
                            b = 2;
                        }
                        break;
                }
                switch (b) {
                    case 0:
                    case 1:
                        iIntValue = 2;
                        break;
                    case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                        iIntValue = 8;
                        break;
                }
                iIntValue2 = 0;
            }
            if (this.i || str.equals("audio/ac4") || iIntValue == 42) {
                codecCapabilities = this.d;
                if (codecCapabilities != null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) {
                    codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
                }
                if (str.equals("audio/ac4") && codecProfileLevelArr.length == 0) {
                    if (codecCapabilities != null || (audioCapabilities = codecCapabilities.getAudioCapabilities()) == null) {
                        maxInputChannelCount = 2;
                    } else {
                        maxInputChannelCount = audioCapabilities.getMaxInputChannelCount();
                    }
                    i2 = maxInputChannelCount > 18 ? 16 : 8;
                    if (context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
                        codecProfileLevelArr2 = new MediaCodecInfo.CodecProfileLevel[]{s44.b(1026, i2)};
                    } else {
                        codecProfileLevelArr2 = new MediaCodecInfo.CodecProfileLevel[]{s44.b(257, i2), s44.b(513, i2), s44.b(514, i2), s44.b(1026, i2), s44.b(1028, i2)};
                    }
                    codecProfileLevelArr = codecProfileLevelArr2;
                }
                length = codecProfileLevelArr.length;
                while (i < length) {
                    codecProfileLevel = codecProfileLevelArr[i];
                    if (codecProfileLevel.profile != iIntValue && (codecProfileLevel.level >= iIntValue2 || !z)) {
                        if ("video/hevc".equals(str) && 2 == iIntValue) {
                            String str5 = Build.DEVICE;
                            if ("sailfish".equals(str5) || "marlin".equals(str5)) {
                            }
                        }
                    }
                }
                h("codec.profileLevel, " + ue2Var.k + ", " + str3);
                return false;
            }
        }
        return true;
    }

    public final boolean d(ue2 ue2Var) {
        return (Objects.equals(ue2Var.n, "audio/flac") && ue2Var.H == 22 && Build.VERSION.SDK_INT < 34 && this.a.equals("c2.android.flac.decoder")) ? false : true;
    }

    public final boolean e(Context context, ue2 ue2Var) {
        int i;
        int i2;
        String str = ue2Var.n;
        String str2 = this.b;
        if ((!str2.equals(str) && !str2.equals(s44.c(ue2Var))) || !c(context, ue2Var, true) || !d(ue2Var)) {
            return false;
        }
        if (this.i) {
            int i3 = ue2Var.u;
            if (i3 > 0 && (i2 = ue2Var.v) > 0) {
                return g(ue2Var.y, i3, i2);
            }
        } else {
            int i4 = ue2Var.G;
            MediaCodecInfo.CodecCapabilities codecCapabilities = this.d;
            if (i4 != -1) {
                if (codecCapabilities == null) {
                    h("sampleRate.caps");
                    return false;
                }
                MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
                if (audioCapabilities == null) {
                    h("sampleRate.aCaps");
                    return false;
                }
                if (!audioCapabilities.isSampleRateSupported(i4)) {
                    h("sampleRate.support, " + i4);
                    return false;
                }
            }
            int i5 = ue2Var.F;
            if (i5 != -1) {
                if (codecCapabilities == null) {
                    h("channelCount.caps");
                    return false;
                }
                MediaCodecInfo.AudioCapabilities audioCapabilities2 = codecCapabilities.getAudioCapabilities();
                if (audioCapabilities2 == null) {
                    h("channelCount.aCaps");
                    return false;
                }
                int maxInputChannelCount = audioCapabilities2.getMaxInputChannelCount();
                if (maxInputChannelCount <= 1 && ((Build.VERSION.SDK_INT < 26 || maxInputChannelCount <= 0) && !"audio/mpeg".equals(str2) && !"audio/3gpp".equals(str2) && !"audio/amr-wb".equals(str2) && !"audio/mp4a-latm".equals(str2) && !"audio/vorbis".equals(str2) && !"audio/opus".equals(str2) && !"audio/raw".equals(str2) && !"audio/flac".equals(str2) && !"audio/g711-alaw".equals(str2) && !"audio/g711-mlaw".equals(str2) && !"audio/gsm".equals(str2))) {
                    if ("audio/ac3".equals(str2)) {
                        i = 6;
                    } else {
                        i = "audio/eac3".equals(str2) ? 16 : 30;
                    }
                    q40.I("MediaCodecInfo", "AssumedMaxChannelAdjustment: " + this.a + ", [" + maxInputChannelCount + " to " + i + "]");
                    maxInputChannelCount = i;
                }
                if (maxInputChannelCount < i5) {
                    h("channelCount.support, " + i5);
                    return false;
                }
            }
        }
        return true;
    }

    public final boolean f(ue2 ue2Var) {
        if (this.i) {
            return this.e;
        }
        Pair pairB = mk0.b(ue2Var);
        return pairB != null && ((Integer) pairB.first).intValue() == 42;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x008d */
    /* JADX WARN: Code duplicated, block: B:59:0x00ab */
    /* JADX WARN: Code duplicated, block: B:60:0x00ad */
    public final boolean g(double d, int i, int i2) {
        String str;
        char c;
        Boolean bool;
        List supportedPerformancePoints;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.d;
        if (codecCapabilities == null) {
            h("sizeAndRate.caps");
            return false;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            h("sizeAndRate.vCaps");
            return false;
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 29) {
            if (i3 < 29 || (((bool = l70.d) != null && bool.booleanValue()) || (supportedPerformancePoints = videoCapabilities.getSupportedPerformancePoints()) == null || supportedPerformancePoints.isEmpty())) {
                c = 0;
            } else {
                jd2.r();
                MediaCodecInfo.VideoCapabilities.PerformancePoint performancePointM = jd2.m(i, i2, (int) d);
                int i4 = 0;
                while (true) {
                    if (i4 >= supportedPerformancePoints.size()) {
                        c = 1;
                        break;
                    }
                    if (jd2.n(supportedPerformancePoints.get(i4)).covers(performancePointM)) {
                        c = 2;
                        break;
                    }
                    i4++;
                }
                if (c == 1 && l70.d == null) {
                    int iN = i3 >= 35 ? 2 : q40.n(false);
                    int iN2 = q40.n(true);
                    boolean z = iN == 0 || (iN2 != 0 ? !(iN == 2 && iN2 == 2) : iN != 2);
                    l70.d = Boolean.valueOf(z);
                    if (z) {
                        c = 0;
                    }
                }
            }
            if (c != 2) {
                if (c == 1) {
                    StringBuilder sbN = dr0.n(i, "sizeAndRate.cover, ", i2, "x", "@");
                    sbN.append(d);
                    h(sbN.toString());
                    return false;
                }
                if (!a(videoCapabilities, i, i2, d)) {
                    if (i < i2) {
                        str = this.a;
                        if ("OMX.MTK.VIDEO.DECODER.HEVC".equals(str)) {
                            StringBuilder sbN2 = dr0.n(i, "sizeAndRate.rotated, ", i2, "x", "@");
                            sbN2.append(d);
                            StringBuilder sbO = dr0.o("AssumedSupport [", sbN2.toString(), "] [", str, ", ");
                            sbO.append(this.b);
                            sbO.append("] [");
                            sbO.append(sq7.a);
                            sbO.append("]");
                            q40.j("MediaCodecInfo", sbO.toString());
                            return true;
                        }
                        StringBuilder sbN3 = dr0.n(i, "sizeAndRate.rotated, ", i2, "x", "@");
                        sbN3.append(d);
                        StringBuilder sbO2 = dr0.o("AssumedSupport [", sbN3.toString(), "] [", str, ", ");
                        sbO2.append(this.b);
                        sbO2.append("] [");
                        sbO2.append(sq7.a);
                        sbO2.append("]");
                        q40.j("MediaCodecInfo", sbO2.toString());
                        return true;
                    }
                    StringBuilder sbN4 = dr0.n(i, "sizeAndRate.support, ", i2, "x", "@");
                    sbN4.append(d);
                    h(sbN4.toString());
                    return false;
                }
            }
        } else if (!a(videoCapabilities, i, i2, d)) {
            if (i < i2) {
                str = this.a;
                if (("OMX.MTK.VIDEO.DECODER.HEVC".equals(str) || !"mcv5a".equals(Build.DEVICE)) && a(videoCapabilities, i2, i, d)) {
                    StringBuilder sbN5 = dr0.n(i, "sizeAndRate.rotated, ", i2, "x", "@");
                    sbN5.append(d);
                    StringBuilder sbO3 = dr0.o("AssumedSupport [", sbN5.toString(), "] [", str, ", ");
                    sbO3.append(this.b);
                    sbO3.append("] [");
                    sbO3.append(sq7.a);
                    sbO3.append("]");
                    q40.j("MediaCodecInfo", sbO3.toString());
                    return true;
                }
            }
            StringBuilder sbN6 = dr0.n(i, "sizeAndRate.support, ", i2, "x", "@");
            sbN6.append(d);
            h(sbN6.toString());
            return false;
        }
        return true;
    }

    public final void h(String str) {
        StringBuilder sbN = bv0.n("NoSupport [", str, "] [");
        sbN.append(this.a);
        sbN.append(", ");
        sbN.append(this.b);
        sbN.append("] [");
        sbN.append(sq7.a);
        sbN.append("]");
        q40.j("MediaCodecInfo", sbN.toString());
    }

    public final String toString() {
        return this.a;
    }
}
