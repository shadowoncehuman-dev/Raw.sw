package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class cw3 extends fw3 implements rp4 {
    public volatile be1 A;
    public final /* synthetic */ c1 B;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cw3(iw3 iw3Var, o4 o4Var, c1 c1Var) {
        super(iw3Var, o4Var);
        this.B = c1Var;
        if (iw3Var == null) {
            h(0);
            throw null;
        }
        this.A = null;
    }

    public static /* synthetic */ void d(int i) {
        String str = i != 2 ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[i != 2 ? 2 : 3];
        if (i != 2) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$5";
        } else {
            objArr[0] = "value";
        }
        if (i != 2) {
            objArr[1] = "recursionDetected";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$5";
        }
        if (i == 2) {
            objArr[2] = "doPostCompute";
        }
        String str2 = String.format(str, objArr);
        if (i == 2) {
            throw new IllegalArgumentException(str2);
        }
    }

    public static /* synthetic */ void h(int i) {
        String str = i != 2 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i != 2 ? 3 : 2];
        if (i == 1) {
            objArr[0] = "computable";
        } else if (i != 2) {
            objArr[0] = "storageManager";
        } else {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValueWithPostCompute";
        }
        if (i != 2) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValueWithPostCompute";
        } else {
            objArr[1] = "invoke";
        }
        if (i != 2) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i == 2) {
            throw new IllegalStateException(str2);
        }
    }

    @Override // defpackage.fw3
    public final void e(Object obj) {
        this.A = new be1(29, obj);
        try {
            if (obj == null) {
                d(2);
                throw null;
            }
            this.B.invoke(obj);
            this.A = null;
        } catch (Throwable th) {
            this.A = null;
            throw th;
        }
    }

    @Override // defpackage.fw3
    public final b40 f(boolean z) {
        return new b40(new q4(hl0.S(au1.d)), false, 7);
    }

    @Override // defpackage.fw3, defpackage.pj2
    public final Object invoke() {
        Object objInvoke;
        be1 be1Var = this.A;
        if (be1Var == null || ((Thread) be1Var.z) != Thread.currentThread()) {
            objInvoke = super.invoke();
        } else if (((Thread) be1Var.z) == Thread.currentThread()) {
            objInvoke = be1Var.y;
        } else {
            a66.m("No value in this thread (hasValue should be checked before)");
            objInvoke = null;
        }
        if (objInvoke != null) {
            return objInvoke;
        }
        h(2);
        throw null;
    }
}
