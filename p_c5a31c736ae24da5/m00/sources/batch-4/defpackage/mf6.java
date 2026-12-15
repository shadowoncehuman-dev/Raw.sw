package defpackage;

import android.graphics.RectF;
import android.os.Build;
import com.swmansion.rnscreens.ScreenStackFragment;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class mf6 extends f38 {
    public final /* synthetic */ int a = 1;
    public final Object b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mf6(i57 i57Var) {
        super(0);
        this.c = i57Var;
        this.b = new HashMap();
    }

    public final void onEnd(m38 m38Var) {
        int i = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (i) {
            case 0:
                if ((m38Var.a.d() & 8) != 0) {
                    fe6 fe6Var = ((so6) obj).x;
                    po6 sheetAnimationCoordinator$react_native_screens_release = fe6Var.getSheetAnimationCoordinator$react_native_screens_release();
                    sheetAnimationCoordinator$react_native_screens_release.b = Math.max(0, sheetAnimationCoordinator$react_native_screens_release.b - 1);
                    we6 footer = fe6Var.getFooter();
                    if (footer != null) {
                        footer.z = false;
                    }
                }
                ((ScreenStackFragment) obj2).e0().d();
                return;
            default:
                ArrayList arrayList = ((i57) obj2).b;
                if ((m38Var.a.d() & 519) != 0) {
                    ((HashMap) obj).remove(m38Var);
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        ae5 ae5Var = (ae5) arrayList.get(size);
                        int i2 = ae5Var.c;
                        boolean z = i2 > 0;
                        int i3 = i2 - 1;
                        ae5Var.c = i3;
                        if (z && i3 == 0) {
                            ArrayList arrayList2 = ae5Var.a;
                            int size2 = arrayList2.size() - 1;
                            if (size2 >= 0) {
                                throw d37.h(size2, arrayList2);
                            }
                        }
                    }
                    return;
                }
                return;
        }
    }

    public final void onPrepare(m38 m38Var) {
        switch (this.a) {
            case 0:
                m38Var.getClass();
                super.onPrepare(m38Var);
                if ((m38Var.a.d() & 8) != 0) {
                    fe6 fe6Var = ((so6) this.b).x;
                    po6 sheetAnimationCoordinator$react_native_screens_release = fe6Var.getSheetAnimationCoordinator$react_native_screens_release();
                    sheetAnimationCoordinator$react_native_screens_release.b++;
                    sheetAnimationCoordinator$react_native_screens_release.d();
                    we6 footer = fe6Var.getFooter();
                    if (footer != null) {
                        footer.z = true;
                    }
                }
                break;
            default:
                ArrayList arrayList = ((i57) this.c).b;
                if ((m38Var.a.d() & 519) != 0) {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        ((ae5) arrayList.get(size)).c++;
                    }
                }
                break;
        }
    }

    public final h48 onProgress(h48 h48Var, List list) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                h48Var.getClass();
                list.getClass();
                if (Build.VERSION.SDK_INT >= 30) {
                    ((so6) obj).d(h48Var);
                }
                return h48Var;
            default:
                ArrayList arrayList = ((i57) this.c).b;
                RectF rectF = new RectF(1.0f, 1.0f, 1.0f, 1.0f);
                for (int size = list.size() - 1; size >= 0; size--) {
                    m38 m38Var = (m38) list.get(size);
                    Integer num = (Integer) ((HashMap) obj).get(m38Var);
                    if (num != null) {
                        int iIntValue = num.intValue();
                        float fA = m38Var.a.a();
                        if ((iIntValue & 1) != 0) {
                            rectF.left = fA;
                        }
                        if ((iIntValue & 2) != 0) {
                            rectF.top = fA;
                        }
                        if ((iIntValue & 4) != 0) {
                            rectF.right = fA;
                        }
                        if ((iIntValue & 8) != 0) {
                            rectF.bottom = fA;
                        }
                    }
                }
                n53.b(h48Var.a.h(519), h48Var.a.h(64));
                for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                    ArrayList arrayList2 = ((ae5) arrayList.get(size2)).a;
                    int size3 = arrayList2.size() - 1;
                    if (size3 >= 0) {
                        throw d37.h(size3, arrayList2);
                    }
                }
                return h48Var;
        }
    }

    public e38 onStart(m38 m38Var, e38 e38Var) {
        switch (this.a) {
            case 1:
                if ((m38Var.a.d() & 519) != 0) {
                    n53 n53Var = e38Var.b;
                    n53 n53Var2 = e38Var.a;
                    int i = n53Var.a != n53Var2.a ? 1 : 0;
                    if (n53Var.b != n53Var2.b) {
                        i |= 2;
                    }
                    if (n53Var.c != n53Var2.c) {
                        i |= 4;
                    }
                    if (n53Var.d != n53Var2.d) {
                        i |= 8;
                    }
                    ((HashMap) this.b).put(m38Var, Integer.valueOf(i));
                }
                break;
        }
        return e38Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mf6(so6 so6Var, ScreenStackFragment screenStackFragment) {
        super(0);
        this.b = so6Var;
        this.c = screenStackFragment;
    }
}
