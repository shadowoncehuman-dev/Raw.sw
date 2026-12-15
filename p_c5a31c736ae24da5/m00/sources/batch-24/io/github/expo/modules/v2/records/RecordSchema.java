package io.github.expo.modules.v2.records;

import io.github.expo.kolibri.binary.BinaryTag;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0003\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0007\"\u00020\b¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lio/github/expo/modules/v2/records/RecordSchema;", "", "name", "", "bufferSafe", "", "fields", "", "Lio/github/expo/modules/v2/records/RecordField;", "<init>", "(Ljava/lang/String;Z[Lio/github/expo/modules/v2/records/RecordField;)V", "getName", "()Ljava/lang/String;", "getBufferSafe", "()Z", "", "getFields", "()Ljava/util/List;", "react_release"}, k = 1, mv = {BinaryTag.INT, BinaryTag.INT, BinaryTag.BOOLEAN}, xi = 48)
public final class RecordSchema {
    private final boolean bufferSafe;
    private final List<RecordField> fields;
    private final String name;

    public RecordSchema(String str, boolean z, RecordField... recordFieldArr) {
        str.getClass();
        recordFieldArr.getClass();
        this.name = str;
        this.bufferSafe = z;
        this.fields = zk.x0(recordFieldArr);
    }

    public final boolean getBufferSafe() {
        return this.bufferSafe;
    }

    public final List<RecordField> getFields() {
        return this.fields;
    }

    public final String getName() {
        return this.name;
    }
}
