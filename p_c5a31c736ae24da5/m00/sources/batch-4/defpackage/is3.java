package defpackage;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Comparator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class is3 extends AbstractMap implements Serializable {
    public static final y94 F = new y94(11);
    public final hs3 C;
    public gs3 D;
    public gs3 E;
    public final boolean y;
    public hs3 z;
    public int A = 0;
    public int B = 0;
    public final Comparator x = F;

    public is3(boolean z) {
        this.y = z;
        this.C = new hs3(z);
    }

    public final hs3 a(Object obj, boolean z) {
        int iCompareTo;
        hs3 hs3Var;
        hs3 hs3Var2 = this.z;
        y94 y94Var = F;
        Comparator comparator = this.x;
        if (hs3Var2 != null) {
            Comparable comparable = comparator == y94Var ? (Comparable) obj : null;
            while (true) {
                Object obj2 = hs3Var2.C;
                iCompareTo = comparable != null ? comparable.compareTo(obj2) : comparator.compare(obj, obj2);
                if (iCompareTo == 0) {
                    return hs3Var2;
                }
                hs3 hs3Var3 = iCompareTo < 0 ? hs3Var2.y : hs3Var2.z;
                if (hs3Var3 == null) {
                    break;
                }
                hs3Var2 = hs3Var3;
            }
        } else {
            iCompareTo = 0;
        }
        hs3 hs3Var4 = hs3Var2;
        if (!z) {
            return null;
        }
        hs3 hs3Var5 = this.C;
        if (hs3Var4 != null) {
            hs3Var = new hs3(this.y, hs3Var4, obj, hs3Var5, hs3Var5.B);
            if (iCompareTo < 0) {
                hs3Var4.y = hs3Var;
            } else {
                hs3Var4.z = hs3Var;
            }
            b(hs3Var4, true);
        } else {
            if (comparator == y94Var && !(obj instanceof Comparable)) {
                throw new ClassCastException(obj.getClass().getName().concat(" is not Comparable"));
            }
            hs3Var = new hs3(this.y, hs3Var4, obj, hs3Var5, hs3Var5.B);
            this.z = hs3Var;
        }
        this.A++;
        this.B++;
        return hs3Var;
    }

    public final void b(hs3 hs3Var, boolean z) {
        while (hs3Var != null) {
            hs3 hs3Var2 = hs3Var.y;
            hs3 hs3Var3 = hs3Var.z;
            int i = hs3Var2 != null ? hs3Var2.F : 0;
            int i2 = hs3Var3 != null ? hs3Var3.F : 0;
            int i3 = i - i2;
            if (i3 == -2) {
                hs3 hs3Var4 = hs3Var3.y;
                hs3 hs3Var5 = hs3Var3.z;
                int i4 = (hs3Var4 != null ? hs3Var4.F : 0) - (hs3Var5 != null ? hs3Var5.F : 0);
                if (i4 == -1 || (i4 == 0 && !z)) {
                    e(hs3Var);
                } else {
                    f(hs3Var3);
                    e(hs3Var);
                }
                if (z) {
                    return;
                }
            } else if (i3 == 2) {
                hs3 hs3Var6 = hs3Var2.y;
                hs3 hs3Var7 = hs3Var2.z;
                int i5 = (hs3Var6 != null ? hs3Var6.F : 0) - (hs3Var7 != null ? hs3Var7.F : 0);
                if (i5 == 1 || (i5 == 0 && !z)) {
                    f(hs3Var);
                } else {
                    e(hs3Var2);
                    f(hs3Var);
                }
                if (z) {
                    return;
                }
            } else if (i3 == 0) {
                hs3Var.F = i + 1;
                if (z) {
                    return;
                }
            } else {
                hs3Var.F = Math.max(i, i2) + 1;
                if (!z) {
                    return;
                }
            }
            hs3Var = hs3Var.x;
        }
    }

    public final void c(hs3 hs3Var, boolean z) {
        hs3 hs3Var2;
        hs3 hs3Var3;
        int i;
        if (z) {
            hs3 hs3Var4 = hs3Var.B;
            hs3Var4.A = hs3Var.A;
            hs3Var.A.B = hs3Var4;
        }
        hs3 hs3Var5 = hs3Var.y;
        hs3 hs3Var6 = hs3Var.z;
        hs3 hs3Var7 = hs3Var.x;
        int i2 = 0;
        if (hs3Var5 == null || hs3Var6 == null) {
            if (hs3Var5 != null) {
                d(hs3Var, hs3Var5);
                hs3Var.y = null;
            } else if (hs3Var6 != null) {
                d(hs3Var, hs3Var6);
                hs3Var.z = null;
            } else {
                d(hs3Var, null);
            }
            b(hs3Var7, false);
            this.A--;
            this.B++;
            return;
        }
        if (hs3Var5.F > hs3Var6.F) {
            hs3 hs3Var8 = hs3Var5.z;
            while (true) {
                hs3 hs3Var9 = hs3Var8;
                hs3Var3 = hs3Var5;
                hs3Var5 = hs3Var9;
                if (hs3Var5 == null) {
                    break;
                } else {
                    hs3Var8 = hs3Var5.z;
                }
            }
        } else {
            hs3 hs3Var10 = hs3Var6.y;
            while (true) {
                hs3Var2 = hs3Var6;
                hs3Var6 = hs3Var10;
                if (hs3Var6 == null) {
                    break;
                } else {
                    hs3Var10 = hs3Var6.y;
                }
            }
            hs3Var3 = hs3Var2;
        }
        c(hs3Var3, false);
        hs3 hs3Var11 = hs3Var.y;
        if (hs3Var11 != null) {
            i = hs3Var11.F;
            hs3Var3.y = hs3Var11;
            hs3Var11.x = hs3Var3;
            hs3Var.y = null;
        } else {
            i = 0;
        }
        hs3 hs3Var12 = hs3Var.z;
        if (hs3Var12 != null) {
            i2 = hs3Var12.F;
            hs3Var3.z = hs3Var12;
            hs3Var12.x = hs3Var3;
            hs3Var.z = null;
        }
        hs3Var3.F = Math.max(i, i2) + 1;
        d(hs3Var, hs3Var3);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.z = null;
        this.A = 0;
        this.B++;
        hs3 hs3Var = this.C;
        hs3Var.B = hs3Var;
        hs3Var.A = hs3Var;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        hs3 hs3VarA = null;
        if (obj != null) {
            try {
                hs3VarA = a(obj, false);
            } catch (ClassCastException unused) {
            }
        }
        return hs3VarA != null;
    }

    public final void d(hs3 hs3Var, hs3 hs3Var2) {
        hs3 hs3Var3 = hs3Var.x;
        hs3Var.x = null;
        if (hs3Var2 != null) {
            hs3Var2.x = hs3Var3;
        }
        if (hs3Var3 == null) {
            this.z = hs3Var2;
        } else if (hs3Var3.y == hs3Var) {
            hs3Var3.y = hs3Var2;
        } else {
            hs3Var3.z = hs3Var2;
        }
    }

    public final void e(hs3 hs3Var) {
        hs3 hs3Var2 = hs3Var.y;
        hs3 hs3Var3 = hs3Var.z;
        hs3 hs3Var4 = hs3Var3.y;
        hs3 hs3Var5 = hs3Var3.z;
        hs3Var.z = hs3Var4;
        if (hs3Var4 != null) {
            hs3Var4.x = hs3Var;
        }
        d(hs3Var, hs3Var3);
        hs3Var3.y = hs3Var;
        hs3Var.x = hs3Var3;
        int iMax = Math.max(hs3Var2 != null ? hs3Var2.F : 0, hs3Var4 != null ? hs3Var4.F : 0) + 1;
        hs3Var.F = iMax;
        hs3Var3.F = Math.max(iMax, hs3Var5 != null ? hs3Var5.F : 0) + 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        gs3 gs3Var = this.D;
        if (gs3Var != null) {
            return gs3Var;
        }
        gs3 gs3Var2 = new gs3(this, 0);
        this.D = gs3Var2;
        return gs3Var2;
    }

    public final void f(hs3 hs3Var) {
        hs3 hs3Var2 = hs3Var.y;
        hs3 hs3Var3 = hs3Var.z;
        hs3 hs3Var4 = hs3Var2.y;
        hs3 hs3Var5 = hs3Var2.z;
        hs3Var.y = hs3Var5;
        if (hs3Var5 != null) {
            hs3Var5.x = hs3Var;
        }
        d(hs3Var, hs3Var2);
        hs3Var2.z = hs3Var;
        hs3Var.x = hs3Var2;
        int iMax = Math.max(hs3Var3 != null ? hs3Var3.F : 0, hs3Var5 != null ? hs3Var5.F : 0) + 1;
        hs3Var.F = iMax;
        hs3Var2.F = Math.max(iMax, hs3Var4 != null ? hs3Var4.F : 0) + 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        hs3 hs3VarA;
        if (obj != null) {
            try {
                hs3VarA = a(obj, false);
            } catch (ClassCastException unused) {
                hs3VarA = null;
            }
        } else {
            hs3VarA = null;
        }
        if (hs3VarA != null) {
            return hs3VarA.E;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        gs3 gs3Var = this.E;
        if (gs3Var != null) {
            return gs3Var;
        }
        gs3 gs3Var2 = new gs3(this, 1);
        this.E = gs3Var2;
        return gs3Var2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        if (obj == null) {
            of7.p("key == null");
            return null;
        }
        if (obj2 == null && !this.y) {
            of7.p("value == null");
            return null;
        }
        hs3 hs3VarA = a(obj, true);
        Object obj3 = hs3VarA.E;
        hs3VarA.E = obj2;
        return obj3;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        hs3 hs3VarA;
        if (obj != null) {
            try {
                hs3VarA = a(obj, false);
            } catch (ClassCastException unused) {
                hs3VarA = null;
            }
        } else {
            hs3VarA = null;
        }
        if (hs3VarA != null) {
            c(hs3VarA, true);
        }
        if (hs3VarA != null) {
            return hs3VarA.E;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.A;
    }
}
