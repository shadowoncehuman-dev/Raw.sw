package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class tt0 extends bx {
    private final fv0 _context;
    private transient rt0<Object> intercepted;

    public tt0(rt0 rt0Var) {
        this(rt0Var, rt0Var != null ? rt0Var.getContext() : null);
    }

    @Override // defpackage.rt0
    public fv0 getContext() {
        fv0 fv0Var = this._context;
        fv0Var.getClass();
        return fv0Var;
    }

    public final rt0<Object> intercepted() {
        rt0<Object> rt0VarInterceptContinuation = this.intercepted;
        if (rt0VarInterceptContinuation == null) {
            hv0 hv0Var = (hv0) getContext().get(uo4.A);
            if (hv0Var == null || (rt0VarInterceptContinuation = hv0Var.interceptContinuation(this)) == null) {
                rt0VarInterceptContinuation = this;
            }
            this.intercepted = rt0VarInterceptContinuation;
        }
        return rt0VarInterceptContinuation;
    }

    @Override // defpackage.bx
    public void releaseIntercepted() {
        rt0<?> rt0Var = this.intercepted;
        if (rt0Var != null && rt0Var != this) {
            dv0 dv0Var = getContext().get(uo4.A);
            dv0Var.getClass();
            ((hv0) dv0Var).releaseInterceptedContinuation(rt0Var);
        }
        this.intercepted = en0.y;
    }

    public tt0(rt0 rt0Var, fv0 fv0Var) {
        super(rt0Var);
        this._context = fv0Var;
    }
}
