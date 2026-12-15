package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class i06 extends s33 {
    public final transient i33 A;
    public final transient Object[] B;
    public final transient int C;
    public final transient int D;

    public i06(i33 i33Var, Object[] objArr, int i, int i2) {
        this.A = i33Var;
        this.B = objArr;
        this.C = i;
        this.D = i2;
    }

    public final int b(int i, Object[] objArr) {
        return a().b(i, objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.A.get(key))) {
                return true;
            }
        }
        return false;
    }

    public final boolean g() {
        return true;
    }

    public final em7 h() {
        return a().m(0);
    }

    @Override // defpackage.s33
    public final e33 l() {
        return new h06(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.D;
    }
}
