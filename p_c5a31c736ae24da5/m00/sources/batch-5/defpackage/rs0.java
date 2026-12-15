package defpackage;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;
import java.util.Locale;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class rs0 implements qs0, ss0 {
    public int A;
    public Uri B;
    public Bundle C;
    public final /* synthetic */ int x = 0;
    public ClipData y;
    public int z;

    public rs0(rs0 rs0Var) {
        ClipData clipData = rs0Var.y;
        clipData.getClass();
        this.y = clipData;
        int i = rs0Var.z;
        if (i < 0) {
            Locale locale = Locale.US;
            p70.s("source is out of range of [0, 5] (too low)");
            throw null;
        }
        if (i > 5) {
            Locale locale2 = Locale.US;
            p70.s("source is out of range of [0, 5] (too high)");
            throw null;
        }
        this.z = i;
        int i2 = rs0Var.A;
        if ((i2 & 1) != i2) {
            q80.e("Requested flags 0x", Integer.toHexString(i2), ", but only 0x", Integer.toHexString(1), " are allowed");
            throw null;
        }
        this.A = i2;
        this.B = rs0Var.B;
        this.C = rs0Var.C;
    }

    @Override // defpackage.ss0
    public int B() {
        return this.A;
    }

    @Override // defpackage.ss0
    public ContentInfo C() {
        return null;
    }

    public void a(Uri uri) {
        this.B = uri;
    }

    public void b(int i) {
        this.A = i;
    }

    public ts0 build() {
        return new ts0(new rs0(this));
    }

    @Override // defpackage.ss0
    public ClipData d() {
        return this.y;
    }

    @Override // defpackage.ss0
    public int e() {
        return this.z;
    }

    public void setExtras(Bundle bundle) {
        this.C = bundle;
    }

    public String toString() {
        String strValueOf;
        String str;
        switch (this.x) {
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                Uri uri = this.B;
                StringBuilder sb = new StringBuilder("ContentInfoCompat{clip=");
                sb.append(this.y.getDescription());
                sb.append(", source=");
                int i = this.z;
                if (i == 0) {
                    strValueOf = "SOURCE_APP";
                } else if (i == 1) {
                    strValueOf = "SOURCE_CLIPBOARD";
                } else if (i == 2) {
                    strValueOf = "SOURCE_INPUT_METHOD";
                } else if (i == 3) {
                    strValueOf = "SOURCE_DRAG_AND_DROP";
                } else if (i != 4) {
                    strValueOf = i != 5 ? String.valueOf(i) : "SOURCE_PROCESS_TEXT";
                } else {
                    strValueOf = "SOURCE_AUTOFILL";
                }
                sb.append(strValueOf);
                sb.append(", flags=");
                int i2 = this.A;
                sb.append((i2 & 1) != 0 ? "FLAG_CONVERT_TO_PLAIN_TEXT" : String.valueOf(i2));
                if (uri == null) {
                    str = "";
                } else {
                    str = ", hasLinkUri(" + uri.toString().length() + ")";
                }
                sb.append(str);
                return bv0.j(sb, this.C != null ? ", hasExtras" : "", "}");
            default:
                return super.toString();
        }
    }

    public /* synthetic */ rs0() {
    }
}
