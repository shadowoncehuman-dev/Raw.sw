package com.razorpay;

import defpackage.dr0;
import java.net.URI;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0011\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0010\u001a\u00020\u0006J\u0006\u0010\u0011\u001a\u00020\u0006J\u0006\u0010\u0012\u001a\u00020\u0006J\u0006\u0010\u0013\u001a\u00020\u0006J\u0006\u0010\u0014\u001a\u00020\u0006J\u0006\u0010\u0015\u001a\u00020\u0006R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bR\u0011\u0010\u000b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\bR\u0011\u0010\r\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\bR\u000e\u0010\u000f\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/razorpay/GlobalUrlConfig;", "", "urlConfig", "Lorg/json/JSONObject;", "(Lorg/json/JSONObject;)V", "baseCdn", "", "getBaseCdn", "()Ljava/lang/String;", "baseUrl", "getBaseUrl", "cdnUrl", "getCdnUrl", "staticCdn", "getStaticCdn", "trackUrl", "getButlerUrl", "getCheckoutUrl", "getOtpelfJsUrl", "getOtpelfVersionUrl", "getPaymentsEndpoint", "getTrackUrl", "Companion", "core_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class GlobalUrlConfig {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static GlobalUrlConfig _1__;
    private final String I__1l;
    private final String __l1_;
    private final String _l_1l__;
    private final String _llI;
    private final String l$1_I$l$;

    private GlobalUrlConfig(JSONObject jSONObject) {
        String strOptString = jSONObject.optString("frame", "https://api.razorpay.com");
        strOptString.getClass();
        this.l$1_I$l$ = strOptString;
        String strOptString2 = jSONObject.optString("baseCdn", "");
        strOptString2.getClass();
        this.__l1_ = strOptString2;
        String strOptString3 = jSONObject.optString("staticCdn", "");
        strOptString3.getClass();
        this._llI = strOptString3;
        String lumberjackEndpoint = CoreConfig.getInstance().getLumberjackEndpoint();
        String strOptString4 = jSONObject.optString("trackUrl", lumberjackEndpoint == null ? "https://lumberjack.razorpay.com/v1/track" : lumberjackEndpoint);
        strOptString4.getClass();
        this._l_1l__ = strOptString4;
        String strOptString5 = jSONObject.optString("cdnUrl");
        strOptString5.getClass();
        this.I__1l = strOptString5;
    }

    public static final void initiate(JSONObject jSONObject) {
        INSTANCE.initiate(jSONObject);
    }

    public static final GlobalUrlConfig instance() {
        return INSTANCE.instance();
    }

    /* JADX INFO: renamed from: getBaseCdn, reason: from getter */
    public final String get__l1_() {
        return this.__l1_;
    }

    /* JADX INFO: renamed from: getBaseUrl, reason: from getter */
    public final String getL$1_I$l$() {
        return this.l$1_I$l$;
    }

    public final String getButlerUrl() {
        if (t73.d(this.l$1_I$l$, "https://api.razorpay.com")) {
            String configEndpoint = CoreConfig.getInstance().getConfigEndpoint();
            configEndpoint.getClass();
            return configEndpoint;
        }
        URI uri = new URI(this.l$1_I$l$);
        return uri.getScheme() + "://" + uri.getHost() + "/butler/v1/settings";
    }

    /* JADX INFO: renamed from: getCdnUrl, reason: from getter */
    public final String getI__1l() {
        return this.I__1l;
    }

    public final String getCheckoutUrl() {
        boolean zD = t73.d(this.l$1_I$l$, "https://api.razorpay.com");
        String str = this.l$1_I$l$;
        if (zD) {
            return dr0.t(str, "/v1/checkout/public");
        }
        StringBuilder sbO = pa3.o(str, "?baseCdn=");
        sbO.append(this.__l1_);
        sbO.append("&staticCdn=");
        sbO.append(this._llI);
        sbO.append("&trackUrl=");
        sbO.append(this._l_1l__);
        sbO.append("&cdn=");
        sbO.append(this.I__1l);
        return sbO.toString();
    }

    public final String getOtpelfJsUrl() {
        if (this.I__1l.length() != 0) {
            return bv0.j(new StringBuilder(), this.I__1l, "static/otpelf2/otpelf.js");
        }
        String otpElfJsUrl = CoreConfig.getInstance().getOtpElfJsUrl();
        otpElfJsUrl.getClass();
        return otpElfJsUrl;
    }

    public final String getOtpelfVersionUrl() {
        if (this.I__1l.length() != 0) {
            return bv0.j(new StringBuilder(), this.I__1l, "static/otpelf2/version.json");
        }
        String otpElfVersionUrl = CoreConfig.getInstance().getOtpElfVersionUrl();
        otpElfVersionUrl.getClass();
        return otpElfVersionUrl;
    }

    public final String getPaymentsEndpoint() {
        if (t73.d(this.l$1_I$l$, "https://api.razorpay.com")) {
            return "https://api.razorpay.com/v1/payments/";
        }
        URI uri = new URI(this.l$1_I$l$);
        return uri.getScheme() + "://" + uri.getHost() + "/v1/payments/";
    }

    /* JADX INFO: renamed from: getStaticCdn, reason: from getter */
    public final String get_llI() {
        return this._llI;
    }

    public final String getTrackUrl() {
        boolean zD = t73.d(this._l_1l__, CoreConfig.getInstance().getLumberjackEndpoint());
        String str = this._l_1l__;
        return zD ? str : dr0.t(str, "v1/track");
    }

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0007J\b\u0010\t\u001a\u00020\u0004H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/razorpay/GlobalUrlConfig$Companion;", "", "()V", "globalUrlConfig", "Lcom/razorpay/GlobalUrlConfig;", "initiate", "", "urlConfig", "Lorg/json/JSONObject;", "instance", "core_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void initiate(JSONObject urlConfig) {
            DefaultConstructorMarker defaultConstructorMarker = null;
            GlobalUrlConfig._1__ = urlConfig == null ? new GlobalUrlConfig(new JSONObject(), defaultConstructorMarker) : new GlobalUrlConfig(urlConfig, defaultConstructorMarker);
        }

        public final GlobalUrlConfig instance() {
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (GlobalUrlConfig._1__ != null) {
                GlobalUrlConfig globalUrlConfig = GlobalUrlConfig._1__;
                if (globalUrlConfig != null) {
                    return globalUrlConfig;
                }
                t73.J("globalUrlConfig");
                throw null;
            }
            GlobalUrlConfig._1__ = new GlobalUrlConfig(new JSONObject(), defaultConstructorMarker);
            GlobalUrlConfig globalUrlConfig2 = GlobalUrlConfig._1__;
            if (globalUrlConfig2 != null) {
                return globalUrlConfig2;
            }
            t73.J("globalUrlConfig");
            throw null;
        }

        private Companion() {
        }
    }

    public /* synthetic */ GlobalUrlConfig(JSONObject jSONObject, DefaultConstructorMarker defaultConstructorMarker) {
        this(jSONObject);
    }
}
