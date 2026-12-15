package defpackage;

import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentContainerView;
import com.testranker.android.R;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class kg2 {
    public final eg2 A;
    public final so4 B;
    public x7 C;
    public x7 D;
    public x7 E;
    public ArrayDeque F;
    public boolean G;
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public ArrayList L;
    public ArrayList M;
    public ArrayList N;
    public og2 O;
    public final c7 P;
    public boolean b;
    public ArrayList e;
    public tw4 g;
    public final ArrayList n;
    public final d74 o;
    public final CopyOnWriteArrayList p;
    public final bg2 q;
    public final bg2 r;
    public final bg2 s;
    public final bg2 t;
    public final dg2 u;
    public int v;
    public wf2 w;
    public ek8 x;
    public uf2 y;
    public uf2 z;
    public final ArrayList a = new ArrayList();
    public final fk6 c = new fk6(13);
    public ArrayList d = new ArrayList();
    public final zf2 f = new zf2(this);
    public ov h = null;
    public boolean i = false;
    public final fz0 j = new fz0(this);
    public final AtomicInteger k = new AtomicInteger();
    public final Map l = Collections.synchronizedMap(new HashMap());
    public final Map m = Collections.synchronizedMap(new HashMap());

    public kg2() {
        Collections.synchronizedMap(new HashMap());
        this.n = new ArrayList();
        this.o = new d74(this);
        this.p = new CopyOnWriteArrayList();
        this.q = new bg2(this, 0);
        this.r = new bg2(this, 1);
        this.s = new bg2(this, 2);
        this.t = new bg2(this, 3);
        this.u = new dg2(this);
        this.v = -1;
        this.A = new eg2(this);
        this.B = new so4(25);
        this.F = new ArrayDeque();
        this.P = new c7(17, this);
    }

    public static uf2 B(ViewGroup viewGroup) {
        uf2 uf2VarE = E(viewGroup);
        if (uf2VarE != null) {
            return uf2VarE;
        }
        c82.i(viewGroup, " does not have a Fragment set", "View ");
        return null;
    }

    public static uf2 E(View view) {
        while (view != null) {
            Object tag = view.getTag(R.id.fragment_container_view_tag);
            uf2 uf2Var = tag instanceof uf2 ? (uf2) tag : null;
            if (uf2Var != null) {
                return uf2Var;
            }
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        return null;
    }

    public static HashSet G(ov ovVar) {
        HashSet hashSet = new HashSet();
        for (int i = 0; i < ovVar.a.size(); i++) {
            uf2 uf2Var = ((yg2) ovVar.a.get(i)).b;
            if (uf2Var != null && ovVar.g) {
                hashSet.add(uf2Var);
            }
        }
        return hashSet;
    }

    public static boolean L(int i) {
        return Log.isLoggable("FragmentManager", i);
    }

    public static boolean M(uf2 uf2Var) {
        if (uf2Var.a0 && uf2Var.b0) {
            return true;
        }
        boolean zM = false;
        for (uf2 uf2Var2 : uf2Var.S.c.B()) {
            if (uf2Var2 != null) {
                zM = M(uf2Var2);
            }
            if (zM) {
                return true;
            }
        }
        return false;
    }

    public static boolean O(uf2 uf2Var) {
        if (uf2Var == null) {
            return true;
        }
        if (uf2Var.b0) {
            return uf2Var.Q == null || O(uf2Var.T);
        }
        return false;
    }

    public static boolean P(uf2 uf2Var) {
        if (uf2Var == null) {
            return true;
        }
        kg2 kg2Var = uf2Var.Q;
        return uf2Var == kg2Var.z && P(kg2Var.y);
    }

    public static void f0(uf2 uf2Var) {
        if (L(2)) {
            Log.v("FragmentManager", "show: " + uf2Var);
        }
        if (uf2Var.X) {
            uf2Var.X = false;
            uf2Var.i0 = !uf2Var.i0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:113:0x0220 */
    /* JADX WARN: Code duplicated, block: B:65:0x016c */
    /* JADX WARN: Code duplicated, block: B:66:0x0172 */
    public final void A(ArrayList arrayList, ArrayList arrayList2, int i, int i2) {
        boolean z;
        int i3;
        boolean z2;
        int i4;
        int i5;
        int i6;
        int i7 = i;
        boolean z3 = ((ov) arrayList.get(i7)).p;
        ArrayList arrayList3 = this.N;
        if (arrayList3 == null) {
            this.N = new ArrayList();
        } else {
            arrayList3.clear();
        }
        ArrayList arrayList4 = this.N;
        fk6 fk6Var = this.c;
        arrayList4.addAll(fk6Var.C());
        uf2 uf2Var = this.z;
        int i8 = i7;
        boolean z4 = false;
        while (true) {
            int i9 = 1;
            if (i8 >= i2) {
                boolean z5 = z3;
                boolean z6 = z4;
                this.N.clear();
                if (!z5 && this.v >= 1) {
                    for (int i10 = i7; i10 < i2; i10++) {
                        Iterator it = ((ov) arrayList.get(i10)).a.iterator();
                        while (it.hasNext()) {
                            uf2 uf2Var2 = ((yg2) it.next()).b;
                            if (uf2Var2 != null && uf2Var2.Q != null) {
                                fk6Var.I(g(uf2Var2));
                            }
                        }
                    }
                }
                int i11 = i7;
                while (i11 < i2) {
                    ov ovVar = (ov) arrayList.get(i11);
                    if (!((Boolean) arrayList2.get(i11)).booleanValue()) {
                        ovVar.c(1);
                        kg2 kg2Var = ovVar.r;
                        ArrayList arrayList5 = ovVar.a;
                        int size = arrayList5.size();
                        int i12 = 0;
                        while (i12 < size) {
                            yg2 yg2Var = (yg2) arrayList5.get(i12);
                            uf2 uf2Var3 = yg2Var.b;
                            if (uf2Var3 != null) {
                                if (uf2Var3.h0 != null) {
                                    uf2Var3.n().a = false;
                                }
                                int i13 = ovVar.f;
                                if (uf2Var3.h0 != null || i13 != 0) {
                                    uf2Var3.n();
                                    uf2Var3.h0.f = i13;
                                }
                                uf2Var3.n();
                                uf2Var3.h0.getClass();
                            }
                            switch (yg2Var.a) {
                                case 1:
                                    i11 = i11;
                                    uf2Var3.X(yg2Var.d, yg2Var.e, yg2Var.f, yg2Var.g);
                                    kg2Var.b0(uf2Var3, false);
                                    kg2Var.a(uf2Var3);
                                    i12++;
                                    i11 = i11;
                                    break;
                                case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                                default:
                                    c82.h(yg2Var.a, "Unknown cmd: ");
                                    break;
                                case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                                    uf2Var3.X(yg2Var.d, yg2Var.e, yg2Var.f, yg2Var.g);
                                    kg2Var.W(uf2Var3);
                                    i12++;
                                    i11 = i11;
                                    break;
                                case ma5.LONG_FIELD_NUMBER /* 4 */:
                                    uf2Var3.X(yg2Var.d, yg2Var.e, yg2Var.f, yg2Var.g);
                                    kg2Var.K(uf2Var3);
                                    i12++;
                                    i11 = i11;
                                    break;
                                case ma5.STRING_FIELD_NUMBER /* 5 */:
                                    uf2Var3.X(yg2Var.d, yg2Var.e, yg2Var.f, yg2Var.g);
                                    kg2Var.b0(uf2Var3, false);
                                    f0(uf2Var3);
                                    i12++;
                                    i11 = i11;
                                    break;
                                case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                                    uf2Var3.X(yg2Var.d, yg2Var.e, yg2Var.f, yg2Var.g);
                                    kg2Var.h(uf2Var3);
                                    i12++;
                                    i11 = i11;
                                    break;
                                case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                                    uf2Var3.X(yg2Var.d, yg2Var.e, yg2Var.f, yg2Var.g);
                                    kg2Var.b0(uf2Var3, false);
                                    kg2Var.c(uf2Var3);
                                    i12++;
                                    i11 = i11;
                                    break;
                                case ma5.BYTES_FIELD_NUMBER /* 8 */:
                                    kg2Var.d0(uf2Var3);
                                    i12++;
                                    i11 = i11;
                                    break;
                                case 9:
                                    kg2Var.d0(null);
                                    i12++;
                                    i11 = i11;
                                    break;
                                case 10:
                                    yg2Var.h = uf2Var3.l0;
                                    kg2Var.c0(uf2Var3, yg2Var.i);
                                    i12++;
                                    i11 = i11;
                                    break;
                            }
                            return;
                        }
                    }
                    ovVar.c(-1);
                    kg2 kg2Var2 = ovVar.r;
                    ArrayList arrayList6 = ovVar.a;
                    boolean z7 = true;
                    for (int size2 = arrayList6.size() - 1; size2 >= 0; size2--) {
                        yg2 yg2Var2 = (yg2) arrayList6.get(size2);
                        uf2 uf2Var4 = yg2Var2.b;
                        if (uf2Var4 != null) {
                            if (uf2Var4.h0 != null) {
                                uf2Var4.n().a = z7;
                            }
                            int i14 = ovVar.f;
                            int i15 = 8194;
                            int i16 = 4097;
                            if (i14 != 4097) {
                                if (i14 != 8194) {
                                    i15 = 4100;
                                    if (i14 != 8197) {
                                        i16 = 4099;
                                        if (i14 != 4099) {
                                            i15 = i14 != 4100 ? 0 : 8197;
                                        } else {
                                            i15 = i16;
                                        }
                                    }
                                } else {
                                    i15 = i16;
                                }
                            }
                            if (uf2Var4.h0 != null || i15 != 0) {
                                uf2Var4.n();
                                uf2Var4.h0.f = i15;
                            }
                            uf2Var4.n();
                            uf2Var4.h0.getClass();
                        }
                        switch (yg2Var2.a) {
                            case 1:
                                uf2Var4.X(yg2Var2.d, yg2Var2.e, yg2Var2.f, yg2Var2.g);
                                z7 = true;
                                kg2Var2.b0(uf2Var4, true);
                                kg2Var2.W(uf2Var4);
                                break;
                            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                            default:
                                c82.h(yg2Var2.a, "Unknown cmd: ");
                                break;
                            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                                uf2Var4.X(yg2Var2.d, yg2Var2.e, yg2Var2.f, yg2Var2.g);
                                kg2Var2.a(uf2Var4);
                                z7 = true;
                                break;
                            case ma5.LONG_FIELD_NUMBER /* 4 */:
                                uf2Var4.X(yg2Var2.d, yg2Var2.e, yg2Var2.f, yg2Var2.g);
                                kg2Var2.getClass();
                                f0(uf2Var4);
                                z7 = true;
                                break;
                            case ma5.STRING_FIELD_NUMBER /* 5 */:
                                uf2Var4.X(yg2Var2.d, yg2Var2.e, yg2Var2.f, yg2Var2.g);
                                kg2Var2.b0(uf2Var4, true);
                                kg2Var2.K(uf2Var4);
                                z7 = true;
                                break;
                            case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                                uf2Var4.X(yg2Var2.d, yg2Var2.e, yg2Var2.f, yg2Var2.g);
                                kg2Var2.c(uf2Var4);
                                z7 = true;
                                break;
                            case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                                uf2Var4.X(yg2Var2.d, yg2Var2.e, yg2Var2.f, yg2Var2.g);
                                kg2Var2.b0(uf2Var4, true);
                                kg2Var2.h(uf2Var4);
                                z7 = true;
                                break;
                            case ma5.BYTES_FIELD_NUMBER /* 8 */:
                                kg2Var2.d0(null);
                                z7 = true;
                                break;
                            case 9:
                                kg2Var2.d0(uf2Var4);
                                z7 = true;
                                break;
                            case 10:
                                yg2Var2.i = uf2Var4.l0;
                                kg2Var2.c0(uf2Var4, yg2Var2.h);
                                z7 = true;
                                break;
                        }
                        return;
                    }
                    i11++;
                }
                boolean zBooleanValue = ((Boolean) arrayList2.get(i2 - 1)).booleanValue();
                ArrayList<hw6> arrayList7 = this.n;
                if (z6 && !arrayList7.isEmpty()) {
                    LinkedHashSet<uf2> linkedHashSet = new LinkedHashSet();
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        linkedHashSet.addAll(G((ov) it2.next()));
                    }
                    if (this.h == null) {
                        for (hw6 hw6Var : arrayList7) {
                            for (uf2 uf2Var5 : linkedHashSet) {
                                hw6Var.getClass();
                            }
                        }
                        for (hw6 hw6Var2 : arrayList7) {
                            Iterator it3 = linkedHashSet.iterator();
                            while (it3.hasNext()) {
                                hw6Var2.b((uf2) it3.next());
                            }
                        }
                    }
                }
                for (int i17 = i7; i17 < i2; i17++) {
                    ov ovVar2 = (ov) arrayList.get(i17);
                    if (zBooleanValue) {
                        for (int size3 = ovVar2.a.size() - 1; size3 >= 0; size3--) {
                            uf2 uf2Var6 = ((yg2) ovVar2.a.get(size3)).b;
                            if (uf2Var6 != null) {
                                g(uf2Var6).k();
                            }
                        }
                    } else {
                        Iterator it4 = ovVar2.a.iterator();
                        while (it4.hasNext()) {
                            uf2 uf2Var7 = ((yg2) it4.next()).b;
                            if (uf2Var7 != null) {
                                g(uf2Var7).k();
                            }
                        }
                    }
                }
                R(this.v, true);
                for (ib1 ib1Var : f(arrayList, i7, i2)) {
                    ib1Var.e = zBooleanValue;
                    ib1Var.k();
                    ib1Var.e();
                }
                while (i7 < i2) {
                    ov ovVar3 = (ov) arrayList.get(i7);
                    if (((Boolean) arrayList2.get(i7)).booleanValue() && ovVar3.t >= 0) {
                        ovVar3.t = -1;
                    }
                    if (ovVar3.q != null) {
                        for (int i18 = 0; i18 < ovVar3.q.size(); i18++) {
                            ((Runnable) ovVar3.q.get(i18)).run();
                        }
                        ovVar3.q = null;
                    }
                    i7++;
                }
                if (z6) {
                    for (int i19 = 0; i19 < arrayList7.size(); i19++) {
                        ((hw6) arrayList7.get(i19)).getClass();
                    }
                    return;
                }
                return;
            }
            ov ovVar4 = (ov) arrayList.get(i8);
            boolean zBooleanValue2 = ((Boolean) arrayList2.get(i8)).booleanValue();
            ArrayList arrayList8 = this.N;
            if (zBooleanValue2) {
                z = z3;
                i3 = i8;
                z2 = z4;
                int i20 = 1;
                ArrayList arrayList9 = ovVar4.a;
                int size4 = arrayList9.size() - 1;
                while (size4 >= 0) {
                    yg2 yg2Var3 = (yg2) arrayList9.get(size4);
                    int i21 = yg2Var3.a;
                    if (i21 == i20) {
                        arrayList8.remove(yg2Var3.b);
                    } else if (i21 != 3) {
                        switch (i21) {
                            case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                                arrayList8.add(yg2Var3.b);
                                break;
                            case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                                arrayList8.remove(yg2Var3.b);
                                break;
                            case ma5.BYTES_FIELD_NUMBER /* 8 */:
                                uf2Var = null;
                                break;
                            case 9:
                                uf2Var = yg2Var3.b;
                                break;
                            case 10:
                                yg2Var3.i = yg2Var3.h;
                                break;
                        }
                    } else {
                        arrayList8.add(yg2Var3.b);
                    }
                    size4--;
                    i20 = 1;
                }
            } else {
                ArrayList arrayList10 = ovVar4.a;
                int i22 = 0;
                while (i22 < arrayList10.size()) {
                    yg2 yg2Var4 = (yg2) arrayList10.get(i22);
                    boolean z8 = z3;
                    int i23 = yg2Var4.a;
                    if (i23 != i9) {
                        i4 = i8;
                        if (i23 != 2) {
                            if (i23 == 3 || i23 == 6) {
                                arrayList8.remove(yg2Var4.b);
                                uf2 uf2Var8 = yg2Var4.b;
                                if (uf2Var8 == uf2Var) {
                                    arrayList10.add(i22, new yg2(9, uf2Var8));
                                    i22++;
                                    uf2Var = null;
                                }
                                i5 = 1;
                            } else if (i23 == 7) {
                                i5 = 1;
                            } else if (i23 == 8) {
                                arrayList10.add(i22, new yg2(9, uf2Var, 0));
                                yg2Var4.c = true;
                                i22++;
                                uf2Var = yg2Var4.b;
                            }
                            i5 = 1;
                        } else {
                            uf2 uf2Var9 = yg2Var4.b;
                            int i24 = uf2Var9.V;
                            int size5 = arrayList8.size() - 1;
                            boolean z9 = false;
                            while (size5 >= 0) {
                                int i25 = size5;
                                uf2 uf2Var10 = (uf2) arrayList8.get(size5);
                                boolean z10 = z4;
                                if (uf2Var10.V != i24) {
                                    i24 = i24;
                                } else if (uf2Var10 == uf2Var9) {
                                    i24 = i24;
                                    z9 = true;
                                } else {
                                    if (uf2Var10 == uf2Var) {
                                        i6 = 0;
                                        arrayList10.add(i22, new yg2(9, uf2Var10, 0));
                                        i22++;
                                        uf2Var = null;
                                    } else {
                                        i6 = 0;
                                    }
                                    yg2 yg2Var5 = new yg2(3, uf2Var10, i6);
                                    yg2Var5.d = yg2Var4.d;
                                    yg2Var5.f = yg2Var4.f;
                                    yg2Var5.e = yg2Var4.e;
                                    yg2Var5.g = yg2Var4.g;
                                    arrayList10.add(i22, yg2Var5);
                                    arrayList8.remove(uf2Var10);
                                    i22++;
                                    uf2Var = uf2Var;
                                }
                                size5 = i25 - 1;
                                i24 = i24;
                                z4 = z10;
                            }
                            z4 = z4;
                            i5 = 1;
                            if (z9) {
                                arrayList10.remove(i22);
                                i22--;
                            } else {
                                yg2Var4.a = 1;
                                yg2Var4.c = true;
                                arrayList8.add(uf2Var9);
                            }
                        }
                        i22 += i5;
                        i9 = i5;
                        z3 = z8;
                        i8 = i4;
                        z4 = z4;
                    } else {
                        i4 = i8;
                        i5 = i9;
                    }
                    z4 = z4;
                    arrayList8.add(yg2Var4.b);
                    i22 += i5;
                    i9 = i5;
                    z3 = z8;
                    i8 = i4;
                    z4 = z4;
                }
                z = z3;
                i3 = i8;
                z2 = z4;
            }
            z4 = z2 || ovVar4.g;
            i8 = i3 + 1;
            z3 = z;
        }
    }

    public final uf2 C(int i) {
        fk6 fk6Var = this.c;
        ArrayList arrayList = (ArrayList) fk6Var.x;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            uf2 uf2Var = (uf2) arrayList.get(size);
            if (uf2Var != null && uf2Var.U == i) {
                return uf2Var;
            }
        }
        for (ug2 ug2Var : ((HashMap) fk6Var.y).values()) {
            if (ug2Var != null) {
                uf2 uf2Var2 = ug2Var.c;
                if (uf2Var2.U == i) {
                    return uf2Var2;
                }
            }
        }
        return null;
    }

    public final uf2 D(String str) {
        fk6 fk6Var = this.c;
        ArrayList arrayList = (ArrayList) fk6Var.x;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            uf2 uf2Var = (uf2) arrayList.get(size);
            if (uf2Var != null && str.equals(uf2Var.W)) {
                return uf2Var;
            }
        }
        for (ug2 ug2Var : ((HashMap) fk6Var.y).values()) {
            if (ug2Var != null) {
                uf2 uf2Var2 = ug2Var.c;
                if (str.equals(uf2Var2.W)) {
                    return uf2Var2;
                }
            }
        }
        return null;
    }

    public final void F() {
        for (ib1 ib1Var : e()) {
            if (ib1Var.f) {
                if (L(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Forcing postponed operations");
                }
                ib1Var.f = false;
                ib1Var.e();
            }
        }
    }

    public final ViewGroup H(uf2 uf2Var) {
        ViewGroup viewGroup = uf2Var.d0;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (uf2Var.V <= 0 || !this.x.u()) {
            return null;
        }
        View viewT = this.x.t(uf2Var.V);
        if (viewT instanceof ViewGroup) {
            return (ViewGroup) viewT;
        }
        return null;
    }

    public final eg2 I() {
        uf2 uf2Var = this.y;
        return uf2Var != null ? uf2Var.Q.I() : this.A;
    }

    public final so4 J() {
        uf2 uf2Var = this.y;
        return uf2Var != null ? uf2Var.Q.J() : this.B;
    }

    public final void K(uf2 uf2Var) {
        if (L(2)) {
            Log.v("FragmentManager", "hide: " + uf2Var);
        }
        if (uf2Var.X) {
            return;
        }
        uf2Var.X = true;
        uf2Var.i0 = true ^ uf2Var.i0;
        e0(uf2Var);
    }

    public final boolean N() {
        uf2 uf2Var = this.y;
        if (uf2Var == null) {
            return true;
        }
        return uf2Var.w() && this.y.s().N();
    }

    public final boolean Q() {
        return this.H || this.I;
    }

    public final void R(int i, boolean z) {
        wf2 wf2Var;
        if (this.w == null && i != -1) {
            a66.m("No activity");
            return;
        }
        if (z || i != this.v) {
            this.v = i;
            fk6 fk6Var = this.c;
            HashMap map = (HashMap) fk6Var.y;
            Iterator it = ((ArrayList) fk6Var.x).iterator();
            while (it.hasNext()) {
                ug2 ug2Var = (ug2) map.get(((uf2) it.next()).B);
                if (ug2Var != null) {
                    ug2Var.k();
                }
            }
            for (ug2 ug2Var2 : map.values()) {
                if (ug2Var2 != null) {
                    ug2Var2.k();
                    uf2 uf2Var = ug2Var2.c;
                    if (uf2Var.I && !uf2Var.y()) {
                        fk6Var.K(ug2Var2);
                    }
                }
            }
            g0();
            if (this.G && (wf2Var = this.w) != null && this.v == 7) {
                wf2Var.L.invalidateOptionsMenu();
                this.G = false;
            }
        }
    }

    public final void S() {
        if (this.w == null) {
            return;
        }
        this.H = false;
        this.I = false;
        this.O.g = false;
        for (uf2 uf2Var : this.c.C()) {
            if (uf2Var != null) {
                uf2Var.S.S();
            }
        }
    }

    public final boolean T() {
        return U(-1, 0);
    }

    public final boolean U(int i, int i2) {
        z(false);
        y(true);
        uf2 uf2Var = this.z;
        if (uf2Var != null && i < 0 && uf2Var.p().T()) {
            return true;
        }
        boolean zV = V(this.L, this.M, null, i, i2);
        if (zV) {
            this.b = true;
            try {
                X(this.L, this.M);
                d();
            } catch (Throwable th) {
                d();
                throw th;
            }
        }
        i0();
        if (this.K) {
            this.K = false;
            g0();
        }
        ((HashMap) this.c.y).values().removeAll(Collections.singleton(null));
        return zV;
    }

    public final boolean V(ArrayList arrayList, ArrayList arrayList2, String str, int i, int i2) {
        boolean z = (i2 & 1) != 0;
        int size = -1;
        if (!this.d.isEmpty()) {
            if (str != null || i >= 0) {
                int size2 = this.d.size() - 1;
                while (size2 >= 0) {
                    ov ovVar = (ov) this.d.get(size2);
                    if ((str != null && str.equals(ovVar.i)) || (i >= 0 && i == ovVar.t)) {
                        break;
                    }
                    size2--;
                }
                if (size2 < 0) {
                    size = size2;
                } else if (z) {
                    size = size2;
                    while (size > 0) {
                        ov ovVar2 = (ov) this.d.get(size - 1);
                        if ((str == null || !str.equals(ovVar2.i)) && (i < 0 || i != ovVar2.t)) {
                            break;
                        }
                        size--;
                    }
                } else if (size2 != this.d.size() - 1) {
                    size = size2 + 1;
                }
            } else {
                size = z ? 0 : this.d.size() - 1;
            }
        }
        if (size < 0) {
            return false;
        }
        for (int size3 = this.d.size() - 1; size3 >= size; size3--) {
            arrayList.add((ov) this.d.remove(size3));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    public final void W(uf2 uf2Var) {
        if (L(2)) {
            Log.v("FragmentManager", "remove: " + uf2Var + " nesting=" + uf2Var.P);
        }
        boolean zY = uf2Var.y();
        if (uf2Var.Y && zY) {
            return;
        }
        fk6 fk6Var = this.c;
        synchronized (((ArrayList) fk6Var.x)) {
            ((ArrayList) fk6Var.x).remove(uf2Var);
        }
        uf2Var.H = false;
        if (M(uf2Var)) {
            this.G = true;
        }
        uf2Var.I = true;
        e0(uf2Var);
    }

    public final void X(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            a66.m("Internal error with the back stack records");
            return;
        }
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i < size) {
            if (!((ov) arrayList.get(i)).p) {
                if (i2 != i) {
                    A(arrayList, arrayList2, i2, i);
                }
                i2 = i + 1;
                if (((Boolean) arrayList2.get(i)).booleanValue()) {
                    while (i2 < size && ((Boolean) arrayList2.get(i2)).booleanValue() && !((ov) arrayList.get(i2)).p) {
                        i2++;
                    }
                }
                A(arrayList, arrayList2, i, i2);
                i = i2 - 1;
            }
            i++;
        }
        if (i2 != size) {
            A(arrayList, arrayList2, i2, size);
        }
    }

    public final void Y(Bundle bundle) {
        d74 d74Var;
        int i;
        boolean z;
        int i2;
        ug2 ug2Var;
        Bundle bundle2;
        Bundle bundle3;
        for (String str : bundle.keySet()) {
            if (str.startsWith("result_") && (bundle3 = bundle.getBundle(str)) != null) {
                bundle3.setClassLoader(this.w.I.getClassLoader());
                this.m.put(str.substring(7), bundle3);
            }
        }
        HashMap map = new HashMap();
        for (String str2 : bundle.keySet()) {
            if (str2.startsWith("fragment_") && (bundle2 = bundle.getBundle(str2)) != null) {
                bundle2.setClassLoader(this.w.I.getClassLoader());
                map.put(str2.substring(9), bundle2);
            }
        }
        fk6 fk6Var = this.c;
        HashMap map2 = (HashMap) fk6Var.z;
        HashMap map3 = (HashMap) fk6Var.y;
        map2.clear();
        map2.putAll(map);
        mg2 mg2Var = (mg2) bundle.getParcelable("state");
        if (mg2Var == null) {
            return;
        }
        map3.clear();
        Iterator it = mg2Var.x.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            d74Var = this.o;
            i = 2;
            if (!zHasNext) {
                break;
            }
            Bundle bundleT = fk6Var.T((String) it.next(), null);
            if (bundleT != null) {
                uf2 uf2Var = (uf2) this.O.b.get(((tg2) bundleT.getParcelable("state")).y);
                if (uf2Var != null) {
                    if (L(2)) {
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + uf2Var);
                    }
                    ug2Var = new ug2(d74Var, fk6Var, uf2Var, bundleT);
                } else {
                    ug2Var = new ug2(this.o, this.c, this.w.I.getClassLoader(), I(), bundleT);
                }
                uf2 uf2Var2 = ug2Var.c;
                uf2Var2.y = bundleT;
                uf2Var2.Q = this;
                if (L(2)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + uf2Var2.B + "): " + uf2Var2);
                }
                ug2Var.m(this.w.I.getClassLoader());
                fk6Var.I(ug2Var);
                ug2Var.e = this.v;
            }
        }
        og2 og2Var = this.O;
        og2Var.getClass();
        Iterator it2 = new ArrayList(og2Var.b.values()).iterator();
        while (true) {
            z = true;
            if (!it2.hasNext()) {
                break;
            }
            uf2 uf2Var3 = (uf2) it2.next();
            if (map3.get(uf2Var3.B) == null) {
                if (L(2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + uf2Var3 + " that was not found in the set of active Fragments " + mg2Var.x);
                }
                this.O.f(uf2Var3);
                uf2Var3.Q = this;
                ug2 ug2Var2 = new ug2(d74Var, fk6Var, uf2Var3);
                ug2Var2.e = 1;
                ug2Var2.k();
                uf2Var3.I = true;
                ug2Var2.k();
            }
        }
        ArrayList<String> arrayList = mg2Var.y;
        ((ArrayList) fk6Var.x).clear();
        if (arrayList != null) {
            for (String str3 : arrayList) {
                uf2 uf2VarX = fk6Var.x(str3);
                if (uf2VarX == null) {
                    a66.m(dr0.j("No instantiated fragment for (", str3, ")"));
                    return;
                }
                if (L(2)) {
                    Log.v("FragmentManager", "restoreSaveState: added (" + str3 + "): " + uf2VarX);
                }
                fk6Var.o(uf2VarX);
            }
        }
        if (mg2Var.z != null) {
            this.d = new ArrayList(mg2Var.z.length);
            int i3 = 0;
            while (true) {
                pv[] pvVarArr = mg2Var.z;
                if (i3 >= pvVarArr.length) {
                    break;
                }
                pv pvVar = pvVarArr[i3];
                ArrayList arrayList2 = pvVar.y;
                ov ovVar = new ov(this);
                int[] iArr = pvVar.x;
                int i4 = 0;
                int i5 = 0;
                while (i4 < iArr.length) {
                    yg2 yg2Var = new yg2();
                    int i6 = i4 + 1;
                    int i7 = i;
                    yg2Var.a = iArr[i4];
                    if (L(i7)) {
                        Log.v("FragmentManager", "Instantiate " + ovVar + " op #" + i5 + " base fragment #" + iArr[i6]);
                    }
                    yg2Var.h = vq3.values()[pvVar.z[i5]];
                    yg2Var.i = vq3.values()[pvVar.A[i5]];
                    int i8 = i4 + 2;
                    yg2Var.c = iArr[i6] != 0 ? z : false;
                    int i9 = iArr[i8];
                    yg2Var.d = i9;
                    int i10 = iArr[i4 + 3];
                    yg2Var.e = i10;
                    int i11 = i4 + 5;
                    int i12 = iArr[i4 + 4];
                    yg2Var.f = i12;
                    i4 += 6;
                    int[] iArr2 = iArr;
                    int i13 = iArr2[i11];
                    yg2Var.g = i13;
                    ovVar.b = i9;
                    ovVar.c = i10;
                    ovVar.d = i12;
                    ovVar.e = i13;
                    ovVar.b(yg2Var);
                    i5++;
                    i = i7;
                    iArr = iArr2;
                    z = true;
                }
                int i14 = i;
                ovVar.f = pvVar.B;
                ovVar.i = pvVar.C;
                ovVar.g = true;
                ovVar.j = pvVar.E;
                ovVar.k = pvVar.F;
                ovVar.l = pvVar.G;
                ovVar.m = pvVar.H;
                ovVar.n = pvVar.I;
                ovVar.o = pvVar.J;
                ovVar.p = pvVar.K;
                ovVar.t = pvVar.D;
                for (int i15 = 0; i15 < arrayList2.size(); i15++) {
                    String str4 = (String) arrayList2.get(i15);
                    if (str4 != null) {
                        ((yg2) ovVar.a.get(i15)).b = fk6Var.x(str4);
                    }
                }
                ovVar.c(1);
                if (L(i14)) {
                    StringBuilder sbL = d37.l("restoreAllState: back stack #", i3, " (index ");
                    sbL.append(ovVar.t);
                    sbL.append("): ");
                    sbL.append(ovVar);
                    Log.v("FragmentManager", sbL.toString());
                    PrintWriter printWriter = new PrintWriter(new jx3());
                    ovVar.i("  ", printWriter, false);
                    printWriter.close();
                }
                this.d.add(ovVar);
                i3++;
                i = i14;
                z = true;
            }
            i2 = 0;
        } else {
            i2 = 0;
            this.d = new ArrayList();
        }
        this.k.set(mg2Var.A);
        String str5 = mg2Var.B;
        if (str5 != null) {
            uf2 uf2VarX2 = fk6Var.x(str5);
            this.z = uf2VarX2;
            r(uf2VarX2);
        }
        ArrayList arrayList3 = mg2Var.C;
        if (arrayList3 != null) {
            for (int i16 = i2; i16 < arrayList3.size(); i16++) {
                this.l.put((String) arrayList3.get(i16), (qv) mg2Var.D.get(i16));
            }
        }
        this.F = new ArrayDeque(mg2Var.E);
    }

    public final Bundle Z() {
        int i;
        ArrayList arrayList;
        pv[] pvVarArr;
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        F();
        w();
        z(true);
        this.H = true;
        this.O.g = true;
        fk6 fk6Var = this.c;
        fk6Var.getClass();
        HashMap map = (HashMap) fk6Var.y;
        ArrayList arrayList2 = new ArrayList(map.size());
        Iterator it = map.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            ug2 ug2Var = (ug2) it.next();
            if (ug2Var != null) {
                uf2 uf2Var = ug2Var.c;
                String str = uf2Var.B;
                Bundle bundle3 = new Bundle();
                uf2 uf2Var2 = ug2Var.c;
                if (uf2Var2.x == -1 && (bundle = uf2Var2.y) != null) {
                    bundle3.putAll(bundle);
                }
                bundle3.putParcelable("state", new tg2(uf2Var2));
                if (uf2Var2.x > 0) {
                    Bundle bundle4 = new Bundle();
                    uf2Var2.O(bundle4);
                    if (!bundle4.isEmpty()) {
                        bundle3.putBundle("savedInstanceState", bundle4);
                    }
                    ug2Var.a.K(uf2Var2, bundle4, false);
                    Bundle bundle5 = new Bundle();
                    uf2Var2.p0.U0(bundle5);
                    if (!bundle5.isEmpty()) {
                        bundle3.putBundle("registryState", bundle5);
                    }
                    Bundle bundleZ = uf2Var2.S.Z();
                    if (!bundleZ.isEmpty()) {
                        bundle3.putBundle("childFragmentManager", bundleZ);
                    }
                    if (uf2Var2.e0 != null) {
                        ug2Var.o();
                    }
                    SparseArray<? extends Parcelable> sparseArray = uf2Var2.z;
                    if (sparseArray != null) {
                        bundle3.putSparseParcelableArray("viewState", sparseArray);
                    }
                    Bundle bundle6 = uf2Var2.A;
                    if (bundle6 != null) {
                        bundle3.putBundle("viewRegistryState", bundle6);
                    }
                }
                Bundle bundle7 = uf2Var2.C;
                if (bundle7 != null) {
                    bundle3.putBundle("arguments", bundle7);
                }
                fk6Var.T(str, bundle3);
                arrayList2.add(uf2Var.B);
                if (L(2)) {
                    Log.v("FragmentManager", "Saved state of " + uf2Var + ": " + uf2Var.y);
                }
            }
        }
        HashMap map2 = (HashMap) this.c.z;
        if (!map2.isEmpty()) {
            fk6 fk6Var2 = this.c;
            synchronized (((ArrayList) fk6Var2.x)) {
                try {
                    if (((ArrayList) fk6Var2.x).isEmpty()) {
                        arrayList = null;
                    } else {
                        arrayList = new ArrayList(((ArrayList) fk6Var2.x).size());
                        for (uf2 uf2Var3 : (ArrayList) fk6Var2.x) {
                            arrayList.add(uf2Var3.B);
                            if (L(2)) {
                                Log.v("FragmentManager", "saveAllState: adding fragment (" + uf2Var3.B + "): " + uf2Var3);
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            int size = this.d.size();
            if (size > 0) {
                pvVarArr = new pv[size];
                for (i = 0; i < size; i++) {
                    pvVarArr[i] = new pv((ov) this.d.get(i));
                    if (L(2)) {
                        StringBuilder sbL = d37.l("saveAllState: adding back stack #", i, ": ");
                        sbL.append(this.d.get(i));
                        Log.v("FragmentManager", sbL.toString());
                    }
                }
            } else {
                pvVarArr = null;
            }
            mg2 mg2Var = new mg2();
            mg2Var.B = null;
            ArrayList arrayList3 = new ArrayList();
            mg2Var.C = arrayList3;
            ArrayList arrayList4 = new ArrayList();
            mg2Var.D = arrayList4;
            mg2Var.x = arrayList2;
            mg2Var.y = arrayList;
            mg2Var.z = pvVarArr;
            mg2Var.A = this.k.get();
            uf2 uf2Var4 = this.z;
            if (uf2Var4 != null) {
                mg2Var.B = uf2Var4.B;
            }
            arrayList3.addAll(this.l.keySet());
            arrayList4.addAll(this.l.values());
            mg2Var.E = new ArrayList(this.F);
            bundle2.putParcelable("state", mg2Var);
            for (String str2 : this.m.keySet()) {
                bundle2.putBundle(dr0.i("result_", str2), (Bundle) this.m.get(str2));
            }
            for (String str3 : map2.keySet()) {
                bundle2.putBundle(dr0.i("fragment_", str3), (Bundle) map2.get(str3));
            }
        } else if (L(2)) {
            Log.v("FragmentManager", "saveAllState: no fragments!");
            return bundle2;
        }
        return bundle2;
    }

    public final ug2 a(uf2 uf2Var) {
        String str = uf2Var.k0;
        if (str != null) {
            wg2.c(uf2Var, str);
        }
        if (L(2)) {
            Log.v("FragmentManager", "add: " + uf2Var);
        }
        ug2 ug2VarG = g(uf2Var);
        uf2Var.Q = this;
        fk6 fk6Var = this.c;
        fk6Var.I(ug2VarG);
        if (!uf2Var.Y) {
            fk6Var.o(uf2Var);
            uf2Var.I = false;
            if (uf2Var.e0 == null) {
                uf2Var.i0 = false;
            }
            if (M(uf2Var)) {
                this.G = true;
            }
        }
        return ug2VarG;
    }

    public final void a0() {
        synchronized (this.a) {
            try {
                if (this.a.size() == 1) {
                    this.w.J.removeCallbacks(this.P);
                    this.w.J.post(this.P);
                    i0();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(wf2 wf2Var, ek8 ek8Var, uf2 uf2Var) {
        if (this.w != null) {
            a66.m("Already attached");
            return;
        }
        this.w = wf2Var;
        this.x = ek8Var;
        this.y = uf2Var;
        CopyOnWriteArrayList copyOnWriteArrayList = this.p;
        if (uf2Var != null) {
            copyOnWriteArrayList.add(new fg2(uf2Var));
        } else if (wf2Var != null) {
            copyOnWriteArrayList.add(wf2Var);
        }
        if (this.y != null) {
            i0();
        }
        if (wf2Var != null) {
            tw4 tw4VarA = wf2Var.L.a();
            this.g = tw4VarA;
            tw4VarA.a(uf2Var != null ? uf2Var : wf2Var, this.j);
        }
        if (uf2Var != null) {
            og2 og2Var = uf2Var.Q.O;
            HashMap map = og2Var.c;
            og2 og2Var2 = (og2) map.get(uf2Var.B);
            if (og2Var2 == null) {
                og2Var2 = new og2(og2Var.e);
                map.put(uf2Var.B, og2Var2);
            }
            this.O = og2Var2;
        } else if (wf2Var != null) {
            yx7 yx7VarE = wf2Var.L.e();
            bx0 bx0Var = bx0.b;
            bx0Var.getClass();
            fk6 fk6Var = new fk6(yx7VarE, og2.h, bx0Var);
            nh3 nh3VarB = iz5.a.b(og2.class);
            String strE = nh3VarB.e();
            if (strE == null) {
                p70.s("Local and anonymous classes can not be ViewModels");
                return;
            }
            this.O = (og2) fk6Var.E(nh3VarB, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strE));
        } else {
            this.O = new og2(false);
        }
        this.O.g = Q();
        this.c.A = this.O;
        wf2 wf2Var2 = this.w;
        if (wf2Var2 != null && uf2Var == null) {
            d74 d74VarH = wf2Var2.h();
            d74VarH.Z("android:support:fragments", new cg2(0, this));
            Bundle bundleX = d74VarH.x("android:support:fragments");
            if (bundleX != null) {
                Y(bundleX);
            }
        }
        wf2 wf2Var3 = this.w;
        if (wf2Var3 != null) {
            sn0 sn0Var = ((un0) wf2Var3.L).F;
            String strConcat = "FragmentManager:".concat(uf2Var != null ? bv0.j(new StringBuilder(), uf2Var.B, ":") : "");
            this.C = sn0Var.c(strConcat.concat("StartActivityForResult"), new k7(3), new pm4(15, this));
            this.D = sn0Var.c(strConcat.concat("StartIntentSenderForResult"), new k7(5), new rr5(17, this));
            this.E = sn0Var.c(strConcat.concat("RequestPermissions"), new k7(2), new jm4(16, this));
        }
        wf2 wf2Var4 = this.w;
        if (wf2Var4 != null) {
            xf2 xf2Var = wf2Var4.L;
            bg2 bg2Var = this.q;
            bg2Var.getClass();
            ((un0) xf2Var).G.add(bg2Var);
        }
        wf2 wf2Var5 = this.w;
        if (wf2Var5 != null) {
            xf2 xf2Var2 = wf2Var5.L;
            bg2 bg2Var2 = this.r;
            bg2Var2.getClass();
            ((un0) xf2Var2).H.add(bg2Var2);
        }
        wf2 wf2Var6 = this.w;
        if (wf2Var6 != null) {
            xf2 xf2Var3 = wf2Var6.L;
            bg2 bg2Var3 = this.s;
            bg2Var3.getClass();
            ((un0) xf2Var3).J.add(bg2Var3);
        }
        wf2 wf2Var7 = this.w;
        if (wf2Var7 != null) {
            xf2 xf2Var4 = wf2Var7.L;
            bg2 bg2Var4 = this.t;
            bg2Var4.getClass();
            ((un0) xf2Var4).K.add(bg2Var4);
        }
        wf2 wf2Var8 = this.w;
        if (wf2Var8 == null || uf2Var != null) {
            return;
        }
        xf2 xf2Var5 = wf2Var8.L;
        dg2 dg2Var = this.u;
        dg2Var.getClass();
        t58 t58Var = ((un0) xf2Var5).z;
        ((CopyOnWriteArrayList) t58Var.z).add(dg2Var);
        ((Runnable) t58Var.y).run();
    }

    public final void b0(uf2 uf2Var, boolean z) {
        ViewGroup viewGroupH = H(uf2Var);
        if (viewGroupH == null || !(viewGroupH instanceof FragmentContainerView)) {
            return;
        }
        ((FragmentContainerView) viewGroupH).setDrawDisappearingViewsLast(!z);
    }

    public final void c(uf2 uf2Var) {
        if (L(2)) {
            Log.v("FragmentManager", "attach: " + uf2Var);
        }
        if (uf2Var.Y) {
            uf2Var.Y = false;
            if (uf2Var.H) {
                return;
            }
            this.c.o(uf2Var);
            if (L(2)) {
                Log.v("FragmentManager", "add from attach: " + uf2Var);
            }
            if (M(uf2Var)) {
                this.G = true;
            }
        }
    }

    public final void c0(uf2 uf2Var, vq3 vq3Var) {
        if (uf2Var == this.c.x(uf2Var.B) && (uf2Var.R == null || uf2Var.Q == this)) {
            uf2Var.l0 = vq3Var;
        } else {
            of7.k(uf2Var, " is not an active fragment of FragmentManager ", this, "Fragment ");
        }
    }

    public final void d() {
        this.b = false;
        this.M.clear();
        this.L.clear();
    }

    public final void d0(uf2 uf2Var) {
        if (uf2Var != null) {
            if (uf2Var != this.c.x(uf2Var.B) || (uf2Var.R != null && uf2Var.Q != this)) {
                of7.k(uf2Var, " is not an active fragment of FragmentManager ", this, "Fragment ");
                return;
            }
        }
        uf2 uf2Var2 = this.z;
        this.z = uf2Var;
        r(uf2Var2);
        r(this.z);
    }

    public final HashSet e() {
        ib1 ib1Var;
        HashSet hashSet = new HashSet();
        Iterator it = this.c.A().iterator();
        while (it.hasNext()) {
            ViewGroup viewGroup = ((ug2) it.next()).c.d0;
            if (viewGroup != null) {
                J().getClass();
                Object tag = viewGroup.getTag(R.id.special_effects_controller_view_tag);
                if (tag instanceof ib1) {
                    ib1Var = (ib1) tag;
                } else {
                    ib1Var = new ib1(viewGroup);
                    viewGroup.setTag(R.id.special_effects_controller_view_tag, ib1Var);
                }
                hashSet.add(ib1Var);
            }
        }
        return hashSet;
    }

    public final void e0(uf2 uf2Var) {
        ViewGroup viewGroupH = H(uf2Var);
        if (viewGroupH != null) {
            sf2 sf2Var = uf2Var.h0;
            if ((sf2Var == null ? 0 : sf2Var.e) + (sf2Var == null ? 0 : sf2Var.d) + (sf2Var == null ? 0 : sf2Var.c) + (sf2Var == null ? 0 : sf2Var.b) > 0) {
                if (viewGroupH.getTag(R.id.visible_removing_fragment_view_tag) == null) {
                    viewGroupH.setTag(R.id.visible_removing_fragment_view_tag, uf2Var);
                }
                uf2 uf2Var2 = (uf2) viewGroupH.getTag(R.id.visible_removing_fragment_view_tag);
                sf2 sf2Var2 = uf2Var.h0;
                boolean z = sf2Var2 != null ? sf2Var2.a : false;
                if (uf2Var2.h0 == null) {
                    return;
                }
                uf2Var2.n().a = z;
            }
        }
    }

    public final HashSet f(ArrayList arrayList, int i, int i2) {
        ViewGroup viewGroup;
        HashSet hashSet = new HashSet();
        while (i < i2) {
            Iterator it = ((ov) arrayList.get(i)).a.iterator();
            while (it.hasNext()) {
                uf2 uf2Var = ((yg2) it.next()).b;
                if (uf2Var != null && (viewGroup = uf2Var.d0) != null) {
                    hashSet.add(ib1.i(viewGroup, this));
                }
            }
            i++;
        }
        return hashSet;
    }

    public final ug2 g(uf2 uf2Var) {
        String str = uf2Var.B;
        fk6 fk6Var = this.c;
        ug2 ug2Var = (ug2) ((HashMap) fk6Var.y).get(str);
        if (ug2Var != null) {
            return ug2Var;
        }
        ug2 ug2Var2 = new ug2(this.o, fk6Var, uf2Var);
        ug2Var2.m(this.w.I.getClassLoader());
        ug2Var2.e = this.v;
        return ug2Var2;
    }

    public final void g0() {
        for (ug2 ug2Var : this.c.A()) {
            uf2 uf2Var = ug2Var.c;
            if (uf2Var.f0) {
                if (this.b) {
                    this.K = true;
                } else {
                    uf2Var.f0 = false;
                    ug2Var.k();
                }
            }
        }
    }

    public final void h(uf2 uf2Var) {
        if (L(2)) {
            Log.v("FragmentManager", "detach: " + uf2Var);
        }
        if (uf2Var.Y) {
            return;
        }
        uf2Var.Y = true;
        if (uf2Var.H) {
            if (L(2)) {
                Log.v("FragmentManager", "remove from detach: " + uf2Var);
            }
            fk6 fk6Var = this.c;
            synchronized (((ArrayList) fk6Var.x)) {
                ((ArrayList) fk6Var.x).remove(uf2Var);
            }
            uf2Var.H = false;
            if (M(uf2Var)) {
                this.G = true;
            }
            e0(uf2Var);
        }
    }

    public final void h0(IllegalStateException illegalStateException) {
        Log.e("FragmentManager", illegalStateException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new jx3());
        wf2 wf2Var = this.w;
        if (wf2Var == null) {
            try {
                v("  ", null, printWriter, new String[0]);
                throw illegalStateException;
            } catch (Exception e) {
                Log.e("FragmentManager", "Failed dumping state", e);
                throw illegalStateException;
            }
        }
        try {
            wf2Var.L.dump("  ", null, printWriter, new String[0]);
            throw illegalStateException;
        } catch (Exception e2) {
            Log.e("FragmentManager", "Failed dumping state", e2);
            throw illegalStateException;
        }
    }

    public final void i(boolean z, Configuration configuration) {
        if (z && this.w != null) {
            h0(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
            throw null;
        }
        for (uf2 uf2Var : this.c.C()) {
            if (uf2Var != null) {
                uf2Var.onConfigurationChanged(configuration);
                if (z) {
                    uf2Var.S.i(true, configuration);
                }
            }
        }
    }

    public final void i0() {
        synchronized (this.a) {
            try {
                if (!this.a.isEmpty()) {
                    this.j.g(true);
                    if (L(3)) {
                        Log.d("FragmentManager", "FragmentManager " + this + " enabling OnBackPressedCallback, caused by non-empty pending actions");
                    }
                    return;
                }
                boolean z = this.d.size() + (this.h != null ? 1 : 0) > 0 && P(this.y);
                if (L(3)) {
                    Log.d("FragmentManager", "OnBackPressedCallback for FragmentManager " + this + " enabled state is " + z);
                }
                this.j.g(z);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean j() {
        if (this.v >= 1) {
            for (uf2 uf2Var : this.c.C()) {
                if (uf2Var != null) {
                    if (!uf2Var.X ? uf2Var.S.j() : false) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean k(Menu menu, MenuInflater menuInflater) {
        boolean zK;
        boolean z;
        if (this.v < 1) {
            return false;
        }
        ArrayList arrayList = null;
        boolean z2 = false;
        for (uf2 uf2Var : this.c.C()) {
            if (uf2Var != null && O(uf2Var)) {
                if (uf2Var.X) {
                    zK = false;
                } else {
                    if (uf2Var.a0 && uf2Var.b0) {
                        uf2Var.E(menu, menuInflater);
                        z = true;
                    } else {
                        z = false;
                    }
                    zK = z | uf2Var.S.k(menu, menuInflater);
                }
                if (zK) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(uf2Var);
                    z2 = true;
                }
            }
        }
        if (this.e != null) {
            for (int i = 0; i < this.e.size(); i++) {
                uf2 uf2Var2 = (uf2) this.e.get(i);
                if (arrayList == null || !arrayList.contains(uf2Var2)) {
                    uf2Var2.getClass();
                }
            }
        }
        this.e = arrayList;
        return z2;
    }

    public final void l() {
        boolean zIsChangingConfigurations = true;
        this.J = true;
        z(true);
        w();
        wf2 wf2Var = this.w;
        fk6 fk6Var = this.c;
        if (wf2Var != null) {
            zIsChangingConfigurations = ((og2) fk6Var.A).f;
        } else {
            xf2 xf2Var = wf2Var.I;
            if (xf2Var != null) {
                zIsChangingConfigurations = true ^ xf2Var.isChangingConfigurations();
            }
        }
        if (zIsChangingConfigurations) {
            Iterator it = this.l.values().iterator();
            while (it.hasNext()) {
                Iterator it2 = ((qv) it.next()).x.iterator();
                while (it2.hasNext()) {
                    ((og2) fk6Var.A).d((String) it2.next(), false);
                }
            }
        }
        u(-1);
        wf2 wf2Var2 = this.w;
        if (wf2Var2 != null) {
            xf2 xf2Var2 = wf2Var2.L;
            bg2 bg2Var = this.r;
            bg2Var.getClass();
            ((un0) xf2Var2).H.remove(bg2Var);
        }
        wf2 wf2Var3 = this.w;
        if (wf2Var3 != null) {
            xf2 xf2Var3 = wf2Var3.L;
            bg2 bg2Var2 = this.q;
            bg2Var2.getClass();
            ((un0) xf2Var3).G.remove(bg2Var2);
        }
        wf2 wf2Var4 = this.w;
        if (wf2Var4 != null) {
            xf2 xf2Var4 = wf2Var4.L;
            bg2 bg2Var3 = this.s;
            bg2Var3.getClass();
            ((un0) xf2Var4).J.remove(bg2Var3);
        }
        wf2 wf2Var5 = this.w;
        if (wf2Var5 != null) {
            xf2 xf2Var5 = wf2Var5.L;
            bg2 bg2Var4 = this.t;
            bg2Var4.getClass();
            ((un0) xf2Var5).K.remove(bg2Var4);
        }
        wf2 wf2Var6 = this.w;
        if (wf2Var6 != null && this.y == null) {
            xf2 xf2Var6 = wf2Var6.L;
            dg2 dg2Var = this.u;
            dg2Var.getClass();
            t58 t58Var = ((un0) xf2Var6).z;
            ((CopyOnWriteArrayList) t58Var.z).remove(dg2Var);
            if (((HashMap) t58Var.A).remove(dg2Var) == null) {
                ((Runnable) t58Var.y).run();
            } else {
                q80.b();
            }
        }
        this.w = null;
        this.x = null;
        this.y = null;
        if (this.g != null) {
            this.j.f();
            this.g = null;
        }
        x7 x7Var = this.C;
        if (x7Var != null) {
            x7Var.b();
            this.D.b();
            this.E.b();
        }
    }

    public final void m(boolean z) {
        if (z && this.w != null) {
            h0(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
            throw null;
        }
        for (uf2 uf2Var : this.c.C()) {
            if (uf2Var != null) {
                uf2Var.c0 = true;
                if (z) {
                    uf2Var.S.m(true);
                }
            }
        }
    }

    public final void n(boolean z) {
        if (z && this.w != null) {
            h0(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
            throw null;
        }
        for (uf2 uf2Var : this.c.C()) {
            if (uf2Var != null && z) {
                uf2Var.S.n(true);
            }
        }
    }

    public final void o() {
        for (uf2 uf2Var : this.c.B()) {
            if (uf2Var != null) {
                uf2Var.x();
                uf2Var.S.o();
            }
        }
    }

    public final boolean p() {
        if (this.v >= 1) {
            for (uf2 uf2Var : this.c.C()) {
                if (uf2Var != null) {
                    if (!uf2Var.X ? uf2Var.S.p() : false) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void q() {
        if (this.v < 1) {
            return;
        }
        for (uf2 uf2Var : this.c.C()) {
            if (uf2Var != null && !uf2Var.X) {
                uf2Var.S.q();
            }
        }
    }

    public final void r(uf2 uf2Var) {
        if (uf2Var != null) {
            if (uf2Var != this.c.x(uf2Var.B)) {
                return;
            }
            uf2Var.Q.getClass();
            boolean zP = P(uf2Var);
            Boolean bool = uf2Var.G;
            if (bool == null || bool.booleanValue() != zP) {
                uf2Var.G = Boolean.valueOf(zP);
                lg2 lg2Var = uf2Var.S;
                lg2Var.i0();
                lg2Var.r(lg2Var.z);
            }
        }
    }

    public final void s(boolean z, boolean z2) {
        if (z2 && this.w != null) {
            h0(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
            throw null;
        }
        for (uf2 uf2Var : this.c.C()) {
            if (uf2Var != null) {
                uf2Var.L(z);
                if (z2) {
                    uf2Var.S.s(z, true);
                }
            }
        }
    }

    public final boolean t(Menu menu) {
        boolean zT;
        boolean z;
        if (this.v < 1) {
            return false;
        }
        boolean z2 = false;
        for (uf2 uf2Var : this.c.C()) {
            if (uf2Var != null && O(uf2Var)) {
                if (uf2Var.X) {
                    zT = false;
                } else {
                    if (uf2Var.a0 && uf2Var.b0) {
                        uf2Var.M(menu);
                        z = true;
                    } else {
                        z = false;
                    }
                    zT = uf2Var.S.t(menu) | z;
                }
                if (zT) {
                    z2 = true;
                }
            }
        }
        return z2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        uf2 uf2Var = this.y;
        if (uf2Var != null) {
            sb.append(uf2Var.getClass().getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(this.y)));
            sb.append("}");
        } else {
            wf2 wf2Var = this.w;
            if (wf2Var != null) {
                sb.append(wf2Var.getClass().getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(this.w)));
                sb.append("}");
            } else {
                sb.append("null");
            }
        }
        sb.append("}}");
        return sb.toString();
    }

    public final void u(int i) {
        try {
            this.b = true;
            for (ug2 ug2Var : ((HashMap) this.c.y).values()) {
                if (ug2Var != null) {
                    ug2Var.e = i;
                }
            }
            R(i, false);
            Iterator it = e().iterator();
            while (it.hasNext()) {
                ((ib1) it.next()).h();
            }
            this.b = false;
            z(true);
        } catch (Throwable th) {
            this.b = false;
            throw th;
        }
    }

    public final void v(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        String strT = dr0.t(str, "    ");
        fk6 fk6Var = this.c;
        ArrayList arrayList = (ArrayList) fk6Var.x;
        String strT2 = dr0.t(str, "    ");
        HashMap map = (HashMap) fk6Var.y;
        if (!map.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (ug2 ug2Var : map.values()) {
                printWriter.print(str);
                if (ug2Var != null) {
                    uf2 uf2Var = ug2Var.c;
                    printWriter.println(uf2Var);
                    uf2Var.m(strT2, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        int size2 = arrayList.size();
        if (size2 > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i = 0; i < size2; i++) {
                uf2 uf2Var2 = (uf2) arrayList.get(i);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.println(uf2Var2.toString());
            }
        }
        ArrayList arrayList2 = this.e;
        if (arrayList2 != null && (size = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i2 = 0; i2 < size; i2++) {
                uf2 uf2Var3 = (uf2) this.e.get(i2);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i2);
                printWriter.print(": ");
                printWriter.println(uf2Var3.toString());
            }
        }
        int size3 = this.d.size();
        if (size3 > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i3 = 0; i3 < size3; i3++) {
                ov ovVar = (ov) this.d.get(i3);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i3);
                printWriter.print(": ");
                printWriter.println(ovVar.toString());
                ovVar.i(strT, printWriter, true);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.k.get());
        synchronized (this.a) {
            try {
                int size4 = this.a.size();
                if (size4 > 0) {
                    printWriter.print(str);
                    printWriter.println("Pending Actions:");
                    for (int i4 = 0; i4 < size4; i4++) {
                        Object obj = (hg2) this.a.get(i4);
                        printWriter.print(str);
                        printWriter.print("  #");
                        printWriter.print(i4);
                        printWriter.print(": ");
                        printWriter.println(obj);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.w);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.x);
        if (this.y != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.y);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.v);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.H);
        printWriter.print(" mStopped=");
        printWriter.print(this.I);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.J);
        if (this.G) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.G);
        }
    }

    public final void w() {
        Iterator it = e().iterator();
        while (it.hasNext()) {
            ((ib1) it.next()).h();
        }
    }

    public final void x(hg2 hg2Var, boolean z) {
        if (!z) {
            if (this.w == null) {
                if (this.J) {
                    a66.m("FragmentManager has been destroyed");
                    return;
                } else {
                    a66.m("FragmentManager has not been attached to a host.");
                    return;
                }
            }
            if (Q()) {
                a66.m("Can not perform this action after onSaveInstanceState");
                return;
            }
        }
        synchronized (this.a) {
            try {
                if (this.w == null) {
                    if (!z) {
                        throw new IllegalStateException("Activity has been destroyed");
                    }
                } else {
                    this.a.add(hg2Var);
                    a0();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void y(boolean z) {
        if (this.b) {
            a66.m("FragmentManager is already executing transactions");
            return;
        }
        if (this.w == null) {
            if (this.J) {
                a66.m("FragmentManager has been destroyed");
                return;
            } else {
                a66.m("FragmentManager has not been attached to a host.");
                return;
            }
        }
        if (Looper.myLooper() != this.w.J.getLooper()) {
            a66.m("Must be called from main thread of fragment host");
            return;
        }
        if (!z && Q()) {
            a66.m("Can not perform this action after onSaveInstanceState");
        } else if (this.L == null) {
            this.L = new ArrayList();
            this.M = new ArrayList();
        }
    }

    public final boolean z(boolean z) {
        boolean zA;
        ArrayList arrayList;
        ov ovVar;
        y(z);
        if (!this.i && (ovVar = this.h) != null) {
            ovVar.s = false;
            ovVar.d();
            if (L(3)) {
                Log.d("FragmentManager", "Reversing mTransitioningOp " + this.h + " as part of execPendingActions for actions " + this.a);
            }
            this.h.e(false, false);
            this.a.add(0, this.h);
            Iterator it = this.h.a.iterator();
            while (it.hasNext()) {
                uf2 uf2Var = ((yg2) it.next()).b;
                if (uf2Var != null) {
                    uf2Var.J = false;
                }
            }
            this.h = null;
        }
        boolean z2 = false;
        while (true) {
            ArrayList arrayList2 = this.L;
            ArrayList arrayList3 = this.M;
            synchronized (this.a) {
                if (this.a.isEmpty()) {
                    zA = false;
                } else {
                    try {
                        int size = this.a.size();
                        int i = 0;
                        zA = false;
                        while (true) {
                            arrayList = this.a;
                            if (i >= size) {
                                break;
                            }
                            zA |= ((hg2) arrayList.get(i)).a(arrayList2, arrayList3);
                            i++;
                            throw th;
                        }
                        arrayList.clear();
                        this.w.J.removeCallbacks(this.P);
                    } catch (Throwable th) {
                        this.a.clear();
                        this.w.J.removeCallbacks(this.P);
                        throw th;
                    }
                }
            }
            if (!zA) {
                break;
            }
            z2 = true;
            this.b = true;
            try {
                X(this.L, this.M);
                d();
            } catch (Throwable th2) {
                d();
                throw th2;
            }
        }
        i0();
        if (this.K) {
            this.K = false;
            g0();
        }
        ((HashMap) this.c.y).values().removeAll(Collections.singleton(null));
        return z2;
    }
}
