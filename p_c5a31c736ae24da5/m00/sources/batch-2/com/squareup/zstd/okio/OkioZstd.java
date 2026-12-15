package com.squareup.zstd.okio;

import com.squareup.zstd.Zstd;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\u001a\u0011\u0010\u0001\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0011\u0010\u0004\u001a\u00020\u0003*\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005\"\u001a\u0010\u0007\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lyq6;", "zstdCompress", "(Lyq6;)Lyq6;", "Lat6;", "zstdDecompress", "(Lat6;)Lat6;", "", "emptyByteArray", "[B", "getEmptyByteArray", "()[B", "zstd-kmp-okio_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class OkioZstd {
    private static final byte[] emptyByteArray = new byte[0];

    public static final byte[] getEmptyByteArray() {
        return emptyByteArray;
    }

    public static final yq6 zstdCompress(yq6 yq6Var) {
        yq6Var.getClass();
        return new ZstdCompressSink(new lv5(yq6Var), Zstd.zstdCompressor());
    }

    public static final at6 zstdDecompress(at6 at6Var) {
        at6Var.getClass();
        return new ZstdDecompressSource(new mv5(at6Var), Zstd.zstdDecompressor());
    }
}
