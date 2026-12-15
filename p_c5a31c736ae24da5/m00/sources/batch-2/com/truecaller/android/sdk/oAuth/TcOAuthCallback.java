package com.truecaller.android.sdk.oAuth;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\u0012\u0010\t\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\bH&¨\u0006\n"}, d2 = {"Lcom/truecaller/android/sdk/oAuth/TcOAuthCallback;", "", "onSuccess", "", "tcOAuthData", "Lcom/truecaller/android/sdk/oAuth/TcOAuthData;", "onFailure", "tcOAuthError", "Lcom/truecaller/android/sdk/oAuth/TcOAuthError;", "onVerificationRequired", "sdk-external_limitedOAuthReleasePartner"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface TcOAuthCallback {
    void onFailure(TcOAuthError tcOAuthError);

    void onSuccess(TcOAuthData tcOAuthData);

    void onVerificationRequired(TcOAuthError tcOAuthError);
}
