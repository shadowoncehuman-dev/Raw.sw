package defpackage;

import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import com.testranker.android.R;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class jh2 extends fh2 {
    public final void a(View view, Object obj) {
        ((ze7) obj).b(view);
    }

    public final void b(Object obj, ArrayList arrayList) {
        ze7 ze7Var = (ze7) obj;
        if (ze7Var == null) {
            return;
        }
        int i = 0;
        if (ze7Var instanceof ff7) {
            ff7 ff7Var = (ff7) ze7Var;
            int size = ff7Var.c0.size();
            while (i < size) {
                b(ff7Var.R(i), arrayList);
                i++;
            }
            return;
        }
        if (fh2.i(ze7Var.B) && fh2.i(ze7Var.C)) {
            int size2 = arrayList.size();
            while (i < size2) {
                ze7Var.b((View) arrayList.get(i));
                i++;
            }
        }
    }

    public final void c(Object obj) {
        ((xe7) obj).h();
    }

    public final void d(Object obj, e eVar) {
        xe7 xe7Var = (xe7) obj;
        xe7Var.g = eVar;
        if (!xe7Var.b) {
            xe7Var.d = 2;
        } else {
            xe7Var.i();
            xe7Var.e.a(0.0f);
        }
    }

    public final void e(ViewGroup viewGroup, Object obj) {
        df7.a(viewGroup, (ze7) obj);
    }

    public final boolean f(Object obj) {
        return obj instanceof ze7;
    }

    public final Object g(Object obj) {
        if (obj != null) {
            return ((ze7) obj).k();
        }
        return null;
    }

    public final Object h(ViewGroup viewGroup, Object obj) {
        ze7 ze7Var = (ze7) obj;
        ArrayList arrayList = df7.c;
        if (!arrayList.contains(viewGroup) && viewGroup.isLaidOut() && Build.VERSION.SDK_INT >= 34) {
            if (ze7Var.v()) {
                arrayList.add(viewGroup);
                ze7 ze7VarK = ze7Var.k();
                ff7 ff7Var = new ff7();
                ff7Var.Q(ze7VarK);
                df7.c(viewGroup, ff7Var);
                viewGroup.setTag(R.id.transition_current_scene, null);
                cf7 cf7Var = new cf7();
                cf7Var.x = ff7Var;
                cf7Var.y = viewGroup;
                viewGroup.addOnAttachStateChangeListener(cf7Var);
                viewGroup.getViewTreeObserver().addOnPreDrawListener(cf7Var);
                viewGroup.invalidate();
                xe7 xe7Var = new xe7(ff7Var);
                ((ze7) ff7Var).W = xe7Var;
                ff7Var.a(xe7Var);
                return ((ze7) ff7Var).W;
            }
            p70.s("The Transition must support seeking.");
        }
        return null;
    }

    public final boolean j() {
        return true;
    }

    public final boolean k(Object obj) {
        boolean zV = ((ze7) obj).v();
        if (!zV) {
            Log.v("FragmentManager", "Predictive back not available for AndroidX Transition " + obj + ". Please enable seeking support for the designated transition by overriding isSeekingSupported().");
        }
        return zV;
    }

    public final Object l(Object obj, Object obj2) {
        ze7 ze7Var = (ze7) obj;
        ze7 ze7Var2 = (ze7) obj2;
        if (ze7Var == null || ze7Var2 == null) {
            if (ze7Var != null) {
                return ze7Var;
            }
            if (ze7Var2 != null) {
                return ze7Var2;
            }
            return null;
        }
        ff7 ff7Var = new ff7();
        ff7Var.Q(ze7Var);
        ff7Var.Q(ze7Var2);
        ff7Var.U(1);
        return ff7Var;
    }

    public final Object m(Object obj, Object obj2) {
        ff7 ff7Var = new ff7();
        if (obj != null) {
            ff7Var.Q((ze7) obj);
        }
        ff7Var.Q((ze7) obj2);
        return ff7Var;
    }

    public final void n(Object obj, View view, ArrayList arrayList) {
        ((ze7) obj).a(new gh2(view, arrayList));
    }

    public final void o(Object obj, Object obj2, ArrayList arrayList) {
        ((ze7) obj).a(new hh2(this, obj2, arrayList));
    }

    public final void p(Object obj, float f) {
        xe7 xe7Var = (xe7) obj;
        boolean z = xe7Var.b;
        if (z) {
            ff7 ff7Var = xe7Var.h;
            long j = ((ze7) ff7Var).V;
            long j2 = (long) (f * j);
            if (j2 == 0) {
                j2 = 1;
            }
            if (j2 == j) {
                j2 = j - 1;
            }
            if (xe7Var.e != null) {
                a66.m("setCurrentPlayTimeMillis() called after animation has been started");
                return;
            }
            long j3 = xe7Var.a;
            if (j2 == j3 || !z) {
                return;
            }
            if (!xe7Var.c) {
                if (j2 == 0 && j3 > 0) {
                    j2 = -1;
                } else if (j2 == j && j3 < j) {
                    j2 = j + 1;
                }
                if (j2 != j3) {
                    ff7Var.H(j2, j3);
                    xe7Var.a = j2;
                }
            }
            qi2 qi2Var = xe7Var.f;
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            int i = (qi2Var.y + 1) % 20;
            qi2Var.y = i;
            ((long[]) qi2Var.z)[i] = jCurrentAnimationTimeMillis;
            ((float[]) qi2Var.A)[i] = j2;
        }
    }

    public final void r(uf2 uf2Var, Object obj, yc0 yc0Var, Runnable runnable) {
        s(obj, yc0Var, null, runnable);
    }

    public final void s(Object obj, yc0 yc0Var, ta taVar, Runnable runnable) {
        ze7 ze7Var = (ze7) obj;
        fm fmVar = new fm(taVar, ze7Var, runnable, 4);
        synchronized (yc0Var) {
            while (yc0Var.c) {
                try {
                    try {
                        yc0Var.wait();
                    } catch (InterruptedException unused) {
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (yc0Var.b != fmVar) {
                yc0Var.b = fmVar;
                if (yc0Var.a) {
                    Runnable runnable2 = (Runnable) fmVar.y;
                    ze7 ze7Var2 = (ze7) fmVar.z;
                    Runnable runnable3 = (Runnable) fmVar.A;
                    if (runnable2 == null) {
                        ze7Var2.cancel();
                        runnable3.run();
                    } else {
                        runnable2.run();
                    }
                }
            }
        }
        ze7Var.a(new ih2(runnable));
    }

    public final void u(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        ze7 ze7Var = (ze7) obj;
        int i = 0;
        if (ze7Var instanceof ff7) {
            ff7 ff7Var = (ff7) ze7Var;
            int size = ff7Var.c0.size();
            while (i < size) {
                u(ff7Var.R(i), arrayList, arrayList2);
                i++;
            }
            return;
        }
        if (fh2.i(ze7Var.B)) {
            ArrayList arrayList3 = ze7Var.C;
            if (arrayList3.size() == arrayList.size() && arrayList3.containsAll(arrayList)) {
                int size2 = arrayList2 == null ? 0 : arrayList2.size();
                while (i < size2) {
                    ze7Var.b((View) arrayList2.get(i));
                    i++;
                }
                for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                    ze7Var.D((View) arrayList.get(size3));
                }
            }
        }
    }

    public final void q(Object obj) {
    }

    public final void t(ArrayList arrayList, ArrayList arrayList2) {
    }
}
