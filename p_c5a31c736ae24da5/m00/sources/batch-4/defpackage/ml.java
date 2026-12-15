package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ml extends jg5 {
    public final /* synthetic */ int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ml(e66 e66Var, int i) {
        super(e66Var);
        this.e = i;
    }

    public final String b() {
        switch (this.e) {
            case 0:
                return "UPDATE updates SET launch_asset_id = ? WHERE id = ?;";
            case 1:
                return "UPDATE assets SET marked_for_deletion = 1;";
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                return "UPDATE assets SET marked_for_deletion = 0 WHERE id IN ( SELECT asset_id FROM updates_assets INNER JOIN updates ON updates_assets.update_id = updates.id WHERE updates.keep);";
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                return "UPDATE assets SET marked_for_deletion = 0 WHERE id IN ( SELECT launch_asset_id FROM updates WHERE updates.keep);";
            case ma5.LONG_FIELD_NUMBER /* 4 */:
                return "UPDATE assets SET marked_for_deletion = 0 WHERE relative_path IN ( SELECT relative_path FROM assets WHERE marked_for_deletion = 0);";
            case ma5.STRING_FIELD_NUMBER /* 5 */:
                return "DELETE FROM assets WHERE marked_for_deletion = 1;";
            case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                return "DELETE FROM json_data WHERE `key` = ? AND scope_key = ?;";
            case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                return "DELETE FROM SystemIdInfo where work_spec_id=? AND generation=?";
            case ma5.BYTES_FIELD_NUMBER /* 8 */:
                return "DELETE FROM SystemIdInfo where work_spec_id=?";
            case 9:
                return "UPDATE updates SET keep = 1 WHERE id = ?;";
            case 10:
                return "UPDATE updates SET status = ? WHERE id = ?;";
            case 11:
                return "UPDATE updates SET scope_key = ? WHERE id = ?;";
            case 12:
                return "UPDATE updates SET commit_time = ? WHERE id = ?;";
            case 13:
                return "UPDATE updates SET last_accessed = ? WHERE id = ?;";
            case 14:
                return "UPDATE updates SET successful_launch_count = successful_launch_count + 1 WHERE id = ?;";
            case 15:
                return "UPDATE updates SET failed_launch_count = failed_launch_count + 1 WHERE id = ?;";
            case 16:
                return "DELETE from WorkProgress where work_spec_id=?";
            case 17:
                return "DELETE FROM WorkProgress";
            case 18:
                return "UPDATE workspec SET run_attempt_count=0 WHERE id=?";
            case 19:
                return "UPDATE workspec SET next_schedule_time_override=? WHERE id=?";
            case 20:
                return "UPDATE workspec SET next_schedule_time_override=9223372036854775807 WHERE (id=? AND next_schedule_time_override_generation=?)";
            case 21:
                return "UPDATE workspec SET schedule_requested_at=? WHERE id=?";
            case 22:
                return "UPDATE workspec SET schedule_requested_at=-1 WHERE state NOT IN (2, 3, 5)";
            case 23:
                return "DELETE FROM workspec WHERE state IN (2, 3, 5) AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))";
            case 24:
                return "UPDATE workspec SET generation=generation+1 WHERE id=?";
            case 25:
                return "UPDATE workspec SET stop_reason=? WHERE id=?";
            case 26:
                return "DELETE FROM workspec WHERE id=?";
            case 27:
                return "UPDATE workspec SET state=? WHERE id=?";
            case 28:
                return "UPDATE workspec SET stop_reason = CASE WHEN state=1 THEN 1 ELSE -256 END, state=5 WHERE id=?";
            default:
                return "UPDATE workspec SET period_count=period_count+1 WHERE id=?";
        }
    }
}
