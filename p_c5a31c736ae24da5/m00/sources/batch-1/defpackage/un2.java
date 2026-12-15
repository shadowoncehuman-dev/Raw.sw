package defpackage;

import android.app.PendingIntent;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Bundle;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.bumptech.glide.a;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.google.android.gms.common.api.Status;
import expo.modules.filesystem.legacy.EncodingType;
import expo.modules.filesystem.legacy.ReadingOptions;
import expo.modules.kotlin.jni.ArrayBuffer;
import expo.modules.kotlin.jni.JavaScriptArrayBuffer;
import expo.modules.kotlin.jni.NativeArrayBuffer;
import expo.modules.kotlin.records.Field;
import expo.modules.kotlin.records.Record;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.annotation.Annotation;
import java.net.URI;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class un2 {
    public static final ic3 a = new ic3("CLOSED", 1);
    public static final s58[] b = new s58[0];
    public static final ta4[] c = new ta4[0];
    public static final String[] d = {"firebase_last_notification", "first_open_time", "first_visit_time", "last_deep_link_referrer", "user_id", "last_advertising_id_reset", "first_open_after_install", "lifetime_user_engagement", "session_user_engagement", "non_personalized_ads", "ga_session_number", "ga_session_id", "last_gclid", "session_number", "session_id"};
    public static final String[] e = {"_ln", "_fot", "_fvt", "_ldl", "_id", "_lair", "_fi", "_lte", "_se", "_npa", "_sno", "_sid", "_lgclid", "_sno", "_sid"};

    public un2() {
        new ConcurrentHashMap();
    }

    public static long D(double d2) {
        t78.f("not a normal value", F(d2));
        int exponent = Math.getExponent(d2);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(d2) & 4503599627370495L;
        return exponent == -1023 ? jDoubleToRawLongBits << 1 : jDoubleToRawLongBits | 4503599627370496L;
    }

    public static boolean F(double d2) {
        return Math.getExponent(d2) <= 1023;
    }

    public static yj5 I(mm2 mm2Var, int i, int i2, int i3, nm2 nm2Var, su1 su1Var) {
        nm2Var.getClass();
        yj5 yj5Var = (yj5) yj5.f.f();
        if (yj5Var == null) {
            yj5Var = new yj5();
            yj5Var.d = 2;
        }
        View viewQ = mm2Var.q();
        yj5Var.init(t73.s(viewQ), viewQ.getId());
        yj5Var.a = nm2Var;
        yj5Var.b = i;
        yj5Var.c = i2;
        yj5Var.d = i3;
        yj5Var.e = su1Var;
        return yj5Var;
    }

    public static fr2 J(String... strArr) {
        if (strArr.length % 2 != 0) {
            p70.s("Expected alternating header names and values");
            return null;
        }
        String[] strArr2 = (String[]) strArr.clone();
        int length = strArr2.length;
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            String str = strArr2[i2];
            if (str == null) {
                p70.s("Headers cannot be null");
                return null;
            }
            strArr2[i2] = m17.O0(str).toString();
        }
        int iT = vl8.t(0, strArr2.length - 1, 2);
        if (iT >= 0) {
            while (true) {
                String str2 = strArr2[i];
                String str3 = strArr2[i + 1];
                h(str2);
                i(str3, str2);
                if (i == iT) {
                    break;
                }
                i += 2;
            }
        }
        return new fr2(strArr2);
    }

    public static final void K(WritableArray writableArray, Object obj) {
        writableArray.getClass();
        if (obj == null || (obj instanceof Unit)) {
            writableArray.pushNull();
            return;
        }
        if (obj instanceof ReadableArray) {
            writableArray.pushArray((ReadableArray) obj);
            return;
        }
        if (obj instanceof ReadableMap) {
            writableArray.pushMap((ReadableMap) obj);
            return;
        }
        if (obj instanceof String) {
            writableArray.pushString((String) obj);
            return;
        }
        if (obj instanceof Integer) {
            writableArray.pushInt(((Number) obj).intValue());
            return;
        }
        if (obj instanceof Long) {
            writableArray.pushLong(((Number) obj).longValue());
            return;
        }
        if (obj instanceof Number) {
            writableArray.pushDouble(((Number) obj).doubleValue());
        } else if (obj instanceof Boolean) {
            writableArray.pushBoolean(((Boolean) obj).booleanValue());
        } else {
            p70.s(pa3.k("Could not put '", "' to WritableArray", obj.getClass()));
        }
    }

    public static final void L(WritableMap writableMap, Object obj, String str) {
        writableMap.getClass();
        str.getClass();
        if (obj == null || (obj instanceof Unit)) {
            writableMap.putNull(str);
            return;
        }
        if (obj instanceof ReadableArray) {
            writableMap.putArray(str, (ReadableArray) obj);
            return;
        }
        if (obj instanceof ReadableMap) {
            writableMap.putMap(str, (ReadableMap) obj);
            return;
        }
        if (obj instanceof String) {
            writableMap.putString(str, (String) obj);
            return;
        }
        if (obj instanceof Integer) {
            writableMap.putInt(str, ((Number) obj).intValue());
            return;
        }
        if (obj instanceof Long) {
            writableMap.putLong(str, ((Number) obj).longValue());
            return;
        }
        if (obj instanceof Number) {
            writableMap.putDouble(str, ((Number) obj).doubleValue());
        } else if (obj instanceof Boolean) {
            writableMap.putBoolean(str, ((Boolean) obj).booleanValue());
        } else {
            p70.s(pa3.k("Could not put '", "' to WritableMap", obj.getClass()));
        }
    }

    public static final String M(InputStream inputStream, EncodingType encodingType, ReadingOptions readingOptions) throws IOException {
        byte[] bArrT;
        if (readingOptions.getLength() == null || readingOptions.getPosition() == null) {
            bArrT = a51.t(inputStream);
        } else {
            long jIntValue = readingOptions.getPosition().intValue();
            while (jIntValue > 0) {
                long jSkip = inputStream.skip(jIntValue);
                if (jSkip > 0) {
                    jIntValue -= jSkip;
                } else {
                    if (inputStream.read() == -1) {
                        break;
                    }
                    jIntValue--;
                }
            }
            int iIntValue = readingOptions.getLength().intValue();
            byte[] bArr = new byte[iIntValue];
            int i = 0;
            while (i < iIntValue) {
                int i2 = inputStream.read(bArr, i, iIntValue - i);
                if (i2 <= 0) {
                    break;
                }
                i += i2;
            }
            bArrT = Arrays.copyOf(bArr, i);
        }
        if (encodingType != EncodingType.BASE64) {
            return new String(bArrT, qf0.a);
        }
        String strEncodeToString = Base64.encodeToString(bArrT, 2);
        strEncodeToString.getClass();
        return strEncodeToString;
    }

    public static final boolean N(Rect rect, Rect rect2) {
        rect.getClass();
        rect2.getClass();
        return rect.top < rect2.bottom && rect2.top < rect.bottom && rect.left < rect2.right && rect2.left < rect.right;
    }

    public static void P(Status status, PendingIntent pendingIntent, t77 t77Var) {
        if (status.x <= 0) {
            t77Var.b(pendingIntent);
        } else {
            t77Var.a(status.z != null ? new l36(status) : new zd(status));
        }
    }

    public static final WritableArray R(Collection collection, to4 to4Var) {
        collection.getClass();
        to4Var.getClass();
        WritableArray writableArrayCreateArray = Arguments.createArray();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            K(writableArrayCreateArray, uo4.p(it.next(), to4Var));
        }
        return writableArrayCreateArray;
    }

    public static final WritableArray S(Pair pair, to4 to4Var) {
        pair.getClass();
        to4Var.getClass();
        WritableArray writableArrayCreateArray = Arguments.createArray();
        Object objP = uo4.p(pair.x, to4Var);
        Object objP2 = uo4.p(pair.y, to4Var);
        K(writableArrayCreateArray, objP);
        K(writableArrayCreateArray, objP2);
        return writableArrayCreateArray;
    }

    public static final WritableArray T(Object[] objArr, to4 to4Var) {
        objArr.getClass();
        to4Var.getClass();
        WritableArray writableArrayCreateArray = Arguments.createArray();
        for (Object obj : objArr) {
            K(writableArrayCreateArray, uo4.p(obj, to4Var));
        }
        return writableArrayCreateArray;
    }

    public static final WritableMap U(Bundle bundle, to4 to4Var) {
        bundle.getClass();
        to4Var.getClass();
        WritableMap writableMapCreateMap = Arguments.createMap();
        for (String str : bundle.keySet()) {
            Object objP = uo4.p(bundle.get(str), to4Var);
            str.getClass();
            L(writableMapCreateMap, objP, str);
        }
        return writableMapCreateMap;
    }

    public static final WritableMap V(Map map, to4 to4Var) {
        map.getClass();
        to4Var.getClass();
        WritableMap writableMapCreateMap = Arguments.createMap();
        for (Map.Entry entry : map.entrySet()) {
            L(writableMapCreateMap, uo4.p(entry.getValue(), to4Var), String.valueOf(entry.getKey()));
        }
        return writableMapCreateMap;
    }

    public static final Object W(Enum r8) {
        Object obj;
        Object next;
        ki3 ki3Var;
        r8.getClass();
        Iterator it = ((uh3) iz5.a.b(r8.getClass())).f().iterator();
        do {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            ki3Var = (ki3) next;
            ki3Var.getClass();
        } while (!((as0) ((mi3) ki3Var).x()).s());
        ki3 ki3Var2 = (ki3) next;
        if (ki3Var2 == null) {
            p70.s("Cannot convert enum without the primary constructor to js value");
            return null;
        }
        if (ki3Var2.getParameters().isEmpty()) {
            return r8.name();
        }
        if (ki3Var2.getParameters().size() != 1) {
            a66.m(pa3.k("Enum '", "' cannot be used as return type (incompatible with JS)", r8.getClass()));
            return null;
        }
        String name = ((hj3) gl0.B0(ki3Var2.getParameters())).getName();
        name.getClass();
        Collection collectionA = ((rh3) ((uh3) iz5.a.b(r8.getClass())).z.getValue()).a();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : collectionA) {
            mh3 mh3Var = (mh3) obj2;
            if (!(mh3Var.r().U() != null) && (mh3Var instanceof oj3)) {
                arrayList.add(obj2);
            }
        }
        for (Object obj3 : arrayList) {
            if (t73.d(((oj3) obj3).getName(), name)) {
                obj = obj3;
                break;
            }
        }
        obj.getClass();
        return ((oj3) obj).get(r8);
    }

    public static WritableMap X(Record record, to4 to4Var) {
        zy4 introspectionData;
        Object next;
        if (!(record instanceof az4) || (introspectionData = ((az4) record).getIntrospectionData()) == null) {
            introspectionData = null;
        }
        record.getClass();
        to4Var.getClass();
        WritableMap writableMapCreateMap = Arguments.createMap();
        if (introspectionData == null) {
            for (oj3 oj3Var : t78.z(iz5.a.b(record.getClass()))) {
                Iterator it = oj3Var.getAnnotations().iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!(((Annotation) next) instanceof Field));
                Field field = (Field) next;
                if (field != null) {
                    String strKey = field.key();
                    if (t73.d(strKey, "")) {
                        strKey = null;
                    }
                    if (strKey == null) {
                        strKey = oj3Var.getName();
                    }
                    lq7.I(oj3Var);
                    L(writableMapCreateMap, uo4.p(oj3Var.get(record), to4Var), strKey);
                }
            }
        } else {
            for (cz4 cz4Var : introspectionData.a) {
                String strD = d(cz4Var);
                if (strD != null) {
                    L(writableMapCreateMap, uo4.p(cz4Var.e.__pika$PropertyGet(record, cz4Var.d), to4Var), strD);
                }
            }
        }
        return writableMapCreateMap;
    }

    public static final ArrayList Y(Collection collection) {
        collection.getClass();
        ArrayList arrayList = new ArrayList(il0.j0(collection, 10));
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(uo4.h(2, it.next()));
        }
        return arrayList;
    }

    public static final LinkedHashMap Z(Record record, zy4 zy4Var) {
        Object next;
        record.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (zy4Var == null) {
            for (oj3 oj3Var : t78.z(iz5.a.b(record.getClass()))) {
                Iterator it = oj3Var.getAnnotations().iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!(((Annotation) next) instanceof Field));
                Field field = (Field) next;
                if (field != null) {
                    String strKey = field.key();
                    String name = t73.d(strKey, "") ? null : strKey;
                    if (name == null) {
                        name = oj3Var.getName();
                    }
                    lq7.I(oj3Var);
                    linkedHashMap.put(name, uo4.h(2, oj3Var.get(record)));
                }
            }
        } else {
            for (cz4 cz4Var : zy4Var.a) {
                String strD = d(cz4Var);
                if (strD != null) {
                    linkedHashMap.put(strD, uo4.h(2, cz4Var.e.__pika$PropertyGet(record, cz4Var.d)));
                }
            }
        }
        return linkedHashMap;
    }

    public static fr2 a(Map map) {
        String[] strArr = new String[map.size() * 2];
        int i = 0;
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            String string = m17.O0(str).toString();
            String string2 = m17.O0(str2).toString();
            h(string);
            i(string2, string);
            strArr[i] = string;
            strArr[i + 1] = string2;
            i += 2;
        }
        return new fr2(strArr);
    }

    public static final Map a0(Map map) {
        map.getClass();
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry entry : map.entrySet()) {
            arrayList.add(new Pair(String.valueOf(entry.getKey()), uo4.h(2, entry.getValue())));
        }
        return x14.a0(arrayList);
    }

    public static final int b(int i, int i2, int i3) {
        return Math.min(Math.max(0, i3 - i), i2);
    }

    public static final String d(cz4 cz4Var) {
        s58 s58Var;
        s58[] s58VarArr = cz4Var.b;
        String str = cz4Var.a;
        int length = s58VarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                s58Var = null;
                break;
            }
            s58Var = s58VarArr[i];
            if (((Class) s58Var.y).equals(Field.class)) {
                break;
            }
            i++;
        }
        if (s58Var == null) {
            return null;
        }
        Object orDefault = ((Map) s58Var.z).getOrDefault("key", str);
        orDefault.getClass();
        String str2 = (String) orDefault;
        return str2.length() == 0 ? str : str2;
    }

    public static final void g(int i, int i2, int i3, int i4, int i5) {
        q58.u(i4 >= 0, "count (%d) ! >= 0", new Object[]{Integer.valueOf(i4)});
        q58.u(i >= 0, "offset (%d) ! >= 0", new Object[]{Integer.valueOf(i)});
        q58.u(i3 >= 0, "otherOffset (%d) ! >= 0", new Object[]{Integer.valueOf(i3)});
        q58.u(i + i4 <= i5, "offset (%d) + count (%d) ! <= %d", new Object[]{Integer.valueOf(i), Integer.valueOf(i4), Integer.valueOf(i5)});
        q58.u(i3 + i4 <= i2, "otherOffset (%d) + count (%d) ! <= %d", new Object[]{Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i2)});
    }

    public static void h(String str) {
        if (str.length() <= 0) {
            p70.s("name is empty");
            return;
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if ('!' > cCharAt || cCharAt >= 127) {
                p70.q(rq7.h("Unexpected char %#04x at %d in header name: %s", new Object[]{Integer.valueOf(cCharAt), Integer.valueOf(i), str}));
                return;
            }
        }
    }

    public static void i(String str, String str2) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt != '\t' && (' ' > cCharAt || cCharAt >= 127)) {
                p70.q(rq7.h("Unexpected char %#04x at %d in %s value", new Object[]{Integer.valueOf(cCharAt), Integer.valueOf(i), str2}).concat(rq7.p(str2) ? "" : ": ".concat(str)));
                return;
            }
        }
    }

    public static WritableMap j(nm2 nm2Var, int i, int i2) {
        nm2Var.getClass();
        WritableMap writableMapCreateMap = Arguments.createMap();
        nm2Var.a(writableMapCreateMap);
        writableMapCreateMap.putInt("handlerTag", nm2Var.a);
        writableMapCreateMap.putInt("state", i);
        writableMapCreateMap.putInt("oldState", i2);
        return writableMapCreateMap;
    }

    public static qd2 o(qd2[] qd2VarArr, int i) {
        int i2 = (i & 1) == 0 ? 400 : 700;
        boolean z = (i & 2) != 0;
        qd2 qd2Var = null;
        int i3 = Integer.MAX_VALUE;
        for (qd2 qd2Var2 : qd2VarArr) {
            int iAbs = (Math.abs(qd2Var2.c - i2) * 2) + (qd2Var2.d == z ? 0 : 1);
            if (qd2Var == null || i3 > iAbs) {
                qd2Var = qd2Var2;
                i3 = iAbs;
            }
        }
        return qd2Var;
    }

    public static final Object p(ii6 ii6Var, long j, Function2 function2) {
        while (true) {
            if (ii6Var.e >= j && !ii6Var.f()) {
                return ii6Var;
            }
            Object objD = ii6Var.d();
            ic3 ic3Var = a;
            if (objD == ic3Var) {
                return ic3Var;
            }
            ii6 ii6Var2 = (ii6) ((ep0) objD);
            if (ii6Var2 == null) {
                ii6Var2 = (ii6) function2.invoke(Long.valueOf(ii6Var.e + 1), ii6Var);
                if (ii6Var.i(ii6Var2)) {
                    if (ii6Var.f()) {
                        ii6Var.h();
                    }
                }
            }
            ii6Var = ii6Var2;
        }
    }

    public static final x93 s(Class cls) {
        if (cls.equals(Unit.class)) {
            return v60.F;
        }
        if (cls.equals(Bundle.class)) {
            return to4.C;
        }
        if (cls.equals(int[].class)) {
            return so4.E;
        }
        if (cls.equals(float[].class)) {
            return lp1.E;
        }
        if (cls.equals(double[].class)) {
            return wo4.D;
        }
        if (cls.equals(boolean[].class)) {
            return so4.D;
        }
        if (cls.equals(byte[].class)) {
            return uo4.C;
        }
        if (cls.equals(URI.class)) {
            return pr2.E;
        }
        if (cls.equals(URL.class)) {
            return so4.F;
        }
        if (cls.equals(Uri.class)) {
            return v60.D;
        }
        if (cls.equals(File.class)) {
            return o71.E;
        }
        if (cls.equals(Pair.class)) {
            return s9.F;
        }
        if (cls.equals(Long.TYPE)) {
            return uo4.D;
        }
        if (cls.equals(yn1.class)) {
            return s9.E;
        }
        if (cls.equals(JavaScriptArrayBuffer.class)) {
            return to4.D;
        }
        if (cls.equals(ArrayBuffer.class)) {
            return lp1.D;
        }
        if (cls.equals(NativeArrayBuffer.class)) {
            return wo4.E;
        }
        if (cls.equals(Object.class)) {
            return o71.D;
        }
        return null;
    }

    public static WritableMap t(String str) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("message", str);
        return writableMapCreateMap;
    }

    public static final x93 w(Class cls, zy4 zy4Var) {
        if (Map.class.isAssignableFrom(cls)) {
            return vo4.E;
        }
        if (Enum.class.isAssignableFrom(cls)) {
            return v60.E;
        }
        if (Record.class.isAssignableFrom(cls)) {
            if (zy4Var == null) {
                return lp1.F;
            }
            zy4Var.getClass();
            r21 r21Var = new r21();
            r21Var.x = zy4Var;
            return r21Var;
        }
        if (ve2.class.isAssignableFrom(cls)) {
            return pr2.D;
        }
        if (gm5.class.isAssignableFrom(cls)) {
            return o71.F;
        }
        if (Object[].class.isAssignableFrom(cls)) {
            return pr2.C;
        }
        return Collection.class.isAssignableFrom(cls) ? vo4.D : v60.F;
    }

    public static final xc0 z(rt0 rt0Var) {
        if (!(rt0Var instanceof tj1)) {
            return new xc0(1, rt0Var);
        }
        xc0 xc0VarK = ((tj1) rt0Var).k();
        if (xc0VarK != null) {
            if (!xc0VarK.C()) {
                xc0VarK = null;
            }
            if (xc0VarK != null) {
                return xc0VarK;
            }
        }
        return new xc0(2, rt0Var);
    }

    public abstract int A(View view);

    public abstract int B(CoordinatorLayout coordinatorLayout);

    public abstract int C();

    public abstract boolean E(float f);

    public abstract boolean G(View view);

    public abstract boolean H(float f, float f2);

    public abstract boolean Q(View view, float f);

    public abstract void b0(ViewGroup.MarginLayoutParams marginLayoutParams, int i);

    public abstract void c(m26 m26Var, Object obj);

    public abstract void c0(ViewGroup.MarginLayoutParams marginLayoutParams, int i, int i2);

    public abstract int e(ViewGroup.MarginLayoutParams marginLayoutParams);

    public abstract float f(int i);

    public abstract Typeface k(Context context, gd2 gd2Var, Resources resources, int i);

    public abstract Typeface l(Context context, qd2[] qd2VarArr, int i);

    public Typeface m(Context context, List list, int i) {
        throw new IllegalStateException("createFromFontInfoWithFallback must only be called on API 29+");
    }

    public Typeface n(Context context, Resources resources, int i, String str, int i2) {
        File fileW = q23.w(context);
        if (fileW == null) {
            return null;
        }
        try {
            if (q23.j(fileW, resources, i)) {
                return Typeface.createFromFile(fileW.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            fileW.delete();
        }
    }

    public abstract int q(ViewGroup.MarginLayoutParams marginLayoutParams);

    public abstract void r(qz3 qz3Var, float f, float f2);

    public abstract int u();

    public abstract int v();

    public abstract int x();

    public abstract int y();

    public void O(Context context, a aVar, e06 e06Var) {
    }
}
