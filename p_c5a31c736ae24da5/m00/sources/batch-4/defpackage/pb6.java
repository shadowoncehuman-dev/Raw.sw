package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import android.widget.FrameLayout;
import com.facebook.react.bridge.ReadableArray;
import io.sentry.a2;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import org.json.JSONObject;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class pb6 {
    public static final int[] a = {1, 2, 2, 2, 2, 3, 3, 4, 4, 5, 6, 6, 6, 7, 8, 8};
    public static final int[] b = {-1, 8000, 16000, 32000, -1, -1, 11025, 22050, 44100, -1, -1, 12000, 24000, 48000, -1, -1};
    public static final int[] c = {64, 112, 128, 192, 224, 256, 384, 448, 512, 640, 768, 896, 1024, 1152, 1280, 1536, 1920, 2048, 2304, 2560, 2688, 2816, 2823, 2944, 3072, 3840, 4096, 6144, 7680};
    public static final int[] d = {8000, 16000, 32000, 64000, 128000, 22050, 44100, 88200, 176400, 352800, 12000, 24000, 48000, 96000, 192000, 384000};
    public static final int[] e = {5, 8, 10, 12};
    public static final int[] f = {6, 9, 12, 15};
    public static final int[] g = {2, 4, 6, 8};
    public static final int[] h = {9, 11, 13, 16};
    public static final int[] i = {5, 8, 10, 12};
    public static final ic3 j = new ic3("NO_VALUE", 1);
    public static aq1 k;

    public static String A(Context context) throws IOException {
        Object objValueOf;
        String string;
        String strReplaceFirst = null;
        if (context != null) {
            Bundle bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
            if (bundle.containsKey("expo.modules.updates.EXPO_RUNTIME_VERSION")) {
                jz5 jz5Var = iz5.a;
                nh3 nh3VarB = jz5Var.b(Object.class);
                if (nh3VarB.equals(jz5Var.b(String.class))) {
                    objValueOf = bundle.getString("expo.modules.updates.EXPO_RUNTIME_VERSION");
                } else if (nh3VarB.equals(jz5Var.b(Boolean.TYPE))) {
                    objValueOf = Boolean.valueOf(bundle.getBoolean("expo.modules.updates.EXPO_RUNTIME_VERSION"));
                } else {
                    objValueOf = nh3VarB.equals(jz5Var.b(Integer.TYPE)) ? Integer.valueOf(bundle.getInt("expo.modules.updates.EXPO_RUNTIME_VERSION")) : bundle.get("expo.modules.updates.EXPO_RUNTIME_VERSION");
                }
            } else {
                objValueOf = null;
            }
            if (objValueOf != null && (string = objValueOf.toString()) != null) {
                Pattern patternCompile = Pattern.compile("^string:");
                patternCompile.getClass();
                strReplaceFirst = patternCompile.matcher(string).replaceFirst("");
                strReplaceFirst.getClass();
            }
        }
        if (context == null || !t73.d(strReplaceFirst, "file:fingerprint")) {
            return strReplaceFirst;
        }
        InputStream inputStreamOpen = context.getAssets().open("fingerprint");
        try {
            inputStreamOpen.getClass();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen, qf0.a), 8192);
            try {
                String strZ = e74.z(bufferedReader);
                bufferedReader.close();
                inputStreamOpen.close();
                return strZ;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    qj8.f(bufferedReader, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                qj8.f(inputStreamOpen, th3);
                throw th4;
            }
        }
    }

    public static final int C(pj6 pj6Var, pj6[] pj6VarArr) {
        pj6VarArr.getClass();
        int iHashCode = (pj6Var.a().hashCode() * 31) + Arrays.hashCode(pj6VarArr);
        a3 a3Var = new a3(pj6Var);
        int iHashCode2 = 1;
        int i2 = 1;
        while (true) {
            int iHashCode3 = 0;
            if (!a3Var.hasNext()) {
                break;
            }
            int i3 = i2 * 31;
            String strA = ((pj6) a3Var.next()).a();
            if (strA != null) {
                iHashCode3 = strA.hashCode();
            }
            i2 = i3 + iHashCode3;
        }
        a3 a3Var2 = new a3(pj6Var);
        while (a3Var2.hasNext()) {
            int i4 = iHashCode2 * 31;
            a51 a51VarK = ((pj6) a3Var2.next()).k();
            iHashCode2 = i4 + (a51VarK != null ? a51VarK.hashCode() : 0);
        }
        return (((iHashCode * 31) + i2) * 31) + iHashCode2;
    }

    public static final void D(wd7 wd7Var, String str) {
        wd7Var.p("Trailing comma before the end of JSON ".concat(str), wd7Var.y - 1, "Trailing commas are non-complaint JSON and not allowed by default. Use 'allowTrailingComma = true' in 'Json {}' builder to support them.");
        throw null;
    }

    public static String E(rf0 rf0Var, qa3 qa3Var) {
        if (rf0Var.a(qa3Var)) {
            return null;
        }
        return rf0Var.getDescription();
    }

    public static boolean F(XmlPullParser xmlPullParser, String str) {
        return xmlPullParser.getEventType() == 3 && xmlPullParser.getName().equals(str);
    }

    public static boolean G(XmlPullParser xmlPullParser, String str) {
        return xmlPullParser.getEventType() == 2 && xmlPullParser.getName().equals(str);
    }

    public static boolean H(Map map, Map map2) {
        map.getClass();
        if (map2 == null) {
            return true;
        }
        Set setKeySet = map.keySet();
        ArrayList arrayList = new ArrayList(il0.j0(setKeySet, 10));
        Iterator it = setKeySet.iterator();
        while (it.hasNext()) {
            String lowerCase = ((String) it.next()).toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            arrayList.add(m17.O0(lowerCase).toString());
        }
        Set setF1 = gl0.f1(arrayList);
        Set setO = ml6.O("host");
        Set setKeySet2 = map2.keySet();
        ArrayList arrayList2 = new ArrayList(il0.j0(setKeySet2, 10));
        Iterator it2 = setKeySet2.iterator();
        while (it2.hasNext()) {
            String lowerCase2 = ((String) it2.next()).toLowerCase(Locale.ROOT);
            lowerCase2.getClass();
            arrayList2.add(m17.O0(lowerCase2).toString());
        }
        if (!arrayList2.isEmpty()) {
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                if (setO.contains((String) it3.next())) {
                    return false;
                }
            }
        }
        if (arrayList2.isEmpty()) {
            return true;
        }
        Iterator it4 = arrayList2.iterator();
        while (it4.hasNext()) {
            if (!setF1.contains((String) it4.next())) {
                return false;
            }
        }
        return true;
    }

    public static ln7 I(ln7 ln7Var) {
        ln7Var.getClass();
        sc1 sc1VarQ = pr2.q(ln7Var, false);
        if (sc1VarQ != null) {
            return sc1VarQ;
        }
        bq6 bq6VarJ = J(ln7Var);
        return bq6VarJ != null ? bq6VarJ : ln7Var.h0(false);
    }

    public static final bq6 J(ln7 ln7Var) {
        o73 o73Var;
        eh7 eh7VarL = ln7Var.L();
        o73 o73Var2 = eh7VarL instanceof o73 ? (o73) eh7VarL : null;
        if (o73Var2 != null) {
            LinkedHashSet<vn3> linkedHashSet = o73Var2.b;
            ArrayList arrayList = new ArrayList(il0.j0(linkedHashSet, 10));
            boolean z = false;
            for (vn3 vn3VarI : linkedHashSet) {
                if (oi7.e(vn3VarI)) {
                    vn3VarI = I(vn3VarI.d0());
                    z = true;
                }
                arrayList.add(vn3VarI);
            }
            if (z) {
                vn3 vn3VarI2 = o73Var2.a;
                if (vn3VarI2 == null) {
                    vn3VarI2 = null;
                } else if (oi7.e(vn3VarI2)) {
                    vn3VarI2 = I(vn3VarI2.d0());
                }
                arrayList.isEmpty();
                LinkedHashSet linkedHashSet2 = new LinkedHashSet(arrayList);
                linkedHashSet2.hashCode();
                o73Var = new o73(linkedHashSet2);
                o73Var.a = vn3VarI2;
            } else {
                o73Var = null;
            }
            if (o73Var != null) {
                return o73Var.e();
            }
        }
        return null;
    }

    public static final CharSequence K(int i2, CharSequence charSequence) {
        charSequence.getClass();
        if (charSequence.length() >= 200) {
            if (i2 != -1) {
                int i3 = i2 - 30;
                int i4 = i2 + 30;
                String str = i3 <= 0 ? "" : ".....";
                String str2 = i4 >= charSequence.length() ? "" : ".....";
                StringBuilder sbM = bv0.m(str);
                if (i3 < 0) {
                    i3 = 0;
                }
                int length = charSequence.length();
                if (i4 > length) {
                    i4 = length;
                }
                sbM.append(charSequence.subSequence(i3, i4).toString());
                sbM.append(str2);
                return sbM.toString();
            }
            int length2 = charSequence.length() - 60;
            if (length2 > 0) {
                return "....." + charSequence.subSequence(length2, charSequence.length()).toString();
            }
        }
        return charSequence;
    }

    public static int L(be0 be0Var, int[] iArr) {
        int i2 = 0;
        for (int i3 = 0; i3 < 3 && be0Var.h(); i3++) {
            i2++;
        }
        int i4 = 0;
        for (int i5 = 0; i5 < i2; i5++) {
            i4 += 1 << iArr[i5];
        }
        return be0Var.i(iArr[i2]) + i4;
    }

    public static void N(ws5 ws5Var, FrameLayout frameLayout, int i2, ReadableArray readableArray) {
        if (frameLayout == null) {
            a66.m("Required value was null.");
            return;
        }
        if (i2 == 1) {
            if (readableArray != null) {
                Q(ws5Var, frameLayout, readableArray);
                return;
            } else {
                a66.m("Required value was null.");
                return;
            }
        }
        if (i2 == 2) {
            if (readableArray != null) {
                ws5Var.scrollToEnd(frameLayout, new ys5(readableArray.getBoolean(0)));
                return;
            } else {
                a66.m("Required value was null.");
                return;
            }
        }
        if (i2 == 3) {
            ws5Var.flashScrollIndicators(frameLayout);
            return;
        }
        throw new IllegalArgumentException("Unsupported command " + i2 + " received by " + ws5Var.getClass().getSimpleName() + ".");
    }

    public static void O(ws5 ws5Var, FrameLayout frameLayout, String str, ReadableArray readableArray) {
        if (frameLayout == null) {
            a66.m("Required value was null.");
            return;
        }
        int iHashCode = str.hashCode();
        if (iHashCode != -402165208) {
            if (iHashCode != 28425985) {
                if (iHashCode == 2055114131 && str.equals("scrollToEnd")) {
                    if (readableArray != null) {
                        ws5Var.scrollToEnd(frameLayout, new ys5(readableArray.getBoolean(0)));
                        return;
                    } else {
                        a66.m("Required value was null.");
                        return;
                    }
                }
            } else if (str.equals("flashScrollIndicators")) {
                ws5Var.flashScrollIndicators(frameLayout);
                return;
            }
        } else if (str.equals("scrollTo")) {
            if (readableArray != null) {
                Q(ws5Var, frameLayout, readableArray);
                return;
            } else {
                a66.m("Required value was null.");
                return;
            }
        }
        p70.s(dr0.k("Unsupported command ", str, " received by ", ws5Var.getClass().getSimpleName(), "."));
    }

    public static long P(long j2, long j3) {
        int iNumberOfLeadingZeros = Long.numberOfLeadingZeros(~j3) + Long.numberOfLeadingZeros(j3) + Long.numberOfLeadingZeros(~j2) + Long.numberOfLeadingZeros(j2);
        if (iNumberOfLeadingZeros > 65) {
            return j2 * j3;
        }
        long j4 = ((j2 ^ j3) >>> 63) + Long.MAX_VALUE;
        if (!((iNumberOfLeadingZeros < 64) | ((j3 == Long.MIN_VALUE) & (j2 < 0)))) {
            long j5 = j2 * j3;
            if (j2 == 0 || j5 / j2 == j3) {
                return j5;
            }
        }
        return j4;
    }

    public static void Q(ws5 ws5Var, Object obj, ReadableArray readableArray) {
        ws5Var.scrollTo(obj, new xs5(Math.round(ak4.E((float) readableArray.getDouble(0))), Math.round(ak4.E((float) readableArray.getDouble(1))), readableArray.getBoolean(2)));
    }

    public static final void S(wd7 wd7Var, Number number) {
        wd7.q(wd7Var, "Unexpected special floating-point value " + number + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification", 0, 2);
        throw null;
    }

    public static final String T(pj6 pj6Var) {
        return gl0.H0(j93.Y(0, pj6Var.d()), ", ", pj6Var.a() + '(', ")", new i1(19, pj6Var), 24);
    }

    public static final String U(byte b2) {
        if (b2 == 1) {
            return "quotation mark '\"'";
        }
        if (b2 == 2) {
            return "string escape sequence '\\'";
        }
        if (b2 == 4) {
            return "comma ','";
        }
        if (b2 == 5) {
            return "colon ':'";
        }
        if (b2 == 6) {
            return "start of the object '{'";
        }
        if (b2 == 7) {
            return "end of the object '}'";
        }
        if (b2 == 8) {
            return "start of the array '['";
        }
        if (b2 == 9) {
            return "end of the array ']'";
        }
        if (b2 == 10) {
            return "end of the input";
        }
        return b2 == 127 ? "invalid token" : "valid token";
    }

    public static final String V(Number number, String str, String str2) {
        return "Unexpected special floating-point value " + number + " with key " + str + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: " + ((Object) K(-1, str2));
    }

    public static final bq6 W(bq6 bq6Var, bq6 bq6Var2) {
        bq6Var.getClass();
        bq6Var2.getClass();
        return a51.n(bq6Var) ? bq6Var : new v0(bq6Var, bq6Var2);
    }

    public static void X(Parcel parcel, Parcelable parcelable) {
        if (parcelable == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcelable.writeToParcel(parcel, 0);
        }
    }

    public static final td3 a(Number number, String str) {
        return new td3("Unexpected special floating-point value " + number + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: " + ((Object) K(-1, str)));
    }

    public static final td3 b(pj6 pj6Var) {
        pj6Var.getClass();
        return new td3("Value of type '" + pj6Var.a() + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + pj6Var.k() + "'.\nUse 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
    }

    public static final kd3 c(int i2, CharSequence charSequence, String str) {
        charSequence.getClass();
        return d(i2, str + "\nJSON input: " + ((Object) K(i2, charSequence)));
    }

    public static final kd3 d(int i2, String str) {
        if (i2 >= 0) {
            str = "Unexpected JSON token at offset " + i2 + ": " + str;
        }
        return new kd3(str);
    }

    public static final pn6 e(c60 c60Var) {
        if (c60Var == c60.x) {
            return new pn6(0, c60Var);
        }
        jf4.o(c60Var, "replay or extraBufferCapacity must be positive with non-default onBufferOverflow strategy ");
        return null;
    }

    public static final void f(Object[] objArr, long j2, Object obj) {
        objArr[((int) j2) & (objArr.length - 1)] = obj;
    }

    public static void g(StringBuilder sb, String str) {
        str.getClass();
        sb.append('\"');
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt == '\n') {
                sb.append("%0A");
            } else if (cCharAt == '\r') {
                sb.append("%0D");
            } else if (cCharAt == '\"') {
                sb.append("%22");
            } else {
                sb.append(cCharAt);
            }
        }
        sb.append('\"');
    }

    public static final byte h(char c2) {
        if (c2 < '~') {
            return ef0.b[c2];
        }
        return (byte) 0;
    }

    public static long i(long j2, long j3) {
        long j4 = j2 + j3;
        if (((j2 ^ j3) < 0) || ((j2 ^ j4) >= 0)) {
            return j4;
        }
        throw new ArithmeticException(pa3.m(bv0.l(j2, "overflow: checkedAdd(", ", "), j3, ")"));
    }

    public static Bitmap j(byte[] bArr, int i2, int i3) throws IOException {
        BitmapFactory.Options options;
        int i4 = 0;
        if (i3 != -1) {
            options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeByteArray(bArr, 0, i2, options);
            options.inJustDecodeBounds = false;
            options.inSampleSize = 1;
            for (int iMax = Math.max(options.outWidth, options.outHeight); iMax > i3; iMax /= 2) {
                options.inSampleSize *= 2;
            }
        } else {
            options = null;
        }
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, i2, options);
        if (options != null) {
            options.inSampleSize = 1;
        }
        if (bitmapDecodeByteArray == null) {
            throw b15.a(new IllegalStateException(), "Could not decode image data");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            yw1 yw1Var = new yw1(byteArrayInputStream);
            byteArrayInputStream.close();
            switch (yw1Var.d(1, "Orientation")) {
                case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                case ma5.LONG_FIELD_NUMBER /* 4 */:
                    i4 = 180;
                    break;
                case ma5.STRING_FIELD_NUMBER /* 5 */:
                case ma5.BYTES_FIELD_NUMBER /* 8 */:
                    i4 = 270;
                    break;
                case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                    i4 = 90;
                    break;
            }
            if (i4 == 0) {
                return bitmapDecodeByteArray;
            }
            Matrix matrix = new Matrix();
            matrix.postRotate(i4);
            return Bitmap.createBitmap(bitmapDecodeByteArray, 0, 0, bitmapDecodeByteArray.getWidth(), bitmapDecodeByteArray.getHeight(), matrix, false);
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    public static void k(ArrayList arrayList) {
        HashMap map = new HashMap(arrayList.size());
        Iterator it = arrayList.iterator();
        while (true) {
            int i2 = 0;
            if (!it.hasNext()) {
                Iterator it2 = map.values().iterator();
                while (it2.hasNext()) {
                    for (yz0 yz0Var : (Set) it2.next()) {
                        for (xd1 xd1Var : yz0Var.a.c) {
                            if (xd1Var.c == 0) {
                                Set<yz0> set = (Set) map.get(new zz0(xd1Var.a, xd1Var.b == 2));
                                if (set != null) {
                                    for (yz0 yz0Var2 : set) {
                                        yz0Var.b.add(yz0Var2);
                                        yz0Var2.c.add(yz0Var);
                                    }
                                }
                            }
                        }
                    }
                }
                HashSet<yz0> hashSet = new HashSet();
                Iterator it3 = map.values().iterator();
                while (it3.hasNext()) {
                    hashSet.addAll((Set) it3.next());
                }
                HashSet hashSet2 = new HashSet();
                for (yz0 yz0Var3 : hashSet) {
                    if (yz0Var3.c.isEmpty()) {
                        hashSet2.add(yz0Var3);
                    }
                }
                while (!hashSet2.isEmpty()) {
                    yz0 yz0Var4 = (yz0) hashSet2.iterator().next();
                    hashSet2.remove(yz0Var4);
                    i2++;
                    for (yz0 yz0Var5 : yz0Var4.b) {
                        yz0Var5.c.remove(yz0Var4);
                        if (yz0Var5.c.isEmpty()) {
                            hashSet2.add(yz0Var5);
                        }
                    }
                }
                if (i2 == arrayList.size()) {
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                for (yz0 yz0Var6 : hashSet) {
                    if (!yz0Var6.c.isEmpty() && !yz0Var6.b.isEmpty()) {
                        arrayList2.add(yz0Var6.a);
                    }
                }
                throw new zd1("Dependency cycle detected: " + Arrays.toString(arrayList2.toArray()));
            }
            kn0 kn0Var = (kn0) it.next();
            yz0 yz0Var7 = new yz0(kn0Var);
            for (nh5 nh5Var : kn0Var.b) {
                boolean z = kn0Var.e == 0;
                zz0 zz0Var = new zz0(nh5Var, !z);
                if (!map.containsKey(zz0Var)) {
                    map.put(zz0Var, new HashSet());
                }
                Set set2 = (Set) map.get(zz0Var);
                if (!set2.isEmpty() && z) {
                    a2.k(nh5Var, ".", "Multiple components provide ");
                    return;
                }
                set2.add(yz0Var7);
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static long l(long j2, long j3, RoundingMode roundingMode) {
        roundingMode.getClass();
        long j4 = j2 / j3;
        long j5 = j2 - (j3 * j4);
        if (j5 == 0) {
            return j4;
        }
        int i2 = ((int) ((j2 ^ j3) >> 63)) | 1;
        switch (dy3.a[roundingMode.ordinal()]) {
            case 1:
                hl0.m(j5 == 0);
                return j4;
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                return j4;
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                if (i2 >= 0) {
                    return j4;
                }
                return j4 + ((long) i2);
            case ma5.LONG_FIELD_NUMBER /* 4 */:
                return j4 + ((long) i2);
            case ma5.STRING_FIELD_NUMBER /* 5 */:
                if (i2 <= 0) {
                    return j4;
                }
                return j4 + ((long) i2);
            case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
            case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
            case ma5.BYTES_FIELD_NUMBER /* 8 */:
                long jAbs = Math.abs(j5);
                long jAbs2 = jAbs - (Math.abs(j3) - jAbs);
                if (jAbs2 == 0) {
                    if (roundingMode != RoundingMode.HALF_UP && (roundingMode != RoundingMode.HALF_EVEN || (1 & j4) == 0)) {
                        return j4;
                    }
                } else if (jAbs2 <= 0) {
                    return j4;
                }
                return j4 + ((long) i2);
            default:
                throw new AssertionError();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static wb7 n(String str) {
        str.getClass();
        int iHashCode = str.hashCode();
        if (iHashCode != 79201641) {
            if (iHashCode != 79923350) {
                switch (iHashCode) {
                    case -503070503:
                        if (str.equals("TLSv1.1")) {
                            return wb7.A;
                        }
                        break;
                    case -503070502:
                        if (str.equals("TLSv1.2")) {
                            return wb7.z;
                        }
                        break;
                    case -503070501:
                        if (str.equals("TLSv1.3")) {
                            return wb7.y;
                        }
                        break;
                }
            } else if (str.equals("TLSv1")) {
                return wb7.B;
            }
        } else if (str.equals("SSLv3")) {
            return wb7.C;
        }
        p70.s("Unexpected TLS version: ".concat(str));
        return null;
    }

    public static final sb2 o(mn6 mn6Var, fv0 fv0Var, int i2, c60 c60Var) {
        return ((i2 == 0 || i2 == -3) && c60Var == c60.x) ? mn6Var : new te0(mn6Var, fv0Var, i2, c60Var);
    }

    public static long p(long j2, long j3) {
        hl0.k(j2, "a");
        hl0.k(j3, "b");
        if (j2 == 0) {
            return j3;
        }
        if (j3 == 0) {
            return j2;
        }
        int iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j2);
        long jNumberOfTrailingZeros = j2 >> iNumberOfTrailingZeros;
        int iNumberOfTrailingZeros2 = Long.numberOfTrailingZeros(j3);
        long j4 = j3 >> iNumberOfTrailingZeros2;
        while (jNumberOfTrailingZeros != j4) {
            long j5 = jNumberOfTrailingZeros - j4;
            long j6 = (j5 >> 63) & j5;
            long j7 = (j5 - j6) - j6;
            j4 += j6;
            jNumberOfTrailingZeros = j7 >> Long.numberOfTrailingZeros(j7);
        }
        return jNumberOfTrailingZeros << Math.min(iNumberOfTrailingZeros, iNumberOfTrailingZeros2);
    }

    public static String q(XmlPullParser xmlPullParser, String str) {
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i2 = 0; i2 < attributeCount; i2++) {
            if (xmlPullParser.getAttributeName(i2).equals(str)) {
                return xmlPullParser.getAttributeValue(i2);
            }
        }
        return null;
    }

    public static aq1 r(Context context, bo7 bo7Var) {
        aq1 aq1Var = k;
        if (aq1Var != null) {
            return aq1Var;
        }
        try {
            InputStream inputStreamOpen = context.getAssets().open("app.manifest");
            try {
                inputStreamOpen.getClass();
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen, qf0.a), 8192);
                try {
                    String strZ = e74.z(bufferedReader);
                    bufferedReader.close();
                    JSONObject jSONObject = new JSONObject(strZ);
                    jSONObject.put("isVerified", true);
                    aq1 aq1VarO = qs5.o(jSONObject, bo7Var);
                    inputStreamOpen.close();
                    k = aq1VarO;
                    return aq1VarO;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        qj8.f(bufferedReader, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    qj8.f(inputStreamOpen, th3);
                    throw th4;
                }
            }
        } catch (Exception e2) {
            Log.e("pb6", "Could not read embedded manifest", e2);
            throw new AssertionError("The embedded manifest is invalid or could not be read. Make sure you have configured expo-updates correctly in android/app/build.gradle.", e2);
        }
    }

    public static boolean s(Context context) {
        Boolean boolValueOf;
        Boolean bool = null;
        if (context != null) {
            Bundle bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
            if (bundle.containsKey("expo.modules.updates.DISABLE_ANTI_BRICKING_MEASURES")) {
                jz5 jz5Var = iz5.a;
                nh3 nh3VarB = jz5Var.b(Boolean.class);
                if (nh3VarB.equals(jz5Var.b(String.class))) {
                    boolValueOf = (Boolean) bundle.getString("expo.modules.updates.DISABLE_ANTI_BRICKING_MEASURES");
                } else if (nh3VarB.equals(jz5Var.b(Boolean.TYPE))) {
                    boolValueOf = Boolean.valueOf(bundle.getBoolean("expo.modules.updates.DISABLE_ANTI_BRICKING_MEASURES"));
                } else {
                    boolValueOf = nh3VarB.equals(jz5Var.b(Integer.TYPE)) ? (Boolean) Integer.valueOf(bundle.getInt("expo.modules.updates.DISABLE_ANTI_BRICKING_MEASURES")) : (Boolean) bundle.get("expo.modules.updates.DISABLE_ANTI_BRICKING_MEASURES");
                }
                bool = boolValueOf;
            }
        }
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0060 */
    /* JADX WARN: Code duplicated, block: B:17:? */
    public static int t(byte[] bArr) {
        int i2;
        byte b2;
        int i3;
        int i4;
        byte b3;
        boolean z = false;
        byte b4 = bArr[0];
        if (b4 != -2) {
            if (b4 == -1) {
                i4 = ((bArr[7] & 3) << 12) | ((bArr[6] & 255) << 4);
                b3 = bArr[9];
            } else if (b4 != 31) {
                i2 = ((bArr[5] & 3) << 12) | ((bArr[6] & 255) << 4);
                b2 = bArr[7];
            } else {
                i4 = ((bArr[6] & 3) << 12) | ((bArr[7] & 255) << 4);
                b3 = bArr[8];
            }
            i3 = (((b3 & 60) >> 2) | i4) + 1;
            z = true;
            if (z) {
                return (i3 * 16) / 14;
            }
            return i3;
        }
        i2 = ((bArr[4] & 3) << 12) | ((bArr[7] & 255) << 4);
        b2 = bArr[6];
        i3 = (((b2 & 240) >> 4) | i2) + 1;
        if (z) {
            return (i3 * 16) / 14;
        }
        return i3;
    }

    public static aq1 u(Context context, bo7 bo7Var) {
        context.getClass();
        bo7Var.getClass();
        if (bo7Var.g) {
            return r(context, bo7Var);
        }
        return null;
    }

    public static int v(int i2) {
        if (i2 == 2147385345 || i2 == -25230976 || i2 == 536864768 || i2 == -14745368) {
            return 1;
        }
        if (i2 == 1683496997 || i2 == 622876772) {
            return 2;
        }
        if (i2 == 1078008818 || i2 == -233094848) {
            return 3;
        }
        return (i2 == 1908687592 || i2 == -398277519) ? 4 : 0;
    }

    public static be0 w(byte[] bArr) {
        byte[] bArr2;
        byte b2 = bArr[0];
        if (b2 == 127 || b2 == 100 || b2 == 64 || b2 == 113) {
            return new be0(bArr, bArr.length);
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        byte b3 = bArrCopyOf[0];
        if (b3 == -2 || b3 == -1 || b3 == 37 || b3 == -14 || b3 == -24) {
            for (int i2 = 0; i2 < bArrCopyOf.length - 1; i2 += 2) {
                byte b4 = bArrCopyOf[i2];
                int i3 = i2 + 1;
                bArrCopyOf[i2] = bArrCopyOf[i3];
                bArrCopyOf[i3] = b4;
            }
        }
        be0 be0Var = new be0(bArrCopyOf, bArrCopyOf.length);
        if (bArrCopyOf[0] == 31) {
            be0 be0Var2 = new be0(bArrCopyOf, bArrCopyOf.length);
            while (be0Var2.b() >= 16) {
                be0Var2.t(2);
                int i4 = be0Var2.i(14) & 16383;
                int iMin = Math.min(8 - be0Var.d, 14);
                int i5 = be0Var.d;
                int i6 = (8 - i5) - iMin;
                byte[] bArr3 = be0Var.b;
                int i7 = be0Var.c;
                byte b5 = (byte) (((65280 >> i5) | ((1 << i6) - 1)) & bArr3[i7]);
                bArr3[i7] = b5;
                int i8 = 14 - iMin;
                bArr3[i7] = (byte) (b5 | ((i4 >>> i8) << i6));
                int i9 = i7 + 1;
                while (true) {
                    bArr2 = be0Var.b;
                    if (i8 > 8) {
                        bArr2[i9] = (byte) (i4 >>> (i8 - 8));
                        i8 -= 8;
                        i9++;
                    }
                }
                int i10 = 8 - i8;
                byte b6 = (byte) (bArr2[i9] & ((1 << i10) - 1));
                bArr2[i9] = b6;
                bArr2[i9] = (byte) (((i4 & ((1 << i8) - 1)) << i10) | b6);
                be0Var.t(14);
                be0Var.a();
            }
        }
        be0Var.p(bArrCopyOf, bArrCopyOf.length);
        return be0Var;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0069 */
    public static Map x(Context context) {
        String string;
        if (context != null) {
            Bundle bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
            if (bundle.containsKey("expo.modules.updates.UPDATES_CONFIGURATION_REQUEST_HEADERS_KEY")) {
                jz5 jz5Var = iz5.a;
                nh3 nh3VarB = jz5Var.b(String.class);
                if (nh3VarB.equals(jz5Var.b(String.class))) {
                    string = bundle.getString("expo.modules.updates.UPDATES_CONFIGURATION_REQUEST_HEADERS_KEY");
                } else if (nh3VarB.equals(jz5Var.b(Boolean.TYPE))) {
                    string = (String) Boolean.valueOf(bundle.getBoolean("expo.modules.updates.UPDATES_CONFIGURATION_REQUEST_HEADERS_KEY"));
                } else {
                    string = nh3VarB.equals(jz5Var.b(Integer.TYPE)) ? (String) Integer.valueOf(bundle.getInt("expo.modules.updates.UPDATES_CONFIGURATION_REQUEST_HEADERS_KEY")) : (String) bundle.get("expo.modules.updates.UPDATES_CONFIGURATION_REQUEST_HEADERS_KEY");
                }
            } else {
                string = null;
            }
            if (string == null) {
                string = "{}";
            }
        } else {
            string = "{}";
        }
        return tp7.b(string);
    }

    public static Uri y(Context context) {
        String string;
        if (context != null) {
            Bundle bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
            if (bundle.containsKey("expo.modules.updates.EXPO_UPDATE_URL")) {
                jz5 jz5Var = iz5.a;
                nh3 nh3VarB = jz5Var.b(String.class);
                if (nh3VarB.equals(jz5Var.b(String.class))) {
                    string = bundle.getString("expo.modules.updates.EXPO_UPDATE_URL");
                } else if (nh3VarB.equals(jz5Var.b(Boolean.TYPE))) {
                    string = (String) Boolean.valueOf(bundle.getBoolean("expo.modules.updates.EXPO_UPDATE_URL"));
                } else {
                    string = nh3VarB.equals(jz5Var.b(Integer.TYPE)) ? (String) Integer.valueOf(bundle.getInt("expo.modules.updates.EXPO_UPDATE_URL")) : (String) bundle.get("expo.modules.updates.EXPO_UPDATE_URL");
                }
            } else {
                string = null;
            }
            if (string != null) {
                return Uri.parse(string);
            }
        }
        return null;
    }

    public static boolean z(Context context) {
        Boolean boolValueOf;
        Boolean bool = null;
        if (context != null) {
            Bundle bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
            if (bundle.containsKey("expo.modules.updates.HAS_EMBEDDED_UPDATE")) {
                jz5 jz5Var = iz5.a;
                nh3 nh3VarB = jz5Var.b(Boolean.class);
                if (nh3VarB.equals(jz5Var.b(String.class))) {
                    boolValueOf = (Boolean) bundle.getString("expo.modules.updates.HAS_EMBEDDED_UPDATE");
                } else if (nh3VarB.equals(jz5Var.b(Boolean.TYPE))) {
                    boolValueOf = Boolean.valueOf(bundle.getBoolean("expo.modules.updates.HAS_EMBEDDED_UPDATE"));
                } else {
                    boolValueOf = nh3VarB.equals(jz5Var.b(Integer.TYPE)) ? (Boolean) Integer.valueOf(bundle.getInt("expo.modules.updates.HAS_EMBEDDED_UPDATE")) : (Boolean) bundle.get("expo.modules.updates.HAS_EMBEDDED_UPDATE");
                }
                bool = boolValueOf;
            }
        }
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    public abstract float B(ym6 ym6Var);

    public abstract void M(String str);

    public abstract void R(ym6 ym6Var, float f2);

    public boolean m(da6 da6Var) {
        return true;
    }
}
