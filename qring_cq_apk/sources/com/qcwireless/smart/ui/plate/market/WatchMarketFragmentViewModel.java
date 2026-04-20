package com.qcwireless.smart.ui.plate.market;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.androidnetworking.AndroidNetworking;
import com.androidnetworking.common.Priority;
import com.androidnetworking.error.ANError;
import com.androidnetworking.interfaces.DownloadListener;
import com.androidnetworking.interfaces.DownloadProgressListener;
import com.baidu.location.BDLocation;
import com.elvishew.xlog.XLog;
import com.oudmon.ble.base.communication.file.FileHandle;
import com.oudmon.ble.base.communication.file.PlateEntity;
import com.oudmon.ble.base.communication.file.SimpleCallback;
import com.qcwireless.smart.QCApplication;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.utils.FileUtils;
import com.qcwireless.smart.ui.base.BaseViewModel;
import com.qcwireless.smart.ui.base.bean.response.device.CustomDialResp;
import com.qcwireless.smart.ui.base.repository.dao.QcDatabase;
import com.qcwireless.smart.ui.base.repository.dao.QcWatchFaceDao;
import com.qcwireless.smart.ui.base.repository.entity.CustomFaceEntity;
import com.qcwireless.smart.ui.base.repository.entity.WatchFace;
import com.qcwireless.smart.ui.base.repository.watchface.ListenerBean;
import com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository;
import com.qcwireless.smart.ui.base.repository.watchface.WatchFaceState;
import com.qcwireless.smart.ui.plate.bean.DeviceWatchFaceBean;
import com.qcwireless.smart.ui.plate.bean.MarketWatchFaceBean;
import com.qcwireless.smart.ui.plate.market.WatchMarketFragmentViewModel;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001:\u0003Z[\\B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0011\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0010J\r\u0010\u0013\u001a\u00020\b¢\u0006\u0004\b\u0013\u0010\fJ\r\u0010\u0014\u001a\u00020\b¢\u0006\u0004\b\u0014\u0010\fJ\r\u0010\u0015\u001a\u00020\b¢\u0006\u0004\b\u0015\u0010\fJ\u0015\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0006¢\u0006\u0004\b\u0017\u0010\nJ\u0015\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\nJ\u0015\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\nJ\u001d\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0006¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u001d\u0010(\u001a\b\u0012\u0004\u0012\u00020\r0#8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001d\u0010+\u001a\b\u0012\u0004\u0012\u00020\r0#8\u0006¢\u0006\f\n\u0004\b)\u0010%\u001a\u0004\b*\u0010'R\u001d\u0010.\u001a\b\u0012\u0004\u0012\u00020\r0#8\u0006¢\u0006\f\n\u0004\b,\u0010%\u001a\u0004\b-\u0010'R\u001d\u00101\u001a\b\u0012\u0004\u0012\u00020\r0#8\u0006¢\u0006\f\n\u0004\b/\u0010%\u001a\u0004\b0\u0010'R\u001d\u00105\u001a\b\u0012\u0004\u0012\u0002020#8\u0006¢\u0006\f\n\u0004\b3\u0010%\u001a\u0004\b4\u0010'R\u001d\u00108\u001a\b\u0012\u0004\u0012\u0002020#8\u0006¢\u0006\f\n\u0004\b6\u0010%\u001a\u0004\b7\u0010'R#\u0010>\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u000202098\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u001a\u0010C\u001a\b\u0012\u0004\u0012\u00020@0?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0018\u0010G\u001a\u00060DR\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u001a\u0010J\u001a\b\u0012\u0004\u0012\u00020H0?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010BR\u001a\u0010L\u001a\b\u0012\u0004\u0012\u00020@0?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010BR\u001a\u0010O\u001a\b\u0012\u0004\u0012\u00020M0?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010BR\u0017\u0010S\u001a\b\u0012\u0004\u0012\u00020@0P8F¢\u0006\u0006\u001a\u0004\bQ\u0010RR\u0017\u0010U\u001a\b\u0012\u0004\u0012\u00020H0P8F¢\u0006\u0006\u001a\u0004\bT\u0010RR\u0017\u0010W\u001a\b\u0012\u0004\u0012\u00020@0P8F¢\u0006\u0006\u001a\u0004\bV\u0010RR\u0017\u0010Y\u001a\b\u0012\u0004\u0012\u00020M0P8F¢\u0006\u0006\u001a\u0004\bX\u0010R¨\u0006]"}, d2 = {"Lcom/qcwireless/smart/ui/plate/market/WatchMarketFragmentViewModel;", "Lcom/qcwireless/smart/ui/base/BaseViewModel;", "Lcom/qcwireless/smart/ui/base/repository/watchface/WatchFaceRepository;", "watchFaceRepository", "<init>", "(Lcom/qcwireless/smart/ui/base/repository/watchface/WatchFaceRepository;)V", "", "hwVersion", "", "customDeviceWatchFace", "(Ljava/lang/String;)V", "getMarketWatchFace", "()V", "Lcom/qcwireless/smart/ui/plate/bean/MarketWatchFaceBean;", "item", "downloadWatchFaceImageFileNotExists", "(Lcom/qcwireless/smart/ui/plate/bean/MarketWatchFaceBean;)V", "downloadWatchFaceNotExists", "downloadWatchFaceNotExistsNotRepeat", "checkCustomizeWatchFace", "initCallback", "getWatchFaceFromDevice", "name", "deleteWatchFaceToDevice", "execWatchFaceToDeviceByName", "queryByName", "binPath", "execWatchFaceToDevice", "(Ljava/lang/String;Ljava/lang/String;)V", "a", "Lcom/qcwireless/smart/ui/base/repository/watchface/WatchFaceRepository;", "Lcom/qcwireless/smart/ui/base/repository/dao/QcWatchFaceDao;", "b", "Lcom/qcwireless/smart/ui/base/repository/dao/QcWatchFaceDao;", "watchFaceDao", "", "c", "Ljava/util/List;", "getMarketList", "()Ljava/util/List;", "marketList", "d", "getMarketListBackup", "marketListBackup", "e", "getStoreList", "storeList", "f", "getStoreListFromServer", "storeListFromServer", "Lcom/qcwireless/smart/ui/plate/bean/DeviceWatchFaceBean;", "g", "getWatchList", "watchList", "h", "getWatchListBackUp", "watchListBackUp", "", "i", "Ljava/util/Map;", "getLocalWatchFace", "()Ljava/util/Map;", "localWatchFace", "Landroidx/lifecycle/MutableLiveData;", "Lcom/qcwireless/smart/ui/plate/market/WatchMarketFragmentViewModel$WatchMarketUI;", "j", "Landroidx/lifecycle/MutableLiveData;", "_uiState", "Lcom/qcwireless/smart/ui/plate/market/WatchMarketFragmentViewModel$Callback;", "k", "Lcom/qcwireless/smart/ui/plate/market/WatchMarketFragmentViewModel$Callback;", "callback", "Lcom/qcwireless/smart/ui/plate/market/WatchMarketFragmentViewModel$ProgressUI;", "l", "_progressValue", "m", "_marketState", "Lcom/qcwireless/smart/ui/base/repository/watchface/ListenerBean;", "n", "_fileDownloadSuccess", "Landroidx/lifecycle/LiveData;", "getUiState", "()Landroidx/lifecycle/LiveData;", "uiState", "getProgressValue", "progressValue", "getMarketState", "marketState", "getFileDownloadSuccess", "fileDownloadSuccess", "Callback", "ProgressUI", "WatchMarketUI", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class WatchMarketFragmentViewModel extends BaseViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final WatchFaceRepository watchFaceRepository;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final QcWatchFaceDao watchFaceDao;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final List marketList;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final List marketListBackup;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final List storeList;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final List storeListFromServer;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final List watchList;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final List watchListBackUp;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Map localWatchFace;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final MutableLiveData _uiState;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Callback callback;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final MutableLiveData _progressValue;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final MutableLiveData _marketState;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final MutableLiveData _fileDownloadSuccess;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\bH\u0016J\u0018\u0010\u000b\u001a\u00020\u00042\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rH\u0016J\u0010\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\u0010"}, d2 = {"Lcom/qcwireless/smart/ui/plate/market/WatchMarketFragmentViewModel$Callback;", "Lcom/oudmon/ble/base/communication/file/SimpleCallback;", "(Lcom/qcwireless/smart/ui/plate/market/WatchMarketFragmentViewModel;)V", "onComplete", "", "onDeletePlate", "onDeletePlateError", "code", "", "onProgress", "percent", "onUpdatePlate", "array", "", "Lcom/oudmon/ble/base/communication/file/PlateEntity;", "onUpdatePlateError", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class Callback extends SimpleCallback {
        public Callback() {
        }

        @Override // com.oudmon.ble.base.communication.file.SimpleCallback, com.oudmon.ble.base.communication.file.ICallback
        public void onComplete() {
            if (FileHandle.getInstance().getCurrFileType() == 1) {
                WatchMarketFragmentViewModel.this._progressValue.postValue(new ProgressUI(100, true, false, false, false));
            }
        }

        @Override // com.oudmon.ble.base.communication.file.SimpleCallback, com.oudmon.ble.base.communication.file.ICallback
        public void onDeletePlate() {
            WatchMarketFragmentViewModel.this._progressValue.postValue(new ProgressUI(100, false, false, true, false));
        }

        @Override // com.oudmon.ble.base.communication.file.SimpleCallback, com.oudmon.ble.base.communication.file.ICallback
        public void onDeletePlateError(int code) {
            WatchMarketFragmentViewModel.this._progressValue.postValue(new ProgressUI(code, false, false, false, true));
        }

        @Override // com.oudmon.ble.base.communication.file.SimpleCallback, com.oudmon.ble.base.communication.file.ICallback
        public void onProgress(int percent) {
            if (FileHandle.getInstance().getCurrFileType() == 1) {
                WatchMarketFragmentViewModel.this._progressValue.postValue(new ProgressUI(percent, false, true, false, false));
            }
        }

        @Override // com.oudmon.ble.base.communication.file.SimpleCallback, com.oudmon.ble.base.communication.file.ICallback
        public void onUpdatePlate(@Nullable final List<PlateEntity> array) {
            final WatchMarketFragmentViewModel watchMarketFragmentViewModel = WatchMarketFragmentViewModel.this;
            ThreadExtKt.ktxRunOnBgSingle(this, new Function1<Callback, Unit>() { // from class: com.qcwireless.smart.ui.plate.market.WatchMarketFragmentViewModel$Callback$onUpdatePlate$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(WatchMarketFragmentViewModel.Callback callback) {
                    invoke2(callback);
                    return Unit.a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull WatchMarketFragmentViewModel.Callback ktxRunOnBgSingle) {
                    Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    List<WatchFace> listQueryWatchFaceListByVersion = watchMarketFragmentViewModel.watchFaceRepository.queryWatchFaceListByVersion();
                    if (listQueryWatchFaceListByVersion != null) {
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = new ArrayList();
                        for (WatchFace watchFace : listQueryWatchFaceListByVersion) {
                            if (watchFace.getLocalBinUrl().length() > 0 && watchFace.getLocalImageUrl().length() > 0) {
                                arrayList4.add(new MarketWatchFaceBean(watchFace, 0));
                            }
                            arrayList3.add(new MarketWatchFaceBean(watchFace, 0));
                        }
                        arrayList.addAll(arrayList3);
                    }
                    if (array != null) {
                        arrayList2.clear();
                        watchMarketFragmentViewModel.getLocalWatchFace().clear();
                        for (PlateEntity plateEntity : array) {
                            WatchFaceRepository watchFaceRepository = watchMarketFragmentViewModel.watchFaceRepository;
                            String mPlateName = plateEntity.b;
                            Intrinsics.checkNotNullExpressionValue(mPlateName, "mPlateName");
                            WatchFace watchFaceQueryByName = watchFaceRepository.queryByName(mPlateName);
                            if (watchFaceQueryByName != null) {
                                DeviceWatchFaceBean deviceWatchFaceBean = new DeviceWatchFaceBean(watchFaceQueryByName, plateEntity.a);
                                arrayList2.add(deviceWatchFaceBean);
                                Map<String, DeviceWatchFaceBean> localWatchFace = watchMarketFragmentViewModel.getLocalWatchFace();
                                String mPlateName2 = plateEntity.b;
                                Intrinsics.checkNotNullExpressionValue(mPlateName2, "mPlateName");
                                localWatchFace.put(mPlateName2, deviceWatchFaceBean);
                            } else {
                                String mPlateName3 = plateEntity.b;
                                Intrinsics.checkNotNullExpressionValue(mPlateName3, "mPlateName");
                                DeviceWatchFaceBean deviceWatchFaceBean2 = new DeviceWatchFaceBean(new WatchFace(mPlateName3, "", "", "", 2.0f, 1, "ui", "", "", (int) UserConfig.INSTANCE.getInstance().getWatchFaceMarketVersion(), 1), plateEntity.a);
                                arrayList2.add(deviceWatchFaceBean2);
                                Map<String, DeviceWatchFaceBean> localWatchFace2 = watchMarketFragmentViewModel.getLocalWatchFace();
                                String mPlateName4 = plateEntity.b;
                                Intrinsics.checkNotNullExpressionValue(mPlateName4, "mPlateName");
                                localWatchFace2.put(mPlateName4, deviceWatchFaceBean2);
                            }
                        }
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            MarketWatchFaceBean marketWatchFaceBean = (MarketWatchFaceBean) it.next();
                            Iterator it2 = arrayList2.iterator();
                            while (it2.hasNext()) {
                                if (Intrinsics.areEqual(marketWatchFaceBean.getWatchFace().getName(), ((DeviceWatchFaceBean) it2.next()).getWatchFace().getName())) {
                                    it.remove();
                                }
                            }
                        }
                        watchMarketFragmentViewModel._uiState.postValue(new WatchMarketFragmentViewModel.WatchMarketUI(arrayList, arrayList2));
                    }
                }
            });
        }

        @Override // com.oudmon.ble.base.communication.file.SimpleCallback, com.oudmon.ble.base.communication.file.ICallback
        public void onUpdatePlateError(int code) {
            WatchMarketFragmentViewModel.this._progressValue.postValue(new ProgressUI(code, false, false, false, true));
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000eJ\u0010\u0010\u0011\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000eJB\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\fJ\u001a\u0010\u0019\u001a\u00020\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\f\"\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b#\u0010!\u001a\u0004\b\u0006\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b$\u0010!\u001a\u0004\b\u0007\u0010\u000eR\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b%\u0010!\u001a\u0004\b&\u0010\u000e¨\u0006'"}, d2 = {"Lcom/qcwireless/smart/ui/plate/market/WatchMarketFragmentViewModel$ProgressUI;", "", "", "progress", "", "success", "isRunning", "isDelete", "error", "<init>", "(IZZZZ)V", "component1", "()I", "component2", "()Z", "component3", "component4", "component5", "copy", "(IZZZZ)Lcom/qcwireless/smart/ui/plate/market/WatchMarketFragmentViewModel$ProgressUI;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "a", "I", "getProgress", "setProgress", "(I)V", "b", "Z", "getSuccess", "c", "d", "e", "getError", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class ProgressUI {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public int progress;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean success;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final boolean isRunning;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final boolean isDelete;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final boolean error;

        public ProgressUI(int i, boolean z, boolean z2, boolean z3, boolean z4) {
            this.progress = i;
            this.success = z;
            this.isRunning = z2;
            this.isDelete = z3;
            this.error = z4;
        }

        public static /* synthetic */ ProgressUI copy$default(ProgressUI progressUI, int i, boolean z, boolean z2, boolean z3, boolean z4, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = progressUI.progress;
            }
            if ((i2 & 2) != 0) {
                z = progressUI.success;
            }
            boolean z5 = z;
            if ((i2 & 4) != 0) {
                z2 = progressUI.isRunning;
            }
            boolean z6 = z2;
            if ((i2 & 8) != 0) {
                z3 = progressUI.isDelete;
            }
            boolean z7 = z3;
            if ((i2 & 16) != 0) {
                z4 = progressUI.error;
            }
            return progressUI.copy(i, z5, z6, z7, z4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getProgress() {
            return this.progress;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getSuccess() {
            return this.success;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getIsRunning() {
            return this.isRunning;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getIsDelete() {
            return this.isDelete;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getError() {
            return this.error;
        }

        @NotNull
        public final ProgressUI copy(int progress, boolean success, boolean isRunning, boolean isDelete, boolean error) {
            return new ProgressUI(progress, success, isRunning, isDelete, error);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ProgressUI)) {
                return false;
            }
            ProgressUI progressUI = (ProgressUI) other;
            return this.progress == progressUI.progress && this.success == progressUI.success && this.isRunning == progressUI.isRunning && this.isDelete == progressUI.isDelete && this.error == progressUI.error;
        }

        public final boolean getError() {
            return this.error;
        }

        public final int getProgress() {
            return this.progress;
        }

        public final boolean getSuccess() {
            return this.success;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v1, types: [int] */
        /* JADX WARN: Type inference failed for: r1v10 */
        /* JADX WARN: Type inference failed for: r1v11 */
        /* JADX WARN: Type inference failed for: r1v12 */
        /* JADX WARN: Type inference failed for: r1v3, types: [int] */
        /* JADX WARN: Type inference failed for: r1v5, types: [int] */
        /* JADX WARN: Type inference failed for: r1v7 */
        /* JADX WARN: Type inference failed for: r1v8 */
        /* JADX WARN: Type inference failed for: r1v9 */
        /* JADX WARN: Type inference failed for: r2v0 */
        /* JADX WARN: Type inference failed for: r2v1, types: [int] */
        /* JADX WARN: Type inference failed for: r2v2 */
        public int hashCode() {
            int iHashCode = Integer.hashCode(this.progress) * 31;
            boolean z = this.success;
            ?? r1 = z;
            if (z) {
                r1 = 1;
            }
            int i = (iHashCode + r1) * 31;
            boolean z2 = this.isRunning;
            ?? r12 = z2;
            if (z2) {
                r12 = 1;
            }
            int i2 = (i + r12) * 31;
            boolean z3 = this.isDelete;
            ?? r13 = z3;
            if (z3) {
                r13 = 1;
            }
            int i3 = (i2 + r13) * 31;
            boolean z4 = this.error;
            return i3 + (z4 ? 1 : z4);
        }

        public final boolean isDelete() {
            return this.isDelete;
        }

        public final boolean isRunning() {
            return this.isRunning;
        }

        public final void setProgress(int i) {
            this.progress = i;
        }

        @NotNull
        public String toString() {
            return "ProgressUI(progress=" + this.progress + ", success=" + this.success + ", isRunning=" + this.isRunning + ", isDelete=" + this.isDelete + ", error=" + this.error + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002¢\u0006\u0004\b\u0007\u0010\bR2\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00030\tj\b\u0012\u0004\u0012\u00020\u0003`\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R2\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u00050\tj\b\u0012\u0004\u0012\u00020\u0005`\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\f\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0013\u0010\u0010¨\u0006\u0014"}, d2 = {"Lcom/qcwireless/smart/ui/plate/market/WatchMarketFragmentViewModel$WatchMarketUI;", "", "", "Lcom/qcwireless/smart/ui/plate/bean/MarketWatchFaceBean;", "marketList", "Lcom/qcwireless/smart/ui/plate/bean/DeviceWatchFaceBean;", "watchList", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "a", "Ljava/util/ArrayList;", "getMarketList", "()Ljava/util/ArrayList;", "setMarketList", "(Ljava/util/ArrayList;)V", "b", "getWatchList", "setWatchList", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class WatchMarketUI {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public ArrayList marketList;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public ArrayList watchList;

        public WatchMarketUI(@NotNull List<MarketWatchFaceBean> marketList, @NotNull List<DeviceWatchFaceBean> watchList) {
            Intrinsics.checkNotNullParameter(marketList, "marketList");
            Intrinsics.checkNotNullParameter(watchList, "watchList");
            this.marketList = new ArrayList();
            this.watchList = new ArrayList();
            this.marketList = (ArrayList) marketList;
            this.watchList = (ArrayList) watchList;
        }

        @NotNull
        public final ArrayList<MarketWatchFaceBean> getMarketList() {
            return this.marketList;
        }

        @NotNull
        public final ArrayList<DeviceWatchFaceBean> getWatchList() {
            return this.watchList;
        }

        public final void setMarketList(@NotNull ArrayList<MarketWatchFaceBean> arrayList) {
            Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
            this.marketList = arrayList;
        }

        public final void setWatchList(@NotNull ArrayList<DeviceWatchFaceBean> arrayList) {
            Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
            this.watchList = arrayList;
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.plate.market.WatchMarketFragmentViewModel$checkCustomizeWatchFace$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.plate.market.WatchMarketFragmentViewModel$checkCustomizeWatchFace$1", f = "WatchMarketFragmentViewModel.kt", i = {}, l = {BDLocation.TypeNetWorkLocation, BDLocation.TypeServerDecryptError}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return WatchMarketFragmentViewModel.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                WatchFaceRepository watchFaceRepository = WatchMarketFragmentViewModel.this.watchFaceRepository;
                this.label = 1;
                obj = watchFaceRepository.getCustomizeParamsFromLocalByType(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Unit.a;
                }
                ResultKt.throwOnFailure(obj);
            }
            final WatchMarketFragmentViewModel watchMarketFragmentViewModel = WatchMarketFragmentViewModel.this;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.plate.market.WatchMarketFragmentViewModel.checkCustomizeWatchFace.1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((CustomFaceEntity) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@Nullable CustomFaceEntity customFaceEntity, @NotNull Continuation<? super Unit> continuation) {
                    XLog.i(customFaceEntity);
                    if (customFaceEntity == null) {
                        XLog.i("---customDeviceWatchFace");
                        watchMarketFragmentViewModel.customDeviceWatchFace(UserConfig.INSTANCE.getInstance().getHwVersion());
                    } else {
                        XLog.i("---自定义已经下载");
                    }
                    return Unit.a;
                }
            };
            this.label = 2;
            if (((Flow) obj).collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.plate.market.WatchMarketFragmentViewModel$customDeviceWatchFace$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.plate.market.WatchMarketFragmentViewModel$customDeviceWatchFace$1", f = "WatchMarketFragmentViewModel.kt", i = {}, l = {187, 187}, m = "invokeSuspend", n = {}, s = {})
    public static final class C10871 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $hwVersion;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10871(String str, Continuation<? super C10871> continuation) {
            super(2, continuation);
            this.$hwVersion = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return WatchMarketFragmentViewModel.this.new C10871(this.$hwVersion, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            final WatchMarketFragmentViewModel watchMarketFragmentViewModel;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                WatchFaceRepository watchFaceRepository = WatchMarketFragmentViewModel.this.watchFaceRepository;
                String str = this.$hwVersion;
                WatchMarketFragmentViewModel watchMarketFragmentViewModel2 = WatchMarketFragmentViewModel.this;
                this.L$0 = watchMarketFragmentViewModel2;
                this.label = 1;
                obj = watchFaceRepository.getCustomWatchFaceParams(str, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                watchMarketFragmentViewModel = watchMarketFragmentViewModel2;
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Unit.a;
                }
                watchMarketFragmentViewModel = (WatchMarketFragmentViewModel) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.plate.market.WatchMarketFragmentViewModel$customDeviceWatchFace$1$1$1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((WatchFaceState<CustomDialResp>) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@NotNull WatchFaceState<CustomDialResp> watchFaceState, @NotNull Continuation<? super Unit> continuation) {
                    CustomDialResp customDialRespIsSuccess;
                    List<CustomDialResp.ElementUI> elements;
                    if (watchFaceState.isSuccess() != null && (elements = (customDialRespIsSuccess = watchFaceState.isSuccess()).getElements()) != null) {
                        XLog.i("---customDeviceWatchFace");
                        watchMarketFragmentViewModel.watchFaceRepository.downloadCustomImage(watchFaceState.isSuccess().getBgImage(), elements, customDialRespIsSuccess.getWidth(), customDialRespIsSuccess.getHeight());
                    }
                    return Unit.a;
                }
            };
            this.L$0 = null;
            this.label = 2;
            if (((Flow) obj).collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C10871) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    public WatchMarketFragmentViewModel(@NotNull WatchFaceRepository watchFaceRepository) {
        Intrinsics.checkNotNullParameter(watchFaceRepository, "watchFaceRepository");
        this.watchFaceRepository = watchFaceRepository;
        this.watchFaceDao = QcDatabase.INSTANCE.getDatabase(QCApplication.INSTANCE.getCONTEXT()).qcWatchFaceDao();
        this.marketList = new ArrayList();
        this.marketListBackup = new ArrayList();
        this.storeList = new ArrayList();
        this.storeListFromServer = new ArrayList();
        this.watchList = new ArrayList();
        this.watchListBackUp = new ArrayList();
        this.localWatchFace = new LinkedHashMap();
        this._uiState = new MutableLiveData();
        this.callback = new Callback();
        this._progressValue = new MutableLiveData();
        this._marketState = new MutableLiveData();
        this._fileDownloadSuccess = new MutableLiveData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void customDeviceWatchFace(String hwVersion) {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new C10871(hwVersion, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void downloadWatchFaceNotExists$lambda$0(long j, long j2) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void downloadWatchFaceNotExistsNotRepeat$lambda$1(long j, long j2) {
    }

    public final void checkCustomizeWatchFace() {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new AnonymousClass1(null), 3, null);
    }

    public final void deleteWatchFaceToDevice(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        FileHandle.getInstance().setCurrFileType(1);
        FileHandle.getInstance().registerCallback(this.callback);
        FileHandle.getInstance().initRegister();
        FileHandle.getInstance().executeFileDelete(name);
    }

    public final void downloadWatchFaceImageFileNotExists(@NotNull MarketWatchFaceBean item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.watchFaceRepository.downloadWatchFaceImageFileNotExists(item);
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [T, java.lang.String] */
    public final void downloadWatchFaceNotExists(@NotNull MarketWatchFaceBean item) {
        Intrinsics.checkNotNullParameter(item, "item");
        FileUtils fileUtils = FileUtils.a;
        final File watchFaceDirFile = fileUtils.getWatchFaceDirFile();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = item.getWatchFace().getName();
        if (fileUtils.fileExists(watchFaceDirFile.getAbsolutePath() + "/" + objectRef.element)) {
            fileUtils.deleteFile(watchFaceDirFile.getAbsolutePath() + "/" + objectRef.element);
        }
        AndroidNetworking.download(item.getWatchFace().getBinUrl(), watchFaceDirFile.toString(), "temp_" + objectRef.element).setTag(objectRef.element).setPriority(Priority.MEDIUM).build().setDownloadProgressListener(new DownloadProgressListener() { // from class: com.realsil.sdk.bbpro.l8.p
            @Override // com.androidnetworking.interfaces.DownloadProgressListener
            public final void onProgress(long j, long j2) {
                WatchMarketFragmentViewModel.downloadWatchFaceNotExists$lambda$0(j, j2);
            }
        }).startDownload(new DownloadListener() { // from class: com.qcwireless.smart.ui.plate.market.WatchMarketFragmentViewModel.downloadWatchFaceNotExists.2
            @Override // com.androidnetworking.interfaces.DownloadListener
            public void onDownloadComplete() {
                XLog.i("temp_" + objectRef.element);
                final Ref.ObjectRef objectRef2 = objectRef;
                final WatchMarketFragmentViewModel watchMarketFragmentViewModel = this;
                final File file = watchFaceDirFile;
                ThreadExtKt.ktxRunOnBgSingle(this, new Function1<AnonymousClass2, Unit>() { // from class: com.qcwireless.smart.ui.plate.market.WatchMarketFragmentViewModel$downloadWatchFaceNotExists$2$onDownloadComplete$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(WatchMarketFragmentViewModel.AnonymousClass2 anonymousClass2) {
                        invoke2(anonymousClass2);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull WatchMarketFragmentViewModel.AnonymousClass2 ktxRunOnBgSingle) {
                        Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                        String strSubstringAfter$default = StringsKt.substringAfter$default(objectRef2.element, "temp_", (String) null, 2, (Object) null);
                        com.blankj.utilcode.util.FileUtils.rename(FileUtils.a.getWatchFaceDirFile().getAbsolutePath() + "/temp_" + ((Object) objectRef2.element), strSubstringAfter$default);
                        WatchFace watchFaceQueryWatchFaceByName = watchMarketFragmentViewModel.watchFaceDao.queryWatchFaceByName(strSubstringAfter$default, UserConfig.INSTANCE.getInstance().getHwVersion());
                        if (watchFaceQueryWatchFaceByName != null) {
                            watchFaceQueryWatchFaceByName.setLocalBinUrl(file.getAbsolutePath() + "/" + strSubstringAfter$default);
                            watchMarketFragmentViewModel.watchFaceDao.insert(watchFaceQueryWatchFaceByName);
                            watchMarketFragmentViewModel._fileDownloadSuccess.postValue(new ListenerBean(true, strSubstringAfter$default, 100));
                        }
                    }
                });
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.androidnetworking.interfaces.DownloadListener
            public void onError(@Nullable ANError anError) {
                this._fileDownloadSuccess.postValue(new ListenerBean(false, StringsKt.substringAfter$default((String) objectRef.element, "temp_", (String) null, 2, (Object) null), -1));
            }
        });
    }

    public final void downloadWatchFaceNotExistsNotRepeat(@NotNull MarketWatchFaceBean item) {
        Intrinsics.checkNotNullParameter(item, "item");
        FileUtils fileUtils = FileUtils.a;
        File watchFaceDirFile = fileUtils.getWatchFaceDirFile();
        final String name = item.getWatchFace().getName();
        if (fileUtils.fileExists(watchFaceDirFile.getAbsolutePath() + "/" + name)) {
            fileUtils.deleteFile(watchFaceDirFile.getAbsolutePath() + "/" + name);
        }
        AndroidNetworking.download(item.getWatchFace().getBinUrl(), watchFaceDirFile.toString(), name).setTag((Object) name).setPriority(Priority.MEDIUM).build().setDownloadProgressListener(new DownloadProgressListener() { // from class: com.realsil.sdk.bbpro.l8.o
            @Override // com.androidnetworking.interfaces.DownloadProgressListener
            public final void onProgress(long j, long j2) {
                WatchMarketFragmentViewModel.downloadWatchFaceNotExistsNotRepeat$lambda$1(j, j2);
            }
        }).startDownload(new DownloadListener() { // from class: com.qcwireless.smart.ui.plate.market.WatchMarketFragmentViewModel.downloadWatchFaceNotExistsNotRepeat.2
            @Override // com.androidnetworking.interfaces.DownloadListener
            public void onDownloadComplete() {
                XLog.i(String.valueOf(name));
            }

            @Override // com.androidnetworking.interfaces.DownloadListener
            public void onError(@Nullable ANError anError) {
            }
        });
    }

    public final void execWatchFaceToDevice(@NotNull String name, @NotNull String binPath) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(binPath, "binPath");
        FileHandle.getInstance().setCurrFileType(1);
        FileHandle.getInstance().registerCallback(this.callback);
        FileHandle.getInstance().initRegister();
        if (FileHandle.getInstance().executeFilePrepare(binPath)) {
            FileHandle.getInstance().executeFileInit(name, 54);
        } else {
            this._progressValue.postValue(new ProgressUI(100, false, false, false, true));
        }
    }

    public final void execWatchFaceToDeviceByName(@NotNull final String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<WatchMarketFragmentViewModel, Unit>() { // from class: com.qcwireless.smart.ui.plate.market.WatchMarketFragmentViewModel.execWatchFaceToDeviceByName.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(WatchMarketFragmentViewModel watchMarketFragmentViewModel) {
                invoke2(watchMarketFragmentViewModel);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull WatchMarketFragmentViewModel ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                WatchFace watchFaceQueryByName = ktxRunOnBgSingle.watchFaceRepository.queryByName(name);
                if (watchFaceQueryByName != null) {
                    ktxRunOnBgSingle.execWatchFaceToDevice(watchFaceQueryByName.getName(), watchFaceQueryByName.getLocalBinUrl());
                }
            }
        });
    }

    @NotNull
    public final LiveData<ListenerBean> getFileDownloadSuccess() {
        return this._fileDownloadSuccess;
    }

    @NotNull
    public final Map<String, DeviceWatchFaceBean> getLocalWatchFace() {
        return this.localWatchFace;
    }

    @NotNull
    public final List<MarketWatchFaceBean> getMarketList() {
        return this.marketList;
    }

    @NotNull
    public final List<MarketWatchFaceBean> getMarketListBackup() {
        return this.marketListBackup;
    }

    @NotNull
    public final LiveData<WatchMarketUI> getMarketState() {
        return this._marketState;
    }

    public final void getMarketWatchFace() {
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<WatchMarketFragmentViewModel, Unit>() { // from class: com.qcwireless.smart.ui.plate.market.WatchMarketFragmentViewModel.getMarketWatchFace.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(WatchMarketFragmentViewModel watchMarketFragmentViewModel) {
                invoke2(watchMarketFragmentViewModel);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull WatchMarketFragmentViewModel ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                List<WatchFace> listQueryWatchFaceListByVersion = ktxRunOnBgSingle.watchFaceRepository.queryWatchFaceListByVersion();
                if (listQueryWatchFaceListByVersion != null) {
                    ArrayList arrayList3 = new ArrayList();
                    for (WatchFace watchFace : listQueryWatchFaceListByVersion) {
                        if (ktxRunOnBgSingle.getLocalWatchFace().get(watchFace.getName()) == null) {
                            arrayList3.add(new MarketWatchFaceBean(watchFace, 0));
                        }
                    }
                    arrayList.addAll(arrayList3);
                }
                ktxRunOnBgSingle._marketState.postValue(new WatchMarketUI(arrayList, arrayList2));
            }
        });
    }

    @NotNull
    public final LiveData<ProgressUI> getProgressValue() {
        return this._progressValue;
    }

    @NotNull
    public final List<MarketWatchFaceBean> getStoreList() {
        return this.storeList;
    }

    @NotNull
    public final List<MarketWatchFaceBean> getStoreListFromServer() {
        return this.storeListFromServer;
    }

    @NotNull
    public final LiveData<WatchMarketUI> getUiState() {
        return this._uiState;
    }

    public final void getWatchFaceFromDevice() {
        FileHandle.getInstance().registerCallback(this.callback);
        FileHandle.getInstance().initRegister();
        FileHandle.getInstance().startObtainPlate();
    }

    @NotNull
    public final List<DeviceWatchFaceBean> getWatchList() {
        return this.watchList;
    }

    @NotNull
    public final List<DeviceWatchFaceBean> getWatchListBackUp() {
        return this.watchListBackUp;
    }

    public final void initCallback() {
        FileHandle.getInstance().registerCallback(this.callback);
    }

    public final void queryByName(@NotNull final String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<WatchMarketFragmentViewModel, Unit>() { // from class: com.qcwireless.smart.ui.plate.market.WatchMarketFragmentViewModel.queryByName.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(WatchMarketFragmentViewModel watchMarketFragmentViewModel) {
                invoke2(watchMarketFragmentViewModel);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull WatchMarketFragmentViewModel ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                WatchFace watchFaceQueryByName = ktxRunOnBgSingle.watchFaceRepository.queryByName(name);
                if (watchFaceQueryByName != null) {
                    watchFaceQueryByName.setLocalBinUrl("");
                    FileUtils fileUtils = FileUtils.a;
                    fileUtils.deleteFile(fileUtils.getWatchFaceDirFile().getAbsolutePath() + "/" + watchFaceQueryByName.getName());
                    ktxRunOnBgSingle.watchFaceRepository.updateWatchFaceBean(watchFaceQueryByName);
                }
            }
        });
    }
}
