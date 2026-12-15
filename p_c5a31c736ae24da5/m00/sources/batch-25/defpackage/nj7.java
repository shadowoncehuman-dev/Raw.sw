package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class nj7 extends r63 {
    public final /* synthetic */ int b = 0;

    public nj7(byte b) {
        super(Byte.valueOf(b));
    }

    public final vn3 a(nf4 nf4Var) {
        bq6 bq6VarZ;
        bq6 bq6VarZ2;
        bq6 bq6VarZ3;
        bq6 bq6VarZ4;
        int i = this.b;
        zt1 zt1Var = zt1.W;
        nf4Var.getClass();
        switch (i) {
            case 0:
                if4 if4VarS = qx4.s(nf4Var, uy6.S);
                return (if4VarS == null || (bq6VarZ = if4VarS.Z()) == null) ? au1.c(zt1Var, new String[]{"UByte"}) : bq6VarZ;
            case 1:
                if4 if4VarS2 = qx4.s(nf4Var, uy6.U);
                return (if4VarS2 == null || (bq6VarZ2 = if4VarS2.Z()) == null) ? au1.c(zt1Var, new String[]{"UInt"}) : bq6VarZ2;
            case 2:
                if4 if4VarS3 = qx4.s(nf4Var, uy6.V);
                return (if4VarS3 == null || (bq6VarZ3 = if4VarS3.Z()) == null) ? au1.c(zt1Var, new String[]{"ULong"}) : bq6VarZ3;
            default:
                if4 if4VarS4 = qx4.s(nf4Var, uy6.T);
                return (if4VarS4 == null || (bq6VarZ4 = if4VarS4.Z()) == null) ? au1.c(zt1Var, new String[]{"UShort"}) : bq6VarZ4;
        }
    }

    public final String toString() {
        int i = this.b;
        Object obj = ((pq0) this).a;
        switch (i) {
            case 0:
                return ((Number) obj).intValue() + ".toUByte()";
            case 1:
                return ((Number) obj).intValue() + ".toUInt()";
            case 2:
                return ((Number) obj).longValue() + ".toULong()";
            default:
                return ((Number) obj).intValue() + ".toUShort()";
        }
    }

    public nj7(short s) {
        super(Short.valueOf(s));
    }

    public nj7(int i) {
        super(Integer.valueOf(i));
    }

    public nj7(long j) {
        super(Long.valueOf(j));
    }
}
