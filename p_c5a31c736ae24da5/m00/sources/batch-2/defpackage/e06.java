package defpackage;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class e06 {
    public final s58 a;
    public final xr1 b;
    public final s58 c;
    public final om3 d;
    public final r21 e;
    public final d66 f;
    public final za g;
    public final d68 h = new d68(22);
    public final cu3 i = new cu3();
    public final t58 j;

    public e06() {
        t58 t58Var = new t58(new d95(20), new uo4(24), new vo4(24), 16);
        this.j = t58Var;
        this.a = new s58(t58Var);
        this.b = new xr1(0);
        this.c = new s58(26);
        this.d = new om3();
        this.e = new r21(0);
        this.f = new d66(6);
        this.g = new za(2);
        List listAsList = Arrays.asList("Animation", "Bitmap", "BitmapDrawable");
        ArrayList arrayList = new ArrayList(listAsList.size());
        arrayList.add("legacy_prepend_all");
        Iterator it = listAsList.iterator();
        while (it.hasNext()) {
            arrayList.add((String) it.next());
        }
        arrayList.add("legacy_append");
        s58 s58Var = this.c;
        synchronized (s58Var) {
            try {
                ArrayList<String> arrayList2 = new ArrayList((ArrayList) s58Var.y);
                ((ArrayList) s58Var.y).clear();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    ((ArrayList) s58Var.y).add((String) it2.next());
                }
                for (String str : arrayList2) {
                    if (!arrayList.contains(str)) {
                        ((ArrayList) s58Var.y).add(str);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void a(Class cls, tr1 tr1Var) {
        xr1 xr1Var = this.b;
        synchronized (xr1Var) {
            xr1Var.a.add(new wr1(cls, tr1Var));
        }
    }

    public final void b(Class cls, x36 x36Var) {
        om3 om3Var = this.d;
        synchronized (om3Var) {
            om3Var.a.add(new y36(cls, x36Var));
        }
    }

    public final void c(Class cls, Class cls2, ef4 ef4Var) {
        s58 s58Var = this.a;
        synchronized (s58Var) {
            r57 r57Var = (r57) s58Var.y;
            synchronized (r57Var) {
                try {
                    oh4 oh4Var = new oh4(cls, cls2, ef4Var);
                    ArrayList arrayList = (ArrayList) r57Var.y;
                    arrayList.add(arrayList.size(), oh4Var);
                } catch (Throwable th) {
                    throw th;
                }
            }
            ((ly6) s58Var.z).a.clear();
        }
    }

    public final void d(String str, Class cls, Class cls2, t36 t36Var) {
        s58 s58Var = this.c;
        synchronized (s58Var) {
            s58Var.g(str).add(new u36(cls, cls2, t36Var));
        }
    }

    public final ArrayList e() {
        ArrayList arrayList;
        za zaVar = this.g;
        synchronized (zaVar) {
            arrayList = zaVar.x;
        }
        if (arrayList.isEmpty()) {
            throw new a06("Failed to find image header parser.");
        }
        return arrayList;
    }

    public final List f(Object obj) {
        List listUnmodifiableList;
        s58 s58Var = this.a;
        s58Var.getClass();
        Class<?> cls = obj.getClass();
        synchronized (s58Var) {
            ff4 ff4Var = (ff4) ((ly6) s58Var.z).a.get(cls);
            listUnmodifiableList = ff4Var == null ? null : ff4Var.a;
            if (listUnmodifiableList == null) {
                listUnmodifiableList = Collections.unmodifiableList(((r57) s58Var.y).i(cls));
                if (((ff4) ((ly6) s58Var.z).a.put(cls, new ff4(listUnmodifiableList))) != null) {
                    throw new IllegalStateException("Already cached loaders for model: " + cls);
                }
            }
        }
        if (listUnmodifiableList.isEmpty()) {
            throw new b06("Failed to find any ModelLoaders registered for model class: " + obj.getClass());
        }
        int size = listUnmodifiableList.size();
        List arrayList = Collections.EMPTY_LIST;
        boolean z = true;
        for (int i = 0; i < size; i++) {
            df4 df4Var = (df4) listUnmodifiableList.get(i);
            if (df4Var.a(obj)) {
                if (z) {
                    arrayList = new ArrayList(size - i);
                    z = false;
                }
                arrayList.add(df4Var);
            }
        }
        if (!arrayList.isEmpty()) {
            return arrayList;
        }
        throw new b06("Found ModelLoaders for model class: " + listUnmodifiableList + ", but none that handle this specific model instance: " + obj);
    }

    public final q21 g(Object obj) {
        q21 q21VarA;
        r21 r21Var = this.e;
        synchronized (r21Var) {
            try {
                xq7.i(obj);
                p21 p21Var = (p21) ((HashMap) r21Var.x).get(obj.getClass());
                if (p21Var == null) {
                    for (p21 p21Var2 : ((HashMap) r21Var.x).values()) {
                        if (p21Var2.b().isAssignableFrom(obj.getClass())) {
                            p21Var = p21Var2;
                            break;
                        }
                    }
                }
                if (p21Var == null) {
                    p21Var = r21.y;
                }
                q21VarA = p21Var.a(obj);
            } catch (Throwable th) {
                throw th;
            }
        }
        return q21VarA;
    }

    public final void h(Class cls, Class cls2, ef4 ef4Var) {
        s58 s58Var = this.a;
        synchronized (s58Var) {
            r57 r57Var = (r57) s58Var.y;
            synchronized (r57Var) {
                try {
                    ((ArrayList) r57Var.y).add(0, new oh4(cls, cls2, ef4Var));
                } catch (Throwable th) {
                    throw th;
                }
            }
            ((ly6) s58Var.z).a.clear();
        }
    }

    public final void i(String str, Class cls, Class cls2, t36 t36Var) {
        s58 s58Var = this.c;
        synchronized (s58Var) {
            s58Var.g(str).add(0, new u36(cls, cls2, t36Var));
        }
    }

    public final void j(p21 p21Var) {
        r21 r21Var = this.e;
        synchronized (r21Var) {
            ((HashMap) r21Var.x).put(p21Var.b(), p21Var);
        }
    }

    public final void k(Class cls, Class cls2, f46 f46Var) {
        d66 d66Var = this.f;
        synchronized (d66Var) {
            ((ArrayList) d66Var.x).add(new de7(cls, cls2, f46Var));
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002d */
    public final void l(hw4 hw4Var) {
        Iterator it;
        s58 s58Var = this.a;
        synchronized (s58Var) {
            r57 r57Var = (r57) s58Var.y;
            synchronized (r57Var) {
                ArrayList arrayListP = r57Var.P();
                synchronized (r57Var) {
                    try {
                        oh4 oh4Var = new oh4(go2.class, InputStream.class, hw4Var);
                        ArrayList arrayList = (ArrayList) r57Var.y;
                        arrayList.add(arrayList.size(), oh4Var);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                it = arrayListP.iterator();
                while (it.hasNext()) {
                    ((ef4) it.next()).getClass();
                }
                ((ly6) s58Var.z).a.clear();
            }
            it = arrayListP.iterator();
            while (it.hasNext()) {
                ((ef4) it.next()).getClass();
            }
            ((ly6) s58Var.z).a.clear();
        }
    }
}
