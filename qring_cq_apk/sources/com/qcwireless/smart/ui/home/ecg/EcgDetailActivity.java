package com.qcwireless.smart.ui.home.ecg;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import androidx.core.widget.NestedScrollView;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.dialog.CommonDialog;
import com.qcwireless.smart.base.event.RefreshEcgListEvent;
import com.qcwireless.smart.base.utils.FileUtils;
import com.qcwireless.smart.base.utils.MoshiUtils;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.ActivityEcgDetailBinding;
import com.qcwireless.smart.databinding.LayoutTitleBarBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.base.repository.entity.QcEcgEntity;
import com.qcwireless.smart.ui.home.ecg.EcgDetailActivity;
import com.squareup.moshi.Types;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.ParameterizedType;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.androidx.viewmodel.ext.android.LifecycleOwnerExtKt;
import org.koin.core.qualifier.Qualifier;
import skin.support.content.res.SkinCompatResources;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\n\u0018\u0000 (2\u00020\u0001:\u0001)B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u000eH\u0015¢\u0006\u0004\b\u0015\u0010\u0003R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001f\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\"\u0010'\u001a\u00020 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u0006*"}, d2 = {"Lcom/qcwireless/smart/ui/home/ecg/EcgDetailActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "Landroidx/core/widget/NestedScrollView;", "nestedScrollView", "Landroid/graphics/Bitmap;", "takeScreenshot", "(Landroidx/core/widget/NestedScrollView;)Landroid/graphics/Bitmap;", "screenshot", "", "saveScreenshotToStorage", "(Landroid/graphics/Bitmap;)Ljava/lang/String;", "imagePath", "", "shareImage", "(Ljava/lang/String;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "Lcom/qcwireless/smart/databinding/ActivityEcgDetailBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityEcgDetailBinding;", "binding", "Lcom/qcwireless/smart/ui/home/ecg/EcgViewModel;", "b", "Lkotlin/Lazy;", "getViewModel", "()Lcom/qcwireless/smart/ui/home/ecg/EcgViewModel;", "viewModel", "", "c", "J", "getUnixTime", "()J", "setUnixTime", "(J)V", "unixTime", "d", "Companion", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEcgDetailActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EcgDetailActivity.kt\ncom/qcwireless/smart/ui/home/ecg/EcgDetailActivity\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n*L\n1#1,150:1\n54#2,3:151\n*S KotlinDebug\n*F\n+ 1 EcgDetailActivity.kt\ncom/qcwireless/smart/ui/home/ecg/EcgDetailActivity\n*L\n32#1:151,3\n*E\n"})
public final class EcgDetailActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityEcgDetailBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public long unixTime;

    public EcgDetailActivity() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.viewModel = LazyKt.lazy(new Function0<EcgViewModel>() { // from class: com.qcwireless.smart.ui.home.ecg.EcgDetailActivity$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, com.qcwireless.smart.ui.home.ecg.EcgViewModel] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final EcgViewModel invoke() {
                return LifecycleOwnerExtKt.getViewModel(this, Reflection.getOrCreateKotlinClass(EcgViewModel.class), qualifier, b);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final EcgViewModel getViewModel() {
        return (EcgViewModel) this.viewModel.getValue();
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$4$lambda$2$lambda$0(EcgDetailActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ActivityEcgDetailBinding activityEcgDetailBinding = this$0.binding;
        if (activityEcgDetailBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityEcgDetailBinding = null;
        }
        NestedScrollView nestScrollView = activityEcgDetailBinding.d;
        Intrinsics.checkNotNullExpressionValue(nestScrollView, "nestScrollView");
        this$0.shareImage(this$0.saveScreenshotToStorage(this$0.takeScreenshot(nestScrollView)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$4$lambda$2$lambda$1(final EcgDetailActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        CommonDialog.Builder builder = new CommonDialog.Builder();
        String string = this$0.getString(R.string.qc_text_46);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        CommonDialog.Builder confirmMessage = builder.setConfirmMessage(string);
        String string2 = this$0.getString(R.string.qc_text_47);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        CommonDialog.Builder cancelMessage = confirmMessage.setCancelMessage(string2);
        String string3 = this$0.getString(R.string.ecg_text_30);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        CommonDialog commonDialogBuild = cancelMessage.setContent(string3).build();
        commonDialogBuild.show(this$0.getSupportFragmentManager(), "delete_data");
        commonDialogBuild.setOnConfirmListener(new Function1<View, Unit>() { // from class: com.qcwireless.smart.ui.home.ecg.EcgDetailActivity$setupViews$1$1$2$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(View view2) {
                invoke2(view2);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull View it) {
                Intrinsics.checkNotNullParameter(it, "it");
                this.this$0.getViewModel().deleteByDeviceAndDate(this.this$0.getUnixTime());
                EventBus.getDefault().post(new RefreshEcgListEvent());
                this.this$0.finish();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$4$lambda$3(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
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

    public final long getUnixTime() {
        return this.unixTime;
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityEcgDetailBinding activityEcgDetailBindingInflate = ActivityEcgDetailBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityEcgDetailBindingInflate, "inflate(...)");
        this.binding = activityEcgDetailBindingInflate;
        if (activityEcgDetailBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityEcgDetailBindingInflate = null;
        }
        ConstraintLayout root = activityEcgDetailBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
    }

    public final void setUnixTime(long j) {
        this.unixTime = j;
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    @SuppressLint({"SetTextI18n"})
    public void setupViews() {
        super.setupViews();
        this.unixTime = getIntent().getLongExtra("data_unix_time", 0L);
        final ActivityEcgDetailBinding activityEcgDetailBinding = this.binding;
        if (activityEcgDetailBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityEcgDetailBinding = null;
        }
        activityEcgDetailBinding.e.h.setText(getString(R.string.ecg_text_14));
        LayoutTitleBarBinding layoutTitleBarBinding = activityEcgDetailBinding.e;
        ViewKt.visible(layoutTitleBarBinding.f);
        layoutTitleBarBinding.f.setImageResource(R.mipmap.ic_delete_history);
        ViewKt.visible(layoutTitleBarBinding.c);
        layoutTitleBarBinding.c.setImageResource(R.mipmap.ic_ecg_page_share);
        layoutTitleBarBinding.c.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.l6.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EcgDetailActivity.setupViews$lambda$4$lambda$2$lambda$0(this.a, view);
            }
        });
        layoutTitleBarBinding.f.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.l6.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EcgDetailActivity.setupViews$lambda$4$lambda$2$lambda$1(this.a, view);
            }
        });
        MutableLiveData<QcEcgEntity> ecgDetailLD = getViewModel().getEcgDetailLD();
        final Function1<QcEcgEntity, Unit> function1 = new Function1<QcEcgEntity, Unit>() { // from class: com.qcwireless.smart.ui.home.ecg.EcgDetailActivity$setupViews$1$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(QcEcgEntity qcEcgEntity) {
                invoke2(qcEcgEntity);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(QcEcgEntity qcEcgEntity) {
                activityEcgDetailBinding.g.setText(qcEcgEntity.getDateStr());
                activityEcgDetailBinding.f.setText(this.getString(R.string.qc_text_379) + " " + qcEcgEntity.getAvgHeart() + " " + this.getString(R.string.qc_text_89));
                MoshiUtils moshiUtils = MoshiUtils.a;
                String dataList = qcEcgEntity.getDataList();
                ParameterizedType parameterizedTypeNewParameterizedType = Types.newParameterizedType(List.class, Float.class);
                Intrinsics.checkNotNullExpressionValue(parameterizedTypeNewParameterizedType, "newParameterizedType(...)");
                List<Float> arrayList = (List) moshiUtils.fromJson(dataList, parameterizedTypeNewParameterizedType);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                activityEcgDetailBinding.c.setDataPointList(arrayList);
                activityEcgDetailBinding.h.setText(this.getViewModel().getEcgTypeStr(qcEcgEntity.getType()));
                activityEcgDetailBinding.h.setTextColor(qcEcgEntity.getType() == 0 ? ContextCompat.getColor(this, R.color.sport_detail_heart) : ContextCompat.getColor(this, R.color.blood_oxygen_common_1));
            }
        };
        ecgDetailLD.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.l6.j
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                EcgDetailActivity.setupViews$lambda$4$lambda$3(function1, obj);
            }
        });
        getViewModel().queryEcgByUnixTime(this.unixTime);
    }
}
