package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class xk2 extends hb0 implements mk2, ki3 {
    private final int arity;
    private final int flags;

    public xk2(int i, Object obj, Class cls, String str, String str2, int i2) {
        super(obj, cls, str, str2, (i2 & 1) == 1);
        this.arity = i;
        this.flags = 0;
    }

    @Override // defpackage.hb0
    public jh3 computeReflected() {
        return iz5.a.a(this);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof xk2) {
            xk2 xk2Var = (xk2) obj;
            return getName().equals(xk2Var.getName()) && getSignature().equals(xk2Var.getSignature()) && this.flags == xk2Var.flags && this.arity == xk2Var.arity && t73.d(getBoundReceiver(), xk2Var.getBoundReceiver()) && t73.d(getOwner(), xk2Var.getOwner());
        }
        if (obj instanceof ki3) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // defpackage.mk2
    public int getArity() {
        return this.arity;
    }

    @Override // defpackage.hb0
    public ki3 getReflected() {
        jh3 jh3VarCompute = compute();
        if (jh3VarCompute != this) {
            return (ki3) jh3VarCompute;
        }
        throw new sn3();
    }

    public int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner() == null ? 0 : getOwner().hashCode() * 31)) * 31);
    }

    @Override // defpackage.ki3
    public boolean isExternal() {
        return getReflected().isExternal();
    }

    @Override // defpackage.ki3
    public boolean isInfix() {
        return getReflected().isInfix();
    }

    @Override // defpackage.ki3
    public boolean isInline() {
        return getReflected().isInline();
    }

    @Override // defpackage.ki3
    public boolean isOperator() {
        return getReflected().isOperator();
    }

    @Override // defpackage.jh3
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public String toString() {
        jh3 jh3VarCompute = compute();
        if (jh3VarCompute != this) {
            return jh3VarCompute.toString();
        }
        if ("<init>".equals(getName())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getName() + " (Kotlin reflection is not available)";
    }
}
