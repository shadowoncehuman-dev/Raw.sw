package defpackage;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReadableMapBuilder;
import com.facebook.react.bridge.WritableMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class m03 extends ex {
    public final /* synthetic */ int a;
    public final /* synthetic */ Promise b;

    public /* synthetic */ m03(Promise promise, int i) {
        this.a = i;
        this.b = promise;
    }

    public final void e(v21 v21Var) {
        int i = this.a;
        Promise promise = this.b;
        switch (i) {
            case 0:
                promise.reject("E_GET_SIZE_FAILURE", ((n1) v21Var).d());
                break;
            default:
                promise.reject("E_GET_SIZE_FAILURE", ((n1) v21Var).d());
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x004c */
    /* JADX WARN: Code duplicated, block: B:49:0x009a */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x004a: MOVE (r0 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]) (LINE:75), block:B:21:0x004a */
    public final void f(n1 n1Var) throws Throwable {
        Throwable th;
        or1 or1Var;
        Exception e;
        or1 or1Var2;
        boolean z;
        int i;
        int i2;
        int i3 = this.a;
        Promise promise = this.b;
        switch (i3) {
            case 0:
                if (n1Var.g()) {
                    s71 s71Var = (s71) n1Var.a();
                    try {
                        if (s71Var == null) {
                            promise.reject("E_GET_SIZE_FAILURE", "Failed to get the size of the image");
                            return;
                        }
                        try {
                            bk0 bk0Var = (bk0) s71Var.J();
                            int width = bk0Var.getWidth();
                            int height = bk0Var.getHeight();
                            if (width < 0 || height < 0) {
                                promise.reject("E_GET_SIZE_FAILURE", "Failed to get the size of the image");
                            } else {
                                WritableMap writableMapCreateMap = Arguments.createMap();
                                ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(writableMapCreateMap);
                                readableMapBuilder.put("width", width);
                                readableMapBuilder.put("height", height);
                                promise.resolve(writableMapCreateMap);
                            }
                            break;
                        } catch (Exception e2) {
                            promise.reject("E_GET_SIZE_FAILURE", e2);
                        }
                        return;
                    } finally {
                        s71Var.close();
                    }
                }
                return;
            default:
                if (n1Var.g()) {
                    s71 s71Var2 = (s71) n1Var.a();
                    if (s71Var2 == null) {
                        promise.reject("E_GET_SIZE_FAILURE", "Failed to get the size of the image");
                        return;
                    }
                    or1 or1Var3 = null;
                    try {
                        try {
                            or1Var = new or1(s71Var2);
                            try {
                                or1Var.m0();
                                if (or1Var.z != 90) {
                                    or1Var.m0();
                                    if (or1Var.z != 270) {
                                        or1Var.m0();
                                        if (or1Var.A != 5) {
                                            or1Var.m0();
                                            if (or1Var.A == 7) {
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                        } else {
                                            z = true;
                                        }
                                    } else {
                                        z = true;
                                    }
                                } else {
                                    z = true;
                                }
                                if (z) {
                                    or1Var.m0();
                                    i = or1Var.C;
                                } else {
                                    or1Var.m0();
                                    i = or1Var.B;
                                }
                                if (z) {
                                    or1Var.m0();
                                    i2 = or1Var.B;
                                } else {
                                    or1Var.m0();
                                    i2 = or1Var.C;
                                }
                                if (i < 0 || i2 < 0) {
                                    promise.reject("E_GET_SIZE_FAILURE", "Failed to get the size of the image");
                                } else {
                                    WritableMap writableMapCreateMap2 = Arguments.createMap();
                                    ReadableMapBuilder readableMapBuilder2 = new ReadableMapBuilder(writableMapCreateMap2);
                                    readableMapBuilder2.put("width", i);
                                    readableMapBuilder2.put("height", i2);
                                    promise.resolve(writableMapCreateMap2);
                                }
                            } catch (Exception e3) {
                                e = e3;
                                promise.reject("E_GET_SIZE_FAILURE", e);
                                if (or1Var != null) {
                                }
                                s71Var2.close();
                                return;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            or1Var3 = or1Var2;
                            if (or1Var3 != null) {
                                or1Var3.close();
                            }
                            s71Var2.close();
                            throw th;
                        }
                    } catch (Exception e4) {
                        or1Var = null;
                        e = e4;
                    } catch (Throwable th3) {
                        th = th3;
                        if (or1Var3 != null) {
                            or1Var3.close();
                        }
                        s71Var2.close();
                        throw th;
                    }
                    or1Var.close();
                    s71Var2.close();
                    return;
                }
                return;
        }
    }
}
