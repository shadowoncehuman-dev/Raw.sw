package expo.modules.updates.db;

import android.content.Context;
import defpackage.go7;
import defpackage.h41;
import defpackage.h66;
import expo.modules.notifications.service.NotificationsService;
import expo.modules.updates.db.UpdatesDatabase_Impl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lexpo/modules/updates/db/UpdatesDatabase_Impl;", "Lexpo/modules/updates/db/UpdatesDatabase;", "<init>", "()V", "expo-updates_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public final class UpdatesDatabase_Impl extends UpdatesDatabase {
    public final z47 w;
    public final z47 x;
    public final z47 y;

    public UpdatesDatabase_Impl() {
        final int i = 0;
        this.w = new z47(new pj2(this) { // from class: fo7
            public final /* synthetic */ UpdatesDatabase_Impl y;

            {
                this.y = this;
            }

            public final Object invoke() {
                int i2 = i;
                UpdatesDatabase_Impl updatesDatabase_Impl = this.y;
                switch (i2) {
                    case NotificationsService.SUCCESS_CODE /* 0 */:
                        return new on7(updatesDatabase_Impl);
                    case NotificationsService.ERROR_CODE /* 1 */:
                        return new nl(updatesDatabase_Impl);
                    default:
                        return new o93(updatesDatabase_Impl);
                }
            }
        });
        final int i2 = 1;
        this.x = new z47(new pj2(this) { // from class: fo7
            public final /* synthetic */ UpdatesDatabase_Impl y;

            {
                this.y = this;
            }

            public final Object invoke() {
                int i3 = i2;
                UpdatesDatabase_Impl updatesDatabase_Impl = this.y;
                switch (i3) {
                    case NotificationsService.SUCCESS_CODE /* 0 */:
                        return new on7(updatesDatabase_Impl);
                    case NotificationsService.ERROR_CODE /* 1 */:
                        return new nl(updatesDatabase_Impl);
                    default:
                        return new o93(updatesDatabase_Impl);
                }
            }
        });
        final int i3 = 2;
        this.y = new z47(new pj2(this) { // from class: fo7
            public final /* synthetic */ UpdatesDatabase_Impl y;

            {
                this.y = this;
            }

            public final Object invoke() {
                int i4 = i3;
                UpdatesDatabase_Impl updatesDatabase_Impl = this.y;
                switch (i4) {
                    case NotificationsService.SUCCESS_CODE /* 0 */:
                        return new on7(updatesDatabase_Impl);
                    case NotificationsService.ERROR_CODE /* 1 */:
                        return new nl(updatesDatabase_Impl);
                    default:
                        return new o93(updatesDatabase_Impl);
                }
            }
        });
    }

    public final t83 e() {
        return new t83(this, new HashMap(0), new HashMap(0), new String[]{"updates", "updates_assets", "assets", "json_data"});
    }

    public final v37 g(h41 h41Var) {
        h41Var.getClass();
        h66 h66Var = new h66(h41Var, new go7(this), "f2331836f27deacc936e75b3f1a360bd", "b5440ed496eaba333f58c3ce160f54f8");
        Context context = h41Var.a;
        context.getClass();
        return h41Var.c.e(new ip6(context, h41Var.b, h66Var, false, false));
    }

    public final List i(LinkedHashMap linkedHashMap) {
        return new ArrayList();
    }

    public final Set m() {
        return new HashSet();
    }

    public final Map o() {
        HashMap map = new HashMap();
        dr1 dr1Var = dr1.x;
        map.put(on7.class, dr1Var);
        map.put(nl.class, dr1Var);
        map.put(o93.class, dr1Var);
        return map;
    }

    @Override // expo.modules.updates.db.UpdatesDatabase
    public final nl w() {
        return (nl) this.x.getValue();
    }

    @Override // expo.modules.updates.db.UpdatesDatabase
    public final o93 x() {
        return (o93) this.y.getValue();
    }

    @Override // expo.modules.updates.db.UpdatesDatabase
    public final on7 y() {
        return (on7) this.w.getValue();
    }
}
