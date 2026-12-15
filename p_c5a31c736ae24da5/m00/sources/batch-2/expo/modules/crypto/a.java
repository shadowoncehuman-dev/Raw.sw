package expo.modules.crypto;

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
public final class a implements Record {
    private static final RecordCodec<a> recordCodec$ExpoModulesV2 = new RecordCodec<a>() { // from class: expo.modules.crypto.DigestOptions$RecordCodec$ExpoModulesV2
        public final TypeDescriptor.Simple a;
        public final Class b;
        public final RecordSchema c;

        {
            TypeDescriptor.Simple simple = new TypeDescriptor.Simple(rh1.class, false);
            this.a = simple;
            this.b = a.class;
            this.c = new RecordSchema("DigestOptions", true, new RecordField[]{new RecordField("encoding", simple, true)});
            RecordRegistry.INSTANCE.register(this);
        }

        public final Record decode(RecordReader recordReader) {
            recordReader.getClass();
            return new a(recordReader.readIsPresent() ? (rh1) recordReader.read(this.a) : rh1.y);
        }

        public final void encode(Record record, RecordWriter recordWriter) {
            a aVar = (a) record;
            aVar.getClass();
            recordWriter.getClass();
            recordWriter.write(aVar.a, this.a);
        }

        public final Record fromMap(Map map) {
            return (a) super.fromMap(map);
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
            return super.toMap((a) record);
        }
    };
    public final rh1 a;

    public a(rh1 rh1Var) {
        rh1Var.getClass();
        this.a = rh1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.a == ((a) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "DigestOptions(encoding=" + this.a + ")";
    }
}
