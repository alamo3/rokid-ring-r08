package com.qcwireless.smart.ui.plate.bean;

import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import com.bumptech.glide.request.target.Target;
import com.realsil.sdk.bbpro.equalizer.EqConstants;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\bS\n\u0002\u0010\u000b\n\u0002\b~\b\u0087\b\u0018\u00002\u00020\u0001B\u0097\u0003\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\t\u0012\b\b\u0002\u0010\r\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000f\u001a\u00020\t\u0012\b\b\u0002\u0010\u0010\u001a\u00020\t\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0015\u001a\u00020\t\u0012\b\b\u0002\u0010\u0016\u001a\u00020\t\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u001b\u001a\u00020\t\u0012\b\b\u0002\u0010\u001c\u001a\u00020\t\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u0002\u0012\b\b\u0002\u0010 \u001a\u00020\u0002\u0012\b\b\u0002\u0010!\u001a\u00020\t\u0012\b\b\u0002\u0010\"\u001a\u00020\t\u0012\b\b\u0002\u0010#\u001a\u00020\t\u0012\b\b\u0002\u0010$\u001a\u00020\t\u0012\b\b\u0002\u0010%\u001a\u00020\u0002\u0012\b\b\u0002\u0010&\u001a\u00020\u0002\u0012\b\b\u0002\u0010'\u001a\u00020\u0002\u0012\b\b\u0002\u0010(\u001a\u00020\u0002\u0012\b\b\u0002\u0010)\u001a\u00020\t\u0012\b\b\u0002\u0010*\u001a\u00020\t\u0012\b\b\u0002\u0010+\u001a\u00020\u0002¢\u0006\u0004\b,\u0010-J\u0010\u0010.\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b.\u0010/J\u0010\u00100\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b0\u0010/J\u0010\u00101\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b1\u0010/J\u0010\u00102\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b2\u0010/J\u0010\u00103\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b3\u0010/J\u0010\u00104\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b4\u0010/J\u0010\u00105\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b5\u00106J\u0010\u00107\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b7\u00106J\u0010\u00108\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b8\u00106J\u0010\u00109\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b9\u0010/J\u0010\u0010:\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b:\u0010/J\u0010\u0010;\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b;\u00106J\u0010\u0010<\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b<\u00106J\u0010\u0010=\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b=\u0010/J\u0010\u0010>\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b>\u0010/J\u0010\u0010?\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b?\u0010/J\u0010\u0010@\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b@\u0010/J\u0010\u0010A\u001a\u00020\tHÆ\u0003¢\u0006\u0004\bA\u00106J\u0010\u0010B\u001a\u00020\tHÆ\u0003¢\u0006\u0004\bB\u00106J\u0010\u0010C\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\bC\u0010/J\u0010\u0010D\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\bD\u0010/J\u0010\u0010E\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\bE\u0010/J\u0010\u0010F\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\bF\u0010/J\u0010\u0010G\u001a\u00020\tHÆ\u0003¢\u0006\u0004\bG\u00106J\u0010\u0010H\u001a\u00020\tHÆ\u0003¢\u0006\u0004\bH\u00106J\u0010\u0010I\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\bI\u0010/J\u0010\u0010J\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\bJ\u0010/J\u0010\u0010K\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\bK\u0010/J\u0010\u0010L\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\bL\u0010/J\u0010\u0010M\u001a\u00020\tHÆ\u0003¢\u0006\u0004\bM\u00106J\u0010\u0010N\u001a\u00020\tHÆ\u0003¢\u0006\u0004\bN\u00106J\u0010\u0010O\u001a\u00020\tHÆ\u0003¢\u0006\u0004\bO\u00106J\u0010\u0010P\u001a\u00020\tHÆ\u0003¢\u0006\u0004\bP\u00106J\u0010\u0010Q\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\bQ\u0010/J\u0010\u0010R\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\bR\u0010/J\u0010\u0010S\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\bS\u0010/J\u0010\u0010T\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\bT\u0010/J\u0010\u0010U\u001a\u00020\tHÆ\u0003¢\u0006\u0004\bU\u00106J\u0010\u0010V\u001a\u00020\tHÆ\u0003¢\u0006\u0004\bV\u00106J\u0010\u0010W\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\bW\u0010/J \u0003\u0010X\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\u00022\b\b\u0002\u0010\u000e\u001a\u00020\u00022\b\b\u0002\u0010\u000f\u001a\u00020\t2\b\b\u0002\u0010\u0010\u001a\u00020\t2\b\b\u0002\u0010\u0011\u001a\u00020\u00022\b\b\u0002\u0010\u0012\u001a\u00020\u00022\b\b\u0002\u0010\u0013\u001a\u00020\u00022\b\b\u0002\u0010\u0014\u001a\u00020\u00022\b\b\u0002\u0010\u0015\u001a\u00020\t2\b\b\u0002\u0010\u0016\u001a\u00020\t2\b\b\u0002\u0010\u0017\u001a\u00020\u00022\b\b\u0002\u0010\u0018\u001a\u00020\u00022\b\b\u0002\u0010\u0019\u001a\u00020\u00022\b\b\u0002\u0010\u001a\u001a\u00020\u00022\b\b\u0002\u0010\u001b\u001a\u00020\t2\b\b\u0002\u0010\u001c\u001a\u00020\t2\b\b\u0002\u0010\u001d\u001a\u00020\u00022\b\b\u0002\u0010\u001e\u001a\u00020\u00022\b\b\u0002\u0010\u001f\u001a\u00020\u00022\b\b\u0002\u0010 \u001a\u00020\u00022\b\b\u0002\u0010!\u001a\u00020\t2\b\b\u0002\u0010\"\u001a\u00020\t2\b\b\u0002\u0010#\u001a\u00020\t2\b\b\u0002\u0010$\u001a\u00020\t2\b\b\u0002\u0010%\u001a\u00020\u00022\b\b\u0002\u0010&\u001a\u00020\u00022\b\b\u0002\u0010'\u001a\u00020\u00022\b\b\u0002\u0010(\u001a\u00020\u00022\b\b\u0002\u0010)\u001a\u00020\t2\b\b\u0002\u0010*\u001a\u00020\t2\b\b\u0002\u0010+\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\bX\u0010YJ\u0010\u0010Z\u001a\u00020\tHÖ\u0001¢\u0006\u0004\bZ\u00106J\u0010\u0010[\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b[\u0010/J\u001a\u0010^\u001a\u00020]2\b\u0010\\\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b^\u0010_R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b`\u0010a\u001a\u0004\bb\u0010/\"\u0004\bc\u0010dR\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\be\u0010a\u001a\u0004\bf\u0010/\"\u0004\bg\u0010dR\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bh\u0010a\u001a\u0004\bi\u0010/\"\u0004\bj\u0010dR\"\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bk\u0010a\u001a\u0004\bl\u0010/\"\u0004\bm\u0010dR\"\u0010\u0007\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bn\u0010a\u001a\u0004\bo\u0010/\"\u0004\bp\u0010dR\"\u0010\b\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bq\u0010a\u001a\u0004\br\u0010/\"\u0004\bs\u0010dR\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bt\u0010u\u001a\u0004\bv\u00106\"\u0004\bw\u0010xR\"\u0010\u000b\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\by\u0010u\u001a\u0004\bz\u00106\"\u0004\b{\u0010xR\"\u0010\f\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b|\u0010u\u001a\u0004\b}\u00106\"\u0004\b~\u0010xR$\u0010\r\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b\u007f\u0010a\u001a\u0005\b\u0080\u0001\u0010/\"\u0005\b\u0081\u0001\u0010dR%\u0010\u000e\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0082\u0001\u0010a\u001a\u0005\b\u0083\u0001\u0010/\"\u0005\b\u0084\u0001\u0010dR%\u0010\u000f\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0085\u0001\u0010u\u001a\u0005\b\u0086\u0001\u00106\"\u0005\b\u0087\u0001\u0010xR%\u0010\u0010\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0088\u0001\u0010u\u001a\u0005\b\u0089\u0001\u00106\"\u0005\b\u008a\u0001\u0010xR%\u0010\u0011\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u008b\u0001\u0010a\u001a\u0005\b\u008c\u0001\u0010/\"\u0005\b\u008d\u0001\u0010dR%\u0010\u0012\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u008e\u0001\u0010a\u001a\u0005\b\u008f\u0001\u0010/\"\u0005\b\u0090\u0001\u0010dR%\u0010\u0013\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0091\u0001\u0010a\u001a\u0005\b\u0092\u0001\u0010/\"\u0005\b\u0093\u0001\u0010dR%\u0010\u0014\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0094\u0001\u0010a\u001a\u0005\b\u0095\u0001\u0010/\"\u0005\b\u0096\u0001\u0010dR%\u0010\u0015\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0097\u0001\u0010u\u001a\u0005\b\u0098\u0001\u00106\"\u0005\b\u0099\u0001\u0010xR%\u0010\u0016\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u009a\u0001\u0010u\u001a\u0005\b\u009b\u0001\u00106\"\u0005\b\u009c\u0001\u0010xR%\u0010\u0017\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u009d\u0001\u0010a\u001a\u0005\b\u009e\u0001\u0010/\"\u0005\b\u009f\u0001\u0010dR%\u0010\u0018\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b \u0001\u0010a\u001a\u0005\b¡\u0001\u0010/\"\u0005\b¢\u0001\u0010dR%\u0010\u0019\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b£\u0001\u0010a\u001a\u0005\b¤\u0001\u0010/\"\u0005\b¥\u0001\u0010dR%\u0010\u001a\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b¦\u0001\u0010a\u001a\u0005\b§\u0001\u0010/\"\u0005\b¨\u0001\u0010dR%\u0010\u001b\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b©\u0001\u0010u\u001a\u0005\bª\u0001\u00106\"\u0005\b«\u0001\u0010xR%\u0010\u001c\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b¬\u0001\u0010u\u001a\u0005\b\u00ad\u0001\u00106\"\u0005\b®\u0001\u0010xR%\u0010\u001d\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b¯\u0001\u0010a\u001a\u0005\b°\u0001\u0010/\"\u0005\b±\u0001\u0010dR%\u0010\u001e\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b²\u0001\u0010a\u001a\u0005\b³\u0001\u0010/\"\u0005\b´\u0001\u0010dR%\u0010\u001f\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bµ\u0001\u0010a\u001a\u0005\b¶\u0001\u0010/\"\u0005\b·\u0001\u0010dR%\u0010 \u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b¸\u0001\u0010a\u001a\u0005\b¹\u0001\u0010/\"\u0005\bº\u0001\u0010dR%\u0010!\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b»\u0001\u0010u\u001a\u0005\b¼\u0001\u00106\"\u0005\b½\u0001\u0010xR%\u0010\"\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b¾\u0001\u0010u\u001a\u0005\b¿\u0001\u00106\"\u0005\bÀ\u0001\u0010xR%\u0010#\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÁ\u0001\u0010u\u001a\u0005\bÂ\u0001\u00106\"\u0005\bÃ\u0001\u0010xR%\u0010$\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÄ\u0001\u0010u\u001a\u0005\bÅ\u0001\u00106\"\u0005\bÆ\u0001\u0010xR%\u0010%\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÇ\u0001\u0010a\u001a\u0005\bÈ\u0001\u0010/\"\u0005\bÉ\u0001\u0010dR$\u0010&\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\ba\u0010a\u001a\u0005\bÊ\u0001\u0010/\"\u0005\bË\u0001\u0010dR%\u0010'\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÌ\u0001\u0010a\u001a\u0005\bÍ\u0001\u0010/\"\u0005\bÎ\u0001\u0010dR%\u0010(\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÏ\u0001\u0010a\u001a\u0005\bÐ\u0001\u0010/\"\u0005\bÑ\u0001\u0010dR%\u0010)\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÒ\u0001\u0010u\u001a\u0005\bÓ\u0001\u00106\"\u0005\bÔ\u0001\u0010xR%\u0010*\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÕ\u0001\u0010u\u001a\u0005\bÖ\u0001\u00106\"\u0005\b×\u0001\u0010xR%\u0010+\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bØ\u0001\u0010a\u001a\u0005\bÙ\u0001\u0010/\"\u0005\bÚ\u0001\u0010d¨\u0006Û\u0001"}, d2 = {"Lcom/qcwireless/smart/ui/plate/bean/DiyWatchFaceSettingBean;", "", "", "watchWidth", "watchHeight", "watchScreenType", "picLight", "dataType", "textColor", "", "imageUrl", "localImageUrl", "localDefaultImageUrl", "batteryLeft", "batteryTop", "batteryImageUrl", "localBatteryImageUrl", "batteryWidth", "batteryHeight", "hourLeft", "hourTop", "hourImageUrl", "localHourImageUrl", "hourWidth", "hourHeight", "dataLeft", "dataTop", "dataImageUrl", "localDataImageUrl", "dataWidth", "dataHeight", "colorPickerX", "colorPickerY", "stepIconUrl", "calorieIconUrl", "weatherIconUrl", "heartIconUrl", "room", "toDevicePx", "totalNeedle", "currNeed", "needleBg", "needleBgLocal", "radius", "<init>", "(IIIIIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;IIIILjava/lang/String;Ljava/lang/String;IIIILjava/lang/String;Ljava/lang/String;IIIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIIILjava/lang/String;Ljava/lang/String;I)V", "component1", "()I", "component2", "component3", "component4", "component5", "component6", "component7", "()Ljava/lang/String;", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "component32", "component33", "component34", "component35", "component36", "component37", "component38", "component39", "component40", "copy", "(IIIIIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;IIIILjava/lang/String;Ljava/lang/String;IIIILjava/lang/String;Ljava/lang/String;IIIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIIILjava/lang/String;Ljava/lang/String;I)Lcom/qcwireless/smart/ui/plate/bean/DiyWatchFaceSettingBean;", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "getWatchWidth", "setWatchWidth", "(I)V", "b", "getWatchHeight", "setWatchHeight", "c", "getWatchScreenType", "setWatchScreenType", "d", "getPicLight", "setPicLight", "e", "getDataType", "setDataType", "f", "getTextColor", "setTextColor", "g", "Ljava/lang/String;", "getImageUrl", "setImageUrl", "(Ljava/lang/String;)V", "h", "getLocalImageUrl", "setLocalImageUrl", "i", "getLocalDefaultImageUrl", "setLocalDefaultImageUrl", "j", "getBatteryLeft", "setBatteryLeft", "k", "getBatteryTop", "setBatteryTop", "l", "getBatteryImageUrl", "setBatteryImageUrl", "m", "getLocalBatteryImageUrl", "setLocalBatteryImageUrl", "n", "getBatteryWidth", "setBatteryWidth", "o", "getBatteryHeight", "setBatteryHeight", "p", "getHourLeft", "setHourLeft", "q", "getHourTop", "setHourTop", "r", "getHourImageUrl", "setHourImageUrl", "s", "getLocalHourImageUrl", "setLocalHourImageUrl", "t", "getHourWidth", "setHourWidth", "u", "getHourHeight", "setHourHeight", "v", "getDataLeft", "setDataLeft", "w", "getDataTop", "setDataTop", "x", "getDataImageUrl", "setDataImageUrl", "y", "getLocalDataImageUrl", "setLocalDataImageUrl", "z", "getDataWidth", "setDataWidth", "A", "getDataHeight", "setDataHeight", "B", "getColorPickerX", "setColorPickerX", "C", "getColorPickerY", "setColorPickerY", "D", "getStepIconUrl", "setStepIconUrl", "E", "getCalorieIconUrl", "setCalorieIconUrl", "F", "getWeatherIconUrl", "setWeatherIconUrl", "G", "getHeartIconUrl", "setHeartIconUrl", "H", "getRoom", "setRoom", "getToDevicePx", "setToDevicePx", "J", "getTotalNeedle", "setTotalNeedle", "K", "getCurrNeed", "setCurrNeed", "L", "getNeedleBg", "setNeedleBg", "M", "getNeedleBgLocal", "setNeedleBgLocal", "N", "getRadius", "setRadius", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class DiyWatchFaceSettingBean {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata and from toString */
    public int dataHeight;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata and from toString */
    public int colorPickerX;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata and from toString */
    public int colorPickerY;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata and from toString */
    public String stepIconUrl;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata and from toString */
    public String calorieIconUrl;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata and from toString */
    public String weatherIconUrl;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata and from toString */
    public String heartIconUrl;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata and from toString */
    public int room;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata and from toString */
    public int toDevicePx;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata and from toString */
    public int totalNeedle;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata and from toString */
    public int currNeed;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata and from toString */
    public String needleBg;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata and from toString */
    public String needleBgLocal;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata and from toString */
    public int radius;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public int watchWidth;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public int watchHeight;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public int watchScreenType;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public int picLight;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public int dataType;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public int textColor;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public String imageUrl;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    public String localImageUrl;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public String localDefaultImageUrl;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public int batteryLeft;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    public int batteryTop;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
    public String batteryImageUrl;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
    public String localBatteryImageUrl;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
    public int batteryWidth;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
    public int batteryHeight;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata and from toString */
    public int hourLeft;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata and from toString */
    public int hourTop;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata and from toString */
    public String hourImageUrl;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata and from toString */
    public String localHourImageUrl;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata and from toString */
    public int hourWidth;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata and from toString */
    public int hourHeight;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata and from toString */
    public int dataLeft;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata and from toString */
    public int dataTop;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata and from toString */
    public String dataImageUrl;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata and from toString */
    public String localDataImageUrl;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata and from toString */
    public int dataWidth;

    public DiyWatchFaceSettingBean() {
        this(0, 0, 0, 0, 0, 0, null, null, null, 0, 0, null, null, 0, 0, 0, 0, null, null, 0, 0, 0, 0, null, null, 0, 0, 0, 0, null, null, null, null, 0, 0, 0, 0, null, null, 0, -1, 255, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getWatchWidth() {
        return this.watchWidth;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getBatteryLeft() {
        return this.batteryLeft;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getBatteryTop() {
        return this.batteryTop;
    }

    @NotNull
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getBatteryImageUrl() {
        return this.batteryImageUrl;
    }

    @NotNull
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getLocalBatteryImageUrl() {
        return this.localBatteryImageUrl;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final int getBatteryWidth() {
        return this.batteryWidth;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final int getBatteryHeight() {
        return this.batteryHeight;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final int getHourLeft() {
        return this.hourLeft;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final int getHourTop() {
        return this.hourTop;
    }

    @NotNull
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getHourImageUrl() {
        return this.hourImageUrl;
    }

    @NotNull
    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getLocalHourImageUrl() {
        return this.localHourImageUrl;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getWatchHeight() {
        return this.watchHeight;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final int getHourWidth() {
        return this.hourWidth;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final int getHourHeight() {
        return this.hourHeight;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final int getDataLeft() {
        return this.dataLeft;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final int getDataTop() {
        return this.dataTop;
    }

    @NotNull
    /* JADX INFO: renamed from: component24, reason: from getter */
    public final String getDataImageUrl() {
        return this.dataImageUrl;
    }

    @NotNull
    /* JADX INFO: renamed from: component25, reason: from getter */
    public final String getLocalDataImageUrl() {
        return this.localDataImageUrl;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final int getDataWidth() {
        return this.dataWidth;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final int getDataHeight() {
        return this.dataHeight;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    public final int getColorPickerX() {
        return this.colorPickerX;
    }

    /* JADX INFO: renamed from: component29, reason: from getter */
    public final int getColorPickerY() {
        return this.colorPickerY;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getWatchScreenType() {
        return this.watchScreenType;
    }

    @NotNull
    /* JADX INFO: renamed from: component30, reason: from getter */
    public final String getStepIconUrl() {
        return this.stepIconUrl;
    }

    @NotNull
    /* JADX INFO: renamed from: component31, reason: from getter */
    public final String getCalorieIconUrl() {
        return this.calorieIconUrl;
    }

    @NotNull
    /* JADX INFO: renamed from: component32, reason: from getter */
    public final String getWeatherIconUrl() {
        return this.weatherIconUrl;
    }

    @NotNull
    /* JADX INFO: renamed from: component33, reason: from getter */
    public final String getHeartIconUrl() {
        return this.heartIconUrl;
    }

    /* JADX INFO: renamed from: component34, reason: from getter */
    public final int getRoom() {
        return this.room;
    }

    /* JADX INFO: renamed from: component35, reason: from getter */
    public final int getToDevicePx() {
        return this.toDevicePx;
    }

    /* JADX INFO: renamed from: component36, reason: from getter */
    public final int getTotalNeedle() {
        return this.totalNeedle;
    }

    /* JADX INFO: renamed from: component37, reason: from getter */
    public final int getCurrNeed() {
        return this.currNeed;
    }

    @NotNull
    /* JADX INFO: renamed from: component38, reason: from getter */
    public final String getNeedleBg() {
        return this.needleBg;
    }

    @NotNull
    /* JADX INFO: renamed from: component39, reason: from getter */
    public final String getNeedleBgLocal() {
        return this.needleBgLocal;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getPicLight() {
        return this.picLight;
    }

    /* JADX INFO: renamed from: component40, reason: from getter */
    public final int getRadius() {
        return this.radius;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getDataType() {
        return this.dataType;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getTextColor() {
        return this.textColor;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getLocalImageUrl() {
        return this.localImageUrl;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getLocalDefaultImageUrl() {
        return this.localDefaultImageUrl;
    }

    @NotNull
    public final DiyWatchFaceSettingBean copy(int watchWidth, int watchHeight, int watchScreenType, int picLight, int dataType, int textColor, @NotNull String imageUrl, @NotNull String localImageUrl, @NotNull String localDefaultImageUrl, int batteryLeft, int batteryTop, @NotNull String batteryImageUrl, @NotNull String localBatteryImageUrl, int batteryWidth, int batteryHeight, int hourLeft, int hourTop, @NotNull String hourImageUrl, @NotNull String localHourImageUrl, int hourWidth, int hourHeight, int dataLeft, int dataTop, @NotNull String dataImageUrl, @NotNull String localDataImageUrl, int dataWidth, int dataHeight, int colorPickerX, int colorPickerY, @NotNull String stepIconUrl, @NotNull String calorieIconUrl, @NotNull String weatherIconUrl, @NotNull String heartIconUrl, int room, int toDevicePx, int totalNeedle, int currNeed, @NotNull String needleBg, @NotNull String needleBgLocal, int radius) {
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(localImageUrl, "localImageUrl");
        Intrinsics.checkNotNullParameter(localDefaultImageUrl, "localDefaultImageUrl");
        Intrinsics.checkNotNullParameter(batteryImageUrl, "batteryImageUrl");
        Intrinsics.checkNotNullParameter(localBatteryImageUrl, "localBatteryImageUrl");
        Intrinsics.checkNotNullParameter(hourImageUrl, "hourImageUrl");
        Intrinsics.checkNotNullParameter(localHourImageUrl, "localHourImageUrl");
        Intrinsics.checkNotNullParameter(dataImageUrl, "dataImageUrl");
        Intrinsics.checkNotNullParameter(localDataImageUrl, "localDataImageUrl");
        Intrinsics.checkNotNullParameter(stepIconUrl, "stepIconUrl");
        Intrinsics.checkNotNullParameter(calorieIconUrl, "calorieIconUrl");
        Intrinsics.checkNotNullParameter(weatherIconUrl, "weatherIconUrl");
        Intrinsics.checkNotNullParameter(heartIconUrl, "heartIconUrl");
        Intrinsics.checkNotNullParameter(needleBg, "needleBg");
        Intrinsics.checkNotNullParameter(needleBgLocal, "needleBgLocal");
        return new DiyWatchFaceSettingBean(watchWidth, watchHeight, watchScreenType, picLight, dataType, textColor, imageUrl, localImageUrl, localDefaultImageUrl, batteryLeft, batteryTop, batteryImageUrl, localBatteryImageUrl, batteryWidth, batteryHeight, hourLeft, hourTop, hourImageUrl, localHourImageUrl, hourWidth, hourHeight, dataLeft, dataTop, dataImageUrl, localDataImageUrl, dataWidth, dataHeight, colorPickerX, colorPickerY, stepIconUrl, calorieIconUrl, weatherIconUrl, heartIconUrl, room, toDevicePx, totalNeedle, currNeed, needleBg, needleBgLocal, radius);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DiyWatchFaceSettingBean)) {
            return false;
        }
        DiyWatchFaceSettingBean diyWatchFaceSettingBean = (DiyWatchFaceSettingBean) other;
        return this.watchWidth == diyWatchFaceSettingBean.watchWidth && this.watchHeight == diyWatchFaceSettingBean.watchHeight && this.watchScreenType == diyWatchFaceSettingBean.watchScreenType && this.picLight == diyWatchFaceSettingBean.picLight && this.dataType == diyWatchFaceSettingBean.dataType && this.textColor == diyWatchFaceSettingBean.textColor && Intrinsics.areEqual(this.imageUrl, diyWatchFaceSettingBean.imageUrl) && Intrinsics.areEqual(this.localImageUrl, diyWatchFaceSettingBean.localImageUrl) && Intrinsics.areEqual(this.localDefaultImageUrl, diyWatchFaceSettingBean.localDefaultImageUrl) && this.batteryLeft == diyWatchFaceSettingBean.batteryLeft && this.batteryTop == diyWatchFaceSettingBean.batteryTop && Intrinsics.areEqual(this.batteryImageUrl, diyWatchFaceSettingBean.batteryImageUrl) && Intrinsics.areEqual(this.localBatteryImageUrl, diyWatchFaceSettingBean.localBatteryImageUrl) && this.batteryWidth == diyWatchFaceSettingBean.batteryWidth && this.batteryHeight == diyWatchFaceSettingBean.batteryHeight && this.hourLeft == diyWatchFaceSettingBean.hourLeft && this.hourTop == diyWatchFaceSettingBean.hourTop && Intrinsics.areEqual(this.hourImageUrl, diyWatchFaceSettingBean.hourImageUrl) && Intrinsics.areEqual(this.localHourImageUrl, diyWatchFaceSettingBean.localHourImageUrl) && this.hourWidth == diyWatchFaceSettingBean.hourWidth && this.hourHeight == diyWatchFaceSettingBean.hourHeight && this.dataLeft == diyWatchFaceSettingBean.dataLeft && this.dataTop == diyWatchFaceSettingBean.dataTop && Intrinsics.areEqual(this.dataImageUrl, diyWatchFaceSettingBean.dataImageUrl) && Intrinsics.areEqual(this.localDataImageUrl, diyWatchFaceSettingBean.localDataImageUrl) && this.dataWidth == diyWatchFaceSettingBean.dataWidth && this.dataHeight == diyWatchFaceSettingBean.dataHeight && this.colorPickerX == diyWatchFaceSettingBean.colorPickerX && this.colorPickerY == diyWatchFaceSettingBean.colorPickerY && Intrinsics.areEqual(this.stepIconUrl, diyWatchFaceSettingBean.stepIconUrl) && Intrinsics.areEqual(this.calorieIconUrl, diyWatchFaceSettingBean.calorieIconUrl) && Intrinsics.areEqual(this.weatherIconUrl, diyWatchFaceSettingBean.weatherIconUrl) && Intrinsics.areEqual(this.heartIconUrl, diyWatchFaceSettingBean.heartIconUrl) && this.room == diyWatchFaceSettingBean.room && this.toDevicePx == diyWatchFaceSettingBean.toDevicePx && this.totalNeedle == diyWatchFaceSettingBean.totalNeedle && this.currNeed == diyWatchFaceSettingBean.currNeed && Intrinsics.areEqual(this.needleBg, diyWatchFaceSettingBean.needleBg) && Intrinsics.areEqual(this.needleBgLocal, diyWatchFaceSettingBean.needleBgLocal) && this.radius == diyWatchFaceSettingBean.radius;
    }

    public final int getBatteryHeight() {
        return this.batteryHeight;
    }

    @NotNull
    public final String getBatteryImageUrl() {
        return this.batteryImageUrl;
    }

    public final int getBatteryLeft() {
        return this.batteryLeft;
    }

    public final int getBatteryTop() {
        return this.batteryTop;
    }

    public final int getBatteryWidth() {
        return this.batteryWidth;
    }

    @NotNull
    public final String getCalorieIconUrl() {
        return this.calorieIconUrl;
    }

    public final int getColorPickerX() {
        return this.colorPickerX;
    }

    public final int getColorPickerY() {
        return this.colorPickerY;
    }

    public final int getCurrNeed() {
        return this.currNeed;
    }

    public final int getDataHeight() {
        return this.dataHeight;
    }

    @NotNull
    public final String getDataImageUrl() {
        return this.dataImageUrl;
    }

    public final int getDataLeft() {
        return this.dataLeft;
    }

    public final int getDataTop() {
        return this.dataTop;
    }

    public final int getDataType() {
        return this.dataType;
    }

    public final int getDataWidth() {
        return this.dataWidth;
    }

    @NotNull
    public final String getHeartIconUrl() {
        return this.heartIconUrl;
    }

    public final int getHourHeight() {
        return this.hourHeight;
    }

    @NotNull
    public final String getHourImageUrl() {
        return this.hourImageUrl;
    }

    public final int getHourLeft() {
        return this.hourLeft;
    }

    public final int getHourTop() {
        return this.hourTop;
    }

    public final int getHourWidth() {
        return this.hourWidth;
    }

    @NotNull
    public final String getImageUrl() {
        return this.imageUrl;
    }

    @NotNull
    public final String getLocalBatteryImageUrl() {
        return this.localBatteryImageUrl;
    }

    @NotNull
    public final String getLocalDataImageUrl() {
        return this.localDataImageUrl;
    }

    @NotNull
    public final String getLocalDefaultImageUrl() {
        return this.localDefaultImageUrl;
    }

    @NotNull
    public final String getLocalHourImageUrl() {
        return this.localHourImageUrl;
    }

    @NotNull
    public final String getLocalImageUrl() {
        return this.localImageUrl;
    }

    @NotNull
    public final String getNeedleBg() {
        return this.needleBg;
    }

    @NotNull
    public final String getNeedleBgLocal() {
        return this.needleBgLocal;
    }

    public final int getPicLight() {
        return this.picLight;
    }

    public final int getRadius() {
        return this.radius;
    }

    public final int getRoom() {
        return this.room;
    }

    @NotNull
    public final String getStepIconUrl() {
        return this.stepIconUrl;
    }

    public final int getTextColor() {
        return this.textColor;
    }

    public final int getToDevicePx() {
        return this.toDevicePx;
    }

    public final int getTotalNeedle() {
        return this.totalNeedle;
    }

    public final int getWatchHeight() {
        return this.watchHeight;
    }

    public final int getWatchScreenType() {
        return this.watchScreenType;
    }

    public final int getWatchWidth() {
        return this.watchWidth;
    }

    @NotNull
    public final String getWeatherIconUrl() {
        return this.weatherIconUrl;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((Integer.hashCode(this.watchWidth) * 31) + Integer.hashCode(this.watchHeight)) * 31) + Integer.hashCode(this.watchScreenType)) * 31) + Integer.hashCode(this.picLight)) * 31) + Integer.hashCode(this.dataType)) * 31) + Integer.hashCode(this.textColor)) * 31) + this.imageUrl.hashCode()) * 31) + this.localImageUrl.hashCode()) * 31) + this.localDefaultImageUrl.hashCode()) * 31) + Integer.hashCode(this.batteryLeft)) * 31) + Integer.hashCode(this.batteryTop)) * 31) + this.batteryImageUrl.hashCode()) * 31) + this.localBatteryImageUrl.hashCode()) * 31) + Integer.hashCode(this.batteryWidth)) * 31) + Integer.hashCode(this.batteryHeight)) * 31) + Integer.hashCode(this.hourLeft)) * 31) + Integer.hashCode(this.hourTop)) * 31) + this.hourImageUrl.hashCode()) * 31) + this.localHourImageUrl.hashCode()) * 31) + Integer.hashCode(this.hourWidth)) * 31) + Integer.hashCode(this.hourHeight)) * 31) + Integer.hashCode(this.dataLeft)) * 31) + Integer.hashCode(this.dataTop)) * 31) + this.dataImageUrl.hashCode()) * 31) + this.localDataImageUrl.hashCode()) * 31) + Integer.hashCode(this.dataWidth)) * 31) + Integer.hashCode(this.dataHeight)) * 31) + Integer.hashCode(this.colorPickerX)) * 31) + Integer.hashCode(this.colorPickerY)) * 31) + this.stepIconUrl.hashCode()) * 31) + this.calorieIconUrl.hashCode()) * 31) + this.weatherIconUrl.hashCode()) * 31) + this.heartIconUrl.hashCode()) * 31) + Integer.hashCode(this.room)) * 31) + Integer.hashCode(this.toDevicePx)) * 31) + Integer.hashCode(this.totalNeedle)) * 31) + Integer.hashCode(this.currNeed)) * 31) + this.needleBg.hashCode()) * 31) + this.needleBgLocal.hashCode()) * 31) + Integer.hashCode(this.radius);
    }

    public final void setBatteryHeight(int i) {
        this.batteryHeight = i;
    }

    public final void setBatteryImageUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.batteryImageUrl = str;
    }

    public final void setBatteryLeft(int i) {
        this.batteryLeft = i;
    }

    public final void setBatteryTop(int i) {
        this.batteryTop = i;
    }

    public final void setBatteryWidth(int i) {
        this.batteryWidth = i;
    }

    public final void setCalorieIconUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.calorieIconUrl = str;
    }

    public final void setColorPickerX(int i) {
        this.colorPickerX = i;
    }

    public final void setColorPickerY(int i) {
        this.colorPickerY = i;
    }

    public final void setCurrNeed(int i) {
        this.currNeed = i;
    }

    public final void setDataHeight(int i) {
        this.dataHeight = i;
    }

    public final void setDataImageUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.dataImageUrl = str;
    }

    public final void setDataLeft(int i) {
        this.dataLeft = i;
    }

    public final void setDataTop(int i) {
        this.dataTop = i;
    }

    public final void setDataType(int i) {
        this.dataType = i;
    }

    public final void setDataWidth(int i) {
        this.dataWidth = i;
    }

    public final void setHeartIconUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.heartIconUrl = str;
    }

    public final void setHourHeight(int i) {
        this.hourHeight = i;
    }

    public final void setHourImageUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.hourImageUrl = str;
    }

    public final void setHourLeft(int i) {
        this.hourLeft = i;
    }

    public final void setHourTop(int i) {
        this.hourTop = i;
    }

    public final void setHourWidth(int i) {
        this.hourWidth = i;
    }

    public final void setImageUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.imageUrl = str;
    }

    public final void setLocalBatteryImageUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.localBatteryImageUrl = str;
    }

    public final void setLocalDataImageUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.localDataImageUrl = str;
    }

    public final void setLocalDefaultImageUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.localDefaultImageUrl = str;
    }

    public final void setLocalHourImageUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.localHourImageUrl = str;
    }

    public final void setLocalImageUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.localImageUrl = str;
    }

    public final void setNeedleBg(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.needleBg = str;
    }

    public final void setNeedleBgLocal(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.needleBgLocal = str;
    }

    public final void setPicLight(int i) {
        this.picLight = i;
    }

    public final void setRadius(int i) {
        this.radius = i;
    }

    public final void setRoom(int i) {
        this.room = i;
    }

    public final void setStepIconUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.stepIconUrl = str;
    }

    public final void setTextColor(int i) {
        this.textColor = i;
    }

    public final void setToDevicePx(int i) {
        this.toDevicePx = i;
    }

    public final void setTotalNeedle(int i) {
        this.totalNeedle = i;
    }

    public final void setWatchHeight(int i) {
        this.watchHeight = i;
    }

    public final void setWatchScreenType(int i) {
        this.watchScreenType = i;
    }

    public final void setWatchWidth(int i) {
        this.watchWidth = i;
    }

    public final void setWeatherIconUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.weatherIconUrl = str;
    }

    @NotNull
    public String toString() {
        return "DiyWatchFaceSettingBean(watchWidth=" + this.watchWidth + ", watchHeight=" + this.watchHeight + ", watchScreenType=" + this.watchScreenType + ", picLight=" + this.picLight + ", dataType=" + this.dataType + ", textColor=" + this.textColor + ", imageUrl=" + this.imageUrl + ", localImageUrl=" + this.localImageUrl + ", localDefaultImageUrl=" + this.localDefaultImageUrl + ", batteryLeft=" + this.batteryLeft + ", batteryTop=" + this.batteryTop + ", batteryImageUrl=" + this.batteryImageUrl + ", localBatteryImageUrl=" + this.localBatteryImageUrl + ", batteryWidth=" + this.batteryWidth + ", batteryHeight=" + this.batteryHeight + ", hourLeft=" + this.hourLeft + ", hourTop=" + this.hourTop + ", hourImageUrl=" + this.hourImageUrl + ", localHourImageUrl=" + this.localHourImageUrl + ", hourWidth=" + this.hourWidth + ", hourHeight=" + this.hourHeight + ", dataLeft=" + this.dataLeft + ", dataTop=" + this.dataTop + ", dataImageUrl=" + this.dataImageUrl + ", localDataImageUrl=" + this.localDataImageUrl + ", dataWidth=" + this.dataWidth + ", dataHeight=" + this.dataHeight + ", colorPickerX=" + this.colorPickerX + ", colorPickerY=" + this.colorPickerY + ", stepIconUrl=" + this.stepIconUrl + ", calorieIconUrl=" + this.calorieIconUrl + ", weatherIconUrl=" + this.weatherIconUrl + ", heartIconUrl=" + this.heartIconUrl + ", room=" + this.room + ", toDevicePx=" + this.toDevicePx + ", totalNeedle=" + this.totalNeedle + ", currNeed=" + this.currNeed + ", needleBg=" + this.needleBg + ", needleBgLocal=" + this.needleBgLocal + ", radius=" + this.radius + ")";
    }

    public DiyWatchFaceSettingBean(int i, int i2, int i3, int i4, int i5, int i6, @NotNull String imageUrl, @NotNull String localImageUrl, @NotNull String localDefaultImageUrl, int i7, int i8, @NotNull String batteryImageUrl, @NotNull String localBatteryImageUrl, int i9, int i10, int i11, int i12, @NotNull String hourImageUrl, @NotNull String localHourImageUrl, int i13, int i14, int i15, int i16, @NotNull String dataImageUrl, @NotNull String localDataImageUrl, int i17, int i18, int i19, int i20, @NotNull String stepIconUrl, @NotNull String calorieIconUrl, @NotNull String weatherIconUrl, @NotNull String heartIconUrl, int i21, int i22, int i23, int i24, @NotNull String needleBg, @NotNull String needleBgLocal, int i25) {
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(localImageUrl, "localImageUrl");
        Intrinsics.checkNotNullParameter(localDefaultImageUrl, "localDefaultImageUrl");
        Intrinsics.checkNotNullParameter(batteryImageUrl, "batteryImageUrl");
        Intrinsics.checkNotNullParameter(localBatteryImageUrl, "localBatteryImageUrl");
        Intrinsics.checkNotNullParameter(hourImageUrl, "hourImageUrl");
        Intrinsics.checkNotNullParameter(localHourImageUrl, "localHourImageUrl");
        Intrinsics.checkNotNullParameter(dataImageUrl, "dataImageUrl");
        Intrinsics.checkNotNullParameter(localDataImageUrl, "localDataImageUrl");
        Intrinsics.checkNotNullParameter(stepIconUrl, "stepIconUrl");
        Intrinsics.checkNotNullParameter(calorieIconUrl, "calorieIconUrl");
        Intrinsics.checkNotNullParameter(weatherIconUrl, "weatherIconUrl");
        Intrinsics.checkNotNullParameter(heartIconUrl, "heartIconUrl");
        Intrinsics.checkNotNullParameter(needleBg, "needleBg");
        Intrinsics.checkNotNullParameter(needleBgLocal, "needleBgLocal");
        this.watchWidth = i;
        this.watchHeight = i2;
        this.watchScreenType = i3;
        this.picLight = i4;
        this.dataType = i5;
        this.textColor = i6;
        this.imageUrl = imageUrl;
        this.localImageUrl = localImageUrl;
        this.localDefaultImageUrl = localDefaultImageUrl;
        this.batteryLeft = i7;
        this.batteryTop = i8;
        this.batteryImageUrl = batteryImageUrl;
        this.localBatteryImageUrl = localBatteryImageUrl;
        this.batteryWidth = i9;
        this.batteryHeight = i10;
        this.hourLeft = i11;
        this.hourTop = i12;
        this.hourImageUrl = hourImageUrl;
        this.localHourImageUrl = localHourImageUrl;
        this.hourWidth = i13;
        this.hourHeight = i14;
        this.dataLeft = i15;
        this.dataTop = i16;
        this.dataImageUrl = dataImageUrl;
        this.localDataImageUrl = localDataImageUrl;
        this.dataWidth = i17;
        this.dataHeight = i18;
        this.colorPickerX = i19;
        this.colorPickerY = i20;
        this.stepIconUrl = stepIconUrl;
        this.calorieIconUrl = calorieIconUrl;
        this.weatherIconUrl = weatherIconUrl;
        this.heartIconUrl = heartIconUrl;
        this.room = i21;
        this.toDevicePx = i22;
        this.totalNeedle = i23;
        this.currNeed = i24;
        this.needleBg = needleBg;
        this.needleBgLocal = needleBgLocal;
        this.radius = i25;
    }

    public /* synthetic */ DiyWatchFaceSettingBean(int i, int i2, int i3, int i4, int i5, int i6, String str, String str2, String str3, int i7, int i8, String str4, String str5, int i9, int i10, int i11, int i12, String str6, String str7, int i13, int i14, int i15, int i16, String str8, String str9, int i17, int i18, int i19, int i20, String str10, String str11, String str12, String str13, int i21, int i22, int i23, int i24, String str14, String str15, int i25, int i26, int i27, DefaultConstructorMarker defaultConstructorMarker) {
        this((i26 & 1) != 0 ? 0 : i, (i26 & 2) != 0 ? 0 : i2, (i26 & 4) != 0 ? 0 : i3, (i26 & 8) != 0 ? 100 : i4, (i26 & 16) != 0 ? 0 : i5, (i26 & 32) != 0 ? 0 : i6, (i26 & 64) != 0 ? "" : str, (i26 & 128) != 0 ? "" : str2, (i26 & 256) != 0 ? "" : str3, (i26 & 512) != 0 ? 0 : i7, (i26 & EqConstants.CodeIndex.REALTIME_EQ_2) != 0 ? 0 : i8, (i26 & EqConstants.CodeIndex.GAMING_MODE_EQ) != 0 ? "" : str4, (i26 & 4096) != 0 ? "" : str5, (i26 & 8192) != 0 ? 0 : i9, (i26 & 16384) != 0 ? 0 : i10, (i26 & 32768) != 0 ? 0 : i11, (i26 & ArrayPool.STANDARD_BUFFER_SIZE_BYTES) != 0 ? 0 : i12, (i26 & 131072) != 0 ? "" : str6, (i26 & 262144) != 0 ? "" : str7, (i26 & 524288) != 0 ? 0 : i13, (i26 & 1048576) != 0 ? 0 : i14, (i26 & 2097152) != 0 ? 0 : i15, (i26 & 4194304) != 0 ? 0 : i16, (i26 & 8388608) != 0 ? "" : str8, (i26 & 16777216) != 0 ? "" : str9, (i26 & 33554432) != 0 ? 0 : i17, (i26 & 67108864) != 0 ? 0 : i18, (i26 & 134217728) != 0 ? 0 : i19, (i26 & 268435456) != 0 ? 0 : i20, (i26 & 536870912) != 0 ? "" : str10, (i26 & 1073741824) != 0 ? "" : str11, (i26 & Target.SIZE_ORIGINAL) != 0 ? "" : str12, (i27 & 1) != 0 ? "" : str13, (i27 & 2) != 0 ? 2 : i21, (i27 & 4) != 0 ? 8 : i22, (i27 & 8) != 0 ? 1 : i23, (i27 & 16) != 0 ? 0 : i24, (i27 & 32) != 0 ? "" : str14, (i27 & 64) != 0 ? "" : str15, (i27 & 128) != 0 ? -1 : i25);
    }
}
