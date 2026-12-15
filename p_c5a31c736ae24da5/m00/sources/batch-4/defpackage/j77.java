package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class j77 implements pt0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ax5 b;
    public final /* synthetic */ pt0 c;
    public final /* synthetic */ Executor d;

    public /* synthetic */ j77(ax5 ax5Var, pt0 pt0Var, Executor executor, int i) {
        this.a = i;
        this.b = ax5Var;
        this.c = pt0Var;
        this.d = executor;
    }

    public final Object a(final o77 o77Var) {
        int i = this.a;
        Executor executor = this.d;
        final pt0 pt0Var = this.c;
        final ax5 ax5Var = this.b;
        switch (i) {
            case 0:
                o77 o77Var2 = o77.g;
                ra4.o(ax5Var, pt0Var, o77Var, executor);
                break;
            default:
                o77 o77Var3 = o77.g;
                try {
                    final int i2 = 1;
                    executor.execute(new Runnable() { // from class: n77
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i3 = i2;
                            final ax5 ax5Var2 = ax5Var;
                            o77 o77Var4 = o77Var;
                            pt0 pt0Var2 = pt0Var;
                            switch (i3) {
                                case 0:
                                    try {
                                        o77 o77Var5 = (o77) pt0Var2.a(o77Var4);
                                        if (o77Var5 == null) {
                                            ax5Var2.t(null);
                                        } else {
                                            final int i4 = 1;
                                            pt0 pt0Var3 = new pt0() { // from class: m77
                                                public final Object a(o77 o77Var6) {
                                                    int i5 = i4;
                                                    ax5 ax5Var3 = ax5Var2;
                                                    switch (i5) {
                                                        case 0:
                                                            if (o77Var6.e()) {
                                                                ax5Var3.r();
                                                            } else if (o77Var6.f()) {
                                                                ax5Var3.s(o77Var6.c());
                                                            } else {
                                                                ax5Var3.t(o77Var6.d());
                                                            }
                                                            break;
                                                        default:
                                                            if (o77Var6.e()) {
                                                                ax5Var3.r();
                                                            } else if (o77Var6.f()) {
                                                                ax5Var3.s(o77Var6.c());
                                                            } else {
                                                                ax5Var3.t(o77Var6.d());
                                                            }
                                                            break;
                                                    }
                                                    return Unit.INSTANCE;
                                                }
                                            };
                                            o77 o77Var6 = o77.g;
                                            o77Var5.a(pt0Var3, xq7.b);
                                        }
                                    } catch (CancellationException unused) {
                                        ax5Var2.r();
                                        return;
                                    } catch (Exception e) {
                                        ax5Var2.s(e);
                                        return;
                                    }
                                    break;
                                default:
                                    try {
                                        ax5Var2.t(pt0Var2.a(o77Var4));
                                    } catch (CancellationException unused2) {
                                        ax5Var2.r();
                                        return;
                                    } catch (Exception e2) {
                                        ax5Var2.s(e2);
                                        return;
                                    }
                                    break;
                            }
                        }
                    });
                } catch (Exception e) {
                    ax5Var.s(new ow1(e));
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
