package com.qcwireless.smart.base.pref;

import android.content.Context;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.QCApplication;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000A\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0002\b7\n\u0002\u0010\t\n\u0002\b'\n\u0002\u0010\b\n\u0003\b\u0083\u0003\n\u0002\u0010\u0007\n\u0002\b\u001f\u0018\u0000 \u009b\u00042\u00020\u0001:\u0002\u009c\u0004B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\bR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0005R\"\u0010\u0014\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u000b\"\u0004\b\u0015\u0010\u0016R\"\u0010\u0018\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0018\u0010\u000b\"\u0004\b\u0019\u0010\u0016R\"\u0010!\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010%\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u001c\u001a\u0004\b#\u0010\u001e\"\u0004\b$\u0010 R\"\u0010)\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010\u001c\u001a\u0004\b'\u0010\u001e\"\u0004\b(\u0010 R\"\u0010-\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010\u001c\u001a\u0004\b+\u0010\u001e\"\u0004\b,\u0010 R$\u00101\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010\u001c\u001a\u0004\b/\u0010\u001e\"\u0004\b0\u0010 R$\u00105\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u0010\u001c\u001a\u0004\b3\u0010\u001e\"\u0004\b4\u0010 R$\u00109\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u0010\u001c\u001a\u0004\b7\u0010\u001e\"\u0004\b8\u0010 R\"\u0010=\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010\u001c\u001a\u0004\b;\u0010\u001e\"\u0004\b<\u0010 R\"\u0010A\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010\u001c\u001a\u0004\b?\u0010\u001e\"\u0004\b@\u0010 R\"\u0010E\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u0010\u0013\u001a\u0004\bC\u0010\u000b\"\u0004\bD\u0010\u0016R\"\u0010I\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bF\u0010\u001c\u001a\u0004\bG\u0010\u001e\"\u0004\bH\u0010 R\"\u0010M\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bJ\u0010\u001c\u001a\u0004\bK\u0010\u001e\"\u0004\bL\u0010 R\"\u0010Q\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bN\u0010\u001c\u001a\u0004\bO\u0010\u001e\"\u0004\bP\u0010 R\"\u0010Y\u001a\u00020R8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR\"\u0010]\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bZ\u0010\u0013\u001a\u0004\b[\u0010\u000b\"\u0004\b\\\u0010\u0016R\"\u0010a\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b^\u0010\u0013\u001a\u0004\b_\u0010\u000b\"\u0004\b`\u0010\u0016R\"\u0010e\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bb\u0010\u0013\u001a\u0004\bc\u0010\u000b\"\u0004\bd\u0010\u0016R\"\u0010i\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bf\u0010\u0013\u001a\u0004\bg\u0010\u000b\"\u0004\bh\u0010\u0016R\"\u0010m\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bj\u0010\u0013\u001a\u0004\bk\u0010\u000b\"\u0004\bl\u0010\u0016R\"\u0010q\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bn\u0010\u0013\u001a\u0004\bo\u0010\u000b\"\u0004\bp\u0010\u0016R\"\u0010u\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\br\u0010\u0013\u001a\u0004\bs\u0010\u000b\"\u0004\bt\u0010\u0016R\"\u0010y\u001a\u00020R8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bv\u0010T\u001a\u0004\bw\u0010V\"\u0004\bx\u0010XR$\u0010\u0081\u0001\u001a\u00020z8\u0006@\u0006X\u0086\u000e¢\u0006\u0013\n\u0004\b{\u0010|\u001a\u0004\b}\u0010~\"\u0005\b\u007f\u0010\u0080\u0001R'\u0010\u0085\u0001\u001a\u00020z8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u0082\u0001\u0010|\u001a\u0005\b\u0083\u0001\u0010~\"\u0006\b\u0084\u0001\u0010\u0080\u0001R&\u0010\u0089\u0001\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0086\u0001\u0010\u001c\u001a\u0005\b\u0087\u0001\u0010\u001e\"\u0005\b\u0088\u0001\u0010 R&\u0010\u008d\u0001\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u008a\u0001\u0010\u0013\u001a\u0005\b\u008b\u0001\u0010\u000b\"\u0005\b\u008c\u0001\u0010\u0016R&\u0010\u0091\u0001\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u008e\u0001\u0010\u0013\u001a\u0005\b\u008f\u0001\u0010\u000b\"\u0005\b\u0090\u0001\u0010\u0016R&\u0010\u0095\u0001\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0092\u0001\u0010\u001c\u001a\u0005\b\u0093\u0001\u0010\u001e\"\u0005\b\u0094\u0001\u0010 R'\u0010\u0099\u0001\u001a\u00020z8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u0096\u0001\u0010|\u001a\u0005\b\u0097\u0001\u0010~\"\u0006\b\u0098\u0001\u0010\u0080\u0001R&\u0010\u009d\u0001\u001a\u00020R8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u009a\u0001\u0010T\u001a\u0005\b\u009b\u0001\u0010V\"\u0005\b\u009c\u0001\u0010XR&\u0010¡\u0001\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u009e\u0001\u0010\u001c\u001a\u0005\b\u009f\u0001\u0010\u001e\"\u0005\b \u0001\u0010 R%\u0010¤\u0001\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b|\u0010\u0013\u001a\u0005\b¢\u0001\u0010\u000b\"\u0005\b£\u0001\u0010\u0016R%\u0010§\u0001\u001a\u00020R8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\bT\u0010T\u001a\u0005\b¥\u0001\u0010V\"\u0005\b¦\u0001\u0010XR&\u0010«\u0001\u001a\u00020R8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b¨\u0001\u0010T\u001a\u0005\b©\u0001\u0010V\"\u0005\bª\u0001\u0010XR&\u0010¯\u0001\u001a\u00020R8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b¬\u0001\u0010T\u001a\u0005\b\u00ad\u0001\u0010V\"\u0005\b®\u0001\u0010XR&\u0010³\u0001\u001a\u00020R8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b°\u0001\u0010T\u001a\u0005\b±\u0001\u0010V\"\u0005\b²\u0001\u0010XR&\u0010·\u0001\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b´\u0001\u0010\u0013\u001a\u0005\bµ\u0001\u0010\u000b\"\u0005\b¶\u0001\u0010\u0016R&\u0010»\u0001\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b¸\u0001\u0010\u0013\u001a\u0005\b¹\u0001\u0010\u000b\"\u0005\bº\u0001\u0010\u0016R&\u0010¿\u0001\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b¼\u0001\u0010\u0013\u001a\u0005\b½\u0001\u0010\u000b\"\u0005\b¾\u0001\u0010\u0016R&\u0010Ã\u0001\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÀ\u0001\u0010\u0013\u001a\u0005\bÁ\u0001\u0010\u000b\"\u0005\bÂ\u0001\u0010\u0016R&\u0010Ç\u0001\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÄ\u0001\u0010\u0013\u001a\u0005\bÅ\u0001\u0010\u000b\"\u0005\bÆ\u0001\u0010\u0016R&\u0010Ë\u0001\u001a\u00020R8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÈ\u0001\u0010T\u001a\u0005\bÉ\u0001\u0010V\"\u0005\bÊ\u0001\u0010XR&\u0010Ï\u0001\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÌ\u0001\u0010\u0013\u001a\u0005\bÍ\u0001\u0010\u000b\"\u0005\bÎ\u0001\u0010\u0016R&\u0010Ó\u0001\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÐ\u0001\u0010\u0013\u001a\u0005\bÑ\u0001\u0010\u000b\"\u0005\bÒ\u0001\u0010\u0016R&\u0010×\u0001\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÔ\u0001\u0010\u0013\u001a\u0005\bÕ\u0001\u0010\u000b\"\u0005\bÖ\u0001\u0010\u0016R&\u0010Û\u0001\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bØ\u0001\u0010\u001c\u001a\u0005\bÙ\u0001\u0010\u001e\"\u0005\bÚ\u0001\u0010 R'\u0010ß\u0001\u001a\u00020z8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\bÜ\u0001\u0010|\u001a\u0005\bÝ\u0001\u0010~\"\u0006\bÞ\u0001\u0010\u0080\u0001R&\u0010ã\u0001\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bà\u0001\u0010\u0013\u001a\u0005\bá\u0001\u0010\u000b\"\u0005\bâ\u0001\u0010\u0016R%\u0010æ\u0001\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b\u0013\u0010\u0013\u001a\u0005\bä\u0001\u0010\u000b\"\u0005\bå\u0001\u0010\u0016R&\u0010ê\u0001\u001a\u00020R8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bç\u0001\u0010T\u001a\u0005\bè\u0001\u0010V\"\u0005\bé\u0001\u0010XR'\u0010î\u0001\u001a\u00020z8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\bë\u0001\u0010|\u001a\u0005\bì\u0001\u0010~\"\u0006\bí\u0001\u0010\u0080\u0001R&\u0010ò\u0001\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bï\u0001\u0010\u001c\u001a\u0005\bð\u0001\u0010\u001e\"\u0005\bñ\u0001\u0010 R&\u0010ö\u0001\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bó\u0001\u0010\u001c\u001a\u0005\bô\u0001\u0010\u001e\"\u0005\bõ\u0001\u0010 R'\u0010ú\u0001\u001a\u00020z8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b÷\u0001\u0010|\u001a\u0005\bø\u0001\u0010~\"\u0006\bù\u0001\u0010\u0080\u0001R&\u0010þ\u0001\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bû\u0001\u0010\u001c\u001a\u0005\bü\u0001\u0010\u001e\"\u0005\bý\u0001\u0010 R'\u0010\u0082\u0002\u001a\u00020z8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\bÿ\u0001\u0010|\u001a\u0005\b\u0080\u0002\u0010~\"\u0006\b\u0081\u0002\u0010\u0080\u0001R'\u0010\u0086\u0002\u001a\u00020z8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u0083\u0002\u0010|\u001a\u0005\b\u0084\u0002\u0010~\"\u0006\b\u0085\u0002\u0010\u0080\u0001R&\u0010\u008a\u0002\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0087\u0002\u0010\u0013\u001a\u0005\b\u0088\u0002\u0010\u000b\"\u0005\b\u0089\u0002\u0010\u0016R&\u0010\u008e\u0002\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u008b\u0002\u0010\u0013\u001a\u0005\b\u008c\u0002\u0010\u000b\"\u0005\b\u008d\u0002\u0010\u0016R&\u0010\u0092\u0002\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u008f\u0002\u0010\u0013\u001a\u0005\b\u0090\u0002\u0010\u000b\"\u0005\b\u0091\u0002\u0010\u0016R&\u0010\u0096\u0002\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0093\u0002\u0010\u0013\u001a\u0005\b\u0094\u0002\u0010\u000b\"\u0005\b\u0095\u0002\u0010\u0016R&\u0010\u009a\u0002\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0097\u0002\u0010\u0013\u001a\u0005\b\u0098\u0002\u0010\u000b\"\u0005\b\u0099\u0002\u0010\u0016R&\u0010\u009e\u0002\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u009b\u0002\u0010\u0013\u001a\u0005\b\u009c\u0002\u0010\u000b\"\u0005\b\u009d\u0002\u0010\u0016R&\u0010¢\u0002\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u009f\u0002\u0010\u0013\u001a\u0005\b \u0002\u0010\u000b\"\u0005\b¡\u0002\u0010\u0016R&\u0010¦\u0002\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b£\u0002\u0010\u0013\u001a\u0005\b¤\u0002\u0010\u000b\"\u0005\b¥\u0002\u0010\u0016R&\u0010ª\u0002\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b§\u0002\u0010\u0013\u001a\u0005\b¨\u0002\u0010\u000b\"\u0005\b©\u0002\u0010\u0016R&\u0010®\u0002\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b«\u0002\u0010\u0013\u001a\u0005\b¬\u0002\u0010\u000b\"\u0005\b\u00ad\u0002\u0010\u0016R&\u0010²\u0002\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b¯\u0002\u0010\u0013\u001a\u0005\b°\u0002\u0010\u000b\"\u0005\b±\u0002\u0010\u0016R&\u0010¶\u0002\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b³\u0002\u0010\u0013\u001a\u0005\b´\u0002\u0010\u000b\"\u0005\bµ\u0002\u0010\u0016R'\u0010º\u0002\u001a\u00020z8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b·\u0002\u0010|\u001a\u0005\b¸\u0002\u0010~\"\u0006\b¹\u0002\u0010\u0080\u0001R&\u0010¾\u0002\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b»\u0002\u0010\u0013\u001a\u0005\b¼\u0002\u0010\u000b\"\u0005\b½\u0002\u0010\u0016R&\u0010Â\u0002\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b¿\u0002\u0010\u0013\u001a\u0005\bÀ\u0002\u0010\u000b\"\u0005\bÁ\u0002\u0010\u0016R&\u0010Æ\u0002\u001a\u00020R8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÃ\u0002\u0010T\u001a\u0005\bÄ\u0002\u0010V\"\u0005\bÅ\u0002\u0010XR'\u0010Ê\u0002\u001a\u00020z8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\bÇ\u0002\u0010|\u001a\u0005\bÈ\u0002\u0010~\"\u0006\bÉ\u0002\u0010\u0080\u0001R&\u0010Î\u0002\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bË\u0002\u0010\u0013\u001a\u0005\bÌ\u0002\u0010\u000b\"\u0005\bÍ\u0002\u0010\u0016R&\u0010Ò\u0002\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÏ\u0002\u0010\u0013\u001a\u0005\bÐ\u0002\u0010\u000b\"\u0005\bÑ\u0002\u0010\u0016R&\u0010Ö\u0002\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÓ\u0002\u0010\u0013\u001a\u0005\bÔ\u0002\u0010\u000b\"\u0005\bÕ\u0002\u0010\u0016R&\u0010Ú\u0002\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b×\u0002\u0010\u0013\u001a\u0005\bØ\u0002\u0010\u000b\"\u0005\bÙ\u0002\u0010\u0016R&\u0010Þ\u0002\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÛ\u0002\u0010\u0013\u001a\u0005\bÜ\u0002\u0010\u000b\"\u0005\bÝ\u0002\u0010\u0016R&\u0010â\u0002\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bß\u0002\u0010\u0013\u001a\u0005\bà\u0002\u0010\u000b\"\u0005\bá\u0002\u0010\u0016R&\u0010æ\u0002\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bã\u0002\u0010\u0013\u001a\u0005\bä\u0002\u0010\u000b\"\u0005\bå\u0002\u0010\u0016R&\u0010ê\u0002\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bç\u0002\u0010\u0013\u001a\u0005\bè\u0002\u0010\u000b\"\u0005\bé\u0002\u0010\u0016R&\u0010î\u0002\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bë\u0002\u0010\u0013\u001a\u0005\bì\u0002\u0010\u000b\"\u0005\bí\u0002\u0010\u0016R&\u0010ò\u0002\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bï\u0002\u0010\u001c\u001a\u0005\bð\u0002\u0010\u001e\"\u0005\bñ\u0002\u0010 R&\u0010ö\u0002\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bó\u0002\u0010\u001c\u001a\u0005\bô\u0002\u0010\u001e\"\u0005\bõ\u0002\u0010 R&\u0010ú\u0002\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b÷\u0002\u0010\u0013\u001a\u0005\bø\u0002\u0010\u000b\"\u0005\bù\u0002\u0010\u0016R'\u0010þ\u0002\u001a\u00020z8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\bû\u0002\u0010|\u001a\u0005\bü\u0002\u0010~\"\u0006\bý\u0002\u0010\u0080\u0001R'\u0010\u0082\u0003\u001a\u00020z8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\bÿ\u0002\u0010|\u001a\u0005\b\u0080\u0003\u0010~\"\u0006\b\u0081\u0003\u0010\u0080\u0001R&\u0010\u0086\u0003\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0083\u0003\u0010\u0013\u001a\u0005\b\u0084\u0003\u0010\u000b\"\u0005\b\u0085\u0003\u0010\u0016R&\u0010\u008a\u0003\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0087\u0003\u0010\u001c\u001a\u0005\b\u0088\u0003\u0010\u001e\"\u0005\b\u0089\u0003\u0010 R&\u0010\u008e\u0003\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u008b\u0003\u0010\u0013\u001a\u0005\b\u008c\u0003\u0010\u000b\"\u0005\b\u008d\u0003\u0010\u0016R&\u0010\u0092\u0003\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u008f\u0003\u0010\u0013\u001a\u0005\b\u0090\u0003\u0010\u000b\"\u0005\b\u0091\u0003\u0010\u0016R&\u0010\u0096\u0003\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0093\u0003\u0010\u001c\u001a\u0005\b\u0094\u0003\u0010\u001e\"\u0005\b\u0095\u0003\u0010 R&\u0010\u009a\u0003\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0097\u0003\u0010\u001c\u001a\u0005\b\u0098\u0003\u0010\u001e\"\u0005\b\u0099\u0003\u0010 R&\u0010\u009e\u0003\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u009b\u0003\u0010\u0013\u001a\u0005\b\u009c\u0003\u0010\u000b\"\u0005\b\u009d\u0003\u0010\u0016R&\u0010¢\u0003\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u009f\u0003\u0010\u0013\u001a\u0005\b \u0003\u0010\u000b\"\u0005\b¡\u0003\u0010\u0016R&\u0010¦\u0003\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b£\u0003\u0010\u0013\u001a\u0005\b¤\u0003\u0010\u000b\"\u0005\b¥\u0003\u0010\u0016R&\u0010ª\u0003\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b§\u0003\u0010\u001c\u001a\u0005\b¨\u0003\u0010\u001e\"\u0005\b©\u0003\u0010 R&\u0010®\u0003\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b«\u0003\u0010\u001c\u001a\u0005\b¬\u0003\u0010\u001e\"\u0005\b\u00ad\u0003\u0010 R&\u0010²\u0003\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b¯\u0003\u0010\u0013\u001a\u0005\b°\u0003\u0010\u000b\"\u0005\b±\u0003\u0010\u0016R&\u0010¶\u0003\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b³\u0003\u0010\u0013\u001a\u0005\b´\u0003\u0010\u000b\"\u0005\bµ\u0003\u0010\u0016R&\u0010º\u0003\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b·\u0003\u0010\u0013\u001a\u0005\b¸\u0003\u0010\u000b\"\u0005\b¹\u0003\u0010\u0016R&\u0010¾\u0003\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b»\u0003\u0010\u0013\u001a\u0005\b¼\u0003\u0010\u000b\"\u0005\b½\u0003\u0010\u0016R&\u0010Â\u0003\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b¿\u0003\u0010\u0013\u001a\u0005\bÀ\u0003\u0010\u000b\"\u0005\bÁ\u0003\u0010\u0016R&\u0010Æ\u0003\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÃ\u0003\u0010\u0013\u001a\u0005\bÄ\u0003\u0010\u000b\"\u0005\bÅ\u0003\u0010\u0016R&\u0010Ê\u0003\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÇ\u0003\u0010\u001c\u001a\u0005\bÈ\u0003\u0010\u001e\"\u0005\bÉ\u0003\u0010 R&\u0010Ì\u0003\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bË\u0003\u0010\u0013\u001a\u0005\bÌ\u0003\u0010\u000b\"\u0005\bÍ\u0003\u0010\u0016R&\u0010Ñ\u0003\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÎ\u0003\u0010\u0013\u001a\u0005\bÏ\u0003\u0010\u000b\"\u0005\bÐ\u0003\u0010\u0016R&\u0010Õ\u0003\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÒ\u0003\u0010\u0013\u001a\u0005\bÓ\u0003\u0010\u000b\"\u0005\bÔ\u0003\u0010\u0016R&\u0010Ù\u0003\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÖ\u0003\u0010\u0013\u001a\u0005\b×\u0003\u0010\u000b\"\u0005\bØ\u0003\u0010\u0016R&\u0010Ý\u0003\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÚ\u0003\u0010\u0013\u001a\u0005\bÛ\u0003\u0010\u000b\"\u0005\bÜ\u0003\u0010\u0016R&\u0010á\u0003\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÞ\u0003\u0010\u0013\u001a\u0005\bß\u0003\u0010\u000b\"\u0005\bà\u0003\u0010\u0016R'\u0010å\u0003\u001a\u00020z8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\bâ\u0003\u0010|\u001a\u0005\bã\u0003\u0010~\"\u0006\bä\u0003\u0010\u0080\u0001R&\u0010é\u0003\u001a\u00020R8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bæ\u0003\u0010T\u001a\u0005\bç\u0003\u0010V\"\u0005\bè\u0003\u0010XR&\u0010í\u0003\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bê\u0003\u0010\u0013\u001a\u0005\bë\u0003\u0010\u000b\"\u0005\bì\u0003\u0010\u0016R&\u0010ñ\u0003\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bî\u0003\u0010\u0013\u001a\u0005\bï\u0003\u0010\u000b\"\u0005\bð\u0003\u0010\u0016R&\u0010õ\u0003\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bò\u0003\u0010\u0013\u001a\u0005\bó\u0003\u0010\u000b\"\u0005\bô\u0003\u0010\u0016R'\u0010ù\u0003\u001a\u00020z8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\bö\u0003\u0010|\u001a\u0005\b÷\u0003\u0010~\"\u0006\bø\u0003\u0010\u0080\u0001R&\u0010ý\u0003\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bú\u0003\u0010\u001c\u001a\u0005\bû\u0003\u0010\u001e\"\u0005\bü\u0003\u0010 R*\u0010\u0084\u0004\u001a\u00030þ\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÿ\u0003\u0010\u0096\u0001\u001a\u0006\b\u0080\u0004\u0010\u0081\u0004\"\u0006\b\u0082\u0004\u0010\u0083\u0004R*\u0010\u0088\u0004\u001a\u00030þ\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0085\u0004\u0010\u0096\u0001\u001a\u0006\b\u0086\u0004\u0010\u0081\u0004\"\u0006\b\u0087\u0004\u0010\u0083\u0004R&\u0010\u008c\u0004\u001a\u00020R8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0089\u0004\u0010T\u001a\u0005\b\u008a\u0004\u0010V\"\u0005\b\u008b\u0004\u0010XR'\u0010\u0090\u0004\u001a\u00020z8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u008d\u0004\u0010|\u001a\u0005\b\u008e\u0004\u0010~\"\u0006\b\u008f\u0004\u0010\u0080\u0001R&\u0010\u0094\u0004\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0091\u0004\u0010\u001c\u001a\u0005\b\u0092\u0004\u0010\u001e\"\u0005\b\u0093\u0004\u0010 R&\u0010\u0096\u0004\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0095\u0004\u0010\u0013\u001a\u0005\b\u0096\u0004\u0010\u000b\"\u0005\b\u0097\u0004\u0010\u0016R&\u0010\u0099\u0004\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0098\u0004\u0010\u0013\u001a\u0005\b\u0099\u0004\u0010\u000b\"\u0005\b\u009a\u0004\u0010\u0016¨\u0006\u009d\u0004"}, d2 = {"Lcom/qcwireless/smart/base/pref/UserConfig;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "save", "()V", "", "isLogin", "()Z", "clearAll", "a", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "setContext", "b", "Z", "isDebug", "setDebug", "(Z)V", "c", "isBindBand", "setBindBand", "", "d", "Ljava/lang/String;", "getDeviceName", "()Ljava/lang/String;", "setDeviceName", "(Ljava/lang/String;)V", "deviceName", "e", "getDeviceAddress", "setDeviceAddress", "deviceAddress", "f", "getHwVersion", "setHwVersion", "hwVersion", "g", "getFmVersion", "setFmVersion", "fmVersion", "h", "getBattery", "setBattery", "battery", "i", "getLastDeviceAddress", "setLastDeviceAddress", "lastDeviceAddress", "j", "getHealthyModel", "setHealthyModel", "healthyModel", "k", "getDeviceNameNoClear", "setDeviceNameNoClear", "deviceNameNoClear", "l", "getDeviceAddressNoClear", "setDeviceAddressNoClear", "deviceAddressNoClear", "m", "getLoginStatus", "setLoginStatus", "loginStatus", "n", "getUserToken", "setUserToken", "userToken", "o", "getUserEmail", "setUserEmail", "userEmail", "p", "getUserPwd", "setUserPwd", "userPwd", "", "q", "J", "getUid", "()J", "setUid", "(J)V", "uid", "r", "getDeviceNotScreen", "setDeviceNotScreen", "deviceNotScreen", "s", "getSupportRt11", "setSupportRt11", "supportRt11", "t", "getMetric", "setMetric", "metric", "u", "getMenstruationSetting", "setMenstruationSetting", "menstruationSetting", "v", "getCallPushEnable", "setCallPushEnable", "callPushEnable", "w", "getSmsPushEnable", "setSmsPushEnable", "smsPushEnable", "x", "getMessagePushEnable", "setMessagePushEnable", "messagePushEnable", "y", "getWakeTime", "setWakeTime", "wakeTime", "", "z", "I", "getWeatherLastTime", "()I", "setWeatherLastTime", "(I)V", "weatherLastTime", "A", "getWeatherToDeviceLastTime", "setWeatherToDeviceLastTime", "weatherToDeviceLastTime", "B", "getWeatherInfo", "setWeatherInfo", "weatherInfo", "C", "getPermissionDescFlag", "setPermissionDescFlag", "permissionDescFlag", "D", "getGpsWarmingDialog", "setGpsWarmingDialog", "gpsWarmingDialog", "E", "getLanguageCurr", "setLanguageCurr", "languageCurr", "F", "getSkinType", "setSkinType", "skinType", "G", "getLastSyncFromServerTime", "setLastSyncFromServerTime", "lastSyncFromServerTime", "H", "getOneKeySupport", "setOneKeySupport", "oneKeySupport", "getFirstUse", "setFirstUse", "firstUse", "getLastSyncTodaySteps", "setLastSyncTodaySteps", "lastSyncTodaySteps", "K", "getWatchFaceMarketVersion", "setWatchFaceMarketVersion", "watchFaceMarketVersion", "L", "getLastCollectionTime", "setLastCollectionTime", "lastCollectionTime", "M", "getGpsPermission", "setGpsPermission", "gpsPermission", "N", "getWarmingNotification", "setWarmingNotification", "warmingNotification", "O", "getWarmingBatteryWhite", "setWarmingBatteryWhite", "warmingBatteryWhite", "P", "getWarmingAutoStart", "setWarmingAutoStart", "warmingAutoStart", "Q", "getWarmingLock", "setWarmingLock", "warmingLock", "R", "getWarmingBatteryAllow", "setWarmingBatteryAllow", "warmingBatteryAllow", "S", "getLastUserPhotoModifyTime", "setLastUserPhotoModifyTime", "lastUserPhotoModifyTime", "T", "getGoogleFit", "setGoogleFit", "googleFit", "U", "getNewSleepProtocol", "setNewSleepProtocol", "newSleepProtocol", "V", "getTemperature", "setTemperature", "temperature", "W", "getGoogleFitLastInfo", "setGoogleFitLastInfo", "googleFitLastInfo", "X", "getMaxWatchFace", "setMaxWatchFace", "maxWatchFace", "Y", "getOtherSoftwarePush", "setOtherSoftwarePush", "otherSoftwarePush", "getSupportContact", "setSupportContact", "supportContact", "a0", "getLastTenMinSyncTime", "setLastTenMinSyncTime", "lastTenMinSyncTime", "b0", "getServerMarketSize", "setServerMarketSize", "serverMarketSize", "c0", "getClassicBluetoothMac", "setClassicBluetoothMac", "classicBluetoothMac", "d0", "getDeviceFunctionList", "setDeviceFunctionList", "deviceFunctionList", "e0", "getIndexApiUpdateTime", "setIndexApiUpdateTime", "indexApiUpdateTime", "f0", "getSkusGoogle", "setSkusGoogle", "skusGoogle", "g0", "getLastLocationTime", "setLastLocationTime", "lastLocationTime", "h0", "getMaxContacts", "setMaxContacts", "maxContacts", "i0", "getWatchFaceApiFlag", "setWatchFaceApiFlag", "watchFaceApiFlag", "j0", "getMusicSupport", "setMusicSupport", "musicSupport", "k0", "getRtkMcuSupport", "setRtkMcuSupport", "rtkMcuSupport", "l0", "getEbookSupport", "setEbookSupport", "ebookSupport", "m0", "getChinaApp", "setChinaApp", "chinaApp", "n0", "getWechatSupport", "setWechatSupport", "wechatSupport", "o0", "getManualDND", "setManualDND", "manualDND", "p0", "getBloodSugarSupport", "setBloodSugarSupport", "bloodSugarSupport", "q0", "getDevelopment", "setDevelopment", "development", "r0", "getLyricsSupport", "setLyricsSupport", "lyricsSupport", "s0", "getAlbumSupport", "setAlbumSupport", "albumSupport", "t0", "getGpsSupport", "setGpsSupport", "gpsSupport", "u0", "getTravelModel", "setTravelModel", "travelModel", "v0", "getJieLiMusic", "setJieLiMusic", "jieLiMusic", "w0", "getSupportMenstruation", "setSupportMenstruation", "supportMenstruation", "x0", "getGpsLocationTime", "setGpsLocationTime", "gpsLocationTime", "y0", "getMessagePushSupport", "setMessagePushSupport", "messagePushSupport", "z0", "getDeviceAvatarSupport", "setDeviceAvatarSupport", "deviceAvatarSupport", "A0", "getBatteryLow", "setBatteryLow", "batteryLow", "B0", "getHeartRateInterval", "setHeartRateInterval", "heartRateInterval", "C0", "getBatteryWarmingOpen", "setBatteryWarmingOpen", "batteryWarmingOpen", "D0", "getHrvSupport", "setHrvSupport", "hrvSupport", "E0", "getBloodOxygenSupport", "setBloodOxygenSupport", "bloodOxygenSupport", "F0", "getChinaOnly", "setChinaOnly", "chinaOnly", "G0", "getNotificationGoTo", "setNotificationGoTo", "notificationGoTo", "H0", "getSupportRem", "setSupportRem", "supportRem", "I0", "getDeviceSupportList", "setDeviceSupportList", "deviceSupportList", "J0", "getDeviceSupportListTouchOnly", "setDeviceSupportListTouchOnly", "deviceSupportListTouchOnly", "K0", "getDeviceSupportMuslim", "setDeviceSupportMuslim", "deviceSupportMuslim", "L0", "getMuslimDefaultTarget", "setMuslimDefaultTarget", "muslimDefaultTarget", "M0", "getMuslimCustomTarget", "setMuslimCustomTarget", "muslimCustomTarget", "N0", "getMuslimUserTarget", "setMuslimUserTarget", "muslimUserTarget", "O0", "getContactId", "setContactId", "contactId", "P0", "getDisturbFlag", "setDisturbFlag", "disturbFlag", "Q0", "getBindDevice", "setBindDevice", "bindDevice", "R0", "getAppUpgradeTime", "setAppUpgradeTime", "appUpgradeTime", "S0", "getSupportCs", "setSupportCs", "supportCs", "T0", "getShowBindGuideDialog", "setShowBindGuideDialog", "showBindGuideDialog", "U0", "getCsChatLogin", "setCsChatLogin", "csChatLogin", "V0", "getSupportSkinTemperature", "setSupportSkinTemperature", "supportSkinTemperature", "W0", "getMuslimNotification", "setMuslimNotification", "muslimNotification", "X0", "getTouchGuideMac", "setTouchGuideMac", "touchGuideMac", "Y0", "getNoSingleTemperature", "setNoSingleTemperature", "noSingleTemperature", "Z0", "getRingLightDND", "setRingLightDND", "ringLightDND", "a1", "getRingTouchOnly", "setRingTouchOnly", "ringTouchOnly", "b1", "getTpSleep", "setTpSleep", "tpSleep", "c1", "getUserToLoginFirst", "setUserToLoginFirst", "userToLoginFirst", "d1", "getRescueServices", "setRescueServices", "rescueServices", "e1", "getLastPrayLocation", "setLastPrayLocation", "lastPrayLocation", "f1", "isInitMuslimCardSort", "setInitMuslimCardSort", "g1", "getSupportWorship", "setSupportWorship", "supportWorship", "h1", "getSupportAiAnalyze", "setSupportAiAnalyze", "supportAiAnalyze", "i1", "getSupportNewPraise", "setSupportNewPraise", "supportNewPraise", "j1", "getSupportAlarm", "setSupportAlarm", "supportAlarm", "k1", "getSupportDoNotDisturb", "setSupportDoNotDisturb", "supportDoNotDisturb", "l1", "getLastTodayUploadStep", "setLastTodayUploadStep", "lastTodayUploadStep", "m1", "getLastTodayUploadStepTimeStamp", "setLastTodayUploadStepTimeStamp", "lastTodayUploadStepTimeStamp", "n1", "getLoverRemindOpen", "setLoverRemindOpen", "loverRemindOpen", "o1", "getSupportLoverSpace", "setSupportLoverSpace", "supportLoverSpace", "p1", "getSupportFriends", "setSupportFriends", "supportFriends", "q1", "getLastStep", "setLastStep", "lastStep", "r1", "getPushCid", "setPushCid", "pushCid", "", "s1", "getLastPhoneAngle", "()F", "setLastPhoneAngle", "(F)V", "lastPhoneAngle", "t1", "getLastQiblaAngle", "setLastQiblaAngle", "lastQiblaAngle", "u1", "getLastAnalyzeAiTime", "setLastAnalyzeAiTime", "lastAnalyzeAiTime", "v1", "getLastAiAnalysisScore", "setLastAiAnalysisScore", "lastAiAnalysisScore", "w1", "getLastAnalyzeResultJson", "setLastAnalyzeResultJson", "lastAnalyzeResultJson", "x1", "isCombineScanDevice", "setCombineScanDevice", "y1", "isSupportEcg", "setSupportEcg", "z1", "Companion", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class UserConfig {
    public static UserConfig A1;

    /* JADX INFO: renamed from: z1, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public int weatherToDeviceLastTime;

    /* JADX INFO: renamed from: A0, reason: from kotlin metadata */
    public boolean batteryLow;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public String weatherInfo;

    /* JADX INFO: renamed from: B0, reason: from kotlin metadata */
    public boolean heartRateInterval;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public boolean permissionDescFlag;

    /* JADX INFO: renamed from: C0, reason: from kotlin metadata */
    public boolean batteryWarmingOpen;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public boolean gpsWarmingDialog;

    /* JADX INFO: renamed from: D0, reason: from kotlin metadata */
    public boolean hrvSupport;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public String languageCurr;

    /* JADX INFO: renamed from: E0, reason: from kotlin metadata */
    public boolean bloodOxygenSupport;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public int skinType;

    /* JADX INFO: renamed from: F0, reason: from kotlin metadata */
    public boolean chinaOnly;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public long lastSyncFromServerTime;

    /* JADX INFO: renamed from: G0, reason: from kotlin metadata */
    public boolean notificationGoTo;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public String oneKeySupport;

    /* JADX INFO: renamed from: H0, reason: from kotlin metadata */
    public boolean supportRem;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public boolean firstUse;

    /* JADX INFO: renamed from: I0, reason: from kotlin metadata */
    public String deviceSupportList;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public long lastSyncTodaySteps;

    /* JADX INFO: renamed from: J0, reason: from kotlin metadata */
    public String deviceSupportListTouchOnly;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    public long watchFaceMarketVersion;

    /* JADX INFO: renamed from: K0, reason: from kotlin metadata */
    public boolean deviceSupportMuslim;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    public long lastCollectionTime;

    /* JADX INFO: renamed from: L0, reason: from kotlin metadata */
    public int muslimDefaultTarget;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    public long gpsPermission;

    /* JADX INFO: renamed from: M0, reason: from kotlin metadata */
    public int muslimCustomTarget;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    public boolean warmingNotification;

    /* JADX INFO: renamed from: N0, reason: from kotlin metadata */
    public boolean muslimUserTarget;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    public boolean warmingBatteryWhite;

    /* JADX INFO: renamed from: O0, reason: from kotlin metadata */
    public String contactId;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    public boolean warmingAutoStart;

    /* JADX INFO: renamed from: P0, reason: from kotlin metadata */
    public boolean disturbFlag;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    public boolean warmingLock;

    /* JADX INFO: renamed from: Q0, reason: from kotlin metadata */
    public boolean bindDevice;

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    public boolean warmingBatteryAllow;

    /* JADX INFO: renamed from: R0, reason: from kotlin metadata */
    public String appUpgradeTime;

    /* JADX INFO: renamed from: S, reason: from kotlin metadata */
    public long lastUserPhotoModifyTime;

    /* JADX INFO: renamed from: S0, reason: from kotlin metadata */
    public String supportCs;

    /* JADX INFO: renamed from: T, reason: from kotlin metadata */
    public boolean googleFit;

    /* JADX INFO: renamed from: T0, reason: from kotlin metadata */
    public boolean showBindGuideDialog;

    /* JADX INFO: renamed from: U, reason: from kotlin metadata */
    public boolean newSleepProtocol;

    /* JADX INFO: renamed from: U0, reason: from kotlin metadata */
    public boolean csChatLogin;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    public boolean temperature;

    /* JADX INFO: renamed from: V0, reason: from kotlin metadata */
    public boolean supportSkinTemperature;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    public String googleFitLastInfo;

    /* JADX INFO: renamed from: W0, reason: from kotlin metadata */
    public String muslimNotification;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    public int maxWatchFace;

    /* JADX INFO: renamed from: X0, reason: from kotlin metadata */
    public String touchGuideMac;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    public boolean otherSoftwarePush;

    /* JADX INFO: renamed from: Y0, reason: from kotlin metadata */
    public boolean noSingleTemperature;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    public boolean supportContact;

    /* JADX INFO: renamed from: Z0, reason: from kotlin metadata */
    public boolean ringLightDND;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public Context context;

    /* JADX INFO: renamed from: a0, reason: from kotlin metadata */
    public long lastTenMinSyncTime;

    /* JADX INFO: renamed from: a1, reason: from kotlin metadata */
    public boolean ringTouchOnly;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public boolean isDebug;

    /* JADX INFO: renamed from: b0, reason: from kotlin metadata */
    public int serverMarketSize;

    /* JADX INFO: renamed from: b1, reason: from kotlin metadata */
    public boolean tpSleep;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public boolean isBindBand;

    /* JADX INFO: renamed from: c0, reason: from kotlin metadata */
    public String classicBluetoothMac;

    /* JADX INFO: renamed from: c1, reason: from kotlin metadata */
    public boolean userToLoginFirst;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public String deviceName;

    /* JADX INFO: renamed from: d0, reason: from kotlin metadata */
    public String deviceFunctionList;

    /* JADX INFO: renamed from: d1, reason: from kotlin metadata */
    public boolean rescueServices;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public String deviceAddress;

    /* JADX INFO: renamed from: e0, reason: from kotlin metadata */
    public int indexApiUpdateTime;

    /* JADX INFO: renamed from: e1, reason: from kotlin metadata */
    public String lastPrayLocation;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public String hwVersion;

    /* JADX INFO: renamed from: f0, reason: from kotlin metadata */
    public String skusGoogle;

    /* JADX INFO: renamed from: f1, reason: from kotlin metadata */
    public boolean isInitMuslimCardSort;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public String fmVersion;

    /* JADX INFO: renamed from: g0, reason: from kotlin metadata */
    public int lastLocationTime;

    /* JADX INFO: renamed from: g1, reason: from kotlin metadata */
    public boolean supportWorship;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public String battery;

    /* JADX INFO: renamed from: h0, reason: from kotlin metadata */
    public int maxContacts;

    /* JADX INFO: renamed from: h1, reason: from kotlin metadata */
    public boolean supportAiAnalyze;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public String lastDeviceAddress;

    /* JADX INFO: renamed from: i0, reason: from kotlin metadata */
    public boolean watchFaceApiFlag;

    /* JADX INFO: renamed from: i1, reason: from kotlin metadata */
    public boolean supportNewPraise;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public String healthyModel;

    /* JADX INFO: renamed from: j0, reason: from kotlin metadata */
    public boolean musicSupport;

    /* JADX INFO: renamed from: j1, reason: from kotlin metadata */
    public boolean supportAlarm;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public String deviceNameNoClear;

    /* JADX INFO: renamed from: k0, reason: from kotlin metadata */
    public boolean rtkMcuSupport;

    /* JADX INFO: renamed from: k1, reason: from kotlin metadata */
    public boolean supportDoNotDisturb;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public String deviceAddressNoClear;

    /* JADX INFO: renamed from: l0, reason: from kotlin metadata */
    public boolean ebookSupport;

    /* JADX INFO: renamed from: l1, reason: from kotlin metadata */
    public int lastTodayUploadStep;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public boolean loginStatus;

    /* JADX INFO: renamed from: m0, reason: from kotlin metadata */
    public boolean chinaApp;

    /* JADX INFO: renamed from: m1, reason: from kotlin metadata */
    public long lastTodayUploadStepTimeStamp;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public String userToken;

    /* JADX INFO: renamed from: n0, reason: from kotlin metadata */
    public boolean wechatSupport;

    /* JADX INFO: renamed from: n1, reason: from kotlin metadata */
    public boolean loverRemindOpen;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public String userEmail;

    /* JADX INFO: renamed from: o0, reason: from kotlin metadata */
    public boolean manualDND;

    /* JADX INFO: renamed from: o1, reason: from kotlin metadata */
    public boolean supportLoverSpace;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public String userPwd;

    /* JADX INFO: renamed from: p0, reason: from kotlin metadata */
    public boolean bloodSugarSupport;

    /* JADX INFO: renamed from: p1, reason: from kotlin metadata */
    public boolean supportFriends;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public long uid;

    /* JADX INFO: renamed from: q0, reason: from kotlin metadata */
    public boolean development;

    /* JADX INFO: renamed from: q1, reason: from kotlin metadata */
    public int lastStep;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public boolean deviceNotScreen;

    /* JADX INFO: renamed from: r0, reason: from kotlin metadata */
    public boolean lyricsSupport;

    /* JADX INFO: renamed from: r1, reason: from kotlin metadata */
    public String pushCid;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public boolean supportRt11;

    /* JADX INFO: renamed from: s0, reason: from kotlin metadata */
    public boolean albumSupport;

    /* JADX INFO: renamed from: s1, reason: from kotlin metadata */
    public float lastPhoneAngle;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public boolean metric;

    /* JADX INFO: renamed from: t0, reason: from kotlin metadata */
    public boolean gpsSupport;

    /* JADX INFO: renamed from: t1, reason: from kotlin metadata */
    public float lastQiblaAngle;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public boolean menstruationSetting;

    /* JADX INFO: renamed from: u0, reason: from kotlin metadata */
    public int travelModel;

    /* JADX INFO: renamed from: u1, reason: from kotlin metadata */
    public long lastAnalyzeAiTime;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public boolean callPushEnable;

    /* JADX INFO: renamed from: v0, reason: from kotlin metadata */
    public boolean jieLiMusic;

    /* JADX INFO: renamed from: v1, reason: from kotlin metadata */
    public int lastAiAnalysisScore;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public boolean smsPushEnable;

    /* JADX INFO: renamed from: w0, reason: from kotlin metadata */
    public boolean supportMenstruation;

    /* JADX INFO: renamed from: w1, reason: from kotlin metadata */
    public String lastAnalyzeResultJson;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public boolean messagePushEnable;

    /* JADX INFO: renamed from: x0, reason: from kotlin metadata */
    public long gpsLocationTime;

    /* JADX INFO: renamed from: x1, reason: from kotlin metadata */
    public boolean isCombineScanDevice;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public long wakeTime;

    /* JADX INFO: renamed from: y0, reason: from kotlin metadata */
    public int messagePushSupport;

    /* JADX INFO: renamed from: y1, reason: from kotlin metadata */
    public boolean isSupportEcg;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public int weatherLastTime;

    /* JADX INFO: renamed from: z0, reason: from kotlin metadata */
    public boolean deviceAvatarSupport;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0007J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\u0007R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/qcwireless/smart/base/pref/UserConfig$Companion;", "", "()V", "instance", "Lcom/qcwireless/smart/base/pref/UserConfig;", "getInstance", "context", "Landroid/content/Context;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @Nullable
        public final UserConfig getInstance(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (UserConfig.A1 == null) {
                synchronized (UserConfig.class) {
                    try {
                        if (UserConfig.A1 == null) {
                            UserConfig.A1 = new UserConfig(context, null);
                        }
                        Unit unit = Unit.a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            UserConfig userConfig = UserConfig.A1;
            Intrinsics.checkNotNull(userConfig);
            return userConfig;
        }

        private Companion() {
        }

        @JvmStatic
        @NotNull
        public final UserConfig getInstance() {
            UserConfig userConfig = UserConfig.A1;
            Intrinsics.checkNotNull(userConfig);
            return userConfig;
        }
    }

    public /* synthetic */ UserConfig(Context context, DefaultConstructorMarker defaultConstructorMarker) {
        this(context);
    }

    @JvmStatic
    @NotNull
    public static final UserConfig getInstance() {
        return INSTANCE.getInstance();
    }

    public final void clearAll() {
        UserConfigDAO userConfigDAO = UserConfigDAO.a;
        userConfigDAO.clear(this);
        A1 = null;
        INSTANCE.getInstance(QCApplication.INSTANCE.getCONTEXT());
        userConfigDAO.readUserConfig(this);
    }

    public final boolean getAlbumSupport() {
        return this.albumSupport;
    }

    @NotNull
    public final String getAppUpgradeTime() {
        return this.appUpgradeTime;
    }

    @Nullable
    public final String getBattery() {
        return this.battery;
    }

    public final boolean getBatteryLow() {
        return this.batteryLow;
    }

    public final boolean getBatteryWarmingOpen() {
        return this.batteryWarmingOpen;
    }

    public final boolean getBindDevice() {
        return this.bindDevice;
    }

    public final boolean getBloodOxygenSupport() {
        return this.bloodOxygenSupport;
    }

    public final boolean getBloodSugarSupport() {
        return this.bloodSugarSupport;
    }

    public final boolean getCallPushEnable() {
        return this.callPushEnable;
    }

    public final boolean getChinaApp() {
        return this.chinaApp;
    }

    public final boolean getChinaOnly() {
        return this.chinaOnly;
    }

    @NotNull
    public final String getClassicBluetoothMac() {
        return this.classicBluetoothMac;
    }

    @NotNull
    public final String getContactId() {
        return this.contactId;
    }

    @Nullable
    public final Context getContext() {
        return this.context;
    }

    public final boolean getCsChatLogin() {
        return this.csChatLogin;
    }

    public final boolean getDevelopment() {
        return this.development;
    }

    @NotNull
    public final String getDeviceAddress() {
        return this.deviceAddress;
    }

    @NotNull
    public final String getDeviceAddressNoClear() {
        return this.deviceAddressNoClear;
    }

    public final boolean getDeviceAvatarSupport() {
        return this.deviceAvatarSupport;
    }

    @NotNull
    public final String getDeviceFunctionList() {
        return this.deviceFunctionList;
    }

    @NotNull
    public final String getDeviceName() {
        return this.deviceName;
    }

    @NotNull
    public final String getDeviceNameNoClear() {
        return this.deviceNameNoClear;
    }

    public final boolean getDeviceNotScreen() {
        return this.deviceNotScreen;
    }

    @NotNull
    public final String getDeviceSupportList() {
        return this.deviceSupportList;
    }

    @NotNull
    public final String getDeviceSupportListTouchOnly() {
        return this.deviceSupportListTouchOnly;
    }

    public final boolean getDeviceSupportMuslim() {
        return this.deviceSupportMuslim;
    }

    public final boolean getDisturbFlag() {
        return this.disturbFlag;
    }

    public final boolean getEbookSupport() {
        return this.ebookSupport;
    }

    public final boolean getFirstUse() {
        return this.firstUse;
    }

    @NotNull
    public final String getFmVersion() {
        return this.fmVersion;
    }

    public final boolean getGoogleFit() {
        return this.googleFit;
    }

    @NotNull
    public final String getGoogleFitLastInfo() {
        return this.googleFitLastInfo;
    }

    public final long getGpsLocationTime() {
        return this.gpsLocationTime;
    }

    public final long getGpsPermission() {
        return this.gpsPermission;
    }

    public final boolean getGpsSupport() {
        return this.gpsSupport;
    }

    public final boolean getGpsWarmingDialog() {
        return this.gpsWarmingDialog;
    }

    @Nullable
    public final String getHealthyModel() {
        return this.healthyModel;
    }

    public final boolean getHeartRateInterval() {
        return this.heartRateInterval;
    }

    public final boolean getHrvSupport() {
        return this.hrvSupport;
    }

    @NotNull
    public final String getHwVersion() {
        return this.hwVersion;
    }

    public final int getIndexApiUpdateTime() {
        return this.indexApiUpdateTime;
    }

    public final boolean getJieLiMusic() {
        return this.jieLiMusic;
    }

    @NotNull
    public final String getLanguageCurr() {
        return this.languageCurr;
    }

    public final int getLastAiAnalysisScore() {
        return this.lastAiAnalysisScore;
    }

    public final long getLastAnalyzeAiTime() {
        return this.lastAnalyzeAiTime;
    }

    @NotNull
    public final String getLastAnalyzeResultJson() {
        return this.lastAnalyzeResultJson;
    }

    public final long getLastCollectionTime() {
        return this.lastCollectionTime;
    }

    @Nullable
    public final String getLastDeviceAddress() {
        return this.lastDeviceAddress;
    }

    public final int getLastLocationTime() {
        return this.lastLocationTime;
    }

    public final float getLastPhoneAngle() {
        return this.lastPhoneAngle;
    }

    @NotNull
    public final String getLastPrayLocation() {
        return this.lastPrayLocation;
    }

    public final float getLastQiblaAngle() {
        return this.lastQiblaAngle;
    }

    public final int getLastStep() {
        return this.lastStep;
    }

    public final long getLastSyncFromServerTime() {
        return this.lastSyncFromServerTime;
    }

    public final long getLastSyncTodaySteps() {
        return this.lastSyncTodaySteps;
    }

    public final long getLastTenMinSyncTime() {
        return this.lastTenMinSyncTime;
    }

    public final int getLastTodayUploadStep() {
        return this.lastTodayUploadStep;
    }

    public final long getLastTodayUploadStepTimeStamp() {
        return this.lastTodayUploadStepTimeStamp;
    }

    public final long getLastUserPhotoModifyTime() {
        return this.lastUserPhotoModifyTime;
    }

    public final boolean getLoginStatus() {
        return this.loginStatus;
    }

    public final boolean getLoverRemindOpen() {
        return this.loverRemindOpen;
    }

    public final boolean getLyricsSupport() {
        return this.lyricsSupport;
    }

    public final boolean getManualDND() {
        return this.manualDND;
    }

    public final int getMaxContacts() {
        return this.maxContacts;
    }

    public final int getMaxWatchFace() {
        return this.maxWatchFace;
    }

    public final boolean getMenstruationSetting() {
        return this.menstruationSetting;
    }

    public final boolean getMessagePushEnable() {
        return this.messagePushEnable;
    }

    public final int getMessagePushSupport() {
        return this.messagePushSupport;
    }

    public final boolean getMetric() {
        return this.metric;
    }

    public final boolean getMusicSupport() {
        return this.musicSupport;
    }

    public final int getMuslimCustomTarget() {
        return this.muslimCustomTarget;
    }

    public final int getMuslimDefaultTarget() {
        return this.muslimDefaultTarget;
    }

    @NotNull
    public final String getMuslimNotification() {
        return this.muslimNotification;
    }

    public final boolean getMuslimUserTarget() {
        return this.muslimUserTarget;
    }

    public final boolean getNewSleepProtocol() {
        return this.newSleepProtocol;
    }

    public final boolean getNoSingleTemperature() {
        return this.noSingleTemperature;
    }

    public final boolean getNotificationGoTo() {
        return this.notificationGoTo;
    }

    @NotNull
    public final String getOneKeySupport() {
        return this.oneKeySupport;
    }

    public final boolean getOtherSoftwarePush() {
        return this.otherSoftwarePush;
    }

    public final boolean getPermissionDescFlag() {
        return this.permissionDescFlag;
    }

    @NotNull
    public final String getPushCid() {
        return this.pushCid;
    }

    public final boolean getRescueServices() {
        return this.rescueServices;
    }

    public final boolean getRingLightDND() {
        return this.ringLightDND;
    }

    public final boolean getRingTouchOnly() {
        return this.ringTouchOnly;
    }

    public final boolean getRtkMcuSupport() {
        return this.rtkMcuSupport;
    }

    public final int getServerMarketSize() {
        return this.serverMarketSize;
    }

    public final boolean getShowBindGuideDialog() {
        return this.showBindGuideDialog;
    }

    public final int getSkinType() {
        return this.skinType;
    }

    @NotNull
    public final String getSkusGoogle() {
        return this.skusGoogle;
    }

    public final boolean getSmsPushEnable() {
        return this.smsPushEnable;
    }

    public final boolean getSupportAiAnalyze() {
        return this.supportAiAnalyze;
    }

    public final boolean getSupportAlarm() {
        return this.supportAlarm;
    }

    public final boolean getSupportContact() {
        return this.supportContact;
    }

    @NotNull
    public final String getSupportCs() {
        return this.supportCs;
    }

    public final boolean getSupportDoNotDisturb() {
        return this.supportDoNotDisturb;
    }

    public final boolean getSupportFriends() {
        return this.supportFriends;
    }

    public final boolean getSupportLoverSpace() {
        return this.supportLoverSpace;
    }

    public final boolean getSupportMenstruation() {
        return this.supportMenstruation;
    }

    public final boolean getSupportNewPraise() {
        return this.supportNewPraise;
    }

    public final boolean getSupportRem() {
        return this.supportRem;
    }

    public final boolean getSupportRt11() {
        return this.supportRt11;
    }

    public final boolean getSupportSkinTemperature() {
        return this.supportSkinTemperature;
    }

    public final boolean getSupportWorship() {
        return this.supportWorship;
    }

    public final boolean getTemperature() {
        return this.temperature;
    }

    @NotNull
    public final String getTouchGuideMac() {
        return this.touchGuideMac;
    }

    public final boolean getTpSleep() {
        return this.tpSleep;
    }

    public final int getTravelModel() {
        return this.travelModel;
    }

    public final long getUid() {
        return this.uid;
    }

    @NotNull
    public final String getUserEmail() {
        return this.userEmail;
    }

    @NotNull
    public final String getUserPwd() {
        return this.userPwd;
    }

    public final boolean getUserToLoginFirst() {
        return this.userToLoginFirst;
    }

    @NotNull
    public final String getUserToken() {
        return this.userToken;
    }

    public final long getWakeTime() {
        return this.wakeTime;
    }

    public final boolean getWarmingAutoStart() {
        return this.warmingAutoStart;
    }

    public final boolean getWarmingBatteryAllow() {
        return this.warmingBatteryAllow;
    }

    public final boolean getWarmingBatteryWhite() {
        return this.warmingBatteryWhite;
    }

    public final boolean getWarmingLock() {
        return this.warmingLock;
    }

    public final boolean getWarmingNotification() {
        return this.warmingNotification;
    }

    public final boolean getWatchFaceApiFlag() {
        return this.watchFaceApiFlag;
    }

    public final long getWatchFaceMarketVersion() {
        return this.watchFaceMarketVersion;
    }

    @NotNull
    public final String getWeatherInfo() {
        return this.weatherInfo;
    }

    public final int getWeatherLastTime() {
        return this.weatherLastTime;
    }

    public final int getWeatherToDeviceLastTime() {
        return this.weatherToDeviceLastTime;
    }

    public final boolean getWechatSupport() {
        return this.wechatSupport;
    }

    /* JADX INFO: renamed from: isBindBand, reason: from getter */
    public final boolean getIsBindBand() {
        return this.isBindBand;
    }

    /* JADX INFO: renamed from: isCombineScanDevice, reason: from getter */
    public final boolean getIsCombineScanDevice() {
        return this.isCombineScanDevice;
    }

    /* JADX INFO: renamed from: isDebug, reason: from getter */
    public final boolean getIsDebug() {
        return this.isDebug;
    }

    /* JADX INFO: renamed from: isInitMuslimCardSort, reason: from getter */
    public final boolean getIsInitMuslimCardSort() {
        return this.isInitMuslimCardSort;
    }

    public final boolean isLogin() {
        return this.loginStatus && this.uid != 0;
    }

    /* JADX INFO: renamed from: isSupportEcg, reason: from getter */
    public final boolean getIsSupportEcg() {
        return this.isSupportEcg;
    }

    public final void save() {
        UserConfigDAO.a.saveUserConfig(this);
    }

    public final void setAlbumSupport(boolean z) {
        this.albumSupport = z;
    }

    public final void setAppUpgradeTime(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.appUpgradeTime = str;
    }

    public final void setBattery(@Nullable String str) {
        this.battery = str;
    }

    public final void setBatteryLow(boolean z) {
        this.batteryLow = z;
    }

    public final void setBatteryWarmingOpen(boolean z) {
        this.batteryWarmingOpen = z;
    }

    public final void setBindBand(boolean z) {
        this.isBindBand = z;
    }

    public final void setBindDevice(boolean z) {
        this.bindDevice = z;
    }

    public final void setBloodOxygenSupport(boolean z) {
        this.bloodOxygenSupport = z;
    }

    public final void setBloodSugarSupport(boolean z) {
        this.bloodSugarSupport = z;
    }

    public final void setCallPushEnable(boolean z) {
        this.callPushEnable = z;
    }

    public final void setChinaApp(boolean z) {
        this.chinaApp = z;
    }

    public final void setChinaOnly(boolean z) {
        this.chinaOnly = z;
    }

    public final void setClassicBluetoothMac(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.classicBluetoothMac = str;
    }

    public final void setCombineScanDevice(boolean z) {
        this.isCombineScanDevice = z;
    }

    public final void setContactId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.contactId = str;
    }

    public final void setContext(@Nullable Context context) {
        this.context = context;
    }

    public final void setCsChatLogin(boolean z) {
        this.csChatLogin = z;
    }

    public final void setDebug(boolean z) {
        this.isDebug = z;
    }

    public final void setDevelopment(boolean z) {
        this.development = z;
    }

    public final void setDeviceAddress(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.deviceAddress = str;
    }

    public final void setDeviceAddressNoClear(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.deviceAddressNoClear = str;
    }

    public final void setDeviceAvatarSupport(boolean z) {
        this.deviceAvatarSupport = z;
    }

    public final void setDeviceFunctionList(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.deviceFunctionList = str;
    }

    public final void setDeviceName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.deviceName = str;
    }

    public final void setDeviceNameNoClear(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.deviceNameNoClear = str;
    }

    public final void setDeviceNotScreen(boolean z) {
        this.deviceNotScreen = z;
    }

    public final void setDeviceSupportList(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.deviceSupportList = str;
    }

    public final void setDeviceSupportListTouchOnly(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.deviceSupportListTouchOnly = str;
    }

    public final void setDeviceSupportMuslim(boolean z) {
        this.deviceSupportMuslim = z;
    }

    public final void setDisturbFlag(boolean z) {
        this.disturbFlag = z;
    }

    public final void setEbookSupport(boolean z) {
        this.ebookSupport = z;
    }

    public final void setFirstUse(boolean z) {
        this.firstUse = z;
    }

    public final void setFmVersion(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.fmVersion = str;
    }

    public final void setGoogleFit(boolean z) {
        this.googleFit = z;
    }

    public final void setGoogleFitLastInfo(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.googleFitLastInfo = str;
    }

    public final void setGpsLocationTime(long j) {
        this.gpsLocationTime = j;
    }

    public final void setGpsPermission(long j) {
        this.gpsPermission = j;
    }

    public final void setGpsSupport(boolean z) {
        this.gpsSupport = z;
    }

    public final void setGpsWarmingDialog(boolean z) {
        this.gpsWarmingDialog = z;
    }

    public final void setHealthyModel(@Nullable String str) {
        this.healthyModel = str;
    }

    public final void setHeartRateInterval(boolean z) {
        this.heartRateInterval = z;
    }

    public final void setHrvSupport(boolean z) {
        this.hrvSupport = z;
    }

    public final void setHwVersion(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.hwVersion = str;
    }

    public final void setIndexApiUpdateTime(int i) {
        this.indexApiUpdateTime = i;
    }

    public final void setInitMuslimCardSort(boolean z) {
        this.isInitMuslimCardSort = z;
    }

    public final void setJieLiMusic(boolean z) {
        this.jieLiMusic = z;
    }

    public final void setLanguageCurr(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.languageCurr = str;
    }

    public final void setLastAiAnalysisScore(int i) {
        this.lastAiAnalysisScore = i;
    }

    public final void setLastAnalyzeAiTime(long j) {
        this.lastAnalyzeAiTime = j;
    }

    public final void setLastAnalyzeResultJson(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.lastAnalyzeResultJson = str;
    }

    public final void setLastCollectionTime(long j) {
        this.lastCollectionTime = j;
    }

    public final void setLastDeviceAddress(@Nullable String str) {
        this.lastDeviceAddress = str;
    }

    public final void setLastLocationTime(int i) {
        this.lastLocationTime = i;
    }

    public final void setLastPhoneAngle(float f) {
        this.lastPhoneAngle = f;
    }

    public final void setLastPrayLocation(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.lastPrayLocation = str;
    }

    public final void setLastQiblaAngle(float f) {
        this.lastQiblaAngle = f;
    }

    public final void setLastStep(int i) {
        this.lastStep = i;
    }

    public final void setLastSyncFromServerTime(long j) {
        this.lastSyncFromServerTime = j;
    }

    public final void setLastSyncTodaySteps(long j) {
        this.lastSyncTodaySteps = j;
    }

    public final void setLastTenMinSyncTime(long j) {
        this.lastTenMinSyncTime = j;
    }

    public final void setLastTodayUploadStep(int i) {
        this.lastTodayUploadStep = i;
    }

    public final void setLastTodayUploadStepTimeStamp(long j) {
        this.lastTodayUploadStepTimeStamp = j;
    }

    public final void setLastUserPhotoModifyTime(long j) {
        this.lastUserPhotoModifyTime = j;
    }

    public final void setLoginStatus(boolean z) {
        this.loginStatus = z;
    }

    public final void setLoverRemindOpen(boolean z) {
        this.loverRemindOpen = z;
    }

    public final void setLyricsSupport(boolean z) {
        this.lyricsSupport = z;
    }

    public final void setManualDND(boolean z) {
        this.manualDND = z;
    }

    public final void setMaxContacts(int i) {
        this.maxContacts = i;
    }

    public final void setMaxWatchFace(int i) {
        this.maxWatchFace = i;
    }

    public final void setMenstruationSetting(boolean z) {
        this.menstruationSetting = z;
    }

    public final void setMessagePushEnable(boolean z) {
        this.messagePushEnable = z;
    }

    public final void setMessagePushSupport(int i) {
        this.messagePushSupport = i;
    }

    public final void setMetric(boolean z) {
        this.metric = z;
    }

    public final void setMusicSupport(boolean z) {
        this.musicSupport = z;
    }

    public final void setMuslimCustomTarget(int i) {
        this.muslimCustomTarget = i;
    }

    public final void setMuslimDefaultTarget(int i) {
        this.muslimDefaultTarget = i;
    }

    public final void setMuslimNotification(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.muslimNotification = str;
    }

    public final void setMuslimUserTarget(boolean z) {
        this.muslimUserTarget = z;
    }

    public final void setNewSleepProtocol(boolean z) {
        this.newSleepProtocol = z;
    }

    public final void setNoSingleTemperature(boolean z) {
        this.noSingleTemperature = z;
    }

    public final void setNotificationGoTo(boolean z) {
        this.notificationGoTo = z;
    }

    public final void setOneKeySupport(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.oneKeySupport = str;
    }

    public final void setOtherSoftwarePush(boolean z) {
        this.otherSoftwarePush = z;
    }

    public final void setPermissionDescFlag(boolean z) {
        this.permissionDescFlag = z;
    }

    public final void setPushCid(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.pushCid = str;
    }

    public final void setRescueServices(boolean z) {
        this.rescueServices = z;
    }

    public final void setRingLightDND(boolean z) {
        this.ringLightDND = z;
    }

    public final void setRingTouchOnly(boolean z) {
        this.ringTouchOnly = z;
    }

    public final void setRtkMcuSupport(boolean z) {
        this.rtkMcuSupport = z;
    }

    public final void setServerMarketSize(int i) {
        this.serverMarketSize = i;
    }

    public final void setShowBindGuideDialog(boolean z) {
        this.showBindGuideDialog = z;
    }

    public final void setSkinType(int i) {
        this.skinType = i;
    }

    public final void setSkusGoogle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.skusGoogle = str;
    }

    public final void setSmsPushEnable(boolean z) {
        this.smsPushEnable = z;
    }

    public final void setSupportAiAnalyze(boolean z) {
        this.supportAiAnalyze = z;
    }

    public final void setSupportAlarm(boolean z) {
        this.supportAlarm = z;
    }

    public final void setSupportContact(boolean z) {
        this.supportContact = z;
    }

    public final void setSupportCs(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.supportCs = str;
    }

    public final void setSupportDoNotDisturb(boolean z) {
        this.supportDoNotDisturb = z;
    }

    public final void setSupportEcg(boolean z) {
        this.isSupportEcg = z;
    }

    public final void setSupportFriends(boolean z) {
        this.supportFriends = z;
    }

    public final void setSupportLoverSpace(boolean z) {
        this.supportLoverSpace = z;
    }

    public final void setSupportMenstruation(boolean z) {
        this.supportMenstruation = z;
    }

    public final void setSupportNewPraise(boolean z) {
        this.supportNewPraise = z;
    }

    public final void setSupportRem(boolean z) {
        this.supportRem = z;
    }

    public final void setSupportRt11(boolean z) {
        this.supportRt11 = z;
    }

    public final void setSupportSkinTemperature(boolean z) {
        this.supportSkinTemperature = z;
    }

    public final void setSupportWorship(boolean z) {
        this.supportWorship = z;
    }

    public final void setTemperature(boolean z) {
        this.temperature = z;
    }

    public final void setTouchGuideMac(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.touchGuideMac = str;
    }

    public final void setTpSleep(boolean z) {
        this.tpSleep = z;
    }

    public final void setTravelModel(int i) {
        this.travelModel = i;
    }

    public final void setUid(long j) {
        this.uid = j;
    }

    public final void setUserEmail(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.userEmail = str;
    }

    public final void setUserPwd(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.userPwd = str;
    }

    public final void setUserToLoginFirst(boolean z) {
        this.userToLoginFirst = z;
    }

    public final void setUserToken(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.userToken = str;
    }

    public final void setWakeTime(long j) {
        this.wakeTime = j;
    }

    public final void setWarmingAutoStart(boolean z) {
        this.warmingAutoStart = z;
    }

    public final void setWarmingBatteryAllow(boolean z) {
        this.warmingBatteryAllow = z;
    }

    public final void setWarmingBatteryWhite(boolean z) {
        this.warmingBatteryWhite = z;
    }

    public final void setWarmingLock(boolean z) {
        this.warmingLock = z;
    }

    public final void setWarmingNotification(boolean z) {
        this.warmingNotification = z;
    }

    public final void setWatchFaceApiFlag(boolean z) {
        this.watchFaceApiFlag = z;
    }

    public final void setWatchFaceMarketVersion(long j) {
        this.watchFaceMarketVersion = j;
    }

    public final void setWeatherInfo(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.weatherInfo = str;
    }

    public final void setWeatherLastTime(int i) {
        this.weatherLastTime = i;
    }

    public final void setWeatherToDeviceLastTime(int i) {
        this.weatherToDeviceLastTime = i;
    }

    public final void setWechatSupport(boolean z) {
        this.wechatSupport = z;
    }

    private UserConfig(Context context) {
        this.deviceName = "";
        this.deviceAddress = "";
        this.hwVersion = "";
        this.fmVersion = "";
        this.deviceNameNoClear = "";
        this.deviceAddressNoClear = "";
        this.userToken = "15ef6eb5403406c1da0dc4a4defa2ea1";
        this.userEmail = "";
        this.userPwd = "";
        this.metric = true;
        this.messagePushEnable = true;
        this.weatherInfo = "";
        this.permissionDescFlag = true;
        this.languageCurr = "";
        this.oneKeySupport = "";
        this.lastUserPhotoModifyTime = new DateUtil().getUnixTimestamp();
        this.googleFitLastInfo = "";
        this.maxWatchFace = 6;
        this.classicBluetoothMac = "";
        this.deviceFunctionList = "";
        this.skusGoogle = "";
        this.maxContacts = 20;
        this.travelModel = 2;
        this.batteryWarmingOpen = true;
        this.deviceSupportList = "";
        this.deviceSupportListTouchOnly = "";
        this.muslimDefaultTarget = 3000;
        this.muslimCustomTarget = 3000;
        this.muslimUserTarget = true;
        this.contactId = "";
        this.appUpgradeTime = "";
        this.supportCs = "[{\"deviceName\":\"S 53\",\"hardVersion\":\"F02B_V1.0\"},{\"deviceName\":\"O_P 73\",\"hardVersion\":\"M73J_V1.1\"},{\"deviceName\":\"P 73\",\"hardVersion\":\"M73J_V1.1\"}]";
        this.muslimNotification = "";
        this.touchGuideMac = "aa:bb:cc";
        this.lastPrayLocation = "";
        this.pushCid = "";
        this.lastAnalyzeResultJson = "";
        this.isCombineScanDevice = true;
        this.context = context;
        UserConfigDAO.a.readUserConfig(this);
    }

    @JvmStatic
    @Nullable
    public static final UserConfig getInstance(@NotNull Context context) {
        return INSTANCE.getInstance(context);
    }
}
