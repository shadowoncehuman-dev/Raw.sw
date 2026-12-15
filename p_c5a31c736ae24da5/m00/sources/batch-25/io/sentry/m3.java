package io.sentry;

import java.io.Closeable;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.TimeZone;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public interface m3 extends Closeable {
    void A(ILogger iLogger, AbstractMap abstractMap, String str);

    TimeZone I(ILogger iLogger);

    HashMap M(ILogger iLogger, y1 y1Var);

    String S();

    Date Y(ILogger iLogger);

    void g(boolean z);

    Object h0(ILogger iLogger, y1 y1Var);

    boolean hasNext();

    void j();

    Object k0();

    void l();

    void n0();

    Boolean nextBooleanOrNull();

    double nextDouble();

    Double nextDoubleOrNull();

    float nextFloat();

    Float nextFloatOrNull();

    int nextInt();

    long nextLong();

    Long nextLongOrNull();

    String nextString();

    String nextStringOrNull();

    ArrayList p0(ILogger iLogger, y1 y1Var);

    io.sentry.vendor.gson.stream.b peek();

    void t0();

    void x();

    Integer y();
}
