package io.github.expo.modules.v2.types;

import io.github.expo.kolibri.binary.BinaryTag;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\n\b\u0087@\u0018\u0000 ,2\u00020\u0001:\u0001,B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0086\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0013H\u0080\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0017H\u0080\u0002¢\u0006\u0004\b\u0018\u0010\u0015J\r\u0010\u0019\u001a\u00020\u000e¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\"\u001a\u00020#H\u0016¢\u0006\u0004\b$\u0010%J\u001a\u0010&\u001a\u00020\n2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b(\u0010)J\u0010\u0010*\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b+\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u001c\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0005R\u0011\u0010\t\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010 \u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b!\u0010\u001f\u0088\u0001\u0002¨\u0006-"}, d2 = {"Lio/github/expo/modules/v2/types/CppType;", "", "code", "", "constructor-impl", "(I)I", "getCode", "()I", "nullable", "isNullable", "", "nullable-IpqU398", "(IZ)I", "plus", "Lio/github/expo/modules/v2/types/TypeCodes;", "tail", "plus-wHJnekk", "(I[I)[I", "schemaId", "Lio/github/expo/modules/v2/records/SchemaId;", "plus-xzi7F-U$react_release", "(II)[I", "classId", "Lio/github/expo/modules/v2/sharedobjects/SharedClassId;", "plus-SrtlfEY$react_release", "toTypeCodes", "toTypeCodes-pj4Pta4", "(I)[I", "codeWithoutHeader", "getCodeWithoutHeader-impl",
    "isNullable-impl", "(I)Z", "usesBuffer", "getUsesBuffer-impl", "toString", "", "toString-impl", "(I)Ljava/lang/String;", "equals", "other", "equals-impl", "(ILjava/lang/Object;)Z", "hashCode", "hashCode-impl", "Companion", "react_release"}, k = 1, mv = {BinaryTag.INT, BinaryTag.INT, BinaryTag.BOOLEAN}, xi = 48)
public final class CppType {
    public static final int HEAD_FLAGS = 768;
    public static final int NULLABLE = 256;
    public static final int USES_BUFFER = 512;
    private final int code;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int BOOLEAN = m192constructorimpl(0);
    private static final int STRING = m192constructorimpl(1);
    private static final int INT = m192constructorimpl(2);
    private static final int LONG = m192constructorimpl(3);
    private static final int FLOAT = m192constructorimpl(4);
    private static final int DOUBLE = m192constructorimpl(5);
    private static final int LIST = m192constructorimpl(6);
    private static final int MAP = m192constructorimpl(7);
    private static final int ANY = m192constructorimpl(8);
    private static final int DOUBLE_ARRAY = m192constructorimpl(9);
    private static final int INT_ARRAY = m192constructorimpl(10);
    private static final int LONG_ARRAY = m192constructorimpl(11);
    private static final int FLOAT_ARRAY = m192constructorimpl(12);
    private static final int BOOLEAN_ARRAY = m192constructorimpl(13);
    private static final int BYTE_ARRAY = m192constructorimpl(14);
    private static final int RECORD = m192constructorimpl(15);
    private static final int JS_VALUE = m192constructorimpl(16);
    private static final int JS_OBJECT = m192constructorimpl(17);
    private static final int UNIT = m192constructorimpl(18);
    private static final int BOX_INT = m192constructorimpl(19);
    private static final int BOX_BOOLEAN = m192constructorimpl(20);
    private static final int BOX_LONG = m192constructorimpl(21);
    private static final int BOX_FLOAT = m192constructorimpl(22);
    private static final int BOX_DOUBLE = m192constructorimpl(23);
    private static final int SHARED_OBJECT = m192constructorimpl(24);

    private /* synthetic */ CppType(int i) {
        this.code = i;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ CppType m191boximpl(int i) {
        return new CppType(i);
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m193equalsimpl(int i, Object obj) {
        return (obj instanceof CppType) && i == ((CppType) obj).m206unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m194equalsimpl0(int i, int i2) {
        return i == i2;
    }

    /* JADX INFO: renamed from: getCodeWithoutHeader-impl, reason: not valid java name */
    public static final int m195getCodeWithoutHeaderimpl(int i) {
        return i & (-769);
    }

    /* JADX INFO: renamed from: getUsesBuffer-impl, reason: not valid java name */
    public static final boolean m196getUsesBufferimpl(int i) {
        return (i & USES_BUFFER) != 0;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m197hashCodeimpl(int i) {
        return Integer.hashCode(i);
    }

    /* JADX INFO: renamed from: isNullable-impl, reason: not valid java name */
    public static final boolean m198isNullableimpl(int i) {
        return (i & NULLABLE) != 0;
    }

    /* JADX INFO: renamed from: nullable-IpqU398, reason: not valid java name */
    public static final int m199nullableIpqU398(int i, boolean z) {
        return z ? m192constructorimpl(i | NULLABLE) : i;
    }

    /* JADX INFO: renamed from: nullable-IpqU398$default, reason: not valid java name */
    public static /* synthetic */ int m200nullableIpqU398$default(int i, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = true;
        }
        return m199nullableIpqU398(i, z);
    }

    /* JADX INFO: renamed from: plus-wHJnekk, reason: not valid java name */
    public static final int[] m202pluswHJnekk(int i, int[] iArr) {
        iArr.getClass();
        int[] iArr2 = new int[TypeCodes.m240getSizeimpl(iArr) + 1];
        iArr2[0] = i;
        zk.W(0, 12, iArr, iArr2);
        return TypeCodes.m233constructorimpl(iArr2);
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m204toStringimpl(int i) {
        String strG;
        int iM192constructorimpl = m192constructorimpl(m195getCodeWithoutHeaderimpl(i));
        if (m194equalsimpl0(iM192constructorimpl, BOOLEAN)) {
            strG = "boolean";
        } else if (m194equalsimpl0(iM192constructorimpl, STRING)) {
            strG = "string";
        } else if (m194equalsimpl0(iM192constructorimpl, INT)) {
            strG = "int";
        } else if (m194equalsimpl0(iM192constructorimpl, LONG)) {
            strG = "long";
        } else if (m194equalsimpl0(iM192constructorimpl, FLOAT)) {
            strG = "float";
        } else if (m194equalsimpl0(iM192constructorimpl, DOUBLE)) {
            strG = "double";
        } else if (m194equalsimpl0(iM192constructorimpl, LIST)) {
            strG = "list";
        } else if (m194equalsimpl0(iM192constructorimpl, MAP)) {
            strG = "map";
        } else if (m194equalsimpl0(iM192constructorimpl, ANY)) {
            strG = "any";
        } else if (m194equalsimpl0(iM192constructorimpl, DOUBLE_ARRAY)) {
            strG = "double_array";
        } else if (m194equalsimpl0(iM192constructorimpl, INT_ARRAY)) {
            strG = "int_array";
        } else if (m194equalsimpl0(iM192constructorimpl, LONG_ARRAY)) {
            strG = "long_array";
        } else if (m194equalsimpl0(iM192constructorimpl, FLOAT_ARRAY)) {
            strG = "float_array";
        } else if (m194equalsimpl0(iM192constructorimpl, BOOLEAN_ARRAY)) {
            strG = "boolean_array";
        } else if (m194equalsimpl0(iM192constructorimpl, BYTE_ARRAY)) {
            strG = "byte_array";
        } else if (m194equalsimpl0(iM192constructorimpl, RECORD)) {
            strG = "record";
        } else if (m194equalsimpl0(iM192constructorimpl, JS_VALUE)) {
            strG = "js_value";
        } else if (m194equalsimpl0(iM192constructorimpl, JS_OBJECT)) {
            strG = "js_object";
        } else if (m194equalsimpl0(iM192constructorimpl, UNIT)) {
            strG = "unit";
        } else if (m194equalsimpl0(iM192constructorimpl, BOX_INT)) {
            strG = "box_int";
        } else if (m194equalsimpl0(iM192constructorimpl, BOX_BOOLEAN)) {
            strG = "box_boolean";
        } else if (m194equalsimpl0(iM192constructorimpl, BOX_LONG)) {
            strG = "box_long";
        } else if (m194equalsimpl0(iM192constructorimpl, BOX_FLOAT)) {
            strG = "box_float";
        } else if (m194equalsimpl0(iM192constructorimpl, BOX_DOUBLE)) {
            strG = "box_double";
        } else {
            strG = m194equalsimpl0(iM192constructorimpl, SHARED_OBJECT) ? "shared_object" : bv0.g("unknown(code=", i, ")");
        }
        return bv0.i(strG, m198isNullableimpl(i) ? "?" : "", m196getUsesBufferimpl(i) ? " (buffered)" : "");
    }

    /* JADX INFO: renamed from: toTypeCodes-pj4Pta4, reason: not valid java name */
    public static final int[] m205toTypeCodespj4Pta4(int i) {
        return TypeCodes.INSTANCE.m249ofDWjln38(i);
    }

    public boolean equals(Object obj) {
        return m193equalsimpl(this.code, obj);
    }

    public final int getCode() {
        return this.code;
    }

    public int hashCode() {
        return m197hashCodeimpl(this.code);
    }

    public String toString() {
        return m204toStringimpl(this.code);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m206unboximpl() {
        return this.code;
    }

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b4\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\t\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\n\u0010\u0007R\u0013\u0010\u000b\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\f\u0010\u0007R\u0013\u0010\r\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u000e\u0010\u0007R\u0013\u0010\u000f\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0010\u0010\u0007R\u0013\u0010\u0011\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0012\u0010\u0007R\u0013\u0010\u0013\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0014\u0010\u0007R\u0013\u0010\u0015\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0016\u0010\u0007R\u0013\u0010\u0017\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0018\u0010\u0007R\u0013\u0010\u0019\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u001a\u0010\u0007R\u0013\u0010\u001b\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u001c\u0010\u0007R\u0013\u0010\u001d\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u001e\u0010\u0007R\u0013\u0010\u001f\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b \u0010\u0007R\u0013\u0010!\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\"\u0010\u0007R\u0013\u0010#\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b$\u0010\u0007R\u0013\u0010%\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b&\u0010\u0007R\u0013\u0010'\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b(\u0010\u0007R\u0013\u0010)\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b*\u0010\u0007R\u0013\u0010+\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b,\u0010\u0007R\u0013\u0010-\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b.\u0010\u0007R\u0013\u0010/\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b0\u0010\u0007R\u0013\u00101\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b2\u0010\u0007R\u0013\u00103\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b4\u0010\u0007R\u0013\u00105\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b6\u0010\u0007R\u0013\u00107\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b8\u0010\u0007R\u000e\u00109\u001a\u00020:X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020:X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020:X\u0080T¢\u0006\u0002\n\u0000¨\u0006="},
        d2 = {"Lio/github/expo/modules/v2/types/CppType$Companion;", "", "<init>", "()V", "BOOLEAN", "Lio/github/expo/modules/v2/types/CppType;", "getBOOLEAN-z4oZP-Q", "()I", "I", "STRING", "getSTRING-z4oZP-Q", "INT", "getINT-z4oZP-Q", "LONG", "getLONG-z4oZP-Q", "FLOAT", "getFLOAT-z4oZP-Q", "DOUBLE", "getDOUBLE-z4oZP-Q", "LIST", "getLIST-z4oZP-Q", "MAP", "getMAP-z4oZP-Q", "ANY", "getANY-z4oZP-Q", "DOUBLE_ARRAY", "getDOUBLE_ARRAY-z4oZP-Q", "INT_ARRAY", "getINT_ARRAY-z4oZP-Q", "LONG_ARRAY", "getLONG_ARRAY-z4oZP-Q", "FLOAT_ARRAY", "getFLOAT_ARRAY-z4oZP-Q", "BOOLEAN_ARRAY", "getBOOLEAN_ARRAY-z4oZP-Q", "BYTE_ARRAY", "getBYTE_ARRAY-z4oZP-Q", "RECORD", "getRECORD-z4oZP-Q", "JS_VALUE", "getJS_VALUE-z4oZP-Q", "JS_OBJECT", "getJS_OBJECT-z4oZP-Q", "UNIT", "getUNIT-z4oZP-Q", "BOX_INT", "getBOX_INT-z4oZP-Q", "BOX_BOOLEAN", "getBOX_BOOLEAN-z4oZP-Q", "BOX_LONG", "getBOX_LONG-z4oZP-Q", "BOX_FLOAT", "getBOX_FLOAT-z4oZP-Q", "BOX_DOUBLE", "getBOX_DOUBLE-z4oZP-Q", "SHARED_OBJECT", "getSHARED_OBJECT-z4oZP-Q", "NULLABLE", "", "USES_BUFFER", "HEAD_FLAGS", "react_release"}, k = 1, mv = {BinaryTag.INT, BinaryTag.INT, BinaryTag.BOOLEAN}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: getANY-z4oZP-Q, reason: not valid java name */
        public final int m207getANYz4oZPQ() {
            return CppType.ANY;
        }

        /* JADX INFO: renamed from: getBOOLEAN-z4oZP-Q, reason: not valid java name */
        public final int m208getBOOLEANz4oZPQ() {
            return CppType.BOOLEAN;
        }

        /* JADX INFO: renamed from: getBOOLEAN_ARRAY-z4oZP-Q, reason: not valid java name */
        public final int m209getBOOLEAN_ARRAYz4oZPQ() {
            return CppType.BOOLEAN_ARRAY;
        }

        /* JADX INFO: renamed from: getBOX_BOOLEAN-z4oZP-Q, reason: not valid java name */
        public final int m210getBOX_BOOLEANz4oZPQ() {
            return CppType.BOX_BOOLEAN;
        }

        /* JADX INFO: renamed from: getBOX_DOUBLE-z4oZP-Q, reason: not valid java name */
        public final int m211getBOX_DOUBLEz4oZPQ() {
            return CppType.BOX_DOUBLE;
        }

        /* JADX INFO: renamed from: getBOX_FLOAT-z4oZP-Q, reason: not valid java name */
        public final int m212getBOX_FLOATz4oZPQ() {
            return CppType.BOX_FLOAT;
        }

        /* JADX INFO: renamed from: getBOX_INT-z4oZP-Q, reason: not valid java name */
        public final int m213getBOX_INTz4oZPQ() {
            return CppType.BOX_INT;
        }

        /* JADX INFO: renamed from: getBOX_LONG-z4oZP-Q, reason: not valid java name */
        public final int m214getBOX_LONGz4oZPQ() {
            return CppType.BOX_LONG;
        }

        /* JADX INFO: renamed from: getBYTE_ARRAY-z4oZP-Q, reason: not valid java name */
        public final int m215getBYTE_ARRAYz4oZPQ() {
            return CppType.BYTE_ARRAY;
        }

        /* JADX INFO: renamed from: getDOUBLE-z4oZP-Q, reason: not valid java name */
        public final int m216getDOUBLEz4oZPQ() {
            return CppType.DOUBLE;
        }

        /* JADX INFO: renamed from: getDOUBLE_ARRAY-z4oZP-Q, reason: not valid java name */
        public final int m217getDOUBLE_ARRAYz4oZPQ() {
            return CppType.DOUBLE_ARRAY;
        }

        /* JADX INFO: renamed from: getFLOAT-z4oZP-Q, reason: not valid java name */
        public final int m218getFLOATz4oZPQ() {
            return CppType.FLOAT;
        }

        /* JADX INFO: renamed from: getFLOAT_ARRAY-z4oZP-Q, reason: not valid java name */
        public final int m219getFLOAT_ARRAYz4oZPQ() {
            return CppType.FLOAT_ARRAY;
        }

        /* JADX INFO: renamed from: getINT-z4oZP-Q, reason: not valid java name */
        public final int m220getINTz4oZPQ() {
            return CppType.INT;
        }

        /* JADX INFO: renamed from: getINT_ARRAY-z4oZP-Q, reason: not valid java name */
        public final int m221getINT_ARRAYz4oZPQ() {
            return CppType.INT_ARRAY;
        }

        /* JADX INFO: renamed from: getJS_OBJECT-z4oZP-Q, reason: not valid java name */
        public final int m222getJS_OBJECTz4oZPQ() {
            return CppType.JS_OBJECT;
        }

        /* JADX INFO: renamed from: getJS_VALUE-z4oZP-Q, reason: not valid java name */
        public final int m223getJS_VALUEz4oZPQ() {
            return CppType.JS_VALUE;
        }

        /* JADX INFO: renamed from: getLIST-z4oZP-Q, reason: not valid java name */
        public final int m224getLISTz4oZPQ() {
            return CppType.LIST;
        }

        /* JADX INFO: renamed from: getLONG-z4oZP-Q, reason: not valid java name */
        public final int m225getLONGz4oZPQ() {
            return CppType.LONG;
        }

        /* JADX INFO: renamed from: getLONG_ARRAY-z4oZP-Q, reason: not valid java name */
        public final int m226getLONG_ARRAYz4oZPQ() {
            return CppType.LONG_ARRAY;
        }

        /* JADX INFO: renamed from: getMAP-z4oZP-Q, reason: not valid java name */
        public final int m227getMAPz4oZPQ() {
            return CppType.MAP;
        }

        /* JADX INFO: renamed from: getRECORD-z4oZP-Q, reason: not valid java name */
        public final int m228getRECORDz4oZPQ() {
            return CppType.RECORD;
        }

        /* JADX INFO: renamed from: getSHARED_OBJECT-z4oZP-Q, reason: not valid java name */
        public final int m229getSHARED_OBJECTz4oZPQ() {
            return CppType.SHARED_OBJECT;
        }

        /* JADX INFO: renamed from: getSTRING-z4oZP-Q, reason: not valid java name */
        public final int m230getSTRINGz4oZPQ() {
            return CppType.STRING;
        }

        /* JADX INFO: renamed from: getUNIT-z4oZP-Q, reason: not valid java name */
        public final int m231getUNITz4oZPQ() {
            return CppType.UNIT;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m192constructorimpl(int i) {
        return i;
    }
}
