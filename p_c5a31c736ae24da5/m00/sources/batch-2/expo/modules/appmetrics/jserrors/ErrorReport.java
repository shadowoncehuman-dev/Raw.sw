package expo.modules.appmetrics.jserrors;

import defpackage.dr0;
import defpackage.eb7;
import defpackage.ex3;
import expo.modules.kotlin.records.Field;
import expo.modules.kotlin.records.Record;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002:\u0001:BI\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0005¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u0005¢\u0006\u0004\b\u0013\u0010\u0014J\u0013\u0010\u0016\u001a\u0006\u0012\u0002\b\u00030\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001bJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001bJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001bJ\u0010\u0010\u001f\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u001f\u0010 JR\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b#\u0010\u001bJ\u0010\u0010%\u001a\u00020$HÖ\u0001¢\u0006\u0004\b%\u0010&J\u001a\u0010)\u001a\u00020\n2\b\u0010(\u001a\u0004\u0018\u00010'HÖ\u0003¢\u0006\u0004\b)\u0010*R \u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010+\u0012\u0004\b-\u0010.\u001a\u0004\b,\u0010\u0019R\"\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010/\u0012\u0004\b1\u0010.\u001a\u0004\b0\u0010\u001bR \u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010/\u0012\u0004\b3\u0010.\u001a\u0004\b2\u0010\u001bR\"\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u0010/\u0012\u0004\b5\u0010.\u001a\u0004\b4\u0010\u001bR\"\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\t\u0010/\u0012\u0004\b7\u0010.\u001a\u0004\b6\u0010\u001bR \u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000b\u00108\u0012\u0004\b9\u0010.\u001a\u0004\b\u000b\u0010 ¨\u0006;"},
    d2 = {"Lexpo/modules/appmetrics/jserrors/ErrorReport;", "Lexpo/modules/kotlin/records/Record;", "Laz4;", "Lexpo/modules/appmetrics/jserrors/ErrorSource;", "source", "", "type", "message", "stacktrace", "componentStack", "", "isFatal", "<init>", "(Lexpo/modules/appmetrics/jserrors/ErrorSource;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "sessionId", "Lex3;", "toLogRecord", "(Ljava/lang/String;)Lex3;", "Lb25;", "toPendingError", "(Ljava/lang/String;)Lb25;", "Lzy4;", "getIntrospectionData", "()Lzy4;", "component1", "()Lexpo/modules/appmetrics/jserrors/ErrorSource;", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "component6", "()Z", "copy", "(Lexpo/modules/appmetrics/jserrors/ErrorSource;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Lexpo/modules/appmetrics/jserrors/ErrorReport;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lexpo/modules/appmetrics/jserrors/ErrorSource;", "getSource", "getSource$annotations", "()V", "Ljava/lang/String;", "getType", "getType$annotations", "getMessage", "getMessage$annotations", "getStacktrace", "getStacktrace$annotations", "getComponentStack", "getComponentStack$annotations", "Z", "isFatal$annotations", "rt1", "expo-app-metrics_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ErrorReport implements Record, az4 {
    public String componentStack;
    public boolean isFatal;
    public String message;
    public ErrorSource source;
    public String stacktrace;
    public String type;

    public /* synthetic */ ErrorReport(ErrorSource errorSource, String str, String str2, String str3, String str4, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? ErrorSource.GLOBAL : errorSource, (i & 2) != 0 ? null : str, (i & 4) != 0 ? "" : str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? false : z);
    }

    public static /* synthetic */ ErrorReport copy$default(ErrorReport errorReport, ErrorSource errorSource, String str, String str2, String str3, String str4, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            errorSource = errorReport.source;
        }
        if ((i & 2) != 0) {
            str = errorReport.type;
        }
        if ((i & 4) != 0) {
            str2 = errorReport.message;
        }
        if ((i & 8) != 0) {
            str3 = errorReport.stacktrace;
        }
        if ((i & 16) != 0) {
            str4 = errorReport.componentStack;
        }
        if ((i & 32) != 0) {
            z = errorReport.isFatal;
        }
        String str5 = str4;
        boolean z2 = z;
        return errorReport.copy(errorSource, str, str2, str3, str5, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ErrorSource getSource() {
        return this.source;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getStacktrace() {
        return this.stacktrace;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getComponentStack() {
        return this.componentStack;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsFatal() {
        return this.isFatal;
    }

    public final ErrorReport copy(ErrorSource source, String type, String message, String stacktrace, String componentStack, boolean isFatal) {
        source.getClass();
        message.getClass();
        return new ErrorReport(source, type, message, stacktrace, componentStack, isFatal);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ErrorReport)) {
            return false;
        }
        ErrorReport errorReport = (ErrorReport) other;
        return this.source == errorReport.source && t73.d(this.type, errorReport.type) && t73.d(this.message, errorReport.message) && t73.d(this.stacktrace, errorReport.stacktrace) && t73.d(this.componentStack, errorReport.componentStack) && this.isFatal == errorReport.isFatal;
    }

    public final String getComponentStack() {
        return this.componentStack;
    }

    public zy4 getIntrospectionData() {
        return rt1.a;
    }

    public final String getMessage() {
        return this.message;
    }

    public final ErrorSource getSource() {
        return this.source;
    }

    public final String getStacktrace() {
        return this.stacktrace;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = this.source.hashCode() * 31;
        String str = this.type;
        int iC = dr0.c((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.message);
        String str2 = this.stacktrace;
        int iHashCode2 = (iC + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.componentStack;
        return Boolean.hashCode(this.isFatal) + ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    public final boolean isFatal() {
        return this.isFatal;
    }

    public final ex3 toLogRecord(String sessionId) {
        sessionId.getClass();
        return oc8.v(sessionId, this.source.getRawValue(), this.type, this.message, this.stacktrace, this.componentStack, this.isFatal, eb7.c());
    }

    public final b25 toPendingError(String sessionId) {
        sessionId.getClass();
        return new b25(this.source.getRawValue(), this.type, this.message, this.stacktrace, sessionId, eb7.c());
    }

    public String toString() {
        ErrorSource errorSource = this.source;
        String str = this.type;
        String str2 = this.message;
        String str3 = this.stacktrace;
        String str4 = this.componentStack;
        boolean z = this.isFatal;
        StringBuilder sb = new StringBuilder("ErrorReport(source=");
        sb.append(errorSource);
        sb.append(", type=");
        sb.append(str);
        sb.append(", message=");
        dr0.s(sb, str2, ", stacktrace=", str3, ", componentStack=");
        sb.append(str4);
        sb.append(", isFatal=");
        sb.append(z);
        sb.append(")");
        return sb.toString();
    }

    @Field
    public static /* synthetic */ void getComponentStack$annotations() {
    }

    @Field
    public static /* synthetic */ void getMessage$annotations() {
    }

    @Field
    public static /* synthetic */ void getSource$annotations() {
    }

    @Field
    public static /* synthetic */ void getStacktrace$annotations() {
    }

    @Field
    public static /* synthetic */ void getType$annotations() {
    }

    @Field
    public static /* synthetic */ void isFatal$annotations() {
    }

    public ErrorReport(ErrorSource errorSource, String str, String str2, String str3, String str4, boolean z) {
        errorSource.getClass();
        str2.getClass();
        this.source = errorSource;
        this.type = str;
        this.message = str2;
        this.stacktrace = str3;
        this.componentStack = str4;
        this.isFatal = z;
    }

    public ErrorReport() {
        this(null, null, null, null, null, false, 63, null);
    }
}
