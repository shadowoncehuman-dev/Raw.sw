package defpackage;

import android.util.Log;
import com.swmansion.rnscreens.gamma.tabs.screen.TabsScreenFragment;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ov implements hg2 {
    public final ArrayList a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public boolean g;
    public boolean h;
    public String i;
    public int j;
    public CharSequence k;
    public int l;
    public CharSequence m;
    public ArrayList n;
    public ArrayList o;
    public boolean p;
    public ArrayList q;
    public final kg2 r;
    public boolean s;
    public int t;

    public ov(kg2 kg2Var) {
        kg2Var.I();
        wf2 wf2Var = kg2Var.w;
        if (wf2Var != null) {
            wf2Var.I.getClassLoader();
        }
        this.a = new ArrayList();
        this.h = true;
        this.p = false;
        this.t = -1;
        this.r = kg2Var;
    }

    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        if (kg2.L(2)) {
            Log.v("FragmentManager", "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.g) {
            return true;
        }
        this.r.d.add(this);
        return true;
    }

    public final void b(yg2 yg2Var) {
        this.a.add(yg2Var);
        yg2Var.d = this.b;
        yg2Var.e = this.c;
        yg2Var.f = this.d;
        yg2Var.g = this.e;
    }

    public final void c(int i) {
        if (this.g) {
            if (kg2.L(2)) {
                Log.v("FragmentManager", "Bump nesting in " + this + " by " + i);
            }
            ArrayList arrayList = this.a;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                yg2 yg2Var = (yg2) arrayList.get(i2);
                uf2 uf2Var = yg2Var.b;
                if (uf2Var != null) {
                    uf2Var.P += i;
                    if (kg2.L(2)) {
                        Log.v("FragmentManager", "Bump nesting of " + yg2Var.b + " to " + yg2Var.b.P);
                    }
                }
            }
        }
    }

    public final void d() {
        ArrayList arrayList = this.a;
        int size = arrayList.size() - 1;
        while (size >= 0) {
            yg2 yg2Var = (yg2) arrayList.get(size);
            if (yg2Var.c) {
                if (yg2Var.a == 8) {
                    yg2Var.c = false;
                    arrayList.remove(size - 1);
                    size--;
                } else {
                    int i = yg2Var.b.V;
                    yg2Var.a = 2;
                    yg2Var.c = false;
                    for (int i2 = size - 1; i2 >= 0; i2--) {
                        yg2 yg2Var2 = (yg2) arrayList.get(i2);
                        if (yg2Var2.c && yg2Var2.b.V == i) {
                            arrayList.remove(i2);
                            size--;
                        }
                    }
                }
            }
            size--;
        }
    }

    public final int e(boolean z, boolean z2) {
        if (this.s) {
            a66.m("commit already called");
            return 0;
        }
        if (kg2.L(2)) {
            Log.v("FragmentManager", "Commit: " + this);
            PrintWriter printWriter = new PrintWriter(new jx3());
            i("  ", printWriter, true);
            printWriter.close();
        }
        this.s = true;
        boolean z3 = this.g;
        kg2 kg2Var = this.r;
        if (z3) {
            this.t = kg2Var.k.getAndIncrement();
        } else {
            this.t = -1;
        }
        if (z2) {
            kg2Var.x(this, z);
        }
        return this.t;
    }

    public final void f() {
        if (this.g) {
            a66.m("This transaction is already being added to the back stack");
            return;
        }
        this.h = false;
        kg2 kg2Var = this.r;
        if (kg2Var.w == null || kg2Var.J) {
            return;
        }
        kg2Var.y(true);
        ov ovVar = kg2Var.h;
        if (ovVar != null) {
            ovVar.s = false;
            ovVar.d();
            if (kg2.L(3)) {
                Log.d("FragmentManager", "Reversing mTransitioningOp " + kg2Var.h + " as part of execSingleAction for action " + this);
            }
            kg2Var.h.e(false, false);
            kg2Var.h.a(kg2Var.L, kg2Var.M);
            Iterator it = kg2Var.h.a.iterator();
            while (it.hasNext()) {
                uf2 uf2Var = ((yg2) it.next()).b;
                if (uf2Var != null) {
                    uf2Var.J = false;
                }
            }
            kg2Var.h = null;
        }
        a(kg2Var.L, kg2Var.M);
        kg2Var.b = true;
        try {
            kg2Var.X(kg2Var.L, kg2Var.M);
            kg2Var.d();
            kg2Var.i0();
            if (kg2Var.K) {
                kg2Var.K = false;
                kg2Var.g0();
            }
            ((HashMap) kg2Var.c.y).values().removeAll(Collections.singleton(null));
        } catch (Throwable th) {
            kg2Var.d();
            throw th;
        }
    }

    public final void g(TabsScreenFragment tabsScreenFragment) {
        kg2 kg2Var = ((uf2) tabsScreenFragment).Q;
        if (kg2Var == null || kg2Var == this.r) {
            b(new yg2(6, tabsScreenFragment));
        } else {
            p70.f(tabsScreenFragment, "Cannot detach Fragment attached to a different FragmentManager. Fragment ");
        }
    }

    public final void h(int i, uf2 uf2Var, String str, int i2) {
        String str2 = uf2Var.k0;
        if (str2 != null) {
            wg2.c(uf2Var, str2);
        }
        Class<?> cls = uf2Var.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            a66.n(cls.getCanonicalName(), " must be a public static class to be  properly recreated from instance state.", "Fragment ");
            return;
        }
        if (str != null) {
            String str3 = uf2Var.W;
            if (str3 != null && !str.equals(str3)) {
                StringBuilder sb = new StringBuilder("Can't change tag of fragment ");
                sb.append(uf2Var);
                sb.append(": was ");
                a66.m(pa3.n(sb, uf2Var.W, " now ", str));
                return;
            }
            uf2Var.W = str;
        }
        if (i != 0) {
            if (i == -1) {
                p70.t("Can't add fragment ", uf2Var, " with tag ", str, " to container view with no id");
                return;
            }
            int i3 = uf2Var.U;
            if (i3 != 0 && i3 != i) {
                StringBuilder sb2 = new StringBuilder("Can't change container ID of fragment ");
                sb2.append(uf2Var);
                int i4 = uf2Var.U;
                sb2.append(": was ");
                sb2.append(i4);
                sb2.append(" now ");
                sb2.append(i);
                throw new IllegalStateException(sb2.toString());
            }
            uf2Var.U = i;
            uf2Var.V = i;
        }
        b(new yg2(i2, uf2Var));
        uf2Var.Q = this.r;
    }

    public final void i(String str, PrintWriter printWriter, boolean z) {
        String str2;
        if (z) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.i);
            printWriter.print(" mIndex=");
            printWriter.print(this.t);
            printWriter.print(" mCommitted=");
            printWriter.println(this.s);
            if (this.f != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f));
            }
            if (this.b != 0 || this.c != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.b));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.c));
            }
            if (this.d != 0 || this.e != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.d));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.e));
            }
            if (this.j != 0 || this.k != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.j));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.k);
            }
            if (this.l != 0 || this.m != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.l));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.m);
            }
        }
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            yg2 yg2Var = (yg2) arrayList.get(i);
            switch (yg2Var.a) {
                case 0:
                    str2 = "NULL";
                    break;
                case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                    str2 = "ADD";
                    break;
                case 2:
                    str2 = "REPLACE";
                    break;
                case 3:
                    str2 = "REMOVE";
                    break;
                case 4:
                    str2 = "HIDE";
                    break;
                case 5:
                    str2 = "SHOW";
                    break;
                case 6:
                    str2 = "DETACH";
                    break;
                case 7:
                    str2 = "ATTACH";
                    break;
                case 8:
                    str2 = "SET_PRIMARY_NAV";
                    break;
                case 9:
                    str2 = "UNSET_PRIMARY_NAV";
                    break;
                case 10:
                    str2 = "OP_SET_MAX_LIFECYCLE";
                    break;
                default:
                    str2 = "cmd=" + yg2Var.a;
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i);
            printWriter.print(": ");
            printWriter.print(str2);
            printWriter.print(" ");
            printWriter.println(yg2Var.b);
            if (z) {
                if (yg2Var.d != 0 || yg2Var.e != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(yg2Var.d));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(yg2Var.e));
                }
                if (yg2Var.f != 0 || yg2Var.g != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(yg2Var.f));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(yg2Var.g));
                }
            }
        }
    }

    public final void j(uf2 uf2Var) {
        kg2 kg2Var = uf2Var.Q;
        if (kg2Var == null || kg2Var == this.r) {
            b(new yg2(3, uf2Var));
        } else {
            p70.f(uf2Var, "Cannot remove Fragment attached to a different FragmentManager. Fragment ");
        }
    }

    public final void k(boolean z, Runnable runnable) {
        if (!z) {
            if (this.g) {
                a66.m("This transaction is already being added to the back stack");
                return;
            }
            this.h = false;
        }
        if (this.q == null) {
            this.q = new ArrayList();
        }
        this.q.add(runnable);
    }

    public final void l(int i, int i2) {
        this.b = i;
        this.c = i2;
        this.d = 0;
        this.e = 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.t >= 0) {
            sb.append(" #");
            sb.append(this.t);
        }
        if (this.i != null) {
            sb.append(" ");
            sb.append(this.i);
        }
        sb.append("}");
        return sb.toString();
    }
}
