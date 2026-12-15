package defpackage;

import com.facebook.imageutils.JfifUtil;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a68 extends jg5 {
    public final /* synthetic */ int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a68(e66 e66Var, int i) {
        super(e66Var);
        this.e = i;
    }

    public final String b() {
        switch (this.e) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                return "UPDATE workspec SET output=? WHERE id=?";
            case 1:
                return "UPDATE workspec SET last_enqueue_time=? WHERE id=?";
            case 2:
                return "UPDATE workspec SET run_attempt_count=run_attempt_count+1 WHERE id=?";
            default:
                return "DELETE FROM worktag WHERE work_spec_id=?";
        }
    }
}
