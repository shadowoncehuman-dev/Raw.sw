package defpackage;

import android.os.SystemClock;
import android.util.Log;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class et6 implements k21, j21 {
    public volatile c21 A;
    public volatile Object B;
    public volatile cf4 C;
    public volatile d21 D;
    public final r51 x;
    public final s51 y;
    public volatile int z;

    public et6(r51 r51Var, s51 s51Var) {
        this.x = r51Var;
        this.y = s51Var;
    }

    @Override // defpackage.j21
    public final void a(rk3 rk3Var, Exception exc, i21 i21Var, u21 u21Var) {
        this.y.a(rk3Var, exc, i21Var, this.C.c.f());
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0020 */
    public final boolean b() {
        boolean z;
        if (this.B == null) {
            if (this.A != null) {
            }
            this.A = null;
            this.C = null;
            z = false;
            while (!z) {
                ArrayList arrayListB = this.x.b();
                int i = this.z;
                this.z = i + 1;
                this.C = (cf4) arrayListB.get(i);
                if (this.C == null) {
                }
            }
            return z;
        }
        Object obj = this.B;
        this.B = null;
        try {
            if (d(obj)) {
                if (this.A != null || !this.A.b()) {
                    this.A = null;
                    this.C = null;
                    z = false;
                    while (!z && this.z < this.x.b().size()) {
                        ArrayList arrayListB2 = this.x.b();
                        int i2 = this.z;
                        this.z = i2 + 1;
                        this.C = (cf4) arrayListB2.get(i2);
                        if (this.C == null && (this.x.p.a(this.C.c.f()) || this.x.c(this.C.c.b()) != null)) {
                            this.C.c.d(this.x.o, new d74(this, 29, this.C));
                            z = true;
                        }
                    }
                    return z;
                }
            }
        } catch (IOException e) {
            if (Log.isLoggable("SourceGenerator", 3)) {
                Log.d("SourceGenerator", "Failed to properly rewind or write data to cache", e);
            }
        }
        return true;
    }

    @Override // defpackage.j21
    public final void c(rk3 rk3Var, Object obj, i21 i21Var, u21 u21Var, rk3 rk3Var2) {
        this.y.c(rk3Var, obj, i21Var, this.C.c.f(), rk3Var);
    }

    public final void cancel() {
        cf4 cf4Var = this.C;
        if (cf4Var != null) {
            cf4Var.c.cancel();
        }
    }

    public final boolean d(Object obj) throws Throwable {
        Throwable th;
        int i = hx3.b;
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        boolean z = false;
        try {
            q21 q21VarG = this.x.c.a().g(obj);
            Object objD = q21VarG.d();
            tr1 tr1VarD = this.x.d(objD);
            t58 t58Var = new t58(9, tr1VarD, objD, this.x.i, false);
            rk3 rk3Var = this.C.a;
            r51 r51Var = this.x;
            d21 d21Var = new d21(rk3Var, r51Var.n);
            li1 li1VarA = r51Var.h.a();
            li1VarA.h0(d21Var, t58Var);
            if (Log.isLoggable("SourceGenerator", 2)) {
                Log.v("SourceGenerator", "Finished encoding source to cache, key: " + d21Var + ", data: " + obj + ", encoder: " + tr1VarD + ", duration: " + hx3.a(jElapsedRealtimeNanos));
            }
            if (li1VarA.P(d21Var) != null) {
                this.D = d21Var;
                this.A = new c21(Collections.singletonList(this.C.a), this.x, this);
                this.C.c.c();
                return true;
            }
            if (Log.isLoggable("SourceGenerator", 3)) {
                Log.d("SourceGenerator", "Attempt to write: " + this.D + ", data: " + obj + " to the disk cache failed, maybe the disk cache is disabled? Trying to decode the data directly...");
            }
            try {
                this.y.c(this.C.a, q21VarG.d(), this.C.c, this.C.c.f(), this.C.a);
                return false;
            } catch (Throwable th2) {
                th = th2;
                z = true;
                if (z) {
                    throw th;
                }
                this.C.c.c();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
