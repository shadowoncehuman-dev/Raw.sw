package defpackage;

import android.os.Looper;
import androidx.lifecycle.DefaultLifecycleObserver;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ir3 {
    public final r21 a = new r21(3);
    public final boolean b = true;
    public i22 c = new i22();
    public vq3 d;
    public final WeakReference e;
    public int f;
    public boolean g;
    public boolean h;
    public final ArrayList i;
    public final pz6 j;

    public ir3(gr3 gr3Var) {
        vq3 vq3Var = vq3.y;
        this.d = vq3Var;
        this.i = new ArrayList();
        this.e = new WeakReference(gr3Var);
        this.j = new pz6(vq3Var);
    }

    public final void a(fr3 fr3Var) {
        br3 v91Var;
        Object obj;
        gr3 gr3Var;
        uq3 uq3Var;
        fr3Var.getClass();
        c("addObserver");
        vq3 vq3Var = this.d;
        vq3 vq3Var2 = vq3.x;
        if (vq3Var != vq3Var2) {
            vq3Var2 = vq3.y;
        }
        hr3 hr3Var = new hr3();
        HashMap map = lr3.a;
        boolean z = fr3Var instanceof br3;
        boolean z2 = fr3Var instanceof DefaultLifecycleObserver;
        int i = 2;
        if (z && z2) {
            v91Var = new v91((DefaultLifecycleObserver) fr3Var, (br3) fr3Var);
        } else if (z2) {
            v91Var = new v91((DefaultLifecycleObserver) fr3Var, null);
        } else if (z) {
            v91Var = (br3) fr3Var;
        } else {
            Class<?> cls = fr3Var.getClass();
            if (lr3.b(cls) == 2) {
                Object obj2 = lr3.b.get(cls);
                obj2.getClass();
                List list = (List) obj2;
                if (list.size() == 1) {
                    lr3.a((Constructor) list.get(0), fr3Var);
                    throw null;
                }
                int size = list.size();
                ol2[] ol2VarArr = new ol2[size];
                if (size > 0) {
                    lr3.a((Constructor) list.get(0), fr3Var);
                    throw null;
                }
                v91Var = new lw5(i, ol2VarArr);
            } else {
                v91Var = new v91(fr3Var);
            }
        }
        hr3Var.b = v91Var;
        hr3Var.a = vq3Var2;
        i22 i22Var = this.c;
        gc6 gc6VarA = i22Var.a(fr3Var);
        if (gc6VarA != null) {
            obj = gc6VarA.y;
        } else {
            HashMap map2 = i22Var.B;
            gc6 gc6Var = new gc6(fr3Var, hr3Var);
            ((jc6) i22Var).A++;
            gc6 gc6Var2 = ((jc6) i22Var).y;
            if (gc6Var2 == null) {
                ((jc6) i22Var).x = gc6Var;
                ((jc6) i22Var).y = gc6Var;
            } else {
                gc6Var2.z = gc6Var;
                gc6Var.A = gc6Var2;
                ((jc6) i22Var).y = gc6Var;
            }
            map2.put(fr3Var, gc6Var);
            obj = null;
        }
        if (((hr3) obj) == null && (gr3Var = (gr3) this.e.get()) != null) {
            boolean z3 = this.f != 0 || this.g;
            vq3 vq3VarB = b(fr3Var);
            this.f++;
            while (hr3Var.a.compareTo(vq3VarB) < 0 && this.c.B.containsKey(fr3Var)) {
                vq3 vq3Var3 = hr3Var.a;
                ArrayList arrayList = this.i;
                arrayList.add(vq3Var3);
                sq3 sq3Var = uq3.Companion;
                vq3 vq3Var4 = hr3Var.a;
                sq3Var.getClass();
                vq3Var4.getClass();
                int iOrdinal = vq3Var4.ordinal();
                if (iOrdinal == 1) {
                    uq3Var = uq3.ON_CREATE;
                } else if (iOrdinal != 2) {
                    uq3Var = iOrdinal != 3 ? null : uq3.ON_RESUME;
                } else {
                    uq3Var = uq3.ON_START;
                }
                if (uq3Var == null) {
                    a66.e(hr3Var.a, "no event up from ");
                    return;
                } else {
                    hr3Var.a(gr3Var, uq3Var);
                    arrayList.remove(arrayList.size() - 1);
                    vq3VarB = b(fr3Var);
                }
            }
            if (!z3) {
                g();
            }
            this.f--;
        }
    }

    public final vq3 b(fr3 fr3Var) {
        HashMap map = this.c.B;
        gc6 gc6Var = map.containsKey(fr3Var) ? ((gc6) map.get(fr3Var)).A : null;
        vq3 vq3Var = gc6Var != null ? ((hr3) gc6Var.y).a : null;
        ArrayList arrayList = this.i;
        vq3 vq3Var2 = arrayList.isEmpty() ? null : (vq3) bv0.d(1, arrayList);
        vq3 vq3Var3 = this.d;
        vq3Var3.getClass();
        if (vq3Var == null || vq3Var.compareTo(vq3Var3) >= 0) {
            vq3Var = vq3Var3;
        }
        return (vq3Var2 == null || vq3Var2.compareTo(vq3Var) >= 0) ? vq3Var : vq3Var2;
    }

    public final void c(String str) {
        if (this.b) {
            xj.E().l.getClass();
            if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
                return;
            }
            of7.g(dr0.j("Method ", str, " must be called on the main thread"));
        }
    }

    public final void d(uq3 uq3Var) {
        uq3Var.getClass();
        c("handleLifecycleEvent");
        e(uq3Var.a());
    }

    public final void e(vq3 vq3Var) {
        if (this.d == vq3Var) {
            return;
        }
        gr3 gr3Var = (gr3) this.e.get();
        vq3 vq3Var2 = this.d;
        vq3Var2.getClass();
        vq3 vq3Var3 = vq3.y;
        vq3 vq3Var4 = vq3.x;
        if (vq3Var2 == vq3Var3 && vq3Var == vq3Var4) {
            throw new IllegalStateException(("State must be at least '" + vq3.z + "' to be moved to '" + vq3Var + "' in component " + gr3Var).toString());
        }
        if (vq3Var2 == vq3Var4 && vq3Var2 != vq3Var) {
            throw new IllegalStateException(("State is '" + vq3Var4 + "' and cannot be moved to `" + vq3Var + "` in component " + gr3Var).toString());
        }
        this.d = vq3Var;
        if (this.g || this.f != 0) {
            this.h = true;
            return;
        }
        this.g = true;
        g();
        this.g = false;
        if (this.d == vq3Var4) {
            this.c = new i22();
        }
    }

    public final void f(fr3 fr3Var) {
        fr3Var.getClass();
        c("removeObserver");
        this.c.b(fr3Var);
    }

    public final void g() {
        uq3 uq3Var;
        uq3 uq3Var2;
        gr3 gr3Var = (gr3) this.e.get();
        if (gr3Var == null) {
            a66.m("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
            return;
        }
        while (true) {
            i22 i22Var = this.c;
            if (((jc6) i22Var).A != 0) {
                gc6 gc6Var = ((jc6) i22Var).x;
                gc6Var.getClass();
                vq3 vq3Var = ((hr3) gc6Var.y).a;
                gc6 gc6Var2 = ((jc6) this.c).y;
                gc6Var2.getClass();
                vq3 vq3Var2 = ((hr3) gc6Var2.y).a;
                if (vq3Var == vq3Var2 && this.d == vq3Var2) {
                    break;
                }
                this.h = false;
                vq3 vq3Var3 = this.d;
                gc6 gc6Var3 = ((jc6) this.c).x;
                gc6Var3.getClass();
                int iCompareTo = vq3Var3.compareTo(((hr3) gc6Var3.y).a);
                ArrayList arrayList = this.i;
                if (iCompareTo < 0) {
                    i22 i22Var2 = this.c;
                    fc6 fc6Var = new fc6(((jc6) i22Var2).y, ((jc6) i22Var2).x, 1);
                    ((jc6) i22Var2).z.put(fc6Var, Boolean.FALSE);
                    while (fc6Var.hasNext() && !this.h) {
                        Map.Entry entry = (Map.Entry) fc6Var.next();
                        entry.getClass();
                        fr3 fr3Var = (fr3) entry.getKey();
                        hr3 hr3Var = (hr3) entry.getValue();
                        while (hr3Var.a.compareTo(this.d) > 0 && !this.h && this.c.B.containsKey(fr3Var)) {
                            sq3 sq3Var = uq3.Companion;
                            vq3 vq3Var4 = hr3Var.a;
                            sq3Var.getClass();
                            vq3Var4.getClass();
                            int iOrdinal = vq3Var4.ordinal();
                            if (iOrdinal == 2) {
                                uq3Var2 = uq3.ON_DESTROY;
                            } else if (iOrdinal != 3) {
                                uq3Var2 = iOrdinal != 4 ? null : uq3.ON_PAUSE;
                            } else {
                                uq3Var2 = uq3.ON_STOP;
                            }
                            if (uq3Var2 == null) {
                                a66.e(hr3Var.a, "no event down from ");
                                return;
                            } else {
                                arrayList.add(uq3Var2.a());
                                hr3Var.a(gr3Var, uq3Var2);
                                arrayList.remove(arrayList.size() - 1);
                            }
                        }
                    }
                }
                gc6 gc6Var4 = ((jc6) this.c).y;
                if (!this.h && gc6Var4 != null && this.d.compareTo(((hr3) gc6Var4.y).a) > 0) {
                    i22 i22Var3 = this.c;
                    i22Var3.getClass();
                    hc6 hc6Var = new hc6(i22Var3);
                    ((jc6) i22Var3).z.put(hc6Var, Boolean.FALSE);
                    while (hc6Var.hasNext() && !this.h) {
                        Map.Entry entry2 = (Map.Entry) hc6Var.next();
                        fr3 fr3Var2 = (fr3) entry2.getKey();
                        hr3 hr3Var2 = (hr3) entry2.getValue();
                        while (hr3Var2.a.compareTo(this.d) < 0 && !this.h && this.c.B.containsKey(fr3Var2)) {
                            arrayList.add(hr3Var2.a);
                            sq3 sq3Var2 = uq3.Companion;
                            vq3 vq3Var5 = hr3Var2.a;
                            sq3Var2.getClass();
                            vq3Var5.getClass();
                            int iOrdinal2 = vq3Var5.ordinal();
                            if (iOrdinal2 == 1) {
                                uq3Var = uq3.ON_CREATE;
                            } else if (iOrdinal2 != 2) {
                                uq3Var = iOrdinal2 != 3 ? null : uq3.ON_RESUME;
                            } else {
                                uq3Var = uq3.ON_START;
                            }
                            if (uq3Var == null) {
                                a66.e(hr3Var2.a, "no event up from ");
                                return;
                            } else {
                                hr3Var2.a(gr3Var, uq3Var);
                                arrayList.remove(arrayList.size() - 1);
                            }
                        }
                    }
                }
            } else {
                break;
            }
        }
        this.h = false;
        Object obj = this.d;
        pz6 pz6Var = this.j;
        pz6Var.getClass();
        if (obj == null) {
            obj = sn2.b;
        }
        pz6Var.i(null, obj);
    }
}
