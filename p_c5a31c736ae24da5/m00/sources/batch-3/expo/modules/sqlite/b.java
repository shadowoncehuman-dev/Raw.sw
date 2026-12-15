package expo.modules.sqlite;

import io.github.expo.modules.v2.records.Record;
import io.github.expo.modules.v2.records.RecordCodec;
import io.github.expo.modules.v2.records.RecordField;
import io.github.expo.modules.v2.records.RecordRegistry;
import io.github.expo.modules.v2.records.RecordSchema;
import io.github.expo.modules.v2.records.readers.RecordReader;
import io.github.expo.modules.v2.records.writers.RecordWriter;
import io.github.expo.modules.v2.types.TypeDescriptor;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b implements Record {
    private static final RecordCodec<b> recordCodec$ExpoModulesV2 = new RecordCodec<b>() { // from class: expo.modules.sqlite.OpenDatabaseOptions$RecordCodec$ExpoModulesV2
        public final RecordSchema a;

        {
            TypeDescriptor.Bool bool = TypeDescriptor.Bool.INSTANCE;
            this.a = new RecordSchema("OpenDatabaseOptions", true, new RecordField[]{new RecordField("enableChangeListener", bool, true), new RecordField("useNewConnection", bool, true), new RecordField("finalizeUnusedStatementsBeforeClosing", bool, true)});
            RecordRegistry.INSTANCE.register(this);
        }

        public final Record decode(RecordReader recordReader) {
            recordReader.getClass();
            return new b(recordReader.readIsPresent() ? recordReader.readBoolean() : false, recordReader.readIsPresent() ? recordReader.readBoolean() : false, recordReader.readIsPresent() ? recordReader.readBoolean() : true);
        }

        public final void encode(Record record, RecordWriter recordWriter) {
            b bVar = (b) record;
            bVar.getClass();
            recordWriter.getClass();
            recordWriter.write(bVar.a);
            recordWriter.write(bVar.b);
            recordWriter.write(bVar.c);
        }

        public final Record fromMap(Map map) {
            return (b) super.fromMap(map);
        }

        public final Class getRecordClass() {
            return b.class;
        }

        /* JADX INFO: renamed from: getSchema, reason: from getter */
        public final RecordSchema getA() {
            return this.a;
        }

        public final Map toMap(Record record) {
            return super.toMap((b) record);
        }
    };
    public final boolean a;
    public final boolean b;
    public final boolean c;

    public b(boolean z, boolean z2, boolean z3) {
        this.a = z;
        this.b = z2;
        this.c = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.a == bVar.a && this.b == bVar.b && this.c == bVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + bv0.c(Boolean.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OpenDatabaseOptions(enableChangeListener=");
        sb.append(this.a);
        sb.append(", useNewConnection=");
        sb.append(this.b);
        sb.append(", finalizeUnusedStatementsBeforeClosing=");
        return bv0.k(sb, this.c, ")");
    }
}
