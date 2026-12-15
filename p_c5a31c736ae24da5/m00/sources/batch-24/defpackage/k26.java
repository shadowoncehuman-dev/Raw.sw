package defpackage;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class k26 {
    public static final j26 Companion = new j26();

    public static final k26 create(t94 t94Var, byte[] bArr) {
        j26 j26Var = Companion;
        j26Var.getClass();
        bArr.getClass();
        return j26.c(j26Var, t94Var, bArr, 0, 12);
    }

    public abstract long contentLength();

    public abstract t94 contentType();

    public boolean isDuplex() {
        return false;
    }

    public boolean isOneShot() {
        return false;
    }

    public abstract void writeTo(p60 p60Var);

    public static final k26 create(t94 t94Var, File file) {
        Companion.getClass();
        file.getClass();
        return new wv0(t94Var, 1, file);
    }

    public static final k26 create(t94 t94Var, byte[] bArr, int i) {
        j26 j26Var = Companion;
        j26Var.getClass();
        bArr.getClass();
        return j26.c(j26Var, t94Var, bArr, i, 8);
    }

    public static final k26 create(String str, t94 t94Var) {
        Companion.getClass();
        return j26.b(str, t94Var);
    }

    public static final k26 create(byte[] bArr) {
        j26 j26Var = Companion;
        j26Var.getClass();
        bArr.getClass();
        return j26.d(j26Var, bArr, null, 0, 7);
    }

    public static final k26 create(byte[] bArr, t94 t94Var) {
        j26 j26Var = Companion;
        j26Var.getClass();
        bArr.getClass();
        return j26.d(j26Var, bArr, t94Var, 0, 6);
    }

    public static final k26 create(byte[] bArr, t94 t94Var, int i) {
        j26 j26Var = Companion;
        j26Var.getClass();
        bArr.getClass();
        return j26.d(j26Var, bArr, t94Var, i, 4);
    }

    public static final k26 create(byte[] bArr, t94 t94Var, int i, int i2) {
        Companion.getClass();
        return j26.a(t94Var, bArr, i, i2);
    }

    public static final k26 create(x80 x80Var, t94 t94Var) {
        Companion.getClass();
        x80Var.getClass();
        return new wv0(t94Var, 2, x80Var);
    }

    public static final k26 create(t94 t94Var, x80 x80Var) {
        Companion.getClass();
        x80Var.getClass();
        return new wv0(t94Var, 2, x80Var);
    }

    public static final k26 create(File file, t94 t94Var) {
        Companion.getClass();
        file.getClass();
        return new wv0(t94Var, 1, file);
    }

    public static final k26 create(t94 t94Var, String str) {
        Companion.getClass();
        str.getClass();
        return j26.b(str, t94Var);
    }

    public static final k26 create(t94 t94Var, byte[] bArr, int i, int i2) {
        Companion.getClass();
        bArr.getClass();
        return j26.a(t94Var, bArr, i, i2);
    }
}
