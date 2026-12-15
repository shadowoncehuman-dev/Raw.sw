package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.util.Pools;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.PriorityQueue;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class k8 {
    public int a;
    public final Object b;
    public final Object c;
    public Object d;
    public Object e;
    public Object f;

    public k8(j18 j18Var) {
        this.b = new Pools.SimplePool(30);
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.a = 0;
        this.e = j18Var;
        this.f = new j18(24, this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x002c, code lost:
    
        if (r10 < r3.y) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(long r10, y05 r12) {
        /*
            r9 = this;
            java.lang.Object r0 = r9.d
            java.util.ArrayDeque r0 = (java.util.ArrayDeque) r0
            java.lang.Object r1 = r9.e
            java.util.PriorityQueue r1 = (java.util.PriorityQueue) r1
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r2 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r2 == 0) goto L9f
            int r3 = r9.a
            if (r3 == 0) goto L9f
            r4 = -1
            if (r3 == r4) goto L2f
            int r3 = r1.size()
            int r5 = r9.a
            if (r3 < r5) goto L2f
            java.lang.Object r3 = r1.peek()
            v16 r3 = (v16) r3
            java.lang.String r5 = sq7.a
            long r5 = r3.y
            int r3 = (r10 > r5 ? 1 : (r10 == r5 ? 0 : -1))
            if (r3 >= 0) goto L2f
            goto L9f
        L2f:
            java.lang.Object r3 = r9.c
            java.util.ArrayDeque r3 = (java.util.ArrayDeque) r3
            boolean r5 = r3.isEmpty()
            if (r5 == 0) goto L3f
            y05 r3 = new y05
            r3.<init>()
            goto L45
        L3f:
            java.lang.Object r3 = r3.pop()
            y05 r3 = (y05) r3
        L45:
            int r5 = r12.a()
            r3.K(r5)
            byte[] r5 = r12.a
            int r12 = r12.b
            byte[] r6 = r3.a
            int r7 = r3.a()
            r8 = 0
            java.lang.System.arraycopy(r5, r12, r6, r8, r7)
            java.lang.Object r12 = r9.f
            v16 r12 = (v16) r12
            if (r12 == 0) goto L6c
            long r5 = r12.y
            int r5 = (r10 > r5 ? 1 : (r10 == r5 ? 0 : -1))
            if (r5 != 0) goto L6c
            java.util.ArrayList r9 = r12.x
            r9.add(r3)
            return
        L6c:
            boolean r12 = r0.isEmpty()
            if (r12 == 0) goto L78
            v16 r12 = new v16
            r12.<init>()
            goto L7e
        L78:
            java.lang.Object r12 = r0.pop()
            v16 r12 = (v16) r12
        L7e:
            java.util.ArrayList r0 = r12.x
            if (r2 == 0) goto L83
            r8 = 1
        L83:
            t78.g(r8)
            boolean r2 = r0.isEmpty()
            t78.s(r2)
            r12.y = r10
            r0.add(r3)
            r1.add(r12)
            r9.f = r12
            int r10 = r9.a
            if (r10 == r4) goto L9e
            r9.i(r10)
        L9e:
            return
        L9f:
            java.lang.Object r9 = r9.b
            w16 r9 = (defpackage.w16) r9
            r9.i(r10, r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k8.a(long, y05):void");
    }

    public void b() {
        View view = (View) this.b;
        Drawable background = view.getBackground();
        if (background != null) {
            if (((zp0) this.d) != null) {
                if (((zp0) this.f) == null) {
                    this.f = new zp0();
                }
                zp0 zp0Var = (zp0) this.f;
                zp0Var.z = null;
                zp0Var.y = false;
                zp0Var.A = null;
                zp0Var.x = false;
                WeakHashMap weakHashMap = nw7.a;
                ColorStateList backgroundTintList = view.getBackgroundTintList();
                if (backgroundTintList != null) {
                    zp0Var.y = true;
                    zp0Var.z = backgroundTintList;
                }
                PorterDuff.Mode backgroundTintMode = view.getBackgroundTintMode();
                if (backgroundTintMode != null) {
                    zp0Var.x = true;
                    zp0Var.A = backgroundTintMode;
                }
                if (zp0Var.y || zp0Var.x) {
                    tf.e(background, zp0Var, view.getDrawableState());
                    return;
                }
            }
            zp0 zp0Var2 = (zp0) this.e;
            if (zp0Var2 != null) {
                tf.e(background, zp0Var2, view.getDrawableState());
                return;
            }
            zp0 zp0Var3 = (zp0) this.d;
            if (zp0Var3 != null) {
                tf.e(background, zp0Var3, view.getDrawableState());
            }
        }
    }

    public boolean c(int i) {
        ArrayList arrayList = (ArrayList) this.d;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            j8 j8Var = (j8) arrayList.get(i2);
            int i3 = j8Var.a;
            if (i3 != 8) {
                if (i3 == 1) {
                    int i4 = j8Var.b;
                    int i5 = j8Var.d + i4;
                    while (i4 < i5) {
                        if (h(i4, i2 + 1) == i) {
                            return true;
                        }
                        i4++;
                    }
                } else {
                    continue;
                }
            } else {
                if (h(j8Var.d, i2 + 1) == i) {
                    return true;
                }
            }
        }
        return false;
    }

    public void d() {
        ArrayList arrayList = (ArrayList) this.d;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((j18) this.e).n((j8) arrayList.get(i));
        }
        s(arrayList);
        this.a = 0;
    }

    public void e() {
        j18 j18Var = (j18) this.e;
        d();
        ArrayList arrayList = (ArrayList) this.c;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            j8 j8Var = (j8) arrayList.get(i);
            int i2 = j8Var.a;
            if (i2 == 1) {
                j18Var.n(j8Var);
                j18Var.x(j8Var.b, j8Var.d);
            } else if (i2 == 2) {
                j18Var.n(j8Var);
                int i3 = j8Var.b;
                int i4 = j8Var.d;
                RecyclerView recyclerView = (RecyclerView) j18Var.y;
                recyclerView.P(i3, i4, true);
                recyclerView.G0 = true;
                recyclerView.D0.c += i4;
            } else if (i2 == 4) {
                j18Var.n(j8Var);
                j18Var.u(j8Var.b, j8Var.d, j8Var.c);
            } else if (i2 == 8) {
                j18Var.n(j8Var);
                j18Var.y(j8Var.b, j8Var.d);
            }
        }
        s(arrayList);
        this.a = 0;
    }

    public void f(j8 j8Var) {
        int i;
        Pools.SimplePool simplePool = (Pools.SimplePool) this.b;
        int i2 = j8Var.a;
        if (i2 == 1 || i2 == 8) {
            p70.s("should not dispatch add or move for pre layout");
            return;
        }
        int iY = y(j8Var.b, i2);
        int i3 = j8Var.b;
        int i4 = j8Var.a;
        if (i4 == 2) {
            i = 0;
        } else {
            if (i4 != 4) {
                c82.k(j8Var, "op should be remove or update.");
                return;
            }
            i = 1;
        }
        int i5 = 1;
        for (int i6 = 1; i6 < j8Var.d; i6++) {
            int iY2 = y((i * i6) + j8Var.b, j8Var.a);
            int i7 = j8Var.a;
            if (i7 == 2 ? iY2 != iY : !(i7 == 4 && iY2 == iY + 1)) {
                j8 j8VarN = n(j8Var.c, i7, iY, i5);
                g(j8VarN, i3);
                j8VarN.c = null;
                simplePool.c(j8VarN);
                if (j8Var.a == 4) {
                    i3 += i5;
                }
                i5 = 1;
                iY = iY2;
            } else {
                i5++;
            }
        }
        Object obj = j8Var.c;
        j8Var.c = null;
        simplePool.c(j8Var);
        if (i5 > 0) {
            j8 j8VarN2 = n(obj, j8Var.a, iY, i5);
            g(j8VarN2, i3);
            j8VarN2.c = null;
            simplePool.c(j8VarN2);
        }
    }

    public void g(j8 j8Var, int i) {
        j18 j18Var = (j18) this.e;
        j18Var.n(j8Var);
        int i2 = j8Var.a;
        if (i2 != 2) {
            if (i2 == 4) {
                j18Var.u(i, j8Var.d, j8Var.c);
                return;
            } else {
                p70.s("only remove and update ops can be dispatched in first pass");
                return;
            }
        }
        int i3 = j8Var.d;
        RecyclerView recyclerView = (RecyclerView) j18Var.y;
        recyclerView.P(i, i3, true);
        recyclerView.G0 = true;
        recyclerView.D0.c += i3;
    }

    public int h(int i, int i2) {
        ArrayList arrayList = (ArrayList) this.d;
        int size = arrayList.size();
        while (i2 < size) {
            j8 j8Var = (j8) arrayList.get(i2);
            int i3 = j8Var.a;
            int i4 = j8Var.b;
            if (i3 == 8) {
                if (i4 == i) {
                    i = j8Var.d;
                } else {
                    if (i4 < i) {
                        i--;
                    }
                    if (j8Var.d <= i) {
                        i++;
                    }
                }
            } else if (i4 > i) {
                continue;
            } else if (i3 == 2) {
                int i5 = j8Var.d;
                if (i < i4 + i5) {
                    return -1;
                }
                i -= i5;
            } else if (i3 == 1) {
                i += j8Var.d;
            }
            i2++;
        }
        return i;
    }

    public void i(int i) {
        ArrayList arrayList;
        PriorityQueue priorityQueue = (PriorityQueue) this.e;
        while (priorityQueue.size() > i) {
            v16 v16Var = (v16) priorityQueue.poll();
            String str = sq7.a;
            int i2 = 0;
            while (true) {
                arrayList = v16Var.x;
                if (i2 >= arrayList.size()) {
                    break;
                }
                ((w16) this.b).i(v16Var.y, (y05) arrayList.get(i2));
                ((ArrayDeque) this.c).push((y05) arrayList.get(i2));
                i2++;
            }
            arrayList.clear();
            v16 v16Var2 = (v16) this.f;
            if (v16Var2 != null && v16Var2.y == v16Var.y) {
                this.f = null;
            }
            ((ArrayDeque) this.d).push(v16Var);
        }
    }

    public ColorStateList j() {
        zp0 zp0Var = (zp0) this.e;
        if (zp0Var != null) {
            return (ColorStateList) zp0Var.z;
        }
        return null;
    }

    public PorterDuff.Mode k() {
        zp0 zp0Var = (zp0) this.e;
        if (zp0Var != null) {
            return (PorterDuff.Mode) zp0Var.A;
        }
        return null;
    }

    public boolean l() {
        return ((ArrayList) this.c).size() > 0;
    }

    public void m(AttributeSet attributeSet, int i) {
        ColorStateList colorStateListG;
        View view = (View) this.b;
        Context context = view.getContext();
        int[] iArr = fi5.A;
        zu4 zu4VarK = zu4.k(i, 0, context, attributeSet, iArr);
        TypedArray typedArray = (TypedArray) zu4VarK.z;
        View view2 = (View) this.b;
        nw7.o(view2, view2.getContext(), iArr, attributeSet, (TypedArray) zu4VarK.z, i, 0);
        try {
            if (typedArray.hasValue(0)) {
                this.a = typedArray.getResourceId(0, -1);
                tf tfVar = (tf) this.c;
                Context context2 = view.getContext();
                int i2 = this.a;
                synchronized (tfVar) {
                    colorStateListG = tfVar.a.g(context2, i2);
                }
                if (colorStateListG != null) {
                    u(colorStateListG);
                }
            }
            if (typedArray.hasValue(1)) {
                view.setBackgroundTintList(zu4VarK.d(1));
            }
            if (typedArray.hasValue(2)) {
                view.setBackgroundTintMode(zl1.c(typedArray.getInt(2, -1), null));
            }
            zu4VarK.l();
        } catch (Throwable th) {
            zu4VarK.l();
            throw th;
        }
    }

    public j8 n(Object obj, int i, int i2, int i3) {
        j8 j8Var = (j8) ((Pools.SimplePool) this.b).f();
        if (j8Var != null) {
            j8Var.a = i;
            j8Var.b = i2;
            j8Var.d = i3;
            j8Var.c = obj;
            return j8Var;
        }
        j8 j8Var2 = new j8();
        j8Var2.a = i;
        j8Var2.b = i2;
        j8Var2.d = i3;
        j8Var2.c = obj;
        return j8Var2;
    }

    public void o() {
        this.a = -1;
        u(null);
        b();
    }

    public void p(int i) {
        ColorStateList colorStateListG;
        this.a = i;
        tf tfVar = (tf) this.c;
        if (tfVar != null) {
            Context context = ((View) this.b).getContext();
            synchronized (tfVar) {
                colorStateListG = tfVar.a.g(context, i);
            }
        } else {
            colorStateListG = null;
        }
        u(colorStateListG);
        b();
    }

    public void q(j8 j8Var) {
        j18 j18Var = (j18) this.e;
        ((ArrayList) this.d).add(j8Var);
        int i = j8Var.a;
        if (i == 1) {
            j18Var.x(j8Var.b, j8Var.d);
            return;
        }
        if (i == 2) {
            int i2 = j8Var.b;
            int i3 = j8Var.d;
            RecyclerView recyclerView = (RecyclerView) j18Var.y;
            recyclerView.P(i2, i3, false);
            recyclerView.G0 = true;
            return;
        }
        if (i == 4) {
            j18Var.u(j8Var.b, j8Var.d, j8Var.c);
        } else if (i == 8) {
            j18Var.y(j8Var.b, j8Var.d);
        } else {
            c82.k(j8Var, "Unknown update op type for ");
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x018c */
    /* JADX WARN: Code duplicated, block: B:103:0x019a */
    /* JADX WARN: Code duplicated, block: B:104:0x019e */
    /* JADX WARN: Code duplicated, block: B:186:0x00b1 */
    /* JADX WARN: Code duplicated, block: B:187:0x0132 */
    /* JADX WARN: Code duplicated, block: B:190:0x0125 */
    /* JADX WARN: Code duplicated, block: B:191:0x01a3 */
    /* JADX WARN: Code duplicated, block: B:200:0x0015 */
    /* JADX WARN: Code duplicated, block: B:204:0x0015 */
    /* JADX WARN: Code duplicated, block: B:29:0x007c */
    /* JADX WARN: Code duplicated, block: B:30:0x0081 */
    /* JADX WARN: Code duplicated, block: B:32:0x0086 */
    /* JADX WARN: Code duplicated, block: B:36:0x009d */
    /* JADX WARN: Code duplicated, block: B:37:0x00a1 */
    /* JADX WARN: Code duplicated, block: B:39:0x00ac */
    /* JADX WARN: Code duplicated, block: B:75:0x0134 */
    /* JADX WARN: Code duplicated, block: B:76:0x0136 */
    /* JADX WARN: Code duplicated, block: B:78:0x013c */
    /* JADX WARN: Code duplicated, block: B:81:0x0147 */
    /* JADX WARN: Code duplicated, block: B:84:0x0152 */
    /* JADX WARN: Code duplicated, block: B:87:0x015d */
    /* JADX WARN: Code duplicated, block: B:88:0x0163 */
    /* JADX WARN: Code duplicated, block: B:89:0x0165 */
    /* JADX WARN: Code duplicated, block: B:91:0x016b */
    /* JADX WARN: Code duplicated, block: B:94:0x0176 */
    /* JADX WARN: Code duplicated, block: B:97:0x0181 */
    public void r() {
        boolean z;
        byte b;
        j8 j8VarN;
        int i;
        int i2;
        int i3;
        j8 j8VarN2;
        boolean z2;
        boolean z3;
        Object obj;
        j8 j8Var;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        Pools.SimplePool simplePool = (Pools.SimplePool) this.b;
        j18 j18Var = (j18) this.e;
        j18 j18Var2 = (j18) this.f;
        ArrayList arrayList = (ArrayList) this.c;
        j18Var2.getClass();
        while (true) {
            int size = arrayList.size() - 1;
            boolean z4 = false;
            while (true) {
                if (size < 0) {
                    size = -1;
                    break;
                }
                if (((j8) arrayList.get(size)).a == 8) {
                    if (z4) {
                        break;
                    }
                } else {
                    z4 = true;
                }
                size--;
            }
            if (size == -1) {
                break;
            }
            int i12 = size + 1;
            k8 k8Var = (k8) j18Var2.y;
            Pools.SimplePool simplePool2 = (Pools.SimplePool) k8Var.b;
            j8 j8Var2 = (j8) arrayList.get(size);
            j8 j8Var3 = (j8) arrayList.get(i12);
            int i13 = j8Var3.a;
            if (i13 == 1) {
                int i14 = j8Var2.d;
                int i15 = j8Var3.b;
                int i16 = i14 < i15 ? -1 : 0;
                int i17 = j8Var2.b;
                if (i17 < i15) {
                    i16++;
                }
                if (i15 <= i17) {
                    j8Var2.b = i17 + j8Var3.d;
                }
                int i18 = j8Var3.b;
                if (i18 <= i14) {
                    j8Var2.d = i14 + j8Var3.d;
                }
                j8Var3.b = i18 + i16;
                arrayList.set(size, j8Var3);
                arrayList.set(i12, j8Var2);
            } else if (i13 == 2) {
                int i19 = j8Var2.b;
                int i20 = j8Var2.d;
                int i21 = j8Var3.b;
                if (i19 < i20) {
                    if (i21 == i19 && j8Var3.d == i20 - i19) {
                        z2 = false;
                        z3 = true;
                    } else {
                        z2 = false;
                        z3 = false;
                    }
                } else if (i21 == i20 + 1 && j8Var3.d == i19 - i20) {
                    z2 = true;
                    z3 = true;
                } else {
                    z2 = true;
                    z3 = false;
                }
                if (i20 < i21) {
                    j8Var3.b = i21 - 1;
                } else {
                    int i22 = j8Var3.d;
                    if (i20 < i21 + i22) {
                        j8Var3.d = i22 - 1;
                        j8Var2.a = 2;
                        j8Var2.d = 1;
                        if (j8Var3.d == 0) {
                            arrayList.remove(i12);
                            j8Var3.c = null;
                            simplePool2.c(j8Var3);
                        }
                    }
                }
                int i23 = j8Var2.b;
                int i24 = j8Var3.b;
                if (i23 <= i24) {
                    j8Var3.b = i24 + 1;
                } else {
                    int i25 = i24 + j8Var3.d;
                    if (i23 < i25) {
                        obj = null;
                        j8 j8VarN3 = k8Var.n(null, 2, i23 + 1, i25 - i23);
                        j8Var3.d = j8Var2.b - j8Var3.b;
                        j8Var = j8VarN3;
                    }
                    if (z3) {
                        arrayList.set(size, j8Var3);
                        arrayList.remove(i12);
                        j8Var2.c = obj;
                        simplePool2.c(j8Var2);
                    } else {
                        if (z2) {
                            if (j8Var != null) {
                                i10 = j8Var2.b;
                                if (i10 > j8Var.b) {
                                    j8Var2.b = i10 - j8Var.d;
                                }
                                i11 = j8Var2.d;
                                if (i11 > j8Var.b) {
                                    j8Var2.d = i11 - j8Var.d;
                                }
                            }
                            i8 = j8Var2.b;
                            if (i8 > j8Var3.b) {
                                j8Var2.b = i8 - j8Var3.d;
                            }
                            i9 = j8Var2.d;
                            if (i9 > j8Var3.b) {
                                j8Var2.d = i9 - j8Var3.d;
                            }
                        } else {
                            if (j8Var != null) {
                                i6 = j8Var2.b;
                                if (i6 >= j8Var.b) {
                                    j8Var2.b = i6 - j8Var.d;
                                }
                                i7 = j8Var2.d;
                                if (i7 >= j8Var.b) {
                                    j8Var2.d = i7 - j8Var.d;
                                }
                            }
                            i4 = j8Var2.b;
                            if (i4 >= j8Var3.b) {
                                j8Var2.b = i4 - j8Var3.d;
                            }
                            i5 = j8Var2.d;
                            if (i5 >= j8Var3.b) {
                                j8Var2.d = i5 - j8Var3.d;
                            }
                        }
                        arrayList.set(size, j8Var3);
                        if (j8Var2.b != j8Var2.d) {
                            arrayList.set(i12, j8Var2);
                        } else {
                            arrayList.remove(i12);
                        }
                        if (j8Var != null) {
                            arrayList.add(size, j8Var);
                        }
                    }
                }
                obj = null;
                j8Var = null;
                if (z3) {
                    arrayList.set(size, j8Var3);
                    arrayList.remove(i12);
                    j8Var2.c = obj;
                    simplePool2.c(j8Var2);
                } else {
                    if (z2) {
                        if (j8Var != null) {
                            i10 = j8Var2.b;
                            if (i10 > j8Var.b) {
                                j8Var2.b = i10 - j8Var.d;
                            }
                            i11 = j8Var2.d;
                            if (i11 > j8Var.b) {
                                j8Var2.d = i11 - j8Var.d;
                            }
                        }
                        i8 = j8Var2.b;
                        if (i8 > j8Var3.b) {
                            j8Var2.b = i8 - j8Var3.d;
                        }
                        i9 = j8Var2.d;
                        if (i9 > j8Var3.b) {
                            j8Var2.d = i9 - j8Var3.d;
                        }
                    } else {
                        if (j8Var != null) {
                            i6 = j8Var2.b;
                            if (i6 >= j8Var.b) {
                                j8Var2.b = i6 - j8Var.d;
                            }
                            i7 = j8Var2.d;
                            if (i7 >= j8Var.b) {
                                j8Var2.d = i7 - j8Var.d;
                            }
                        }
                        i4 = j8Var2.b;
                        if (i4 >= j8Var3.b) {
                            j8Var2.b = i4 - j8Var3.d;
                        }
                        i5 = j8Var2.d;
                        if (i5 >= j8Var3.b) {
                            j8Var2.d = i5 - j8Var3.d;
                        }
                    }
                    arrayList.set(size, j8Var3);
                    if (j8Var2.b != j8Var2.d) {
                        arrayList.set(i12, j8Var2);
                    } else {
                        arrayList.remove(i12);
                    }
                    if (j8Var != null) {
                        arrayList.add(size, j8Var);
                    }
                }
            } else if (i13 == 4) {
                int i26 = j8Var2.d;
                int i27 = j8Var3.b;
                if (i26 < i27) {
                    j8Var3.b = i27 - 1;
                } else {
                    int i28 = j8Var3.d;
                    if (i26 < i27 + i28) {
                        j8Var3.d = i28 - 1;
                        j8VarN = k8Var.n(j8Var3.c, 4, j8Var2.b, 1);
                    }
                    i = j8Var2.b;
                    i2 = j8Var3.b;
                    if (i <= i2) {
                        j8Var3.b = i2 + 1;
                    } else {
                        i3 = i2 + j8Var3.d;
                        if (i < i3) {
                            int i29 = i3 - i;
                            j8VarN2 = k8Var.n(j8Var3.c, 4, i + 1, i29);
                            j8Var3.d -= i29;
                        }
                        arrayList.set(i12, j8Var2);
                        if (j8Var3.d > 0) {
                            arrayList.set(size, j8Var3);
                        } else {
                            arrayList.remove(size);
                            j8Var3.c = null;
                            simplePool2.c(j8Var3);
                        }
                        if (j8VarN != null) {
                            arrayList.add(size, j8VarN);
                        }
                        if (j8VarN2 != null) {
                            arrayList.add(size, j8VarN2);
                        }
                    }
                    j8VarN2 = null;
                    arrayList.set(i12, j8Var2);
                    if (j8Var3.d > 0) {
                        arrayList.set(size, j8Var3);
                    } else {
                        arrayList.remove(size);
                        j8Var3.c = null;
                        simplePool2.c(j8Var3);
                    }
                    if (j8VarN != null) {
                        arrayList.add(size, j8VarN);
                    }
                    if (j8VarN2 != null) {
                        arrayList.add(size, j8VarN2);
                    }
                }
                j8VarN = null;
                i = j8Var2.b;
                i2 = j8Var3.b;
                if (i <= i2) {
                    j8Var3.b = i2 + 1;
                } else {
                    i3 = i2 + j8Var3.d;
                    if (i < i3) {
                        int i210 = i3 - i;
                        j8VarN2 = k8Var.n(j8Var3.c, 4, i + 1, i210);
                        j8Var3.d -= i210;
                    }
                    arrayList.set(i12, j8Var2);
                    if (j8Var3.d > 0) {
                        arrayList.set(size, j8Var3);
                    } else {
                        arrayList.remove(size);
                        j8Var3.c = null;
                        simplePool2.c(j8Var3);
                    }
                    if (j8VarN != null) {
                        arrayList.add(size, j8VarN);
                    }
                    if (j8VarN2 != null) {
                        arrayList.add(size, j8VarN2);
                    }
                }
                j8VarN2 = null;
                arrayList.set(i12, j8Var2);
                if (j8Var3.d > 0) {
                    arrayList.set(size, j8Var3);
                } else {
                    arrayList.remove(size);
                    j8Var3.c = null;
                    simplePool2.c(j8Var3);
                }
                if (j8VarN != null) {
                    arrayList.add(size, j8VarN);
                }
                if (j8VarN2 != null) {
                    arrayList.add(size, j8VarN2);
                }
            }
        }
        int size2 = arrayList.size();
        for (int i30 = 0; i30 < size2; i30++) {
            j8 j8VarN4 = (j8) arrayList.get(i30);
            int i31 = j8VarN4.a;
            if (i31 == 1) {
                q(j8VarN4);
            } else if (i31 == 2) {
                int i32 = j8VarN4.b;
                int i33 = j8VarN4.d + i32;
                int i34 = i32;
                int i35 = 0;
                byte b2 = -1;
                while (i34 < i33) {
                    if (j18Var.o(i34) != null || c(i34)) {
                        if (b2 == 0) {
                            f(n(null, 2, i32, i35));
                            z = true;
                        } else {
                            z = false;
                        }
                        b = 1;
                    } else {
                        if (b2 == 1) {
                            q(n(null, 2, i32, i35));
                            z = true;
                        } else {
                            z = false;
                        }
                        b = 0;
                    }
                    if (z) {
                        i34 -= i35;
                        i33 -= i35;
                        i35 = 1;
                    } else {
                        i35++;
                    }
                    i34++;
                    b2 = b;
                }
                if (i35 != j8VarN4.d) {
                    j8VarN4.c = null;
                    simplePool.c(j8VarN4);
                    j8VarN4 = n(null, 2, i32, i35);
                }
                if (b2 == 0) {
                    f(j8VarN4);
                } else {
                    q(j8VarN4);
                }
            } else if (i31 == 4) {
                int i36 = j8VarN4.b;
                int i37 = j8VarN4.d + i36;
                int i38 = i36;
                int i39 = 0;
                byte b3 = -1;
                while (i36 < i37) {
                    if (j18Var.o(i36) != null || c(i36)) {
                        if (b3 == 0) {
                            f(n(j8VarN4.c, 4, i38, i39));
                            i38 = i36;
                            i39 = 0;
                        }
                        b3 = 1;
                    } else {
                        if (b3 == 1) {
                            q(n(j8VarN4.c, 4, i38, i39));
                            i38 = i36;
                            i39 = 0;
                        }
                        b3 = 0;
                    }
                    i39++;
                    i36++;
                }
                if (i39 != j8VarN4.d) {
                    Object obj2 = j8VarN4.c;
                    j8VarN4.c = null;
                    simplePool.c(j8VarN4);
                    j8VarN4 = n(obj2, 4, i38, i39);
                }
                if (b3 == 0) {
                    f(j8VarN4);
                } else {
                    q(j8VarN4);
                }
            } else if (i31 == 8) {
                q(j8VarN4);
            }
        }
        arrayList.clear();
    }

    public void s(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            j8 j8Var = (j8) arrayList.get(i);
            j8Var.c = null;
            ((Pools.SimplePool) this.b).c(j8Var);
        }
        arrayList.clear();
    }

    public void t(Runnable runnable) {
        p57 p57Var = (p57) this.b;
        if (p57Var.a.getLooper().getThread().isAlive()) {
            p57Var.c(runnable);
        }
    }

    public void u(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (((zp0) this.d) == null) {
                this.d = new zp0();
            }
            zp0 zp0Var = (zp0) this.d;
            zp0Var.z = colorStateList;
            zp0Var.y = true;
        } else {
            this.d = null;
        }
        b();
    }

    public void v(int i) {
        t78.s(i >= 0);
        this.a = i;
        i(i);
    }

    public void w(ColorStateList colorStateList) {
        if (((zp0) this.e) == null) {
            this.e = new zp0();
        }
        zp0 zp0Var = (zp0) this.e;
        zp0Var.z = colorStateList;
        zp0Var.y = true;
        b();
    }

    public void x(PorterDuff.Mode mode) {
        if (((zp0) this.e) == null) {
            this.e = new zp0();
        }
        zp0 zp0Var = (zp0) this.e;
        zp0Var.A = mode;
        zp0Var.x = true;
        b();
    }

    public int y(int i, int i2) {
        int i3;
        int i4;
        Pools.SimplePool simplePool = (Pools.SimplePool) this.b;
        ArrayList arrayList = (ArrayList) this.d;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            j8 j8Var = (j8) arrayList.get(size);
            int i5 = j8Var.a;
            int i6 = j8Var.b;
            if (i5 == 8) {
                int i7 = j8Var.d;
                if (i6 < i7) {
                    i4 = i7;
                    i3 = i6;
                } else {
                    i3 = i7;
                    i4 = i6;
                }
                if (i < i3 || i > i4) {
                    if (i < i6) {
                        if (i2 == 1) {
                            j8Var.b = i6 + 1;
                            j8Var.d = i7 + 1;
                        } else if (i2 == 2) {
                            j8Var.b = i6 - 1;
                            j8Var.d = i7 - 1;
                        }
                    }
                } else if (i3 == i6) {
                    if (i2 == 1) {
                        j8Var.d = i7 + 1;
                    } else if (i2 == 2) {
                        j8Var.d = i7 - 1;
                    }
                    i++;
                } else {
                    if (i2 == 1) {
                        j8Var.b = i6 + 1;
                    } else if (i2 == 2) {
                        j8Var.b = i6 - 1;
                    }
                    i--;
                }
            } else if (i6 <= i) {
                if (i5 == 1) {
                    i -= j8Var.d;
                } else if (i5 == 2) {
                    i += j8Var.d;
                }
            } else if (i2 == 1) {
                j8Var.b = i6 + 1;
            } else if (i2 == 2) {
                j8Var.b = i6 - 1;
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            j8 j8Var2 = (j8) arrayList.get(size2);
            int i8 = j8Var2.a;
            int i9 = j8Var2.d;
            if (i8 == 8) {
                if (i9 == j8Var2.b || i9 < 0) {
                    arrayList.remove(size2);
                    j8Var2.c = null;
                    simplePool.c(j8Var2);
                }
            } else if (i9 <= 0) {
                arrayList.remove(size2);
                j8Var2.c = null;
                simplePool.c(j8Var2);
            }
        }
        return i;
    }

    public void z(Object obj) {
        Object obj2 = this.e;
        this.e = obj;
        if (obj2.equals(obj)) {
            return;
        }
        wx1 wx1Var = ((ox1) this.d).y;
        ((Integer) obj2).getClass();
        Integer num = (Integer) obj;
        int iIntValue = num.intValue();
        wx1Var.z1();
        wx1Var.q1(1, 10, num);
        wx1Var.q1(2, 10, num);
        wx1Var.n.f(21, new t61(iIntValue, 2));
    }

    public k8(w16 w16Var) {
        this.b = w16Var;
        this.c = new ArrayDeque();
        this.d = new ArrayDeque();
        this.e = new PriorityQueue();
        this.a = -1;
    }

    public k8(View view) {
        this.a = -1;
        this.b = view;
        this.c = tf.a();
    }

    public k8(Object obj, Looper looper, Looper looper2, j57 j57Var, ox1 ox1Var) {
        this.b = j57Var.a(looper, null);
        this.c = j57Var.a(looper2, null);
        this.e = obj;
        this.f = obj;
        this.d = ox1Var;
    }
}
