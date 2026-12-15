package defpackage;

import android.view.View;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class mr6 {
    public static final uy h = new uy(14);
    public static final uy i = new uy(15);
    public final /* synthetic */ int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public final Object f;
    public final Object g;

    public mr6(int i2) {
        this.a = 1;
        this.b = i2;
        if (i2 <= 0) {
            p70.s("maxSize <= 0");
            throw null;
        }
        this.f = new jm4(21, (byte) 0);
        this.g = new wo4(28);
    }

    public void a(float f, int i2) {
        lr6 lr6Var;
        lr6[] lr6VarArr = (lr6[]) this.g;
        ArrayList arrayList = (ArrayList) this.f;
        if (this.b != 1) {
            Collections.sort(arrayList, h);
            this.b = 1;
        }
        int i3 = this.e;
        if (i3 > 0) {
            int i4 = i3 - 1;
            this.e = i4;
            lr6Var = lr6VarArr[i4];
        } else {
            lr6Var = new lr6();
        }
        int i5 = this.c;
        this.c = i5 + 1;
        lr6Var.a = i5;
        lr6Var.b = i2;
        lr6Var.c = f;
        arrayList.add(lr6Var);
        this.d += i2;
        while (true) {
            int i6 = this.d;
            if (i6 <= 2000) {
                return;
            }
            int i7 = i6 - 2000;
            lr6 lr6Var2 = (lr6) arrayList.get(0);
            int i8 = lr6Var2.b;
            if (i8 <= i7) {
                this.d -= i8;
                arrayList.remove(0);
                int i9 = this.e;
                if (i9 < 5) {
                    this.e = i9 + 1;
                    lr6VarArr[i9] = lr6Var2;
                }
            } else {
                lr6Var2.b = i8 - i7;
                this.d -= i7;
            }
        }
    }

    public void b() {
        View view = (View) bv0.d(1, (ArrayList) this.f);
        iy6 iy6Var = (iy6) view.getLayoutParams();
        this.c = ((StaggeredGridLayoutManager) this.g).r.h(view);
        iy6Var.getClass();
    }

    public void c() {
        ((ArrayList) this.f).clear();
        this.b = Integer.MIN_VALUE;
        this.c = Integer.MIN_VALUE;
        this.d = 0;
    }

    public Object d(Object obj) {
        obj.getClass();
        return null;
    }

    public int e() {
        boolean z = ((StaggeredGridLayoutManager) this.g).w;
        ArrayList arrayList = (ArrayList) this.f;
        return z ? g(arrayList.size() - 1, -1) : g(0, arrayList.size());
    }

    public int f() {
        boolean z = ((StaggeredGridLayoutManager) this.g).w;
        ArrayList arrayList = (ArrayList) this.f;
        return z ? g(0, arrayList.size()) : g(arrayList.size() - 1, -1);
    }

    public int g(int i2, int i3) {
        StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) this.g;
        int iQ = staggeredGridLayoutManager.r.q();
        int iM = staggeredGridLayoutManager.r.m();
        int i4 = i3 > i2 ? 1 : -1;
        while (i2 != i3) {
            View view = (View) ((ArrayList) this.f).get(i2);
            int iK = staggeredGridLayoutManager.r.k(view);
            int iH = staggeredGridLayoutManager.r.h(view);
            boolean z = iK <= iM;
            boolean z2 = iH >= iQ;
            if (z && z2 && (iK < iQ || iH > iM)) {
                return cx5.H(view);
            }
            i2 += i4;
        }
        return -1;
    }

    public Object h(Object obj) {
        Object objPut;
        obj.getClass();
        synchronized (((wo4) this.g)) {
            jm4 jm4Var = (jm4) this.f;
            jm4Var.getClass();
            Object obj2 = ((LinkedHashMap) jm4Var.y).get(obj);
            if (obj2 != null) {
                this.d++;
                return obj2;
            }
            this.e++;
            Object objD = d(obj);
            if (objD == null) {
                return null;
            }
            synchronized (((wo4) this.g)) {
                jm4 jm4Var2 = (jm4) this.f;
                jm4Var2.getClass();
                objPut = ((LinkedHashMap) jm4Var2.y).put(obj, objD);
                if (objPut != null) {
                    jm4 jm4Var3 = (jm4) this.f;
                    jm4Var3.getClass();
                    ((LinkedHashMap) jm4Var3.y).put(obj, objPut);
                } else {
                    this.c++;
                }
            }
            if (objPut != null) {
                return objPut;
            }
            n(this.b);
            return objD;
        }
    }

    public int i(int i2) {
        int i3 = this.c;
        if (i3 != Integer.MIN_VALUE) {
            return i3;
        }
        if (((ArrayList) this.f).size() == 0) {
            return i2;
        }
        b();
        return this.c;
    }

    public View j(int i2, int i3) {
        StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) this.g;
        ArrayList arrayList = (ArrayList) this.f;
        View view = null;
        if (i3 != -1) {
            int size = arrayList.size() - 1;
            while (size >= 0) {
                View view2 = (View) arrayList.get(size);
                if ((staggeredGridLayoutManager.w && cx5.H(view2) >= i2) || ((!staggeredGridLayoutManager.w && cx5.H(view2) <= i2) || !view2.hasFocusable())) {
                    break;
                }
                size--;
                view = view2;
            }
            return view;
        }
        int size2 = arrayList.size();
        int i4 = 0;
        while (i4 < size2) {
            View view3 = (View) arrayList.get(i4);
            if ((staggeredGridLayoutManager.w && cx5.H(view3) <= i2) || ((!staggeredGridLayoutManager.w && cx5.H(view3) >= i2) || !view3.hasFocusable())) {
                break;
            }
            i4++;
            view = view3;
        }
        return view;
    }

    public float k() {
        ArrayList arrayList = (ArrayList) this.f;
        if (this.b != 0) {
            Collections.sort(arrayList, i);
            this.b = 0;
        }
        float f = 0.5f * this.d;
        int i2 = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            lr6 lr6Var = (lr6) arrayList.get(i3);
            i2 += lr6Var.b;
            if (i2 >= f) {
                return lr6Var.c;
            }
        }
        if (arrayList.isEmpty()) {
            return Float.NaN;
        }
        return ((lr6) bv0.d(1, arrayList)).c;
    }

    public int l(int i2) {
        ArrayList arrayList = (ArrayList) this.f;
        int i3 = this.b;
        if (i3 != Integer.MIN_VALUE) {
            return i3;
        }
        if (arrayList.size() == 0) {
            return i2;
        }
        View view = (View) arrayList.get(0);
        iy6 iy6Var = (iy6) view.getLayoutParams();
        this.b = ((StaggeredGridLayoutManager) this.g).r.k(view);
        iy6Var.getClass();
        return this.b;
    }

    public Object m(Object obj, Object obj2) {
        Object objPut;
        obj.getClass();
        obj2.getClass();
        synchronized (((wo4) this.g)) {
            this.c++;
            jm4 jm4Var = (jm4) this.f;
            jm4Var.getClass();
            objPut = ((LinkedHashMap) jm4Var.y).put(obj, obj2);
            if (objPut != null) {
                this.c--;
            }
        }
        n(this.b);
        return objPut;
    }

    public void n(int i2) {
        while (true) {
            synchronized (((wo4) this.g)) {
                try {
                    if (this.c < 0 || (((LinkedHashMap) ((jm4) this.f).y).isEmpty() && this.c != 0)) {
                        break;
                    }
                    if (this.c > i2 && !((LinkedHashMap) ((jm4) this.f).y).isEmpty()) {
                        Set setEntrySet = ((LinkedHashMap) ((jm4) this.f).y).entrySet();
                        setEntrySet.getClass();
                        Map.Entry entry = (Map.Entry) gl0.C0(setEntrySet);
                        if (entry == null) {
                            return;
                        }
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        jm4 jm4Var = (jm4) this.f;
                        jm4Var.getClass();
                        key.getClass();
                        ((LinkedHashMap) jm4Var.y).remove(key);
                        int i3 = this.c;
                        value.getClass();
                        this.c = i3 - 1;
                    }
                    return;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        throw new IllegalStateException("LruCache.sizeOf() is reporting inconsistent results!");
    }

    public String toString() {
        String str;
        switch (this.a) {
            case 1:
                synchronized (((wo4) this.g)) {
                    try {
                        int i2 = this.d;
                        int i3 = this.e + i2;
                        str = "LruCache[maxSize=" + this.b + ",hits=" + this.d + ",misses=" + this.e + ",hitRate=" + (i3 != 0 ? (i2 * 100) / i3 : 0) + "%]";
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return str;
            default:
                return super.toString();
        }
    }

    public mr6() {
        this.a = 0;
        this.g = new lr6[5];
        this.f = new ArrayList();
        this.b = -1;
    }

    public mr6(StaggeredGridLayoutManager staggeredGridLayoutManager, int i2) {
        this.a = 2;
        this.g = staggeredGridLayoutManager;
        this.f = new ArrayList();
        this.b = Integer.MIN_VALUE;
        this.c = Integer.MIN_VALUE;
        this.d = 0;
        this.e = i2;
    }
}
