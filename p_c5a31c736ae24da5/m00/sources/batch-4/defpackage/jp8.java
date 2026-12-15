package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class jp8 {
    public static final nk8 a;
    public static final nk8 b;

    static {
        b40 b40Var = new b40(lk8.a(), true, true);
        b40Var.x("measurement.set_default_event_parameters_with_backfill.client.dev", false);
        b40Var.x("measurement.set_default_event_parameters_with_backfill.service", true);
        b40Var.w(0L, "measurement.id.set_default_event_parameters.fix_service_request_ordering");
        a = b40Var.x("measurement.set_default_event_parameters.fix_app_update_logging", true);
        b = b40Var.x("measurement.set_default_event_parameters.fix_service_request_ordering", false);
        b40Var.x("measurement.set_default_event_parameters.fix_subsequent_launches", true);
    }
}
