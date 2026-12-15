package com.facebook.yoga;

import com.facebook.soloader.SoLoader;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000Q\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u0016\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0003\b\u008e\u0001\n\u0002\u0010\u0014\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\b\u0007\u0010\bJ(\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0087 ¢\u0006\u0004\b\r\u0010\u000eJ \u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000bH\u0087 ¢\u0006\u0004\b\u0010\u0010\u0011J \u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0012H\u0087 ¢\u0006\u0004\b\u0014\u0010\u0015J \u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\tH\u0087 ¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\b\u0019\u0010\u001aJ\"\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00022\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0087 ¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\b\u001f\u0010\u0004J\u0018\u0010!\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u0002H\u0087 ¢\u0006\u0004\b!\u0010\"J\u0018\u0010#\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\b#\u0010\bJ\u0018\u0010$\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\b$\u0010\bJ(\u0010'\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010%\u001a\u00020\u00022\u0006\u0010&\u001a\u00020\tH\u0087 ¢\u0006\u0004\b'\u0010(J(\u0010)\u001a\u00020\u0006" +
    "2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010%\u001a\u00020\u00022\u0006\u0010&\u001a\u00020\tH\u0087 ¢\u0006\u0004\b)\u0010(J \u0010+\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010*\u001a\u00020\u000bH\u0087 ¢\u0006\u0004\b+\u0010\u0011J\u0018\u0010,\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\b,\u0010-J\u0018\u0010.\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\b.\u0010\bJ \u0010/\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010%\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\b/\u00100J>\u00108\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u00101\u001a\u00020\u00122\u0006\u00102\u001a\u00020\u00122\u0006\u00104\u001a\u0002032\f\u00107\u001a\b\u0012\u0004\u0012\u00020605H\u0087 ¢\u0006\u0004\b8\u00109J\u0018\u0010:\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\b:\u0010\bJ\u0018\u0010;\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\b;\u0010-J \u0010>\u001a\u00020\u00062\u0006\u0010<\u001a\u00020\u00022\u0006\u0010=\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\b>\u00100J\u0018\u0010?\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\b?\u0010\u001aJ \u0010A\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010@\u001a\u00020\tH\u0087 ¢\u0006\u0004\bA\u0010\u0018J\u0018\u0010B\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\bB\u0010\u001aJ \u0010D\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010C\u001a\u00020\tH\u0087 ¢\u0006\u0004\bD\u0010\u0018J\u0018\u0010E\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\bE\u0010\u001aJ \u0010G\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010F\u001a\u00020\tH\u0087 ¢\u0006\u0004\bG\u0010\u0018J\u0018\u0010H\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\bH\u0010\u001aJ \u0010J\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00022\u0006" +
    "\u0010I\u001a\u00020\tH\u0087 ¢\u0006\u0004\bJ\u0010\u0018J\u0018\u0010K\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\bK\u0010\u001aJ \u0010M\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010L\u001a\u00020\tH\u0087 ¢\u0006\u0004\bM\u0010\u0018J\u0018\u0010N\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\bN\u0010\u001aJ \u0010P\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010O\u001a\u00020\tH\u0087 ¢\u0006\u0004\bP\u0010\u0018J\u0018\u0010Q\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\bQ\u0010\u001aJ \u0010S\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010R\u001a\u00020\tH\u0087 ¢\u0006\u0004\bS\u0010\u0018J\u0018\u0010T\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\bT\u0010\u001aJ \u0010V\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010U\u001a\u00020\tH\u0087 ¢\u0006\u0004\bV\u0010\u0018J\u0018\u0010W\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\bW\u0010\u001aJ \u0010Y\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010X\u001a\u00020\tH\u0087 ¢\u0006\u0004\bY\u0010\u0018J\u0018\u0010Z\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\bZ\u0010\u001aJ \u0010\\\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010[\u001a\u00020\tH\u0087 ¢\u0006\u0004\b\\\u0010\u0018J\u0018\u0010]\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\b]\u0010\u001aJ \u0010_\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010^\u001a\u00020\tH\u0087 ¢\u0006\u0004\b_\u0010\u0018J\u0018\u0010`\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\b`\u0010aJ \u0010c\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010b\u001a\u00020\u0012H\u0087 ¢\u0006\u0004\bc\u0010\u0015J\u0018\u0010d\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\bd\u0010aJ \u0010f" +
    "\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010e\u001a\u00020\u0012H\u0087 ¢\u0006\u0004\bf\u0010\u0015J\u0018\u0010g\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\bg\u0010aJ \u0010i\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010h\u001a\u00020\u0012H\u0087 ¢\u0006\u0004\bi\u0010\u0015J\u0018\u0010j\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\bj\u0010\"J \u0010l\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010k\u001a\u00020\u0012H\u0087 ¢\u0006\u0004\bl\u0010\u0015J \u0010n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010m\u001a\u00020\u0012H\u0087 ¢\u0006\u0004\bn\u0010\u0015J\u0018\u0010o\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\bo\u0010\bJ\u0018\u0010p\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\bp\u0010\bJ\u0018\u0010q\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\bq\u0010\bJ\u0018\u0010r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\br\u0010\bJ \u0010t\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010s\u001a\u00020\tH\u0087 ¢\u0006\u0004\bt\u0010uJ(\u0010w\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010s\u001a\u00020\t2\u0006\u0010v\u001a\u00020\u0012H\u0087 ¢\u0006\u0004\bw\u0010xJ(\u0010y\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010s\u001a\u00020\t2\u0006\u0010m\u001a\u00020\u0012H\u0087 ¢\u0006\u0004\by\u0010xJ \u0010z\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010s\u001a\u00020\tH\u0087 ¢\u0006\u0004\bz\u0010\u0018J \u0010{\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010s\u001a\u00020\tH\u0087 ¢\u0006\u0004\b{\u0010uJ(\u0010}\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010s\u001a\u00020\t2\u0006\u0010|\u001a\u00020\u0012H\u0087 ¢\u0006\u0004\b}\u0010xJ(\u0010~\u001a\u00020\u00062\u0006" +
    "\u0010\u0005\u001a\u00020\u00022\u0006\u0010s\u001a\u00020\t2\u0006\u0010m\u001a\u00020\u0012H\u0087 ¢\u0006\u0004\b~\u0010xJ!\u0010\u007f\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010s\u001a\u00020\tH\u0087 ¢\u0006\u0005\b\u007f\u0010\u0080\u0001J+\u0010\u0082\u0001\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010s\u001a\u00020\t2\u0007\u0010\u0081\u0001\u001a\u00020\u0012H\u0087 ¢\u0006\u0005\b\u0082\u0001\u0010xJ\"\u0010\u0083\u0001\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010s\u001a\u00020\tH\u0087 ¢\u0006\u0005\b\u0083\u0001\u0010uJ+\u0010\u0085\u0001\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010s\u001a\u00020\t2\u0007\u0010\u0084\u0001\u001a\u00020\u0012H\u0087 ¢\u0006\u0005\b\u0085\u0001\u0010xJ*\u0010\u0086\u0001\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010s\u001a\u00020\t2\u0006\u0010m\u001a\u00020\u0012H\u0087 ¢\u0006\u0005\b\u0086\u0001\u0010xJ\"\u0010\u0087\u0001\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010s\u001a\u00020\tH\u0087 ¢\u0006\u0005\b\u0087\u0001\u0010\u0018J\u001a\u0010\u0088\u0001\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0087 ¢\u0006\u0005\b\u0088\u0001\u0010\"J\"\u0010\u0089\u0001\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u00101\u001a\u00020\u0012H\u0087 ¢\u0006\u0005\b\u0089\u0001\u0010\u0015J\"\u0010\u008a\u0001\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010m\u001a\u00020\u0012H\u0087 ¢\u0006\u0005\b\u008a\u0001\u0010\u0015J\u001a\u0010\u008b\u0001\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0087 ¢\u0006\u0005\b\u008b\u0001\u0010\bJ\u001a\u0010\u008c\u0001\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0087 ¢\u0006\u0005\b\u008c\u0001\u0010\bJ\u001a\u0010\u008d\u0001\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0087 ¢\u0006\u0005\b\u008d\u0001\u0010\bJ\u001a\u0010\u008e\u0001\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0087 ¢" +
    "\u0006\u0005\b\u008e\u0001\u0010\bJ\u001a\u0010\u008f\u0001\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0087 ¢\u0006\u0005\b\u008f\u0001\u0010\"J\"\u0010\u0090\u0001\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u00102\u001a\u00020\u0012H\u0087 ¢\u0006\u0005\b\u0090\u0001\u0010\u0015J\"\u0010\u0091\u0001\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010m\u001a\u00020\u0012H\u0087 ¢\u0006\u0005\b\u0091\u0001\u0010\u0015J\u001a\u0010\u0092\u0001\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0087 ¢\u0006\u0005\b\u0092\u0001\u0010\bJ\u001a\u0010\u0093\u0001\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0087 ¢\u0006\u0005\b\u0093\u0001\u0010\bJ\u001a\u0010\u0094\u0001\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0087 ¢\u0006\u0005\b\u0094\u0001\u0010\bJ\u001a\u0010\u0095\u0001\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0087 ¢\u0006\u0005\b\u0095\u0001\u0010\bJ\u001a\u0010\u0096\u0001\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0087 ¢\u0006\u0005\b\u0096\u0001\u0010\"J#\u0010\u0098\u0001\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00022\u0007\u0010\u0097\u0001\u001a\u00020\u0012H\u0087 ¢\u0006\u0005\b\u0098\u0001\u0010\u0015J\"\u0010\u0099\u0001\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010m\u001a\u00020\u0012H\u0087 ¢\u0006\u0005\b\u0099\u0001\u0010\u0015J\u001a\u0010\u009a\u0001\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0087 ¢\u0006\u0005\b\u009a\u0001\u0010\bJ\u001a\u0010\u009b\u0001\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0087 ¢\u0006\u0005\b\u009b\u0001\u0010\bJ\u001a\u0010\u009c\u0001\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0087 ¢\u0006\u0005\b\u009c\u0001\u0010\bJ\u001a\u0010\u009d\u0001\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0087 ¢\u0006\u0005\b\u009d\u0001\u0010\"J#\u0010\u009f\u0001\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00022\u0007\u0010\u009e\u0001\u001a\u00020\u0012H" +
    "\u0087 ¢\u0006\u0005\b\u009f\u0001\u0010\u0015J\"\u0010 \u0001\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010m\u001a\u00020\u0012H\u0087 ¢\u0006\u0005\b \u0001\u0010\u0015J\u001a\u0010¡\u0001\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0087 ¢\u0006\u0005\b¡\u0001\u0010\bJ\u001a\u0010¢\u0001\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0087 ¢\u0006\u0005\b¢\u0001\u0010\bJ\u001a\u0010£\u0001\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0087 ¢\u0006\u0005\b£\u0001\u0010\bJ\u001a\u0010¤\u0001\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0087 ¢\u0006\u0005\b¤\u0001\u0010\"J#\u0010¦\u0001\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00022\u0007\u0010¥\u0001\u001a\u00020\u0012H\u0087 ¢\u0006\u0005\b¦\u0001\u0010\u0015J\"\u0010§\u0001\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010m\u001a\u00020\u0012H\u0087 ¢\u0006\u0005\b§\u0001\u0010\u0015J\u001a\u0010¨\u0001\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0087 ¢\u0006\u0005\b¨\u0001\u0010\bJ\u001a\u0010©\u0001\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0087 ¢\u0006\u0005\b©\u0001\u0010\bJ\u001a\u0010ª\u0001\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0087 ¢\u0006\u0005\bª\u0001\u0010\bJ\u001a\u0010«\u0001\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0087 ¢\u0006\u0005\b«\u0001\u0010\"J#\u0010\u00ad\u0001\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00022\u0007\u0010¬\u0001\u001a\u00020\u0012H\u0087 ¢\u0006\u0005\b\u00ad\u0001\u0010\u0015J\"\u0010®\u0001\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010m\u001a\u00020\u0012H\u0087 ¢\u0006\u0005\b®\u0001\u0010\u0015J\u001a\u0010¯\u0001\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0087 ¢\u0006\u0005\b¯\u0001\u0010\bJ\u001a\u0010°\u0001\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0087 ¢\u0006\u0005\b°\u0001\u0010\bJ\u001a\u0010±\u0001\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0087 ¢\u0006" +
    "\u0005\b±\u0001\u0010\bJ\u001a\u0010²\u0001\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0002H\u0087 ¢\u0006\u0005\b²\u0001\u0010aJ#\u0010´\u0001\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00022\u0007\u0010³\u0001\u001a\u00020\u0012H\u0087 ¢\u0006\u0005\b´\u0001\u0010\u0015J#\u0010¶\u0001\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0007\u0010µ\u0001\u001a\u00020\tH\u0087 ¢\u0006\u0005\b¶\u0001\u0010uJ,\u0010¸\u0001\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00022\u0007\u0010µ\u0001\u001a\u00020\t2\u0007\u0010·\u0001\u001a\u00020\u0012H\u0087 ¢\u0006\u0005\b¸\u0001\u0010xJ,\u0010¹\u0001\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00022\u0007\u0010µ\u0001\u001a\u00020\t2\u0007\u0010·\u0001\u001a\u00020\u0012H\u0087 ¢\u0006\u0005\b¹\u0001\u0010xJ#\u0010»\u0001\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00022\u0007\u0010º\u0001\u001a\u00020\u000bH\u0087 ¢\u0006\u0005\b»\u0001\u0010\u0011J#\u0010½\u0001\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00022\u0007\u0010¼\u0001\u001a\u00020\u000bH\u0087 ¢\u0006\u0005\b½\u0001\u0010\u0011J#\u0010¿\u0001\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00022\u0007\u0010¾\u0001\u001a\u00020\u0012H\u0087 ¢\u0006\u0005\b¿\u0001\u0010\u0015J#\u0010Á\u0001\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00022\u0007\u0010À\u0001\u001a\u00020\u0012H\u0087 ¢\u0006\u0005\bÁ\u0001\u0010\u0015J\u001a\u0010Â\u0001\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0002H\u0087 ¢\u0006\u0005\bÂ\u0001\u0010aJ\u001a\u0010Ã\u0001\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0002H\u0087 ¢\u0006\u0005\bÃ\u0001\u0010aJ#\u0010Ä\u0001\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00022\u0007\u0010º\u0001\u001a\u00020\u000bH\u0087 ¢\u0006\u0005\bÄ\u0001\u0010\u0011J.\u0010È\u0001\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00022\b\u0010Æ\u0001\u001a\u00030Å\u00012\u0007\u0010Ç\u0001\u001a\u00020\tH\u0087 ¢\u0006\u0006\bÈ\u0001\u0010É\u0001J\u001a\u0010Ê\u0001\u001a\u00020\u00022\u0006\u0010\u0005\u001a" +
    "\u00020\u0002H\u0087 ¢\u0006\u0005\bÊ\u0001\u0010\"J#\u0010Ì\u0001\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00022\u0007\u0010Ë\u0001\u001a\u00020\u000bH\u0087 ¢\u0006\u0005\bÌ\u0001\u0010\u0011¨\u0006Í\u0001"}, d2 = {"Lcom/facebook/yoga/YogaNative;", "", "", "jni_YGConfigNewJNI", "()J", "nativePointer", "", "jni_YGConfigFreeJNI", "(J)V", "", "feature", "", "enabled", "jni_YGConfigSetExperimentalFeatureEnabledJNI", "(JIZ)V", "useWebDefaults", "jni_YGConfigSetUseWebDefaultsJNI", "(JZ)V", "", "pixelsInPoint", "jni_YGConfigSetPointScaleFactorJNI", "(JF)V", "errata", "jni_YGConfigSetErrataJNI", "(JI)V", "jni_YGConfigGetErrataJNI", "(J)I", "Lcom/facebook/yoga/YogaLogger;", "logger", "jni_YGConfigSetLoggerJNI", "(JLcom/facebook/yoga/YogaLogger;)V", "jni_YGNodeNewJNI", "configPointer", "jni_YGNodeNewWithConfigJNI", "(J)J", "jni_YGNodeFinalizeJNI", "jni_YGNodeResetJNI", "childPointer", "index", "jni_YGNodeInsertChildJNI", "(JJI)V", "jni_YGNodeSwapChildJNI", "isReferenceBaseline", "jni_YGNodeSetIsReferenceBaselineJNI", "jni_YGNodeIsReferenceBaselineJNI", "(J)Z", "jni_YGNodeRemoveAllChildrenJNI", "jni_YGNodeRemoveChildJNI", "(JJ)V", "width", "height", "", "nativePointers", "", "Lcom/facebook/yoga/YogaNodeJNIBase;", "nodes", "jni_YGNodeCalculateLayoutJNI", "(JFF[J[Lcom/facebook/yoga/YogaNodeJNIBase;)V", "jni_YGNodeMarkDirtyJNI", "jni_YGNodeIsDirtyJNI", "dstNativePointer", "srcNativePointer", "jni_YGNodeCopyStyleJNI", "jni_YGNodeStyleGetDirectionJNI", "direction", "jni_YGNodeStyleSetDirectionJNI", "jni_YGNodeStyleGetFlexDirectionJNI", "flexDirection", "jni_YGNodeStyleSetFlexDirectionJNI", "jni_YGNodeStyleGetJustifyContentJNI", "justifyContent", "jni_YGNodeStyleSetJustifyContentJNI", "jni_YGNodeStyleGetAlignItemsJNI", "alignItems", "jni_YGNodeStyleSetAlignItemsJNI", "jni_YGNodeStyleGetAlignSelfJNI", "alignSelf", "jni_YGNodeStyleSetAlignSelfJNI", "jni_YGNodeStyleGetAlignContentJNI", "alignContent", "jni_YGNodeStyleSetAlignContentJNI", "jni_YGNodeStyleGetPositionTypeJNI", "positionType", "jni_YGNodeStyleSetPositionTypeJNI",
    "jni_YGNodeStyleGetBoxSizingJNI", "boxSizing", "jni_YGNodeStyleSetBoxSizingJNI", "jni_YGNodeStyleGetFlexWrapJNI", "wrapType", "jni_YGNodeStyleSetFlexWrapJNI", "jni_YGNodeStyleGetOverflowJNI", "overflow", "jni_YGNodeStyleSetOverflowJNI", "jni_YGNodeStyleGetDisplayJNI", "display", "jni_YGNodeStyleSetDisplayJNI", "jni_YGNodeStyleGetFlexJNI", "(J)F", "flex", "jni_YGNodeStyleSetFlexJNI", "jni_YGNodeStyleGetFlexGrowJNI", "flexGrow", "jni_YGNodeStyleSetFlexGrowJNI", "jni_YGNodeStyleGetFlexShrinkJNI", "flexShrink", "jni_YGNodeStyleSetFlexShrinkJNI", "jni_YGNodeStyleGetFlexBasisJNI", "flexBasis", "jni_YGNodeStyleSetFlexBasisJNI", "percent", "jni_YGNodeStyleSetFlexBasisPercentJNI", "jni_YGNodeStyleSetFlexBasisAutoJNI", "jni_YGNodeStyleSetFlexBasisMaxContentJNI", "jni_YGNodeStyleSetFlexBasisFitContentJNI", "jni_YGNodeStyleSetFlexBasisStretchJNI", "edge", "jni_YGNodeStyleGetMarginJNI", "(JI)J", "margin", "jni_YGNodeStyleSetMarginJNI", "(JIF)V", "jni_YGNodeStyleSetMarginPercentJNI", "jni_YGNodeStyleSetMarginAutoJNI", "jni_YGNodeStyleGetPaddingJNI", "padding", "jni_YGNodeStyleSetPaddingJNI", "jni_YGNodeStyleSetPaddingPercentJNI", "jni_YGNodeStyleGetBorderJNI", "(JI)F", "border", "jni_YGNodeStyleSetBorderJNI", "jni_YGNodeStyleGetPositionJNI", "position", "jni_YGNodeStyleSetPositionJNI", "jni_YGNodeStyleSetPositionPercentJNI", "jni_YGNodeStyleSetPositionAutoJNI", "jni_YGNodeStyleGetWidthJNI", "jni_YGNodeStyleSetWidthJNI", "jni_YGNodeStyleSetWidthPercentJNI", "jni_YGNodeStyleSetWidthAutoJNI", "jni_YGNodeStyleSetWidthMaxContentJNI", "jni_YGNodeStyleSetWidthFitContentJNI", "jni_YGNodeStyleSetWidthStretchJNI", "jni_YGNodeStyleGetHeightJNI", "jni_YGNodeStyleSetHeightJNI", "jni_YGNodeStyleSetHeightPercentJNI", "jni_YGNodeStyleSetHeightAutoJNI", "jni_YGNodeStyleSetHeightMaxContentJNI", "jni_YGNodeStyleSetHeightFitContentJNI", "jni_YGNodeStyleSetHeightStretchJNI", "jni_YGNodeStyleGetMinWidthJNI", "minWidth", "jni_YGNodeStyleSetMinWidthJNI", "jni_YGNodeStyleSetMinWidthPercentJNI", "jni_YGNodeStyleSetMinWidthMaxContentJNI", "jni_YGNodeStyleSetMinWidthFitContentJNI",
    "jni_YGNodeStyleSetMinWidthStretchJNI", "jni_YGNodeStyleGetMinHeightJNI", "minHeight", "jni_YGNodeStyleSetMinHeightJNI", "jni_YGNodeStyleSetMinHeightPercentJNI", "jni_YGNodeStyleSetMinHeightMaxContentJNI", "jni_YGNodeStyleSetMinHeightFitContentJNI", "jni_YGNodeStyleSetMinHeightStretchJNI", "jni_YGNodeStyleGetMaxWidthJNI", "maxWidth", "jni_YGNodeStyleSetMaxWidthJNI", "jni_YGNodeStyleSetMaxWidthPercentJNI", "jni_YGNodeStyleSetMaxWidthMaxContentJNI", "jni_YGNodeStyleSetMaxWidthFitContentJNI", "jni_YGNodeStyleSetMaxWidthStretchJNI", "jni_YGNodeStyleGetMaxHeightJNI", "maxheight", "jni_YGNodeStyleSetMaxHeightJNI", "jni_YGNodeStyleSetMaxHeightPercentJNI", "jni_YGNodeStyleSetMaxHeightMaxContentJNI", "jni_YGNodeStyleSetMaxHeightFitContentJNI", "jni_YGNodeStyleSetMaxHeightStretchJNI", "jni_YGNodeStyleGetAspectRatioJNI", "aspectRatio", "jni_YGNodeStyleSetAspectRatioJNI", "gutter", "jni_YGNodeStyleGetGapJNI", "gapLength", "jni_YGNodeStyleSetGapJNI", "jni_YGNodeStyleSetGapPercentJNI", "hasMeasureFunc", "jni_YGNodeSetHasMeasureFuncJNI", "hasMinContentMeasureFunc", "jni_YGNodeSetHasMinContentMeasureFuncJNI", "minContentWidth", "jni_YGNodeSetMinContentWidthJNI", "minContentHeight", "jni_YGNodeSetMinContentHeightJNI", "jni_YGNodeGetMinContentWidthJNI", "jni_YGNodeGetMinContentHeightJNI", "jni_YGNodeSetHasBaselineFuncJNI", "", "styleInputsArray", "size", "jni_YGNodeSetStyleInputsJNI", "(J[FI)V", "jni_YGNodeCloneJNI", "alwaysFormContainingBlock", "jni_YGNodeSetAlwaysFormsContainingBlockJNI", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class YogaNative {
    static {
        SoLoader.m("yoga");
    }

    public static final native void jni_YGConfigFreeJNI(long nativePointer);

    public static final native int jni_YGConfigGetErrataJNI(long nativePointer);

    public static final native long jni_YGConfigNewJNI();

    public static final native void jni_YGConfigSetErrataJNI(long nativePointer, int errata);

    public static final native void jni_YGConfigSetExperimentalFeatureEnabledJNI(long nativePointer, int feature, boolean enabled);

    public static final native void jni_YGConfigSetLoggerJNI(long nativePointer, YogaLogger logger);

    public static final native void jni_YGConfigSetPointScaleFactorJNI(long nativePointer, float pixelsInPoint);

    public static final native void jni_YGConfigSetUseWebDefaultsJNI(long nativePointer, boolean useWebDefaults);

    public static final native void jni_YGNodeCalculateLayoutJNI(long nativePointer, float width, float height, long[] nativePointers, YogaNodeJNIBase[] nodes);

    public static final native long jni_YGNodeCloneJNI(long nativePointer);

    public static final native void jni_YGNodeCopyStyleJNI(long dstNativePointer, long srcNativePointer);

    public static final native void jni_YGNodeFinalizeJNI(long nativePointer);

    public static final native float jni_YGNodeGetMinContentHeightJNI(long nativePointer);

    public static final native float jni_YGNodeGetMinContentWidthJNI(long nativePointer);

    public static final native void jni_YGNodeInsertChildJNI(long nativePointer, long childPointer, int index);

    public static final native boolean jni_YGNodeIsDirtyJNI(long nativePointer);

    public static final native boolean jni_YGNodeIsReferenceBaselineJNI(long nativePointer);

    public static final native void jni_YGNodeMarkDirtyJNI(long nativePointer);

    public static final native long jni_YGNodeNewJNI();

    public static final native long jni_YGNodeNewWithConfigJNI(long configPointer);

    public static final native void jni_YGNodeRemoveAllChildrenJNI(long nativePointer);

    public static final native void jni_YGNodeRemoveChildJNI(long nativePointer, long childPointer);

    public static final native void jni_YGNodeResetJNI(long nativePointer);

    public static final native void jni_YGNodeSetAlwaysFormsContainingBlockJNI(long nativePointer, boolean alwaysFormContainingBlock);

    public static final native void jni_YGNodeSetHasBaselineFuncJNI(long nativePointer, boolean hasMeasureFunc);

    public static final native void jni_YGNodeSetHasMeasureFuncJNI(long nativePointer, boolean hasMeasureFunc);

    public static final native void jni_YGNodeSetHasMinContentMeasureFuncJNI(long nativePointer, boolean hasMinContentMeasureFunc);

    public static final native void jni_YGNodeSetIsReferenceBaselineJNI(long nativePointer, boolean isReferenceBaseline);

    public static final native void jni_YGNodeSetMinContentHeightJNI(long nativePointer, float minContentHeight);

    public static final native void jni_YGNodeSetMinContentWidthJNI(long nativePointer, float minContentWidth);

    public static final native void jni_YGNodeSetStyleInputsJNI(long nativePointer, float[] styleInputsArray, int size);

    public static final native int jni_YGNodeStyleGetAlignContentJNI(long nativePointer);

    public static final native int jni_YGNodeStyleGetAlignItemsJNI(long nativePointer);

    public static final native int jni_YGNodeStyleGetAlignSelfJNI(long nativePointer);

    public static final native float jni_YGNodeStyleGetAspectRatioJNI(long nativePointer);

    public static final native float jni_YGNodeStyleGetBorderJNI(long nativePointer, int edge);

    public static final native int jni_YGNodeStyleGetBoxSizingJNI(long nativePointer);

    public static final native int jni_YGNodeStyleGetDirectionJNI(long nativePointer);

    public static final native int jni_YGNodeStyleGetDisplayJNI(long nativePointer);

    public static final native long jni_YGNodeStyleGetFlexBasisJNI(long nativePointer);

    public static final native int jni_YGNodeStyleGetFlexDirectionJNI(long nativePointer);

    public static final native float jni_YGNodeStyleGetFlexGrowJNI(long nativePointer);

    public static final native float jni_YGNodeStyleGetFlexJNI(long nativePointer);

    public static final native float jni_YGNodeStyleGetFlexShrinkJNI(long nativePointer);

    public static final native int jni_YGNodeStyleGetFlexWrapJNI(long nativePointer);

    public static final native long jni_YGNodeStyleGetGapJNI(long nativePointer, int gutter);

    public static final native long jni_YGNodeStyleGetHeightJNI(long nativePointer);

    public static final native int jni_YGNodeStyleGetJustifyContentJNI(long nativePointer);

    public static final native long jni_YGNodeStyleGetMarginJNI(long nativePointer, int edge);

    public static final native long jni_YGNodeStyleGetMaxHeightJNI(long nativePointer);

    public static final native long jni_YGNodeStyleGetMaxWidthJNI(long nativePointer);

    public static final native long jni_YGNodeStyleGetMinHeightJNI(long nativePointer);

    public static final native long jni_YGNodeStyleGetMinWidthJNI(long nativePointer);

    public static final native int jni_YGNodeStyleGetOverflowJNI(long nativePointer);

    public static final native long jni_YGNodeStyleGetPaddingJNI(long nativePointer, int edge);

    public static final native long jni_YGNodeStyleGetPositionJNI(long nativePointer, int edge);

    public static final native int jni_YGNodeStyleGetPositionTypeJNI(long nativePointer);

    public static final native long jni_YGNodeStyleGetWidthJNI(long nativePointer);

    public static final native void jni_YGNodeStyleSetAlignContentJNI(long nativePointer, int alignContent);

    public static final native void jni_YGNodeStyleSetAlignItemsJNI(long nativePointer, int alignItems);

    public static final native void jni_YGNodeStyleSetAlignSelfJNI(long nativePointer, int alignSelf);

    public static final native void jni_YGNodeStyleSetAspectRatioJNI(long nativePointer, float aspectRatio);

    public static final native void jni_YGNodeStyleSetBorderJNI(long nativePointer, int edge, float border);

    public static final native void jni_YGNodeStyleSetBoxSizingJNI(long nativePointer, int boxSizing);

    public static final native void jni_YGNodeStyleSetDirectionJNI(long nativePointer, int direction);

    public static final native void jni_YGNodeStyleSetDisplayJNI(long nativePointer, int display);

    public static final native void jni_YGNodeStyleSetFlexBasisAutoJNI(long nativePointer);

    public static final native void jni_YGNodeStyleSetFlexBasisFitContentJNI(long nativePointer);

    public static final native void jni_YGNodeStyleSetFlexBasisJNI(long nativePointer, float flexBasis);

    public static final native void jni_YGNodeStyleSetFlexBasisMaxContentJNI(long nativePointer);

    public static final native void jni_YGNodeStyleSetFlexBasisPercentJNI(long nativePointer, float percent);

    public static final native void jni_YGNodeStyleSetFlexBasisStretchJNI(long nativePointer);

    public static final native void jni_YGNodeStyleSetFlexDirectionJNI(long nativePointer, int flexDirection);

    public static final native void jni_YGNodeStyleSetFlexGrowJNI(long nativePointer, float flexGrow);

    public static final native void jni_YGNodeStyleSetFlexJNI(long nativePointer, float flex);

    public static final native void jni_YGNodeStyleSetFlexShrinkJNI(long nativePointer, float flexShrink);

    public static final native void jni_YGNodeStyleSetFlexWrapJNI(long nativePointer, int wrapType);

    public static final native void jni_YGNodeStyleSetGapJNI(long nativePointer, int gutter, float gapLength);

    public static final native void jni_YGNodeStyleSetGapPercentJNI(long nativePointer, int gutter, float gapLength);

    public static final native void jni_YGNodeStyleSetHeightAutoJNI(long nativePointer);

    public static final native void jni_YGNodeStyleSetHeightFitContentJNI(long nativePointer);

    public static final native void jni_YGNodeStyleSetHeightJNI(long nativePointer, float height);

    public static final native void jni_YGNodeStyleSetHeightMaxContentJNI(long nativePointer);

    public static final native void jni_YGNodeStyleSetHeightPercentJNI(long nativePointer, float percent);

    public static final native void jni_YGNodeStyleSetHeightStretchJNI(long nativePointer);

    public static final native void jni_YGNodeStyleSetJustifyContentJNI(long nativePointer, int justifyContent);

    public static final native void jni_YGNodeStyleSetMarginAutoJNI(long nativePointer, int edge);

    public static final native void jni_YGNodeStyleSetMarginJNI(long nativePointer, int edge, float margin);

    public static final native void jni_YGNodeStyleSetMarginPercentJNI(long nativePointer, int edge, float percent);

    public static final native void jni_YGNodeStyleSetMaxHeightFitContentJNI(long nativePointer);

    public static final native void jni_YGNodeStyleSetMaxHeightJNI(long nativePointer, float maxheight);

    public static final native void jni_YGNodeStyleSetMaxHeightMaxContentJNI(long nativePointer);

    public static final native void jni_YGNodeStyleSetMaxHeightPercentJNI(long nativePointer, float percent);

    public static final native void jni_YGNodeStyleSetMaxHeightStretchJNI(long nativePointer);

    public static final native void jni_YGNodeStyleSetMaxWidthFitContentJNI(long nativePointer);

    public static final native void jni_YGNodeStyleSetMaxWidthJNI(long nativePointer, float maxWidth);

    public static final native void jni_YGNodeStyleSetMaxWidthMaxContentJNI(long nativePointer);

    public static final native void jni_YGNodeStyleSetMaxWidthPercentJNI(long nativePointer, float percent);

    public static final native void jni_YGNodeStyleSetMaxWidthStretchJNI(long nativePointer);

    public static final native void jni_YGNodeStyleSetMinHeightFitContentJNI(long nativePointer);

    public static final native void jni_YGNodeStyleSetMinHeightJNI(long nativePointer, float minHeight);

    public static final native void jni_YGNodeStyleSetMinHeightMaxContentJNI(long nativePointer);

    public static final native void jni_YGNodeStyleSetMinHeightPercentJNI(long nativePointer, float percent);

    public static final native void jni_YGNodeStyleSetMinHeightStretchJNI(long nativePointer);

    public static final native void jni_YGNodeStyleSetMinWidthFitContentJNI(long nativePointer);

    public static final native void jni_YGNodeStyleSetMinWidthJNI(long nativePointer, float minWidth);

    public static final native void jni_YGNodeStyleSetMinWidthMaxContentJNI(long nativePointer);

    public static final native void jni_YGNodeStyleSetMinWidthPercentJNI(long nativePointer, float percent);

    public static final native void jni_YGNodeStyleSetMinWidthStretchJNI(long nativePointer);

    public static final native void jni_YGNodeStyleSetOverflowJNI(long nativePointer, int overflow);

    public static final native void jni_YGNodeStyleSetPaddingJNI(long nativePointer, int edge, float padding);

    public static final native void jni_YGNodeStyleSetPaddingPercentJNI(long nativePointer, int edge, float percent);

    public static final native void jni_YGNodeStyleSetPositionAutoJNI(long nativePointer, int edge);

    public static final native void jni_YGNodeStyleSetPositionJNI(long nativePointer, int edge, float position);

    public static final native void jni_YGNodeStyleSetPositionPercentJNI(long nativePointer, int edge, float percent);

    public static final native void jni_YGNodeStyleSetPositionTypeJNI(long nativePointer, int positionType);

    public static final native void jni_YGNodeStyleSetWidthAutoJNI(long nativePointer);

    public static final native void jni_YGNodeStyleSetWidthFitContentJNI(long nativePointer);

    public static final native void jni_YGNodeStyleSetWidthJNI(long nativePointer, float width);

    public static final native void jni_YGNodeStyleSetWidthMaxContentJNI(long nativePointer);

    public static final native void jni_YGNodeStyleSetWidthPercentJNI(long nativePointer, float percent);

    public static final native void jni_YGNodeStyleSetWidthStretchJNI(long nativePointer);

    public static final native void jni_YGNodeSwapChildJNI(long nativePointer, long childPointer, int index);
}
