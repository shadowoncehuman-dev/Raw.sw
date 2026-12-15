package defpackage;

import android.graphics.drawable.Drawable;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UIManagerListener;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class qw6 extends uu5 implements UIManagerListener {
    public static final /* synthetic */ wj3[] h0;
    public final pw6 A;
    public final pw6 B;
    public final pw6 C;
    public final pw6 D;
    public final pw6 E;
    public final pw6 F;
    public final pw6 G;
    public final pw6 H;
    public final pw6 I;
    public final pw6 J;
    public final pw6 K;
    public final pw6 L;
    public final pw6 M;
    public final pw6 N;
    public final pw6 O;
    public final pw6 P;
    public String Q;
    public String R;
    public final hd5 S;
    public Map T;
    public Map U;
    public Map V;
    public final pw6 W;
    public final pw6 a0;
    public final pw6 b0;
    public final pw6 c0;
    public final wl6 d0;
    public rw6 e0;
    public final ip6 f0;
    public boolean g0;
    public final z97 x;
    public tw6 y;
    public int z;

    static {
        ji4 ji4Var = new ji4(qw6.class, "type", "getType()Lcom/swmansion/rnscreens/gamma/stack/header/config/StackHeaderType;", 0);
        jz5 jz5Var = iz5.a;
        h0 = new wj3[]{jz5Var.d(ji4Var), pa3.e(qw6.class, "title", "getTitle()Ljava/lang/String;", 0, jz5Var), pa3.e(qw6.class, "hidden", "getHidden()Z", 0, jz5Var), pa3.e(qw6.class, "transparent", "getTransparent()Z", 0, jz5Var), pa3.e(qw6.class, "backButtonHidden", "getBackButtonHidden()Z", 0, jz5Var), pa3.e(qw6.class, "backButtonTintColorNormal", "getBackButtonTintColorNormal()Ljava/lang/Integer;", 0, jz5Var), pa3.e(qw6.class, "backButtonTintColorPressed", "getBackButtonTintColorPressed()Ljava/lang/Integer;", 0, jz5Var), pa3.e(qw6.class, "backButtonTintColorFocused", "getBackButtonTintColorFocused()Ljava/lang/Integer;", 0, jz5Var), pa3.e(qw6.class, "backButtonIcon", "getBackButtonIcon()Landroid/graphics/drawable/Drawable;", 0, jz5Var), pa3.e(qw6.class, "scrollFlagScroll", "getScrollFlagScroll()Z", 0, jz5Var), pa3.e(qw6.class, "scrollFlagEnterAlways", "getScrollFlagEnterAlways()Z", 0, jz5Var), pa3.e(qw6.class, "scrollFlagEnterAlwaysCollapsed", "getScrollFlagEnterAlwaysCollapsed()Z", 0, jz5Var), pa3.e(qw6.class, "scrollFlagExitUntilCollapsed", "getScrollFlagExitUntilCollapsed()Z", 0, jz5Var), pa3.e(qw6.class, "scrollFlagSnap", "getScrollFlagSnap()Z", 0, jz5Var), pa3.e(qw6.class, "toolbarMenu", "getToolbarMenu()Lcom/swmansion/rnscreens/gamma/stack/header/toolbar/StackHeaderToolbarMenuConfig;", 0, jz5Var), pa3.e(qw6.class, "toolbarMenuGroupDividerEnabled", "getToolbarMenuGroupDividerEnabled()Z", 0, jz5Var), pa3.e(qw6.class, "backgroundSubview", "getBackgroundSubview()Lcom/swmansion/rnscreens/gamma/stack/header/subview/StackHeaderSubview;", 0, jz5Var), pa3.e(qw6.class, "leadingSubview", "getLeadingSubview()Lcom/swmansion/rnscreens/gamma/stack/header/subview/StackHeaderSubview;", 0, jz5Var), pa3.e(qw6.class, "centerSubview", "getCenterSubview()Lcom/swmansion/rnscreens/gamma/stack/header/subview/StackHeaderSubview;", 0, jz5Var), pa3.e(qw6.class, "trailingSubview", "getTrailingSubview()Lcom/swmansion/rnscreens/gamma/stack/header/subview/StackHeaderSubview;", 0, jz5Var)};
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [nw6] */
    /* JADX WARN: Type inference failed for: r4v27, types: [nw6] */
    public qw6(z97 z97Var) {
        super(z97Var);
        this.x = z97Var;
        UIManager uIManagerT = t73.t(z97Var);
        if (uIManagerT == null) {
            a66.m("[RNScreens] UIManager must not be null");
            throw null;
        }
        uIManagerT.addUIManagerEventListener(this);
        int i = yh7.c;
        this.z = 63;
        this.A = new pw6(this, 10);
        this.B = new pw6(this, 12);
        this.C = new pw6(this, 13);
        this.D = new pw6(this, 14);
        this.E = new pw6(this, 15);
        this.F = new pw6(this, 16, false);
        this.G = new pw6(this, 17, false);
        this.H = new pw6(this, 18, false);
        this.I = new pw6(this, 19, false);
        this.J = new pw6(this, 0);
        this.K = new pw6(this, 1);
        this.L = new pw6(this, 2);
        this.M = new pw6(this, 3);
        this.N = new pw6(this, 4);
        dr1 dr1Var = dr1.x;
        this.O = new pw6(new fx6(dr1Var, dr1Var), this);
        this.P = new pw6(this, 6);
        this.S = new hd5();
        er1 er1Var = er1.x;
        this.T = er1Var;
        this.U = er1Var;
        this.V = er1Var;
        this.W = new pw6(this, 7, false);
        this.a0 = new pw6(this, 8, false);
        this.b0 = new pw6(this, 9, false);
        this.c0 = new pw6(this, 11, false);
        this.d0 = new wl6(true);
        this.f0 = new ip6(new Object() { // from class: nw6
        }, new Object() { // from class: nw6
        });
    }

    private final List<xw6> getListOfSubviews() {
        return zk.c0(new xw6[]{getBackgroundSubview(), getLeadingSubview(), getCenterSubview(), getTrailingSubview()});
    }

    private void setBackgroundSubview(xw6 xw6Var) {
        this.W.c(h0[16], xw6Var);
    }

    private void setCenterSubview(xw6 xw6Var) {
        this.b0.c(h0[18], xw6Var);
    }

    private void setLeadingSubview(xw6 xw6Var) {
        this.a0.c(h0[17], xw6Var);
    }

    private void setTrailingSubview(xw6 xw6Var) {
        this.c0.c(h0[19], xw6Var);
    }

    public final void didDispatchMountItems(UIManager uIManager) {
        uIManager.getClass();
    }

    public final void didMountItems(UIManager uIManager) {
        uIManager.getClass();
        this.g0 = false;
        k();
    }

    public final void didScheduleMountItems(UIManager uIManager) {
        uIManager.getClass();
    }

    public final String getBackButtonDrawableIconResourceName$react_native_screens_release() {
        return this.Q;
    }

    public boolean getBackButtonHidden() {
        wj3 wj3Var = h0[4];
        pw6 pw6Var = this.E;
        pw6Var.getClass();
        wj3Var.getClass();
        return ((Boolean) ((bv4) pw6Var).a).booleanValue();
    }

    public Drawable getBackButtonIcon() {
        wj3 wj3Var = h0[8];
        pw6 pw6Var = this.I;
        pw6Var.getClass();
        wj3Var.getClass();
        return (Drawable) ((bv4) pw6Var).a;
    }

    public final String getBackButtonImageIconUri$react_native_screens_release() {
        return this.R;
    }

    public Integer getBackButtonTintColorFocused() {
        wj3 wj3Var = h0[7];
        pw6 pw6Var = this.H;
        pw6Var.getClass();
        wj3Var.getClass();
        return (Integer) ((bv4) pw6Var).a;
    }

    public Integer getBackButtonTintColorNormal() {
        wj3 wj3Var = h0[5];
        pw6 pw6Var = this.F;
        pw6Var.getClass();
        wj3Var.getClass();
        return (Integer) ((bv4) pw6Var).a;
    }

    public Integer getBackButtonTintColorPressed() {
        wj3 wj3Var = h0[6];
        pw6 pw6Var = this.G;
        pw6Var.getClass();
        wj3Var.getClass();
        return (Integer) ((bv4) pw6Var).a;
    }

    public xw6 getBackgroundSubview() {
        wj3 wj3Var = h0[16];
        pw6 pw6Var = this.W;
        pw6Var.getClass();
        wj3Var.getClass();
        return (xw6) ((bv4) pw6Var).a;
    }

    public xw6 getCenterSubview() {
        wj3 wj3Var = h0[18];
        pw6 pw6Var = this.b0;
        pw6Var.getClass();
        wj3Var.getClass();
        return (xw6) ((bv4) pw6Var).a;
    }

    public final int getConfigSubviewsCount$react_native_screens_release() {
        return getListOfSubviews().size();
    }

    public final rw6 getEventEmitter$react_native_screens_release() {
        rw6 rw6Var = this.e0;
        if (rw6Var != null) {
            return rw6Var;
        }
        t73.J("eventEmitter");
        throw null;
    }

    public boolean getHidden() {
        wj3 wj3Var = h0[2];
        pw6 pw6Var = this.C;
        pw6Var.getClass();
        wj3Var.getClass();
        return ((Boolean) ((bv4) pw6Var).a).booleanValue();
    }

    /* JADX INFO: renamed from: getInvalidationFlags-2a6ZA60, reason: not valid java name */
    public int m1getInvalidationFlags2a6ZA60() {
        return this.z;
    }

    public xw6 getLeadingSubview() {
        wj3 wj3Var = h0[17];
        pw6 pw6Var = this.a0;
        pw6Var.getClass();
        wj3Var.getClass();
        return (xw6) ((bv4) pw6Var).a;
    }

    public final z97 getReactContext() {
        return this.x;
    }

    public boolean getScrollFlagEnterAlways() {
        wj3 wj3Var = h0[10];
        pw6 pw6Var = this.K;
        pw6Var.getClass();
        wj3Var.getClass();
        return ((Boolean) ((bv4) pw6Var).a).booleanValue();
    }

    public boolean getScrollFlagEnterAlwaysCollapsed() {
        wj3 wj3Var = h0[11];
        pw6 pw6Var = this.L;
        pw6Var.getClass();
        wj3Var.getClass();
        return ((Boolean) ((bv4) pw6Var).a).booleanValue();
    }

    public boolean getScrollFlagExitUntilCollapsed() {
        wj3 wj3Var = h0[12];
        pw6 pw6Var = this.M;
        pw6Var.getClass();
        wj3Var.getClass();
        return ((Boolean) ((bv4) pw6Var).a).booleanValue();
    }

    public boolean getScrollFlagScroll() {
        wj3 wj3Var = h0[9];
        pw6 pw6Var = this.J;
        pw6Var.getClass();
        wj3Var.getClass();
        return ((Boolean) ((bv4) pw6Var).a).booleanValue();
    }

    public boolean getScrollFlagSnap() {
        wj3 wj3Var = h0[13];
        pw6 pw6Var = this.N;
        pw6Var.getClass();
        wj3Var.getClass();
        return ((Boolean) ((bv4) pw6Var).a).booleanValue();
    }

    public final zz6 getStateWrapper$react_native_screens_release() {
        return (zz6) this.d0.g;
    }

    public String getTitle() {
        wj3 wj3Var = h0[1];
        pw6 pw6Var = this.B;
        pw6Var.getClass();
        wj3Var.getClass();
        return (String) ((bv4) pw6Var).a;
    }

    public fx6 getToolbarMenu() {
        wj3 wj3Var = h0[14];
        pw6 pw6Var = this.O;
        pw6Var.getClass();
        wj3Var.getClass();
        return (fx6) ((bv4) pw6Var).a;
    }

    public boolean getToolbarMenuGroupDividerEnabled() {
        wj3 wj3Var = h0[15];
        pw6 pw6Var = this.P;
        pw6Var.getClass();
        wj3Var.getClass();
        return ((Boolean) ((bv4) pw6Var).a).booleanValue();
    }

    public final Map<String, px6> getToolbarMenuItemIconSourceMap$react_native_screens_release() {
        return this.T;
    }

    public xw6 getTrailingSubview() {
        wj3 wj3Var = h0[19];
        pw6 pw6Var = this.c0;
        pw6Var.getClass();
        wj3Var.getClass();
        return (xw6) ((bv4) pw6Var).a;
    }

    public boolean getTransparent() {
        wj3 wj3Var = h0[3];
        pw6 pw6Var = this.D;
        pw6Var.getClass();
        wj3Var.getClass();
        return ((Boolean) ((bv4) pw6Var).a).booleanValue();
    }

    public tx6 getType() {
        wj3 wj3Var = h0[0];
        pw6 pw6Var = this.A;
        pw6Var.getClass();
        wj3Var.getClass();
        return (tx6) ((bv4) pw6Var).a;
    }

    public final void i(xw6 xw6Var) {
        xw6Var.getClass();
        int iOrdinal = xw6Var.getType().ordinal();
        if (iOrdinal == 0) {
            setBackgroundSubview(xw6Var);
        } else if (iOrdinal == 1) {
            setLeadingSubview(xw6Var);
        } else if (iOrdinal == 2) {
            setCenterSubview(xw6Var);
        } else {
            if (iOrdinal != 3) {
                c82.b();
                return;
            }
            setTrailingSubview(xw6Var);
        }
        xw6Var.setOnStackHeaderSubviewChangeListener$react_native_screens_release(new WeakReference(this));
    }

    public final void j(int i) {
        m2setInvalidationFlagsgLpVZxs((~i) & m1getInvalidationFlags2a6ZA60());
    }

    public final void k() {
        tw6 tw6Var;
        if (this.y == null || m1getInvalidationFlags2a6ZA60() == 0 || (tw6Var = this.y) == null) {
            return;
        }
        ((ww6) ((o66) tw6Var).y).C(this);
    }

    public final xw6 l(int i) {
        return (xw6) gl0.E0(i, getListOfSubviews());
    }

    public final void m(int i) {
        m2setInvalidationFlagsgLpVZxs(i | m1getInvalidationFlags2a6ZA60());
    }

    public final void n(xw6 xw6Var) {
        xw6Var.getClass();
        xw6Var.setOnStackHeaderSubviewChangeListener$react_native_screens_release(null);
        int iOrdinal = xw6Var.getType().ordinal();
        if (iOrdinal == 0) {
            setBackgroundSubview(null);
            return;
        }
        if (iOrdinal == 1) {
            setLeadingSubview(null);
            return;
        }
        if (iOrdinal == 2) {
            setCenterSubview(null);
        } else if (iOrdinal == 3) {
            setTrailingSubview(null);
        } else {
            c82.b();
        }
    }

    public final void setBackButtonDrawableIconResourceName$react_native_screens_release(String str) {
        this.Q = str;
    }

    public void setBackButtonHidden$react_native_screens_release(boolean z) {
        this.E.c(h0[4], Boolean.valueOf(z));
    }

    public void setBackButtonIcon$react_native_screens_release(Drawable drawable) {
        this.I.c(h0[8], drawable);
    }

    public final void setBackButtonImageIconUri$react_native_screens_release(String str) {
        this.R = str;
    }

    public void setBackButtonTintColorFocused$react_native_screens_release(Integer num) {
        this.H.c(h0[7], num);
    }

    public void setBackButtonTintColorNormal$react_native_screens_release(Integer num) {
        this.F.c(h0[5], num);
    }

    public void setBackButtonTintColorPressed$react_native_screens_release(Integer num) {
        this.G.c(h0[6], num);
    }

    public void setConfigurationObserver(tw6 tw6Var) {
        this.y = tw6Var;
    }

    public final void setEventEmitter$react_native_screens_release(rw6 rw6Var) {
        rw6Var.getClass();
        this.e0 = rw6Var;
    }

    public void setHidden$react_native_screens_release(boolean z) {
        this.C.c(h0[2], Boolean.valueOf(z));
    }

    /* JADX INFO: renamed from: setInvalidationFlags-gLpVZxs, reason: not valid java name */
    public void m2setInvalidationFlagsgLpVZxs(int i) {
        this.z = i;
    }

    public void setScrollFlagEnterAlways$react_native_screens_release(boolean z) {
        this.K.c(h0[10], Boolean.valueOf(z));
    }

    public void setScrollFlagEnterAlwaysCollapsed$react_native_screens_release(boolean z) {
        this.L.c(h0[11], Boolean.valueOf(z));
    }

    public void setScrollFlagExitUntilCollapsed$react_native_screens_release(boolean z) {
        this.M.c(h0[12], Boolean.valueOf(z));
    }

    public void setScrollFlagScroll$react_native_screens_release(boolean z) {
        this.J.c(h0[9], Boolean.valueOf(z));
    }

    public void setScrollFlagSnap$react_native_screens_release(boolean z) {
        this.N.c(h0[13], Boolean.valueOf(z));
    }

    public final void setStateWrapper$react_native_screens_release(zz6 zz6Var) {
        this.d0.g = zz6Var;
    }

    public void setTitle$react_native_screens_release(String str) {
        str.getClass();
        this.B.c(h0[1], str);
    }

    public void setToolbarMenu$react_native_screens_release(fx6 fx6Var) {
        fx6Var.getClass();
        this.O.c(h0[14], fx6Var);
    }

    public void setToolbarMenuGroupDividerEnabled$react_native_screens_release(boolean z) {
        this.P.c(h0[15], Boolean.valueOf(z));
    }

    public final void setToolbarMenuItemIconSourceMap$react_native_screens_release(Map<String, px6> map) {
        map.getClass();
        this.T = map;
    }

    public void setTransparent$react_native_screens_release(boolean z) {
        this.D.c(h0[3], Boolean.valueOf(z));
    }

    public void setType$react_native_screens_release(tx6 tx6Var) {
        tx6Var.getClass();
        this.A.c(h0[0], tx6Var);
    }

    public final void willDispatchViewUpdates(UIManager uIManager) {
        uIManager.getClass();
    }

    public final void willMountItems(UIManager uIManager) {
        uIManager.getClass();
        this.g0 = true;
    }

    /* JADX INFO: renamed from: getBackgroundSubview, reason: collision with other method in class */
    public /* bridge */ zw6 m3getBackgroundSubview() {
        return getBackgroundSubview();
    }

    /* JADX INFO: renamed from: getCenterSubview, reason: collision with other method in class */
    public /* bridge */ zw6 m4getCenterSubview() {
        return getCenterSubview();
    }

    /* JADX INFO: renamed from: getLeadingSubview, reason: collision with other method in class */
    public /* bridge */ zw6 m5getLeadingSubview() {
        return getLeadingSubview();
    }

    /* JADX INFO: renamed from: getTrailingSubview, reason: collision with other method in class */
    public /* bridge */ zw6 m6getTrailingSubview() {
        return getTrailingSubview();
    }
}
