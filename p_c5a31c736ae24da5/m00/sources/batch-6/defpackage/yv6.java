package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class yv6 extends vv6 {
    public ue2 e;

    /* JADX WARN: Code duplicated, block: B:52:0x00d0 */
    /* JADX WARN: Code duplicated, block: B:54:0x00d4 */
    public static ArrayList q(String str) {
        byte[][] bArr;
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(str)) {
            return arrayList;
        }
        String str2 = sq7.a;
        gx gxVar = jx.e;
        jx gxVar2 = ((jx) gxVar).d;
        if (gxVar2 == null) {
            fx fxVarB = ((jx) gxVar).a.b();
            gxVar2 = fxVarB == ((jx) gxVar).a ? gxVar : new gx(fxVarB);
            ((jx) gxVar).d = gxVar2;
        }
        try {
            CharSequence charSequenceD = gxVar2.d(str);
            int length = (int) (((((long) gxVar2.a.d) * ((long) charSequenceD.length())) + 7) / 8);
            byte[] bArr2 = new byte[length];
            int iA = gxVar2.a(bArr2, charSequenceD);
            if (iA != length) {
                byte[] bArr3 = new byte[iA];
                System.arraycopy(bArr2, 0, bArr3, 0, iA);
                bArr2 = bArr3;
            }
            if (bArr2.length > 4) {
                int i = 0;
                while (true) {
                    byte[] bArr4 = mk0.a;
                    if (i >= 4) {
                        ArrayList arrayList2 = new ArrayList();
                        int i2 = 0;
                        do {
                            arrayList2.add(Integer.valueOf(i2));
                            i2 += 4;
                            int length2 = bArr2.length - 4;
                            while (true) {
                                if (i2 > length2) {
                                    i2 = -1;
                                    break;
                                }
                                if (bArr2.length - i2 > 4) {
                                    int i3 = 0;
                                    while (true) {
                                        byte[] bArr5 = mk0.a;
                                        if (i3 >= 4) {
                                            break;
                                        }
                                        if (bArr2[i2 + i3] != bArr5[i3]) {
                                            break;
                                        }
                                        i3++;
                                    }
                                } else {
                                    byte[] bArr6 = mk0.a;
                                }
                                i2++;
                            }
                        } while (i2 != -1);
                        byte[][] bArr7 = new byte[arrayList2.size()][];
                        int i4 = 0;
                        while (i4 < arrayList2.size()) {
                            int iIntValue = ((Integer) arrayList2.get(i4)).intValue();
                            int iIntValue2 = (i4 < arrayList2.size() + (-1) ? ((Integer) arrayList2.get(i4 + 1)).intValue() : bArr2.length) - iIntValue;
                            byte[] bArr8 = new byte[iIntValue2];
                            System.arraycopy(bArr2, iIntValue, bArr8, 0, iIntValue2);
                            bArr7[i4] = bArr8;
                            i4++;
                        }
                        bArr = bArr7;
                        break;
                    }
                    if (bArr2[i] == bArr4[i]) {
                        i++;
                    }
                }
                if (bArr == null) {
                    arrayList.add(bArr2);
                    return arrayList;
                }
                Collections.addAll(arrayList, bArr);
                return arrayList;
            }
            byte[] bArr9 = mk0.a;
            bArr = null;
            if (bArr == null) {
                arrayList.add(bArr2);
                return arrayList;
            }
            Collections.addAll(arrayList, bArr);
            return arrayList;
        } catch (ix e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final Object c() {
        return this.e;
    }

    public final void k(XmlPullParser xmlPullParser) throws wv6 {
        String str;
        te2 te2Var = new te2();
        String attributeValue = xmlPullParser.getAttributeValue(null, "FourCC");
        if (attributeValue == null) {
            throw new wv6("FourCC");
        }
        if (attributeValue.equalsIgnoreCase("H264") || attributeValue.equalsIgnoreCase("X264") || attributeValue.equalsIgnoreCase("AVC1") || attributeValue.equalsIgnoreCase("DAVC")) {
            str = "video/avc";
        } else if (attributeValue.equalsIgnoreCase("AAC") || attributeValue.equalsIgnoreCase("AACL") || attributeValue.equalsIgnoreCase("AACH") || attributeValue.equalsIgnoreCase("AACP")) {
            str = "audio/mp4a-latm";
        } else if (attributeValue.equalsIgnoreCase("TTML") || attributeValue.equalsIgnoreCase("DFXP")) {
            str = "application/ttml+xml";
        } else if (attributeValue.equalsIgnoreCase("ac-3") || attributeValue.equalsIgnoreCase("dac3")) {
            str = "audio/ac3";
        } else if (attributeValue.equalsIgnoreCase("ec-3") || attributeValue.equalsIgnoreCase("dec3")) {
            str = "audio/eac3";
        } else if (attributeValue.equalsIgnoreCase("dtsc")) {
            str = "audio/vnd.dts";
        } else if (attributeValue.equalsIgnoreCase("dtsh") || attributeValue.equalsIgnoreCase("dtsl")) {
            str = "audio/vnd.dts.hd";
        } else if (attributeValue.equalsIgnoreCase("dtse")) {
            str = "audio/vnd.dts.hd;profile=lbr";
        } else {
            str = attributeValue.equalsIgnoreCase("opus") ? "audio/opus" : null;
        }
        int iIntValue = ((Integer) d("Type")).intValue();
        if (iIntValue == 2) {
            ArrayList arrayListQ = q(xmlPullParser.getAttributeValue(null, "CodecPrivateData"));
            te2Var.l = je4.p("video/mp4");
            te2Var.t = vv6.j(xmlPullParser, "MaxWidth");
            te2Var.u = vv6.j(xmlPullParser, "MaxHeight");
            te2Var.p = arrayListQ;
        } else {
            int i = 0;
            if (iIntValue == 1) {
                if (str == null) {
                    str = "audio/mp4a-latm";
                }
                int iJ = vv6.j(xmlPullParser, "Channels");
                int iJ2 = vv6.j(xmlPullParser, "SamplingRate");
                ArrayList arrayListQ2 = q(xmlPullParser.getAttributeValue(null, "CodecPrivateData"));
                boolean zIsEmpty = arrayListQ2.isEmpty();
                List listSingletonList = arrayListQ2;
                if (zIsEmpty) {
                    listSingletonList = arrayListQ2;
                    if ("audio/mp4a-latm".equals(str)) {
                        int i2 = -1;
                        int i3 = 0;
                        while (true) {
                            int[] iArr = q40.a;
                            if (i3 >= 13) {
                                break;
                            }
                            if (iJ2 == iArr[i3]) {
                                i2 = i3;
                            }
                            i3++;
                        }
                        int i4 = -1;
                        while (true) {
                            int[] iArr2 = q40.b;
                            if (i >= 16) {
                                break;
                            }
                            if (iJ == iArr2[i]) {
                                i4 = i;
                            }
                            i++;
                        }
                        if (iJ2 == -1 || i4 == -1) {
                            p70.s(bv0.f("Invalid sample rate or number of channels: ", iJ2, iJ, ", "));
                            return;
                        }
                        listSingletonList = Collections.singletonList(q40.f(2, i2, i4));
                    }
                }
                te2Var.l = je4.p("audio/mp4");
                te2Var.E = iJ;
                te2Var.F = iJ2;
                te2Var.p = listSingletonList;
            } else if (iIntValue == 3) {
                String str2 = (String) d("Subtype");
                if (str2 != null) {
                    if (str2.equals("CAPT")) {
                        i = 64;
                    } else if (str2.equals("DESC")) {
                        i = 1024;
                    }
                }
                te2Var.l = je4.p("application/mp4");
                te2Var.f = i;
            } else {
                te2Var.l = je4.p("application/mp4");
            }
        }
        te2Var.a = xmlPullParser.getAttributeValue(null, "Index");
        te2Var.b = (String) d("Name");
        te2Var.m = je4.p(str);
        te2Var.h = vv6.j(xmlPullParser, "Bitrate");
        te2Var.d = (String) d("Language");
        this.e = new ue2(te2Var);
    }
}
