package io.github.expo.modules.v2.records;

import io.github.expo.kolibri.binary.BinaryTag;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u001b\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\u0086\b\u001a$\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0005¨\u0006\u0006"}, d2 = {"codecFor", "Lio/github/expo/modules/v2/records/RecordCodec;", "T", "Lio/github/expo/modules/v2/records/Record;", "clazz", "Ljava/lang/Class;", "react_release"}, k = BinaryTag.INT, mv = {BinaryTag.INT, BinaryTag.INT, BinaryTag.BOOLEAN}, xi = 48)
public final class CodecForKt {
    public static final <T extends Record> RecordCodec<T> codecFor(Class<T> cls) {
        cls.getClass();
        RecordType<?> recordTypeTypeFor$react_release = RecordRegistry.INSTANCE.typeFor$react_release((Class<?>) cls);
        if (recordTypeTypeFor$react_release == null) {
            p70.s(cls.getName().concat(" has no RecordCodec - annotate it with @io.github.expo.modules.v2.Record"));
            return null;
        }
        RecordCodec<T> codec = recordTypeTypeFor$react_release.getCodec();
        codec.getClass();
        return codec;
    }

    public static final /* synthetic */ <T extends Record> RecordCodec<T> codecFor() {
        t73.F();
        throw null;
    }
}
