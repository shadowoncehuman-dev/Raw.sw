package defpackage;

import com.facebook.imageutils.JfifUtil;
import com.facebook.react.runtime.ReactHostImpl;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class bp5 implements pt0 {
    public final /* synthetic */ int a;

    public /* synthetic */ bp5(int i) {
        this.a = i;
    }

    @Override // defpackage.pt0
    public final Object a(o77 o77Var) {
        switch (this.a) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                AtomicInteger atomicInteger = ReactHostImpl.y;
                Object objD = o77Var.d();
                if (objD != null) {
                    return ((hp5) objD).a;
                }
                a66.m("Required value was null.");
                return null;
            default:
                o77 o77Var2 = o77.g;
                if (!o77Var.e()) {
                    return o77Var.f() ? ra4.w(o77Var.c()) : o77.g;
                }
                o77 o77Var3 = o77.j;
                o77Var3.getClass();
                return o77Var3;
        }
    }
}
