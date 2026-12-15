package com.github.penfeizhou.animation.io;

import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public interface Reader {
    int available();

    void close();

    byte peek();

    int position();

    int read(byte[] bArr, int i, int i2);

    void reset();

    long skip(long j);

    InputStream toInputStream();
}
