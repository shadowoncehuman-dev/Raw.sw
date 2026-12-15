package io.github.expo.modules.v2.binary;

import io.github.expo.kolibri.binary.BinaryBuffer;
import io.github.expo.kolibri.binary.BinaryTag;
import io.github.expo.kolibri.binary.ListHeader;
import io.github.expo.modules.v2.jsi.JavaScriptObject;
import io.github.expo.modules.v2.jsi.JavaScriptValue;
import io.github.expo.modules.v2.records.Record;
import io.github.expo.modules.v2.records.RecordRegistry;
import io.github.expo.modules.v2.records.RecordType;
import io.github.expo.modules.v2.records.SchemaId;
import io.github.expo.modules.v2.records.readers.BufferRecordReader;
import io.github.expo.modules.v2.records.writers.BufferRecordWriter;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0006\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\f\u0010\rJ#\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J+\u0010\u0013\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0014j\n\u0012\u0006\u0012\u0004\u0018\u00010\u0001`\u00152\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u0010H\u0002¢\u0006\u0002\u0010\u001aJ\u0017\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\b\u001a\u00020\u0001H\u0002¢\u0006\u0002\u0010\u001bJ'\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010 \u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u000e\u0010!\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\"H\u0002¢\u0006\u0004\b#\u0010$J7\u0010%\u001a\"\u0012\u0004\u0012\u00020'\u0012\u0006\u0012\u0004\u0018\u00010\u00010&j\u0010\u0012\u0004\u0012\u00020'\u0012\u0006\u0012\u0004\u0018\u00010\u0001`(2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¢\u0006\u0004\b)\u0010*J\u001f\u0010+\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0001H\u0002¢\u0006\u0004\b,\u0010\n¨\u0006-"},
    d2 = {"Lio/github/expo/modules/v2/binary/BinaryValueCodec;", "", "<init>", "()V", "writeDynamic", "", "buf", "Lio/github/expo/kolibri/binary/BinaryBuffer;", "value", "writeDynamic-uOnPpUM$react_release", "(Ljava/nio/ByteBuffer;Ljava/lang/Object;)V", "readDynamic", "readDynamic-R_h_rCc$react_release", "(Ljava/nio/ByteBuffer;)Ljava/lang/Object;", "writeDynamicList", "list", "", "writeDynamicList-uOnPpUM", "(Ljava/nio/ByteBuffer;Ljava/util/List;)V", "readDynamicList", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "readDynamicList-R_h_rCc", "(Ljava/nio/ByteBuffer;)Ljava/util/ArrayList;", "dynamicScalarTagOf", "", "(Ljava/util/List;)Ljava/lang/Integer;", "(Ljava/lang/Object;)Ljava/lang/Integer;", "writeDynamicScalar", "scalarTag", "writeDynamicScalar-i6ZDxrg", "(Ljava/nio/ByteBuffer;Ljava/lang/Object;I)V", "writeDynamicMap", "map", "", "writeDynamicMap-uOnPpUM", "(Ljava/nio/ByteBuffer;Ljava/util/Map;)V", "readDynamicMap", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "readDynamicMap-R_h_rCc", "(Ljava/nio/ByteBuffer;)Ljava/util/HashMap;", "writeDynamicExternalSchema", "writeDynamicExternalSchema-uOnPpUM", "react_release"}, k = 1, mv = {BinaryTag.INT, BinaryTag.INT, BinaryTag.BOOLEAN}, xi = 48)
public final class BinaryValueCodec {
    public static final BinaryValueCodec INSTANCE = new BinaryValueCodec();

    private BinaryValueCodec() {
    }

    private final Integer dynamicScalarTagOf(List<?> list) {
        Integer numDynamicScalarTagOf;
        Integer numDynamicScalarTagOf2;
        Object objD0 = gl0.D0(list);
        if (objD0 == null || (numDynamicScalarTagOf = dynamicScalarTagOf(objD0)) == null) {
            return null;
        }
        int iIntValue = numDynamicScalarTagOf.intValue();
        if (list.isEmpty()) {
            return numDynamicScalarTagOf;
        }
        for (Object obj : list) {
            if (obj == null || (numDynamicScalarTagOf2 = INSTANCE.dynamicScalarTagOf(obj)) == null || numDynamicScalarTagOf2.intValue() != iIntValue) {
                return null;
            }
        }
        return numDynamicScalarTagOf;
    }

    /* JADX INFO: renamed from: readDynamicList-R_h_rCc, reason: not valid java name */
    private final ArrayList<Object> m103readDynamicListR_h_rCc(ByteBuffer buf) {
        ListHeader listHeaderM30getListHeaderimpl = BinaryBuffer.m30getListHeaderimpl(buf);
        int count = listHeaderM30getListHeaderimpl.getCount();
        int elementTag = listHeaderM30getListHeaderimpl.getElementTag();
        ArrayList<Object> arrayList = new ArrayList<>(count);
        int i = 0;
        if (elementTag == 0) {
            while (i < count) {
                arrayList.add(Boolean.valueOf(BinaryBuffer.m15getBooleanimpl(buf)));
                i++;
            }
        } else if (elementTag == 255) {
            while (i < count) {
                arrayList.add(INSTANCE.m109readDynamicR_h_rCc$react_release(buf));
                i++;
            }
        } else if (elementTag == 2) {
            int[] iArrM28getIntsimpl = BinaryBuffer.m28getIntsimpl(buf, count);
            int length = iArrM28getIntsimpl.length;
            while (i < length) {
                arrayList.add(Integer.valueOf(iArrM28getIntsimpl[i]));
                i++;
            }
        } else if (elementTag == 3) {
            long[] jArrM33getLongsimpl = BinaryBuffer.m33getLongsimpl(buf, count);
            int length2 = jArrM33getLongsimpl.length;
            while (i < length2) {
                arrayList.add(Long.valueOf(jArrM33getLongsimpl[i]));
                i++;
            }
        } else if (elementTag == 4) {
            float[] fArrM25getFloatsimpl = BinaryBuffer.m25getFloatsimpl(buf, count);
            int length3 = fArrM25getFloatsimpl.length;
            while (i < length3) {
                arrayList.add(Float.valueOf(fArrM25getFloatsimpl[i]));
                i++;
            }
        } else {
            if (elementTag != 5) {
                a66.m(pa3.g(elementTag, "Unknown list element tag: "));
                return null;
            }
            double[] dArrM21getDoublesimpl = BinaryBuffer.m21getDoublesimpl(buf, count);
            int length4 = dArrM21getDoublesimpl.length;
            while (i < length4) {
                arrayList.add(Double.valueOf(dArrM21getDoublesimpl[i]));
                i++;
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: readDynamicMap-R_h_rCc, reason: not valid java name */
    private final HashMap<String, Object> m104readDynamicMapR_h_rCc(ByteBuffer buf) {
        int iM34getMapSizeimpl = BinaryBuffer.m34getMapSizeimpl(buf);
        HashMap<String, Object> map = new HashMap<>(((iM34getMapSizeimpl * 4) / 3) + 1);
        for (int i = 0; i < iM34getMapSizeimpl; i++) {
            map.put(BinaryBuffer.m37getStringimpl(buf), INSTANCE.m109readDynamicR_h_rCc$react_release(buf));
        }
        return map;
    }

    /* JADX INFO: renamed from: writeDynamicExternalSchema-uOnPpUM, reason: not valid java name */
    private final void m105writeDynamicExternalSchemauOnPpUM(ByteBuffer buf, Object value) {
        RecordType<?> recordTypeTypeFor$react_release = RecordRegistry.INSTANCE.typeFor$react_release(value.getClass());
        if (recordTypeTypeFor$react_release == null) {
            p70.s(dr0.j("No external schema registered for ", value.getClass().getName(), "; annotate the class with @io.github.expo.modules.v2.Record, or call RecordRegistry.register before the payload encode begins"));
            return;
        }
        BinaryBuffer.m49putExternalSchemaHeaderWPjWIpM(buf, recordTypeTypeFor$react_release.m170getSchemaIdGvrSWAs());
        recordTypeTypeFor$react_release.getAnyCodec().encode((Record) value, new BufferRecordWriter(buf, null));
    }

    /* JADX INFO: renamed from: writeDynamicList-uOnPpUM, reason: not valid java name */
    private final void m106writeDynamicListuOnPpUM(ByteBuffer buf, List<?> list) {
        Integer numDynamicScalarTagOf = dynamicScalarTagOf(list);
        if (numDynamicScalarTagOf == null) {
            BinaryBuffer.m56putListHeadercwiCPus(buf, list.size(), BinaryTag.TAGGED);
            Iterator<?> it = list.iterator();
            while (it.hasNext()) {
                m110writeDynamicuOnPpUM$react_release(buf, it.next());
            }
            return;
        }
        BinaryBuffer.m56putListHeadercwiCPus(buf, list.size(), numDynamicScalarTagOf.intValue());
        for (Object obj : list) {
            obj.getClass();
            m108writeDynamicScalari6ZDxrg(buf, obj, numDynamicScalarTagOf.intValue());
        }
    }

    /* JADX INFO: renamed from: writeDynamicMap-uOnPpUM, reason: not valid java name */
    private final void m107writeDynamicMapuOnPpUM(ByteBuffer buf, Map<?, ?> map) {
        BinaryBuffer.m60putMapHeaderWPjWIpM(buf, map.size());
        for (Map.Entry<?, ?> entry : map.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (!(key instanceof String)) {
                p70.s("Cannot binary-encode a Map with non-String key");
                return;
            } else {
                BinaryBuffer.m61putStringWPjWIpM(buf, (String) key);
                m110writeDynamicuOnPpUM$react_release(buf, value);
            }
        }
    }

    /* JADX INFO: renamed from: writeDynamicScalar-i6ZDxrg, reason: not valid java name */
    private final void m108writeDynamicScalari6ZDxrg(ByteBuffer buf, Object value, int scalarTag) {
        if (scalarTag == 0) {
            value.getClass();
            BinaryBuffer.m42putBooleanWPjWIpM(buf, ((Boolean) value).booleanValue());
            return;
        }
        if (scalarTag == 2) {
            value.getClass();
            BinaryBuffer.m53putIntWPjWIpM(buf, ((Integer) value).intValue());
            return;
        }
        if (scalarTag == 3) {
            value.getClass();
            BinaryBuffer.m57putLongWPjWIpM(buf, ((Long) value).longValue());
        } else if (scalarTag == 4) {
            value.getClass();
            BinaryBuffer.m50putFloatWPjWIpM(buf, ((Float) value).floatValue());
        } else if (scalarTag != 5) {
            a66.m(pa3.g(scalarTag, "Not a bulk-run element tag: "));
        } else {
            value.getClass();
            BinaryBuffer.m46putDoubleWPjWIpM(buf, ((Double) value).doubleValue());
        }
    }

    /* JADX INFO: renamed from: readDynamic-R_h_rCc$react_release, reason: not valid java name */
    public final Object m109readDynamicR_h_rCc$react_release(ByteBuffer buf) {
        buf.getClass();
        int iM38getTagimpl = BinaryBuffer.m38getTagimpl(buf);
        DefaultConstructorMarker defaultConstructorMarker = null;
        switch (iM38getTagimpl) {
            case BinaryTag.BOOLEAN /* 0 */:
                return Boolean.valueOf(BinaryBuffer.m15getBooleanimpl(buf));
            case 1:
                return BinaryBuffer.m37getStringimpl(buf);
            case BinaryTag.INT /* 2 */:
                return Integer.valueOf(BinaryBuffer.m26getIntimpl(buf));
            case BinaryTag.LONG /* 3 */:
                return Long.valueOf(BinaryBuffer.m31getLongimpl(buf));
            case BinaryTag.FLOAT /* 4 */:
                return Float.valueOf(BinaryBuffer.m23getFloatimpl(buf));
            case BinaryTag.DOUBLE /* 5 */:
                return Double.valueOf(BinaryBuffer.m19getDoubleimpl(buf));
            case BinaryTag.LIST /* 6 */:
                return m103readDynamicListR_h_rCc(buf);
            case BinaryTag.MAP /* 7 */:
                return m104readDynamicMapR_h_rCc(buf);
            case 8:
                return null;
            case BinaryTag.BYTE_ARRAY /* 9 */:
                return BinaryBuffer.m17getByteArrayimpl(buf);
            case BinaryTag.EXTERNAL_SCHEMA /* 10 */:
                return RecordRegistry.INSTANCE.m166typeForvoaxQT4$react_release(SchemaId.m172constructorimpl(BinaryBuffer.m22getExternalSchemaIdimpl(buf))).getCodec().decode(new BufferRecordReader(buf, defaultConstructorMarker));
            default:
                a66.m(pa3.g(iM38getTagimpl, "Unknown binary tag: "));
                return null;
        }
    }

    /* JADX INFO: renamed from: writeDynamic-uOnPpUM$react_release, reason: not valid java name */
    public final void m110writeDynamicuOnPpUM$react_release(ByteBuffer buf, Object value) {
        buf.getClass();
        if (value == null) {
            BinaryBuffer.m9boximpl(BinaryBuffer.m70putTaggedNullBdoBPnE(buf));
            return;
        }
        if (value instanceof Boolean) {
            BinaryBuffer.m9boximpl(BinaryBuffer.m64putTaggedBooleanWPjWIpM(buf, ((Boolean) value).booleanValue()));
            return;
        }
        if (value instanceof Integer) {
            BinaryBuffer.m9boximpl(BinaryBuffer.m68putTaggedIntWPjWIpM(buf, ((Number) value).intValue()));
            return;
        }
        if (value instanceof Long) {
            BinaryBuffer.m9boximpl(BinaryBuffer.m69putTaggedLongWPjWIpM(buf, ((Number) value).longValue()));
            return;
        }
        if (value instanceof Float) {
            BinaryBuffer.m9boximpl(BinaryBuffer.m67putTaggedFloatWPjWIpM(buf, ((Number) value).floatValue()));
            return;
        }
        if (value instanceof Double) {
            BinaryBuffer.m9boximpl(BinaryBuffer.m66putTaggedDoubleWPjWIpM(buf, ((Number) value).doubleValue()));
            return;
        }
        if (value instanceof String) {
            BinaryBuffer.m9boximpl(BinaryBuffer.m71putTaggedStringWPjWIpM(buf, (String) value));
            return;
        }
        if (value instanceof List) {
            m106writeDynamicListuOnPpUM(buf, (List) value);
            return;
        }
        if (value instanceof Map) {
            m107writeDynamicMapuOnPpUM(buf, (Map) value);
            return;
        }
        if (value instanceof double[]) {
            double[] dArr = (double[]) value;
            BinaryBuffer.m9boximpl(BinaryBuffer.m48putDoublesWPjWIpM(BinaryBuffer.m56putListHeadercwiCPus(buf, dArr.length, 5), dArr));
            return;
        }
        if (value instanceof int[]) {
            int[] iArr = (int[]) value;
            BinaryBuffer.m9boximpl(BinaryBuffer.m55putIntsWPjWIpM(BinaryBuffer.m56putListHeadercwiCPus(buf, iArr.length, 2), iArr));
            return;
        }
        if (value instanceof long[]) {
            long[] jArr = (long[]) value;
            BinaryBuffer.m9boximpl(BinaryBuffer.m59putLongsWPjWIpM(BinaryBuffer.m56putListHeadercwiCPus(buf, jArr.length, 3), jArr));
            return;
        }
        if (value instanceof float[]) {
            float[] fArr = (float[]) value;
            BinaryBuffer.m9boximpl(BinaryBuffer.m52putFloatsWPjWIpM(BinaryBuffer.m56putListHeadercwiCPus(buf, fArr.length, 4), fArr));
            return;
        }
        if (value instanceof boolean[]) {
            boolean[] zArr = (boolean[]) value;
            BinaryBuffer.m56putListHeadercwiCPus(buf, zArr.length, 0);
            for (boolean z : zArr) {
                BinaryBuffer.m42putBooleanWPjWIpM(buf, z);
            }
            return;
        }
        if (value instanceof byte[]) {
            BinaryBuffer.m9boximpl(BinaryBuffer.m65putTaggedByteArrayWPjWIpM(buf, (byte[]) value));
        } else {
            if ((value instanceof JavaScriptValue) || (value instanceof JavaScriptObject) || value.equals(Unit.INSTANCE)) {
                throw new SlotOnlyValueException();
            }
            m105writeDynamicExternalSchemauOnPpUM(buf, value);
        }
    }

    private final Integer dynamicScalarTagOf(Object value) {
        if (value instanceof Double) {
            return 5;
        }
        if (value instanceof Integer) {
            return 2;
        }
        if (value instanceof Long) {
            return 3;
        }
        if (value instanceof Float) {
            return 4;
        }
        return value instanceof Boolean ? 0 : null;
    }
}
