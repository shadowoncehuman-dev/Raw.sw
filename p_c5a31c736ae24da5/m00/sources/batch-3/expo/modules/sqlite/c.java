package expo.modules.sqlite;

import io.github.expo.modules.v2.records.Record;
import io.github.expo.modules.v2.records.RecordCodec;
import io.github.expo.modules.v2.records.RecordField;
import io.github.expo.modules.v2.records.RecordRegistry;
import io.github.expo.modules.v2.records.RecordSchema;
import io.github.expo.modules.v2.records.readers.RecordReader;
import io.github.expo.modules.v2.records.writers.RecordWriter;
import io.github.expo.modules.v2.types.CommonDescriptors;
import io.github.expo.modules.v2.types.TypeDescriptor;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class c implements Record {
    private static final RecordCodec<c> recordCodec$ExpoModulesV2 = new RecordCodec<c>() { // from class: expo.modules.sqlite.RunResult$RecordCodec$ExpoModulesV2
        public final TypeDescriptor.Parametrized a;
        public final Class b;
        public final RecordSchema c;

        {
            TypeDescriptor.Parametrized parametrized = new TypeDescriptor.Parametrized(List.class, false, new TypeDescriptor.ObjectLike[]{CommonDescriptors.ANY_NULL});
            this.a = parametrized;
            this.b = c.class;
            this.c = new RecordSchema("RunResult", false, new RecordField[]{new RecordField("lastInsertRowId", TypeDescriptor.Long.INSTANCE, false), new RecordField("changes", TypeDescriptor.Int.INSTANCE, false), new RecordField("firstRowValues", parametrized, false)});
            RecordRegistry.INSTANCE.register(this);
        }

        public final Record decode(RecordReader recordReader) {
            recordReader.getClass();
            return new c(recordReader.readInt(), recordReader.readLong(), (List) recordReader.read(this.a));
        }

        public final void encode(Record record, RecordWriter recordWriter) {
            c cVar = (c) record;
            cVar.getClass();
            recordWriter.getClass();
            recordWriter.write(cVar.a);
            recordWriter.write(cVar.b);
            recordWriter.write(cVar.c, this.a);
        }

        public final Record fromMap(Map map) {
            return (c) super.fromMap(map);
        }

        /* JADX INFO: renamed from: getRecordClass, reason: from getter */
        public final Class getB() {
            return this.b;
        }

        /* JADX INFO: renamed from: getSchema, reason: from getter */
        public final RecordSchema getC() {
            return this.c;
        }

        public final Map toMap(Record record) {
            return super.toMap((c) record);
        }
    };
    public final long a;
    public final int b;
    public final List c;

    public c(int i, long j, List list) {
        list.getClass();
        this.a = j;
        this.b = i;
        this.c = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.a == cVar.a && this.b == cVar.b && t73.d(this.c, cVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + d37.d(this.b, Long.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return "RunResult(lastInsertRowId=" + this.a + ", changes=" + this.b + ", firstRowValues=" + this.c + ")";
    }
}
