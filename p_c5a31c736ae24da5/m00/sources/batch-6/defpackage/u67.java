package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class u67 extends bv4 {
    public final /* synthetic */ int b;
    public final /* synthetic */ v67 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u67(v67 v67Var, int i) {
        super(null);
        this.b = i;
        this.c = v67Var;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0064 */
    public final void a(wj3 wj3Var, Object obj, Object obj2) {
        boolean z;
        int i = this.b;
        v67 v67Var = this.c;
        wj3Var.getClass();
        switch (i) {
            case 0:
                v67.d(v67Var, (String) obj, (String) obj2);
                break;
            case 1:
                g67 g67Var = (g67) obj2;
                g67 g67Var2 = (g67) obj;
                if (!t73.d(g67Var2, g67Var)) {
                    boolean zC = t73.c(g67Var2 != null ? g67Var2.h : null, g67Var != null ? g67Var.h : null);
                    if (!t73.c(g67Var2 != null ? g67Var2.k : null, g67Var != null ? g67Var.k : null)) {
                        z = true;
                    } else if (t73.c(g67Var2 != null ? g67Var2.l : null, g67Var != null ? g67Var.l : null)) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (!zC) {
                        v67Var.J = true;
                    }
                    if (!zC || z) {
                        v67Var.K = true;
                        w67 w67Var = (w67) v67Var.y.get();
                        if (w67Var != null) {
                            k67 k67Var = (k67) w67Var;
                            if (k67Var.isAttachedToWindow()) {
                                k67Var.C.b = true;
                                k67Var.post(new h67(k67Var, 0));
                            }
                        }
                        break;
                    } else {
                        w67 w67Var2 = (w67) v67Var.y.get();
                        if (w67Var2 != null) {
                            k67 k67Var2 = (k67) w67Var2;
                            if (k67Var2.isAttachedToWindow() && k67Var2.getSelectedTab$react_native_screens_release().t0 == v67Var) {
                                k67Var2.C.b = true;
                                k67Var2.post(new h67(k67Var2, 1));
                                break;
                            }
                        }
                    }
                }
                break;
            case 2:
                v67.d(v67Var, (String) obj, (String) obj2);
                break;
            case 3:
                v67.d(v67Var, (String) obj, (String) obj2);
                break;
            default:
                v67.d(v67Var, (String) obj, (String) obj2);
                break;
        }
    }
}
