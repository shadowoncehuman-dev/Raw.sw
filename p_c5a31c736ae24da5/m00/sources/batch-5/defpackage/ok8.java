package defpackage;

import android.os.Bundle;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ok8 implements Runnable {
    public final /* synthetic */ int x;
    public final /* synthetic */ AtomicReference y;
    public final /* synthetic */ fl8 z;

    public ok8(fl8 fl8Var, AtomicReference atomicReference, int i) {
        this.x = i;
        switch (i) {
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                this.y = atomicReference;
                Objects.requireNonNull(fl8Var);
                this.z = fl8Var;
                break;
            case 2:
                this.y = atomicReference;
                Objects.requireNonNull(fl8Var);
                this.z = fl8Var;
                break;
            case 3:
                this.y = atomicReference;
                Objects.requireNonNull(fl8Var);
                this.z = fl8Var;
                break;
            case 4:
                this.y = atomicReference;
                Objects.requireNonNull(fl8Var);
                this.z = fl8Var;
                break;
            default:
                this.y = atomicReference;
                Objects.requireNonNull(fl8Var);
                this.z = fl8Var;
                break;
        }
    }

    private final void a() {
        AtomicReference atomicReference = this.y;
        synchronized (atomicReference) {
            try {
                try {
                    ni8 ni8Var = (ni8) ((ko8) this.z).y;
                    atomicReference.set(Double.valueOf(ni8Var.A.p1(ni8Var.l().m1(), xf8.e0)));
                    this.y.notify();
                } catch (Throwable th) {
                    this.y.notify();
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.x) {
            case 0:
                AtomicReference atomicReference = this.y;
                synchronized (atomicReference) {
                    try {
                        try {
                            ni8 ni8Var = (ni8) ((ko8) this.z).y;
                            atomicReference.set(Boolean.valueOf(ni8Var.A.q1(ni8Var.l().m1(), xf8.a0)));
                            this.y.notify();
                        } catch (Throwable th) {
                            throw th;
                        }
                    } catch (Throwable th2) {
                        this.y.notify();
                        throw th2;
                    }
                }
                return;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                AtomicReference atomicReference2 = this.y;
                synchronized (atomicReference2) {
                    try {
                        try {
                            ni8 ni8Var2 = (ni8) ((ko8) this.z).y;
                            atomicReference2.set(ni8Var2.A.m1(ni8Var2.l().m1(), xf8.b0));
                            this.y.notify();
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    } catch (Throwable th4) {
                        this.y.notify();
                        throw th4;
                    }
                }
                return;
            case 2:
                AtomicReference atomicReference3 = this.y;
                synchronized (atomicReference3) {
                    try {
                        try {
                            ni8 ni8Var3 = (ni8) ((ko8) this.z).y;
                            atomicReference3.set(Long.valueOf(ni8Var3.A.n1(ni8Var3.l().m1(), xf8.c0)));
                            this.y.notify();
                        } catch (Throwable th5) {
                            throw th5;
                        }
                    } catch (Throwable th6) {
                        this.y.notify();
                        throw th6;
                    }
                }
                return;
            case 3:
                AtomicReference atomicReference4 = this.y;
                synchronized (atomicReference4) {
                    try {
                        try {
                            ni8 ni8Var4 = (ni8) ((ko8) this.z).y;
                            atomicReference4.set(Integer.valueOf(ni8Var4.A.o1(ni8Var4.l().m1(), xf8.d0)));
                            this.y.notify();
                        } catch (Throwable th7) {
                            this.y.notify();
                            throw th7;
                        }
                    } catch (Throwable th8) {
                        throw th8;
                    }
                }
                return;
            case 4:
                a();
                return;
            case 5:
                fl8 fl8Var = this.z;
                ph8 ph8Var = ((ni8) ((ko8) fl8Var).y).B;
                ni8.e(ph8Var);
                Bundle bundleV = ph8Var.L.V();
                bn8 bn8VarJ = ((ni8) ((ko8) fl8Var).y).j();
                AtomicReference atomicReference5 = this.y;
                bn8VarJ.f1();
                bn8VarJ.h1();
                bn8VarJ.u1(new rd0(bn8VarJ, atomicReference5, bn8VarJ.w1(false), bundleV, 10, false));
                return;
            default:
                bn8 bn8VarJ2 = ((ni8) ((ko8) this.z).y).j();
                jo8 jo8VarB = jo8.b(new ol8[]{ol8.SGTM_CLIENT});
                AtomicReference atomicReference6 = this.y;
                bn8VarJ2.f1();
                bn8VarJ2.h1();
                bn8VarJ2.u1(new rd0(bn8VarJ2, atomicReference6, bn8VarJ2.w1(false), jo8VarB, 11, false));
                return;
        }
    }

    public /* synthetic */ ok8(fl8 fl8Var, AtomicReference atomicReference, int i, boolean z) {
        this.x = i;
        this.z = fl8Var;
        this.y = atomicReference;
    }
}
