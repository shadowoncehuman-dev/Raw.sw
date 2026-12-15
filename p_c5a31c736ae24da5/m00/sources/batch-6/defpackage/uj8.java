package defpackage;

import android.os.Bundle;
import java.util.EnumMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class uj8 {
    public static final uj8 c = new uj8(100);
    public final EnumMap a;
    public final int b;

    public uj8(int i) {
        EnumMap enumMap = new EnumMap(sj8.class);
        this.a = enumMap;
        sj8 sj8Var = sj8.y;
        pj8 pj8Var = pj8.y;
        enumMap.put(sj8Var, pj8Var);
        enumMap.put(sj8.z, pj8Var);
        this.b = i;
    }

    public static String a(int i) {
        if (i == -30) {
            return "TCF";
        }
        if (i == -20) {
            return "API";
        }
        if (i == -10) {
            return "MANIFEST";
        }
        if (i == 0) {
            return "1P_API";
        }
        if (i == 30) {
            return "1P_INIT";
        }
        if (i != 90) {
            return i != 100 ? "OTHER" : "UNKNOWN";
        }
        return "REMOTE_CONFIG";
    }

    public static uj8 b(int i, Bundle bundle) {
        if (bundle == null) {
            return new uj8(i);
        }
        EnumMap enumMap = new EnumMap(sj8.class);
        for (sj8 sj8Var : rj8.y.x) {
            enumMap.put(sj8Var, d(bundle.getString(sj8Var.x)));
        }
        return new uj8(enumMap, i);
    }

    public static uj8 c(int i, String str) {
        EnumMap enumMap = new EnumMap(sj8.class);
        sj8[] sj8VarArr = rj8.y.x;
        for (int i2 = 0; i2 < sj8VarArr.length; i2++) {
            String str2 = str == null ? "" : str;
            sj8 sj8Var = sj8VarArr[i2];
            int i3 = i2 + 2;
            if (i3 < str2.length()) {
                enumMap.put(sj8Var, e(str2.charAt(i3)));
            } else {
                enumMap.put(sj8Var, pj8.y);
            }
        }
        return new uj8(enumMap, i);
    }

    public static pj8 d(String str) {
        pj8 pj8Var = pj8.y;
        if (str == null) {
            return pj8Var;
        }
        if (str.equals("granted")) {
            return pj8.B;
        }
        return str.equals("denied") ? pj8.A : pj8Var;
    }

    public static pj8 e(char c2) {
        if (c2 == '+') {
            return pj8.z;
        }
        if (c2 != '0') {
            return c2 != '1' ? pj8.y : pj8.B;
        }
        return pj8.A;
    }

    public static char h(pj8 pj8Var) {
        if (pj8Var == null) {
            return '-';
        }
        int iOrdinal = pj8Var.ordinal();
        if (iOrdinal == 1) {
            return '+';
        }
        if (iOrdinal != 2) {
            return iOrdinal != 3 ? '-' : '1';
        }
        return '0';
    }

    public static boolean l(int i, int i2) {
        int i3 = -30;
        if (i == -20) {
            if (i2 == -30) {
                return true;
            }
            i = -20;
        }
        if (i != -30) {
            i3 = i;
        } else if (i2 == -20) {
            return true;
        }
        return i3 == i2 || i < i2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof uj8) {
            uj8 uj8Var = (uj8) obj;
            for (sj8 sj8Var : rj8.y.x) {
                if (this.a.get(sj8Var) == uj8Var.a.get(sj8Var)) {
                }
            }
            if (this.b == uj8Var.b) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0030 */
    public final String f() {
        int iOrdinal;
        StringBuilder sb = new StringBuilder("G1");
        for (sj8 sj8Var : rj8.y.x) {
            pj8 pj8Var = (pj8) this.a.get(sj8Var);
            char c2 = '-';
            if (pj8Var != null && (iOrdinal = pj8Var.ordinal()) != 0) {
                if (iOrdinal == 1) {
                    c2 = '1';
                } else if (iOrdinal == 2) {
                    c2 = '0';
                } else if (iOrdinal == 3) {
                    c2 = '1';
                }
            }
            sb.append(c2);
        }
        return sb.toString();
    }

    public final String g() {
        StringBuilder sb = new StringBuilder("G1");
        for (sj8 sj8Var : rj8.y.x) {
            sb.append(h((pj8) this.a.get(sj8Var)));
        }
        return sb.toString();
    }

    public final int hashCode() {
        Iterator it = this.a.values().iterator();
        int iHashCode = this.b * 17;
        while (it.hasNext()) {
            iHashCode = (iHashCode * 31) + ((pj8) it.next()).hashCode();
        }
        return iHashCode;
    }

    public final boolean i(sj8 sj8Var) {
        return ((pj8) this.a.get(sj8Var)) != pj8.A;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0031 */
    public final uj8 j(uj8 uj8Var) {
        EnumMap enumMap = new EnumMap(sj8.class);
        for (sj8 sj8Var : rj8.y.x) {
            pj8 pj8Var = (pj8) this.a.get(sj8Var);
            pj8 pj8Var2 = (pj8) uj8Var.a.get(sj8Var);
            if (pj8Var == null) {
                pj8Var = pj8Var2;
            } else if (pj8Var2 != null) {
                pj8 pj8Var3 = pj8.y;
                if (pj8Var == pj8Var3) {
                    pj8Var = pj8Var2;
                } else if (pj8Var2 != pj8Var3) {
                    pj8 pj8Var4 = pj8.z;
                    if (pj8Var == pj8Var4) {
                        pj8Var = pj8Var2;
                    } else if (pj8Var2 != pj8Var4) {
                        pj8 pj8Var5 = pj8.A;
                        pj8Var = (pj8Var == pj8Var5 || pj8Var2 == pj8Var5) ? pj8Var5 : pj8.B;
                    }
                }
            }
            if (pj8Var != null) {
                enumMap.put(sj8Var, pj8Var);
            }
        }
        return new uj8(enumMap, 100);
    }

    public final uj8 k(uj8 uj8Var) {
        EnumMap enumMap = new EnumMap(sj8.class);
        for (sj8 sj8Var : rj8.y.x) {
            pj8 pj8Var = (pj8) this.a.get(sj8Var);
            if (pj8Var == pj8.y) {
                pj8Var = (pj8) uj8Var.a.get(sj8Var);
            }
            if (pj8Var != null) {
                enumMap.put(sj8Var, pj8Var);
            }
        }
        return new uj8(enumMap, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("source=");
        sb.append(a(this.b));
        for (sj8 sj8Var : rj8.y.x) {
            sb.append(",");
            sb.append(sj8Var.x);
            sb.append("=");
            pj8 pj8Var = (pj8) this.a.get(sj8Var);
            if (pj8Var == null) {
                pj8Var = pj8.y;
            }
            sb.append(pj8Var);
        }
        return sb.toString();
    }

    public uj8(EnumMap enumMap, int i) {
        EnumMap enumMap2 = new EnumMap(sj8.class);
        this.a = enumMap2;
        enumMap2.putAll(enumMap);
        this.b = i;
    }
}
