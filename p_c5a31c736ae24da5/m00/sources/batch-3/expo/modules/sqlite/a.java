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
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a implements Record {
    private static final RecordCodec<a> recordCodec$ExpoModulesV2 = new RecordCodec<a>() { // from class: expo.modules.sqlite.DatabaseChangeEvent$RecordCodec$ExpoModulesV2
        public final TypeDescriptor.Simple a;
        public final Class b;
        public final RecordSchema c;

        {
            TypeDescriptor.Simple simple = new TypeDescriptor.Simple(v76.class, false);
            this.a = simple;
            this.b = a.class;
            TypeDescriptor.Simple simple2 = CommonDescriptors.STRING;
            this.c = new RecordSchema("DatabaseChangeEvent", true, new RecordField[]{new RecordField("databaseName", simple2, false), new RecordField("databaseFilePath", simple2, false), new RecordField("tableName", simple2, false), new RecordField("rowId", TypeDescriptor.Long.INSTANCE, false), new RecordField("typeId", simple, false)});
            RecordRegistry.INSTANCE.register(this);
        }

        public final Record decode(RecordReader recordReader) {
            recordReader.getClass();
            TypeDescriptor.Simple simple = CommonDescriptors.STRING;
            return new a((String) recordReader.read(simple), (String) recordReader.read(simple), (String) recordReader.read(simple), recordReader.readLong(), (v76) recordReader.read(this.a));
        }

        public final void encode(Record record, RecordWriter recordWriter) {
            a aVar = (a) record;
            aVar.getClass();
            recordWriter.getClass();
            String str = aVar.a;
            TypeDescriptor.Simple simple = CommonDescriptors.STRING;
            recordWriter.write(str, simple);
            recordWriter.write(aVar.b, simple);
            recordWriter.write(aVar.c, simple);
            recordWriter.write(aVar.d);
            recordWriter.write(aVar.e, this.a);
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
    public final String a;
    public final String b;
    public final String c;
    public final long d;
    public final v76 e;

    public a(String str, String str2, String str3, long j, v76 v76Var) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        v76Var.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = j;
        this.e = v76Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return t73.d(this.a, aVar.a) && t73.d(this.b, aVar.b) && t73.d(this.c, aVar.c) && this.d == aVar.d && this.e == aVar.e;
    }

    public final int hashCode() {
        return this.e.hashCode() + d37.f(dr0.c(dr0.c(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sbO = dr0.o("DatabaseChangeEvent(databaseName=", this.a, ", databaseFilePath=", this.b, ", tableName=");
        sbO.append(this.c);
        sbO.append(", rowId=");
        sbO.append(this.d);
        sbO.append(", typeId=");
        sbO.append(this.e);
        sbO.append(")");
        return sbO.toString();
    }
}
