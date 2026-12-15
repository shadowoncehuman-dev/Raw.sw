package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class q74 implements w74 {
    public final /* synthetic */ int x;
    public final /* synthetic */ x74 y;
    public final /* synthetic */ int z;

    public /* synthetic */ q74(x74 x74Var, int i, int i2) {
        this.x = i2;
        this.y = x74Var;
        this.z = i;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class oO00o0oOoo0.OOoOo000o000o$OOoooOoOo0OO
    	at oO00o0oOoo0.OOoOo000o000o.OOO0OooOo0O000(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:17)
    	at ooO0OOo0oo00Oo0.O0OO00O0oooo0o.o00O0Oo0o0O(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:3)
    	at OoOOoOO00O0.o00O0Oo0o0O.o00oo0o0o000oOo(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:14)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.OOOO00oOO0O0o(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:102)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.ooO0Oo0O0OOo0(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:74)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.OOoo0o0ooo0O(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:21)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.OOoooOoOo0OO(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:1)
    	at oOoOOOOO000O.O0ooOOOO00OOOOO.apply(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:44)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.O0ooOOOO00OOOOO(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:32)
     */
    public final void c(r64 r64Var) {
        int i = this.x;
        int i2 = 0;
        z = false;
        boolean z = false;
        i2 = 0;
        i2 = 0;
        int i3 = this.z;
        x74 x74Var = this.y;
        switch (i) {
            case 0:
                p75 p75Var = x74Var.g.t;
                int i4 = kq3.a;
                if (i3 != -1 && i3 != 0) {
                    if (i3 == 1) {
                        i2 = 1;
                    } else if (i3 == 2 || i3 == 3) {
                        i2 = 2;
                    } else {
                        q40.I("LegacyConversions", "Unrecognized PlaybackStateCompat.RepeatMode: " + i3 + " was converted to `Player.REPEAT_MODE_OFF`");
                    }
                }
                p75Var.n0(i2);
                break;
            default:
                p75 p75Var2 = x74Var.g.t;
                int i5 = kq3.a;
                if (i3 != -1 && i3 != 0) {
                    if (i3 == 1 || i3 == 2) {
                        z = true;
                    } else {
                        p70.s(pa3.g(i3, "Unrecognized ShuffleMode: "));
                    }
                }
                p75Var2.p(z);
                break;
        }
    }
}
