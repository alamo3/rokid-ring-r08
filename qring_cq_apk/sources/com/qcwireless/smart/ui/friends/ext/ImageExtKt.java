package com.qcwireless.smart.ui.friends.ext;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.ContextThemeWrapper;
import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.transition.Transition;
import com.qcwireless.smart.R;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u0084\u0001\u0010\t\u001a\u00020\n*\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u000f2#\b\u0002\u0010\u0016\u001a\u001d\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0018\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0018\u0018\u00010\u0017¢\u0006\u0002\b\u0019¢\u0006\u0002\u0010\u001a\u001a\u001c\u0010\u001b\u001a\u00020\n*\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\u0001\"\u001a\u0010\u0000\u001a\u00020\u0001X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0002\u0010\u0003\"\u0004\b\u0004\u0010\u0005\"\u001a\u0010\u0006\u001a\u00020\u0001X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\u0003\"\u0004\b\b\u0010\u0005¨\u0006\u001f"}, d2 = {"errorHolder", "", "getErrorHolder", "()I", "setErrorHolder", "(I)V", "placeHolderDefault", "getPlaceHolderDefault", "setPlaceHolderDefault", "displayImage", "", "Landroid/widget/ImageView;", "path", "", "needAnimation", "", "loadContext", "Landroid/content/Context;", "placeHolder", "errorDefault", "skipMemoryCache", "skipDiskCache", "configBlock", "Lkotlin/Function1;", "Lcom/bumptech/glide/RequestBuilder;", "Lkotlin/ExtensionFunctionType;", "(Landroid/widget/ImageView;Ljava/lang/Object;ZLandroid/content/Context;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Lkotlin/jvm/functions/Function1;)V", "loadGifFromAssets", "fileName", "", "loopCount", "app_QRingRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class ImageExtKt {
    private static int errorHolder;
    private static int placeHolderDefault;

    static {
        int i = R.drawable.default_placeholder_transparent;
        placeHolderDefault = i;
        errorHolder = i;
    }

    public static final void displayImage(@NotNull ImageView imageView, @Nullable Object obj, boolean z, @Nullable Context context, @Nullable Integer num, @Nullable Integer num2, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Function1<? super RequestBuilder<?>, ? extends RequestBuilder<?>> function1) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        if (context == null && !(imageView.getContext() instanceof Application)) {
            Context context2 = imageView.getContext();
            Activity activity = null;
            if (context2 instanceof Activity) {
                Context context3 = imageView.getContext();
                if (context3 instanceof Activity) {
                    activity = (Activity) context3;
                }
            } else if (context2 instanceof ContextThemeWrapper) {
                Context context4 = imageView.getContext();
                Intrinsics.checkNotNull(context4, "null cannot be cast to non-null type android.view.ContextThemeWrapper");
                Context baseContext = ((ContextThemeWrapper) context4).getBaseContext();
                if (baseContext instanceof Activity) {
                    activity = (Activity) baseContext;
                }
            } else if (context2 != null) {
                Context context5 = imageView.getContext();
                if (context5 instanceof Activity) {
                    activity = (Activity) context5;
                }
            }
            if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
                return;
            }
        }
        if (context == null) {
            context = imageView.getContext();
        }
        RequestBuilder requestBuilderPlaceholder = Glide.with(context).load(obj).error(num2 != null ? num2.intValue() : placeHolderDefault).placeholder(num != null ? num.intValue() : placeHolderDefault);
        Boolean bool3 = Boolean.TRUE;
        RequestBuilder requestBuilderDiskCacheStrategy = requestBuilderPlaceholder.skipMemoryCache(Intrinsics.areEqual(bool, bool3)).diskCacheStrategy(Intrinsics.areEqual(bool2, bool3) ? DiskCacheStrategy.NONE : DiskCacheStrategy.ALL);
        Intrinsics.checkNotNull(requestBuilderDiskCacheStrategy);
        if (function1 != null) {
            function1.invoke(requestBuilderDiskCacheStrategy);
        }
        if (z) {
            requestBuilderDiskCacheStrategy = requestBuilderDiskCacheStrategy.transition(DrawableTransitionOptions.withCrossFade());
            Intrinsics.checkNotNullExpressionValue(requestBuilderDiskCacheStrategy, "transition(...)");
        }
        requestBuilderDiskCacheStrategy.into(imageView);
    }

    public static final int getErrorHolder() {
        return errorHolder;
    }

    public static final int getPlaceHolderDefault() {
        return placeHolderDefault;
    }

    public static final void loadGifFromAssets(@NotNull final ImageView imageView, @NotNull String fileName, final int i) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Glide.with(imageView).asGif().load("file:///android_asset/" + fileName).into(new CustomTarget<GifDrawable>() { // from class: com.qcwireless.smart.ui.friends.ext.ImageExtKt.loadGifFromAssets.1
            @Override // com.bumptech.glide.request.target.Target
            public void onLoadCleared(@Nullable Drawable placeholder) {
            }

            @Override // com.bumptech.glide.request.target.Target
            public /* bridge */ /* synthetic */ void onResourceReady(Object obj, Transition transition) {
                onResourceReady((GifDrawable) obj, (Transition<? super GifDrawable>) transition);
            }

            public void onResourceReady(@NotNull GifDrawable resource, @Nullable Transition<? super GifDrawable> transition) {
                Intrinsics.checkNotNullParameter(resource, "resource");
                imageView.setImageDrawable(resource);
                resource.setLoopCount(i);
                resource.start();
            }
        });
    }

    public static /* synthetic */ void loadGifFromAssets$default(ImageView imageView, String str, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = -1;
        }
        loadGifFromAssets(imageView, str, i);
    }

    public static final void setErrorHolder(int i) {
        errorHolder = i;
    }

    public static final void setPlaceHolderDefault(int i) {
        placeHolderDefault = i;
    }
}
