package io.sentry;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public enum q5 implements l2 {
    Session("session"),
    Event("event"),
    UserFeedback("user_report"),
    Attachment("attachment"),
    Transaction("transaction"),
    Profile("profile"),
    ProfileChunk("profile_chunk"),
    ClientReport("client_report"),
    ReplayEvent("replay_event"),
    ReplayRecording("replay_recording"),
    ReplayVideo("replay_video"),
    CheckIn("check_in"),
    Feedback("feedback"),
    Log("log"),
    TraceMetric("trace_metric"),
    Span("span"),
    Unknown("__unknown__");

    private final String itemType;

    q5(String str) {
        this.itemType = str;
    }

    public static q5 resolve(Object obj) {
        if (obj instanceof h5) {
            return ((io.sentry.protocol.k) ((h5) obj).y.y("feedback", io.sentry.protocol.k.class)) == null ? Event : Feedback;
        }
        if (obj instanceof io.sentry.protocol.f0) {
            return Transaction;
        }
        if (obj instanceof d7) {
            return Session;
        }
        return obj instanceof io.sentry.clientreport.b ? ClientReport : Attachment;
    }

    public static q5 valueOfLabel(String str) {
        for (q5 q5Var : values()) {
            if (q5Var.itemType.equals(str)) {
                return q5Var;
            }
        }
        return Unknown;
    }

    public String getItemType() {
        return this.itemType;
    }

    public void serialize(n3 n3Var, ILogger iLogger) {
        n3Var.d(this.itemType);
    }
}
