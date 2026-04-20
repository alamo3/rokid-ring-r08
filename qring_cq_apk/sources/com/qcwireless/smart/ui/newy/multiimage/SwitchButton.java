package com.qcwireless.smart.ui.newy.multiimage;

import android.animation.Animator;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Checkable;
import com.qcwireless.smart.R;
import com.qcwireless.smart.ui.newy.multiimage.SwitchButton;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b&\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\bI\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 Ü\u00012\u00020\u00012\u00020\u0002:\u0006Ý\u0001Þ\u0001ß\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u001b\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0005\u0010\tB#\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0005\u0010\fB+\b\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\n¢\u0006\u0004\b\u0005\u0010\u000eJ!\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u0010\u0010\tJ\u0019\u0010\u0013\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0015\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019JQ\u0010#\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020\u001a2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b#\u0010$JI\u0010&\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020\u001a2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b&\u0010'J'\u0010*\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010(\u001a\u00020\u001a2\u0006\u0010)\u001a\u00020\u001aH\u0002¢\u0006\u0004\b*\u0010+J\u001f\u0010/\u001a\u00020\u000f2\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020,H\u0002¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u000fH\u0002¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u000fH\u0002¢\u0006\u0004\b3\u00102J\u000f\u00104\u001a\u00020\u000fH\u0002¢\u0006\u0004\b4\u00102J\u000f\u00105\u001a\u00020\u000fH\u0002¢\u0006\u0004\b5\u00102J/\u00106\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\nH\u0016¢\u0006\u0004\b6\u00107J\u001f\u0010:\u001a\u00020\u000f2\u0006\u00108\u001a\u00020\n2\u0006\u00109\u001a\u00020\nH\u0014¢\u0006\u0004\b:\u0010;J/\u0010@\u001a\u00020\u000f2\u0006\u0010<\u001a\u00020\n2\u0006\u0010=\u001a\u00020\n2\u0006\u0010>\u001a\u00020\n2\u0006\u0010?\u001a\u00020\nH\u0014¢\u0006\u0004\b@\u00107J\u0017\u0010A\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0016H\u0014¢\u0006\u0004\bA\u0010\u0019J_\u0010H\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010B\u001a\u00020\n2\b\b\u0002\u0010C\u001a\u00020\u001a2\b\b\u0002\u0010D\u001a\u00020\u001a2\b\b\u0002\u0010E\u001a\u00020\u001a2\b\b\u0002\u0010F\u001a\u00020\u001a2\b\b\u0002\u0010G\u001a\u00020\u001a2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!H\u0004¢\u0006\u0004\bH\u0010IJI\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010B\u001a\u00020\n2\u0006\u0010C\u001a\u00020\u001a2\u0006\u0010J\u001a\u00020\u001a2\u0006\u0010K\u001a\u00020\u001a2\u0006\u0010L\u001a\u00020\u001a2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0004¢\u0006\u0004\b\u0018\u0010MJ\u0017\u0010O\u001a\u00020\u000f2\u0006\u0010N\u001a\u00020,H\u0016¢\u0006\u0004\bO\u0010PJ\u000f\u0010Q\u001a\u00020,H\u0016¢\u0006\u0004\bQ\u0010RJ\u000f\u0010/\u001a\u00020\u000fH\u0016¢\u0006\u0004\b/\u00102J\u0015\u0010/\u001a\u00020\u000f2\u0006\u0010-\u001a\u00020,¢\u0006\u0004\b/\u0010PJ\u0017\u0010U\u001a\u00020,2\u0006\u0010T\u001a\u00020SH\u0016¢\u0006\u0004\bU\u0010VJ\u0015\u0010X\u001a\u00020\u000f2\u0006\u0010W\u001a\u00020,¢\u0006\u0004\bX\u0010PJ\u0015\u0010Z\u001a\u00020\u000f2\u0006\u0010Y\u001a\u00020,¢\u0006\u0004\bZ\u0010PJ\u0019\u0010]\u001a\u00020\u000f2\b\u0010\\\u001a\u0004\u0018\u00010[H\u0016¢\u0006\u0004\b]\u0010^J\u0019\u0010`\u001a\u00020\u000f2\b\u0010\\\u001a\u0004\u0018\u00010_H\u0016¢\u0006\u0004\b`\u0010aJ\u0017\u0010c\u001a\u00020\u000f2\b\u0010\\\u001a\u0004\u0018\u00010b¢\u0006\u0004\bc\u0010dR\u0014\u0010g\u001a\u00020\n8\u0002X\u0082D¢\u0006\u0006\n\u0004\be\u0010fR\u0014\u0010i\u001a\u00020\n8\u0002X\u0082D¢\u0006\u0006\n\u0004\bh\u0010fR\u0014\u0010k\u001a\u00020\n8\u0002X\u0082D¢\u0006\u0006\n\u0004\bj\u0010fR\u0014\u0010m\u001a\u00020\n8\u0002X\u0082D¢\u0006\u0006\n\u0004\bl\u0010fR\u0014\u0010o\u001a\u00020\n8\u0002X\u0082D¢\u0006\u0006\n\u0004\bn\u0010fR\u0014\u0010q\u001a\u00020\n8\u0002X\u0082D¢\u0006\u0006\n\u0004\bp\u0010fR\u0016\u0010s\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010fR\u0016\u0010t\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010fR\u0016\u0010v\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010fR\u0016\u0010y\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010xR\u0016\u0010{\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010xR\u0016\u0010|\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010xR\u0016\u0010~\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010xR\u0016\u0010\u001b\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u007f\u0010xR\u0017\u0010\u001c\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0080\u0001\u0010xR\u0017\u0010\u001d\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0081\u0001\u0010xR\u0017\u0010\u001e\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0082\u0001\u0010xR\u0017\u0010J\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0083\u0001\u0010xR\u0017\u0010K\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0084\u0001\u0010xR\u0018\u0010\u0086\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0085\u0001\u0010fR\u0018\u0010\u0088\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0087\u0001\u0010fR\u0018\u0010\u008a\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0089\u0001\u0010fR\u0017\u0010\u008b\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010fR\u0017\u0010\u008c\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010fR\u0017\u0010\u008d\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010fR\u0018\u0010\u008f\u0001\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008e\u0001\u0010xR\u0018\u0010\u0091\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0090\u0001\u0010fR\u0018\u0010\u0093\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0092\u0001\u0010fR\u0018\u0010\u0095\u0001\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0094\u0001\u0010xR\u0018\u0010\u0097\u0001\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0096\u0001\u0010xR\u0018\u0010\u0099\u0001\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0098\u0001\u0010xR\u0017\u0010\u009a\u0001\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bx\u0010xR\u0018\u0010\u009c\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u009b\u0001\u0010fR\u0018\u0010\u009e\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u009d\u0001\u0010fR\u0017\u0010\u009f\u0001\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010xR\u0018\u0010¡\u0001\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b \u0001\u0010xR\u001b\u0010¤\u0001\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¢\u0001\u0010£\u0001R\u001a\u0010\"\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¥\u0001\u0010£\u0001R\u001a\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¦\u0001\u0010§\u0001R\u001b\u0010©\u0001\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¨\u0001\u0010§\u0001R\u001b\u0010«\u0001\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bª\u0001\u0010§\u0001R\u0018\u0010¯\u0001\u001a\u00030¬\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u00ad\u0001\u0010®\u0001R\u0018\u0010±\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b°\u0001\u0010fR\u001c\u0010µ\u0001\u001a\u0005\u0018\u00010²\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b³\u0001\u0010´\u0001R\u0018\u0010¹\u0001\u001a\u00030¶\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b·\u0001\u0010¸\u0001R\u0018\u0010Q\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bº\u0001\u0010»\u0001R\u0019\u0010½\u0001\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¼\u0001\u0010»\u0001R\u0018\u0010W\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¾\u0001\u0010»\u0001R\u0019\u0010À\u0001\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¿\u0001\u0010»\u0001R\u0019\u0010Â\u0001\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÁ\u0001\u0010»\u0001R\u0019\u0010Ä\u0001\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÃ\u0001\u0010»\u0001R\u0019\u0010Æ\u0001\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÅ\u0001\u0010»\u0001R\u001b\u0010É\u0001\u001a\u0004\u0018\u00010b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÇ\u0001\u0010È\u0001R\u001a\u0010Ì\u0001\u001a\u00030Ê\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bË\u0001\u0010 \u0001R\u0018\u0010Ð\u0001\u001a\u00030Í\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÎ\u0001\u0010Ï\u0001R\u0018\u0010Ô\u0001\u001a\u00030Ñ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÒ\u0001\u0010Ó\u0001R\u0018\u0010Ø\u0001\u001a\u00030Õ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÖ\u0001\u0010×\u0001R\u0016\u0010Ù\u0001\u001a\u00020,8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bÙ\u0001\u0010RR\u0016\u0010Ú\u0001\u001a\u00020,8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bÚ\u0001\u0010RR\u0016\u0010Û\u0001\u001a\u00020,8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bÛ\u0001\u0010R¨\u0006à\u0001"}, d2 = {"Lcom/qcwireless/smart/ui/newy/multiimage/SwitchButton;", "Landroid/view/View;", "Landroid/widget/Checkable;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "defStyleRes", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "init", "Lcom/qcwireless/smart/ui/newy/multiimage/SwitchButton$ViewState;", "viewState", "setUncheckViewState", "(Lcom/qcwireless/smart/ui/newy/multiimage/SwitchButton$ViewState;)V", "setCheckedViewState", "Landroid/graphics/Canvas;", "canvas", "drawUncheckIndicator", "(Landroid/graphics/Canvas;)V", "", "left", "top", "right", "bottom", "startAngle", "sweepAngle", "Landroid/graphics/Paint;", "paint", "drawArc", "(Landroid/graphics/Canvas;FFFFFFLandroid/graphics/Paint;)V", "backgroundRadius", "drawRoundRect", "(Landroid/graphics/Canvas;FFFFFLandroid/graphics/Paint;)V", "x", "y", "drawButton", "(Landroid/graphics/Canvas;FF)V", "", "animate", "broadcast", "toggle", "(ZZ)V", "broadcastEvent", "()V", "pendingDragState", "pendingCancelDragState", "pendingSettleState", "setPadding", "(IIII)V", "widthMeasureSpecParam", "heightMeasureSpecParam", "onMeasure", "(II)V", "w", "h", "oldw", "oldh", "onSizeChanged", "onDraw", "color", "lineWidth", "sx", "sy", "ex", "ey", "drawCheckedIndicator", "(Landroid/graphics/Canvas;IFFFFFLandroid/graphics/Paint;)V", "centerX", "centerY", "radius", "(Landroid/graphics/Canvas;IFFFFLandroid/graphics/Paint;)V", "checked", "setChecked", "(Z)V", "isChecked", "()Z", "Landroid/view/MotionEvent;", "event", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "shadowEffect", "setShadowEffect", "enable", "setEnableEffect", "Landroid/view/View$OnClickListener;", "l", "setOnClickListener", "(Landroid/view/View$OnClickListener;)V", "Landroid/view/View$OnLongClickListener;", "setOnLongClickListener", "(Landroid/view/View$OnLongClickListener;)V", "Lcom/qcwireless/smart/ui/newy/multiimage/SwitchButton$OnCheckedChangeListener;", "setOnCheckedChangeListener", "(Lcom/qcwireless/smart/ui/newy/multiimage/SwitchButton$OnCheckedChangeListener;)V", "a", "I", "ANIMATE_STATE_NONE", "b", "ANIMATE_STATE_PENDING_DRAG", "c", "ANIMATE_STATE_DRAGING", "d", "ANIMATE_STATE_PENDING_RESET", "e", "ANIMATE_STATE_PENDING_SETTLE", "f", "ANIMATE_STATE_SWITCH", "g", "shadowRadius", "shadowOffset", "i", "shadowColor", "j", "F", "viewRadius", "k", "buttonRadius", "height", "m", "width", "n", "o", "p", "q", "r", "s", "t", "background", "u", "uncheckColor", "v", "checkedColor", "borderWidth", "checkLineColor", "checkLineWidth", "z", "checkLineLength", "A", "uncheckCircleColor", "B", "uncheckCircleWidth", "C", "uncheckCircleOffsetX", "D", "uncheckCircleRadius", "E", "checkedLineOffsetX", "checkedLineOffsetY", "G", "uncheckButtonColor", "H", "checkedButtonColor", "buttonMinX", "J", "buttonMaxX", "K", "Landroid/graphics/Paint;", "buttonPaint", "L", "M", "Lcom/qcwireless/smart/ui/newy/multiimage/SwitchButton$ViewState;", "N", "beforeState", "O", "afterState", "Landroid/graphics/RectF;", "P", "Landroid/graphics/RectF;", "rect", "Q", "animateState", "Landroid/animation/ValueAnimator;", "R", "Landroid/animation/ValueAnimator;", "valueAnimator", "Landroid/animation/ArgbEvaluator;", "S", "Landroid/animation/ArgbEvaluator;", "argbEvaluator", "T", "Z", "U", "enableEffect", "V", "W", "showIndicator", "a0", "isTouchingDown", "b0", "isUiInited", "c0", "isEventBroadcast", "d0", "Lcom/qcwireless/smart/ui/newy/multiimage/SwitchButton$OnCheckedChangeListener;", "onCheckedChangeListener", "", "e0", "touchDownTime", "Ljava/lang/Runnable;", "f0", "Ljava/lang/Runnable;", "postPendingDrag", "Landroid/animation/ValueAnimator$AnimatorUpdateListener;", "g0", "Landroid/animation/ValueAnimator$AnimatorUpdateListener;", "animatorUpdateListener", "Landroid/animation/Animator$AnimatorListener;", "h0", "Landroid/animation/Animator$AnimatorListener;", "animatorListener", "isInAnimating", "isPendingDragState", "isDragState", "i0", "Companion", "OnCheckedChangeListener", "ViewState", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSwitchButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SwitchButton.kt\ncom/qcwireless/smart/ui/newy/multiimage/SwitchButton\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1164:1\n1#2:1165\n*E\n"})
public final class SwitchButton extends View implements Checkable {

    /* JADX INFO: renamed from: i0, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    public static final int j0;
    public static final int k0;

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public int uncheckCircleColor;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public int uncheckCircleWidth;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public float uncheckCircleOffsetX;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public float uncheckCircleRadius;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public float checkedLineOffsetX;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public float checkedLineOffsetY;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public int uncheckButtonColor;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public int checkedButtonColor;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public float buttonMinX;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public float buttonMaxX;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    public Paint buttonPaint;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    public Paint paint;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    public ViewState viewState;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    public ViewState beforeState;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    public ViewState afterState;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    public final RectF rect;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    public int animateState;

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    public ValueAnimator valueAnimator;

    /* JADX INFO: renamed from: S, reason: from kotlin metadata */
    public final ArgbEvaluator argbEvaluator;

    /* JADX INFO: renamed from: T, reason: from kotlin metadata */
    public boolean isChecked;

    /* JADX INFO: renamed from: U, reason: from kotlin metadata */
    public boolean enableEffect;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    public boolean shadowEffect;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    public boolean showIndicator;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final int ANIMATE_STATE_NONE;

    /* JADX INFO: renamed from: a0, reason: from kotlin metadata */
    public boolean isTouchingDown;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final int ANIMATE_STATE_PENDING_DRAG;

    /* JADX INFO: renamed from: b0, reason: from kotlin metadata */
    public boolean isUiInited;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final int ANIMATE_STATE_DRAGING;

    /* JADX INFO: renamed from: c0, reason: from kotlin metadata */
    public boolean isEventBroadcast;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final int ANIMATE_STATE_PENDING_RESET;

    /* JADX INFO: renamed from: d0, reason: from kotlin metadata */
    public OnCheckedChangeListener onCheckedChangeListener;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final int ANIMATE_STATE_PENDING_SETTLE;

    /* JADX INFO: renamed from: e0, reason: from kotlin metadata */
    public long touchDownTime;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final int ANIMATE_STATE_SWITCH;

    /* JADX INFO: renamed from: f0, reason: from kotlin metadata */
    public final Runnable postPendingDrag;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public int shadowRadius;

    /* JADX INFO: renamed from: g0, reason: from kotlin metadata */
    public final ValueAnimator.AnimatorUpdateListener animatorUpdateListener;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public int shadowOffset;

    /* JADX INFO: renamed from: h0, reason: from kotlin metadata */
    public final Animator.AnimatorListener animatorListener;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public int shadowColor;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public float viewRadius;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public float buttonRadius;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public float height;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public float width;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public float left;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public float top;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public float right;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public float bottom;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public float centerX;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public float centerY;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public int background;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public int uncheckColor;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public int checkedColor;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public int borderWidth;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public int checkLineColor;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public int checkLineWidth;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public float checkLineLength;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002J\"\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000bH\u0002J\"\u0010\u0010\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004H\u0002J\"\u0010\u0011\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004H\u0002J\"\u0010\u0012\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0007H\u0002J\"\u0010\u0012\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/qcwireless/smart/ui/newy/multiimage/SwitchButton$Companion;", "", "()V", "DEFAULT_HEIGHT", "", "DEFAULT_WIDTH", "dp2px", "", "dp", "dp2pxInt", "optBoolean", "", "typedArray", "Landroid/content/res/TypedArray;", "index", "def", "optColor", "optInt", "optPixelSize", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final float dp2px(float dp) {
            return TypedValue.applyDimension(1, dp, Resources.getSystem().getDisplayMetrics());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int dp2pxInt(float dp) {
            return (int) dp2px(dp);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean optBoolean(TypedArray typedArray, int index, boolean def) {
            return typedArray != null ? typedArray.getBoolean(index, def) : def;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int optColor(TypedArray typedArray, int index, int def) {
            return typedArray != null ? typedArray.getColor(index, def) : def;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int optInt(TypedArray typedArray, int index, int def) {
            return typedArray != null ? typedArray.getInt(index, def) : def;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final float optPixelSize(TypedArray typedArray, int index, float def) {
            return typedArray != null ? typedArray.getDimension(index, def) : def;
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int optPixelSize(TypedArray typedArray, int index, int def) {
            return typedArray != null ? typedArray.getDimensionPixelOffset(index, def) : def;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, d2 = {"Lcom/qcwireless/smart/ui/newy/multiimage/SwitchButton$OnCheckedChangeListener;", "", "onCheckedChanged", "", "view", "Lcom/qcwireless/smart/ui/newy/multiimage/SwitchButton;", "isChecked", "", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface OnCheckedChangeListener {
        void onCheckedChanged(@Nullable SwitchButton view, boolean isChecked);
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0010\b\u0002\u0018\u00002\u00020\u0001B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0007R\"\u0010\u000f\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\"\u0010\u0017\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u001b\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0012\u001a\u0004\b\u0019\u0010\u0014\"\u0004\b\u001a\u0010\u0016R\"\u0010\u001f\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\n\u001a\u0004\b\u001d\u0010\f\"\u0004\b\u001e\u0010\u000e¨\u0006 "}, d2 = {"Lcom/qcwireless/smart/ui/newy/multiimage/SwitchButton$ViewState;", "", "<init>", "()V", "source", "", "copy", "(Lcom/qcwireless/smart/ui/newy/multiimage/SwitchButton$ViewState;)V", "", "a", "F", "getButtonX", "()F", "setButtonX", "(F)V", "buttonX", "", "b", "I", "getCheckStateColor", "()I", "setCheckStateColor", "(I)V", "checkStateColor", "c", "getCheckedLineColor", "setCheckedLineColor", "checkedLineColor", "d", "getRadius", "setRadius", "radius", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class ViewState {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public float buttonX;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public int checkStateColor;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public int checkedLineColor;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public float radius;

        public final void copy(@NotNull ViewState source) {
            Intrinsics.checkNotNullParameter(source, "source");
            this.buttonX = source.buttonX;
            this.checkStateColor = source.checkStateColor;
            this.checkedLineColor = source.checkedLineColor;
            this.radius = source.radius;
        }

        public final float getButtonX() {
            return this.buttonX;
        }

        public final int getCheckStateColor() {
            return this.checkStateColor;
        }

        public final int getCheckedLineColor() {
            return this.checkedLineColor;
        }

        public final float getRadius() {
            return this.radius;
        }

        public final void setButtonX(float f) {
            this.buttonX = f;
        }

        public final void setCheckStateColor(int i) {
            this.checkStateColor = i;
        }

        public final void setCheckedLineColor(int i) {
            this.checkedLineColor = i;
        }

        public final void setRadius(float f) {
            this.radius = f;
        }
    }

    static {
        Companion companion = new Companion(null);
        INSTANCE = companion;
        j0 = companion.dp2pxInt(58.0f);
        k0 = companion.dp2pxInt(36.0f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwitchButton(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.ANIMATE_STATE_PENDING_DRAG = 1;
        this.ANIMATE_STATE_DRAGING = 2;
        this.ANIMATE_STATE_PENDING_RESET = 3;
        this.ANIMATE_STATE_PENDING_SETTLE = 4;
        this.ANIMATE_STATE_SWITCH = 5;
        this.rect = new RectF();
        this.animateState = this.ANIMATE_STATE_NONE;
        this.argbEvaluator = new ArgbEvaluator();
        this.postPendingDrag = new Runnable() { // from class: com.realsil.sdk.bbpro.h8.a
            @Override // java.lang.Runnable
            public final void run() {
                SwitchButton.postPendingDrag$lambda$10(this.a);
            }
        };
        this.animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: com.qcwireless.smart.ui.newy.multiimage.SwitchButton$animatorUpdateListener$1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(@NotNull ValueAnimator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                Object animatedValue = animation.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                float fFloatValue = ((Float) animatedValue).floatValue();
                int i = this.a.animateState;
                if (i == this.a.ANIMATE_STATE_PENDING_SETTLE) {
                    SwitchButton switchButton = this.a;
                    SwitchButton.ViewState viewState = switchButton.viewState;
                    Intrinsics.checkNotNull(viewState);
                    ArgbEvaluator argbEvaluator = switchButton.argbEvaluator;
                    SwitchButton.ViewState viewState2 = switchButton.beforeState;
                    Intrinsics.checkNotNull(viewState2);
                    Integer numValueOf = Integer.valueOf(viewState2.getCheckedLineColor());
                    SwitchButton.ViewState viewState3 = switchButton.afterState;
                    Intrinsics.checkNotNull(viewState3);
                    Object objEvaluate = argbEvaluator.evaluate(fFloatValue, numValueOf, Integer.valueOf(viewState3.getCheckedLineColor()));
                    Intrinsics.checkNotNull(objEvaluate, "null cannot be cast to non-null type kotlin.Int");
                    viewState.setCheckedLineColor(((Integer) objEvaluate).intValue());
                    SwitchButton.ViewState viewState4 = switchButton.viewState;
                    Intrinsics.checkNotNull(viewState4);
                    SwitchButton.ViewState viewState5 = switchButton.beforeState;
                    Intrinsics.checkNotNull(viewState5);
                    float radius = viewState5.getRadius();
                    SwitchButton.ViewState viewState6 = switchButton.afterState;
                    Intrinsics.checkNotNull(viewState6);
                    float radius2 = viewState6.getRadius();
                    SwitchButton.ViewState viewState7 = switchButton.beforeState;
                    Intrinsics.checkNotNull(viewState7);
                    viewState4.setRadius(radius + ((radius2 - viewState7.getRadius()) * fFloatValue));
                    if (switchButton.animateState != switchButton.ANIMATE_STATE_PENDING_DRAG) {
                        SwitchButton.ViewState viewState8 = switchButton.viewState;
                        Intrinsics.checkNotNull(viewState8);
                        SwitchButton.ViewState viewState9 = switchButton.beforeState;
                        Intrinsics.checkNotNull(viewState9);
                        float buttonX = viewState9.getButtonX();
                        SwitchButton.ViewState viewState10 = switchButton.afterState;
                        Intrinsics.checkNotNull(viewState10);
                        float buttonX2 = viewState10.getButtonX();
                        SwitchButton.ViewState viewState11 = switchButton.beforeState;
                        Intrinsics.checkNotNull(viewState11);
                        viewState8.setButtonX(buttonX + ((buttonX2 - viewState11.getButtonX()) * fFloatValue));
                    }
                    SwitchButton.ViewState viewState12 = switchButton.viewState;
                    Intrinsics.checkNotNull(viewState12);
                    ArgbEvaluator argbEvaluator2 = switchButton.argbEvaluator;
                    SwitchButton.ViewState viewState13 = switchButton.beforeState;
                    Intrinsics.checkNotNull(viewState13);
                    Integer numValueOf2 = Integer.valueOf(viewState13.getCheckStateColor());
                    SwitchButton.ViewState viewState14 = switchButton.afterState;
                    Intrinsics.checkNotNull(viewState14);
                    Object objEvaluate2 = argbEvaluator2.evaluate(fFloatValue, numValueOf2, Integer.valueOf(viewState14.getCheckStateColor()));
                    Intrinsics.checkNotNull(objEvaluate2, "null cannot be cast to non-null type kotlin.Int");
                    viewState12.setCheckStateColor(((Integer) objEvaluate2).intValue());
                } else if (i == this.a.ANIMATE_STATE_PENDING_RESET) {
                    SwitchButton switchButton2 = this.a;
                    SwitchButton.ViewState viewState15 = switchButton2.viewState;
                    Intrinsics.checkNotNull(viewState15);
                    ArgbEvaluator argbEvaluator3 = switchButton2.argbEvaluator;
                    SwitchButton.ViewState viewState16 = switchButton2.beforeState;
                    Intrinsics.checkNotNull(viewState16);
                    Integer numValueOf3 = Integer.valueOf(viewState16.getCheckedLineColor());
                    SwitchButton.ViewState viewState17 = switchButton2.afterState;
                    Intrinsics.checkNotNull(viewState17);
                    Object objEvaluate3 = argbEvaluator3.evaluate(fFloatValue, numValueOf3, Integer.valueOf(viewState17.getCheckedLineColor()));
                    Intrinsics.checkNotNull(objEvaluate3, "null cannot be cast to non-null type kotlin.Int");
                    viewState15.setCheckedLineColor(((Integer) objEvaluate3).intValue());
                    SwitchButton.ViewState viewState18 = switchButton2.viewState;
                    Intrinsics.checkNotNull(viewState18);
                    SwitchButton.ViewState viewState19 = switchButton2.beforeState;
                    Intrinsics.checkNotNull(viewState19);
                    float radius3 = viewState19.getRadius();
                    SwitchButton.ViewState viewState20 = switchButton2.afterState;
                    Intrinsics.checkNotNull(viewState20);
                    float radius4 = viewState20.getRadius();
                    SwitchButton.ViewState viewState21 = switchButton2.beforeState;
                    Intrinsics.checkNotNull(viewState21);
                    viewState18.setRadius(radius3 + ((radius4 - viewState21.getRadius()) * fFloatValue));
                    if (switchButton2.animateState != switchButton2.ANIMATE_STATE_PENDING_DRAG) {
                        SwitchButton.ViewState viewState22 = switchButton2.viewState;
                        Intrinsics.checkNotNull(viewState22);
                        SwitchButton.ViewState viewState23 = switchButton2.beforeState;
                        Intrinsics.checkNotNull(viewState23);
                        float buttonX3 = viewState23.getButtonX();
                        SwitchButton.ViewState viewState24 = switchButton2.afterState;
                        Intrinsics.checkNotNull(viewState24);
                        float buttonX4 = viewState24.getButtonX();
                        SwitchButton.ViewState viewState25 = switchButton2.beforeState;
                        Intrinsics.checkNotNull(viewState25);
                        viewState22.setButtonX(buttonX3 + ((buttonX4 - viewState25.getButtonX()) * fFloatValue));
                    }
                    SwitchButton.ViewState viewState26 = switchButton2.viewState;
                    Intrinsics.checkNotNull(viewState26);
                    ArgbEvaluator argbEvaluator4 = switchButton2.argbEvaluator;
                    SwitchButton.ViewState viewState27 = switchButton2.beforeState;
                    Intrinsics.checkNotNull(viewState27);
                    Integer numValueOf4 = Integer.valueOf(viewState27.getCheckStateColor());
                    SwitchButton.ViewState viewState28 = switchButton2.afterState;
                    Intrinsics.checkNotNull(viewState28);
                    Object objEvaluate4 = argbEvaluator4.evaluate(fFloatValue, numValueOf4, Integer.valueOf(viewState28.getCheckStateColor()));
                    Intrinsics.checkNotNull(objEvaluate4, "null cannot be cast to non-null type kotlin.Int");
                    viewState26.setCheckStateColor(((Integer) objEvaluate4).intValue());
                } else if (i == this.a.ANIMATE_STATE_PENDING_DRAG) {
                    SwitchButton.ViewState viewState29 = this.a.viewState;
                    Intrinsics.checkNotNull(viewState29);
                    ArgbEvaluator argbEvaluator5 = this.a.argbEvaluator;
                    SwitchButton.ViewState viewState30 = this.a.beforeState;
                    Intrinsics.checkNotNull(viewState30);
                    Integer numValueOf5 = Integer.valueOf(viewState30.getCheckedLineColor());
                    SwitchButton.ViewState viewState31 = this.a.afterState;
                    Intrinsics.checkNotNull(viewState31);
                    Object objEvaluate5 = argbEvaluator5.evaluate(fFloatValue, numValueOf5, Integer.valueOf(viewState31.getCheckedLineColor()));
                    Intrinsics.checkNotNull(objEvaluate5, "null cannot be cast to non-null type kotlin.Int");
                    viewState29.setCheckedLineColor(((Integer) objEvaluate5).intValue());
                    SwitchButton.ViewState viewState32 = this.a.viewState;
                    Intrinsics.checkNotNull(viewState32);
                    SwitchButton.ViewState viewState33 = this.a.beforeState;
                    Intrinsics.checkNotNull(viewState33);
                    float radius5 = viewState33.getRadius();
                    SwitchButton.ViewState viewState34 = this.a.afterState;
                    Intrinsics.checkNotNull(viewState34);
                    float radius6 = viewState34.getRadius();
                    SwitchButton.ViewState viewState35 = this.a.beforeState;
                    Intrinsics.checkNotNull(viewState35);
                    viewState32.setRadius(radius5 + ((radius6 - viewState35.getRadius()) * fFloatValue));
                    if (this.a.animateState != this.a.ANIMATE_STATE_PENDING_DRAG) {
                        SwitchButton.ViewState viewState36 = this.a.viewState;
                        Intrinsics.checkNotNull(viewState36);
                        SwitchButton.ViewState viewState37 = this.a.beforeState;
                        Intrinsics.checkNotNull(viewState37);
                        float buttonX5 = viewState37.getButtonX();
                        SwitchButton.ViewState viewState38 = this.a.afterState;
                        Intrinsics.checkNotNull(viewState38);
                        float buttonX6 = viewState38.getButtonX();
                        SwitchButton.ViewState viewState39 = this.a.beforeState;
                        Intrinsics.checkNotNull(viewState39);
                        viewState36.setButtonX(buttonX5 + ((buttonX6 - viewState39.getButtonX()) * fFloatValue));
                    }
                    SwitchButton.ViewState viewState40 = this.a.viewState;
                    Intrinsics.checkNotNull(viewState40);
                    ArgbEvaluator argbEvaluator6 = this.a.argbEvaluator;
                    SwitchButton.ViewState viewState41 = this.a.beforeState;
                    Intrinsics.checkNotNull(viewState41);
                    Integer numValueOf6 = Integer.valueOf(viewState41.getCheckStateColor());
                    SwitchButton.ViewState viewState42 = this.a.afterState;
                    Intrinsics.checkNotNull(viewState42);
                    Object objEvaluate6 = argbEvaluator6.evaluate(fFloatValue, numValueOf6, Integer.valueOf(viewState42.getCheckStateColor()));
                    Intrinsics.checkNotNull(objEvaluate6, "null cannot be cast to non-null type kotlin.Int");
                    viewState40.setCheckStateColor(((Integer) objEvaluate6).intValue());
                } else if (i == this.a.ANIMATE_STATE_SWITCH) {
                    SwitchButton.ViewState viewState43 = this.a.viewState;
                    if (viewState43 != null) {
                        SwitchButton.ViewState viewState44 = this.a.beforeState;
                        Intrinsics.checkNotNull(viewState44);
                        float buttonX7 = viewState44.getButtonX();
                        SwitchButton.ViewState viewState45 = this.a.afterState;
                        Intrinsics.checkNotNull(viewState45);
                        float buttonX8 = viewState45.getButtonX();
                        SwitchButton.ViewState viewState46 = this.a.beforeState;
                        Intrinsics.checkNotNull(viewState46);
                        viewState43.setButtonX(buttonX7 + ((buttonX8 - viewState46.getButtonX()) * fFloatValue));
                    }
                    SwitchButton.ViewState viewState47 = this.a.viewState;
                    Intrinsics.checkNotNull(viewState47);
                    float buttonX9 = (viewState47.getButtonX() - this.a.buttonMinX) / (this.a.buttonMaxX - this.a.buttonMinX);
                    SwitchButton.ViewState viewState48 = this.a.viewState;
                    if (viewState48 != null) {
                        Object objEvaluate7 = this.a.argbEvaluator.evaluate(buttonX9, Integer.valueOf(this.a.uncheckColor), Integer.valueOf(this.a.checkedColor));
                        Intrinsics.checkNotNull(objEvaluate7, "null cannot be cast to non-null type kotlin.Int");
                        viewState48.setCheckStateColor(((Integer) objEvaluate7).intValue());
                    }
                    SwitchButton.ViewState viewState49 = this.a.viewState;
                    if (viewState49 != null) {
                        viewState49.setRadius(this.a.viewRadius * buttonX9);
                    }
                    SwitchButton.ViewState viewState50 = this.a.viewState;
                    if (viewState50 != null) {
                        Object objEvaluate8 = this.a.argbEvaluator.evaluate(buttonX9, 0, Integer.valueOf(this.a.checkLineColor));
                        Intrinsics.checkNotNull(objEvaluate8, "null cannot be cast to non-null type kotlin.Int");
                        viewState50.setCheckedLineColor(((Integer) objEvaluate8).intValue());
                    }
                } else if (i != this.a.ANIMATE_STATE_DRAGING) {
                    int unused = this.a.ANIMATE_STATE_NONE;
                }
                this.a.postInvalidate();
            }
        };
        this.animatorListener = new Animator.AnimatorListener() { // from class: com.qcwireless.smart.ui.newy.multiimage.SwitchButton$animatorListener$1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(@NotNull Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(@NotNull Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                int i = this.a.animateState;
                if (i != this.a.ANIMATE_STATE_DRAGING) {
                    if (i == this.a.ANIMATE_STATE_PENDING_DRAG) {
                        SwitchButton switchButton = this.a;
                        switchButton.animateState = switchButton.ANIMATE_STATE_DRAGING;
                        SwitchButton.ViewState viewState = this.a.viewState;
                        if (viewState != null) {
                            viewState.setCheckedLineColor(0);
                        }
                        SwitchButton.ViewState viewState2 = this.a.viewState;
                        if (viewState2 != null) {
                            viewState2.setRadius(this.a.viewRadius);
                        }
                        this.a.postInvalidate();
                        return;
                    }
                    if (i == this.a.ANIMATE_STATE_PENDING_RESET) {
                        SwitchButton switchButton2 = this.a;
                        switchButton2.animateState = switchButton2.ANIMATE_STATE_NONE;
                        this.a.postInvalidate();
                        return;
                    }
                    if (i == this.a.ANIMATE_STATE_PENDING_SETTLE) {
                        SwitchButton switchButton3 = this.a;
                        switchButton3.animateState = switchButton3.ANIMATE_STATE_NONE;
                        this.a.postInvalidate();
                        this.a.broadcastEvent();
                        return;
                    }
                    if (i != this.a.ANIMATE_STATE_SWITCH) {
                        int unused = this.a.ANIMATE_STATE_NONE;
                        return;
                    }
                    this.a.isChecked = !r2.isChecked;
                    SwitchButton switchButton4 = this.a;
                    switchButton4.animateState = switchButton4.ANIMATE_STATE_NONE;
                    this.a.postInvalidate();
                    this.a.broadcastEvent();
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(@NotNull Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(@NotNull Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }
        };
        init(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void broadcastEvent() {
        OnCheckedChangeListener onCheckedChangeListener = this.onCheckedChangeListener;
        if (onCheckedChangeListener != null) {
            this.isEventBroadcast = true;
            if (onCheckedChangeListener != null) {
                onCheckedChangeListener.onCheckedChanged(this, isChecked());
            }
        }
        this.isEventBroadcast = false;
    }

    private final void drawArc(Canvas canvas, float left, float top2, float right, float bottom, float startAngle, float sweepAngle, Paint paint) {
        Intrinsics.checkNotNull(paint);
        canvas.drawArc(left, top2, right, bottom, startAngle, sweepAngle, true, paint);
    }

    private final void drawButton(Canvas canvas, float x, float y) {
        Paint paint = this.buttonPaint;
        if (paint != null) {
            canvas.drawCircle(x, y, this.buttonRadius, paint);
        }
        Paint paint2 = this.paint;
        if (paint2 != null) {
            paint2.setStyle(Paint.Style.STROKE);
        }
        Paint paint3 = this.paint;
        if (paint3 != null) {
            paint3.setStrokeWidth(1.0f);
        }
        Paint paint4 = this.paint;
        if (paint4 != null) {
            paint4.setColor(-2236963);
        }
        Paint paint5 = this.paint;
        if (paint5 != null) {
            canvas.drawCircle(x, y, this.buttonRadius, paint5);
        }
    }

    public static /* synthetic */ void drawCheckedIndicator$default(SwitchButton switchButton, Canvas canvas, int i, float f, float f2, float f3, float f4, float f5, Paint paint, int i2, Object obj) {
        int checkedLineColor;
        if ((i2 & 2) != 0) {
            ViewState viewState = switchButton.viewState;
            checkedLineColor = viewState != null ? viewState.getCheckedLineColor() : 0;
        } else {
            checkedLineColor = i;
        }
        switchButton.drawCheckedIndicator(canvas, checkedLineColor, (i2 & 4) != 0 ? switchButton.checkLineWidth : f, (i2 & 8) != 0 ? (switchButton.left + switchButton.viewRadius) - switchButton.checkedLineOffsetX : f2, (i2 & 16) != 0 ? switchButton.centerY - switchButton.checkLineLength : f3, (i2 & 32) != 0 ? (switchButton.left + switchButton.viewRadius) - switchButton.checkedLineOffsetY : f4, (i2 & 64) != 0 ? switchButton.centerY + switchButton.checkLineLength : f5, (i2 & 128) != 0 ? switchButton.paint : paint);
    }

    private final void drawRoundRect(Canvas canvas, float left, float top2, float right, float bottom, float backgroundRadius, Paint paint) {
        Intrinsics.checkNotNull(paint);
        canvas.drawRoundRect(left, top2, right, bottom, backgroundRadius, backgroundRadius, paint);
    }

    private final void drawUncheckIndicator(Canvas canvas) {
        drawUncheckIndicator(canvas, this.uncheckCircleColor, this.uncheckCircleWidth, this.right - this.uncheckCircleOffsetX, this.centerY, this.uncheckCircleRadius, this.paint);
    }

    private final void init(Context context, AttributeSet attrs) {
        TypedArray typedArrayObtainStyledAttributes = attrs != null ? context.obtainStyledAttributes(attrs, R.styleable.SwitchButton) : null;
        Companion companion = INSTANCE;
        this.shadowEffect = companion.optBoolean(typedArrayObtainStyledAttributes, R.styleable.SwitchButton_sb_shadow_effect, true);
        this.uncheckCircleColor = companion.optColor(typedArrayObtainStyledAttributes, R.styleable.SwitchButton_sb_uncheckcircle_color, -5592406);
        this.uncheckCircleWidth = companion.optPixelSize(typedArrayObtainStyledAttributes, R.styleable.SwitchButton_sb_uncheckcircle_width, companion.dp2pxInt(1.5f));
        this.uncheckCircleOffsetX = companion.dp2px(10.0f);
        this.uncheckCircleRadius = companion.optPixelSize(typedArrayObtainStyledAttributes, R.styleable.SwitchButton_sb_uncheckcircle_radius, companion.dp2px(4.0f));
        this.checkedLineOffsetX = companion.dp2px(4.0f);
        this.checkedLineOffsetY = companion.dp2px(4.0f);
        this.shadowRadius = companion.optPixelSize(typedArrayObtainStyledAttributes, R.styleable.SwitchButton_sb_shadow_radius, companion.dp2pxInt(2.5f));
        this.shadowOffset = companion.optPixelSize(typedArrayObtainStyledAttributes, R.styleable.SwitchButton_sb_shadow_offset, companion.dp2pxInt(1.5f));
        this.shadowColor = companion.optColor(typedArrayObtainStyledAttributes, R.styleable.SwitchButton_sb_shadow_color, 855638016);
        this.uncheckColor = companion.optColor(typedArrayObtainStyledAttributes, R.styleable.SwitchButton_sb_uncheck_color, -2236963);
        this.checkedColor = companion.optColor(typedArrayObtainStyledAttributes, R.styleable.SwitchButton_sb_checked_color, -11414681);
        this.borderWidth = companion.optPixelSize(typedArrayObtainStyledAttributes, R.styleable.SwitchButton_sb_border_width, companion.dp2pxInt(1.0f));
        this.checkLineColor = companion.optColor(typedArrayObtainStyledAttributes, R.styleable.SwitchButton_sb_checkline_color, -1);
        this.checkLineWidth = companion.optPixelSize(typedArrayObtainStyledAttributes, R.styleable.SwitchButton_sb_checkline_width, companion.dp2pxInt(1.0f));
        this.checkLineLength = companion.dp2px(6.0f);
        int iOptColor = companion.optColor(typedArrayObtainStyledAttributes, R.styleable.SwitchButton_sb_button_color, -1);
        this.uncheckButtonColor = companion.optColor(typedArrayObtainStyledAttributes, R.styleable.SwitchButton_sb_uncheckbutton_color, iOptColor);
        this.checkedButtonColor = companion.optColor(typedArrayObtainStyledAttributes, R.styleable.SwitchButton_sb_checkedbutton_color, iOptColor);
        int iOptInt = companion.optInt(typedArrayObtainStyledAttributes, R.styleable.SwitchButton_sb_effect_duration, 300);
        this.isChecked = companion.optBoolean(typedArrayObtainStyledAttributes, R.styleable.SwitchButton_sb_checked, false);
        this.showIndicator = companion.optBoolean(typedArrayObtainStyledAttributes, R.styleable.SwitchButton_sb_show_indicator, true);
        this.background = companion.optColor(typedArrayObtainStyledAttributes, R.styleable.SwitchButton_sb_background, -1);
        this.enableEffect = companion.optBoolean(typedArrayObtainStyledAttributes, R.styleable.SwitchButton_sb_enable_effect, true);
        if (typedArrayObtainStyledAttributes != null) {
            typedArrayObtainStyledAttributes.recycle();
        }
        this.paint = new Paint(1);
        Paint paint = new Paint(1);
        this.buttonPaint = paint;
        Intrinsics.checkNotNull(paint);
        paint.setColor(iOptColor);
        if (this.shadowEffect) {
            Paint paint2 = this.buttonPaint;
            Intrinsics.checkNotNull(paint2);
            paint2.setShadowLayer(this.shadowRadius, 0.0f, this.shadowOffset, this.shadowColor);
        }
        this.viewState = new ViewState();
        this.beforeState = new ViewState();
        this.afterState = new ViewState();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.valueAnimator = valueAnimatorOfFloat;
        if (valueAnimatorOfFloat != null) {
            valueAnimatorOfFloat.setDuration(iOptInt);
        }
        ValueAnimator valueAnimator = this.valueAnimator;
        if (valueAnimator != null) {
            valueAnimator.setRepeatCount(0);
        }
        ValueAnimator valueAnimator2 = this.valueAnimator;
        if (valueAnimator2 != null) {
            valueAnimator2.addUpdateListener(this.animatorUpdateListener);
        }
        ValueAnimator valueAnimator3 = this.valueAnimator;
        if (valueAnimator3 != null) {
            valueAnimator3.addListener(this.animatorListener);
        }
        super.setClickable(true);
        setPadding(0, 0, 0, 0);
        setLayerType(1, null);
    }

    private final boolean isDragState() {
        return this.animateState == this.ANIMATE_STATE_DRAGING;
    }

    private final boolean isInAnimating() {
        return this.animateState != this.ANIMATE_STATE_NONE;
    }

    private final boolean isPendingDragState() {
        int i = this.animateState;
        return i == this.ANIMATE_STATE_PENDING_DRAG || i == this.ANIMATE_STATE_PENDING_RESET;
    }

    private final void pendingCancelDragState() {
        ViewState viewState;
        ValueAnimator valueAnimator;
        if (isDragState() || isPendingDragState()) {
            ValueAnimator valueAnimator2 = this.valueAnimator;
            if (valueAnimator2 != null && valueAnimator2.isRunning() && (valueAnimator = this.valueAnimator) != null) {
                valueAnimator.cancel();
            }
            this.animateState = this.ANIMATE_STATE_PENDING_RESET;
            ViewState viewState2 = this.viewState;
            if (viewState2 != null && (viewState = this.beforeState) != null) {
                viewState.copy(viewState2);
            }
            if (isChecked()) {
                setCheckedViewState(this.afterState);
            } else {
                setUncheckViewState(this.afterState);
            }
            ValueAnimator valueAnimator3 = this.valueAnimator;
            if (valueAnimator3 != null) {
                valueAnimator3.start();
            }
        }
    }

    private final void pendingDragState() {
        ViewState viewState;
        ViewState viewState2;
        if (!isInAnimating() && this.isTouchingDown) {
            ValueAnimator valueAnimator = this.valueAnimator;
            Intrinsics.checkNotNull(valueAnimator);
            if (valueAnimator.isRunning()) {
                ValueAnimator valueAnimator2 = this.valueAnimator;
                Intrinsics.checkNotNull(valueAnimator2);
                valueAnimator2.cancel();
            }
            this.animateState = this.ANIMATE_STATE_PENDING_DRAG;
            ViewState viewState3 = this.viewState;
            if (viewState3 != null && (viewState2 = this.beforeState) != null) {
                viewState2.copy(viewState3);
            }
            ViewState viewState4 = this.viewState;
            if (viewState4 != null && (viewState = this.afterState) != null) {
                viewState.copy(viewState4);
            }
            if (isChecked()) {
                ViewState viewState5 = this.afterState;
                if (viewState5 != null) {
                    viewState5.setCheckStateColor(this.checkedColor);
                }
                ViewState viewState6 = this.afterState;
                if (viewState6 != null) {
                    viewState6.setButtonX(this.buttonMaxX);
                }
                ViewState viewState7 = this.afterState;
                if (viewState7 != null) {
                    viewState7.setCheckedLineColor(this.checkedColor);
                }
            } else {
                ViewState viewState8 = this.afterState;
                if (viewState8 != null) {
                    viewState8.setCheckStateColor(this.uncheckColor);
                }
                ViewState viewState9 = this.afterState;
                if (viewState9 != null) {
                    viewState9.setButtonX(this.buttonMinX);
                }
                ViewState viewState10 = this.afterState;
                if (viewState10 != null) {
                    viewState10.setRadius(this.viewRadius);
                }
            }
            ValueAnimator valueAnimator3 = this.valueAnimator;
            if (valueAnimator3 != null) {
                valueAnimator3.start();
            }
        }
    }

    private final void pendingSettleState() {
        ViewState viewState;
        ValueAnimator valueAnimator;
        ValueAnimator valueAnimator2 = this.valueAnimator;
        if (valueAnimator2 != null && valueAnimator2.isRunning() && (valueAnimator = this.valueAnimator) != null) {
            valueAnimator.cancel();
        }
        this.animateState = this.ANIMATE_STATE_PENDING_SETTLE;
        ViewState viewState2 = this.viewState;
        if (viewState2 != null && (viewState = this.beforeState) != null) {
            viewState.copy(viewState2);
        }
        if (isChecked()) {
            setCheckedViewState(this.afterState);
        } else {
            setUncheckViewState(this.afterState);
        }
        ValueAnimator valueAnimator3 = this.valueAnimator;
        if (valueAnimator3 != null) {
            valueAnimator3.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void postPendingDrag$lambda$10(SwitchButton this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.isInAnimating()) {
            return;
        }
        this$0.pendingDragState();
    }

    private final void setCheckedViewState(ViewState viewState) {
        if (viewState != null) {
            viewState.setRadius(this.viewRadius);
        }
        if (viewState != null) {
            viewState.setCheckStateColor(this.checkedColor);
        }
        if (viewState != null) {
            viewState.setCheckedLineColor(this.checkLineColor);
        }
        if (viewState != null) {
            viewState.setButtonX(this.buttonMaxX);
        }
        Paint paint = this.buttonPaint;
        if (paint == null) {
            return;
        }
        paint.setColor(this.checkedButtonColor);
    }

    private final void setUncheckViewState(ViewState viewState) {
        if (viewState != null) {
            viewState.setRadius(0.0f);
        }
        if (viewState != null) {
            viewState.setCheckStateColor(this.uncheckColor);
        }
        if (viewState != null) {
            viewState.setCheckedLineColor(0);
        }
        if (viewState != null) {
            viewState.setButtonX(this.buttonMinX);
        }
        Paint paint = this.buttonPaint;
        if (paint == null) {
            return;
        }
        paint.setColor(this.uncheckButtonColor);
    }

    public final void drawCheckedIndicator(@NotNull Canvas canvas, int color, float lineWidth, float sx, float sy, float ex, float ey, @Nullable Paint paint) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (paint != null) {
            paint.setStyle(Paint.Style.STROKE);
        }
        if (paint != null) {
            paint.setColor(color);
        }
        if (paint != null) {
            paint.setStrokeWidth(lineWidth);
        }
        if (paint != null) {
            canvas.drawLine(sx, sy, ex, ey, paint);
        }
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.isChecked;
    }

    @Override // android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        Paint paint = this.paint;
        if (paint != null) {
            paint.setStrokeWidth(this.borderWidth);
        }
        Paint paint2 = this.paint;
        if (paint2 != null) {
            paint2.setStyle(Paint.Style.FILL);
        }
        Paint paint3 = this.paint;
        if (paint3 != null) {
            paint3.setColor(this.background);
        }
        drawRoundRect(canvas, this.left, this.top, this.right, this.bottom, this.viewRadius, this.paint);
        Paint paint4 = this.paint;
        if (paint4 != null) {
            paint4.setStyle(Paint.Style.STROKE);
        }
        Paint paint5 = this.paint;
        if (paint5 != null) {
            paint5.setColor(this.uncheckColor);
        }
        drawRoundRect(canvas, this.left, this.top, this.right, this.bottom, this.viewRadius, this.paint);
        if (this.showIndicator) {
            drawUncheckIndicator(canvas);
        }
        ViewState viewState = this.viewState;
        Intrinsics.checkNotNull(viewState);
        float radius = viewState.getRadius() * 0.5f;
        Paint paint6 = this.paint;
        if (paint6 != null) {
            paint6.setStyle(Paint.Style.STROKE);
        }
        Paint paint7 = this.paint;
        if (paint7 != null) {
            ViewState viewState2 = this.viewState;
            paint7.setColor(viewState2 != null ? viewState2.getCheckStateColor() : 0);
        }
        Paint paint8 = this.paint;
        if (paint8 != null) {
            paint8.setStrokeWidth(this.borderWidth + (2.0f * radius));
        }
        drawRoundRect(canvas, this.left + radius, this.top + radius, this.right - radius, this.bottom - radius, this.viewRadius, this.paint);
        Paint paint9 = this.paint;
        if (paint9 != null) {
            paint9.setStyle(Paint.Style.FILL);
        }
        Paint paint10 = this.paint;
        if (paint10 != null) {
            paint10.setStrokeWidth(1.0f);
        }
        float f = this.left;
        float f2 = this.top;
        float f3 = 2;
        float f4 = this.viewRadius;
        drawArc(canvas, f, f2, f + (f3 * f4), f2 + (f4 * f3), 90.0f, 180.0f, this.paint);
        Paint paint11 = this.paint;
        if (paint11 != null) {
            float f5 = this.viewRadius + this.left;
            float f6 = this.top;
            ViewState viewState3 = this.viewState;
            canvas.drawRect(f5, f6, viewState3 != null ? viewState3.getButtonX() : 0.0f, this.top + (f3 * this.viewRadius), paint11);
        }
        if (this.showIndicator) {
            drawCheckedIndicator$default(this, canvas, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, 254, null);
        }
        ViewState viewState4 = this.viewState;
        if (viewState4 != null) {
            drawButton(canvas, viewState4.getButtonX(), this.centerY);
        }
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpecParam, int heightMeasureSpecParam) {
        int mode = View.MeasureSpec.getMode(widthMeasureSpecParam);
        int mode2 = View.MeasureSpec.getMode(heightMeasureSpecParam);
        if (mode == Integer.MIN_VALUE || mode == 0) {
            widthMeasureSpecParam = View.MeasureSpec.makeMeasureSpec(j0, 1073741824);
        }
        if (mode2 == Integer.MIN_VALUE || mode2 == 0) {
            heightMeasureSpecParam = View.MeasureSpec.makeMeasureSpec(k0, 1073741824);
        }
        super.onMeasure(widthMeasureSpecParam, heightMeasureSpecParam);
    }

    @Override // android.view.View
    public void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        float fMax = Math.max(this.shadowRadius + this.shadowOffset, this.borderWidth);
        float f = h - fMax;
        float f2 = f - fMax;
        this.height = f2;
        float f3 = w - fMax;
        this.width = f3 - fMax;
        float f4 = f2 * 0.5f;
        this.viewRadius = f4;
        this.buttonRadius = f4 - this.borderWidth;
        this.left = fMax;
        this.top = fMax;
        this.right = f3;
        this.bottom = f;
        this.centerX = (fMax + f3) * 0.5f;
        this.centerY = (f + fMax) * 0.5f;
        this.buttonMinX = fMax + f4;
        this.buttonMaxX = f3 - f4;
        if (isChecked()) {
            setCheckedViewState(this.viewState);
        } else {
            setUncheckViewState(this.viewState);
        }
        this.isUiInited = true;
        postInvalidate();
    }

    @Override // android.view.View
    public boolean onTouchEvent(@NotNull MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!isEnabled()) {
            return false;
        }
        int actionMasked = event.getActionMasked();
        if (actionMasked == 0) {
            this.isTouchingDown = true;
            this.touchDownTime = System.currentTimeMillis();
            removeCallbacks(this.postPendingDrag);
            postDelayed(this.postPendingDrag, 100L);
        } else if (actionMasked == 1) {
            this.isTouchingDown = false;
            removeCallbacks(this.postPendingDrag);
            if (System.currentTimeMillis() - this.touchDownTime <= 300) {
                toggle();
            } else if (isDragState()) {
                boolean z = Math.max(0.0f, Math.min(1.0f, event.getX() / ((float) getWidth()))) > 0.5f;
                if (z == isChecked()) {
                    pendingCancelDragState();
                } else {
                    this.isChecked = z;
                    pendingSettleState();
                }
            } else if (isPendingDragState()) {
                pendingCancelDragState();
            }
        } else if (actionMasked == 2) {
            float x = event.getX();
            if (isPendingDragState()) {
                float fMax = Math.max(0.0f, Math.min(1.0f, x / getWidth()));
                ViewState viewState = this.viewState;
                if (viewState != null) {
                    float f = this.buttonMinX;
                    viewState.setButtonX(f + ((this.buttonMaxX - f) * fMax));
                }
            } else if (isDragState()) {
                float fMax2 = Math.max(0.0f, Math.min(1.0f, x / getWidth()));
                ViewState viewState2 = this.viewState;
                if (viewState2 != null) {
                    float f2 = this.buttonMinX;
                    viewState2.setButtonX(f2 + ((this.buttonMaxX - f2) * fMax2));
                }
                ViewState viewState3 = this.viewState;
                if (viewState3 != null) {
                    Object objEvaluate = this.argbEvaluator.evaluate(fMax2, Integer.valueOf(this.uncheckColor), Integer.valueOf(this.checkedColor));
                    Intrinsics.checkNotNull(objEvaluate, "null cannot be cast to non-null type kotlin.Int");
                    viewState3.setCheckStateColor(((Integer) objEvaluate).intValue());
                }
                postInvalidate();
            }
        } else if (actionMasked == 3) {
            this.isTouchingDown = false;
            removeCallbacks(this.postPendingDrag);
            if (isPendingDragState() || isDragState()) {
                pendingCancelDragState();
            }
        }
        return true;
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean checked) {
        if (checked == isChecked()) {
            postInvalidate();
        } else {
            toggle(this.enableEffect, false);
        }
    }

    public final void setEnableEffect(boolean enable) {
        this.enableEffect = enable;
    }

    public final void setOnCheckedChangeListener(@Nullable OnCheckedChangeListener l) {
        this.onCheckedChangeListener = l;
    }

    @Override // android.view.View
    public void setOnClickListener(@Nullable View.OnClickListener l) {
    }

    @Override // android.view.View
    public void setOnLongClickListener(@Nullable View.OnLongClickListener l) {
    }

    @Override // android.view.View
    public void setPadding(int left, int top2, int right, int bottom) {
        super.setPadding(0, 0, 0, 0);
    }

    public final void setShadowEffect(boolean shadowEffect) {
        if (this.shadowEffect == shadowEffect) {
            return;
        }
        this.shadowEffect = shadowEffect;
        if (shadowEffect) {
            Paint paint = this.buttonPaint;
            Intrinsics.checkNotNull(paint);
            paint.setShadowLayer(this.shadowRadius, 0.0f, this.shadowOffset, this.shadowColor);
        } else {
            Paint paint2 = this.buttonPaint;
            Intrinsics.checkNotNull(paint2);
            paint2.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        }
    }

    @Override // android.widget.Checkable
    public void toggle() {
        toggle(true);
    }

    public final void toggle(boolean animate) {
        toggle(animate, true);
    }

    private final void toggle(boolean animate, boolean broadcast) {
        ViewState viewState;
        if (isEnabled()) {
            if (!this.isEventBroadcast) {
                if (!this.isUiInited) {
                    this.isChecked = !this.isChecked;
                    if (broadcast) {
                        broadcastEvent();
                        return;
                    }
                    return;
                }
                ValueAnimator valueAnimator = this.valueAnimator;
                Intrinsics.checkNotNull(valueAnimator);
                if (valueAnimator.isRunning()) {
                    ValueAnimator valueAnimator2 = this.valueAnimator;
                    Intrinsics.checkNotNull(valueAnimator2);
                    valueAnimator2.cancel();
                }
                if (this.enableEffect && animate) {
                    this.animateState = this.ANIMATE_STATE_SWITCH;
                    ViewState viewState2 = this.viewState;
                    if (viewState2 != null && (viewState = this.beforeState) != null) {
                        viewState.copy(viewState2);
                    }
                    if (isChecked()) {
                        setUncheckViewState(this.afterState);
                    } else {
                        setCheckedViewState(this.afterState);
                    }
                    ValueAnimator valueAnimator3 = this.valueAnimator;
                    Intrinsics.checkNotNull(valueAnimator3);
                    valueAnimator3.start();
                    return;
                }
                this.isChecked = !this.isChecked;
                if (isChecked()) {
                    setCheckedViewState(this.viewState);
                } else {
                    setUncheckViewState(this.viewState);
                }
                postInvalidate();
                if (broadcast) {
                    broadcastEvent();
                    return;
                }
                return;
            }
            throw new RuntimeException("should NOT switch the state in method: [onCheckedChanged]!");
        }
    }

    public final void drawUncheckIndicator(@NotNull Canvas canvas, int color, float lineWidth, float centerX, float centerY, float radius, @Nullable Paint paint) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (paint != null) {
            paint.setStyle(Paint.Style.STROKE);
        }
        if (paint != null) {
            paint.setColor(color);
        }
        if (paint != null) {
            paint.setStrokeWidth(lineWidth);
        }
        if (paint != null) {
            canvas.drawCircle(centerX, centerY, radius, paint);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwitchButton(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.ANIMATE_STATE_PENDING_DRAG = 1;
        this.ANIMATE_STATE_DRAGING = 2;
        this.ANIMATE_STATE_PENDING_RESET = 3;
        this.ANIMATE_STATE_PENDING_SETTLE = 4;
        this.ANIMATE_STATE_SWITCH = 5;
        this.rect = new RectF();
        this.animateState = this.ANIMATE_STATE_NONE;
        this.argbEvaluator = new ArgbEvaluator();
        this.postPendingDrag = new Runnable() { // from class: com.realsil.sdk.bbpro.h8.a
            @Override // java.lang.Runnable
            public final void run() {
                SwitchButton.postPendingDrag$lambda$10(this.a);
            }
        };
        this.animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: com.qcwireless.smart.ui.newy.multiimage.SwitchButton$animatorUpdateListener$1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(@NotNull ValueAnimator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                Object animatedValue = animation.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                float fFloatValue = ((Float) animatedValue).floatValue();
                int i = this.a.animateState;
                if (i == this.a.ANIMATE_STATE_PENDING_SETTLE) {
                    SwitchButton switchButton = this.a;
                    SwitchButton.ViewState viewState = switchButton.viewState;
                    Intrinsics.checkNotNull(viewState);
                    ArgbEvaluator argbEvaluator = switchButton.argbEvaluator;
                    SwitchButton.ViewState viewState2 = switchButton.beforeState;
                    Intrinsics.checkNotNull(viewState2);
                    Integer numValueOf = Integer.valueOf(viewState2.getCheckedLineColor());
                    SwitchButton.ViewState viewState3 = switchButton.afterState;
                    Intrinsics.checkNotNull(viewState3);
                    Object objEvaluate = argbEvaluator.evaluate(fFloatValue, numValueOf, Integer.valueOf(viewState3.getCheckedLineColor()));
                    Intrinsics.checkNotNull(objEvaluate, "null cannot be cast to non-null type kotlin.Int");
                    viewState.setCheckedLineColor(((Integer) objEvaluate).intValue());
                    SwitchButton.ViewState viewState4 = switchButton.viewState;
                    Intrinsics.checkNotNull(viewState4);
                    SwitchButton.ViewState viewState5 = switchButton.beforeState;
                    Intrinsics.checkNotNull(viewState5);
                    float radius = viewState5.getRadius();
                    SwitchButton.ViewState viewState6 = switchButton.afterState;
                    Intrinsics.checkNotNull(viewState6);
                    float radius2 = viewState6.getRadius();
                    SwitchButton.ViewState viewState7 = switchButton.beforeState;
                    Intrinsics.checkNotNull(viewState7);
                    viewState4.setRadius(radius + ((radius2 - viewState7.getRadius()) * fFloatValue));
                    if (switchButton.animateState != switchButton.ANIMATE_STATE_PENDING_DRAG) {
                        SwitchButton.ViewState viewState8 = switchButton.viewState;
                        Intrinsics.checkNotNull(viewState8);
                        SwitchButton.ViewState viewState9 = switchButton.beforeState;
                        Intrinsics.checkNotNull(viewState9);
                        float buttonX = viewState9.getButtonX();
                        SwitchButton.ViewState viewState10 = switchButton.afterState;
                        Intrinsics.checkNotNull(viewState10);
                        float buttonX2 = viewState10.getButtonX();
                        SwitchButton.ViewState viewState11 = switchButton.beforeState;
                        Intrinsics.checkNotNull(viewState11);
                        viewState8.setButtonX(buttonX + ((buttonX2 - viewState11.getButtonX()) * fFloatValue));
                    }
                    SwitchButton.ViewState viewState12 = switchButton.viewState;
                    Intrinsics.checkNotNull(viewState12);
                    ArgbEvaluator argbEvaluator2 = switchButton.argbEvaluator;
                    SwitchButton.ViewState viewState13 = switchButton.beforeState;
                    Intrinsics.checkNotNull(viewState13);
                    Integer numValueOf2 = Integer.valueOf(viewState13.getCheckStateColor());
                    SwitchButton.ViewState viewState14 = switchButton.afterState;
                    Intrinsics.checkNotNull(viewState14);
                    Object objEvaluate2 = argbEvaluator2.evaluate(fFloatValue, numValueOf2, Integer.valueOf(viewState14.getCheckStateColor()));
                    Intrinsics.checkNotNull(objEvaluate2, "null cannot be cast to non-null type kotlin.Int");
                    viewState12.setCheckStateColor(((Integer) objEvaluate2).intValue());
                } else if (i == this.a.ANIMATE_STATE_PENDING_RESET) {
                    SwitchButton switchButton2 = this.a;
                    SwitchButton.ViewState viewState15 = switchButton2.viewState;
                    Intrinsics.checkNotNull(viewState15);
                    ArgbEvaluator argbEvaluator3 = switchButton2.argbEvaluator;
                    SwitchButton.ViewState viewState16 = switchButton2.beforeState;
                    Intrinsics.checkNotNull(viewState16);
                    Integer numValueOf3 = Integer.valueOf(viewState16.getCheckedLineColor());
                    SwitchButton.ViewState viewState17 = switchButton2.afterState;
                    Intrinsics.checkNotNull(viewState17);
                    Object objEvaluate3 = argbEvaluator3.evaluate(fFloatValue, numValueOf3, Integer.valueOf(viewState17.getCheckedLineColor()));
                    Intrinsics.checkNotNull(objEvaluate3, "null cannot be cast to non-null type kotlin.Int");
                    viewState15.setCheckedLineColor(((Integer) objEvaluate3).intValue());
                    SwitchButton.ViewState viewState18 = switchButton2.viewState;
                    Intrinsics.checkNotNull(viewState18);
                    SwitchButton.ViewState viewState19 = switchButton2.beforeState;
                    Intrinsics.checkNotNull(viewState19);
                    float radius3 = viewState19.getRadius();
                    SwitchButton.ViewState viewState20 = switchButton2.afterState;
                    Intrinsics.checkNotNull(viewState20);
                    float radius4 = viewState20.getRadius();
                    SwitchButton.ViewState viewState21 = switchButton2.beforeState;
                    Intrinsics.checkNotNull(viewState21);
                    viewState18.setRadius(radius3 + ((radius4 - viewState21.getRadius()) * fFloatValue));
                    if (switchButton2.animateState != switchButton2.ANIMATE_STATE_PENDING_DRAG) {
                        SwitchButton.ViewState viewState22 = switchButton2.viewState;
                        Intrinsics.checkNotNull(viewState22);
                        SwitchButton.ViewState viewState23 = switchButton2.beforeState;
                        Intrinsics.checkNotNull(viewState23);
                        float buttonX3 = viewState23.getButtonX();
                        SwitchButton.ViewState viewState24 = switchButton2.afterState;
                        Intrinsics.checkNotNull(viewState24);
                        float buttonX4 = viewState24.getButtonX();
                        SwitchButton.ViewState viewState25 = switchButton2.beforeState;
                        Intrinsics.checkNotNull(viewState25);
                        viewState22.setButtonX(buttonX3 + ((buttonX4 - viewState25.getButtonX()) * fFloatValue));
                    }
                    SwitchButton.ViewState viewState26 = switchButton2.viewState;
                    Intrinsics.checkNotNull(viewState26);
                    ArgbEvaluator argbEvaluator4 = switchButton2.argbEvaluator;
                    SwitchButton.ViewState viewState27 = switchButton2.beforeState;
                    Intrinsics.checkNotNull(viewState27);
                    Integer numValueOf4 = Integer.valueOf(viewState27.getCheckStateColor());
                    SwitchButton.ViewState viewState28 = switchButton2.afterState;
                    Intrinsics.checkNotNull(viewState28);
                    Object objEvaluate4 = argbEvaluator4.evaluate(fFloatValue, numValueOf4, Integer.valueOf(viewState28.getCheckStateColor()));
                    Intrinsics.checkNotNull(objEvaluate4, "null cannot be cast to non-null type kotlin.Int");
                    viewState26.setCheckStateColor(((Integer) objEvaluate4).intValue());
                } else if (i == this.a.ANIMATE_STATE_PENDING_DRAG) {
                    SwitchButton.ViewState viewState29 = this.a.viewState;
                    Intrinsics.checkNotNull(viewState29);
                    ArgbEvaluator argbEvaluator5 = this.a.argbEvaluator;
                    SwitchButton.ViewState viewState30 = this.a.beforeState;
                    Intrinsics.checkNotNull(viewState30);
                    Integer numValueOf5 = Integer.valueOf(viewState30.getCheckedLineColor());
                    SwitchButton.ViewState viewState31 = this.a.afterState;
                    Intrinsics.checkNotNull(viewState31);
                    Object objEvaluate5 = argbEvaluator5.evaluate(fFloatValue, numValueOf5, Integer.valueOf(viewState31.getCheckedLineColor()));
                    Intrinsics.checkNotNull(objEvaluate5, "null cannot be cast to non-null type kotlin.Int");
                    viewState29.setCheckedLineColor(((Integer) objEvaluate5).intValue());
                    SwitchButton.ViewState viewState32 = this.a.viewState;
                    Intrinsics.checkNotNull(viewState32);
                    SwitchButton.ViewState viewState33 = this.a.beforeState;
                    Intrinsics.checkNotNull(viewState33);
                    float radius5 = viewState33.getRadius();
                    SwitchButton.ViewState viewState34 = this.a.afterState;
                    Intrinsics.checkNotNull(viewState34);
                    float radius6 = viewState34.getRadius();
                    SwitchButton.ViewState viewState35 = this.a.beforeState;
                    Intrinsics.checkNotNull(viewState35);
                    viewState32.setRadius(radius5 + ((radius6 - viewState35.getRadius()) * fFloatValue));
                    if (this.a.animateState != this.a.ANIMATE_STATE_PENDING_DRAG) {
                        SwitchButton.ViewState viewState36 = this.a.viewState;
                        Intrinsics.checkNotNull(viewState36);
                        SwitchButton.ViewState viewState37 = this.a.beforeState;
                        Intrinsics.checkNotNull(viewState37);
                        float buttonX5 = viewState37.getButtonX();
                        SwitchButton.ViewState viewState38 = this.a.afterState;
                        Intrinsics.checkNotNull(viewState38);
                        float buttonX6 = viewState38.getButtonX();
                        SwitchButton.ViewState viewState39 = this.a.beforeState;
                        Intrinsics.checkNotNull(viewState39);
                        viewState36.setButtonX(buttonX5 + ((buttonX6 - viewState39.getButtonX()) * fFloatValue));
                    }
                    SwitchButton.ViewState viewState40 = this.a.viewState;
                    Intrinsics.checkNotNull(viewState40);
                    ArgbEvaluator argbEvaluator6 = this.a.argbEvaluator;
                    SwitchButton.ViewState viewState41 = this.a.beforeState;
                    Intrinsics.checkNotNull(viewState41);
                    Integer numValueOf6 = Integer.valueOf(viewState41.getCheckStateColor());
                    SwitchButton.ViewState viewState42 = this.a.afterState;
                    Intrinsics.checkNotNull(viewState42);
                    Object objEvaluate6 = argbEvaluator6.evaluate(fFloatValue, numValueOf6, Integer.valueOf(viewState42.getCheckStateColor()));
                    Intrinsics.checkNotNull(objEvaluate6, "null cannot be cast to non-null type kotlin.Int");
                    viewState40.setCheckStateColor(((Integer) objEvaluate6).intValue());
                } else if (i == this.a.ANIMATE_STATE_SWITCH) {
                    SwitchButton.ViewState viewState43 = this.a.viewState;
                    if (viewState43 != null) {
                        SwitchButton.ViewState viewState44 = this.a.beforeState;
                        Intrinsics.checkNotNull(viewState44);
                        float buttonX7 = viewState44.getButtonX();
                        SwitchButton.ViewState viewState45 = this.a.afterState;
                        Intrinsics.checkNotNull(viewState45);
                        float buttonX8 = viewState45.getButtonX();
                        SwitchButton.ViewState viewState46 = this.a.beforeState;
                        Intrinsics.checkNotNull(viewState46);
                        viewState43.setButtonX(buttonX7 + ((buttonX8 - viewState46.getButtonX()) * fFloatValue));
                    }
                    SwitchButton.ViewState viewState47 = this.a.viewState;
                    Intrinsics.checkNotNull(viewState47);
                    float buttonX9 = (viewState47.getButtonX() - this.a.buttonMinX) / (this.a.buttonMaxX - this.a.buttonMinX);
                    SwitchButton.ViewState viewState48 = this.a.viewState;
                    if (viewState48 != null) {
                        Object objEvaluate7 = this.a.argbEvaluator.evaluate(buttonX9, Integer.valueOf(this.a.uncheckColor), Integer.valueOf(this.a.checkedColor));
                        Intrinsics.checkNotNull(objEvaluate7, "null cannot be cast to non-null type kotlin.Int");
                        viewState48.setCheckStateColor(((Integer) objEvaluate7).intValue());
                    }
                    SwitchButton.ViewState viewState49 = this.a.viewState;
                    if (viewState49 != null) {
                        viewState49.setRadius(this.a.viewRadius * buttonX9);
                    }
                    SwitchButton.ViewState viewState50 = this.a.viewState;
                    if (viewState50 != null) {
                        Object objEvaluate8 = this.a.argbEvaluator.evaluate(buttonX9, 0, Integer.valueOf(this.a.checkLineColor));
                        Intrinsics.checkNotNull(objEvaluate8, "null cannot be cast to non-null type kotlin.Int");
                        viewState50.setCheckedLineColor(((Integer) objEvaluate8).intValue());
                    }
                } else if (i != this.a.ANIMATE_STATE_DRAGING) {
                    int unused = this.a.ANIMATE_STATE_NONE;
                }
                this.a.postInvalidate();
            }
        };
        this.animatorListener = new Animator.AnimatorListener() { // from class: com.qcwireless.smart.ui.newy.multiimage.SwitchButton$animatorListener$1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(@NotNull Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(@NotNull Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                int i = this.a.animateState;
                if (i != this.a.ANIMATE_STATE_DRAGING) {
                    if (i == this.a.ANIMATE_STATE_PENDING_DRAG) {
                        SwitchButton switchButton = this.a;
                        switchButton.animateState = switchButton.ANIMATE_STATE_DRAGING;
                        SwitchButton.ViewState viewState = this.a.viewState;
                        if (viewState != null) {
                            viewState.setCheckedLineColor(0);
                        }
                        SwitchButton.ViewState viewState2 = this.a.viewState;
                        if (viewState2 != null) {
                            viewState2.setRadius(this.a.viewRadius);
                        }
                        this.a.postInvalidate();
                        return;
                    }
                    if (i == this.a.ANIMATE_STATE_PENDING_RESET) {
                        SwitchButton switchButton2 = this.a;
                        switchButton2.animateState = switchButton2.ANIMATE_STATE_NONE;
                        this.a.postInvalidate();
                        return;
                    }
                    if (i == this.a.ANIMATE_STATE_PENDING_SETTLE) {
                        SwitchButton switchButton3 = this.a;
                        switchButton3.animateState = switchButton3.ANIMATE_STATE_NONE;
                        this.a.postInvalidate();
                        this.a.broadcastEvent();
                        return;
                    }
                    if (i != this.a.ANIMATE_STATE_SWITCH) {
                        int unused = this.a.ANIMATE_STATE_NONE;
                        return;
                    }
                    this.a.isChecked = !r2.isChecked;
                    SwitchButton switchButton4 = this.a;
                    switchButton4.animateState = switchButton4.ANIMATE_STATE_NONE;
                    this.a.postInvalidate();
                    this.a.broadcastEvent();
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(@NotNull Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(@NotNull Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }
        };
        init(context, attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwitchButton(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.ANIMATE_STATE_PENDING_DRAG = 1;
        this.ANIMATE_STATE_DRAGING = 2;
        this.ANIMATE_STATE_PENDING_RESET = 3;
        this.ANIMATE_STATE_PENDING_SETTLE = 4;
        this.ANIMATE_STATE_SWITCH = 5;
        this.rect = new RectF();
        this.animateState = this.ANIMATE_STATE_NONE;
        this.argbEvaluator = new ArgbEvaluator();
        this.postPendingDrag = new Runnable() { // from class: com.realsil.sdk.bbpro.h8.a
            @Override // java.lang.Runnable
            public final void run() {
                SwitchButton.postPendingDrag$lambda$10(this.a);
            }
        };
        this.animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: com.qcwireless.smart.ui.newy.multiimage.SwitchButton$animatorUpdateListener$1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(@NotNull ValueAnimator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                Object animatedValue = animation.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                float fFloatValue = ((Float) animatedValue).floatValue();
                int i2 = this.a.animateState;
                if (i2 == this.a.ANIMATE_STATE_PENDING_SETTLE) {
                    SwitchButton switchButton = this.a;
                    SwitchButton.ViewState viewState = switchButton.viewState;
                    Intrinsics.checkNotNull(viewState);
                    ArgbEvaluator argbEvaluator = switchButton.argbEvaluator;
                    SwitchButton.ViewState viewState2 = switchButton.beforeState;
                    Intrinsics.checkNotNull(viewState2);
                    Integer numValueOf = Integer.valueOf(viewState2.getCheckedLineColor());
                    SwitchButton.ViewState viewState3 = switchButton.afterState;
                    Intrinsics.checkNotNull(viewState3);
                    Object objEvaluate = argbEvaluator.evaluate(fFloatValue, numValueOf, Integer.valueOf(viewState3.getCheckedLineColor()));
                    Intrinsics.checkNotNull(objEvaluate, "null cannot be cast to non-null type kotlin.Int");
                    viewState.setCheckedLineColor(((Integer) objEvaluate).intValue());
                    SwitchButton.ViewState viewState4 = switchButton.viewState;
                    Intrinsics.checkNotNull(viewState4);
                    SwitchButton.ViewState viewState5 = switchButton.beforeState;
                    Intrinsics.checkNotNull(viewState5);
                    float radius = viewState5.getRadius();
                    SwitchButton.ViewState viewState6 = switchButton.afterState;
                    Intrinsics.checkNotNull(viewState6);
                    float radius2 = viewState6.getRadius();
                    SwitchButton.ViewState viewState7 = switchButton.beforeState;
                    Intrinsics.checkNotNull(viewState7);
                    viewState4.setRadius(radius + ((radius2 - viewState7.getRadius()) * fFloatValue));
                    if (switchButton.animateState != switchButton.ANIMATE_STATE_PENDING_DRAG) {
                        SwitchButton.ViewState viewState8 = switchButton.viewState;
                        Intrinsics.checkNotNull(viewState8);
                        SwitchButton.ViewState viewState9 = switchButton.beforeState;
                        Intrinsics.checkNotNull(viewState9);
                        float buttonX = viewState9.getButtonX();
                        SwitchButton.ViewState viewState10 = switchButton.afterState;
                        Intrinsics.checkNotNull(viewState10);
                        float buttonX2 = viewState10.getButtonX();
                        SwitchButton.ViewState viewState11 = switchButton.beforeState;
                        Intrinsics.checkNotNull(viewState11);
                        viewState8.setButtonX(buttonX + ((buttonX2 - viewState11.getButtonX()) * fFloatValue));
                    }
                    SwitchButton.ViewState viewState12 = switchButton.viewState;
                    Intrinsics.checkNotNull(viewState12);
                    ArgbEvaluator argbEvaluator2 = switchButton.argbEvaluator;
                    SwitchButton.ViewState viewState13 = switchButton.beforeState;
                    Intrinsics.checkNotNull(viewState13);
                    Integer numValueOf2 = Integer.valueOf(viewState13.getCheckStateColor());
                    SwitchButton.ViewState viewState14 = switchButton.afterState;
                    Intrinsics.checkNotNull(viewState14);
                    Object objEvaluate2 = argbEvaluator2.evaluate(fFloatValue, numValueOf2, Integer.valueOf(viewState14.getCheckStateColor()));
                    Intrinsics.checkNotNull(objEvaluate2, "null cannot be cast to non-null type kotlin.Int");
                    viewState12.setCheckStateColor(((Integer) objEvaluate2).intValue());
                } else if (i2 == this.a.ANIMATE_STATE_PENDING_RESET) {
                    SwitchButton switchButton2 = this.a;
                    SwitchButton.ViewState viewState15 = switchButton2.viewState;
                    Intrinsics.checkNotNull(viewState15);
                    ArgbEvaluator argbEvaluator3 = switchButton2.argbEvaluator;
                    SwitchButton.ViewState viewState16 = switchButton2.beforeState;
                    Intrinsics.checkNotNull(viewState16);
                    Integer numValueOf3 = Integer.valueOf(viewState16.getCheckedLineColor());
                    SwitchButton.ViewState viewState17 = switchButton2.afterState;
                    Intrinsics.checkNotNull(viewState17);
                    Object objEvaluate3 = argbEvaluator3.evaluate(fFloatValue, numValueOf3, Integer.valueOf(viewState17.getCheckedLineColor()));
                    Intrinsics.checkNotNull(objEvaluate3, "null cannot be cast to non-null type kotlin.Int");
                    viewState15.setCheckedLineColor(((Integer) objEvaluate3).intValue());
                    SwitchButton.ViewState viewState18 = switchButton2.viewState;
                    Intrinsics.checkNotNull(viewState18);
                    SwitchButton.ViewState viewState19 = switchButton2.beforeState;
                    Intrinsics.checkNotNull(viewState19);
                    float radius3 = viewState19.getRadius();
                    SwitchButton.ViewState viewState20 = switchButton2.afterState;
                    Intrinsics.checkNotNull(viewState20);
                    float radius4 = viewState20.getRadius();
                    SwitchButton.ViewState viewState21 = switchButton2.beforeState;
                    Intrinsics.checkNotNull(viewState21);
                    viewState18.setRadius(radius3 + ((radius4 - viewState21.getRadius()) * fFloatValue));
                    if (switchButton2.animateState != switchButton2.ANIMATE_STATE_PENDING_DRAG) {
                        SwitchButton.ViewState viewState22 = switchButton2.viewState;
                        Intrinsics.checkNotNull(viewState22);
                        SwitchButton.ViewState viewState23 = switchButton2.beforeState;
                        Intrinsics.checkNotNull(viewState23);
                        float buttonX3 = viewState23.getButtonX();
                        SwitchButton.ViewState viewState24 = switchButton2.afterState;
                        Intrinsics.checkNotNull(viewState24);
                        float buttonX4 = viewState24.getButtonX();
                        SwitchButton.ViewState viewState25 = switchButton2.beforeState;
                        Intrinsics.checkNotNull(viewState25);
                        viewState22.setButtonX(buttonX3 + ((buttonX4 - viewState25.getButtonX()) * fFloatValue));
                    }
                    SwitchButton.ViewState viewState26 = switchButton2.viewState;
                    Intrinsics.checkNotNull(viewState26);
                    ArgbEvaluator argbEvaluator4 = switchButton2.argbEvaluator;
                    SwitchButton.ViewState viewState27 = switchButton2.beforeState;
                    Intrinsics.checkNotNull(viewState27);
                    Integer numValueOf4 = Integer.valueOf(viewState27.getCheckStateColor());
                    SwitchButton.ViewState viewState28 = switchButton2.afterState;
                    Intrinsics.checkNotNull(viewState28);
                    Object objEvaluate4 = argbEvaluator4.evaluate(fFloatValue, numValueOf4, Integer.valueOf(viewState28.getCheckStateColor()));
                    Intrinsics.checkNotNull(objEvaluate4, "null cannot be cast to non-null type kotlin.Int");
                    viewState26.setCheckStateColor(((Integer) objEvaluate4).intValue());
                } else if (i2 == this.a.ANIMATE_STATE_PENDING_DRAG) {
                    SwitchButton.ViewState viewState29 = this.a.viewState;
                    Intrinsics.checkNotNull(viewState29);
                    ArgbEvaluator argbEvaluator5 = this.a.argbEvaluator;
                    SwitchButton.ViewState viewState30 = this.a.beforeState;
                    Intrinsics.checkNotNull(viewState30);
                    Integer numValueOf5 = Integer.valueOf(viewState30.getCheckedLineColor());
                    SwitchButton.ViewState viewState31 = this.a.afterState;
                    Intrinsics.checkNotNull(viewState31);
                    Object objEvaluate5 = argbEvaluator5.evaluate(fFloatValue, numValueOf5, Integer.valueOf(viewState31.getCheckedLineColor()));
                    Intrinsics.checkNotNull(objEvaluate5, "null cannot be cast to non-null type kotlin.Int");
                    viewState29.setCheckedLineColor(((Integer) objEvaluate5).intValue());
                    SwitchButton.ViewState viewState32 = this.a.viewState;
                    Intrinsics.checkNotNull(viewState32);
                    SwitchButton.ViewState viewState33 = this.a.beforeState;
                    Intrinsics.checkNotNull(viewState33);
                    float radius5 = viewState33.getRadius();
                    SwitchButton.ViewState viewState34 = this.a.afterState;
                    Intrinsics.checkNotNull(viewState34);
                    float radius6 = viewState34.getRadius();
                    SwitchButton.ViewState viewState35 = this.a.beforeState;
                    Intrinsics.checkNotNull(viewState35);
                    viewState32.setRadius(radius5 + ((radius6 - viewState35.getRadius()) * fFloatValue));
                    if (this.a.animateState != this.a.ANIMATE_STATE_PENDING_DRAG) {
                        SwitchButton.ViewState viewState36 = this.a.viewState;
                        Intrinsics.checkNotNull(viewState36);
                        SwitchButton.ViewState viewState37 = this.a.beforeState;
                        Intrinsics.checkNotNull(viewState37);
                        float buttonX5 = viewState37.getButtonX();
                        SwitchButton.ViewState viewState38 = this.a.afterState;
                        Intrinsics.checkNotNull(viewState38);
                        float buttonX6 = viewState38.getButtonX();
                        SwitchButton.ViewState viewState39 = this.a.beforeState;
                        Intrinsics.checkNotNull(viewState39);
                        viewState36.setButtonX(buttonX5 + ((buttonX6 - viewState39.getButtonX()) * fFloatValue));
                    }
                    SwitchButton.ViewState viewState40 = this.a.viewState;
                    Intrinsics.checkNotNull(viewState40);
                    ArgbEvaluator argbEvaluator6 = this.a.argbEvaluator;
                    SwitchButton.ViewState viewState41 = this.a.beforeState;
                    Intrinsics.checkNotNull(viewState41);
                    Integer numValueOf6 = Integer.valueOf(viewState41.getCheckStateColor());
                    SwitchButton.ViewState viewState42 = this.a.afterState;
                    Intrinsics.checkNotNull(viewState42);
                    Object objEvaluate6 = argbEvaluator6.evaluate(fFloatValue, numValueOf6, Integer.valueOf(viewState42.getCheckStateColor()));
                    Intrinsics.checkNotNull(objEvaluate6, "null cannot be cast to non-null type kotlin.Int");
                    viewState40.setCheckStateColor(((Integer) objEvaluate6).intValue());
                } else if (i2 == this.a.ANIMATE_STATE_SWITCH) {
                    SwitchButton.ViewState viewState43 = this.a.viewState;
                    if (viewState43 != null) {
                        SwitchButton.ViewState viewState44 = this.a.beforeState;
                        Intrinsics.checkNotNull(viewState44);
                        float buttonX7 = viewState44.getButtonX();
                        SwitchButton.ViewState viewState45 = this.a.afterState;
                        Intrinsics.checkNotNull(viewState45);
                        float buttonX8 = viewState45.getButtonX();
                        SwitchButton.ViewState viewState46 = this.a.beforeState;
                        Intrinsics.checkNotNull(viewState46);
                        viewState43.setButtonX(buttonX7 + ((buttonX8 - viewState46.getButtonX()) * fFloatValue));
                    }
                    SwitchButton.ViewState viewState47 = this.a.viewState;
                    Intrinsics.checkNotNull(viewState47);
                    float buttonX9 = (viewState47.getButtonX() - this.a.buttonMinX) / (this.a.buttonMaxX - this.a.buttonMinX);
                    SwitchButton.ViewState viewState48 = this.a.viewState;
                    if (viewState48 != null) {
                        Object objEvaluate7 = this.a.argbEvaluator.evaluate(buttonX9, Integer.valueOf(this.a.uncheckColor), Integer.valueOf(this.a.checkedColor));
                        Intrinsics.checkNotNull(objEvaluate7, "null cannot be cast to non-null type kotlin.Int");
                        viewState48.setCheckStateColor(((Integer) objEvaluate7).intValue());
                    }
                    SwitchButton.ViewState viewState49 = this.a.viewState;
                    if (viewState49 != null) {
                        viewState49.setRadius(this.a.viewRadius * buttonX9);
                    }
                    SwitchButton.ViewState viewState50 = this.a.viewState;
                    if (viewState50 != null) {
                        Object objEvaluate8 = this.a.argbEvaluator.evaluate(buttonX9, 0, Integer.valueOf(this.a.checkLineColor));
                        Intrinsics.checkNotNull(objEvaluate8, "null cannot be cast to non-null type kotlin.Int");
                        viewState50.setCheckedLineColor(((Integer) objEvaluate8).intValue());
                    }
                } else if (i2 != this.a.ANIMATE_STATE_DRAGING) {
                    int unused = this.a.ANIMATE_STATE_NONE;
                }
                this.a.postInvalidate();
            }
        };
        this.animatorListener = new Animator.AnimatorListener() { // from class: com.qcwireless.smart.ui.newy.multiimage.SwitchButton$animatorListener$1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(@NotNull Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(@NotNull Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                int i2 = this.a.animateState;
                if (i2 != this.a.ANIMATE_STATE_DRAGING) {
                    if (i2 == this.a.ANIMATE_STATE_PENDING_DRAG) {
                        SwitchButton switchButton = this.a;
                        switchButton.animateState = switchButton.ANIMATE_STATE_DRAGING;
                        SwitchButton.ViewState viewState = this.a.viewState;
                        if (viewState != null) {
                            viewState.setCheckedLineColor(0);
                        }
                        SwitchButton.ViewState viewState2 = this.a.viewState;
                        if (viewState2 != null) {
                            viewState2.setRadius(this.a.viewRadius);
                        }
                        this.a.postInvalidate();
                        return;
                    }
                    if (i2 == this.a.ANIMATE_STATE_PENDING_RESET) {
                        SwitchButton switchButton2 = this.a;
                        switchButton2.animateState = switchButton2.ANIMATE_STATE_NONE;
                        this.a.postInvalidate();
                        return;
                    }
                    if (i2 == this.a.ANIMATE_STATE_PENDING_SETTLE) {
                        SwitchButton switchButton3 = this.a;
                        switchButton3.animateState = switchButton3.ANIMATE_STATE_NONE;
                        this.a.postInvalidate();
                        this.a.broadcastEvent();
                        return;
                    }
                    if (i2 != this.a.ANIMATE_STATE_SWITCH) {
                        int unused = this.a.ANIMATE_STATE_NONE;
                        return;
                    }
                    this.a.isChecked = !r2.isChecked;
                    SwitchButton switchButton4 = this.a;
                    switchButton4.animateState = switchButton4.ANIMATE_STATE_NONE;
                    this.a.postInvalidate();
                    this.a.broadcastEvent();
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(@NotNull Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(@NotNull Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }
        };
        init(context, attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @TargetApi(21)
    public SwitchButton(@NotNull Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.ANIMATE_STATE_PENDING_DRAG = 1;
        this.ANIMATE_STATE_DRAGING = 2;
        this.ANIMATE_STATE_PENDING_RESET = 3;
        this.ANIMATE_STATE_PENDING_SETTLE = 4;
        this.ANIMATE_STATE_SWITCH = 5;
        this.rect = new RectF();
        this.animateState = this.ANIMATE_STATE_NONE;
        this.argbEvaluator = new ArgbEvaluator();
        this.postPendingDrag = new Runnable() { // from class: com.realsil.sdk.bbpro.h8.a
            @Override // java.lang.Runnable
            public final void run() {
                SwitchButton.postPendingDrag$lambda$10(this.a);
            }
        };
        this.animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: com.qcwireless.smart.ui.newy.multiimage.SwitchButton$animatorUpdateListener$1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(@NotNull ValueAnimator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                Object animatedValue = animation.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                float fFloatValue = ((Float) animatedValue).floatValue();
                int i22 = this.a.animateState;
                if (i22 == this.a.ANIMATE_STATE_PENDING_SETTLE) {
                    SwitchButton switchButton = this.a;
                    SwitchButton.ViewState viewState = switchButton.viewState;
                    Intrinsics.checkNotNull(viewState);
                    ArgbEvaluator argbEvaluator = switchButton.argbEvaluator;
                    SwitchButton.ViewState viewState2 = switchButton.beforeState;
                    Intrinsics.checkNotNull(viewState2);
                    Integer numValueOf = Integer.valueOf(viewState2.getCheckedLineColor());
                    SwitchButton.ViewState viewState3 = switchButton.afterState;
                    Intrinsics.checkNotNull(viewState3);
                    Object objEvaluate = argbEvaluator.evaluate(fFloatValue, numValueOf, Integer.valueOf(viewState3.getCheckedLineColor()));
                    Intrinsics.checkNotNull(objEvaluate, "null cannot be cast to non-null type kotlin.Int");
                    viewState.setCheckedLineColor(((Integer) objEvaluate).intValue());
                    SwitchButton.ViewState viewState4 = switchButton.viewState;
                    Intrinsics.checkNotNull(viewState4);
                    SwitchButton.ViewState viewState5 = switchButton.beforeState;
                    Intrinsics.checkNotNull(viewState5);
                    float radius = viewState5.getRadius();
                    SwitchButton.ViewState viewState6 = switchButton.afterState;
                    Intrinsics.checkNotNull(viewState6);
                    float radius2 = viewState6.getRadius();
                    SwitchButton.ViewState viewState7 = switchButton.beforeState;
                    Intrinsics.checkNotNull(viewState7);
                    viewState4.setRadius(radius + ((radius2 - viewState7.getRadius()) * fFloatValue));
                    if (switchButton.animateState != switchButton.ANIMATE_STATE_PENDING_DRAG) {
                        SwitchButton.ViewState viewState8 = switchButton.viewState;
                        Intrinsics.checkNotNull(viewState8);
                        SwitchButton.ViewState viewState9 = switchButton.beforeState;
                        Intrinsics.checkNotNull(viewState9);
                        float buttonX = viewState9.getButtonX();
                        SwitchButton.ViewState viewState10 = switchButton.afterState;
                        Intrinsics.checkNotNull(viewState10);
                        float buttonX2 = viewState10.getButtonX();
                        SwitchButton.ViewState viewState11 = switchButton.beforeState;
                        Intrinsics.checkNotNull(viewState11);
                        viewState8.setButtonX(buttonX + ((buttonX2 - viewState11.getButtonX()) * fFloatValue));
                    }
                    SwitchButton.ViewState viewState12 = switchButton.viewState;
                    Intrinsics.checkNotNull(viewState12);
                    ArgbEvaluator argbEvaluator2 = switchButton.argbEvaluator;
                    SwitchButton.ViewState viewState13 = switchButton.beforeState;
                    Intrinsics.checkNotNull(viewState13);
                    Integer numValueOf2 = Integer.valueOf(viewState13.getCheckStateColor());
                    SwitchButton.ViewState viewState14 = switchButton.afterState;
                    Intrinsics.checkNotNull(viewState14);
                    Object objEvaluate2 = argbEvaluator2.evaluate(fFloatValue, numValueOf2, Integer.valueOf(viewState14.getCheckStateColor()));
                    Intrinsics.checkNotNull(objEvaluate2, "null cannot be cast to non-null type kotlin.Int");
                    viewState12.setCheckStateColor(((Integer) objEvaluate2).intValue());
                } else if (i22 == this.a.ANIMATE_STATE_PENDING_RESET) {
                    SwitchButton switchButton2 = this.a;
                    SwitchButton.ViewState viewState15 = switchButton2.viewState;
                    Intrinsics.checkNotNull(viewState15);
                    ArgbEvaluator argbEvaluator3 = switchButton2.argbEvaluator;
                    SwitchButton.ViewState viewState16 = switchButton2.beforeState;
                    Intrinsics.checkNotNull(viewState16);
                    Integer numValueOf3 = Integer.valueOf(viewState16.getCheckedLineColor());
                    SwitchButton.ViewState viewState17 = switchButton2.afterState;
                    Intrinsics.checkNotNull(viewState17);
                    Object objEvaluate3 = argbEvaluator3.evaluate(fFloatValue, numValueOf3, Integer.valueOf(viewState17.getCheckedLineColor()));
                    Intrinsics.checkNotNull(objEvaluate3, "null cannot be cast to non-null type kotlin.Int");
                    viewState15.setCheckedLineColor(((Integer) objEvaluate3).intValue());
                    SwitchButton.ViewState viewState18 = switchButton2.viewState;
                    Intrinsics.checkNotNull(viewState18);
                    SwitchButton.ViewState viewState19 = switchButton2.beforeState;
                    Intrinsics.checkNotNull(viewState19);
                    float radius3 = viewState19.getRadius();
                    SwitchButton.ViewState viewState20 = switchButton2.afterState;
                    Intrinsics.checkNotNull(viewState20);
                    float radius4 = viewState20.getRadius();
                    SwitchButton.ViewState viewState21 = switchButton2.beforeState;
                    Intrinsics.checkNotNull(viewState21);
                    viewState18.setRadius(radius3 + ((radius4 - viewState21.getRadius()) * fFloatValue));
                    if (switchButton2.animateState != switchButton2.ANIMATE_STATE_PENDING_DRAG) {
                        SwitchButton.ViewState viewState22 = switchButton2.viewState;
                        Intrinsics.checkNotNull(viewState22);
                        SwitchButton.ViewState viewState23 = switchButton2.beforeState;
                        Intrinsics.checkNotNull(viewState23);
                        float buttonX3 = viewState23.getButtonX();
                        SwitchButton.ViewState viewState24 = switchButton2.afterState;
                        Intrinsics.checkNotNull(viewState24);
                        float buttonX4 = viewState24.getButtonX();
                        SwitchButton.ViewState viewState25 = switchButton2.beforeState;
                        Intrinsics.checkNotNull(viewState25);
                        viewState22.setButtonX(buttonX3 + ((buttonX4 - viewState25.getButtonX()) * fFloatValue));
                    }
                    SwitchButton.ViewState viewState26 = switchButton2.viewState;
                    Intrinsics.checkNotNull(viewState26);
                    ArgbEvaluator argbEvaluator4 = switchButton2.argbEvaluator;
                    SwitchButton.ViewState viewState27 = switchButton2.beforeState;
                    Intrinsics.checkNotNull(viewState27);
                    Integer numValueOf4 = Integer.valueOf(viewState27.getCheckStateColor());
                    SwitchButton.ViewState viewState28 = switchButton2.afterState;
                    Intrinsics.checkNotNull(viewState28);
                    Object objEvaluate4 = argbEvaluator4.evaluate(fFloatValue, numValueOf4, Integer.valueOf(viewState28.getCheckStateColor()));
                    Intrinsics.checkNotNull(objEvaluate4, "null cannot be cast to non-null type kotlin.Int");
                    viewState26.setCheckStateColor(((Integer) objEvaluate4).intValue());
                } else if (i22 == this.a.ANIMATE_STATE_PENDING_DRAG) {
                    SwitchButton.ViewState viewState29 = this.a.viewState;
                    Intrinsics.checkNotNull(viewState29);
                    ArgbEvaluator argbEvaluator5 = this.a.argbEvaluator;
                    SwitchButton.ViewState viewState30 = this.a.beforeState;
                    Intrinsics.checkNotNull(viewState30);
                    Integer numValueOf5 = Integer.valueOf(viewState30.getCheckedLineColor());
                    SwitchButton.ViewState viewState31 = this.a.afterState;
                    Intrinsics.checkNotNull(viewState31);
                    Object objEvaluate5 = argbEvaluator5.evaluate(fFloatValue, numValueOf5, Integer.valueOf(viewState31.getCheckedLineColor()));
                    Intrinsics.checkNotNull(objEvaluate5, "null cannot be cast to non-null type kotlin.Int");
                    viewState29.setCheckedLineColor(((Integer) objEvaluate5).intValue());
                    SwitchButton.ViewState viewState32 = this.a.viewState;
                    Intrinsics.checkNotNull(viewState32);
                    SwitchButton.ViewState viewState33 = this.a.beforeState;
                    Intrinsics.checkNotNull(viewState33);
                    float radius5 = viewState33.getRadius();
                    SwitchButton.ViewState viewState34 = this.a.afterState;
                    Intrinsics.checkNotNull(viewState34);
                    float radius6 = viewState34.getRadius();
                    SwitchButton.ViewState viewState35 = this.a.beforeState;
                    Intrinsics.checkNotNull(viewState35);
                    viewState32.setRadius(radius5 + ((radius6 - viewState35.getRadius()) * fFloatValue));
                    if (this.a.animateState != this.a.ANIMATE_STATE_PENDING_DRAG) {
                        SwitchButton.ViewState viewState36 = this.a.viewState;
                        Intrinsics.checkNotNull(viewState36);
                        SwitchButton.ViewState viewState37 = this.a.beforeState;
                        Intrinsics.checkNotNull(viewState37);
                        float buttonX5 = viewState37.getButtonX();
                        SwitchButton.ViewState viewState38 = this.a.afterState;
                        Intrinsics.checkNotNull(viewState38);
                        float buttonX6 = viewState38.getButtonX();
                        SwitchButton.ViewState viewState39 = this.a.beforeState;
                        Intrinsics.checkNotNull(viewState39);
                        viewState36.setButtonX(buttonX5 + ((buttonX6 - viewState39.getButtonX()) * fFloatValue));
                    }
                    SwitchButton.ViewState viewState40 = this.a.viewState;
                    Intrinsics.checkNotNull(viewState40);
                    ArgbEvaluator argbEvaluator6 = this.a.argbEvaluator;
                    SwitchButton.ViewState viewState41 = this.a.beforeState;
                    Intrinsics.checkNotNull(viewState41);
                    Integer numValueOf6 = Integer.valueOf(viewState41.getCheckStateColor());
                    SwitchButton.ViewState viewState42 = this.a.afterState;
                    Intrinsics.checkNotNull(viewState42);
                    Object objEvaluate6 = argbEvaluator6.evaluate(fFloatValue, numValueOf6, Integer.valueOf(viewState42.getCheckStateColor()));
                    Intrinsics.checkNotNull(objEvaluate6, "null cannot be cast to non-null type kotlin.Int");
                    viewState40.setCheckStateColor(((Integer) objEvaluate6).intValue());
                } else if (i22 == this.a.ANIMATE_STATE_SWITCH) {
                    SwitchButton.ViewState viewState43 = this.a.viewState;
                    if (viewState43 != null) {
                        SwitchButton.ViewState viewState44 = this.a.beforeState;
                        Intrinsics.checkNotNull(viewState44);
                        float buttonX7 = viewState44.getButtonX();
                        SwitchButton.ViewState viewState45 = this.a.afterState;
                        Intrinsics.checkNotNull(viewState45);
                        float buttonX8 = viewState45.getButtonX();
                        SwitchButton.ViewState viewState46 = this.a.beforeState;
                        Intrinsics.checkNotNull(viewState46);
                        viewState43.setButtonX(buttonX7 + ((buttonX8 - viewState46.getButtonX()) * fFloatValue));
                    }
                    SwitchButton.ViewState viewState47 = this.a.viewState;
                    Intrinsics.checkNotNull(viewState47);
                    float buttonX9 = (viewState47.getButtonX() - this.a.buttonMinX) / (this.a.buttonMaxX - this.a.buttonMinX);
                    SwitchButton.ViewState viewState48 = this.a.viewState;
                    if (viewState48 != null) {
                        Object objEvaluate7 = this.a.argbEvaluator.evaluate(buttonX9, Integer.valueOf(this.a.uncheckColor), Integer.valueOf(this.a.checkedColor));
                        Intrinsics.checkNotNull(objEvaluate7, "null cannot be cast to non-null type kotlin.Int");
                        viewState48.setCheckStateColor(((Integer) objEvaluate7).intValue());
                    }
                    SwitchButton.ViewState viewState49 = this.a.viewState;
                    if (viewState49 != null) {
                        viewState49.setRadius(this.a.viewRadius * buttonX9);
                    }
                    SwitchButton.ViewState viewState50 = this.a.viewState;
                    if (viewState50 != null) {
                        Object objEvaluate8 = this.a.argbEvaluator.evaluate(buttonX9, 0, Integer.valueOf(this.a.checkLineColor));
                        Intrinsics.checkNotNull(objEvaluate8, "null cannot be cast to non-null type kotlin.Int");
                        viewState50.setCheckedLineColor(((Integer) objEvaluate8).intValue());
                    }
                } else if (i22 != this.a.ANIMATE_STATE_DRAGING) {
                    int unused = this.a.ANIMATE_STATE_NONE;
                }
                this.a.postInvalidate();
            }
        };
        this.animatorListener = new Animator.AnimatorListener() { // from class: com.qcwireless.smart.ui.newy.multiimage.SwitchButton$animatorListener$1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(@NotNull Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(@NotNull Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                int i22 = this.a.animateState;
                if (i22 != this.a.ANIMATE_STATE_DRAGING) {
                    if (i22 == this.a.ANIMATE_STATE_PENDING_DRAG) {
                        SwitchButton switchButton = this.a;
                        switchButton.animateState = switchButton.ANIMATE_STATE_DRAGING;
                        SwitchButton.ViewState viewState = this.a.viewState;
                        if (viewState != null) {
                            viewState.setCheckedLineColor(0);
                        }
                        SwitchButton.ViewState viewState2 = this.a.viewState;
                        if (viewState2 != null) {
                            viewState2.setRadius(this.a.viewRadius);
                        }
                        this.a.postInvalidate();
                        return;
                    }
                    if (i22 == this.a.ANIMATE_STATE_PENDING_RESET) {
                        SwitchButton switchButton2 = this.a;
                        switchButton2.animateState = switchButton2.ANIMATE_STATE_NONE;
                        this.a.postInvalidate();
                        return;
                    }
                    if (i22 == this.a.ANIMATE_STATE_PENDING_SETTLE) {
                        SwitchButton switchButton3 = this.a;
                        switchButton3.animateState = switchButton3.ANIMATE_STATE_NONE;
                        this.a.postInvalidate();
                        this.a.broadcastEvent();
                        return;
                    }
                    if (i22 != this.a.ANIMATE_STATE_SWITCH) {
                        int unused = this.a.ANIMATE_STATE_NONE;
                        return;
                    }
                    this.a.isChecked = !r2.isChecked;
                    SwitchButton switchButton4 = this.a;
                    switchButton4.animateState = switchButton4.ANIMATE_STATE_NONE;
                    this.a.postInvalidate();
                    this.a.broadcastEvent();
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(@NotNull Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(@NotNull Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }
        };
        init(context, attributeSet);
    }
}
