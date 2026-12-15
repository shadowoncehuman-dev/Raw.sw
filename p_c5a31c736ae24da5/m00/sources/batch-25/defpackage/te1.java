package defpackage;

import java.util.ArrayList;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public enum te1 {
    VISIBILITY(true),
    MODALITY(true),
    OVERRIDE(true),
    ANNOTATIONS(false),
    INNER(true),
    MEMBER_KIND(true),
    DATA(true),
    INLINE(true),
    EXPECT(true),
    ACTUAL(true),
    CONST(true),
    LATEINIT(true),
    FUN(true),
    VALUE(true);

    public static final Set y;
    public static final Set z;
    public final boolean x;

    static {
        te1[] te1VarArrValues = values();
        ArrayList arrayList = new ArrayList();
        for (te1 te1Var : te1VarArrValues) {
            if (te1Var.x) {
                arrayList.add(te1Var);
            }
        }
        y = gl0.f1(arrayList);
        z = zk.z0(values());
    }

    te1(boolean z2) {
        this.x = z2;
    }
}
