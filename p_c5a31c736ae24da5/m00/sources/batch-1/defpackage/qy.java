package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class qy implements Cloneable {
    public boolean E;
    public boolean I;
    public boolean J;
    public boolean K;
    public boolean M;
    public int x;
    public qi1 y = qi1.d;
    public ib5 z = ib5.z;
    public boolean A = true;
    public int B = -1;
    public int C = -1;
    public rk3 D = jr1.b;
    public hy4 F = new hy4();
    public sa0 G = new sa0(0);
    public Class H = Object.class;
    public boolean L = true;

    public static boolean g(int i, int i2) {
        return (i & i2) != 0;
    }

    public qy a(qy qyVar) {
        if (this.J) {
            return clone().a(qyVar);
        }
        int i = qyVar.x;
        if (g(qyVar.x, 1048576)) {
            this.M = qyVar.M;
        }
        if (g(qyVar.x, 4)) {
            this.y = qyVar.y;
        }
        if (g(qyVar.x, 8)) {
            this.z = qyVar.z;
        }
        if (g(qyVar.x, 16)) {
            this.x &= -33;
        }
        if (g(qyVar.x, 32)) {
            this.x &= -17;
        }
        if (g(qyVar.x, 64)) {
            this.x &= -129;
        }
        if (g(qyVar.x, IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT)) {
            this.x &= -65;
        }
        if (g(qyVar.x, IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER)) {
            this.A = qyVar.A;
        }
        if (g(qyVar.x, IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING)) {
            this.C = qyVar.C;
            this.B = qyVar.B;
        }
        if (g(qyVar.x, IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET)) {
            this.D = qyVar.D;
        }
        if (g(qyVar.x, 4096)) {
            this.H = qyVar.H;
        }
        if (g(qyVar.x, 8192)) {
            this.x &= -16385;
        }
        if (g(qyVar.x, 16384)) {
            this.x &= -8193;
        }
        if (g(qyVar.x, 131072)) {
            this.E = qyVar.E;
        }
        if (g(qyVar.x, 2048)) {
            this.G.putAll(qyVar.G);
            this.L = qyVar.L;
        }
        if (g(qyVar.x, 524288)) {
            this.K = qyVar.K;
        }
        this.x |= qyVar.x;
        this.F.b.g(qyVar.F.b);
        l();
        return this;
    }

    /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
    public qy clone() {
        try {
            qy qyVar = (qy) super.clone();
            hy4 hy4Var = new hy4();
            qyVar.F = hy4Var;
            hy4Var.b.g(this.F.b);
            sa0 sa0Var = new sa0(0);
            qyVar.G = sa0Var;
            sa0Var.putAll(this.G);
            qyVar.I = false;
            qyVar.J = false;
            return qyVar;
        } catch (CloneNotSupportedException e) {
            c82.o(e);
            return null;
        }
    }

    public final qy c(Class cls) {
        if (this.J) {
            return clone().c(cls);
        }
        this.H = cls;
        this.x |= 4096;
        l();
        return this;
    }

    public final qy d(qi1 qi1Var) {
        if (this.J) {
            return clone().d(qi1Var);
        }
        this.y = qi1Var;
        this.x |= 4;
        l();
        return this;
    }

    public final qy e(kl1 kl1Var) {
        dy4 dy4Var = kl1.e;
        xq7.j(kl1Var, "Argument must not be null");
        return m(dy4Var, kl1Var);
    }

    public boolean equals(Object obj) {
        if (obj instanceof qy) {
            return f((qy) obj);
        }
        return false;
    }

    public final boolean f(qy qyVar) {
        qyVar.getClass();
        return Float.compare(1.0f, 1.0f) == 0 && this.A == qyVar.A && this.B == qyVar.B && this.C == qyVar.C && this.E == qyVar.E && this.K == qyVar.K && this.y.equals(qyVar.y) && this.z == qyVar.z && this.F.equals(qyVar.F) && this.G.equals(qyVar.G) && this.H.equals(qyVar.H) && this.D.equals(qyVar.D);
    }

    public final qy h() {
        if (this.J) {
            return clone().h();
        }
        this.K = true;
        this.x |= 524288;
        l();
        return this;
    }

    public int hashCode() {
        return hl0.P(hl0.P(hl0.P(hl0.P(hl0.P(hl0.P(hl0.P(hl0.O(this.K ? 1 : 0, hl0.O(0, hl0.O(1, hl0.O(this.E ? 1 : 0, hl0.O(this.C, hl0.O(this.B, hl0.O(this.A ? 1 : 0, hl0.P(hl0.O(0, hl0.P(hl0.O(0, hl0.P(hl0.O(0, hl0.O(Float.floatToIntBits(1.0f), 17)), null)), null)), null)))))))), this.y), this.z), this.F), this.G), this.H), this.D), null);
    }

    public final qy j(int i, int i2) {
        if (this.J) {
            return clone().j(i, i2);
        }
        this.C = i;
        this.B = i2;
        this.x |= IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING;
        l();
        return this;
    }

    public final qy k(ib5 ib5Var) {
        if (this.J) {
            return clone().k(ib5Var);
        }
        xq7.j(ib5Var, "Argument must not be null");
        this.z = ib5Var;
        this.x |= 8;
        l();
        return this;
    }

    public final void l() {
        if (this.I) {
            a66.m("You cannot modify locked T, consider clone()");
        }
    }

    public final qy m(dy4 dy4Var, Object obj) {
        if (this.J) {
            return clone().m(dy4Var, obj);
        }
        xq7.i(dy4Var);
        xq7.i(obj);
        this.F.b.put(dy4Var, obj);
        l();
        return this;
    }

    public final qy n(rk3 rk3Var) {
        if (this.J) {
            return clone().n(rk3Var);
        }
        this.D = rk3Var;
        this.x |= IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET;
        l();
        return this;
    }

    public final qy o(boolean z) {
        if (this.J) {
            return clone().o(true);
        }
        this.A = !z;
        this.x |= IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER;
        l();
        return this;
    }

    public final qy p(ge0 ge0Var) {
        jl1 jl1Var = kl1.b;
        if (this.J) {
            return clone().p(ge0Var);
        }
        e(jl1Var);
        return q(ge0Var, true);
    }

    public final qy q(oe7 oe7Var, boolean z) {
        if (this.J) {
            return clone().q(oe7Var, z);
        }
        ul1 ul1Var = new ul1(oe7Var, z);
        r(Bitmap.class, oe7Var, z);
        r(Drawable.class, ul1Var, z);
        r(BitmapDrawable.class, ul1Var, z);
        r(bn2.class, new dn2(oe7Var), z);
        l();
        return this;
    }

    public final qy r(Class cls, oe7 oe7Var, boolean z) {
        if (this.J) {
            return clone().r(cls, oe7Var, z);
        }
        xq7.i(oe7Var);
        this.G.put(cls, oe7Var);
        int i = this.x;
        this.x = 67584 | i;
        this.L = false;
        if (z) {
            this.x = i | 198656;
            this.E = true;
        }
        l();
        return this;
    }

    public final qy s() {
        if (this.J) {
            return clone().s();
        }
        this.M = true;
        this.x |= 1048576;
        l();
        return this;
    }
}
