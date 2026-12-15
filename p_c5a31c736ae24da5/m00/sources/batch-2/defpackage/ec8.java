package defpackage;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import com.razorpay.rn.RazorpayModuleImpl;
import io.sentry.a2;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ec8 extends oo8 {
    public static final String[] D = {"last_bundled_timestamp", "ALTER TABLE events ADD COLUMN last_bundled_timestamp INTEGER;", "last_bundled_day", "ALTER TABLE events ADD COLUMN last_bundled_day INTEGER;", "last_sampled_complex_event_id", "ALTER TABLE events ADD COLUMN last_sampled_complex_event_id INTEGER;", "last_sampling_rate", "ALTER TABLE events ADD COLUMN last_sampling_rate INTEGER;", "last_exempt_from_sampling", "ALTER TABLE events ADD COLUMN last_exempt_from_sampling INTEGER;", "current_session_count", "ALTER TABLE events ADD COLUMN current_session_count INTEGER;"};
    public static final String[] E = {"associated_row_id", "ALTER TABLE upload_queue ADD COLUMN associated_row_id INTEGER;", "last_upload_timestamp", "ALTER TABLE upload_queue ADD COLUMN last_upload_timestamp INTEGER;"};
    public static final String[] F = {"origin", "ALTER TABLE user_attributes ADD COLUMN origin TEXT;"};
    public static final String[] G = {"app_version", "ALTER TABLE apps ADD COLUMN app_version TEXT;", "app_store", "ALTER TABLE apps ADD COLUMN app_store TEXT;", "gmp_version", "ALTER TABLE apps ADD COLUMN gmp_version INTEGER;", "dev_cert_hash", "ALTER TABLE apps ADD COLUMN dev_cert_hash INTEGER;", "measurement_enabled", "ALTER TABLE apps ADD COLUMN measurement_enabled INTEGER;", "last_bundle_start_timestamp", "ALTER TABLE apps ADD COLUMN last_bundle_start_timestamp INTEGER;", "day", "ALTER TABLE apps ADD COLUMN day INTEGER;", "daily_public_events_count", "ALTER TABLE apps ADD COLUMN daily_public_events_count INTEGER;", "daily_events_count", "ALTER TABLE apps ADD COLUMN daily_events_count INTEGER;", "daily_conversions_count", "ALTER TABLE apps ADD COLUMN daily_conversions_count INTEGER;", "remote_config", "ALTER TABLE apps ADD COLUMN remote_config BLOB;", "config_fetched_time", "ALTER TABLE apps ADD COLUMN config_fetched_time INTEGER;", "failed_config_fetch_time", "ALTER TABLE apps ADD COLUMN failed_config_fetch_time INTEGER;", "app_version_int", "ALTER TABLE apps ADD COLUMN app_version_int INTEGER;", "firebase_instance_id", "ALTER TABLE apps ADD COLUMN firebase_instance_id TEXT;", "daily_error_events_count", "ALTER TABLE apps ADD COLUMN daily_error_events_count INTEGER;", "daily_realtime_events_count", "ALTER TABLE apps ADD COLUMN daily_realtime_events_count INTEGER;", "health_monitor_sample", "ALTER TABLE apps ADD COLUMN health_monitor_sample TEXT;", "android_id", "ALTER TABLE apps ADD COLUMN android_id INTEGER;", "adid_reporting_enabled", "ALTER TABLE apps ADD COLUMN adid_reporting_enabled INTEGER;", "ssaid_reporting_enabled", "ALTER TABLE apps ADD COLUMN ssaid_reporting_enabled INTEGER;", "admob_app_id", "ALTER TABLE apps ADD COLUMN admob_app_id TEXT;", "linked_admob_app_id", "ALTER TABLE apps ADD COLUMN linked_admob_app_id TEXT;", "dynamite_version", "ALTER TABLE apps ADD COLUMN dynamite_version INTEGER;", "safelisted_events", "ALTER TABLE apps ADD COLUMN safelisted_events TEXT;", "ga_app_id", "ALTER TABLE apps ADD COLUMN ga_app_id TEXT;", "config_last_modified_time", "ALTER TABLE apps ADD COLUMN config_last_modified_time TEXT;", "e_tag", "ALTER TABLE apps ADD COLUMN e_tag TEXT;", "session_stitching_token", "ALTER TABLE apps ADD COLUMN session_stitching_token TEXT;", "sgtm_upload_enabled", "ALTER TABLE apps ADD COLUMN sgtm_upload_enabled INTEGER;", "target_os_version", "ALTER TABLE apps ADD COLUMN target_os_version INTEGER;", "session_stitching_token_hash", "ALTER TABLE apps ADD COLUMN session_stitching_token_hash INTEGER;", "ad_services_version", "ALTER TABLE apps ADD COLUMN ad_services_version INTEGER;", "unmatched_first_open_without_ad_id", "ALTER TABLE apps ADD COLUMN unmatched_first_open_without_ad_id INTEGER;", "npa_metadata_value", "ALTER TABLE apps ADD COLUMN npa_metadata_value INTEGER;", "attribution_eligibility_status", "ALTER TABLE apps ADD COLUMN attribution_eligibility_status INTEGER;", "sgtm_preview_key", "ALTER TABLE apps ADD COLUMN sgtm_preview_key TEXT;", "dma_consent_state", "ALTER TABLE apps ADD COLUMN dma_consent_state INTEGER;", "daily_realtime_dcu_count", "ALTER TABLE apps ADD COLUMN daily_realtime_dcu_count INTEGER;", "bundle_delivery_index", "ALTER TABLE apps ADD COLUMN bundle_delivery_index INTEGER;", "serialized_npa_metadata", "ALTER TABLE apps ADD COLUMN serialized_npa_metadata TEXT;", "unmatched_pfo", "ALTER TABLE apps ADD COLUMN unmatched_pfo INTEGER;", "unmatched_uwa", "ALTER TABLE apps ADD COLUMN unmatched_uwa INTEGER;", "ad_campaign_info", "ALTER TABLE apps ADD COLUMN ad_campaign_info BLOB;", "daily_registered_triggers_count", "ALTER TABLE apps ADD COLUMN daily_registered_triggers_count INTEGER;", "client_upload_eligibility", "ALTER TABLE apps ADD COLUMN client_upload_eligibility INTEGER;", "gmp_version_for_remote_config", "ALTER TABLE apps ADD COLUMN gmp_version_for_remote_config INTEGER;"};
    public static final String[] H = {"realtime", "ALTER TABLE raw_events ADD COLUMN realtime INTEGER;"};
    public static final String[] I = {"has_realtime", "ALTER TABLE queue ADD COLUMN has_realtime INTEGER;", "retry_count", "ALTER TABLE queue ADD COLUMN retry_count INTEGER;"};
    public static final String[] J = {"session_scoped", "ALTER TABLE event_filters ADD COLUMN session_scoped BOOLEAN;"};
    public static final String[] K = {"session_scoped", "ALTER TABLE property_filters ADD COLUMN session_scoped BOOLEAN;"};
    public static final String[] L = {"previous_install_count", "ALTER TABLE app2 ADD COLUMN previous_install_count INTEGER;"};
    public static final String[] M = {"consent_source", "ALTER TABLE consent_settings ADD COLUMN consent_source INTEGER;", "dma_consent_settings", "ALTER TABLE consent_settings ADD COLUMN dma_consent_settings TEXT;", "storage_consent_at_bundling", "ALTER TABLE consent_settings ADD COLUMN storage_consent_at_bundling TEXT;"};
    public static final String[] N = {"idempotent", "CREATE INDEX IF NOT EXISTS trigger_uris_index ON trigger_uris (app_id);"};
    public final cc8 B;
    public final eg0 C;

    public ec8(fp8 fp8Var) {
        super(fp8Var);
        this.C = new eg0(((ni8) ((ko8) this).y).H);
        ((ni8) ((ko8) this).y).getClass();
        this.B = new cc8(this, ((ni8) ((ko8) this).y).x);
    }

    public static final String J1(List list) {
        return list.isEmpty() ? "" : dr0.j(" AND (upload_type IN (", TextUtils.join(", ", list), "))");
    }

    public static final void P1(ContentValues contentValues, Object obj) {
        lq7.i("value");
        lq7.l(obj);
        if (obj instanceof String) {
            contentValues.put("value", (String) obj);
            return;
        }
        if (obj instanceof Long) {
            contentValues.put("value", (Long) obj);
        } else if (obj instanceof Double) {
            contentValues.put("value", (Double) obj);
        } else {
            p70.s("Invalid value type");
        }
    }

    public final void A1(String str, ao8 ao8Var) {
        f1();
        h1();
        lq7.i(str);
        ni8 ni8Var = (ni8) ((ko8) this).y;
        s9 s9Var = ni8Var.H;
        yg8 yg8Var = ni8Var.C;
        s9Var.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        wf8 wf8Var = xf8.v0;
        long jLongValue = jCurrentTimeMillis - ((Long) wf8Var.a(null)).longValue();
        long j = ao8Var.y;
        if (j < jLongValue || j > ((Long) wf8Var.a(null)).longValue() + jCurrentTimeMillis) {
            ni8.g(yg8Var);
            yg8Var.G.e(yg8.o1(str), Long.valueOf(jCurrentTimeMillis), Long.valueOf(j), "Storing trigger URI outside of the max retention time span. appId, now, timestamp");
        }
        ni8.g(yg8Var);
        yg8Var.L.b("Saving trigger URI");
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("trigger_uri", ao8Var.x);
        contentValues.put("source", Integer.valueOf(ao8Var.z));
        contentValues.put("timestamp_millis", Long.valueOf(j));
        try {
            if (V1().insert("trigger_uris", null, contentValues) == -1) {
                ni8.g(yg8Var);
                yg8Var.D.c(yg8.o1(str), "Failed to insert trigger URI (got -1). appId");
            }
        } catch (SQLiteException e) {
            ni8.g(yg8Var);
            yg8Var.D.d(yg8.o1(str), e, "Error storing trigger URI. appId");
        }
    }

    public final void B1(String str, uj8 uj8Var) {
        lq7.l(str);
        lq7.l(uj8Var);
        f1();
        h1();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("consent_state", uj8Var.g());
        contentValues.put("consent_source", Integer.valueOf(uj8Var.b));
        D1(contentValues);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0034 */
    public final String C1(String str, String[] strArr) {
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = V1().rawQuery(str, strArr);
                if (!cursorRawQuery.moveToFirst()) {
                    cursorRawQuery.close();
                    return "";
                }
                String string = cursorRawQuery.getString(0);
                cursorRawQuery.close();
                return string;
            } catch (SQLiteException e) {
                yg8 yg8Var = ((ni8) ((ko8) this).y).C;
                ni8.g(yg8Var);
                yg8Var.D.d(str, e, "Database error");
                throw e;
            }
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
        if (cursorRawQuery != null) {
            cursorRawQuery.close();
        }
        throw th;
    }

    public final void D1(ContentValues contentValues) {
        ni8 ni8Var = (ni8) ((ko8) this).y;
        try {
            SQLiteDatabase sQLiteDatabaseV1 = V1();
            String asString = contentValues.getAsString("app_id");
            if (asString == null) {
                yg8 yg8Var = ni8Var.C;
                ni8.g(yg8Var);
                yg8Var.F.c(yg8.o1("app_id"), "Value of the primary key is not set.");
                return;
            }
            StringBuilder sb = new StringBuilder(10);
            sb.append("app_id = ?");
            if (sQLiteDatabaseV1.update("consent_settings", contentValues, sb.toString(), new String[]{asString}) == 0 && sQLiteDatabaseV1.insertWithOnConflict("consent_settings", null, contentValues, 5) == -1) {
                yg8 yg8Var2 = ni8Var.C;
                ni8.g(yg8Var2);
                yg8Var2.D.d(yg8.o1("consent_settings"), yg8.o1("app_id"), "Failed to insert/update table (got -1). key");
            }
        } catch (SQLiteException e) {
            yg8 yg8Var3 = ni8Var.C;
            ni8.g(yg8Var3);
            yg8Var3.D.e(yg8.o1("consent_settings"), yg8.o1("app_id"), e, "Error storing into table. key");
        }
    }

    /* JADX WARN: Code duplicated, block: B:54:0x0129 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r3v5 */
    public final rc8 E1(String str, String str2, String str3) throws Throwable {
        Throwable th;
        SQLiteException e;
        Cursor cursorQuery;
        Boolean boolValueOf;
        ni8 ni8Var = (ni8) ((ko8) this).y;
        lq7.i(str2);
        lq7.i(str3);
        f1();
        h1();
        ArrayList arrayList = new ArrayList(Arrays.asList("lifetime_count", "current_bundle_count", "last_fire_timestamp", "last_bundled_timestamp", "last_bundled_day", "last_sampled_complex_event_id", "last_sampling_rate", "last_exempt_from_sampling", "current_session_count"));
        ?? r3 = 0;
        try {
            try {
                cursorQuery = V1().query(str, (String[]) arrayList.toArray(new String[0]), "app_id=? and name=?", new String[]{str2, str3}, null, null, null);
                try {
                    if (cursorQuery.moveToFirst()) {
                        long j = cursorQuery.getLong(0);
                        long j2 = cursorQuery.getLong(1);
                        long j3 = cursorQuery.getLong(2);
                        long j4 = 0;
                        long j5 = cursorQuery.isNull(3) ? 0L : cursorQuery.getLong(3);
                        Long lValueOf = cursorQuery.isNull(4) ? null : Long.valueOf(cursorQuery.getLong(4));
                        Long lValueOf2 = cursorQuery.isNull(5) ? null : Long.valueOf(cursorQuery.getLong(5));
                        Long lValueOf3 = cursorQuery.isNull(6) ? null : Long.valueOf(cursorQuery.getLong(6));
                        if (cursorQuery.isNull(7)) {
                            boolValueOf = null;
                        } else {
                            boolValueOf = Boolean.valueOf(cursorQuery.getLong(7) == 1);
                        }
                        if (!cursorQuery.isNull(8)) {
                            j4 = cursorQuery.getLong(8);
                        }
                        rc8 rc8Var = new rc8(str2, str3, j, j2, j4, j3, j5, lValueOf, lValueOf2, lValueOf3, boolValueOf);
                        if (cursorQuery.moveToNext()) {
                            yg8 yg8Var = ni8Var.C;
                            ni8.g(yg8Var);
                            yg8Var.D.c(yg8.o1(str2), "Got multiple records for event aggregates, expected one. appId");
                        }
                        cursorQuery.close();
                        return rc8Var;
                    }
                } catch (SQLiteException e2) {
                    e = e2;
                    yg8 yg8Var2 = ni8Var.C;
                    ni8.g(yg8Var2);
                    yg8Var2.D.e(yg8.o1(str2), ni8Var.G.a(str3), e, "Error querying events. appId");
                }
            } catch (Throwable th2) {
                th = th2;
                r3 = arrayList;
                if (r3 != 0) {
                    r3.close();
                }
                throw th;
            }
        } catch (SQLiteException e3) {
            e = e3;
            cursorQuery = null;
        } catch (Throwable th3) {
            th = th3;
            if (r3 != 0) {
                r3.close();
            }
            throw th;
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return null;
    }

    public final void F1(String str, rc8 rc8Var) {
        ni8 ni8Var = (ni8) ((ko8) this).y;
        lq7.l(rc8Var);
        f1();
        h1();
        ContentValues contentValues = new ContentValues();
        String str2 = rc8Var.a;
        contentValues.put("app_id", str2);
        contentValues.put(RazorpayModuleImpl.MAP_KEY_WALLET_NAME, rc8Var.b);
        contentValues.put("lifetime_count", Long.valueOf(rc8Var.c));
        contentValues.put("current_bundle_count", Long.valueOf(rc8Var.d));
        contentValues.put("last_fire_timestamp", Long.valueOf(rc8Var.f));
        contentValues.put("last_bundled_timestamp", Long.valueOf(rc8Var.g));
        contentValues.put("last_bundled_day", rc8Var.h);
        contentValues.put("last_sampled_complex_event_id", rc8Var.i);
        contentValues.put("last_sampling_rate", rc8Var.j);
        contentValues.put("current_session_count", Long.valueOf(rc8Var.e));
        Boolean bool = rc8Var.k;
        contentValues.put("last_exempt_from_sampling", (bool == null || !bool.booleanValue()) ? null : 1L);
        try {
            if (V1().insertWithOnConflict(str, null, contentValues, 5) == -1) {
                yg8 yg8Var = ni8Var.C;
                ni8.g(yg8Var);
                yg8Var.D.c(yg8.o1(str2), "Failed to insert/update event aggregates (got -1). appId");
            }
        } catch (SQLiteException e) {
            yg8 yg8Var2 = ni8Var.C;
            ni8.g(yg8Var2);
            yg8Var2.D.d(yg8.o1(str2), e, "Error storing event aggregates. appId");
        }
    }

    public final void G1(String str, String str2) {
        lq7.i(str2);
        f1();
        h1();
        try {
            V1().delete(str, "app_id=?", new String[]{str2});
        } catch (SQLiteException e) {
            yg8 yg8Var = ((ni8) ((ko8) this).y).C;
            ni8.g(yg8Var);
            yg8Var.D.d(yg8.o1(str2), e, "Error deleting snapshot. appId");
        }
    }

    public final ip8 H1(String str, long j, byte[] bArr, String str2, String str3, int i, int i2, long j2, long j3, long j4) {
        ol8 ol8Var;
        ni8 ni8Var = (ni8) ((ko8) this).y;
        if (TextUtils.isEmpty(str2)) {
            yg8 yg8Var = ni8Var.C;
            ni8.g(yg8Var);
            yg8Var.K.b("Upload uri is null or empty. Destination is unknown. Dropping batch. ");
            return null;
        }
        try {
            ji8 ji8Var = (ji8) dh8.T1(mi8.v(), bArr);
            ol8[] ol8VarArrValues = ol8.values();
            int length = ol8VarArrValues.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    ol8Var = ol8.D;
                    break;
                }
                ol8Var = ol8VarArrValues[i3];
                if (ol8Var.x == i) {
                    break;
                }
                i3++;
            }
            if (ol8Var != ol8.z && ol8Var != ol8.C && i2 > 0) {
                ArrayList arrayList = new ArrayList();
                Iterator it = Collections.unmodifiableList(((mi8) ((xl8) ji8Var).y).o()).iterator();
                while (it.hasNext()) {
                    oi8 oi8Var = (oi8) ((qi8) it.next()).h();
                    oi8Var.b();
                    ((qi8) ((xl8) oi8Var).y).S0(i2);
                    arrayList.add((qi8) oi8Var.d());
                }
                ji8Var.b();
                ((mi8) ((xl8) ji8Var).y).A();
                ji8Var.b();
                ((mi8) ((xl8) ji8Var).y).z(arrayList);
            }
            HashMap map = new HashMap();
            if (str3 != null) {
                for (String str4 : str3.split("\r\n")) {
                    if (str4.isEmpty()) {
                        break;
                    }
                    String[] strArrSplit = str4.split("=", 2);
                    if (strArrSplit.length != 2) {
                        yg8 yg8Var2 = ni8Var.C;
                        ni8.g(yg8Var2);
                        yg8Var2.D.c(str4, "Invalid upload header: ");
                        break;
                    }
                    map.put(strArrSplit[0], strArrSplit[1]);
                }
            }
            return new ip8(j, (mi8) ji8Var.d(), str2, map, ol8Var, j2, j3, j4, i2);
        } catch (IOException e) {
            yg8 yg8Var3 = ni8Var.C;
            ni8.g(yg8Var3);
            yg8Var3.D.d(str, e, "Failed to queued MeasurementBatch from upload_queue. appId");
            return null;
        }
    }

    public final String I1() {
        ((ni8) ((ko8) this).y).H.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Locale locale = Locale.US;
        Long l = (Long) xf8.S.a(null);
        l.getClass();
        String str = "(upload_type = 1 AND ABS(creation_timestamp - " + jCurrentTimeMillis + ") > " + l + ")";
        String strM = pa3.m(bv0.l(jCurrentTimeMillis, "(upload_type != 1 AND ABS(creation_timestamp - ", ") > "), ((Long) xf8.R.a(null)).longValue(), ")");
        StringBuilder sb = new StringBuilder(str.length() + 5 + strM.length() + 1);
        dr0.s(sb, "(", str, " OR ", strM);
        sb.append(")");
        return sb.toString();
    }

    public final void K1(String str, uj8 uj8Var) {
        lq7.l(str);
        f1();
        h1();
        B1(str, z1(str));
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("storage_consent_at_bundling", uj8Var.g());
        D1(contentValues);
    }

    public final uj8 L1(String str) {
        lq7.l(str);
        f1();
        h1();
        return uj8.c(100, C1("select storage_consent_at_bundling from consent_settings where app_id=? limit 1;", new String[]{str}));
    }

    public final rc8 M1(String str, zh8 zh8Var, String str2) throws Throwable {
        rc8 rc8VarE1 = E1("events", str, zh8Var.r());
        if (rc8VarE1 != null) {
            long j = rc8VarE1.e + 1;
            long j2 = rc8VarE1.d + 1;
            return new rc8(rc8VarE1.a, rc8VarE1.b, rc8VarE1.c + 1, j2, j, rc8VarE1.f, rc8VarE1.g, rc8VarE1.h, rc8VarE1.i, rc8VarE1.j, rc8VarE1.k);
        }
        ni8 ni8Var = (ni8) ((ko8) this).y;
        yg8 yg8Var = ni8Var.C;
        ni8.g(yg8Var);
        yg8Var.G.d(yg8.o1(str), ni8Var.G.a(str2), "Event aggregate wasn't created during raw event logging. appId, event");
        return new rc8(str, zh8Var.r(), 1L, 1L, 1L, zh8Var.t(), 0L, null, null, null, null);
    }

    public final boolean N1() {
        return ((ni8) ((ko8) this).y).x.getDatabasePath("google_app_measurement.db").exists();
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0247 */
    /* JADX WARN: Code duplicated, block: B:124:0x01ef */
    /* JADX WARN: Code duplicated, block: B:125:0x020c */
    /* JADX WARN: Code duplicated, block: B:126:? */
    /* JADX WARN: Code duplicated, block: B:127:? */
    /* JADX WARN: Code duplicated, block: B:47:0x00f7 */
    /* JADX WARN: Code duplicated, block: B:48:0x0109 */
    /* JADX WARN: Code duplicated, block: B:52:0x0123 */
    /* JADX WARN: Code duplicated, block: B:56:0x0146 */
    /* JADX WARN: Code duplicated, block: B:58:0x0156 */
    /* JADX WARN: Code duplicated, block: B:60:0x015a */
    /* JADX WARN: Code duplicated, block: B:61:0x015c */
    /* JADX WARN: Code duplicated, block: B:63:0x0163 */
    /* JADX WARN: Code duplicated, block: B:66:0x0169 */
    /* JADX WARN: Code duplicated, block: B:69:0x0172 */
    /* JADX WARN: Code duplicated, block: B:70:0x0174 */
    /* JADX WARN: Code duplicated, block: B:73:0x0180 */
    /* JADX WARN: Code duplicated, block: B:75:0x0186 */
    /* JADX WARN: Code duplicated, block: B:76:0x018f */
    /* JADX WARN: Code duplicated, block: B:80:0x01b2 */
    /* JADX WARN: Code duplicated, block: B:92:0x0206 */
    /* JADX WARN: Code duplicated, block: B:95:0x020d */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v16, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v3, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v5 */
    public final void O1(String str, long j, long j2, gj1 gj1Var) throws Throwable {
        SQLiteException e;
        ?? r9;
        Throwable th;
        ?? r4;
        ?? r7;
        ?? r8;
        ?? r3;
        String[] strArr;
        String str2;
        String string;
        ?? r5;
        Cursor cursorQuery;
        String[] strArr2;
        String[] strArr3;
        String[] strArr4;
        String str3;
        Cursor cursorQuery2;
        long j3;
        yh8 yh8Var;
        long jR1;
        long j4;
        ni8 ni8Var = (ni8) ((ko8) this).y;
        f1();
        h1();
        ?? RawQuery = " order by rowid limit 1;";
        String str4 = "select metadata_fingerprint from raw_events where app_id = ?";
        Cursor cursor = null;
        cursor = null;
        ?? r10 = 0;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseV1 = V1();
                ?? IsEmpty = TextUtils.isEmpty(str);
                try {
                    try {
                        if (IsEmpty != 0) {
                            String[] strArr5 = j2 != -1 ? new String[]{String.valueOf(j2), String.valueOf(j)} : new String[]{String.valueOf(j)};
                            str2 = j2 != -1 ? "rowid <= ? and " : "";
                            StringBuilder sb = new StringBuilder(str2.length() + 148);
                            sb.append("select app_id, metadata_fingerprint from raw_events where ");
                            sb.append(str2);
                            sb.append("app_id in (select app_id from apps where config_fetched_time >= ?) order by rowid limit 1;");
                            RawQuery = sQLiteDatabaseV1.rawQuery(sb.toString(), strArr5);
                            try {
                                if (RawQuery.moveToFirst()) {
                                    String string2 = RawQuery.getString(0);
                                    string = RawQuery.getString(1);
                                    RawQuery.close();
                                    r5 = string2;
                                    cursorQuery = sQLiteDatabaseV1.query("raw_events_metadata", new String[]{"metadata"}, "app_id = ? and metadata_fingerprint = ?", new String[]{r5, string}, null, null, "rowid", "2");
                                    if (cursorQuery.moveToFirst()) {
                                        try {
                                            qi8 qi8Var = (qi8) ((oi8) dh8.T1(qi8.T(), cursorQuery.getBlob(0))).d();
                                            if (cursorQuery.moveToNext()) {
                                                yg8 yg8Var = ni8Var.C;
                                                ni8.g(yg8Var);
                                                yg8Var.G.c(yg8.o1(r5), "Get multiple raw event metadata records, expected one. appId");
                                            }
                                            cursorQuery.close();
                                            gj1Var.y = qi8Var;
                                            if (ni8Var.A.q1(null, xf8.k1)) {
                                                jR1 = R1(-1L, "select (rowid - 1) as max_rowid from raw_events where app_id = ? and metadata_fingerprint != ? order by rowid limit 1;", new String[]{r5, string});
                                                if (j2 == -1) {
                                                    j4 = j2;
                                                    if (j4 == -1) {
                                                        if (j4 != -1) {
                                                            jR1 = j4;
                                                        }
                                                    } else if (j4 != -1) {
                                                        jR1 = j4;
                                                    }
                                                    strArr3 = new String[]{r5, string, String.valueOf(jR1)};
                                                    strArr4 = strArr3;
                                                    str3 = "app_id = ? and metadata_fingerprint = ? and rowid <= ?";
                                                } else if (jR1 != -1) {
                                                    j4 = -1;
                                                    if (j4 == -1 && jR1 != -1) {
                                                        jR1 = Math.min(j4, jR1);
                                                    } else if (j4 != -1) {
                                                        jR1 = j4;
                                                    }
                                                    strArr3 = new String[]{r5, string, String.valueOf(jR1)};
                                                    strArr4 = strArr3;
                                                    str3 = "app_id = ? and metadata_fingerprint = ? and rowid <= ?";
                                                } else {
                                                    strArr2 = new String[]{r5, string};
                                                    strArr4 = strArr2;
                                                    str3 = "app_id = ? and metadata_fingerprint = ?";
                                                }
                                            } else if (j2 != -1) {
                                                strArr3 = new String[]{r5, string, String.valueOf(j2)};
                                                strArr4 = strArr3;
                                                str3 = "app_id = ? and metadata_fingerprint = ? and rowid <= ?";
                                            } else {
                                                strArr2 = new String[]{r5, string};
                                                strArr4 = strArr2;
                                                str3 = "app_id = ? and metadata_fingerprint = ?";
                                            }
                                            cursorQuery2 = sQLiteDatabaseV1.query("raw_events", new String[]{"rowid", RazorpayModuleImpl.MAP_KEY_WALLET_NAME, "timestamp", "data"}, str3, strArr4, null, null, "rowid", null);
                                            try {
                                                if (cursorQuery2.moveToFirst()) {
                                                    while (true) {
                                                        j3 = cursorQuery2.getLong(0);
                                                        try {
                                                            yh8Var = (yh8) dh8.T1(zh8.y(), cursorQuery2.getBlob(3));
                                                            String string3 = cursorQuery2.getString(1);
                                                            yh8Var.b();
                                                            ((zh8) ((xl8) yh8Var).y).E(string3);
                                                            long j5 = cursorQuery2.getLong(2);
                                                            yh8Var.b();
                                                            ((zh8) ((xl8) yh8Var).y).F(j5);
                                                            if (!gj1Var.u(j3, (zh8) yh8Var.d())) {
                                                                r8 = cursorQuery2;
                                                                break;
                                                            } else if (!cursorQuery2.moveToNext()) {
                                                                r8 = cursorQuery2;
                                                                break;
                                                            }
                                                        } catch (IOException e2) {
                                                            yg8 yg8Var2 = ni8Var.C;
                                                            ni8.g(yg8Var2);
                                                            yg8Var2.D.d(yg8.o1(r5), e2, "Data loss. Failed to merge raw event. appId");
                                                        }
                                                    }
                                                } else {
                                                    yg8 yg8Var3 = ni8Var.C;
                                                    ni8.g(yg8Var3);
                                                    yg8Var3.G.c(yg8.o1(r5), "Raw event data disappeared while in transaction. appId");
                                                    r8 = cursorQuery2;
                                                }
                                            } catch (SQLiteException e3) {
                                                e = e3;
                                                r4 = r5;
                                                r7 = cursorQuery2;
                                                yg8 yg8Var4 = ni8Var.C;
                                                ni8.g(yg8Var4);
                                                yg8Var4.D.d(yg8.o1(r4), e, "Data loss. Error selecting raw event. appId");
                                                r8 = r7;
                                            }
                                            r3 = r8;
                                        } catch (IOException e4) {
                                            yg8 yg8Var5 = ni8Var.C;
                                            ni8.g(yg8Var5);
                                            yg8Var5.D.d(yg8.o1(r5), e4, "Data loss. Failed to merge raw event metadata. appId");
                                            r3 = cursorQuery;
                                        }
                                    } else {
                                        yg8 yg8Var6 = ni8Var.C;
                                        ni8.g(yg8Var6);
                                        yg8Var6.D.c(yg8.o1(r5), "Raw event metadata record is missing. appId");
                                        r3 = cursorQuery;
                                    }
                                } else {
                                    r3 = RawQuery;
                                }
                            } catch (SQLiteException e5) {
                                e = e5;
                                str4 = str;
                                r7 = RawQuery;
                                r4 = str4;
                                yg8 yg8Var7 = ni8Var.C;
                                ni8.g(yg8Var7);
                                yg8Var7.D.d(yg8.o1(r4), e, "Data loss. Error selecting raw event. appId");
                                r8 = r7;
                                r3 = r8;
                                if (r3 != 0) {
                                    r3.close();
                                }
                            }
                        } else {
                            try {
                                if (j2 != -1) {
                                    String str5 = str;
                                    strArr = new String[]{str5, String.valueOf(j2)};
                                    IsEmpty = str5;
                                } else {
                                    String str6 = str;
                                    strArr = new String[]{str6};
                                    IsEmpty = str6;
                                }
                                str2 = j2 != -1 ? " and rowid <= ?" : "";
                                StringBuilder sb2 = new StringBuilder(str2.length() + 84);
                                sb2.append("select metadata_fingerprint from raw_events where app_id = ?");
                                sb2.append(str2);
                                sb2.append(" order by rowid limit 1;");
                                Cursor cursorRawQuery = sQLiteDatabaseV1.rawQuery(sb2.toString(), strArr);
                                try {
                                    if (cursorRawQuery.moveToFirst()) {
                                        string = cursorRawQuery.getString(0);
                                        cursorRawQuery.close();
                                        r5 = IsEmpty;
                                        cursorQuery = sQLiteDatabaseV1.query("raw_events_metadata", new String[]{"metadata"}, "app_id = ? and metadata_fingerprint = ?", new String[]{r5, string}, null, null, "rowid", "2");
                                        if (cursorQuery.moveToFirst()) {
                                            yg8 yg8Var8 = ni8Var.C;
                                            ni8.g(yg8Var8);
                                            yg8Var8.D.c(yg8.o1(r5), "Raw event metadata record is missing. appId");
                                            r3 = cursorQuery;
                                        } else {
                                            try {
                                                qi8 qi8Var2 = (qi8) ((oi8) dh8.T1(qi8.T(), cursorQuery.getBlob(0))).d();
                                                if (cursorQuery.moveToNext()) {
                                                    yg8 yg8Var9 = ni8Var.C;
                                                    ni8.g(yg8Var9);
                                                    yg8Var9.G.c(yg8.o1(r5), "Get multiple raw event metadata records, expected one. appId");
                                                }
                                                cursorQuery.close();
                                                gj1Var.y = qi8Var2;
                                                if (ni8Var.A.q1(null, xf8.k1)) {
                                                    jR1 = R1(-1L, "select (rowid - 1) as max_rowid from raw_events where app_id = ? and metadata_fingerprint != ? order by rowid limit 1;", new String[]{r5, string});
                                                    if (j2 == -1) {
                                                        j4 = j2;
                                                        if (j4 == -1) {
                                                            if (j4 != -1) {
                                                                jR1 = j4;
                                                            }
                                                        } else if (j4 != -1) {
                                                            jR1 = j4;
                                                        }
                                                        strArr3 = new String[]{r5, string, String.valueOf(jR1)};
                                                        strArr4 = strArr3;
                                                        str3 = "app_id = ? and metadata_fingerprint = ? and rowid <= ?";
                                                    } else if (jR1 != -1) {
                                                        j4 = -1;
                                                        if (j4 == -1) {
                                                            if (j4 != -1) {
                                                                jR1 = j4;
                                                            }
                                                        } else if (j4 != -1) {
                                                            jR1 = j4;
                                                        }
                                                        strArr3 = new String[]{r5, string, String.valueOf(jR1)};
                                                        strArr4 = strArr3;
                                                        str3 = "app_id = ? and metadata_fingerprint = ? and rowid <= ?";
                                                    } else {
                                                        strArr2 = new String[]{r5, string};
                                                        strArr4 = strArr2;
                                                        str3 = "app_id = ? and metadata_fingerprint = ?";
                                                    }
                                                } else if (j2 != -1) {
                                                    strArr3 = new String[]{r5, string, String.valueOf(j2)};
                                                    strArr4 = strArr3;
                                                    str3 = "app_id = ? and metadata_fingerprint = ? and rowid <= ?";
                                                } else {
                                                    strArr2 = new String[]{r5, string};
                                                    strArr4 = strArr2;
                                                    str3 = "app_id = ? and metadata_fingerprint = ?";
                                                }
                                                cursorQuery2 = sQLiteDatabaseV1.query("raw_events", new String[]{"rowid", RazorpayModuleImpl.MAP_KEY_WALLET_NAME, "timestamp", "data"}, str3, strArr4, null, null, "rowid", null);
                                                try {
                                                    if (cursorQuery2.moveToFirst()) {
                                                        while (true) {
                                                            j3 = cursorQuery2.getLong(0);
                                                            try {
                                                                yh8Var = (yh8) dh8.T1(zh8.y(), cursorQuery2.getBlob(3));
                                                                String string4 = cursorQuery2.getString(1);
                                                                yh8Var.b();
                                                                ((zh8) ((xl8) yh8Var).y).E(string4);
                                                                long j6 = cursorQuery2.getLong(2);
                                                                yh8Var.b();
                                                                ((zh8) ((xl8) yh8Var).y).F(j6);
                                                                if (!gj1Var.u(j3, (zh8) yh8Var.d())) {
                                                                    r8 = cursorQuery2;
                                                                    break;
                                                                } else if (!cursorQuery2.moveToNext()) {
                                                                    r8 = cursorQuery2;
                                                                    break;
                                                                }
                                                            } catch (IOException e6) {
                                                                yg8 yg8Var10 = ni8Var.C;
                                                                ni8.g(yg8Var10);
                                                                yg8Var10.D.d(yg8.o1(r5), e6, "Data loss. Failed to merge raw event. appId");
                                                            }
                                                        }
                                                    } else {
                                                        yg8 yg8Var11 = ni8Var.C;
                                                        ni8.g(yg8Var11);
                                                        yg8Var11.G.c(yg8.o1(r5), "Raw event data disappeared while in transaction. appId");
                                                        r8 = cursorQuery2;
                                                    }
                                                } catch (SQLiteException e7) {
                                                    e = e7;
                                                    r4 = r5;
                                                    r7 = cursorQuery2;
                                                    yg8 yg8Var12 = ni8Var.C;
                                                    ni8.g(yg8Var12);
                                                    yg8Var12.D.d(yg8.o1(r4), e, "Data loss. Error selecting raw event. appId");
                                                    r8 = r7;
                                                }
                                                r3 = r8;
                                            } catch (IOException e8) {
                                                yg8 yg8Var13 = ni8Var.C;
                                                ni8.g(yg8Var13);
                                                yg8Var13.D.d(yg8.o1(r5), e8, "Data loss. Failed to merge raw event metadata. appId");
                                                r3 = cursorQuery;
                                            }
                                        }
                                    } else {
                                        r3 = cursorRawQuery;
                                    }
                                } catch (SQLiteException e9) {
                                    e = e9;
                                    cursor = cursorRawQuery;
                                    r9 = IsEmpty;
                                    r4 = r9;
                                    r7 = cursor;
                                    yg8 yg8Var14 = ni8Var.C;
                                    ni8.g(yg8Var14);
                                    yg8Var14.D.d(yg8.o1(r4), e, "Data loss. Error selecting raw event. appId");
                                    r8 = r7;
                                    r3 = r8;
                                    if (r3 != 0) {
                                        r3.close();
                                    }
                                }
                            } catch (SQLiteException e10) {
                                e = e10;
                                r9 = IsEmpty;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        r10 = " order by rowid limit 1;";
                        if (r10 != 0) {
                            r10.close();
                        }
                        throw th;
                    }
                } catch (SQLiteException e11) {
                    e = e11;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (SQLiteException e12) {
            e = e12;
            r9 = str;
        }
        if (r3 != 0) {
            r3.close();
        }
    }

    public final long Q1(String str, String[] strArr) {
        Cursor cursor = null;
        try {
            try {
                Cursor cursorRawQuery = V1().rawQuery(str, strArr);
                if (!cursorRawQuery.moveToFirst()) {
                    throw new SQLiteException("Database returned empty set");
                }
                long j = cursorRawQuery.getLong(0);
                cursorRawQuery.close();
                return j;
            } catch (SQLiteException e) {
                yg8 yg8Var = ((ni8) ((ko8) this).y).C;
                ni8.g(yg8Var);
                yg8Var.D.d(str, e, "Database error");
                throw e;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    public final long R1(long j, String str, String[] strArr) {
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = V1().rawQuery(str, strArr);
                if (cursorRawQuery.moveToFirst()) {
                    j = cursorRawQuery.getLong(0);
                }
                cursorRawQuery.close();
                return j;
            } catch (SQLiteException e) {
                yg8 yg8Var = ((ni8) ((ko8) this).y).C;
                ni8.g(yg8Var);
                yg8Var.D.d(str, e, "Database error");
                throw e;
            }
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
    }

    public final void S1() {
        h1();
        V1().beginTransaction();
    }

    public final void T1() {
        h1();
        V1().setTransactionSuccessful();
    }

    public final void U1() {
        h1();
        V1().endTransaction();
    }

    public final SQLiteDatabase V1() {
        f1();
        try {
            return this.B.getWritableDatabase();
        } catch (SQLiteException e) {
            yg8 yg8Var = ((ni8) ((ko8) this).y).C;
            ni8.g(yg8Var);
            yg8Var.G.c(e, "Error opening database");
            throw e;
        }
    }

    public final void W1(String str) {
        rc8 rc8VarE1;
        G1("events_snapshot", str);
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = V1().query("events", (String[]) Collections.singletonList(RazorpayModuleImpl.MAP_KEY_WALLET_NAME).toArray(new String[0]), "app_id=?", new String[]{str}, null, null, null);
                if (cursorQuery.moveToFirst()) {
                    do {
                        String string = cursorQuery.getString(0);
                        if (string != null && (rc8VarE1 = E1("events", str, string)) != null) {
                            F1("events_snapshot", rc8VarE1);
                        }
                    } while (cursorQuery.moveToNext());
                }
            } catch (SQLiteException e) {
                yg8 yg8Var = ((ni8) ((ko8) this).y).C;
                ni8.g(yg8Var);
                yg8Var.D.d(yg8.o1(str), e, "Error creating snapshot. appId");
            }
        } finally {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00cb */
    /* JADX WARN: Code duplicated, block: B:55:0x00d7 */
    /* JADX WARN: Code duplicated, block: B:56:0x00d9 */
    /* JADX WARN: Code duplicated, block: B:7:0x0054 */
    /* JADX WARN: Code duplicated, block: B:9:0x005b */
    public final void X1(String str) throws Throwable {
        Throwable th;
        boolean z;
        SQLiteException e;
        rc8 rc8VarE1;
        ArrayList arrayList = new ArrayList(Arrays.asList(RazorpayModuleImpl.MAP_KEY_WALLET_NAME, "lifetime_count"));
        rc8 rc8VarE2 = E1("events", str, "_f");
        rc8 rc8VarE3 = E1("events", str, "_v");
        G1("events", str);
        Cursor cursorQuery = null;
        boolean z2 = false;
        try {
            cursorQuery = V1().query("events_snapshot", (String[]) arrayList.toArray(new String[0]), "app_id=?", new String[]{str}, null, null, null);
            if (cursorQuery.moveToFirst()) {
                boolean z3 = false;
                z = false;
                do {
                    try {
                        String string = cursorQuery.getString(0);
                        if (cursorQuery.getLong(1) >= 1) {
                            if ("_f".equals(string)) {
                                z3 = true;
                            } else if ("_v".equals(string)) {
                                z = true;
                            }
                        }
                        if (string != null && (rc8VarE1 = E1("events_snapshot", str, string)) != null) {
                            F1("events", rc8VarE1);
                        }
                    } catch (SQLiteException e2) {
                        e = e2;
                        z2 = z3;
                        try {
                            yg8 yg8Var = ((ni8) ((ko8) this).y).C;
                            ni8.g(yg8Var);
                            yg8Var.D.d(yg8.o1(str), e, "Error querying snapshot. appId");
                            z3 = z2;
                        } catch (Throwable th2) {
                            th = th2;
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                            if (z2 && rc8VarE2 != null) {
                                F1("events", rc8VarE2);
                            } else if (!z && rc8VarE3 != null) {
                                F1("events", rc8VarE3);
                            }
                            G1("events_snapshot", str);
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        z2 = z3;
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        if (z2) {
                            if (!z) {
                                F1("events", rc8VarE3);
                            }
                        } else if (!z) {
                            F1("events", rc8VarE3);
                        }
                        G1("events_snapshot", str);
                        throw th;
                    }
                } while (cursorQuery.moveToNext());
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                if (!z3 && rc8VarE2 != null) {
                    F1("events", rc8VarE2);
                } else if (!z && rc8VarE3 != null) {
                    F1("events", rc8VarE3);
                }
            } else {
                cursorQuery.close();
                if (rc8VarE2 != null) {
                    F1("events", rc8VarE2);
                } else if (rc8VarE3 != null) {
                    F1("events", rc8VarE3);
                }
            }
        } catch (SQLiteException e3) {
            e = e3;
            z = false;
        } catch (Throwable th4) {
            th = th4;
            z = false;
        }
        G1("events_snapshot", str);
    }

    public final void Y1(String str, String str2) {
        lq7.i(str);
        lq7.i(str2);
        f1();
        h1();
        try {
            V1().delete("user_attributes", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e) {
            ni8 ni8Var = (ni8) ((ko8) this).y;
            yg8 yg8Var = ni8Var.C;
            ni8.g(yg8Var);
            yg8Var.D.e(yg8.o1(str), ni8Var.G.c(str2), e, "Error deleting user property. appId");
        }
    }

    public final boolean Z1(mp8 mp8Var) {
        ni8 ni8Var = (ni8) ((ko8) this).y;
        String str = mp8Var.b;
        f1();
        h1();
        String str2 = mp8Var.a;
        String str3 = mp8Var.c;
        if (a2(str2, str3) == null) {
            if (qp8.e2(str3)) {
                if (Q1("select count(1) from user_attributes where app_id=? and name not like '!_%' escape '!'", new String[]{str2}) >= Math.max(Math.min(ni8Var.A.o1(str2, xf8.V), 100), 25)) {
                    return false;
                }
            } else if (!"_npa".equals(str3)) {
                long jQ1 = Q1("select count(1) from user_attributes where app_id=? and origin=? AND name like '!_%' escape '!'", new String[]{str2, str});
                ni8Var.getClass();
                if (jQ1 >= 25) {
                    return false;
                }
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str2);
        contentValues.put("origin", str);
        contentValues.put(RazorpayModuleImpl.MAP_KEY_WALLET_NAME, str3);
        contentValues.put("set_timestamp", Long.valueOf(mp8Var.d));
        P1(contentValues, mp8Var.e);
        try {
            if (V1().insertWithOnConflict("user_attributes", null, contentValues, 5) != -1) {
                return true;
            }
            yg8 yg8Var = ni8Var.C;
            ni8.g(yg8Var);
            yg8Var.D.c(yg8.o1(str2), "Failed to insert/update user property (got -1). appId");
            return true;
        } catch (SQLiteException e) {
            yg8 yg8Var2 = ni8Var.C;
            ni8.g(yg8Var2);
            yg8Var2.D.d(yg8.o1(str2), e, "Error storing user property. appId");
            return true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x009d */
    /* JADX WARN: Code duplicated, block: B:43:? */
    public final mp8 a2(String str, String str2) throws Throwable {
        Throwable th;
        String str3;
        String str4;
        SQLiteException sQLiteException;
        Cursor cursorQuery;
        SQLiteException e;
        ni8 ni8Var = (ni8) ((ko8) this).y;
        lq7.i(str);
        lq7.i(str2);
        f1();
        h1();
        Cursor cursor = null;
        try {
            try {
                cursorQuery = V1().query("user_attributes", new String[]{"set_timestamp", "value", "origin"}, "app_id=? and name=?", new String[]{str, str2}, null, null, null);
                try {
                    if (cursorQuery.moveToFirst()) {
                        long j = cursorQuery.getLong(0);
                        Object objT1 = t1(cursorQuery, 1);
                        if (objT1 != null) {
                            str3 = str;
                            str4 = str2;
                            try {
                                mp8 mp8Var = new mp8(str3, cursorQuery.getString(2), str4, j, objT1);
                                if (cursorQuery.moveToNext()) {
                                    yg8 yg8Var = ni8Var.C;
                                    ni8.g(yg8Var);
                                    yg8Var.D.c(yg8.o1(str3), "Got multiple records for user property, expected one. appId");
                                }
                                cursorQuery.close();
                                return mp8Var;
                            } catch (SQLiteException e2) {
                                e = e2;
                            }
                        }
                        sQLiteException = e;
                        yg8 yg8Var2 = ni8Var.C;
                        ni8.g(yg8Var2);
                        yg8Var2.D.e(yg8.o1(str3), ni8Var.G.c(str4), sQLiteException, "Error querying user property. appId");
                    }
                } catch (SQLiteException e3) {
                    e = e3;
                    str3 = str;
                    str4 = str2;
                }
            } catch (Throwable th2) {
                th = th2;
                cursor = cursorQuery;
                if (cursor != null) {
                    throw th;
                }
                cursor.close();
                throw th;
            }
        } catch (SQLiteException e4) {
            str3 = str;
            str4 = str2;
            sQLiteException = e4;
            cursorQuery = null;
        } catch (Throwable th3) {
            th = th3;
            if (cursor != null) {
                throw th;
            }
            cursor.close();
            throw th;
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00a0 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r13v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v9 */
    public final List b2(String str) {
        SQLiteException e;
        ?? r4;
        SQLiteException sQLiteException;
        ?? r5;
        ni8 ni8Var = (ni8) ((ko8) this).y;
        lq7.i(str);
        f1();
        h1();
        ?? arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseV1 = V1();
                String[] strArr = {RazorpayModuleImpl.MAP_KEY_WALLET_NAME, "origin", "set_timestamp", "value"};
                ni8Var.getClass();
                cursorQuery = sQLiteDatabaseV1.query("user_attributes", strArr, "app_id=?", new String[]{str}, null, null, "rowid", "1000");
                r4 = strArr;
                str = str;
                if (cursorQuery.moveToFirst()) {
                    while (true) {
                        String string = cursorQuery.getString(0);
                        String string2 = cursorQuery.getString(1);
                        if (string2 == null) {
                            string2 = "";
                        }
                        String str2 = string2;
                        long j = cursorQuery.getLong(2);
                        Object objT1 = t1(cursorQuery, 3);
                        try {
                            if (objT1 == null) {
                                try {
                                    yg8 yg8Var = ni8Var.C;
                                    ni8.g(yg8Var);
                                    yg8Var.D.c(yg8.o1(str), "Read invalid user property value, ignoring it. appId");
                                    r4 = str;
                                } catch (SQLiteException e2) {
                                    sQLiteException = e2;
                                    r5 = str;
                                    yg8 yg8Var2 = ni8Var.C;
                                    ni8.g(yg8Var2);
                                    yg8Var2.D.d(yg8.o1(r5), sQLiteException, "Error querying user properties. appId");
                                    arrayList = Collections.EMPTY_LIST;
                                }
                            } else {
                                ?? r6 = str;
                                arrayList.add(new mp8(r6, str2, string, j, objT1));
                                r4 = r6;
                            }
                            if (!cursorQuery.moveToNext()) {
                                break;
                            }
                            str = r4;
                            r4 = r4;
                        } catch (SQLiteException e3) {
                            e = e3;
                            sQLiteException = e;
                            r5 = r4;
                            yg8 yg8Var3 = ni8Var.C;
                            ni8.g(yg8Var3);
                            yg8Var3.D.d(yg8.o1(r5), sQLiteException, "Error querying user properties. appId");
                            arrayList = Collections.EMPTY_LIST;
                            return arrayList;
                        }
                    }
                }
            } finally {
                if (0 != 0) {
                    cursorQuery.close();
                }
            }
        } catch (SQLiteException e4) {
            e = e4;
            r4 = str;
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x012e */
    /* JADX WARN: Code duplicated, block: B:53:0x0135 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.List] */
    public final List c2(String str, String str2, String str3) throws Throwable {
        Throwable th;
        Cursor cursor;
        SQLiteException e;
        String str4;
        Cursor cursorQuery;
        String str5;
        ni8 ni8Var = (ni8) ((ko8) this).y;
        lq7.i(str);
        f1();
        h1();
        ?? arrayList = new ArrayList();
        try {
            ArrayList arrayList2 = new ArrayList(3);
            String str6 = str;
            arrayList2.add(str6);
            StringBuilder sb = new StringBuilder("app_id=?");
            if (!TextUtils.isEmpty(str2)) {
                arrayList2.add(str2);
                sb.append(" and origin=?");
            }
            if (!TextUtils.isEmpty(str3)) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(str3).length() + 1);
                sb2.append(str3);
                sb2.append("*");
                arrayList2.add(sb2.toString());
                sb.append(" and name glob ?");
            }
            String[] strArr = (String[]) arrayList2.toArray(new String[arrayList2.size()]);
            SQLiteDatabase sQLiteDatabaseV1 = V1();
            String[] strArr2 = {RazorpayModuleImpl.MAP_KEY_WALLET_NAME, "set_timestamp", "value", "origin"};
            String string = sb.toString();
            ni8Var.getClass();
            yg8 yg8Var = ni8Var.C;
            cursorQuery = sQLiteDatabaseV1.query("user_attributes", strArr2, string, strArr, null, null, "rowid", "1001");
            try {
                try {
                    if (cursorQuery.moveToFirst()) {
                        str4 = str2;
                        while (true) {
                            try {
                                if (arrayList.size() >= 1000) {
                                    ni8.g(yg8Var);
                                    yg8Var.D.c(1000, "Read more than the max allowed user properties, ignoring excess");
                                    break;
                                }
                                String string2 = cursorQuery.getString(0);
                                long j = cursorQuery.getLong(1);
                                Object objT1 = t1(cursorQuery, 2);
                                String string3 = cursorQuery.getString(3);
                                try {
                                    try {
                                        if (objT1 == null) {
                                            ni8.g(yg8Var);
                                            yg8Var.D.e(yg8.o1(str6), string3, str3, "(2)Read invalid user property value, ignoring it");
                                            str5 = string3;
                                        } else {
                                            str5 = string3;
                                            arrayList.add(new mp8(str, str5, string2, j, objT1));
                                        }
                                        if (!cursorQuery.moveToNext()) {
                                            break;
                                        }
                                        str6 = str;
                                        str4 = str5;
                                    } catch (SQLiteException e2) {
                                        e = e2;
                                        cursor = cursorQuery;
                                        str4 = str5;
                                        try {
                                            yg8 yg8Var2 = ni8Var.C;
                                            ni8.g(yg8Var2);
                                            yg8Var2.D.e(yg8.o1(str), str4, e, "(2)Error querying user properties");
                                            arrayList = Collections.EMPTY_LIST;
                                            cursorQuery = cursor;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            if (cursor != null) {
                                                cursor.close();
                                            }
                                            throw th;
                                        }
                                    }
                                } catch (SQLiteException e3) {
                                    e = e3;
                                    str5 = string3;
                                    cursor = cursorQuery;
                                    str4 = str5;
                                    try {
                                        yg8 yg8Var3 = ni8Var.C;
                                        ni8.g(yg8Var3);
                                        yg8Var3.D.e(yg8.o1(str), str4, e, "(2)Error querying user properties");
                                        arrayList = Collections.EMPTY_LIST;
                                        cursorQuery = cursor;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        if (cursor != null) {
                                            cursor.close();
                                        }
                                        throw th;
                                    }
                                }
                            } catch (SQLiteException e4) {
                                e = e4;
                                cursor = cursorQuery;
                                try {
                                    yg8 yg8Var4 = ni8Var.C;
                                    ni8.g(yg8Var4);
                                    yg8Var4.D.e(yg8.o1(str), str4, e, "(2)Error querying user properties");
                                    arrayList = Collections.EMPTY_LIST;
                                    cursorQuery = cursor;
                                    if (cursorQuery != null) {
                                        cursorQuery.close();
                                    }
                                    return arrayList;
                                } catch (Throwable th4) {
                                    th = th4;
                                    if (cursor != null) {
                                        cursor.close();
                                    }
                                    throw th;
                                }
                            }
                        }
                    }
                } catch (Throwable th5) {
                    th = th5;
                    cursor = cursorQuery;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            } catch (SQLiteException e5) {
                e = e5;
                str4 = str2;
            }
        } catch (SQLiteException e6) {
            e = e6;
            str4 = str2;
            cursor = null;
        } catch (Throwable th6) {
            th = th6;
            cursor = null;
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return arrayList;
    }

    public final boolean d2(hb8 hb8Var) {
        ni8 ni8Var = (ni8) ((ko8) this).y;
        f1();
        h1();
        String str = hb8Var.x;
        lq7.l(str);
        if (a2(str, hb8Var.z.y) == null) {
            long jQ1 = Q1("SELECT COUNT(1) FROM conditional_properties WHERE app_id=?", new String[]{str});
            ni8Var.getClass();
            if (jQ1 >= 1000) {
                return false;
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("origin", hb8Var.y);
        contentValues.put(RazorpayModuleImpl.MAP_KEY_WALLET_NAME, hb8Var.z.y);
        Object objB = hb8Var.z.b();
        lq7.l(objB);
        P1(contentValues, objB);
        contentValues.put("active", Boolean.valueOf(hb8Var.B));
        contentValues.put("trigger_event_name", hb8Var.C);
        contentValues.put("trigger_timeout", Long.valueOf(hb8Var.E));
        uc8 uc8Var = hb8Var.D;
        qp8 qp8Var = ni8Var.F;
        yg8 yg8Var = ni8Var.C;
        ni8.e(qp8Var);
        contentValues.put("timed_out_event", qp8.K1(uc8Var));
        contentValues.put("creation_timestamp", Long.valueOf(hb8Var.A));
        ni8.e(qp8Var);
        contentValues.put("triggered_event", qp8.K1(hb8Var.F));
        contentValues.put("triggered_timestamp", Long.valueOf(hb8Var.z.z));
        contentValues.put("time_to_live", Long.valueOf(hb8Var.G));
        contentValues.put("expired_event", qp8.K1(hb8Var.H));
        try {
            if (V1().insertWithOnConflict("conditional_properties", null, contentValues, 5) != -1) {
                return true;
            }
            ni8.g(yg8Var);
            yg8Var.D.c(yg8.o1(str), "Failed to insert/update conditional user property (got -1)");
            return true;
        } catch (SQLiteException e) {
            ni8.g(yg8Var);
            yg8Var.D.d(yg8.o1(str), e, "Error storing conditional user property");
            return true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0110 */
    /* JADX WARN: Code duplicated, block: B:39:0x0116 */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x00f0: MOVE (r7 I:??[OBJECT, ARRAY]) = (r8 I:??[OBJECT, ARRAY]) (LINE:241), block:B:29:0x00f0 */
    public final hb8 e2(String str, String str2) throws Throwable {
        Throwable th;
        SQLiteException e;
        String str3;
        Cursor cursorQuery;
        Cursor cursor;
        ni8 ni8Var = (ni8) ((ko8) this).y;
        lq7.i(str);
        lq7.i(str2);
        f1();
        h1();
        Cursor cursor2 = null;
        try {
            try {
                cursorQuery = V1().query("conditional_properties", new String[]{"origin", "value", "active", "trigger_event_name", "trigger_timeout", "timed_out_event", "creation_timestamp", "triggered_event", "triggered_timestamp", "time_to_live", "expired_event"}, "app_id=? and name=?", new String[]{str, str2}, null, null, null);
                try {
                    if (!cursorQuery.moveToFirst()) {
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        return null;
                    }
                    String string = cursorQuery.getString(0);
                    if (string == null) {
                        string = "";
                    }
                    String str4 = string;
                    Object objT1 = t1(cursorQuery, 1);
                    boolean z = cursorQuery.getInt(2) != 0;
                    String string2 = cursorQuery.getString(3);
                    long j = cursorQuery.getLong(4);
                    dh8 dh8Var = ((eo8) this).z.D;
                    fp8.R(dh8Var);
                    byte[] blob = cursorQuery.getBlob(5);
                    Parcelable.Creator creator = uc8.CREATOR;
                    uc8 uc8Var = (uc8) dh8Var.L1(creator, blob);
                    long j2 = cursorQuery.getLong(6);
                    fp8.R(dh8Var);
                    uc8 uc8Var2 = (uc8) dh8Var.L1(creator, cursorQuery.getBlob(7));
                    long j3 = cursorQuery.getLong(8);
                    long j4 = cursorQuery.getLong(9);
                    fp8.R(dh8Var);
                    str3 = str2;
                    try {
                        hb8 hb8Var = new hb8(str, str4, new kp8(j3, objT1, str3, str4), j2, z, string2, uc8Var, j, uc8Var2, j4, (uc8) dh8Var.L1(creator, cursorQuery.getBlob(10)));
                        if (cursorQuery.moveToNext()) {
                            yg8 yg8Var = ni8Var.C;
                            ni8.g(yg8Var);
                            yg8Var.D.d(yg8.o1(str), ni8Var.G.c(str3), "Got multiple records for conditional property, expected one");
                        }
                        cursorQuery.close();
                        return hb8Var;
                    } catch (SQLiteException e2) {
                        e = e2;
                    }
                } catch (SQLiteException e3) {
                    e = e3;
                    str3 = str2;
                }
            } catch (Throwable th2) {
                th = th2;
                cursor2 = cursor;
                if (cursor2 != null) {
                    cursor2.close();
                }
                throw th;
            }
        } catch (SQLiteException e4) {
            e = e4;
            str3 = str2;
            cursorQuery = null;
        } catch (Throwable th3) {
            th = th3;
            if (cursor2 != null) {
                cursor2.close();
            }
            throw th;
        }
        yg8 yg8Var2 = ni8Var.C;
        ni8.g(yg8Var2);
        yg8Var2.D.e(yg8.o1(str), ni8Var.G.c(str3), e, "Error querying conditional property");
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return null;
    }

    public final void f2(String str, String str2) {
        lq7.i(str);
        lq7.i(str2);
        f1();
        h1();
        try {
            V1().delete("conditional_properties", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e) {
            ni8 ni8Var = (ni8) ((ko8) this).y;
            yg8 yg8Var = ni8Var.C;
            ni8.g(yg8Var);
            yg8Var.D.e(yg8.o1(str), ni8Var.G.c(str2), e, "Error deleting conditional property");
        }
    }

    public final List g2(String str, String str2, String str3) {
        lq7.i(str);
        f1();
        h1();
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(str);
        StringBuilder sb = new StringBuilder("app_id=?");
        if (!TextUtils.isEmpty(str2)) {
            arrayList.add(str2);
            sb.append(" and origin=?");
        }
        if (!TextUtils.isEmpty(str3)) {
            arrayList.add(String.valueOf(str3).concat("*"));
            sb.append(" and name glob ?");
        }
        return h2(sb.toString(), (String[]) arrayList.toArray(new String[arrayList.size()]));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.List] */
    public final List h2(String str, String[] strArr) {
        ni8 ni8Var = (ni8) ((ko8) this).y;
        f1();
        h1();
        ?? arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseV1 = V1();
                String[] strArr2 = {"app_id", "origin", RazorpayModuleImpl.MAP_KEY_WALLET_NAME, "value", "active", "trigger_event_name", "trigger_timeout", "timed_out_event", "creation_timestamp", "triggered_event", "triggered_timestamp", "time_to_live", "expired_event"};
                ni8Var.getClass();
                cursorQuery = sQLiteDatabaseV1.query("conditional_properties", strArr2, str, strArr, null, null, "rowid", "1001");
                if (cursorQuery.moveToFirst()) {
                    do {
                        if (arrayList.size() >= 1000) {
                            yg8 yg8Var = ni8Var.C;
                            ni8.g(yg8Var);
                            yg8Var.D.c(1000, "Read more than the max allowed conditional properties, ignoring extra");
                            break;
                        }
                        String string = cursorQuery.getString(0);
                        String string2 = cursorQuery.getString(1);
                        String string3 = cursorQuery.getString(2);
                        Object objT1 = t1(cursorQuery, 3);
                        boolean z = cursorQuery.getInt(4) != 0;
                        String string4 = cursorQuery.getString(5);
                        long j = cursorQuery.getLong(6);
                        dh8 dh8Var = ((eo8) this).z.D;
                        fp8.R(dh8Var);
                        byte[] blob = cursorQuery.getBlob(7);
                        Parcelable.Creator creator = uc8.CREATOR;
                        uc8 uc8Var = (uc8) dh8Var.L1(creator, blob);
                        long j2 = cursorQuery.getLong(8);
                        fp8.R(dh8Var);
                        uc8 uc8Var2 = (uc8) dh8Var.L1(creator, cursorQuery.getBlob(9));
                        long j3 = cursorQuery.getLong(10);
                        long j4 = cursorQuery.getLong(11);
                        fp8.R(dh8Var);
                        arrayList.add(new hb8(string, string2, new kp8(j3, objT1, string3, string2), j2, z, string4, uc8Var, j, uc8Var2, j4, (uc8) dh8Var.L1(creator, cursorQuery.getBlob(12))));
                    } while (cursorQuery.moveToNext());
                }
            } catch (SQLiteException e) {
                yg8 yg8Var2 = ni8Var.C;
                ni8.g(yg8Var2);
                yg8Var2.D.c(e, "Error querying conditional user property value");
                arrayList = Collections.EMPTY_LIST;
            }
            return arrayList;
        } finally {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:126:0x03ec */
    public final fh8 i2(String str) throws Throwable {
        Throwable th;
        SQLiteException e;
        Cursor cursorQuery;
        Boolean boolValueOf;
        String string;
        ni8 ni8Var = (ni8) ((ko8) this).y;
        lq7.i(str);
        f1();
        h1();
        Cursor cursor = null;
        try {
            try {
                cursorQuery = V1().query("apps", new String[]{"app_instance_id", "gmp_app_id", "resettable_device_id_hash", "last_bundle_index", "last_bundle_start_timestamp", "last_bundle_end_timestamp", "app_version", "app_store", "gmp_version", "dev_cert_hash", "measurement_enabled", "day", "daily_public_events_count", "daily_events_count", "daily_conversions_count", "config_fetched_time", "failed_config_fetch_time", "app_version_int", "firebase_instance_id", "daily_error_events_count", "daily_realtime_events_count", "health_monitor_sample", "android_id", "adid_reporting_enabled", "admob_app_id", "dynamite_version", "safelisted_events", "ga_app_id", "session_stitching_token", "sgtm_upload_enabled", "target_os_version", "session_stitching_token_hash", "ad_services_version", "unmatched_first_open_without_ad_id", "npa_metadata_value", "attribution_eligibility_status", "sgtm_preview_key", "dma_consent_state", "daily_realtime_dcu_count", "bundle_delivery_index", "serialized_npa_metadata", "unmatched_pfo", "unmatched_uwa", "ad_campaign_info", "client_upload_eligibility"}, "app_id=?", new String[]{str}, null, null, null);
                try {
                    if (cursorQuery.moveToFirst()) {
                        fp8 fp8Var = ((eo8) this).z;
                        fh8 fh8Var = new fh8(fp8Var.I, str);
                        ni8 ni8Var2 = fh8Var.a;
                        uj8 uj8VarA = fp8Var.a(str);
                        sj8 sj8Var = sj8.z;
                        if (uj8VarA.i(sj8Var)) {
                            fh8Var.F(cursorQuery.getString(0));
                        }
                        boolean z = true;
                        fh8Var.H(cursorQuery.getString(1));
                        if (fp8Var.a(str).i(sj8.y)) {
                            fh8Var.I(cursorQuery.getString(2));
                        }
                        fh8Var.e(cursorQuery.getLong(3));
                        fh8Var.L(cursorQuery.getLong(4));
                        fh8Var.M(cursorQuery.getLong(5));
                        fh8Var.O(cursorQuery.getString(6));
                        fh8Var.R(cursorQuery.getString(7));
                        fh8Var.S(cursorQuery.getLong(8));
                        fh8Var.a(cursorQuery.getLong(9));
                        fh8Var.d(cursorQuery.isNull(10) || cursorQuery.getInt(10) != 0);
                        fh8Var.i(cursorQuery.getLong(11));
                        fh8Var.j(cursorQuery.getLong(12));
                        fh8Var.k(cursorQuery.getLong(13));
                        fh8Var.l(cursorQuery.getLong(14));
                        fh8Var.f(cursorQuery.getLong(15));
                        fh8Var.g(cursorQuery.getLong(16));
                        fh8Var.Q(cursorQuery.isNull(17) ? -2147483648L : cursorQuery.getInt(17));
                        fh8Var.K(cursorQuery.getString(18));
                        fh8Var.n(cursorQuery.getLong(19));
                        fh8Var.m(cursorQuery.getLong(20));
                        fh8Var.v(cursorQuery.getString(21));
                        boolean z2 = cursorQuery.isNull(23) || cursorQuery.getInt(23) != 0;
                        ii8 ii8Var = ni8Var2.D;
                        ni8.g(ii8Var);
                        ii8Var.f1();
                        fh8Var.Q |= fh8Var.p != z2;
                        fh8Var.p = z2;
                        fh8Var.c(cursorQuery.isNull(25) ? 0L : cursorQuery.getLong(25));
                        if (!cursorQuery.isNull(26)) {
                            fh8Var.x(Arrays.asList(cursorQuery.getString(26).split(",", -1)));
                        }
                        if (fp8Var.a(str).i(sj8Var)) {
                            String string2 = cursorQuery.getString(28);
                            ii8 ii8Var2 = ni8Var2.D;
                            ni8.g(ii8Var2);
                            ii8Var2.f1();
                            fh8Var.Q |= !Objects.equals(fh8Var.t, string2);
                            fh8Var.t = string2;
                        }
                        boolean z3 = (cursorQuery.isNull(29) || cursorQuery.getInt(29) == 0) ? false : true;
                        ii8 ii8Var3 = ni8Var2.D;
                        ni8.g(ii8Var3);
                        ii8Var3.f1();
                        fh8Var.Q |= fh8Var.u != z3;
                        fh8Var.u = z3;
                        fh8Var.r(cursorQuery.getLong(39));
                        String string3 = cursorQuery.getString(36);
                        ii8 ii8Var4 = ni8Var2.D;
                        ni8.g(ii8Var4);
                        ii8Var4.f1();
                        fh8Var.Q |= fh8Var.C != string3;
                        fh8Var.C = string3;
                        fh8Var.z(cursorQuery.getLong(30));
                        fh8Var.A(cursorQuery.getLong(31));
                        mq8.a();
                        if (ni8Var.A.q1(str, xf8.P0)) {
                            int i = cursorQuery.getInt(32);
                            ii8 ii8Var5 = ni8Var2.D;
                            ni8.g(ii8Var5);
                            ii8Var5.f1();
                            fh8Var.Q |= fh8Var.x != i;
                            fh8Var.x = i;
                            fh8Var.B(cursorQuery.getLong(35));
                        }
                        boolean z4 = (cursorQuery.isNull(33) || cursorQuery.getInt(33) == 0) ? false : true;
                        ii8 ii8Var6 = ni8Var2.D;
                        ni8.g(ii8Var6);
                        ii8Var6.f1();
                        fh8Var.Q |= fh8Var.y != z4;
                        fh8Var.y = z4;
                        if (cursorQuery.isNull(34)) {
                            boolValueOf = null;
                        } else {
                            boolValueOf = Boolean.valueOf(cursorQuery.getInt(34) != 0);
                        }
                        ii8 ii8Var7 = ni8Var2.D;
                        ni8.g(ii8Var7);
                        ii8Var7.f1();
                        fh8Var.Q |= !Objects.equals(fh8Var.q, boolValueOf);
                        fh8Var.q = boolValueOf;
                        fh8Var.p(cursorQuery.getInt(37));
                        fh8Var.q(cursorQuery.getInt(38));
                        if (cursorQuery.isNull(40)) {
                            string = "";
                        } else {
                            string = cursorQuery.getString(40);
                            lq7.l(string);
                        }
                        ii8 ii8Var8 = ni8Var2.D;
                        ni8.g(ii8Var8);
                        ii8Var8.f1();
                        fh8Var.Q |= fh8Var.G != string;
                        fh8Var.G = string;
                        if (!cursorQuery.isNull(41)) {
                            Long lValueOf = Long.valueOf(cursorQuery.getLong(41));
                            ii8 ii8Var9 = ni8Var2.D;
                            ni8.g(ii8Var9);
                            ii8Var9.f1();
                            fh8Var.Q |= !Objects.equals(fh8Var.z, lValueOf);
                            fh8Var.z = lValueOf;
                        }
                        if (!cursorQuery.isNull(42)) {
                            Long lValueOf2 = Long.valueOf(cursorQuery.getLong(42));
                            ii8 ii8Var10 = ni8Var2.D;
                            ni8.g(ii8Var10);
                            ii8Var10.f1();
                            fh8Var.Q |= !Objects.equals(fh8Var.A, lValueOf2);
                            fh8Var.A = lValueOf2;
                        }
                        byte[] blob = cursorQuery.getBlob(43);
                        ii8 ii8Var11 = ni8Var2.D;
                        ni8.g(ii8Var11);
                        ii8Var11.f1();
                        fh8Var.Q |= fh8Var.H != blob;
                        fh8Var.H = blob;
                        if (!cursorQuery.isNull(44)) {
                            int i2 = cursorQuery.getInt(44);
                            ii8 ii8Var12 = ni8Var2.D;
                            ni8.g(ii8Var12);
                            ii8Var12.f1();
                            boolean z5 = fh8Var.Q;
                            if (fh8Var.I == i2) {
                                z = false;
                            }
                            fh8Var.Q = z | z5;
                            fh8Var.I = i2;
                        }
                        ii8 ii8Var13 = ni8Var2.D;
                        ni8.g(ii8Var13);
                        ii8Var13.f1();
                        fh8Var.Q = false;
                        if (cursorQuery.moveToNext()) {
                            yg8 yg8Var = ni8Var.C;
                            ni8.g(yg8Var);
                            yg8Var.D.c(yg8.o1(str), "Got multiple records for app, expected one. appId");
                        }
                        cursorQuery.close();
                        return fh8Var;
                    }
                } catch (SQLiteException e2) {
                    e = e2;
                    yg8 yg8Var2 = ni8Var.C;
                    ni8.g(yg8Var2);
                    yg8Var2.D.d(yg8.o1(str), e, "Error querying app. appId");
                }
            } catch (Throwable th2) {
                th = th2;
                cursor = cursorQuery;
                if (cursor != null) {
                    cursor.close();
                }
                throw th;
            }
        } catch (SQLiteException e3) {
            e = e3;
            cursorQuery = null;
        } catch (Throwable th3) {
            th = th3;
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return null;
    }

    public final void j2(fh8 fh8Var, boolean z) {
        ni8 ni8Var = (ni8) ((ko8) this).y;
        ni8 ni8Var2 = fh8Var.a;
        f1();
        h1();
        String strD = fh8Var.D();
        lq7.l(strD);
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", strD);
        sj8 sj8Var = sj8.z;
        fp8 fp8Var = ((eo8) this).z;
        if (z) {
            contentValues.put("app_instance_id", (String) null);
        } else if (fp8Var.a(strD).i(sj8Var)) {
            contentValues.put("app_instance_id", fh8Var.E());
        }
        contentValues.put("gmp_app_id", fh8Var.G());
        if (fp8Var.a(strD).i(sj8.y)) {
            ii8 ii8Var = ni8Var2.D;
            ni8.g(ii8Var);
            ii8Var.f1();
            contentValues.put("resettable_device_id_hash", fh8Var.e);
        }
        ii8 ii8Var2 = ni8Var2.D;
        ni8.g(ii8Var2);
        ii8Var2.f1();
        contentValues.put("last_bundle_index", Long.valueOf(fh8Var.g));
        ii8 ii8Var3 = ni8Var2.D;
        ni8.g(ii8Var3);
        ii8Var3.f1();
        contentValues.put("last_bundle_start_timestamp", Long.valueOf(fh8Var.h));
        ii8 ii8Var4 = ni8Var2.D;
        ni8.g(ii8Var4);
        ii8Var4.f1();
        contentValues.put("last_bundle_end_timestamp", Long.valueOf(fh8Var.i));
        contentValues.put("app_version", fh8Var.N());
        ii8 ii8Var5 = ni8Var2.D;
        ni8.g(ii8Var5);
        ii8Var5.f1();
        contentValues.put("app_store", fh8Var.l);
        ii8 ii8Var6 = ni8Var2.D;
        ni8.g(ii8Var6);
        ii8Var6.f1();
        contentValues.put("gmp_version", Long.valueOf(fh8Var.m));
        ii8 ii8Var7 = ni8Var2.D;
        ni8.g(ii8Var7);
        ii8Var7.f1();
        contentValues.put("dev_cert_hash", Long.valueOf(fh8Var.n));
        ii8 ii8Var8 = ni8Var2.D;
        ni8.g(ii8Var8);
        ii8Var8.f1();
        contentValues.put("measurement_enabled", Boolean.valueOf(fh8Var.o));
        ii8 ii8Var9 = ni8Var2.D;
        ii8 ii8Var10 = ni8Var2.D;
        ni8.g(ii8Var9);
        ii8Var9.f1();
        contentValues.put("day", Long.valueOf(fh8Var.J));
        ni8.g(ii8Var10);
        ii8Var10.f1();
        contentValues.put("daily_public_events_count", Long.valueOf(fh8Var.K));
        ni8.g(ii8Var10);
        ii8Var10.f1();
        contentValues.put("daily_events_count", Long.valueOf(fh8Var.L));
        ni8.g(ii8Var10);
        ii8Var10.f1();
        contentValues.put("daily_conversions_count", Long.valueOf(fh8Var.M));
        ii8 ii8Var11 = ni8Var2.D;
        ni8.g(ii8Var11);
        ii8Var11.f1();
        contentValues.put("config_fetched_time", Long.valueOf(fh8Var.R));
        ii8 ii8Var12 = ni8Var2.D;
        ni8.g(ii8Var12);
        ii8Var12.f1();
        contentValues.put("failed_config_fetch_time", Long.valueOf(fh8Var.S));
        contentValues.put("app_version_int", Long.valueOf(fh8Var.P()));
        contentValues.put("firebase_instance_id", fh8Var.J());
        ni8.g(ii8Var10);
        ii8Var10.f1();
        contentValues.put("daily_error_events_count", Long.valueOf(fh8Var.N));
        ni8.g(ii8Var10);
        ii8Var10.f1();
        contentValues.put("daily_realtime_events_count", Long.valueOf(fh8Var.O));
        ni8.g(ii8Var10);
        ii8Var10.f1();
        contentValues.put("health_monitor_sample", fh8Var.P);
        contentValues.put("android_id", (Long) 0L);
        ii8 ii8Var13 = ni8Var2.D;
        ni8.g(ii8Var13);
        ii8Var13.f1();
        contentValues.put("adid_reporting_enabled", Boolean.valueOf(fh8Var.p));
        contentValues.put("dynamite_version", Long.valueOf(fh8Var.b()));
        if (fp8Var.a(strD).i(sj8Var)) {
            ii8 ii8Var14 = ni8Var2.D;
            ni8.g(ii8Var14);
            ii8Var14.f1();
            contentValues.put("session_stitching_token", fh8Var.t);
        }
        contentValues.put("sgtm_upload_enabled", Boolean.valueOf(fh8Var.y()));
        ii8 ii8Var15 = ni8Var2.D;
        ni8.g(ii8Var15);
        ii8Var15.f1();
        contentValues.put("target_os_version", Long.valueOf(fh8Var.v));
        ii8 ii8Var16 = ni8Var2.D;
        ni8.g(ii8Var16);
        ii8Var16.f1();
        contentValues.put("session_stitching_token_hash", Long.valueOf(fh8Var.w));
        mq8.a();
        qb8 qb8Var = ni8Var.A;
        yg8 yg8Var = ni8Var.C;
        if (qb8Var.q1(strD, xf8.P0)) {
            ii8 ii8Var17 = ni8Var2.D;
            ni8.g(ii8Var17);
            ii8Var17.f1();
            contentValues.put("ad_services_version", Integer.valueOf(fh8Var.x));
            ii8 ii8Var18 = ni8Var2.D;
            ni8.g(ii8Var18);
            ii8Var18.f1();
            contentValues.put("attribution_eligibility_status", Long.valueOf(fh8Var.B));
        }
        ii8 ii8Var19 = ni8Var2.D;
        ni8.g(ii8Var19);
        ii8Var19.f1();
        contentValues.put("unmatched_first_open_without_ad_id", Boolean.valueOf(fh8Var.y));
        contentValues.put("npa_metadata_value", fh8Var.w());
        ii8 ii8Var20 = ni8Var2.D;
        ni8.g(ii8Var20);
        ii8Var20.f1();
        contentValues.put("bundle_delivery_index", Long.valueOf(fh8Var.F));
        contentValues.put("sgtm_preview_key", fh8Var.C());
        ni8.g(ii8Var10);
        ii8Var10.f1();
        contentValues.put("dma_consent_state", Integer.valueOf(fh8Var.D));
        ni8.g(ii8Var10);
        ii8Var10.f1();
        contentValues.put("daily_realtime_dcu_count", Integer.valueOf(fh8Var.E));
        contentValues.put("serialized_npa_metadata", fh8Var.s());
        contentValues.put("client_upload_eligibility", Integer.valueOf(fh8Var.t()));
        ii8 ii8Var21 = ni8Var2.D;
        ni8.g(ii8Var21);
        ii8Var21.f1();
        ArrayList arrayList = fh8Var.s;
        if (arrayList != null) {
            if (arrayList.isEmpty()) {
                ni8.g(yg8Var);
                yg8Var.G.c(strD, "Safelisted events should not be an empty list. appId");
            } else {
                contentValues.put("safelisted_events", TextUtils.join(",", arrayList));
            }
        }
        if (ni8Var.A.q1(null, xf8.K0) && !contentValues.containsKey("safelisted_events")) {
            contentValues.put("safelisted_events", (String) null);
        }
        ii8 ii8Var22 = ni8Var2.D;
        ni8.g(ii8Var22);
        ii8Var22.f1();
        contentValues.put("unmatched_pfo", fh8Var.z);
        ii8 ii8Var23 = ni8Var2.D;
        ni8.g(ii8Var23);
        ii8Var23.f1();
        contentValues.put("unmatched_uwa", fh8Var.A);
        ii8 ii8Var24 = ni8Var2.D;
        ni8.g(ii8Var24);
        ii8Var24.f1();
        contentValues.put("ad_campaign_info", fh8Var.H);
        try {
            SQLiteDatabase sQLiteDatabaseV1 = V1();
            if (sQLiteDatabaseV1.update("apps", contentValues, "app_id = ?", new String[]{strD}) == 0 && sQLiteDatabaseV1.insertWithOnConflict("apps", null, contentValues, 5) == -1) {
                ni8.g(yg8Var);
                yg8Var.D.c(yg8.o1(strD), "Failed to insert/update app (got -1). appId");
            }
        } catch (SQLiteException e) {
            ni8.g(yg8Var);
            yg8Var.D.d(yg8.o1(strD), e, "Error storing app. appId");
        }
    }

    public final long k1(String str, mi8 mi8Var, String str2, Map map, ol8 ol8Var, Long l) {
        int iDelete;
        ni8 ni8Var = (ni8) ((ko8) this).y;
        f1();
        h1();
        lq7.l(mi8Var);
        lq7.i(str);
        f1();
        h1();
        if (N1()) {
            fp8 fp8Var = ((eo8) this).z;
            long jD = fp8Var.F.D.d();
            s9 s9Var = ni8Var.H;
            yg8 yg8Var = ni8Var.C;
            s9Var.getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (Math.abs(jElapsedRealtime - jD) > ((Long) xf8.M.a(null)).longValue()) {
                fp8Var.F.D.h(jElapsedRealtime);
                f1();
                h1();
                if (N1() && (iDelete = V1().delete("upload_queue", I1(), new String[0])) > 0) {
                    ni8.g(yg8Var);
                    yg8Var.L.c(Integer.valueOf(iDelete), "Deleted stale MeasurementBatch rows from upload_queue. rowsDeleted");
                }
                lq7.i(str);
                f1();
                h1();
                try {
                    int iO1 = ni8Var.A.o1(str, xf8.A);
                    if (iO1 > 0) {
                        V1().delete("upload_queue", "rowid in (SELECT rowid FROM upload_queue WHERE app_id=? ORDER BY rowid DESC LIMIT -1 OFFSET ?)", new String[]{str, String.valueOf(iO1)});
                    }
                } catch (SQLiteException e) {
                    ni8.g(yg8Var);
                    yg8Var.D.d(yg8.o1(str), e, "Error deleting over the limit queued batches. appId");
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            String str3 = (String) entry.getKey();
            String str4 = (String) entry.getValue();
            StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str4).length());
            sb.append(str3);
            sb.append("=");
            sb.append(str4);
            arrayList.add(sb.toString());
        }
        byte[] bArrA = mi8Var.a();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("measurement_batch", bArrA);
        contentValues.put("upload_uri", str2);
        StringBuilder sb2 = new StringBuilder();
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            while (true) {
                sb2.append((CharSequence) it.next());
                if (!it.hasNext()) {
                    break;
                }
                sb2.append((CharSequence) "\r\n");
            }
        }
        contentValues.put("upload_headers", sb2.toString());
        contentValues.put("upload_type", Integer.valueOf(ol8Var.x));
        s9 s9Var2 = ni8Var.H;
        yg8 yg8Var2 = ni8Var.C;
        s9Var2.getClass();
        contentValues.put("creation_timestamp", Long.valueOf(System.currentTimeMillis()));
        contentValues.put("retry_count", (Integer) 0);
        if (l != null) {
            contentValues.put("associated_row_id", l);
        }
        try {
            long jInsert = V1().insert("upload_queue", null, contentValues);
            if (jInsert != -1) {
                return jInsert;
            }
            ni8.g(yg8Var2);
            yg8Var2.D.c(str, "Failed to insert MeasurementBatch (got -1) to upload_queue. appId");
            return -1L;
        } catch (SQLiteException e2) {
            ni8.g(yg8Var2);
            yg8Var2.D.d(str, e2, "Error storing MeasurementBatch to upload_queue. appId");
            return -1L;
        }
    }

    public final yb8 k2(long j, String str, boolean z, boolean z2, boolean z3, boolean z4) {
        return l2(j, str, 1L, false, false, z, false, z2, z3, z4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.util.ArrayList] */
    public final List l1(String str, jo8 jo8Var, int i) {
        ?? arrayList;
        lq7.i(str);
        f1();
        h1();
        Cursor cursorQuery = null;
        try {
            SQLiteDatabase sQLiteDatabaseV1 = V1();
            String[] strArr = {"rowId", "app_id", "measurement_batch", "upload_uri", "upload_headers", "upload_type", "retry_count", "creation_timestamp", "associated_row_id", "last_upload_timestamp"};
            String strJ1 = J1(jo8Var.x);
            String strI1 = I1();
            StringBuilder sb = new StringBuilder(strJ1.length() + 17 + strI1.length());
            sb.append("app_id=?");
            sb.append(strJ1);
            sb.append(" AND NOT ");
            sb.append(strI1);
            cursorQuery = sQLiteDatabaseV1.query("upload_queue", strArr, sb.toString(), new String[]{str}, null, null, "creation_timestamp ASC", i > 0 ? String.valueOf(i) : null);
            arrayList = new ArrayList();
            while (cursorQuery.moveToNext()) {
                ip8 ip8VarH1 = H1(str, cursorQuery.getLong(0), cursorQuery.getBlob(2), cursorQuery.getString(3), cursorQuery.getString(4), cursorQuery.getInt(5), cursorQuery.getInt(6), cursorQuery.getLong(7), cursorQuery.getLong(8), cursorQuery.getLong(9));
                if (ip8VarH1 != null) {
                    arrayList.add(ip8VarH1);
                }
            }
        } catch (SQLiteException e) {
            yg8 yg8Var = ((ni8) ((ko8) this).y).C;
            ni8.g(yg8Var);
            yg8Var.D.d(str, e, "Error to querying MeasurementBatch from upload_queue. appId");
            arrayList = Collections.EMPTY_LIST;
        } finally {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        }
        return arrayList;
    }

    public final yb8 l2(long j, String str, long j2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        ni8 ni8Var = (ni8) ((ko8) this).y;
        lq7.i(str);
        f1();
        h1();
        String[] strArr = {str};
        yb8 yb8Var = new yb8();
        Cursor cursorQuery = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseV1 = V1();
                cursorQuery = sQLiteDatabaseV1.query("apps", new String[]{"day", "daily_events_count", "daily_public_events_count", "daily_conversions_count", "daily_error_events_count", "daily_realtime_events_count", "daily_realtime_dcu_count", "daily_registered_triggers_count"}, "app_id=?", new String[]{str}, null, null, null);
                if (cursorQuery.moveToFirst()) {
                    if (cursorQuery.getLong(0) == j) {
                        yb8Var.b = cursorQuery.getLong(1);
                        yb8Var.a = cursorQuery.getLong(2);
                        yb8Var.c = cursorQuery.getLong(3);
                        yb8Var.d = cursorQuery.getLong(4);
                        yb8Var.e = cursorQuery.getLong(5);
                        yb8Var.f = cursorQuery.getLong(6);
                        yb8Var.g = cursorQuery.getLong(7);
                    }
                    if (z) {
                        yb8Var.b += j2;
                    }
                    if (z2) {
                        yb8Var.a += j2;
                    }
                    if (z3) {
                        yb8Var.c += j2;
                    }
                    if (z4) {
                        yb8Var.d += j2;
                    }
                    if (z5) {
                        yb8Var.e += j2;
                    }
                    if (z6) {
                        yb8Var.f += j2;
                    }
                    if (z7) {
                        yb8Var.g += j2;
                    }
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("day", Long.valueOf(j));
                    contentValues.put("daily_public_events_count", Long.valueOf(yb8Var.a));
                    contentValues.put("daily_events_count", Long.valueOf(yb8Var.b));
                    contentValues.put("daily_conversions_count", Long.valueOf(yb8Var.c));
                    contentValues.put("daily_error_events_count", Long.valueOf(yb8Var.d));
                    contentValues.put("daily_realtime_events_count", Long.valueOf(yb8Var.e));
                    contentValues.put("daily_realtime_dcu_count", Long.valueOf(yb8Var.f));
                    contentValues.put("daily_registered_triggers_count", Long.valueOf(yb8Var.g));
                    sQLiteDatabaseV1.update("apps", contentValues, "app_id=?", strArr);
                } else {
                    yg8 yg8Var = ni8Var.C;
                    ni8.g(yg8Var);
                    yg8Var.G.c(yg8.o1(str), "Not updating daily counts, app is not known. appId");
                }
            } catch (SQLiteException e) {
                yg8 yg8Var2 = ni8Var.C;
                ni8.g(yg8Var2);
                yg8Var2.D.d(yg8.o1(str), e, "Error updating daily counts. appId");
            }
            return yb8Var;
        } finally {
            if (0 != 0) {
                cursorQuery.close();
            }
        }
    }

    public final boolean m1(String str) {
        ol8[] ol8VarArr = {ol8.z};
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(Integer.valueOf(ol8VarArr[0].x));
        String strJ1 = J1(arrayList);
        String strI1 = I1();
        StringBuilder sb = new StringBuilder(strJ1.length() + 61 + strI1.length());
        sb.append("SELECT COUNT(1) > 0 FROM upload_queue WHERE app_id=?");
        sb.append(strJ1);
        sb.append(" AND NOT ");
        sb.append(strI1);
        return Q1(sb.toString(), new String[]{str}) != 0;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x008b */
    /* JADX WARN: Code duplicated, block: B:35:? */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r2v2 */
    public final zu4 m2(String str) throws Throwable {
        Throwable th;
        SQLiteException e;
        Cursor cursorQuery;
        ni8 ni8Var = (ni8) ((ko8) this).y;
        lq7.i(str);
        f1();
        h1();
        ?? r2 = 0;
        try {
            try {
                cursorQuery = V1().query("apps", new String[]{"remote_config", "config_last_modified_time", "e_tag"}, "app_id=?", new String[]{str}, null, null, null);
                try {
                    if (cursorQuery.moveToFirst()) {
                        byte[] blob = cursorQuery.getBlob(0);
                        String string = cursorQuery.getString(1);
                        String string2 = cursorQuery.getString(2);
                        if (cursorQuery.moveToNext()) {
                            yg8 yg8Var = ni8Var.C;
                            ni8.g(yg8Var);
                            yg8Var.D.c(yg8.o1(str), "Got multiple records for app config, expected one. appId");
                        }
                        if (blob != null) {
                            zu4 zu4Var = new zu4(blob, string, string2);
                            cursorQuery.close();
                            return zu4Var;
                        }
                    }
                } catch (SQLiteException e2) {
                    e = e2;
                    yg8 yg8Var2 = ni8Var.C;
                    ni8.g(yg8Var2);
                    yg8Var2.D.d(yg8.o1(str), e, "Error querying remote config. appId");
                }
            } catch (Throwable th2) {
                th = th2;
                r2 = this;
                if (r2 != 0) {
                    throw th;
                }
                r2.close();
                throw th;
            }
        } catch (SQLiteException e3) {
            e = e3;
            cursorQuery = null;
        } catch (Throwable th3) {
            th = th3;
            if (r2 != 0) {
                throw th;
            }
            r2.close();
            throw th;
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return null;
    }

    public final void n1(Long l) {
        ni8 ni8Var = (ni8) ((ko8) this).y;
        f1();
        h1();
        try {
            if (V1().delete("upload_queue", "rowid=?", new String[]{l.toString()}) != 1) {
                yg8 yg8Var = ni8Var.C;
                ni8.g(yg8Var);
                yg8Var.G.b("Deleted fewer rows from upload_queue than expected");
            }
        } catch (SQLiteException e) {
            yg8 yg8Var2 = ni8Var.C;
            ni8.g(yg8Var2);
            yg8Var2.D.c(e, "Failed to delete a MeasurementBatch in a upload_queue table");
            throw e;
        }
    }

    public final void n2(qi8 qi8Var, boolean z) {
        f1();
        h1();
        lq7.i(qi8Var.o());
        if (!qi8Var.a2()) {
            a2.f();
            return;
        }
        q1();
        ni8 ni8Var = (ni8) ((ko8) this).y;
        s9 s9Var = ni8Var.H;
        yg8 yg8Var = ni8Var.C;
        s9Var.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jB2 = qi8Var.b2();
        wf8 wf8Var = xf8.R;
        if (jB2 < jCurrentTimeMillis - ((Long) wf8Var.a(null)).longValue() || qi8Var.b2() > ((Long) wf8Var.a(null)).longValue() + jCurrentTimeMillis) {
            ni8.g(yg8Var);
            yg8Var.G.e(yg8.o1(qi8Var.o()), Long.valueOf(jCurrentTimeMillis), Long.valueOf(qi8Var.b2()), "Storing bundle outside of the max uploading time span. appId, now, timestamp");
        }
        byte[] bArrA = qi8Var.a();
        try {
            dh8 dh8Var = ((eo8) this).z.D;
            fp8.R(dh8Var);
            byte[] bArrS1 = dh8Var.S1(bArrA);
            ni8.g(yg8Var);
            yg8Var.L.c(Integer.valueOf(bArrS1.length), "Saving bundle, size");
            ContentValues contentValues = new ContentValues();
            contentValues.put("app_id", qi8Var.o());
            contentValues.put("bundle_end_timestamp", Long.valueOf(qi8Var.b2()));
            contentValues.put("data", bArrS1);
            contentValues.put("has_realtime", Integer.valueOf(z ? 1 : 0));
            if (qi8Var.o0()) {
                contentValues.put("retry_count", Integer.valueOf(qi8Var.p0()));
            }
            try {
                if (V1().insert("queue", null, contentValues) == -1) {
                    ni8.g(yg8Var);
                    yg8Var.D.c(yg8.o1(qi8Var.o()), "Failed to insert bundle (got -1). appId");
                }
            } catch (SQLiteException e) {
                ni8.g(yg8Var);
                yg8Var.D.d(yg8.o1(qi8Var.o()), e, "Error storing bundle. appId");
            }
        } catch (IOException e2) {
            ni8.g(yg8Var);
            yg8Var.D.d(yg8.o1(qi8Var.o()), e2, "Data loss. Failed to serialize bundle. appId");
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003d */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v2 */
    public final String o1() throws Throwable {
        Throwable th;
        SQLiteException e;
        Cursor cursorRawQuery;
        SQLiteDatabase sQLiteDatabaseV1 = V1();
        ?? r1 = 0;
        try {
            try {
                cursorRawQuery = sQLiteDatabaseV1.rawQuery("select app_id from queue order by has_realtime desc, rowid asc limit 1;", null);
                try {
                    if (cursorRawQuery.moveToFirst()) {
                        String string = cursorRawQuery.getString(0);
                        cursorRawQuery.close();
                        return string;
                    }
                } catch (SQLiteException e2) {
                    e = e2;
                    yg8 yg8Var = ((ni8) ((ko8) this).y).C;
                    ni8.g(yg8Var);
                    yg8Var.D.c(e, "Database error getting next bundle app id");
                }
            } catch (Throwable th2) {
                th = th2;
                r1 = sQLiteDatabaseV1;
                if (r1 != 0) {
                    r1.close();
                }
                throw th;
            }
        } catch (SQLiteException e3) {
            e = e3;
            cursorRawQuery = null;
        } catch (Throwable th3) {
            th = th3;
            if (r1 != 0) {
                r1.close();
            }
            throw th;
        }
        if (cursorRawQuery != null) {
            cursorRawQuery.close();
        }
        return null;
    }

    public final void p1(long j) {
        f1();
        h1();
        try {
            if (V1().delete("queue", "rowid=?", new String[]{String.valueOf(j)}) == 1) {
            } else {
                throw new SQLiteException("Deleted fewer rows from queue than expected");
            }
        } catch (SQLiteException e) {
            yg8 yg8Var = ((ni8) ((ko8) this).y).C;
            ni8.g(yg8Var);
            yg8Var.D.c(e, "Failed to delete a bundle in a queue table");
            throw e;
        }
    }

    public final void q1() {
        f1();
        h1();
        if (N1()) {
            fp8 fp8Var = ((eo8) this).z;
            long jD = fp8Var.F.C.d();
            ni8 ni8Var = (ni8) ((ko8) this).y;
            ni8Var.H.getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (Math.abs(jElapsedRealtime - jD) > ((Long) xf8.M.a(null)).longValue()) {
                fp8Var.F.C.h(jElapsedRealtime);
                f1();
                h1();
                if (N1()) {
                    SQLiteDatabase sQLiteDatabaseV1 = V1();
                    ni8Var.H.getClass();
                    int iDelete = sQLiteDatabaseV1.delete("queue", "abs(bundle_end_timestamp - ?) > cast(? as integer)", new String[]{String.valueOf(System.currentTimeMillis()), String.valueOf(((Long) xf8.R.a(null)).longValue())});
                    if (iDelete > 0) {
                        yg8 yg8Var = ni8Var.C;
                        ni8.g(yg8Var);
                        yg8Var.L.c(Integer.valueOf(iDelete), "Deleted stale rows. rowsDeleted");
                    }
                }
            }
        }
    }

    public final void r1(ArrayList arrayList) {
        ni8 ni8Var = (ni8) ((ko8) this).y;
        f1();
        h1();
        lq7.l(arrayList);
        if (arrayList.size() == 0) {
            p70.s("Given Integer is zero");
            return;
        }
        if (N1()) {
            String strJoin = TextUtils.join(",", arrayList);
            String strN = pa3.n(new StringBuilder(String.valueOf(strJoin).length() + 2), "(", strJoin, ")");
            if (Q1(pa3.n(new StringBuilder(strN.length() + 80), "SELECT COUNT(1) FROM queue WHERE rowid IN ", strN, " AND retry_count =  2147483647 LIMIT 1"), null) > 0) {
                yg8 yg8Var = ni8Var.C;
                ni8.g(yg8Var);
                yg8Var.G.b("The number of upload retries exceeds the limit. Will remain unchanged.");
            }
            try {
                SQLiteDatabase sQLiteDatabaseV1 = V1();
                StringBuilder sb = new StringBuilder(strN.length() + 127);
                sb.append("UPDATE queue SET retry_count = IFNULL(retry_count, 0) + 1 WHERE rowid IN ");
                sb.append(strN);
                sb.append(" AND (retry_count IS NULL OR retry_count < 2147483647)");
                sQLiteDatabaseV1.execSQL(sb.toString());
            } catch (SQLiteException e) {
                yg8 yg8Var2 = ni8Var.C;
                ni8.g(yg8Var2);
                yg8Var2.D.c(e, "Error incrementing retry count. error");
            }
        }
    }

    public final void s1(Long l) {
        ni8 ni8Var = (ni8) ((ko8) this).y;
        f1();
        h1();
        if (N1()) {
            StringBuilder sb = new StringBuilder(l.toString().length() + 86);
            sb.append("SELECT COUNT(1) FROM upload_queue WHERE rowid = ");
            sb.append(l);
            sb.append(" AND retry_count =  2147483647 LIMIT 1");
            if (Q1(sb.toString(), null) > 0) {
                yg8 yg8Var = ni8Var.C;
                ni8.g(yg8Var);
                yg8Var.G.b("The number of upload retries exceeds the limit. Will remain unchanged.");
            }
            try {
                SQLiteDatabase sQLiteDatabaseV1 = V1();
                ni8Var.H.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                StringBuilder sb2 = new StringBuilder(String.valueOf(jCurrentTimeMillis).length() + 60);
                sb2.append(" SET retry_count = retry_count + 1, last_upload_timestamp = ");
                sb2.append(jCurrentTimeMillis);
                String string = sb2.toString();
                StringBuilder sb3 = new StringBuilder(string.length() + 34 + l.toString().length() + 29);
                sb3.append("UPDATE upload_queue");
                sb3.append(string);
                sb3.append(" WHERE rowid = ");
                sb3.append(l);
                sb3.append(" AND retry_count < 2147483647");
                sQLiteDatabaseV1.execSQL(sb3.toString());
            } catch (SQLiteException e) {
                yg8 yg8Var2 = ni8Var.C;
                ni8.g(yg8Var2);
                yg8Var2.D.c(e, "Error incrementing retry count. error");
            }
        }
    }

    public final Object t1(Cursor cursor, int i) {
        ni8 ni8Var = (ni8) ((ko8) this).y;
        int type = cursor.getType(i);
        if (type == 0) {
            yg8 yg8Var = ni8Var.C;
            ni8.g(yg8Var);
            yg8Var.D.b("Loaded invalid null value from database");
            return null;
        }
        if (type == 1) {
            return Long.valueOf(cursor.getLong(i));
        }
        if (type == 2) {
            return Double.valueOf(cursor.getDouble(i));
        }
        if (type == 3) {
            return cursor.getString(i);
        }
        if (type != 4) {
            yg8 yg8Var2 = ni8Var.C;
            ni8.g(yg8Var2);
            yg8Var2.D.c(Integer.valueOf(type), "Loaded invalid unknown value type, ignoring it");
            return null;
        }
        yg8 yg8Var3 = ni8Var.C;
        ni8.g(yg8Var3);
        yg8Var3.D.b("Loaded invalid blob type value, ignoring it");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0093 */
    /* JADX WARN: Code duplicated, block: B:20:0x00a6 */
    public final long u1(String str) {
        SQLiteException e;
        long j;
        ContentValues contentValues;
        ni8 ni8Var = (ni8) ((ko8) this).y;
        lq7.i(str);
        lq7.i("first_open_count");
        f1();
        h1();
        SQLiteDatabase sQLiteDatabaseV1 = V1();
        sQLiteDatabaseV1.beginTransaction();
        long j2 = 0;
        try {
            try {
                StringBuilder sb = new StringBuilder(48);
                sb.append("select first_open_count from app2 where app_id=?");
                j = -1;
                long jR1 = R1(-1L, sb.toString(), new String[]{str});
                if (jR1 == -1) {
                    ContentValues contentValues2 = new ContentValues();
                    contentValues2.put("app_id", str);
                    contentValues2.put("first_open_count", (Integer) 0);
                    contentValues2.put("previous_install_count", (Integer) 0);
                    if (sQLiteDatabaseV1.insertWithOnConflict("app2", null, contentValues2, 5) == -1) {
                        yg8 yg8Var = ni8Var.C;
                        ni8.g(yg8Var);
                        yg8Var.D.d(yg8.o1(str), "first_open_count", "Failed to insert column (got -1). appId");
                    } else {
                        jR1 = 0;
                        try {
                            contentValues = new ContentValues();
                            contentValues.put("app_id", str);
                            contentValues.put("first_open_count", Long.valueOf(1 + jR1));
                            if (sQLiteDatabaseV1.update("app2", contentValues, "app_id = ?", new String[]{str}) == 0) {
                                yg8 yg8Var2 = ni8Var.C;
                                ni8.g(yg8Var2);
                                yg8Var2.D.d(yg8.o1(str), "first_open_count", "Failed to update column (got 0). appId");
                            } else {
                                sQLiteDatabaseV1.setTransactionSuccessful();
                                j = jR1;
                            }
                        } catch (SQLiteException e2) {
                            e = e2;
                            j2 = jR1;
                            yg8 yg8Var3 = ni8Var.C;
                            ni8.g(yg8Var3);
                            yg8Var3.D.e(yg8.o1(str), "first_open_count", e, "Error inserting column. appId");
                            j = j2;
                        }
                    }
                } else {
                    try {
                        contentValues = new ContentValues();
                        contentValues.put("app_id", str);
                        contentValues.put("first_open_count", Long.valueOf(1 + jR1));
                        if (sQLiteDatabaseV1.update("app2", contentValues, "app_id = ?", new String[]{str}) == 0) {
                            yg8 yg8Var4 = ni8Var.C;
                            ni8.g(yg8Var4);
                            yg8Var4.D.d(yg8.o1(str), "first_open_count", "Failed to update column (got 0). appId");
                        } else {
                            sQLiteDatabaseV1.setTransactionSuccessful();
                            j = jR1;
                        }
                    } catch (SQLiteException e3) {
                        e = e3;
                        j2 = jR1;
                        yg8 yg8Var5 = ni8Var.C;
                        ni8.g(yg8Var5);
                        yg8Var5.D.e(yg8.o1(str), "first_open_count", e, "Error inserting column. appId");
                        j = j2;
                    }
                }
            } catch (SQLiteException e4) {
                e = e4;
            }
            return j;
        } finally {
            sQLiteDatabaseV1.endTransaction();
        }
    }

    public final boolean v1(String str, String str2) {
        return Q1("select count(1) from raw_events where app_id = ? and name = ?", new String[]{str, str2}) > 0;
    }

    public final long w1(String str) {
        lq7.i(str);
        return R1(0L, "select count(1) from events where app_id=? and name not like '!_%' escape '!'", new String[]{str});
    }

    public final void x1(String str, Long l, long j, zh8 zh8Var) {
        f1();
        h1();
        lq7.l(zh8Var);
        lq7.i(str);
        ni8 ni8Var = (ni8) ((ko8) this).y;
        byte[] bArrA = zh8Var.a();
        yg8 yg8Var = ni8Var.C;
        yg8 yg8Var2 = ni8Var.C;
        ni8.g(yg8Var);
        yg8Var.L.d(ni8Var.G.a(str), Integer.valueOf(bArrA.length), "Saving complex main event, appId, data size");
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("event_id", l);
        contentValues.put("children_to_process", Long.valueOf(j));
        contentValues.put("main_event", bArrA);
        try {
            if (V1().insertWithOnConflict("main_event_params", null, contentValues, 5) == -1) {
                ni8.g(yg8Var2);
                yg8Var2.D.c(yg8.o1(str), "Failed to insert complex main event (got -1). appId");
            }
        } catch (SQLiteException e) {
            ni8.g(yg8Var2);
            yg8Var2.D.d(yg8.o1(str), e, "Error storing complex main event. appId");
        }
    }

    public final void y1(String str, Long l, String str2, Bundle bundle) throws Throwable {
        yg8 yg8Var;
        Bundle bundle2;
        String str3;
        long j;
        ContentValues contentValues;
        SQLiteException e;
        yg8 yg8Var2;
        SQLiteException e2;
        qi8 qi8Var;
        Throwable th;
        ec8 ec8Var = this;
        String str4 = str;
        ni8 ni8Var = (ni8) ((ko8) ec8Var).y;
        lq7.l(bundle);
        ec8Var.f1();
        ec8Var.h1();
        i62 i62Var = l != null ? new i62(ec8Var, str4, l.longValue()) : new i62(ec8Var, str4);
        List<zb8> listC = i62Var.c();
        while (!listC.isEmpty()) {
            for (zb8 zb8Var : listC) {
                try {
                    if (!TextUtils.isEmpty(str2)) {
                        Cursor cursor = null;
                        qi8 qi8Var2 = null;
                        Cursor cursor2 = null;
                        try {
                            try {
                                Cursor cursorQuery = ec8Var.V1().query("raw_events_metadata", new String[]{"metadata"}, "app_id = ? and metadata_fingerprint = ?", new String[]{str4, Long.toString(zb8Var.b)}, null, null, "rowid", "2");
                                try {
                                    try {
                                        if (cursorQuery.moveToFirst()) {
                                            try {
                                                qi8Var = (qi8) ((oi8) dh8.T1(qi8.T(), cursorQuery.getBlob(0))).d();
                                                try {
                                                    if (cursorQuery.moveToNext()) {
                                                        yg8 yg8Var3 = ni8Var.C;
                                                        ni8.g(yg8Var3);
                                                        yg8Var3.G.c(yg8.o1(str4), "Get multiple raw event metadata records, expected one. appId");
                                                    }
                                                    cursorQuery.close();
                                                    cursorQuery.close();
                                                } catch (SQLiteException e3) {
                                                    e2 = e3;
                                                    cursor = cursorQuery;
                                                    yg8 yg8Var4 = ni8Var.C;
                                                    ni8.g(yg8Var4);
                                                    yg8Var4.D.d(yg8.o1(str4), e2, "Data loss. Error selecting raw event. appId");
                                                    if (cursor != null) {
                                                        cursor.close();
                                                    }
                                                }
                                                qi8Var2 = qi8Var;
                                            } catch (IOException e4) {
                                                yg8 yg8Var5 = ni8Var.C;
                                                ni8.g(yg8Var5);
                                                yg8Var5.D.d(yg8.o1(str4), e4, "Data loss. Failed to merge raw event metadata. appId");
                                                cursorQuery.close();
                                            }
                                        } else {
                                            yg8 yg8Var6 = ni8Var.C;
                                            ni8.g(yg8Var6);
                                            yg8Var6.D.c(yg8.o1(str4), "Raw event metadata record is missing. appId");
                                            cursorQuery.close();
                                        }
                                    } catch (SQLiteException e5) {
                                        e2 = e5;
                                        qi8Var = null;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    cursor2 = cursorQuery;
                                    if (cursor2 != null) {
                                        cursor2.close();
                                    }
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        } catch (SQLiteException e6) {
                            e2 = e6;
                            qi8Var = null;
                        }
                        if (qi8Var2 != null) {
                            Iterator it = qi8Var2.T1().iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (((bj8) it.next()).q().equals(str2)) {
                                    }
                                }
                            }
                        }
                    }
                    long jUpdate = V1().update("raw_events", contentValues, "rowid = ?", new String[]{String.valueOf(j)});
                    if (jUpdate != 1) {
                        ni8.g(yg8Var);
                        yg8Var2 = yg8Var;
                        try {
                            yg8Var2.D.d(yg8.o1(str3), Long.valueOf(jUpdate), "Failed to update raw event. appId, updatedRows");
                        } catch (SQLiteException e7) {
                            e = e7;
                            ni8.g(yg8Var2);
                            yg8Var2.D.d(yg8.o1(str3), e, "Error updating raw event. appId");
                        }
                    }
                } catch (SQLiteException e8) {
                    e = e8;
                    yg8Var2 = yg8Var;
                }
                fp8 fp8Var = ((eo8) ec8Var).z;
                dh8 dh8Var = fp8Var.D;
                fp8.R(dh8Var);
                zh8 zh8Var = zb8Var.d;
                Bundle bundle3 = new Bundle();
                for (ei8 ei8Var : zh8Var.o()) {
                    if (ei8Var.w()) {
                        bundle3.putDouble(ei8Var.p(), ei8Var.x());
                    } else if (ei8Var.u()) {
                        bundle3.putFloat(ei8Var.p(), ei8Var.v());
                    } else if (ei8Var.s()) {
                        bundle3.putLong(ei8Var.p(), ei8Var.t());
                    } else if (ei8Var.q()) {
                        bundle3.putString(ei8Var.p(), ei8Var.r());
                    } else if (ei8Var.y().isEmpty()) {
                        yg8 yg8Var7 = ((ni8) ((ko8) dh8Var).y).C;
                        ni8.g(yg8Var7);
                        yg8Var7.D.c(ei8Var, "Unexpected parameter type for parameter");
                    } else {
                        bundle3.putParcelableArray(ei8Var.p(), dh8.V1((im8) ei8Var.y()));
                    }
                }
                String string = bundle3.getString("_o");
                bundle3.remove("_o");
                String strR = zh8Var.r();
                if (string == null) {
                    string = "";
                }
                qp8 qp8Var = ni8Var.F;
                yg8Var = ni8Var.C;
                ni8.e(qp8Var);
                if (strR.equals("_cmp")) {
                    bundle2 = new Bundle(bundle);
                    for (String str5 : bundle.keySet()) {
                        zh8 zh8Var2 = zh8Var;
                        if (str5.startsWith("gad_")) {
                            bundle2.remove(str5);
                        }
                        zh8Var = zh8Var2;
                    }
                } else {
                    bundle2 = bundle;
                }
                zh8 zh8Var3 = zh8Var;
                qp8Var.r1(bundle3, bundle2);
                x71 x71Var = new x71((ni8) ((ko8) ec8Var).y, string, str4, zh8Var3.r(), zh8Var3.t(), zh8Var3.v(), bundle3);
                str3 = (String) x71Var.d;
                j = zb8Var.a;
                long j2 = zb8Var.b;
                boolean z = zb8Var.c;
                ec8Var.f1();
                ec8Var.h1();
                lq7.i(str3);
                dh8 dh8Var2 = fp8Var.D;
                fp8.R(dh8Var2);
                byte[] bArrA = dh8Var2.I1(x71Var).a();
                contentValues = new ContentValues();
                contentValues.put("app_id", str3);
                contentValues.put(RazorpayModuleImpl.MAP_KEY_WALLET_NAME, (String) x71Var.e);
                contentValues.put("timestamp", Long.valueOf(x71Var.b));
                contentValues.put("metadata_fingerprint", Long.valueOf(j2));
                contentValues.put("data", bArrA);
                contentValues.put("realtime", Integer.valueOf(z ? 1 : 0));
                ec8Var = this;
                str4 = str;
            }
            listC = i62Var.c();
            ec8Var = this;
            str4 = str;
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005e */
    /* JADX WARN: Code duplicated, block: B:26:0x0061 */
    /* JADX WARN: Code duplicated, block: B:28:0x0064 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r3v0, types: [ec8, ko8, oo8] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v7, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r3v9, types: [android.database.Cursor] */
    public final uj8 z1(String str) throws Throwable {
        Throwable th;
        SQLiteException e;
        ni8 ni8Var = (ni8) ((ko8) this).y;
        lq7.l(str);
        f1();
        h1();
        ?? r2 = 0;
        uj8VarC = null;
        uj8VarC = null;
        uj8 uj8VarC = null;
        try {
            try {
                this = V1().rawQuery("select consent_state, consent_source from consent_settings where app_id=? limit 1;", new String[]{str});
                try {
                    if (this.moveToFirst()) {
                        uj8VarC = uj8.c(this.getInt(1), this.getString(0));
                    } else {
                        yg8 yg8Var = ni8Var.C;
                        ni8.g(yg8Var);
                        yg8Var.L.b("No data found");
                    }
                } catch (SQLiteException e2) {
                    e = e2;
                    yg8 yg8Var2 = ni8Var.C;
                    ni8.g(yg8Var2);
                    yg8Var2.D.c(e, "Error querying database.");
                    if (this != 0) {
                    }
                    if (uj8VarC == null) {
                        return uj8.c;
                    }
                    return uj8VarC;
                }
            } catch (Throwable th2) {
                th = th2;
                r2 = this;
                if (r2 != 0) {
                    r2.close();
                }
                throw th;
            }
        } catch (SQLiteException e3) {
            e = e3;
            this = 0;
        } catch (Throwable th3) {
            th = th3;
            if (r2 != 0) {
                r2.close();
            }
            throw th;
        }
        this.close();
        if (uj8VarC == null) {
            return uj8.c;
        }
        return uj8VarC;
    }

    public final void j1() {
    }
}
