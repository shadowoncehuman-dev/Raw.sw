package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public enum de5 implements x63 {
    BYTE(0),
    CHAR(1),
    SHORT(2),
    INT(3),
    LONG(4),
    FLOAT(5),
    DOUBLE(6),
    BOOLEAN(7),
    STRING(8),
    CLASS(9),
    ENUM(10),
    ANNOTATION(11),
    ARRAY(12);

    public final int x;

    de5(int i) {
        this.x = i;
    }

    public static de5 b(int i) {
        switch (i) {
            case BinaryTag.BOOLEAN /* 0 */:
                return BYTE;
            case 1:
                return CHAR;
            case BinaryTag.INT /* 2 */:
                return SHORT;
            case BinaryTag.LONG /* 3 */:
                return INT;
            case BinaryTag.FLOAT /* 4 */:
                return LONG;
            case BinaryTag.DOUBLE /* 5 */:
                return FLOAT;
            case BinaryTag.LIST /* 6 */:
                return DOUBLE;
            case BinaryTag.MAP /* 7 */:
                return BOOLEAN;
            case 8:
                return STRING;
            case BinaryTag.BYTE_ARRAY /* 9 */:
                return CLASS;
            case BinaryTag.EXTERNAL_SCHEMA /* 10 */:
                return ENUM;
            case 11:
                return ANNOTATION;
            case 12:
                return ARRAY;
            default:
                return null;
        }
    }

    @Override // defpackage.x63
    public final int a() {
        return this.x;
    }
}
