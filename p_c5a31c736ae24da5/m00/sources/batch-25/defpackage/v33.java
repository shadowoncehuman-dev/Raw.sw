package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class v33 implements dw5 {
    public final if4 x;

    public v33(if4 if4Var) {
        this.x = if4Var;
    }

    public final boolean equals(Object obj) {
        v33 v33Var = obj instanceof v33 ? (v33) obj : null;
        return this.x.equals(v33Var != null ? v33Var.x : null);
    }

    public final vn3 getType() {
        bq6 bq6VarZ = this.x.Z();
        bq6VarZ.getClass();
        return bq6VarZ;
    }

    public final int hashCode() {
        return this.x.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Class{");
        bq6 bq6VarZ = this.x.Z();
        bq6VarZ.getClass();
        sb.append(bq6VarZ);
        sb.append('}');
        return sb.toString();
    }
}
