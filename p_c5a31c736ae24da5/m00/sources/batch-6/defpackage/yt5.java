package defpackage;

import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.events.EventDispatcher;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class yt5 implements gt0, mg6, ti6 {
    public final Object a;
    public Object b;
    public final int c;
    public int d;
    public int e;

    public yt5(fo5 fo5Var, int i) {
        switch (i) {
            case 1:
                this.a = fo5Var;
                ReactContext reactContextQ = t73.q(fo5Var);
                this.b = t73.n(reactContextQ);
                this.c = t73.r(reactContextQ);
                break;
            case 2:
                this.a = fo5Var;
                ReactContext reactContextQ2 = t73.q(fo5Var);
                this.b = t73.n(reactContextQ2);
                this.c = t73.r(reactContextQ2);
                break;
            default:
                this.a = fo5Var;
                ReactContext reactContextQ3 = t73.q(fo5Var);
                this.b = t73.n(reactContextQ3);
                this.c = t73.r(reactContextQ3);
                break;
        }
    }

    public void a() {
        int i = this.e;
        this.e = i == Integer.MIN_VALUE ? this.c : i + this.d;
        this.b = ((String) this.a) + this.e;
    }

    public void b() {
        if (this.e != Integer.MIN_VALUE) {
            return;
        }
        a66.m("generateNewId() must be called before retrieving ids.");
    }

    public void c(int i, int i2) {
        double d = i;
        double d2 = i2;
        int iMin = (int) Math.min(d, d2);
        int iMax = (int) Math.max(d, d2);
        if (this.d == iMin && this.e == iMax) {
            return;
        }
        EventDispatcher eventDispatcher = (EventDispatcher) this.b;
        if (eventDispatcher != null) {
            eventDispatcher.e(new ft0(this.c, ((fo5) this.a).getId(), iMin, iMax));
        }
        this.d = iMin;
        this.e = iMax;
    }

    public yt5(int i, int i2) {
        this(Integer.MIN_VALUE, i, i2);
    }

    public yt5(int i, int i2, int i3) {
        String str;
        if (i != Integer.MIN_VALUE) {
            str = i + "/";
        } else {
            str = "";
        }
        this.a = str;
        this.c = i2;
        this.d = i3;
        this.e = Integer.MIN_VALUE;
        this.b = "";
    }
}
