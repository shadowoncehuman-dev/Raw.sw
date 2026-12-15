package defpackage;

import expo.modules.appmetrics.MetricAttributes;
import expo.modules.appmetrics.NetworkTracesConfigParam;
import expo.modules.appmetrics.jserrors.ErrorReport;
import expo.modules.appmetrics.logevents.LogEventOptions;
import expo.modules.appmetrics.networkrequests.NetworkRequestFilter;
import expo.modules.appmetrics.networkrequests.NetworkRequestObserver;
import expo.modules.appmetrics.storage.JsMetric;
import expo.modules.appmetrics.storage.SessionMetricInput;
import expo.modules.appmetrics.storage.SessionSharedObject;
import java.net.URI;
import java.util.Map;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class nd implements pj2 {
    public final /* synthetic */ int x;
    public static final nd y = new nd(0);
    public static final nd z = new nd(1);
    public static final nd A = new nd(2);
    public static final nd B = new nd(3);
    public static final nd C = new nd(4);
    public static final nd D = new nd(5);
    public static final nd E = new nd(6);
    public static final nd F = new nd(7);
    public static final nd G = new nd(8);
    public static final nd H = new nd(9);
    public static final nd I = new nd(10);
    public static final nd J = new nd(11);
    public static final nd K = new nd(12);
    public static final nd L = new nd(13);
    public static final nd M = new nd(14);
    public static final nd N = new nd(15);
    public static final nd O = new nd(16);
    public static final nd P = new nd(17);
    public static final nd Q = new nd(18);
    public static final nd R = new nd(19);
    public static final nd S = new nd(20);
    public static final nd T = new nd(21);
    public static final nd U = new nd(22);
    public static final nd V = new nd(23);
    public static final nd W = new nd(24);
    public static final nd X = new nd(25);
    public static final nd Y = new nd(26);
    public static final nd Z = new nd(27);
    public static final nd a0 = new nd(28);
    public static final nd b0 = new nd(29);

    public /* synthetic */ nd(int i) {
        this.x = i;
    }

    public final Object invoke() {
        switch (this.x) {
            case 0:
                return iz5.b(Object.class);
            case 1:
                return iz5.b(Unit.class);
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                return iz5.d(String.class);
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                return iz5.b(ev5.class);
            case ma5.LONG_FIELD_NUMBER /* 4 */:
                return iz5.d(byte[].class);
            case ma5.STRING_FIELD_NUMBER /* 5 */:
                return iz5.d(long[].class);
            case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                return iz5.d(int[].class);
            case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                return iz5.d(NetworkRequestObserver.class);
            case ma5.BYTES_FIELD_NUMBER /* 8 */:
                return iz5.d(SessionSharedObject.class);
            case 9:
                return iz5.b(String.class);
            case 10:
                return iz5.d(JsMetric.class);
            case 11:
                return iz5.d(ErrorReport.class);
            case 12:
                return iz5.b(MetricAttributes.class);
            case 13:
                return iz5.d(String.class);
            case 14:
                return iz5.b(LogEventOptions.class);
            case 15:
                lk3 lk3Var = lk3.c;
                return iz5.c(Map.class, ek8.s(iz5.d(String.class)), ek8.s(iz5.b(Object.class)));
            case 16:
                return iz5.d(NetworkTracesConfigParam.class);
            case 17:
                return iz5.b(NetworkRequestFilter.class);
            case 18:
                return iz5.d(NetworkRequestObserver.class);
            case 19:
                return iz5.b(NetworkRequestFilter.class);
            case 20:
                return iz5.d(SessionMetricInput.class);
            case 21:
                return iz5.d(SessionSharedObject.class);
            case 22:
                return iz5.d(SessionSharedObject.class);
            case 23:
                return iz5.d(SessionSharedObject.class);
            case 24:
                return iz5.d(SessionSharedObject.class);
            case 25:
                return iz5.d(SessionSharedObject.class);
            case 26:
                return iz5.d(URI.class);
            case 27:
                return iz5.b(String.class);
            case 28:
                return iz5.d(String.class);
            default:
                return iz5.d(cd5.class);
        }
    }
}
