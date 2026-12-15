package defpackage;

import expo.modules.appmetrics.storage.MetricsDatabase_Impl;
import expo.modules.notifications.notifications.presentation.builders.ExpoNotificationBuilder;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class fe4 extends kx {
    public final /* synthetic */ MetricsDatabase_Impl d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fe4(MetricsDatabase_Impl metricsDatabase_Impl) {
        super("0cc0ddc256082f15861e061846d22bc5", 18, "a6970f879d04cec4120946cb614ccd95");
        this.d = metricsDatabase_Impl;
    }

    public final void e(w76 w76Var) {
        w76Var.getClass();
        v05.K(w76Var, "CREATE TABLE IF NOT EXISTS `metrics` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `sessionId` TEXT NOT NULL, `timestamp` TEXT NOT NULL, `category` TEXT NOT NULL, `name` TEXT NOT NULL, `value` REAL NOT NULL, `routeName` TEXT, `updateId` TEXT, `params` TEXT, FOREIGN KEY(`sessionId`) REFERENCES `sessions`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        v05.K(w76Var, "CREATE INDEX IF NOT EXISTS `index_metrics_sessionId` ON `metrics` (`sessionId`)");
        v05.K(w76Var, "CREATE TABLE IF NOT EXISTS `logs` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `sessionId` TEXT NOT NULL, `timestamp` TEXT NOT NULL, `name` TEXT NOT NULL, `body` TEXT, `severity` TEXT NOT NULL, `attributes` TEXT, `droppedAttributesCount` INTEGER NOT NULL, FOREIGN KEY(`sessionId`) REFERENCES `sessions`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        v05.K(w76Var, "CREATE INDEX IF NOT EXISTS `index_logs_sessionId` ON `logs` (`sessionId`)");
        v05.K(w76Var, "CREATE TABLE IF NOT EXISTS `sessions` (`id` TEXT NOT NULL, `startTimestamp` TEXT NOT NULL, `endTimestamp` TEXT, `isActive` INTEGER NOT NULL, `environment` TEXT, `appName` TEXT, `appIdentifier` TEXT, `appVersion` TEXT, `appBuildNumber` TEXT, `appUpdateId` TEXT, `appUpdateRuntimeVersion` TEXT, `appUpdateRequestHeaders` TEXT, `appEasBuildId` TEXT, `deviceOs` TEXT, `deviceOsVersion` TEXT, `deviceModel` TEXT, `deviceName` TEXT, `expoSdkVersion` TEXT, `reactNativeVersion` TEXT, `clientVersion` TEXT, `languageTag` TEXT, PRIMARY KEY(`id`))");
        v05.K(w76Var, "CREATE TABLE IF NOT EXISTS `crash_reports` (`id` TEXT NOT NULL, `sessionId` TEXT, `payload` TEXT NOT NULL, `createdAt` TEXT NOT NULL, PRIMARY KEY(`id`), FOREIGN KEY(`sessionId`) REFERENCES `sessions`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        v05.K(w76Var, "CREATE UNIQUE INDEX IF NOT EXISTS `index_crash_reports_sessionId` ON `crash_reports` (`sessionId`)");
        v05.K(w76Var, "CREATE TABLE IF NOT EXISTS `spans` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `sessionId` TEXT NOT NULL, `traceId` TEXT NOT NULL, `spanId` TEXT NOT NULL, `parentSpanId` TEXT, `name` TEXT NOT NULL, `kind` INTEGER NOT NULL, `startTimestampMs` INTEGER NOT NULL, `endTimestampMs` INTEGER NOT NULL, `statusCode` INTEGER, `statusMessage` TEXT, `attributes` TEXT, `events` TEXT, FOREIGN KEY(`sessionId`) REFERENCES `sessions`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        v05.K(w76Var, "CREATE INDEX IF NOT EXISTS `index_spans_sessionId` ON `spans` (`sessionId`)");
        v05.K(w76Var, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        v05.K(w76Var, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '0cc0ddc256082f15861e061846d22bc5')");
    }

    public final void g(w76 w76Var) {
        w76Var.getClass();
        v05.K(w76Var, "DROP TABLE IF EXISTS `metrics`");
        v05.K(w76Var, "DROP TABLE IF EXISTS `logs`");
        v05.K(w76Var, "DROP TABLE IF EXISTS `sessions`");
        v05.K(w76Var, "DROP TABLE IF EXISTS `crash_reports`");
        v05.K(w76Var, "DROP TABLE IF EXISTS `spans`");
    }

    public final void v(w76 w76Var) {
        w76Var.getClass();
    }

    public final void w(w76 w76Var) {
        w76Var.getClass();
        v05.K(w76Var, "PRAGMA foreign_keys = ON");
        this.d.r(w76Var);
    }

    public final void x(w76 w76Var) {
        w76Var.getClass();
    }

    public final void y(w76 w76Var) {
        w76Var.getClass();
        g07.k(w76Var);
    }

    public final y8 z(w76 w76Var) {
        w76Var.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("id", new b67(1, 1, "id", "INTEGER", null, true));
        linkedHashMap.put("sessionId", new b67(0, 1, "sessionId", "TEXT", null, true));
        linkedHashMap.put("timestamp", new b67(0, 1, "timestamp", "TEXT", null, true));
        linkedHashMap.put("category", new b67(0, 1, "category", "TEXT", null, true));
        linkedHashMap.put("name", new b67(0, 1, "name", "TEXT", null, true));
        linkedHashMap.put("value", new b67(0, 1, "value", "REAL", null, true));
        linkedHashMap.put("routeName", new b67(0, 1, "routeName", "TEXT", null, false));
        linkedHashMap.put("updateId", new b67(0, 1, "updateId", "TEXT", null, false));
        linkedHashMap.put("params", new b67(0, 1, "params", "TEXT", null, false));
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(new c67("sessions", "CASCADE", "NO ACTION", hl0.S("sessionId"), hl0.S("id")));
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        linkedHashSet2.add(new d67("index_metrics_sessionId", false, hl0.S("sessionId"), hl0.S("ASC")));
        e67 e67Var = new e67("metrics", linkedHashMap, linkedHashSet, linkedHashSet2);
        e67 e67VarK = ej2.K(w76Var, "metrics");
        if (!e67Var.equals(e67VarK)) {
            return new y8(false, "metrics(expo.modules.appmetrics.storage.Metric).\n Expected:\n" + e67Var + "\n Found:\n" + e67VarK, 1);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("id", new b67(1, 1, "id", "INTEGER", null, true));
        linkedHashMap2.put("sessionId", new b67(0, 1, "sessionId", "TEXT", null, true));
        linkedHashMap2.put("timestamp", new b67(0, 1, "timestamp", "TEXT", null, true));
        linkedHashMap2.put("name", new b67(0, 1, "name", "TEXT", null, true));
        linkedHashMap2.put(ExpoNotificationBuilder.EXTRAS_BODY_KEY, new b67(0, 1, ExpoNotificationBuilder.EXTRAS_BODY_KEY, "TEXT", null, false));
        linkedHashMap2.put("severity", new b67(0, 1, "severity", "TEXT", null, true));
        linkedHashMap2.put("attributes", new b67(0, 1, "attributes", "TEXT", null, false));
        linkedHashMap2.put("droppedAttributesCount", new b67(0, 1, "droppedAttributesCount", "INTEGER", null, true));
        LinkedHashSet linkedHashSet3 = new LinkedHashSet();
        linkedHashSet3.add(new c67("sessions", "CASCADE", "NO ACTION", hl0.S("sessionId"), hl0.S("id")));
        LinkedHashSet linkedHashSet4 = new LinkedHashSet();
        linkedHashSet4.add(new d67("index_logs_sessionId", false, hl0.S("sessionId"), hl0.S("ASC")));
        e67 e67Var2 = new e67("logs", linkedHashMap2, linkedHashSet3, linkedHashSet4);
        e67 e67VarK2 = ej2.K(w76Var, "logs");
        if (!e67Var2.equals(e67VarK2)) {
            return new y8(false, "logs(expo.modules.appmetrics.storage.LogRecord).\n Expected:\n" + e67Var2 + "\n Found:\n" + e67VarK2, 1);
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        linkedHashMap3.put("id", new b67(1, 1, "id", "TEXT", null, true));
        linkedHashMap3.put("startTimestamp", new b67(0, 1, "startTimestamp", "TEXT", null, true));
        linkedHashMap3.put("endTimestamp", new b67(0, 1, "endTimestamp", "TEXT", null, false));
        linkedHashMap3.put("isActive", new b67(0, 1, "isActive", "INTEGER", null, true));
        linkedHashMap3.put("environment", new b67(0, 1, "environment", "TEXT", null, false));
        linkedHashMap3.put("appName", new b67(0, 1, "appName", "TEXT", null, false));
        linkedHashMap3.put("appIdentifier", new b67(0, 1, "appIdentifier", "TEXT", null, false));
        linkedHashMap3.put("appVersion", new b67(0, 1, "appVersion", "TEXT", null, false));
        linkedHashMap3.put("appBuildNumber", new b67(0, 1, "appBuildNumber", "TEXT", null, false));
        linkedHashMap3.put("appUpdateId", new b67(0, 1, "appUpdateId", "TEXT", null, false));
        linkedHashMap3.put("appUpdateRuntimeVersion", new b67(0, 1, "appUpdateRuntimeVersion", "TEXT", null, false));
        linkedHashMap3.put("appUpdateRequestHeaders", new b67(0, 1, "appUpdateRequestHeaders", "TEXT", null, false));
        linkedHashMap3.put("appEasBuildId", new b67(0, 1, "appEasBuildId", "TEXT", null, false));
        linkedHashMap3.put("deviceOs", new b67(0, 1, "deviceOs", "TEXT", null, false));
        linkedHashMap3.put("deviceOsVersion", new b67(0, 1, "deviceOsVersion", "TEXT", null, false));
        linkedHashMap3.put("deviceModel", new b67(0, 1, "deviceModel", "TEXT", null, false));
        linkedHashMap3.put("deviceName", new b67(0, 1, "deviceName", "TEXT", null, false));
        linkedHashMap3.put("expoSdkVersion", new b67(0, 1, "expoSdkVersion", "TEXT", null, false));
        linkedHashMap3.put("reactNativeVersion", new b67(0, 1, "reactNativeVersion", "TEXT", null, false));
        linkedHashMap3.put("clientVersion", new b67(0, 1, "clientVersion", "TEXT", null, false));
        linkedHashMap3.put("languageTag", new b67(0, 1, "languageTag", "TEXT", null, false));
        e67 e67Var3 = new e67("sessions", linkedHashMap3, new LinkedHashSet(), new LinkedHashSet());
        e67 e67VarK3 = ej2.K(w76Var, "sessions");
        if (!e67Var3.equals(e67VarK3)) {
            return new y8(false, "sessions(expo.modules.appmetrics.storage.Session).\n Expected:\n" + e67Var3 + "\n Found:\n" + e67VarK3, 1);
        }
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        linkedHashMap4.put("id", new b67(1, 1, "id", "TEXT", null, true));
        linkedHashMap4.put("sessionId", new b67(0, 1, "sessionId", "TEXT", null, false));
        linkedHashMap4.put("payload", new b67(0, 1, "payload", "TEXT", null, true));
        linkedHashMap4.put("createdAt", new b67(0, 1, "createdAt", "TEXT", null, true));
        LinkedHashSet linkedHashSet5 = new LinkedHashSet();
        linkedHashSet5.add(new c67("sessions", "CASCADE", "NO ACTION", hl0.S("sessionId"), hl0.S("id")));
        LinkedHashSet linkedHashSet6 = new LinkedHashSet();
        linkedHashSet6.add(new d67("index_crash_reports_sessionId", true, hl0.S("sessionId"), hl0.S("ASC")));
        e67 e67Var4 = new e67("crash_reports", linkedHashMap4, linkedHashSet5, linkedHashSet6);
        e67 e67VarK4 = ej2.K(w76Var, "crash_reports");
        if (!e67Var4.equals(e67VarK4)) {
            return new y8(false, "crash_reports(expo.modules.appmetrics.storage.CrashReportEntity).\n Expected:\n" + e67Var4 + "\n Found:\n" + e67VarK4, 1);
        }
        LinkedHashMap linkedHashMap5 = new LinkedHashMap();
        linkedHashMap5.put("id", new b67(1, 1, "id", "INTEGER", null, true));
        linkedHashMap5.put("sessionId", new b67(0, 1, "sessionId", "TEXT", null, true));
        linkedHashMap5.put("traceId", new b67(0, 1, "traceId", "TEXT", null, true));
        linkedHashMap5.put("spanId", new b67(0, 1, "spanId", "TEXT", null, true));
        linkedHashMap5.put("parentSpanId", new b67(0, 1, "parentSpanId", "TEXT", null, false));
        linkedHashMap5.put("name", new b67(0, 1, "name", "TEXT", null, true));
        linkedHashMap5.put("kind", new b67(0, 1, "kind", "INTEGER", null, true));
        linkedHashMap5.put("startTimestampMs", new b67(0, 1, "startTimestampMs", "INTEGER", null, true));
        linkedHashMap5.put("endTimestampMs", new b67(0, 1, "endTimestampMs", "INTEGER", null, true));
        linkedHashMap5.put("statusCode", new b67(0, 1, "statusCode", "INTEGER", null, false));
        linkedHashMap5.put("statusMessage", new b67(0, 1, "statusMessage", "TEXT", null, false));
        linkedHashMap5.put("attributes", new b67(0, 1, "attributes", "TEXT", null, false));
        linkedHashMap5.put("events", new b67(0, 1, "events", "TEXT", null, false));
        LinkedHashSet linkedHashSet7 = new LinkedHashSet();
        linkedHashSet7.add(new c67("sessions", "CASCADE", "NO ACTION", hl0.S("sessionId"), hl0.S("id")));
        LinkedHashSet linkedHashSet8 = new LinkedHashSet();
        linkedHashSet8.add(new d67("index_spans_sessionId", false, hl0.S("sessionId"), hl0.S("ASC")));
        e67 e67Var5 = new e67("spans", linkedHashMap5, linkedHashSet7, linkedHashSet8);
        e67 e67VarK5 = ej2.K(w76Var, "spans");
        if (e67Var5.equals(e67VarK5)) {
            return new y8(true, null, 1);
        }
        return new y8(false, "spans(expo.modules.appmetrics.storage.Span).\n Expected:\n" + e67Var5 + "\n Found:\n" + e67VarK5, 1);
    }
}
