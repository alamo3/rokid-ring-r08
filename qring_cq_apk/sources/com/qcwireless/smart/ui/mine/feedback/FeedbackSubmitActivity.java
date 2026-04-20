package com.qcwireless.smart.ui.mine.feedback;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.elvishew.xlog.XLog;
import com.google.firebase.messaging.Constants;
import com.qcwireless.smart.QJavaApplication;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.dialog.BottomDialog;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.utils.FileUtils;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.ActivityFeedbackSubmitBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.base.bean.request.user.FeedbackRequest;
import com.qcwireless.smart.ui.base.imagepicker.ImagePicker;
import com.qcwireless.smart.ui.base.imagepicker.cropper.CropImage;
import com.qcwireless.smart.ui.base.imagepicker.cropper.CropImageView;
import com.qcwireless.smart.ui.base.util.NetWorkUtils;
import com.qcwireless.smart.ui.mine.feedback.FeedbackSubmitActivity;
import com.qcwireless.smart.ui.mine.feedback.FeedbackViewModel;
import com.qcwireless.smart.ui.mine.feedback.adapter.FeedbackImagesListAdapter;
import com.qcwireless.smart.ui.mine.feedback.bean.FeedbackImageBean;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.androidx.viewmodel.ext.android.LifecycleOwnerExtKt;
import org.koin.core.qualifier.Qualifier;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u0019\u0010\n\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\f\u0010\u0003J)\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014¢\u0006\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u001a\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001c\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019R\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\"\u0010#R\u001b\u0010*\u001a\u00020%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0014\u0010.\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u001c\u00103\u001a\b\u0012\u0004\u0012\u0002000/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\"\u0010;\u001a\u0002048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u0016\u0010?\u001a\u00020<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010A\u001a\u00020<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010>¨\u0006B"}, d2 = {"Lcom/qcwireless/smart/ui/mine/feedback/FeedbackSubmitActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "", "showPictureSelectorDialog", "toCustomCamera", "toAlbum", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "", "requestCode", "resultCode", "Landroid/content/Intent;", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "onActivityResult", "(IILandroid/content/Intent;)V", "Lcom/qcwireless/smart/databinding/ActivityFeedbackSubmitBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityFeedbackSubmitBinding;", "binding", "b", "I", "typeId", "c", "feedbackId", "", "d", "Ljava/lang/String;", "content", "Lcom/qcwireless/smart/ui/mine/feedback/adapter/FeedbackImagesListAdapter;", "e", "Lcom/qcwireless/smart/ui/mine/feedback/adapter/FeedbackImagesListAdapter;", "adapter", "Lcom/qcwireless/smart/ui/mine/feedback/FeedbackViewModel;", "f", "Lkotlin/Lazy;", "getViewModel", "()Lcom/qcwireless/smart/ui/mine/feedback/FeedbackViewModel;", "viewModel", "Lcom/qcwireless/smart/ui/base/imagepicker/ImagePicker;", "g", "Lcom/qcwireless/smart/ui/base/imagepicker/ImagePicker;", "imagePicker", "", "Ljava/io/File;", "h", "Ljava/util/List;", "files", "Lcom/qcwireless/smart/ui/base/imagepicker/ImagePicker$Callback;", "i", "Lcom/qcwireless/smart/ui/base/imagepicker/ImagePicker$Callback;", "getCallback", "()Lcom/qcwireless/smart/ui/base/imagepicker/ImagePicker$Callback;", "setCallback", "(Lcom/qcwireless/smart/ui/base/imagepicker/ImagePicker$Callback;)V", "callback", "Landroid/text/InputFilter;", "j", "Landroid/text/InputFilter;", "emptyInputFilter", "k", "inputFilter", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFeedbackSubmitActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FeedbackSubmitActivity.kt\ncom/qcwireless/smart/ui/mine/feedback/FeedbackSubmitActivity\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n+ 3 TextView.kt\nandroidx/core/widget/TextViewKt\n*L\n1#1,261:1\n54#2,3:262\n58#3,23:265\n93#3,3:288\n*S KotlinDebug\n*F\n+ 1 FeedbackSubmitActivity.kt\ncom/qcwireless/smart/ui/mine/feedback/FeedbackSubmitActivity\n*L\n47#1:262,3\n128#1:265,23\n128#1:288,3\n*E\n"})
public final class FeedbackSubmitActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityFeedbackSubmitBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public int typeId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public int feedbackId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public String content = "";

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public FeedbackImagesListAdapter adapter;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final ImagePicker imagePicker;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public List files;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public ImagePicker.Callback callback;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public InputFilter emptyInputFilter;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public InputFilter inputFilter;

    public FeedbackSubmitActivity() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.viewModel = LazyKt.lazy(new Function0<FeedbackViewModel>() { // from class: com.qcwireless.smart.ui.mine.feedback.FeedbackSubmitActivity$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, com.qcwireless.smart.ui.mine.feedback.FeedbackViewModel] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final FeedbackViewModel invoke() {
                return LifecycleOwnerExtKt.getViewModel(this, Reflection.getOrCreateKotlinClass(FeedbackViewModel.class), qualifier, b);
            }
        });
        this.imagePicker = new ImagePicker();
        this.files = new ArrayList();
        this.callback = new ImagePicker.Callback() { // from class: com.qcwireless.smart.ui.mine.feedback.FeedbackSubmitActivity$callback$1
            @Override // com.qcwireless.smart.ui.base.imagepicker.ImagePicker.Callback
            public void cropConfig(@NotNull CropImage.ActivityBuilder builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                super.cropConfig(builder);
                builder.setMultiTouchEnabled(false).setGuidelines(CropImageView.Guidelines.OFF).setCropShape(CropImageView.CropShape.RECTANGLE).setAspectRatio(720, 1080);
            }

            @Override // com.qcwireless.smart.ui.base.imagepicker.ImagePicker.Callback
            public void onCropImage(@Nullable Uri imageUri) {
                if (imageUri != null) {
                    this.a.getViewModel().getImageList().add(new FeedbackImageBean(String.valueOf(imageUri.getPath()), false));
                    FeedbackImagesListAdapter feedbackImagesListAdapter = this.a.adapter;
                    ActivityFeedbackSubmitBinding activityFeedbackSubmitBinding = null;
                    if (feedbackImagesListAdapter == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("adapter");
                        feedbackImagesListAdapter = null;
                    }
                    feedbackImagesListAdapter.notifyDataSetChanged();
                    XLog.i(imageUri.getPath());
                    this.a.files.add(new File(imageUri.getPath()));
                    ActivityFeedbackSubmitBinding activityFeedbackSubmitBinding2 = this.a.binding;
                    if (activityFeedbackSubmitBinding2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        activityFeedbackSubmitBinding = activityFeedbackSubmitBinding2;
                    }
                    activityFeedbackSubmitBinding.k.setText(this.a.getViewModel().getImageList().size() + "/3");
                }
            }

            @Override // com.qcwireless.smart.ui.base.imagepicker.ImagePicker.Callback
            public void onPickImage(@Nullable Uri imageUri) {
            }
        };
        this.emptyInputFilter = new InputFilter() { // from class: com.realsil.sdk.bbpro.u7.m
            @Override // android.text.InputFilter
            public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
                return FeedbackSubmitActivity.emptyInputFilter$lambda$9(this.a, charSequence, i, i2, spanned, i3, i4);
            }
        };
        this.inputFilter = new InputFilter() { // from class: com.qcwireless.smart.ui.mine.feedback.FeedbackSubmitActivity$inputFilter$1

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public Pattern emoji = Pattern.compile("[🀀-🏿]|[🐀-\u1f7ff]|[☀-⟿]", 66);

            @Override // android.text.InputFilter
            @NotNull
            public CharSequence filter(@NotNull CharSequence source, int start, int end, @NotNull Spanned dest, int dstart, int dend) {
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(dest, "dest");
                if (!this.emoji.matcher(source).find()) {
                    return source;
                }
                String string = this.b.getString(R.string.qc_text_219);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                GlobalKt.showToast$default(string, 0, 1, null);
                return "";
            }

            public final Pattern getEmoji() {
                return this.emoji;
            }

            public final void setEmoji(Pattern pattern) {
                this.emoji = pattern;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence emptyInputFilter$lambda$9(FeedbackSubmitActivity this$0, CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (!Intrinsics.areEqual(charSequence, " ")) {
            return charSequence;
        }
        String string = this$0.getString(R.string.qc_text_219);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        GlobalKt.showToast$default(string, 0, 1, null);
        return "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FeedbackViewModel getViewModel() {
        return (FeedbackViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$2$lambda$0(ActivityFeedbackSubmitBinding this_run, final FeedbackSubmitActivity this$0, View view) throws Throwable {
        Intrinsics.checkNotNullParameter(this_run, "$this_run");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        String string = this_run.c.getText().toString();
        String string2 = this_run.m.getText().toString();
        if (!NetWorkUtils.INSTANCE.isNetworkAvailable(this$0)) {
            String string3 = this$0.getString(R.string.qc_text_223);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            GlobalKt.showToast$default(string3, 0, 1, null);
            return;
        }
        ThreadExtKt.ktxRunOnBgSingle(this_run, new Function1<ActivityFeedbackSubmitBinding, Unit>() { // from class: com.qcwireless.smart.ui.mine.feedback.FeedbackSubmitActivity$setupViews$1$1$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ActivityFeedbackSubmitBinding activityFeedbackSubmitBinding) {
                invoke2(activityFeedbackSubmitBinding);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull ActivityFeedbackSubmitBinding ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                if (NetWorkUtils.INSTANCE.isOnline()) {
                    return;
                }
                final FeedbackSubmitActivity feedbackSubmitActivity = this.this$0;
                ThreadExtKt.ktxRunOnUi(ktxRunOnBgSingle, new Function1<ActivityFeedbackSubmitBinding, Unit>() { // from class: com.qcwireless.smart.ui.mine.feedback.FeedbackSubmitActivity$setupViews$1$1$1.1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ActivityFeedbackSubmitBinding activityFeedbackSubmitBinding) {
                        invoke2(activityFeedbackSubmitBinding);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull ActivityFeedbackSubmitBinding ktxRunOnUi) {
                        Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                        String string4 = feedbackSubmitActivity.getString(R.string.qc_text_223);
                        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                        GlobalKt.showToast$default(string4, 0, 1, null);
                    }
                });
            }
        });
        if (string.length() == 0) {
            String string4 = this$0.getString(R.string.qc_text_325);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            GlobalKt.showToast$default(string4, 0, 1, null);
            return;
        }
        if (!StringsKt.contains$default((CharSequence) string, (CharSequence) "@", false, 2, (Object) null)) {
            String string5 = this$0.getString(R.string.qc_text_219);
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
            GlobalKt.showToast$default(string5, 0, 1, null);
            return;
        }
        if (string2.length() == 0) {
            String string6 = this$0.getString(R.string.qc_text_323);
            Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
            GlobalKt.showToast$default(string6, 0, 1, null);
            return;
        }
        FeedbackRequest feedbackRequest = new FeedbackRequest();
        feedbackRequest.setTypeId(this$0.typeId);
        feedbackRequest.setFeedbackId(this$0.feedbackId);
        feedbackRequest.setEmail(string);
        feedbackRequest.setContent(string2);
        if (this$0.files.size() == 0) {
            String string7 = this$0.getString(R.string.qc_text_449);
            Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
            GlobalKt.showToast$default(string7, 0, 1, null);
            return;
        }
        this$0.showLoadingDialog();
        FileUtils fileUtils = FileUtils.a;
        String str = fileUtils.getLogDirFile().getPath() + "/" + string + ".txt";
        fileUtils.copyFile(QJavaApplication.getAppLogPath(), str);
        this$0.files.add(new File(str));
        this$0.getViewModel().submitFeedback(feedbackRequest, this$0.files);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$3(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$4(FeedbackSubmitActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.getViewModel().getImageList().size() < 3) {
            this$0.showPictureSelectorDialog();
            return;
        }
        String string = this$0.getString(R.string.qc_text_328);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        GlobalKt.showToast$default(string, 0, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$5(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, com.qcwireless.smart.base.dialog.BottomDialog] */
    private final void showPictureSelectorDialog() {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        BottomDialog.Builder builder = new BottomDialog.Builder(getActivity());
        builder.setContentView(R.layout.layout_dialog_photo);
        ?? Create = builder.create();
        objectRef.element = Create;
        Create.show();
        View contentView = ((BottomDialog) objectRef.element).getContentView();
        Intrinsics.checkNotNullExpressionValue(contentView, "getContentView(...)");
        TextView textView = (TextView) contentView.findViewById(R.id.tv_take_photo);
        TextView textView2 = (TextView) contentView.findViewById(R.id.tv_take_picture);
        ((TextView) contentView.findViewById(R.id.tv_cancel)).setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.u7.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FeedbackSubmitActivity.showPictureSelectorDialog$lambda$6(objectRef, view);
            }
        });
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.u7.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FeedbackSubmitActivity.showPictureSelectorDialog$lambda$7(this.a, objectRef, view);
            }
        });
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.u7.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FeedbackSubmitActivity.showPictureSelectorDialog$lambda$8(this.a, objectRef, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void showPictureSelectorDialog$lambda$6(Ref.ObjectRef bottomDialog, View view) {
        Intrinsics.checkNotNullParameter(bottomDialog, "$bottomDialog");
        ((BottomDialog) bottomDialog.element).dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void showPictureSelectorDialog$lambda$7(FeedbackSubmitActivity this$0, Ref.ObjectRef bottomDialog, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(bottomDialog, "$bottomDialog");
        this$0.toCustomCamera();
        ((BottomDialog) bottomDialog.element).dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void showPictureSelectorDialog$lambda$8(FeedbackSubmitActivity this$0, Ref.ObjectRef bottomDialog, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(bottomDialog, "$bottomDialog");
        this$0.toAlbum();
        ((BottomDialog) bottomDialog.element).dismiss();
    }

    private final void toAlbum() {
        this.imagePicker.startGallery(this, this.callback);
    }

    private final void toCustomCamera() {
        this.imagePicker.startCamera(this, this.callback);
    }

    @NotNull
    public final ImagePicker.Callback getCallback() {
        return this.callback;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        this.imagePicker.onActivityResult(this, requestCode, resultCode, data);
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityFeedbackSubmitBinding activityFeedbackSubmitBindingInflate = ActivityFeedbackSubmitBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityFeedbackSubmitBindingInflate, "inflate(...)");
        this.binding = activityFeedbackSubmitBindingInflate;
        if (activityFeedbackSubmitBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityFeedbackSubmitBindingInflate = null;
        }
        ConstraintLayout root = activityFeedbackSubmitBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
    }

    public final void setCallback(@NotNull ImagePicker.Callback callback) {
        Intrinsics.checkNotNullParameter(callback, "<set-?>");
        this.callback = callback;
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        super.setupViews();
        try {
            Bundle extras = getIntent().getExtras();
            Intrinsics.checkNotNull(extras);
            this.typeId = extras.getInt("typeId");
            Bundle extras2 = getIntent().getExtras();
            Intrinsics.checkNotNull(extras2);
            this.feedbackId = extras2.getInt("feedbackId");
            Bundle extras3 = getIntent().getExtras();
            Intrinsics.checkNotNull(extras3);
            this.content = String.valueOf(extras3.getString("content"));
        } catch (Exception unused) {
        }
        this.imagePicker.setTitle(getString(R.string.qc_text_327));
        this.imagePicker.setCropImage(true);
        FeedbackImagesListAdapter feedbackImagesListAdapter = new FeedbackImagesListAdapter(this);
        this.adapter = feedbackImagesListAdapter;
        feedbackImagesListAdapter.setData$com_github_CymChad_brvah(getViewModel().getImageList());
        GridLayoutManager gridLayoutManager = new GridLayoutManager(getActivity(), 3);
        final ActivityFeedbackSubmitBinding activityFeedbackSubmitBinding = this.binding;
        ActivityFeedbackSubmitBinding activityFeedbackSubmitBinding2 = null;
        if (activityFeedbackSubmitBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityFeedbackSubmitBinding = null;
        }
        activityFeedbackSubmitBinding.h.h.setText(getString(R.string.qc_text_322));
        activityFeedbackSubmitBinding.h.g.setText(getString(R.string.qc_text_329));
        activityFeedbackSubmitBinding.j.setText(this.content);
        RecyclerView recyclerView = activityFeedbackSubmitBinding.g;
        FeedbackImagesListAdapter feedbackImagesListAdapter2 = this.adapter;
        if (feedbackImagesListAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            feedbackImagesListAdapter2 = null;
        }
        recyclerView.setAdapter(feedbackImagesListAdapter2);
        activityFeedbackSubmitBinding.g.setLayoutManager(gridLayoutManager);
        RecyclerView.ItemAnimator itemAnimator = activityFeedbackSubmitBinding.g.getItemAnimator();
        Intrinsics.checkNotNull(itemAnimator, "null cannot be cast to non-null type androidx.recyclerview.widget.SimpleItemAnimator");
        ((SimpleItemAnimator) itemAnimator).setSupportsChangeAnimations(false);
        ViewKt.visible(activityFeedbackSubmitBinding.h.g);
        activityFeedbackSubmitBinding.h.g.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.u7.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws Throwable {
                FeedbackSubmitActivity.setupViews$lambda$2$lambda$0(activityFeedbackSubmitBinding, this, view);
            }
        });
        EditText userFeedbackEt = activityFeedbackSubmitBinding.m;
        Intrinsics.checkNotNullExpressionValue(userFeedbackEt, "userFeedbackEt");
        userFeedbackEt.addTextChangedListener(new TextWatcher() { // from class: com.qcwireless.smart.ui.mine.feedback.FeedbackSubmitActivity$setupViews$lambda$2$$inlined$doAfterTextChanged$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(@Nullable Editable s) {
                if (activityFeedbackSubmitBinding.m.getText().length() <= 200) {
                    ActivityFeedbackSubmitBinding activityFeedbackSubmitBinding3 = activityFeedbackSubmitBinding;
                    activityFeedbackSubmitBinding3.l.setText(activityFeedbackSubmitBinding3.m.getText().length() + "/200");
                    return;
                }
                ActivityFeedbackSubmitBinding activityFeedbackSubmitBinding4 = activityFeedbackSubmitBinding;
                TextView textView = activityFeedbackSubmitBinding4.l;
                Editable text = activityFeedbackSubmitBinding4.m.getText();
                Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                textView.setText(text.subSequence(0, 200).toString());
                EditText editText = activityFeedbackSubmitBinding.m;
                Editable text2 = editText.getText();
                Intrinsics.checkNotNullExpressionValue(text2, "getText(...)");
                editText.setText(text2.subSequence(0, 200).toString());
                EditText editText2 = activityFeedbackSubmitBinding.m;
                Editable text3 = editText2.getText();
                Intrinsics.checkNotNullExpressionValue(text3, "getText(...)");
                editText2.setSelection(text3.subSequence(0, 200).toString().length());
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(@Nullable CharSequence text, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(@Nullable CharSequence text, int start, int before, int count) {
            }
        });
        activityFeedbackSubmitBinding.c.setFilters(new InputFilter[]{this.inputFilter, this.emptyInputFilter, new InputFilter.LengthFilter(60)});
        FeedbackImagesListAdapter feedbackImagesListAdapter3 = this.adapter;
        if (feedbackImagesListAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            feedbackImagesListAdapter3 = null;
        }
        LiveData<Integer> deletePosition = feedbackImagesListAdapter3.getDeletePosition();
        final Function1<Integer, Unit> function1 = new Function1<Integer, Unit>() { // from class: com.qcwireless.smart.ui.mine.feedback.FeedbackSubmitActivity.setupViews.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke2(num);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Integer num) {
                List<FeedbackImageBean> imageList = FeedbackSubmitActivity.this.getViewModel().getImageList();
                Intrinsics.checkNotNull(num);
                FeedbackImageBean feedbackImageBean = imageList.get(num.intValue());
                FeedbackSubmitActivity.this.getViewModel().getImageList().remove(feedbackImageBean);
                FeedbackSubmitActivity.this.files.remove(new File(feedbackImageBean.getPath()));
                ActivityFeedbackSubmitBinding activityFeedbackSubmitBinding3 = FeedbackSubmitActivity.this.binding;
                FeedbackImagesListAdapter feedbackImagesListAdapter4 = null;
                if (activityFeedbackSubmitBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityFeedbackSubmitBinding3 = null;
                }
                activityFeedbackSubmitBinding3.k.setText(FeedbackSubmitActivity.this.getViewModel().getImageList().size() + "/3");
                FeedbackImagesListAdapter feedbackImagesListAdapter5 = FeedbackSubmitActivity.this.adapter;
                if (feedbackImagesListAdapter5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                } else {
                    feedbackImagesListAdapter4 = feedbackImagesListAdapter5;
                }
                feedbackImagesListAdapter4.notifyDataSetChanged();
            }
        };
        deletePosition.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.u7.j
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FeedbackSubmitActivity.setupViews$lambda$3(function1, obj);
            }
        });
        ActivityFeedbackSubmitBinding activityFeedbackSubmitBinding3 = this.binding;
        if (activityFeedbackSubmitBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityFeedbackSubmitBinding2 = activityFeedbackSubmitBinding3;
        }
        activityFeedbackSubmitBinding2.b.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.u7.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FeedbackSubmitActivity.setupViews$lambda$4(this.a, view);
            }
        });
        LiveData<FeedbackViewModel.FeedBackUI> uiState = getViewModel().getUiState();
        final Function1<FeedbackViewModel.FeedBackUI, Unit> function12 = new Function1<FeedbackViewModel.FeedBackUI, Unit>() { // from class: com.qcwireless.smart.ui.mine.feedback.FeedbackSubmitActivity.setupViews.4
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(FeedbackViewModel.FeedBackUI feedBackUI) {
                invoke2(feedBackUI);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(FeedbackViewModel.FeedBackUI feedBackUI) {
                if (feedBackUI.getSuccess()) {
                    FeedbackSubmitActivity.this.dismissLoadingDialog();
                    String string = FeedbackSubmitActivity.this.getString(R.string.qc_text_330);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    GlobalKt.showToast$default(string, 0, 1, null);
                    FeedbackSubmitActivity.this.finish();
                }
            }
        };
        uiState.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.u7.l
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FeedbackSubmitActivity.setupViews$lambda$5(function12, obj);
            }
        });
    }
}
