package com.qcwireless.smart.ui.base.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.R;
import com.qcwireless.smart.ui.base.view.QDateYearSwitchView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001:\u0001&B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\r\u0010\u0005J\u0015\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018R\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010\"\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010%\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006'"}, d2 = {"Lcom/qcwireless/smart/ui/base/view/QDateYearSwitchView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "initView", "Lcom/oudmon/qc_utils/date/DateUtil;", "start", "setMonth", "(Lcom/oudmon/qc_utils/date/DateUtil;)V", "Lcom/qcwireless/smart/ui/base/view/QDateYearSwitchView$QDateBefore;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setDateListener", "(Lcom/qcwireless/smart/ui/base/view/QDateYearSwitchView$QDateBefore;)V", "Landroid/widget/ImageView;", "A", "Landroid/widget/ImageView;", "mBefore", "B", "mAfter", "Landroid/widget/TextView;", "C", "Landroid/widget/TextView;", "mTitle", "D", "Lcom/oudmon/qc_utils/date/DateUtil;", "dateUtil", "E", "Lcom/qcwireless/smart/ui/base/view/QDateYearSwitchView$QDateBefore;", "dateListener", "QDateBefore", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nQDateYearSwitchView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QDateYearSwitchView.kt\ncom/qcwireless/smart/ui/base/view/QDateYearSwitchView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,75:1\n1#2:76\n*E\n"})
public final class QDateYearSwitchView extends ConstraintLayout {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public ImageView mBefore;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public ImageView mAfter;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public TextView mTitle;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public DateUtil dateUtil;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public QDateBefore dateListener;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, d2 = {"Lcom/qcwireless/smart/ui/base/view/QDateYearSwitchView$QDateBefore;", "", "clickBefore", "", "boolean", "", "dateUtil", "Lcom/oudmon/qc_utils/date/DateUtil;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface QDateBefore {
        void clickBefore(boolean z, @NotNull DateUtil dateUtil);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QDateYearSwitchView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        initView(context);
    }

    private final void initView(Context context) {
        View viewInflate = View.inflate(context, R.layout.view_date_switch, this);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.mBefore = (ImageView) viewInflate.findViewById(R.id.image_before);
        this.mAfter = (ImageView) viewInflate.findViewById(R.id.image_next);
        this.mTitle = (TextView) viewInflate.findViewById(R.id.tv_date_title);
        ImageView imageView = this.mBefore;
        Intrinsics.checkNotNull(imageView);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.z4.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                QDateYearSwitchView.initView$lambda$1(this.a, view);
            }
        });
        ImageView imageView2 = this.mAfter;
        Intrinsics.checkNotNull(imageView2);
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.z4.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                QDateYearSwitchView.initView$lambda$3(this.a, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$1(QDateYearSwitchView this$0, View view) {
        QDateBefore qDateBefore;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        DateUtil dateUtil = this$0.dateUtil;
        if (dateUtil != null) {
            Intrinsics.checkNotNull(dateUtil);
            dateUtil.addMonth(-12);
            TextView textView = this$0.mTitle;
            Intrinsics.checkNotNull(textView);
            DateUtil dateUtil2 = this$0.dateUtil;
            Intrinsics.checkNotNull(dateUtil2);
            textView.setText(String.valueOf(dateUtil2.getYear()));
        }
        DateUtil dateUtil3 = this$0.dateUtil;
        if (dateUtil3 == null || (qDateBefore = this$0.dateListener) == null) {
            return;
        }
        qDateBefore.clickBefore(true, dateUtil3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$3(QDateYearSwitchView this$0, View view) {
        QDateBefore qDateBefore;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        DateUtil dateUtil = this$0.dateUtil;
        if (dateUtil != null) {
            Intrinsics.checkNotNull(dateUtil);
            dateUtil.addMonth(12);
            TextView textView = this$0.mTitle;
            Intrinsics.checkNotNull(textView);
            DateUtil dateUtil2 = this$0.dateUtil;
            Intrinsics.checkNotNull(dateUtil2);
            textView.setText(String.valueOf(dateUtil2.getYear()));
        }
        DateUtil dateUtil3 = this$0.dateUtil;
        if (dateUtil3 == null || (qDateBefore = this$0.dateListener) == null) {
            return;
        }
        qDateBefore.clickBefore(false, dateUtil3);
    }

    public final void setDateListener(@NotNull QDateBefore listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.dateListener = listener;
    }

    public final void setMonth(@NotNull DateUtil start) {
        Intrinsics.checkNotNullParameter(start, "start");
        this.dateUtil = start;
        TextView textView = this.mTitle;
        Intrinsics.checkNotNull(textView);
        DateUtil dateUtil = this.dateUtil;
        Intrinsics.checkNotNull(dateUtil);
        textView.setText(String.valueOf(dateUtil.getYear()));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QDateYearSwitchView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        initView(context);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QDateYearSwitchView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        initView(context);
    }
}
