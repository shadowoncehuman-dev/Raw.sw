package defpackage;

import android.util.SparseIntArray;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class j85 {
    public final m85 a;
    public final wo4 b;
    public final m85 c;
    public final vo4 d;
    public final m85 e;
    public final wo4 f;
    public final m85 g;
    public final wo4 h;
    public final String i;
    public final int j;

    public j85(kl4 kl4Var) {
        ej2.z();
        this.a = new m85(m71.a);
        wo4 wo4VarS = wo4.s();
        wo4VarS.getClass();
        this.b = wo4VarS;
        int i = s81.a;
        SparseIntArray sparseIntArray = new SparseIntArray();
        for (int i2 = 131072; i2 <= 4194304; i2 *= 2) {
            sparseIntArray.put(i2, i);
        }
        this.c = new m85(sparseIntArray, 131072, 4194304, i);
        vo4 vo4VarK = vo4.k();
        vo4VarK.getClass();
        this.d = vo4VarK;
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        sparseIntArray2.put(1024, 5);
        sparseIntArray2.put(2048, 5);
        sparseIntArray2.put(4096, 5);
        sparseIntArray2.put(8192, 5);
        sparseIntArray2.put(16384, 5);
        sparseIntArray2.put(32768, 5);
        sparseIntArray2.put(65536, 5);
        sparseIntArray2.put(131072, 5);
        sparseIntArray2.put(262144, 2);
        sparseIntArray2.put(524288, 2);
        sparseIntArray2.put(1048576, 2);
        this.e = new m85(sparseIntArray2);
        wo4 wo4VarS2 = wo4.s();
        wo4VarS2.getClass();
        this.f = wo4VarS2;
        SparseIntArray sparseIntArray3 = new SparseIntArray();
        sparseIntArray3.put(16384, 5);
        this.g = new m85(sparseIntArray3);
        wo4 wo4VarS3 = wo4.s();
        wo4VarS3.getClass();
        this.h = wo4VarS3;
        this.i = "legacy";
        this.j = 4194304;
        ej2.z();
    }
}
