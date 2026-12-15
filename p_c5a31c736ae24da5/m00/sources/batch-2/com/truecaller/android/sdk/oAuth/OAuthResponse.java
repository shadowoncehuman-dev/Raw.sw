package com.truecaller.android.sdk.oAuth;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \b2\u00020\u0001:\u0003\t\n\u000bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0003\u0010\u0007\u0082\u0001\u0002\f\r¨\u0006\u000e"}, d2 = {"Lcom/truecaller/android/sdk/oAuth/OAuthResponse;", "Landroid/os/Parcelable;", "", "isSuccessful", "<init>", "(Z)V", "Z", "()Z", "Companion", "gr4", "SuccessResponse", "FailureResponse", "Lcom/truecaller/android/sdk/oAuth/OAuthResponse$FailureResponse;", "Lcom/truecaller/android/sdk/oAuth/OAuthResponse$SuccessResponse;", "sdk-external_limitedOAuthReleasePartner"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class OAuthResponse implements Parcelable {
    public static final gr4 Companion = new gr4();
    public static final String KEY_DEVICE_CODE = "DEVICE_CODE";
    public static final String KEY_SIM_STATE = "SIM_STATUS";
    public static final String OAUTH_RESPONSE_EXTRA = "OAUTH_SDK_RESPONSE_EXTRA";
    private final boolean isSuccessful;

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\n\u001a\u00020\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u000bHÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0018"}, d2 = {"Lcom/truecaller/android/sdk/oAuth/OAuthResponse$FailureResponse;", "Lcom/truecaller/android/sdk/oAuth/OAuthResponse;", "tcOAuthError", "Lcom/truecaller/android/sdk/oAuth/TcOAuthError;", "<init>", "(Lcom/truecaller/android/sdk/oAuth/TcOAuthError;)V", "getTcOAuthError", "()Lcom/truecaller/android/sdk/oAuth/TcOAuthError;", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "sdk-external_limitedOAuthReleasePartner"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class FailureResponse extends OAuthResponse {
        public static final Parcelable.Creator<FailureResponse> CREATOR = new b();
        private final TcOAuthError tcOAuthError;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FailureResponse(TcOAuthError tcOAuthError) {
            super(false, null);
            tcOAuthError.getClass();
            this.tcOAuthError = tcOAuthError;
        }

        public static /* synthetic */ FailureResponse copy$default(FailureResponse failureResponse, TcOAuthError tcOAuthError, int i, Object obj) {
            if ((i & 1) != 0) {
                tcOAuthError = failureResponse.tcOAuthError;
            }
            return failureResponse.copy(tcOAuthError);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TcOAuthError getTcOAuthError() {
            return this.tcOAuthError;
        }

        public final FailureResponse copy(TcOAuthError tcOAuthError) {
            tcOAuthError.getClass();
            return new FailureResponse(tcOAuthError);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FailureResponse) && t73.d(this.tcOAuthError, ((FailureResponse) other).tcOAuthError);
        }

        public final TcOAuthError getTcOAuthError() {
            return this.tcOAuthError;
        }

        public int hashCode() {
            return this.tcOAuthError.hashCode();
        }

        public String toString() {
            return "FailureResponse(tcOAuthError=" + this.tcOAuthError + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            dest.getClass();
            dest.writeParcelable(this.tcOAuthError, flags);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\n\u001a\u00020\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u000bHÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0018"}, d2 = {"Lcom/truecaller/android/sdk/oAuth/OAuthResponse$SuccessResponse;", "Lcom/truecaller/android/sdk/oAuth/OAuthResponse;", "tcOAuthData", "Lcom/truecaller/android/sdk/oAuth/TcOAuthData;", "<init>", "(Lcom/truecaller/android/sdk/oAuth/TcOAuthData;)V", "getTcOAuthData", "()Lcom/truecaller/android/sdk/oAuth/TcOAuthData;", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "sdk-external_limitedOAuthReleasePartner"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class SuccessResponse extends OAuthResponse {
        public static final Parcelable.Creator<SuccessResponse> CREATOR = new c();
        private final TcOAuthData tcOAuthData;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SuccessResponse(TcOAuthData tcOAuthData) {
            super(true, null);
            tcOAuthData.getClass();
            this.tcOAuthData = tcOAuthData;
        }

        public static /* synthetic */ SuccessResponse copy$default(SuccessResponse successResponse, TcOAuthData tcOAuthData, int i, Object obj) {
            if ((i & 1) != 0) {
                tcOAuthData = successResponse.tcOAuthData;
            }
            return successResponse.copy(tcOAuthData);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TcOAuthData getTcOAuthData() {
            return this.tcOAuthData;
        }

        public final SuccessResponse copy(TcOAuthData tcOAuthData) {
            tcOAuthData.getClass();
            return new SuccessResponse(tcOAuthData);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SuccessResponse) && t73.d(this.tcOAuthData, ((SuccessResponse) other).tcOAuthData);
        }

        public final TcOAuthData getTcOAuthData() {
            return this.tcOAuthData;
        }

        public int hashCode() {
            return this.tcOAuthData.hashCode();
        }

        public String toString() {
            return "SuccessResponse(tcOAuthData=" + this.tcOAuthData + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            dest.getClass();
            this.tcOAuthData.writeToParcel(dest, flags);
        }
    }

    private OAuthResponse(boolean z) {
        this.isSuccessful = z;
    }

    /* JADX INFO: renamed from: isSuccessful, reason: from getter */
    public final boolean getIsSuccessful() {
        return this.isSuccessful;
    }

    public /* synthetic */ OAuthResponse(boolean z, DefaultConstructorMarker defaultConstructorMarker) {
        this(z);
    }
}
