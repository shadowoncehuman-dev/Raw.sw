package io.github.expo.kolibri.binary;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0019\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\tH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lio/github/expo/kolibri/binary/StringScratch;", "", "<init>", "()V", "bytes", "", "chars", "", "size", "", "nextCapacity", "runtime"}, k = 1, mv = {BinaryTag.INT, BinaryTag.INT, BinaryTag.BOOLEAN}, xi = 48)
public final class StringScratch {
    private byte[] bytes = new byte[StringScratchKt.STRING_SCRATCH_MIN_CAPACITY];
    private char[] chars = new char[StringScratchKt.STRING_SCRATCH_MIN_CAPACITY];

    private final int nextCapacity(int size) {
        int iHighestOneBit = Integer.highestOneBit(size - 1) << 1;
        return iHighestOneBit > 4096 ? StringScratchKt.MAX_RETAINED_STRING_UNITS : iHighestOneBit;
    }

    public final byte[] bytes(int size) {
        if (this.bytes.length < size) {
            this.bytes = new byte[nextCapacity(size)];
        }
        return this.bytes;
    }

    public final char[] chars(int size) {
        if (this.chars.length < size) {
            this.chars = new char[nextCapacity(size)];
        }
        return this.chars;
    }
}
