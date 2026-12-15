package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public interface j86 extends AutoCloseable {
    void N(int i, String str);

    default boolean P() {
        return getLong(0) != 0;
    }

    void R(double d);

    String d0(int i);

    int getColumnCount();

    String getColumnName(int i);

    double getDouble(int i);

    long getLong(int i);

    void h(int i, long j);

    boolean isNull(int i);

    void k(int i);

    void reset();

    boolean v0();
}
