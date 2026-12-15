package defpackage;

import android.database.Cursor;
import android.graphics.PorterDuff;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import android.util.SparseBooleanArray;
import android.view.Display;
import android.view.RoundedCorner;
import android.view.View;
import expo.modules.updates.db.UpdatesDatabase;
import io.invertase.firebase.app.ReactNativeFirebaseAppModule;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Proxy;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.cert.Certificate;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.UUID;
import java.util.WeakHashMap;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class ml6 {
    public static final float[][] a = {new float[]{0.401288f, 0.650173f, -0.051461f}, new float[]{-0.250268f, 1.204414f, 0.045854f}, new float[]{-0.002079f, 0.048952f, 0.953127f}};
    public static final float[][] b = {new float[]{1.8620678f, -1.0112547f, 0.14918678f}, new float[]{0.38752654f, 0.62144744f, -0.00897398f}, new float[]{-0.0158415f, -0.03412294f, 1.0499644f}};
    public static final float[] c = {95.047f, 100.0f, 108.883f};
    public static final float[][] d = {new float[]{0.41233894f, 0.35762063f, 0.18051042f}, new float[]{0.2126f, 0.7152f, 0.0722f}, new float[]{0.01932141f, 0.11916382f, 0.9503448f}};
    public static final String[] e = {"POST", "PUT", "PATCH"};
    public static final v22 f;
    public static final v22 g;
    public static final v22[] h;

    static {
        v22 v22Var = new v22("sms_code_autofill", 2L);
        v22 v22Var2 = new v22("sms_code_browser", 2L);
        v22 v22Var3 = new v22("sms_retrieve", 1L);
        f = v22Var3;
        v22 v22Var4 = new v22("user_consent", 3L);
        g = v22Var4;
        h = new v22[]{v22Var, v22Var2, v22Var3, v22Var4, new v22("missed_call_retriever", 2L)};
    }

    public static int A(float f2) {
        if (f2 < 1.0f) {
            return -16777216;
        }
        if (f2 > 99.0f) {
            return -1;
        }
        float f3 = (f2 + 16.0f) / 116.0f;
        float f4 = f2 > 8.0f ? f3 * f3 * f3 : f2 / 903.2963f;
        float f5 = f3 * f3 * f3;
        boolean z = f5 > 0.008856452f;
        float f6 = z ? f5 : ((f3 * 116.0f) - 16.0f) / 903.2963f;
        if (!z) {
            f5 = ((f3 * 116.0f) - 16.0f) / 903.2963f;
        }
        float[] fArr = c;
        return dm0.a(f6 * fArr[0], f4 * fArr[1], f5 * fArr[2]);
    }

    public static m55 B(m55 m55Var, m55 m55Var2) {
        if (m55Var != null) {
            ua2 ua2Var = m55Var.a;
            if (m55Var2 != null) {
                SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
                for (int i = 0; i < ua2Var.a.size(); i++) {
                    if (m55Var2.a(ua2Var.b(i))) {
                        int iB = ua2Var.b(i);
                        t78.s(!false);
                        sparseBooleanArray.append(iB, true);
                    }
                }
                t78.s(!false);
                return new m55(new ua2(sparseBooleanArray));
            }
        }
        return m55.b;
    }

    public static boolean C(char c2) {
        return c2 >= 'A' && c2 <= 'Z';
    }

    public static float D(int i) {
        float f2 = i / 255.0f;
        return (f2 <= 0.04045f ? f2 / 12.92f : (float) Math.pow((f2 + 0.055f) / 1.055f, 2.4000000953674316d)) * 100.0f;
    }

    public static Set E(Set set, Iterable iterable) {
        set.getClass();
        iterable.getClass();
        Collection<?> collectionB1 = iterable instanceof Collection ? (Collection) iterable : gl0.b1(iterable);
        if (collectionB1.isEmpty()) {
            return gl0.f1(set);
        }
        if (!(collectionB1 instanceof Set)) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(set);
            linkedHashSet.removeAll(collectionB1);
            return linkedHashSet;
        }
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        for (Object obj : set) {
            if (!((Set) collectionB1).contains(obj)) {
                linkedHashSet2.add(obj);
            }
        }
        return linkedHashSet2;
    }

    public static PorterDuff.Mode F(int i, PorterDuff.Mode mode) {
        if (i == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }

    public static LinkedHashSet G(Set set, Iterable iterable) {
        int size;
        set.getClass();
        iterable.getClass();
        Integer numValueOf = iterable instanceof Collection ? Integer.valueOf(((Collection) iterable).size()) : null;
        if (numValueOf != null) {
            size = set.size() + numValueOf.intValue();
        } else {
            size = set.size() * 2;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(y14.Q(size));
        linkedHashSet.addAll(set);
        ml0.n0(linkedHashSet, iterable);
        return linkedHashSet;
    }

    public static LinkedHashSet H(Set set, Object obj) {
        set.getClass();
        LinkedHashSet linkedHashSet = new LinkedHashSet(y14.Q(set.size() + 1));
        linkedHashSet.addAll(set);
        linkedHashSet.add(obj);
        return linkedHashSet;
    }

    public static final vn3 I(vn3 vn3Var, cd cdVar) {
        return (vn3Var.getAnnotations().isEmpty() && cdVar.isEmpty()) ? vn3Var : vn3Var.d0().k0(hl0.Z(vn3Var.J(), cdVar));
    }

    public static final ln7 J(vn3 vn3Var) {
        ln7 ln7VarU;
        vn3Var.getClass();
        ln7 ln7VarD0 = vn3Var.d0();
        if (ln7VarD0 instanceof ab2) {
            ab2 ab2Var = (ab2) ln7VarD0;
            bq6 bq6VarU = ab2Var.y;
            if (!bq6VarU.L().getParameters().isEmpty() && bq6VarU.L().a() != null) {
                List parameters = bq6VarU.L().getParameters();
                parameters.getClass();
                ArrayList arrayList = new ArrayList(il0.j0(parameters, 10));
                Iterator it = parameters.iterator();
                while (it.hasNext()) {
                    arrayList.add(new xy6((ai7) it.next()));
                }
                bq6VarU = bj2.u(bq6VarU, arrayList, null, 2);
            }
            bq6 bq6VarU2 = ab2Var.z;
            if (!bq6VarU2.L().getParameters().isEmpty() && bq6VarU2.L().a() != null) {
                List parameters2 = bq6VarU2.L().getParameters();
                parameters2.getClass();
                ArrayList arrayList2 = new ArrayList(il0.j0(parameters2, 10));
                Iterator it2 = parameters2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(new xy6((ai7) it2.next()));
                }
                bq6VarU2 = bj2.u(bq6VarU2, arrayList2, null, 2);
            }
            ln7VarU = l70.k(bq6VarU, bq6VarU2);
        } else {
            if (!(ln7VarD0 instanceof bq6)) {
                c82.b();
                return null;
            }
            bq6 bq6Var = (bq6) ln7VarD0;
            boolean zIsEmpty = bq6Var.L().getParameters().isEmpty();
            ln7VarU = bq6Var;
            if (!zIsEmpty) {
                li0 li0VarA = bq6Var.L().a();
                ln7VarU = bq6Var;
                if (li0VarA != null) {
                    List parameters3 = bq6Var.L().getParameters();
                    parameters3.getClass();
                    ArrayList arrayList3 = new ArrayList(il0.j0(parameters3, 10));
                    Iterator it3 = parameters3.iterator();
                    while (it3.hasNext()) {
                        arrayList3.add(new xy6((ai7) it3.next()));
                    }
                    ln7VarU = bj2.u(bq6Var, arrayList3, null, 2);
                }
            }
        }
        return sn2.r(ln7VarU, ln7VarD0);
    }

    public static int K(long j) {
        if (j > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        if (j < -2147483648L) {
            return Integer.MIN_VALUE;
        }
        return (int) j;
    }

    public static String L(ja0 ja0Var) {
        String strC = ja0Var.c();
        strC.getClass();
        Charset charsetForName = Charset.forName("UTF-8");
        charsetForName.getClass();
        byte[] bytes = strC.getBytes(charsetForName);
        bytes.getClass();
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
            messageDigest.update(bytes, 0, bytes.length);
            String strEncodeToString = Base64.encodeToString(messageDigest.digest(), 11);
            strEncodeToString.getClass();
            return strEncodeToString;
        } catch (NoSuchAlgorithmException e2) {
            c82.o(e2);
            return null;
        }
    }

    public static final Collection M(Collection collection, Function1 function1) {
        collection.getClass();
        if (collection.size() <= 1) {
            return collection;
        }
        LinkedList linkedList = new LinkedList(collection);
        int i = as6.z;
        as6 as6VarG = qx4.g();
        while (!linkedList.isEmpty()) {
            Object objB0 = gl0.B0(linkedList);
            int i2 = as6.z;
            as6 as6VarG2 = qx4.g();
            ArrayList arrayListG = xy4.g(objB0, linkedList, function1, new c1(29, as6VarG2));
            if (arrayListG.size() == 1 && as6VarG2.isEmpty()) {
                Object objQ0 = gl0.Q0(arrayListG);
                objQ0.getClass();
                as6VarG.add(objQ0);
            } else {
                Object objS = xy4.s(arrayListG, function1);
                db0 db0Var = (db0) function1.invoke(objS);
                for (Object obj : arrayListG) {
                    obj.getClass();
                    if (!xy4.k(db0Var, (db0) function1.invoke(obj))) {
                        as6VarG2.add(obj);
                    }
                }
                if (!as6VarG2.isEmpty()) {
                    as6VarG.addAll(as6VarG2);
                }
                as6VarG.add(objS);
            }
        }
        return as6VarG;
    }

    public static void N(q55 q55Var, s64 s64Var) {
        int i = s64Var.b;
        long j = s64Var.c;
        e33 e33Var = s64Var.a;
        if (i == -1) {
            if (q55Var.m0(20)) {
                q55Var.P0(e33Var);
                return;
            } else {
                if (e33Var.isEmpty()) {
                    return;
                }
                q55Var.D0((y54) e33Var.get(0));
                return;
            }
        }
        if (q55Var.m0(20)) {
            q55Var.I0(s64Var.b, j, e33Var);
        } else {
            if (e33Var.isEmpty()) {
                return;
            }
            q55Var.l((y54) e33Var.get(0), j);
        }
    }

    public static Set O(Object obj) {
        Set setSingleton = Collections.singleton(obj);
        setSingleton.getClass();
        return setSingleton;
    }

    public static int[] P(Collection collection) {
        if (collection instanceof z73) {
            z73 z73Var = (z73) collection;
            return Arrays.copyOfRange(z73Var.x, z73Var.y, z73Var.z);
        }
        Object[] array = collection.toArray();
        int length = array.length;
        int[] iArr = new int[length];
        for (int i = 0; i < length; i++) {
            Object obj = array[i];
            obj.getClass();
            iArr[i] = ((Number) obj).intValue();
        }
        return iArr;
    }

    public static String Q(String str) {
        int length = str.length();
        int i = 0;
        while (i < length) {
            if (C(str.charAt(i))) {
                char[] charArray = str.toCharArray();
                while (i < length) {
                    char c2 = charArray[i];
                    if (C(c2)) {
                        charArray[i] = (char) (c2 ^ ' ');
                    }
                    i++;
                }
                return String.valueOf(charArray);
            }
            i++;
        }
        return str;
    }

    public static String R(String str) {
        int length = str.length();
        int i = 0;
        while (i < length) {
            char cCharAt = str.charAt(i);
            if (cCharAt >= 'a' && cCharAt <= 'z') {
                char[] charArray = str.toCharArray();
                while (i < length) {
                    char c2 = charArray[i];
                    if (c2 >= 'a' && c2 <= 'z') {
                        charArray[i] = (char) (c2 ^ ' ');
                    }
                    i++;
                }
                return String.valueOf(charArray);
            }
            i++;
        }
        return str;
    }

    /* JADX WARN: Code duplicated, block: B:4:0x000a */
    public static Integer S(String str) {
        byte b2;
        Long lValueOf;
        byte b3;
        str.getClass();
        if (!str.isEmpty()) {
            int i = str.charAt(0) == '-' ? 1 : 0;
            if (i != str.length()) {
                int i2 = i + 1;
                char cCharAt = str.charAt(i);
                if (cCharAt < 128) {
                    b2 = my3.a[cCharAt];
                } else {
                    byte[] bArr = my3.a;
                    b2 = -1;
                }
                if (b2 >= 0 && b2 < 10) {
                    long j = -b2;
                    while (true) {
                        if (i2 >= str.length()) {
                            if (i == 0) {
                                if (j != Long.MIN_VALUE) {
                                    lValueOf = Long.valueOf(-j);
                                    break;
                                }
                                break;
                            }
                            lValueOf = Long.valueOf(j);
                            break;
                        }
                        int i3 = i2 + 1;
                        char cCharAt2 = str.charAt(i2);
                        if (cCharAt2 < 128) {
                            b3 = my3.a[cCharAt2];
                        } else {
                            byte[] bArr2 = my3.a;
                            b3 = -1;
                        }
                        if (b3 >= 0 && b3 < 10 && j >= -922337203685477580L) {
                            long j2 = j * 10;
                            long j3 = b3;
                            if (j2 >= Long.MIN_VALUE + j3) {
                                j = j2 - j3;
                                i2 = i3;
                            }
                        }
                        lValueOf = null;
                        break;
                    }
                }
                lValueOf = null;
                break;
            }
            lValueOf = null;
            break;
        }
        lValueOf = null;
        break;
        if (lValueOf == null || lValueOf.longValue() != lValueOf.intValue()) {
            return null;
        }
        return Integer.valueOf(lValueOf.intValue());
    }

    public static float T() {
        return ((float) Math.pow(0.5689655172413793d, 3.0d)) * 100.0f;
    }

    public static List a(int... iArr) {
        return iArr.length == 0 ? Collections.EMPTY_LIST : new z73(0, iArr.length, iArr);
    }

    public static fl6 b(fl6 fl6Var) {
        k14 k14Var = fl6Var.x;
        k14Var.b();
        return k14Var.F > 0 ? fl6Var : fl6.y;
    }

    public static int c(long j) {
        int i = (int) j;
        t78.c(j, "Out of range: %s", ((long) i) == j);
        return i;
    }

    public static fk6 d(fk6 fk6Var, zh0 zh0Var, my5 my5Var, int i) {
        if ((i & 2) != 0) {
            my5Var = null;
        }
        fk6Var.getClass();
        return new fk6((ua3) fk6Var.x, my5Var != null ? new wd7(fk6Var, zh0Var, my5Var, 0) : (ci7) fk6Var.y, ej2.A(fq3.z, new t4(fk6Var, zh0Var, 5, false)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean e(vn3 vn3Var, eh7 eh7Var, Set set) {
        boolean zE;
        if (t73.d(vn3Var.L(), eh7Var)) {
            return true;
        }
        li0 li0VarA = vn3Var.L().a();
        mi0 mi0Var = li0VarA instanceof mi0 ? (mi0) li0VarA : null;
        List listP0 = mi0Var != null ? mi0Var.p0() : null;
        bl blVarG1 = gl0.g1(vn3Var.z());
        if (!(blVarG1 instanceof Collection) || !((Collection) blVarG1).isEmpty()) {
            Iterator it = blVarG1.iterator();
            do {
                hn1 hn1Var = (hn1) it;
                if (hn1Var.y.hasNext()) {
                    o43 o43Var = (o43) hn1Var.next();
                    int i = o43Var.a;
                    ei7 ei7Var = (ei7) o43Var.b;
                    ai7 ai7Var = listP0 != null ? (ai7) gl0.E0(i, listP0) : null;
                    if ((ai7Var == null || set == null || !set.contains(ai7Var)) && !ei7Var.c()) {
                        vn3 vn3VarB = ei7Var.b();
                        vn3VarB.getClass();
                        zE = e(vn3VarB, eh7Var, set);
                    } else {
                        zE = false;
                    }
                }
            } while (!zE);
            return true;
        }
        return false;
    }

    public static Parcelable f(Parcelable parcelable, Parcelable.Creator creator) {
        if (parcelable == null) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelable.writeToParcel(parcelObtain, 0);
            parcelObtain.setDataPosition(0);
            return (Parcelable) creator.createFromParcel(parcelObtain);
        } finally {
            parcelObtain.recycle();
        }
    }

    public static final fk6 g(fk6 fk6Var, cd cdVar) {
        fk6Var.getClass();
        cdVar.getClass();
        if (cdVar.isEmpty()) {
            return fk6Var;
        }
        return new fk6((ua3) fk6Var.x, (ci7) fk6Var.y, ej2.A(fq3.z, new t4(fk6Var, cdVar, 6, false)));
    }

    public static final xy6 h(vn3 vn3Var, fs7 fs7Var, ai7 ai7Var) {
        vn3Var.getClass();
        if ((ai7Var != null ? ai7Var.C() : null) == fs7Var) {
            fs7Var = fs7.z;
        }
        return new xy6(vn3Var, fs7Var);
    }

    public static Object i(String str, Class cls, String str2, String str3, String str4) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        iv2 iv2Var = new iv2(0);
        iv2Var.g(null, str);
        jv2 jv2VarB = iv2Var.b();
        ArrayList arrayList3 = jv2VarB.f;
        if (!"".equals(arrayList3.get(arrayList3.size() - 1))) {
            c82.k(jv2VarB, "baseUrl must end in /: ");
            return null;
        }
        arrayList.add(new wp2(new vp2()));
        xv4 xv4Var = new xv4();
        xv4Var.c.add(new v46(str2, str3, str4));
        yv4 yv4Var = new yv4(xv4Var);
        na naVar = i45.a;
        uo4 uo4Var = i45.c;
        ArrayList arrayList4 = new ArrayList(arrayList2);
        List listJ = uo4Var.j(naVar);
        arrayList4.addAll(listJ);
        List listK = uo4Var.k();
        ArrayList arrayList5 = new ArrayList(arrayList.size() + 1 + listK.size());
        arrayList5.add(new w60(0));
        arrayList5.addAll(arrayList);
        arrayList5.addAll(listK);
        List listUnmodifiableList = Collections.unmodifiableList(arrayList5);
        List listUnmodifiableList2 = Collections.unmodifiableList(arrayList4);
        listJ.size();
        sa6 sa6Var = new sa6(yv4Var, jv2VarB, listUnmodifiableList, listUnmodifiableList2, naVar);
        if (!cls.isInterface()) {
            p70.s("API declarations must be interfaces.");
            return null;
        }
        ArrayDeque arrayDeque = new ArrayDeque(1);
        arrayDeque.add(cls);
        while (!arrayDeque.isEmpty()) {
            Class cls2 = (Class) arrayDeque.removeFirst();
            if (cls2.getTypeParameters().length != 0) {
                StringBuilder sb = new StringBuilder("Type parameters are unsupported on ");
                sb.append(cls2.getName());
                if (cls2 != cls) {
                    sb.append(" which is an interface of ");
                    sb.append(cls.getName());
                }
                throw new IllegalArgumentException(sb.toString());
            }
            Collections.addAll(arrayDeque, cls2.getInterfaces());
        }
        return Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new g56(sa6Var, cls));
    }

    public static final boolean j(String str, String str2) {
        str.getClass();
        if (str.equals(str2)) {
            return true;
        }
        if (str.length() != 0) {
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            while (i < str.length()) {
                char cCharAt = str.charAt(i);
                int i4 = i3 + 1;
                if (i3 != 0 || cCharAt == '(') {
                    if (cCharAt == '(') {
                        i2++;
                    } else if (cCharAt == ')' && (i2 = i2 - 1) == 0 && i3 != str.length() - 1) {
                    }
                    i++;
                    i3 = i4;
                }
            }
            if (i2 == 0) {
                return t73.d(m17.O0(str.substring(1, str.length() - 1)).toString(), str2);
            }
        }
        return false;
    }

    public static void k(View view, sy7 sy7Var) {
        int paddingStart = view.getPaddingStart();
        int paddingTop = view.getPaddingTop();
        int paddingEnd = view.getPaddingEnd();
        int paddingBottom = view.getPaddingBottom();
        zt3 zt3Var = new zt3();
        zt3Var.a = paddingStart;
        zt3Var.b = paddingTop;
        zt3Var.c = paddingEnd;
        zt3Var.d = paddingBottom;
        py7 py7Var = new py7(sy7Var, zt3Var);
        WeakHashMap weakHashMap = nw7.a;
        fw7.c(view, py7Var);
        if (view.isAttachedToWindow()) {
            view.requestApplyInsets();
        } else {
            view.addOnAttachStateChangeListener(new qy7());
        }
    }

    public static boolean l(String str, String str2) {
        char c2;
        int length = str.length();
        if (str == str2) {
            return true;
        }
        if (length == str2.length()) {
            for (int i = 0; i < length; i++) {
                char cCharAt = str.charAt(i);
                char cCharAt2 = str2.charAt(i);
                if (cCharAt == cCharAt2 || ((c2 = (char) ((cCharAt | ' ') - 97)) < 26 && c2 == ((char) ((cCharAt2 | ' ') - 97)))) {
                }
            }
            return true;
        }
        return false;
    }

    public static final void m(vn3 vn3Var, bq6 bq6Var, LinkedHashSet linkedHashSet, Set set) {
        li0 li0VarA = vn3Var.L().a();
        if (li0VarA instanceof ai7) {
            if (!t73.d(vn3Var.L(), bq6Var.L())) {
                linkedHashSet.add(li0VarA);
                return;
            }
            for (vn3 vn3Var2 : ((ai7) li0VarA).getUpperBounds()) {
                vn3Var2.getClass();
                m(vn3Var2, bq6Var, linkedHashSet, set);
            }
            return;
        }
        li0 li0VarA2 = vn3Var.L().a();
        mi0 mi0Var = li0VarA2 instanceof mi0 ? (mi0) li0VarA2 : null;
        List listP0 = mi0Var != null ? mi0Var.p0() : null;
        int i = 0;
        for (ei7 ei7Var : vn3Var.z()) {
            int i2 = i + 1;
            ai7 ai7Var = listP0 != null ? (ai7) gl0.E0(i, listP0) : null;
            if ((ai7Var == null || set == null || !set.contains(ai7Var)) && !ei7Var.c() && !gl0.w0(linkedHashSet, ei7Var.b().L().a()) && !t73.d(ei7Var.b().L(), bq6Var.L())) {
                vn3 vn3VarB = ei7Var.b();
                vn3VarB.getClass();
                m(vn3VarB, bq6Var, linkedHashSet, set);
            }
            i = i2;
        }
    }

    public static HashMap n(l92 l92Var) {
        l92Var.a();
        String str = l92Var.b;
        l92Var.a();
        y92 y92Var = l92Var.c;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        map3.put("name", str);
        map3.put("automaticDataCollectionEnabled", Boolean.valueOf(l92Var.j()));
        map2.put("apiKey", y92Var.a);
        map2.put("appId", y92Var.b);
        map2.put("projectId", y92Var.g);
        map2.put("databaseURL", y92Var.c);
        map2.put("measurementId", y92Var.d);
        map2.put("messagingSenderId", y92Var.e);
        map2.put("storageBucket", y92Var.f);
        if (ReactNativeFirebaseAppModule.authDomains.get(str) != null) {
            map2.put("authDomain", ReactNativeFirebaseAppModule.authDomains.get(str));
        }
        map.put("options", map2);
        map.put("appConfig", map3);
        return map;
    }

    public static final String o(Collection collection) {
        collection.getClass();
        return !collection.isEmpty() ? n17.S(gl0.H0(collection, ",\n", "\n", "\n", null, 56)).concat("},") : " }";
    }

    public static int p(byte b2, byte b3, byte b4, byte b5) {
        return (b2 << 24) | ((b3 & 255) << 16) | ((b4 & 255) << 8) | (b5 & 255);
    }

    public static sq2 q(SSLSession sSLSession) {
        List listK;
        List listK2 = dr1.x;
        String cipherSuite = sSLSession.getCipherSuite();
        if (cipherSuite == null) {
            a66.m("cipherSuite == null");
            return null;
        }
        if (cipherSuite.equals("TLS_NULL_WITH_NULL_NULL") ? true : cipherSuite.equals("SSL_NULL_WITH_NULL_NULL")) {
            c82.l("cipherSuite == ".concat(cipherSuite));
            return null;
        }
        ug0 ug0VarM = ug0.b.m(cipherSuite);
        String protocol = sSLSession.getProtocol();
        if (protocol == null) {
            a66.m("tlsVersion == null");
            return null;
        }
        if ("NONE".equals(protocol)) {
            c82.l("tlsVersion == NONE");
            return null;
        }
        wb7 wb7VarN = pb6.n(protocol);
        try {
            Certificate[] peerCertificates = sSLSession.getPeerCertificates();
            if (peerCertificates != null) {
                listK = rq7.k(Arrays.copyOf(peerCertificates, peerCertificates.length));
            } else {
                listK = listK2;
            }
        } catch (SSLPeerUnverifiedException unused) {
        }
        Certificate[] localCertificates = sSLSession.getLocalCertificates();
        if (localCertificates != null) {
            listK2 = rq7.k(Arrays.copyOf(localCertificates, localCertificates.length));
        }
        return new sq2(wb7VarN, ug0VarM, listK2, new rq2(1, listK));
    }

    public static final gn3 r(vn3 vn3Var) {
        vn3Var.getClass();
        gn3 gn3VarG = vn3Var.L().g();
        gn3VarG.getClass();
        return gn3VarG;
    }

    public static JSONObject s(rn7 rn7Var, rn7 rn7Var2, rn7 rn7Var3) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (rn7Var != null) {
            String string = rn7Var.a.toString();
            string.getClass();
            String lowerCase = string.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            jSONObject.put("Expo-Current-Update-ID", lowerCase);
        }
        if (rn7Var2 != null) {
            String string2 = rn7Var2.a.toString();
            string2.getClass();
            String lowerCase2 = string2.toLowerCase(Locale.ROOT);
            lowerCase2.getClass();
            jSONObject.put("Expo-Embedded-Update-ID", lowerCase2);
        }
        if (rn7Var3 != null) {
            String string3 = rn7Var3.a.toString();
            string3.getClass();
            String lowerCase3 = string3.toLowerCase(Locale.ROOT);
            lowerCase3.getClass();
            jSONObject.put("Expo-Requested-Update-ID", lowerCase3);
        }
        return jSONObject;
    }

    public static JSONObject t(UpdatesDatabase updatesDatabase, bo7 bo7Var, rn7 rn7Var, rn7 rn7Var2) throws JSONException {
        updatesDatabase.getClass();
        bo7Var.getClass();
        int i = hj7.g;
        JSONObject jSONObjectR = hj7.r(m93.A, updatesDatabase, bo7Var);
        if (jSONObjectR == null) {
            jSONObjectR = new JSONObject();
        }
        JSONObject jSONObjectR2 = hj7.r(m93.z, updatesDatabase, bo7Var);
        k14 k14VarD = jSONObjectR2 != null ? hj7.d(jSONObjectR2) : null;
        String str = "";
        if (k14VarD != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(y14.Q(k14VarD.F));
            for (Map.Entry entry : (l14) k14VarD.entrySet()) {
                linkedHashMap.put(entry.getKey(), c17.b((String) entry.getValue()));
            }
            Iterator it = linkedHashMap.keySet().iterator();
            while (it.hasNext()) {
                vj8.c((String) it.next());
            }
            Map mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
            StringBuilder sb = new StringBuilder();
            String str2 = "";
            for (Map.Entry entry2 : mapUnmodifiableMap.entrySet()) {
                sb.append(str2);
                String str3 = (String) entry2.getKey();
                ps3 ps3Var = (ps3) entry2.getValue();
                sb.append(str3);
                if (Boolean.TRUE.equals(ps3Var.get())) {
                    ps3Var.a().a(sb);
                } else {
                    sb.append("=");
                    ps3Var.l(sb);
                }
                str2 = ", ";
            }
            jSONObjectR.put("Expo-Extra-Params", sb.toString());
        }
        if (rn7Var != null) {
            String string = rn7Var.a.toString();
            string.getClass();
            String lowerCase = string.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            jSONObjectR.put("Expo-Current-Update-ID", lowerCase);
        }
        if (rn7Var2 != null) {
            String string2 = rn7Var2.a.toString();
            string2.getClass();
            String lowerCase2 = string2.toLowerCase(Locale.ROOT);
            lowerCase2.getClass();
            jSONObjectR.put("Expo-Embedded-Update-ID", lowerCase2);
        }
        on7 on7VarY = updatesDatabase.y();
        on7VarY.getClass();
        TreeMap treeMap = i66.F;
        i66 i66VarC = j93.c(0, "SELECT id FROM updates WHERE failed_launch_count > 0 ORDER BY commit_time DESC LIMIT 5;");
        e66 e66Var = on7VarY.a;
        e66Var.b();
        Cursor cursorZ = g07.z(e66Var, i66VarC);
        try {
            ArrayList arrayList = new ArrayList(cursorZ.getCount());
            while (cursorZ.moveToNext()) {
                byte[] blob = cursorZ.getBlob(0);
                blob.getClass();
                on7VarY.c.getClass();
                arrayList.add(bu0.a(blob));
            }
            cursorZ.close();
            i66VarC.p();
            if (!arrayList.isEmpty()) {
                ArrayList<ps3> arrayList2 = new ArrayList(il0.j0(arrayList, 10));
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(c17.b(((UUID) it2.next()).toString()));
                }
                StringBuilder sb2 = new StringBuilder();
                for (ps3 ps3Var2 : arrayList2) {
                    sb2.append(str);
                    ps3Var2.l(sb2);
                    str = ", ";
                }
                jSONObjectR.put("Expo-Recent-Failed-Update-IDs", sb2.toString());
            }
            return jSONObjectR;
        } catch (Throwable th) {
            cursorZ.close();
            i66VarC.p();
            throw th;
        }
    }

    public static final vn3 u(ai7 ai7Var) {
        Object obj;
        List upperBounds = ai7Var.getUpperBounds();
        upperBounds.getClass();
        upperBounds.isEmpty();
        List upperBounds2 = ai7Var.getUpperBounds();
        upperBounds2.getClass();
        Iterator it = upperBounds2.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            li0 li0VarA = ((vn3) next).L().a();
            if4 if4Var = li0VarA instanceof if4 ? (if4) li0VarA : null;
            if (if4Var != null && if4Var.q() != wh0.y && if4Var.q() != wh0.B) {
                obj = next;
                break;
            }
        }
        vn3 vn3Var = (vn3) obj;
        if (vn3Var != null) {
            return vn3Var;
        }
        List upperBounds3 = ai7Var.getUpperBounds();
        upperBounds3.getClass();
        Object objB0 = gl0.B0(upperBounds3);
        objB0.getClass();
        return (vn3) objB0;
    }

    public static final ArrayList v(ja0 ja0Var) {
        ja0Var.getClass();
        try {
            if (!(ja0Var instanceof fh4)) {
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(ja0Var.b() ? ja0Var.c() : L(ja0Var));
                return arrayList;
            }
            ArrayList arrayList2 = ((fh4) ja0Var).a;
            ArrayList arrayList3 = new ArrayList(arrayList2.size());
            int size = arrayList2.size();
            for (int i = 0; i < size; i++) {
                Object obj = arrayList2.get(i);
                obj.getClass();
                arrayList3.add(L((ja0) obj));
            }
            return arrayList3;
        } catch (UnsupportedEncodingException e2) {
            c82.o(e2);
            return null;
        }
    }

    public static z66 w(Display display, int i) {
        RoundedCorner roundedCornerN;
        int i2;
        if (Build.VERSION.SDK_INT < 31 || (roundedCornerN = ym.n(display, i)) == null) {
            return null;
        }
        int iC = y66.c(roundedCornerN);
        if (iC != 0) {
            i2 = 1;
            if (iC != 1) {
                i2 = 2;
                if (iC != 2) {
                    i2 = 3;
                    if (iC != 3) {
                        p70.s(pa3.g(iC, "Invalid position: "));
                        return null;
                    }
                }
            }
        } else {
            i2 = 0;
        }
        return new z66(i2, y66.u(roundedCornerN), y66.d(roundedCornerN));
    }

    public static final boolean x(ai7 ai7Var, eh7 eh7Var, Set set) {
        ai7Var.getClass();
        List<vn3> upperBounds = ai7Var.getUpperBounds();
        upperBounds.getClass();
        if (upperBounds.isEmpty()) {
            return false;
        }
        for (vn3 vn3Var : upperBounds) {
            vn3Var.getClass();
            if (e(vn3Var, ai7Var.Z().L(), set) && (eh7Var == null || t73.d(vn3Var.L(), eh7Var))) {
                return true;
            }
        }
        return false;
    }

    public static /* synthetic */ boolean y(ai7 ai7Var, eh7 eh7Var, int i) {
        if ((i & 2) != 0) {
            eh7Var = null;
        }
        return x(ai7Var, eh7Var, null);
    }

    public static int z(int[] iArr, int i, int i2, int i3) {
        while (i2 < i3) {
            if (iArr[i2] == i) {
                return i2;
            }
            i2++;
        }
        return -1;
    }
}
