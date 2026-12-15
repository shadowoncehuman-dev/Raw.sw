package defpackage;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.Build;
import android.util.Pair;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class s44 {
    public static final HashMap a = new HashMap();

    public static void a(String str, ArrayList arrayList) {
        if ("audio/raw".equals(str)) {
            if (Build.VERSION.SDK_INT < 26 && Build.DEVICE.equals("R9") && arrayList.size() == 1 && ((l44) arrayList.get(0)).a.equals("OMX.MTK.AUDIO.DECODER.RAW")) {
                arrayList.add(l44.i("OMX.google.raw.decoder", "audio/raw", "audio/raw", null, false, true, false));
            }
            Collections.sort(arrayList, new bb3(2, new du3(18)));
        }
        if (Build.VERSION.SDK_INT >= 32 || arrayList.size() <= 1 || !"OMX.qti.audio.decoder.flac".equals(((l44) arrayList.get(0)).a)) {
            return;
        }
        arrayList.add((l44) arrayList.remove(0));
    }

    public static MediaCodecInfo.CodecProfileLevel b(int i, int i2) {
        MediaCodecInfo.CodecProfileLevel codecProfileLevel = new MediaCodecInfo.CodecProfileLevel();
        codecProfileLevel.profile = i;
        codecProfileLevel.level = i2;
        return codecProfileLevel;
    }

    public static String c(ue2 ue2Var) {
        Pair pairB;
        String str = ue2Var.n;
        String str2 = ue2Var.n;
        if ("audio/eac3-joc".equals(str)) {
            return "audio/eac3";
        }
        if ("video/dolby-vision".equals(str2) && (pairB = mk0.b(ue2Var)) != null) {
            int iIntValue = ((Integer) pairB.first).intValue();
            if (iIntValue == 16 || iIntValue == 256) {
                return "video/hevc";
            }
            if (iIntValue == 512) {
                return "video/avc";
            }
            if (iIntValue == 1024) {
                return "video/av01";
            }
        }
        if ("video/mv-hevc".equals(str2)) {
            return "video/hevc";
        }
        return null;
    }

    public static String d(MediaCodecInfo mediaCodecInfo, String str, String str2) {
        for (String str3 : mediaCodecInfo.getSupportedTypes()) {
            if (str3.equalsIgnoreCase(str2)) {
                return str3;
            }
        }
        if (str2.equals("video/dolby-vision")) {
            if ("OMX.MS.HEVCDV.Decoder".equals(str)) {
                return "video/hevcdv";
            }
            if ("OMX.RTK.video.decoder".equals(str) || "OMX.realtek.video.decoder.tunneled".equals(str)) {
                return "video/dv_hevc";
            }
            return null;
        }
        if (str2.equals("video/mv-hevc")) {
            if ("c2.qti.mvhevc.decoder".equals(str) || "c2.qti.mvhevc.decoder.secure".equals(str)) {
                return "video/x-mvhevc";
            }
            return null;
        }
        if (str2.equals("audio/alac") && "OMX.lge.alac.decoder".equals(str)) {
            return "audio/x-lg-alac";
        }
        if (str2.equals("audio/flac") && "OMX.lge.flac.decoder".equals(str)) {
            return "audio/x-lg-flac";
        }
        if (str2.equals("audio/ac3") && "OMX.lge.ac3.decoder".equals(str)) {
            return "audio/lg-ac3";
        }
        return null;
    }

    public static synchronized List e(String str, boolean z, boolean z2) {
        try {
            p44 p44Var = new p44(str, z, z2);
            HashMap map = a;
            List list = (List) map.get(p44Var);
            if (list != null) {
                return list;
            }
            ArrayList arrayListF = f(p44Var, new sw(z, z2, str.equals("video/mv-hevc")));
            if (z) {
                arrayListF.isEmpty();
            }
            a(str, arrayListF);
            e33 e33VarK = e33.k(arrayListF);
            map.put(p44Var, e33VarK);
            return e33VarK;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x005e */
    public static ArrayList f(p44 p44Var, sw swVar) throws q44 {
        String strD;
        Exception e;
        String str;
        int i;
        p44 p44Var2 = p44Var;
        int i2 = swVar.y;
        try {
            ArrayList arrayList = new ArrayList();
            String str2 = p44Var2.a;
            boolean z = p44Var2.b;
            if (((MediaCodecInfo[]) swVar.z) == null) {
                swVar.z = new MediaCodecList(i2).getCodecInfos();
            }
            int length = ((MediaCodecInfo[]) swVar.z).length;
            int i3 = 0;
            while (i3 < length) {
                if (((MediaCodecInfo[]) swVar.z) == null) {
                    swVar.z = new MediaCodecList(i2).getCodecInfos();
                }
                MediaCodecInfo mediaCodecInfo = ((MediaCodecInfo[]) swVar.z)[i3];
                int i4 = Build.VERSION.SDK_INT;
                if (i4 < 29 || !jd2.D(mediaCodecInfo)) {
                    int i5 = i3;
                    String name = mediaCodecInfo.getName();
                    if (mediaCodecInfo.isEncoder() || (strD = d(mediaCodecInfo, name, str2)) == null) {
                        i = i5;
                    } else {
                        try {
                            MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(strD);
                            boolean zIsFeatureSupported = capabilitiesForType.isFeatureSupported("tunneled-playback");
                            boolean zIsFeatureRequired = capabilitiesForType.isFeatureRequired("tunneled-playback");
                            boolean z2 = p44Var2.c;
                            if ((z2 || !zIsFeatureRequired) && (!z2 || zIsFeatureSupported)) {
                                boolean zIsFeatureSupported2 = capabilitiesForType.isFeatureSupported("secure-playback");
                                boolean zIsFeatureRequired2 = capabilitiesForType.isFeatureRequired("secure-playback");
                                if ((z || !zIsFeatureRequired2) && (!z || zIsFeatureSupported2)) {
                                    boolean zC = true;
                                    boolean zA = i4 >= 29 ? jd2.A(mediaCodecInfo) : !h(mediaCodecInfo, str2);
                                    i = i5;
                                    boolean zH = h(mediaCodecInfo, str2);
                                    boolean z3 = zA;
                                    if (i4 >= 29) {
                                        zC = jd2.C(mediaCodecInfo);
                                    } else {
                                        String strQ = ml6.Q(mediaCodecInfo.getName());
                                        if (strQ.startsWith("omx.google.") || strQ.startsWith("c2.android.") || strQ.startsWith("c2.google.")) {
                                            zC = false;
                                        }
                                    }
                                    if (z != zIsFeatureSupported2) {
                                        continue;
                                    } else {
                                        str = strD;
                                        try {
                                            arrayList.add(l44.i(name, str2, str, capabilitiesForType, z3, zH, zC));
                                        } catch (Exception e2) {
                                            e = e2;
                                            q40.l("MediaCodecUtil", "Failed to query codec " + name + " (" + str + ")");
                                            throw e;
                                        }
                                    }
                                } else {
                                    i = i5;
                                }
                            } else {
                                i = i5;
                            }
                        } catch (Exception e3) {
                            e = e3;
                            str = strD;
                        }
                    }
                } else {
                    i = i3;
                }
                i3 = i + 1;
                p44Var2 = p44Var;
            }
            return arrayList;
        } catch (Exception e4) {
            throw new q44("Failed to query underlying media codecs", e4);
        }
    }

    public static g06 g(p70 p70Var, ue2 ue2Var, boolean z, boolean z2) {
        List listA = p70Var.a(ue2Var.n, z, z2);
        String strC = c(ue2Var);
        List listA2 = strC == null ? g06.B : p70Var.a(strC, z, z2);
        b33 b33VarJ = e33.j();
        b33VarJ.e(listA);
        b33VarJ.e(listA2);
        return b33VarJ.g();
    }

    public static boolean h(MediaCodecInfo mediaCodecInfo, String str) {
        if (Build.VERSION.SDK_INT >= 29) {
            return jd2.w(mediaCodecInfo);
        }
        if (je4.k(str)) {
            return true;
        }
        String strQ = ml6.Q(mediaCodecInfo.getName());
        if (strQ.startsWith("arc.")) {
            return false;
        }
        if (strQ.startsWith("omx.google.") || strQ.startsWith("omx.ffmpeg.")) {
            return true;
        }
        if ((strQ.startsWith("omx.sec.") && strQ.contains(".sw.")) || strQ.equals("omx.qcom.video.decoder.hevcswvdec") || strQ.startsWith("c2.android.") || strQ.startsWith("c2.google.")) {
            return true;
        }
        return (strQ.startsWith("omx.") || strQ.startsWith("c2.")) ? false : true;
    }
}
