package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class bv5 extends ko8 {
    public final /* synthetic */ no2 A;
    public final /* synthetic */ int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bv5(no2 no2Var, int i) {
        super(12);
        this.z = i;
        this.A = no2Var;
    }

    public final void Y0(String[] strArr) {
        int i = this.z;
        no2 no2Var = this.A;
        switch (i) {
            case BinaryTag.BOOLEAN /* 0 */:
                if (strArr == null) {
                    p70.s("Argument for @NotNull parameter 'data' of kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$OldDeprecatedAnnotationArgumentVisitor$1.visitEnd must not be null");
                } else {
                    ((cv5) no2Var.x).A = strArr;
                }
                break;
            default:
                if (strArr == null) {
                    p70.s("Argument for @NotNull parameter 'data' of kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$OldDeprecatedAnnotationArgumentVisitor$2.visitEnd must not be null");
                } else {
                    ((cv5) no2Var.x).B = strArr;
                }
                break;
        }
    }
}
