package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.os.Trace;
import android.os.UserManager;
import android.util.Log;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import com.facebook.imageutils.JfifUtil;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.TreeMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class xq7 {
    public static final af8 a = new af8(7);
    public static final af8 b = new af8(6);
    public static final qx6 c = qx6.B;
    public static final rx6 d = rx6.z;
    public static long e;
    public static Method f;
    public static Method g;
    public static Method h;

    public static boolean A(int i, Rect rect, Rect rect2) {
        if (i == 17) {
            int i2 = rect.right;
            int i3 = rect2.right;
            if ((i2 > i3 || rect.left >= i3) && rect.left > rect2.left) {
                return true;
            }
        } else if (i == 33) {
            int i4 = rect.bottom;
            int i5 = rect2.bottom;
            if ((i4 > i5 || rect.top >= i5) && rect.top > rect2.top) {
                return true;
            }
        } else if (i == 66) {
            int i6 = rect.left;
            int i7 = rect2.left;
            if ((i6 < i7 || rect.right <= i7) && rect.right < rect2.right) {
                return true;
            }
        } else {
            if (i != 130) {
                p70.s("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                return false;
            }
            int i8 = rect.top;
            int i9 = rect2.top;
            if ((i8 < i9 || rect.bottom <= i9) && rect.bottom < rect2.bottom) {
                return true;
            }
        }
        return false;
    }

    public static boolean B() {
        if (Build.VERSION.SDK_INT >= 29) {
            return gd7.c();
        }
        try {
            if (f == null) {
                e = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                f = Trace.class.getMethod("isTagEnabled", Long.TYPE);
            }
            return ((Boolean) f.invoke(null, Long.valueOf(e))).booleanValue();
        } catch (Exception e2) {
            z("isTagEnabled", e2);
            return false;
        }
    }

    public static boolean C(Context context) {
        return ((UserManager) context.getSystemService(UserManager.class)).isUserUnlocked();
    }

    public static int D(int i, Rect rect, Rect rect2) {
        int i2;
        int i3;
        if (i == 17) {
            i2 = rect.left;
            i3 = rect2.right;
        } else if (i == 33) {
            i2 = rect.top;
            i3 = rect2.bottom;
        } else if (i == 66) {
            i2 = rect2.left;
            i3 = rect.right;
        } else {
            if (i != 130) {
                p70.s("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                return 0;
            }
            i2 = rect2.top;
            i3 = rect.bottom;
        }
        return Math.max(0, i2 - i3);
    }

    public static int E(int i, Rect rect, Rect rect2) {
        if (i != 17) {
            if (i != 33) {
                if (i != 66) {
                    if (i != 130) {
                        p70.s("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                        return 0;
                    }
                }
            }
            return Math.abs(((rect.width() / 2) + rect.left) - ((rect2.width() / 2) + rect2.left));
        }
        return Math.abs(((rect.height() / 2) + rect.top) - ((rect2.height() / 2) + rect2.top));
    }

    public static final HashMap F(String str, Serializable serializable) {
        return x14.T(new Pair[]{new Pair(str, serializable)});
    }

    public static final HashMap G(String str, Serializable serializable, String str2, Serializable serializable2, String str3, Serializable serializable3) {
        return x14.T(new Pair[]{new Pair(str, serializable), new Pair(str2, serializable2), new Pair(str3, serializable3)});
    }

    public static final HashMap H(String str, String str2) {
        return x14.T(new Pair[]{new Pair("bubbled", str), new Pair("captured", str2)});
    }

    public static boolean I(Parcel parcel, int i) {
        b0(parcel, i, 4);
        return parcel.readInt() != 0;
    }

    public static IBinder J(Parcel parcel, int i) {
        int iM = M(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iM == 0) {
            return null;
        }
        IBinder strongBinder = parcel.readStrongBinder();
        parcel.setDataPosition(iDataPosition + iM);
        return strongBinder;
    }

    public static int K(Parcel parcel, int i) {
        b0(parcel, i, 4);
        return parcel.readInt();
    }

    public static long L(Parcel parcel, int i) {
        b0(parcel, i, 8);
        return parcel.readLong();
    }

    public static int M(Parcel parcel, int i) {
        return (i & (-65536)) != -65536 ? (char) (i >> 16) : parcel.readInt();
    }

    public static final nc1 N(int i, bo0 bo0Var) {
        dt7 dt7Var;
        ge1 ge1Var;
        k71 k71Var;
        dn3 dn3Var;
        cn3 cn3Var;
        nc1 nc1Var = new nc1(4);
        wi4 wi4Var = (wi4) bo0Var.x;
        et7 et7Var = (et7) bo0Var.z;
        wi4Var.getClass();
        eg5 eg5Var = (eg5) gl0.E0(i, et7Var.a);
        dt7 dt7Var2 = dt7.d;
        if (eg5Var == null) {
            k71Var = null;
        } else {
            Integer numValueOf = (eg5Var.y & 1) == 1 ? Integer.valueOf(eg5Var.z) : null;
            Integer numValueOf2 = (eg5Var.y & 2) == 2 ? Integer.valueOf(eg5Var.A) : null;
            if (numValueOf2 != null) {
                dt7Var = new dt7(numValueOf2.intValue() & JfifUtil.MARKER_FIRST_BYTE, (numValueOf2.intValue() >> 8) & JfifUtil.MARKER_FIRST_BYTE, (numValueOf2.intValue() >> 16) & JfifUtil.MARKER_FIRST_BYTE);
            } else {
                dt7Var = numValueOf != null ? new dt7(numValueOf.intValue() & 7, (numValueOf.intValue() >> 3) & 15, (numValueOf.intValue() >> 7) & 127) : dt7Var2;
            }
            cg5 cg5Var = eg5Var.B;
            cg5Var.getClass();
            int iOrdinal = cg5Var.ordinal();
            if (iOrdinal == 0) {
                ge1Var = ge1.x;
            } else if (iOrdinal == 1) {
                ge1Var = ge1.y;
            } else {
                if (iOrdinal != 2) {
                    c82.b();
                    return null;
                }
                ge1Var = ge1.z;
            }
            ge1 ge1Var2 = ge1Var;
            Integer numValueOf3 = (eg5Var.y & 8) == 8 ? Integer.valueOf(eg5Var.C) : null;
            String string = (eg5Var.y & 16) == 16 ? wi4Var.getString(eg5Var.D) : null;
            dg5 dg5Var = eg5Var.E;
            dg5Var.getClass();
            k71Var = new k71(dt7Var, dg5Var, ge1Var2, numValueOf3, string);
        }
        if (k71Var == null) {
            throw new e43("No VersionRequirement with the given id in the table", null);
        }
        dg5 dg5Var2 = k71Var != null ? (dg5) k71Var.z : null;
        int i2 = dg5Var2 == null ? -1 : iv5.a[dg5Var2.ordinal()];
        if (i2 == -1) {
            dn3Var = dn3.A;
        } else if (i2 == 1) {
            dn3Var = dn3.x;
        } else if (i2 == 2) {
            dn3Var = dn3.y;
        } else {
            if (i2 != 3) {
                c82.b();
                return null;
            }
            dn3Var = dn3.z;
        }
        ge1 ge1Var3 = k71Var != null ? (ge1) k71Var.A : null;
        int i3 = ge1Var3 == null ? -1 : iv5.b[ge1Var3.ordinal()];
        if (i3 == -1) {
            cn3Var = cn3.z;
        } else if (i3 == 1) {
            cn3Var = cn3.x;
        } else if (i3 != 2) {
            if (i3 != 3) {
                c82.b();
                return null;
            }
            cn3Var = cn3.z;
        } else {
            cn3Var = cn3.y;
        }
        nc1Var.y = dn3Var;
        nc1Var.z = cn3Var;
        nc1Var.A = k71Var != null ? (Integer) k71Var.B : null;
        nc1Var.B = k71Var != null ? (String) k71Var.C : null;
        if (k71Var != null) {
            dt7Var2 = (dt7) k71Var.y;
        }
        nc1Var.C = new bn3(dt7Var2.a, dt7Var2.b, dt7Var2.c);
        return nc1Var;
    }

    public static void O(byte[] bArr) {
        for (int i = 0; i < bArr.length / 2; i++) {
            byte b2 = bArr[i];
            bArr[i] = bArr[(bArr.length - i) - 1];
            bArr[(bArr.length - i) - 1] = b2;
        }
    }

    public static void P(Parcel parcel, int i) {
        parcel.setDataPosition(parcel.dataPosition() + M(parcel, i));
    }

    public static final be1 Q(ye5 ye5Var, bo0 bo0Var) {
        be1 be1Var = new be1(19);
        int i = ye5Var.z;
        sf5 sf5VarB = null;
        if ((ye5Var.y & 4) == 4) {
            xe5 xe5Var = ye5Var.B;
            if (xe5Var == null) {
                p70.s("Required value was null.");
                return null;
            }
            int iOrdinal = xe5Var.ordinal();
            if (iOrdinal != 0 && iOrdinal != 1 && iOrdinal != 2) {
                c82.b();
                return null;
            }
        }
        ki7 ki7Var = (ki7) bo0Var.y;
        int i2 = ye5Var.y;
        if ((i2 & 8) == 8) {
            sf5VarB = ye5Var.C;
        } else if ((i2 & 16) == 16) {
            sf5VarB = ki7Var.b(ye5Var.D);
        }
        if (sf5VarB != null) {
            S(sf5VarB, bo0Var);
        }
        List<ye5> list = ye5Var.E;
        list.getClass();
        ArrayList arrayList = (ArrayList) be1Var.y;
        for (ye5 ye5Var2 : list) {
            ye5Var2.getClass();
            arrayList.add(Q(ye5Var2, bo0Var));
        }
        List<ye5> list2 = ye5Var.F;
        list2.getClass();
        ArrayList arrayList2 = (ArrayList) be1Var.z;
        for (ye5 ye5Var3 : list2) {
            ye5Var3.getClass();
            arrayList2.add(Q(ye5Var3, bo0Var));
        }
        return be1Var;
    }

    public static final um3 R(if5 if5Var, bo0 bo0Var) {
        if5Var.getClass();
        um3 um3Var = new um3(((wi4) bo0Var.x).getString(if5Var.C), if5Var.A, (if5Var.z & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) == 256 ? if5Var.N : y(if5Var.A), (if5Var.z & IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING) == 512 ? if5Var.O : y(if5Var.A));
        List list = if5Var.F;
        list.getClass();
        bo0 bo0VarQ = bo0Var.Q(list);
        ki7 ki7Var = (ki7) bo0VarQ.y;
        List<xf5> list2 = if5Var.F;
        list2.getClass();
        for (xf5 xf5Var : list2) {
            xf5Var.getClass();
            um3Var.d.add(T(xf5Var, bo0VarQ));
        }
        sf5 sf5VarX = l70.x(if5Var, ki7Var);
        if (sf5VarX != null) {
            S(sf5VarX, bo0VarQ);
        }
        Iterator it = l70.d(if5Var, ki7Var).iterator();
        while (it.hasNext()) {
            um3Var.f.add(S((sf5) it.next(), bo0VarQ));
        }
        if ((if5Var.z & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) == 128) {
            ag5 ag5Var = if5Var.M;
            ag5Var.getClass();
            U(ag5Var, bo0VarQ);
        }
        S(l70.D(if5Var, ki7Var), bo0VarQ);
        List<Integer> list3 = if5Var.P;
        list3.getClass();
        for (Integer num : list3) {
            num.getClass();
            um3Var.g.add(N(num.intValue(), bo0VarQ));
        }
        Iterator it2 = ((List) bo0VarQ.D).iterator();
        while (it2.hasNext()) {
            ((fg3) ((nd4) it2.next())).getClass();
            wi4 wi4Var = (wi4) bo0VarQ.x;
            rm3 rm3Var = kg3.a;
            rm3Var.getClass();
            List<he5> list4 = if5Var.R;
            list4.getClass();
            for (he5 he5Var : list4) {
                he5Var.getClass();
                um3Var.h.add(hj7.H(he5Var, wi4Var));
            }
            List<he5> list5 = if5Var.S;
            list5.getClass();
            ArrayList arrayList = um3Var.b.b;
            for (he5 he5Var2 : list5) {
                he5Var2.getClass();
                arrayList.add(hj7.H(he5Var2, wi4Var));
            }
            vm3 vm3Var = um3Var.c;
            if (vm3Var != null) {
                List<he5> list6 = if5Var.T;
                list6.getClass();
                ArrayList arrayList2 = vm3Var.b;
                for (he5 he5Var3 : list6) {
                    he5Var3.getClass();
                    arrayList2.add(hj7.H(he5Var3, wi4Var));
                }
            }
            List<he5> list7 = if5Var.U;
            list7.getClass();
            for (he5 he5Var4 : list7) {
                he5Var4.getClass();
                um3Var.e.add(hj7.H(he5Var4, wi4Var));
            }
            List<he5> list8 = if5Var.V;
            list8.getClass();
            for (he5 he5Var5 : list8) {
                he5Var5.getClass();
                um3Var.i.add(hj7.H(he5Var5, wi4Var));
            }
            List<he5> list9 = if5Var.W;
            list9.getClass();
            for (he5 he5Var6 : list9) {
                he5Var6.getClass();
                um3Var.j.add(hj7.H(he5Var6, wi4Var));
            }
            q02 q02Var = bh3.a;
            dg3 dg3VarB = bh3.b(if5Var, wi4Var, ki7Var, true);
            wl2 wl2Var = ah3.d;
            wl2Var.getClass();
            ug3 ug3Var = (ug3) x78.o(if5Var, wl2Var);
            sg3 sg3Var = null;
            sg3 sg3Var2 = (ug3Var == null || !ug3Var.i()) ? null : ug3Var.B;
            sg3 sg3Var3 = (ug3Var == null || (ug3Var.y & 8) != 8) ? null : ug3Var.C;
            Object objK = if5Var.k(ah3.e);
            objK.getClass();
            ((Number) objK).intValue();
            if (dg3VarB != null) {
                String str = dg3VarB.e;
                String str2 = dg3VarB.f;
                str.getClass();
                str2.getClass();
            }
            if (sg3Var2 != null) {
                wi4Var.getString(sg3Var2.z);
                wi4Var.getString(sg3Var2.A);
            }
            if (sg3Var3 != null) {
                wi4Var.getString(sg3Var3.z);
                wi4Var.getString(sg3Var3.A);
            }
            sg3 sg3Var4 = (ug3Var == null || (ug3Var.y & 2) != 2) ? null : ug3Var.A;
            if (sg3Var4 != null) {
                wi4Var.getString(sg3Var4.z);
                wi4Var.getString(sg3Var4.A);
            }
            if (ug3Var != null && (ug3Var.y & 16) == 16) {
                sg3Var = ug3Var.D;
            }
            if (sg3Var != null) {
                wi4Var.getString(sg3Var.z);
                wi4Var.getString(sg3Var.A);
            }
        }
        return um3Var;
    }

    public static final wm3 S(sf5 sf5Var, bo0 bo0Var) {
        vv mm3Var;
        an3 an3Var;
        ki7 ki7Var = (ki7) bo0Var.y;
        wi4 wi4Var = (wi4) bo0Var.x;
        wm3 wm3Var = new wm3((sf5Var.B ? 1 : 0) + (sf5Var.N << 1));
        sm3 sm3Var = null;
        if (sf5Var.p()) {
            mm3Var = new km3(hj7.p(wi4Var, sf5Var.F));
        } else {
            int i = sf5Var.z;
            if ((i & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) == 128) {
                mm3Var = new lm3(hj7.p(wi4Var, sf5Var.I));
            } else if ((i & 32) == 32) {
                mm3Var = new mm3(sf5Var.G);
            } else {
                if ((i & 64) != 64) {
                    throw new e43("No classifier (class, type alias or type parameter) recorded for Type", null);
                }
                Integer numD = bo0Var.D(sf5Var.H);
                if (numD == null) {
                    throw new e43("No type parameter id for ".concat(wi4Var.getString(sf5Var.H)), null);
                }
                mm3Var = new mm3(numD.intValue());
            }
        }
        wm3Var.b = mm3Var;
        for (qf5 qf5Var : sf5Var.A) {
            pf5 pf5Var = qf5Var.z;
            if (pf5Var == null) {
                p70.s("Required value was null.");
                return null;
            }
            int iOrdinal = pf5Var.ordinal();
            if (iOrdinal == 0) {
                an3Var = an3.y;
            } else if (iOrdinal == 1) {
                an3Var = an3.z;
            } else if (iOrdinal == 2) {
                an3Var = an3.x;
            } else {
                if (iOrdinal != 3) {
                    c82.b();
                    return null;
                }
                an3Var = null;
            }
            ArrayList arrayList = wm3Var.c;
            if (an3Var != null) {
                int i2 = qf5Var.y;
                sf5 sf5VarB = (i2 & 2) == 2 ? qf5Var.A : (i2 & 4) == 4 ? ki7Var.b(qf5Var.B) : null;
                if (sf5VarB == null) {
                    throw new e43("No type argument for non-STAR projection in Type", null);
                }
                arrayList.add(new ym3(an3Var, S(sf5VarB, bo0Var)));
            } else {
                arrayList.add(ym3.c);
            }
        }
        int i3 = sf5Var.z;
        sf5 sf5VarB2 = (i3 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET) == 1024 ? sf5Var.L : (i3 & 2048) == 2048 ? ki7Var.b(sf5Var.M) : null;
        wm3Var.d = sf5VarB2 != null ? S(sf5VarB2, bo0Var) : null;
        sf5 sf5VarT = l70.t(sf5Var, ki7Var);
        wm3Var.e = sf5VarT != null ? S(sf5VarT, bo0Var) : null;
        int i4 = sf5Var.z;
        sf5 sf5VarB3 = (i4 & 4) == 4 ? sf5Var.D : (i4 & 8) == 8 ? ki7Var.b(sf5Var.E) : null;
        if (sf5VarB3 != null) {
            wm3 wm3VarS = S(sf5VarB3, bo0Var);
            String string = (sf5Var.z & 2) == 2 ? wi4Var.getString(sf5Var.C) : null;
            sm3 sm3Var2 = new sm3();
            sm3Var2.a = wm3VarS;
            sm3Var2.b = string;
            sm3Var = sm3Var2;
        }
        wm3Var.f = sm3Var;
        Iterator it = ((List) bo0Var.D).iterator();
        while (it.hasNext()) {
            ((fg3) ((nd4) it.next())).getClass();
            rm3 rm3Var = gh3.c;
            rm3Var.getClass();
            gh3 gh3Var = (gh3) bj2.w(wm3Var.g, rm3Var);
            Object objK = sf5Var.k(ah3.g);
            objK.getClass();
            gh3Var.a = ((Boolean) objK).booleanValue();
            for (he5 he5Var : (List) sf5Var.k(ah3.f)) {
                ArrayList arrayList2 = gh3Var.b;
                he5Var.getClass();
                arrayList2.add(hj7.H(he5Var, wi4Var));
            }
        }
        return wm3Var;
    }

    public static final ba5 T(xf5 xf5Var, bo0 bo0Var) {
        wi4 wi4Var = (wi4) bo0Var.x;
        wf5 wf5Var = xf5Var.D;
        if (wf5Var == null) {
            p70.s("Required value was null.");
            return null;
        }
        int iOrdinal = wf5Var.ordinal();
        if (iOrdinal != 0 && iOrdinal != 1 && iOrdinal != 2) {
            c82.b();
            return null;
        }
        boolean z = xf5Var.C;
        wi4Var.getString(xf5Var.B).getClass();
        ba5 ba5Var = new ba5();
        ba5Var.x = new ArrayList(1);
        nd4.a.getClass();
        List listA = md4.a();
        ArrayList arrayList = new ArrayList(il0.j0(listA, 10));
        Iterator it = listA.iterator();
        while (it.hasNext()) {
            ((fg3) ((nd4) it.next())).getClass();
            arrayList.add(new hh3());
        }
        ba5Var.y = arrayList;
        List listR = l70.R(xf5Var, (ki7) bo0Var.y);
        ArrayList arrayList2 = (ArrayList) ba5Var.x;
        Iterator it2 = listR.iterator();
        while (it2.hasNext()) {
            arrayList2.add(S((sf5) it2.next(), bo0Var));
        }
        Iterator it3 = ((List) bo0Var.D).iterator();
        while (it3.hasNext()) {
            ((fg3) ((nd4) it3.next())).getClass();
            rm3 rm3Var = hh3.b;
            rm3Var.getClass();
            hh3 hh3Var = (hh3) bj2.w((ArrayList) ba5Var.y, rm3Var);
            for (he5 he5Var : (List) xf5Var.k(ah3.h)) {
                ArrayList arrayList3 = hh3Var.a;
                he5Var.getClass();
                arrayList3.add(hj7.H(he5Var, wi4Var));
            }
        }
        return ba5Var;
    }

    public static final zm3 U(ag5 ag5Var, bo0 bo0Var) {
        int i = ag5Var.A;
        int i2 = ag5Var.B;
        wi4 wi4Var = (wi4) bo0Var.x;
        zm3 zm3Var = new zm3(i, wi4Var.getString(i2));
        ki7 ki7Var = (ki7) bo0Var.y;
        S(l70.N(ag5Var, ki7Var), bo0Var);
        int i3 = ag5Var.z;
        sf5 sf5VarB = (i3 & 16) == 16 ? ag5Var.E : (i3 & 32) == 32 ? ki7Var.b(ag5Var.F) : null;
        if (sf5VarB != null) {
            S(sf5VarB, bo0Var);
        }
        if ((ag5Var.z & 64) == 64) {
            ee5 ee5Var = ag5Var.H;
            ee5Var.getClass();
            hj7.I(ee5Var, wi4Var);
        }
        Iterator it = ((List) bo0Var.D).iterator();
        while (it.hasNext()) {
            ((fg3) ((nd4) it.next())).getClass();
            List<he5> list = ag5Var.G;
            list.getClass();
            for (he5 he5Var : list) {
                he5Var.getClass();
                zm3Var.b.add(hj7.H(he5Var, wi4Var));
            }
        }
        return zm3Var;
    }

    public static String V(String str) {
        return str.length() <= 127 ? str : str.substring(0, 127);
    }

    public static final void W(BottomSheetBehavior bottomSheetBehavior, Integer num, Integer num2, Integer num3, Float f2, Integer num4, Boolean bool) {
        bottomSheetBehavior.K = false;
        bottomSheetBehavior.O(false);
        if (num != null) {
            bottomSheetBehavior.S(num.intValue());
        }
        if (num2 != null) {
            bottomSheetBehavior.R(num2.intValue());
        }
        if (f2 != null) {
            bottomSheetBehavior.P(f2.floatValue());
        }
        if (num4 != null) {
            bottomSheetBehavior.N(num4.intValue());
        }
        if (num3 != null) {
            bottomSheetBehavior.m = num3.intValue();
        }
        if (bool != null) {
            bottomSheetBehavior.o = bool.booleanValue();
        }
    }

    public static /* synthetic */ void X(BottomSheetBehavior bottomSheetBehavior, Integer num, Integer num2, Float f2, Integer num3, Boolean bool, int i) {
        Integer num4 = (i & 1) != 0 ? null : 3;
        if ((i & 2) != 0) {
            num = null;
        }
        if ((i & 4) != 0) {
            num2 = null;
        }
        if ((i & 8) != 0) {
            f2 = null;
        }
        if ((i & 16) != 0) {
            num3 = null;
        }
        Boolean bool2 = (i & 32) != 0 ? null : bool;
        W(bottomSheetBehavior, num4, num, num2, f2, num3, bool2);
    }

    public static final void Y(BottomSheetBehavior bottomSheetBehavior, Integer num, Integer num2, Integer num3, Boolean bool) {
        bottomSheetBehavior.K = false;
        bottomSheetBehavior.O(true);
        if (num != null) {
            bottomSheetBehavior.S(num.intValue());
        }
        if (num2 != null) {
            bottomSheetBehavior.R(num2.intValue());
        }
        if (num3 != null) {
            bottomSheetBehavior.m = num3.intValue();
        }
        if (bool != null) {
            bottomSheetBehavior.o = bool.booleanValue();
        }
    }

    public static /* synthetic */ void Z(BottomSheetBehavior bottomSheetBehavior, Integer num, Integer num2, Boolean bool, int i) {
        Integer num3 = (i & 1) != 0 ? null : 3;
        if ((i & 2) != 0) {
            num = null;
        }
        if ((i & 4) != 0) {
            num2 = null;
        }
        if ((i & 8) != 0) {
            bool = null;
        }
        Y(bottomSheetBehavior, num3, num, num2, bool);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0069 */
    /* JADX WARN: Code duplicated, block: B:37:0x008f */
    /* JADX WARN: Code duplicated, block: B:39:0x0092 */
    /* JADX WARN: Code duplicated, block: B:43:0x0091 */
    /* JADX WARN: Code duplicated, block: B:45:? */
    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.util.Iterator] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.io.Serializable, yx5] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0080 -> B:25:0x0063). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0083 -> B:25:0x0063). Please report as a decompilation issue!!! */
    public static final Object a(List list, j31 j31Var, tt0 tt0Var) throws Throwable {
        l21 l21Var;
        Throwable th;
        Function1 function1;
        List list2;
        if (tt0Var instanceof l21) {
            l21Var = (l21) tt0Var;
            int i = l21Var.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                l21Var.A = i - Integer.MIN_VALUE;
            } else {
                l21Var = new l21(tt0Var);
            }
        } else {
            l21Var = new l21(tt0Var);
        }
        Object obj = l21Var.z;
        int i2 = l21Var.A;
        ov0 ov0Var = ov0.x;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    list2 = (List) l21Var.x;
                    tn2.C(obj);
                } else {
                    if (i2 != 2) {
                        a66.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Iterator it = l21Var.y;
                    yx5 yx5Var = (yx5) l21Var.x;
                    tn2.C(obj);
                    list = it;
                    j31Var = yx5Var;
                }
                while (list.hasNext()) {
                    function1 = (Function1) list.next();
                    l21Var.x = j31Var;
                    l21Var.y = list;
                    l21Var.A = 2;
                    if (function1.invoke(l21Var) == ov0Var) {
                        return ov0Var;
                    }
                }
                th = (Throwable) ((yx5) j31Var).x;
                if (th == null) {
                    return Unit.INSTANCE;
                }
                throw th;
            }
            tn2.C(obj);
            ArrayList arrayList = new ArrayList();
            ki kiVar = new ki(list, arrayList, null);
            l21Var.x = arrayList;
            l21Var.A = 1;
            if (j31Var.a(kiVar, l21Var) == ov0Var) {
                return ov0Var;
            }
            list2 = arrayList;
            yx5 yx5Var2 = new yx5();
            list = list2.iterator();
            j31Var = yx5Var2;
        } catch (Throwable th2) {
            Object obj2 = j31Var.x;
            if (obj2 == null) {
                j31Var.x = th2;
                list = list;
                j31Var = j31Var;
            } else {
                hl0.d((Throwable) obj2, th2);
                list = list;
                j31Var = j31Var;
            }
        }
        while (list.hasNext()) {
            function1 = (Function1) list.next();
            l21Var.x = j31Var;
            l21Var.y = list;
            l21Var.A = 2;
            if (function1.invoke(l21Var) == ov0Var) {
                return ov0Var;
            }
        }
        th = (Throwable) ((yx5) j31Var).x;
        if (th == null) {
            return Unit.INSTANCE;
        }
        throw th;
    }

    public static int a0(Parcel parcel) {
        int i = parcel.readInt();
        int iM = M(parcel, i);
        char c2 = (char) i;
        int iDataPosition = parcel.dataPosition();
        if (c2 != 20293) {
            throw new lc6("Expected object header. Got 0x".concat(String.valueOf(Integer.toHexString(i))), parcel);
        }
        int i2 = iM + iDataPosition;
        if (i2 >= iDataPosition && i2 <= parcel.dataSize()) {
            return i2;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(iDataPosition).length() + 32 + String.valueOf(i2).length());
        sb.append("Size read is invalid start=");
        sb.append(iDataPosition);
        sb.append(" end=");
        sb.append(i2);
        throw new lc6(sb.toString(), parcel);
    }

    public static void b0(Parcel parcel, int i, int i2) {
        int iM = M(parcel, i);
        if (iM == i2) {
            return;
        }
        String hexString = Integer.toHexString(iM);
        int length = String.valueOf(i2).length();
        StringBuilder sb = new StringBuilder(String.valueOf(hexString).length() + length + 19 + String.valueOf(iM).length() + 4 + 1);
        sb.append("Expected size ");
        sb.append(i2);
        sb.append(" got ");
        sb.append(iM);
        throw new lc6(pa3.n(sb, " (0x", hexString, ")"), parcel);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0041 */
    /* JADX WARN: Code duplicated, block: B:25:0x0043 */
    /* JADX WARN: Code duplicated, block: B:29:0x004c */
    /* JADX WARN: Code duplicated, block: B:30:0x004e */
    /* JADX WARN: Code duplicated, block: B:31:0x0050 */
    /* JADX WARN: Code duplicated, block: B:32:0x0052 */
    /* JADX WARN: Code duplicated, block: B:34:0x0058 */
    /* JADX WARN: Code duplicated, block: B:36:0x005c */
    /* JADX WARN: Code duplicated, block: B:37:0x0061 */
    /* JADX WARN: Code duplicated, block: B:38:0x0066 */
    public static boolean c(int i, Rect rect, Rect rect2, Rect rect3) {
        int iD;
        int i2;
        int i3;
        boolean zD = d(i, rect, rect2);
        if (!d(i, rect, rect3) && zD) {
            if (i != 17) {
                if (i != 33) {
                    if (i != 66) {
                        if (i != 130) {
                            p70.s("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                            return false;
                        }
                        if (rect.bottom <= rect3.top) {
                            if (i != 17 && i != 66) {
                                iD = D(i, rect, rect2);
                                if (i != 17) {
                                    i2 = rect.left;
                                    i3 = rect3.left;
                                } else if (i != 33) {
                                    i2 = rect.top;
                                    i3 = rect3.top;
                                } else if (i != 66) {
                                    i2 = rect3.right;
                                    i3 = rect.right;
                                } else {
                                    if (i == 130) {
                                        p70.s("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                                        return false;
                                    }
                                    i2 = rect3.bottom;
                                    i3 = rect.bottom;
                                }
                                if (iD < Math.max(1, i2 - i3)) {
                                }
                            }
                        }
                    } else if (rect.right <= rect3.left) {
                        if (i != 17) {
                            iD = D(i, rect, rect2);
                            if (i != 17) {
                                i2 = rect.left;
                                i3 = rect3.left;
                            } else if (i != 33) {
                                i2 = rect.top;
                                i3 = rect3.top;
                            } else if (i != 66) {
                                i2 = rect3.right;
                                i3 = rect.right;
                            } else {
                                if (i == 130) {
                                    p70.s("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                                    return false;
                                }
                                i2 = rect3.bottom;
                                i3 = rect.bottom;
                            }
                            if (iD < Math.max(1, i2 - i3)) {
                            }
                        }
                    }
                } else if (rect.top >= rect3.bottom) {
                    if (i != 17) {
                        iD = D(i, rect, rect2);
                        if (i != 17) {
                            i2 = rect.left;
                            i3 = rect3.left;
                        } else if (i != 33) {
                            i2 = rect.top;
                            i3 = rect3.top;
                        } else if (i != 66) {
                            i2 = rect3.right;
                            i3 = rect.right;
                        } else {
                            if (i == 130) {
                                p70.s("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                                return false;
                            }
                            i2 = rect3.bottom;
                            i3 = rect.bottom;
                        }
                        if (iD < Math.max(1, i2 - i3)) {
                        }
                    }
                }
            } else if (rect.left >= rect3.right) {
                if (i != 17) {
                    iD = D(i, rect, rect2);
                    if (i != 17) {
                        i2 = rect.left;
                        i3 = rect3.left;
                    } else if (i != 33) {
                        i2 = rect.top;
                        i3 = rect3.top;
                    } else if (i != 66) {
                        i2 = rect3.right;
                        i3 = rect.right;
                    } else {
                        if (i == 130) {
                            p70.s("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                            return false;
                        }
                        i2 = rect3.bottom;
                        i3 = rect.bottom;
                    }
                    if (iD < Math.max(1, i2 - i3)) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public static vb8 c0(wa8 wa8Var, fk6 fk6Var, ArrayList arrayList, boolean z) {
        vb8 vb8VarE;
        oc8.H("reduce", 1, arrayList);
        oc8.I("reduce", 2, arrayList);
        vb8 vb8VarE2 = ((ca7) fk6Var.y).e(fk6Var, (vb8) arrayList.get(0));
        if (!(vb8VarE2 instanceof jb8)) {
            p70.s("Callback should be a method");
            return null;
        }
        if (arrayList.size() == 2) {
            vb8VarE = ((ca7) fk6Var.y).e(fk6Var, (vb8) arrayList.get(1));
            if (vb8VarE instanceof eb8) {
                p70.s("Failed to parse initial value");
                return null;
            }
        } else {
            if (wa8Var.n() == 0) {
                a66.m("Empty array with no initial value error");
                return null;
            }
            vb8VarE = null;
        }
        jb8 jb8Var = (jb8) vb8VarE2;
        int iN = wa8Var.n();
        int i = z ? 0 : iN - 1;
        int i2 = z ? iN - 1 : 0;
        int i3 = true == z ? 1 : -1;
        if (vb8VarE == null) {
            vb8VarE = wa8Var.o(i);
            i += i3;
        }
        while ((i2 - i) * i3 >= 0) {
            if (wa8Var.s(i)) {
                vb8VarE = jb8Var.e(fk6Var, Arrays.asList(vb8VarE, wa8Var.o(i), new gb8(Double.valueOf(i)), wa8Var));
                if (vb8VarE instanceof eb8) {
                    a66.m("Reduce operation failed");
                    return null;
                }
                i += i3;
            } else {
                i += i3;
            }
        }
        return vb8VarE;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0025 */
    public static boolean d(int i, Rect rect, Rect rect2) {
        if (i != 17) {
            if (i != 33) {
                if (i != 66) {
                    if (i != 130) {
                        p70.s("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                        return false;
                    }
                } else if (rect2.bottom < rect.top) {
                }
            }
            if (rect2.right >= rect.left && rect2.left <= rect.right) {
                return true;
            }
        } else if (rect2.bottom < rect.top && rect2.top <= rect.bottom) {
            return true;
        }
        return false;
    }

    public static void d0(Parcel parcel, int i, int i2) {
        if (i == i2) {
            return;
        }
        String hexString = Integer.toHexString(i);
        int length = String.valueOf(i2).length();
        StringBuilder sb = new StringBuilder(String.valueOf(hexString).length() + length + 19 + String.valueOf(i).length() + 4 + 1);
        sb.append("Expected size ");
        sb.append(i2);
        sb.append(" got ");
        sb.append(i);
        throw new lc6(pa3.n(sb, " (0x", hexString, ")"), parcel);
    }

    public static void e(int i, String str) {
        if (Build.VERSION.SDK_INT >= 29) {
            gd7.a(i, V(str));
            return;
        }
        String strV = V(str);
        try {
            if (g == null) {
                g = Trace.class.getMethod("asyncTraceBegin", Long.TYPE, String.class, Integer.TYPE);
            }
            g.invoke(null, Long.valueOf(e), strV, Integer.valueOf(i));
        } catch (Exception e2) {
            z("asyncTraceBegin", e2);
        }
    }

    public static wa8 e0(wa8 wa8Var, fk6 fk6Var, tb8 tb8Var, Boolean bool, Boolean bool2) {
        wa8 wa8Var2 = new wa8();
        Iterator itM = wa8Var.m();
        while (itM.hasNext()) {
            int iIntValue = ((Integer) itM.next()).intValue();
            if (wa8Var.s(iIntValue)) {
                vb8 vb8VarE = tb8Var.e(fk6Var, Arrays.asList(wa8Var.o(iIntValue), new gb8(Double.valueOf(iIntValue)), wa8Var));
                if (vb8VarE.b().equals(bool)) {
                    break;
                }
                if (bool2 == null || vb8VarE.b().equals(bool2)) {
                    wa8Var2.r(iIntValue, vb8VarE);
                }
            }
        }
        return wa8Var2;
    }

    public static void f(String str) {
        Trace.beginSection(V(str));
    }

    public static void g(String str, boolean z) {
        if (z) {
            return;
        }
        p70.s(str);
    }

    public static final void h(WorkDatabase workDatabase, hp0 hp0Var, i58 i58Var) {
        int i;
        workDatabase.getClass();
        hp0Var.getClass();
        i58Var.getClass();
        ArrayList arrayListV = hl0.V(new i58[]{i58Var});
        int i2 = 0;
        while (!arrayListV.isEmpty()) {
            List list = ((i58) ml0.q0(arrayListV)).c;
            list.getClass();
            if (list.isEmpty()) {
                i = 0;
            } else {
                Iterator it = list.iterator();
                i = 0;
                while (it.hasNext()) {
                    if (!((nx4) it.next()).b.j.h.isEmpty() && (i = i + 1) < 0) {
                        throw new ArithmeticException("Count overflow has happened.");
                    }
                }
            }
            i2 += i;
        }
        if (i2 == 0) {
            return;
        }
        b68 b68VarB = workDatabase.B();
        b68VarB.getClass();
        TreeMap treeMap = i66.F;
        i66 i66VarC = j93.c(0, "Select COUNT(*) FROM workspec WHERE LENGTH(content_uri_triggers)<>0 AND state NOT IN (2, 3, 5)");
        WorkDatabase_Impl workDatabase_Impl = b68VarB.a;
        workDatabase_Impl.b();
        Cursor cursorZ = g07.z(workDatabase_Impl, i66VarC);
        try {
            int i3 = cursorZ.moveToFirst() ? cursorZ.getInt(0) : 0;
            cursorZ.close();
            i66VarC.p();
            int i4 = hp0Var.c;
            if (i3 + i2 <= i4) {
                return;
            }
            p70.s(dr0.l(dr0.n(i4, "Too many workers with contentUriTriggers are enqueued:\ncontentUriTrigger workers limit: ", i3, ";\nalready enqueued count: ", ";\ncurrent enqueue operation count: "), i2, ".\nTo address this issue you can: \n1. enqueue less workers or batch some of workers with content uri triggers together;\n2. increase limit via Configuration.Builder.setContentUriTriggerWorkersLimit;\nPlease beware that workers with content uri triggers immediately occupy slots in JobScheduler so no updates to content uris are missed."));
        } catch (Throwable th) {
            cursorZ.close();
            i66VarC.p();
            throw th;
        }
    }

    public static void i(Object obj) {
        j(obj, "Argument must not be null");
    }

    public static void j(Object obj, String str) {
        if (obj != null) {
            return;
        }
        of7.p(str);
    }

    public static Object k(ol7 ol7Var, ol7 ol7Var2, im0 im0Var, gg1 gg1Var, int i) {
        Object obj = im0Var;
        if ((i & 4) != 0) {
            obj = vq7.x;
        }
        t62 t62Var = new t62(ol7Var, ol7Var2, obj, null, 5);
        yd6 yd6Var = new yd6(gg1Var, gg1Var.getContext());
        Object objU = qx4.U(yd6Var, true, yd6Var, t62Var);
        return objU == ov0.x ? objU : Unit.INSTANCE;
    }

    public static final void l(ol7 ol7Var, ol7 ol7Var2) throws IOException, tv1, sv1 {
        ol7Var.getClass();
        ol7Var2.getClass();
        if (!ol7Var.isDirectory()) {
            p70.s("Source must be directory");
            return;
        }
        if (!ol7Var2.isDirectory()) {
            p70.s("Dest must be directory");
            return;
        }
        for (ol7 ol7Var3 : ol7Var.e()) {
            String fileName = ol7Var3.getFileName();
            if (fileName == null) {
                throw new sv1("Child has no file name", null);
            }
            if (ol7Var3.isDirectory()) {
                ol7 ol7VarC = ol7Var2.c(fileName);
                if (ol7VarC == null) {
                    throw new tv1("Failed to create directory: ".concat(fileName), null);
                }
                l(ol7Var3, ol7VarC);
            } else {
                String type = ol7Var3.getType();
                if (type == null) {
                    type = "*/*";
                }
                ol7 ol7VarI = ol7Var2.i(type, fileName);
                if (ol7VarI == null) {
                    throw new tv1("Failed to create file: ".concat(fileName), null);
                }
                n(ol7Var3, ol7VarI);
            }
        }
    }

    public static final void m(ol7 ol7Var, ol7 ol7Var2) throws IOException {
        ol7Var.getClass();
        ol7Var2.getClass();
        if (!ol7Var.isFile()) {
            p70.s("Source must be a file");
            return;
        }
        InputStream inputStreamN = ol7Var.n();
        try {
            OutputStream outputStreamD = ol7Var2.d(false);
            try {
                a51.d(inputStreamN, outputStreamD, 65536);
                outputStreamD.close();
                inputStreamN.close();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    qj8.f(outputStreamD, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                qj8.f(inputStreamN, th3);
                throw th4;
            }
        }
    }

    public static final void n(ol7 ol7Var, ol7 ol7Var2) throws IOException {
        Object z46Var;
        ol7Var.getClass();
        ol7Var2.getClass();
        ParcelFileDescriptor parcelFileDescriptorA = ol7Var.a("r");
        boolean zBooleanValue = false;
        if (parcelFileDescriptorA != null) {
            try {
                ParcelFileDescriptor parcelFileDescriptorA2 = ol7Var2.a("w");
                try {
                    if (parcelFileDescriptorA2 == null) {
                        parcelFileDescriptorA.close();
                    } else {
                        try {
                            FileChannel channel = new FileInputStream(parcelFileDescriptorA.getFileDescriptor()).getChannel();
                            try {
                                FileChannel channel2 = new FileOutputStream(parcelFileDescriptorA2.getFileDescriptor()).getChannel();
                                try {
                                    long size = channel.size();
                                    long j = 0;
                                    while (true) {
                                        if (j >= size) {
                                            zBooleanValue = true;
                                            break;
                                        }
                                        long jTransferTo = channel.transferTo(j, size - j, channel2);
                                        if (jTransferTo <= 0) {
                                            break;
                                        } else {
                                            j += jTransferTo;
                                        }
                                    }
                                    qj8.f(channel2, null);
                                    channel.close();
                                    z46Var = Boolean.valueOf(zBooleanValue);
                                } catch (Throwable th) {
                                    try {
                                        throw th;
                                    } catch (Throwable th2) {
                                        qj8.f(channel2, th);
                                        throw th2;
                                    }
                                }
                            } catch (Throwable th3) {
                                try {
                                    throw th3;
                                } catch (Throwable th4) {
                                    qj8.f(channel, th3);
                                    throw th4;
                                }
                            }
                        } catch (Throwable th5) {
                            z46Var = new z46(th5);
                        }
                        if (a56.a(z46Var) != null) {
                            z46Var = Boolean.FALSE;
                        }
                        zBooleanValue = ((Boolean) z46Var).booleanValue();
                        parcelFileDescriptorA2.close();
                        parcelFileDescriptorA.close();
                    }
                } catch (Throwable th6) {
                    try {
                        throw th6;
                    } catch (Throwable th7) {
                        qj8.f(parcelFileDescriptorA2, th6);
                        throw th7;
                    }
                }
            } catch (Throwable th8) {
                try {
                    throw th8;
                } catch (Throwable th9) {
                    qj8.f(parcelFileDescriptorA, th8);
                    throw th9;
                }
            }
        }
        if (zBooleanValue) {
            return;
        }
        m(ol7Var, ol7Var2);
    }

    public static Bundle o(Parcel parcel, int i) {
        int iM = M(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iM == 0) {
            return null;
        }
        Bundle bundle = parcel.readBundle();
        parcel.setDataPosition(iDataPosition + iM);
        return bundle;
    }

    public static ch7 p(boolean z, so4 so4Var, ao3 ao3Var, int i) {
        if ((i & 4) != 0) {
            so4Var = so4.J;
        }
        so4 so4Var2 = so4Var;
        if ((i & 8) != 0) {
            ao3Var = ao3.a;
        }
        return new ch7(z, true, so4Var2, ao3Var, bo3.a);
    }

    public static Parcelable q(Parcel parcel, int i, Parcelable.Creator creator) {
        int iM = M(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iM == 0) {
            return null;
        }
        Parcelable parcelable = (Parcelable) creator.createFromParcel(parcel);
        parcel.setDataPosition(iDataPosition + iM);
        return parcelable;
    }

    public static String r(Parcel parcel, int i) {
        int iM = M(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iM == 0) {
            return null;
        }
        String string = parcel.readString();
        parcel.setDataPosition(iDataPosition + iM);
        return string;
    }

    public static Object[] s(Parcel parcel, int i, Parcelable.Creator creator) {
        int iM = M(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iM == 0) {
            return null;
        }
        Object[] objArrCreateTypedArray = parcel.createTypedArray(creator);
        parcel.setDataPosition(iDataPosition + iM);
        return objArrCreateTypedArray;
    }

    public static ArrayList t(Parcel parcel, int i, Parcelable.Creator creator) {
        int iM = M(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iM == 0) {
            return null;
        }
        ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(creator);
        parcel.setDataPosition(iDataPosition + iM);
        return arrayListCreateTypedArrayList;
    }

    public static final Bitmap u(Bitmap bitmap, Integer num, Integer num2) {
        bitmap.getClass();
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Pair pair = null;
        if (width > 0 && height > 0) {
            double dMin = (num == null || num.intValue() <= 0) ? 1.0d : Math.min(1.0d, ((double) num.intValue()) / ((double) width));
            if (num2 != null && num2.intValue() > 0) {
                dMin = Math.min(dMin, ((double) num2.intValue()) / ((double) height));
            }
            if (dMin < 1.0d) {
                pair = new Pair(Integer.valueOf(Math.max(1, vl8.J(((double) width) * dMin))), Integer.valueOf(Math.max(1, vl8.J(((double) height) * dMin))));
            }
        }
        if (pair == null) {
            return bitmap;
        }
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, ((Number) pair.x).intValue(), ((Number) pair.y).intValue(), true);
        bitmapCreateScaledBitmap.getClass();
        return bitmapCreateScaledBitmap;
    }

    public static void v(int i, String str) {
        if (Build.VERSION.SDK_INT >= 29) {
            gd7.b(i, V(str));
            return;
        }
        String strV = V(str);
        try {
            if (h == null) {
                h = Trace.class.getMethod("asyncTraceEnd", Long.TYPE, String.class, Integer.TYPE);
            }
            h.invoke(null, Long.valueOf(e), strV, Integer.valueOf(i));
        } catch (Exception e2) {
            z("asyncTraceEnd", e2);
        }
    }

    public static void w() {
        Trace.endSection();
    }

    public static void x(Parcel parcel, int i) {
        if (parcel.dataPosition() != i) {
            throw new lc6(dr0.m(new StringBuilder(String.valueOf(i).length() + 26), "Overread allowed size end=", i), parcel);
        }
    }

    public static final int y(int i) {
        return ya2.b(ya2.c.d(i).booleanValue(), (gg5) ya2.d.c(i), (cf5) ya2.e.c(i));
    }

    public static void z(String str, Exception exc) {
        if (exc instanceof InvocationTargetException) {
            Throwable cause = exc.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            c82.o(cause);
            return;
        }
        Log.v("Trace", "Unable to call " + str + " via reflection", exc);
    }

    public abstract String b();
}
