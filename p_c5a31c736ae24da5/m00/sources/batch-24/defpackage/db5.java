package defpackage;

import java.util.Set;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public enum db5 {
    BOOLEAN("Boolean"),
    CHAR("Char"),
    BYTE("Byte"),
    SHORT("Short"),
    INT("Int"),
    FLOAT("Float"),
    LONG("Long"),
    DOUBLE("Double");

    public final Lazy A;
    public final vi4 x;
    public final vi4 y;
    public final Lazy z;
    public static final Set B = zk.z0(new db5[]{CHAR, BYTE, SHORT, INT, FLOAT, LONG, DOUBLE});

    db5(String str) {
        this.x = vi4.e(str);
        this.y = vi4.e(str.concat("Array"));
        cb5 cb5Var = new cb5(this, 0);
        fq3 fq3Var = fq3.y;
        this.z = ej2.A(fq3Var, cb5Var);
        this.A = ej2.A(fq3Var, new cb5(this, 1));
    }
}
