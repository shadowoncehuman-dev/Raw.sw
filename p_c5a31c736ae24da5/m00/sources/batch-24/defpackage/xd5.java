package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class xd5 extends hb0 implements wj3 {
    public final boolean x;

    public xd5(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, (i & 1) == 1);
        this.x = (i & 2) == 2;
    }

    @Override // defpackage.hb0
    public final jh3 compute() {
        return this.x ? this : super.compute();
    }

    @Override // defpackage.hb0
    /* JADX INFO: renamed from: d, reason: from bridge method before code generation */
    public final wj3 getReflected() {
        if (this.x) {
            c82.r("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
            return null;
        }
        jh3 jh3VarCompute = compute();
        if (jh3VarCompute != this) {
            return (wj3) jh3VarCompute;
        }
        throw new sn3();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof xd5) {
            xd5 xd5Var = (xd5) obj;
            return getOwner().equals(xd5Var.getOwner()) && getName().equals(xd5Var.getName()) && getSignature().equals(xd5Var.getSignature()) && t73.d(getBoundReceiver(), xd5Var.getBoundReceiver());
        }
        if (obj instanceof wj3) {
            return obj.equals(compute());
        }
        return false;
    }

    public final int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner().hashCode() * 31)) * 31);
    }

    public final String toString() {
        jh3 jh3VarCompute = compute();
        if (jh3VarCompute != this) {
            return jh3VarCompute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }
}
