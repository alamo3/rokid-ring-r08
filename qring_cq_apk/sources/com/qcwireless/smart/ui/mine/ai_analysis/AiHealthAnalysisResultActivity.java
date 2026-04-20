package com.qcwireless.smart.ui.mine.ai_analysis;

import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.FileProvider;
import androidx.core.widget.NestedScrollView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.elvishew.xlog.XLog;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.ktx.ViewExtKt;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.utils.FileUtils;
import com.qcwireless.smart.base.utils.MoshiUtils;
import com.qcwireless.smart.base.utils.TypeToken;
import com.qcwireless.smart.base.utils.time.Interval;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.ActivityAiHealthAnalysisResultBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.mine.ai_analysis.AiHealthAnalysisResultActivity;
import com.qcwireless.smart.ui.mine.ai_analysis.adapter.AiAnalysisAdapter;
import com.qcwireless.smart.ui.mine.ai_analysis.bean.AiAnalysisContentData;
import com.qcwireless.smart.ui.mine.ai_analysis.bean.AiDataModel;
import com.qcwireless.smart.ui.mine.ai_analysis.vm.AiHealthViewModel;
import com.squareup.moshi.JsonAdapter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.random.Random;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.androidx.viewmodel.ext.android.LifecycleOwnerExtKt;
import org.koin.core.qualifier.Qualifier;
import skin.support.content.res.SkinCompatResources;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 92\u00020\u0001:\u0001:B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\tJ\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0019\u001a\u00020\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0004H\u0015¢\u0006\u0004\b\u001b\u0010\u0003J\u0017\u0010\u001e\u001a\u0004\u0018\u00010\f2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fR\u0016\u0010#\u001a\u00020 8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010'\u001a\u00020$8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b%\u0010&R\u001b\u0010-\u001a\u00020(8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0018\u00101\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00105\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00108\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107¨\u0006;"}, d2 = {"Lcom/qcwireless/smart/ui/mine/ai_analysis/AiHealthAnalysisResultActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "", "observer", "", "result", "fillData", "(Ljava/lang/String;)V", "Landroidx/core/widget/NestedScrollView;", "nestedScrollView", "Landroid/graphics/Bitmap;", "takeScreenshot", "(Landroidx/core/widget/NestedScrollView;)Landroid/graphics/Bitmap;", "screenshot", "saveScreenshotToStorage", "(Landroid/graphics/Bitmap;)Ljava/lang/String;", "imagePath", "shareImage", "", "isFullScreen", "()Z", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "Landroid/widget/ScrollView;", "scrollView", "captureFullNestedScrollView", "(Landroid/widget/ScrollView;)Landroid/graphics/Bitmap;", "Lcom/qcwireless/smart/databinding/ActivityAiHealthAnalysisResultBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityAiHealthAnalysisResultBinding;", "binding", "Lcom/qcwireless/smart/ui/mine/ai_analysis/adapter/AiAnalysisAdapter;", "b", "Lcom/qcwireless/smart/ui/mine/ai_analysis/adapter/AiAnalysisAdapter;", "mAdapter", "Lcom/qcwireless/smart/ui/mine/ai_analysis/vm/AiHealthViewModel;", "c", "Lkotlin/Lazy;", "getViewModel", "()Lcom/qcwireless/smart/ui/mine/ai_analysis/vm/AiHealthViewModel;", "viewModel", "Lcom/qcwireless/smart/base/utils/time/Interval;", "d", "Lcom/qcwireless/smart/base/utils/time/Interval;", "interval", "Landroid/animation/ObjectAnimator;", "e", "Landroid/animation/ObjectAnimator;", "rotationAnimator", "f", "Z", "isCache", "g", "Companion", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAiHealthAnalysisResultActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AiHealthAnalysisResultActivity.kt\ncom/qcwireless/smart/ui/mine/ai_analysis/AiHealthAnalysisResultActivity\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n+ 3 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtilsKt\n+ 4 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtils\n*L\n1#1,295:1\n54#2,3:296\n99#3:299\n33#4:300\n85#4:301\n*S KotlinDebug\n*F\n+ 1 AiHealthAnalysisResultActivity.kt\ncom/qcwireless/smart/ui/mine/ai_analysis/AiHealthAnalysisResultActivity\n*L\n48#1:296,3\n135#1:299\n135#1:300\n135#1:301\n*E\n"})
public final class AiHealthAnalysisResultActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityAiHealthAnalysisResultBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public AiAnalysisAdapter mAdapter;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public Interval interval;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public ObjectAnimator rotationAnimator;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public boolean isCache;

    public AiHealthAnalysisResultActivity() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.viewModel = LazyKt.lazy(new Function0<AiHealthViewModel>() { // from class: com.qcwireless.smart.ui.mine.ai_analysis.AiHealthAnalysisResultActivity$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, com.qcwireless.smart.ui.mine.ai_analysis.vm.AiHealthViewModel] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AiHealthViewModel invoke() {
                return LifecycleOwnerExtKt.getViewModel(this, Reflection.getOrCreateKotlinClass(AiHealthViewModel.class), qualifier, b);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void captureFullNestedScrollView$lambda$8(ScrollView scrollView) {
        Intrinsics.checkNotNullParameter(scrollView, "$scrollView");
        scrollView.requestLayout();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fillData(String result) {
        ActivityAiHealthAnalysisResultBinding activityAiHealthAnalysisResultBinding = this.binding;
        if (activityAiHealthAnalysisResultBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityAiHealthAnalysisResultBinding = null;
        }
        if (result == null || result.length() == 0) {
            return;
        }
        ViewKt.gone(activityAiHealthAnalysisResultBinding.m);
        ViewKt.visible(activityAiHealthAnalysisResultBinding.l);
        ViewKt.visible(activityAiHealthAnalysisResultBinding.n);
        ObjectAnimator objectAnimator = this.rotationAnimator;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        activityAiHealthAnalysisResultBinding.e.setRotation(0.0f);
        try {
            JsonAdapter jsonAdapterAdapter = MoshiUtils.a.getMoshiBuild().adapter(new TypeToken<AiAnalysisContentData>() { // from class: com.qcwireless.smart.ui.mine.ai_analysis.AiHealthAnalysisResultActivity$fillData$lambda$7$$inlined$fromJson$1
            }.getType());
            Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "adapter(...)");
            AiAnalysisContentData aiAnalysisContentData = (AiAnalysisContentData) jsonAdapterAdapter.fromJson(result);
            List<AiDataModel> data = aiAnalysisContentData != null ? aiAnalysisContentData.getData() : null;
            if ((aiAnalysisContentData != null ? aiAnalysisContentData.getScore() : 0) < 80 && aiAnalysisContentData != null) {
                aiAnalysisContentData.setScore(Random.INSTANCE.nextInt(80, 90));
            }
            UserConfig.Companion companion = UserConfig.INSTANCE;
            companion.getInstance().setLastAnalyzeResultJson(result);
            companion.getInstance().save();
            companion.getInstance().setLastAiAnalysisScore(aiAnalysisContentData != null ? aiAnalysisContentData.getScore() : Random.INSTANCE.nextInt(80, 90));
            TextView textView = activityAiHealthAnalysisResultBinding.l;
            StringCompanionObject stringCompanionObject = StringCompanionObject.a;
            String string = getString(R.string.qc_ai_text_6);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str = String.format(string, Arrays.copyOf(new Object[]{new DateUtil().getY_M_D_H_M_S()}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            textView.setText(str);
            activityAiHealthAnalysisResultBinding.o.setText((aiAnalysisContentData != null ? Integer.valueOf(aiAnalysisContentData.getScore()) : null) + "%");
            activityAiHealthAnalysisResultBinding.f.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.r7.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AiHealthAnalysisResultActivity.fillData$lambda$7$lambda$5(this.a, view);
                }
            });
            this.mAdapter = new AiAnalysisAdapter();
            activityAiHealthAnalysisResultBinding.i.setLayoutManager(new LinearLayoutManager(this));
            RecyclerView recyclerView = activityAiHealthAnalysisResultBinding.i;
            AiAnalysisAdapter aiAnalysisAdapter = this.mAdapter;
            if (aiAnalysisAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                aiAnalysisAdapter = null;
            }
            recyclerView.setAdapter(aiAnalysisAdapter);
            activityAiHealthAnalysisResultBinding.i.setNestedScrollingEnabled(false);
            AiAnalysisAdapter aiAnalysisAdapter2 = this.mAdapter;
            if (aiAnalysisAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                aiAnalysisAdapter2 = null;
            }
            aiAnalysisAdapter2.setList(data);
            View viewInflate = LayoutInflater.from(this).inflate(R.layout.recycleview_item_ai_analysis_footer, (ViewGroup) null);
            TextView textView2 = (TextView) viewInflate.findViewById(R.id.tv_content_risk);
            TextView textView3 = (TextView) viewInflate.findViewById(R.id.tv_content_suggestion);
            TextView textView4 = (TextView) viewInflate.findViewById(R.id.tv_summarize);
            textView2.setText(aiAnalysisContentData != null ? aiAnalysisContentData.getRiskWarning() : null);
            textView3.setText(aiAnalysisContentData != null ? aiAnalysisContentData.getComprehensiveOptimization() : null);
            textView4.setText(aiAnalysisContentData != null ? aiAnalysisContentData.getSummarize() : null);
            activityAiHealthAnalysisResultBinding.g.removeAllViews();
            activityAiHealthAnalysisResultBinding.g.addView(viewInflate);
            XLog.i("AI分析成功");
            if (!this.isCache) {
                companion.getInstance().setLastAnalyzeAiTime(System.currentTimeMillis());
                companion.getInstance().save();
            }
            ViewKt.visible(activityAiHealthAnalysisResultBinding.d);
            activityAiHealthAnalysisResultBinding.d.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.r7.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AiHealthAnalysisResultActivity.fillData$lambda$7$lambda$6(this.a, view);
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
            String string2 = getString(R.string.qc_ai_text_3);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            GlobalKt.showToast$default(string2, 0, 1, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fillData$lambda$7$lambda$5(AiHealthAnalysisResultActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fillData$lambda$7$lambda$6(AiHealthAnalysisResultActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ActivityAiHealthAnalysisResultBinding activityAiHealthAnalysisResultBinding = this$0.binding;
        if (activityAiHealthAnalysisResultBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityAiHealthAnalysisResultBinding = null;
        }
        ScrollView nestScrollView = activityAiHealthAnalysisResultBinding.h;
        Intrinsics.checkNotNullExpressionValue(nestScrollView, "nestScrollView");
        Bitmap bitmapCaptureFullNestedScrollView = this$0.captureFullNestedScrollView(nestScrollView);
        if (bitmapCaptureFullNestedScrollView != null) {
            this$0.shareImage(this$0.saveScreenshotToStorage(bitmapCaptureFullNestedScrollView));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AiHealthViewModel getViewModel() {
        return (AiHealthViewModel) this.viewModel.getValue();
    }

    private final void observer() {
        AiHealthViewModel viewModel = getViewModel();
        MutableLiveData<String> analysisLD = viewModel.getAnalysisLD();
        final Function1<String, Unit> function1 = new Function1<String, Unit>() { // from class: com.qcwireless.smart.ui.mine.ai_analysis.AiHealthAnalysisResultActivity$observer$1$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String str) {
                ActivityAiHealthAnalysisResultBinding activityAiHealthAnalysisResultBinding = this.this$0.binding;
                if (activityAiHealthAnalysisResultBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityAiHealthAnalysisResultBinding = null;
                }
                activityAiHealthAnalysisResultBinding.e.clearAnimation();
                this.this$0.fillData(str);
            }
        };
        analysisLD.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.r7.g
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AiHealthAnalysisResultActivity.observer$lambda$3$lambda$0(function1, obj);
            }
        });
        MutableLiveData<Boolean> analysisFailLD = viewModel.getAnalysisFailLD();
        final Function1<Boolean, Unit> function12 = new Function1<Boolean, Unit>() { // from class: com.qcwireless.smart.ui.mine.ai_analysis.AiHealthAnalysisResultActivity$observer$1$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke2(bool);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                String string = this.this$0.getString(R.string.qc_ai_text_3);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                GlobalKt.showToast$default(string, 0, 1, null);
                this.this$0.finish();
            }
        };
        analysisFailLD.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.r7.h
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AiHealthAnalysisResultActivity.observer$lambda$3$lambda$1(function12, obj);
            }
        });
        MutableLiveData<Boolean> noTargetDataLD = viewModel.getNoTargetDataLD();
        final Function1<Boolean, Unit> function13 = new Function1<Boolean, Unit>() { // from class: com.qcwireless.smart.ui.mine.ai_analysis.AiHealthAnalysisResultActivity$observer$1$3
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke2(bool);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                String string = this.this$0.getString(R.string.qc_ai_text_9);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                GlobalKt.showToast$default(string, 0, 1, null);
                this.this$0.finish();
            }
        };
        noTargetDataLD.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.r7.i
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AiHealthAnalysisResultActivity.observer$lambda$3$lambda$2(function13, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observer$lambda$3$lambda$0(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observer$lambda$3$lambda$1(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observer$lambda$3$lambda$2(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final String saveScreenshotToStorage(Bitmap screenshot) {
        FileUtils fileUtils = FileUtils.a;
        File file = new File(fileUtils.getGuideDirFile().getAbsoluteFile(), new DateUtil().getUnixTimestamp() + System.currentTimeMillis() + ".png");
        String absolutePath = fileUtils.getGuideDirFile().getAbsoluteFile().getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        fileUtils.createDirs(absolutePath);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            screenshot.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        String absolutePath2 = file.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
        return absolutePath2;
    }

    private final void shareImage(String imagePath) {
        Uri uriForFile = FileProvider.getUriForFile(this, getPackageName() + ".imagePicker.provider", new File(imagePath));
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("image/*");
        intent.putExtra("android.intent.extra.STREAM", uriForFile);
        startActivity(Intent.createChooser(intent, "分享截图到"));
    }

    private final Bitmap takeScreenshot(NestedScrollView nestedScrollView) {
        int childCount = nestedScrollView.getChildCount();
        int height = 0;
        for (int i = 0; i < childCount; i++) {
            height += nestedScrollView.getChildAt(i).getHeight();
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(nestedScrollView.getWidth(), height, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Rect rect = new Rect(0, 0, nestedScrollView.getWidth(), height);
        Paint paint = new Paint();
        paint.setColor(SkinCompatResources.getColor(getActivity(), R.color.color_F9F9F9));
        canvas.drawRect(rect, paint);
        nestedScrollView.draw(canvas);
        return bitmapCreateBitmap;
    }

    @Nullable
    public final Bitmap captureFullNestedScrollView(@NotNull final ScrollView scrollView) {
        Intrinsics.checkNotNullParameter(scrollView, "scrollView");
        scrollView.post(new Runnable() { // from class: com.realsil.sdk.bbpro.r7.f
            @Override // java.lang.Runnable
            public final void run() {
                AiHealthAnalysisResultActivity.captureFullNestedScrollView$lambda$8(scrollView);
            }
        });
        View childAt = scrollView.getChildAt(0);
        if (childAt == null) {
            return null;
        }
        int measuredHeight = childAt.getMeasuredHeight();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(scrollView.getWidth(), measuredHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        int scrollY = scrollView.getScrollY();
        try {
            scrollView.scrollTo(0, 0);
            scrollView.measure(View.MeasureSpec.makeMeasureSpec(scrollView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824));
            scrollView.layout(0, 0, scrollView.getWidth(), measuredHeight);
            scrollView.draw(canvas);
            scrollView.scrollTo(0, scrollY);
            Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "apply(...)");
            return bitmapCreateBitmap;
        } catch (Throwable th) {
            scrollView.scrollTo(0, scrollY);
            throw th;
        }
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity
    public boolean isFullScreen() {
        return false;
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityAiHealthAnalysisResultBinding activityAiHealthAnalysisResultBindingInflate = ActivityAiHealthAnalysisResultBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityAiHealthAnalysisResultBindingInflate, "inflate(...)");
        this.binding = activityAiHealthAnalysisResultBindingInflate;
        observer();
        ActivityAiHealthAnalysisResultBinding activityAiHealthAnalysisResultBinding = this.binding;
        ActivityAiHealthAnalysisResultBinding activityAiHealthAnalysisResultBinding2 = null;
        if (activityAiHealthAnalysisResultBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityAiHealthAnalysisResultBinding = null;
        }
        ConstraintLayout root = activityAiHealthAnalysisResultBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
        ActivityAiHealthAnalysisResultBinding activityAiHealthAnalysisResultBinding3 = this.binding;
        if (activityAiHealthAnalysisResultBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityAiHealthAnalysisResultBinding2 = activityAiHealthAnalysisResultBinding3;
        }
        activityAiHealthAnalysisResultBinding2.q.setText(getString(R.string.qc_ai_text_1));
        setStatusBarBackground(R.color.color_F9F9F9);
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    @SuppressLint({"SetTextI18n"})
    public void setupViews() {
        Interval intervalFinish;
        super.setupViews();
        ActivityAiHealthAnalysisResultBinding activityAiHealthAnalysisResultBinding = null;
        if (System.currentTimeMillis() - UserConfig.INSTANCE.getInstance().getLastAnalyzeAiTime() <= 10800000) {
            ActivityAiHealthAnalysisResultBinding activityAiHealthAnalysisResultBinding2 = this.binding;
            if (activityAiHealthAnalysisResultBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityAiHealthAnalysisResultBinding = activityAiHealthAnalysisResultBinding2;
            }
            ViewKt.visible(activityAiHealthAnalysisResultBinding.p);
            this.isCache = true;
            getViewModel().getChatGptHealthDataCache();
            return;
        }
        ActivityAiHealthAnalysisResultBinding activityAiHealthAnalysisResultBinding3 = this.binding;
        if (activityAiHealthAnalysisResultBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityAiHealthAnalysisResultBinding3 = null;
        }
        ViewKt.gone(activityAiHealthAnalysisResultBinding3.p);
        ActivityAiHealthAnalysisResultBinding activityAiHealthAnalysisResultBinding4 = this.binding;
        if (activityAiHealthAnalysisResultBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityAiHealthAnalysisResultBinding4 = null;
        }
        ImageView ivAiBg = activityAiHealthAnalysisResultBinding4.e;
        Intrinsics.checkNotNullExpressionValue(ivAiBg, "ivAiBg");
        this.rotationAnimator = ViewExtKt.rotate(ivAiBg, (63 & 1) != 0 ? 1400L : 0L, (63 & 2) != 0 ? -1 : 0, (63 & 4) != 0, (63 & 8) != 0 ? null : null, (63 & 16) != 0 ? 0L : 0L, (63 & 32) == 0 ? null : null);
        Interval intervalLife$default = Interval.life$default(new Interval(0L, 100L, TimeUnit.MILLISECONDS, 0L, 0L, 16, null), this, (Lifecycle.Event) null, 2, (Object) null);
        this.interval = intervalLife$default;
        if (intervalLife$default == null || (intervalFinish = intervalLife$default.subscribe(new Function2<Interval, Long, Unit>() { // from class: com.qcwireless.smart.ui.mine.ai_analysis.AiHealthAnalysisResultActivity$setupViews$1$1
            public final void invoke(@NotNull Interval subscribe, long j) {
                Intrinsics.checkNotNullParameter(subscribe, "$this$subscribe");
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Interval interval, Long l) {
                invoke(interval, l.longValue());
                return Unit.a;
            }
        }).finish(new Function2<Interval, Long, Unit>() { // from class: com.qcwireless.smart.ui.mine.ai_analysis.AiHealthAnalysisResultActivity$setupViews$1$2
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Interval interval, Long l) {
                invoke(interval, l.longValue());
                return Unit.a;
            }

            public final void invoke(@NotNull Interval finish, long j) {
                Intrinsics.checkNotNullParameter(finish, "$this$finish");
                this.this$0.isCache = false;
                this.this$0.getViewModel().getChatGptHealthData();
            }
        })) == null) {
            return;
        }
        intervalFinish.start();
    }
}
