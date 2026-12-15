package defpackage;

import android.os.Bundle;
import expo.modules.kotlin.jni.JavaScriptTypedArray;
import expo.modules.notifications.UtilsKt;
import expo.modules.video.records.VideoSource;
import io.github.expo.modules.v2.modules.ModuleBuilder;
import io.github.expo.modules.v2.sharedobjects.SharedObjectRegistry;
import java.io.File;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class kj6 implements Function1 {
    public final /* synthetic */ int x;

    public /* synthetic */ kj6(fi7 fi7Var) {
        this.x = 12;
    }

    public final Object invoke(Object obj) throws Exception {
        Long lValueOf = null;
        switch (this.x) {
            case 0:
                dj6 dj6Var = (dj6) obj;
                dj6Var.getClass();
                return dj6Var.iterator();
            case 1:
                return obj;
            case 2:
                return Boolean.valueOf(obj == null);
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                w76 w76Var = (w76) obj;
                w76Var.getClass();
                j86 j86VarB0 = w76Var.B0("DELETE FROM sessions");
                try {
                    j86VarB0.v0();
                    return Unit.INSTANCE;
                } finally {
                    j86VarB0.close();
                }
            case 4:
                return SharedObjectRegistry.b((ModuleBuilder) obj);
            case 5:
                return SharedObjectRegistry.a((Class) obj);
            case 6:
                return Float.valueOf(0.0f);
            case 7:
                Long l = (Long) obj;
                l.longValue();
                return String.format("%016x", Arrays.copyOf(new Object[]{l}, 1));
            case 8:
                w76 w76Var2 = (w76) obj;
                w76Var2.getClass();
                j86 j86VarB1 = w76Var2.B0("SELECT MAX(id) FROM spans");
                try {
                    if (j86VarB1.v0() && !j86VarB1.isNull(0)) {
                        lValueOf = Long.valueOf(j86VarB1.getLong(0));
                        break;
                    }
                    return lValueOf;
                } finally {
                    j86VarB1.close();
                }
            case 9:
                j86 j86Var = (j86) obj;
                j86Var.getClass();
                return Boolean.valueOf(j86Var.v0());
            case 10:
                j86 j86Var2 = (j86) obj;
                j86Var2.getClass();
                fl6 fl6Var = new fl6();
                while (j86Var2.v0()) {
                    fl6Var.add(Integer.valueOf((int) j86Var2.getLong(0)));
                }
                return ml6.b(fl6Var);
            case 11:
                lh7 lh7Var = (lh7) obj;
                lh7Var.getClass();
                return lh7Var.toString();
            case 12:
                lk3 lk3Var = (lk3) obj;
                lk3Var.getClass();
                mk3 mk3Var = lk3Var.a;
                if (mk3Var == null) {
                    return "*";
                }
                fk3 fk3Var = lk3Var.b;
                fi7 fi7Var = fk3Var instanceof fi7 ? (fi7) fk3Var : null;
                String strA = fi7Var != null ? fi7Var.a(true) : String.valueOf(fk3Var);
                int iOrdinal = mk3Var.ordinal();
                if (iOrdinal == 0) {
                    return strA;
                }
                if (iOrdinal == 1) {
                    return "in ".concat(strA);
                }
                if (iOrdinal == 2) {
                    return "out ".concat(strA);
                }
                c82.b();
                return null;
            case 13:
                JavaScriptTypedArray javaScriptTypedArray = (JavaScriptTypedArray) obj;
                javaScriptTypedArray.getClass();
                return javaScriptTypedArray;
            case 14:
                ti2 ti2Var = (ti2) obj;
                ti2Var.getClass();
                ti2Var.w("UPDATE `assets` SET `expected_hash` = NULL");
                return Unit.INSTANCE;
            case 15:
                ti2 ti2Var2 = (ti2) obj;
                ti2Var2.getClass();
                ti2Var2.w("CREATE TABLE `new_updates` (`id` BLOB NOT NULL, `scope_key` TEXT NOT NULL, `commit_time` INTEGER NOT NULL, `runtime_version` TEXT NOT NULL, `launch_asset_id` INTEGER, `manifest` TEXT NOT NULL, `status` INTEGER NOT NULL, `keep` INTEGER NOT NULL, `last_accessed` INTEGER NOT NULL, `successful_launch_count` INTEGER NOT NULL DEFAULT 0, `failed_launch_count` INTEGER NOT NULL DEFAULT 0, PRIMARY KEY(`id`), FOREIGN KEY(`launch_asset_id`) REFERENCES `assets`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
                ti2Var2.w("INSERT INTO `new_updates` (`id`, `scope_key`, `commit_time`, `runtime_version`, `launch_asset_id`, `manifest`, `status`, `keep`, `last_accessed`, `successful_launch_count`, `failed_launch_count`) SELECT `id`, `scope_key`, `commit_time`, `runtime_version`, `launch_asset_id`, `manifest`, `status`, `keep`, `last_accessed`, `successful_launch_count`, `failed_launch_count` FROM `updates` WHERE `manifest` IS NOT NULL");
                ti2Var2.w("DROP TABLE `updates`");
                ti2Var2.w("ALTER TABLE `new_updates` RENAME TO `updates`");
                ti2Var2.w("CREATE INDEX `index_updates_launch_asset_id` ON `updates` (`launch_asset_id`)");
                ti2Var2.w("CREATE UNIQUE INDEX `index_updates_scope_key_commit_time` ON `updates` (`scope_key`, `commit_time`)");
                return Unit.INSTANCE;
            case 16:
                ti2 ti2Var3 = (ti2) obj;
                ti2Var3.getClass();
                ti2Var3.w("ALTER TABLE `updates` ADD COLUMN `url` TEXT");
                ti2Var3.w("ALTER TABLE `updates` ADD COLUMN `headers` TEXT");
                return Unit.INSTANCE;
            case 17:
                ti2 ti2Var4 = (ti2) obj;
                ti2Var4.getClass();
                ti2Var4.w("CREATE TABLE `new_assets` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `url` TEXT, `key` TEXT, `headers` TEXT, `type` TEXT NOT NULL, `metadata` TEXT, `download_time` INTEGER, `relative_path` TEXT, `hash` BLOB, `hash_type` INTEGER NOT NULL, `marked_for_deletion` INTEGER NOT NULL)");
                ti2Var4.w("INSERT INTO `new_assets` (`id`, `url`, `key`, `headers`, `type`, `metadata`, `download_time`, `relative_path`, `hash`, `hash_type`, `marked_for_deletion`) SELECT `id`, `url`, `key`, `headers`, `type`, `metadata`, `download_time`, `relative_path`, `hash`, `hash_type`, `marked_for_deletion` FROM `assets`");
                ti2Var4.w("DROP TABLE `assets`");
                ti2Var4.w("ALTER TABLE `new_assets` RENAME TO `assets`");
                ti2Var4.w("CREATE UNIQUE INDEX `index_assets_key` ON `assets` (`key`)");
                return Unit.INSTANCE;
            case 18:
                ti2 ti2Var5 = (ti2) obj;
                ti2Var5.getClass();
                ti2Var5.w("CREATE TABLE IF NOT EXISTS `new_assets` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `url` TEXT, `key` TEXT, `headers` TEXT, `type` TEXT, `metadata` TEXT, `download_time` INTEGER, `relative_path` TEXT, `hash` BLOB, `hash_type` INTEGER NOT NULL, `marked_for_deletion` INTEGER NOT NULL)");
                ti2Var5.w("INSERT INTO `new_assets` (`id`, `url`, `key`, `headers`, `type`, `metadata`, `download_time`, `relative_path`, `hash`, `hash_type`, `marked_for_deletion`) SELECT `id`, `url`, `key`, `headers`, `type`, `metadata`, `download_time`, `relative_path`, `hash`, `hash_type`, `marked_for_deletion` FROM `assets`");
                ti2Var5.w("DROP TABLE `assets`");
                ti2Var5.w("ALTER TABLE `new_assets` RENAME TO `assets`");
                ti2Var5.w("CREATE UNIQUE INDEX `index_assets_key` ON `assets` (`key`)");
                return Unit.INSTANCE;
            case 19:
                ti2 ti2Var6 = (ti2) obj;
                ti2Var6.getClass();
                ti2Var6.w("CREATE TABLE `new_updates` (`id` BLOB NOT NULL, `scope_key` TEXT NOT NULL, `commit_time` INTEGER NOT NULL, `runtime_version` TEXT NOT NULL, `launch_asset_id` INTEGER, `manifest` TEXT, `status` INTEGER NOT NULL, `keep` INTEGER NOT NULL, `last_accessed` INTEGER NOT NULL, `successful_launch_count` INTEGER NOT NULL DEFAULT 0, `failed_launch_count` INTEGER NOT NULL DEFAULT 0, PRIMARY KEY(`id`), FOREIGN KEY(`launch_asset_id`) REFERENCES `assets`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
                ti2Var6.w("INSERT INTO `new_updates` (`id`, `scope_key`, `commit_time`, `runtime_version`, `launch_asset_id`, `manifest`, `status`, `keep`, `last_accessed`, `successful_launch_count`, `failed_launch_count`) SELECT `id`, `scope_key`, `commit_time`, `runtime_version`, `launch_asset_id`, `manifest`, `status`, `keep`, `last_accessed`, 1 AS `successful_launch_count`, 0 AS `failed_launch_count` FROM `updates`");
                ti2Var6.w("DROP TABLE `updates`");
                ti2Var6.w("ALTER TABLE `new_updates` RENAME TO `updates`");
                ti2Var6.w("CREATE INDEX `index_updates_launch_asset_id` ON `updates` (`launch_asset_id`)");
                ti2Var6.w("CREATE UNIQUE INDEX `index_updates_scope_key_commit_time` ON `updates` (`scope_key`, `commit_time`)");
                return Unit.INSTANCE;
            case 20:
                ti2 ti2Var7 = (ti2) obj;
                ti2Var7.getClass();
                ti2Var7.w("ALTER TABLE `assets` ADD COLUMN `extra_request_headers` TEXT");
                return Unit.INSTANCE;
            case 21:
                ti2 ti2Var8 = (ti2) obj;
                ti2Var8.getClass();
                ti2Var8.w("ALTER TABLE `assets` ADD COLUMN `expected_hash` TEXT");
                return Unit.INSTANCE;
            case 22:
                return Boolean.valueOf(UtilsKt.a((Bundle) obj));
            case 23:
                File file = (File) obj;
                file.getClass();
                return Boolean.valueOf(file.isFile());
            case 24:
                return VideoSource.b((String) obj);
            case 25:
                return VideoSource.a((String) obj);
            default:
                o48 o48Var = (o48) obj;
                o48Var.getClass();
                return o48Var;
        }
    }

    public /* synthetic */ kj6(int i) {
        this.x = i;
    }
}
