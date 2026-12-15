package defpackage;

import expo.modules.audio.AudioStreamEncoding;
import expo.modules.audio.AudioStreamFileFormat;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class tr {
    public final File a;
    public final AudioStreamFileFormat b;
    public final int c;
    public final RandomAccessFile d;
    public final FileOutputStream e;
    public volatile long f;
    public volatile long g;

    public tr(File file, AudioStreamFileFormat audioStreamFileFormat, int i, int i2, AudioStreamEncoding audioStreamEncoding) throws IOException {
        audioStreamEncoding.getClass();
        this.a = file;
        this.b = audioStreamFileFormat;
        AudioStreamEncoding audioStreamEncoding2 = AudioStreamEncoding.INT16;
        int i3 = audioStreamEncoding == audioStreamEncoding2 ? 16 : 32;
        int i4 = i3 / 8;
        int i5 = i4 * i2;
        this.c = i5;
        boolean zExists = file.exists();
        if (audioStreamFileFormat != AudioStreamFileFormat.WAV) {
            this.d = null;
            this.e = new FileOutputStream(file, zExists);
            if (zExists) {
                this.f = file.length();
                if (i5 > 0) {
                    this.g = this.f / ((long) i5);
                    return;
                }
                return;
            }
            return;
        }
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
        this.d = randomAccessFile;
        this.e = null;
        if (zExists && file.length() >= 44) {
            randomAccessFile.seek(40L);
            byte[] bArr = new byte[4];
            if (randomAccessFile.read(bArr) == 4) {
                this.f = ((long) ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN).getInt()) & 4294967295L;
                if (i5 > 0) {
                    this.g = this.f / ((long) i5);
                }
            }
            randomAccessFile.seek(randomAccessFile.length());
            return;
        }
        randomAccessFile.setLength(0L);
        int i6 = audioStreamEncoding == audioStreamEncoding2 ? 1 : 3;
        int i7 = i * i2 * i4;
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(44).order(ByteOrder.LITTLE_ENDIAN);
        Charset charset = qf0.a;
        byte[] bytes = "RIFF".getBytes(charset);
        bytes.getClass();
        byteBufferOrder.put(bytes);
        byteBufferOrder.putInt(36);
        byte[] bytes2 = "WAVE".getBytes(charset);
        bytes2.getClass();
        byteBufferOrder.put(bytes2);
        byte[] bytes3 = "fmt ".getBytes(charset);
        bytes3.getClass();
        byteBufferOrder.put(bytes3);
        byteBufferOrder.putInt(16);
        byteBufferOrder.putShort((short) i6);
        byteBufferOrder.putShort((short) i2);
        byteBufferOrder.putInt(i);
        byteBufferOrder.putInt(i7);
        byteBufferOrder.putShort((short) i5);
        byteBufferOrder.putShort((short) i3);
        byte[] bytes4 = "data".getBytes(charset);
        bytes4.getClass();
        byteBufferOrder.put(bytes4);
        byteBufferOrder.putInt(0);
        randomAccessFile.seek(0L);
        randomAccessFile.write(byteBufferOrder.array());
    }

    public final void a(byte[] bArr) throws IOException {
        if (this.b == AudioStreamFileFormat.WAV) {
            RandomAccessFile randomAccessFile = this.d;
            randomAccessFile.getClass();
            randomAccessFile.seek(this.d.length());
            this.d.write(bArr);
            this.f += (long) bArr.length;
            c();
        } else {
            FileOutputStream fileOutputStream = this.e;
            fileOutputStream.getClass();
            fileOutputStream.write(bArr);
            this.f += (long) bArr.length;
        }
        if (this.c > 0) {
            this.g = this.f / ((long) this.c);
        }
    }

    public final Pair b() throws IOException {
        AudioStreamFileFormat audioStreamFileFormat = this.b;
        AudioStreamFileFormat audioStreamFileFormat2 = AudioStreamFileFormat.WAV;
        if (audioStreamFileFormat == audioStreamFileFormat2) {
            c();
            RandomAccessFile randomAccessFile = this.d;
            randomAccessFile.getClass();
            randomAccessFile.getFD().sync();
            this.d.close();
        } else {
            FileOutputStream fileOutputStream = this.e;
            fileOutputStream.getClass();
            fileOutputStream.flush();
            this.e.getFD().sync();
            this.e.close();
        }
        AudioStreamFileFormat audioStreamFileFormat3 = this.b;
        long j = this.f;
        if (audioStreamFileFormat3 == audioStreamFileFormat2) {
            j += 44;
        }
        return new Pair(Long.valueOf(j), Long.valueOf(this.g));
    }

    public final void c() throws IOException {
        if (this.f > 2147483647L) {
            return;
        }
        int i = (int) this.f;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
        ByteBuffer byteBufferOrder = byteBufferAllocate.order(byteOrder);
        byteBufferOrder.putInt(i + 36);
        RandomAccessFile randomAccessFile = this.d;
        randomAccessFile.getClass();
        randomAccessFile.seek(4L);
        this.d.write(byteBufferOrder.array());
        ByteBuffer byteBufferOrder2 = ByteBuffer.allocate(4).order(byteOrder);
        byteBufferOrder2.putInt(i);
        this.d.seek(40L);
        this.d.write(byteBufferOrder2.array());
    }
}
