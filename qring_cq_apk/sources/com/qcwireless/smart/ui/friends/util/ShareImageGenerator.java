package com.qcwireless.smart.ui.friends.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.net.Uri;
import android.os.Environment;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.utils.widget.ImageFilterView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.FileProvider;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.FutureTarget;
import com.google.android.gms.common.Scopes;
import com.qcwireless.smart.R;
import com.realsil.sdk.core.bluetooth.connection.le.GattError;
import java.io.File;
import java.io.FileOutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.ExecutionException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J8\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\bJ8\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\bJC\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\bH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0011J\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u000f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0014"}, d2 = {"Lcom/qcwireless/smart/ui/friends/util/ShareImageGenerator;", "", "()V", "generateAndSaveShareImage", "Landroid/net/Uri;", "context", "Landroid/content/Context;", "name", "", Scopes.EMAIL, "ranking", "", "step", "bgUrl", "generateShareImage", "Landroid/graphics/Bitmap;", "generateShareImageNet", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveBitmapToFile", "bitmap", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nShareImageGenerator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShareImageGenerator.kt\ncom/qcwireless/smart/ui/friends/util/ShareImageGenerator\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,316:1\n1#2:317\n*E\n"})
public final class ShareImageGenerator {

    @NotNull
    public static final ShareImageGenerator INSTANCE = new ShareImageGenerator();

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.util.ShareImageGenerator$generateShareImageNet$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "Landroid/graphics/Bitmap;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.util.ShareImageGenerator$generateShareImageNet$2", f = "ShareImageGenerator.kt", i = {0, 1}, l = {138, GattError.GATT_NOT_ENCRYPTED, 148}, m = "invokeSuspend", n = {"rootView", "rootView"}, s = {"L$0", "L$0"})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bitmap>, Object> {
        final /* synthetic */ String $bgUrl;
        final /* synthetic */ Context $context;
        final /* synthetic */ String $email;
        final /* synthetic */ String $name;
        final /* synthetic */ int $ranking;
        final /* synthetic */ int $step;
        Object L$0;
        int label;

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.util.ShareImageGenerator$generateShareImageNet$2$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.friends.util.ShareImageGenerator$generateShareImageNet$2$1", f = "ShareImageGenerator.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Bitmap $bitmap;
            final /* synthetic */ ImageView $imageView;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(ImageView imageView, Bitmap bitmap, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$imageView = imageView;
                this.$bitmap = bitmap;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new AnonymousClass1(this.$imageView, this.$bitmap, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.$imageView.setImageBitmap(this.$bitmap);
                return Unit.a;
            }

            @Override // kotlin.jvm.functions.Function2
            @Nullable
            public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.util.ShareImageGenerator$generateShareImageNet$2$2, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.friends.util.ShareImageGenerator$generateShareImageNet$2$2", f = "ShareImageGenerator.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class C01672 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ ImageView $imageView;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C01672(ImageView imageView, Continuation<? super C01672> continuation) {
                super(2, continuation);
                this.$imageView = imageView;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new C01672(this.$imageView, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.$imageView.setImageResource(R.drawable.bg_user_home_default);
                return Unit.a;
            }

            @Override // kotlin.jvm.functions.Function2
            @Nullable
            public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                return ((C01672) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.util.ShareImageGenerator$generateShareImageNet$2$3, reason: invalid class name */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "Landroid/graphics/Bitmap;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.friends.util.ShareImageGenerator$generateShareImageNet$2$3", f = "ShareImageGenerator.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bitmap>, Object> {
            final /* synthetic */ Context $context;
            final /* synthetic */ ConstraintLayout $rootView;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(ConstraintLayout constraintLayout, Context context, Continuation<? super AnonymousClass3> continuation) {
                super(2, continuation);
                this.$rootView = constraintLayout;
                this.$context = context;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new AnonymousClass3(this.$rootView, this.$context, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.$rootView.measure(View.MeasureSpec.makeMeasureSpec(this.$context.getResources().getDisplayMetrics().widthPixels, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
                ConstraintLayout constraintLayout = this.$rootView;
                constraintLayout.layout(0, 0, constraintLayout.getMeasuredWidth(), this.$rootView.getMeasuredHeight());
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(this.$rootView.getMeasuredWidth(), this.$rootView.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                this.$rootView.draw(new Canvas(bitmapCreateBitmap));
                return bitmapCreateBitmap;
            }

            @Override // kotlin.jvm.functions.Function2
            @Nullable
            public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Bitmap> continuation) {
                return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Context context, String str, String str2, int i, int i2, String str3, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$name = str;
            this.$email = str2;
            this.$ranking = i;
            this.$step = i2;
            this.$bgUrl = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass2(this.$context, this.$name, this.$email, this.$ranking, this.$step, this.$bgUrl, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            ConstraintLayout constraintLayout;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    View viewInflate = LayoutInflater.from(this.$context).inflate(R.layout.view_mine_step_share, (ViewGroup) null);
                    Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
                    constraintLayout = (ConstraintLayout) viewInflate;
                    ((TextView) constraintLayout.findViewById(R.id.tv_name)).setText(this.$name);
                    ((TextView) constraintLayout.findViewById(R.id.tv_email)).setText(this.$email);
                    ((TextView) constraintLayout.findViewById(R.id.tv_ranking)).setText(String.valueOf(this.$ranking));
                    ((TextView) constraintLayout.findViewById(R.id.tv_step)).setText(String.valueOf(this.$step));
                    ImageView imageView = (ImageView) constraintLayout.findViewById(R.id.iv_bg);
                    if (this.$bgUrl.length() > 0) {
                        Bitmap bitmap = Glide.with(this.$context).asBitmap().load(this.$bgUrl).submit().get();
                        MainCoroutineDispatcher main = Dispatchers.getMain();
                        AnonymousClass1 anonymousClass1 = new AnonymousClass1(imageView, bitmap, null);
                        this.L$0 = constraintLayout;
                        this.label = 1;
                        if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        MainCoroutineDispatcher main2 = Dispatchers.getMain();
                        C01672 c01672 = new C01672(imageView, null);
                        this.L$0 = constraintLayout;
                        this.label = 2;
                        if (BuildersKt.withContext(main2, c01672, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                } else {
                    if (i != 1 && i != 2) {
                        if (i == 3) {
                            ResultKt.throwOnFailure(obj);
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    constraintLayout = (ConstraintLayout) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                MainCoroutineDispatcher main3 = Dispatchers.getMain();
                AnonymousClass3 anonymousClass3 = new AnonymousClass3(constraintLayout, this.$context, null);
                this.L$0 = null;
                this.label = 3;
                obj = BuildersKt.withContext(main3, anonymousClass3, this);
                return obj == coroutine_suspended ? coroutine_suspended : obj;
            } catch (Exception e) {
                Log.e("ShareImageGenerator", "生成图片失败", e);
                return null;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Bitmap> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    private ShareImageGenerator() {
    }

    @Nullable
    public final Uri generateAndSaveShareImage(@NotNull Context context, @NotNull String name, @NotNull String email, int ranking, int step, @NotNull String bgUrl) throws ExecutionException, InterruptedException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(bgUrl, "bgUrl");
        Bitmap bitmapGenerateShareImage = generateShareImage(context, name, email, ranking, step, bgUrl);
        if (bitmapGenerateShareImage != null) {
            return INSTANCE.saveBitmapToFile(context, bitmapGenerateShareImage);
        }
        return null;
    }

    @Nullable
    public final Bitmap generateShareImage(@NotNull Context context, @NotNull String name, @NotNull String email, int ranking, int step, @NotNull String bgUrl) throws ExecutionException, InterruptedException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(bgUrl, "bgUrl");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.view_mine_step_share, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        ConstraintLayout constraintLayout = (ConstraintLayout) viewInflate;
        ((TextView) constraintLayout.findViewById(R.id.tv_name)).setText(name);
        ((TextView) constraintLayout.findViewById(R.id.tv_email)).setText(email);
        ((TextView) constraintLayout.findViewById(R.id.tv_ranking)).setText(String.valueOf(ranking));
        ((TextView) constraintLayout.findViewById(R.id.tv_step)).setText(String.valueOf(step));
        if (bgUrl.length() > 0) {
            FutureTarget<Bitmap> futureTargetSubmit = Glide.with(context).asBitmap().load(bgUrl).submit();
            Intrinsics.checkNotNullExpressionValue(futureTargetSubmit, "submit(...)");
            ((ImageFilterView) constraintLayout.findViewById(R.id.iv_bg)).setImageBitmap(futureTargetSubmit.get());
        } else {
            ((ImageFilterView) constraintLayout.findViewById(R.id.iv_bg)).setImageResource(R.mipmap.ic_share_bg_default);
        }
        constraintLayout.measure(View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
        constraintLayout.layout(0, 0, constraintLayout.getMeasuredWidth(), constraintLayout.getMeasuredHeight());
        try {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(constraintLayout.getMeasuredWidth(), constraintLayout.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
            constraintLayout.draw(new Canvas(bitmapCreateBitmap));
            return bitmapCreateBitmap;
        } catch (Exception e) {
            Log.e("ShareImageGenerator", "生成 Bitmap 失败", e);
            return null;
        }
    }

    @Nullable
    public final Object generateShareImageNet(@NotNull Context context, @NotNull String str, @NotNull String str2, int i, int i2, @NotNull String str3, @NotNull Continuation<? super Bitmap> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(context, str, str2, i, i2, str3, null), continuation);
    }

    @Nullable
    public final Uri saveBitmapToFile(@NotNull Context context, @NotNull Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        try {
            File file = new File(context.getExternalFilesDir(Environment.DIRECTORY_PICTURES), "share_" + new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(new Date()) + ".png");
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
            fileOutputStream.close();
            return FileProvider.getUriForFile(context, context.getPackageName() + ".imagePicker.provider", file);
        } catch (Exception e) {
            Log.e("ShareImageGenerator", "保存图片失败", e);
            return null;
        }
    }
}
