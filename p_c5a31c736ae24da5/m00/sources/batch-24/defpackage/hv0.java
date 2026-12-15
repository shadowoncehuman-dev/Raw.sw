package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class hv0 extends l1 implements dv0 {
    public static final gv0 Key = new gv0(uo4.A, new ul(9));

    public hv0() {
        super(uo4.A);
    }

    public static /* synthetic */ hv0 limitedParallelism$default(hv0 hv0Var, int i, String str, int i2, Object obj) {
        if (obj != null) {
            c82.r("Super calls with default arguments not supported in this target, function: limitedParallelism");
            return null;
        }
        if ((i2 & 2) != 0) {
            str = null;
        }
        return hv0Var.limitedParallelism(i, str);
    }

    public abstract void dispatch(fv0 fv0Var, Runnable runnable);

    public void dispatchYield(fv0 fv0Var, Runnable runnable) {
        qs5.K(this, fv0Var, runnable);
    }

    @Override // defpackage.fv0
    public <E extends dv0> E get(ev0 ev0Var) {
        E e;
        ev0Var.getClass();
        if (ev0Var instanceof gv0) {
            gv0 gv0Var = (gv0) ev0Var;
            ev0 key = getKey();
            key.getClass();
            if ((key == gv0Var || gv0Var.y == key) && (e = (E) gv0Var.x.invoke(this)) != null) {
                return e;
            }
        } else if (uo4.A == ev0Var) {
            return this;
        }
        return null;
    }

    public final <T> rt0<T> interceptContinuation(rt0<? super T> rt0Var) {
        return new tj1(this, rt0Var);
    }

    public boolean isDispatchNeeded(fv0 fv0Var) {
        return true;
    }

    public hv0 limitedParallelism(int i, String str) {
        u53.g(i);
        return new nr3(this, i, str);
    }

    @Override // defpackage.fv0
    public fv0 minusKey(ev0 ev0Var) {
        ev0Var.getClass();
        if (ev0Var instanceof gv0) {
            gv0 gv0Var = (gv0) ev0Var;
            ev0 key = getKey();
            key.getClass();
            if ((key != gv0Var && gv0Var.y != key) || ((dv0) gv0Var.x.invoke(this)) == null) {
                return this;
            }
        } else if (uo4.A != ev0Var) {
            return this;
        }
        return ar1.x;
    }

    public final void releaseInterceptedContinuation(rt0<?> rt0Var) {
        rt0Var.getClass();
        tj1 tj1Var = (tj1) rt0Var;
        tj1Var.j();
        xc0 xc0VarM = tj1Var.m();
        if (xc0VarM != null) {
            xc0VarM.o();
        }
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + a51.i(this);
    }

    public /* synthetic */ hv0 limitedParallelism(int i) {
        return limitedParallelism(i, null);
    }

    public final hv0 plus(hv0 hv0Var) {
        return hv0Var;
    }
}
