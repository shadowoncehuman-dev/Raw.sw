package defpackage;

import android.R;
import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.UIManager;
import com.horcrux.svg.SVGLength$UnitType;
import com.razorpay.rn.RazorpayModuleImpl;
import com.truecaller.android.sdk.oAuth.TcSdkOptions;
import java.lang.reflect.Proxy;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class to {
    public static AudioManager a;
    public static final char[] b = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public static final ic3 c = new ic3("COMPLETING_ALREADY", 1);
    public static final ic3 d = new ic3("COMPLETING_WAITING_CHILDREN", 1);
    public static final ic3 e = new ic3("COMPLETING_RETRY", 1);
    public static final ic3 f = new ic3("TOO_LATE_TO_CANCEL", 1);
    public static final ic3 g = new ic3("SEALED", 1);
    public static final vq1 h = new vq1(false);
    public static final vq1 i = new vq1(true);
    public static final int[] j = {R.attr.stateListAnimator};

    public static LinkedHashSet A(vi4 vi4Var, Collection collection, Collection collection2, if4 if4Var, st1 st1Var, xy4 xy4Var, boolean z) {
        if (vi4Var == null) {
            a(12);
            throw null;
        }
        if (collection == null) {
            a(13);
            throw null;
        }
        if (if4Var == null) {
            a(15);
            throw null;
        }
        if (st1Var == null) {
            a(16);
            throw null;
        }
        if (xy4Var == null) {
            a(17);
            throw null;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        xy4Var.h(vi4Var, collection, collection2, if4Var, new we1(st1Var, linkedHashSet, z));
        return linkedHashSet;
    }

    public static LinkedHashSet B(st1 st1Var, if4 if4Var, vi4 vi4Var, xy4 xy4Var, AbstractCollection abstractCollection, Collection collection) {
        if (vi4Var == null) {
            a(0);
            throw null;
        }
        if (if4Var == null) {
            a(3);
            throw null;
        }
        if (st1Var == null) {
            a(4);
            throw null;
        }
        if (xy4Var != null) {
            return A(vi4Var, abstractCollection, collection, if4Var, st1Var, xy4Var, false);
        }
        a(5);
        throw null;
    }

    public static LinkedHashSet C(st1 st1Var, if4 if4Var, vi4 vi4Var, xy4 xy4Var, AbstractCollection abstractCollection, Collection collection) {
        if (vi4Var == null) {
            a(6);
            throw null;
        }
        if (collection == null) {
            a(7);
            throw null;
        }
        if (if4Var == null) {
            a(9);
            throw null;
        }
        if (st1Var == null) {
            a(10);
            throw null;
        }
        if (xy4Var != null) {
            return A(vi4Var, collection, abstractCollection, if4Var, st1Var, xy4Var, true);
        }
        a(11);
        throw null;
    }

    public static void D(oe oeVar, float f2) {
        int integer = oeVar.getResources().getInteger(com.testranker.android.R.integer.app_bar_elevation_anim_duration);
        StateListAnimator stateListAnimator = new StateListAnimator();
        long j2 = integer;
        stateListAnimator.addState(new int[]{R.attr.state_enabled, com.testranker.android.R.attr.state_liftable, -com.testranker.android.R.attr.state_lifted}, ObjectAnimator.ofFloat(oeVar, "elevation", 0.0f).setDuration(j2));
        stateListAnimator.addState(new int[]{R.attr.state_enabled}, ObjectAnimator.ofFloat(oeVar, "elevation", f2).setDuration(j2));
        stateListAnimator.addState(new int[0], ObjectAnimator.ofFloat(oeVar, "elevation", 0.0f).setDuration(0L));
        oeVar.setStateListAnimator(stateListAnimator);
    }

    public static final void E(View view, z75 z75Var, uy4 uy4Var) {
        int i2;
        view.getClass();
        z75Var.getClass();
        uy4Var.getClass();
        if (ak4.c.syncAndroidClipBoundsWithOverflow()) {
            int iOrdinal = z75Var.ordinal();
            if (iOrdinal != 0) {
                i2 = 2;
                if (iOrdinal != 1) {
                    if (iOrdinal == 2) {
                        i2 = 12;
                    } else {
                        if (iOrdinal != 3) {
                            c82.b();
                            return;
                        }
                        i2 = 8;
                    }
                }
            } else {
                i2 = 6;
            }
            view.setTag(com.testranker.android.R.id.important_for_interaction, Integer.valueOf((uy4Var == uy4.y ? 16 : 0) | i2));
        }
    }

    public static int F(ReadableArray readableArray, float[] fArr, float f2) {
        int size = readableArray.size();
        if (size != 6) {
            return size;
        }
        fArr[0] = (float) readableArray.getDouble(0);
        fArr[1] = (float) readableArray.getDouble(2);
        fArr[2] = ((float) readableArray.getDouble(4)) * f2;
        fArr[3] = (float) readableArray.getDouble(1);
        fArr[4] = (float) readableArray.getDouble(3);
        fArr[5] = ((float) readableArray.getDouble(5)) * f2;
        return 6;
    }

    public static final Object G(Object obj) {
        c43 c43Var;
        d43 d43Var = obj instanceof d43 ? (d43) obj : null;
        return (d43Var == null || (c43Var = d43Var.a) == null) ? obj : c43Var;
    }

    public static String H(Context context, String str) {
        lq7.l(context);
        Resources resources = context.getResources();
        if (TextUtils.isEmpty(str)) {
            str = qj8.G(context);
        }
        int identifier = resources.getIdentifier("google_app_id", "string", str);
        if (identifier == 0) {
            return null;
        }
        try {
            return resources.getString(identifier);
        } catch (Resources.NotFoundException unused) {
            return null;
        }
    }

    public static String I(String str, String[] strArr, String[] strArr2) {
        int iMin = Math.min(strArr.length, strArr2.length);
        for (int i2 = 0; i2 < iMin; i2++) {
            String str2 = strArr[i2];
            if ((str == null && str2 == null) || (str != null && str.equals(str2))) {
                return strArr2[i2];
            }
        }
        return null;
    }

    public static /* synthetic */ void a(int i2) {
        String str = i2 != 18 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i2 != 18 ? 3 : 2];
        switch (i2) {
            case 1:
            case 7:
            case 13:
                objArr[0] = "membersFromSupertypes";
                break;
            case 2:
            case 8:
            case 14:
                objArr[0] = "membersFromCurrent";
                break;
            case 3:
            case 9:
            case 15:
                objArr[0] = "classDescriptor";
                break;
            case 4:
            case 10:
            case 16:
                objArr[0] = "errorReporter";
                break;
            case 5:
            case 11:
            case 17:
                objArr[0] = "overridingUtil";
                break;
            case 6:
            case 12:
            case TcSdkOptions.SDK_CONSENT_HEADING_LOGIN_TO_WITH_ONE_TAP /* 19 */:
            default:
                objArr[0] = RazorpayModuleImpl.MAP_KEY_WALLET_NAME;
                break;
            case TcSdkOptions.SDK_CONSENT_HEADING_MANAGE_YOUR_DETAILS_WITH /* 18 */:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils";
                break;
            case TcSdkOptions.SDK_CONSENT_HEADING_SUBSCRIBE_TO /* 20 */:
                objArr[0] = "annotationClass";
                break;
        }
        if (i2 != 18) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils";
        } else {
            objArr[1] = "resolveOverrides";
        }
        switch (i2) {
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                objArr[2] = "resolveOverridesForStaticMembers";
                break;
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
                objArr[2] = "resolveOverrides";
                break;
            case TcSdkOptions.SDK_CONSENT_HEADING_MANAGE_YOUR_DETAILS_WITH /* 18 */:
                break;
            case TcSdkOptions.SDK_CONSENT_HEADING_LOGIN_TO_WITH_ONE_TAP /* 19 */:
            case TcSdkOptions.SDK_CONSENT_HEADING_SUBSCRIBE_TO /* 20 */:
                objArr[2] = "getAnnotationParameterByName";
                break;
            default:
                objArr[2] = "resolveOverridesForNonStaticMembers";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i2 == 18) {
            throw new IllegalStateException(str2);
        }
    }

    public static /* synthetic */ void b(int i2) {
        Object[] objArr = new Object[3];
        switch (i2) {
            case 1:
            case 4:
                objArr[0] = "b";
                break;
            case 2:
            case 7:
                objArr[0] = "typeCheckingProcedure";
                break;
            case 3:
            default:
                objArr[0] = "a";
                break;
            case 5:
            case 10:
                objArr[0] = "subtype";
                break;
            case 6:
            case 11:
                objArr[0] = "supertype";
                break;
            case 8:
                objArr[0] = "type";
                break;
            case 9:
                objArr[0] = "typeProjection";
                break;
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/types/checker/TypeCheckerProcedureCallbacksImpl";
        switch (i2) {
            case 3:
            case 4:
                objArr[2] = "assertEqualTypeConstructors";
                break;
            case 5:
            case 6:
            case 7:
                objArr[2] = "assertSubtype";
                break;
            case 8:
            case 9:
                objArr[2] = "capture";
                break;
            case 10:
            case 11:
                objArr[2] = "noCorrespondingSupertype";
                break;
            default:
                objArr[2] = "assertEqualTypes";
                break;
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    public static int c(int i2, int i3, int i4) {
        if (i2 < i3) {
            return i3;
        }
        return i2 > i4 ? i4 : i2;
    }

    public static final int d(vn3 vn3Var) {
        vn3Var.getClass();
        rc rcVarW = vn3Var.getAnnotations().w(uy6.q);
        if (rcVarW == null) {
            return 0;
        }
        pq0 pq0Var = (pq0) x14.S(rcVarW.g(), vy6.e);
        pq0Var.getClass();
        return ((Number) ((pq0) ((o63) pq0Var)).a).intValue();
    }

    public static final Object e(Class cls, Map map, List list) {
        cls.getClass();
        list.getClass();
        z47 z47Var = new z47(new o4(3, map));
        Object objNewProxyInstance = Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new pc(cls, map, new z47(new t4(cls, map, 1, false)), z47Var, list));
        objNewProxyInstance.getClass();
        return objNewProxyInstance;
    }

    public static final bq6 f(gn3 gn3Var, cd cdVar, vn3 vn3Var, List list, ArrayList arrayList, vn3 vn3Var2, boolean z) {
        if4 if4VarK;
        cd edVar = pr2.y;
        ArrayList arrayList2 = new ArrayList(list.size() + arrayList.size() + (vn3Var != null ? 1 : 0) + 1);
        ArrayList arrayList3 = new ArrayList(il0.j0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            vn3 vn3Var3 = (vn3) it.next();
            vn3Var3.getClass();
            arrayList3.add(new xy6(vn3Var3));
        }
        arrayList2.addAll(arrayList3);
        xy6 xy6Var = vn3Var != null ? new xy6(vn3Var) : null;
        if (xy6Var != null) {
            arrayList2.add(xy6Var);
        }
        int i2 = 0;
        for (Object obj : arrayList) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                hl0.c0();
                throw null;
            }
            vn3 vn3Var4 = (vn3) obj;
            vn3Var4.getClass();
            arrayList2.add(new xy6(vn3Var4));
            i2 = i3;
        }
        arrayList2.add(new xy6(vn3Var2));
        int size = list.size() + arrayList.size() + (vn3Var == null ? 0 : 1);
        if (z) {
            if4VarK = gn3Var.w(size);
        } else {
            vi4 vi4Var = vy6.a;
            if4VarK = gn3Var.k("Function" + size);
        }
        if (vn3Var != null) {
            nf2 nf2Var = uy6.p;
            if (!cdVar.p(nf2Var)) {
                ArrayList arrayListM0 = gl0.M0(cdVar, new u60(gn3Var, nf2Var, er1.x));
                cdVar = arrayListM0.isEmpty() ? edVar : new ed(0, arrayListM0);
            }
        }
        if (!list.isEmpty()) {
            int size2 = list.size();
            nf2 nf2Var2 = uy6.q;
            if (!cdVar.p(nf2Var2)) {
                ArrayList arrayListM1 = gl0.M0(cdVar, new u60(gn3Var, nf2Var2, y14.R(new Pair(vy6.e, new o63(size2)))));
                if (!arrayListM1.isEmpty()) {
                    edVar = new ed(0, arrayListM1);
                }
                cdVar = edVar;
            }
        }
        return l70.F(hl0.d0(cdVar), if4VarK, arrayList2);
    }

    public static final vi4 g(vn3 vn3Var) {
        String str;
        rc rcVarW = vn3Var.getAnnotations().w(uy6.r);
        if (rcVarW != null) {
            Object objS0 = gl0.S0(rcVarW.g().values());
            i17 i17Var = objS0 instanceof i17 ? (i17) objS0 : null;
            if (i17Var != null && (str = (String) ((pq0) i17Var).a) != null) {
                if (!vi4.f(str)) {
                    str = null;
                }
                if (str != null) {
                    return vi4.e(str);
                }
            }
        }
        return null;
    }

    public static final hv0 h(Executor executor) {
        hv0 hv0Var;
        wj1 wj1Var = executor instanceof wj1 ? (wj1) executor : null;
        return (wj1Var == null || (hv0Var = wj1Var.x) == null) ? new nw1(executor) : hv0Var;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static double i(ua6 ua6Var, double d2, double d3, double d4) {
        double d5;
        if (ua6Var == null) {
            return 0.0d;
        }
        SVGLength$UnitType sVGLength$UnitType = ua6Var.b;
        double d6 = ua6Var.a;
        switch (fd5.a[sVGLength$UnitType.ordinal()]) {
            case 1:
            case 2:
                d4 = 1.0d;
                d6 *= d4;
                d5 = d6 * d3;
                break;
            case 3:
                d5 = (d6 / 100.0d) * d2;
                break;
            case 4:
                d6 *= d4;
                d5 = d6 * d3;
                break;
            case 5:
                d4 /= 2.0d;
                d6 *= d4;
                d5 = d6 * d3;
                break;
            case 6:
                d4 = 35.43307d;
                d6 *= d4;
                d5 = d6 * d3;
                break;
            case 7:
                d4 = 3.543307d;
                d6 *= d4;
                d5 = d6 * d3;
                break;
            case 8:
                d4 = 90.0d;
                d6 *= d4;
                d5 = d6 * d3;
                break;
            case 9:
                d4 = 1.25d;
                d6 *= d4;
                d5 = d6 * d3;
                break;
            case 10:
                d4 = 15.0d;
                d6 *= d4;
                d5 = d6 * d3;
                break;
            default:
                d5 = d6 * d3;
                break;
        }
        return d5 + 0.0d;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static double j(String str, double d2, double d3, double d4) {
        double dDoubleValue;
        String strTrim = str.trim();
        int length = strTrim.length();
        int i2 = length - 1;
        if (length == 0 || strTrim.equals("normal")) {
            return 0.0d;
        }
        if (strTrim.codePointAt(i2) == 37) {
            return (Double.valueOf(strTrim.substring(0, i2)).doubleValue() / 100.0d) * d2;
        }
        int i3 = length - 2;
        if (i3 > 0) {
            switch (strTrim.substring(i3)) {
                case "cm":
                    d4 = 35.43307d;
                    length = i3;
                    break;
                case "em":
                    length = i3;
                    break;
                case "in":
                    d4 = 90.0d;
                    length = i3;
                    break;
                case "mm":
                    d4 = 3.543307d;
                    length = i3;
                    break;
                case "pc":
                    d4 = 15.0d;
                    length = i3;
                    break;
                case "pt":
                    d4 = 1.25d;
                    length = i3;
                    break;
                case "px":
                    length = i3;
                    d4 = 1.0d;
                    break;
                default:
                    d4 = 1.0d;
                    break;
            }
            dDoubleValue = Double.valueOf(strTrim.substring(0, length)).doubleValue() * d4;
        } else {
            dDoubleValue = Double.valueOf(strTrim).doubleValue();
        }
        return dDoubleValue * d3;
    }

    public static bs7 k(vi4 vi4Var, if4 if4Var) {
        if (vi4Var == null) {
            a(19);
            throw null;
        }
        if (if4Var == null) {
            a(20);
            throw null;
        }
        Collection collectionJ = if4Var.j();
        if (collectionJ.size() != 1) {
            return null;
        }
        for (bs7 bs7Var : ((jh0) collectionJ.iterator().next()).K()) {
            if (bs7Var.getName().equals(vi4Var)) {
                return bs7Var;
            }
        }
        return null;
    }

    public static String l(xf2 xf2Var) {
        Signature[] signatureArrQ = q(xf2Var, xf2Var.getPackageName());
        if (signatureArrQ == null || signatureArrQ.length == 0) {
            return null;
        }
        return Base64.encodeToString(u(signatureArrQ[0].toByteArray()).getBytes(), 2);
    }

    public static synchronized AudioManager m(Context context) {
        try {
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                a = null;
            }
            AudioManager audioManager = a;
            if (audioManager != null) {
                return audioManager;
            }
            Looper looperMyLooper = Looper.myLooper();
            if (looperMyLooper != null && looperMyLooper != Looper.getMainLooper()) {
                fp0 fp0Var = new fp0();
                vv.r().execute(new e(applicationContext, fp0Var));
                fp0Var.a();
                AudioManager audioManager2 = a;
                audioManager2.getClass();
                return audioManager2;
            }
            AudioManager audioManager3 = (AudioManager) applicationContext.getSystemService("audio");
            a = audioManager3;
            audioManager3.getClass();
            return audioManager3;
        } catch (Throwable th) {
            throw th;
        }
    }

    public static Context n(rb rbVar) {
        Object z46Var;
        ArrayList arrayList = rbVar.a;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                rb rbVar2 = (rb) it.next();
                if (!(rbVar2 instanceof zd5)) {
                    return n(rbVar2);
                }
                zd5 zd5Var = (zd5) rbVar2;
                try {
                    UIManager uIManager = zd5Var.i;
                    z46Var = uIManager != null ? uIManager.resolveView(zd5Var.f) : null;
                } catch (Throwable th) {
                    z46Var = new z46(th);
                }
                if (z46Var instanceof z46) {
                    z46Var = null;
                }
                View view = (View) z46Var;
                if (view != null) {
                    return view.getContext();
                }
                return null;
            }
        }
        return null;
    }

    public static final List o(vn3 vn3Var) {
        vn3Var.getClass();
        w(vn3Var);
        int iD = d(vn3Var);
        if (iD == 0) {
            return dr1.x;
        }
        List listSubList = vn3Var.z().subList(0, iD);
        ArrayList arrayList = new ArrayList(il0.j0(listSubList, 10));
        Iterator it = listSubList.iterator();
        while (it.hasNext()) {
            arrayList.add(((ei7) it.next()).b());
        }
        return arrayList;
    }

    public static final dl2 p(li0 li0Var) {
        if (!(li0Var instanceof if4) || !gn3.J(li0Var)) {
            return null;
        }
        int i2 = af1.a;
        of2 of2VarG = ye1.g(li0Var);
        of2VarG.getClass();
        if (!of2VarG.d() || of2VarG.c()) {
            return null;
        }
        fl2 fl2Var = fl2.c;
        nf2 nf2VarB = of2VarG.g().b();
        String strB = of2VarG.f().b();
        strB.getClass();
        fl2Var.getClass();
        el2 el2VarA = fl2Var.a(nf2VarB, strB);
        if (el2VarA != null) {
            return el2VarA.a;
        }
        return null;
    }

    public static Signature[] q(Context context, String str) {
        try {
            return Build.VERSION.SDK_INT < 28 ? context.getPackageManager().getPackageInfo(str, 64).signatures : l10.c(context.getPackageManager().getPackageInfo(str, 134217728)).getApkContentsSigners();
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    public static Object r(String str, Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 34) {
            return r5.c(str, bundle);
        }
        Parcelable parcelable = bundle.getParcelable(str);
        if (h7.class.isInstance(parcelable)) {
            return parcelable;
        }
        return null;
    }

    public static final vn3 s(vn3 vn3Var) {
        vn3Var.getClass();
        w(vn3Var);
        if (vn3Var.getAnnotations().w(uy6.p) == null) {
            return null;
        }
        return ((ei7) vn3Var.z().get(d(vn3Var))).b();
    }

    public static final ii6 t(Object obj) {
        if (obj != un2.a) {
            return (ii6) obj;
        }
        a66.m("Does not contain segment");
        return null;
    }

    public static String u(byte[] bArr) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
            messageDigest.update(bArr);
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb = new StringBuilder();
            for (byte b2 : bArrDigest) {
                sb.append(Integer.toHexString((b2 >> 4) & 15));
                sb.append(Integer.toHexString(b2 & 15));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException unused) {
            return null;
        }
    }

    public static final List v(vn3 vn3Var) {
        vn3Var.getClass();
        w(vn3Var);
        List listZ = vn3Var.z();
        return listZ.subList(((!w(vn3Var) || vn3Var.getAnnotations().w(uy6.p) == null) ? 0 : 1) + d(vn3Var), listZ.size() - 1);
    }

    public static final boolean w(vn3 vn3Var) {
        vn3Var.getClass();
        li0 li0VarA = vn3Var.L().a();
        if (li0VarA == null) {
            return false;
        }
        dl2 dl2VarP = p(li0VarA);
        return t73.d(dl2VarP, zk2.c) || t73.d(dl2VarP, cl2.c);
    }

    public static final boolean x(Object obj) {
        return obj == un2.a;
    }

    public static String y(String str, Object... objArr) {
        int iIndexOf;
        String string;
        String strValueOf = String.valueOf(str);
        int i2 = 0;
        for (int i3 = 0; i3 < objArr.length; i3++) {
            Object obj = objArr[i3];
            if (obj == null) {
                string = "null";
            } else {
                try {
                    string = obj.toString();
                } catch (Exception e2) {
                    String str2 = obj.getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(obj));
                    Logger.getLogger("com.google.common.base.Strings").log(Level.WARNING, "Exception during lenientFormat for ".concat(str2), (Throwable) e2);
                    StringBuilder sbN = bv0.n("<", str2, " threw ");
                    sbN.append(e2.getClass().getName());
                    sbN.append(">");
                    string = sbN.toString();
                }
            }
            objArr[i3] = string;
        }
        StringBuilder sb = new StringBuilder((objArr.length * 16) + strValueOf.length());
        int i4 = 0;
        while (i2 < objArr.length && (iIndexOf = strValueOf.indexOf("%s", i4)) != -1) {
            sb.append((CharSequence) strValueOf, i4, iIndexOf);
            sb.append(objArr[i2]);
            i4 = iIndexOf + 2;
            i2++;
        }
        sb.append((CharSequence) strValueOf, i4, strValueOf.length());
        if (i2 < objArr.length) {
            sb.append(" [");
            sb.append(objArr[i2]);
            for (int i5 = i2 + 1; i5 < objArr.length; i5++) {
                sb.append(", ");
                sb.append(objArr[i5]);
            }
            sb.append(']');
        }
        return sb.toString();
    }

    public static final void z(ok okVar, Function1 function1) {
        okVar.getClass();
        ok okVar2 = new ok(999);
        int i2 = ((np6) okVar).z;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i2) {
            okVar2.put(okVar.f(i3), okVar.j(i3));
            i3++;
            i4++;
            if (i4 == 999) {
                function1.invoke(okVar2);
                okVar2.clear();
                i4 = 0;
            }
        }
        if (i4 > 0) {
            function1.invoke(okVar2);
        }
    }
}
