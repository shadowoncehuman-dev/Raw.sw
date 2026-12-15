package defpackage;

import android.content.Context;
import android.util.Log;
import com.bumptech.glide.a;
import com.bumptech.glide.request.ThumbnailRequestCoordinator;
import io.sentry.a2;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class n26 extends qy {
    public final Context N;
    public final z26 O;
    public final Class P;
    public final wn2 Q;
    public gm2 R;
    public Object S;
    public ArrayList T;
    public n26 U;
    public n26 V;
    public final boolean W = true;
    public boolean X;
    public boolean Y;

    static {
    }

    public n26(a aVar, z26 z26Var, Class cls, Context context) {
        c36 c36Var;
        this.O = z26Var;
        this.P = cls;
        this.N = context;
        ok okVar = z26Var.x.A.e;
        gm2 gm2Var = (gm2) okVar.get(cls);
        if (gm2Var == null) {
            for (Map.Entry entry : (ik) okVar.entrySet()) {
                if (((Class) entry.getKey()).isAssignableFrom(cls)) {
                    gm2Var = (gm2) entry.getValue();
                }
            }
        }
        this.R = gm2Var == null ? wn2.j : gm2Var;
        this.Q = aVar.A;
        Iterator it = z26Var.F.iterator();
        while (it.hasNext()) {
            t((x26) it.next());
        }
        synchronized (z26Var) {
            c36Var = z26Var.G;
        }
        a(c36Var);
    }

    public final t26 A(int i, int i2) {
        t26 t26Var = new t26(i, i2);
        x(t26Var, t26Var, q58.b);
        return t26Var;
    }

    public final n26 B(n26 n26Var) {
        if (((qy) this).J) {
            return clone().B(n26Var);
        }
        this.U = n26Var;
        l();
        return this;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof n26)) {
            return false;
        }
        n26 n26Var = (n26) obj;
        return super.equals(n26Var) && Objects.equals(this.P, n26Var.P) && this.R.equals(n26Var.R) && Objects.equals(this.S, n26Var.S) && Objects.equals(this.T, n26Var.T) && Objects.equals(this.U, n26Var.U) && Objects.equals(this.V, n26Var.V) && this.W == n26Var.W && this.X == n26Var.X;
    }

    public final int hashCode() {
        return hl0.O(this.X ? 1 : 0, hl0.O(this.W ? 1 : 0, hl0.P(hl0.P(hl0.P(hl0.P(hl0.P(hl0.P(hl0.P(super.hashCode(), this.P), this.R), this.S), this.T), this.U), this.V), null)));
    }

    public final n26 t(x26 x26Var) {
        if (((qy) this).J) {
            return clone().t(x26Var);
        }
        if (x26Var != null) {
            if (this.T == null) {
                this.T = new ArrayList();
            }
            this.T.add(x26Var);
        }
        l();
        return this;
    }

    /* JADX INFO: renamed from: u, reason: from bridge method before code generation */
    public final n26 a(qy qyVar) {
        xq7.i(qyVar);
        return (n26) super.a(qyVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class oO00o0oOoo0.OOoOo000o000o$OOoooOoOo0OO
    	at oO00o0oOoo0.OOoOo000o000o.OOO0OooOo0O000(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:17)
    	at ooO0OOo0oo00Oo0.O0OO00O0oooo0o.o00O0Oo0o0O(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:3)
    	at OoOOoOO00O0.o00O0Oo0o0O.o00oo0o0o000oOo(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:14)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.OOOO00oOO0O0o(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:102)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.ooO0Oo0O0OOo0(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:74)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.OOoo0o0ooo0O(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:21)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.OOoooOoOo0OO(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:1)
    	at oOoOOOOO000O.O0ooOOOO00OOOOO.apply(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:44)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.O0ooOOOO00OOOOO(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:32)
     */
    public final h26 v(Object obj, h77 h77Var, x26 x26Var, p26 p26Var, gm2 gm2Var, ib5 ib5Var, int i, int i2, qy qyVar, Executor executor) {
        p26 p26Var2;
        p26 tt1Var;
        qy qyVar2;
        h26 nq6Var;
        ib5 ib5Var2;
        if (this.V != null) {
            tt1Var = new tt1(obj, p26Var);
            p26Var2 = tt1Var;
        } else {
            p26Var2 = null;
            tt1Var = p26Var;
        }
        n26 n26Var = this.U;
        if (n26Var == null) {
            Context context = this.N;
            wn2 wn2Var = this.Q;
            qyVar2 = qyVar;
            nq6Var = new nq6(context, wn2Var, obj, this.S, this.P, qyVar2, i, i2, ib5Var, h77Var, x26Var, this.T, tt1Var, wn2Var.f, gm2Var.x, executor);
        } else {
            if (this.Y) {
                a66.m("You cannot use a request as both the main request and a thumbnail, consider using clone() on the request(s) passed to thumbnail()");
                return null;
            }
            gm2 gm2Var2 = n26Var.W ? gm2Var : n26Var.R;
            if (qy.g(((qy) n26Var).x, 8)) {
                ib5Var2 = ((qy) this.U).z;
            } else {
                int iOrdinal = ib5Var.ordinal();
                if (iOrdinal == 0 || iOrdinal == 1) {
                    ib5Var2 = ib5.x;
                } else if (iOrdinal == 2) {
                    ib5Var2 = ib5.y;
                } else {
                    if (iOrdinal != 3) {
                        a2.i(((qy) this).z, "unknown priority: ");
                        return null;
                    }
                    ib5Var2 = ib5.z;
                }
            }
            ib5 ib5Var3 = ib5Var2;
            n26 n26Var2 = this.U;
            int i3 = ((qy) n26Var2).C;
            int i4 = ((qy) n26Var2).B;
            if (hl0.R(i, i2)) {
                n26 n26Var3 = this.U;
                if (!hl0.R(((qy) n26Var3).C, ((qy) n26Var3).B)) {
                    i3 = qyVar.C;
                    i4 = qyVar.B;
                }
            }
            int i5 = i4;
            int i6 = i3;
            ThumbnailRequestCoordinator thumbnailRequestCoordinator = new ThumbnailRequestCoordinator(obj, tt1Var);
            Context context2 = this.N;
            wn2 wn2Var2 = this.Q;
            nq6 nq6Var2 = new nq6(context2, wn2Var2, obj, this.S, this.P, qyVar, i, i2, ib5Var, h77Var, x26Var, this.T, thumbnailRequestCoordinator, wn2Var2.f, gm2Var.x, executor);
            this.Y = true;
            n26 n26Var4 = this.U;
            h26 h26VarV = n26Var4.v(obj, h77Var, x26Var, thumbnailRequestCoordinator, gm2Var2, ib5Var3, i6, i5, n26Var4, executor);
            this.Y = false;
            thumbnailRequestCoordinator.setRequests(nq6Var2, h26VarV);
            qyVar2 = qyVar;
            nq6Var = thumbnailRequestCoordinator;
        }
        if (p26Var2 == null) {
            return nq6Var;
        }
        n26 n26Var5 = this.V;
        int i7 = ((qy) n26Var5).C;
        int i8 = ((qy) n26Var5).B;
        if (hl0.R(i, i2)) {
            n26 n26Var6 = this.V;
            if (!hl0.R(((qy) n26Var6).C, ((qy) n26Var6).B)) {
                i7 = qyVar2.C;
                i8 = qyVar2.B;
            }
        }
        n26 n26Var7 = this.V;
        tt1 tt1Var2 = p26Var2;
        h26 h26VarV2 = n26Var7.v(obj, h77Var, x26Var, tt1Var2, n26Var7.R, ((qy) n26Var7).z, i7, i8, n26Var7, executor);
        tt1Var2.c = nq6Var;
        tt1Var2.d = h26VarV2;
        return tt1Var2;
    }

    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final n26 clone() {
        n26 n26Var = (n26) super.b();
        n26Var.R = n26Var.R.a();
        if (n26Var.T != null) {
            n26Var.T = new ArrayList(n26Var.T);
        }
        n26 n26Var2 = n26Var.U;
        if (n26Var2 != null) {
            n26Var.U = n26Var2.clone();
        }
        n26 n26Var3 = n26Var.V;
        if (n26Var3 != null) {
            n26Var.V = n26Var3.clone();
        }
        return n26Var;
    }

    public final void x(h77 h77Var, t26 t26Var, Executor executor) {
        xq7.i(h77Var);
        if (!this.X) {
            p70.s("You must call #load() before calling #into()");
            return;
        }
        h26 h26VarV = v(new Object(), h77Var, t26Var, null, this.R, ((qy) this).z, ((qy) this).C, ((qy) this).B, this, executor);
        h26 h26VarC = h77Var.c();
        if (h26VarV.isEquivalentTo(h26VarC) && (((qy) this).A || !h26VarC.isComplete())) {
            xq7.j(h26VarC, "Argument must not be null");
            if (h26VarC.isRunning()) {
                return;
            }
            h26VarC.begin();
            return;
        }
        this.O.k(h77Var);
        h77Var.g(h26VarV);
        z26 z26Var = this.O;
        synchronized (z26Var) {
            z26Var.C.x.add(h77Var);
            dk8 dk8Var = z26Var.A;
            ((Set) dk8Var.z).add(h26VarV);
            if (dk8Var.y) {
                h26VarV.clear();
                if (Log.isLoggable("RequestTracker", 2)) {
                    Log.v("RequestTracker", "Paused, delaying request");
                }
                ((HashSet) dk8Var.A).add(h26VarV);
            } else {
                h26VarV.begin();
            }
        }
    }

    public final n26 y(bz1 bz1Var) {
        if (((qy) this).J) {
            return clone().y(bz1Var);
        }
        this.T = null;
        return t(bz1Var);
    }

    public final n26 z(Object obj) {
        if (((qy) this).J) {
            return clone().z(obj);
        }
        this.S = obj;
        this.X = true;
        l();
        return this;
    }
}
