package com.swmansion.rnscreens;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.UiThreadUtil;
import defpackage.ek8;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\u0005\u0006B\t\b\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/swmansion/rnscreens/ScreenFragment;", "Luf2;", "Laf6;", "<init>", "()V", "ye6", "ze6", "react-native-screens_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class ScreenFragment extends uf2 implements af6 {
    public final fe6 t0;
    public final ArrayList u0;
    public boolean v0;
    public float w0;
    public boolean x0;
    public boolean y0;
    public boolean z0;

    public ScreenFragment() {
        this.u0 = new ArrayList();
        this.w0 = -1.0f;
        this.x0 = true;
        this.y0 = true;
        throw new IllegalStateException("Screen fragments should never be restored. Follow instructions from https://github.com/software-mansion/react-native-screens/issues/17#issuecomment-424704067 to properly configure your main activity.");
    }

    public View F(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        e0().setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        Context contextQ = q();
        if (contextQ == null) {
            return null;
        }
        ze6 ze6Var = new ze6(contextQ);
        fe6 fe6VarE0 = e0();
        ve2.x(fe6VarE0);
        ze6Var.addView(fe6VarE0);
        return ze6Var;
    }

    public final void G() {
        ((uf2) this).c0 = true;
        pe6 container = e0().getContainer();
        if (container == null || !container.c(e0().getFragmentWrapper())) {
            Context context = e0().getContext();
            if (context instanceof ReactContext) {
                int iR = t73.r(context);
                e0().getId();
                t73.n((ReactContext) context).e(new r20(iR, e0().getId(), 18));
            }
        }
        this.u0.clear();
    }

    public final void N() {
        ((uf2) this).c0 = true;
        if (this.v0) {
            this.v0 = false;
            ek8.N(e0(), f0(), g0());
        }
    }

    public final void a0() {
        Context context = e0().getContext();
        context.getClass();
        ReactContext reactContext = (ReactContext) context;
        int iR = t73.r(reactContext);
        e0().getId();
        t73.n(reactContext).e(new r20(iR, e0().getId(), 11));
    }

    public boolean b() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001d */
    /* JADX WARN: Code duplicated, block: B:12:0x001f */
    public final void b0(ye6 ye6Var, af6 af6Var) {
        boolean z;
        r20 r20Var;
        af6 fragmentWrapper;
        ScreenFragment screenFragment = (ScreenFragment) af6Var;
        if (screenFragment instanceof ScreenStackFragment) {
            ScreenStackFragment screenStackFragment = (ScreenStackFragment) screenFragment;
            int iOrdinal = ye6Var.ordinal();
            if (iOrdinal == 0) {
                z = screenStackFragment.y0;
            } else if (iOrdinal == 1) {
                z = screenStackFragment.x0;
            } else if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    c82.b();
                    return;
                } else if (screenStackFragment.x0) {
                    z = false;
                } else {
                    z = true;
                }
            } else if (screenStackFragment.y0) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                fe6 fe6VarE0 = screenStackFragment.e0();
                int iOrdinal2 = ye6Var.ordinal();
                if (iOrdinal2 == 0) {
                    screenFragment.y0 = false;
                } else if (iOrdinal2 == 1) {
                    screenFragment.x0 = false;
                } else if (iOrdinal2 == 2) {
                    screenFragment.y0 = true;
                } else {
                    if (iOrdinal2 != 3) {
                        c82.b();
                        return;
                    }
                    screenFragment.x0 = true;
                }
                int iS = t73.s(fe6VarE0);
                int iOrdinal3 = ye6Var.ordinal();
                if (iOrdinal3 == 0) {
                    r20Var = new r20(iS, fe6VarE0.getId(), 16);
                } else if (iOrdinal3 == 1) {
                    r20Var = new r20(iS, fe6VarE0.getId(), 19);
                } else if (iOrdinal3 == 2) {
                    r20Var = new r20(iS, fe6VarE0.getId(), 17);
                } else {
                    if (iOrdinal3 != 3) {
                        c82.b();
                        return;
                    }
                    r20Var = new r20(iS, fe6VarE0.getId(), 20);
                }
                Context context = e0().getContext();
                context.getClass();
                e0().getId();
                t73.n((ReactContext) context).e(r20Var);
                ArrayList arrayList = screenFragment.u0;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : arrayList) {
                    if (((pe6) obj).getScreenCount() > 0) {
                        arrayList2.add(obj);
                    }
                }
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    fe6 topScreen = ((pe6) it.next()).getTopScreen();
                    if (topScreen != null && (fragmentWrapper = topScreen.getFragmentWrapper()) != null) {
                        screenFragment.b0(ye6Var, fragmentWrapper);
                    }
                }
            }
        }
    }

    public final void c0(boolean z, float f) {
        int i;
        if (!(this instanceof ScreenStackFragment) || this.w0 == f) {
            return;
        }
        float fMax = Math.max(0.0f, Math.min(1.0f, f));
        this.w0 = fMax;
        if (fMax == 0.0f) {
            i = 1;
        } else {
            i = fMax == 1.0f ? 2 : 3;
        }
        short s = (short) i;
        ScreenStackFragment screenStackFragment = (ScreenStackFragment) this;
        pe6 container = screenStackFragment.e0().getContainer();
        boolean goingForward = container instanceof jf6 ? ((jf6) container).getGoingForward() : false;
        Context context = screenStackFragment.e0().getContext();
        context.getClass();
        ReactContext reactContext = (ReactContext) context;
        screenStackFragment.e0().getId();
        t73.n(reactContext).e(new vf6(t73.r(reactContext), screenStackFragment.e0().getId(), this.w0, z, goingForward, s));
    }

    public final void d0(boolean z) {
        this.z0 = !z;
        uf2 uf2Var = ((uf2) this).T;
        if (uf2Var != null && (uf2Var instanceof ScreenFragment) && ((ScreenFragment) uf2Var).z0) {
            return;
        }
        if (((uf2) this).x >= 7) {
            UiThreadUtil.runOnUiThread(new ir(z, this, 3));
        } else if (z) {
            b0(ye6.z, this);
            c0(true, 1.0f);
        } else {
            b0(ye6.A, this);
            c0(true, 0.0f);
        }
    }

    public final fe6 e0() {
        fe6 fe6Var = this.t0;
        if (fe6Var != null) {
            return fe6Var;
        }
        t73.J("screen");
        throw null;
    }

    public final Activity f0() {
        uf2 fragment;
        xf2 xf2VarO;
        xf2 xf2VarO2 = o();
        if (xf2VarO2 != null) {
            return xf2VarO2;
        }
        Context context = e0().getContext();
        if (context instanceof ReactContext) {
            ReactContext reactContext = (ReactContext) context;
            if (reactContext.getCurrentActivity() != null) {
                return reactContext.getCurrentActivity();
            }
        }
        for (ViewParent container = e0().getContainer(); container != null; container = container.getParent()) {
            if ((container instanceof fe6) && (fragment = ((fe6) container).getFragment()) != null && (xf2VarO = fragment.o()) != null) {
                return xf2VarO;
            }
        }
        return null;
    }

    public final ReactContext g0() {
        if (q() instanceof ReactContext) {
            Context contextQ = q();
            contextQ.getClass();
            return (ReactContext) contextQ;
        }
        if (e0().getContext() instanceof ReactContext) {
            Context context = e0().getContext();
            context.getClass();
            return (ReactContext) context;
        }
        for (ViewParent container = e0().getContainer(); container != null; container = container.getParent()) {
            if (container instanceof fe6) {
                fe6 fe6Var = (fe6) container;
                if (fe6Var.getContext() instanceof ReactContext) {
                    Context context2 = fe6Var.getContext();
                    context2.getClass();
                    return (ReactContext) context2;
                }
            }
        }
        return null;
    }

    public void i() {
        xf2 xf2VarO = o();
        if (xf2VarO == null) {
            this.v0 = true;
        } else {
            ek8.N(e0(), xf2VarO, g0());
        }
    }

    public ScreenFragment(fe6 fe6Var) {
        fe6Var.getClass();
        this.u0 = new ArrayList();
        this.w0 = -1.0f;
        this.x0 = true;
        this.y0 = true;
        this.t0 = fe6Var;
    }
}
