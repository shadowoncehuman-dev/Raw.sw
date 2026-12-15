package defpackage;

import com.facebook.react.bridge.ReactApplicationContext;
import java.lang.ref.WeakReference;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class nu7 implements pj2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ su7 y;

    public /* synthetic */ nu7(su7 su7Var, int i) {
        this.x = i;
        this.y = su7Var;
    }

    public final Object invoke() {
        switch (this.x) {
            case 0:
                gu7 gu7Var = gu7.a;
                mh appContext = this.y.getAppContext();
                appContext.getClass();
                synchronized (gu7Var) {
                    try {
                        ReactApplicationContext reactApplicationContextF = appContext.b.f();
                        if (reactApplicationContextF == null) {
                            throw new yv1();
                        }
                        gu7.c = new w35(appContext);
                        if (gu7.h == null) {
                            gu7.h = new no(appContext);
                        }
                        if (gu7.i == null) {
                            gu7.i = new nc1(reactApplicationContextF);
                        } else {
                            mh mhVar = (mh) gu7.b.get();
                            if (!t73.d(mhVar != null ? mhVar.b.f() : null, appContext.b.f())) {
                                ((pp6) gu7.c().C).k();
                                gu7.i = new nc1(reactApplicationContextF);
                            }
                        }
                        gu7.b = new WeakReference(appContext);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return Unit.INSTANCE;
            default:
                gu7 gu7Var2 = gu7.a;
                this.y.getAppContext().getClass();
                w35 w35Var = gu7.c;
                if (w35Var == null) {
                    t73.J("pictureInPicture");
                    throw null;
                }
                if (w35Var.A) {
                    w35Var.i(null);
                }
                w35Var.D.clear();
                w35Var.j();
                gu7.j.clear();
                return Unit.INSTANCE;
        }
    }
}
