package io.github.expo.modules.v2.events;

import io.github.expo.kolibri.binary.BinaryTag;
import io.github.expo.modules.v2.core.ExpoModulesV2;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001J&\u0010\f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\nJ+\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0083 J)\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\nH\u0083 ¨\u0006\u0010"}, d2 = {"Lio/github/expo/modules/v2/events/EventNatives;", "", "<init>", "()V", "emit", "", "runtimePointer", "", "objectId", "index", "", "value", "emitBuffered", "payloadLength", "nativeEmit", "nativeEmitBuffered", "react_release"}, k = 1, mv = {BinaryTag.INT, BinaryTag.INT, BinaryTag.BOOLEAN}, xi = 48)
public final class EventNatives {
    public static final EventNatives INSTANCE = new EventNatives();

    static {
        ExpoModulesV2.INSTANCE.load();
    }

    private EventNatives() {
    }

    private static final native void nativeEmit(long runtimePointer, long objectId, int index, Object value);

    private static final native void nativeEmitBuffered(long runtimePointer, long objectId, int index, int payloadLength);

    public final void emit(long runtimePointer, long objectId, int index, Object value) {
        nativeEmit(runtimePointer, objectId, index, value);
    }

    public final void emitBuffered(long runtimePointer, long objectId, int index, int payloadLength) {
        nativeEmitBuffered(runtimePointer, objectId, index, payloadLength);
    }
}
