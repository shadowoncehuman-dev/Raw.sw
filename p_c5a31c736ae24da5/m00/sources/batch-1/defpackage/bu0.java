package defpackage;

import android.net.Uri;
import android.util.Log;
import java.nio.ByteBuffer;
import java.util.Date;
import java.util.Iterator;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class bu0 implements ou4 {
    public final String x;

    public bu0() {
        this.x = bu0.class.getSimpleName();
    }

    public static UUID a(byte[] bArr) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        return new UUID(byteBufferWrap.getLong(), byteBufferWrap.getLong());
    }

    public static Long b(Date date) {
        if (date != null) {
            return Long.valueOf(date.getTime());
        }
        return null;
    }

    public static vn7 c(int i) {
        if (i == 1) {
            return vn7.x;
        }
        if (i == 3) {
            return vn7.y;
        }
        if (i == 5) {
            return vn7.z;
        }
        if (i == 6) {
            return vn7.A;
        }
        p70.g(pa3.g(i, "Invalid UpdateStatus value in database: "));
        return null;
    }

    public static String d(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.toString();
        }
        return null;
    }

    public static Date e(Long l) {
        if (l == null) {
            return null;
        }
        return new Date(l.longValue());
    }

    public static int f(vn7 vn7Var) {
        int i = vn7Var == null ? -1 : au0.a[vn7Var.ordinal()];
        if (i == 1) {
            return 1;
        }
        if (i == 2) {
            return 3;
        }
        if (i == 3) {
            return 5;
        }
        if (i == 4) {
            return 6;
        }
        q80.h(vn7Var, "Invalid UpdateStatus value: ");
        return 0;
    }

    public static k14 h(String str) {
        if (str == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(str);
        k14 k14Var = new k14();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            next.getClass();
            String strOptString = jSONObject.optString(next);
            strOptString.getClass();
            k14Var.put(next, strOptString);
        }
        return k14Var.b();
    }

    public static Uri i(String str) {
        if (str == null) {
            return null;
        }
        return Uri.parse(str);
    }

    public static byte[] j(UUID uuid) {
        uuid.getClass();
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[16]);
        byteBufferWrap.putLong(uuid.getMostSignificantBits());
        byteBufferWrap.putLong(uuid.getLeastSignificantBits());
        byte[] bArrArray = byteBufferWrap.array();
        bArrArray.getClass();
        return bArrArray;
    }

    public JSONObject g(String str) {
        if (str == null) {
            return null;
        }
        try {
            return new JSONObject(str);
        } catch (JSONException e) {
            Log.e(this.x, "Could not convert string to JSONObject", e);
            return new JSONObject();
        }
    }

    @Override // defpackage.ou4
    public Object t0() {
        throw new wd3(this.x);
    }

    public bu0(String str) {
        this.x = str;
    }
}
