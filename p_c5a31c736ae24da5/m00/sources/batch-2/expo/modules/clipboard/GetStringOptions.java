package expo.modules.clipboard;

import expo.modules.kotlin.records.Field;
import expo.modules.kotlin.records.Record;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0010B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R(\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\t\u0010\n\u0012\u0004\b\u000f\u0010\u0004\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lexpo/modules/clipboard/GetStringOptions;", "Lexpo/modules/kotlin/records/Record;", "Laz4;", "<init>", "()V", "Lzy4;", "getIntrospectionData", "()Lzy4;", "Lexpo/modules/clipboard/StringFormat;", "preferredFormat", "Lexpo/modules/clipboard/StringFormat;", "getPreferredFormat", "()Lexpo/modules/clipboard/StringFormat;", "setPreferredFormat", "(Lexpo/modules/clipboard/StringFormat;)V", "getPreferredFormat$annotations", "ym2", "expo-clipboard_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GetStringOptions implements Record, az4 {
    public StringFormat preferredFormat = StringFormat.PLAIN;

    public zy4 getIntrospectionData() {
        return ym2.a;
    }

    public final StringFormat getPreferredFormat() {
        return this.preferredFormat;
    }

    public final void setPreferredFormat(StringFormat stringFormat) {
        stringFormat.getClass();
        this.preferredFormat = stringFormat;
    }

    @Field
    public static /* synthetic */ void getPreferredFormat$annotations() {
    }
}
