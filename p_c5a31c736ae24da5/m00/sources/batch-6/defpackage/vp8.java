package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class vp8 {
    public static final nk8 a;
    public static final nk8 b;
    public static final nk8 c;

    static {
        b40 b40Var = new b40(lk8.a(), true, true);
        b40Var.x("measurement.service.audience.fix_skip_audience_with_failed_filters", true);
        a = b40Var.x("measurement.audience.refresh_event_count_filters_timestamp", false);
        b = b40Var.x("measurement.audience.use_bundle_end_timestamp_for_non_sequence_property_filters", false);
        c = b40Var.x("measurement.audience.use_bundle_timestamp_for_event_count_filters", false);
    }
}
