package defpackage;

import java.security.AccessControlException;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class cv5 implements nn3 {
    public static final boolean F;
    public static final HashMap G;
    public String[] A;
    public String[] B;
    public String[] C;
    public hn3 D;
    public String[] E;
    public int[] x;
    public String y;
    public int z;

    static {
        try {
            F = "true".equals(System.getProperty("kotlin.ignore.old.metadata"));
        } catch (AccessControlException unused) {
            F = false;
        }
        HashMap map = new HashMap();
        G = map;
        map.put(yh7.L(new nf2("kotlin.jvm.internal.KotlinClass")), hn3.CLASS);
        map.put(yh7.L(new nf2("kotlin.jvm.internal.KotlinFileFacade")), hn3.FILE_FACADE);
        map.put(yh7.L(new nf2("kotlin.jvm.internal.KotlinMultifileClass")), hn3.MULTIFILE_CLASS);
        map.put(yh7.L(new nf2("kotlin.jvm.internal.KotlinMultifileClassPart")), hn3.MULTIFILE_CLASS_PART);
        map.put(yh7.L(new nf2("kotlin.jvm.internal.KotlinSyntheticClass")), hn3.SYNTHETIC_CLASS);
    }

    public final ln3 a(uh0 uh0Var, ay5 ay5Var) {
        hn3 hn3Var;
        nf2 nf2VarA = uh0Var.a();
        if (nf2VarA.equals(gf3.a)) {
            return new k66(this);
        }
        if (nf2VarA.equals(gf3.o)) {
            return new r21(this);
        }
        if (F || this.D != null || (hn3Var = (hn3) G.get(uh0Var)) == null) {
            return null;
        }
        this.D = hn3Var;
        return new no2(this);
    }
}
