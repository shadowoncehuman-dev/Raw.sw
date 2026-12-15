package defpackage;

import android.database.sqlite.SQLiteDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import expo.modules.notifications.service.NotificationsService;
import expo.modules.updates.db.UpdatesDatabase_Impl;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class go7 extends w50 {
    public final /* synthetic */ e66 A;
    public final /* synthetic */ int z = 1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public go7(UpdatesDatabase_Impl updatesDatabase_Impl) {
        super(13, 3);
        this.A = updatesDatabase_Impl;
    }

    public final void b(ti2 ti2Var) {
        switch (this.z) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                SQLiteDatabase sQLiteDatabase = ti2Var.x;
                sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `updates` (`id` BLOB NOT NULL, `commit_time` INTEGER NOT NULL, `runtime_version` TEXT NOT NULL, `scope_key` TEXT NOT NULL, `manifest` TEXT NOT NULL, `url` TEXT, `headers` TEXT, `launch_asset_id` INTEGER, `status` INTEGER NOT NULL, `keep` INTEGER NOT NULL, `last_accessed` INTEGER NOT NULL, `successful_launch_count` INTEGER NOT NULL DEFAULT 0, `failed_launch_count` INTEGER NOT NULL DEFAULT 0, PRIMARY KEY(`id`), FOREIGN KEY(`launch_asset_id`) REFERENCES `assets`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
                sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS `index_updates_launch_asset_id` ON `updates` (`launch_asset_id`)");
                sQLiteDatabase.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS `index_updates_scope_key_commit_time` ON `updates` (`scope_key`, `commit_time`)");
                sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `updates_assets` (`update_id` BLOB NOT NULL, `asset_id` INTEGER NOT NULL, PRIMARY KEY(`update_id`, `asset_id`), FOREIGN KEY(`update_id`) REFERENCES `updates`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE , FOREIGN KEY(`asset_id`) REFERENCES `assets`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
                sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS `index_updates_assets_asset_id` ON `updates_assets` (`asset_id`)");
                sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `assets` (`key` TEXT, `type` TEXT, `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `url` TEXT, `headers` TEXT, `extra_request_headers` TEXT, `metadata` TEXT, `download_time` INTEGER, `relative_path` TEXT, `hash` BLOB, `hash_type` INTEGER NOT NULL, `expected_hash` TEXT, `marked_for_deletion` INTEGER NOT NULL)");
                sQLiteDatabase.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS `index_assets_key` ON `assets` (`key`)");
                sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `json_data` (`key` TEXT NOT NULL, `value` TEXT NOT NULL, `last_updated` INTEGER NOT NULL, `scope_key` TEXT NOT NULL, `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)");
                sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS `index_json_data_scope_key` ON `json_data` (`scope_key`)");
                sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                sQLiteDatabase.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'f2331836f27deacc936e75b3f1a360bd')");
                break;
            default:
                SQLiteDatabase sQLiteDatabase2 = ti2Var.x;
                sQLiteDatabase2.execSQL("CREATE TABLE IF NOT EXISTS `Dependency` (`work_spec_id` TEXT NOT NULL, `prerequisite_id` TEXT NOT NULL, PRIMARY KEY(`work_spec_id`, `prerequisite_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE , FOREIGN KEY(`prerequisite_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
                sQLiteDatabase2.execSQL("CREATE INDEX IF NOT EXISTS `index_Dependency_work_spec_id` ON `Dependency` (`work_spec_id`)");
                sQLiteDatabase2.execSQL("CREATE INDEX IF NOT EXISTS `index_Dependency_prerequisite_id` ON `Dependency` (`prerequisite_id`)");
                sQLiteDatabase2.execSQL("CREATE TABLE IF NOT EXISTS `WorkSpec` (`id` TEXT NOT NULL, `state` INTEGER NOT NULL, `worker_class_name` TEXT NOT NULL, `input_merger_class_name` TEXT NOT NULL, `input` BLOB NOT NULL, `output` BLOB NOT NULL, `initial_delay` INTEGER NOT NULL, `interval_duration` INTEGER NOT NULL, `flex_duration` INTEGER NOT NULL, `run_attempt_count` INTEGER NOT NULL, `backoff_policy` INTEGER NOT NULL, `backoff_delay_duration` INTEGER NOT NULL, `last_enqueue_time` INTEGER NOT NULL DEFAULT -1, `minimum_retention_duration` INTEGER NOT NULL, `schedule_requested_at` INTEGER NOT NULL, `run_in_foreground` INTEGER NOT NULL, `out_of_quota_policy` INTEGER NOT NULL, `period_count` INTEGER NOT NULL DEFAULT 0, `generation` INTEGER NOT NULL DEFAULT 0, `next_schedule_time_override` INTEGER NOT NULL DEFAULT 9223372036854775807, `next_schedule_time_override_generation` INTEGER NOT NULL DEFAULT 0, `stop_reason` INTEGER NOT NULL DEFAULT -256, `required_network_type` INTEGER NOT NULL, `requires_charging` INTEGER NOT NULL, `requires_device_idle` INTEGER NOT NULL, `requires_battery_not_low` INTEGER NOT NULL, `requires_storage_not_low` INTEGER NOT NULL, `trigger_content_update_delay` INTEGER NOT NULL, `trigger_max_content_delay` INTEGER NOT NULL, `content_uri_triggers` BLOB NOT NULL, PRIMARY KEY(`id`))");
                sQLiteDatabase2.execSQL("CREATE INDEX IF NOT EXISTS `index_WorkSpec_schedule_requested_at` ON `WorkSpec` (`schedule_requested_at`)");
                sQLiteDatabase2.execSQL("CREATE INDEX IF NOT EXISTS `index_WorkSpec_last_enqueue_time` ON `WorkSpec` (`last_enqueue_time`)");
                sQLiteDatabase2.execSQL("CREATE TABLE IF NOT EXISTS `WorkTag` (`tag` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`tag`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
                sQLiteDatabase2.execSQL("CREATE INDEX IF NOT EXISTS `index_WorkTag_work_spec_id` ON `WorkTag` (`work_spec_id`)");
                sQLiteDatabase2.execSQL("CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `generation` INTEGER NOT NULL DEFAULT 0, `system_id` INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`, `generation`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
                sQLiteDatabase2.execSQL("CREATE TABLE IF NOT EXISTS `WorkName` (`name` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`name`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
                sQLiteDatabase2.execSQL("CREATE INDEX IF NOT EXISTS `index_WorkName_work_spec_id` ON `WorkName` (`work_spec_id`)");
                sQLiteDatabase2.execSQL("CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress` BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
                sQLiteDatabase2.execSQL("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
                sQLiteDatabase2.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                sQLiteDatabase2.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '7d73d21f1bd82c9e5268b6dcf9fde2cb')");
                break;
        }
    }

    public final void f(ti2 ti2Var) {
        switch (this.z) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                SQLiteDatabase sQLiteDatabase = ti2Var.x;
                sQLiteDatabase.execSQL("DROP TABLE IF EXISTS `updates`");
                sQLiteDatabase.execSQL("DROP TABLE IF EXISTS `updates_assets`");
                sQLiteDatabase.execSQL("DROP TABLE IF EXISTS `assets`");
                sQLiteDatabase.execSQL("DROP TABLE IF EXISTS `json_data`");
                break;
            default:
                SQLiteDatabase sQLiteDatabase2 = ti2Var.x;
                sQLiteDatabase2.execSQL("DROP TABLE IF EXISTS `Dependency`");
                sQLiteDatabase2.execSQL("DROP TABLE IF EXISTS `WorkSpec`");
                sQLiteDatabase2.execSQL("DROP TABLE IF EXISTS `WorkTag`");
                sQLiteDatabase2.execSQL("DROP TABLE IF EXISTS `SystemIdInfo`");
                sQLiteDatabase2.execSQL("DROP TABLE IF EXISTS `WorkName`");
                sQLiteDatabase2.execSQL("DROP TABLE IF EXISTS `WorkProgress`");
                sQLiteDatabase2.execSQL("DROP TABLE IF EXISTS `Preference`");
                break;
        }
    }

    public final void q(ti2 ti2Var) {
        int i = this.z;
    }

    public final void s(ti2 ti2Var) {
        int i = this.z;
        e66 e66Var = this.A;
        switch (i) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                ti2Var.x.execSQL("PRAGMA foreign_keys = ON");
                ((UpdatesDatabase_Impl) e66Var).r(new t37(ti2Var));
                break;
            default:
                ti2Var.x.execSQL("PRAGMA foreign_keys = ON");
                ((WorkDatabase_Impl) e66Var).r(new t37(ti2Var));
                break;
        }
    }

    public final void t(ti2 ti2Var) {
        int i = this.z;
    }

    public final void u(ti2 ti2Var) {
        switch (this.z) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                g07.k(new t37(ti2Var));
                break;
            default:
                g07.k(new t37(ti2Var));
                break;
        }
    }

    public final y8 w(ti2 ti2Var) {
        switch (this.z) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                HashMap map = new HashMap(13);
                map.put("id", new b67(1, 1, "id", "BLOB", null, true));
                map.put("commit_time", new b67(0, 1, "commit_time", "INTEGER", null, true));
                map.put("runtime_version", new b67(0, 1, "runtime_version", "TEXT", null, true));
                map.put("scope_key", new b67(0, 1, "scope_key", "TEXT", null, true));
                map.put("manifest", new b67(0, 1, "manifest", "TEXT", null, true));
                map.put("url", new b67(0, 1, "url", "TEXT", null, false));
                map.put("headers", new b67(0, 1, "headers", "TEXT", null, false));
                map.put("launch_asset_id", new b67(0, 1, "launch_asset_id", "INTEGER", null, false));
                map.put("status", new b67(0, 1, "status", "INTEGER", null, true));
                map.put("keep", new b67(0, 1, "keep", "INTEGER", null, true));
                map.put("last_accessed", new b67(0, 1, "last_accessed", "INTEGER", null, true));
                map.put("successful_launch_count", new b67(0, 1, "successful_launch_count", "INTEGER", "0", true));
                map.put("failed_launch_count", new b67(0, 1, "failed_launch_count", "INTEGER", "0", true));
                HashSet hashSet = new HashSet(1);
                hashSet.add(new c67("assets", "CASCADE", "NO ACTION", hl0.S("launch_asset_id"), hl0.S("id")));
                HashSet hashSet2 = new HashSet(2);
                hashSet2.add(new d67("index_updates_launch_asset_id", false, hl0.S("launch_asset_id"), hl0.S("ASC")));
                hashSet2.add(new d67("index_updates_scope_key_commit_time", true, hl0.T("scope_key", "commit_time"), hl0.T("ASC", "ASC")));
                e67 e67Var = new e67("updates", map, hashSet, hashSet2);
                e67 e67VarJ = ej2.J(ti2Var, "updates");
                if (!e67Var.equals(e67VarJ)) {
                    return new y8(false, "updates(expo.modules.updates.db.entity.UpdateEntity).\n Expected:\n" + e67Var + "\n Found:\n" + e67VarJ, 2);
                }
                HashMap map2 = new HashMap(2);
                map2.put("update_id", new b67(1, 1, "update_id", "BLOB", null, true));
                map2.put("asset_id", new b67(2, 1, "asset_id", "INTEGER", null, true));
                HashSet hashSet3 = new HashSet(2);
                hashSet3.add(new c67("updates", "CASCADE", "NO ACTION", hl0.S("update_id"), hl0.S("id")));
                hashSet3.add(new c67("assets", "CASCADE", "NO ACTION", hl0.S("asset_id"), hl0.S("id")));
                HashSet hashSet4 = new HashSet(1);
                hashSet4.add(new d67("index_updates_assets_asset_id", false, hl0.S("asset_id"), hl0.S("ASC")));
                e67 e67Var2 = new e67("updates_assets", map2, hashSet3, hashSet4);
                e67 e67VarJ2 = ej2.J(ti2Var, "updates_assets");
                if (!e67Var2.equals(e67VarJ2)) {
                    return new y8(false, "updates_assets(expo.modules.updates.db.entity.UpdateAssetEntity).\n Expected:\n" + e67Var2 + "\n Found:\n" + e67VarJ2, 2);
                }
                HashMap map3 = new HashMap(13);
                map3.put("key", new b67(0, 1, "key", "TEXT", null, false));
                map3.put(NotificationsService.EVENT_TYPE_KEY, new b67(0, 1, NotificationsService.EVENT_TYPE_KEY, "TEXT", null, false));
                map3.put("id", new b67(1, 1, "id", "INTEGER", null, true));
                map3.put("url", new b67(0, 1, "url", "TEXT", null, false));
                map3.put("headers", new b67(0, 1, "headers", "TEXT", null, false));
                map3.put("extra_request_headers", new b67(0, 1, "extra_request_headers", "TEXT", null, false));
                map3.put("metadata", new b67(0, 1, "metadata", "TEXT", null, false));
                map3.put("download_time", new b67(0, 1, "download_time", "INTEGER", null, false));
                map3.put("relative_path", new b67(0, 1, "relative_path", "TEXT", null, false));
                map3.put("hash", new b67(0, 1, "hash", "BLOB", null, false));
                map3.put("hash_type", new b67(0, 1, "hash_type", "INTEGER", null, true));
                map3.put("expected_hash", new b67(0, 1, "expected_hash", "TEXT", null, false));
                map3.put("marked_for_deletion", new b67(0, 1, "marked_for_deletion", "INTEGER", null, true));
                HashSet hashSet5 = new HashSet(0);
                HashSet hashSet6 = new HashSet(1);
                hashSet6.add(new d67("index_assets_key", true, hl0.S("key"), hl0.S("ASC")));
                e67 e67Var3 = new e67("assets", map3, hashSet5, hashSet6);
                e67 e67VarJ3 = ej2.J(ti2Var, "assets");
                if (!e67Var3.equals(e67VarJ3)) {
                    return new y8(false, "assets(expo.modules.updates.db.entity.AssetEntity).\n Expected:\n" + e67Var3 + "\n Found:\n" + e67VarJ3, 2);
                }
                HashMap map4 = new HashMap(5);
                map4.put("key", new b67(0, 1, "key", "TEXT", null, true));
                map4.put("value", new b67(0, 1, "value", "TEXT", null, true));
                map4.put("last_updated", new b67(0, 1, "last_updated", "INTEGER", null, true));
                map4.put("scope_key", new b67(0, 1, "scope_key", "TEXT", null, true));
                map4.put("id", new b67(1, 1, "id", "INTEGER", null, true));
                HashSet hashSet7 = new HashSet(0);
                HashSet hashSet8 = new HashSet(1);
                hashSet8.add(new d67("index_json_data_scope_key", false, hl0.S("scope_key"), hl0.S("ASC")));
                e67 e67Var4 = new e67("json_data", map4, hashSet7, hashSet8);
                e67 e67VarJ4 = ej2.J(ti2Var, "json_data");
                if (e67Var4.equals(e67VarJ4)) {
                    return new y8(true, null, 2);
                }
                return new y8(false, "json_data(expo.modules.updates.db.entity.JSONDataEntity).\n Expected:\n" + e67Var4 + "\n Found:\n" + e67VarJ4, 2);
            default:
                HashMap map5 = new HashMap(2);
                map5.put("work_spec_id", new b67(1, 1, "work_spec_id", "TEXT", null, true));
                map5.put("prerequisite_id", new b67(2, 1, "prerequisite_id", "TEXT", null, true));
                HashSet hashSet9 = new HashSet(2);
                hashSet9.add(new c67("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
                hashSet9.add(new c67("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("prerequisite_id"), Arrays.asList("id")));
                HashSet hashSet10 = new HashSet(2);
                hashSet10.add(new d67("index_Dependency_work_spec_id", false, Arrays.asList("work_spec_id"), Arrays.asList("ASC")));
                hashSet10.add(new d67("index_Dependency_prerequisite_id", false, Arrays.asList("prerequisite_id"), Arrays.asList("ASC")));
                e67 e67Var5 = new e67("Dependency", map5, hashSet9, hashSet10);
                e67 e67VarJ5 = ej2.J(ti2Var, "Dependency");
                if (!e67Var5.equals(e67VarJ5)) {
                    return new y8(false, "Dependency(androidx.work.impl.model.Dependency).\n Expected:\n" + e67Var5 + "\n Found:\n" + e67VarJ5, 2);
                }
                HashMap map6 = new HashMap(30);
                map6.put("id", new b67(1, 1, "id", "TEXT", null, true));
                map6.put("state", new b67(0, 1, "state", "INTEGER", null, true));
                map6.put("worker_class_name", new b67(0, 1, "worker_class_name", "TEXT", null, true));
                map6.put("input_merger_class_name", new b67(0, 1, "input_merger_class_name", "TEXT", null, true));
                map6.put("input", new b67(0, 1, "input", "BLOB", null, true));
                map6.put("output", new b67(0, 1, "output", "BLOB", null, true));
                map6.put("initial_delay", new b67(0, 1, "initial_delay", "INTEGER", null, true));
                map6.put("interval_duration", new b67(0, 1, "interval_duration", "INTEGER", null, true));
                map6.put("flex_duration", new b67(0, 1, "flex_duration", "INTEGER", null, true));
                map6.put("run_attempt_count", new b67(0, 1, "run_attempt_count", "INTEGER", null, true));
                map6.put("backoff_policy", new b67(0, 1, "backoff_policy", "INTEGER", null, true));
                map6.put("backoff_delay_duration", new b67(0, 1, "backoff_delay_duration", "INTEGER", null, true));
                map6.put("last_enqueue_time", new b67(0, 1, "last_enqueue_time", "INTEGER", "-1", true));
                map6.put("minimum_retention_duration", new b67(0, 1, "minimum_retention_duration", "INTEGER", null, true));
                map6.put("schedule_requested_at", new b67(0, 1, "schedule_requested_at", "INTEGER", null, true));
                map6.put("run_in_foreground", new b67(0, 1, "run_in_foreground", "INTEGER", null, true));
                map6.put("out_of_quota_policy", new b67(0, 1, "out_of_quota_policy", "INTEGER", null, true));
                map6.put("period_count", new b67(0, 1, "period_count", "INTEGER", "0", true));
                map6.put("generation", new b67(0, 1, "generation", "INTEGER", "0", true));
                map6.put("next_schedule_time_override", new b67(0, 1, "next_schedule_time_override", "INTEGER", "9223372036854775807", true));
                map6.put("next_schedule_time_override_generation", new b67(0, 1, "next_schedule_time_override_generation", "INTEGER", "0", true));
                map6.put("stop_reason", new b67(0, 1, "stop_reason", "INTEGER", "-256", true));
                map6.put("required_network_type", new b67(0, 1, "required_network_type", "INTEGER", null, true));
                map6.put("requires_charging", new b67(0, 1, "requires_charging", "INTEGER", null, true));
                map6.put("requires_device_idle", new b67(0, 1, "requires_device_idle", "INTEGER", null, true));
                map6.put("requires_battery_not_low", new b67(0, 1, "requires_battery_not_low", "INTEGER", null, true));
                map6.put("requires_storage_not_low", new b67(0, 1, "requires_storage_not_low", "INTEGER", null, true));
                map6.put("trigger_content_update_delay", new b67(0, 1, "trigger_content_update_delay", "INTEGER", null, true));
                map6.put("trigger_max_content_delay", new b67(0, 1, "trigger_max_content_delay", "INTEGER", null, true));
                map6.put("content_uri_triggers", new b67(0, 1, "content_uri_triggers", "BLOB", null, true));
                HashSet hashSet11 = new HashSet(0);
                HashSet hashSet12 = new HashSet(2);
                hashSet12.add(new d67("index_WorkSpec_schedule_requested_at", false, Arrays.asList("schedule_requested_at"), Arrays.asList("ASC")));
                hashSet12.add(new d67("index_WorkSpec_last_enqueue_time", false, Arrays.asList("last_enqueue_time"), Arrays.asList("ASC")));
                e67 e67Var6 = new e67("WorkSpec", map6, hashSet11, hashSet12);
                e67 e67VarJ6 = ej2.J(ti2Var, "WorkSpec");
                if (!e67Var6.equals(e67VarJ6)) {
                    return new y8(false, "WorkSpec(androidx.work.impl.model.WorkSpec).\n Expected:\n" + e67Var6 + "\n Found:\n" + e67VarJ6, 2);
                }
                HashMap map7 = new HashMap(2);
                map7.put("tag", new b67(1, 1, "tag", "TEXT", null, true));
                map7.put("work_spec_id", new b67(2, 1, "work_spec_id", "TEXT", null, true));
                HashSet hashSet13 = new HashSet(1);
                hashSet13.add(new c67("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
                HashSet hashSet14 = new HashSet(1);
                hashSet14.add(new d67("index_WorkTag_work_spec_id", false, Arrays.asList("work_spec_id"), Arrays.asList("ASC")));
                e67 e67Var7 = new e67("WorkTag", map7, hashSet13, hashSet14);
                e67 e67VarJ7 = ej2.J(ti2Var, "WorkTag");
                if (!e67Var7.equals(e67VarJ7)) {
                    return new y8(false, "WorkTag(androidx.work.impl.model.WorkTag).\n Expected:\n" + e67Var7 + "\n Found:\n" + e67VarJ7, 2);
                }
                HashMap map8 = new HashMap(3);
                map8.put("work_spec_id", new b67(1, 1, "work_spec_id", "TEXT", null, true));
                map8.put("generation", new b67(2, 1, "generation", "INTEGER", "0", true));
                map8.put("system_id", new b67(0, 1, "system_id", "INTEGER", null, true));
                HashSet hashSet15 = new HashSet(1);
                hashSet15.add(new c67("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
                e67 e67Var8 = new e67("SystemIdInfo", map8, hashSet15, new HashSet(0));
                e67 e67VarJ8 = ej2.J(ti2Var, "SystemIdInfo");
                if (!e67Var8.equals(e67VarJ8)) {
                    return new y8(false, "SystemIdInfo(androidx.work.impl.model.SystemIdInfo).\n Expected:\n" + e67Var8 + "\n Found:\n" + e67VarJ8, 2);
                }
                HashMap map9 = new HashMap(2);
                map9.put("name", new b67(1, 1, "name", "TEXT", null, true));
                map9.put("work_spec_id", new b67(2, 1, "work_spec_id", "TEXT", null, true));
                HashSet hashSet16 = new HashSet(1);
                hashSet16.add(new c67("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
                HashSet hashSet17 = new HashSet(1);
                hashSet17.add(new d67("index_WorkName_work_spec_id", false, Arrays.asList("work_spec_id"), Arrays.asList("ASC")));
                e67 e67Var9 = new e67("WorkName", map9, hashSet16, hashSet17);
                e67 e67VarJ9 = ej2.J(ti2Var, "WorkName");
                if (!e67Var9.equals(e67VarJ9)) {
                    return new y8(false, "WorkName(androidx.work.impl.model.WorkName).\n Expected:\n" + e67Var9 + "\n Found:\n" + e67VarJ9, 2);
                }
                HashMap map10 = new HashMap(2);
                map10.put("work_spec_id", new b67(1, 1, "work_spec_id", "TEXT", null, true));
                map10.put("progress", new b67(0, 1, "progress", "BLOB", null, true));
                HashSet hashSet18 = new HashSet(1);
                hashSet18.add(new c67("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
                e67 e67Var10 = new e67("WorkProgress", map10, hashSet18, new HashSet(0));
                e67 e67VarJ10 = ej2.J(ti2Var, "WorkProgress");
                if (!e67Var10.equals(e67VarJ10)) {
                    return new y8(false, "WorkProgress(androidx.work.impl.model.WorkProgress).\n Expected:\n" + e67Var10 + "\n Found:\n" + e67VarJ10, 2);
                }
                HashMap map11 = new HashMap(2);
                map11.put("key", new b67(1, 1, "key", "TEXT", null, true));
                map11.put("long_value", new b67(0, 1, "long_value", "INTEGER", null, false));
                e67 e67Var11 = new e67("Preference", map11, new HashSet(0), new HashSet(0));
                e67 e67VarJ11 = ej2.J(ti2Var, "Preference");
                if (e67Var11.equals(e67VarJ11)) {
                    return new y8(true, null, 2);
                }
                return new y8(false, "Preference(androidx.work.impl.model.Preference).\n Expected:\n" + e67Var11 + "\n Found:\n" + e67VarJ11, 2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public go7(WorkDatabase_Impl workDatabase_Impl) {
        super(20, 3);
        this.A = workDatabase_Impl;
    }

    private final void A(ti2 ti2Var) {
    }

    private final void x(ti2 ti2Var) {
    }

    private final void y(ti2 ti2Var) {
    }

    private final void z(ti2 ti2Var) {
    }
}
