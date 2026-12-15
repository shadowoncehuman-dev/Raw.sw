package defpackage;

import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.sidesheet.SideSheetBehavior;
import expo.modules.notifications.service.NotificationsService;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class f40 {
    public final /* synthetic */ int a;
    public int b;
    public boolean c;
    public Object d;
    public Object e;

    public f40(int i) {
        this.a = i;
        switch (i) {
            case 3:
                break;
            default:
                this.d = new Object();
                this.e = new ok(0);
                break;
        }
    }

    public f40 a() {
        lq7.f("execute parameter required", ((c16) this.d) != null);
        return new f40(this, (v22[]) this.e, this.c, this.b);
    }

    public void b(int i) {
        switch (this.a) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.e;
                WeakReference weakReference = bottomSheetBehavior.X;
                if (weakReference != null && weakReference.get() != null) {
                    this.b = i;
                    if (!this.c) {
                        ((View) bottomSheetBehavior.X.get()).postOnAnimation((c7) this.d);
                        this.c = true;
                    }
                    break;
                }
                break;
            default:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.e;
                WeakReference weakReference2 = sideSheetBehavior.p;
                if (weakReference2 != null && weakReference2.get() != null) {
                    this.b = i;
                    if (!this.c) {
                        ((View) sideSheetBehavior.p.get()).postOnAnimation((h35) this.d);
                        this.c = true;
                    }
                    break;
                }
                break;
        }
    }

    public hj6 c(Object obj) {
        hj6 hj6Var;
        synchronized (this.d) {
            try {
                int iD = d();
                hj6Var = new hj6(iD, obj);
                if (this.c) {
                    hj6Var.n();
                } else {
                    ((ok) this.e).put(Integer.valueOf(iD), hj6Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return hj6Var;
    }

    public int d() {
        int i;
        synchronized (this.d) {
            i = this.b;
            this.b = i + 1;
        }
        return i;
    }

    public void e(int i, vk6 vk6Var) {
        synchronized (this.d) {
            try {
                hj6 hj6Var = (hj6) ((ok) this.e).remove(Integer.valueOf(i));
                if (hj6Var != null) {
                    if (hj6Var.F.getClass() == vk6.class) {
                        hj6Var.k(vk6Var);
                    } else {
                        q40.I("SequencedFutureManager", "Type mismatch, expected " + hj6Var.F.getClass() + ", but was " + vk6.class);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public f40(f40 f40Var, v22[] v22VarArr, boolean z, int i) {
        this.a = 4;
        this.e = f40Var;
        this.d = v22VarArr;
        boolean z2 = false;
        if (v22VarArr != null && z) {
            z2 = true;
        }
        this.c = z2;
        this.b = i;
    }

    public f40(SideSheetBehavior sideSheetBehavior) {
        this.a = 2;
        this.e = sideSheetBehavior;
        this.d = new h35(16, this);
    }

    public f40(BottomSheetBehavior bottomSheetBehavior) {
        this.a = 0;
        this.e = bottomSheetBehavior;
        this.d = new c7(7, this);
    }
}
