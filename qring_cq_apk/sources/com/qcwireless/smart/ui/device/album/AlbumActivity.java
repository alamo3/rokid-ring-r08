package com.qcwireless.smart.ui.device.album;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.transition.Transition;
import com.elvishew.xlog.XLog;
import com.google.firebase.messaging.Constants;
import com.luck.picture.lib.basic.PictureSelectionModel;
import com.luck.picture.lib.basic.PictureSelector;
import com.luck.picture.lib.config.PictureMimeType;
import com.luck.picture.lib.config.SelectMimeType;
import com.luck.picture.lib.engine.CompressFileEngine;
import com.luck.picture.lib.engine.CropFileEngine;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.interfaces.OnKeyValueResultCallbackListener;
import com.luck.picture.lib.interfaces.OnResultCallbackListener;
import com.luck.picture.lib.style.PictureSelectorStyle;
import com.luck.picture.lib.style.SelectMainStyle;
import com.luck.picture.lib.utils.DateUtils;
import com.oudmon.ble.base.communication.CommandHandle;
import com.oudmon.ble.base.communication.ICommandResponse;
import com.oudmon.ble.base.communication.file.EbookHandle;
import com.oudmon.ble.base.communication.file.IEbookCallback;
import com.oudmon.ble.base.communication.req.SetTimeReq;
import com.oudmon.ble.base.communication.rsp.BaseRspCmd;
import com.oudmon.ble.base.communication.rsp.SetTimeRsp;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.QCApplication;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.event.BluetoothEvent;
import com.qcwireless.smart.base.event.MessageEvent;
import com.qcwireless.smart.base.glide.GlideEngine;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.ActivityAlbumBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.device.album.AlbumActivity;
import com.qcwireless.smart.ui.device.album.adapter.AlbumAdapter;
import com.qcwireless.smart.ui.device.album.bean.AlbumBean;
import com.qcwireless.smart.ui.plate.util.ImageUtils;
import com.realsil.sdk.bbpro.equalizer.EqConstants;
import com.yalantis.ucrop.UCrop;
import com.yalantis.ucrop.UCropImageEngine;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import top.zibin.luban.CompressionPredicate;
import top.zibin.luban.Luban;
import top.zibin.luban.OnNewCompressListener;
import top.zibin.luban.OnRenameListener;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001:\u0002BCB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0017\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0019\u0010\u0003J-\u0010 \u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\"H\u0017¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0006H\u0014¢\u0006\u0004\b&\u0010\u0003R\u0016\u0010*\u001a\u00020'8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010.\u001a\u00020+8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u00102\u001a\u00020/8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b0\u00101R\u001a\u00106\u001a\b\u0012\u0004\u0012\u00020\u0004038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u001a\u0010:\u001a\b\u0012\u0004\u0012\u00020\u0004078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010=\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010?\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010<R\u0016\u0010A\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010<¨\u0006D"}, d2 = {"Lcom/qcwireless/smart/ui/device/album/AlbumActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "Lcom/qcwireless/smart/ui/device/album/bean/AlbumBean;", "bean", "", "bitmapCompress", "(Lcom/qcwireless/smart/ui/device/album/bean/AlbumBean;)V", "Landroid/graphics/Bitmap;", "bitmap", "", "maxSizeBytes", "", "corner", "", "compressBitmap", "(Landroid/graphics/Bitmap;JI)[B", "imageArray", "albumToDevice", "([B)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "", "imagePath", "targetWidth", "targetHeight", "", "cornerRadius", "scaleCropAndRoundImage", "(Ljava/lang/String;IIF)Landroid/graphics/Bitmap;", "Lcom/qcwireless/smart/base/event/MessageEvent;", "messageEvent", "onMessageEvent", "(Lcom/qcwireless/smart/base/event/MessageEvent;)V", "onDestroy", "Lcom/qcwireless/smart/databinding/ActivityAlbumBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityAlbumBinding;", "binding", "Lcom/luck/picture/lib/style/PictureSelectorStyle;", "b", "Lcom/luck/picture/lib/style/PictureSelectorStyle;", "selectorStyle", "Lcom/qcwireless/smart/ui/device/album/adapter/AlbumAdapter;", "c", "Lcom/qcwireless/smart/ui/device/album/adapter/AlbumAdapter;", "adapter", "", "d", "Ljava/util/List;", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "Ljava/util/LinkedList;", "e", "Ljava/util/LinkedList;", "queue", "f", "I", "width", "g", "height", "h", "currIndex", "ImageFileCompressEngine", "ImageFileCropEngine", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AlbumActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityAlbumBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public PictureSelectorStyle selectorStyle;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public AlbumAdapter adapter;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final List data = new ArrayList();

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final LinkedList queue = new LinkedList();

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public int width = 368;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public int height = 360;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public int currIndex;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J&\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\f"}, d2 = {"Lcom/qcwireless/smart/ui/device/album/AlbumActivity$ImageFileCompressEngine;", "Lcom/luck/picture/lib/engine/CompressFileEngine;", "()V", "onStartCompress", "", "context", "Landroid/content/Context;", "source", "Ljava/util/ArrayList;", "Landroid/net/Uri;", "call", "Lcom/luck/picture/lib/interfaces/OnKeyValueResultCallbackListener;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class ImageFileCompressEngine implements CompressFileEngine {
        /* JADX INFO: Access modifiers changed from: private */
        public static final String onStartCompress$lambda$0(String str) {
            String strSubstring;
            Intrinsics.checkNotNull(str);
            int iLastIndexOf$default = StringsKt.lastIndexOf$default((CharSequence) str, ".", 0, false, 6, (Object) null);
            if (iLastIndexOf$default != -1) {
                strSubstring = str.substring(iLastIndexOf$default);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            } else {
                strSubstring = ".jpg";
            }
            return DateUtils.getCreateFileName("CMP_") + strSubstring;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean onStartCompress$lambda$1(String str) {
            return (PictureMimeType.isUrlHasImage(str) && !PictureMimeType.isHasHttp(str)) || !PictureMimeType.isUrlHasGif(str);
        }

        @Override // com.luck.picture.lib.engine.CompressFileEngine
        public void onStartCompress(@NotNull Context context, @NotNull ArrayList<Uri> source, @NotNull final OnKeyValueResultCallbackListener call) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(call, "call");
            Luban.with(context).load(source).ignoreBy(100).setRenameListener(new OnRenameListener() { // from class: com.qcwireless.smart.ui.device.album.a
                @Override // top.zibin.luban.OnRenameListener
                public final String rename(String str) {
                    return AlbumActivity.ImageFileCompressEngine.onStartCompress$lambda$0(str);
                }
            }).filter(new CompressionPredicate() { // from class: com.qcwireless.smart.ui.device.album.b
                @Override // top.zibin.luban.CompressionPredicate
                public final boolean apply(String str) {
                    return AlbumActivity.ImageFileCompressEngine.onStartCompress$lambda$1(str);
                }
            }).setCompressListener(new OnNewCompressListener() { // from class: com.qcwireless.smart.ui.device.album.AlbumActivity$ImageFileCompressEngine$onStartCompress$3
                @Override // top.zibin.luban.OnNewCompressListener
                public void onError(@NotNull String source2, @NotNull Throwable e) {
                    Intrinsics.checkNotNullParameter(source2, "source");
                    Intrinsics.checkNotNullParameter(e, "e");
                    OnKeyValueResultCallbackListener onKeyValueResultCallbackListener = call;
                    if (onKeyValueResultCallbackListener != null) {
                        onKeyValueResultCallbackListener.onCallback(source2, null);
                    }
                }

                @Override // top.zibin.luban.OnNewCompressListener
                public void onStart() {
                }

                @Override // top.zibin.luban.OnNewCompressListener
                public void onSuccess(@NotNull String source2, @NotNull File compressFile) {
                    Intrinsics.checkNotNullParameter(source2, "source");
                    Intrinsics.checkNotNullParameter(compressFile, "compressFile");
                    OnKeyValueResultCallbackListener onKeyValueResultCallbackListener = call;
                    if (onKeyValueResultCallbackListener != null) {
                        onKeyValueResultCallbackListener.onCallback(source2, compressFile.getAbsolutePath());
                    }
                }
            }).launch();
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J=\u0010\u0011\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0018¨\u0006\u001c"}, d2 = {"Lcom/qcwireless/smart/ui/device/album/AlbumActivity$ImageFileCropEngine;", "Lcom/luck/picture/lib/engine/CropFileEngine;", "", "width", "height", "<init>", "(II)V", "Landroidx/fragment/app/Fragment;", "fragment", "Landroid/net/Uri;", "srcUri", "destinationUri", "Ljava/util/ArrayList;", "", "dataSource", "requestCode", "", "onStartCrop", "(Landroidx/fragment/app/Fragment;Landroid/net/Uri;Landroid/net/Uri;Ljava/util/ArrayList;I)V", "a", "I", "getWidth", "()I", "setWidth", "(I)V", "b", "getHeight", "setHeight", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class ImageFileCropEngine implements CropFileEngine {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public int width;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public int height;

        public ImageFileCropEngine(int i, int i2) {
            this.width = i;
            this.height = i2;
        }

        public final int getHeight() {
            return this.height;
        }

        public final int getWidth() {
            return this.width;
        }

        @Override // com.luck.picture.lib.engine.CropFileEngine
        public void onStartCrop(@NotNull Fragment fragment, @NotNull Uri srcUri, @NotNull Uri destinationUri, @NotNull ArrayList<String> dataSource, int requestCode) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            Intrinsics.checkNotNullParameter(srcUri, "srcUri");
            Intrinsics.checkNotNullParameter(destinationUri, "destinationUri");
            Intrinsics.checkNotNullParameter(dataSource, "dataSource");
            UCrop.Options options = new UCrop.Options();
            options.setHideBottomControls(true);
            options.isCropDragSmoothToCenter(false);
            options.isForbidSkipMultipleCrop(true);
            options.setMaxScaleMultiplier(100.0f);
            options.withAspectRatio(this.width, this.height);
            UCrop uCropOf = UCrop.of(srcUri, destinationUri, dataSource);
            uCropOf.withOptions(options);
            uCropOf.setImageEngine(new UCropImageEngine() { // from class: com.qcwireless.smart.ui.device.album.AlbumActivity$ImageFileCropEngine$onStartCrop$1
                @Override // com.yalantis.ucrop.UCropImageEngine
                public void loadImage(@NotNull Context context, @NotNull String url, @NotNull ImageView imageView) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(url, "url");
                    Intrinsics.checkNotNullParameter(imageView, "imageView");
                    Glide.with(context).load(url).override(180, 180).into(imageView);
                }

                @Override // com.yalantis.ucrop.UCropImageEngine
                public void loadImage(@NotNull Context context, @NotNull Uri url, int maxWidth, int maxHeight, @NotNull final UCropImageEngine.OnCallbackListener<Bitmap> call) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(url, "url");
                    Intrinsics.checkNotNullParameter(call, "call");
                    Glide.with(context).asBitmap().load(url).override(maxWidth, maxHeight).into(new CustomTarget<Bitmap>() { // from class: com.qcwireless.smart.ui.device.album.AlbumActivity$ImageFileCropEngine$onStartCrop$1$loadImage$1
                        @Override // com.bumptech.glide.request.target.Target
                        public void onLoadCleared(@Nullable Drawable placeholder) {
                            UCropImageEngine.OnCallbackListener onCallbackListener = call;
                            if (onCallbackListener != null) {
                                onCallbackListener.onCall(null);
                            }
                        }

                        @Override // com.bumptech.glide.request.target.Target
                        public /* bridge */ /* synthetic */ void onResourceReady(Object obj, Transition transition) {
                            onResourceReady((Bitmap) obj, (Transition<? super Bitmap>) transition);
                        }

                        public void onResourceReady(@NotNull Bitmap resource, @Nullable Transition<? super Bitmap> transition) {
                            Intrinsics.checkNotNullParameter(resource, "resource");
                            UCropImageEngine.OnCallbackListener onCallbackListener = call;
                            if (onCallbackListener != null) {
                                onCallbackListener.onCall(resource);
                            }
                        }
                    });
                }
            });
            uCropOf.start(fragment.requireActivity(), fragment, requestCode);
        }

        public final void setHeight(int i) {
            this.height = i;
        }

        public final void setWidth(int i) {
            this.width = i;
        }
    }

    private final void albumToDevice(byte[] imageArray) {
        EbookHandle.getInstance().setCurrFileType(5);
        String str = new DateUtil().getUnixTimestamp() + ".jpg";
        if (EbookHandle.getInstance().executeFilePrepareAlbum(imageArray)) {
            EbookHandle.getInstance().cmdFileInit(str);
        } else {
            ThreadExtKt.ktxRunOnUi(this, new Function1<AlbumActivity, Unit>() { // from class: com.qcwireless.smart.ui.device.album.AlbumActivity.albumToDevice.1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(AlbumActivity albumActivity) {
                    invoke2(albumActivity);
                    return Unit.a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull AlbumActivity ktxRunOnUi) {
                    Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                    String string = ktxRunOnUi.getString(R.string.qc_text_558);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    GlobalKt.showToast$default(string, 0, 1, null);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void bitmapCompress(AlbumBean bean) {
        if (!isDialogShowing()) {
            showLoadingDialogTimeoutNotCancel(60000);
        }
        XLog.i(bean.getPath());
        Bitmap bitmapScaleAndCropImage = ImageUtils.scaleAndCropImage(bean.getPath(), this.width, this.height);
        Intrinsics.checkNotNull(bitmapScaleAndCropImage);
        albumToDevice(compressBitmap(bitmapScaleAndCropImage, 40960L, 60));
    }

    private final byte[] compressBitmap(Bitmap bitmap, long maxSizeBytes, int corner) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i = 100;
        bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        long length = byteArray.length;
        for (int i2 = 0; length > maxSizeBytes && i2 < 10; i2++) {
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            i -= 10;
            bitmap.compress(Bitmap.CompressFormat.JPEG, i, byteArrayOutputStream2);
            byteArray = byteArrayOutputStream2.toByteArray();
            length = byteArray.length;
        }
        XLog.i((((double) byteArray.length) / ((double) EqConstants.CodeIndex.REALTIME_EQ_2)) + "kb");
        Intrinsics.checkNotNull(byteArray);
        return byteArray;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$1(final AlbumActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.queue.clear();
        SelectMainStyle selectMainStyle = new SelectMainStyle();
        selectMainStyle.setSelectNumberStyle(true);
        selectMainStyle.setPreviewSelectNumberStyle(false);
        selectMainStyle.setPreviewDisplaySelectGallery(true);
        PictureSelectorStyle pictureSelectorStyle = this$0.selectorStyle;
        PictureSelectorStyle pictureSelectorStyle2 = null;
        if (pictureSelectorStyle == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectorStyle");
            pictureSelectorStyle = null;
        }
        pictureSelectorStyle.setSelectMainStyle(selectMainStyle);
        PictureSelectionModel compressEngine = PictureSelector.create((AppCompatActivity) this$0).openGallery(SelectMimeType.ofImage()).setImageEngine(GlideEngine.createGlideEngine()).setCompressEngine(new ImageFileCompressEngine());
        PictureSelectorStyle pictureSelectorStyle3 = this$0.selectorStyle;
        if (pictureSelectorStyle3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectorStyle");
        } else {
            pictureSelectorStyle2 = pictureSelectorStyle3;
        }
        compressEngine.setSelectorUIStyle(pictureSelectorStyle2).setMaxSelectNum(100).forResult(new OnResultCallbackListener<LocalMedia>() { // from class: com.qcwireless.smart.ui.device.album.AlbumActivity$setupViews$2$1
            @Override // com.luck.picture.lib.interfaces.OnResultCallbackListener
            public void onCancel() {
                this.a.data.clear();
                this.a.queue.clear();
                ActivityAlbumBinding activityAlbumBinding = this.a.binding;
                if (activityAlbumBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityAlbumBinding = null;
                }
                ViewKt.visible(activityAlbumBinding.c);
            }

            @Override // com.luck.picture.lib.interfaces.OnResultCallbackListener
            public void onResult(@NotNull ArrayList<LocalMedia> result) {
                Intrinsics.checkNotNullParameter(result, "result");
                XLog.i(result);
                ActivityAlbumBinding activityAlbumBinding = null;
                AlbumAdapter albumAdapter = null;
                if (result.size() > 0) {
                    ActivityAlbumBinding activityAlbumBinding2 = this.a.binding;
                    if (activityAlbumBinding2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityAlbumBinding2 = null;
                    }
                    ViewKt.gone(activityAlbumBinding2.c);
                    this.a.data.clear();
                    this.a.queue.clear();
                    for (LocalMedia localMedia : result) {
                        String compressPath = localMedia.getCompressPath();
                        if (compressPath == null || compressPath.length() == 0) {
                            String realPath = localMedia.getRealPath();
                            Intrinsics.checkNotNullExpressionValue(realPath, "getRealPath(...)");
                            AlbumBean albumBean = new AlbumBean(realPath, 0, 0);
                            this.a.data.add(albumBean);
                            this.a.queue.add(albumBean);
                        } else {
                            String compressPath2 = localMedia.getCompressPath();
                            Intrinsics.checkNotNullExpressionValue(compressPath2, "getCompressPath(...)");
                            AlbumBean albumBean2 = new AlbumBean(compressPath2, 0, 0);
                            this.a.data.add(albumBean2);
                            this.a.queue.add(albumBean2);
                        }
                    }
                    AlbumAdapter albumAdapter2 = this.a.adapter;
                    if (albumAdapter2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    } else {
                        albumAdapter = albumAdapter2;
                    }
                    albumAdapter.notifyDataSetChanged();
                } else {
                    this.a.data.clear();
                    this.a.queue.clear();
                    ActivityAlbumBinding activityAlbumBinding3 = this.a.binding;
                    if (activityAlbumBinding3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        activityAlbumBinding = activityAlbumBinding3;
                    }
                    ViewKt.visible(activityAlbumBinding.c);
                }
                try {
                    AlbumActivity albumActivity = this.a;
                    albumActivity.bitmapCompress((AlbumBean) CollectionsKt.removeFirst(albumActivity.queue));
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$2(AlbumActivity this$0, SetTimeRsp setTimeRsp) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        int i = setTimeRsp.y;
        this$0.width = i;
        int i2 = setTimeRsp.z;
        this$0.height = i2;
        XLog.i(i + "----" + i2);
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityAlbumBinding activityAlbumBindingInflate = ActivityAlbumBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityAlbumBindingInflate, "inflate(...)");
        this.binding = activityAlbumBindingInflate;
        if (activityAlbumBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityAlbumBindingInflate = null;
        }
        ConstraintLayout root = activityAlbumBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        QCApplication.INSTANCE.getGetInstance().setUpdating(0);
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity
    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onMessageEvent(@NotNull MessageEvent messageEvent) {
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        super.onMessageEvent(messageEvent);
        if (!(messageEvent instanceof BluetoothEvent) || ((BluetoothEvent) messageEvent).getConnect()) {
            return;
        }
        QCApplication.INSTANCE.getGetInstance().setUpdating(0);
        String string = getString(R.string.qc_text_75);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        GlobalKt.showToast$default(string, 0, 1, null);
        finish();
    }

    @NotNull
    public final Bitmap scaleCropAndRoundImage(@NotNull String imagePath, int targetWidth, int targetHeight, float cornerRadius) {
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(imagePath);
        float f = targetWidth;
        float width = bitmapDecodeFile.getWidth();
        float f2 = targetHeight;
        float height = bitmapDecodeFile.getHeight();
        float fMin = Math.min(f / width, f2 / height);
        int i = (int) (width * fMin);
        int i2 = (int) (height * fMin);
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapDecodeFile, i, i2, true);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateScaledBitmap, "createScaledBitmap(...)");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(targetWidth, targetHeight, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        int i3 = (i - targetWidth) / 2;
        int i4 = (i2 - targetHeight) / 2;
        RectF rectF = new RectF(0.0f, 0.0f, f, f2);
        Paint paint = new Paint(5);
        canvas.drawRoundRect(rectF, cornerRadius, cornerRadius, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmapCreateScaledBitmap, -i3, -i4, paint);
        return bitmapCreateBitmap;
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        super.setupViews();
        QCApplication.INSTANCE.getGetInstance().setUpdating(4);
        this.selectorStyle = new PictureSelectorStyle();
        this.adapter = new AlbumAdapter(this, this.data);
        ActivityAlbumBinding activityAlbumBinding = this.binding;
        ActivityAlbumBinding activityAlbumBinding2 = null;
        if (activityAlbumBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityAlbumBinding = null;
        }
        activityAlbumBinding.e.h.setText(getString(R.string.qc_text_574));
        activityAlbumBinding.d.setLayoutManager(new LinearLayoutManager(this));
        RecyclerView recyclerView = activityAlbumBinding.d;
        AlbumAdapter albumAdapter = this.adapter;
        if (albumAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            albumAdapter = null;
        }
        recyclerView.setAdapter(albumAdapter);
        ActivityAlbumBinding activityAlbumBinding3 = this.binding;
        if (activityAlbumBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityAlbumBinding2 = activityAlbumBinding3;
        }
        activityAlbumBinding2.b.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.h5.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AlbumActivity.setupViews$lambda$1(this.a, view);
            }
        });
        EbookHandle.getInstance().initRegister();
        EbookHandle.getInstance().clearCallback();
        EbookHandle.getInstance().registerCallback(new IEbookCallback() { // from class: com.qcwireless.smart.ui.device.album.AlbumActivity.setupViews.3
            @Override // com.oudmon.ble.base.communication.file.IEbookCallback
            public void onActionResult(int errCode) {
                XLog.i(Integer.valueOf(errCode));
            }

            @Override // com.oudmon.ble.base.communication.file.IEbookCallback
            public void onComplete() {
                try {
                    final AlbumActivity albumActivity = AlbumActivity.this;
                    ThreadExtKt.ktxRunOnUi(this, new Function1<AnonymousClass3, Unit>() { // from class: com.qcwireless.smart.ui.device.album.AlbumActivity$setupViews$3$onComplete$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(AlbumActivity.AnonymousClass3 anonymousClass3) {
                            invoke2(anonymousClass3);
                            return Unit.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull AlbumActivity.AnonymousClass3 ktxRunOnUi) {
                            Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                            AlbumAdapter albumAdapter2 = null;
                            if (albumActivity.data.size() > 0) {
                                albumActivity.data.remove(0);
                                XLog.i("-----onComplete" + albumActivity.data.size());
                                if (albumActivity.data.size() == 0) {
                                    albumActivity.data.clear();
                                    ActivityAlbumBinding activityAlbumBinding4 = albumActivity.binding;
                                    if (activityAlbumBinding4 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        activityAlbumBinding4 = null;
                                    }
                                    ViewKt.visible(activityAlbumBinding4.c);
                                    albumActivity.dismissLoadingDialog();
                                    QCApplication.INSTANCE.getGetInstance().setUpdating(0);
                                }
                                AlbumAdapter albumAdapter3 = albumActivity.adapter;
                                if (albumAdapter3 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                                } else {
                                    albumAdapter2 = albumAdapter3;
                                }
                                albumAdapter2.notifyDataSetChanged();
                            } else {
                                albumActivity.data.clear();
                                albumActivity.dismissLoadingDialog();
                                AlbumAdapter albumAdapter4 = albumActivity.adapter;
                                if (albumAdapter4 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                                } else {
                                    albumAdapter2 = albumAdapter4;
                                }
                                albumAdapter2.notifyDataSetChanged();
                            }
                            XLog.i(Integer.valueOf(albumActivity.queue.size()));
                            try {
                                AlbumActivity albumActivity2 = albumActivity;
                                albumActivity2.bitmapCompress((AlbumBean) CollectionsKt.removeFirst(albumActivity2.queue));
                            } catch (Exception unused) {
                            }
                        }
                    });
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            @Override // com.oudmon.ble.base.communication.file.IEbookCallback
            public void onDeleteSuccess(int code) {
            }

            @Override // com.oudmon.ble.base.communication.file.IEbookCallback
            public void onFileNames(@NotNull ArrayList<String> fileNames) {
                Intrinsics.checkNotNullParameter(fileNames, "fileNames");
                XLog.i(fileNames);
            }

            @Override // com.oudmon.ble.base.communication.file.IEbookCallback
            public void onProgress(final float percent) {
                XLog.i(Float.valueOf(percent));
                final AlbumActivity albumActivity = AlbumActivity.this;
                ThreadExtKt.ktxRunOnUi(this, new Function1<AnonymousClass3, Unit>() { // from class: com.qcwireless.smart.ui.device.album.AlbumActivity$setupViews$3$onProgress$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(AlbumActivity.AnonymousClass3 anonymousClass3) {
                        invoke2(anonymousClass3);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull AlbumActivity.AnonymousClass3 ktxRunOnUi) {
                        Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                        AlbumBean albumBean = (AlbumBean) albumActivity.data.get(albumActivity.currIndex);
                        if (((int) percent) == 100) {
                            albumBean.setType(100);
                        } else {
                            albumBean.setType(1);
                        }
                        albumBean.setProgress((int) percent);
                        albumActivity.data.set(albumActivity.currIndex, albumBean);
                        AlbumAdapter albumAdapter2 = albumActivity.adapter;
                        if (albumAdapter2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("adapter");
                            albumAdapter2 = null;
                        }
                        albumAdapter2.notifyDataSetChanged();
                        QCApplication.INSTANCE.getGetInstance().setUpdating(4);
                    }
                });
            }
        });
        CommandHandle.getInstance().executeReqCmd(new SetTimeReq(1), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.h5.b
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public final void onDataResponse(BaseRspCmd baseRspCmd) {
                AlbumActivity.setupViews$lambda$2(this.a, (SetTimeRsp) baseRspCmd);
            }
        });
    }
}
