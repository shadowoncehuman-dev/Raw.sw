package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import android.util.Log;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class i62 {
    public long a;
    public final Object b;
    public final Object c;

    public i62(ec8 ec8Var, String str, long j) {
        this.c = ec8Var;
        lq7.i(str);
        this.b = str;
        this.a = ec8Var.R1(-1L, "select rowid from raw_events where app_id = ? and timestamp < ? order by rowid desc limit 1", new String[]{str, String.valueOf(j)});
    }

    public static String a(long j, String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("token", str);
            jSONObject.put("appVersion", str2);
            jSONObject.put("timestamp", j);
            return jSONObject.toString();
        } catch (JSONException e) {
            Log.w("FirebaseMessaging", "Failed to encode token: " + e);
            return null;
        }
    }

    public static i62 b(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (!str.startsWith("{")) {
            return new i62(0L, str, (String) null);
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            return new i62(jSONObject.getLong("timestamp"), jSONObject.getString("token"), jSONObject.getString("appVersion"));
        } catch (JSONException e) {
            Log.w("FirebaseMessaging", "Failed to parse token: " + e);
            return null;
        }
    }

    public List c() {
        List list;
        ec8 ec8Var = (ec8) this.c;
        ArrayList arrayList = new ArrayList();
        String str = (String) this.b;
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = ec8Var.V1().query("raw_events", new String[]{"rowid", "name", "timestamp", "metadata_fingerprint", "data", "realtime"}, "app_id = ? and rowid > ?", new String[]{str, String.valueOf(this.a)}, null, null, "rowid", "1000");
                if (cursorQuery.moveToFirst()) {
                    do {
                        long j = cursorQuery.getLong(0);
                        long j2 = cursorQuery.getLong(3);
                        boolean z = cursorQuery.getLong(5) == 1;
                        byte[] blob = cursorQuery.getBlob(4);
                        if (j > this.a) {
                            this.a = j;
                        }
                        try {
                            yh8 yh8Var = (yh8) dh8.T1(zh8.y(), blob);
                            String string = cursorQuery.getString(1);
                            if (string == null) {
                                string = "";
                            }
                            yh8Var.b();
                            ((zh8) ((xl8) yh8Var).y).E(string);
                            long j3 = cursorQuery.getLong(2);
                            yh8Var.b();
                            ((zh8) ((xl8) yh8Var).y).F(j3);
                            arrayList.add(new zb8(j, j2, z, (zh8) yh8Var.d()));
                        } catch (IOException e) {
                            yg8 yg8Var = ((ni8) ((ko8) ec8Var).y).C;
                            ni8.g(yg8Var);
                            yg8Var.D.d(yg8.o1(str), e, "Data loss. Failed to merge raw event. appId");
                        }
                    } while (cursorQuery.moveToNext());
                    list = arrayList;
                } else {
                    list = Collections.EMPTY_LIST;
                }
            } catch (SQLiteException e2) {
                yg8 yg8Var2 = ((ni8) ((ko8) ec8Var).y).C;
                ni8.g(yg8Var2);
                yg8Var2.D.d(yg8.o1(str), e2, "Data loss. Error querying raw events batch. appId");
                list = arrayList;
            }
            return list;
        } finally {
            if (0 != 0) {
                cursorQuery.close();
            }
        }
    }

    public i62(ec8 ec8Var, String str) {
        this.c = ec8Var;
        lq7.i(str);
        this.b = str;
        this.a = -1L;
    }

    public i62(long j, lx3 lx3Var, tw0 tw0Var) {
        this.a = j;
        this.b = lx3Var;
        this.c = tw0Var;
    }

    public i62(long j, String str, String str2) {
        this.b = str;
        this.c = str2;
        this.a = j;
    }

    public i62(String str, n62 n62Var) {
        this.b = str;
        this.c = n62Var;
        this.a = -1L;
    }
}
