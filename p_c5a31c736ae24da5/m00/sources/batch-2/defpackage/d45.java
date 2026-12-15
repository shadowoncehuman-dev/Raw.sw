package defpackage;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.common.time.RealtimeSinceBootClock;
import com.facebook.fresco.animation.factory.AnimatedFactoryV2Impl;
import java.lang.reflect.Constructor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d45 implements i37 {
    public final Context a;
    public final t13 b;
    public final oc7 c;

    public d45(Context context, pm4 pm4Var) {
        nc1 nc1Var;
        i71 i71Var;
        w13 w13Var = w13.q;
        q58.v(w13Var, "ImagePipelineFactory was not initialized!");
        this.a = context;
        this.b = w13Var.c();
        oc7 oc7Var = new oc7(3);
        this.c = oc7Var;
        Resources resources = context.getResources();
        synchronized (nc1.class) {
            try {
                if (nc1.D == null) {
                    nc1.D = new nc1(0);
                }
                nc1Var = nc1.D;
            } catch (Throwable th) {
                throw th;
            }
        }
        v13 v13Var = w13Var.b;
        if (w13Var.p == null) {
            k45 k45VarD = w13Var.d();
            r57 r57Var = v13Var.g;
            cj2 cj2Var = v13Var.t;
            uv0 uv0VarA = w13Var.a();
            cj2Var.getClass();
            if (!vl8.d) {
                try {
                    Class cls = Boolean.TYPE;
                    Class cls2 = Integer.TYPE;
                    Constructor constructor = AnimatedFactoryV2Impl.class.getConstructor(k45.class, qw1.class, uv0.class, cls, cls, cls2, cls2, uj6.class, cls, uh2.class, cls, qb.class);
                    Boolean bool = Boolean.FALSE;
                    Object objNewInstance = constructor.newInstance(k45VarD, r57Var, uv0VarA, bool, bool, 30, 1000, null, bool, null, bool, null);
                    objNewInstance.getClass();
                    vl8.e = (AnimatedFactoryV2Impl) objNewInstance;
                } catch (Throwable unused) {
                }
                if (vl8.e != null) {
                    vl8.d = true;
                }
            }
            w13Var.p = vl8.e;
        }
        AnimatedFactoryV2Impl animatedFactoryV2Impl = w13Var.p;
        if (animatedFactoryV2Impl == null) {
            i71Var = null;
        } else {
            if (animatedFactoryV2Impl.m == null) {
                mb mbVar = new mb(0);
                uj6 uj6Var = animatedFactoryV2Impl.h;
                uj6 ta1Var = uj6Var == null ? new ta1((ExecutorService) ((r57) animatedFactoryV2Impl.b).z) : uj6Var;
                mb mbVar2 = new mb(1);
                if (animatedFactoryV2Impl.k == null) {
                    animatedFactoryV2Impl.k = new j18(3, animatedFactoryV2Impl);
                }
                j18 j18Var = animatedFactoryV2Impl.k;
                j18Var.getClass();
                if (qk7.y == null) {
                    qk7.y = new qk7();
                }
                qk7 qk7Var = qk7.y;
                qk7Var.getClass();
                RealtimeSinceBootClock realtimeSinceBootClock = RealtimeSinceBootClock.get();
                realtimeSinceBootClock.getClass();
                animatedFactoryV2Impl.m = new i71(j18Var, qk7Var, ta1Var, realtimeSinceBootClock, animatedFactoryV2Impl.a, animatedFactoryV2Impl.c, mbVar, mbVar2, new l71(2, Boolean.valueOf(animatedFactoryV2Impl.e)), new l71(2, Boolean.valueOf(animatedFactoryV2Impl.d)), new l71(2, Integer.valueOf(animatedFactoryV2Impl.f)), new l71(2, Integer.valueOf(animatedFactoryV2Impl.g)), animatedFactoryV2Impl.i, animatedFactoryV2Impl.j);
            }
            i71Var = animatedFactoryV2Impl.m;
        }
        ra4 ra4Var = w13Var.b.t.y ? new ra4(12) : null;
        if (qk7.y == null) {
            qk7.y = new qk7();
        }
        qk7 qk7Var2 = qk7.y;
        ma4 ma4Var = this.b.f;
        l71 l71Var = (l71) pm4Var.y;
        oc7Var.b = resources;
        oc7Var.c = nc1Var;
        oc7Var.d = i71Var;
        oc7Var.e = ra4Var;
        oc7Var.f = qk7Var2;
        oc7Var.g = ma4Var;
        oc7Var.h = l71Var;
    }

    @Override // defpackage.i37
    public final Object get() {
        return new c45(this.a, this.c, this.b);
    }
}
