package defpackage;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.SystemClock;
import com.facebook.imageutils.JfifUtil;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class cc8 extends SQLiteOpenHelper {
    public final /* synthetic */ int x;
    public final /* synthetic */ ko8 y;

    public cc8(Context context, String str) {
        super(context, true == str.equals("") ? null : str, (SQLiteDatabase.CursorFactory) null, 1);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final SQLiteDatabase getWritableDatabase() {
        int i = this.x;
        ko8 ko8Var = this.y;
        switch (i) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                ec8 ec8Var = (ec8) ko8Var;
                ni8 ni8Var = (ni8) ec8Var.y;
                ni8 ni8Var2 = (ni8) ec8Var.y;
                ni8Var.getClass();
                eg0 eg0Var = ec8Var.C;
                if (eg0Var.y != 0) {
                    ((s9) eg0Var.z).getClass();
                    if (SystemClock.elapsedRealtime() - eg0Var.y < 3600000) {
                        throw new SQLiteException("Database open failed");
                    }
                }
                try {
                    return super.getWritableDatabase();
                } catch (SQLiteException unused) {
                    ((s9) eg0Var.z).getClass();
                    eg0Var.y = SystemClock.elapsedRealtime();
                    yg8 yg8Var = ni8Var2.C;
                    ni8.g(yg8Var);
                    yg8Var.D.b("Opening the database failed, dropping and recreating it");
                    if (!ni8Var2.x.getDatabasePath("google_app_measurement.db").delete()) {
                        yg8 yg8Var2 = ni8Var2.C;
                        ni8.g(yg8Var2);
                        yg8Var2.D.c("google_app_measurement.db", "Failed to delete corrupted db file");
                    }
                    try {
                        SQLiteDatabase writableDatabase = super.getWritableDatabase();
                        eg0Var.y = 0L;
                        return writableDatabase;
                    } catch (SQLiteException e) {
                        yg8 yg8Var3 = ni8Var2.C;
                        ni8.g(yg8Var3);
                        yg8Var3.D.c(e, "Failed to open freshly created database");
                        throw e;
                    }
                }
            default:
                og8 og8Var = (og8) ko8Var;
                try {
                    return super.getWritableDatabase();
                } catch (SQLiteDatabaseLockedException e2) {
                    throw e2;
                } catch (SQLiteException unused2) {
                    ni8 ni8Var3 = (ni8) og8Var.y;
                    yg8 yg8Var4 = ni8Var3.C;
                    ni8.g(yg8Var4);
                    yg8Var4.D.b("Opening the local database failed, dropping and recreating it");
                    if (!ni8Var3.x.getDatabasePath("google_app_measurement_local.db").delete()) {
                        yg8 yg8Var5 = ni8Var3.C;
                        ni8.g(yg8Var5);
                        yg8Var5.D.c("google_app_measurement_local.db", "Failed to delete corrupted local db file");
                    }
                    try {
                        return super.getWritableDatabase();
                    } catch (SQLiteException e3) {
                        yg8 yg8Var6 = ((ni8) og8Var.y).C;
                        ni8.g(yg8Var6);
                        yg8Var6.D.c(e3, "Failed to open local database. Events will bypass local storage");
                        return null;
                    }
                }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        int i = this.x;
        ko8 ko8Var = this.y;
        switch (i) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                yg8 yg8Var = ((ni8) ((ec8) ko8Var).y).C;
                ni8.g(yg8Var);
                eo7.Z(yg8Var, sQLiteDatabase);
                break;
            default:
                yg8 yg8Var2 = ((ni8) ((og8) ko8Var).y).C;
                ni8.g(yg8Var2);
                eo7.Z(yg8Var2, sQLiteDatabase);
                break;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        int i3 = this.x;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onOpen(SQLiteDatabase sQLiteDatabase) {
        int i = this.x;
        ko8 ko8Var = this.y;
        switch (i) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                ni8 ni8Var = (ni8) ((ec8) ko8Var).y;
                yg8 yg8Var = ni8Var.C;
                ni8.g(yg8Var);
                eo7.Y(yg8Var, sQLiteDatabase, "events", "CREATE TABLE IF NOT EXISTS events ( app_id TEXT NOT NULL, name TEXT NOT NULL, lifetime_count INTEGER NOT NULL, current_bundle_count INTEGER NOT NULL, last_fire_timestamp INTEGER NOT NULL, PRIMARY KEY (app_id, name)) ;", "app_id,name,lifetime_count,current_bundle_count,last_fire_timestamp", ec8.D);
                yg8 yg8Var2 = ni8Var.C;
                ni8.g(yg8Var2);
                eo7.Y(yg8Var2, sQLiteDatabase, "events_snapshot", "CREATE TABLE IF NOT EXISTS events_snapshot ( app_id TEXT NOT NULL, name TEXT NOT NULL, lifetime_count INTEGER NOT NULL, current_bundle_count INTEGER NOT NULL, last_fire_timestamp INTEGER NOT NULL, last_bundled_timestamp INTEGER, last_bundled_day INTEGER, last_sampled_complex_event_id INTEGER, last_sampling_rate INTEGER, last_exempt_from_sampling INTEGER, current_session_count INTEGER, PRIMARY KEY (app_id, name)) ;", "app_id,name,lifetime_count,current_bundle_count,last_fire_timestamp,last_bundled_timestamp,last_bundled_day,last_sampled_complex_event_id,last_sampling_rate,last_exempt_from_sampling,current_session_count", null);
                ni8.g(yg8Var2);
                eo7.Y(yg8Var2, sQLiteDatabase, "conditional_properties", "CREATE TABLE IF NOT EXISTS conditional_properties ( app_id TEXT NOT NULL, origin TEXT NOT NULL, name TEXT NOT NULL, value BLOB NOT NULL, creation_timestamp INTEGER NOT NULL, active INTEGER NOT NULL, trigger_event_name TEXT, trigger_timeout INTEGER NOT NULL, timed_out_event BLOB,triggered_event BLOB, triggered_timestamp INTEGER NOT NULL, time_to_live INTEGER NOT NULL, expired_event BLOB, PRIMARY KEY (app_id, name)) ;", "app_id,origin,name,value,active,trigger_event_name,trigger_timeout,creation_timestamp,timed_out_event,triggered_event,triggered_timestamp,time_to_live,expired_event", null);
                ni8.g(yg8Var2);
                eo7.Y(yg8Var2, sQLiteDatabase, "user_attributes", "CREATE TABLE IF NOT EXISTS user_attributes ( app_id TEXT NOT NULL, name TEXT NOT NULL, set_timestamp INTEGER NOT NULL, value BLOB NOT NULL, PRIMARY KEY (app_id, name)) ;", "app_id,name,set_timestamp,value", ec8.F);
                ni8.g(yg8Var2);
                eo7.Y(yg8Var2, sQLiteDatabase, "apps", "CREATE TABLE IF NOT EXISTS apps ( app_id TEXT NOT NULL, app_instance_id TEXT, gmp_app_id TEXT, resettable_device_id_hash TEXT, last_bundle_index INTEGER NOT NULL, last_bundle_end_timestamp INTEGER NOT NULL, PRIMARY KEY (app_id)) ;", "app_id,app_instance_id,gmp_app_id,resettable_device_id_hash,last_bundle_index,last_bundle_end_timestamp", ec8.G);
                ni8.g(yg8Var2);
                eo7.Y(yg8Var2, sQLiteDatabase, "queue", "CREATE TABLE IF NOT EXISTS queue ( app_id TEXT NOT NULL, bundle_end_timestamp INTEGER NOT NULL, data BLOB NOT NULL);", "app_id,bundle_end_timestamp,data", ec8.I);
                ni8.g(yg8Var2);
                eo7.Y(yg8Var2, sQLiteDatabase, "raw_events_metadata", "CREATE TABLE IF NOT EXISTS raw_events_metadata ( app_id TEXT NOT NULL, metadata_fingerprint INTEGER NOT NULL, metadata BLOB NOT NULL, PRIMARY KEY (app_id, metadata_fingerprint));", "app_id,metadata_fingerprint,metadata", null);
                ni8.g(yg8Var2);
                eo7.Y(yg8Var2, sQLiteDatabase, "raw_events", "CREATE TABLE IF NOT EXISTS raw_events ( app_id TEXT NOT NULL, name TEXT NOT NULL, timestamp INTEGER NOT NULL, metadata_fingerprint INTEGER NOT NULL, data BLOB NOT NULL);", "app_id,name,timestamp,metadata_fingerprint,data", ec8.H);
                ni8.g(yg8Var2);
                eo7.Y(yg8Var2, sQLiteDatabase, "event_filters", "CREATE TABLE IF NOT EXISTS event_filters ( app_id TEXT NOT NULL, audience_id INTEGER NOT NULL, filter_id INTEGER NOT NULL, event_name TEXT NOT NULL, data BLOB NOT NULL, PRIMARY KEY (app_id, event_name, audience_id, filter_id));", "app_id,audience_id,filter_id,event_name,data", ec8.J);
                ni8.g(yg8Var2);
                eo7.Y(yg8Var2, sQLiteDatabase, "property_filters", "CREATE TABLE IF NOT EXISTS property_filters ( app_id TEXT NOT NULL, audience_id INTEGER NOT NULL, filter_id INTEGER NOT NULL, property_name TEXT NOT NULL, data BLOB NOT NULL, PRIMARY KEY (app_id, property_name, audience_id, filter_id));", "app_id,audience_id,filter_id,property_name,data", ec8.K);
                ni8.g(yg8Var2);
                eo7.Y(yg8Var2, sQLiteDatabase, "audience_filter_values", "CREATE TABLE IF NOT EXISTS audience_filter_values ( app_id TEXT NOT NULL, audience_id INTEGER NOT NULL, current_results BLOB, PRIMARY KEY (app_id, audience_id));", "app_id,audience_id,current_results", null);
                ni8.g(yg8Var2);
                eo7.Y(yg8Var2, sQLiteDatabase, "app2", "CREATE TABLE IF NOT EXISTS app2 ( app_id TEXT NOT NULL, first_open_count INTEGER NOT NULL, PRIMARY KEY (app_id));", "app_id,first_open_count", ec8.L);
                ni8.g(yg8Var2);
                eo7.Y(yg8Var2, sQLiteDatabase, "main_event_params", "CREATE TABLE IF NOT EXISTS main_event_params ( app_id TEXT NOT NULL, event_id TEXT NOT NULL, children_to_process INTEGER NOT NULL, main_event BLOB NOT NULL, PRIMARY KEY (app_id));", "app_id,event_id,children_to_process,main_event", null);
                ni8.g(yg8Var2);
                eo7.Y(yg8Var2, sQLiteDatabase, "default_event_params", "CREATE TABLE IF NOT EXISTS default_event_params ( app_id TEXT NOT NULL, parameters BLOB NOT NULL, PRIMARY KEY (app_id));", "app_id,parameters", null);
                ni8.g(yg8Var2);
                eo7.Y(yg8Var2, sQLiteDatabase, "consent_settings", "CREATE TABLE IF NOT EXISTS consent_settings ( app_id TEXT NOT NULL, consent_state TEXT NOT NULL, PRIMARY KEY (app_id));", "app_id,consent_state", ec8.M);
                mq8.a();
                ni8.g(yg8Var2);
                eo7.Y(yg8Var2, sQLiteDatabase, "trigger_uris", "CREATE TABLE IF NOT EXISTS trigger_uris ( app_id TEXT NOT NULL, trigger_uri TEXT NOT NULL, timestamp_millis INTEGER NOT NULL, source INTEGER NOT NULL);", "app_id,trigger_uri,source,timestamp_millis", ec8.N);
                ni8.g(yg8Var2);
                eo7.Y(yg8Var2, sQLiteDatabase, "upload_queue", "CREATE TABLE IF NOT EXISTS upload_queue ( app_id TEXT NOT NULL, upload_uri TEXT NOT NULL, upload_headers TEXT NOT NULL, upload_type INTEGER NOT NULL, measurement_batch BLOB NOT NULL, retry_count INTEGER NOT NULL, creation_timestamp INTEGER NOT NULL );", "app_id,upload_uri,upload_headers,upload_type,measurement_batch,retry_count,creation_timestamp", ec8.E);
                ni8.g(yg8Var2);
                eo7.Y(yg8Var2, sQLiteDatabase, "no_data_mode_events", "CREATE TABLE IF NOT EXISTS no_data_mode_events ( app_id TEXT NOT NULL, name TEXT NOT NULL, data BLOB NOT NULL, timestamp_millis INTEGER NOT NULL);", "app_id,name,data,timestamp_millis", null);
                break;
            default:
                yg8 yg8Var3 = ((ni8) ((og8) ko8Var).y).C;
                ni8.g(yg8Var3);
                eo7.Y(yg8Var3, sQLiteDatabase, "messages", "create table if not exists messages ( type INTEGER NOT NULL, entry BLOB NOT NULL)", "type,entry", og8.C);
                break;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        int i3 = this.x;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public cc8(og8 og8Var, Context context) {
        this(context, "google_app_measurement_local.db");
        this.x = 1;
        this.y = og8Var;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public cc8(ec8 ec8Var, Context context) {
        this(context, "google_app_measurement.db");
        this.x = 0;
        this.y = ec8Var;
    }

    private final void e(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }

    private final void i(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }

    private final void p(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }

    private final void q(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }
}
