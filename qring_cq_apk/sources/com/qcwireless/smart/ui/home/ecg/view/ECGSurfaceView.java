package com.qcwireless.smart.ui.home.ecg.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.CornerPathEffect;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Process;
import android.util.AttributeSet;
import android.util.Log;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import com.google.firebase.messaging.Constants;
import com.qcwireless.smart.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b+\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0014\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\u009e\u0001B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\rJ\u001f\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001b\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001c\u0010\u001aJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0014\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b \u0010\u001aJ\u0017\u0010!\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b!\u0010\u001aJ\u001b\u0010\"\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b&\u0010'J/\u0010)\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020$2\u0006\u0010(\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0007H\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b+\u0010'J\u0015\u0010.\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020,¢\u0006\u0004\b.\u0010/J\u0015\u00100\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020,¢\u0006\u0004\b0\u0010/J\u0015\u00102\u001a\u00020\u000b2\u0006\u00101\u001a\u00020\u0007¢\u0006\u0004\b2\u0010\u0012J\u0015\u00103\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020,¢\u0006\u0004\b3\u0010/J\u0015\u00105\u001a\u00020\u000b2\u0006\u00104\u001a\u00020\u001d¢\u0006\u0004\b5\u00106J\u0015\u00107\u001a\u00020\u000b2\u0006\u00101\u001a\u00020\u0007¢\u0006\u0004\b7\u0010\u0012J\u0015\u00109\u001a\u00020\u000b2\u0006\u00108\u001a\u00020\u001d¢\u0006\u0004\b9\u00106J\u0015\u0010;\u001a\u00020\u000b2\u0006\u0010:\u001a\u00020\u001d¢\u0006\u0004\b;\u00106J\u001b\u0010>\u001a\u00020\u000b2\f\u0010=\u001a\b\u0012\u0004\u0012\u00020\u001d0<¢\u0006\u0004\b>\u0010?J\r\u0010@\u001a\u00020\u000b¢\u0006\u0004\b@\u0010\rJ\u0015\u0010B\u001a\u00020\u000b2\u0006\u0010A\u001a\u00020\u0007¢\u0006\u0004\bB\u0010\u0012R\u0014\u0010F\u001a\u00020C8\u0002X\u0082D¢\u0006\u0006\n\u0004\bD\u0010ER\u0016\u0010I\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0016\u0010K\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010HR\u0016\u0010N\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0016\u0010P\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010MR\u0016\u0010R\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010MR\u0016\u0010T\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010MR\u0016\u0010V\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010MR\u0016\u0010X\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010MR\u0016\u0010Z\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010MR\u0016\u0010]\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u0016\u0010_\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010\\R\u0016\u0010a\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010HR\u0016\u0010c\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010\\R\u0016\u0010e\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010HR\u0016\u0010g\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010HR\u001a\u0010j\u001a\b\u0012\u0004\u0012\u00020C0<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010iR\u0014\u0010l\u001a\u00020\u001d8\u0002X\u0082D¢\u0006\u0006\n\u0004\bk\u0010MR\u0014\u0010n\u001a\u00020\u001d8\u0002X\u0082D¢\u0006\u0006\n\u0004\bm\u0010MR\u0014\u0010r\u001a\u00020o8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bp\u0010qR\u0014\u0010t\u001a\u00020o8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bs\u0010qR\u0014\u0010v\u001a\u00020o8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bu\u0010qR\u0014\u0010x\u001a\u00020o8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bw\u0010qR\u0014\u0010z\u001a\u00020o8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\by\u0010qR\u0014\u0010~\u001a\u00020{8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b|\u0010}R\u0017\u0010\u0080\u0001\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u007f\u0010\\R\u001a\u0010\u0084\u0001\u001a\u00030\u0081\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0083\u0001R\u0018\u0010\u0086\u0001\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0085\u0001\u0010HR\u0018\u0010\u0088\u0001\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0087\u0001\u0010\\R\u001d\u0010\u008b\u0001\u001a\t\u0012\u0004\u0012\u00020\u001d0\u0089\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u008a\u0001\u0010iR\u001d\u0010\u008d\u0001\u001a\t\u0012\u0004\u0012\u00020\u001d0\u0089\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u008c\u0001\u0010iR\u0017\u0010\u008e\u0001\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010\\R\u0018\u0010\u0090\u0001\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008f\u0001\u0010HR\u001a\u0010\u0092\u0001\u001a\u00030\u0081\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0083\u0001R\u0017\u0010\u0093\u0001\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010HR \u0010\u0097\u0001\u001a\t\u0018\u00010\u0094\u0001R\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0096\u0001R\u0018\u0010\u0099\u0001\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0098\u0001\u0010\\R\u0018\u0010\u009d\u0001\u001a\u00030\u009a\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u009c\u0001¨\u0006\u009f\u0001"}, d2 = {"Lcom/qcwireless/smart/ui/home/ecg/view/ECGSurfaceView;", "Landroid/view/SurfaceView;", "Landroid/view/SurfaceHolder$Callback;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "addTestData", "()V", "startRenderThread", "stopRenderThread", "width", "calculateDownsampleFactor", "(I)V", "downsampleData", "height", "calculateGridLines", "(II)V", "Landroid/graphics/Canvas;", "canvas", "calculatePath", "(Landroid/graphics/Canvas;)V", "drawECG", "drawLastDot", "", "getChartHeight", "(I)F", "drawTimeMarkers", "drawGrid", "drawFrame", "(Landroid/graphics/Canvas;)Landroid/graphics/Canvas;", "Landroid/view/SurfaceHolder;", "holder", "surfaceCreated", "(Landroid/view/SurfaceHolder;)V", "format", "surfaceChanged", "(Landroid/view/SurfaceHolder;III)V", "surfaceDestroyed", "", "show", "setShowTimeMarkers", "(Z)V", "setShowGrid", "color", "setTimeMarkerColor", "setShowLastDot", "radius", "setDotRadius", "(F)V", "setBackgroundColorBg", "margin", "setTextMarginTop", "value", "addDataPoint", "", "list", "setDataPointList", "(Ljava/util/List;)V", "clear", "max", "setMaxDataPoints", "", "a", "Ljava/lang/String;", "TAG", "b", "I", "lineColor", "c", "gridColor", "d", "F", "lineWidth", "e", "gridWidth", "f", "dashLength", "g", "gapLength", "h", "textMarginTop", "i", "dotRadius", "j", "scaleH", "k", "Z", "showTimeMarkers", "l", "showGrid", "m", "timeMarkerColor", "n", "showLastDot", "o", "maxDataPoints", "p", "backgroundColor", "q", "Ljava/util/List;", "timeMarkers", "r", "textPaddingBottom", "s", "textHeight", "Landroid/graphics/Paint;", "t", "Landroid/graphics/Paint;", "linePaint", "u", "gridPaint", "v", "timeTextPaint", "w", "dotPaint", "x", "dotPaintSmall", "Landroid/graphics/Path;", "y", "Landroid/graphics/Path;", "path", "z", "pathCacheValid", "", "A", "[F", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "B", "dataSize", "C", "hasData", "", "D", "gridLinesHorizontal", "E", "gridLinesVertical", "gridCacheValid", "G", "downsampleFactor", "H", "downsampledPoints", "downsampledSize", "Lcom/qcwireless/smart/ui/home/ecg/view/ECGSurfaceView$RenderThread;", "J", "Lcom/qcwireless/smart/ui/home/ecg/view/ECGSurfaceView$RenderThread;", "renderThread", "K", "drawingActive", "", "L", "Ljava/lang/Object;", "dataLock", "RenderThread", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nECGSurfaceView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ECGSurfaceView.kt\ncom/qcwireless/smart/ui/home/ecg/view/ECGSurfaceView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,658:1\n1#2:659\n1872#3,3:660\n*S KotlinDebug\n*F\n+ 1 ECGSurfaceView.kt\ncom/qcwireless/smart/ui/home/ecg/view/ECGSurfaceView\n*L\n382#1:660,3\n*E\n"})
public final class ECGSurfaceView extends SurfaceView implements SurfaceHolder.Callback {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public float[] data;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public int dataSize;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public boolean hasData;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final List gridLinesHorizontal;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public final List gridLinesVertical;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public boolean gridCacheValid;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public int downsampleFactor;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public float[] downsampledPoints;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public int downsampledSize;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public RenderThread renderThread;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    public boolean drawingActive;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    public final Object dataLock;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String TAG;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public int lineColor;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public int gridColor;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public float lineWidth;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public float gridWidth;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public float dashLength;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public float gapLength;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public float textMarginTop;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public float dotRadius;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public float scaleH;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public boolean showTimeMarkers;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public boolean showGrid;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public int timeMarkerColor;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public boolean showLastDot;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public int maxDataPoints;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public int backgroundColor;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final List timeMarkers;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final float textPaddingBottom;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final float textHeight;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public final Paint linePaint;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public final Paint gridPaint;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public final Paint timeTextPaint;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public final Paint dotPaint;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public final Paint dotPaintSmall;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public final Path path;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public boolean pathCacheValid;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\u0006R\u0016\u0010\u000b\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lcom/qcwireless/smart/ui/home/ecg/view/ECGSurfaceView$RenderThread;", "Ljava/lang/Thread;", "<init>", "(Lcom/qcwireless/smart/ui/home/ecg/view/ECGSurfaceView;)V", "", "requestRender", "()V", "run", "", "a", "Z", "shouldRender", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class RenderThread extends Thread {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public boolean shouldRender = true;

        public RenderThread() {
        }

        public final void requestRender() {
            this.shouldRender = true;
            synchronized (this) {
                Intrinsics.checkNotNull(this, "null cannot be cast to non-null type java.lang.Object");
                notify();
                Unit unit = Unit.a;
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Log.d(ECGSurfaceView.this.TAG, "Render thread started");
            Process.setThreadPriority(-4);
            long jCurrentTimeMillis = System.currentTimeMillis();
            int i = 0;
            while (ECGSurfaceView.this.drawingActive) {
                if (this.shouldRender) {
                    this.shouldRender = false;
                    Canvas canvasLockCanvas = null;
                    try {
                        try {
                            canvasLockCanvas = ECGSurfaceView.this.getHolder().lockCanvas();
                            if (canvasLockCanvas != null) {
                                ECGSurfaceView.this.drawFrame(canvasLockCanvas);
                                i++;
                                long jCurrentTimeMillis2 = System.currentTimeMillis();
                                if (jCurrentTimeMillis2 - jCurrentTimeMillis >= 1000) {
                                    Log.d(ECGSurfaceView.this.TAG, "FPS: " + i);
                                    i = 0;
                                    jCurrentTimeMillis = jCurrentTimeMillis2;
                                }
                            }
                        } catch (Exception e) {
                            Log.e(ECGSurfaceView.this.TAG, "Error in render thread", e);
                            if (canvasLockCanvas != null) {
                                ECGSurfaceView.this.getHolder().unlockCanvasAndPost(canvasLockCanvas);
                            }
                        }
                    } finally {
                        if (canvasLockCanvas != null) {
                            try {
                                ECGSurfaceView.this.getHolder().unlockCanvasAndPost(canvasLockCanvas);
                            } catch (Exception e2) {
                                Log.e(ECGSurfaceView.this.TAG, "Error posting canvas", e2);
                            }
                        }
                    }
                }
                synchronized (this) {
                    if (!this.shouldRender) {
                        try {
                            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type java.lang.Object");
                            wait(16L);
                        } catch (InterruptedException unused) {
                        }
                    }
                    Unit unit = Unit.a;
                }
            }
            Log.d(ECGSurfaceView.this.TAG, "Render thread stopped");
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ECGSurfaceView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void addTestData() {
        int i = 0;
        while (i < 100) {
            this.data[i] = ((float) Math.sin(((double) i) * 0.1d)) * 2;
            i++;
            this.dataSize = i;
        }
        this.hasData = true;
    }

    private final void calculateDownsampleFactor(int width) {
        if (width <= 0) {
            return;
        }
        synchronized (this.dataLock) {
            try {
                int i = this.dataSize;
                int i2 = i > width * 2 ? (i / width) + 1 : 1;
                this.downsampleFactor = i2;
                if (i2 > 1) {
                    downsampleData();
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void calculateGridLines(int width, int height) {
        if (width <= 0 || height <= 0) {
            return;
        }
        this.gridLinesHorizontal.clear();
        this.gridLinesVertical.clear();
        float chartHeight = getChartHeight(height);
        float f = width;
        float f2 = f / 10;
        for (float f3 = 0.0f; f3 < f; f3 += f2) {
            this.gridLinesVertical.add(Float.valueOf(f3));
        }
        float f4 = chartHeight / 6;
        int i = 0;
        while (true) {
            this.gridLinesHorizontal.add(Float.valueOf(i * f4));
            if (i == 6) {
                this.gridCacheValid = true;
                return;
            }
            i++;
        }
    }

    private final void calculatePath(Canvas canvas) {
        synchronized (this.dataLock) {
            if (this.dataSize == 0) {
                this.path.reset();
                this.pathCacheValid = true;
                return;
            }
            this.path.reset();
            float width = canvas.getWidth();
            float chartHeight = getChartHeight(canvas.getHeight());
            float f = chartHeight / this.scaleH;
            float f2 = chartHeight / 2.0f;
            float f3 = width / (this.maxDataPoints - 1);
            this.path.moveTo(0.0f, f2 - (this.data[0] * f));
            int i = this.dataSize;
            for (int i2 = 1; i2 < i; i2++) {
                this.path.lineTo(i2 * f3, f2 - (this.data[i2] * f));
            }
            this.pathCacheValid = true;
            Unit unit = Unit.a;
        }
    }

    private final void downsampleData() {
        int i = 0;
        if (this.dataSize == 0) {
            this.downsampledSize = 0;
            return;
        }
        int i2 = 0;
        while (true) {
            int i3 = this.dataSize;
            if (i >= i3) {
                this.downsampledSize = i2;
                return;
            }
            int iMin = Math.min(this.downsampleFactor + i, i3);
            if (iMin - i <= 1) {
                this.downsampledPoints[i2] = this.data[i];
                i2++;
            } else {
                float f = this.data[i];
                float f2 = f;
                for (int i4 = i; i4 < iMin; i4++) {
                    float f3 = this.data[i4];
                    if (f3 < f) {
                        f = f3;
                    }
                    if (f3 > f2) {
                        f2 = f3;
                    }
                }
                float[] fArr = this.downsampledPoints;
                int i5 = i2 + 1;
                fArr[i2] = f;
                if (i5 < fArr.length) {
                    i2 += 2;
                    fArr[i5] = f2;
                } else {
                    i2 = i5;
                }
            }
            i += this.downsampleFactor;
        }
    }

    private final void drawECG(Canvas canvas) {
        synchronized (this.dataLock) {
            try {
                if (this.dataSize != 0 && this.hasData) {
                    if (!this.pathCacheValid) {
                        calculatePath(canvas);
                    }
                    canvas.drawPath(this.path, this.linePaint);
                    if (this.showLastDot && this.dataSize > 0) {
                        drawLastDot(canvas);
                    }
                    Unit unit = Unit.a;
                }
            } finally {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Canvas drawFrame(Canvas canvas) {
        if (canvas == null) {
            return null;
        }
        try {
            canvas.drawColor(this.backgroundColor);
            if (this.showGrid) {
                drawGrid(canvas);
            }
            if (this.hasData) {
                drawECG(canvas);
            }
            if (this.showTimeMarkers) {
                drawTimeMarkers(canvas);
            }
            return canvas;
        } catch (Exception e) {
            Log.e(this.TAG, "Error drawing frame", e);
            return null;
        }
    }

    private final void drawGrid(Canvas canvas) {
        int width = canvas.getWidth();
        int height = canvas.getHeight();
        if (!this.gridCacheValid) {
            calculateGridLines(width, height);
        }
        float chartHeight = getChartHeight(height);
        Iterator it = this.gridLinesVertical.iterator();
        while (it.hasNext()) {
            float fFloatValue = ((Number) it.next()).floatValue();
            canvas.drawLine(fFloatValue, 0.0f, fFloatValue, chartHeight, this.gridPaint);
        }
        Iterator it2 = this.gridLinesHorizontal.iterator();
        while (it2.hasNext()) {
            float fFloatValue2 = ((Number) it2.next()).floatValue();
            canvas.drawLine(0.0f, fFloatValue2, width, fFloatValue2, this.gridPaint);
        }
    }

    private final void drawLastDot(Canvas canvas) {
        float width = canvas.getWidth();
        float chartHeight = getChartHeight(canvas.getHeight());
        float f = chartHeight / this.scaleH;
        float f2 = this.data[this.dataSize - 1];
        float f3 = (r4 - 1) * (width / (this.maxDataPoints - 1));
        float f4 = (chartHeight / 2.0f) - (f2 * f);
        canvas.drawCircle(f3, f4, this.dotRadius, this.dotPaint);
        canvas.drawCircle(f3, f4, this.dotRadius - 3.0f, this.dotPaintSmall);
    }

    private final void drawTimeMarkers(Canvas canvas) {
        if (this.showTimeMarkers) {
            float width = canvas.getWidth();
            float height = canvas.getHeight() - this.textPaddingBottom;
            float size = width / (this.timeMarkers.size() - 1);
            int i = 0;
            for (Object obj : this.timeMarkers) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                canvas.drawText((String) obj, i * size, height, this.timeTextPaint);
                i = i2;
            }
        }
    }

    private final float getChartHeight(int height) {
        return this.showTimeMarkers ? ((height - this.textHeight) - this.textPaddingBottom) - this.textMarginTop : height;
    }

    private final void startRenderThread() {
        Log.d(this.TAG, "Starting render thread");
        if (this.renderThread == null) {
            this.drawingActive = true;
            RenderThread renderThread = new RenderThread();
            this.renderThread = renderThread;
            renderThread.start();
        }
    }

    private final void stopRenderThread() throws InterruptedException {
        Log.d(this.TAG, "Stopping render thread");
        this.drawingActive = false;
        RenderThread renderThread = this.renderThread;
        if (renderThread != null) {
            renderThread.join();
        }
        this.renderThread = null;
    }

    public final void addDataPoint(float value) {
        synchronized (this.dataLock) {
            try {
                int i = this.dataSize;
                int i2 = this.maxDataPoints;
                if (i >= i2) {
                    float[] fArr = this.data;
                    System.arraycopy(fArr, 1, fArr, 0, i2 - 1);
                    this.dataSize = this.maxDataPoints - 1;
                }
                float[] fArr2 = this.data;
                int i3 = this.dataSize;
                this.dataSize = i3 + 1;
                fArr2[i3] = value;
                this.hasData = true;
                if (this.downsampleFactor > 1) {
                    downsampleData();
                }
                this.pathCacheValid = false;
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        RenderThread renderThread = this.renderThread;
        if (renderThread != null) {
            renderThread.requestRender();
        }
    }

    public final void clear() {
        synchronized (this.dataLock) {
            this.dataSize = 0;
            this.downsampledSize = 0;
            this.hasData = false;
            this.pathCacheValid = false;
            this.path.reset();
            Unit unit = Unit.a;
        }
        RenderThread renderThread = this.renderThread;
        if (renderThread != null) {
            renderThread.requestRender();
        }
    }

    public final void setBackgroundColorBg(int color) {
        this.backgroundColor = color;
        RenderThread renderThread = this.renderThread;
        if (renderThread != null) {
            renderThread.requestRender();
        }
    }

    public final void setDataPointList(@NotNull List<Float> list) {
        boolean z = true;
        Intrinsics.checkNotNullParameter(list, "list");
        synchronized (this.dataLock) {
            try {
                this.dataSize = 0;
                int iCoerceAtLeast = RangesKt.coerceAtLeast(list.size() - this.maxDataPoints, 0);
                int iMin = Math.min(list.size() - iCoerceAtLeast, this.maxDataPoints);
                for (int i = 0; i < iMin; i++) {
                    this.data[i] = list.get(iCoerceAtLeast + i).floatValue();
                }
                this.dataSize = iMin;
                if (iMin <= 0) {
                    z = false;
                }
                this.hasData = z;
                if (getWidth() > 0) {
                    calculateDownsampleFactor(getWidth());
                }
                this.pathCacheValid = false;
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        RenderThread renderThread = this.renderThread;
        if (renderThread != null) {
            renderThread.requestRender();
        }
    }

    public final void setDotRadius(float radius) {
        this.dotRadius = radius;
        RenderThread renderThread = this.renderThread;
        if (renderThread != null) {
            renderThread.requestRender();
        }
    }

    public final void setMaxDataPoints(int max) {
        int i;
        if (max <= 0) {
            return;
        }
        synchronized (this.dataLock) {
            try {
                if (max < this.maxDataPoints && (i = this.dataSize) > max) {
                    float[] fArr = this.data;
                    System.arraycopy(fArr, i - max, fArr, 0, max);
                    this.dataSize = max;
                }
                float[] fArr2 = this.data;
                if (max > fArr2.length) {
                    float[] fArr3 = new float[max];
                    System.arraycopy(fArr2, 0, fArr3, 0, this.dataSize);
                    this.data = fArr3;
                    float[] fArr4 = new float[max];
                    System.arraycopy(this.downsampledPoints, 0, fArr4, 0, this.downsampledSize);
                    this.downsampledPoints = fArr4;
                }
                this.maxDataPoints = max;
                if (getWidth() > 0) {
                    calculateDownsampleFactor(getWidth());
                }
                this.pathCacheValid = false;
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        RenderThread renderThread = this.renderThread;
        if (renderThread != null) {
            renderThread.requestRender();
        }
    }

    public final void setShowGrid(boolean show) {
        this.showGrid = show;
        RenderThread renderThread = this.renderThread;
        if (renderThread != null) {
            renderThread.requestRender();
        }
    }

    public final void setShowLastDot(boolean show) {
        this.showLastDot = show;
        RenderThread renderThread = this.renderThread;
        if (renderThread != null) {
            renderThread.requestRender();
        }
    }

    public final void setShowTimeMarkers(boolean show) {
        this.showTimeMarkers = show;
        this.pathCacheValid = false;
        RenderThread renderThread = this.renderThread;
        if (renderThread != null) {
            renderThread.requestRender();
        }
    }

    public final void setTextMarginTop(float margin) {
        this.textMarginTop = margin;
        this.pathCacheValid = false;
        RenderThread renderThread = this.renderThread;
        if (renderThread != null) {
            renderThread.requestRender();
        }
    }

    public final void setTimeMarkerColor(int color) {
        this.timeMarkerColor = color;
        this.timeTextPaint.setColor(color);
        RenderThread renderThread = this.renderThread;
        if (renderThread != null) {
            renderThread.requestRender();
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(@NotNull SurfaceHolder holder, int format, int width, int height) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Log.d(this.TAG, "surfaceChanged: width=" + width + ", height=" + height);
        synchronized (this.dataLock) {
            this.pathCacheValid = false;
            this.gridCacheValid = false;
            calculateDownsampleFactor(width);
            calculateGridLines(width, height);
            Unit unit = Unit.a;
        }
        RenderThread renderThread = this.renderThread;
        if (renderThread != null) {
            renderThread.requestRender();
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(@NotNull SurfaceHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Log.d(this.TAG, "surfaceCreated");
        Canvas canvasDrawFrame = drawFrame(holder.lockCanvas());
        if (canvasDrawFrame != null) {
            holder.unlockCanvasAndPost(canvasDrawFrame);
        }
        startRenderThread();
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(@NotNull SurfaceHolder holder) throws InterruptedException {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Log.d(this.TAG, "surfaceDestroyed");
        stopRenderThread();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ECGSurfaceView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ ECGSurfaceView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ECGSurfaceView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.TAG = "ECGSurfaceView";
        this.lineColor = -16711936;
        this.gridColor = Color.argb(50, 0, 255, 0);
        this.lineWidth = 4.0f;
        this.gridWidth = 1.0f;
        this.dashLength = 10.0f;
        this.gapLength = 5.0f;
        this.textMarginTop = 10.0f;
        this.dotRadius = 10.0f;
        this.scaleH = 8.0f;
        this.showTimeMarkers = true;
        this.showGrid = true;
        this.timeMarkerColor = Color.parseColor("#666666");
        this.maxDataPoints = 1000;
        this.backgroundColor = -16777216;
        this.timeMarkers = CollectionsKt.listOf((Object[]) new String[]{"0s", "5s", "10s", "15s", "20s", "25s"});
        this.textPaddingBottom = 15.0f;
        this.textHeight = 30.0f;
        Paint paint = new Paint(1);
        paint.setColor(this.lineColor);
        paint.setStrokeWidth(this.lineWidth);
        paint.setStyle(Paint.Style.STROKE);
        paint.setPathEffect(new CornerPathEffect(10.0f));
        this.linePaint = paint;
        Paint paint2 = new Paint();
        paint2.setColor(this.gridColor);
        paint2.setStrokeWidth(this.gridWidth);
        paint2.setPathEffect(new DashPathEffect(new float[]{this.dashLength, this.gapLength}, 0.0f));
        this.gridPaint = paint2;
        Paint paint3 = new Paint();
        paint3.setColor(this.timeMarkerColor);
        paint3.setTextSize(30.0f);
        paint3.setAntiAlias(true);
        paint3.setTextAlign(Paint.Align.CENTER);
        this.timeTextPaint = paint3;
        Paint paint4 = new Paint(1);
        paint4.setColor(this.lineColor);
        Paint.Style style = Paint.Style.FILL;
        paint4.setStyle(style);
        this.dotPaint = paint4;
        Paint paint5 = new Paint(1);
        paint5.setColor(-1);
        paint5.setStyle(style);
        this.dotPaintSmall = paint5;
        this.path = new Path();
        this.gridLinesHorizontal = new ArrayList();
        this.gridLinesVertical = new ArrayList();
        this.downsampleFactor = 1;
        this.dataLock = new Object();
        Log.d("ECGSurfaceView", "Initializing ECGSurfaceView");
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ECGView, i, 0);
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            this.lineColor = typedArrayObtainStyledAttributes.getColor(R.styleable.ECGView_lineColor, -16711936);
            this.lineWidth = typedArrayObtainStyledAttributes.getDimension(R.styleable.ECGView_lineWidth, 4.0f);
            this.gridColor = typedArrayObtainStyledAttributes.getColor(R.styleable.ECGView_gridColor, -7829368);
            this.gridWidth = typedArrayObtainStyledAttributes.getDimension(R.styleable.ECGView_gridWidth, 1.0f);
            this.dashLength = typedArrayObtainStyledAttributes.getDimension(R.styleable.ECGView_dashLength, 10.0f);
            this.gapLength = typedArrayObtainStyledAttributes.getDimension(R.styleable.ECGView_gapLength, 5.0f);
            this.textMarginTop = typedArrayObtainStyledAttributes.getDimension(R.styleable.ECGView_textMarginTop, 10.0f);
            this.dotRadius = typedArrayObtainStyledAttributes.getDimension(R.styleable.ECGView_dotRadius, 10.0f);
            this.showLastDot = typedArrayObtainStyledAttributes.getBoolean(R.styleable.ECGView_showLastDot, false);
            this.showTimeMarkers = typedArrayObtainStyledAttributes.getBoolean(R.styleable.ECGView_showTimeMarkers, true);
            this.showGrid = typedArrayObtainStyledAttributes.getBoolean(R.styleable.ECGView_showGrid, true);
            this.timeMarkerColor = typedArrayObtainStyledAttributes.getColor(R.styleable.ECGView_timeMarkerColor, Color.parseColor("#666666"));
            this.maxDataPoints = typedArrayObtainStyledAttributes.getInteger(R.styleable.ECGView_maxDataPoints, 1000);
            typedArrayObtainStyledAttributes.recycle();
        }
        int i2 = this.maxDataPoints;
        this.data = new float[i2];
        this.downsampledPoints = new float[i2];
        paint.setColor(this.lineColor);
        paint.setStrokeWidth(this.lineWidth);
        paint2.setColor(this.gridColor);
        paint2.setStrokeWidth(this.gridWidth);
        paint2.setPathEffect(new DashPathEffect(new float[]{this.dashLength, this.gapLength}, 0.0f));
        paint3.setColor(this.timeMarkerColor);
        paint4.setColor(this.lineColor);
        getHolder().addCallback(this);
        setZOrderOnTop(false);
        getHolder().setFormat(1);
        addTestData();
    }
}
