package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class hs3 implements Map.Entry {
    public hs3 A;
    public hs3 B;
    public final Object C;
    public final boolean D;
    public Object E;
    public int F;
    public hs3 x;
    public hs3 y;
    public hs3 z;

    public hs3(boolean z, hs3 hs3Var, Object obj, hs3 hs3Var2, hs3 hs3Var3) {
        this.x = hs3Var;
        this.C = obj;
        this.D = z;
        this.F = 1;
        this.A = hs3Var2;
        this.B = hs3Var3;
        hs3Var3.A = this;
        hs3Var2.B = this;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = this.C;
            if (obj2 != null ? obj2.equals(entry.getKey()) : entry.getKey() == null) {
                Object obj3 = this.E;
                if (obj3 == null) {
                    if (entry.getValue() == null) {
                        return true;
                    }
                } else if (obj3.equals(entry.getValue())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.C;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.E;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object obj = this.C;
        int iHashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.E;
        return iHashCode ^ (obj2 != null ? obj2.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (obj == null && !this.D) {
            of7.p("value == null");
            return null;
        }
        Object obj2 = this.E;
        this.E = obj;
        return obj2;
    }

    public final String toString() {
        return this.C + "=" + this.E;
    }

    public hs3(boolean z) {
        this.C = null;
        this.D = z;
        this.B = this;
        this.A = this;
    }
}
