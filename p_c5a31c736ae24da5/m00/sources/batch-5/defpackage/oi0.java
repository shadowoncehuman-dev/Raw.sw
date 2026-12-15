package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class oi0 {
    public final /* synthetic */ int a = 0;
    public final Object b;

    public oi0(ck4 ck4Var) {
        ck4Var.getClass();
        this.b = ck4Var;
    }

    public final void a(ti2 ti2Var) {
        int i = this.a;
        Object obj = this.b;
        ti2Var.getClass();
        switch (i) {
            case 0:
                ti2Var.e();
                try {
                    StringBuilder sb = new StringBuilder("DELETE FROM workspec WHERE state IN (2, 3, 5) AND (last_enqueue_time + minimum_retention_duration) < ");
                    ((ck4) obj).getClass();
                    sb.append(System.currentTimeMillis() - 86400000);
                    sb.append(" AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))");
                    ti2Var.w(sb.toString());
                    ti2Var.J();
                    return;
                } finally {
                    ti2Var.q();
                }
            default:
                ((i1) obj).invoke(ti2Var);
                return;
        }
    }

    public oi0(i1 i1Var) {
        this.b = i1Var;
    }
}
