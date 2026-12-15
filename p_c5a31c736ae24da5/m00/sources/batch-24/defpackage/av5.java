package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class av5 extends ko8 {
    public final /* synthetic */ ln3 A;
    public final /* synthetic */ int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ av5(ln3 ln3Var, int i) {
        super(12);
        this.z = i;
        this.A = ln3Var;
    }

    public final void Y0(String[] strArr) {
        int i = this.z;
        ln3 ln3Var = this.A;
        switch (i) {
            case BinaryTag.BOOLEAN /* 0 */:
                if (strArr == null) {
                    p70.s("Argument for @NotNull parameter 'result' of kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinMetadataArgumentVisitor$1.visitEnd must not be null");
                } else {
                    ((cv5) ((k66) ln3Var).x).A = strArr;
                }
                break;
            case 1:
                if (strArr == null) {
                    p70.s("Argument for @NotNull parameter 'result' of kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinMetadataArgumentVisitor$2.visitEnd must not be null");
                } else {
                    ((cv5) ((k66) ln3Var).x).B = strArr;
                }
                break;
            default:
                if (strArr == null) {
                    p70.s("Argument for @NotNull parameter 'result' of kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinSerializedIrArgumentVisitor$1.visitEnd must not be null");
                } else {
                    ((cv5) ((r21) ln3Var).x).E = strArr;
                }
                break;
        }
    }
}
