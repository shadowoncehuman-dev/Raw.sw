package defpackage;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class ww implements wq {
    public tq b;
    public tq c;
    public tq d;
    public tq e;
    public ByteBuffer f;
    public ByteBuffer g;
    public boolean h;

    public ww() {
        ByteBuffer byteBuffer = wq.a;
        this.f = byteBuffer;
        this.g = byteBuffer;
        tq tqVar = tq.e;
        this.d = tqVar;
        this.e = tqVar;
        this.b = tqVar;
        this.c = tqVar;
    }

    public abstract tq a(tq tqVar);

    @Override // defpackage.wq
    public boolean e() {
        return this.e != tq.e;
    }

    @Override // defpackage.wq
    public boolean f() {
        return this.h && this.g == wq.a;
    }

    @Override // defpackage.wq
    public final void flush() {
        this.g = wq.a;
        this.h = false;
        this.b = this.d;
        this.c = this.e;
        b();
    }

    @Override // defpackage.wq
    public ByteBuffer g() {
        ByteBuffer byteBuffer = this.g;
        this.g = wq.a;
        return byteBuffer;
    }

    @Override // defpackage.wq
    public final tq i(tq tqVar) {
        this.d = tqVar;
        this.e = a(tqVar);
        return e() ? this.e : tq.e;
    }

    @Override // defpackage.wq
    public final void j() {
        this.h = true;
        c();
    }

    public final ByteBuffer l(int i) {
        if (this.f.capacity() < i) {
            this.f = ByteBuffer.allocateDirect(i).order(ByteOrder.nativeOrder());
        } else {
            this.f.clear();
        }
        ByteBuffer byteBuffer = this.f;
        this.g = byteBuffer;
        return byteBuffer;
    }

    @Override // defpackage.wq
    public final void reset() {
        ByteBuffer byteBuffer = wq.a;
        this.g = byteBuffer;
        this.h = false;
        this.f = byteBuffer;
        tq tqVar = tq.e;
        this.d = tqVar;
        this.e = tqVar;
        this.b = tqVar;
        this.c = tqVar;
        d();
    }

    public void b() {
    }

    public void c() {
    }

    public void d() {
    }
}
