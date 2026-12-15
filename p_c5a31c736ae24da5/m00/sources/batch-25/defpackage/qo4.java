package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class qo4 {
    public static final qo4 A;
    public static final qo4 B;
    public static final qo4 C;
    public static final qo4 D;
    public static final qo4 E;
    public static final /* synthetic */ qo4[] F;
    public static final qo4 x;
    public static final qo4 y;
    public static final qo4 z;

    /* JADX INFO: Fake field, exist only in values array */
    qo4 EF1;

    static {
        qo4 qo4Var = new qo4("FROM_IDE", 0);
        qo4 qo4Var2 = new qo4("FROM_BACKEND", 1);
        qo4 qo4Var3 = new qo4("FROM_TEST", 2);
        qo4 qo4Var4 = new qo4("FROM_BUILTINS", 3);
        x = qo4Var4;
        qo4 qo4Var5 = new qo4("WHEN_CHECK_DECLARATION_CONFLICTS", 4);
        qo4 qo4Var6 = new qo4("WHEN_CHECK_OVERRIDES", 5);
        qo4 qo4Var7 = new qo4("FOR_SCRIPT", 6);
        qo4 qo4Var8 = new qo4("FROM_REFLECTION", 7);
        y = qo4Var8;
        qo4 qo4Var9 = new qo4("WHEN_RESOLVE_DECLARATION", 8);
        qo4 qo4Var10 = new qo4("WHEN_GET_DECLARATION_SCOPE", 9);
        qo4 qo4Var11 = new qo4("WHEN_RESOLVING_DEFAULT_TYPE_ARGUMENTS", 10);
        qo4 qo4Var12 = new qo4("FOR_ALREADY_TRACKED", 11);
        z = qo4Var12;
        qo4 qo4Var13 = new qo4("WHEN_GET_ALL_DESCRIPTORS", 12);
        A = qo4Var13;
        qo4 qo4Var14 = new qo4("WHEN_TYPING", 13);
        qo4 qo4Var15 = new qo4("WHEN_GET_SUPER_MEMBERS", 14);
        B = qo4Var15;
        qo4 qo4Var16 = new qo4("FOR_NON_TRACKED_SCOPE", 15);
        C = qo4Var16;
        qo4 qo4Var17 = new qo4("FROM_SYNTHETIC_SCOPE", 16);
        qo4 qo4Var18 = new qo4("FROM_DESERIALIZATION", 17);
        D = qo4Var18;
        qo4 qo4Var19 = new qo4("FROM_JAVA_LOADER", 18);
        E = qo4Var19;
        F = new qo4[]{qo4Var, qo4Var2, qo4Var3, qo4Var4, qo4Var5, qo4Var6, qo4Var7, qo4Var8, qo4Var9, qo4Var10, qo4Var11, qo4Var12, qo4Var13, qo4Var14, qo4Var15, qo4Var16, qo4Var17, qo4Var18, qo4Var19, new qo4("WHEN_GET_LOCAL_VARIABLE", 19), new qo4("WHEN_FIND_BY_FQNAME", 20), new qo4("WHEN_GET_COMPANION_OBJECT", 21), new qo4("FOR_DEFAULT_IMPORTS", 22)};
    }

    public static qo4 valueOf(String str) {
        return (qo4) Enum.valueOf(qo4.class, str);
    }

    public static qo4[] values() {
        return (qo4[]) F.clone();
    }
}
