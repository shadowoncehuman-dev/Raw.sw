package defpackage;

import android.content.Context;
import android.telecom.TelecomManager;
import android.util.Log;
import android.view.Choreographer;
import android.view.ViewParent;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.work.impl.WorkDatabase;
import com.facebook.react.runtime.ReactInstance;
import com.facebook.react.uimanager.ComponentNameResolver;
import com.testranker.android.R;
import io.github.expo.kolibri.binary.BinaryTag;
import io.github.expo.kolibri.binary.StringScratchKt;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class no2 implements yb4, jv4, bb0, dk0, ab0, ou4, n12, j51, sk2, sr7, g31, ComponentNameResolver, ln3 {
    public static volatile no2 y;
    public static final pl2 z = new pl2(1);
    public Object x;

    public no2(int i) {
        qc4 qc4Var;
        switch (i) {
            case 1:
                rg5 rg5Var = rg5.c;
                try {
                    qc4Var = (qc4) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                    qc4Var = z;
                }
                qc4[] qc4VarArr = {pl2.b, qc4Var};
                x04 x04Var = new x04();
                x04Var.a = qc4VarArr;
                Charset charset = a73.a;
                this.x = x04Var;
                break;
            case BinaryTag.INT /* 2 */:
            default:
                this.x = new HashSet();
                break;
            case BinaryTag.LONG /* 3 */:
                Choreographer choreographer = Choreographer.getInstance();
                choreographer.getClass();
                this.x = choreographer;
                break;
        }
    }

    public static int W(int i) {
        if (i < 128) {
            return 1;
        }
        int i2 = 2;
        while (true) {
            i >>>= 8;
            if (i == 0) {
                return i2;
            }
            i2++;
        }
    }

    public static int X(int i, boolean z2) {
        return W(i) + (z2 ? 1 : 0) + i;
    }

    public static int Y(int i) {
        if (i < 31) {
            return 1;
        }
        int i2 = 2;
        while (true) {
            i >>>= 7;
            if (i == 0) {
                return i2;
            }
            i2++;
        }
    }

    public static no2 b0(y05 y05Var) {
        String str;
        y05Var.O(2);
        int iA = y05Var.A();
        int i = iA >> 1;
        int iA2 = ((y05Var.A() >> 3) & 31) | ((iA & 1) << 5);
        if (i == 4 || i == 5 || i == 7 || i == 8) {
            str = "dvhe";
        } else if (i == 9) {
            str = "dvav";
        } else {
            if (i != 10) {
                return null;
            }
            str = "dav1";
        }
        StringBuilder sbM = bv0.m(str);
        sbM.append(i < 10 ? ".0" : ".");
        sbM.append(i);
        return new no2(dr0.m(sbM, iA2 < 10 ? ".0" : ".", iA2));
    }

    public mn3 A(vi4 vi4Var) {
        String strB = vi4Var.b();
        if ("data".equals(strB) || "filePartClassNames".equals(strB)) {
            return new bv5(this, 0);
        }
        if ("strings".equals(strB)) {
            return new bv5(this, 1);
        }
        return null;
    }

    public boolean B() {
        try {
            return l10.u((TelecomManager) this.x);
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // defpackage.sk2
    public sk2 F(vn3 vn3Var) {
        vn3Var.getClass();
        return this;
    }

    @Override // defpackage.j51
    public Object G(td5 td5Var, Object obj) {
        StringBuilder sb = (StringBuilder) obj;
        td5Var.getClass();
        sb.getClass();
        se1.n((se1) this.x, td5Var, sb);
        return Unit.INSTANCE;
    }

    @Override // defpackage.j51
    public /* bridge */ /* synthetic */ Object H(tk2 tk2Var, Object obj) {
        d0(tk2Var, (StringBuilder) obj);
        return Unit.INSTANCE;
    }

    public void I(bo6 bo6Var, Throwable th) {
        ((ta4) this.x).getClass();
        bo6Var.getClass();
        Object objA = bo6Var.a();
        g12.u("Fresco", "Finalized without closing: %x %x (type = %s).\nStack:\n%s", new Object[]{Integer.valueOf(System.identityHashCode(this)), Integer.valueOf(System.identityHashCode(bo6Var)), objA != null ? objA.getClass().getName() : "<value is null>", th == null ? "" : Log.getStackTraceString(th)});
    }

    @Override // defpackage.sk2
    public sk2 K(f51 f51Var) {
        f51Var.getClass();
        return this;
    }

    @Override // defpackage.j51
    public Object L(if4 if4Var, Object obj) {
        jh0 jh0VarI0;
        String str;
        StringBuilder sb = (StringBuilder) obj;
        sb.getClass();
        se1 se1Var = (se1) this.x;
        ve1 ve1Var = se1Var.a;
        boolean z2 = if4Var.q() == wh0.A;
        if (!se1Var.r()) {
            List listM = if4Var.m();
            listM.getClass();
            se1Var.C(sb, listM);
            se1Var.y(sb, if4Var, null);
            if (!z2) {
                bf1 visibility = if4Var.getVisibility();
                visibility.getClass();
                se1Var.f0(visibility, sb);
            }
            if ((if4Var.q() != wh0.y || if4Var.p() != ze4.B) && (!if4Var.q().a() || if4Var.p() != ze4.y)) {
                ze4 ze4VarP = if4Var.p();
                ze4VarP.getClass();
                se1Var.L(ze4VarP, sb, se1.v(if4Var));
            }
            se1Var.K(if4Var, sb);
            se1Var.N(sb, se1Var.q().contains(te1.E) && if4Var.B(), "inner");
            se1Var.N(sb, se1Var.q().contains(te1.G) && if4Var.q0(), "data");
            se1Var.N(sb, se1Var.q().contains(te1.H) && if4Var.isInline(), "inline");
            se1Var.N(sb, se1Var.q().contains(te1.N) && if4Var.t0(), "value");
            se1Var.N(sb, se1Var.q().contains(te1.M) && if4Var.r0(), "fun");
            if (if4Var.o0()) {
                str = "companion object";
            } else {
                int iOrdinal = if4Var.q().ordinal();
                if (iOrdinal == 0) {
                    str = "class";
                } else if (iOrdinal == 1) {
                    str = "interface";
                } else if (iOrdinal == 2) {
                    str = "enum class";
                } else if (iOrdinal == 3) {
                    str = "enum entry";
                } else if (iOrdinal == 4) {
                    str = "annotation class";
                } else {
                    if (iOrdinal != 5) {
                        c82.b();
                        return null;
                    }
                    str = "object";
                }
            }
            sb.append(se1Var.I(str));
        }
        if (ye1.l(if4Var)) {
            p30 p30Var = ve1Var.G;
            wj3 wj3Var = ve1.Y[31];
            p30Var.getClass();
            wj3Var.getClass();
            if (((Boolean) p30Var.a).booleanValue()) {
                if (se1Var.r()) {
                    sb.append("companion object");
                }
                se1.V(sb);
                f51 f51VarH = if4Var.h();
                if (f51VarH != null) {
                    sb.append("of ");
                    vi4 name = f51VarH.getName();
                    name.getClass();
                    sb.append(se1Var.O(name, false));
                }
            }
            if (se1Var.u() || !t73.d(if4Var.getName(), cu6.b)) {
                if (!se1Var.r()) {
                    se1.V(sb);
                }
                vi4 name2 = if4Var.getName();
                name2.getClass();
                sb.append(se1Var.O(name2, true));
            }
        } else {
            if (!se1Var.r()) {
                se1.V(sb);
            }
            se1Var.P(if4Var, sb, true);
        }
        if (!z2) {
            List listP0 = if4Var.p0();
            listP0.getClass();
            se1Var.b0(sb, listP0, false);
            se1Var.A(if4Var, sb);
            if (!if4Var.q().a()) {
                p30 p30Var2 = ve1Var.i;
                wj3 wj3Var2 = ve1.Y[7];
                p30Var2.getClass();
                wj3Var2.getClass();
                if (((Boolean) p30Var2.a).booleanValue() && (jh0VarI0 = if4Var.i0()) != null) {
                    sb.append(" ");
                    se1Var.y(sb, jh0VarI0, null);
                    bf1 visibility2 = jh0VarI0.getVisibility();
                    visibility2.getClass();
                    se1Var.f0(visibility2, sb);
                    sb.append(se1Var.I("constructor"));
                    List listK = jh0VarI0.K();
                    listK.getClass();
                    se1Var.e0(sb, listK, jh0VarI0.w());
                }
            }
            p30 p30Var3 = ve1Var.x;
            wj3 wj3Var3 = ve1.Y[22];
            p30Var3.getClass();
            wj3Var3.getClass();
            if (!((Boolean) p30Var3.a).booleanValue() && !gn3.F(if4Var.Z())) {
                Collection collectionB = if4Var.o().b();
                collectionB.getClass();
                if (!collectionB.isEmpty() && (collectionB.size() != 1 || !gn3.y((vn3) collectionB.iterator().next()))) {
                    se1.V(sb);
                    sb.append(": ");
                    gl0.G0(collectionB, sb, ", ", null, null, new re1(se1Var, 1), 60);
                }
            }
            se1Var.g0(sb, listP0);
        }
        return Unit.INSTANCE;
    }

    public ln3 M(uh0 uh0Var, vi4 vi4Var) {
        return null;
    }

    @Override // defpackage.sk2
    public sk2 N(vi4 vi4Var) {
        vi4Var.getClass();
        return this;
    }

    @Override // defpackage.j51
    public Object O(pz4 pz4Var, Object obj) {
        StringBuilder sb = (StringBuilder) obj;
        sb.getClass();
        se1 se1Var = (se1) this.x;
        se1Var.getClass();
        nf2 nf2Var = pz4Var.C;
        sb.append(se1Var.I("package-fragment"));
        of2 of2Var = nf2Var.a;
        of2Var.getClass();
        String strO = se1Var.o(x78.y(of2.e(of2Var)));
        if (strO.length() > 0) {
            sb.append(" ");
            sb.append(strO);
        }
        if (se1Var.a.o()) {
            sb.append(" in ");
            se1Var.P(pz4Var.h(), sb, false);
        }
        return Unit.INSTANCE;
    }

    public boolean Q(jb4 jb4Var) {
        Window.Callback callback = ((qf) this.x).I.getCallback();
        if (callback == null) {
            return true;
        }
        callback.onMenuOpened(108, jb4Var);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0049 */
    @Override // defpackage.j51
    public Object R(jh0 jh0Var, Object obj) {
        boolean z2;
        jh0 jh0VarI0;
        boolean z3 = jh0Var.b0;
        StringBuilder sb = (StringBuilder) obj;
        sb.getClass();
        se1 se1Var = (se1) this.x;
        se1Var.getClass();
        se1Var.y(sb, jh0Var, null);
        ve1 ve1Var = se1Var.a;
        p30 p30Var = ve1Var.o;
        wj3[] wj3VarArr = ve1.Y;
        wj3 wj3Var = wj3VarArr[13];
        p30Var.getClass();
        wj3Var.getClass();
        if (((Boolean) p30Var.a).booleanValue() || jh0Var.t().p() != ze4.z) {
            bf1 visibility = jh0Var.getVisibility();
            visibility.getClass();
            if (se1Var.f0(visibility, sb)) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        se1Var.J(jh0Var, sb);
        p30 p30Var2 = ve1Var.P;
        wj3 wj3Var2 = wj3VarArr[40];
        p30Var2.getClass();
        wj3Var2.getClass();
        boolean z4 = ((Boolean) p30Var2.a).booleanValue() || !z3 || z2;
        if (z4) {
            sb.append(se1Var.I("constructor"));
        }
        if4 if4VarH = jh0Var.h();
        if4VarH.getClass();
        p30 p30Var3 = ve1Var.A;
        wj3 wj3Var3 = wj3VarArr[25];
        p30Var3.getClass();
        wj3Var3.getClass();
        if (((Boolean) p30Var3.a).booleanValue()) {
            if (z4) {
                sb.append(" ");
            }
            se1Var.P(if4VarH, sb, true);
            se1Var.b0(sb, jh0Var.getTypeParameters(), false);
        }
        List listK = jh0Var.K();
        listK.getClass();
        se1Var.e0(sb, listK, jh0Var.w());
        p30 p30Var4 = ve1Var.q;
        wj3 wj3Var4 = wj3VarArr[15];
        p30Var4.getClass();
        wj3Var4.getClass();
        if (((Boolean) p30Var4.a).booleanValue() && !z3 && (jh0VarI0 = if4VarH.i0()) != null) {
            List listK2 = jh0VarI0.K();
            listK2.getClass();
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : listK2) {
                bs7 bs7Var = (bs7) obj2;
                if (!bs7Var.k1() && bs7Var.H == null) {
                    arrayList.add(obj2);
                }
            }
            if (!arrayList.isEmpty()) {
                sb.append(" : ");
                sb.append(se1Var.I("this"));
                sb.append(gl0.H0(arrayList, ", ", "(", ")", qc.O, 24));
            }
        }
        p30 p30Var5 = ve1Var.A;
        wj3 wj3Var5 = ve1.Y[25];
        p30Var5.getClass();
        wj3Var5.getClass();
        if (((Boolean) p30Var5.a).booleanValue()) {
            se1Var.g0(sb, jh0Var.getTypeParameters());
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void S(FrameLayout frameLayout) {
        fs0 fs0Var;
        fs0 fs0Var2;
        es0 es0Var = (es0) frameLayout;
        ViewParent parent = frameLayout.getParent();
        while (true) {
            fs0Var = null;
            if (parent == null) {
                fs0Var2 = null;
                break;
            } else {
                if (parent instanceof fs0) {
                    fs0Var2 = (fs0) parent;
                    break;
                }
                parent = parent.getParent();
            }
        }
        if (fs0Var2 != null) {
            fs0Var2.c(es0Var);
            fs0Var = fs0Var2;
        }
        this.x = fs0Var;
    }

    public void T(Object obj) {
        p00 p00Var = (p00) this.x;
        if (((Boolean) obj).booleanValue()) {
            if (p00Var.d0()) {
                p00Var.f0();
            } else {
                x00 x00Var = p00Var.u0;
                CharSequence charSequenceT = x00Var.i;
                if (charSequenceT == null) {
                    dk8 dk8Var = x00Var.d;
                    if (dk8Var != null) {
                        charSequenceT = (CharSequence) dk8Var.A;
                        if (charSequenceT == null) {
                            charSequenceT = "";
                        }
                    } else {
                        charSequenceT = null;
                    }
                }
                if (charSequenceT == null) {
                    charSequenceT = p00Var.t(R.string.default_error_msg);
                }
                p00Var.g0(13, charSequenceT);
                p00Var.a0(2);
            }
            p00Var.u0.g(false);
        }
    }

    public u01 U() {
        return new u01((ByteArrayOutputStream) this.x);
    }

    public h11 V() {
        return new h11((ByteArrayOutputStream) this.x);
    }

    public void Z() {
        ((wf2) this.x).K.S();
    }

    public void a0() {
        long j;
        y11 y11Var = (y11) this.x;
        synchronized (hj7.d) {
            try {
                j = hj7.e ? hj7.f : -9223372036854775807L;
            } catch (Throwable th) {
                throw th;
            }
        }
        y11Var.h0 = j;
        y11Var.C(true);
    }

    public void b(jb4 jb4Var, boolean z2) {
        ((qf) this.x).s(jb4Var);
    }

    @Override // defpackage.sk2
    public tk2 build() {
        return (ft1) this.x;
    }

    @Override // defpackage.j51
    public Object c(ud5 ud5Var, Object obj) {
        StringBuilder sb = (StringBuilder) obj;
        sb.getClass();
        e0(ud5Var, sb, "getter");
        return Unit.INSTANCE;
    }

    public if4 c0(my5 my5Var) {
        hp3 hp3Var;
        my5Var.getClass();
        nf2 nf2VarC = my5Var.c();
        Class<?> declaringClass = my5Var.a.getDeclaringClass();
        my5 my5Var2 = declaringClass != null ? new my5(declaringClass) : null;
        if (my5Var2 != null) {
            if4 if4VarC0 = c0(my5Var2);
            ja4 ja4VarS = if4VarC0 != null ? if4VarC0.S() : null;
            li0 li0VarE = ja4VarS != null ? ja4VarS.e(my5Var.e(), qo4.E) : null;
            if (li0VarE instanceof if4) {
                return (if4) li0VarE;
            }
        } else if (nf2VarC != null && (hp3Var = (hp3) gl0.D0(hl0.S(((ip3) this.x).c(nf2VarC.b())))) != null) {
            np3 np3Var = hp3Var.H.d;
            np3Var.getClass();
            return np3Var.v(my5Var.e(), my5Var);
        }
        return null;
    }

    @Override // defpackage.j51
    public Object d(bs7 bs7Var, Object obj) {
        StringBuilder sb = (StringBuilder) obj;
        sb.getClass();
        ((se1) this.x).d0(bs7Var, true, sb, true);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00bb */
    /* JADX WARN: Code duplicated, block: B:58:0x01cf */
    /* JADX WARN: Code duplicated, block: B:60:0x01d6 */
    /* JADX WARN: Code duplicated, block: B:61:0x01d9 */
    public void d0(tk2 tk2Var, StringBuilder sb) {
        String strW;
        boolean z2;
        sb.getClass();
        se1 se1Var = (se1) this.x;
        ve1 ve1Var = se1Var.a;
        ve1 ve1Var2 = se1Var.a;
        if (!se1Var.r()) {
            p30 p30Var = ve1Var2.g;
            wj3[] wj3VarArr = ve1.Y;
            wj3 wj3Var = wj3VarArr[5];
            p30Var.getClass();
            wj3Var.getClass();
            if (!((Boolean) p30Var.a).booleanValue()) {
                List listA0 = tk2Var.a0();
                listA0.getClass();
                se1Var.C(sb, listA0);
                se1Var.y(sb, tk2Var, null);
                bf1 visibility = tk2Var.getVisibility();
                visibility.getClass();
                se1Var.f0(visibility, sb);
                se1Var.M(tk2Var, sb);
                p30 p30Var2 = ve1Var2.T;
                wj3 wj3Var2 = wj3VarArr[44];
                p30Var2.getClass();
                wj3Var2.getClass();
                if (((Boolean) p30Var2.a).booleanValue()) {
                    se1Var.K(tk2Var, sb);
                }
                se1Var.S(tk2Var, sb);
                p30 p30Var3 = ve1Var2.T;
                wj3 wj3Var3 = wj3VarArr[44];
                p30Var3.getClass();
                wj3Var3.getClass();
                if (((Boolean) p30Var3.a).booleanValue()) {
                    boolean z3 = false;
                    if (tk2Var.isOperator()) {
                        Collection collectionI = tk2Var.i();
                        collectionI.getClass();
                        if (!collectionI.isEmpty()) {
                            Iterator it = collectionI.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (((tk2) it.next()).isOperator()) {
                                        p30 p30Var4 = ve1Var2.O;
                                        wj3 wj3Var4 = ve1.Y[39];
                                        p30Var4.getClass();
                                        wj3Var4.getClass();
                                        if (!((Boolean) p30Var4.a).booleanValue()) {
                                            z2 = false;
                                        }
                                    }
                                }
                            }
                        }
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (tk2Var.isInfix()) {
                        Collection collectionI2 = tk2Var.i();
                        collectionI2.getClass();
                        if (!collectionI2.isEmpty()) {
                            Iterator it2 = collectionI2.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    if (((tk2) it2.next()).isInfix()) {
                                        p30 p30Var5 = ve1Var2.O;
                                        wj3 wj3Var5 = ve1.Y[39];
                                        p30Var5.getClass();
                                        wj3Var5.getClass();
                                        if (!((Boolean) p30Var5.a).booleanValue()) {
                                            break;
                                        } else {
                                            break;
                                        }
                                    }
                                }
                                z3 = true;
                                break;
                            }
                        }
                        z3 = true;
                        break;
                    }
                    se1Var.N(sb, tk2Var.E(), "tailrec");
                    se1Var.N(sb, tk2Var.isSuspend(), "suspend");
                    se1Var.N(sb, tk2Var.isInline(), "inline");
                    se1Var.N(sb, z3, "infix");
                    se1Var.N(sb, z2, "operator");
                } else {
                    se1Var.N(sb, tk2Var.isSuspend(), "suspend");
                }
                se1Var.J(tk2Var, sb);
                if (se1Var.u()) {
                    if (tk2Var.f0()) {
                        sb.append("/*isHiddenToOvercomeSignatureClash*/ ");
                    }
                    if (tk2Var.j0()) {
                        sb.append("/*isHiddenForResolutionEverywhereBesideSupercalls*/ ");
                    }
                }
            }
            sb.append(se1Var.I("fun"));
            sb.append(" ");
            List typeParameters = tk2Var.getTypeParameters();
            typeParameters.getClass();
            se1Var.b0(sb, typeParameters, true);
            so3 so3VarU = tk2Var.U();
            if (so3VarU != null) {
                se1Var.y(sb, so3VarU, xc.D);
                vn3 type = so3VarU.getType();
                type.getClass();
                sb.append(se1Var.G(type));
                sb.append(".");
            }
        }
        se1Var.P(tk2Var, sb, true);
        List listK = tk2Var.K();
        listK.getClass();
        se1Var.e0(sb, listK, tk2Var.w());
        se1Var.U(tk2Var, sb);
        vn3 returnType = tk2Var.getReturnType();
        p30 p30Var6 = ve1Var.l;
        wj3[] wj3VarArr2 = ve1.Y;
        wj3 wj3Var6 = wj3VarArr2[10];
        p30Var6.getClass();
        wj3Var6.getClass();
        if (!((Boolean) p30Var6.a).booleanValue()) {
            p30 p30Var7 = ve1Var.k;
            wj3 wj3Var7 = wj3VarArr2[9];
            p30Var7.getClass();
            wj3Var7.getClass();
            if (((Boolean) p30Var7.a).booleanValue() || returnType == null) {
                sb.append(": ");
                if (returnType == null) {
                    strW = "[NULL]";
                } else {
                    strW = se1Var.W(returnType);
                }
                sb.append(strW);
            } else {
                vi4 vi4Var = gn3.e;
                if (!gn3.E(returnType, uy6.d)) {
                    sb.append(": ");
                    if (returnType == null) {
                        strW = "[NULL]";
                    } else {
                        strW = se1Var.W(returnType);
                    }
                    sb.append(strW);
                }
            }
        }
        List typeParameters2 = tk2Var.getTypeParameters();
        typeParameters2.getClass();
        se1Var.g0(sb, typeParameters2);
    }

    @Override // defpackage.j51
    public Object e(v4 v4Var, Object obj) {
        StringBuilder sb = (StringBuilder) obj;
        sb.getClass();
        ((se1) this.x).Z(v4Var, sb, true);
        return Unit.INSTANCE;
    }

    public void e0(ld5 ld5Var, StringBuilder sb, String str) {
        se1 se1Var = (se1) this.x;
        p30 p30Var = se1Var.a.H;
        wj3 wj3Var = ve1.Y[32];
        p30Var.getClass();
        wj3Var.getClass();
        int iOrdinal = ((md5) p30Var.a).ordinal();
        if (iOrdinal == 0) {
            se1Var.K(ld5Var, sb);
            sb.append(str.concat(" for "));
            rd5 rd5VarJ1 = ld5Var.j1();
            rd5VarJ1.getClass();
            se1.n(se1Var, rd5VarJ1, sb);
            return;
        }
        if (iOrdinal == 1) {
            d0(ld5Var, sb);
        } else {
            if (iOrdinal == 2) {
                return;
            }
            c82.b();
        }
    }

    @Override // defpackage.sk2
    public sk2 f(int i) {
        if (i != 0) {
            return this;
        }
        throw null;
    }

    public void f0(int i) throws IOException {
        ((ByteArrayOutputStream) this.x).write(i);
    }

    public int g(Object obj) {
        return ((sr7) this.x).g(((tv0) obj).b.J());
    }

    public void g0(byte[] bArr, int i, int i2) throws IOException {
        ((ByteArrayOutputStream) this.x).write(bArr, i, i2);
    }

    public Object get() {
        return new n21((Context) ((rr5) this.x).y, new ck4(11), new ck4(10));
    }

    @Override // com.facebook.react.uimanager.ComponentNameResolver
    public String[] getComponentNames() {
        HashSet hashSetH = ((ReactInstance) this.x).d.H();
        if (!hashSetH.isEmpty()) {
            return (String[]) hashSetH.toArray(new String[0]);
        }
        int i = ReactInstance.h;
        g12.g("ReactInstance", "No ViewManager names found");
        return new String[0];
    }

    public sb2 getData() {
        return ((g31) this.x).getData();
    }

    @Override // defpackage.j51
    public Object h(so3 so3Var, Object obj) {
        StringBuilder sb = (StringBuilder) obj;
        sb.getClass();
        sb.append(so3Var.getName());
        return Unit.INSTANCE;
    }

    public void h0(int i) throws IOException {
        if (i < 128) {
            f0(i);
            return;
        }
        int i2 = 5;
        byte[] bArr = new byte[5];
        while (true) {
            int i3 = i2 - 1;
            bArr[i3] = (byte) i;
            i >>>= 8;
            if (i == 0) {
                int i4 = i2 - 2;
                bArr[i4] = (byte) ((5 - i3) | StringScratchKt.STRING_SCRATCH_MIN_CAPACITY);
                g0(bArr, i4, 6 - i3);
                return;
            }
            i2 = i3;
        }
    }

    public void i0(y[] yVarArr) {
        for (y yVar : yVarArr) {
            yVar.b().h(this, true);
        }
    }

    public void j0(int i, boolean z2, byte[] bArr) throws IOException {
        m0(i, z2);
        h0(bArr.length);
        g0(bArr, 0, bArr.length);
    }

    public void k(vi4 vi4Var, Object obj) {
        cv5 cv5Var = (cv5) this.x;
        String strB = vi4Var.b();
        if ("version".equals(strB)) {
            if (obj instanceof int[]) {
                cv5Var.x = (int[]) obj;
            }
        } else if ("multifileClassName".equals(strB)) {
            cv5Var.y = obj instanceof String ? (String) obj : null;
        }
    }

    public void k0(boolean z2, int i, y[] yVarArr) throws IOException {
        m0(i, z2);
        f0(StringScratchKt.STRING_SCRATCH_MIN_CAPACITY);
        i0(yVarArr);
        f0(0);
        f0(0);
    }

    @Override // defpackage.ab0
    public Type l() {
        return (Type) this.x;
    }

    public void l0(int i, int i2) throws IOException {
        if (i2 < 31) {
            f0(i | i2);
            return;
        }
        byte[] bArr = new byte[6];
        int i3 = 5;
        bArr[5] = (byte) (i2 & 127);
        while (i2 > 127) {
            i2 >>>= 7;
            i3--;
            bArr[i3] = (byte) ((i2 & 127) | StringScratchKt.STRING_SCRATCH_MIN_CAPACITY);
        }
        int i4 = i3 - 1;
        bArr[i4] = (byte) (i | 31);
        g0(bArr, i4, 6 - i4);
    }

    public void m0(int i, boolean z2) throws IOException {
        if (z2) {
            f0(i);
        }
    }

    @Override // defpackage.ab0
    public Object n(wv4 wv4Var) {
        bn0 bn0Var = new bn0(wv4Var);
        wv4Var.i(new r21(bn0Var));
        return bn0Var;
    }

    public void n0(l0 l0Var) {
        l0Var.h(this, true);
    }

    @Override // defpackage.j51
    public Object o(yd5 yd5Var, Object obj) {
        StringBuilder sb = (StringBuilder) obj;
        sb.getClass();
        e0(yd5Var, sb, "setter");
        return Unit.INSTANCE;
    }

    public void o0(l0[] l0VarArr) {
        for (l0 l0Var : l0VarArr) {
            l0Var.h(this, true);
        }
    }

    @Override // defpackage.sk2
    public sk2 r(cd cdVar) {
        cdVar.getClass();
        return this;
    }

    @Override // defpackage.j51
    public Object s(yp3 yp3Var, Object obj) {
        StringBuilder sb = (StringBuilder) obj;
        sb.getClass();
        se1 se1Var = (se1) this.x;
        se1Var.getClass();
        nf2 nf2Var = yp3Var.B;
        sb.append(se1Var.I("package"));
        of2 of2Var = nf2Var.a;
        of2Var.getClass();
        String strO = se1Var.o(x78.y(of2.e(of2Var)));
        if (strO.length() > 0) {
            sb.append(" ");
            sb.append(strO);
        }
        if (se1Var.a.o()) {
            sb.append(" in context of ");
            se1Var.P(yp3Var.A, sb, false);
        }
        return Unit.INSTANCE;
    }

    @Override // defpackage.j51
    public Object t(bg1 bg1Var, Object obj) {
        StringBuilder sb = (StringBuilder) obj;
        sb.getClass();
        se1 se1Var = (se1) this.x;
        se1Var.getClass();
        se1Var.y(sb, bg1Var, null);
        bf1 bf1Var = bg1Var.D;
        bf1Var.getClass();
        se1Var.f0(bf1Var, sb);
        se1Var.K(bg1Var, sb);
        sb.append(se1Var.I("typealias"));
        sb.append(" ");
        se1Var.P(bg1Var, sb, true);
        se1Var.b0(sb, bg1Var.p0(), false);
        se1Var.A(bg1Var, sb);
        sb.append(" = ");
        sb.append(se1Var.W(bg1Var.l1()));
        return Unit.INSTANCE;
    }

    public Object t0() {
        Constructor constructor = (Constructor) this.x;
        try {
            return constructor.newInstance(null);
        } catch (IllegalAccessException e) {
            vl8 vl8Var = nz5.a;
            a66.h("Unexpected IllegalAccessException occurred (Gson 2.10.1). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e);
            return null;
        } catch (InstantiationException e2) {
            throw new RuntimeException("Failed to invoke constructor '" + nz5.b(constructor) + "' with no args", e2);
        } catch (InvocationTargetException e3) {
            a66.h("Failed to invoke constructor '" + nz5.b(constructor) + "' with no args", e3.getCause());
            return null;
        }
    }

    @Override // defpackage.sk2
    public sk2 u(bf1 bf1Var) {
        bf1Var.getClass();
        return this;
    }

    public Object x(Function2 function2, i47 i47Var) {
        return ((g31) this.x).x(new ca5(function2, null, 0), i47Var);
    }

    public void y() {
        ((ta4) this.x).getClass();
    }

    @Override // defpackage.j51
    public Object z(of4 of4Var, Object obj) {
        StringBuilder sb = (StringBuilder) obj;
        sb.getClass();
        ((se1) this.x).P(of4Var, sb, true);
        return Unit.INSTANCE;
    }

    @Override // defpackage.sk2
    public sk2 D() {
        return this;
    }

    @Override // defpackage.sk2
    public sk2 J() {
        return this;
    }

    @Override // defpackage.sk2
    public sk2 P() {
        return this;
    }

    public void j() {
    }

    @Override // defpackage.sk2
    public sk2 m() {
        return this;
    }

    @Override // defpackage.sk2
    public sk2 p() {
        return this;
    }

    @Override // defpackage.sk2
    public sk2 q() {
        return this;
    }

    @Override // defpackage.sk2
    public sk2 v() {
        return this;
    }

    @Override // defpackage.sk2
    public sk2 C(ze4 ze4Var) {
        return this;
    }

    @Override // defpackage.sk2
    public sk2 a(List list) {
        return this;
    }

    @Override // defpackage.sk2
    public sk2 i(so3 so3Var) {
        return this;
    }

    public no2(WorkDatabase workDatabase) {
        workDatabase.getClass();
        this.x = workDatabase;
    }

    public /* synthetic */ no2(Object obj) {
        this.x = obj;
    }

    public no2(Context context) {
        context.getClass();
        Object systemService = context.getSystemService("telecom");
        systemService.getClass();
        this.x = (TelecomManager) systemService;
    }

    public no2(g04 g04Var, sr7 sr7Var) {
        this.x = sr7Var;
    }

    public void w(vi4 vi4Var, xh0 xh0Var) {
    }

    public void E(vi4 vi4Var, uh0 uh0Var, vi4 vi4Var2) {
    }
}
