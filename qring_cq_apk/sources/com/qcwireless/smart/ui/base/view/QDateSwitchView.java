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
import com.qcwireless.smart.base.utils.QcDateUtil;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.ui.base.view.QDateSwitchView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u00020\u0001:\u00015B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\r\u0010\u0005J\u0015\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dR\u0018\u0010!\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010#\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010 R\u0018\u0010%\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010 R\u0018\u0010)\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u0010.\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\"\u00104\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u0010\u001d¨\u00066"}, d2 = {"Lcom/qcwireless/smart/ui/base/view/QDateSwitchView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "initView", "Lcom/oudmon/qc_utils/date/DateUtil;", "dateUtil", "setDateUtil", "(Lcom/oudmon/qc_utils/date/DateUtil;)V", "Lcom/qcwireless/smart/ui/base/view/QDateSwitchView$QDateBefore;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setDateListener", "(Lcom/qcwireless/smart/ui/base/view/QDateSwitchView$QDateBefore;)V", "Landroid/view/View$OnClickListener;", "clickListener", "setCalendarClick", "(Landroid/view/View$OnClickListener;)V", "", "showOrNot", "showCalendarView", "(Z)V", "Landroid/widget/ImageView;", "A", "Landroid/widget/ImageView;", "mBefore", "B", "mAfter", "C", "calendar", "Landroid/widget/TextView;", "D", "Landroid/widget/TextView;", "mTitle", "E", "Lcom/oudmon/qc_utils/date/DateUtil;", "F", "Lcom/qcwireless/smart/ui/base/view/QDateSwitchView$QDateBefore;", "dateListener", "G", "Z", "getSportFlag", "()Z", "setSportFlag", "sportFlag", "QDateBefore", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nQDateSwitchView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QDateSwitchView.kt\ncom/qcwireless/smart/ui/base/view/QDateSwitchView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,127:1\n1#2:128\n*E\n"})
public final class QDateSwitchView extends ConstraintLayout {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public ImageView mBefore;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public ImageView mAfter;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public ImageView calendar;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public TextView mTitle;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public DateUtil dateUtil;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public QDateBefore dateListener;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public boolean sportFlag;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, d2 = {"Lcom/qcwireless/smart/ui/base/view/QDateSwitchView$QDateBefore;", "", "clickBefore", "", "boolean", "", "dateUtil", "Lcom/oudmon/qc_utils/date/DateUtil;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface QDateBefore {
        void clickBefore(boolean z, @NotNull DateUtil dateUtil);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QDateSwitchView(@NotNull Context context) {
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
        this.calendar = (ImageView) viewInflate.findViewById(R.id.image_calendar);
        ImageView imageView = this.mBefore;
        Intrinsics.checkNotNull(imageView);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.z4.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                QDateSwitchView.initView$lambda$1(this.a, view);
            }
        });
        ImageView imageView2 = this.mAfter;
        Intrinsics.checkNotNull(imageView2);
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.z4.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                QDateSwitchView.initView$lambda$3(this.a, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$1(QDateSwitchView this$0, View view) {
        QDateBefore qDateBefore;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        DateUtil dateUtil = this$0.dateUtil;
        if (dateUtil != null) {
            Intrinsics.checkNotNull(dateUtil);
            dateUtil.addDay(-1);
            if (this$0.sportFlag) {
                TextView textView = this$0.mTitle;
                Intrinsics.checkNotNull(textView);
                QcDateUtil getInstance = QcDateUtil.INSTANCE.getGetInstance();
                DateUtil dateUtil2 = this$0.dateUtil;
                Intrinsics.checkNotNull(dateUtil2);
                textView.setText(getInstance.localDateFormatSport(dateUtil2));
            } else {
                TextView textView2 = this$0.mTitle;
                Intrinsics.checkNotNull(textView2);
                QcDateUtil getInstance2 = QcDateUtil.INSTANCE.getGetInstance();
                DateUtil dateUtil3 = this$0.dateUtil;
                Intrinsics.checkNotNull(dateUtil3);
                textView2.setText(getInstance2.localDateFormat(dateUtil3));
            }
        }
        DateUtil dateUtil4 = this$0.dateUtil;
        if (dateUtil4 == null || (qDateBefore = this$0.dateListener) == null) {
            return;
        }
        qDateBefore.clickBefore(true, dateUtil4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$3(QDateSwitchView this$0, View view) {
        QDateBefore qDateBefore;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        DateUtil dateUtil = this$0.dateUtil;
        if (dateUtil != null) {
            Intrinsics.checkNotNull(dateUtil);
            dateUtil.addDay(1);
            if (this$0.sportFlag) {
                TextView textView = this$0.mTitle;
                Intrinsics.checkNotNull(textView);
                QcDateUtil getInstance = QcDateUtil.INSTANCE.getGetInstance();
                DateUtil dateUtil2 = this$0.dateUtil;
                Intrinsics.checkNotNull(dateUtil2);
                textView.setText(getInstance.localDateFormatSport(dateUtil2));
            } else {
                TextView textView2 = this$0.mTitle;
                Intrinsics.checkNotNull(textView2);
                QcDateUtil getInstance2 = QcDateUtil.INSTANCE.getGetInstance();
                DateUtil dateUtil3 = this$0.dateUtil;
                Intrinsics.checkNotNull(dateUtil3);
                textView2.setText(getInstance2.localDateFormat(dateUtil3));
            }
        }
        DateUtil dateUtil4 = this$0.dateUtil;
        if (dateUtil4 == null || (qDateBefore = this$0.dateListener) == null) {
            return;
        }
        qDateBefore.clickBefore(false, dateUtil4);
    }

    public final boolean getSportFlag() {
        return this.sportFlag;
    }

    public final void setCalendarClick(@NotNull View.OnClickListener clickListener) {
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        ImageView imageView = this.calendar;
        Intrinsics.checkNotNull(imageView);
        imageView.setOnClickListener(clickListener);
    }

    public final void setDateListener(@NotNull QDateBefore listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.dateListener = listener;
    }

    public final void setDateUtil(@NotNull DateUtil dateUtil) {
        Intrinsics.checkNotNullParameter(dateUtil, "dateUtil");
        if (dateUtil.getZeroTime() > new DateUtil().getZeroTime()) {
            ViewKt.gone(this.mAfter);
            return;
        }
        if (!dateUtil.isToday()) {
            QcDateUtil.Companion companion = QcDateUtil.INSTANCE;
            if (!companion.getGetInstance().sportIsToday(dateUtil)) {
                ViewKt.visible(this.mAfter);
                this.dateUtil = dateUtil;
                if (this.sportFlag) {
                    TextView textView = this.mTitle;
                    Intrinsics.checkNotNull(textView);
                    textView.setText(companion.getGetInstance().localDateFormatSport(dateUtil));
                    return;
                } else {
                    TextView textView2 = this.mTitle;
                    Intrinsics.checkNotNull(textView2);
                    textView2.setText(companion.getGetInstance().localDateFormat(dateUtil));
                    return;
                }
            }
        }
        this.dateUtil = dateUtil;
        if (this.sportFlag) {
            TextView textView3 = this.mTitle;
            Intrinsics.checkNotNull(textView3);
            textView3.setText(QcDateUtil.INSTANCE.getGetInstance().localDateFormatSport(dateUtil));
        } else {
            TextView textView4 = this.mTitle;
            Intrinsics.checkNotNull(textView4);
            textView4.setText(QcDateUtil.INSTANCE.getGetInstance().localDateFormat(dateUtil));
        }
        ViewKt.gone(this.mAfter);
    }

    public final void setSportFlag(boolean z) {
        this.sportFlag = z;
    }

    public final void showCalendarView(boolean showOrNot) {
        if (showOrNot) {
            ImageView imageView = this.calendar;
            Intrinsics.checkNotNull(imageView);
            ViewKt.visible(imageView);
        } else {
            ImageView imageView2 = this.calendar;
            Intrinsics.checkNotNull(imageView2);
            ViewKt.gone(imageView2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QDateSwitchView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        initView(context);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QDateSwitchView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        initView(context);
    }
}
