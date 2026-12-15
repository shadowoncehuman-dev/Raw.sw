package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;
import java.io.Serializable;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class t52 implements Function1 {
    public final Object A;
    public final /* synthetic */ int x;
    public final Object y;
    public final Serializable z;

    public /* synthetic */ t52(Object obj, Serializable serializable, Object obj2, int i) {
        this.x = i;
        this.y = obj;
        this.z = serializable;
        this.A = obj2;
    }

    public static /* synthetic */ void d(int i) {
        String str = (i == 3 || i == 4) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 3 || i == 4) ? 2 : 3];
        if (i == 1) {
            objArr[0] = "map";
        } else if (i == 2) {
            objArr[0] = "compute";
        } else if (i == 3 || i == 4) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunction";
        } else {
            objArr[0] = "storageManager";
        }
        if (i == 3) {
            objArr[1] = "recursionDetected";
        } else if (i != 4) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunction";
        } else {
            objArr[1] = "raceCondition";
        }
        if (i != 3 && i != 4) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i != 3 && i != 4) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public AssertionError e(Object obj, Object obj2) {
        AssertionError assertionError = new AssertionError("Inconsistent key detected. " + hw3.y + " is expected, was: " + obj2 + ", most probably race condition detected on input " + obj + " under " + ((iw3) this.y));
        iw3.e(assertionError);
        return assertionError;
    }

    public AssertionError f(Object obj, Object obj2) {
        AssertionError assertionError = new AssertionError("Race condition detected on input " + obj + ". Old value is " + obj2 + " under " + ((iw3) this.y));
        iw3.e(assertionError);
        return assertionError;
    }

    public AssertionError h(Object obj, Throwable th) {
        AssertionError assertionError = new AssertionError("Unable to remove " + obj + " under " + ((iw3) this.y), th);
        iw3.e(assertionError);
        return assertionError;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0050 */
    /* JADX WARN: Code duplicated, block: B:28:0x0056 */
    /* JADX WARN: Code duplicated, block: B:30:0x005a */
    /* JADX WARN: Code duplicated, block: B:31:0x005d */
    /* JADX WARN: Code duplicated, block: B:33:0x0061 */
    /* JADX WARN: Code duplicated, block: B:34:0x0063 */
    /* JADX WARN: Code duplicated, block: B:36:0x0068 */
    /* JADX WARN: Code duplicated, block: B:39:0x0075 */
    /* JADX WARN: Code duplicated, block: B:40:0x0076 */
    /* JADX WARN: Code duplicated, block: B:43:0x007d */
    /* JADX WARN: Code duplicated, block: B:45:0x007f */
    /* JADX WARN: Code duplicated, block: B:79:0x006a */
    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        Object objPut;
        b40 b40VarD;
        int i = this.x;
        Object obj2 = this.A;
        Serializable serializable = this.z;
        Object obj3 = this.y;
        switch (i) {
            case BinaryTag.BOOLEAN /* 0 */:
                ((qv5) obj3).cancel();
                String str = (String) serializable;
                if (str != null) {
                    xe1 xe1Var = (xe1) obj2;
                    xe1Var.getClass();
                    xe1Var.a.remove(str);
                }
                return Unit.INSTANCE;
            default:
                Object obj4 = l70.c;
                iw3 iw3Var = (iw3) obj3;
                o71 o71Var = iw3Var.b;
                yp6 yp6Var = iw3Var.a;
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) serializable;
                Object obj5 = concurrentHashMap.get(obj);
                AssertionError assertionErrorF = null;
                hw3 hw3Var = hw3.y;
                if (obj5 != null && obj5 != hw3Var) {
                    l70.P(obj5);
                    if (obj5 == obj4) {
                        return null;
                    }
                    return obj5;
                }
                yp6Var.lock();
                try {
                    Object objInvoke = concurrentHashMap.get(obj);
                    hw3 hw3Var2 = hw3.z;
                    if (objInvoke == hw3Var) {
                        b40 b40VarD2 = iw3Var.d(obj, "");
                        if (b40VarD2 == null) {
                            d(3);
                            throw null;
                        }
                        if (b40VarD2.y) {
                            objInvoke = hw3Var2;
                            if (objInvoke != hw3Var2) {
                                b40VarD = iw3Var.d(obj, "");
                                if (b40VarD != null) {
                                    d(3);
                                    throw null;
                                }
                                if (!b40VarD.y) {
                                    objInvoke = b40VarD.z;
                                } else {
                                    if (objInvoke != null) {
                                        try {
                                            concurrentHashMap.put(obj, hw3Var);
                                            objInvoke = ((Function1) obj2).invoke(obj);
                                            if (objInvoke == null) {
                                                obj4 = objInvoke;
                                            }
                                            objPut = concurrentHashMap.put(obj, obj4);
                                            if (objPut == hw3Var) {
                                                assertionErrorF = f(obj, objPut);
                                                throw assertionErrorF;
                                            }
                                        } catch (Throwable th) {
                                            if (vl8.A(th)) {
                                                try {
                                                    Object objRemove = concurrentHashMap.remove(obj);
                                                    if (objRemove != hw3Var) {
                                                        throw e(obj, objRemove);
                                                    }
                                                    throw th;
                                                } catch (Throwable th2) {
                                                    throw h(obj, th2);
                                                }
                                            }
                                            if (th != assertionErrorF) {
                                                Object objPut2 = concurrentHashMap.put(obj, new l68(th));
                                                if (objPut2 != hw3Var) {
                                                    throw f(obj, objPut2);
                                                }
                                                o71Var.getClass();
                                                throw th;
                                            }
                                            try {
                                                concurrentHashMap.remove(obj);
                                                o71Var.getClass();
                                                throw th;
                                            } catch (Throwable th3) {
                                                throw h(obj, th3);
                                            }
                                        }
                                        yp6Var.unlock();
                                        throw th;
                                    }
                                    l70.P(objInvoke);
                                    if (objInvoke == obj4) {
                                        objInvoke = null;
                                    }
                                }
                            } else {
                                if (objInvoke != null) {
                                    try {
                                        concurrentHashMap.put(obj, hw3Var);
                                        objInvoke = ((Function1) obj2).invoke(obj);
                                        if (objInvoke == null) {
                                            obj4 = objInvoke;
                                        }
                                        objPut = concurrentHashMap.put(obj, obj4);
                                        if (objPut == hw3Var) {
                                            assertionErrorF = f(obj, objPut);
                                            throw assertionErrorF;
                                        }
                                    } catch (Throwable th4) {
                                        if (vl8.A(th4)) {
                                            try {
                                                Object objRemove2 = concurrentHashMap.remove(obj);
                                                if (objRemove2 != hw3Var) {
                                                    throw e(obj, objRemove2);
                                                }
                                                throw th4;
                                            } catch (Throwable th5) {
                                                throw h(obj, th5);
                                            }
                                        }
                                        if (th4 != assertionErrorF) {
                                            Object objPut3 = concurrentHashMap.put(obj, new l68(th4));
                                            if (objPut3 != hw3Var) {
                                                throw f(obj, objPut3);
                                            }
                                            o71Var.getClass();
                                            throw th4;
                                        }
                                        try {
                                            concurrentHashMap.remove(obj);
                                            o71Var.getClass();
                                            throw th4;
                                        } catch (Throwable th6) {
                                            throw h(obj, th6);
                                        }
                                    }
                                    yp6Var.unlock();
                                    throw th;
                                }
                                l70.P(objInvoke);
                                if (objInvoke == obj4) {
                                    objInvoke = null;
                                }
                            }
                        } else {
                            objInvoke = b40VarD2.z;
                        }
                    } else if (objInvoke != hw3Var2) {
                        b40VarD = iw3Var.d(obj, "");
                        if (b40VarD != null) {
                            d(3);
                            throw null;
                        }
                        if (!b40VarD.y) {
                            objInvoke = b40VarD.z;
                        } else {
                            if (objInvoke != null) {
                                try {
                                    concurrentHashMap.put(obj, hw3Var);
                                    objInvoke = ((Function1) obj2).invoke(obj);
                                    if (objInvoke == null) {
                                        obj4 = objInvoke;
                                    }
                                    objPut = concurrentHashMap.put(obj, obj4);
                                    if (objPut == hw3Var) {
                                        assertionErrorF = f(obj, objPut);
                                        throw assertionErrorF;
                                    }
                                } catch (Throwable th7) {
                                    if (vl8.A(th7)) {
                                        try {
                                            Object objRemove3 = concurrentHashMap.remove(obj);
                                            if (objRemove3 != hw3Var) {
                                                throw e(obj, objRemove3);
                                            }
                                            throw th7;
                                        } catch (Throwable th8) {
                                            throw h(obj, th8);
                                        }
                                    }
                                    if (th7 != assertionErrorF) {
                                        Object objPut4 = concurrentHashMap.put(obj, new l68(th7));
                                        if (objPut4 != hw3Var) {
                                            throw f(obj, objPut4);
                                        }
                                        o71Var.getClass();
                                        throw th7;
                                    }
                                    try {
                                        concurrentHashMap.remove(obj);
                                        o71Var.getClass();
                                        throw th7;
                                    } catch (Throwable th9) {
                                        throw h(obj, th9);
                                    }
                                }
                                yp6Var.unlock();
                                throw th;
                            }
                            l70.P(objInvoke);
                            if (objInvoke == obj4) {
                                objInvoke = null;
                            }
                        }
                    } else {
                        if (objInvoke != null) {
                            try {
                                concurrentHashMap.put(obj, hw3Var);
                                objInvoke = ((Function1) obj2).invoke(obj);
                                if (objInvoke == null) {
                                    obj4 = objInvoke;
                                }
                                objPut = concurrentHashMap.put(obj, obj4);
                                if (objPut == hw3Var) {
                                    assertionErrorF = f(obj, objPut);
                                    throw assertionErrorF;
                                }
                            } catch (Throwable th10) {
                                if (vl8.A(th10)) {
                                    try {
                                        Object objRemove4 = concurrentHashMap.remove(obj);
                                        if (objRemove4 != hw3Var) {
                                            throw e(obj, objRemove4);
                                        }
                                        throw th10;
                                    } catch (Throwable th11) {
                                        throw h(obj, th11);
                                    }
                                }
                                if (th10 != assertionErrorF) {
                                    Object objPut5 = concurrentHashMap.put(obj, new l68(th10));
                                    if (objPut5 != hw3Var) {
                                        throw f(obj, objPut5);
                                    }
                                    o71Var.getClass();
                                    throw th10;
                                }
                                try {
                                    concurrentHashMap.remove(obj);
                                    o71Var.getClass();
                                    throw th10;
                                } catch (Throwable th12) {
                                    throw h(obj, th12);
                                }
                            }
                            yp6Var.unlock();
                            throw th;
                        }
                        l70.P(objInvoke);
                        if (objInvoke == obj4) {
                            objInvoke = null;
                        }
                    }
                    yp6Var.unlock();
                    return objInvoke;
                } catch (Throwable th13) {
                    yp6Var.unlock();
                    throw th13;
                }
        }
    }
}
