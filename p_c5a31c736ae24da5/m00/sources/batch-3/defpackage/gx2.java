package defpackage;

import expo.modules.notifications.service.NotificationsService;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class gx2 {
    public static final gx2 x;
    public static final /* synthetic */ gx2[] y;

    /* JADX INFO: Fake field, exist only in values array */
    gx2 EF0;

    static {
        gx2 gx2Var = new gx2("LONG", 0);
        gx2 gx2Var2 = new gx2("LONGOFFSET", 1);
        gx2 gx2Var3 = new gx2("LONGGENERIC", 2);
        gx2 gx2Var4 = new gx2("SHORT", 3);
        gx2 gx2Var5 = new gx2("SHORTOFFSET", 4);
        gx2 gx2Var6 = new gx2("SHORTGENERIC", 5);
        gx2 gx2Var7 = new gx2("UNDEFINED", 6);
        x = gx2Var7;
        y = new gx2[]{gx2Var, gx2Var2, gx2Var3, gx2Var4, gx2Var5, gx2Var6, gx2Var7};
    }

    public static gx2 valueOf(String str) {
        return (gx2) Enum.valueOf(gx2.class, str);
    }

    public static gx2[] values() {
        return (gx2[]) y.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        switch (ordinal()) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                return "long";
            case NotificationsService.ERROR_CODE /* 1 */:
                return "longOffset";
            case 2:
                return "longGeneric";
            case 3:
                return "short";
            case 4:
                return "shortOffset";
            case 5:
                return "shortGeneric";
            case 6:
                return "";
            default:
                a66.i();
                return null;
        }
    }
}
