package io.github.expo.modules.v2.records;

import io.github.expo.kolibri.binary.BinaryTag;
import io.github.expo.modules.v2.cache.Cache;
import io.github.expo.modules.v2.loader.ExpoClassLoader;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u000f\u001a\u00020\u00102\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u0012J+\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0007\"\b\b\u0000\u0010\u0014*\u00020\u00152\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0012H\u0000¢\u0006\u0002\b\u0016J\u001b\u0010\u0013\u001a\u0006\u0012\u0002\b\u00030\u00072\u0006\u0010\u0017\u001a\u00020\tH\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u0013\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00072\n\u0010\u001a\u001a\u0006\u0012\u0002\b\u00030\u0006H\u0000¢\u0006\u0002\b\u0016J\u001a\u0010\u001b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00072\n\u0010\u001a\u001a\u0006\u0012\u0002\b\u00030\u0006H\u0002J \u0010\u001c\u001a\u0012\u0012\u0004\u0012\u00020\u001e\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u001d2\u0006\u0010\u001f\u001a\u00020\u0001H\u0007J\u0010\u0010 \u001a\u00020!2\u0006\u0010\u0017\u001a\u00020\"H\u0007J&\u0010#\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0007\"\b\b\u0000\u0010\u0014*\u00020\u00152\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0012H\u0002J(\u0010$\u001a\n\u0012\u0004\u0012\u0002H\u0014\u0018\u00010\u0007\"\b\b\u0000\u0010\u0014*\u00020\u00152\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0012H\u0002R\"\u0010\u0004\u001a\u0016\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0006\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\t\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u00020\tX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006%"},
    d2 = {"Lio/github/expo/modules/v2/records/RecordRegistry;", "", "<init>", "()V", "byClass", "Lio/github/expo/modules/v2/cache/Cache;", "Ljava/lang/Class;", "Lio/github/expo/modules/v2/records/RecordType;", "byId", "Lio/github/expo/modules/v2/records/SchemaId;", "_nextRecordId", "I", "nextRecordId", "getNextRecordId-GvrSWAs", "()I", "register", "", "codec", "Lio/github/expo/modules/v2/records/RecordCodec;", "typeFor", "T", "Lio/github/expo/modules/v2/records/Record;", "typeFor$react_release", "schemaId", "typeFor-voaxQT4$react_release", "(I)Lio/github/expo/modules/v2/records/RecordType;", "clazz", "forceInitAndRetry", "dynamicRecordToMap", "", "", "value", "fetchSchema", "Lio/github/expo/modules/v2/records/RecordSchemaData;", "", "registerCodec", "existingTypeFor", "react_release"}, k = 1, mv = {BinaryTag.INT, BinaryTag.INT, BinaryTag.BOOLEAN}, xi = 48)
public final class RecordRegistry {
    public static final RecordRegistry INSTANCE = new RecordRegistry();
    private static final Cache<Class<?>, RecordType<?>> byClass = new Cache<>();
    private static final Cache<SchemaId, RecordType<?>> byId = new Cache<>();
    private static volatile int _nextRecordId = SchemaId.m172constructorimpl(1);

    private RecordRegistry() {
    }

    public static final Map<String, Object> dynamicRecordToMap(Object value) {
        value.getClass();
        RecordType<?> recordTypeTypeFor$react_release = INSTANCE.typeFor$react_release(value.getClass());
        if (recordTypeTypeFor$react_release == null) {
            return null;
        }
        return recordTypeTypeFor$react_release.getAnyCodec().toMap((Record) value);
    }

    private final <T extends Record> RecordType<T> existingTypeFor(RecordCodec<T> codec) {
        RecordType<T> recordType = (RecordType) byClass.get(codec.getRecordClass());
        if (recordType == null) {
            return null;
        }
        if (recordType.getCodec() == codec) {
            return recordType;
        }
        p70.q(dr0.j("Class ", codec.getRecordClass().getName(), " is already registered with a different RecordCodec"));
        return null;
    }

    public static final RecordSchemaData fetchSchema(int schemaId) {
        return INSTANCE.m166typeForvoaxQT4$react_release(SchemaId.m172constructorimpl(schemaId)).toData();
    }

    private final RecordType<?> forceInitAndRetry(Class<?> clazz) {
        if (!Record.class.isAssignableFrom(clazz)) {
            return null;
        }
        ExpoClassLoader.INSTANCE.loadAndInitializeClass(clazz);
        return byClass.get(clazz);
    }

    /* JADX INFO: renamed from: getNextRecordId-GvrSWAs, reason: not valid java name */
    private final int m165getNextRecordIdGvrSWAs() {
        int i = _nextRecordId;
        _nextRecordId = SchemaId.m176incGvrSWAs(i);
        return i;
    }

    private final synchronized <T extends Record> RecordType<T> registerCodec(RecordCodec<T> codec) {
        RecordType<T> recordType;
        if (existingTypeFor(codec) != null) {
            throw new IllegalStateException("Codec has been registered before");
        }
        int iM165getNextRecordIdGvrSWAs = m165getNextRecordIdGvrSWAs();
        recordType = new RecordType<>(iM165getNextRecordIdGvrSWAs, codec, null);
        byClass.put(codec.getRecordClass(), recordType);
        byId.put(SchemaId.m171boximpl(iM165getNextRecordIdGvrSWAs), recordType);
        return recordType;
    }

    public final void register(RecordCodec<?> codec) {
        codec.getClass();
        if (codec.getRecordClass() != null) {
            registerCodec(codec);
        } else {
            p70.q(codec.getClass().getName().concat(" ran `RecordRegistry.register(this)` before `recordClass` was initialized — declare `override val recordClass` above the `init` block"));
        }
    }

    public final <T extends Record> RecordType<T> typeFor$react_release(RecordCodec<T> codec) {
        codec.getClass();
        RecordType<T> recordTypeExistingTypeFor = existingTypeFor(codec);
        if (recordTypeExistingTypeFor != null) {
            return recordTypeExistingTypeFor;
        }
        a66.m(dr0.j("RecordCodec ", codec.getClass().getName(), " is not registered - add `init { RecordRegistry.register(this) }` to the codec, declared after `recordClass`"));
        return null;
    }

    /* JADX INFO: renamed from: typeFor-voaxQT4$react_release, reason: not valid java name */
    public final RecordType<?> m166typeForvoaxQT4$react_release(int schemaId) {
        RecordType<?> recordType = byId.get(SchemaId.m171boximpl(schemaId));
        if (recordType != null) {
            return recordType;
        }
        a66.m(dr0.j("Unknown external schema id ", SchemaId.m177toStringimpl(schemaId), " - register it via RecordRegistry.register first"));
        return null;
    }

    public final RecordType<?> typeFor$react_release(Class<?> clazz) {
        clazz.getClass();
        RecordType<?> recordType = byClass.get(clazz);
        return recordType == null ? forceInitAndRetry(clazz) : recordType;
    }
}
