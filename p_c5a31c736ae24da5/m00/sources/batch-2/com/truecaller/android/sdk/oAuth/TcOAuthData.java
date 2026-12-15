package com.truecaller.android.sdk.oAuth;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.d37;
import defpackage.dr0;
import defpackage.dr1;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010$\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00030\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J\u0017\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00030\bHÂ\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00030\bHÆ\u0001J\u0006\u0010\u001b\u001a\u00020\u0011J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0003J\t\u0010 \u001a\u00020\u0011HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00030\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0010\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\f¨\u0006'"},
    d2 = {"Lcom/truecaller/android/sdk/oAuth/TcOAuthData;", "Landroid/os/Parcelable;", "authorizationCode", "", "state", "scopesGranted", "", "properties", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;)V", "getAuthorizationCode", "()Ljava/lang/String;", "getState", "getScopesGranted", "()Ljava/util/List;", "simState", "", "getSimState", "()I", "deviceCode", "getDeviceCode", "component1", "component2", "component3", "component4", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "sdk-external_limitedOAuthReleasePartner"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TcOAuthData implements Parcelable {
    public static final Parcelable.Creator<TcOAuthData> CREATOR = new cg4(19);
    private final String authorizationCode;
    private final Map<String, String> properties;
    private final List<String> scopesGranted;
    private final String state;

    public /* synthetic */ TcOAuthData(String str, String str2, List list, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? dr1.x : list, (i & 8) != 0 ? er1.x : map);
    }

    private final Map<String, String> component4() {
        return this.properties;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TcOAuthData copy$default(TcOAuthData tcOAuthData, String str, String str2, List list, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            str = tcOAuthData.authorizationCode;
        }
        if ((i & 2) != 0) {
            str2 = tcOAuthData.state;
        }
        if ((i & 4) != 0) {
            list = tcOAuthData.scopesGranted;
        }
        if ((i & 8) != 0) {
            map = tcOAuthData.properties;
        }
        return tcOAuthData.copy(str, str2, list, map);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAuthorizationCode() {
        return this.authorizationCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getState() {
        return this.state;
    }

    public final List<String> component3() {
        return this.scopesGranted;
    }

    public final TcOAuthData copy(String authorizationCode, String state, List<String> scopesGranted, Map<String, String> properties) {
        authorizationCode.getClass();
        state.getClass();
        scopesGranted.getClass();
        properties.getClass();
        return new TcOAuthData(authorizationCode, state, scopesGranted, properties);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TcOAuthData)) {
            return false;
        }
        TcOAuthData tcOAuthData = (TcOAuthData) other;
        return t73.d(this.authorizationCode, tcOAuthData.authorizationCode) && t73.d(this.state, tcOAuthData.state) && t73.d(this.scopesGranted, tcOAuthData.scopesGranted) && t73.d(this.properties, tcOAuthData.properties);
    }

    public final String getAuthorizationCode() {
        return this.authorizationCode;
    }

    public final String getDeviceCode() {
        String str = this.properties.get(OAuthResponse.KEY_DEVICE_CODE);
        return str == null ? "-1" : str;
    }

    public final List<String> getScopesGranted() {
        return this.scopesGranted;
    }

    public final int getSimState() {
        String str = this.properties.get(OAuthResponse.KEY_SIM_STATE);
        if (str != null) {
            return Integer.parseInt(str);
        }
        return -1;
    }

    public final String getState() {
        return this.state;
    }

    public int hashCode() {
        return this.properties.hashCode() + d37.g(dr0.c(this.authorizationCode.hashCode() * 31, 31, this.state), 31, this.scopesGranted);
    }

    public String toString() {
        String str = this.authorizationCode;
        String str2 = this.state;
        List<String> list = this.scopesGranted;
        Map<String, String> map = this.properties;
        StringBuilder sbO = dr0.o("TcOAuthData(authorizationCode=", str, ", state=", str2, ", scopesGranted=");
        sbO.append(list);
        sbO.append(", properties=");
        sbO.append(map);
        sbO.append(")");
        return sbO.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        dest.getClass();
        dest.writeString(this.authorizationCode);
        dest.writeString(this.state);
        dest.writeStringList(this.scopesGranted);
        Map<String, String> map = this.properties;
        dest.writeInt(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            dest.writeString(entry.getKey());
            dest.writeString(entry.getValue());
        }
    }

    public TcOAuthData(String str, String str2, List<String> list, Map<String, String> map) {
        str.getClass();
        str2.getClass();
        list.getClass();
        map.getClass();
        this.authorizationCode = str;
        this.state = str2;
        this.scopesGranted = list;
        this.properties = map;
    }

    public TcOAuthData() {
        this(null, null, null, null, 15, null);
    }
}
