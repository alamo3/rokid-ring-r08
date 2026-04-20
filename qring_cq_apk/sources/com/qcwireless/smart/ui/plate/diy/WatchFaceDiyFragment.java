package com.qcwireless.smart.ui.plate.diy;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.load.resource.bitmap.RoundedCorners;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.transition.Transition;
import com.bumptech.glide.signature.ObjectKey;
import com.elvishew.xlog.XLog;
import com.google.firebase.messaging.Constants;
import com.hjq.permissions.OnPermissionCallback;
import com.hjq.permissions.XXPermissions;
import com.liulishuo.okdownload.OkDownloadProvider;
import com.oudmon.ble.base.bluetooth.BleOperateManager;
import com.oudmon.ble.base.communication.CommandHandle;
import com.oudmon.ble.base.communication.ICommandResponse;
import com.oudmon.ble.base.communication.ILargeDataResponse;
import com.oudmon.ble.base.communication.LargeDataHandler;
import com.oudmon.ble.base.communication.req.DisplayTimeReq;
import com.oudmon.ble.base.communication.rsp.BaseRspCmd;
import com.oudmon.ble.base.communication.rsp.DisplayTimeRsp;
import com.oudmon.ble.base.communication.utils.ByteUtil;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.QCApplication;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.dialog.BottomDialog;
import com.qcwireless.smart.base.event.BluetoothEvent;
import com.qcwireless.smart.base.event.MessageEvent;
import com.qcwireless.smart.base.event.RefreshEvent;
import com.qcwireless.smart.base.permission.PermissionUtilKt;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.utils.FileUtils;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.FragmentWatchFaceDiyBinding;
import com.qcwireless.smart.ui.base.BaseFragment;
import com.qcwireless.smart.ui.base.imagepicker.ImagePicker;
import com.qcwireless.smart.ui.base.imagepicker.cropper.CropImage;
import com.qcwireless.smart.ui.base.imagepicker.cropper.CropImageView;
import com.qcwireless.smart.ui.base.repository.entity.CustomFaceEntity;
import com.qcwireless.smart.ui.base.util.NetWorkUtils;
import com.qcwireless.smart.ui.base.view.CircleFrameLayout;
import com.qcwireless.smart.ui.base.view.ColorPickerView;
import com.qcwireless.smart.ui.base.view.ConstraintRadioGroup;
import com.qcwireless.smart.ui.device.week.adapter.WeekDayAdapter;
import com.qcwireless.smart.ui.plate.adapter.WatchFaceTagAdapter;
import com.qcwireless.smart.ui.plate.bean.DiyWatchFaceSettingBean;
import com.qcwireless.smart.ui.plate.diy.DiyWatchFaceViewModel;
import com.qcwireless.smart.ui.plate.diy.WatchFaceDiyFragment;
import com.qcwireless.smart.ui.plate.util.ImageUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.androidx.viewmodel.ext.android.LifecycleOwnerExtKt;
import org.koin.core.qualifier.Qualifier;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 \u0095\u00012\u00020\u0001:\b\u0096\u0001\u0097\u0001\u0098\u0001\u0099\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ7\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J/\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001b\u0010\rJ\u000f\u0010\u001c\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001c\u0010\u0003J\u000f\u0010\u001d\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001d\u0010\u0003J\u000f\u0010\u001e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001e\u0010\u0003JG\u0010'\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020\n2\u0006\u0010#\u001a\u00020\n2\u0006\u0010$\u001a\u00020\n2\u0006\u0010%\u001a\u00020\n2\u0006\u0010&\u001a\u00020\nH\u0002¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b)\u0010\rJ?\u0010-\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\n2\u0006\u0010*\u001a\u00020\n2\u0006\u0010+\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010,\u001a\u00020\nH\u0002¢\u0006\u0004\b-\u0010.J'\u00105\u001a\u0002042\u0006\u00100\u001a\u00020/2\u0006\u00102\u001a\u0002012\u0006\u0010 \u001a\u000203H\u0002¢\u0006\u0004\b5\u00106J-\u0010<\u001a\u0004\u0018\u0001032\u0006\u00108\u001a\u0002072\b\u00109\u001a\u0004\u0018\u0001012\b\u0010;\u001a\u0004\u0018\u00010:H\u0016¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\u0006H\u0017¢\u0006\u0004\b>\u0010\u0003J)\u0010C\u001a\u00020\u00062\u0006\u0010?\u001a\u00020\n2\u0006\u0010@\u001a\u00020\n2\b\u0010B\u001a\u0004\u0018\u00010AH\u0016¢\u0006\u0004\bC\u0010DJ\u0017\u0010G\u001a\u00020\u00062\u0006\u0010F\u001a\u00020EH\u0007¢\u0006\u0004\bG\u0010HJ\u000f\u0010I\u001a\u00020\u0006H\u0016¢\u0006\u0004\bI\u0010\u0003J\u000f\u0010J\u001a\u00020\u0006H\u0016¢\u0006\u0004\bJ\u0010\u0003J\u0017\u0010K\u001a\u00020\u00062\u0006\u0010 \u001a\u000203H\u0007¢\u0006\u0004\bK\u0010LJ#\u0010P\u001a\u00020\n2\f\u0010N\u001a\b\u0012\u0004\u0012\u00020\n0M2\u0006\u0010O\u001a\u00020\n¢\u0006\u0004\bP\u0010QR\u0016\u0010U\u001a\u00020R8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bS\u0010TR\u001b\u0010[\u001a\u00020V8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bW\u0010X\u001a\u0004\bY\u0010ZR\u0016\u0010_\u001a\u00020\\8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b]\u0010^R\u0016\u0010a\u001a\u00020\\8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b`\u0010^R\u0014\u0010e\u001a\u00020b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010dR\u0016\u0010h\u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bf\u0010gR\u0016\u0010j\u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bi\u0010gR\u0016\u0010k\u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0012\u0010gR\u0016\u0010n\u001a\u00020\u00048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bl\u0010mR\u0016\u0010q\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010pR\u0016\u0010s\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010pR\u0016\u0010u\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010pR\u0016\u0010w\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010pR\u0016\u0010y\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bx\u0010pR\u0016\u0010{\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010pR\u0016\u0010}\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b|\u0010pR\u0016\u0010\u007f\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b~\u0010pR!\u0010\u0084\u0001\u001a\n\u0012\u0005\u0012\u00030\u0081\u00010\u0080\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0083\u0001R\u0018\u0010\u0086\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0085\u0001\u0010pR\u0018\u0010\u0088\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0087\u0001\u0010pR\u001f\u0010\u008b\u0001\u001a\b\u0012\u0004\u0012\u00020\n0M8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R\u0018\u0010\u008d\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008c\u0001\u0010pR)\u0010\u0094\u0001\u001a\u00030\u008e\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\u0011\u0010\u008f\u0001\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001\"\u0006\b\u0092\u0001\u0010\u0093\u0001¨\u0006\u009a\u0001"}, d2 = {"Lcom/qcwireless/smart/ui/plate/diy/WatchFaceDiyFragment;", "Lcom/qcwireless/smart/ui/base/BaseFragment;", "<init>", "()V", "Lcom/qcwireless/smart/ui/plate/bean/DiyWatchFaceSettingBean;", "it", "", "readDeviceInfo", "(Lcom/qcwireless/smart/ui/plate/bean/DiyWatchFaceSettingBean;)V", "supportPointer", "", "color", "groupButtonSelect", "(I)V", "", "path", "loadPath", "w", "h", "corner", "showPreRectImageView", "(Ljava/lang/String;Ljava/lang/String;III)V", "showNeedleRectImageView", "(Ljava/lang/String;)V", "showPreCircleImageView", "(Ljava/lang/String;Ljava/lang/String;II)V", "type", "loadDataType", "showPictureSelectorDialog", "toCustomCamera", "toAlbum", "Landroid/widget/ImageView;", "view", "imageUrl", "leftMargin", "topMargin", "width", "height", "toDevice", "addView", "(Landroid/widget/ImageView;Ljava/lang/String;IIIII)V", "colorFilter", "left", "top", "room", "moveJudge", "(IIIIII)V", "Landroid/view/MotionEvent;", "event", "Landroid/view/ViewGroup;", "parent", "Landroid/view/View;", "", "parseMargin", "(Landroid/view/MotionEvent;Landroid/view/ViewGroup;Landroid/view/View;)[I", "Landroid/view/LayoutInflater;", "inflater", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "loadDataOnce", "requestCode", "resultCode", "Landroid/content/Intent;", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "onActivityResult", "(IILandroid/content/Intent;)V", "Lcom/qcwireless/smart/base/event/MessageEvent;", "messageEvent", "onMessageEvent", "(Lcom/qcwireless/smart/base/event/MessageEvent;)V", "onResume", "onDestroy", "dragView", "(Landroid/view/View;)V", "", "intarray", "number", "getNumberThree", "([Ljava/lang/Integer;I)I", "Lcom/qcwireless/smart/databinding/FragmentWatchFaceDiyBinding;", "a", "Lcom/qcwireless/smart/databinding/FragmentWatchFaceDiyBinding;", "binding", "Lcom/qcwireless/smart/ui/plate/diy/DiyWatchFaceViewModel;", "b", "Lkotlin/Lazy;", "getDiyViewModel", "()Lcom/qcwireless/smart/ui/plate/diy/DiyWatchFaceViewModel;", "diyViewModel", "Lcom/qcwireless/smart/ui/plate/adapter/WatchFaceTagAdapter;", "c", "Lcom/qcwireless/smart/ui/plate/adapter/WatchFaceTagAdapter;", "tagAdapter", "d", "needleAdapter", "Lcom/qcwireless/smart/ui/base/imagepicker/ImagePicker;", "e", "Lcom/qcwireless/smart/ui/base/imagepicker/ImagePicker;", "imagePicker", "f", "Landroid/widget/ImageView;", "imageTime", "g", "imageBattery", "imageData", "i", "Lcom/qcwireless/smart/ui/plate/bean/DiyWatchFaceSettingBean;", "diySettingBean", "j", "I", "mXDelta", "k", "mYDelta", "l", "batteryX", "m", "batteryY", "n", "timeX", "o", "timeY", "p", "dataX", "q", "dataY", "", "Lcom/qcwireless/smart/ui/base/repository/entity/CustomFaceEntity;", "r", "Ljava/util/List;", "customizePics", "s", "radius", "t", "phoneWidth", "u", "[Ljava/lang/Integer;", "array", "v", "picLight", "Lcom/qcwireless/smart/ui/base/imagepicker/ImagePicker$Callback;", "Lcom/qcwireless/smart/ui/base/imagepicker/ImagePicker$Callback;", "getCallback", "()Lcom/qcwireless/smart/ui/base/imagepicker/ImagePicker$Callback;", "setCallback", "(Lcom/qcwireless/smart/ui/base/imagepicker/ImagePicker$Callback;)V", "callback", "x", "CameraPermissionCallback", "Companion", "MyColorPicker", "MySeekBarListener", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWatchFaceDiyFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatchFaceDiyFragment.kt\ncom/qcwireless/smart/ui/plate/diy/WatchFaceDiyFragment\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,1290:1\n54#2,3:1291\n260#3:1294\n*S KotlinDebug\n*F\n+ 1 WatchFaceDiyFragment.kt\ncom/qcwireless/smart/ui/plate/diy/WatchFaceDiyFragment\n*L\n78#1:1291,3\n612#1:1294\n*E\n"})
public final class WatchFaceDiyFragment extends BaseFragment {

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public FragmentWatchFaceDiyBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Lazy diyViewModel;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public WatchFaceTagAdapter tagAdapter;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public WatchFaceTagAdapter needleAdapter;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final ImagePicker imagePicker;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public ImageView imageTime;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public ImageView imageBattery;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public ImageView imageData;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public DiyWatchFaceSettingBean diySettingBean;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public int mXDelta;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public int mYDelta;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public int batteryX;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public int batteryY;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public int timeX;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public int timeY;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public int dataX;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public int dataY;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public List customizePics;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public int radius;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public int phoneWidth;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public Integer[] array;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public int picLight;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public ImagePicker.Callback callback;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\tH\u0016J\u001e\u0010\n\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u000b\u001a\u00020\tH\u0016¨\u0006\f"}, d2 = {"Lcom/qcwireless/smart/ui/plate/diy/WatchFaceDiyFragment$CameraPermissionCallback;", "Lcom/hjq/permissions/OnPermissionCallback;", "(Lcom/qcwireless/smart/ui/plate/diy/WatchFaceDiyFragment;)V", "onDenied", "", "permissions", "", "", "never", "", "onGranted", "all", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class CameraPermissionCallback implements OnPermissionCallback {
        public CameraPermissionCallback() {
        }

        @Override // com.hjq.permissions.OnPermissionCallback
        public void onDenied(@NotNull List<String> permissions, boolean never) {
            Intrinsics.checkNotNullParameter(permissions, "permissions");
            super.onDenied(permissions, never);
            if (never) {
                XXPermissions.startPermissionActivity(WatchFaceDiyFragment.this.getActivity(), permissions);
            }
        }

        @Override // com.hjq.permissions.OnPermissionCallback
        public void onGranted(@NotNull List<String> permissions, boolean all) {
            Intrinsics.checkNotNullParameter(permissions, "permissions");
            if (all) {
                WatchFaceDiyFragment.this.toCustomCamera();
                return;
            }
            String string = WatchFaceDiyFragment.this.getString(R.string.qc_text_77);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            GlobalKt.showToast$default(string, 0, 1, null);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"Lcom/qcwireless/smart/ui/plate/diy/WatchFaceDiyFragment$Companion;", "", "()V", "newInstance", "Lcom/qcwireless/smart/ui/plate/diy/WatchFaceDiyFragment;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final WatchFaceDiyFragment newInstance() {
            return new WatchFaceDiyFragment();
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0012\u0010\t\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\u0012\u0010\n\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\u0012\u0010\u000b\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016¨\u0006\f"}, d2 = {"Lcom/qcwireless/smart/ui/plate/diy/WatchFaceDiyFragment$MyColorPicker;", "Lcom/qcwireless/smart/ui/base/view/ColorPickerView$OnColorPickerChangeListener;", "(Lcom/qcwireless/smart/ui/plate/diy/WatchFaceDiyFragment;)V", "onColorChanged", "", "picker", "Lcom/qcwireless/smart/ui/base/view/ColorPickerView;", "color", "", "onErrorTouch", "onStartTrackingTouch", "onStopTrackingTouch", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class MyColorPicker implements ColorPickerView.OnColorPickerChangeListener {
        public MyColorPicker() {
        }

        @Override // com.qcwireless.smart.ui.base.view.ColorPickerView.OnColorPickerChangeListener
        public void onColorChanged(@Nullable ColorPickerView picker, int color) {
            ImageView imageView = WatchFaceDiyFragment.this.imageTime;
            DiyWatchFaceSettingBean diyWatchFaceSettingBean = null;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("imageTime");
                imageView = null;
            }
            imageView.setColorFilter(color);
            ImageView imageView2 = WatchFaceDiyFragment.this.imageData;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("imageData");
                imageView2 = null;
            }
            imageView2.setColorFilter(color);
            ImageView imageView3 = WatchFaceDiyFragment.this.imageBattery;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("imageBattery");
                imageView3 = null;
            }
            imageView3.setColorFilter(color);
            DiyWatchFaceSettingBean diyWatchFaceSettingBean2 = WatchFaceDiyFragment.this.diySettingBean;
            if (diyWatchFaceSettingBean2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                diyWatchFaceSettingBean2 = null;
            }
            diyWatchFaceSettingBean2.setTextColor(color);
            DiyWatchFaceSettingBean diyWatchFaceSettingBean3 = WatchFaceDiyFragment.this.diySettingBean;
            if (diyWatchFaceSettingBean3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                diyWatchFaceSettingBean3 = null;
            }
            Intrinsics.checkNotNull(picker);
            diyWatchFaceSettingBean3.setColorPickerX(picker.r);
            DiyWatchFaceSettingBean diyWatchFaceSettingBean4 = WatchFaceDiyFragment.this.diySettingBean;
            if (diyWatchFaceSettingBean4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
            } else {
                diyWatchFaceSettingBean = diyWatchFaceSettingBean4;
            }
            diyWatchFaceSettingBean.setColorPickerY(picker.s);
        }

        @Override // com.qcwireless.smart.ui.base.view.ColorPickerView.OnColorPickerChangeListener
        public void onErrorTouch(@Nullable ColorPickerView picker) {
            DiyWatchFaceViewModel diyViewModel = WatchFaceDiyFragment.this.getDiyViewModel();
            DiyWatchFaceSettingBean diyWatchFaceSettingBean = WatchFaceDiyFragment.this.diySettingBean;
            if (diyWatchFaceSettingBean == null) {
                Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                diyWatchFaceSettingBean = null;
            }
            diyViewModel.saveSetting(diyWatchFaceSettingBean);
        }

        @Override // com.qcwireless.smart.ui.base.view.ColorPickerView.OnColorPickerChangeListener
        public void onStartTrackingTouch(@Nullable ColorPickerView picker) {
        }

        @Override // com.qcwireless.smart.ui.base.view.ColorPickerView.OnColorPickerChangeListener
        public void onStopTrackingTouch(@Nullable ColorPickerView picker) {
            DiyWatchFaceViewModel diyViewModel = WatchFaceDiyFragment.this.getDiyViewModel();
            DiyWatchFaceSettingBean diyWatchFaceSettingBean = WatchFaceDiyFragment.this.diySettingBean;
            if (diyWatchFaceSettingBean == null) {
                Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                diyWatchFaceSettingBean = null;
            }
            diyViewModel.saveSetting(diyWatchFaceSettingBean);
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\"\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0012\u0010\u000b\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\u0010\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\r"}, d2 = {"Lcom/qcwireless/smart/ui/plate/diy/WatchFaceDiyFragment$MySeekBarListener;", "Landroid/widget/SeekBar$OnSeekBarChangeListener;", "(Lcom/qcwireless/smart/ui/plate/diy/WatchFaceDiyFragment;)V", "onProgressChanged", "", "seekBar", "Landroid/widget/SeekBar;", "progress", "", "fromUser", "", "onStartTrackingTouch", "onStopTrackingTouch", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class MySeekBarListener implements SeekBar.OnSeekBarChangeListener {
        public MySeekBarListener() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(@Nullable SeekBar seekBar, int progress, boolean fromUser) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(@Nullable SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(@NotNull SeekBar seekBar) {
            Intrinsics.checkNotNullParameter(seekBar, "seekBar");
            WatchFaceDiyFragment watchFaceDiyFragment = WatchFaceDiyFragment.this;
            int numberThree = watchFaceDiyFragment.getNumberThree(watchFaceDiyFragment.array, seekBar.getProgress());
            if (numberThree <= 16) {
                numberThree = 16;
            }
            WatchFaceDiyFragment.this.picLight = numberThree;
            DiyWatchFaceSettingBean diyWatchFaceSettingBean = WatchFaceDiyFragment.this.diySettingBean;
            DiyWatchFaceSettingBean diyWatchFaceSettingBean2 = null;
            if (diyWatchFaceSettingBean == null) {
                Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                diyWatchFaceSettingBean = null;
            }
            if (diyWatchFaceSettingBean.getWatchScreenType() == 2) {
                DiyWatchFaceSettingBean diyWatchFaceSettingBean3 = WatchFaceDiyFragment.this.diySettingBean;
                if (diyWatchFaceSettingBean3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                    diyWatchFaceSettingBean3 = null;
                }
                if (diyWatchFaceSettingBean3.getLocalImageUrl().length() > 0) {
                    DiyWatchFaceSettingBean diyWatchFaceSettingBean4 = WatchFaceDiyFragment.this.diySettingBean;
                    if (diyWatchFaceSettingBean4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                        diyWatchFaceSettingBean4 = null;
                    }
                    String str = "file://" + diyWatchFaceSettingBean4.getLocalImageUrl();
                    WatchFaceDiyFragment watchFaceDiyFragment2 = WatchFaceDiyFragment.this;
                    DiyWatchFaceSettingBean diyWatchFaceSettingBean5 = watchFaceDiyFragment2.diySettingBean;
                    if (diyWatchFaceSettingBean5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                        diyWatchFaceSettingBean5 = null;
                    }
                    int watchHeight = diyWatchFaceSettingBean5.getWatchHeight();
                    DiyWatchFaceSettingBean diyWatchFaceSettingBean6 = WatchFaceDiyFragment.this.diySettingBean;
                    if (diyWatchFaceSettingBean6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                    } else {
                        diyWatchFaceSettingBean2 = diyWatchFaceSettingBean6;
                    }
                    watchFaceDiyFragment2.showPreCircleImageView(str, "", watchHeight, diyWatchFaceSettingBean2.getWatchHeight());
                    return;
                }
                DiyWatchFaceSettingBean diyWatchFaceSettingBean7 = WatchFaceDiyFragment.this.diySettingBean;
                if (diyWatchFaceSettingBean7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                    diyWatchFaceSettingBean7 = null;
                }
                if (diyWatchFaceSettingBean7.getLocalDefaultImageUrl().length() <= 0) {
                    WatchFaceDiyFragment watchFaceDiyFragment3 = WatchFaceDiyFragment.this;
                    DiyWatchFaceSettingBean diyWatchFaceSettingBean8 = watchFaceDiyFragment3.diySettingBean;
                    if (diyWatchFaceSettingBean8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                        diyWatchFaceSettingBean8 = null;
                    }
                    String imageUrl = diyWatchFaceSettingBean8.getImageUrl();
                    DiyWatchFaceSettingBean diyWatchFaceSettingBean9 = WatchFaceDiyFragment.this.diySettingBean;
                    if (diyWatchFaceSettingBean9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                        diyWatchFaceSettingBean9 = null;
                    }
                    int watchHeight2 = diyWatchFaceSettingBean9.getWatchHeight();
                    DiyWatchFaceSettingBean diyWatchFaceSettingBean10 = WatchFaceDiyFragment.this.diySettingBean;
                    if (diyWatchFaceSettingBean10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                    } else {
                        diyWatchFaceSettingBean2 = diyWatchFaceSettingBean10;
                    }
                    watchFaceDiyFragment3.showPreCircleImageView(imageUrl, "", watchHeight2, diyWatchFaceSettingBean2.getWatchHeight());
                    return;
                }
                DiyWatchFaceSettingBean diyWatchFaceSettingBean11 = WatchFaceDiyFragment.this.diySettingBean;
                if (diyWatchFaceSettingBean11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                    diyWatchFaceSettingBean11 = null;
                }
                String str2 = "file://" + diyWatchFaceSettingBean11.getLocalDefaultImageUrl();
                WatchFaceDiyFragment watchFaceDiyFragment4 = WatchFaceDiyFragment.this;
                DiyWatchFaceSettingBean diyWatchFaceSettingBean12 = watchFaceDiyFragment4.diySettingBean;
                if (diyWatchFaceSettingBean12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                    diyWatchFaceSettingBean12 = null;
                }
                String localDefaultImageUrl = diyWatchFaceSettingBean12.getLocalDefaultImageUrl();
                DiyWatchFaceSettingBean diyWatchFaceSettingBean13 = WatchFaceDiyFragment.this.diySettingBean;
                if (diyWatchFaceSettingBean13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                    diyWatchFaceSettingBean13 = null;
                }
                int watchHeight3 = diyWatchFaceSettingBean13.getWatchHeight();
                DiyWatchFaceSettingBean diyWatchFaceSettingBean14 = WatchFaceDiyFragment.this.diySettingBean;
                if (diyWatchFaceSettingBean14 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                } else {
                    diyWatchFaceSettingBean2 = diyWatchFaceSettingBean14;
                }
                watchFaceDiyFragment4.showPreCircleImageView(str2, localDefaultImageUrl, watchHeight3, diyWatchFaceSettingBean2.getWatchHeight());
                return;
            }
            DiyWatchFaceSettingBean diyWatchFaceSettingBean15 = WatchFaceDiyFragment.this.diySettingBean;
            if (diyWatchFaceSettingBean15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                diyWatchFaceSettingBean15 = null;
            }
            if (diyWatchFaceSettingBean15.getLocalImageUrl().length() > 0) {
                DiyWatchFaceSettingBean diyWatchFaceSettingBean16 = WatchFaceDiyFragment.this.diySettingBean;
                if (diyWatchFaceSettingBean16 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                    diyWatchFaceSettingBean16 = null;
                }
                String str3 = "file://" + diyWatchFaceSettingBean16.getLocalImageUrl();
                WatchFaceDiyFragment watchFaceDiyFragment5 = WatchFaceDiyFragment.this;
                DiyWatchFaceSettingBean diyWatchFaceSettingBean17 = watchFaceDiyFragment5.diySettingBean;
                if (diyWatchFaceSettingBean17 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                    diyWatchFaceSettingBean17 = null;
                }
                int watchWidth = diyWatchFaceSettingBean17.getWatchWidth();
                DiyWatchFaceSettingBean diyWatchFaceSettingBean18 = WatchFaceDiyFragment.this.diySettingBean;
                if (diyWatchFaceSettingBean18 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                    diyWatchFaceSettingBean18 = null;
                }
                int watchHeight4 = diyWatchFaceSettingBean18.getWatchHeight();
                DiyWatchFaceSettingBean diyWatchFaceSettingBean19 = WatchFaceDiyFragment.this.diySettingBean;
                if (diyWatchFaceSettingBean19 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                } else {
                    diyWatchFaceSettingBean2 = diyWatchFaceSettingBean19;
                }
                watchFaceDiyFragment5.showPreRectImageView(str3, "", watchWidth, watchHeight4, diyWatchFaceSettingBean2.getRadius());
                return;
            }
            DiyWatchFaceSettingBean diyWatchFaceSettingBean20 = WatchFaceDiyFragment.this.diySettingBean;
            if (diyWatchFaceSettingBean20 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                diyWatchFaceSettingBean20 = null;
            }
            if (diyWatchFaceSettingBean20.getLocalDefaultImageUrl().length() <= 0) {
                WatchFaceDiyFragment watchFaceDiyFragment6 = WatchFaceDiyFragment.this;
                DiyWatchFaceSettingBean diyWatchFaceSettingBean21 = watchFaceDiyFragment6.diySettingBean;
                if (diyWatchFaceSettingBean21 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                    diyWatchFaceSettingBean21 = null;
                }
                String imageUrl2 = diyWatchFaceSettingBean21.getImageUrl();
                DiyWatchFaceSettingBean diyWatchFaceSettingBean22 = WatchFaceDiyFragment.this.diySettingBean;
                if (diyWatchFaceSettingBean22 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                    diyWatchFaceSettingBean22 = null;
                }
                int watchWidth2 = diyWatchFaceSettingBean22.getWatchWidth();
                DiyWatchFaceSettingBean diyWatchFaceSettingBean23 = WatchFaceDiyFragment.this.diySettingBean;
                if (diyWatchFaceSettingBean23 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                    diyWatchFaceSettingBean23 = null;
                }
                int watchHeight5 = diyWatchFaceSettingBean23.getWatchHeight();
                DiyWatchFaceSettingBean diyWatchFaceSettingBean24 = WatchFaceDiyFragment.this.diySettingBean;
                if (diyWatchFaceSettingBean24 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                } else {
                    diyWatchFaceSettingBean2 = diyWatchFaceSettingBean24;
                }
                watchFaceDiyFragment6.showPreRectImageView(imageUrl2, "", watchWidth2, watchHeight5, diyWatchFaceSettingBean2.getRadius());
                return;
            }
            DiyWatchFaceSettingBean diyWatchFaceSettingBean25 = WatchFaceDiyFragment.this.diySettingBean;
            if (diyWatchFaceSettingBean25 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                diyWatchFaceSettingBean25 = null;
            }
            String str4 = "file://" + diyWatchFaceSettingBean25.getLocalDefaultImageUrl();
            WatchFaceDiyFragment watchFaceDiyFragment7 = WatchFaceDiyFragment.this;
            DiyWatchFaceSettingBean diyWatchFaceSettingBean26 = watchFaceDiyFragment7.diySettingBean;
            if (diyWatchFaceSettingBean26 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                diyWatchFaceSettingBean26 = null;
            }
            String localDefaultImageUrl2 = diyWatchFaceSettingBean26.getLocalDefaultImageUrl();
            DiyWatchFaceSettingBean diyWatchFaceSettingBean27 = WatchFaceDiyFragment.this.diySettingBean;
            if (diyWatchFaceSettingBean27 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                diyWatchFaceSettingBean27 = null;
            }
            int watchWidth3 = diyWatchFaceSettingBean27.getWatchWidth();
            DiyWatchFaceSettingBean diyWatchFaceSettingBean28 = WatchFaceDiyFragment.this.diySettingBean;
            if (diyWatchFaceSettingBean28 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                diyWatchFaceSettingBean28 = null;
            }
            int watchHeight6 = diyWatchFaceSettingBean28.getWatchHeight();
            DiyWatchFaceSettingBean diyWatchFaceSettingBean29 = WatchFaceDiyFragment.this.diySettingBean;
            if (diyWatchFaceSettingBean29 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
            } else {
                diyWatchFaceSettingBean2 = diyWatchFaceSettingBean29;
            }
            watchFaceDiyFragment7.showPreRectImageView(str4, localDefaultImageUrl2, watchWidth3, watchHeight6, diyWatchFaceSettingBean2.getRadius());
        }
    }

    public WatchFaceDiyFragment() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.diyViewModel = LazyKt.lazy(new Function0<DiyWatchFaceViewModel>() { // from class: com.qcwireless.smart.ui.plate.diy.WatchFaceDiyFragment$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, com.qcwireless.smart.ui.plate.diy.DiyWatchFaceViewModel] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final DiyWatchFaceViewModel invoke() {
                return LifecycleOwnerExtKt.getViewModel(this, Reflection.getOrCreateKotlinClass(DiyWatchFaceViewModel.class), qualifier, b);
            }
        });
        this.imagePicker = new ImagePicker();
        this.customizePics = new ArrayList();
        this.phoneWidth = 1080;
        Integer[] numArr = new Integer[51];
        for (int i = 0; i < 51; i++) {
            numArr[i] = Integer.valueOf(i * 3);
        }
        this.array = numArr;
        this.picLight = 100;
        this.callback = new ImagePicker.Callback() { // from class: com.qcwireless.smart.ui.plate.diy.WatchFaceDiyFragment$callback$1
            @Override // com.qcwireless.smart.ui.base.imagepicker.ImagePicker.Callback
            public void cropConfig(@NotNull CropImage.ActivityBuilder builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                DiyWatchFaceSettingBean diyWatchFaceSettingBean = this.a.diySettingBean;
                DiyWatchFaceSettingBean diyWatchFaceSettingBean2 = null;
                if (diyWatchFaceSettingBean == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                    diyWatchFaceSettingBean = null;
                }
                if (diyWatchFaceSettingBean.getWatchWidth() == 0) {
                    DiyWatchFaceSettingBean diyWatchFaceSettingBean3 = this.a.diySettingBean;
                    if (diyWatchFaceSettingBean3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                        diyWatchFaceSettingBean3 = null;
                    }
                    diyWatchFaceSettingBean3.setWatchWidth(480);
                    DiyWatchFaceSettingBean diyWatchFaceSettingBean4 = this.a.diySettingBean;
                    if (diyWatchFaceSettingBean4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                        diyWatchFaceSettingBean4 = null;
                    }
                    diyWatchFaceSettingBean4.setWatchHeight(480);
                }
                DiyWatchFaceSettingBean diyWatchFaceSettingBean5 = this.a.diySettingBean;
                if (diyWatchFaceSettingBean5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                    diyWatchFaceSettingBean5 = null;
                }
                CropImage.ActivityBuilder cropShape = builder.setMultiTouchEnabled(false).setGuidelines(CropImageView.Guidelines.OFF).setCropShape(diyWatchFaceSettingBean5.getWatchScreenType() == 1 ? CropImageView.CropShape.RECTANGLE : CropImageView.CropShape.OVAL);
                DiyWatchFaceSettingBean diyWatchFaceSettingBean6 = this.a.diySettingBean;
                if (diyWatchFaceSettingBean6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                    diyWatchFaceSettingBean6 = null;
                }
                int watchWidth = diyWatchFaceSettingBean6.getWatchWidth() * 2;
                DiyWatchFaceSettingBean diyWatchFaceSettingBean7 = this.a.diySettingBean;
                if (diyWatchFaceSettingBean7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                } else {
                    diyWatchFaceSettingBean2 = diyWatchFaceSettingBean7;
                }
                cropShape.setAspectRatio(watchWidth, diyWatchFaceSettingBean2.getWatchHeight() * 2);
            }

            @Override // com.qcwireless.smart.ui.base.imagepicker.ImagePicker.Callback
            public void onCropImage(@Nullable Uri imageUri) {
                if (imageUri != null) {
                    XLog.i(String.valueOf(imageUri.getPath()));
                    DiyWatchFaceSettingBean diyWatchFaceSettingBean = this.a.diySettingBean;
                    FragmentWatchFaceDiyBinding fragmentWatchFaceDiyBinding = null;
                    if (diyWatchFaceSettingBean == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                        diyWatchFaceSettingBean = null;
                    }
                    diyWatchFaceSettingBean.setLocalImageUrl(String.valueOf(imageUri.getPath()));
                    DiyWatchFaceSettingBean diyWatchFaceSettingBean2 = this.a.diySettingBean;
                    if (diyWatchFaceSettingBean2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                        diyWatchFaceSettingBean2 = null;
                    }
                    diyWatchFaceSettingBean2.setPicLight(100);
                    this.a.picLight = 100;
                    DiyWatchFaceViewModel diyViewModel = this.a.getDiyViewModel();
                    DiyWatchFaceSettingBean diyWatchFaceSettingBean3 = this.a.diySettingBean;
                    if (diyWatchFaceSettingBean3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                        diyWatchFaceSettingBean3 = null;
                    }
                    diyViewModel.saveLightAndDataType(diyWatchFaceSettingBean3);
                    DiyWatchFaceViewModel diyViewModel2 = this.a.getDiyViewModel();
                    DiyWatchFaceSettingBean diyWatchFaceSettingBean4 = this.a.diySettingBean;
                    if (diyWatchFaceSettingBean4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                        diyWatchFaceSettingBean4 = null;
                    }
                    diyViewModel2.saveSetting(diyWatchFaceSettingBean4);
                    DiyWatchFaceSettingBean diyWatchFaceSettingBean5 = this.a.diySettingBean;
                    if (diyWatchFaceSettingBean5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                        diyWatchFaceSettingBean5 = null;
                    }
                    if (diyWatchFaceSettingBean5.getWatchScreenType() == 2) {
                        RequestBuilder<Bitmap> requestBuilderLoad = Glide.with(QCApplication.INSTANCE.getCONTEXT()).asBitmap().load(imageUri);
                        final WatchFaceDiyFragment watchFaceDiyFragment = this.a;
                        requestBuilderLoad.into(new CustomTarget<Bitmap>() { // from class: com.qcwireless.smart.ui.plate.diy.WatchFaceDiyFragment$callback$1$onCropImage$1
                            @Override // com.bumptech.glide.request.target.Target
                            public void onLoadCleared(@Nullable Drawable placeholder) {
                            }

                            @Override // com.bumptech.glide.request.target.Target
                            public /* bridge */ /* synthetic */ void onResourceReady(Object obj, Transition transition) {
                                onResourceReady((Bitmap) obj, (Transition<? super Bitmap>) transition);
                            }

                            public void onResourceReady(@NotNull Bitmap resource, @Nullable Transition<? super Bitmap> transition) {
                                Intrinsics.checkNotNullParameter(resource, "resource");
                                Bitmap bitmapMakeRoundCorner = watchFaceDiyFragment.getDiyViewModel().makeRoundCorner(resource);
                                DiyWatchFaceSettingBean diyWatchFaceSettingBean6 = watchFaceDiyFragment.diySettingBean;
                                FragmentWatchFaceDiyBinding fragmentWatchFaceDiyBinding2 = null;
                                if (diyWatchFaceSettingBean6 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                                    diyWatchFaceSettingBean6 = null;
                                }
                                int watchWidth = diyWatchFaceSettingBean6.getWatchWidth();
                                DiyWatchFaceSettingBean diyWatchFaceSettingBean7 = watchFaceDiyFragment.diySettingBean;
                                if (diyWatchFaceSettingBean7 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                                    diyWatchFaceSettingBean7 = null;
                                }
                                Bitmap bitmapScaleBitmap = ImageUtils.scaleBitmap(bitmapMakeRoundCorner, watchWidth, diyWatchFaceSettingBean7.getWatchHeight());
                                FragmentWatchFaceDiyBinding fragmentWatchFaceDiyBinding3 = watchFaceDiyFragment.binding;
                                if (fragmentWatchFaceDiyBinding3 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                                } else {
                                    fragmentWatchFaceDiyBinding2 = fragmentWatchFaceDiyBinding3;
                                }
                                fragmentWatchFaceDiyBinding2.n.setImageBitmap(bitmapScaleBitmap);
                            }
                        });
                    } else {
                        DiyWatchFaceSettingBean diyWatchFaceSettingBean6 = this.a.diySettingBean;
                        if (diyWatchFaceSettingBean6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                            diyWatchFaceSettingBean6 = null;
                        }
                        if (diyWatchFaceSettingBean6.getRadius() > 0) {
                            DiyWatchFaceSettingBean diyWatchFaceSettingBean7 = this.a.diySettingBean;
                            if (diyWatchFaceSettingBean7 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                                diyWatchFaceSettingBean7 = null;
                            }
                            XLog.i(Integer.valueOf(diyWatchFaceSettingBean7.getRadius()));
                            DiyWatchFaceSettingBean diyWatchFaceSettingBean8 = this.a.diySettingBean;
                            if (diyWatchFaceSettingBean8 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                                diyWatchFaceSettingBean8 = null;
                            }
                            RequestOptions requestOptionsBitmapTransform = RequestOptions.bitmapTransform(new RoundedCorners(diyWatchFaceSettingBean8.getRadius()));
                            Intrinsics.checkNotNullExpressionValue(requestOptionsBitmapTransform, "bitmapTransform(...)");
                            RequestBuilder<Bitmap> requestBuilderApply = Glide.with(QCApplication.INSTANCE.getCONTEXT()).asBitmap().load(imageUri).apply((BaseRequestOptions<?>) requestOptionsBitmapTransform);
                            DiyWatchFaceSettingBean diyWatchFaceSettingBean9 = this.a.diySettingBean;
                            if (diyWatchFaceSettingBean9 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                                diyWatchFaceSettingBean9 = null;
                            }
                            int watchWidth = diyWatchFaceSettingBean9.getWatchWidth();
                            DiyWatchFaceSettingBean diyWatchFaceSettingBean10 = this.a.diySettingBean;
                            if (diyWatchFaceSettingBean10 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                                diyWatchFaceSettingBean10 = null;
                            }
                            RequestBuilder requestBuilderSignature = requestBuilderApply.override(watchWidth, diyWatchFaceSettingBean10.getWatchHeight()).signature(new ObjectKey(new DateUtil().getY_M_D_H_M()));
                            final WatchFaceDiyFragment watchFaceDiyFragment2 = this.a;
                            requestBuilderSignature.into(new CustomTarget<Bitmap>() { // from class: com.qcwireless.smart.ui.plate.diy.WatchFaceDiyFragment$callback$1$onCropImage$2
                                @Override // com.bumptech.glide.request.target.Target
                                public void onLoadCleared(@Nullable Drawable placeholder) {
                                }

                                @Override // com.bumptech.glide.request.target.CustomTarget, com.bumptech.glide.request.target.Target
                                public void onLoadFailed(@Nullable Drawable errorDrawable) {
                                    super.onLoadFailed(errorDrawable);
                                }

                                @Override // com.bumptech.glide.request.target.Target
                                public /* bridge */ /* synthetic */ void onResourceReady(Object obj, Transition transition) {
                                    onResourceReady((Bitmap) obj, (Transition<? super Bitmap>) transition);
                                }

                                public void onResourceReady(@NotNull Bitmap resource, @Nullable Transition<? super Bitmap> transition) {
                                    Intrinsics.checkNotNullParameter(resource, "resource");
                                    DiyWatchFaceSettingBean diyWatchFaceSettingBean11 = watchFaceDiyFragment2.diySettingBean;
                                    FragmentWatchFaceDiyBinding fragmentWatchFaceDiyBinding2 = null;
                                    if (diyWatchFaceSettingBean11 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                                        diyWatchFaceSettingBean11 = null;
                                    }
                                    int watchWidth2 = diyWatchFaceSettingBean11.getWatchWidth();
                                    DiyWatchFaceSettingBean diyWatchFaceSettingBean12 = watchFaceDiyFragment2.diySettingBean;
                                    if (diyWatchFaceSettingBean12 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                                        diyWatchFaceSettingBean12 = null;
                                    }
                                    Bitmap bitmapScaleBitmap = ImageUtils.scaleBitmap(resource, watchWidth2, diyWatchFaceSettingBean12.getWatchHeight());
                                    FragmentWatchFaceDiyBinding fragmentWatchFaceDiyBinding3 = watchFaceDiyFragment2.binding;
                                    if (fragmentWatchFaceDiyBinding3 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    } else {
                                        fragmentWatchFaceDiyBinding2 = fragmentWatchFaceDiyBinding3;
                                    }
                                    fragmentWatchFaceDiyBinding2.n.setImageBitmap(bitmapScaleBitmap);
                                }
                            });
                        } else {
                            RequestBuilder requestBuilderCenterCrop = Glide.with(this.a.getActivity()).load(imageUri).centerCrop();
                            FragmentWatchFaceDiyBinding fragmentWatchFaceDiyBinding2 = this.a.binding;
                            if (fragmentWatchFaceDiyBinding2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                fragmentWatchFaceDiyBinding2 = null;
                            }
                            requestBuilderCenterCrop.into(fragmentWatchFaceDiyBinding2.n);
                        }
                    }
                    FragmentWatchFaceDiyBinding fragmentWatchFaceDiyBinding3 = this.a.binding;
                    if (fragmentWatchFaceDiyBinding3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentWatchFaceDiyBinding3 = null;
                    }
                    ViewKt.visible(fragmentWatchFaceDiyBinding3.r);
                    FragmentWatchFaceDiyBinding fragmentWatchFaceDiyBinding4 = this.a.binding;
                    if (fragmentWatchFaceDiyBinding4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        fragmentWatchFaceDiyBinding = fragmentWatchFaceDiyBinding4;
                    }
                    fragmentWatchFaceDiyBinding.C.setProgress(100);
                }
            }

            @Override // com.qcwireless.smart.ui.base.imagepicker.ImagePicker.Callback
            public void onPermissionDenied(int requestCode, @Nullable String[] permissions, @Nullable int[] grantResults) {
                super.onPermissionDenied(requestCode, permissions, grantResults);
                XLog.i((Object[]) permissions);
                XLog.i(grantResults);
            }

            @Override // com.qcwireless.smart.ui.base.imagepicker.ImagePicker.Callback
            public void onPickImage(@Nullable Uri imageUri) {
            }
        };
    }

    private final void addView(final ImageView view, String imageUrl, int leftMargin, int topMargin, int width, int height, int toDevice) {
        int i = getDiyViewModel().getZoom() == 1 ? 2 : 1;
        XLog.i(imageUrl);
        Glide.with(OkDownloadProvider.a).asBitmap().load(imageUrl).override(width / i, height / i).into(new CustomTarget<Bitmap>() { // from class: com.qcwireless.smart.ui.plate.diy.WatchFaceDiyFragment.addView.1
            @Override // com.bumptech.glide.request.target.Target
            public void onLoadCleared(@Nullable Drawable placeholder) {
            }

            @Override // com.bumptech.glide.request.target.Target
            public /* bridge */ /* synthetic */ void onResourceReady(Object obj, Transition transition) {
                onResourceReady((Bitmap) obj, (Transition<? super Bitmap>) transition);
            }

            public void onResourceReady(@NotNull Bitmap resource, @Nullable Transition<? super Bitmap> transition) {
                Intrinsics.checkNotNullParameter(resource, "resource");
                view.setImageBitmap(resource);
            }
        });
        FragmentWatchFaceDiyBinding fragmentWatchFaceDiyBinding = this.binding;
        FragmentWatchFaceDiyBinding fragmentWatchFaceDiyBinding2 = null;
        if (fragmentWatchFaceDiyBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentWatchFaceDiyBinding = null;
        }
        int width2 = fragmentWatchFaceDiyBinding.i.getWidth();
        FragmentWatchFaceDiyBinding fragmentWatchFaceDiyBinding3 = this.binding;
        if (fragmentWatchFaceDiyBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentWatchFaceDiyBinding3 = null;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(width2, fragmentWatchFaceDiyBinding3.i.getHeight());
        layoutParams.width = -2;
        layoutParams.height = -2;
        if (leftMargin <= getDiyViewModel().getZoom() * toDevice) {
            layoutParams.leftMargin = 0;
        } else {
            layoutParams.leftMargin = leftMargin;
        }
        if (topMargin <= toDevice * getDiyViewModel().getZoom()) {
            layoutParams.topMargin = 0;
        } else {
            layoutParams.topMargin = topMargin;
        }
        view.setLayoutParams(layoutParams);
        FragmentWatchFaceDiyBinding fragmentWatchFaceDiyBinding4 = this.binding;
        if (fragmentWatchFaceDiyBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentWatchFaceDiyBinding2 = fragmentWatchFaceDiyBinding4;
        }
        fragmentWatchFaceDiyBinding2.i.addView(view);
        dragView(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void colorFilter(int color) {
        ImageView imageView = this.imageTime;
        DiyWatchFaceSettingBean diyWatchFaceSettingBean = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageTime");
            imageView = null;
        }
        imageView.setColorFilter(color);
        ImageView imageView2 = this.imageData;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageData");
            imageView2 = null;
        }
        imageView2.setColorFilter(color);
        ImageView imageView3 = this.imageBattery;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageBattery");
            imageView3 = null;
        }
        imageView3.setColorFilter(color);
        DiyWatchFaceSettingBean diyWatchFaceSettingBean2 = this.diySettingBean;
        if (diyWatchFaceSettingBean2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
        } else {
            diyWatchFaceSettingBean = diyWatchFaceSettingBean2;
        }
        diyWatchFaceSettingBean.setTextColor(color);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean dragView$lambda$11(View view, WatchFaceDiyFragment this$0, View view2, MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(view, "$view");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        int action = motionEvent.getAction() & 255;
        if (action != 0) {
            DiyWatchFaceSettingBean diyWatchFaceSettingBean = null;
            if (action == 1) {
                view2.getParent().requestDisallowInterceptTouchEvent(false);
                Intrinsics.checkNotNull(motionEvent);
                ViewParent parent = view.getParent();
                Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                int[] margin = this$0.parseMargin(motionEvent, (ViewGroup) parent, view);
                marginLayoutParams.leftMargin = margin[0];
                marginLayoutParams.topMargin = margin[1];
                view.setLayoutParams(marginLayoutParams);
                ImageView imageView = this$0.imageTime;
                if (imageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("imageTime");
                    imageView = null;
                }
                if (Intrinsics.areEqual(view, imageView)) {
                    DiyWatchFaceSettingBean diyWatchFaceSettingBean2 = this$0.diySettingBean;
                    if (diyWatchFaceSettingBean2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                        diyWatchFaceSettingBean2 = null;
                    }
                    diyWatchFaceSettingBean2.setHourLeft(marginLayoutParams.leftMargin);
                    DiyWatchFaceSettingBean diyWatchFaceSettingBean3 = this$0.diySettingBean;
                    if (diyWatchFaceSettingBean3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                        diyWatchFaceSettingBean3 = null;
                    }
                    diyWatchFaceSettingBean3.setHourTop(marginLayoutParams.topMargin);
                } else {
                    ImageView imageView2 = this$0.imageBattery;
                    if (imageView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("imageBattery");
                        imageView2 = null;
                    }
                    if (Intrinsics.areEqual(view, imageView2)) {
                        DiyWatchFaceSettingBean diyWatchFaceSettingBean4 = this$0.diySettingBean;
                        if (diyWatchFaceSettingBean4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                            diyWatchFaceSettingBean4 = null;
                        }
                        diyWatchFaceSettingBean4.setBatteryLeft(marginLayoutParams.leftMargin);
                        DiyWatchFaceSettingBean diyWatchFaceSettingBean5 = this$0.diySettingBean;
                        if (diyWatchFaceSettingBean5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                            diyWatchFaceSettingBean5 = null;
                        }
                        diyWatchFaceSettingBean5.setBatteryTop(marginLayoutParams.topMargin);
                    } else {
                        ImageView imageView3 = this$0.imageData;
                        if (imageView3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("imageData");
                            imageView3 = null;
                        }
                        if (Intrinsics.areEqual(view, imageView3)) {
                            DiyWatchFaceSettingBean diyWatchFaceSettingBean6 = this$0.diySettingBean;
                            if (diyWatchFaceSettingBean6 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                                diyWatchFaceSettingBean6 = null;
                            }
                            diyWatchFaceSettingBean6.setDataLeft(marginLayoutParams.leftMargin);
                            DiyWatchFaceSettingBean diyWatchFaceSettingBean7 = this$0.diySettingBean;
                            if (diyWatchFaceSettingBean7 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                                diyWatchFaceSettingBean7 = null;
                            }
                            diyWatchFaceSettingBean7.setDataTop(marginLayoutParams.topMargin);
                        }
                    }
                }
                DiyWatchFaceViewModel diyViewModel = this$0.getDiyViewModel();
                DiyWatchFaceSettingBean diyWatchFaceSettingBean8 = this$0.diySettingBean;
                if (diyWatchFaceSettingBean8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                } else {
                    diyWatchFaceSettingBean = diyWatchFaceSettingBean8;
                }
                diyViewModel.saveSetting(diyWatchFaceSettingBean);
            } else if (action == 2) {
                view2.getParent().requestDisallowInterceptTouchEvent(true);
                Intrinsics.checkNotNull(motionEvent);
                ViewParent parent2 = view.getParent();
                Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type android.view.ViewGroup");
                int[] margin2 = this$0.parseMargin(motionEvent, (ViewGroup) parent2, view);
                marginLayoutParams.leftMargin = margin2[0];
                marginLayoutParams.topMargin = margin2[1];
                view.setLayoutParams(marginLayoutParams);
                ImageView imageView4 = this$0.imageTime;
                if (imageView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("imageTime");
                    imageView4 = null;
                }
                if (Intrinsics.areEqual(view, imageView4)) {
                    DiyWatchFaceSettingBean diyWatchFaceSettingBean9 = this$0.diySettingBean;
                    if (diyWatchFaceSettingBean9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                        diyWatchFaceSettingBean9 = null;
                    }
                    diyWatchFaceSettingBean9.setHourLeft(marginLayoutParams.leftMargin);
                    DiyWatchFaceSettingBean diyWatchFaceSettingBean10 = this$0.diySettingBean;
                    if (diyWatchFaceSettingBean10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                    } else {
                        diyWatchFaceSettingBean = diyWatchFaceSettingBean10;
                    }
                    diyWatchFaceSettingBean.setHourTop(marginLayoutParams.topMargin);
                } else {
                    ImageView imageView5 = this$0.imageBattery;
                    if (imageView5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("imageBattery");
                        imageView5 = null;
                    }
                    if (Intrinsics.areEqual(view, imageView5)) {
                        DiyWatchFaceSettingBean diyWatchFaceSettingBean11 = this$0.diySettingBean;
                        if (diyWatchFaceSettingBean11 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                            diyWatchFaceSettingBean11 = null;
                        }
                        diyWatchFaceSettingBean11.setBatteryLeft(marginLayoutParams.leftMargin);
                        DiyWatchFaceSettingBean diyWatchFaceSettingBean12 = this$0.diySettingBean;
                        if (diyWatchFaceSettingBean12 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                        } else {
                            diyWatchFaceSettingBean = diyWatchFaceSettingBean12;
                        }
                        diyWatchFaceSettingBean.setBatteryTop(marginLayoutParams.topMargin);
                    } else {
                        ImageView imageView6 = this$0.imageData;
                        if (imageView6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("imageData");
                            imageView6 = null;
                        }
                        if (Intrinsics.areEqual(view, imageView6)) {
                            DiyWatchFaceSettingBean diyWatchFaceSettingBean13 = this$0.diySettingBean;
                            if (diyWatchFaceSettingBean13 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                                diyWatchFaceSettingBean13 = null;
                            }
                            diyWatchFaceSettingBean13.setDataLeft(marginLayoutParams.leftMargin);
                            DiyWatchFaceSettingBean diyWatchFaceSettingBean14 = this$0.diySettingBean;
                            if (diyWatchFaceSettingBean14 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                            } else {
                                diyWatchFaceSettingBean = diyWatchFaceSettingBean14;
                            }
                            diyWatchFaceSettingBean.setDataTop(marginLayoutParams.topMargin);
                        }
                    }
                }
            }
        } else {
            this$0.mXDelta = ((int) motionEvent.getRawX()) - marginLayoutParams.leftMargin;
            this$0.mYDelta = ((int) motionEvent.getRawY()) - marginLayoutParams.topMargin;
            view2.getParent().requestDisallowInterceptTouchEvent(true);
        }
        view.bringToFront();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DiyWatchFaceViewModel getDiyViewModel() {
        return (DiyWatchFaceViewModel) this.diyViewModel.getValue();
    }

    private final void groupButtonSelect(int color) {
        int color2 = ContextCompat.getColor(getActivity(), R.color.color_FFFFFF);
        int color3 = ContextCompat.getColor(getActivity(), R.color.watch_face_diy_3);
        int color4 = ContextCompat.getColor(getActivity(), R.color.color_000000);
        int color5 = ContextCompat.getColor(getActivity(), R.color.watch_face_diy_1);
        int color6 = ContextCompat.getColor(getActivity(), R.color.watch_face_diy_2);
        int color7 = ContextCompat.getColor(getActivity(), R.color.watch_face_diy_6);
        int color8 = ContextCompat.getColor(getActivity(), R.color.watch_face_diy_5);
        FragmentWatchFaceDiyBinding fragmentWatchFaceDiyBinding = null;
        if (color == color2) {
            FragmentWatchFaceDiyBinding fragmentWatchFaceDiyBinding2 = this.binding;
            if (fragmentWatchFaceDiyBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                fragmentWatchFaceDiyBinding = fragmentWatchFaceDiyBinding2;
            }
            fragmentWatchFaceDiyBinding.u.setChecked(true);
            return;
        }
        if (color == color3) {
            FragmentWatchFaceDiyBinding fragmentWatchFaceDiyBinding3 = this.binding;
            if (fragmentWatchFaceDiyBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                fragmentWatchFaceDiyBinding = fragmentWatchFaceDiyBinding3;
            }
            fragmentWatchFaceDiyBinding.v.setChecked(true);
            return;
        }
        if (color == color4) {
            FragmentWatchFaceDiyBinding fragmentWatchFaceDiyBinding4 = this.binding;
            if (fragmentWatchFaceDiyBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                fragmentWatchFaceDiyBinding = fragmentWatchFaceDiyBinding4;
            }
            fragmentWatchFaceDiyBinding.w.setChecked(true);
            return;
        }
        if (color == color5) {
            FragmentWatchFaceDiyBinding fragmentWatchFaceDiyBinding5 = this.binding;
            if (fragmentWatchFaceDiyBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                fragmentWatchFaceDiyBinding = fragmentWatchFaceDiyBinding5;
            }
            fragmentWatchFaceDiyBinding.x.setChecked(true);
            return;
        }
        if (color == color6) {
            FragmentWatchFaceDiyBinding fragmentWatchFaceDiyBinding6 = this.binding;
            if (fragmentWatchFaceDiyBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                fragmentWatchFaceDiyBinding = fragmentWatchFaceDiyBinding6;
            }
            fragmentWatchFaceDiyBinding.y.setChecked(true);
            return;
        }
        if (color == color7) {
            FragmentWatchFaceDiyBinding fragmentWatchFaceDiyBinding7 = this.binding;
            if (fragmentWatchFaceDiyBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                fragmentWatchFaceDiyBinding = fragmentWatchFaceDiyBinding7;
            }
            fragmentWatchFaceDiyBinding.z.setChecked(true);
            return;
        }
        if (color == color8) {
            FragmentWatchFaceDiyBinding fragmentWatchFaceDiyBinding8 = this.binding;
            if (fragmentWatchFaceDiyBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                fragmentWatchFaceDiyBinding = fragmentWatchFaceDiyBinding8;
            }
            fragmentWatchFaceDiyBinding.A.setChecked(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$1(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$2(WatchFaceDiyFragment this$0, int i, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getDiyViewModel().getTagList().get(i).setCheck(!this$0.getDiyViewModel().getTagList().get(i).isCheck());
        DiyWatchFaceSettingBean diyWatchFaceSettingBean = this$0.diySettingBean;
        DiyWatchFaceSettingBean diyWatchFaceSettingBean2 = null;
        if (diyWatchFaceSettingBean == null) {
            Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
            diyWatchFaceSettingBean = null;
        }
        diyWatchFaceSettingBean.setDataType(i + 1);
        DiyWatchFaceViewModel diyViewModel = this$0.getDiyViewModel();
        DiyWatchFaceSettingBean diyWatchFaceSettingBean3 = this$0.diySettingBean;
        if (diyWatchFaceSettingBean3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
            diyWatchFaceSettingBean3 = null;
        }
        diyViewModel.initData(diyWatchFaceSettingBean3.getDataType());
        WatchFaceTagAdapter watchFaceTagAdapter = this$0.tagAdapter;
        if (watchFaceTagAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tagAdapter");
            watchFaceTagAdapter = null;
        }
        watchFaceTagAdapter.notifyDataSetChanged();
        this$0.loadDataType(i);
        DiyWatchFaceViewModel diyViewModel2 = this$0.getDiyViewModel();
        DiyWatchFaceSettingBean diyWatchFaceSettingBean4 = this$0.diySettingBean;
        if (diyWatchFaceSettingBean4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
        } else {
            diyWatchFaceSettingBean2 = diyWatchFaceSettingBean4;
        }
        diyViewModel2.saveLightAndDataType(diyWatchFaceSettingBean2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$3(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$4(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void loadDataType(int type) {
        String stepIconUrl;
        DiyWatchFaceSettingBean diyWatchFaceSettingBean = null;
        switch (type + 300) {
            case 300:
                DiyWatchFaceSettingBean diyWatchFaceSettingBean2 = this.diySettingBean;
                if (diyWatchFaceSettingBean2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                } else {
                    diyWatchFaceSettingBean = diyWatchFaceSettingBean2;
                }
                stepIconUrl = diyWatchFaceSettingBean.getStepIconUrl();
                break;
            case 301:
                DiyWatchFaceSettingBean diyWatchFaceSettingBean3 = this.diySettingBean;
                if (diyWatchFaceSettingBean3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                } else {
                    diyWatchFaceSettingBean = diyWatchFaceSettingBean3;
                }
                stepIconUrl = diyWatchFaceSettingBean.getCalorieIconUrl();
                break;
            case 302:
                DiyWatchFaceSettingBean diyWatchFaceSettingBean4 = this.diySettingBean;
                if (diyWatchFaceSettingBean4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                } else {
                    diyWatchFaceSettingBean = diyWatchFaceSettingBean4;
                }
                stepIconUrl = diyWatchFaceSettingBean.getWeatherIconUrl();
                break;
            case 303:
                DiyWatchFaceSettingBean diyWatchFaceSettingBean5 = this.diySettingBean;
                if (diyWatchFaceSettingBean5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                } else {
                    diyWatchFaceSettingBean = diyWatchFaceSettingBean5;
                }
                stepIconUrl = diyWatchFaceSettingBean.getHeartIconUrl();
                break;
            default:
                stepIconUrl = "";
                break;
        }
        Glide.with(QCApplication.INSTANCE.getCONTEXT()).asBitmap().load(stepIconUrl).into(new CustomTarget<Bitmap>() { // from class: com.qcwireless.smart.ui.plate.diy.WatchFaceDiyFragment.loadDataType.1
            @Override // com.bumptech.glide.request.target.Target
            public void onLoadCleared(@Nullable Drawable placeholder) {
            }

            @Override // com.bumptech.glide.request.target.Target
            public /* bridge */ /* synthetic */ void onResourceReady(Object obj, Transition transition) {
                onResourceReady((Bitmap) obj, (Transition<? super Bitmap>) transition);
            }

            public void onResourceReady(@NotNull Bitmap resource, @Nullable Transition<? super Bitmap> transition) {
                Intrinsics.checkNotNullParameter(resource, "resource");
                ImageView imageView = WatchFaceDiyFragment.this.imageData;
                DiyWatchFaceSettingBean diyWatchFaceSettingBean6 = null;
                if (imageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("imageData");
                    imageView = null;
                }
                imageView.setImageBitmap(resource);
                ImageView imageView2 = WatchFaceDiyFragment.this.imageData;
                if (imageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("imageData");
                    imageView2 = null;
                }
                DiyWatchFaceSettingBean diyWatchFaceSettingBean7 = WatchFaceDiyFragment.this.diySettingBean;
                if (diyWatchFaceSettingBean7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                } else {
                    diyWatchFaceSettingBean6 = diyWatchFaceSettingBean7;
                }
                imageView2.setColorFilter(diyWatchFaceSettingBean6.getTextColor());
            }
        });
    }

    private final void moveJudge(int type, int left, int top2, int w, int h, int room) {
    }

    private final int[] parseMargin(MotionEvent event, ViewGroup parent, View view) {
        int rawX = ((int) event.getRawX()) - this.mXDelta;
        int width = ((parent.getWidth() - parent.getPaddingLeft()) - parent.getPaddingRight()) - view.getWidth();
        if (rawX <= 0) {
            rawX = 0;
        } else if (rawX >= width) {
            rawX = width;
        }
        int rawY = ((int) event.getRawY()) - this.mYDelta;
        int height = ((parent.getHeight() - parent.getPaddingTop()) - parent.getPaddingBottom()) - view.getHeight();
        return new int[]{rawX, rawY > 0 ? rawY >= height ? height : rawY : 0};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void readDeviceInfo(final DiyWatchFaceSettingBean it) {
        LargeDataHandler.getInstance().readCustomWatch(new ILargeDataResponse() { // from class: com.realsil.sdk.bbpro.k8.k
            @Override // com.oudmon.ble.base.communication.ILargeDataResponse
            public final void parseData(int i, byte[] bArr) {
                WatchFaceDiyFragment.readDeviceInfo$lambda$7(this.a, it, i, bArr);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void readDeviceInfo$lambda$7(final WatchFaceDiyFragment this$0, DiyWatchFaceSettingBean it, int i, byte[] bArr) {
        FragmentWatchFaceDiyBinding fragmentWatchFaceDiyBinding;
        int watchHeight;
        ImageView imageView;
        ImageView imageView2;
        ImageView imageView3;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(it, "$it");
        if (i == 58) {
            DiyWatchFaceSettingBean diyWatchFaceSettingBean = null;
            try {
                DiyWatchFaceSettingBean diyWatchFaceSettingBean2 = this$0.diySettingBean;
                if (diyWatchFaceSettingBean2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                    diyWatchFaceSettingBean2 = null;
                }
                diyWatchFaceSettingBean2.setHourLeft(ByteUtil.bytesToInt(Arrays.copyOfRange(bArr, 8, 10)) * this$0.getDiyViewModel().getZoom());
                DiyWatchFaceSettingBean diyWatchFaceSettingBean3 = this$0.diySettingBean;
                if (diyWatchFaceSettingBean3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                    diyWatchFaceSettingBean3 = null;
                }
                diyWatchFaceSettingBean3.setHourTop(ByteUtil.bytesToInt(Arrays.copyOfRange(bArr, 10, 12)) * this$0.getDiyViewModel().getZoom());
                DiyWatchFaceSettingBean diyWatchFaceSettingBean4 = this$0.diySettingBean;
                if (diyWatchFaceSettingBean4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                    diyWatchFaceSettingBean4 = null;
                }
                diyWatchFaceSettingBean4.setBatteryLeft(ByteUtil.bytesToInt(Arrays.copyOfRange(bArr, 16, 18)) * this$0.getDiyViewModel().getZoom());
                DiyWatchFaceSettingBean diyWatchFaceSettingBean5 = this$0.diySettingBean;
                if (diyWatchFaceSettingBean5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                    diyWatchFaceSettingBean5 = null;
                }
                diyWatchFaceSettingBean5.setBatteryTop(ByteUtil.bytesToInt(Arrays.copyOfRange(bArr, 18, 20)) * this$0.getDiyViewModel().getZoom());
                DiyWatchFaceSettingBean diyWatchFaceSettingBean6 = this$0.diySettingBean;
                if (diyWatchFaceSettingBean6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                    diyWatchFaceSettingBean6 = null;
                }
                diyWatchFaceSettingBean6.setDataLeft(ByteUtil.bytesToInt(Arrays.copyOfRange(bArr, 24, 26)) * this$0.getDiyViewModel().getZoom());
                DiyWatchFaceSettingBean diyWatchFaceSettingBean7 = this$0.diySettingBean;
                if (diyWatchFaceSettingBean7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                    diyWatchFaceSettingBean7 = null;
                }
                diyWatchFaceSettingBean7.setDataTop(ByteUtil.bytesToInt(Arrays.copyOfRange(bArr, 26, 28)) * this$0.getDiyViewModel().getZoom());
                int iRgb = Color.rgb(ByteUtil.byteToInt(bArr[12]), ByteUtil.byteToInt(bArr[13]), ByteUtil.byteToInt(bArr[14]));
                DiyWatchFaceSettingBean diyWatchFaceSettingBean8 = this$0.diySettingBean;
                if (diyWatchFaceSettingBean8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                    diyWatchFaceSettingBean8 = null;
                }
                diyWatchFaceSettingBean8.setTextColor(iRgb);
                this$0.groupButtonSelect(iRgb);
                if (ByteUtil.byteToInt(bArr[12]) == 255 && ByteUtil.byteToInt(bArr[13]) == 255 && ByteUtil.byteToInt(bArr[14]) == 255) {
                    FragmentWatchFaceDiyBinding fragmentWatchFaceDiyBinding2 = this$0.binding;
                    if (fragmentWatchFaceDiyBinding2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentWatchFaceDiyBinding2 = null;
                    }
                    fragmentWatchFaceDiyBinding2.u.setChecked(true);
                }
            } catch (Exception unused) {
            }
            FragmentWatchFaceDiyBinding fragmentWatchFaceDiyBinding3 = this$0.binding;
            if (fragmentWatchFaceDiyBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentWatchFaceDiyBinding = null;
            } else {
                fragmentWatchFaceDiyBinding = fragmentWatchFaceDiyBinding3;
            }
            if (it.getWatchWidth() > 0 && it.getWatchHeight() > 0) {
                fragmentWatchFaceDiyBinding.i.removeAllViews();
                if (it.getWatchScreenType() == 1) {
                    fragmentWatchFaceDiyBinding.i.setRadius(1);
                    watchHeight = 1;
                } else {
                    fragmentWatchFaceDiyBinding.i.setRadius(it.getWatchHeight() / 2);
                    watchHeight = it.getWatchHeight() / 2;
                }
                this$0.radius = watchHeight;
                ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(it.getWatchWidth(), it.getWatchHeight());
                int i2 = R.id.csl_diy;
                layoutParams.i = i2;
                layoutParams.h = i2;
                layoutParams.e = i2;
                layoutParams.setMargins(0, (int) GlobalKt.dp2px(this$0.getActivity(), 15.0f), 0, 0);
                FragmentWatchFaceDiyBinding fragmentWatchFaceDiyBinding4 = this$0.binding;
                if (fragmentWatchFaceDiyBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentWatchFaceDiyBinding4 = null;
                }
                fragmentWatchFaceDiyBinding4.E.setLayoutParams(layoutParams);
                int i3 = it.getWatchWidth() < 300 ? this$0.getDiyViewModel().getZoom() == 1 ? 8 : 4 : 16;
                it.setToDevicePx(i3 / 2);
                ConstraintLayout.LayoutParams layoutParams2 = new ConstraintLayout.LayoutParams(it.getWatchWidth() - i3, it.getWatchHeight() - i3);
                int i4 = R.id.view_out;
                layoutParams2.e = i4;
                layoutParams2.h = i4;
                layoutParams2.i = i4;
                layoutParams2.l = i4;
                FragmentWatchFaceDiyBinding fragmentWatchFaceDiyBinding5 = this$0.binding;
                if (fragmentWatchFaceDiyBinding5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentWatchFaceDiyBinding5 = null;
                }
                fragmentWatchFaceDiyBinding5.i.setLayoutParams(layoutParams2);
                ConstraintLayout.LayoutParams layoutParams3 = new ConstraintLayout.LayoutParams(it.getWatchWidth() - i3, it.getWatchHeight() - i3);
                int i5 = R.id.view_out;
                layoutParams3.e = i5;
                layoutParams3.h = i5;
                layoutParams3.i = i5;
                layoutParams3.l = i5;
                FragmentWatchFaceDiyBinding fragmentWatchFaceDiyBinding6 = this$0.binding;
                if (fragmentWatchFaceDiyBinding6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentWatchFaceDiyBinding6 = null;
                }
                fragmentWatchFaceDiyBinding6.m.setLayoutParams(layoutParams3);
                ConstraintLayout.LayoutParams layoutParams4 = new ConstraintLayout.LayoutParams(it.getWatchWidth(), it.getWatchHeight());
                int i6 = R.id.view_out;
                layoutParams4.e = i6;
                layoutParams4.h = i6;
                layoutParams4.i = i6;
                layoutParams4.l = i6;
                FragmentWatchFaceDiyBinding fragmentWatchFaceDiyBinding7 = this$0.binding;
                if (fragmentWatchFaceDiyBinding7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentWatchFaceDiyBinding7 = null;
                }
                fragmentWatchFaceDiyBinding7.n.setLayoutParams(layoutParams4);
                int iDp2px = (int) GlobalKt.dp2px(this$0.getActivity(), 25.0f);
                ConstraintLayout.LayoutParams layoutParams5 = new ConstraintLayout.LayoutParams(it.getWatchWidth() + iDp2px, it.getWatchHeight() + iDp2px);
                int i7 = R.id.csl_diy;
                layoutParams5.i = i7;
                layoutParams5.h = i7;
                layoutParams5.e = i7;
                FragmentWatchFaceDiyBinding fragmentWatchFaceDiyBinding8 = this$0.binding;
                if (fragmentWatchFaceDiyBinding8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentWatchFaceDiyBinding8 = null;
                }
                fragmentWatchFaceDiyBinding8.F.setLayoutParams(layoutParams5);
                ConstraintLayout.LayoutParams layoutParams6 = new ConstraintLayout.LayoutParams(it.getWatchWidth() + iDp2px, it.getWatchHeight() + iDp2px);
                int i8 = R.id.view_out_camera;
                layoutParams6.e = i8;
                layoutParams6.h = i8;
                layoutParams6.i = i8;
                layoutParams6.l = i8;
                XLog.i(it);
                this$0.batteryX = it.getBatteryLeft();
                this$0.batteryY = it.getBatteryTop();
                this$0.timeX = it.getHourLeft();
                this$0.timeY = it.getHourTop();
                this$0.dataX = it.getDataLeft();
                this$0.dataY = it.getDataTop();
                ImageView imageView4 = this$0.imageBattery;
                if (imageView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("imageBattery");
                    imageView = null;
                } else {
                    imageView = imageView4;
                }
                this$0.addView(imageView, it.getBatteryImageUrl(), this$0.batteryX, this$0.batteryY, it.getBatteryWidth(), it.getBatteryHeight(), it.getToDevicePx());
                ImageView imageView5 = this$0.imageTime;
                if (imageView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("imageTime");
                    imageView2 = null;
                } else {
                    imageView2 = imageView5;
                }
                this$0.addView(imageView2, it.getHourImageUrl(), this$0.timeX, this$0.timeY, it.getHourWidth(), it.getHourHeight(), it.getToDevicePx());
                ImageView imageView6 = this$0.imageData;
                if (imageView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("imageData");
                    imageView3 = null;
                } else {
                    imageView3 = imageView6;
                }
                this$0.addView(imageView3, "", this$0.dataX, this$0.dataY, it.getDataWidth(), it.getDataHeight(), it.getToDevicePx());
                fragmentWatchFaceDiyBinding.c.setPosition(it.getColorPickerX(), it.getColorPickerY());
                DiyWatchFaceSettingBean diyWatchFaceSettingBean9 = this$0.diySettingBean;
                if (diyWatchFaceSettingBean9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                    diyWatchFaceSettingBean9 = null;
                }
                if (diyWatchFaceSettingBean9.getWatchScreenType() != 2) {
                    DiyWatchFaceSettingBean diyWatchFaceSettingBean10 = this$0.diySettingBean;
                    if (diyWatchFaceSettingBean10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                        diyWatchFaceSettingBean10 = null;
                    }
                    if (diyWatchFaceSettingBean10.getWatchScreenType() == 1) {
                        if (it.getLocalImageUrl().length() > 0) {
                            String str = "file://" + it.getLocalImageUrl();
                            DiyWatchFaceSettingBean diyWatchFaceSettingBean11 = this$0.diySettingBean;
                            if (diyWatchFaceSettingBean11 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                                diyWatchFaceSettingBean11 = null;
                            }
                            int watchWidth = diyWatchFaceSettingBean11.getWatchWidth();
                            DiyWatchFaceSettingBean diyWatchFaceSettingBean12 = this$0.diySettingBean;
                            if (diyWatchFaceSettingBean12 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                                diyWatchFaceSettingBean12 = null;
                            }
                            int watchHeight2 = diyWatchFaceSettingBean12.getWatchHeight();
                            DiyWatchFaceSettingBean diyWatchFaceSettingBean13 = this$0.diySettingBean;
                            if (diyWatchFaceSettingBean13 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                                diyWatchFaceSettingBean13 = null;
                            }
                            this$0.showPreRectImageView(str, "", watchWidth, watchHeight2, diyWatchFaceSettingBean13.getRadius());
                        } else if (it.getLocalDefaultImageUrl().length() > 0) {
                            String str2 = "file://" + it.getLocalDefaultImageUrl();
                            XLog.i(str2);
                            String localDefaultImageUrl = it.getLocalDefaultImageUrl();
                            DiyWatchFaceSettingBean diyWatchFaceSettingBean14 = this$0.diySettingBean;
                            if (diyWatchFaceSettingBean14 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                                diyWatchFaceSettingBean14 = null;
                            }
                            int watchWidth2 = diyWatchFaceSettingBean14.getWatchWidth();
                            DiyWatchFaceSettingBean diyWatchFaceSettingBean15 = this$0.diySettingBean;
                            if (diyWatchFaceSettingBean15 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                                diyWatchFaceSettingBean15 = null;
                            }
                            int watchHeight3 = diyWatchFaceSettingBean15.getWatchHeight();
                            DiyWatchFaceSettingBean diyWatchFaceSettingBean16 = this$0.diySettingBean;
                            if (diyWatchFaceSettingBean16 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                                diyWatchFaceSettingBean16 = null;
                            }
                            this$0.showPreRectImageView(str2, localDefaultImageUrl, watchWidth2, watchHeight3, diyWatchFaceSettingBean16.getRadius());
                        } else {
                            String imageUrl = it.getImageUrl();
                            DiyWatchFaceSettingBean diyWatchFaceSettingBean17 = this$0.diySettingBean;
                            if (diyWatchFaceSettingBean17 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                                diyWatchFaceSettingBean17 = null;
                            }
                            int watchWidth3 = diyWatchFaceSettingBean17.getWatchWidth();
                            DiyWatchFaceSettingBean diyWatchFaceSettingBean18 = this$0.diySettingBean;
                            if (diyWatchFaceSettingBean18 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                                diyWatchFaceSettingBean18 = null;
                            }
                            int watchHeight4 = diyWatchFaceSettingBean18.getWatchHeight();
                            DiyWatchFaceSettingBean diyWatchFaceSettingBean19 = this$0.diySettingBean;
                            if (diyWatchFaceSettingBean19 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                                diyWatchFaceSettingBean19 = null;
                            }
                            this$0.showPreRectImageView(imageUrl, "", watchWidth3, watchHeight4, diyWatchFaceSettingBean19.getRadius());
                        }
                    }
                } else if (it.getLocalImageUrl().length() > 0) {
                    String str3 = "file://" + it.getLocalImageUrl();
                    DiyWatchFaceSettingBean diyWatchFaceSettingBean20 = this$0.diySettingBean;
                    if (diyWatchFaceSettingBean20 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                        diyWatchFaceSettingBean20 = null;
                    }
                    int watchHeight5 = diyWatchFaceSettingBean20.getWatchHeight();
                    DiyWatchFaceSettingBean diyWatchFaceSettingBean21 = this$0.diySettingBean;
                    if (diyWatchFaceSettingBean21 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                        diyWatchFaceSettingBean21 = null;
                    }
                    this$0.showPreCircleImageView(str3, "", watchHeight5, diyWatchFaceSettingBean21.getWatchHeight());
                } else if (it.getLocalDefaultImageUrl().length() > 0) {
                    String str4 = "file://" + it.getLocalDefaultImageUrl();
                    String localDefaultImageUrl2 = it.getLocalDefaultImageUrl();
                    DiyWatchFaceSettingBean diyWatchFaceSettingBean22 = this$0.diySettingBean;
                    if (diyWatchFaceSettingBean22 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                        diyWatchFaceSettingBean22 = null;
                    }
                    int watchHeight6 = diyWatchFaceSettingBean22.getWatchHeight();
                    DiyWatchFaceSettingBean diyWatchFaceSettingBean23 = this$0.diySettingBean;
                    if (diyWatchFaceSettingBean23 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                        diyWatchFaceSettingBean23 = null;
                    }
                    this$0.showPreCircleImageView(str4, localDefaultImageUrl2, watchHeight6, diyWatchFaceSettingBean23.getWatchHeight());
                } else {
                    String imageUrl2 = it.getImageUrl();
                    DiyWatchFaceSettingBean diyWatchFaceSettingBean24 = this$0.diySettingBean;
                    if (diyWatchFaceSettingBean24 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                        diyWatchFaceSettingBean24 = null;
                    }
                    int watchHeight7 = diyWatchFaceSettingBean24.getWatchHeight();
                    DiyWatchFaceSettingBean diyWatchFaceSettingBean25 = this$0.diySettingBean;
                    if (diyWatchFaceSettingBean25 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                        diyWatchFaceSettingBean25 = null;
                    }
                    this$0.showPreCircleImageView(imageUrl2, "", watchHeight7, diyWatchFaceSettingBean25.getWatchHeight());
                }
                ImageView imageView7 = this$0.imageData;
                if (imageView7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("imageData");
                    imageView7 = null;
                }
                imageView7.setColorFilter(it.getTextColor());
                ImageView imageView8 = this$0.imageTime;
                if (imageView8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("imageTime");
                    imageView8 = null;
                }
                imageView8.setColorFilter(it.getTextColor());
                ImageView imageView9 = this$0.imageBattery;
                if (imageView9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("imageBattery");
                    imageView9 = null;
                }
                imageView9.setColorFilter(it.getTextColor());
                CommandHandle.getInstance().executeReqCmd(DisplayTimeReq.getReadInstance(), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.k8.b
                    @Override // com.oudmon.ble.base.communication.ICommandResponse
                    public final void onDataResponse(BaseRspCmd baseRspCmd) {
                        WatchFaceDiyFragment.readDeviceInfo$lambda$7$lambda$6$lambda$5(this.a, (DisplayTimeRsp) baseRspCmd);
                    }
                });
                DiyWatchFaceSettingBean diyWatchFaceSettingBean26 = this$0.diySettingBean;
                if (diyWatchFaceSettingBean26 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                } else {
                    diyWatchFaceSettingBean = diyWatchFaceSettingBean26;
                }
                if (diyWatchFaceSettingBean.getLocalImageUrl().length() == 0) {
                    ViewKt.gone(fragmentWatchFaceDiyBinding.r);
                } else {
                    ViewKt.visible(fragmentWatchFaceDiyBinding.r);
                }
            }
        }
        this$0.supportPointer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void readDeviceInfo$lambda$7$lambda$6$lambda$5(WatchFaceDiyFragment this$0, DisplayTimeRsp displayTimeRsp) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        DiyWatchFaceSettingBean diyWatchFaceSettingBean = this$0.diySettingBean;
        FragmentWatchFaceDiyBinding fragmentWatchFaceDiyBinding = null;
        if (diyWatchFaceSettingBean == null) {
            Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
            diyWatchFaceSettingBean = null;
        }
        if (diyWatchFaceSettingBean.getLocalImageUrl().length() == 0) {
            DiyWatchFaceSettingBean diyWatchFaceSettingBean2 = this$0.diySettingBean;
            if (diyWatchFaceSettingBean2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                diyWatchFaceSettingBean2 = null;
            }
            diyWatchFaceSettingBean2.setPicLight(100);
            FragmentWatchFaceDiyBinding fragmentWatchFaceDiyBinding2 = this$0.binding;
            if (fragmentWatchFaceDiyBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentWatchFaceDiyBinding2 = null;
            }
            fragmentWatchFaceDiyBinding2.C.setProgress(100);
            this$0.picLight = 100;
        } else {
            DiyWatchFaceSettingBean diyWatchFaceSettingBean3 = this$0.diySettingBean;
            if (diyWatchFaceSettingBean3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                diyWatchFaceSettingBean3 = null;
            }
            diyWatchFaceSettingBean3.setPicLight(100 - displayTimeRsp.getAlpha());
            FragmentWatchFaceDiyBinding fragmentWatchFaceDiyBinding3 = this$0.binding;
            if (fragmentWatchFaceDiyBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentWatchFaceDiyBinding3 = null;
            }
            fragmentWatchFaceDiyBinding3.C.setProgress(100 - displayTimeRsp.getAlpha());
            this$0.picLight = 100 - displayTimeRsp.getAlpha();
        }
        DiyWatchFaceSettingBean diyWatchFaceSettingBean4 = this$0.diySettingBean;
        if (diyWatchFaceSettingBean4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
            diyWatchFaceSettingBean4 = null;
        }
        diyWatchFaceSettingBean4.setDataType(displayTimeRsp.getDisplayType());
        this$0.getDiyViewModel().initData(displayTimeRsp.getDisplayType());
        XLog.i(displayTimeRsp);
        WatchFaceTagAdapter watchFaceTagAdapter = this$0.tagAdapter;
        if (watchFaceTagAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tagAdapter");
            watchFaceTagAdapter = null;
        }
        watchFaceTagAdapter.notifyDataSetChanged();
        DiyWatchFaceSettingBean diyWatchFaceSettingBean5 = this$0.diySettingBean;
        if (diyWatchFaceSettingBean5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
            diyWatchFaceSettingBean5 = null;
        }
        this$0.loadDataType(diyWatchFaceSettingBean5.getDataType() - 1);
        if (displayTimeRsp.getTotal() > 0) {
            FragmentWatchFaceDiyBinding fragmentWatchFaceDiyBinding4 = this$0.binding;
            if (fragmentWatchFaceDiyBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentWatchFaceDiyBinding4 = null;
            }
            ViewKt.visible(fragmentWatchFaceDiyBinding4.h);
            if (displayTimeRsp.getType() == 0) {
                FragmentWatchFaceDiyBinding fragmentWatchFaceDiyBinding5 = this$0.binding;
                if (fragmentWatchFaceDiyBinding5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    fragmentWatchFaceDiyBinding = fragmentWatchFaceDiyBinding5;
                }
                fragmentWatchFaceDiyBinding.t.setChecked(true);
            } else {
                FragmentWatchFaceDiyBinding fragmentWatchFaceDiyBinding6 = this$0.binding;
                if (fragmentWatchFaceDiyBinding6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentWatchFaceDiyBinding6 = null;
                }
                fragmentWatchFaceDiyBinding6.s.setChecked(true);
                FragmentWatchFaceDiyBinding fragmentWatchFaceDiyBinding7 = this$0.binding;
                if (fragmentWatchFaceDiyBinding7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    fragmentWatchFaceDiyBinding = fragmentWatchFaceDiyBinding7;
                }
                fragmentWatchFaceDiyBinding.k.setVisibility(4);
            }
        } else {
            FragmentWatchFaceDiyBinding fragmentWatchFaceDiyBinding8 = this$0.binding;
            if (fragmentWatchFaceDiyBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentWatchFaceDiyBinding8 = null;
            }
            ViewKt.gone(fragmentWatchFaceDiyBinding8.h);
            FragmentWatchFaceDiyBinding fragmentWatchFaceDiyBinding9 = this$0.binding;
            if (fragmentWatchFaceDiyBinding9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentWatchFaceDiyBinding9 = null;
            }
            fragmentWatchFaceDiyBinding9.j.setVisibility(4);
            FragmentWatchFaceDiyBinding fragmentWatchFaceDiyBinding10 = this$0.binding;
            if (fragmentWatchFaceDiyBinding10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                fragmentWatchFaceDiyBinding = fragmentWatchFaceDiyBinding10;
            }
            ViewKt.visible(fragmentWatchFaceDiyBinding.k);
        }
        this$0.supportPointer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showNeedleRectImageView(String path) {
        XLog.i(path);
        Glide.with(QCApplication.INSTANCE.getCONTEXT()).asBitmap().load(path).signature(new ObjectKey(new DateUtil().getY_M_D_H_M())).into(new CustomTarget<Bitmap>() { // from class: com.qcwireless.smart.ui.plate.diy.WatchFaceDiyFragment.showNeedleRectImageView.1
            @Override // com.bumptech.glide.request.target.Target
            public void onLoadCleared(@Nullable Drawable placeholder) {
            }

            @Override // com.bumptech.glide.request.target.CustomTarget, com.bumptech.glide.request.target.Target
            public void onLoadFailed(@Nullable Drawable errorDrawable) {
                super.onLoadFailed(errorDrawable);
            }

            @Override // com.bumptech.glide.request.target.Target
            public /* bridge */ /* synthetic */ void onResourceReady(Object obj, Transition transition) {
                onResourceReady((Bitmap) obj, (Transition<? super Bitmap>) transition);
            }

            public void onResourceReady(@NotNull Bitmap resource, @Nullable Transition<? super Bitmap> transition) {
                Intrinsics.checkNotNullParameter(resource, "resource");
                FragmentWatchFaceDiyBinding fragmentWatchFaceDiyBinding = WatchFaceDiyFragment.this.binding;
                if (fragmentWatchFaceDiyBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentWatchFaceDiyBinding = null;
                }
                fragmentWatchFaceDiyBinding.m.setImageBitmap(resource);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, com.qcwireless.smart.base.dialog.BottomDialog] */
    public final void showPictureSelectorDialog() {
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
        ((TextView) contentView.findViewById(R.id.tv_cancel)).setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.k8.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WatchFaceDiyFragment.showPictureSelectorDialog$lambda$8(objectRef, view);
            }
        });
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.k8.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WatchFaceDiyFragment.showPictureSelectorDialog$lambda$9(this.a, objectRef, view);
            }
        });
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.k8.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WatchFaceDiyFragment.showPictureSelectorDialog$lambda$10(this.a, objectRef, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void showPictureSelectorDialog$lambda$10(WatchFaceDiyFragment this$0, Ref.ObjectRef bottomDialog, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(bottomDialog, "$bottomDialog");
        this$0.toAlbum();
        ((BottomDialog) bottomDialog.element).dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void showPictureSelectorDialog$lambda$8(Ref.ObjectRef bottomDialog, View view) {
        Intrinsics.checkNotNullParameter(bottomDialog, "$bottomDialog");
        ((BottomDialog) bottomDialog.element).dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void showPictureSelectorDialog$lambda$9(WatchFaceDiyFragment this$0, Ref.ObjectRef bottomDialog, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(bottomDialog, "$bottomDialog");
        Activity activity = this$0.getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        PermissionUtilKt.requestCameraPermission((FragmentActivity) activity, this$0.new CameraPermissionCallback());
        ((BottomDialog) bottomDialog.element).dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showPreCircleImageView(String path, final String loadPath, final int w, final int h) {
        Glide.with(QCApplication.INSTANCE.getCONTEXT()).asBitmap().load(path).signature(new ObjectKey(new DateUtil().getY_M_D_H_M())).into(new CustomTarget<Bitmap>() { // from class: com.qcwireless.smart.ui.plate.diy.WatchFaceDiyFragment.showPreCircleImageView.1
            @Override // com.bumptech.glide.request.target.Target
            public void onLoadCleared(@Nullable Drawable placeholder) {
            }

            @Override // com.bumptech.glide.request.target.CustomTarget, com.bumptech.glide.request.target.Target
            public void onLoadFailed(@Nullable Drawable errorDrawable) {
                super.onLoadFailed(errorDrawable);
                FileUtils.a.deleteFile(loadPath);
                WatchFaceDiyFragment watchFaceDiyFragment = WatchFaceDiyFragment.this;
                DiyWatchFaceSettingBean diyWatchFaceSettingBean = watchFaceDiyFragment.diySettingBean;
                DiyWatchFaceSettingBean diyWatchFaceSettingBean2 = null;
                if (diyWatchFaceSettingBean == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                    diyWatchFaceSettingBean = null;
                }
                String imageUrl = diyWatchFaceSettingBean.getImageUrl();
                String str = loadPath;
                DiyWatchFaceSettingBean diyWatchFaceSettingBean3 = WatchFaceDiyFragment.this.diySettingBean;
                if (diyWatchFaceSettingBean3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                    diyWatchFaceSettingBean3 = null;
                }
                int watchHeight = diyWatchFaceSettingBean3.getWatchHeight();
                DiyWatchFaceSettingBean diyWatchFaceSettingBean4 = WatchFaceDiyFragment.this.diySettingBean;
                if (diyWatchFaceSettingBean4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                } else {
                    diyWatchFaceSettingBean2 = diyWatchFaceSettingBean4;
                }
                watchFaceDiyFragment.showPreCircleImageView(imageUrl, str, watchHeight, diyWatchFaceSettingBean2.getWatchHeight());
            }

            @Override // com.bumptech.glide.request.target.Target
            public /* bridge */ /* synthetic */ void onResourceReady(Object obj, Transition transition) {
                onResourceReady((Bitmap) obj, (Transition<? super Bitmap>) transition);
            }

            public void onResourceReady(@NotNull Bitmap resource, @Nullable Transition<? super Bitmap> transition) {
                Intrinsics.checkNotNullParameter(resource, "resource");
                Bitmap bitmapScaleBitmap = ImageUtils.scaleBitmap(WatchFaceDiyFragment.this.getDiyViewModel().makeRoundAndLight(resource, WatchFaceDiyFragment.this.picLight), w, h);
                FragmentWatchFaceDiyBinding fragmentWatchFaceDiyBinding = WatchFaceDiyFragment.this.binding;
                if (fragmentWatchFaceDiyBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentWatchFaceDiyBinding = null;
                }
                fragmentWatchFaceDiyBinding.n.setImageBitmap(bitmapScaleBitmap);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showPreRectImageView(String path, final String loadPath, final int w, final int h, final int corner) {
        if (corner <= 0) {
            Glide.with(QCApplication.INSTANCE.getCONTEXT()).asBitmap().load(path).signature(new ObjectKey(new DateUtil().getY_M_D_H_M())).into(new CustomTarget<Bitmap>() { // from class: com.qcwireless.smart.ui.plate.diy.WatchFaceDiyFragment.showPreRectImageView.2
                @Override // com.bumptech.glide.request.target.Target
                public void onLoadCleared(@Nullable Drawable placeholder) {
                }

                @Override // com.bumptech.glide.request.target.CustomTarget, com.bumptech.glide.request.target.Target
                public void onLoadFailed(@Nullable Drawable errorDrawable) {
                    super.onLoadFailed(errorDrawable);
                    FileUtils.a.deleteFile(loadPath);
                    XLog.i(loadPath);
                    WatchFaceDiyFragment watchFaceDiyFragment = WatchFaceDiyFragment.this;
                    DiyWatchFaceSettingBean diyWatchFaceSettingBean = watchFaceDiyFragment.diySettingBean;
                    if (diyWatchFaceSettingBean == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                        diyWatchFaceSettingBean = null;
                    }
                    watchFaceDiyFragment.showPreRectImageView(diyWatchFaceSettingBean.getImageUrl(), loadPath, w, h, corner);
                }

                @Override // com.bumptech.glide.request.target.Target
                public /* bridge */ /* synthetic */ void onResourceReady(Object obj, Transition transition) {
                    onResourceReady((Bitmap) obj, (Transition<? super Bitmap>) transition);
                }

                public void onResourceReady(@NotNull Bitmap resource, @Nullable Transition<? super Bitmap> transition) {
                    Intrinsics.checkNotNullParameter(resource, "resource");
                    Bitmap bitmapScaleBitmap = ImageUtils.scaleBitmap(ImageUtils.getTransparentBitmap(resource, WatchFaceDiyFragment.this.picLight), w, h);
                    FragmentWatchFaceDiyBinding fragmentWatchFaceDiyBinding = WatchFaceDiyFragment.this.binding;
                    if (fragmentWatchFaceDiyBinding == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentWatchFaceDiyBinding = null;
                    }
                    fragmentWatchFaceDiyBinding.n.setImageBitmap(bitmapScaleBitmap);
                }
            });
            return;
        }
        XLog.i(path);
        RequestOptions requestOptionsBitmapTransform = RequestOptions.bitmapTransform(new RoundedCorners(corner));
        Intrinsics.checkNotNullExpressionValue(requestOptionsBitmapTransform, "bitmapTransform(...)");
        XLog.i(Integer.valueOf(corner));
        Glide.with(QCApplication.INSTANCE.getCONTEXT()).asBitmap().load(path).apply((BaseRequestOptions<?>) requestOptionsBitmapTransform).override(w, h).signature(new ObjectKey(new DateUtil().getY_M_D_H_M())).into(new CustomTarget<Bitmap>() { // from class: com.qcwireless.smart.ui.plate.diy.WatchFaceDiyFragment.showPreRectImageView.1
            @Override // com.bumptech.glide.request.target.Target
            public void onLoadCleared(@Nullable Drawable placeholder) {
            }

            @Override // com.bumptech.glide.request.target.CustomTarget, com.bumptech.glide.request.target.Target
            public void onLoadFailed(@Nullable Drawable errorDrawable) {
                super.onLoadFailed(errorDrawable);
                FileUtils.a.deleteFile(loadPath);
                XLog.i(loadPath);
                WatchFaceDiyFragment watchFaceDiyFragment = WatchFaceDiyFragment.this;
                DiyWatchFaceSettingBean diyWatchFaceSettingBean = watchFaceDiyFragment.diySettingBean;
                if (diyWatchFaceSettingBean == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                    diyWatchFaceSettingBean = null;
                }
                watchFaceDiyFragment.showPreRectImageView(diyWatchFaceSettingBean.getImageUrl(), loadPath, w, h, corner);
            }

            @Override // com.bumptech.glide.request.target.Target
            public /* bridge */ /* synthetic */ void onResourceReady(Object obj, Transition transition) {
                onResourceReady((Bitmap) obj, (Transition<? super Bitmap>) transition);
            }

            public void onResourceReady(@NotNull Bitmap resource, @Nullable Transition<? super Bitmap> transition) {
                Intrinsics.checkNotNullParameter(resource, "resource");
                Bitmap bitmapScaleBitmap = ImageUtils.scaleBitmap(ImageUtils.getTransparentBitmap(resource, WatchFaceDiyFragment.this.picLight), w, h);
                FragmentWatchFaceDiyBinding fragmentWatchFaceDiyBinding = WatchFaceDiyFragment.this.binding;
                if (fragmentWatchFaceDiyBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentWatchFaceDiyBinding = null;
                }
                fragmentWatchFaceDiyBinding.n.setImageBitmap(bitmapScaleBitmap);
            }
        });
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final void supportPointer() {
        DiyWatchFaceSettingBean diyWatchFaceSettingBean = this.diySettingBean;
        FragmentWatchFaceDiyBinding fragmentWatchFaceDiyBinding = null;
        ImageView imageView = null;
        FragmentWatchFaceDiyBinding fragmentWatchFaceDiyBinding2 = null;
        if (diyWatchFaceSettingBean == null) {
            Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
            diyWatchFaceSettingBean = null;
        }
        if (diyWatchFaceSettingBean.getHeartIconUrl().length() == 0) {
            DiyWatchFaceSettingBean diyWatchFaceSettingBean2 = this.diySettingBean;
            if (diyWatchFaceSettingBean2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                diyWatchFaceSettingBean2 = null;
            }
            if (diyWatchFaceSettingBean2.getDataImageUrl().length() == 0) {
                FragmentWatchFaceDiyBinding fragmentWatchFaceDiyBinding3 = this.binding;
                if (fragmentWatchFaceDiyBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentWatchFaceDiyBinding3 = null;
                }
                fragmentWatchFaceDiyBinding3.p.setVisibility(4);
                FragmentWatchFaceDiyBinding fragmentWatchFaceDiyBinding4 = this.binding;
                if (fragmentWatchFaceDiyBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentWatchFaceDiyBinding4 = null;
                }
                fragmentWatchFaceDiyBinding4.f.setVisibility(4);
                DiyWatchFaceSettingBean diyWatchFaceSettingBean3 = this.diySettingBean;
                if (diyWatchFaceSettingBean3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                    diyWatchFaceSettingBean3 = null;
                }
                if (diyWatchFaceSettingBean3.getBatteryImageUrl().length() == 0) {
                    FragmentWatchFaceDiyBinding fragmentWatchFaceDiyBinding5 = this.binding;
                    if (fragmentWatchFaceDiyBinding5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentWatchFaceDiyBinding5 = null;
                    }
                    CircleFrameLayout circleFrameLayout = fragmentWatchFaceDiyBinding5.i;
                    ImageView imageView2 = this.imageBattery;
                    if (imageView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("imageBattery");
                        imageView2 = null;
                    }
                    circleFrameLayout.removeView(imageView2);
                }
                FragmentWatchFaceDiyBinding fragmentWatchFaceDiyBinding6 = this.binding;
                if (fragmentWatchFaceDiyBinding6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentWatchFaceDiyBinding6 = null;
                }
                CircleFrameLayout circleFrameLayout2 = fragmentWatchFaceDiyBinding6.i;
                ImageView imageView3 = this.imageData;
                if (imageView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("imageData");
                } else {
                    imageView = imageView3;
                }
                circleFrameLayout2.removeView(imageView);
                return;
            }
        }
        FragmentWatchFaceDiyBinding fragmentWatchFaceDiyBinding7 = this.binding;
        if (fragmentWatchFaceDiyBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentWatchFaceDiyBinding7 = null;
        }
        Group group1 = fragmentWatchFaceDiyBinding7.j;
        Intrinsics.checkNotNullExpressionValue(group1, "group1");
        if (group1.getVisibility() == 0) {
            FragmentWatchFaceDiyBinding fragmentWatchFaceDiyBinding8 = this.binding;
            if (fragmentWatchFaceDiyBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentWatchFaceDiyBinding8 = null;
            }
            ViewKt.invisible(fragmentWatchFaceDiyBinding8.p);
            FragmentWatchFaceDiyBinding fragmentWatchFaceDiyBinding9 = this.binding;
            if (fragmentWatchFaceDiyBinding9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                fragmentWatchFaceDiyBinding2 = fragmentWatchFaceDiyBinding9;
            }
            ViewKt.invisible(fragmentWatchFaceDiyBinding2.f);
            return;
        }
        FragmentWatchFaceDiyBinding fragmentWatchFaceDiyBinding10 = this.binding;
        if (fragmentWatchFaceDiyBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentWatchFaceDiyBinding10 = null;
        }
        ViewKt.visible(fragmentWatchFaceDiyBinding10.p);
        FragmentWatchFaceDiyBinding fragmentWatchFaceDiyBinding11 = this.binding;
        if (fragmentWatchFaceDiyBinding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentWatchFaceDiyBinding = fragmentWatchFaceDiyBinding11;
        }
        ViewKt.visible(fragmentWatchFaceDiyBinding.f);
    }

    private final void toAlbum() {
        this.imagePicker.startGallery(this, this.callback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void toCustomCamera() {
        this.imagePicker.startCamera(this, this.callback);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public final void dragView(@NotNull final View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setOnTouchListener(new View.OnTouchListener() { // from class: com.realsil.sdk.bbpro.k8.c
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return WatchFaceDiyFragment.dragView$lambda$11(view, this, view2, motionEvent);
            }
        });
    }

    @NotNull
    public final ImagePicker.Callback getCallback() {
        return this.callback;
    }

    public final int getNumberThree(@NotNull Integer[] intarray, int number) {
        Intrinsics.checkNotNullParameter(intarray, "intarray");
        int iAbs = Math.abs(number - intarray[0].intValue());
        int iIntValue = intarray[0].intValue();
        for (Integer num : intarray) {
            int iIntValue2 = num.intValue();
            int iAbs2 = Math.abs(number - iIntValue2);
            if (iAbs2 <= iAbs) {
                iIntValue = iIntValue2;
                iAbs = iAbs2;
            }
        }
        return iIntValue;
    }

    @Override // com.qcwireless.smart.ui.base.BaseFragment
    @SuppressLint({"StringFormatInvalid"})
    public void loadDataOnce() {
        super.loadDataOnce();
        this.imagePicker.setCropImage(true);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        Intrinsics.checkNotNullExpressionValue(displayMetrics, "getDisplayMetrics(...)");
        this.phoneWidth = displayMetrics.widthPixels;
        this.diySettingBean = new DiyWatchFaceSettingBean(0, 0, 0, 0, 0, 0, null, null, null, 0, 0, null, null, 0, 0, 0, 0, null, null, 0, 0, 0, 0, null, null, 0, 0, 0, 0, null, null, null, null, 0, 0, 0, 0, null, null, 0, -1, 255, null);
        getDiyViewModel().customizePicFromLocal();
        this.tagAdapter = new WatchFaceTagAdapter(getActivity(), getDiyViewModel().getTagList());
        this.needleAdapter = new WatchFaceTagAdapter(getActivity(), getDiyViewModel().getNeedleList());
        final FragmentWatchFaceDiyBinding fragmentWatchFaceDiyBinding = this.binding;
        FragmentWatchFaceDiyBinding fragmentWatchFaceDiyBinding2 = null;
        if (fragmentWatchFaceDiyBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentWatchFaceDiyBinding = null;
        }
        WatchFaceTagAdapter watchFaceTagAdapter = this.tagAdapter;
        if (watchFaceTagAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tagAdapter");
            watchFaceTagAdapter = null;
        }
        WeekDayAdapter.SelectMode selectMode = WeekDayAdapter.SelectMode.SINGLE_SELECT;
        watchFaceTagAdapter.setSelectMode(selectMode);
        WatchFaceTagAdapter watchFaceTagAdapter2 = this.needleAdapter;
        if (watchFaceTagAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("needleAdapter");
            watchFaceTagAdapter2 = null;
        }
        watchFaceTagAdapter2.setSelectMode(selectMode);
        RecyclerView recyclerView = fragmentWatchFaceDiyBinding.f;
        WatchFaceTagAdapter watchFaceTagAdapter3 = this.tagAdapter;
        if (watchFaceTagAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tagAdapter");
            watchFaceTagAdapter3 = null;
        }
        recyclerView.setAdapter(watchFaceTagAdapter3);
        fragmentWatchFaceDiyBinding.f.setLayoutManager(new GridLayoutManager(getActivity(), 4));
        RecyclerView recyclerView2 = fragmentWatchFaceDiyBinding.g;
        WatchFaceTagAdapter watchFaceTagAdapter4 = this.needleAdapter;
        if (watchFaceTagAdapter4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("needleAdapter");
            watchFaceTagAdapter4 = null;
        }
        recyclerView2.setAdapter(watchFaceTagAdapter4);
        fragmentWatchFaceDiyBinding.g.setLayoutManager(new GridLayoutManager(getActivity(), 4));
        fragmentWatchFaceDiyBinding.C.setOnSeekBarChangeListener(new MySeekBarListener());
        fragmentWatchFaceDiyBinding.c.setOnColorPickerChangeListener(new MyColorPicker());
        ImageView imageView = new ImageView(getActivity());
        this.imageTime = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = new ImageView(getActivity());
        this.imageBattery = imageView2;
        imageView2.setScaleType(scaleType);
        ImageView imageView3 = new ImageView(getActivity());
        this.imageData = imageView3;
        imageView3.setScaleType(scaleType);
        fragmentWatchFaceDiyBinding.h.setCheckedChangeListener(new ConstraintRadioGroup.OnCheckedChangeListener() { // from class: com.qcwireless.smart.ui.plate.diy.WatchFaceDiyFragment$loadDataOnce$1$1
            /* JADX WARN: Removed duplicated region for block: B:27:0x008a  */
            @Override // com.qcwireless.smart.ui.base.view.ConstraintRadioGroup.OnCheckedChangeListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public void onCheckedChanged(@org.jetbrains.annotations.NotNull com.qcwireless.smart.ui.base.view.ConstraintRadioGroup r5, @org.jetbrains.annotations.NotNull android.widget.CompoundButton r6) {
                /*
                    Method dump skipped, instruction units count: 395
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.plate.diy.WatchFaceDiyFragment$loadDataOnce$1$1.onCheckedChanged(com.qcwireless.smart.ui.base.view.ConstraintRadioGroup, android.widget.CompoundButton):void");
            }
        });
        fragmentWatchFaceDiyBinding.d.setCheckedChangeListener(new ConstraintRadioGroup.OnCheckedChangeListener() { // from class: com.qcwireless.smart.ui.plate.diy.WatchFaceDiyFragment$loadDataOnce$1$2
            @Override // com.qcwireless.smart.ui.base.view.ConstraintRadioGroup.OnCheckedChangeListener
            public void onCheckedChanged(@NotNull ConstraintRadioGroup group, @NotNull CompoundButton checkedButton) {
                Intrinsics.checkNotNullParameter(group, "group");
                Intrinsics.checkNotNullParameter(checkedButton, "checkedButton");
                ViewKt.gone(fragmentWatchFaceDiyBinding.c);
                int id = checkedButton.getId();
                DiyWatchFaceSettingBean diyWatchFaceSettingBean = null;
                if (id == R.id.rb_text1) {
                    int color = ContextCompat.getColor(this.getActivity(), R.color.color_FFFFFF);
                    DiyWatchFaceSettingBean diyWatchFaceSettingBean2 = this.diySettingBean;
                    if (diyWatchFaceSettingBean2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                        diyWatchFaceSettingBean2 = null;
                    }
                    diyWatchFaceSettingBean2.setTextColor(color);
                    this.colorFilter(color);
                } else if (id == R.id.rb_text2) {
                    int color2 = ContextCompat.getColor(this.getActivity(), R.color.watch_face_diy_3);
                    DiyWatchFaceSettingBean diyWatchFaceSettingBean3 = this.diySettingBean;
                    if (diyWatchFaceSettingBean3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                        diyWatchFaceSettingBean3 = null;
                    }
                    diyWatchFaceSettingBean3.setTextColor(color2);
                    this.colorFilter(color2);
                } else if (id == R.id.rb_text3) {
                    int color3 = ContextCompat.getColor(this.getActivity(), R.color.color_000000);
                    DiyWatchFaceSettingBean diyWatchFaceSettingBean4 = this.diySettingBean;
                    if (diyWatchFaceSettingBean4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                        diyWatchFaceSettingBean4 = null;
                    }
                    diyWatchFaceSettingBean4.setTextColor(color3);
                    this.colorFilter(color3);
                } else if (id == R.id.rb_text4) {
                    int color4 = ContextCompat.getColor(this.getActivity(), R.color.watch_face_diy_1);
                    DiyWatchFaceSettingBean diyWatchFaceSettingBean5 = this.diySettingBean;
                    if (diyWatchFaceSettingBean5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                        diyWatchFaceSettingBean5 = null;
                    }
                    diyWatchFaceSettingBean5.setTextColor(color4);
                    this.colorFilter(color4);
                } else if (id == R.id.rb_text5) {
                    int color5 = ContextCompat.getColor(this.getActivity(), R.color.watch_face_diy_2);
                    DiyWatchFaceSettingBean diyWatchFaceSettingBean6 = this.diySettingBean;
                    if (diyWatchFaceSettingBean6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                        diyWatchFaceSettingBean6 = null;
                    }
                    diyWatchFaceSettingBean6.setTextColor(color5);
                    this.colorFilter(color5);
                } else if (id == R.id.rb_text6) {
                    int color6 = ContextCompat.getColor(this.getActivity(), R.color.watch_face_diy_6);
                    DiyWatchFaceSettingBean diyWatchFaceSettingBean7 = this.diySettingBean;
                    if (diyWatchFaceSettingBean7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                        diyWatchFaceSettingBean7 = null;
                    }
                    diyWatchFaceSettingBean7.setTextColor(color6);
                    this.colorFilter(color6);
                } else if (id == R.id.rb_text7) {
                    int color7 = ContextCompat.getColor(this.getActivity(), R.color.watch_face_diy_5);
                    DiyWatchFaceSettingBean diyWatchFaceSettingBean8 = this.diySettingBean;
                    if (diyWatchFaceSettingBean8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                        diyWatchFaceSettingBean8 = null;
                    }
                    diyWatchFaceSettingBean8.setTextColor(color7);
                    this.colorFilter(color7);
                } else if (id == R.id.rb_text8) {
                    ViewKt.visible(fragmentWatchFaceDiyBinding.c);
                }
                DiyWatchFaceViewModel diyViewModel = this.getDiyViewModel();
                DiyWatchFaceSettingBean diyWatchFaceSettingBean9 = this.diySettingBean;
                if (diyWatchFaceSettingBean9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                } else {
                    diyWatchFaceSettingBean = diyWatchFaceSettingBean9;
                }
                diyViewModel.saveSetting(diyWatchFaceSettingBean);
            }
        });
        LiveData<List<CustomFaceEntity>> localPics = getDiyViewModel().getLocalPics();
        final Function1<List<? extends CustomFaceEntity>, Unit> function1 = new Function1<List<? extends CustomFaceEntity>, Unit>() { // from class: com.qcwireless.smart.ui.plate.diy.WatchFaceDiyFragment.loadDataOnce.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<? extends CustomFaceEntity> list) {
                invoke2((List<CustomFaceEntity>) list);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<CustomFaceEntity> list) {
                if (list != null) {
                    WatchFaceDiyFragment.this.customizePics.clear();
                    WatchFaceDiyFragment.this.customizePics.addAll(list);
                }
                WatchFaceDiyFragment.this.getDiyViewModel().queryDiySetting(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), WatchFaceDiyFragment.this.phoneWidth);
            }
        };
        localPics.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.k8.g
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                WatchFaceDiyFragment.loadDataOnce$lambda$1(function1, obj);
            }
        });
        WatchFaceTagAdapter watchFaceTagAdapter5 = this.tagAdapter;
        if (watchFaceTagAdapter5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tagAdapter");
            watchFaceTagAdapter5 = null;
        }
        watchFaceTagAdapter5.setOnItemSingleSelectListener(new WeekDayAdapter.OnItemSingleSelectListener() { // from class: com.realsil.sdk.bbpro.k8.h
            @Override // com.qcwireless.smart.ui.device.week.adapter.WeekDayAdapter.OnItemSingleSelectListener
            public final void onSelected(int i, boolean z) {
                WatchFaceDiyFragment.loadDataOnce$lambda$2(this.a, i, z);
            }
        });
        FragmentWatchFaceDiyBinding fragmentWatchFaceDiyBinding3 = this.binding;
        if (fragmentWatchFaceDiyBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentWatchFaceDiyBinding3 = null;
        }
        ImageView imageView4 = fragmentWatchFaceDiyBinding3.l;
        FragmentWatchFaceDiyBinding fragmentWatchFaceDiyBinding4 = this.binding;
        if (fragmentWatchFaceDiyBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentWatchFaceDiyBinding2 = fragmentWatchFaceDiyBinding4;
        }
        GlobalKt.setOnClickListener(new View[]{imageView4, fragmentWatchFaceDiyBinding2.b}, new Function1<View, Unit>() { // from class: com.qcwireless.smart.ui.plate.diy.WatchFaceDiyFragment.loadDataOnce.4
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(View view) {
                invoke2(view);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull View setOnClickListener) {
                Intrinsics.checkNotNullParameter(setOnClickListener, "$this$setOnClickListener");
                FragmentWatchFaceDiyBinding fragmentWatchFaceDiyBinding5 = WatchFaceDiyFragment.this.binding;
                DiyWatchFaceSettingBean diyWatchFaceSettingBean = null;
                if (fragmentWatchFaceDiyBinding5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentWatchFaceDiyBinding5 = null;
                }
                if (Intrinsics.areEqual(setOnClickListener, fragmentWatchFaceDiyBinding5.l)) {
                    if (BleOperateManager.getInstance().isConnected()) {
                        WatchFaceDiyFragment.this.showPictureSelectorDialog();
                        return;
                    }
                    String string = WatchFaceDiyFragment.this.getString(R.string.qc_text_75);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    GlobalKt.showToast$default(string, 0, 1, null);
                    return;
                }
                FragmentWatchFaceDiyBinding fragmentWatchFaceDiyBinding6 = WatchFaceDiyFragment.this.binding;
                if (fragmentWatchFaceDiyBinding6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentWatchFaceDiyBinding6 = null;
                }
                if (Intrinsics.areEqual(setOnClickListener, fragmentWatchFaceDiyBinding6.b)) {
                    if (!NetWorkUtils.INSTANCE.isNetworkAvailable(WatchFaceDiyFragment.this.getActivity())) {
                        String string2 = WatchFaceDiyFragment.this.getString(R.string.qc_text_223);
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        GlobalKt.showToast$default(string2, 0, 1, null);
                        return;
                    }
                    if (!BleOperateManager.getInstance().isConnected()) {
                        String string3 = WatchFaceDiyFragment.this.getString(R.string.qc_text_75);
                        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                        GlobalKt.showToast$default(string3, 0, 1, null);
                        return;
                    }
                    DiyWatchFaceSettingBean diyWatchFaceSettingBean2 = WatchFaceDiyFragment.this.diySettingBean;
                    if (diyWatchFaceSettingBean2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                        diyWatchFaceSettingBean2 = null;
                    }
                    XLog.i(diyWatchFaceSettingBean2.getLocalImageUrl());
                    DiyWatchFaceSettingBean diyWatchFaceSettingBean3 = WatchFaceDiyFragment.this.diySettingBean;
                    if (diyWatchFaceSettingBean3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                        diyWatchFaceSettingBean3 = null;
                    }
                    if (diyWatchFaceSettingBean3.getLocalImageUrl().length() == 0) {
                        return;
                    }
                    DiyWatchFaceSettingBean diyWatchFaceSettingBean4 = WatchFaceDiyFragment.this.diySettingBean;
                    if (diyWatchFaceSettingBean4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                        diyWatchFaceSettingBean4 = null;
                    }
                    diyWatchFaceSettingBean4.setPicLight(WatchFaceDiyFragment.this.picLight);
                    DiyWatchFaceViewModel diyViewModel = WatchFaceDiyFragment.this.getDiyViewModel();
                    DiyWatchFaceSettingBean diyWatchFaceSettingBean5 = WatchFaceDiyFragment.this.diySettingBean;
                    if (diyWatchFaceSettingBean5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                    } else {
                        diyWatchFaceSettingBean = diyWatchFaceSettingBean5;
                    }
                    diyViewModel.saveImageAndSendToDevice(diyWatchFaceSettingBean);
                    WatchFaceDiyFragment.this.showLoadingDialogTimeout(90000);
                }
            }
        });
        LiveData<DiyWatchFaceSettingBean> uiState = getDiyViewModel().getUiState();
        final Function1<DiyWatchFaceSettingBean, Unit> function12 = new Function1<DiyWatchFaceSettingBean, Unit>() { // from class: com.qcwireless.smart.ui.plate.diy.WatchFaceDiyFragment.loadDataOnce.5
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DiyWatchFaceSettingBean diyWatchFaceSettingBean) {
                invoke2(diyWatchFaceSettingBean);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(DiyWatchFaceSettingBean diyWatchFaceSettingBean) {
                WatchFaceDiyFragment watchFaceDiyFragment = WatchFaceDiyFragment.this;
                Intrinsics.checkNotNull(diyWatchFaceSettingBean);
                watchFaceDiyFragment.diySettingBean = diyWatchFaceSettingBean;
                WatchFaceDiyFragment.this.getDiyViewModel().setZoom(diyWatchFaceSettingBean.getRoom());
                WatchFaceDiyFragment watchFaceDiyFragment2 = WatchFaceDiyFragment.this;
                DiyWatchFaceSettingBean diyWatchFaceSettingBean2 = watchFaceDiyFragment2.diySettingBean;
                if (diyWatchFaceSettingBean2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                    diyWatchFaceSettingBean2 = null;
                }
                watchFaceDiyFragment2.picLight = diyWatchFaceSettingBean2.getPicLight();
                for (CustomFaceEntity customFaceEntity : WatchFaceDiyFragment.this.customizePics) {
                    int type = customFaceEntity.getType();
                    if (type == 1) {
                        DiyWatchFaceSettingBean diyWatchFaceSettingBean3 = WatchFaceDiyFragment.this.diySettingBean;
                        if (diyWatchFaceSettingBean3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                            diyWatchFaceSettingBean3 = null;
                        }
                        diyWatchFaceSettingBean3.setLocalHourImageUrl(customFaceEntity.getLocalUrl());
                    } else if (type == 2) {
                        DiyWatchFaceSettingBean diyWatchFaceSettingBean4 = WatchFaceDiyFragment.this.diySettingBean;
                        if (diyWatchFaceSettingBean4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                            diyWatchFaceSettingBean4 = null;
                        }
                        diyWatchFaceSettingBean4.setLocalBatteryImageUrl(customFaceEntity.getLocalUrl());
                    } else if (type == 3) {
                        DiyWatchFaceSettingBean diyWatchFaceSettingBean5 = WatchFaceDiyFragment.this.diySettingBean;
                        if (diyWatchFaceSettingBean5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                            diyWatchFaceSettingBean5 = null;
                        }
                        diyWatchFaceSettingBean5.setLocalDataImageUrl(customFaceEntity.getLocalUrl());
                    } else if (type == 401) {
                        DiyWatchFaceSettingBean diyWatchFaceSettingBean6 = WatchFaceDiyFragment.this.diySettingBean;
                        if (diyWatchFaceSettingBean6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                            diyWatchFaceSettingBean6 = null;
                        }
                        diyWatchFaceSettingBean6.setNeedleBgLocal(customFaceEntity.getLocalUrl());
                    } else if (type == 666) {
                        DiyWatchFaceSettingBean diyWatchFaceSettingBean7 = WatchFaceDiyFragment.this.diySettingBean;
                        if (diyWatchFaceSettingBean7 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("diySettingBean");
                            diyWatchFaceSettingBean7 = null;
                        }
                        diyWatchFaceSettingBean7.setLocalDefaultImageUrl(customFaceEntity.getLocalUrl());
                    }
                }
                WatchFaceDiyFragment.this.readDeviceInfo(diyWatchFaceSettingBean);
            }
        };
        uiState.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.k8.i
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                WatchFaceDiyFragment.loadDataOnce$lambda$3(function12, obj);
            }
        });
        LiveData<DiyWatchFaceViewModel.ProgressUI> uiProgressState = getDiyViewModel().getUiProgressState();
        final Function1<DiyWatchFaceViewModel.ProgressUI, Unit> function13 = new Function1<DiyWatchFaceViewModel.ProgressUI, Unit>() { // from class: com.qcwireless.smart.ui.plate.diy.WatchFaceDiyFragment.loadDataOnce.6
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DiyWatchFaceViewModel.ProgressUI progressUI) {
                invoke2(progressUI);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(DiyWatchFaceViewModel.ProgressUI progressUI) {
                FragmentWatchFaceDiyBinding fragmentWatchFaceDiyBinding5 = WatchFaceDiyFragment.this.binding;
                if (fragmentWatchFaceDiyBinding5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentWatchFaceDiyBinding5 = null;
                }
                fragmentWatchFaceDiyBinding5.b.reset();
                FragmentWatchFaceDiyBinding fragmentWatchFaceDiyBinding6 = WatchFaceDiyFragment.this.binding;
                if (fragmentWatchFaceDiyBinding6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentWatchFaceDiyBinding6 = null;
                }
                fragmentWatchFaceDiyBinding6.b.setProgress(progressUI.getProgress());
                FragmentWatchFaceDiyBinding fragmentWatchFaceDiyBinding7 = WatchFaceDiyFragment.this.binding;
                if (fragmentWatchFaceDiyBinding7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentWatchFaceDiyBinding7 = null;
                }
                fragmentWatchFaceDiyBinding7.b.setText(WatchFaceDiyFragment.this.getString(R.string.qc_text_331, progressUI.getProgress() + "%"));
                if (!WatchFaceDiyFragment.this.isDialogShowing()) {
                    WatchFaceDiyFragment.this.showLoadingDialogTimeout(60000);
                }
                if (progressUI.getSuccess()) {
                    WatchFaceDiyFragment.this.dismissLoadingDialog();
                    FragmentWatchFaceDiyBinding fragmentWatchFaceDiyBinding8 = WatchFaceDiyFragment.this.binding;
                    if (fragmentWatchFaceDiyBinding8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentWatchFaceDiyBinding8 = null;
                    }
                    fragmentWatchFaceDiyBinding8.b.setText(WatchFaceDiyFragment.this.getString(R.string.qc_text_79));
                    String string = WatchFaceDiyFragment.this.getString(R.string.qc_text_332);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    GlobalKt.showToast$default(string, 0, 1, null);
                }
            }
        };
        uiProgressState.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.k8.j
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                WatchFaceDiyFragment.loadDataOnce$lambda$4(function13, obj);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        this.imagePicker.onActivityResult(this, requestCode, resultCode, data);
    }

    @Override // com.qcwireless.smart.ui.base.BaseFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentWatchFaceDiyBinding fragmentWatchFaceDiyBindingInflate = FragmentWatchFaceDiyBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(fragmentWatchFaceDiyBindingInflate, "inflate(...)");
        this.binding = fragmentWatchFaceDiyBindingInflate;
        EventBus.getDefault().register(this);
        FragmentWatchFaceDiyBinding fragmentWatchFaceDiyBinding = this.binding;
        if (fragmentWatchFaceDiyBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentWatchFaceDiyBinding = null;
        }
        return fragmentWatchFaceDiyBinding.getRoot();
    }

    @Override // com.qcwireless.smart.ui.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onMessageEvent(@NotNull MessageEvent messageEvent) {
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        if ((messageEvent instanceof RefreshEvent) && Intrinsics.areEqual(WatchFaceDiyFragment.class, ((RefreshEvent) messageEvent).getActivityClass())) {
            getDiyViewModel().customizePicFromLocal();
        }
        if (!(messageEvent instanceof BluetoothEvent) || ((BluetoothEvent) messageEvent).getConnect()) {
            return;
        }
        FragmentWatchFaceDiyBinding fragmentWatchFaceDiyBinding = this.binding;
        FragmentWatchFaceDiyBinding fragmentWatchFaceDiyBinding2 = null;
        if (fragmentWatchFaceDiyBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentWatchFaceDiyBinding = null;
        }
        fragmentWatchFaceDiyBinding.b.reset();
        FragmentWatchFaceDiyBinding fragmentWatchFaceDiyBinding3 = this.binding;
        if (fragmentWatchFaceDiyBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentWatchFaceDiyBinding3 = null;
        }
        fragmentWatchFaceDiyBinding3.b.setProgress(100);
        FragmentWatchFaceDiyBinding fragmentWatchFaceDiyBinding4 = this.binding;
        if (fragmentWatchFaceDiyBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentWatchFaceDiyBinding2 = fragmentWatchFaceDiyBinding4;
        }
        fragmentWatchFaceDiyBinding2.b.setText(getString(R.string.qc_text_79));
        dismissLoadingDialog();
    }

    @Override // com.qcwireless.smart.ui.base.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (BleOperateManager.getInstance().isConnected()) {
            return;
        }
        FragmentWatchFaceDiyBinding fragmentWatchFaceDiyBinding = this.binding;
        FragmentWatchFaceDiyBinding fragmentWatchFaceDiyBinding2 = null;
        if (fragmentWatchFaceDiyBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentWatchFaceDiyBinding = null;
        }
        fragmentWatchFaceDiyBinding.f.setVisibility(4);
        FragmentWatchFaceDiyBinding fragmentWatchFaceDiyBinding3 = this.binding;
        if (fragmentWatchFaceDiyBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentWatchFaceDiyBinding2 = fragmentWatchFaceDiyBinding3;
        }
        fragmentWatchFaceDiyBinding2.p.setVisibility(4);
    }

    public final void setCallback(@NotNull ImagePicker.Callback callback) {
        Intrinsics.checkNotNullParameter(callback, "<set-?>");
        this.callback = callback;
    }
}
