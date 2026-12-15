package defpackage;

import android.net.Uri;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.SocketTimeoutException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class nk7 extends dx {
    public final int B;
    public final byte[] C;
    public final DatagramPacket D;
    public Uri E;
    public DatagramSocket F;
    public MulticastSocket G;
    public InetAddress H;
    public boolean I;
    public int J;

    public nk7() {
        super(true);
        this.B = 8000;
        byte[] bArr = new byte[2000];
        this.C = bArr;
        this.D = new DatagramPacket(bArr, 0, 2000);
    }

    public final Uri b() {
        return this.E;
    }

    public final void close() {
        this.E = null;
        MulticastSocket multicastSocket = this.G;
        if (multicastSocket != null) {
            try {
                InetAddress inetAddress = this.H;
                inetAddress.getClass();
                multicastSocket.leaveGroup(inetAddress);
            } catch (IOException unused) {
            }
            this.G = null;
        }
        DatagramSocket datagramSocket = this.F;
        if (datagramSocket != null) {
            datagramSocket.close();
            this.F = null;
        }
        this.H = null;
        this.J = 0;
        if (this.I) {
            this.I = false;
            c();
        }
    }

    public final long e(f31 f31Var) throws mk7 {
        Uri uri = f31Var.a;
        this.E = uri;
        String host = uri.getHost();
        host.getClass();
        int port = this.E.getPort();
        g();
        try {
            this.H = InetAddress.getByName(host);
            InetSocketAddress inetSocketAddress = new InetSocketAddress(this.H, port);
            if (this.H.isMulticastAddress()) {
                MulticastSocket multicastSocket = new MulticastSocket(inetSocketAddress);
                this.G = multicastSocket;
                multicastSocket.joinGroup(this.H);
                this.F = this.G;
            } else {
                this.F = new DatagramSocket(inetSocketAddress);
            }
            this.F.setSoTimeout(this.B);
            this.I = true;
            j(f31Var);
            return -1L;
        } catch (IOException e) {
            throw new mk7(e, 2001);
        } catch (SecurityException e2) {
            throw new mk7(e2, 2006);
        }
    }

    public final int read(byte[] bArr, int i, int i2) throws mk7 {
        if (i2 == 0) {
            return 0;
        }
        int i3 = this.J;
        DatagramPacket datagramPacket = this.D;
        if (i3 == 0) {
            try {
                DatagramSocket datagramSocket = this.F;
                datagramSocket.getClass();
                datagramSocket.receive(datagramPacket);
                int length = datagramPacket.getLength();
                this.J = length;
                a(length);
            } catch (SocketTimeoutException e) {
                throw new mk7(e, 2002);
            } catch (IOException e2) {
                throw new mk7(e2, 2001);
            }
        }
        int length2 = datagramPacket.getLength();
        int i4 = this.J;
        int iMin = Math.min(i4, i2);
        System.arraycopy(this.C, length2 - i4, bArr, i, iMin);
        this.J -= iMin;
        return iMin;
    }
}
