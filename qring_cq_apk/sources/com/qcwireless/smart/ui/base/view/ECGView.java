package com.qcwireless.smart.ui.base.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.CornerPathEffect;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;
import com.google.firebase.messaging.Constants;
import com.qcwireless.smart.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010 \n\u0002\b$\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0014\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\b\u000b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\fJ\u000f\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\fJ\u0017\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0017\u0010\u0013J\u0017\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0018\u0010\u0013J/\u0010\u001d\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u0006¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010H\u0014¢\u0006\u0004\b!\u0010\u0013J\u0015\u0010$\u001a\u00020\n2\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%J\u0015\u0010&\u001a\u00020\n2\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b&\u0010%J\u0015\u0010(\u001a\u00020\n2\u0006\u0010'\u001a\u00020\u0006¢\u0006\u0004\b(\u0010)J\u0015\u0010*\u001a\u00020\n2\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b*\u0010%J\u0015\u0010,\u001a\u00020\n2\u0006\u0010+\u001a\u00020\u0014¢\u0006\u0004\b,\u0010-J\u0015\u0010/\u001a\u00020\n2\u0006\u0010.\u001a\u00020\u0014¢\u0006\u0004\b/\u0010-J\u0015\u00101\u001a\u00020\n2\u0006\u00100\u001a\u00020\u0014¢\u0006\u0004\b1\u0010-J\u001b\u00104\u001a\u00020\n2\f\u00103\u001a\b\u0012\u0004\u0012\u00020\u001402¢\u0006\u0004\b4\u00105J\r\u00106\u001a\u00020\n¢\u0006\u0004\b6\u0010\fJ\u0015\u00108\u001a\u00020\n2\u0006\u00107\u001a\u00020\u0006¢\u0006\u0004\b8\u0010)R\u0016\u0010;\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010=\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010:R\u0016\u0010@\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010B\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010?R\u0016\u0010D\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010?R\u0016\u0010F\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010?R\u0016\u0010H\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010?R\u0016\u0010I\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010?R\u0016\u0010K\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010?R\u0016\u0010N\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0016\u0010P\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010MR\u0016\u0010R\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010:R\u0016\u0010T\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010MR\u0016\u0010V\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010:R\u001a\u0010Z\u001a\b\u0012\u0004\u0012\u00020W028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u0014\u0010\\\u001a\u00020\u00148\u0002X\u0082D¢\u0006\u0006\n\u0004\b[\u0010?R\u0014\u0010^\u001a\u00020\u00148\u0002X\u0082D¢\u0006\u0006\n\u0004\b]\u0010?R\u0014\u0010b\u001a\u00020_8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010aR\u0014\u0010d\u001a\u00020_8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010aR\u0014\u0010f\u001a\u00020_8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010aR\u0014\u0010h\u001a\u00020_8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010aR\u0014\u0010j\u001a\u00020_8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010aR\u0014\u0010m\u001a\u00020k8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010lR\u0014\u0010o\u001a\u00020k8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010lR\u0016\u0010q\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010MR\u0016\u0010s\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010:R\u0016\u0010u\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010:R\u0016\u0010y\u001a\u00020v8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010xR\u0016\u0010{\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010:R\u0016\u0010}\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b|\u0010MR\u001b\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00020\u00140~8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u007f\u0010YR\u001b\u0010\u0081\u0001\u001a\b\u0012\u0004\u0012\u00020\u00140~8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010YR\u0018\u0010\u0083\u0001\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0082\u0001\u0010MR\u0018\u0010\u0085\u0001\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0084\u0001\u0010:R\u0017\u0010\u0086\u0001\u001a\u00020v8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010xR\u0018\u0010\u0088\u0001\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0087\u0001\u0010:¨\u0006\u0089\u0001"}, d2 = {"Lcom/qcwireless/smart/ui/base/view/ECGView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "calculateDownsampleFactor", "()V", "downsampleData", "calculateGridLines", "calculatePath", "Landroid/graphics/Canvas;", "canvas", "drawLastDot", "(Landroid/graphics/Canvas;)V", "", "getChartHeight", "()F", "drawTimeMarkers", "drawGrid", "w", "h", "oldw", "oldh", "onSizeChanged", "(IIII)V", "getMaxDataSize", "()I", "onDraw", "", "show", "setShowTimeMarkers", "(Z)V", "setShowGrid", "color", "setTimeMarkerColor", "(I)V", "setShowLastDot", "radius", "setDotRadius", "(F)V", "margin", "setTextMarginTop", "value", "addDataPoint", "", "list", "setDataPointList", "(Ljava/util/List;)V", "clear", "max", "setMaxDataPoints", "a", "I", "lineColor", "b", "gridColor", "c", "F", "lineWidth", "d", "gridWidth", "e", "dashLength", "f", "gapLength", "g", "textMarginTop", "dotRadius", "i", "scaleH", "j", "Z", "showTimeMarkers", "k", "showGrid", "l", "timeMarkerColor", "m", "showLastDot", "n", "maxDataPoints", "", "o", "Ljava/util/List;", "timeMarkers", "p", "textPaddingBottom", "q", "textHeight", "Landroid/graphics/Paint;", "r", "Landroid/graphics/Paint;", "linePaint", "s", "gridPaint", "t", "timeTextPaint", "u", "dotPaint", "v", "dotPaintSmall", "Landroid/graphics/Path;", "Landroid/graphics/Path;", "path", "x", "cachedPath", "y", "pathCacheValid", "z", "lastWidth", "A", "lastHeight", "", "B", "[F", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "C", "dataSize", "D", "hasData", "", "E", "gridLinesHorizontal", "gridLinesVertical", "G", "gridCacheValid", "H", "downsampleFactor", "downsampledPoints", "J", "downsampledSize", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nECGView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ECGView.kt\ncom/qcwireless/smart/ui/base/view/ECGView\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,491:1\n1872#2,3:492\n*S KotlinDebug\n*F\n+ 1 ECGView.kt\ncom/qcwireless/smart/ui/base/view/ECGView\n*L\n330#1:492,3\n*E\n"})
public final class ECGView extends View {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public int lastHeight;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public float[] data;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public int dataSize;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public boolean hasData;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public final List gridLinesHorizontal;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public final List gridLinesVertical;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public boolean gridCacheValid;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public int downsampleFactor;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public float[] downsampledPoints;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public int downsampledSize;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public int lineColor;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public int gridColor;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public float lineWidth;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public float gridWidth;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public float dashLength;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public float gapLength;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public float textMarginTop;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public float dotRadius;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public float scaleH;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public boolean showTimeMarkers;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public boolean showGrid;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public int timeMarkerColor;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public boolean showLastDot;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public int maxDataPoints;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final List timeMarkers;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final float textPaddingBottom;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final float textHeight;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final Paint linePaint;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final Paint gridPaint;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public final Paint timeTextPaint;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public final Paint dotPaint;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public final Paint dotPaintSmall;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public final Path path;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public final Path cachedPath;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public boolean pathCacheValid;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public int lastWidth;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ECGView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void calculateDownsampleFactor() {
        int width = getWidth();
        if (width <= 0) {
            return;
        }
        int i = this.dataSize;
        int i2 = i > width * 2 ? (i / width) + 1 : 1;
        this.downsampleFactor = i2;
        if (i2 > 1) {
            downsampleData();
        }
    }

    private final void calculateGridLines() {
        if (getWidth() <= 0 || getHeight() <= 0) {
            return;
        }
        this.gridLinesHorizontal.clear();
        this.gridLinesVertical.clear();
        float width = getWidth();
        float chartHeight = getChartHeight();
        float f = width / 10;
        for (float f2 = 0.0f; f2 <= 0.1f + width; f2 += f) {
            this.gridLinesVertical.add(Float.valueOf(f2));
        }
        float f3 = chartHeight / 6;
        int i = 0;
        while (true) {
            this.gridLinesHorizontal.add(Float.valueOf(i * f3));
            if (i == 6) {
                this.gridCacheValid = true;
                return;
            }
            i++;
        }
    }

    private final void calculatePath() {
        if (this.dataSize == 0) {
            this.cachedPath.reset();
            this.pathCacheValid = true;
            return;
        }
        this.cachedPath.reset();
        float width = getWidth();
        float chartHeight = getChartHeight();
        float f = chartHeight / this.scaleH;
        float f2 = chartHeight / 2.0f;
        float f3 = width / (this.maxDataPoints - 1);
        this.cachedPath.moveTo(0.0f, f2 - (this.data[0] * f));
        int i = this.dataSize;
        for (int i2 = 1; i2 < i; i2++) {
            this.cachedPath.lineTo(i2 * f3, f2 - (this.data[i2] * f));
        }
        this.pathCacheValid = true;
        this.lastWidth = (int) width;
        this.lastHeight = getHeight();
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

    private final void drawGrid(Canvas canvas) {
        if (!this.gridCacheValid) {
            calculateGridLines();
        }
        float chartHeight = getChartHeight();
        Iterator it = this.gridLinesVertical.iterator();
        while (it.hasNext()) {
            float fFloatValue = ((Number) it.next()).floatValue();
            canvas.drawLine(fFloatValue, 0.0f, fFloatValue, chartHeight, this.gridPaint);
        }
        Iterator it2 = this.gridLinesHorizontal.iterator();
        while (it2.hasNext()) {
            float fFloatValue2 = ((Number) it2.next()).floatValue();
            canvas.drawLine(0.0f, fFloatValue2, getWidth(), fFloatValue2, this.gridPaint);
        }
    }

    private final void drawLastDot(Canvas canvas) {
        float width = getWidth();
        float chartHeight = getChartHeight();
        float f = chartHeight / this.scaleH;
        float f2 = this.data[this.dataSize - 1];
        float f3 = (r4 - 1) * (width / (this.maxDataPoints - 1));
        float f4 = (chartHeight / 2.0f) - (f2 * f);
        canvas.drawCircle(f3, f4, this.dotRadius, this.dotPaint);
        canvas.drawCircle(f3, f4, this.dotRadius - 3.0f, this.dotPaintSmall);
    }

    private final void drawTimeMarkers(Canvas canvas) {
        if (this.showTimeMarkers) {
            float width = getWidth();
            float height = getHeight() - this.textPaddingBottom;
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

    private final float getChartHeight() {
        return this.showTimeMarkers ? ((getHeight() - this.textHeight) - this.textPaddingBottom) - this.textMarginTop : getHeight();
    }

    public final void addDataPoint(float value) {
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
        invalidate();
    }

    public final void clear() {
        this.dataSize = 0;
        this.downsampledSize = 0;
        this.hasData = false;
        this.pathCacheValid = false;
        this.cachedPath.reset();
        invalidate();
    }

    /* JADX INFO: renamed from: getMaxDataSize, reason: from getter */
    public final int getMaxDataPoints() {
        return this.maxDataPoints;
    }

    @Override // android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (this.showGrid) {
            drawGrid(canvas);
        }
        if (this.hasData) {
            if (!this.pathCacheValid || this.lastWidth != getWidth() || this.lastHeight != getHeight()) {
                calculatePath();
            }
            canvas.drawPath(this.cachedPath, this.linePaint);
            if (this.showLastDot && this.dataSize > 0) {
                drawLastDot(canvas);
            }
        }
        if (this.showTimeMarkers) {
            drawTimeMarkers(canvas);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        this.pathCacheValid = false;
        this.gridCacheValid = false;
        this.lastWidth = w;
        this.lastHeight = h;
        calculateDownsampleFactor();
        calculateGridLines();
    }

    public final void setDataPointList(@NotNull List<Float> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.dataSize = 0;
        int iCoerceAtLeast = RangesKt.coerceAtLeast(list.size() - this.maxDataPoints, 0);
        int iMin = Math.min(list.size() - iCoerceAtLeast, this.maxDataPoints);
        for (int i = 0; i < iMin; i++) {
            this.data[i] = list.get(iCoerceAtLeast + i).floatValue();
        }
        this.dataSize = iMin;
        this.hasData = iMin > 0;
        calculateDownsampleFactor();
        this.pathCacheValid = false;
        invalidate();
    }

    public final void setDotRadius(float radius) {
        this.dotRadius = radius;
        invalidate();
    }

    public final void setMaxDataPoints(int max) {
        int i;
        if (max <= 0) {
            return;
        }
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
        calculateDownsampleFactor();
        this.pathCacheValid = false;
        invalidate();
    }

    public final void setShowGrid(boolean show) {
        this.showGrid = show;
        invalidate();
    }

    public final void setShowLastDot(boolean show) {
        this.showLastDot = show;
        invalidate();
    }

    public final void setShowTimeMarkers(boolean show) {
        this.showTimeMarkers = show;
        this.pathCacheValid = false;
        invalidate();
    }

    public final void setTextMarginTop(float margin) {
        this.textMarginTop = margin;
        this.pathCacheValid = false;
        invalidate();
    }

    public final void setTimeMarkerColor(int color) {
        this.timeMarkerColor = color;
        this.timeTextPaint.setColor(color);
        invalidate();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ECGView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ ECGView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ECGView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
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
        this.timeMarkers = CollectionsKt.listOf((Object[]) new String[]{"0s", "2.5s", "5s", "7.5s", "10s", "12s"});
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
        this.cachedPath = new Path();
        this.gridLinesHorizontal = new ArrayList();
        this.gridLinesVertical = new ArrayList();
        this.downsampleFactor = 1;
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
    }
}
