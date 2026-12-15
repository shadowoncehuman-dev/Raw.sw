package defpackage;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import android.util.Xml;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xml.sax.helpers.DefaultHandler;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import org.xmlpull.v1.XmlSerializer;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class q11 extends DefaultHandler implements c15 {
    public final XmlPullParserFactory x;
    public static final Pattern y = Pattern.compile("(\\d+)(?:/(\\d+))?");
    public static final Pattern z = Pattern.compile("CC([1-4])=.*");
    public static final Pattern A = Pattern.compile("([1-9]|[1-5][0-9]|6[0-3])=.*");
    public static final int[] B = {2, 1, 2, 2, 2, 2, 1, 2, 2, 1, 1, 1, 1, 2, 1, 1, 2, 2, 2};
    public static final int[] C = {-1, 1, 2, 3, 4, 5, 6, 8, 2, 3, 4, 7, 8, 24, 8, 12, 10, 12, 14, 12, 14};

    public q11() {
        try {
            this.x = XmlPullParserFactory.newInstance();
        } catch (XmlPullParserException e) {
            a66.h("Couldn't create XmlPullParserFactory instance", e);
            throw null;
        }
    }

    public static long a(ArrayList arrayList, long j, long j2, int i, long j3) {
        int i2;
        if (i >= 0) {
            i2 = i + 1;
        } else {
            String str = sq7.a;
            i2 = (int) ((((j3 - j) + j2) - 1) / j2);
        }
        for (int i3 = 0; i3 < i2; i3++) {
            arrayList.add(new mi6(j, j2));
            j += j2;
        }
        return j;
    }

    public static void b(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        if (xmlPullParser.getEventType() == 2) {
            int i = 1;
            while (i != 0) {
                xmlPullParser.next();
                if (xmlPullParser.getEventType() == 2) {
                    i++;
                } else if (xmlPullParser.getEventType() == 3) {
                    i--;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0093 */
    /* JADX WARN: Code duplicated, block: B:60:0x00b3 */
    public static int c(XmlPullParser xmlPullParser, String str) throws XmlPullParserException, IOException {
        int iBitCount;
        String attributeValue = xmlPullParser.getAttributeValue(null, "schemeIdUri");
        if (attributeValue == null) {
            attributeValue = null;
        }
        attributeValue.getClass();
        int i = 5;
        byte b = 4;
        int i2 = 0;
        int i3 = -1;
        switch (attributeValue) {
            case "urn:dts:dash:audio_channel_configuration:2012":
            case "tag:dts.com,2014:dash:audio_channel_configuration:2012":
                String attributeValue2 = xmlPullParser.getAttributeValue(null, "value");
                iBitCount = attributeValue2 == null ? -1 : Integer.parseInt(attributeValue2);
                if (iBitCount > 0 && iBitCount < 33) {
                    i3 = iBitCount;
                    break;
                }
                break;
            case "tag:dolby.com,2015:dash:audio_channel_configuration:2015":
                String attributeValue3 = xmlPullParser.getAttributeValue(null, "value");
                if (attributeValue3 != null && attributeValue3.length() == 6) {
                    int i4 = Integer.parseInt(attributeValue3, 16);
                    if ((8388608 & i4) == 0) {
                        iBitCount = 0;
                        while (true) {
                            int[] iArr = B;
                            if (i2 < iArr.length) {
                                iBitCount += ((i4 >> i2) & 1) * iArr[i2];
                                i2++;
                            } else if (iBitCount != 0) {
                                i3 = iBitCount;
                            }
                        }
                    } else {
                        String[] strArrZ = sq7.Z(str);
                        if (strArrZ.length != 0) {
                            List listY = qi2.O('.').Y(ml6.Q(strArrZ[0].trim()));
                            if (listY.size() == 4 && ((String) listY.get(0)).equals("ac-4")) {
                                String str2 = (String) listY.get(3);
                                str2.getClass();
                                if (str2.equals("03")) {
                                    i3 = 18;
                                } else if (str2.equals("04")) {
                                    i3 = 21;
                                }
                            }
                        }
                    }
                    break;
                }
                break;
            case "urn:mpeg:dash:23003:3:audio_channel_configuration:2011":
                String attributeValue4 = xmlPullParser.getAttributeValue(null, "value");
                if (attributeValue4 != null) {
                    i3 = Integer.parseInt(attributeValue4);
                    break;
                }
                break;
            case "tag:dolby.com,2014:dash:audio_channel_configuration:2011":
            case "urn:dolby:dash:audio_channel_configuration:2011":
                String attributeValue5 = xmlPullParser.getAttributeValue(null, "value");
                if (attributeValue5 != null) {
                    String strQ = ml6.Q(attributeValue5);
                    strQ.getClass();
                    switch (strQ.hashCode()) {
                        case 1596796:
                            b = !strQ.equals("4000") ? (byte) -1 : (byte) 0;
                            break;
                        case 2937391:
                            b = !strQ.equals("a000") ? (byte) -1 : (byte) 1;
                            break;
                        case 3094034:
                            b = !strQ.equals("f800") ? (byte) -1 : (byte) 2;
                            break;
                        case 3094035:
                            b = !strQ.equals("f801") ? (byte) -1 : (byte) 3;
                            break;
                        case 3133436:
                            if (!strQ.equals("fa01")) {
                                b = -1;
                            }
                            break;
                        default:
                            b = -1;
                            break;
                    }
                    switch (b) {
                        case 0:
                            i = 1;
                            break;
                        case 1:
                            i = 2;
                            break;
                        case 2:
                            break;
                        case 3:
                            i = 6;
                            break;
                        case 4:
                            i = 8;
                            break;
                        default:
                            i = -1;
                            break;
                    }
                } else {
                    i = -1;
                }
                i3 = i;
                break;
            case "urn:mpeg:mpegB:cicp:ChannelConfiguration":
                String attributeValue6 = xmlPullParser.getAttributeValue(null, "value");
                int i5 = attributeValue6 == null ? -1 : Integer.parseInt(attributeValue6);
                if (i5 >= 0) {
                    int[] iArr2 = C;
                    if (i5 < iArr2.length) {
                        i3 = iArr2[i5];
                    }
                    break;
                }
                break;
            case "tag:dts.com,2018:uhd:audio_channel_configuration":
                String attributeValue7 = xmlPullParser.getAttributeValue(null, "value");
                if (attributeValue7 != null && (iBitCount = Integer.bitCount(Integer.parseInt(attributeValue7, 16))) != 0) {
                    i3 = iBitCount;
                    break;
                }
                break;
        }
        do {
            xmlPullParser.next();
        } while (!pb6.F(xmlPullParser, "AudioChannelConfiguration"));
        return i3;
    }

    public static long d(XmlPullParser xmlPullParser, long j) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "availabilityTimeOffset");
        if (attributeValue == null) {
            return j;
        }
        if ("INF".equals(attributeValue)) {
            return Long.MAX_VALUE;
        }
        return (long) (Float.parseFloat(attributeValue) * 1000000.0f);
    }

    public static ArrayList e(XmlPullParser xmlPullParser, ArrayList arrayList, boolean z2) throws XmlPullParserException, IOException {
        String attributeValue = xmlPullParser.getAttributeValue(null, "dvb:priority");
        int i = attributeValue != null ? Integer.parseInt(attributeValue) : z2 ? 1 : Integer.MIN_VALUE;
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "dvb:weight");
        int i2 = attributeValue2 != null ? Integer.parseInt(attributeValue2) : 1;
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "serviceLocation");
        String text = "";
        do {
            xmlPullParser.next();
            if (xmlPullParser.getEventType() == 4) {
                text = xmlPullParser.getText();
            } else {
                b(xmlPullParser);
            }
        } while (!pb6.F(xmlPullParser, "BaseURL"));
        if (text != null && eo7.p(text)[0] != -1) {
            if (attributeValue3 == null) {
                attributeValue3 = text;
            }
            return e74.y(new bz[]{new bz(text, i, i2, attributeValue3)});
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            bz bzVar = (bz) arrayList.get(i3);
            String strN = eo7.N(bzVar.a, text);
            String str = attributeValue3 == null ? strN : attributeValue3;
            if (z2) {
                i = bzVar.c;
                i2 = bzVar.d;
                str = bzVar.b;
            }
            arrayList2.add(new bz(strN, i, i2, str));
        }
        return arrayList2;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00c1 */
    /* JADX WARN: Code duplicated, block: B:81:0x013d */
    /* JADX WARN: Code duplicated, block: B:82:0x013f */
    /* JADX WARN: Code duplicated, block: B:89:0x0162 */
    public static Pair f(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        String attributeValue;
        UUID uuid;
        String attributeValue2;
        String text = null;
        byte[] bArrC = null;
        UUID uuid2 = null;
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "schemeIdUri");
        if (attributeValue3 != null) {
            String strQ = ml6.Q(attributeValue3);
            strQ.getClass();
            switch (strQ) {
                case "urn:uuid:e2719d58-a985-b3c9-781a-b030af78d30e":
                    uuid2 = a90.c;
                    attributeValue = null;
                    break;
                case "urn:uuid:9a04f079-9840-4286-ab92-e65be0885f95":
                    uuid2 = a90.e;
                    attributeValue = null;
                    break;
                case "urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed":
                    uuid2 = a90.d;
                    attributeValue = null;
                    break;
                case "urn:mpeg:dash:mp4protection:2011":
                    attributeValue = xmlPullParser.getAttributeValue(null, "value");
                    int attributeCount = xmlPullParser.getAttributeCount();
                    int i = 0;
                    while (true) {
                        if (i >= attributeCount) {
                            attributeValue2 = null;
                        } else {
                            String attributeName = xmlPullParser.getAttributeName(i);
                            int iIndexOf = attributeName.indexOf(58);
                            if (iIndexOf != -1) {
                                attributeName = attributeName.substring(iIndexOf + 1);
                            }
                            if (attributeName.equals("default_KID")) {
                                attributeValue2 = xmlPullParser.getAttributeValue(i);
                            } else {
                                i++;
                            }
                        }
                    }
                    if (!TextUtils.isEmpty(attributeValue2) && !"00000000-0000-0000-0000-000000000000".equals(attributeValue2)) {
                        String[] strArrSplit = attributeValue2.split("\\s+");
                        UUID[] uuidArr = new UUID[strArrSplit.length];
                        for (int i2 = 0; i2 < strArrSplit.length; i2++) {
                            uuidArr[i2] = UUID.fromString(strArrSplit[i2]);
                        }
                        uuid2 = a90.b;
                        bArrC = bj2.c(uuid2, uuidArr, null);
                        break;
                    } else {
                        q40.I("MpdParser", "Ignoring <ContentProtection> with schemeIdUri=\"urn:mpeg:dash:mp4protection:2011\" (ClearKey) due to missing required default_KID attribute.");
                        break;
                    }
                    break;
                default:
                    attributeValue = null;
                    break;
            }
        } else {
            attributeValue = null;
        }
        do {
            xmlPullParser.next();
            if ((pb6.G(xmlPullParser, "clearkey:Laurl") || pb6.G(xmlPullParser, "dashif:Laurl")) && xmlPullParser.next() == 4) {
                text = xmlPullParser.getText();
            } else if (pb6.G(xmlPullParser, "ms:laurl")) {
                text = xmlPullParser.getAttributeValue(null, "licenseUrl");
            } else if (bArrC == null && xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                int iIndexOf2 = name.indexOf(58);
                if (iIndexOf2 != -1) {
                    name = name.substring(iIndexOf2 + 1);
                }
                if (name.equals("pssh") && xmlPullParser.next() == 4) {
                    byte[] bArrDecode = Base64.decode(xmlPullParser.getText(), 0);
                    mr8 mr8VarO = bj2.o(bArrDecode);
                    UUID uuid3 = mr8VarO == null ? null : (UUID) mr8VarO.b;
                    if (uuid3 == null) {
                        q40.I("MpdParser", "Skipping malformed cenc:pssh data");
                        uuid2 = uuid3;
                        bArrC = null;
                    } else {
                        UUID uuid4 = uuid3;
                        bArrC = bArrDecode;
                        uuid2 = uuid4;
                    }
                } else if (bArrC == null) {
                    uuid = a90.e;
                    if (!uuid.equals(uuid2)) {
                        b(xmlPullParser);
                    } else {
                        b(xmlPullParser);
                    }
                } else {
                    b(xmlPullParser);
                }
            } else if (bArrC == null) {
                uuid = a90.e;
                if (!uuid.equals(uuid2) && pb6.G(xmlPullParser, "mspr:pro") && xmlPullParser.next() == 4) {
                    bArrC = bj2.c(uuid, null, Base64.decode(xmlPullParser.getText(), 0));
                } else {
                    b(xmlPullParser);
                }
            } else {
                b(xmlPullParser);
            }
        } while (!pb6.F(xmlPullParser, "ContentProtection"));
        return Pair.create(attributeValue, uuid2 != null ? new qm1(uuid2, text, "video/mp4", bArrC) : null);
    }

    public static int g(XmlPullParser xmlPullParser) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "contentType");
        if (TextUtils.isEmpty(attributeValue)) {
            return -1;
        }
        if ("audio".equals(attributeValue)) {
            return 1;
        }
        if ("video".equals(attributeValue)) {
            return 2;
        }
        if ("text".equals(attributeValue)) {
            return 3;
        }
        return "image".equals(attributeValue) ? 4 : -1;
    }

    public static je1 h(XmlPullParser xmlPullParser, String str) throws XmlPullParserException, IOException {
        String attributeValue = xmlPullParser.getAttributeValue(null, "schemeIdUri");
        if (attributeValue == null) {
            attributeValue = "";
        }
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "value");
        if (attributeValue2 == null) {
            attributeValue2 = null;
        }
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "id");
        String str2 = attributeValue3 != null ? attributeValue3 : null;
        do {
            xmlPullParser.next();
        } while (!pb6.F(xmlPullParser, str));
        return new je1(attributeValue, attributeValue2, str2);
    }

    public static long i(XmlPullParser xmlPullParser, String str, long j) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        if (attributeValue == null) {
            return j;
        }
        Matcher matcher = sq7.e.matcher(attributeValue);
        if (!matcher.matches()) {
            return (long) (Double.parseDouble(attributeValue) * 3600.0d * 1000.0d);
        }
        boolean zIsEmpty = TextUtils.isEmpty(matcher.group(1));
        String strGroup = matcher.group(3);
        double d = strGroup != null ? Double.parseDouble(strGroup) * 3.1556908E7d : 0.0d;
        String strGroup2 = matcher.group(5);
        double d2 = d + (strGroup2 != null ? Double.parseDouble(strGroup2) * 2629739.0d : 0.0d);
        String strGroup3 = matcher.group(7);
        double d3 = d2 + (strGroup3 != null ? Double.parseDouble(strGroup3) * 86400.0d : 0.0d);
        String strGroup4 = matcher.group(10);
        double d4 = d3 + (strGroup4 != null ? Double.parseDouble(strGroup4) * 3600.0d : 0.0d);
        String strGroup5 = matcher.group(12);
        double d5 = d4 + (strGroup5 != null ? Double.parseDouble(strGroup5) * 60.0d : 0.0d);
        String strGroup6 = matcher.group(14);
        long j2 = (long) ((d5 + (strGroup6 != null ? Double.parseDouble(strGroup6) : 0.0d)) * 1000.0d);
        return !zIsEmpty ? -j2 : j2;
    }

    public static float j(XmlPullParser xmlPullParser, float f) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "frameRate");
        if (attributeValue != null) {
            Matcher matcher = y.matcher(attributeValue);
            if (matcher.matches()) {
                int i = Integer.parseInt(matcher.group(1));
                String strGroup = matcher.group(2);
                return !TextUtils.isEmpty(strGroup) ? i / Integer.parseInt(strGroup) : i;
            }
        }
        return f;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:337:0x098c */
    /* JADX WARN: Code duplicated, block: B:338:0x098e */
    /* JADX WARN: Code duplicated, block: B:339:0x0991 */
    /* JADX WARN: Code duplicated, block: B:344:0x09a2 */
    /* JADX WARN: Code duplicated, block: B:346:0x09b8 */
    /* JADX WARN: Code duplicated, block: B:348:0x09bc */
    /* JADX WARN: Code duplicated, block: B:360:0x09e6 */
    /* JADX WARN: Code duplicated, block: B:362:0x09f6 */
    /* JADX WARN: Code duplicated, block: B:367:0x0a0b */
    /* JADX WARN: Code duplicated, block: B:369:0x0a25 */
    /* JADX WARN: Code duplicated, block: B:371:0x0a2d */
    /* JADX WARN: Code duplicated, block: B:373:0x0a37 */
    /* JADX WARN: Code duplicated, block: B:374:0x0a39 */
    /* JADX WARN: Code duplicated, block: B:375:0x0a3c */
    /* JADX WARN: Code duplicated, block: B:377:0x0a43 */
    /* JADX WARN: Code duplicated, block: B:378:0x0a45 */
    /* JADX WARN: Code duplicated, block: B:381:0x0a4e */
    /* JADX WARN: Code duplicated, block: B:382:0x0a50 */
    /* JADX WARN: Code duplicated, block: B:385:0x0a59 */
    /* JADX WARN: Code duplicated, block: B:386:0x0a5b */
    /* JADX WARN: Code duplicated, block: B:389:0x0a64 */
    /* JADX WARN: Code duplicated, block: B:390:0x0a66 */
    /* JADX WARN: Code duplicated, block: B:393:0x0a6f */
    /* JADX WARN: Code duplicated, block: B:394:0x0a72 */
    /* JADX WARN: Code duplicated, block: B:397:0x0a7b */
    /* JADX WARN: Code duplicated, block: B:400:0x0a81 */
    /* JADX WARN: Code duplicated, block: B:401:0x0a84 */
    /* JADX WARN: Code duplicated, block: B:402:0x0a87 */
    /* JADX WARN: Code duplicated, block: B:403:0x0a89 */
    /* JADX WARN: Code duplicated, block: B:404:0x0a8c */
    /* JADX WARN: Code duplicated, block: B:405:0x0a8f */
    /* JADX WARN: Code duplicated, block: B:410:0x0ab3 */
    /* JADX WARN: Code duplicated, block: B:425:0x0b27 */
    /* JADX WARN: Code duplicated, block: B:426:0x0b30 */
    /* JADX WARN: Code duplicated, block: B:429:0x0b35 */
    /* JADX WARN: Code duplicated, block: B:430:0x0b3e */
    /* JADX WARN: Code duplicated, block: B:433:0x0b47 */
    /* JADX WARN: Code duplicated, block: B:434:0x0b55 */
    /* JADX WARN: Code duplicated, block: B:436:0x0b5f */
    /* JADX WARN: Code duplicated, block: B:437:0x0b67 */
    /* JADX WARN: Code duplicated, block: B:439:0x0b6d */
    /* JADX WARN: Code duplicated, block: B:441:0x0b77 */
    /* JADX WARN: Code duplicated, block: B:444:0x0b7f */
    /* JADX WARN: Code duplicated, block: B:452:0x0bb8 */
    /* JADX WARN: Code duplicated, block: B:454:0x0bc0 */
    /* JADX WARN: Code duplicated, block: B:457:0x0bc8 */
    /* JADX WARN: Code duplicated, block: B:465:0x0bfe */
    /* JADX WARN: Code duplicated, block: B:467:0x0c02 */
    /* JADX WARN: Code duplicated, block: B:469:0x0c08 */
    /* JADX WARN: Code duplicated, block: B:472:0x0c13 */
    /* JADX WARN: Code duplicated, block: B:473:0x0c16 */
    /* JADX WARN: Code duplicated, block: B:476:0x0c2f */
    /* JADX WARN: Code duplicated, block: B:478:0x0c36 */
    /* JADX WARN: Code duplicated, block: B:482:0x0c4e */
    /* JADX WARN: Code duplicated, block: B:484:0x0c52 */
    /* JADX WARN: Code duplicated, block: B:485:0x0c54 */
    /* JADX WARN: Code duplicated, block: B:486:0x0c56 */
    /* JADX WARN: Code duplicated, block: B:523:0x0e2e */
    /* JADX WARN: Code duplicated, block: B:528:0x0e49 */
    /* JADX WARN: Code duplicated, block: B:531:0x0e55 */
    /* JADX WARN: Code duplicated, block: B:534:0x0e68 */
    /* JADX WARN: Code duplicated, block: B:537:0x0e70 */
    /* JADX WARN: Code duplicated, block: B:546:0x0e99 */
    /* JADX WARN: Code duplicated, block: B:549:0x0ea1 */
    /* JADX WARN: Code duplicated, block: B:554:0x0ec8 */
    /* JADX WARN: Code duplicated, block: B:558:0x0edb */
    /* JADX WARN: Code duplicated, block: B:561:0x0ee6 */
    /* JADX WARN: Code duplicated, block: B:564:0x0eee */
    /* JADX WARN: Code duplicated, block: B:575:0x0f17 */
    /* JADX WARN: Code duplicated, block: B:578:0x0f35 */
    /* JADX WARN: Code duplicated, block: B:580:0x0f4b */
    /* JADX WARN: Code duplicated, block: B:582:0x0f59 */
    /* JADX WARN: Code duplicated, block: B:587:0x0fa3 */
    /* JADX WARN: Code duplicated, block: B:699:0x1353 */
    /* JADX WARN: Code duplicated, block: B:701:0x1357 */
    /* JADX WARN: Code duplicated, block: B:703:0x135b */
    /* JADX WARN: Code duplicated, block: B:705:0x135e */
    /* JADX WARN: Code duplicated, block: B:709:0x136c */
    /* JADX WARN: Code duplicated, block: B:711:0x137c */
    /* JADX WARN: Code duplicated, block: B:713:0x1383 */
    /* JADX WARN: Code duplicated, block: B:715:0x0ae1 */
    /* JADX WARN: Code duplicated, block: B:719:0x0f72 */
    /* JADX WARN: Code duplicated, block: B:721:0x134f */
    /* JADX WARN: Code duplicated, block: B:725:0x0e1d */
    /* JADX WARN: Code duplicated, block: B:727:0x0e8f */
    /* JADX WARN: Code duplicated, block: B:734:0x0f0c */
    /* JADX WARN: Code duplicated, block: B:750:0x09d2 */
    /* JADX WARN: Code duplicated, block: B:753:0x09fd */
    /* JADX WARN: Code duplicated, block: B:758:0x0aff */
    /* JADX WARN: Code duplicated, block: B:761:0x0afa */
    /* JADX WARN: Code duplicated, block: B:763:0x0bfe */
    /* JADX WARN: Code duplicated, block: B:767:0x0bfe */
    /* JADX WARN: Multi-variable type inference failed */
    public static o11 k(XmlPullParser xmlPullParser, Uri uri) throws XmlPullParserException, IOException {
        int i;
        boolean z2;
        int i2;
        int i3;
        long j;
        long j2;
        String str;
        String str2;
        ArrayList arrayList;
        long j3;
        String str3;
        long j4;
        long j5;
        String str4;
        long j6;
        ByteArrayOutputStream byteArrayOutputStream;
        String str5;
        String str6;
        ByteArrayOutputStream byteArrayOutputStream2;
        long j7;
        String str7;
        String str8;
        String str9;
        String str10;
        long j8;
        String str11;
        ArrayList arrayList2;
        ArrayList arrayList3;
        long j9;
        String str12;
        int i4;
        long j10;
        long j11;
        long j12;
        ArrayList arrayList4;
        oi6 oi6VarQ;
        String str13;
        String strE;
        String str14;
        ArrayList arrayList5;
        String str15;
        int i5;
        int i6;
        ArrayList arrayList6;
        int i7;
        int iM;
        int i8;
        int i9;
        ArrayList arrayList7;
        int i10;
        ArrayList arrayList8;
        Pair pairCreate;
        te2 te2Var;
        int iIntValue;
        int iIntValue2;
        int i11;
        int i12;
        int i13;
        String str16;
        int i14;
        int i15;
        String str17;
        oi6 ni6Var;
        ArrayList arrayList9;
        int i16;
        int i17;
        boolean z3;
        je1 je1Var;
        String str18;
        String[] strArrSplit;
        je1 je1Var2;
        int i18;
        String str19;
        String str20;
        int i19;
        int iM2;
        je1 je1Var3;
        je1 je1Var4;
        String str21;
        int i20;
        String str22;
        ArrayList arrayList10;
        int i21;
        ArrayList arrayList11;
        te2 te2VarA;
        String str23;
        String str24;
        ArrayList arrayList12;
        long j13;
        String str25;
        ArrayList arrayList13;
        ue2 ue2Var;
        e33 e33Var;
        oi6 oi6Var;
        ArrayList arrayList14;
        ArrayList arrayList15;
        g26 e26Var;
        int i22;
        String str26;
        int i23;
        qm1 qm1Var;
        int size;
        qm1 qm1Var2;
        int i24;
        qm1 qm1Var3;
        qm1 qm1Var4;
        long j14;
        int i25 = 0;
        String[] strArrSplit2 = new String[0];
        String str27 = null;
        String attributeValue = xmlPullParser.getAttributeValue(null, "profiles");
        if (attributeValue != null) {
            strArrSplit2 = attributeValue.split(",");
        }
        int length = strArrSplit2.length;
        int i26 = 0;
        while (true) {
            i = 1;
            if (i26 >= length) {
                z2 = false;
                break;
            }
            if (strArrSplit2[i26].startsWith("urn:dvb:dash:profile:dvb-dash:")) {
                z2 = true;
                break;
            }
            i26++;
        }
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "availabilityStartTime");
        long j15 = -9223372036854775807L;
        long jR = attributeValue2 == null ? -9223372036854775807L : sq7.R(attributeValue2);
        long jI = i(xmlPullParser, "mediaPresentationDuration", -9223372036854775807L);
        long jI2 = i(xmlPullParser, "minBufferTime", -9223372036854775807L);
        boolean zEquals = "dynamic".equals(xmlPullParser.getAttributeValue(null, "type"));
        long jI3 = zEquals ? i(xmlPullParser, "minimumUpdatePeriod", -9223372036854775807L) : -9223372036854775807L;
        long jI4 = zEquals ? i(xmlPullParser, "timeShiftBufferDepth", -9223372036854775807L) : -9223372036854775807L;
        long jI5 = zEquals ? i(xmlPullParser, "suggestedPresentationDelay", -9223372036854775807L) : -9223372036854775807L;
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "publishTime");
        long jR2 = attributeValue3 == null ? -9223372036854775807L : sq7.R(attributeValue3);
        long jD = zEquals ? 0L : -9223372036854775807L;
        ArrayList arrayListY = e74.y(new bz[]{new bz(uri.toString(), z2 ? 1 : Integer.MIN_VALUE, 1, uri.toString())});
        ArrayList arrayList16 = new ArrayList();
        ArrayList arrayList17 = new ArrayList();
        long j16 = zEquals ? -9223372036854775807L : 0L;
        int i27 = 0;
        int i28 = 0;
        ec5 ec5Var = null;
        hi4 hi4Var = null;
        Uri uriO = null;
        s54 s54Var = null;
        while (true) {
            xmlPullParser.next();
            String str28 = "BaseURL";
            if (pb6.G(xmlPullParser, "BaseURL")) {
                if (i27 == 0) {
                    jD = d(xmlPullParser, jD);
                    i27 = i;
                }
                arrayList17.addAll(e(xmlPullParser, arrayListY, z2));
                arrayListY = arrayListY;
                arrayList17 = arrayList17;
                j16 = j16;
                i2 = i25;
                i3 = i;
            } else {
                i2 = i25;
                i3 = i;
                String str29 = "lang";
                if (pb6.G(xmlPullParser, "ProgramInformation")) {
                    String attributeValue4 = xmlPullParser.getAttributeValue(str27, "moreInformationURL");
                    String str30 = attributeValue4 == null ? str27 : attributeValue4;
                    String attributeValue5 = xmlPullParser.getAttributeValue(str27, "lang");
                    String str31 = attributeValue5 == null ? str27 : attributeValue5;
                    String strNextText = str27;
                    String strNextText2 = strNextText;
                    String strNextText3 = strNextText2;
                    while (true) {
                        xmlPullParser.next();
                        long j17 = j15;
                        if (pb6.G(xmlPullParser, "Title")) {
                            strNextText = xmlPullParser.nextText();
                        } else if (pb6.G(xmlPullParser, "Source")) {
                            strNextText2 = xmlPullParser.nextText();
                        } else if (pb6.G(xmlPullParser, "Copyright")) {
                            strNextText3 = xmlPullParser.nextText();
                        } else {
                            b(xmlPullParser);
                        }
                        String str32 = strNextText;
                        String str33 = strNextText2;
                        String str34 = strNextText3;
                        if (pb6.F(xmlPullParser, "ProgramInformation")) {
                            arrayListY = arrayListY;
                            ec5Var = new ec5(str32, str33, str34, str30, str31);
                            j15 = j17;
                            j = jI4;
                        } else {
                            strNextText = str32;
                            strNextText2 = str33;
                            strNextText3 = str34;
                            j15 = j17;
                        }
                    }
                } else {
                    long j18 = j15;
                    if (pb6.G(xmlPullParser, "UTCTiming")) {
                        hi4Var = new hi4(xmlPullParser.getAttributeValue(str27, "schemeIdUri"), xmlPullParser.getAttributeValue(str27, "value"));
                    } else {
                        if (pb6.G(xmlPullParser, "Location")) {
                            uriO = eo7.O(uri.toString(), xmlPullParser.nextText());
                        } else if (pb6.G(xmlPullParser, "ServiceDescription")) {
                            float f = -3.4028235E38f;
                            float f2 = -3.4028235E38f;
                            long j19 = j18;
                            long j20 = j19;
                            long j21 = j20;
                            while (true) {
                                xmlPullParser.next();
                                if (pb6.G(xmlPullParser, "Latency")) {
                                    arrayListY = arrayListY;
                                    String attributeValue6 = xmlPullParser.getAttributeValue(null, "target");
                                    j19 = attributeValue6 == null ? j18 : Long.parseLong(attributeValue6);
                                    String attributeValue7 = xmlPullParser.getAttributeValue(null, "min");
                                    j20 = attributeValue7 == null ? j18 : Long.parseLong(attributeValue7);
                                    String attributeValue8 = xmlPullParser.getAttributeValue(null, "max");
                                    j21 = attributeValue8 == null ? j18 : Long.parseLong(attributeValue8);
                                } else {
                                    arrayListY = arrayListY;
                                    if (pb6.G(xmlPullParser, "PlaybackRate")) {
                                        String attributeValue9 = xmlPullParser.getAttributeValue(null, "min");
                                        f = attributeValue9 == null ? -3.4028235E38f : Float.parseFloat(attributeValue9);
                                        String attributeValue10 = xmlPullParser.getAttributeValue(null, "max");
                                        f2 = attributeValue10 == null ? -3.4028235E38f : Float.parseFloat(attributeValue10);
                                    }
                                }
                                long j22 = j19;
                                long j23 = jD;
                                long j24 = j20;
                                long j25 = jI4;
                                long j26 = j21;
                                if (pb6.F(xmlPullParser, "ServiceDescription")) {
                                    s54 s54Var2 = new s54();
                                    s54Var2.a = j22;
                                    s54Var2.b = j24;
                                    s54Var2.c = j26;
                                    s54Var2.d = f;
                                    s54Var2.e = f2;
                                    s54Var = s54Var2;
                                    jD = j23;
                                    j = j25;
                                    j15 = j18;
                                } else {
                                    j21 = j26;
                                    jI4 = j25;
                                    arrayListY = arrayListY;
                                    j20 = j24;
                                    jD = j23;
                                    j19 = j22;
                                }
                            }
                        } else {
                            arrayListY = arrayListY;
                            long j27 = jD;
                            long j28 = jI4;
                            if (pb6.G(xmlPullParser, "Period") && i28 == 0) {
                                ArrayList arrayList18 = !arrayList17.isEmpty() ? arrayList17 : arrayListY;
                                String str35 = "id";
                                String attributeValue11 = xmlPullParser.getAttributeValue(null, "id");
                                long jI6 = i(xmlPullParser, "start", j16);
                                String str36 = "duration";
                                String str37 = "schemeIdUri";
                                long j29 = jR != j18 ? jR + jI6 : j18;
                                long jI7 = i(xmlPullParser, "duration", j18);
                                ArrayList arrayList19 = new ArrayList();
                                ArrayList arrayList20 = new ArrayList();
                                ArrayList arrayList21 = new ArrayList();
                                long j30 = j18;
                                String str38 = "value";
                                Object obj = "Period";
                                int i29 = i2;
                                long jD2 = j27;
                                oi6 oi6VarQ2 = null;
                                while (true) {
                                    xmlPullParser.next();
                                    if (pb6.G(xmlPullParser, str28)) {
                                        if (i29 == 0) {
                                            jD2 = d(xmlPullParser, jD2);
                                            i29 = i3;
                                        }
                                        arrayList21.addAll(e(xmlPullParser, arrayList18, z2));
                                        arrayList18 = arrayList18;
                                        str4 = str35;
                                        str28 = str28;
                                        str = str36;
                                        str3 = str37;
                                        z2 = z2;
                                        j2 = jD2;
                                        str2 = str29;
                                        j = j28;
                                        j4 = j29;
                                        arrayList19 = arrayList19;
                                        arrayList20 = arrayList20;
                                        j15 = -9223372036854775807L;
                                        arrayList = arrayList21;
                                        arrayList17 = arrayList17;
                                        j27 = j27;
                                        j5 = jI7;
                                        j3 = j16;
                                    } else {
                                        j2 = jD2;
                                        String str39 = "SegmentTemplate";
                                        if (pb6.G(xmlPullParser, "AdaptationSet")) {
                                            ArrayList arrayList22 = !arrayList21.isEmpty() ? arrayList21 : arrayList18;
                                            String attributeValue12 = xmlPullParser.getAttributeValue(null, str35);
                                            long j31 = attributeValue12 == null ? -1L : Long.parseLong(attributeValue12);
                                            int iG = g(xmlPullParser);
                                            String str40 = "AdaptationSet";
                                            String attributeValue13 = xmlPullParser.getAttributeValue(null, "mimeType");
                                            arrayList = arrayList21;
                                            arrayList17 = arrayList17;
                                            String attributeValue14 = xmlPullParser.getAttributeValue(null, "codecs");
                                            j3 = j16;
                                            String attributeValue15 = xmlPullParser.getAttributeValue(null, "scte214:supplementalCodecs");
                                            xmlPullParser.getAttributeValue(null, "scte214:supplementalProfiles");
                                            str = str36;
                                            String attributeValue16 = xmlPullParser.getAttributeValue(null, "width");
                                            int i30 = attributeValue16 == null ? -1 : Integer.parseInt(attributeValue16);
                                            String str41 = str37;
                                            String attributeValue17 = xmlPullParser.getAttributeValue(null, "height");
                                            int i31 = attributeValue17 == null ? -1 : Integer.parseInt(attributeValue17);
                                            float fJ = j(xmlPullParser, -1.0f);
                                            String str42 = "SegmentList";
                                            String str43 = "SegmentBase";
                                            String attributeValue18 = xmlPullParser.getAttributeValue(null, "audioSamplingRate");
                                            int i32 = attributeValue18 == null ? -1 : Integer.parseInt(attributeValue18);
                                            String attributeValue19 = xmlPullParser.getAttributeValue(null, str29);
                                            String str44 = "audioSamplingRate";
                                            String attributeValue20 = xmlPullParser.getAttributeValue(null, "label");
                                            ArrayList arrayList23 = new ArrayList();
                                            String str45 = attributeValue20;
                                            ArrayList arrayList24 = new ArrayList();
                                            ArrayList arrayList25 = arrayList23;
                                            ArrayList arrayList26 = new ArrayList();
                                            ArrayList arrayList27 = new ArrayList();
                                            float f3 = fJ;
                                            ArrayList arrayList28 = new ArrayList();
                                            String str46 = "height";
                                            ArrayList arrayList29 = new ArrayList();
                                            String str47 = "width";
                                            ArrayList arrayList30 = new ArrayList();
                                            String str48 = "scte214:supplementalProfiles";
                                            ArrayList arrayList31 = new ArrayList();
                                            ArrayList arrayList32 = new ArrayList();
                                            String str49 = str35;
                                            String str50 = "mimeType";
                                            String str51 = "codecs";
                                            int i33 = i2;
                                            oi6 oi6VarQ3 = oi6VarQ2;
                                            long j32 = j30;
                                            long jD3 = j2;
                                            String str52 = attributeValue19;
                                            int iC = -1;
                                            String str53 = "scte214:supplementalCodecs";
                                            int i34 = iG;
                                            String str54 = null;
                                            while (true) {
                                                xmlPullParser.next();
                                                if (pb6.G(xmlPullParser, str28)) {
                                                    if (i33 == 0) {
                                                        jD3 = d(xmlPullParser, jD3);
                                                        i33 = i3;
                                                    }
                                                    j7 = jD3;
                                                    arrayList32.addAll(e(xmlPullParser, arrayList22, z2));
                                                } else {
                                                    j7 = jD3;
                                                    if (pb6.G(xmlPullParser, "ContentProtection")) {
                                                        Pair pairF = f(xmlPullParser);
                                                        Object obj2 = pairF.first;
                                                        if (obj2 != null) {
                                                            str54 = (String) obj2;
                                                        }
                                                        Object obj3 = pairF.second;
                                                        if (obj3 != null) {
                                                            arrayList24.add((qm1) obj3);
                                                        }
                                                    } else if (pb6.G(xmlPullParser, "ContentComponent")) {
                                                        String attributeValue21 = xmlPullParser.getAttributeValue(null, str29);
                                                        if (str52 == null) {
                                                            str52 = attributeValue21;
                                                        } else if (attributeValue21 != null) {
                                                            t78.s(str52.equals(attributeValue21));
                                                        }
                                                        int iG2 = g(xmlPullParser);
                                                        if (i34 == -1) {
                                                            i34 = iG2;
                                                        } else if (iG2 != -1) {
                                                            t78.s(i34 == iG2 ? i3 : i2);
                                                        }
                                                        arrayList29 = arrayList29;
                                                        str52 = str52;
                                                        i4 = i34;
                                                        arrayList32 = arrayList32;
                                                        str12 = str29;
                                                        str39 = str39;
                                                        str8 = str53;
                                                        str9 = str51;
                                                        str10 = str50;
                                                        j8 = jI7;
                                                        str11 = attributeValue14;
                                                        arrayList2 = arrayList28;
                                                        j = j28;
                                                        arrayList17 = arrayList17;
                                                        arrayList3 = arrayList26;
                                                        j27 = j27;
                                                        j3 = j3;
                                                    } else {
                                                        if (pb6.G(xmlPullParser, "Role")) {
                                                            arrayList28.add(h(xmlPullParser, "Role"));
                                                        } else {
                                                            String str55 = "AudioChannelConfiguration";
                                                            if (pb6.G(xmlPullParser, "AudioChannelConfiguration")) {
                                                                iC = c(xmlPullParser, attributeValue14);
                                                                str52 = str52;
                                                                i4 = i34;
                                                                arrayList32 = arrayList32;
                                                                str12 = str29;
                                                                str39 = str39;
                                                                str8 = str53;
                                                                str9 = str51;
                                                                str10 = str50;
                                                                j8 = jI7;
                                                                str11 = attributeValue14;
                                                                arrayList2 = arrayList28;
                                                                j = j28;
                                                                arrayList17 = arrayList17;
                                                                arrayList3 = arrayList26;
                                                                j27 = j27;
                                                                j3 = j3;
                                                            } else {
                                                                String str56 = "ContentProtection";
                                                                if (pb6.G(xmlPullParser, "Accessibility")) {
                                                                    arrayList27.add(h(xmlPullParser, "Accessibility"));
                                                                } else if (pb6.G(xmlPullParser, "EssentialProperty")) {
                                                                    arrayList29.add(h(xmlPullParser, "EssentialProperty"));
                                                                } else {
                                                                    arrayList24 = arrayList24;
                                                                    if (pb6.G(xmlPullParser, "SupplementalProperty")) {
                                                                        arrayList30.add(h(xmlPullParser, "SupplementalProperty"));
                                                                        arrayList27 = arrayList27;
                                                                        str12 = str29;
                                                                        j29 = j29;
                                                                        arrayList19 = arrayList19;
                                                                        arrayList20 = arrayList20;
                                                                        str39 = str39;
                                                                        str7 = str40;
                                                                        arrayList = arrayList;
                                                                        str = str;
                                                                        str41 = str41;
                                                                        str42 = str42;
                                                                        str43 = str43;
                                                                        arrayList25 = arrayList25;
                                                                        f3 = f3;
                                                                        str48 = str48;
                                                                        str49 = str49;
                                                                        j9 = j32;
                                                                        arrayList32 = arrayList32;
                                                                        str8 = str53;
                                                                        str9 = str51;
                                                                        str10 = str50;
                                                                        j8 = jI7;
                                                                        str11 = attributeValue14;
                                                                        arrayList2 = arrayList28;
                                                                        j = j28;
                                                                        arrayList17 = arrayList17;
                                                                        arrayList3 = arrayList26;
                                                                        j27 = j27;
                                                                        j3 = j3;
                                                                        j32 = j9;
                                                                        i4 = i34;
                                                                        str40 = str7;
                                                                    } else {
                                                                        String str57 = str29;
                                                                        String str58 = "Representation";
                                                                        ArrayList arrayList33 = arrayList27;
                                                                        if (pb6.G(xmlPullParser, "Representation")) {
                                                                            arrayList22 = arrayList22;
                                                                            ArrayList arrayList34 = !arrayList32.isEmpty() ? arrayList32 : arrayList22;
                                                                            String str59 = "SupplementalProperty";
                                                                            String str60 = str49;
                                                                            String str61 = "EssentialProperty";
                                                                            String attributeValue22 = xmlPullParser.getAttributeValue(null, str60);
                                                                            str49 = str60;
                                                                            String attributeValue23 = xmlPullParser.getAttributeValue(null, "bandwidth");
                                                                            int i35 = attributeValue23 == null ? -1 : Integer.parseInt(attributeValue23);
                                                                            String attributeValue24 = xmlPullParser.getAttributeValue(null, str50);
                                                                            String str62 = str51;
                                                                            str10 = str50;
                                                                            String str63 = attributeValue24 == null ? attributeValue13 : attributeValue24;
                                                                            String attributeValue25 = xmlPullParser.getAttributeValue(null, str62);
                                                                            String str64 = str53;
                                                                            str9 = str62;
                                                                            String str65 = attributeValue25 == null ? attributeValue14 : attributeValue25;
                                                                            String attributeValue26 = xmlPullParser.getAttributeValue(null, str64);
                                                                            String str66 = str48;
                                                                            str8 = str64;
                                                                            String str67 = attributeValue26 == null ? attributeValue15 : attributeValue26;
                                                                            xmlPullParser.getAttributeValue(null, str66);
                                                                            str48 = str66;
                                                                            String str68 = str47;
                                                                            String attributeValue27 = xmlPullParser.getAttributeValue(null, str68);
                                                                            int i36 = attributeValue27 == null ? i30 : Integer.parseInt(attributeValue27);
                                                                            str47 = str68;
                                                                            String str69 = str46;
                                                                            String attributeValue28 = xmlPullParser.getAttributeValue(null, str69);
                                                                            int i37 = attributeValue28 == null ? i31 : Integer.parseInt(attributeValue28);
                                                                            str46 = str69;
                                                                            float f4 = f3;
                                                                            String str70 = "InbandEventStream";
                                                                            float fJ2 = j(xmlPullParser, f4);
                                                                            String str71 = str44;
                                                                            String attributeValue29 = xmlPullParser.getAttributeValue(null, str71);
                                                                            int i38 = attributeValue29 == null ? i32 : Integer.parseInt(attributeValue29);
                                                                            str44 = str71;
                                                                            ArrayList arrayList35 = new ArrayList();
                                                                            ArrayList arrayList36 = new ArrayList();
                                                                            ArrayList arrayList37 = new ArrayList(arrayList29);
                                                                            ArrayList arrayList38 = new ArrayList(arrayList30);
                                                                            ArrayList arrayList39 = new ArrayList();
                                                                            arrayList29 = arrayList29;
                                                                            int i39 = i38;
                                                                            str11 = attributeValue14;
                                                                            int i40 = i34;
                                                                            int i41 = i2;
                                                                            oi6 oi6VarO = oi6VarQ3;
                                                                            long j33 = j32;
                                                                            int iC2 = iC;
                                                                            long jD4 = j7;
                                                                            String str72 = null;
                                                                            while (true) {
                                                                                xmlPullParser.next();
                                                                                if (pb6.G(xmlPullParser, str28)) {
                                                                                    if (i41 == 0) {
                                                                                        jD4 = d(xmlPullParser, jD4);
                                                                                        i41 = i3;
                                                                                    }
                                                                                    f3 = f4;
                                                                                    arrayList39.addAll(e(xmlPullParser, arrayList34, z2));
                                                                                    oi6VarQ = oi6VarO;
                                                                                    j11 = jD4;
                                                                                    j10 = jI7;
                                                                                    str13 = str72;
                                                                                    str11 = str11;
                                                                                    arrayList28 = arrayList28;
                                                                                    j = j28;
                                                                                    arrayList17 = arrayList17;
                                                                                    arrayList = arrayList;
                                                                                    j12 = j33;
                                                                                    j27 = j27;
                                                                                    j3 = j3;
                                                                                    arrayList4 = arrayList37;
                                                                                    iC2 = iC2;
                                                                                    j29 = j29;
                                                                                } else {
                                                                                    f3 = f4;
                                                                                    if (pb6.G(xmlPullParser, str55)) {
                                                                                        iC2 = c(xmlPullParser, str65);
                                                                                        oi6VarQ = oi6VarO;
                                                                                        j11 = jD4;
                                                                                        j10 = jI7;
                                                                                        str13 = str72;
                                                                                        str11 = str11;
                                                                                        arrayList28 = arrayList28;
                                                                                        j = j28;
                                                                                        arrayList17 = arrayList17;
                                                                                        arrayList = arrayList;
                                                                                        j12 = j33;
                                                                                        j27 = j27;
                                                                                        j3 = j3;
                                                                                        arrayList4 = arrayList37;
                                                                                        iC2 = iC2;
                                                                                        j29 = j29;
                                                                                    } else if (pb6.G(xmlPullParser, str43)) {
                                                                                        oi6VarO = o(xmlPullParser, (ni6) oi6VarO);
                                                                                        oi6VarQ = oi6VarO;
                                                                                        j11 = jD4;
                                                                                        j10 = jI7;
                                                                                        str13 = str72;
                                                                                        str11 = str11;
                                                                                        arrayList28 = arrayList28;
                                                                                        j = j28;
                                                                                        arrayList17 = arrayList17;
                                                                                        arrayList = arrayList;
                                                                                        j12 = j33;
                                                                                        j27 = j27;
                                                                                        j3 = j3;
                                                                                        arrayList4 = arrayList37;
                                                                                        iC2 = iC2;
                                                                                        j29 = j29;
                                                                                    } else {
                                                                                        str55 = str55;
                                                                                        if (pb6.G(xmlPullParser, str42)) {
                                                                                            long jD5 = d(xmlPullParser, j33);
                                                                                            long j34 = j29;
                                                                                            long j35 = jI7;
                                                                                            str56 = str56;
                                                                                            ArrayList arrayList40 = arrayList30;
                                                                                            long j36 = j28;
                                                                                            str61 = str61;
                                                                                            ki6 ki6VarP = p(xmlPullParser, (ki6) oi6VarO, j34, j35, jD4, jD5, j36);
                                                                                            j10 = j35;
                                                                                            j29 = j34;
                                                                                            j12 = jD5;
                                                                                            j11 = jD4;
                                                                                            str70 = str70;
                                                                                            str58 = str58;
                                                                                            arrayList4 = arrayList37;
                                                                                            arrayList38 = arrayList38;
                                                                                            z2 = z2;
                                                                                            arrayList30 = arrayList40;
                                                                                            j = j36;
                                                                                            arrayList34 = arrayList34;
                                                                                            str39 = str39;
                                                                                            oi6VarQ = ki6VarP;
                                                                                            arrayList35 = arrayList35;
                                                                                        } else {
                                                                                            long j37 = jD4;
                                                                                            long j38 = j29;
                                                                                            j10 = jI7;
                                                                                            String str73 = str39;
                                                                                            str56 = str56;
                                                                                            ArrayList arrayList41 = arrayList30;
                                                                                            long j39 = j28;
                                                                                            str61 = str61;
                                                                                            if (pb6.G(xmlPullParser, str73)) {
                                                                                                j = j39;
                                                                                                long jD6 = d(xmlPullParser, j33);
                                                                                                arrayList34 = arrayList34;
                                                                                                str39 = str73;
                                                                                                z2 = z2;
                                                                                                j11 = j37;
                                                                                                arrayList30 = arrayList41;
                                                                                                j12 = jD6;
                                                                                                oi6VarQ = q(xmlPullParser, (li6) oi6VarO, arrayList41, j38, j10, j11, jD6, j);
                                                                                                arrayList35 = arrayList35;
                                                                                                arrayList4 = arrayList37;
                                                                                                arrayList38 = arrayList38;
                                                                                            } else {
                                                                                                ArrayList arrayList42 = arrayList34;
                                                                                                str39 = str73;
                                                                                                j11 = j37;
                                                                                                arrayList30 = arrayList41;
                                                                                                arrayList34 = arrayList42;
                                                                                                z2 = z2;
                                                                                                j = j39;
                                                                                                if (pb6.G(xmlPullParser, str56)) {
                                                                                                    Pair pairF2 = f(xmlPullParser);
                                                                                                    Object obj4 = pairF2.first;
                                                                                                    if (obj4 != null) {
                                                                                                        str72 = (String) obj4;
                                                                                                    }
                                                                                                    Object obj5 = pairF2.second;
                                                                                                    if (obj5 != null) {
                                                                                                        arrayList35 = arrayList35;
                                                                                                        arrayList35.add((qm1) obj5);
                                                                                                    } else {
                                                                                                        arrayList35 = arrayList35;
                                                                                                    }
                                                                                                    j12 = j33;
                                                                                                    oi6VarQ = oi6VarO;
                                                                                                    arrayList4 = arrayList37;
                                                                                                    arrayList38 = arrayList38;
                                                                                                } else {
                                                                                                    str70 = str70;
                                                                                                    arrayList35 = arrayList35;
                                                                                                    if (pb6.G(xmlPullParser, str70)) {
                                                                                                        j12 = j33;
                                                                                                        arrayList36.add(h(xmlPullParser, str70));
                                                                                                        arrayList4 = arrayList37;
                                                                                                        arrayList38 = arrayList38;
                                                                                                    } else {
                                                                                                        j12 = j33;
                                                                                                        ArrayList arrayList43 = arrayList36;
                                                                                                        if (pb6.G(xmlPullParser, str61)) {
                                                                                                            arrayList36 = arrayList43;
                                                                                                            arrayList4 = arrayList37;
                                                                                                            arrayList4.add(h(xmlPullParser, str61));
                                                                                                            arrayList38 = arrayList38;
                                                                                                        } else {
                                                                                                            arrayList36 = arrayList43;
                                                                                                            str59 = str59;
                                                                                                            arrayList4 = arrayList37;
                                                                                                            if (pb6.G(xmlPullParser, str59)) {
                                                                                                                j29 = j38;
                                                                                                                arrayList38 = arrayList38;
                                                                                                                arrayList38.add(h(xmlPullParser, str59));
                                                                                                            } else {
                                                                                                                j29 = j38;
                                                                                                                arrayList38 = arrayList38;
                                                                                                                b(xmlPullParser);
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                    str59 = str59;
                                                                                                    str58 = str58;
                                                                                                    oi6VarQ = oi6VarO;
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        str13 = str72;
                                                                                    }
                                                                                }
                                                                                if (pb6.F(xmlPullParser, str58)) {
                                                                                    if (je4.k(str63)) {
                                                                                        strE = je4.b(str65);
                                                                                        str14 = str63;
                                                                                    } else if (je4.o(str63)) {
                                                                                        strE = je4.j(str65);
                                                                                        str14 = str63;
                                                                                    } else if (je4.n(str63) || je4.m(str63)) {
                                                                                        strE = str63;
                                                                                        str14 = strE;
                                                                                    } else {
                                                                                        str14 = str63;
                                                                                        if ("application/mp4".equals(str14)) {
                                                                                            strE = je4.e(str65);
                                                                                            if ("text/vtt".equals(strE)) {
                                                                                                strE = "application/x-mp4-vtt";
                                                                                            }
                                                                                        } else {
                                                                                            strE = null;
                                                                                        }
                                                                                    }
                                                                                    if ("audio/eac3".equals(strE)) {
                                                                                        int i42 = i2;
                                                                                        while (true) {
                                                                                            if (i42 < arrayList38.size()) {
                                                                                                je1 je1Var5 = (je1) arrayList38.get(i42);
                                                                                                int i43 = i42;
                                                                                                String str74 = je1Var5.a;
                                                                                                String str75 = je1Var5.b;
                                                                                                arrayList5 = arrayList38;
                                                                                                if (("tag:dolby.com,2018:dash:EC3_ExtensionType:2018".equals(str74) && "JOC".equals(str75)) || ("tag:dolby.com,2014:dash:DolbyDigitalPlusExtensionType:2014".equals(str74) && "ec+3".equals(str75))) {
                                                                                                    strE = "audio/eac3-joc";
                                                                                                } else {
                                                                                                    i42 = i43 + 1;
                                                                                                    arrayList38 = arrayList5;
                                                                                                }
                                                                                            } else {
                                                                                                arrayList5 = arrayList38;
                                                                                                strE = "audio/eac3";
                                                                                            }
                                                                                        }
                                                                                        if ("audio/eac3-joc".equals(strE)) {
                                                                                            str15 = "ec+3";
                                                                                        }
                                                                                        if (je4.l(str15, str67)) {
                                                                                            if (str67 != null) {
                                                                                                str22 = str67;
                                                                                            } else {
                                                                                                str22 = str15;
                                                                                            }
                                                                                            strE = "video/dolby-vision";
                                                                                            str15 = str22;
                                                                                        }
                                                                                        i5 = i2;
                                                                                        i6 = i5;
                                                                                        while (i5 < arrayList28.size()) {
                                                                                            ArrayList arrayList44 = arrayList28;
                                                                                            int i44 = i5;
                                                                                            je1Var4 = (je1) arrayList44.get(i5);
                                                                                            long j40 = j10;
                                                                                            if (!ml6.l("urn:mpeg:dash:role:2011", je1Var4.a)) {
                                                                                                str21 = je1Var4.b;
                                                                                                if (str21 == null && (str21.equals("forced_subtitle") || str21.equals("forced-subtitle"))) {
                                                                                                    i20 = 2;
                                                                                                } else {
                                                                                                    i20 = i2;
                                                                                                }
                                                                                                i6 |= i20;
                                                                                            }
                                                                                            i5 = i44 + 1;
                                                                                            arrayList28 = arrayList44;
                                                                                            j10 = j40;
                                                                                        }
                                                                                        j8 = j10;
                                                                                        arrayList6 = arrayList28;
                                                                                        i7 = i2;
                                                                                        iM = i7;
                                                                                        while (i7 < arrayList6.size()) {
                                                                                            je1Var3 = (je1) arrayList6.get(i7);
                                                                                            int i45 = i7;
                                                                                            if (ml6.l("urn:mpeg:dash:role:2011", je1Var3.a)) {
                                                                                                iM |= m(je1Var3.b);
                                                                                            }
                                                                                            i7 = i45 + 1;
                                                                                        }
                                                                                        int i46 = iM;
                                                                                        i8 = i2;
                                                                                        i9 = i8;
                                                                                        while (i8 < arrayList33.size()) {
                                                                                            ArrayList arrayList45 = arrayList33;
                                                                                            int i47 = i8;
                                                                                            je1Var2 = (je1) arrayList45.get(i8);
                                                                                            i18 = i9;
                                                                                            str19 = je1Var2.a;
                                                                                            String str76 = str14;
                                                                                            str20 = je1Var2.b;
                                                                                            if (ml6.l("urn:mpeg:dash:role:2011", str19)) {
                                                                                                iM2 = m(str20);
                                                                                                i9 = i18 | iM2;
                                                                                            } else if (ml6.l("urn:tva:metadata:cs:AudioPurposeCS:2007", je1Var2.a)) {
                                                                                                if (str20 == null) {
                                                                                                    switch (str20.hashCode()) {
                                                                                                        case 49:
                                                                                                            if (str20.equals("1")) {
                                                                                                                i19 = i2;
                                                                                                            } else {
                                                                                                                i19 = -1;
                                                                                                            }
                                                                                                            break;
                                                                                                        case 50:
                                                                                                            if (str20.equals("2")) {
                                                                                                                i19 = i3;
                                                                                                            } else {
                                                                                                                i19 = -1;
                                                                                                            }
                                                                                                            break;
                                                                                                        case 51:
                                                                                                            if (str20.equals("3")) {
                                                                                                                i19 = 2;
                                                                                                            } else {
                                                                                                                i19 = -1;
                                                                                                            }
                                                                                                            break;
                                                                                                        case 52:
                                                                                                            if (str20.equals("4")) {
                                                                                                                i19 = 3;
                                                                                                            } else {
                                                                                                                i19 = -1;
                                                                                                            }
                                                                                                            break;
                                                                                                        case 53:
                                                                                                        default:
                                                                                                            i19 = -1;
                                                                                                            break;
                                                                                                        case 54:
                                                                                                            if (str20.equals("6")) {
                                                                                                                i19 = 4;
                                                                                                            } else {
                                                                                                                i19 = -1;
                                                                                                            }
                                                                                                            break;
                                                                                                    }
                                                                                                    switch (i19) {
                                                                                                        case 0:
                                                                                                            iM2 = 512;
                                                                                                            break;
                                                                                                        case 1:
                                                                                                            iM2 = 2048;
                                                                                                            break;
                                                                                                        case 2:
                                                                                                            iM2 = 4;
                                                                                                            break;
                                                                                                        case 3:
                                                                                                            iM2 = 8;
                                                                                                            break;
                                                                                                        case 4:
                                                                                                            iM2 = i3;
                                                                                                            break;
                                                                                                        default:
                                                                                                            iM2 = i2;
                                                                                                            break;
                                                                                                    }
                                                                                                } else {
                                                                                                    iM2 = i2;
                                                                                                }
                                                                                                i9 = i18 | iM2;
                                                                                            } else {
                                                                                                i9 = i18;
                                                                                            }
                                                                                            i8 = i47 + 1;
                                                                                            arrayList33 = arrayList45;
                                                                                            str14 = str76;
                                                                                        }
                                                                                        String str77 = str14;
                                                                                        arrayList7 = arrayList33;
                                                                                        int iN = i46 | i9 | n(arrayList4) | n(arrayList5);
                                                                                        i10 = i2;
                                                                                        while (true) {
                                                                                            if (i10 < arrayList4.size()) {
                                                                                                je1Var = (je1) arrayList4.get(i10);
                                                                                                arrayList8 = arrayList4;
                                                                                                if ((ml6.l("http://dashif.org/thumbnail_tile", je1Var.a) || ml6.l("http://dashif.org/guidelines/thumbnail_tile", je1Var.a)) && (str18 = je1Var.b) != null) {
                                                                                                    String str78 = sq7.a;
                                                                                                    strArrSplit = str18.split("x", -1);
                                                                                                    if (strArrSplit.length != 2) {
                                                                                                        continue;
                                                                                                    } else {
                                                                                                        try {
                                                                                                            pairCreate = Pair.create(Integer.valueOf(Integer.parseInt(strArrSplit[i2])), Integer.valueOf(Integer.parseInt(strArrSplit[i3])));
                                                                                                        } catch (NumberFormatException unused) {
                                                                                                            continue;
                                                                                                            i10++;
                                                                                                            arrayList4 = arrayList8;
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                                i10++;
                                                                                                arrayList4 = arrayList8;
                                                                                            } else {
                                                                                                arrayList8 = arrayList4;
                                                                                                pairCreate = null;
                                                                                            }
                                                                                        }
                                                                                        te2Var = new te2();
                                                                                        te2Var.a = attributeValue22;
                                                                                        te2Var.l = je4.p(str77);
                                                                                        te2Var.m = je4.p(strE);
                                                                                        te2Var.j = str15;
                                                                                        te2Var.i = i35;
                                                                                        te2Var.e = i6;
                                                                                        te2Var.f = iN;
                                                                                        String str79 = str52;
                                                                                        te2Var.d = str79;
                                                                                        if (pairCreate != null) {
                                                                                            iIntValue = ((Integer) pairCreate.first).intValue();
                                                                                        } else {
                                                                                            iIntValue = -1;
                                                                                        }
                                                                                        te2Var.L = iIntValue;
                                                                                        if (pairCreate != null) {
                                                                                            iIntValue2 = ((Integer) pairCreate.second).intValue();
                                                                                        } else {
                                                                                            iIntValue2 = -1;
                                                                                        }
                                                                                        te2Var.M = iIntValue2;
                                                                                        if (je4.o(strE)) {
                                                                                            te2Var.t = i36;
                                                                                            te2Var.u = i37;
                                                                                            te2Var.x = fJ2;
                                                                                        } else {
                                                                                            i11 = i36;
                                                                                            i12 = i37;
                                                                                            if (je4.k(strE)) {
                                                                                                te2Var.E = iC2;
                                                                                                te2Var.F = i39;
                                                                                            } else if (je4.n(strE)) {
                                                                                                if ("application/cea-608".equals(strE)) {
                                                                                                    i15 = i2;
                                                                                                    while (true) {
                                                                                                        if (i15 < arrayList7.size()) {
                                                                                                            je1 je1Var6 = (je1) arrayList7.get(i15);
                                                                                                            str17 = je1Var6.a;
                                                                                                            String str80 = je1Var6.b;
                                                                                                            if (!"urn:scte:dash:cc:cea-608:2015".equals(str17) && str80 != null) {
                                                                                                                Matcher matcher = z.matcher(str80);
                                                                                                                if (matcher.matches()) {
                                                                                                                    i14 = Integer.parseInt(matcher.group(i3));
                                                                                                                } else {
                                                                                                                    q40.I("MpdParser", "Unable to parse CEA-608 channel number from: ".concat(str80));
                                                                                                                }
                                                                                                            }
                                                                                                            i15++;
                                                                                                            i3 = 1;
                                                                                                        } else {
                                                                                                            i14 = -1;
                                                                                                        }
                                                                                                    }
                                                                                                } else if ("application/cea-708".equals(strE)) {
                                                                                                    i13 = i2;
                                                                                                    while (true) {
                                                                                                        if (i13 < arrayList7.size()) {
                                                                                                            je1 je1Var7 = (je1) arrayList7.get(i13);
                                                                                                            str16 = je1Var7.a;
                                                                                                            String str81 = je1Var7.b;
                                                                                                            if (!"urn:scte:dash:cc:cea-708:2015".equals(str16) && str81 != null) {
                                                                                                                Matcher matcher2 = A.matcher(str81);
                                                                                                                if (matcher2.matches()) {
                                                                                                                    i14 = Integer.parseInt(matcher2.group(1));
                                                                                                                } else {
                                                                                                                    q40.I("MpdParser", "Unable to parse CEA-708 service block number from: ".concat(str81));
                                                                                                                }
                                                                                                            }
                                                                                                            i13++;
                                                                                                        } else {
                                                                                                            i14 = -1;
                                                                                                        }
                                                                                                    }
                                                                                                } else {
                                                                                                    i14 = -1;
                                                                                                }
                                                                                                te2Var.J = i14;
                                                                                            } else if (je4.m(strE)) {
                                                                                                te2Var.t = i11;
                                                                                                te2Var.u = i12;
                                                                                            }
                                                                                        }
                                                                                        ue2 ue2Var2 = new ue2(te2Var);
                                                                                        if (oi6VarQ != null) {
                                                                                            ni6Var = oi6VarQ;
                                                                                        } else {
                                                                                            ni6Var = new ni6(null, 1L, 0L, 0L, 0L);
                                                                                        }
                                                                                        if (arrayList39.isEmpty()) {
                                                                                            arrayList9 = arrayList34;
                                                                                        } else {
                                                                                            arrayList9 = arrayList39;
                                                                                        }
                                                                                        p11 p11Var = new p11(ue2Var2, arrayList9, ni6Var, str13, arrayList35, arrayList36, arrayList8, arrayList5);
                                                                                        i16 = je4.i(ue2Var2.n);
                                                                                        i17 = i40;
                                                                                        if (i17 != -1) {
                                                                                            if (i16 != -1) {
                                                                                                if (i17 == i16) {
                                                                                                    z3 = 1;
                                                                                                } else {
                                                                                                    z3 = i2;
                                                                                                }
                                                                                                t78.s(z3);
                                                                                            }
                                                                                            i16 = i17;
                                                                                        }
                                                                                        ArrayList arrayList46 = arrayList31;
                                                                                        arrayList46.add(p11Var);
                                                                                        arrayList31 = arrayList46;
                                                                                        str52 = str79;
                                                                                        arrayList27 = arrayList7;
                                                                                        i4 = i16;
                                                                                        arrayList2 = arrayList6;
                                                                                        j29 = j29;
                                                                                        arrayList25 = arrayList25;
                                                                                        arrayList3 = arrayList26;
                                                                                        str12 = str57;
                                                                                        str40 = str40;
                                                                                        str42 = str42;
                                                                                        str43 = str43;
                                                                                    } else {
                                                                                        arrayList5 = arrayList38;
                                                                                    }
                                                                                    str15 = str65;
                                                                                    if (je4.l(str15, str67)) {
                                                                                        if (str67 != null) {
                                                                                            str22 = str67;
                                                                                        } else {
                                                                                            str22 = str15;
                                                                                        }
                                                                                        strE = "video/dolby-vision";
                                                                                        str15 = str22;
                                                                                    }
                                                                                    i5 = i2;
                                                                                    i6 = i5;
                                                                                    while (i5 < arrayList28.size()) {
                                                                                        ArrayList arrayList47 = arrayList28;
                                                                                        int i48 = i5;
                                                                                        je1Var4 = (je1) arrayList47.get(i5);
                                                                                        long j41 = j10;
                                                                                        if (!ml6.l("urn:mpeg:dash:role:2011", je1Var4.a)) {
                                                                                            str21 = je1Var4.b;
                                                                                            if (str21 == null) {
                                                                                                i20 = i2;
                                                                                            } else {
                                                                                                i20 = 2;
                                                                                            }
                                                                                            i6 |= i20;
                                                                                        }
                                                                                        i5 = i48 + 1;
                                                                                        arrayList28 = arrayList47;
                                                                                        j10 = j41;
                                                                                    }
                                                                                    j8 = j10;
                                                                                    arrayList6 = arrayList28;
                                                                                    i7 = i2;
                                                                                    iM = i7;
                                                                                    while (i7 < arrayList6.size()) {
                                                                                        je1Var3 = (je1) arrayList6.get(i7);
                                                                                        int i49 = i7;
                                                                                        if (ml6.l("urn:mpeg:dash:role:2011", je1Var3.a)) {
                                                                                            iM |= m(je1Var3.b);
                                                                                        }
                                                                                        i7 = i49 + 1;
                                                                                    }
                                                                                    int i410 = iM;
                                                                                    i8 = i2;
                                                                                    i9 = i8;
                                                                                    while (i8 < arrayList33.size()) {
                                                                                        ArrayList arrayList48 = arrayList33;
                                                                                        int i411 = i8;
                                                                                        je1Var2 = (je1) arrayList48.get(i8);
                                                                                        i18 = i9;
                                                                                        str19 = je1Var2.a;
                                                                                        String str710 = str14;
                                                                                        str20 = je1Var2.b;
                                                                                        if (ml6.l("urn:mpeg:dash:role:2011", str19)) {
                                                                                            iM2 = m(str20);
                                                                                            i9 = i18 | iM2;
                                                                                        } else if (ml6.l("urn:tva:metadata:cs:AudioPurposeCS:2007", je1Var2.a)) {
                                                                                            if (str20 == null) {
                                                                                                switch (str20.hashCode()) {
                                                                                                    case 49:
                                                                                                        if (str20.equals("1")) {
                                                                                                            i19 = -1;
                                                                                                        } else {
                                                                                                            i19 = i2;
                                                                                                        }
                                                                                                        break;
                                                                                                    case 50:
                                                                                                        if (str20.equals("2")) {
                                                                                                            i19 = -1;
                                                                                                        } else {
                                                                                                            i19 = i3;
                                                                                                        }
                                                                                                        break;
                                                                                                    case 51:
                                                                                                        if (str20.equals("3")) {
                                                                                                            i19 = -1;
                                                                                                        } else {
                                                                                                            i19 = 2;
                                                                                                        }
                                                                                                        break;
                                                                                                    case 52:
                                                                                                        if (str20.equals("4")) {
                                                                                                            i19 = -1;
                                                                                                        } else {
                                                                                                            i19 = 3;
                                                                                                        }
                                                                                                        break;
                                                                                                    case 53:
                                                                                                    default:
                                                                                                        i19 = -1;
                                                                                                        break;
                                                                                                    case 54:
                                                                                                        if (str20.equals("6")) {
                                                                                                            i19 = -1;
                                                                                                        } else {
                                                                                                            i19 = 4;
                                                                                                        }
                                                                                                        break;
                                                                                                }
                                                                                                switch (i19) {
                                                                                                    case 0:
                                                                                                        iM2 = 512;
                                                                                                        break;
                                                                                                    case 1:
                                                                                                        iM2 = 2048;
                                                                                                        break;
                                                                                                    case 2:
                                                                                                        iM2 = 4;
                                                                                                        break;
                                                                                                    case 3:
                                                                                                        iM2 = 8;
                                                                                                        break;
                                                                                                    case 4:
                                                                                                        iM2 = i3;
                                                                                                        break;
                                                                                                    default:
                                                                                                        iM2 = i2;
                                                                                                        break;
                                                                                                }
                                                                                            } else {
                                                                                                iM2 = i2;
                                                                                            }
                                                                                            i9 = i18 | iM2;
                                                                                        } else {
                                                                                            i9 = i18;
                                                                                        }
                                                                                        i8 = i411 + 1;
                                                                                        arrayList33 = arrayList48;
                                                                                        str14 = str710;
                                                                                    }
                                                                                    String str711 = str14;
                                                                                    arrayList7 = arrayList33;
                                                                                    int iN2 = i410 | i9 | n(arrayList4) | n(arrayList5);
                                                                                    i10 = i2;
                                                                                    while (true) {
                                                                                        if (i10 < arrayList4.size()) {
                                                                                            je1Var = (je1) arrayList4.get(i10);
                                                                                            arrayList8 = arrayList4;
                                                                                            if (ml6.l("http://dashif.org/thumbnail_tile", je1Var.a)) {
                                                                                                String str712 = sq7.a;
                                                                                                strArrSplit = str18.split("x", -1);
                                                                                                if (strArrSplit.length != 2) {
                                                                                                    continue;
                                                                                                } else {
                                                                                                    try {
                                                                                                        pairCreate = Pair.create(Integer.valueOf(Integer.parseInt(strArrSplit[i2])), Integer.valueOf(Integer.parseInt(strArrSplit[i3])));
                                                                                                    } catch (NumberFormatException unused2) {
                                                                                                        continue;
                                                                                                        i10++;
                                                                                                        arrayList4 = arrayList8;
                                                                                                    }
                                                                                                }
                                                                                            } else {
                                                                                                String str713 = sq7.a;
                                                                                                strArrSplit = str18.split("x", -1);
                                                                                                if (strArrSplit.length != 2) {
                                                                                                    continue;
                                                                                                } else {
                                                                                                    try {
                                                                                                        pairCreate = Pair.create(Integer.valueOf(Integer.parseInt(strArrSplit[i2])), Integer.valueOf(Integer.parseInt(strArrSplit[i3])));
                                                                                                    } catch (NumberFormatException unused3) {
                                                                                                        continue;
                                                                                                        i10++;
                                                                                                        arrayList4 = arrayList8;
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                            i10++;
                                                                                            arrayList4 = arrayList8;
                                                                                        } else {
                                                                                            arrayList8 = arrayList4;
                                                                                            pairCreate = null;
                                                                                        }
                                                                                    }
                                                                                    te2Var = new te2();
                                                                                    te2Var.a = attributeValue22;
                                                                                    te2Var.l = je4.p(str711);
                                                                                    te2Var.m = je4.p(strE);
                                                                                    te2Var.j = str15;
                                                                                    te2Var.i = i35;
                                                                                    te2Var.e = i6;
                                                                                    te2Var.f = iN2;
                                                                                    String str714 = str52;
                                                                                    te2Var.d = str714;
                                                                                    if (pairCreate != null) {
                                                                                        iIntValue = ((Integer) pairCreate.first).intValue();
                                                                                    } else {
                                                                                        iIntValue = -1;
                                                                                    }
                                                                                    te2Var.L = iIntValue;
                                                                                    if (pairCreate != null) {
                                                                                        iIntValue2 = ((Integer) pairCreate.second).intValue();
                                                                                    } else {
                                                                                        iIntValue2 = -1;
                                                                                    }
                                                                                    te2Var.M = iIntValue2;
                                                                                    if (je4.o(strE)) {
                                                                                        te2Var.t = i36;
                                                                                        te2Var.u = i37;
                                                                                        te2Var.x = fJ2;
                                                                                    } else {
                                                                                        i11 = i36;
                                                                                        i12 = i37;
                                                                                        if (je4.k(strE)) {
                                                                                            te2Var.E = iC2;
                                                                                            te2Var.F = i39;
                                                                                        } else if (je4.n(strE)) {
                                                                                            if ("application/cea-608".equals(strE)) {
                                                                                                i15 = i2;
                                                                                                while (true) {
                                                                                                    if (i15 < arrayList7.size()) {
                                                                                                        je1 je1Var8 = (je1) arrayList7.get(i15);
                                                                                                        str17 = je1Var8.a;
                                                                                                        String str82 = je1Var8.b;
                                                                                                        if (!"urn:scte:dash:cc:cea-608:2015".equals(str17)) {
                                                                                                        }
                                                                                                        i15++;
                                                                                                        i3 = 1;
                                                                                                    } else {
                                                                                                        i14 = -1;
                                                                                                    }
                                                                                                }
                                                                                            } else if ("application/cea-708".equals(strE)) {
                                                                                                i13 = i2;
                                                                                                while (true) {
                                                                                                    if (i13 < arrayList7.size()) {
                                                                                                        je1 je1Var9 = (je1) arrayList7.get(i13);
                                                                                                        str16 = je1Var9.a;
                                                                                                        String str83 = je1Var9.b;
                                                                                                        if (!"urn:scte:dash:cc:cea-708:2015".equals(str16)) {
                                                                                                        }
                                                                                                        i13++;
                                                                                                    } else {
                                                                                                        i14 = -1;
                                                                                                    }
                                                                                                }
                                                                                            } else {
                                                                                                i14 = -1;
                                                                                            }
                                                                                            te2Var.J = i14;
                                                                                        } else if (je4.m(strE)) {
                                                                                            te2Var.t = i11;
                                                                                            te2Var.u = i12;
                                                                                        }
                                                                                    }
                                                                                    ue2 ue2Var3 = new ue2(te2Var);
                                                                                    if (oi6VarQ != null) {
                                                                                        ni6Var = oi6VarQ;
                                                                                    } else {
                                                                                        ni6Var = new ni6(null, 1L, 0L, 0L, 0L);
                                                                                    }
                                                                                    if (arrayList39.isEmpty()) {
                                                                                        arrayList9 = arrayList39;
                                                                                    } else {
                                                                                        arrayList9 = arrayList34;
                                                                                    }
                                                                                    p11 p11Var2 = new p11(ue2Var3, arrayList9, ni6Var, str13, arrayList35, arrayList36, arrayList8, arrayList5);
                                                                                    i16 = je4.i(ue2Var3.n);
                                                                                    i17 = i40;
                                                                                    if (i17 != -1) {
                                                                                        if (i16 != -1) {
                                                                                            if (i17 == i16) {
                                                                                                z3 = 1;
                                                                                            } else {
                                                                                                z3 = i2;
                                                                                            }
                                                                                            t78.s(z3);
                                                                                        }
                                                                                        i16 = i17;
                                                                                    }
                                                                                    ArrayList arrayList49 = arrayList31;
                                                                                    arrayList49.add(p11Var2);
                                                                                    arrayList31 = arrayList49;
                                                                                    str52 = str714;
                                                                                    arrayList27 = arrayList7;
                                                                                    i4 = i16;
                                                                                    arrayList2 = arrayList6;
                                                                                    j29 = j29;
                                                                                    arrayList25 = arrayList25;
                                                                                    arrayList3 = arrayList26;
                                                                                    str12 = str57;
                                                                                    str40 = str40;
                                                                                    str42 = str42;
                                                                                    str43 = str43;
                                                                                } else {
                                                                                    arrayList37 = arrayList4;
                                                                                    arrayList38 = arrayList38;
                                                                                    long j42 = j10;
                                                                                    iC2 = iC2;
                                                                                    str58 = str58;
                                                                                    jD4 = j11;
                                                                                    str70 = str70;
                                                                                    arrayList35 = arrayList35;
                                                                                    str56 = str56;
                                                                                    str11 = str11;
                                                                                    arrayList30 = arrayList30;
                                                                                    j33 = j12;
                                                                                    arrayList32 = arrayList32;
                                                                                    str55 = str55;
                                                                                    str72 = str13;
                                                                                    f4 = f3;
                                                                                    str28 = str28;
                                                                                    str65 = str65;
                                                                                    i40 = i40;
                                                                                    arrayList31 = arrayList31;
                                                                                    str52 = str52;
                                                                                    i39 = i39;
                                                                                    str41 = str41;
                                                                                    str40 = str40;
                                                                                    str = str;
                                                                                    str42 = str42;
                                                                                    str43 = str43;
                                                                                    str49 = str49;
                                                                                    i3 = 1;
                                                                                    arrayList17 = arrayList17;
                                                                                    arrayList = arrayList;
                                                                                    oi6VarO = oi6VarQ;
                                                                                    str39 = str39;
                                                                                    arrayList34 = arrayList34;
                                                                                    arrayList19 = arrayList19;
                                                                                    str61 = str61;
                                                                                    arrayList39 = arrayList39;
                                                                                    arrayList20 = arrayList20;
                                                                                    i35 = i35;
                                                                                    long j43 = j;
                                                                                    arrayList28 = arrayList28;
                                                                                    z2 = z2;
                                                                                    jI7 = j42;
                                                                                    j28 = j43;
                                                                                    j29 = j29;
                                                                                    j3 = j3;
                                                                                    j27 = j27;
                                                                                }
                                                                            }
                                                                        } else {
                                                                            arrayList29 = arrayList29;
                                                                            arrayList22 = arrayList22;
                                                                            str52 = str52;
                                                                            str28 = str28;
                                                                            arrayList30 = arrayList30;
                                                                            z2 = z2;
                                                                            arrayList19 = arrayList19;
                                                                            arrayList20 = arrayList20;
                                                                            str39 = str39;
                                                                            str7 = str40;
                                                                            str = str;
                                                                            str41 = str41;
                                                                            String str84 = str42;
                                                                            String str85 = str43;
                                                                            f3 = f3;
                                                                            str48 = str48;
                                                                            str49 = str49;
                                                                            arrayList32 = arrayList32;
                                                                            str8 = str53;
                                                                            str9 = str51;
                                                                            str10 = str50;
                                                                            j8 = jI7;
                                                                            str11 = attributeValue14;
                                                                            int i50 = i34;
                                                                            arrayList2 = arrayList28;
                                                                            j = j28;
                                                                            arrayList17 = arrayList17;
                                                                            long j44 = j29;
                                                                            arrayList = arrayList;
                                                                            j27 = j27;
                                                                            j3 = j3;
                                                                            if (pb6.G(xmlPullParser, str85)) {
                                                                                oi6VarQ3 = o(xmlPullParser, (ni6) oi6VarQ3);
                                                                                str43 = str85;
                                                                                arrayList27 = arrayList33;
                                                                                i4 = i50;
                                                                                j29 = j44;
                                                                                arrayList25 = arrayList25;
                                                                                arrayList3 = arrayList26;
                                                                                str12 = str57;
                                                                                str40 = str7;
                                                                                str42 = str84;
                                                                            } else {
                                                                                str42 = str84;
                                                                                if (pb6.G(xmlPullParser, str42)) {
                                                                                    long jD7 = d(xmlPullParser, j32);
                                                                                    str43 = str85;
                                                                                    arrayList27 = arrayList33;
                                                                                    oi6VarQ3 = p(xmlPullParser, (ki6) oi6VarQ3, j44, j8, j7, jD7, j);
                                                                                    j = j;
                                                                                    j8 = j8;
                                                                                    j32 = jD7;
                                                                                    arrayList3 = arrayList26;
                                                                                    str12 = str57;
                                                                                    i4 = i50;
                                                                                    str40 = str7;
                                                                                    j29 = j44;
                                                                                    arrayList25 = arrayList25;
                                                                                } else {
                                                                                    str43 = str85;
                                                                                    arrayList27 = arrayList33;
                                                                                    i34 = i50;
                                                                                    long j45 = j32;
                                                                                    if (pb6.G(xmlPullParser, str39)) {
                                                                                        long jD8 = d(xmlPullParser, j45);
                                                                                        oi6VarQ3 = q(xmlPullParser, (li6) oi6VarQ3, arrayList30, j44, j8, j7, jD8, j);
                                                                                        j8 = j8;
                                                                                        j29 = j44;
                                                                                        j32 = jD8;
                                                                                        arrayList25 = arrayList25;
                                                                                        arrayList3 = arrayList26;
                                                                                        str12 = str57;
                                                                                    } else {
                                                                                        j8 = j8;
                                                                                        j29 = j44;
                                                                                        if (pb6.G(xmlPullParser, "InbandEventStream")) {
                                                                                            arrayList3 = arrayList26;
                                                                                            arrayList3.add(h(xmlPullParser, "InbandEventStream"));
                                                                                            j9 = j45;
                                                                                            arrayList25 = arrayList25;
                                                                                            str12 = str57;
                                                                                        } else {
                                                                                            arrayList3 = arrayList26;
                                                                                            if (pb6.G(xmlPullParser, "Label")) {
                                                                                                str12 = str57;
                                                                                                String attributeValue30 = xmlPullParser.getAttributeValue(null, str12);
                                                                                                String text = "";
                                                                                                while (true) {
                                                                                                    xmlPullParser.next();
                                                                                                    j9 = j45;
                                                                                                    if (xmlPullParser.getEventType() == 4) {
                                                                                                        text = xmlPullParser.getText();
                                                                                                    } else {
                                                                                                        b(xmlPullParser);
                                                                                                    }
                                                                                                    if (pb6.F(xmlPullParser, "Label")) {
                                                                                                        arrayList25 = arrayList25;
                                                                                                        arrayList25.add(new fo3(attributeValue30, text));
                                                                                                    } else {
                                                                                                        j45 = j9;
                                                                                                    }
                                                                                                }
                                                                                            } else {
                                                                                                j9 = j45;
                                                                                                arrayList25 = arrayList25;
                                                                                                str12 = str57;
                                                                                                if (xmlPullParser.getEventType() == 2) {
                                                                                                    b(xmlPullParser);
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        j32 = j9;
                                                                                    }
                                                                                    i4 = i34;
                                                                                    str40 = str7;
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        arrayList24 = arrayList24;
                                                        arrayList27 = arrayList27;
                                                        str12 = str29;
                                                        j29 = j29;
                                                        arrayList19 = arrayList19;
                                                        arrayList20 = arrayList20;
                                                        str39 = str39;
                                                        str7 = str40;
                                                        arrayList = arrayList;
                                                        str = str;
                                                        str41 = str41;
                                                        str42 = str42;
                                                        str43 = str43;
                                                        arrayList25 = arrayList25;
                                                        f3 = f3;
                                                        str48 = str48;
                                                        str49 = str49;
                                                        j9 = j32;
                                                        arrayList32 = arrayList32;
                                                        str8 = str53;
                                                        str9 = str51;
                                                        str10 = str50;
                                                        j8 = jI7;
                                                        str11 = attributeValue14;
                                                        arrayList2 = arrayList28;
                                                        j = j28;
                                                        arrayList17 = arrayList17;
                                                        arrayList3 = arrayList26;
                                                        j27 = j27;
                                                        j3 = j3;
                                                        j32 = j9;
                                                        i4 = i34;
                                                        str40 = str7;
                                                    }
                                                    if (pb6.F(xmlPullParser, str40)) {
                                                        arrayList10 = new ArrayList(arrayList31.size());
                                                        i21 = i2;
                                                        while (i21 < arrayList31.size()) {
                                                            arrayList11 = arrayList31;
                                                            p11 p11Var3 = (p11) arrayList11.get(i21);
                                                            te2VarA = p11Var3.a.a();
                                                            if (str45 == null && arrayList25.isEmpty()) {
                                                                str23 = str45;
                                                                te2VarA.b = str23;
                                                            } else {
                                                                str23 = str45;
                                                                te2VarA.c = e33.k(arrayList25);
                                                            }
                                                            str24 = p11Var3.d;
                                                            if (str24 == null) {
                                                                str24 = str54;
                                                            }
                                                            arrayList12 = p11Var3.e;
                                                            int i51 = i21;
                                                            arrayList12.addAll(arrayList24);
                                                            ArrayList arrayList50 = arrayList25;
                                                            if (arrayList12.isEmpty()) {
                                                                j13 = j29;
                                                                str25 = str12;
                                                                arrayList31 = arrayList11;
                                                            } else {
                                                                i22 = i2;
                                                                while (true) {
                                                                    if (i22 < arrayList12.size()) {
                                                                        qm1Var4 = (qm1) arrayList12.get(i22);
                                                                        j13 = j29;
                                                                        if (a90.c.equals(qm1Var4.y) || (str26 = qm1Var4.z) == null) {
                                                                            i22++;
                                                                            j29 = j13;
                                                                        } else {
                                                                            arrayList12.remove(i22);
                                                                        }
                                                                    } else {
                                                                        j13 = j29;
                                                                        str26 = null;
                                                                    }
                                                                }
                                                                if (str26 != null) {
                                                                    i23 = i2;
                                                                    while (i23 < arrayList12.size()) {
                                                                        qm1Var = (qm1) arrayList12.get(i23);
                                                                        String str86 = str12;
                                                                        if (!a90.b.equals(qm1Var.y) && qm1Var.z == null) {
                                                                            arrayList12.set(i23, new qm1(a90.c, str26, qm1Var.A, qm1Var.B));
                                                                        }
                                                                        i23++;
                                                                        arrayList11 = arrayList11;
                                                                        str12 = str86;
                                                                    }
                                                                }
                                                                str25 = str12;
                                                                arrayList31 = arrayList11;
                                                                for (size = arrayList12.size() - 1; size >= 0; size--) {
                                                                    qm1Var2 = (qm1) arrayList12.get(size);
                                                                    if (qm1Var2.B != null) {
                                                                        for (i24 = i2; i24 < arrayList12.size(); i24++) {
                                                                            qm1Var3 = (qm1) arrayList12.get(i24);
                                                                            if (qm1Var3.B == null && qm1Var2.B == null && qm1Var3.a(qm1Var2.y)) {
                                                                                arrayList12.remove(size);
                                                                                break;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                                te2VarA.q = new rm1(str24, arrayList12);
                                                            }
                                                            arrayList13 = p11Var3.f;
                                                            arrayList13.addAll(arrayList3);
                                                            ue2Var = new ue2(te2VarA);
                                                            e33Var = p11Var3.b;
                                                            oi6Var = p11Var3.c;
                                                            arrayList14 = p11Var3.g;
                                                            arrayList15 = p11Var3.h;
                                                            if (oi6Var instanceof ni6) {
                                                                e26Var = new f26(ue2Var, e33Var, (ni6) oi6Var, arrayList13, arrayList14, arrayList15);
                                                            } else {
                                                                if (oi6Var instanceof ji6) {
                                                                    p70.s("segmentBase must be of type SingleSegmentBase or MultiSegmentBase");
                                                                    return null;
                                                                }
                                                                e26Var = new e26(ue2Var, e33Var, (ji6) oi6Var, arrayList13, arrayList14, arrayList15);
                                                            }
                                                            arrayList10.add(e26Var);
                                                            i21 = i51 + 1;
                                                            str45 = str23;
                                                            j29 = j13;
                                                            arrayList25 = arrayList50;
                                                            str12 = str25;
                                                        }
                                                        str2 = str12;
                                                        i3 = 1;
                                                        arrayList19.add(new i8(j31, i4, arrayList10, arrayList27, arrayList29, arrayList30));
                                                        j4 = j29;
                                                        j5 = j8;
                                                        str3 = str41;
                                                        str4 = str49;
                                                        j15 = -9223372036854775807L;
                                                    } else {
                                                        i3 = 1;
                                                        str40 = str40;
                                                        arrayList25 = arrayList25;
                                                        arrayList26 = arrayList3;
                                                        str43 = str43;
                                                        str39 = str39;
                                                        j3 = j3;
                                                        arrayList17 = arrayList17;
                                                        j27 = j27;
                                                        attributeValue14 = str11;
                                                        arrayList30 = arrayList30;
                                                        arrayList32 = arrayList32;
                                                        jD3 = j7;
                                                        arrayList27 = arrayList27;
                                                        arrayList29 = arrayList29;
                                                        f3 = f3;
                                                        str28 = str28;
                                                        arrayList19 = arrayList19;
                                                        arrayList20 = arrayList20;
                                                        str41 = str41;
                                                        str = str;
                                                        str29 = str12;
                                                        j28 = j;
                                                        str42 = str42;
                                                        arrayList28 = arrayList2;
                                                        z2 = z2;
                                                        i34 = i4;
                                                        jI7 = j8;
                                                        arrayList24 = arrayList24;
                                                        str49 = str49;
                                                        arrayList = arrayList;
                                                        str50 = str10;
                                                        j29 = j29;
                                                        str51 = str9;
                                                        str53 = str8;
                                                        arrayList22 = arrayList22;
                                                        str48 = str48;
                                                        str52 = str52;
                                                    }
                                                }
                                                str52 = str52;
                                                i4 = i34;
                                                arrayList32 = arrayList32;
                                                str12 = str29;
                                                str39 = str39;
                                                str8 = str53;
                                                str9 = str51;
                                                str10 = str50;
                                                j8 = jI7;
                                                str11 = attributeValue14;
                                                arrayList2 = arrayList28;
                                                j = j28;
                                                arrayList17 = arrayList17;
                                                arrayList3 = arrayList26;
                                                j27 = j27;
                                                j3 = j3;
                                                if (pb6.F(xmlPullParser, str40)) {
                                                    arrayList10 = new ArrayList(arrayList31.size());
                                                    i21 = i2;
                                                    while (i21 < arrayList31.size()) {
                                                        arrayList11 = arrayList31;
                                                        p11 p11Var4 = (p11) arrayList11.get(i21);
                                                        te2VarA = p11Var4.a.a();
                                                        if (str45 == null) {
                                                            str23 = str45;
                                                            te2VarA.c = e33.k(arrayList25);
                                                        } else {
                                                            str23 = str45;
                                                            te2VarA.c = e33.k(arrayList25);
                                                        }
                                                        str24 = p11Var4.d;
                                                        if (str24 == null) {
                                                            str24 = str54;
                                                        }
                                                        arrayList12 = p11Var4.e;
                                                        int i52 = i21;
                                                        arrayList12.addAll(arrayList24);
                                                        ArrayList arrayList51 = arrayList25;
                                                        if (arrayList12.isEmpty()) {
                                                            i22 = i2;
                                                            while (true) {
                                                                if (i22 < arrayList12.size()) {
                                                                    qm1Var4 = (qm1) arrayList12.get(i22);
                                                                    j13 = j29;
                                                                    if (a90.c.equals(qm1Var4.y)) {
                                                                    }
                                                                    i22++;
                                                                    j29 = j13;
                                                                } else {
                                                                    j13 = j29;
                                                                    str26 = null;
                                                                }
                                                            }
                                                            if (str26 != null) {
                                                                i23 = i2;
                                                                while (i23 < arrayList12.size()) {
                                                                    qm1Var = (qm1) arrayList12.get(i23);
                                                                    String str87 = str12;
                                                                    if (!a90.b.equals(qm1Var.y)) {
                                                                    }
                                                                    i23++;
                                                                    arrayList11 = arrayList11;
                                                                    str12 = str87;
                                                                }
                                                            }
                                                            str25 = str12;
                                                            arrayList31 = arrayList11;
                                                            while (size >= 0) {
                                                                qm1Var2 = (qm1) arrayList12.get(size);
                                                                if (qm1Var2.B != null) {
                                                                    while (i24 < arrayList12.size()) {
                                                                        qm1Var3 = (qm1) arrayList12.get(i24);
                                                                        if (qm1Var3.B == null) {
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            te2VarA.q = new rm1(str24, arrayList12);
                                                        } else {
                                                            j13 = j29;
                                                            str25 = str12;
                                                            arrayList31 = arrayList11;
                                                        }
                                                        arrayList13 = p11Var4.f;
                                                        arrayList13.addAll(arrayList3);
                                                        ue2Var = new ue2(te2VarA);
                                                        e33Var = p11Var4.b;
                                                        oi6Var = p11Var4.c;
                                                        arrayList14 = p11Var4.g;
                                                        arrayList15 = p11Var4.h;
                                                        if (oi6Var instanceof ni6) {
                                                            e26Var = new f26(ue2Var, e33Var, (ni6) oi6Var, arrayList13, arrayList14, arrayList15);
                                                        } else {
                                                            if (oi6Var instanceof ji6) {
                                                                p70.s("segmentBase must be of type SingleSegmentBase or MultiSegmentBase");
                                                                return null;
                                                            }
                                                            e26Var = new e26(ue2Var, e33Var, (ji6) oi6Var, arrayList13, arrayList14, arrayList15);
                                                        }
                                                        arrayList10.add(e26Var);
                                                        i21 = i52 + 1;
                                                        str45 = str23;
                                                        j29 = j13;
                                                        arrayList25 = arrayList51;
                                                        str12 = str25;
                                                    }
                                                    str2 = str12;
                                                    i3 = 1;
                                                    arrayList19.add(new i8(j31, i4, arrayList10, arrayList27, arrayList29, arrayList30));
                                                    j4 = j29;
                                                    j5 = j8;
                                                    str3 = str41;
                                                    str4 = str49;
                                                    j15 = -9223372036854775807L;
                                                } else {
                                                    i3 = 1;
                                                    str40 = str40;
                                                    arrayList25 = arrayList25;
                                                    arrayList26 = arrayList3;
                                                    str43 = str43;
                                                    str39 = str39;
                                                    j3 = j3;
                                                    arrayList17 = arrayList17;
                                                    j27 = j27;
                                                    attributeValue14 = str11;
                                                    arrayList30 = arrayList30;
                                                    arrayList32 = arrayList32;
                                                    jD3 = j7;
                                                    arrayList27 = arrayList27;
                                                    arrayList29 = arrayList29;
                                                    f3 = f3;
                                                    str28 = str28;
                                                    arrayList19 = arrayList19;
                                                    arrayList20 = arrayList20;
                                                    str41 = str41;
                                                    str = str;
                                                    str29 = str12;
                                                    j28 = j;
                                                    str42 = str42;
                                                    arrayList28 = arrayList2;
                                                    z2 = z2;
                                                    i34 = i4;
                                                    jI7 = j8;
                                                    arrayList24 = arrayList24;
                                                    str49 = str49;
                                                    arrayList = arrayList;
                                                    str50 = str10;
                                                    j29 = j29;
                                                    str51 = str9;
                                                    str53 = str8;
                                                    arrayList22 = arrayList22;
                                                    str48 = str48;
                                                    str52 = str52;
                                                }
                                            }
                                        } else {
                                            arrayList18 = arrayList18;
                                            String str88 = str35;
                                            str28 = str28;
                                            str = str36;
                                            String str89 = str37;
                                            z2 = z2;
                                            str2 = str29;
                                            j = j28;
                                            long j46 = jI7;
                                            arrayList19 = arrayList19;
                                            arrayList20 = arrayList20;
                                            arrayList17 = arrayList17;
                                            long j47 = j29;
                                            arrayList = arrayList21;
                                            j27 = j27;
                                            j3 = j16;
                                            if (pb6.G(xmlPullParser, "EventStream")) {
                                                str3 = str89;
                                                String attributeValue31 = xmlPullParser.getAttributeValue(null, str3);
                                                String str90 = attributeValue31 == null ? "" : attributeValue31;
                                                String str91 = str38;
                                                String attributeValue32 = xmlPullParser.getAttributeValue(null, str91);
                                                String str92 = attributeValue32 == null ? "" : attributeValue32;
                                                String attributeValue33 = xmlPullParser.getAttributeValue(null, "timescale");
                                                long j48 = attributeValue33 == null ? 1L : Long.parseLong(attributeValue33);
                                                String attributeValue34 = xmlPullParser.getAttributeValue(null, "presentationTimeOffset");
                                                long j49 = attributeValue34 == null ? 0L : Long.parseLong(attributeValue34);
                                                ArrayList arrayList52 = new ArrayList();
                                                ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream(512);
                                                while (true) {
                                                    xmlPullParser.next();
                                                    if (pb6.G(xmlPullParser, "Event")) {
                                                        str6 = str88;
                                                        String attributeValue35 = xmlPullParser.getAttributeValue(null, str6);
                                                        long j50 = attributeValue35 == null ? 0L : Long.parseLong(attributeValue35);
                                                        str5 = str;
                                                        String attributeValue36 = xmlPullParser.getAttributeValue(null, str5);
                                                        long j51 = attributeValue36 == null ? -9223372036854775807L : Long.parseLong(attributeValue36);
                                                        String attributeValue37 = xmlPullParser.getAttributeValue(null, "presentationTime");
                                                        long j52 = attributeValue37 == null ? 0L : Long.parseLong(attributeValue37);
                                                        String str93 = sq7.a;
                                                        RoundingMode roundingMode = RoundingMode.DOWN;
                                                        long jW = sq7.W(j51, 1000L, j48, roundingMode);
                                                        long jW2 = sq7.W(j52 - j49, 1000000L, j48, roundingMode);
                                                        String attributeValue38 = xmlPullParser.getAttributeValue(null, "messageData");
                                                        if (attributeValue38 == null) {
                                                            attributeValue38 = null;
                                                        }
                                                        byteArrayOutputStream3.reset();
                                                        XmlSerializer xmlSerializerNewSerializer = Xml.newSerializer();
                                                        xmlSerializerNewSerializer.setOutput(byteArrayOutputStream3, StandardCharsets.UTF_8.name());
                                                        xmlPullParser.nextToken();
                                                        while (!pb6.F(xmlPullParser, "Event")) {
                                                            switch (xmlPullParser.getEventType()) {
                                                                case 0:
                                                                    j49 = j49;
                                                                    byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                    xmlSerializerNewSerializer.startDocument(null, Boolean.FALSE);
                                                                    break;
                                                                case 1:
                                                                    j49 = j49;
                                                                    byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                    xmlSerializerNewSerializer.endDocument();
                                                                    break;
                                                                case 2:
                                                                    xmlSerializerNewSerializer.startTag(xmlPullParser.getNamespace(), xmlPullParser.getName());
                                                                    int i53 = i2;
                                                                    while (i53 < xmlPullParser.getAttributeCount()) {
                                                                        xmlSerializerNewSerializer.attribute(xmlPullParser.getAttributeNamespace(i53), xmlPullParser.getAttributeName(i53), xmlPullParser.getAttributeValue(i53));
                                                                        i53++;
                                                                        byteArrayOutputStream3 = byteArrayOutputStream3;
                                                                    }
                                                                    byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                    break;
                                                                case 3:
                                                                    xmlSerializerNewSerializer.endTag(xmlPullParser.getNamespace(), xmlPullParser.getName());
                                                                    byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                    break;
                                                                case 4:
                                                                    xmlSerializerNewSerializer.text(xmlPullParser.getText());
                                                                    byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                    break;
                                                                case 5:
                                                                    xmlSerializerNewSerializer.cdsect(xmlPullParser.getText());
                                                                    byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                    break;
                                                                case 6:
                                                                    xmlSerializerNewSerializer.entityRef(xmlPullParser.getText());
                                                                    byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                    break;
                                                                case 7:
                                                                    xmlSerializerNewSerializer.ignorableWhitespace(xmlPullParser.getText());
                                                                    byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                    break;
                                                                case 8:
                                                                    xmlSerializerNewSerializer.processingInstruction(xmlPullParser.getText());
                                                                    byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                    break;
                                                                case 9:
                                                                    xmlSerializerNewSerializer.comment(xmlPullParser.getText());
                                                                    byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                    break;
                                                                case 10:
                                                                    xmlSerializerNewSerializer.docdecl(xmlPullParser.getText());
                                                                    byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                    break;
                                                                default:
                                                                    byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                    break;
                                                            }
                                                            xmlPullParser.nextToken();
                                                            byteArrayOutputStream3 = byteArrayOutputStream2;
                                                            j49 = j49;
                                                        }
                                                        j6 = j49;
                                                        byteArrayOutputStream = byteArrayOutputStream3;
                                                        xmlSerializerNewSerializer.flush();
                                                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                                                        Long lValueOf = Long.valueOf(jW2);
                                                        if (attributeValue38 != null) {
                                                            byteArray = attributeValue38.getBytes(StandardCharsets.UTF_8);
                                                        }
                                                        arrayList52.add(Pair.create(lValueOf, new ev1(str90, str92, jW, j50, byteArray)));
                                                    } else {
                                                        j6 = j49;
                                                        byteArrayOutputStream = byteArrayOutputStream3;
                                                        str5 = str;
                                                        str6 = str88;
                                                        b(xmlPullParser);
                                                    }
                                                    if (pb6.F(xmlPullParser, "EventStream")) {
                                                        long[] jArr = new long[arrayList52.size()];
                                                        ev1[] ev1VarArr = new ev1[arrayList52.size()];
                                                        for (int i54 = i2; i54 < arrayList52.size(); i54++) {
                                                            Pair pair = (Pair) arrayList52.get(i54);
                                                            jArr[i54] = ((Long) pair.first).longValue();
                                                            ev1VarArr[i54] = (ev1) pair.second;
                                                        }
                                                        arrayList20.add(new lv1(str90, str92, jArr, ev1VarArr));
                                                        str = str5;
                                                        j4 = j47;
                                                        str38 = str91;
                                                        j5 = j46;
                                                        j15 = -9223372036854775807L;
                                                        str4 = str6;
                                                    } else {
                                                        str90 = str90;
                                                        str92 = str92;
                                                        str88 = str6;
                                                        str = str5;
                                                        byteArrayOutputStream3 = byteArrayOutputStream;
                                                        str91 = str91;
                                                        j49 = j6;
                                                        str3 = str3;
                                                        arrayList19 = arrayList19;
                                                        j48 = j48;
                                                    }
                                                }
                                            } else {
                                                arrayList19 = arrayList19;
                                                String str94 = str38;
                                                str3 = str89;
                                                if (pb6.G(xmlPullParser, "SegmentBase")) {
                                                    oi6VarQ2 = o(xmlPullParser, null);
                                                    arrayList20 = arrayList20;
                                                    j4 = j47;
                                                    str38 = str94;
                                                    j5 = j46;
                                                    j15 = -9223372036854775807L;
                                                    str4 = str88;
                                                } else if (pb6.G(xmlPullParser, "SegmentList")) {
                                                    j15 = -9223372036854775807L;
                                                    long jD9 = d(xmlPullParser, -9223372036854775807L);
                                                    arrayList20 = arrayList20;
                                                    str38 = str94;
                                                    str4 = str88;
                                                    oi6VarQ2 = p(xmlPullParser, null, j47, j46, j2, jD9, j);
                                                    j = j;
                                                    j5 = j46;
                                                    j4 = j47;
                                                    j30 = jD9;
                                                } else {
                                                    arrayList20 = arrayList20;
                                                    j4 = j47;
                                                    str38 = str94;
                                                    j5 = j46;
                                                    j15 = -9223372036854775807L;
                                                    str4 = str88;
                                                    if (pb6.G(xmlPullParser, str39)) {
                                                        long jD10 = d(xmlPullParser, -9223372036854775807L);
                                                        c33 c33Var = e33.y;
                                                        oi6VarQ2 = q(xmlPullParser, null, g06.B, j4, j5, j2, jD10, j);
                                                        j30 = jD10;
                                                    } else if (pb6.G(xmlPullParser, "AssetIdentifier")) {
                                                        h(xmlPullParser, "AssetIdentifier");
                                                    } else {
                                                        b(xmlPullParser);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    if (pb6.F(xmlPullParser, obj)) {
                                        Pair pairCreate2 = Pair.create(new m25(attributeValue11, jI6, arrayList19, arrayList20), Long.valueOf(j5));
                                        m25 m25Var = (m25) pairCreate2.first;
                                        if (m25Var.b != j15) {
                                            long jLongValue = ((Long) pairCreate2.second).longValue();
                                            j14 = jLongValue == j15 ? j15 : jLongValue + m25Var.b;
                                            arrayList16 = arrayList16;
                                            arrayList16.add(m25Var);
                                        } else {
                                            if (!zEquals) {
                                                throw b15.b("Unable to determine start of period " + arrayList16.size(), null);
                                            }
                                            arrayList16 = arrayList16;
                                            i28 = i3;
                                            j14 = j3;
                                        }
                                        j16 = j14;
                                    } else {
                                        obj = obj;
                                        jI7 = j5;
                                        j16 = j3;
                                        arrayList17 = arrayList17;
                                        j27 = j27;
                                        arrayList21 = arrayList;
                                        arrayList18 = arrayList18;
                                        str35 = str4;
                                        str29 = str2;
                                        str28 = str28;
                                        arrayList19 = arrayList19;
                                        arrayList20 = arrayList20;
                                        str36 = str;
                                        j29 = j4;
                                        j28 = j;
                                        z2 = z2;
                                        jD2 = j2;
                                        str37 = str3;
                                    }
                                }
                            } else {
                                z2 = z2;
                                j = j28;
                                j15 = j18;
                                arrayList17 = arrayList17;
                                j27 = j27;
                                j16 = j16;
                                arrayList16 = arrayList16;
                                b(xmlPullParser);
                            }
                            jD = j27;
                        }
                        if (pb6.F(xmlPullParser, "MPD")) {
                            if (jI == j15) {
                                if (j16 != j15) {
                                    jI = j16;
                                } else if (!zEquals) {
                                    throw b15.b("Unable to determine duration of static manifest.", null);
                                }
                            }
                            if (arrayList16.isEmpty()) {
                                throw b15.b("No periods found.", null);
                            }
                            return new o11(jR, jI, jI2, zEquals, jI3, j, jI5, jR2, ec5Var, hi4Var, s54Var, uriO, arrayList16);
                        }
                        arrayList16 = arrayList16;
                        jI4 = j;
                        j15 = j15;
                        i25 = i2;
                        i = i3;
                        j16 = j16;
                        arrayList17 = arrayList17;
                        arrayListY = arrayListY;
                        z2 = z2;
                        str27 = null;
                    }
                }
                arrayList16 = arrayList16;
                if (pb6.F(xmlPullParser, "MPD")) {
                    if (jI == j15) {
                        if (j16 != j15) {
                            jI = j16;
                        } else if (!zEquals) {
                            throw b15.b("Unable to determine duration of static manifest.", null);
                        }
                    }
                    if (arrayList16.isEmpty()) {
                        return new o11(jR, jI, jI2, zEquals, jI3, j, jI5, jR2, ec5Var, hi4Var, s54Var, uriO, arrayList16);
                    }
                    throw b15.b("No periods found.", null);
                }
                arrayList16 = arrayList16;
                jI4 = j;
                j15 = j15;
                i25 = i2;
                i = i3;
                j16 = j16;
                arrayList17 = arrayList17;
                arrayListY = arrayListY;
                z2 = z2;
                str27 = null;
            }
            j = jI4;
            if (pb6.F(xmlPullParser, "MPD")) {
                if (jI == j15) {
                    if (j16 != j15) {
                        jI = j16;
                    } else if (!zEquals) {
                        throw b15.b("Unable to determine duration of static manifest.", null);
                    }
                }
                if (arrayList16.isEmpty()) {
                    return new o11(jR, jI, jI2, zEquals, jI3, j, jI5, jR2, ec5Var, hi4Var, s54Var, uriO, arrayList16);
                }
                throw b15.b("No periods found.", null);
            }
            arrayList16 = arrayList16;
            jI4 = j;
            j15 = j15;
            i25 = i2;
            i = i3;
            j16 = j16;
            arrayList17 = arrayList17;
            arrayListY = arrayListY;
            z2 = z2;
            str27 = null;
        }
    }

    public static rl5 l(XmlPullParser xmlPullParser, String str, String str2) {
        long j;
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        String attributeValue2 = xmlPullParser.getAttributeValue(null, str2);
        long j2 = -1;
        if (attributeValue2 != null) {
            String[] strArrSplit = attributeValue2.split("-");
            j = Long.parseLong(strArrSplit[0]);
            if (strArrSplit.length == 2) {
                j2 = (Long.parseLong(strArrSplit[1]) - j) + 1;
            }
        } else {
            j = 0;
        }
        return new rl5(j, attributeValue, j2);
    }

    public static int m(String str) {
        if (str != null) {
            switch (str) {
                case "subtitle":
                case "forced_subtitle":
                case "forced-subtitle":
                    return 128;
                case "description":
                    return 512;
                case "enhanced-audio-intelligibility":
                    return 2048;
                case "alternate":
                    return 2;
                case "dub":
                    return 16;
                case "main":
                    return 1;
                case "sign":
                    return 256;
                case "caption":
                    return 64;
                case "commentary":
                    return 8;
                case "emergency":
                    return 32;
                case "supplementary":
                    return 4;
            }
        }
        return 0;
    }

    public static int n(ArrayList arrayList) {
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (ml6.l("http://dashif.org/guidelines/trickmode", ((je1) arrayList.get(i2)).a)) {
                i = 16384;
            }
        }
        return i;
    }

    public static ni6 o(XmlPullParser xmlPullParser, ni6 ni6Var) throws XmlPullParserException, IOException {
        long j = ni6Var != null ? ((oi6) ni6Var).b : 1L;
        String attributeValue = xmlPullParser.getAttributeValue(null, "timescale");
        if (attributeValue != null) {
            j = Long.parseLong(attributeValue);
        }
        long j2 = j;
        long j3 = ni6Var != null ? ((oi6) ni6Var).c : 0L;
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "presentationTimeOffset");
        if (attributeValue2 != null) {
            j3 = Long.parseLong(attributeValue2);
        }
        long j4 = j3;
        long j5 = ni6Var != null ? ni6Var.d : 0L;
        long j6 = ni6Var != null ? ni6Var.e : 0L;
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "indexRange");
        if (attributeValue3 != null) {
            String[] strArrSplit = attributeValue3.split("-");
            j5 = Long.parseLong(strArrSplit[0]);
            j6 = (Long.parseLong(strArrSplit[1]) - j5) + 1;
        }
        long j7 = j6;
        long j8 = j5;
        rl5 rl5VarL = ni6Var != null ? ((oi6) ni6Var).a : null;
        while (true) {
            xmlPullParser.next();
            if (pb6.G(xmlPullParser, "Initialization")) {
                rl5VarL = l(xmlPullParser, "sourceURL", "range");
            } else {
                b(xmlPullParser);
            }
            rl5 rl5Var = rl5VarL;
            if (pb6.F(xmlPullParser, "SegmentBase")) {
                return new ni6(rl5Var, j2, j4, j8, j7);
            }
            rl5VarL = rl5Var;
        }
    }

    public static ki6 p(XmlPullParser xmlPullParser, ki6 ki6Var, long j, long j2, long j3, long j4, long j5) throws XmlPullParserException, IOException {
        long j6 = ki6Var != null ? ((oi6) ki6Var).b : 1L;
        List arrayList = null;
        String attributeValue = xmlPullParser.getAttributeValue(null, "timescale");
        if (attributeValue != null) {
            j6 = Long.parseLong(attributeValue);
        }
        long j7 = j6;
        long j8 = ki6Var != null ? ((oi6) ki6Var).c : 0L;
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "presentationTimeOffset");
        if (attributeValue2 != null) {
            j8 = Long.parseLong(attributeValue2);
        }
        long j9 = j8;
        long j10 = ki6Var != null ? ((ji6) ki6Var).e : -9223372036854775807L;
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "duration");
        if (attributeValue3 != null) {
            j10 = Long.parseLong(attributeValue3);
        }
        long j11 = j10;
        long j12 = ki6Var != null ? ((ji6) ki6Var).d : 1L;
        String attributeValue4 = xmlPullParser.getAttributeValue(null, "startNumber");
        if (attributeValue4 != null) {
            j12 = Long.parseLong(attributeValue4);
        }
        long j13 = j12;
        long j14 = j4 == -9223372036854775807L ? j3 : j4;
        long j15 = j14 == Long.MAX_VALUE ? -9223372036854775807L : j14;
        rl5 rl5VarL = null;
        List listS = null;
        do {
            xmlPullParser.next();
            if (pb6.G(xmlPullParser, "Initialization")) {
                rl5VarL = l(xmlPullParser, "sourceURL", "range");
            } else if (pb6.G(xmlPullParser, "SegmentTimeline")) {
                listS = s(xmlPullParser, j7, j2);
            } else if (pb6.G(xmlPullParser, "SegmentURL")) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(l(xmlPullParser, "media", "mediaRange"));
            } else {
                b(xmlPullParser);
            }
        } while (!pb6.F(xmlPullParser, "SegmentList"));
        if (ki6Var != null) {
            if (rl5VarL == null) {
                rl5VarL = ((oi6) ki6Var).a;
            }
            if (listS == null) {
                listS = ((ji6) ki6Var).f;
            }
            if (arrayList == null) {
                arrayList = ki6Var.j;
            }
        }
        return new ki6(rl5VarL, j7, j9, j13, j11, listS, j15, arrayList, sq7.O(j5), sq7.O(j));
    }

    public static li6 q(XmlPullParser xmlPullParser, li6 li6Var, List list, long j, long j2, long j3, long j4, long j5) throws XmlPullParserException, IOException {
        long j6;
        long j7 = li6Var != null ? ((oi6) li6Var).b : 1L;
        rl5 rl5VarL = null;
        String attributeValue = xmlPullParser.getAttributeValue(null, "timescale");
        if (attributeValue != null) {
            j7 = Long.parseLong(attributeValue);
        }
        long j8 = j7;
        long j9 = li6Var != null ? ((oi6) li6Var).c : 0L;
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "presentationTimeOffset");
        if (attributeValue2 != null) {
            j9 = Long.parseLong(attributeValue2);
        }
        long j10 = j9;
        long j11 = li6Var != null ? ((ji6) li6Var).e : -9223372036854775807L;
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "duration");
        if (attributeValue3 != null) {
            j11 = Long.parseLong(attributeValue3);
        }
        long j12 = j11;
        long j13 = li6Var != null ? ((ji6) li6Var).d : 1L;
        String attributeValue4 = xmlPullParser.getAttributeValue(null, "startNumber");
        if (attributeValue4 != null) {
            j13 = Long.parseLong(attributeValue4);
        }
        long j14 = j13;
        int i = 0;
        while (true) {
            if (i >= list.size()) {
                j6 = -1;
                break;
            }
            je1 je1Var = (je1) list.get(i);
            if (ml6.l("http://dashif.org/guidelines/last-segment-number", je1Var.a)) {
                j6 = Long.parseLong(je1Var.b);
                break;
            }
            i++;
        }
        long j15 = j6;
        long j16 = j4 == -9223372036854775807L ? j3 : j4;
        long j17 = j16 == Long.MAX_VALUE ? -9223372036854775807L : j16;
        zu4 zu4VarT = t(xmlPullParser, "media", li6Var != null ? li6Var.k : null);
        zu4 zu4VarT2 = t(xmlPullParser, "initialization", li6Var != null ? li6Var.j : null);
        List listS = null;
        do {
            xmlPullParser.next();
            if (pb6.G(xmlPullParser, "Initialization")) {
                rl5VarL = l(xmlPullParser, "sourceURL", "range");
            } else if (pb6.G(xmlPullParser, "SegmentTimeline")) {
                listS = s(xmlPullParser, j8, j2);
            } else {
                b(xmlPullParser);
            }
        } while (!pb6.F(xmlPullParser, "SegmentTemplate"));
        if (li6Var != null) {
            if (rl5VarL == null) {
                rl5VarL = ((oi6) li6Var).a;
            }
            if (listS == null) {
                listS = ((ji6) li6Var).f;
            }
        }
        return new li6(rl5VarL, j8, j10, j14, j15, j12, listS, j17, zu4VarT2, zu4VarT, sq7.O(j5), sq7.O(j));
    }

    public static ArrayList s(XmlPullParser xmlPullParser, long j, long j2) throws XmlPullParserException, IOException {
        long j3;
        ArrayList arrayList = new ArrayList();
        long jA = 0;
        long j4 = -9223372036854775807L;
        boolean z2 = false;
        int i = 0;
        do {
            xmlPullParser.next();
            if (pb6.G(xmlPullParser, "S")) {
                String attributeValue = xmlPullParser.getAttributeValue(null, "t");
                long j5 = attributeValue == null ? -9223372036854775807L : Long.parseLong(attributeValue);
                if (z2) {
                    int i2 = i;
                    j3 = j5;
                    jA = a(arrayList, jA, j4, i2, j3);
                } else {
                    j3 = j5;
                }
                if (j3 != -9223372036854775807L) {
                    jA = j3;
                }
                String attributeValue2 = xmlPullParser.getAttributeValue(null, "d");
                j4 = attributeValue2 == null ? -9223372036854775807L : Long.parseLong(attributeValue2);
                String attributeValue3 = xmlPullParser.getAttributeValue(null, "r");
                i = attributeValue3 == null ? 0 : Integer.parseInt(attributeValue3);
                z2 = true;
            } else {
                b(xmlPullParser);
            }
        } while (!pb6.F(xmlPullParser, "SegmentTimeline"));
        if (z2) {
            String str = sq7.a;
            a(arrayList, jA, j4, i, sq7.W(j2, j, 1000L, RoundingMode.DOWN));
        }
        return arrayList;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:30:0x00fc. Please report as an issue. */
    public static zu4 t(XmlPullParser xmlPullParser, String str, zu4 zu4Var) {
        String strSubstring;
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        if (attributeValue == null) {
            return zu4Var;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        arrayList.add("");
        int length = 0;
        while (length < attributeValue.length()) {
            int iIndexOf = attributeValue.indexOf("$", length);
            if (iIndexOf == -1) {
                arrayList.set(arrayList2.size(), ((String) arrayList.get(arrayList2.size())) + attributeValue.substring(length));
                length = attributeValue.length();
            } else if (iIndexOf != length) {
                arrayList.set(arrayList2.size(), ((String) arrayList.get(arrayList2.size())) + attributeValue.substring(length, iIndexOf));
                length = iIndexOf;
            } else if (attributeValue.startsWith("$$", length)) {
                arrayList.set(arrayList2.size(), ((String) arrayList.get(arrayList2.size())) + "$");
                length += 2;
            } else {
                arrayList3.add("");
                int i = length + 1;
                int iIndexOf2 = attributeValue.indexOf("$", i);
                String strSubstring2 = attributeValue.substring(i, iIndexOf2);
                if (strSubstring2.equals("RepresentationID")) {
                    arrayList2.add(1);
                } else {
                    int iIndexOf3 = strSubstring2.indexOf("%0");
                    if (iIndexOf3 != -1) {
                        strSubstring = strSubstring2.substring(iIndexOf3);
                        if (!strSubstring.endsWith("d") && !strSubstring.endsWith("x") && !strSubstring.endsWith("X")) {
                            strSubstring = strSubstring.concat("d");
                        }
                        strSubstring2 = strSubstring2.substring(0, iIndexOf3);
                    } else {
                        strSubstring = "%01d";
                    }
                    switch (strSubstring2) {
                        case "Number":
                            arrayList2.add(2);
                            break;
                        case "Time":
                            arrayList2.add(4);
                            break;
                        case "Bandwidth":
                            arrayList2.add(3);
                            break;
                        default:
                            p70.s("Invalid template: ".concat(attributeValue));
                            return null;
                    }
                    arrayList3.set(arrayList2.size() - 1, strSubstring);
                }
                arrayList.add("");
                length = iIndexOf2 + 1;
            }
        }
        return new zu4(arrayList, arrayList2, arrayList3, 11);
    }

    public final Object r(Uri uri, a31 a31Var) throws IOException {
        try {
            XmlPullParser xmlPullParserNewPullParser = this.x.newPullParser();
            xmlPullParserNewPullParser.setInput(a31Var, null);
            if (xmlPullParserNewPullParser.next() == 2 && "MPD".equals(xmlPullParserNewPullParser.getName())) {
                return k(xmlPullParserNewPullParser, uri);
            }
            throw b15.b("inputStream does not contain a valid media presentation description", null);
        } catch (XmlPullParserException e) {
            if (e.getDetail() instanceof IOException) {
                throw ((IOException) e.getDetail());
            }
            throw b15.b(null, e);
        }
    }
}
