package com.razorpay;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class CoreConfig extends BaseConfig {
    private static BaseConfig l$1_I$l$;

    private CoreConfig() {
    }

    public static BaseConfig getInstance() {
        if (l$1_I$l$ == null) {
            l$1_I$l$ = new CoreConfig();
        }
        return l$1_I$l$;
    }

    public static void setInstance(BaseConfig baseConfig) {
        l$1_I$l$ = baseConfig;
    }
}
