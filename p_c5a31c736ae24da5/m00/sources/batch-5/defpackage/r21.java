package defpackage;

import android.content.ClipData;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.media.Rating;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.telephony.TelephonyManager;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.bridge.ReactApplicationContext;
import com.testranker.android.R;
import expo.modules.filesystem.FileSystemDirectory;
import expo.modules.filesystem.FileSystemFile;
import expo.modules.filesystem.FileSystemPath;
import expo.modules.kotlin.records.Record;
import java.io.EOFException;
import java.io.IOException;
import java.io.Serializable;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class r21 implements os0, jv4, bb0, ib0, j51, oh, t21, x93, ln3, zv7, c15, o27 {
    public static r21 A;
    public static final i80 y = new i80(1);
    public static final r21 z = new r21();
    public Object x;

    public r21(List list) {
        list.getClass();
        List listB1 = gl0.b1(list);
        this.x = listB1;
        if (listB1.isEmpty()) {
            p70.s("[RNScreens] At least one detent must be provided.");
            throw null;
        }
        if (listB1.size() > 3) {
            p70.q(bv0.g("[RNScreens] Maximum of 3 detents supported, got ", listB1.size(), "."));
            throw null;
        }
        if (v()) {
            return;
        }
        Iterator it = listB1.iterator();
        while (it.hasNext()) {
            double dDoubleValue = ((Number) it.next()).doubleValue();
            if (0.0d > dDoubleValue || dDoubleValue > 1.0d) {
                a66.g("[RNScreens] Detent values must be within 0.0 and 1.0, got ", dDoubleValue);
                throw null;
            }
        }
        List list2 = (List) this.x;
        list2.getClass();
        if (list2.equals(gl0.V0(gl0.b1(gl0.e1(list2))))) {
            return;
        }
        p70.s("[RNScreens] Detents must be sorted in strictly ascending order.");
        throw null;
    }

    public static Object u(Object obj, Object... objArr) throws NoSuchMethodException {
        Class<?> cls = obj.getClass();
        ArrayList arrayList = new ArrayList(objArr.length);
        for (Object obj2 : objArr) {
            arrayList.add(obj2.getClass());
        }
        Class[] clsArr = (Class[]) arrayList.toArray(new Class[0]);
        Method declaredMethod = cls.getDeclaredMethod("endCall", (Class[]) Arrays.copyOf(clsArr, clsArr.length));
        declaredMethod.setAccessible(true);
        return declaredMethod.invoke(obj, objArr);
    }

    public mn3 A(vi4 vi4Var) {
        if ("b".equals(vi4Var.b())) {
            return new av5(this, 2);
        }
        return null;
    }

    public boolean B() {
        TelephonyManager telephonyManager = (TelephonyManager) this.x;
        try {
            Method declaredMethod = telephonyManager.getClass().getDeclaredMethod("getITelephony", null);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(telephonyManager, null);
            if (objInvoke != null) {
                Method declaredMethod2 = objInvoke.getClass().getDeclaredMethod("endCall", null);
                declaredMethod2.setAccessible(true);
                declaredMethod2.invoke(objInvoke, null);
                return true;
            }
        } catch (Exception unused) {
            try {
                Method declaredMethod3 = telephonyManager.getClass().getDeclaredMethod("getITelephonyMSim", null);
                declaredMethod3.setAccessible(true);
                Object objInvoke2 = declaredMethod3.invoke(telephonyManager, null);
                if (objInvoke2 != null) {
                    if (t73.d(u(objInvoke2, 0), Boolean.FALSE)) {
                        u(objInvoke2, 1);
                    }
                }
            } catch (Exception unused2) {
            }
            return false;
        }
        return true;
    }

    public void C(String str, Bitmap bitmap) {
        Integer num = (Integer) e64.z.get(str);
        if (num == null || num.intValue() == 2) {
            ((Bundle) this.x).putParcelable(str, bitmap);
        } else {
            p70.s(dr0.j("The ", str, " key cannot be used to put a Bitmap"));
        }
    }

    public void D(xa0 xa0Var, l46 l46Var) {
        ((bn0) this.x).complete(l46Var);
    }

    public void F(String str, long j) {
        Integer num = (Integer) e64.z.get(str);
        if (num == null || num.intValue() == 0) {
            ((Bundle) this.x).putLong(str, j);
        } else {
            p70.s(dr0.j("The ", str, " key cannot be used to put a long"));
        }
    }

    public Object G(td5 td5Var, Object obj) {
        hi3 hi3Var = (hi3) this.x;
        td5Var.getClass();
        ((Unit) obj).getClass();
        int i = (td5Var.R != null ? 1 : 0) + (td5Var.S != null ? 1 : 0);
        if (td5Var.D) {
            if (i == 0) {
                return new ri3(hi3Var, td5Var);
            }
            if (i == 1) {
                return new ui3(hi3Var, td5Var);
            }
            if (i == 2) {
                return new wi3(hi3Var, td5Var);
            }
        } else {
            if (i == 0) {
                return new nj3(hi3Var, td5Var);
            }
            if (i == 1) {
                return new rj3(hi3Var, td5Var);
            }
            if (i == 2) {
                return new vj3(hi3Var, td5Var);
            }
        }
        c82.t(td5Var, "Unsupported property: ");
        return null;
    }

    public Object H(tk2 tk2Var, Object obj) {
        ((Unit) obj).getClass();
        return new mi3((hi3) this.x, tk2Var);
    }

    public void I(String str, tl5 tl5Var) {
        Rating rating;
        float f = tl5Var.y;
        Integer num = (Integer) e64.z.get(str);
        if (num != null && num.intValue() != 3) {
            p70.s(dr0.j("The ", str, " key cannot be used to put a Rating"));
            return;
        }
        Bundle bundle = (Bundle) this.x;
        if (tl5Var.z == null) {
            boolean zB = tl5Var.b();
            int i = tl5Var.x;
            if (zB) {
                switch (i) {
                    case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                        tl5Var.z = Rating.newHeartRating(i == 1 && f == 1.0f);
                        break;
                    case 2:
                        tl5Var.z = Rating.newThumbRating(i == 2 && f == 1.0f);
                        break;
                    case 3:
                    case 4:
                    case 5:
                        tl5Var.z = Rating.newStarRating(i, tl5Var.a());
                        break;
                    case 6:
                        if (i != 6 || !tl5Var.b()) {
                            f = -1.0f;
                        }
                        tl5Var.z = Rating.newPercentageRating(f);
                        break;
                    default:
                        rating = null;
                        break;
                }
            } else {
                tl5Var.z = Rating.newUnratedRating(i);
            }
            rating = tl5Var.z;
        } else {
            rating = tl5Var.z;
        }
        bundle.putParcelable(str, rating);
    }

    public void J(String str, String str2) {
        Integer num = (Integer) e64.z.get(str);
        if (num == null || num.intValue() == 1) {
            ((Bundle) this.x).putCharSequence(str, str2);
        } else {
            p70.s(dr0.j("The ", str, " key cannot be used to put a String"));
        }
    }

    public void K(String str, CharSequence charSequence) {
        Integer num = (Integer) e64.z.get(str);
        if (num == null || num.intValue() == 1) {
            ((Bundle) this.x).putCharSequence(str, charSequence);
        } else {
            p70.s(dr0.j("The ", str, " key cannot be used to put a CharSequence"));
        }
    }

    public Object L(if4 if4Var, Object obj) {
        return null;
    }

    public ln3 M(uh0 uh0Var, vi4 vi4Var) {
        return null;
    }

    public Object O(pz4 pz4Var, Object obj) {
        return null;
    }

    public void P(xa0 xa0Var, Throwable th) {
        ((bn0) this.x).completeExceptionally(th);
    }

    public Object R(jh0 jh0Var, Object obj) {
        return H(jh0Var, obj);
    }

    public Object S(Object obj) {
        Record record = (Record) obj;
        if (record != null) {
            return un2.Z(record, (zy4) this.x);
        }
        return null;
    }

    public void T(Object obj) {
        p00 p00Var = (p00) this.x;
        if (((Boolean) obj).booleanValue()) {
            if (p00Var.e0()) {
                p00Var.j0(p00Var.t(R.string.fingerprint_not_recognized));
            }
            x00 x00Var = p00Var.u0;
            if (x00Var.l) {
                Executor naVar = x00Var.b;
                if (naVar == null) {
                    naVar = new na(2);
                }
                naVar.execute(new c7(6, p00Var));
            } else {
                Log.w("BiometricFragment", "Failure not sent to client. Client is not awaiting a result.");
            }
            x00 x00Var2 = p00Var.u0;
            if (x00Var2.s == null) {
                x00Var2.s = new gi4();
            }
            x00.h(x00Var2.s, Boolean.FALSE);
        }
    }

    public Intent a(re reVar, Serializable serializable) {
        Intent intent;
        t42 t42Var = (t42) serializable;
        t42Var.getClass();
        List list = t42Var.y;
        if (t42Var.A == q35.x) {
            intent = new Intent("android.intent.action.OPEN_DOCUMENT");
            String str = (String) gl0.D0(list);
            if (str == null) {
                str = "*/*";
            }
            intent.setType(str);
            if (list.size() > 1) {
                intent.putExtra("android.intent.extra.MIME_TYPES", (String[]) list.toArray(new String[0]));
            }
            intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", t42Var.z);
        } else {
            intent = new Intent("android.intent.action.OPEN_DOCUMENT_TREE");
        }
        if (Build.VERSION.SDK_INT >= 26) {
            intent.putExtra("android.provider.extra.INITIAL_URI", t42Var.x);
        }
        return intent;
    }

    public Object b(Serializable serializable, int i, Intent intent) {
        FileSystemPath fileSystemFile;
        Object fileSystemFile2;
        hf4 hf4Var = (hf4) this.x;
        q35 q35Var = ((t42) serializable).A;
        if (i == 0 || intent == null) {
            return u42.a;
        }
        int flags = intent.getFlags() & 3;
        if (intent.getClipData() == null) {
            Uri data = intent.getData();
            if (data != null) {
                ReactApplicationContext reactApplicationContextF = hf4Var.getAppContext().b.f();
                if (reactApplicationContextF == null) {
                    p70.s("React Application Context is null");
                    return null;
                }
                ContentResolver contentResolver = reactApplicationContextF.getContentResolver();
                contentResolver.getClass();
                contentResolver.takePersistableUriPermission(data, flags);
            } else {
                data = null;
            }
            int iOrdinal = q35Var.ordinal();
            if (iOrdinal == 0) {
                if (data == null) {
                    data = Uri.EMPTY;
                }
                data.getClass();
                fileSystemFile2 = new FileSystemFile(data);
            } else {
                if (iOrdinal != 1) {
                    c82.b();
                    return null;
                }
                if (data == null) {
                    data = Uri.EMPTY;
                }
                data.getClass();
                fileSystemFile2 = new FileSystemDirectory(data);
            }
            return new v42(hl0.S(fileSystemFile2));
        }
        ArrayList arrayList = new ArrayList();
        ClipData clipData = intent.getClipData();
        clipData.getClass();
        int itemCount = clipData.getItemCount();
        for (int i2 = 0; i2 < itemCount; i2++) {
            ClipData clipData2 = intent.getClipData();
            clipData2.getClass();
            Uri uri = clipData2.getItemAt(i2).getUri();
            if (uri != null) {
                ReactApplicationContext reactApplicationContextF2 = hf4Var.getAppContext().b.f();
                if (reactApplicationContextF2 == null) {
                    p70.s("React Application Context is null");
                    return null;
                }
                ContentResolver contentResolver2 = reactApplicationContextF2.getContentResolver();
                contentResolver2.getClass();
                contentResolver2.takePersistableUriPermission(uri, flags);
                int iOrdinal2 = q35Var.ordinal();
                if (iOrdinal2 == 0) {
                    fileSystemFile = new FileSystemFile(uri);
                } else {
                    if (iOrdinal2 != 1) {
                        c82.b();
                        return null;
                    }
                    fileSystemFile = new FileSystemDirectory(uri);
                }
                arrayList.add(fileSystemFile);
            }
        }
        return new v42(arrayList);
    }

    public Object c(ud5 ud5Var, Object obj) {
        return H(ud5Var, obj);
    }

    public Object d(bs7 bs7Var, Object obj) {
        return null;
    }

    public Object e(v4 v4Var, Object obj) {
        return null;
    }

    public int f(View view) {
        return (view.getTop() - ((dx5) view.getLayoutParams()).b.top) - ((ViewGroup.MarginLayoutParams) ((dx5) view.getLayoutParams())).topMargin;
    }

    public av0 g(av0 av0Var) {
        return av0Var instanceof o06 ? av0Var : new v8(-((m34) this.x).j(), av0Var);
    }

    public i56 getReturnType() {
        return i56.H;
    }

    public Object h(so3 so3Var, Object obj) {
        return null;
    }

    public int i() {
        return ((cx5) this.x).G();
    }

    public int l() {
        cx5 cx5Var = (cx5) this.x;
        return cx5Var.o - cx5Var.D();
    }

    public w21 m() {
        return new v70((byte[]) this.x);
    }

    public View n(int i) {
        return ((cx5) this.x).u(i);
    }

    public Object o(yd5 yd5Var, Object obj) {
        return H(yd5Var, obj);
    }

    public SharedPreferences p() {
        if (((SharedPreferences) this.x) == null) {
            this.x = qs5.e.getSharedPreferences("io.invertase.firebase", 0);
        }
        return (SharedPreferences) this.x;
    }

    public int q(View view) {
        return view.getBottom() + ((dx5) view.getLayoutParams()).b.bottom + ((ViewGroup.MarginLayoutParams) ((dx5) view.getLayoutParams())).bottomMargin;
    }

    public Object r(Uri uri, a31 a31Var) throws IOException {
        try {
            XmlPullParser xmlPullParserNewPullParser = ((XmlPullParserFactory) this.x).newPullParser();
            xmlPullParserNewPullParser.setInput(a31Var, null);
            return (uv6) new zv6(uri.toString()).f(xmlPullParserNewPullParser);
        } catch (XmlPullParserException e) {
            if (e.getDetail() instanceof IOException) {
                throw ((IOException) e.getDetail());
            }
            throw b15.b(null, e);
        }
    }

    public Object s(yp3 yp3Var, Object obj) {
        return null;
    }

    public Object t(bg1 bg1Var, Object obj) {
        return null;
    }

    public boolean v() {
        List list = (List) this.x;
        return list.size() == 1 && ((Number) list.get(0)).doubleValue() == -1.0d;
    }

    public int x(int i) {
        List list = (List) this.x;
        return (int) (((Number) list.get(list.size() - 1)).doubleValue() * ((double) i));
    }

    public jd4 y(b12 b12Var, qy2 qy2Var, int i) {
        int i2;
        y05 y05Var = (y05) this.x;
        int i3 = 0;
        jd4 jd4VarJ = null;
        while (true) {
            int i4 = 0;
            while (true) {
                int i5 = i4 % 10;
                int i6 = i5 + 10;
                if (i5 == 0 && i4 != 0) {
                    byte[] bArr = y05Var.a;
                    System.arraycopy(bArr, 10, bArr, 0, 9);
                }
                int i7 = i4 == 0 ? 10 : 1;
                try {
                    b12Var.x(y05Var.a, i6 - i7, i7);
                    y05Var.N(i5);
                    y05Var.M(i6);
                    if (y05Var.a() < 3) {
                        c82.c(y05Var.b, y05Var.c);
                        return null;
                    }
                    int iD = y05Var.D();
                    i2 = y05Var.b - 3;
                    y05Var.b = i2;
                    if (iD == 4801587) {
                        break;
                    }
                    if (ve2.l(y05Var.i()) == -1) {
                        if (i4 == 0) {
                            y05Var.c(20);
                        }
                        i4++;
                        if (i4 > i) {
                        }
                    }
                    b12Var.r();
                    b12Var.k(i3);
                    return jd4VarJ;
                } catch (EOFException unused) {
                }
            }
            y05Var.O(6);
            int iZ = y05Var.z();
            int i8 = iZ + 10;
            if (jd4VarJ == null) {
                byte[] bArr2 = new byte[i8];
                System.arraycopy(y05Var.a, i2, bArr2, 0, 10);
                b12Var.x(bArr2, 10, iZ);
                jd4VarJ = new sy2(qy2Var).J(bArr2, i8);
            } else {
                b12Var.k(iZ);
            }
            i3 += i8;
        }
    }

    public Object z(of4 of4Var, Object obj) {
        return null;
    }

    public void j() {
    }

    public void k(vi4 vi4Var, Object obj) {
    }

    public void w(vi4 vi4Var, xh0 xh0Var) {
    }

    public void E(vi4 vi4Var, uh0 uh0Var, vi4 vi4Var2) {
    }

    public /* synthetic */ r21(Object obj) {
        this.x = obj;
    }

    public r21(int i) {
        switch (i) {
            case 3:
                this.x = new AtomicReference(null);
                return;
            case 17:
                this.x = new y05(10);
                return;
            case 20:
                this.x = new HashSet();
                return;
            case 22:
                this.x = new Bundle();
                return;
            case 28:
                try {
                    this.x = XmlPullParserFactory.newInstance();
                    return;
                } catch (XmlPullParserException e) {
                    a66.h("Couldn't create XmlPullParserFactory instance", e);
                    throw null;
                }
            case 29:
                this.x = new v60(21);
                return;
            default:
                this.x = new HashMap();
                return;
        }
    }

    public r21(Context context) {
        context.getClass();
        Object systemService = context.getSystemService("phone");
        systemService.getClass();
        this.x = (TelephonyManager) systemService;
    }
}
