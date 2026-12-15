package defpackage;

import android.graphics.drawable.ColorDrawable;
import java.lang.ref.WeakReference;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class p30 extends bv4 {
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p30(wl0 wl0Var) {
        super(vl0.x);
        this.b = 1;
        this.c = wl0Var;
    }

    public void a(wj3 wj3Var, Object obj, Object obj2) {
        WeakReference onStackHeaderSubviewChangeListener$react_native_screens_release;
        qw6 qw6Var;
        int i = this.b;
        Object obj3 = this.c;
        switch (i) {
            case 0:
                wj3Var.getClass();
                if (!t73.d(obj, obj2)) {
                    q30 q30Var = (q30) obj3;
                    q30Var.m = true;
                    q30Var.invalidateSelf();
                }
                break;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                wj3Var.getClass();
                if (((vl0) obj) != ((vl0) obj2)) {
                    ((wl0) obj3).a();
                }
                break;
            case 2:
            default:
                super.a(wj3Var, obj, obj2);
                break;
            case 3:
                wj3Var.getClass();
                ((je2) obj3).h.f = (me2) obj2;
                break;
            case 4:
                wj3Var.getClass();
                if (((yw6) obj) != ((yw6) obj2) && (onStackHeaderSubviewChangeListener$react_native_screens_release = ((xw6) obj3).getOnStackHeaderSubviewChangeListener$react_native_screens_release()) != null && (qw6Var = (qw6) onStackHeaderSubviewChangeListener$react_native_screens_release.get()) != null) {
                    qw6Var.m(2);
                    break;
                }
                break;
            case 5:
                k67 k67Var = (k67) obj3;
                wj3Var.getClass();
                if (((Boolean) obj2).booleanValue() != ((Boolean) obj).booleanValue()) {
                    k67Var.i(null);
                    k67Var.getInvalidationFlags$react_native_screens_release().b = true;
                    k67Var.post(new c7(28, k67Var));
                }
                break;
            case 6:
                wj3Var.getClass();
                Integer num = (Integer) obj2;
                if (!t73.d(num, (Integer) obj)) {
                    ((m67) obj3).B.setBackground(num != null ? new ColorDrawable(num.intValue()) : null);
                }
                break;
        }
    }

    public void b(wj3 wj3Var) {
        switch (this.b) {
            case 2:
                wj3Var.getClass();
                if (((ve1) this.c).a) {
                    a66.m("Cannot modify readonly DescriptorRendererOptions");
                    break;
                }
                break;
            default:
                super.b(wj3Var);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p30(int i, Object obj) {
        super(null);
        this.b = i;
        this.c = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p30(xw6 xw6Var) {
        super(yw6.x);
        this.b = 4;
        this.c = xw6Var;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public p30(k67 k67Var) {
        this.b = 5;
        Boolean bool = Boolean.FALSE;
        this.c = k67Var;
        super(bool);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p30(Object obj, ve1 ve1Var) {
        super(obj);
        this.b = 2;
        this.c = ve1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p30(q30 q30Var) {
        super(t30.y);
        this.b = 0;
        this.c = q30Var;
    }
}
