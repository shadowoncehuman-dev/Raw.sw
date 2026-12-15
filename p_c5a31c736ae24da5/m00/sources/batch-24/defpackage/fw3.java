package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class fw3 implements pj2 {
    public final iw3 x;
    public final pj2 y;
    public volatile Object z;

    public fw3(iw3 iw3Var, pj2 pj2Var) {
        if (iw3Var == null) {
            d(0);
            throw null;
        }
        this.z = hw3.x;
        this.x = iw3Var;
        this.y = pj2Var;
    }

    public static /* synthetic */ void d(int i) {
        String str = (i == 2 || i == 3) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 2 || i == 3) ? 2 : 3];
        if (i == 1) {
            objArr[0] = "computable";
        } else if (i == 2 || i == 3) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedLazyValue";
        } else {
            objArr[0] = "storageManager";
        }
        if (i == 2) {
            objArr[1] = "recursionDetected";
        } else if (i != 3) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedLazyValue";
        } else {
            objArr[1] = "renderDebugInformation";
        }
        if (i != 2 && i != 3) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i != 2 && i != 3) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public b40 f(boolean z) {
        b40 b40VarD = this.x.d(null, "in a lazy value");
        if (b40VarD != null) {
            return b40VarD;
        }
        d(2);
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003f */
    /* JADX WARN: Code duplicated, block: B:21:0x0041 */
    /* JADX WARN: Code duplicated, block: B:24:0x004a */
    /* JADX WARN: Code duplicated, block: B:25:0x004d */
    @Override // defpackage.pj2
    public Object invoke() {
        Object objInvoke;
        b40 b40VarF;
        hw3 hw3Var = hw3.z;
        hw3 hw3Var2 = hw3.y;
        Object obj = this.z;
        if (!(obj instanceof hw3)) {
            l70.P(obj);
            return obj;
        }
        this.x.a.lock();
        try {
            Object obj2 = this.z;
            if (!(obj2 instanceof hw3)) {
                l70.P(obj2);
                this.x.a.unlock();
                return obj2;
            }
            if (obj2 == hw3Var2) {
                this.z = hw3Var;
                b40 b40VarF2 = f(true);
                if (!b40VarF2.y) {
                    objInvoke = b40VarF2.z;
                } else if (obj2 == hw3Var) {
                    b40VarF = f(false);
                    if (b40VarF.y) {
                        this.z = hw3Var2;
                        try {
                            objInvoke = this.y.invoke();
                            e(objInvoke);
                            this.z = objInvoke;
                        } catch (Throwable th) {
                            if (vl8.A(th)) {
                                this.z = hw3.x;
                                throw th;
                            }
                            if (this.z == hw3Var2) {
                                this.z = new l68(th);
                            }
                            this.x.b.getClass();
                            throw th;
                        }
                    } else {
                        objInvoke = b40VarF.z;
                    }
                } else {
                    this.z = hw3Var2;
                    try {
                        objInvoke = this.y.invoke();
                        e(objInvoke);
                        this.z = objInvoke;
                    } catch (Throwable th2) {
                        if (vl8.A(th2)) {
                            this.z = hw3.x;
                            throw th2;
                        }
                        if (this.z == hw3Var2) {
                            this.z = new l68(th2);
                        }
                        this.x.b.getClass();
                        throw th2;
                    }
                }
            } else if (obj2 == hw3Var) {
                b40VarF = f(false);
                if (b40VarF.y) {
                    objInvoke = b40VarF.z;
                } else {
                    this.z = hw3Var2;
                    try {
                        objInvoke = this.y.invoke();
                        e(objInvoke);
                        this.z = objInvoke;
                    } catch (Throwable th3) {
                        if (vl8.A(th3)) {
                            this.z = hw3.x;
                            throw th3;
                        }
                        if (this.z == hw3Var2) {
                            this.z = new l68(th3);
                        }
                        this.x.b.getClass();
                        throw th3;
                    }
                }
            } else {
                this.z = hw3Var2;
                try {
                    objInvoke = this.y.invoke();
                    e(objInvoke);
                    this.z = objInvoke;
                } catch (Throwable th4) {
                    if (vl8.A(th4)) {
                        this.z = hw3.x;
                        throw th4;
                    }
                    if (this.z == hw3Var2) {
                        this.z = new l68(th4);
                    }
                    this.x.b.getClass();
                    throw th4;
                }
            }
            this.x.a.unlock();
            return objInvoke;
        } catch (Throwable th5) {
            this.x.a.unlock();
            throw th5;
        }
    }

    public void e(Object obj) {
    }
}
