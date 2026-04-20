package com.qcwireless.smart.ui.home.healthy.adapter;

import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.baidu.location.BDLocation;
import com.baidu.location.LocationConst;
import com.chad.library.adapter.base.BaseMultiItemQuickAdapter;
import com.chad.library.adapter.base.entity.MultiItemEntity;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.elvishew.xlog.Logger;
import com.elvishew.xlog.XLog;
import com.google.firebase.messaging.Constants;
import com.oudmon.ble.base.bluetooth.BleOperateManager;
import com.oudmon.ble.base.communication.CommandHandle;
import com.oudmon.ble.base.communication.ICommandResponse;
import com.oudmon.ble.base.communication.req.StartHeartRateReq;
import com.oudmon.ble.base.communication.req.StopHeartRateReq;
import com.oudmon.ble.base.communication.rsp.StartHeartRateRsp;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.utils.MetricUtilsKt;
import com.qcwireless.smart.base.utils.MoshiUtils;
import com.qcwireless.smart.base.utils.QcDateUtil;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.ui.base.ext.NumberExt;
import com.qcwireless.smart.ui.base.repository.entity.StepTotal;
import com.qcwireless.smart.ui.base.repository.entity.TargetEntity;
import com.qcwireless.smart.ui.base.repository.entity.WorshipTimeEntity;
import com.qcwireless.smart.ui.base.repository.healthy.BloodOxygenRepository;
import com.qcwireless.smart.ui.base.repository.healthy.BloodPressureRepository;
import com.qcwireless.smart.ui.base.repository.healthy.BloodSugarRepository;
import com.qcwireless.smart.ui.base.repository.healthy.HeartRateDetailRepository;
import com.qcwireless.smart.ui.base.repository.healthy.PressureRepository;
import com.qcwireless.smart.ui.base.repository.mine.UserProfileRepository;
import com.qcwireless.smart.ui.base.util.StringUtilsKt;
import com.qcwireless.smart.ui.base.view.ECGView;
import com.qcwireless.smart.ui.base.view.PGHeartSportDetailLineChartView;
import com.qcwireless.smart.ui.base.view.QBloodOxygenLineChartHomeView;
import com.qcwireless.smart.ui.base.view.QBloodPressureChartHomeView;
import com.qcwireless.smart.ui.base.view.QBloodSugarLineChartHomeView;
import com.qcwireless.smart.ui.base.view.QHeartLineChartView;
import com.qcwireless.smart.ui.base.view.QHomeHeartLineChartView;
import com.qcwireless.smart.ui.base.view.QHomeMenstruationView;
import com.qcwireless.smart.ui.base.view.QHrvChartHomeView;
import com.qcwireless.smart.ui.base.view.QMuslimHomeBarChart;
import com.qcwireless.smart.ui.base.view.QPressureLineChartHomeView;
import com.qcwireless.smart.ui.base.view.QSleepHomeNewBarView;
import com.qcwireless.smart.ui.base.view.QTemperatureLineHomeChartView;
import com.qcwireless.smart.ui.base.view.RingCircleProgressView;
import com.qcwireless.smart.ui.friends.bean.FriendsViewBean;
import com.qcwireless.smart.ui.friends.bean.LoverSpaceViewBean;
import com.qcwireless.smart.ui.home.healthy.adapter.MultipleItemQuickAdapter;
import com.qcwireless.smart.ui.home.healthy.bean.LastActivityItem;
import com.qcwireless.smart.ui.home.healthy.bean.LastBloodOxygenItem;
import com.qcwireless.smart.ui.home.healthy.bean.LastBloodPressureItem;
import com.qcwireless.smart.ui.home.healthy.bean.LastBloodSugarItem;
import com.qcwireless.smart.ui.home.healthy.bean.LastBodyTemperatureItem;
import com.qcwireless.smart.ui.home.healthy.bean.LastEcgItem;
import com.qcwireless.smart.ui.home.healthy.bean.LastFriendItem;
import com.qcwireless.smart.ui.home.healthy.bean.LastHeartItem;
import com.qcwireless.smart.ui.home.healthy.bean.LastHrvItem;
import com.qcwireless.smart.ui.home.healthy.bean.LastLoverSpaceItem;
import com.qcwireless.smart.ui.home.healthy.bean.LastMenstruationItem;
import com.qcwireless.smart.ui.home.healthy.bean.LastMuslimItem;
import com.qcwireless.smart.ui.home.healthy.bean.LastMuslimV2Item;
import com.qcwireless.smart.ui.home.healthy.bean.LastOneKeyBean;
import com.qcwireless.smart.ui.home.healthy.bean.LastOneKeyItem;
import com.qcwireless.smart.ui.home.healthy.bean.LastPressureItem;
import com.qcwireless.smart.ui.home.healthy.bean.LastQiblaDirectionItem;
import com.qcwireless.smart.ui.home.healthy.bean.LastSleepItem;
import com.qcwireless.smart.ui.home.healthy.bean.LastSportItem;
import com.qcwireless.smart.ui.home.healthy.bean.MeasureBean;
import com.qcwireless.smart.ui.home.healthy.bean.RescueItem;
import com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel;
import com.qcwireless.smart.ui.home.muslim.bean.RefreshMuslimCardEvent;
import com.qcwireless.smart.ui.home.muslim.utils.MuslimUtilKt;
import com.qcwireless.smart.ui.home.sleep.aigo.AlSleepUtil;
import com.qcwireless.smart.ui.home.sleep.bean.SleepViewBean;
import com.qcwireless.smart.ui.home.sport.bean.HomeSportDetail;
import com.realsil.sdk.bbpro.equalizer.AudioEq;
import com.realsil.sdk.core.bluetooth.connection.le.GattError;
import com.squareup.moshi.Types;
import java.lang.reflect.ParameterizedType;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.math.MathKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Marker;
import skin.support.content.res.SkinCompatResources;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000®\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u0011\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u001d\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0011\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0014\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0017\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001a\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001d\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010 \u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u001fH\u0002¢\u0006\u0004\b \u0010!J\u001f\u0010#\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\"H\u0002¢\u0006\u0004\b#\u0010$J\u001f\u0010&\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020%H\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010*\u001a\u00020\r2\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b*\u0010+J\u001f\u0010-\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020,H\u0002¢\u0006\u0004\b-\u0010.J\u001f\u00100\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020/H\u0002¢\u0006\u0004\b0\u00101J\u001f\u00103\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\f\u001a\u000202H\u0002¢\u0006\u0004\b3\u00104J\u001f\u00105\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\f\u001a\u000202H\u0002¢\u0006\u0004\b5\u00104J\u001f\u00107\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\f\u001a\u000206H\u0002¢\u0006\u0004\b7\u00108J\u001f\u0010:\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\f\u001a\u000209H\u0002¢\u0006\u0004\b:\u0010;J\u001f\u0010=\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020<H\u0003¢\u0006\u0004\b=\u0010>J\u001f\u0010@\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020?H\u0003¢\u0006\u0004\b@\u0010AJ\u001f\u0010B\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020?H\u0003¢\u0006\u0004\bB\u0010AJ\u001f\u0010D\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020CH\u0003¢\u0006\u0004\bD\u0010EJ\u001f\u0010F\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020CH\u0003¢\u0006\u0004\bF\u0010EJ\u001f\u0010H\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020GH\u0002¢\u0006\u0004\bH\u0010IJ\u001f\u0010K\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020JH\u0002¢\u0006\u0004\bK\u0010LJ\u0017\u0010N\u001a\u00020\r2\u0006\u0010*\u001a\u00020MH\u0002¢\u0006\u0004\bN\u0010OJ\u001d\u0010T\u001a\u00020\r2\u0006\u0010Q\u001a\u00020P2\u0006\u0010S\u001a\u00020R¢\u0006\u0004\bT\u0010UJ\r\u0010V\u001a\u00020\r¢\u0006\u0004\bV\u0010WJ-\u0010[\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u00022\f\u0010Z\u001a\b\u0012\u0004\u0012\u00020Y0XH\u0014¢\u0006\u0004\b[\u0010\\J\u001f\u0010[\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0002H\u0014¢\u0006\u0004\b[\u0010]J\u0015\u0010`\u001a\u00020_2\u0006\u0010^\u001a\u00020P¢\u0006\u0004\b`\u0010aJ\u0015\u0010c\u001a\u00020_2\u0006\u0010b\u001a\u00020P¢\u0006\u0004\bc\u0010aR\u001a\u0010h\u001a\b\u0012\u0004\u0012\u00020e0d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010gR(\u0010m\u001a\u0014\u0012\u0004\u0012\u00020P\u0012\n\u0012\b\u0012\u0004\u0012\u00020P0j0i8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010lR\u0016\u0010p\u001a\u00020R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010oR\u0016\u0010r\u001a\u00020R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010oR\u0016\u0010t\u001a\u00020R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010oR\u0016\u0010v\u001a\u00020R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010oR\u0016\u0010x\u001a\u00020R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010oR\u0016\u0010z\u001a\u00020R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\by\u0010oR\u0016\u0010}\u001a\u00020P8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010|R\u0017\u0010\u0080\u0001\u001a\u00020\u00038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b~\u0010\u007fR\u0018\u0010\u0082\u0001\u001a\u00020\u00038\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\b\u0081\u0001\u0010\u007fR\u0018\u0010\u0084\u0001\u001a\u00020\u00038\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\b\u0083\u0001\u0010\u007fR\u0018\u0010\u0086\u0001\u001a\u00020\u00038\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\b\u0085\u0001\u0010\u007fR\u0018\u0010\u0088\u0001\u001a\u00020\u00038\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\b\u0087\u0001\u0010\u007fR\u0018\u0010\u008a\u0001\u001a\u00020\u00038\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\b\u0089\u0001\u0010\u007fR\u0018\u0010\u008e\u0001\u001a\u00030\u008b\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u008d\u0001R(\u0010\u0094\u0001\u001a\u00020P8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\u008f\u0001\u0010|\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001\"\u0006\b\u0092\u0001\u0010\u0093\u0001R(\u0010\u0098\u0001\u001a\u00020P8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\u0095\u0001\u0010|\u001a\u0006\b\u0096\u0001\u0010\u0091\u0001\"\u0006\b\u0097\u0001\u0010\u0093\u0001R\u001d\u0010\u009e\u0001\u001a\u00030\u0099\u00018\u0006¢\u0006\u0010\n\u0006\b\u009a\u0001\u0010\u009b\u0001\u001a\u0006\b\u009c\u0001\u0010\u009d\u0001R(\u0010¢\u0001\u001a\u00020P8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\u009f\u0001\u0010|\u001a\u0006\b \u0001\u0010\u0091\u0001\"\u0006\b¡\u0001\u0010\u0093\u0001R\u001d\u0010¥\u0001\u001a\u00030\u0099\u00018\u0006¢\u0006\u0010\n\u0006\b£\u0001\u0010\u009b\u0001\u001a\u0006\b¤\u0001\u0010\u009d\u0001R\u001c\u0010©\u0001\u001a\u0005\u0018\u00010¦\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b§\u0001\u0010¨\u0001R(\u0010\u00ad\u0001\u001a\u00020P8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\bª\u0001\u0010|\u001a\u0006\b«\u0001\u0010\u0091\u0001\"\u0006\b¬\u0001\u0010\u0093\u0001R\u001d\u0010°\u0001\u001a\u00030\u0099\u00018\u0006¢\u0006\u0010\n\u0006\b®\u0001\u0010\u009b\u0001\u001a\u0006\b¯\u0001\u0010\u009d\u0001R\u0018\u0010²\u0001\u001a\u00020P8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b±\u0001\u0010|R\u001d\u0010µ\u0001\u001a\u00030\u0099\u00018\u0006¢\u0006\u0010\n\u0006\b³\u0001\u0010\u009b\u0001\u001a\u0006\b´\u0001\u0010\u009d\u0001R\u001c\u0010·\u0001\u001a\u0005\u0018\u00010¦\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¶\u0001\u0010¨\u0001R\u001c\u0010¹\u0001\u001a\u0005\u0018\u00010¦\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¸\u0001\u0010¨\u0001R\u0018\u0010½\u0001\u001a\u00030º\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b»\u0001\u0010¼\u0001R(\u0010Á\u0001\u001a\u00020P8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b¾\u0001\u0010|\u001a\u0006\b¿\u0001\u0010\u0091\u0001\"\u0006\bÀ\u0001\u0010\u0093\u0001R(\u0010Å\u0001\u001a\u00020P8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\bÂ\u0001\u0010|\u001a\u0006\bÃ\u0001\u0010\u0091\u0001\"\u0006\bÄ\u0001\u0010\u0093\u0001R\u001d\u0010È\u0001\u001a\u00030\u0099\u00018\u0006¢\u0006\u0010\n\u0006\bÆ\u0001\u0010\u009b\u0001\u001a\u0006\bÇ\u0001\u0010\u009d\u0001R\u001b\u0010Ì\u0001\u001a\t\u0012\u0004\u0012\u00020e0É\u00018F¢\u0006\b\u001a\u0006\bÊ\u0001\u0010Ë\u0001¨\u0006Í\u0001"}, d2 = {"Lcom/qcwireless/smart/ui/home/healthy/adapter/MultipleItemQuickAdapter;", "Lcom/chad/library/adapter/base/BaseMultiItemQuickAdapter;", "Lcom/chad/library/adapter/base/entity/MultiItemEntity;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "Landroid/content/Context;", "context", "", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "<init>", "(Landroid/content/Context;Ljava/util/List;)V", "holder", "Lcom/qcwireless/smart/ui/home/healthy/bean/RescueItem;", "item", "", "updateRescueView", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/qcwireless/smart/ui/home/healthy/bean/RescueItem;)V", "Lcom/qcwireless/smart/ui/home/healthy/bean/LastEcgItem;", "updateEcgView", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/qcwireless/smart/ui/home/healthy/bean/LastEcgItem;)V", "Lcom/qcwireless/smart/ui/home/healthy/bean/LastBloodSugarItem;", "updateBloodSugar", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/qcwireless/smart/ui/home/healthy/bean/LastBloodSugarItem;)V", "Lcom/qcwireless/smart/ui/home/healthy/bean/LastBodyTemperatureItem;", "updateTemperature", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/qcwireless/smart/ui/home/healthy/bean/LastBodyTemperatureItem;)V", "Lcom/qcwireless/smart/ui/home/healthy/bean/LastOneKeyItem;", "updateOneKeyView", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/qcwireless/smart/ui/home/healthy/bean/LastOneKeyItem;)V", "Lcom/qcwireless/smart/ui/home/healthy/bean/LastBloodPressureItem;", "updateBloodPressure", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/qcwireless/smart/ui/home/healthy/bean/LastBloodPressureItem;)V", "Lcom/qcwireless/smart/ui/home/healthy/bean/LastBloodOxygenItem;", "updateBloodOxygen", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/qcwireless/smart/ui/home/healthy/bean/LastBloodOxygenItem;)V", "Lcom/qcwireless/smart/ui/home/healthy/bean/LastMenstruationItem;", "updateMenstruationView", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/qcwireless/smart/ui/home/healthy/bean/LastMenstruationItem;)V", "Lcom/qcwireless/smart/ui/home/healthy/bean/LastSportItem;", "updateSportView", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/qcwireless/smart/ui/home/healthy/bean/LastSportItem;)V", "Landroid/widget/TextView;", "view", "textView", "(Landroid/widget/TextView;)V", "Lcom/qcwireless/smart/ui/home/healthy/bean/LastHrvItem;", "updateHrvView", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/qcwireless/smart/ui/home/healthy/bean/LastHrvItem;)V", "Lcom/qcwireless/smart/ui/home/healthy/bean/LastHeartItem;", "updateHeartView", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/qcwireless/smart/ui/home/healthy/bean/LastHeartItem;)V", "Lcom/qcwireless/smart/ui/home/healthy/bean/LastActivityItem;", "updateLastActivityView", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/qcwireless/smart/ui/home/healthy/bean/LastActivityItem;)V", "updateLastActivityViewPayloads", "Lcom/qcwireless/smart/ui/home/healthy/bean/LastMuslimItem;", "updateMuslimView", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/qcwireless/smart/ui/home/healthy/bean/LastMuslimItem;)V", "Lcom/qcwireless/smart/ui/home/healthy/bean/LastLoverSpaceItem;", "updateLoverSpaceView", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/qcwireless/smart/ui/home/healthy/bean/LastLoverSpaceItem;)V", "Lcom/qcwireless/smart/ui/home/healthy/bean/LastFriendItem;", "updateFriendsView", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/qcwireless/smart/ui/home/healthy/bean/LastFriendItem;)V", "Lcom/qcwireless/smart/ui/home/healthy/bean/LastQiblaDirectionItem;", "updateQiblaDirectionView", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/qcwireless/smart/ui/home/healthy/bean/LastQiblaDirectionItem;)V", "updateQiblaDirectionViewPayload", "Lcom/qcwireless/smart/ui/home/healthy/bean/LastMuslimV2Item;", "updateMuslimV2View", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/qcwireless/smart/ui/home/healthy/bean/LastMuslimV2Item;)V", "updateMuslimV2ViewPayloads", "Lcom/qcwireless/smart/ui/home/healthy/bean/LastPressureItem;", "updatePressureView", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/qcwireless/smart/ui/home/healthy/bean/LastPressureItem;)V", "Lcom/qcwireless/smart/ui/home/healthy/bean/LastSleepItem;", "updateSleepView", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/qcwireless/smart/ui/home/healthy/bean/LastSleepItem;)V", "Landroid/view/View;", "animatorText", "(Landroid/view/View;)V", "", "number", "", "refresh", "updateMuslimCount", "(IZ)V", "removeMeasure", "()V", "", "", "payloads", "convert", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/chad/library/adapter/base/entity/MultiItemEntity;Ljava/util/List;)V", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/chad/library/adapter/base/entity/MultiItemEntity;)V", "ecgType", "", "getEcgTypeStr", "(I)Ljava/lang/String;", "minute", "formatText", "Landroidx/lifecycle/MutableLiveData;", "Lcom/qcwireless/smart/ui/home/healthy/bean/MeasureBean;", "b", "Landroidx/lifecycle/MutableLiveData;", "_clickType", "", "", "c", "Ljava/util/Map;", "sportMap", "d", "Z", "heartStart", "e", "bloodOxygenStart", "f", "pressureStart", "g", "sugarStart", "h", "bloodPressureStart", "i", "muslimUpdate", "j", "I", "muslimCount", "k", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "hearViewHolder", "l", "bloodOxygenHolder", "m", "pressureHolder", "n", "sugarHolder", "o", "bloodPressureHolder", "p", "muslimViewHolder", "Landroid/os/Handler;", "q", "Landroid/os/Handler;", "handler", "r", "getBloodPressureSbp", "()I", "setBloodPressureSbp", "(I)V", "bloodPressureSbp", "s", "getBloodPressureDbp", "setBloodPressureDbp", "bloodPressureDbp", "Ljava/lang/Runnable;", "t", "Ljava/lang/Runnable;", "getBpRunnable", "()Ljava/lang/Runnable;", "bpRunnable", "u", "getBloodOxygenValue", "setBloodOxygenValue", "bloodOxygenValue", "v", "getBloodRunnable", "bloodRunnable", "Lkotlinx/coroutines/Job;", "w", "Lkotlinx/coroutines/Job;", "stepJob", "x", "getHeartValue", "setHeartValue", "heartValue", "y", "getHeartRunnable", "heartRunnable", "z", "sugarValue", "A", "getSugarRunnable", "sugarRunnable", "B", "loverSpaceJob", "C", "friendJob", "Lkotlinx/coroutines/CoroutineScope;", "D", "Lkotlinx/coroutines/CoroutineScope;", "muslimV2Scope", "E", "getCurrentMuslimTimeOffsetTime", "setCurrentMuslimTimeOffsetTime", "currentMuslimTimeOffsetTime", "F", "getPressureValue", "setPressureValue", "pressureValue", "G", "getPressureRunnable", "pressureRunnable", "Landroidx/lifecycle/LiveData;", "getClickType", "()Landroidx/lifecycle/LiveData;", "clickType", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class MultipleItemQuickAdapter extends BaseMultiItemQuickAdapter<MultiItemEntity, BaseViewHolder> {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public final Runnable sugarRunnable;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public Job loverSpaceJob;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public Job friendJob;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final CoroutineScope muslimV2Scope;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public int currentMuslimTimeOffsetTime;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public int pressureValue;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public final Runnable pressureRunnable;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final MutableLiveData _clickType;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public Map sportMap;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public boolean heartStart;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public boolean bloodOxygenStart;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public boolean pressureStart;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public boolean sugarStart;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public boolean bloodPressureStart;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public boolean muslimUpdate;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public int muslimCount;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public BaseViewHolder hearViewHolder;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public BaseViewHolder bloodOxygenHolder;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public BaseViewHolder pressureHolder;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public BaseViewHolder sugarHolder;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public BaseViewHolder bloodPressureHolder;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public BaseViewHolder muslimViewHolder;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final Handler handler;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public int bloodPressureSbp;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public int bloodPressureDbp;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public final Runnable bpRunnable;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public int bloodOxygenValue;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public final Runnable bloodRunnable;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public Job stepJob;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public int heartValue;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public final Runnable heartRunnable;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public int sugarValue;

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.healthy.adapter.MultipleItemQuickAdapter$updateBloodOxygen$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.healthy.adapter.MultipleItemQuickAdapter$updateBloodOxygen$1", f = "MultipleItemQuickAdapter.kt", i = {}, l = {991}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ QBloodOxygenLineChartHomeView $boChart;
        final /* synthetic */ TextView $boValue;
        final /* synthetic */ TextView $date;
        final /* synthetic */ LastBloodOxygenItem $item;
        final /* synthetic */ ConstraintLayout $noData;
        final /* synthetic */ TextView $range;
        final /* synthetic */ ConstraintLayout $showView;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(LastBloodOxygenItem lastBloodOxygenItem, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, TextView textView, TextView textView2, QBloodOxygenLineChartHomeView qBloodOxygenLineChartHomeView, TextView textView3, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$item = lastBloodOxygenItem;
            this.$noData = constraintLayout;
            this.$showView = constraintLayout2;
            this.$date = textView;
            this.$boValue = textView2;
            this.$boChart = qBloodOxygenLineChartHomeView;
            this.$range = textView3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$item, this.$noData, this.$showView, this.$date, this.$boValue, this.$boChart, this.$range, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                Flow<LastBloodOxygenItem> flowQueryLastBlood = this.$item.queryLastBlood();
                final ConstraintLayout constraintLayout = this.$noData;
                final ConstraintLayout constraintLayout2 = this.$showView;
                final TextView textView = this.$date;
                final TextView textView2 = this.$boValue;
                final QBloodOxygenLineChartHomeView qBloodOxygenLineChartHomeView = this.$boChart;
                final TextView textView3 = this.$range;
                FlowCollector<? super LastBloodOxygenItem> flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.home.healthy.adapter.MultipleItemQuickAdapter.updateBloodOxygen.1.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((LastBloodOxygenItem) obj2, (Continuation<? super Unit>) continuation);
                    }

                    @Nullable
                    public final Object emit(@NotNull final LastBloodOxygenItem lastBloodOxygenItem, @NotNull Continuation<? super Unit> continuation) {
                        CoroutineScope coroutineScope2 = coroutineScope;
                        final ConstraintLayout constraintLayout3 = constraintLayout;
                        final ConstraintLayout constraintLayout4 = constraintLayout2;
                        final TextView textView4 = textView;
                        final TextView textView5 = textView2;
                        final QBloodOxygenLineChartHomeView qBloodOxygenLineChartHomeView2 = qBloodOxygenLineChartHomeView;
                        final TextView textView6 = textView3;
                        ThreadExtKt.ktxRunOnUi(coroutineScope2, new Function1<CoroutineScope, Unit>() { // from class: com.qcwireless.smart.ui.home.healthy.adapter.MultipleItemQuickAdapter.updateBloodOxygen.1.1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(CoroutineScope coroutineScope3) {
                                invoke2(coroutineScope3);
                                return Unit.a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(@NotNull CoroutineScope ktxRunOnUi) {
                                Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                                List<QBloodOxygenLineChartHomeView.DataBean> data = lastBloodOxygenItem.getData();
                                Intrinsics.checkNotNull(data);
                                if (data.isEmpty()) {
                                    XLog.tag("OXYTest").d("OXY data isNull");
                                    ViewKt.visible(constraintLayout3);
                                    ViewKt.gone(constraintLayout4);
                                    textView4.setText(QcDateUtil.INSTANCE.getGetInstance().localDateFormat(new DateUtil()));
                                    QBloodOxygenLineChartHomeView qBloodOxygenLineChartHomeView3 = qBloodOxygenLineChartHomeView2;
                                    List<QBloodOxygenLineChartHomeView.DataBean> data2 = lastBloodOxygenItem.getData();
                                    Intrinsics.checkNotNull(data2);
                                    qBloodOxygenLineChartHomeView3.setData(data2);
                                    textView5.setText("--");
                                    textView6.setText(String.format(GlobalKt.getString(R.string.qc_text_8018), "95", "100%"));
                                    return;
                                }
                                Logger.Builder builderTag = XLog.tag("OXYTest");
                                List<QBloodOxygenLineChartHomeView.DataBean> data3 = lastBloodOxygenItem.getData();
                                Intrinsics.checkNotNull(data3);
                                builderTag.d("OXY data" + data3.size());
                                ViewKt.gone(constraintLayout3);
                                ViewKt.visible(constraintLayout4);
                                Intrinsics.checkNotNull(lastBloodOxygenItem.getData());
                                Intrinsics.checkNotNull(lastBloodOxygenItem.getData());
                                textView4.setText(QcDateUtil.INSTANCE.getGetInstance().localDateFormat(new DateUtil(r2.get(r3.size() - 1).getUnixTime(), true)));
                                textView5.setText("");
                                List<QBloodOxygenLineChartHomeView.DataBean> data4 = lastBloodOxygenItem.getData();
                                Intrinsics.checkNotNull(data4);
                                int maxValue = 100;
                                int maxValue2 = 0;
                                for (int size = data4.size() - 1; -1 < size; size--) {
                                    List<QBloodOxygenLineChartHomeView.DataBean> data5 = lastBloodOxygenItem.getData();
                                    Intrinsics.checkNotNull(data5);
                                    if (data5.get(size).getMinValue() > 0) {
                                        List<QBloodOxygenLineChartHomeView.DataBean> data6 = lastBloodOxygenItem.getData();
                                        Intrinsics.checkNotNull(data6);
                                        if (data6.get(size).getMinValue() < maxValue) {
                                            List<QBloodOxygenLineChartHomeView.DataBean> data7 = lastBloodOxygenItem.getData();
                                            Intrinsics.checkNotNull(data7);
                                            maxValue = data7.get(size).getMinValue();
                                        }
                                        List<QBloodOxygenLineChartHomeView.DataBean> data8 = lastBloodOxygenItem.getData();
                                        Intrinsics.checkNotNull(data8);
                                        if (data8.get(size).getMaxValue() < maxValue) {
                                            List<QBloodOxygenLineChartHomeView.DataBean> data9 = lastBloodOxygenItem.getData();
                                            Intrinsics.checkNotNull(data9);
                                            maxValue = data9.get(size).getMaxValue();
                                        }
                                        List<QBloodOxygenLineChartHomeView.DataBean> data10 = lastBloodOxygenItem.getData();
                                        Intrinsics.checkNotNull(data10);
                                        if (data10.get(size).getMinValue() > maxValue2) {
                                            List<QBloodOxygenLineChartHomeView.DataBean> data11 = lastBloodOxygenItem.getData();
                                            Intrinsics.checkNotNull(data11);
                                            maxValue2 = data11.get(size).getMinValue();
                                        }
                                        List<QBloodOxygenLineChartHomeView.DataBean> data12 = lastBloodOxygenItem.getData();
                                        Intrinsics.checkNotNull(data12);
                                        if (data12.get(size).getMaxValue() > maxValue2) {
                                            List<QBloodOxygenLineChartHomeView.DataBean> data13 = lastBloodOxygenItem.getData();
                                            Intrinsics.checkNotNull(data13);
                                            maxValue2 = data13.get(size).getMaxValue();
                                        }
                                        TextView textView7 = textView5;
                                        List<QBloodOxygenLineChartHomeView.DataBean> data14 = lastBloodOxygenItem.getData();
                                        Intrinsics.checkNotNull(data14);
                                        textView7.setText(String.valueOf(data14.get(size).getMinValue()));
                                    }
                                }
                                if (lastBloodOxygenItem.getValue() > 0) {
                                    textView5.setText(String.valueOf(lastBloodOxygenItem.getValue()));
                                }
                                QBloodOxygenLineChartHomeView qBloodOxygenLineChartHomeView4 = qBloodOxygenLineChartHomeView2;
                                List<QBloodOxygenLineChartHomeView.DataBean> data15 = lastBloodOxygenItem.getData();
                                Intrinsics.checkNotNull(data15);
                                qBloodOxygenLineChartHomeView4.setData(data15);
                                if (maxValue2 <= 0) {
                                    textView6.setText(String.format(GlobalKt.getString(R.string.qc_text_8018), "95", "100%"));
                                    return;
                                }
                                textView6.setText(String.format(GlobalKt.getString(R.string.qc_text_8018), String.valueOf(maxValue), maxValue2 + "%"));
                            }
                        });
                        return Unit.a;
                    }
                };
                this.label = 1;
                if (flowQueryLastBlood.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.healthy.adapter.MultipleItemQuickAdapter$updateBloodPressure$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.healthy.adapter.MultipleItemQuickAdapter$updateBloodPressure$2", f = "MultipleItemQuickAdapter.kt", i = {}, l = {921}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ QBloodPressureChartHomeView $bpChart;
        final /* synthetic */ TextView $bpValue;
        final /* synthetic */ TextView $date;
        final /* synthetic */ LastBloodPressureItem $item;
        final /* synthetic */ ConstraintLayout $noData;
        final /* synthetic */ ConstraintLayout $showView;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(LastBloodPressureItem lastBloodPressureItem, TextView textView, TextView textView2, QBloodPressureChartHomeView qBloodPressureChartHomeView, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$item = lastBloodPressureItem;
            this.$date = textView;
            this.$bpValue = textView2;
            this.$bpChart = qBloodPressureChartHomeView;
            this.$noData = constraintLayout;
            this.$showView = constraintLayout2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$item, this.$date, this.$bpValue, this.$bpChart, this.$noData, this.$showView, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                Flow<LastBloodPressureItem> flowQueryLastBloodPressure = this.$item.queryLastBloodPressure();
                final TextView textView = this.$date;
                final TextView textView2 = this.$bpValue;
                final QBloodPressureChartHomeView qBloodPressureChartHomeView = this.$bpChart;
                final ConstraintLayout constraintLayout = this.$noData;
                final ConstraintLayout constraintLayout2 = this.$showView;
                FlowCollector<? super LastBloodPressureItem> flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.home.healthy.adapter.MultipleItemQuickAdapter.updateBloodPressure.2.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((LastBloodPressureItem) obj2, (Continuation<? super Unit>) continuation);
                    }

                    @Nullable
                    public final Object emit(@NotNull final LastBloodPressureItem lastBloodPressureItem, @NotNull Continuation<? super Unit> continuation) {
                        CoroutineScope coroutineScope2 = coroutineScope;
                        final TextView textView3 = textView;
                        final TextView textView4 = textView2;
                        final QBloodPressureChartHomeView qBloodPressureChartHomeView2 = qBloodPressureChartHomeView;
                        final ConstraintLayout constraintLayout3 = constraintLayout;
                        final ConstraintLayout constraintLayout4 = constraintLayout2;
                        ThreadExtKt.ktxRunOnUi(coroutineScope2, new Function1<CoroutineScope, Unit>() { // from class: com.qcwireless.smart.ui.home.healthy.adapter.MultipleItemQuickAdapter.updateBloodPressure.2.1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(CoroutineScope coroutineScope3) {
                                invoke2(coroutineScope3);
                                return Unit.a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(@NotNull CoroutineScope ktxRunOnUi) {
                                Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                                textView3.setText(QcDateUtil.INSTANCE.getGetInstance().localDateFormat(lastBloodPressureItem.getDate()));
                                textView4.setText(lastBloodPressureItem.getSbp() + "/" + lastBloodPressureItem.getDbp());
                                if (lastBloodPressureItem.getSbp() <= 0) {
                                    qBloodPressureChartHomeView2.setData(lastBloodPressureItem.getData());
                                    ViewKt.visible(constraintLayout3);
                                    ViewKt.gone(constraintLayout4);
                                } else {
                                    lastBloodPressureItem.getDate();
                                    qBloodPressureChartHomeView2.setData(lastBloodPressureItem.getData());
                                    ViewKt.gone(constraintLayout3);
                                    ViewKt.visible(constraintLayout4);
                                }
                            }
                        });
                        return Unit.a;
                    }
                };
                this.label = 1;
                if (flowQueryLastBloodPressure.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.healthy.adapter.MultipleItemQuickAdapter$updateBloodSugar$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.healthy.adapter.MultipleItemQuickAdapter$updateBloodSugar$1", f = "MultipleItemQuickAdapter.kt", i = {}, l = {681}, m = "invokeSuspend", n = {}, s = {})
    public static final class C09101 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ TextView $date;
        final /* synthetic */ LastBloodSugarItem $item;
        final /* synthetic */ ConstraintLayout $noData;
        final /* synthetic */ TextView $range;
        final /* synthetic */ ConstraintLayout $showView;
        final /* synthetic */ TextView $sugarValue;
        final /* synthetic */ QBloodSugarLineChartHomeView $sugarView;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C09101(LastBloodSugarItem lastBloodSugarItem, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, TextView textView, TextView textView2, QBloodSugarLineChartHomeView qBloodSugarLineChartHomeView, TextView textView3, Continuation<? super C09101> continuation) {
            super(2, continuation);
            this.$item = lastBloodSugarItem;
            this.$showView = constraintLayout;
            this.$noData = constraintLayout2;
            this.$date = textView;
            this.$sugarValue = textView2;
            this.$sugarView = qBloodSugarLineChartHomeView;
            this.$range = textView3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C09101 c09101 = new C09101(this.$item, this.$showView, this.$noData, this.$date, this.$sugarValue, this.$sugarView, this.$range, continuation);
            c09101.L$0 = obj;
            return c09101;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                Flow<LastBloodSugarItem> flowQueryLastBloodSugar = this.$item.queryLastBloodSugar();
                final ConstraintLayout constraintLayout = this.$showView;
                final ConstraintLayout constraintLayout2 = this.$noData;
                final TextView textView = this.$date;
                final TextView textView2 = this.$sugarValue;
                final QBloodSugarLineChartHomeView qBloodSugarLineChartHomeView = this.$sugarView;
                final TextView textView3 = this.$range;
                FlowCollector<? super LastBloodSugarItem> flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.home.healthy.adapter.MultipleItemQuickAdapter.updateBloodSugar.1.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((LastBloodSugarItem) obj2, (Continuation<? super Unit>) continuation);
                    }

                    @Nullable
                    public final Object emit(@NotNull final LastBloodSugarItem lastBloodSugarItem, @NotNull Continuation<? super Unit> continuation) {
                        CoroutineScope coroutineScope2 = coroutineScope;
                        final ConstraintLayout constraintLayout3 = constraintLayout;
                        final ConstraintLayout constraintLayout4 = constraintLayout2;
                        final TextView textView4 = textView;
                        final TextView textView5 = textView2;
                        final QBloodSugarLineChartHomeView qBloodSugarLineChartHomeView2 = qBloodSugarLineChartHomeView;
                        final TextView textView6 = textView3;
                        ThreadExtKt.ktxRunOnUi(coroutineScope2, new Function1<CoroutineScope, Unit>() { // from class: com.qcwireless.smart.ui.home.healthy.adapter.MultipleItemQuickAdapter.updateBloodSugar.1.1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(CoroutineScope coroutineScope3) {
                                invoke2(coroutineScope3);
                                return Unit.a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(@NotNull CoroutineScope ktxRunOnUi) {
                                Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                                List<QBloodSugarLineChartHomeView.DataBean> data = lastBloodSugarItem.getData();
                                Intrinsics.checkNotNull(data);
                                if (data.isEmpty()) {
                                    ViewKt.gone(constraintLayout3);
                                    ViewKt.visible(constraintLayout4);
                                    textView6.setText(String.format(GlobalKt.getString(R.string.qc_text_8024), "3.9", "6.1"));
                                    return;
                                }
                                ViewKt.visible(constraintLayout3);
                                ViewKt.gone(constraintLayout4);
                                Intrinsics.checkNotNull(lastBloodSugarItem.getData());
                                Intrinsics.checkNotNull(lastBloodSugarItem.getData());
                                new DateUtil(r8.get(r2.size() - 1).getUnixTime(), true);
                                textView4.setText(lastBloodSugarItem.getDateStr());
                                textView5.setText(String.valueOf((lastBloodSugarItem.getValue() * 1.0f) / 10));
                                QBloodSugarLineChartHomeView qBloodSugarLineChartHomeView3 = qBloodSugarLineChartHomeView2;
                                List<QBloodSugarLineChartHomeView.DataBean> data2 = lastBloodSugarItem.getData();
                                Intrinsics.checkNotNull(data2);
                                qBloodSugarLineChartHomeView3.setData(data2);
                                List<QBloodSugarLineChartHomeView.DataBean> data3 = lastBloodSugarItem.getData();
                                Intrinsics.checkNotNull(data3);
                                float minValue = 100.0f;
                                float maxValue = 0.0f;
                                for (QBloodSugarLineChartHomeView.DataBean dataBean : data3) {
                                    if (dataBean.getMinValue() > 0.0f) {
                                        if (dataBean.getMinValue() < minValue) {
                                            minValue = dataBean.getMinValue();
                                        }
                                        if (dataBean.getMaxValue() > maxValue) {
                                            maxValue = dataBean.getMaxValue();
                                        }
                                    }
                                }
                                if (maxValue > 0.0f) {
                                    textView6.setText(String.format(GlobalKt.getString(R.string.qc_text_8024), String.valueOf(minValue), String.valueOf(maxValue)));
                                } else {
                                    textView6.setText(String.format(GlobalKt.getString(R.string.qc_text_8024), "3.9", "6.1"));
                                }
                            }
                        });
                        return Unit.a;
                    }
                };
                this.label = 1;
                if (flowQueryLastBloodSugar.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C09101) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.healthy.adapter.MultipleItemQuickAdapter$updateEcgView$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.healthy.adapter.MultipleItemQuickAdapter$updateEcgView$1", f = "MultipleItemQuickAdapter.kt", i = {}, l = {571}, m = "invokeSuspend", n = {}, s = {})
    public static final class C09111 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ECGView $ecgView;
        final /* synthetic */ LastEcgItem $item;
        final /* synthetic */ ConstraintLayout $noDataLayout;
        final /* synthetic */ ConstraintLayout $showView;
        final /* synthetic */ TextView $tvDate;
        final /* synthetic */ TextView $tvEcgTime;
        final /* synthetic */ TextView $tvEcgType;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ MultipleItemQuickAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C09111(LastEcgItem lastEcgItem, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ECGView eCGView, TextView textView, TextView textView2, TextView textView3, MultipleItemQuickAdapter multipleItemQuickAdapter, Continuation<? super C09111> continuation) {
            super(2, continuation);
            this.$item = lastEcgItem;
            this.$noDataLayout = constraintLayout;
            this.$showView = constraintLayout2;
            this.$ecgView = eCGView;
            this.$tvDate = textView;
            this.$tvEcgTime = textView2;
            this.$tvEcgType = textView3;
            this.this$0 = multipleItemQuickAdapter;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C09111 c09111 = new C09111(this.$item, this.$noDataLayout, this.$showView, this.$ecgView, this.$tvDate, this.$tvEcgTime, this.$tvEcgType, this.this$0, continuation);
            c09111.L$0 = obj;
            return c09111;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                Flow<LastEcgItem> flowQueryLastEcg = this.$item.queryLastEcg();
                final ConstraintLayout constraintLayout = this.$noDataLayout;
                final ConstraintLayout constraintLayout2 = this.$showView;
                final ECGView eCGView = this.$ecgView;
                final TextView textView = this.$tvDate;
                final TextView textView2 = this.$tvEcgTime;
                final TextView textView3 = this.$tvEcgType;
                final MultipleItemQuickAdapter multipleItemQuickAdapter = this.this$0;
                FlowCollector<? super LastEcgItem> flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.home.healthy.adapter.MultipleItemQuickAdapter.updateEcgView.1.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((LastEcgItem) obj2, (Continuation<? super Unit>) continuation);
                    }

                    @Nullable
                    public final Object emit(@NotNull final LastEcgItem lastEcgItem, @NotNull Continuation<? super Unit> continuation) {
                        CoroutineScope coroutineScope2 = coroutineScope;
                        final ConstraintLayout constraintLayout3 = constraintLayout;
                        final ConstraintLayout constraintLayout4 = constraintLayout2;
                        final ECGView eCGView2 = eCGView;
                        final TextView textView4 = textView;
                        final TextView textView5 = textView2;
                        final TextView textView6 = textView3;
                        final MultipleItemQuickAdapter multipleItemQuickAdapter2 = multipleItemQuickAdapter;
                        ThreadExtKt.ktxRunOnUi(coroutineScope2, new Function1<CoroutineScope, Unit>() { // from class: com.qcwireless.smart.ui.home.healthy.adapter.MultipleItemQuickAdapter.updateEcgView.1.1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(CoroutineScope coroutineScope3) {
                                invoke2(coroutineScope3);
                                return Unit.a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(@NotNull CoroutineScope ktxRunOnUi) {
                                Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                                if (lastEcgItem.getDataList().length() <= 0 || lastEcgItem.getDeviceAddress().length() <= 0) {
                                    ViewKt.visible(constraintLayout3);
                                    ViewKt.gone(constraintLayout4);
                                    return;
                                }
                                ViewKt.gone(constraintLayout3);
                                ViewKt.visible(constraintLayout4);
                                MoshiUtils moshiUtils = MoshiUtils.a;
                                String dataList = lastEcgItem.getDataList();
                                ParameterizedType parameterizedTypeNewParameterizedType = Types.newParameterizedType(List.class, Float.class);
                                Intrinsics.checkNotNullExpressionValue(parameterizedTypeNewParameterizedType, "newParameterizedType(...)");
                                List<Float> arrayList = (List) moshiUtils.fromJson(dataList, parameterizedTypeNewParameterizedType);
                                if (arrayList == null) {
                                    arrayList = new ArrayList<>();
                                }
                                eCGView2.setDataPointList(arrayList);
                                DateUtil dateUtil = new DateUtil();
                                dateUtil.setUnixTimestamp(lastEcgItem.getUnixTime());
                                textView4.setText(dateUtil.getY_M_D());
                                textView5.setText(dateUtil.getY_M_D_H_M());
                                textView6.setText(multipleItemQuickAdapter2.getEcgTypeStr(lastEcgItem.getType()));
                            }
                        });
                        return Unit.a;
                    }
                };
                this.label = 1;
                if (flowQueryLastEcg.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C09111) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.healthy.adapter.MultipleItemQuickAdapter$updateFriendsView$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.healthy.adapter.MultipleItemQuickAdapter$updateFriendsView$1", f = "MultipleItemQuickAdapter.kt", i = {}, l = {1885}, m = "invokeSuspend", n = {}, s = {})
    public static final class C09121 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ LastFriendItem $item;
        final /* synthetic */ ConstraintLayout $noData;
        final /* synthetic */ ConstraintLayout $showView;
        final /* synthetic */ TextView $tvDate;
        final /* synthetic */ TextView $tvRanking;
        final /* synthetic */ TextView $tvStep;
        final /* synthetic */ TextView $tvTop;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C09121(LastFriendItem lastFriendItem, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, TextView textView, TextView textView2, TextView textView3, TextView textView4, Continuation<? super C09121> continuation) {
            super(2, continuation);
            this.$item = lastFriendItem;
            this.$showView = constraintLayout;
            this.$noData = constraintLayout2;
            this.$tvRanking = textView;
            this.$tvStep = textView2;
            this.$tvTop = textView3;
            this.$tvDate = textView4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C09121 c09121 = new C09121(this.$item, this.$showView, this.$noData, this.$tvRanking, this.$tvStep, this.$tvTop, this.$tvDate, continuation);
            c09121.L$0 = obj;
            return c09121;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                Flow<FriendsViewBean> dataBean = this.$item.getDataBean();
                final ConstraintLayout constraintLayout = this.$showView;
                final ConstraintLayout constraintLayout2 = this.$noData;
                final TextView textView = this.$tvRanking;
                final TextView textView2 = this.$tvStep;
                final TextView textView3 = this.$tvTop;
                final TextView textView4 = this.$tvDate;
                FlowCollector<? super FriendsViewBean> flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.home.healthy.adapter.MultipleItemQuickAdapter.updateFriendsView.1.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((FriendsViewBean) obj2, (Continuation<? super Unit>) continuation);
                    }

                    @Nullable
                    public final Object emit(@NotNull final FriendsViewBean friendsViewBean, @NotNull Continuation<? super Unit> continuation) {
                        CoroutineScope coroutineScope2 = coroutineScope;
                        final ConstraintLayout constraintLayout3 = constraintLayout;
                        final ConstraintLayout constraintLayout4 = constraintLayout2;
                        final TextView textView5 = textView;
                        final TextView textView6 = textView2;
                        final TextView textView7 = textView3;
                        final TextView textView8 = textView4;
                        ThreadExtKt.ktxRunOnUi(coroutineScope2, new Function1<CoroutineScope, Unit>() { // from class: com.qcwireless.smart.ui.home.healthy.adapter.MultipleItemQuickAdapter.updateFriendsView.1.1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(CoroutineScope coroutineScope3) {
                                invoke2(coroutineScope3);
                                return Unit.a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(@NotNull CoroutineScope ktxRunOnUi) {
                                Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                                if (friendsViewBean.getRanking() == 0) {
                                    ViewKt.gone(constraintLayout3);
                                    ViewKt.visible(constraintLayout4);
                                    return;
                                }
                                ViewKt.visible(constraintLayout3);
                                ViewKt.gone(constraintLayout4);
                                ViewKt.visible(textView5);
                                ViewKt.visible(textView6);
                                ViewKt.visible(textView7);
                                textView5.setText(String.valueOf(friendsViewBean.getRanking()));
                                textView6.setText(GlobalKt.getString(R.string.friends_text_6) + friendsViewBean.getStep() + GlobalKt.getString(R.string.friends_text_36));
                                textView8.setText(friendsViewBean.getDate());
                            }
                        });
                        return Unit.a;
                    }
                };
                this.label = 1;
                if (dataBean.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C09121) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.healthy.adapter.MultipleItemQuickAdapter$updateHeartView$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.healthy.adapter.MultipleItemQuickAdapter$updateHeartView$1", f = "MultipleItemQuickAdapter.kt", i = {}, l = {1440}, m = "invokeSuspend", n = {}, s = {})
    public static final class C09131 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ QHomeHeartLineChartView $chart;
        final /* synthetic */ TextView $date;
        final /* synthetic */ LastHeartItem $item;
        final /* synthetic */ ConstraintLayout $noData;
        final /* synthetic */ TextView $range;
        final /* synthetic */ ConstraintLayout $showView;
        final /* synthetic */ TextView $value;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C09131(LastHeartItem lastHeartItem, TextView textView, TextView textView2, QHomeHeartLineChartView qHomeHeartLineChartView, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, TextView textView3, Continuation<? super C09131> continuation) {
            super(2, continuation);
            this.$item = lastHeartItem;
            this.$date = textView;
            this.$value = textView2;
            this.$chart = qHomeHeartLineChartView;
            this.$noData = constraintLayout;
            this.$showView = constraintLayout2;
            this.$range = textView3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C09131 c09131 = new C09131(this.$item, this.$date, this.$value, this.$chart, this.$noData, this.$showView, this.$range, continuation);
            c09131.L$0 = obj;
            return c09131;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                Flow<LastHeartItem> flowQueryLastHeartRate = this.$item.queryLastHeartRate();
                final TextView textView = this.$date;
                final TextView textView2 = this.$value;
                final QHomeHeartLineChartView qHomeHeartLineChartView = this.$chart;
                final ConstraintLayout constraintLayout = this.$noData;
                final ConstraintLayout constraintLayout2 = this.$showView;
                final TextView textView3 = this.$range;
                FlowCollector<? super LastHeartItem> flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.home.healthy.adapter.MultipleItemQuickAdapter.updateHeartView.1.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((LastHeartItem) obj2, (Continuation<? super Unit>) continuation);
                    }

                    @Nullable
                    public final Object emit(@NotNull final LastHeartItem lastHeartItem, @NotNull Continuation<? super Unit> continuation) {
                        CoroutineScope coroutineScope2 = coroutineScope;
                        final TextView textView4 = textView;
                        final TextView textView5 = textView2;
                        final QHomeHeartLineChartView qHomeHeartLineChartView2 = qHomeHeartLineChartView;
                        final ConstraintLayout constraintLayout3 = constraintLayout;
                        final ConstraintLayout constraintLayout4 = constraintLayout2;
                        final TextView textView6 = textView3;
                        ThreadExtKt.ktxRunOnUi(coroutineScope2, new Function1<CoroutineScope, Unit>() { // from class: com.qcwireless.smart.ui.home.healthy.adapter.MultipleItemQuickAdapter.updateHeartView.1.1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(CoroutineScope coroutineScope3) {
                                invoke2(coroutineScope3);
                                return Unit.a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(@NotNull CoroutineScope ktxRunOnUi) {
                                Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                                if (lastHeartItem.getValue() == 0) {
                                    textView4.setText(QcDateUtil.INSTANCE.getGetInstance().localDateFormat(new DateUtil()));
                                    textView5.setText("--");
                                    qHomeHeartLineChartView2.setData(new ArrayList());
                                    ViewKt.visible(constraintLayout3);
                                    ViewKt.gone(constraintLayout4);
                                    textView6.setText(String.format(GlobalKt.getString(R.string.qc_text_8017), "55", "99"));
                                    return;
                                }
                                textView4.setText(lastHeartItem.getDateStr());
                                textView5.setText(String.valueOf(lastHeartItem.getValue()));
                                if (lastHeartItem.getData() != null) {
                                    List<QHeartLineChartView.HeartDataBean> data = lastHeartItem.getData();
                                    Intrinsics.checkNotNull(data);
                                    if (!data.isEmpty()) {
                                        textView4.setText(lastHeartItem.getDateStr());
                                        textView5.setText(String.valueOf(lastHeartItem.getValue()));
                                        qHomeHeartLineChartView2.setData(lastHeartItem.getData());
                                        ViewKt.gone(constraintLayout3);
                                        ViewKt.visible(constraintLayout4);
                                        List<QHeartLineChartView.HeartDataBean> data2 = lastHeartItem.getData();
                                        Intrinsics.checkNotNull(data2);
                                        int value = 200;
                                        int value2 = 0;
                                        for (QHeartLineChartView.HeartDataBean heartDataBean : data2) {
                                            if (heartDataBean.getValue() < value) {
                                                value = heartDataBean.getValue();
                                            }
                                            if (heartDataBean.getValue() > value2) {
                                                value2 = heartDataBean.getValue();
                                            }
                                        }
                                        if (value2 > 0) {
                                            textView6.setText(String.format(GlobalKt.getString(R.string.qc_text_8017), String.valueOf(value), String.valueOf(value2)));
                                            return;
                                        } else {
                                            textView6.setText(String.format(GlobalKt.getString(R.string.qc_text_8017), "55", "99"));
                                            return;
                                        }
                                    }
                                }
                                if (lastHeartItem.getValue() <= 0) {
                                    qHomeHeartLineChartView2.setData(new ArrayList());
                                    ViewKt.visible(constraintLayout3);
                                    ViewKt.gone(constraintLayout4);
                                    textView6.setText(String.format(GlobalKt.getString(R.string.qc_text_8017), "55", "99"));
                                    return;
                                }
                                textView4.setText(lastHeartItem.getDateStr());
                                textView5.setText(String.valueOf(lastHeartItem.getValue()));
                                qHomeHeartLineChartView2.setData(lastHeartItem.getData());
                                ViewKt.gone(constraintLayout3);
                                ViewKt.visible(constraintLayout4);
                                textView6.setText(String.format(GlobalKt.getString(R.string.qc_text_8017), Integer.valueOf(lastHeartItem.getValue()), Integer.valueOf(lastHeartItem.getValue())));
                            }
                        });
                        return Unit.a;
                    }
                };
                this.label = 1;
                if (flowQueryLastHeartRate.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C09131) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.healthy.adapter.MultipleItemQuickAdapter$updateHrvView$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.healthy.adapter.MultipleItemQuickAdapter$updateHrvView$1", f = "MultipleItemQuickAdapter.kt", i = {}, l = {1296}, m = "invokeSuspend", n = {}, s = {})
    public static final class C09141 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ QHrvChartHomeView $chart;
        final /* synthetic */ TextView $date;
        final /* synthetic */ LastHrvItem $item;
        final /* synthetic */ ConstraintLayout $noData;
        final /* synthetic */ TextView $range;
        final /* synthetic */ ConstraintLayout $showView;
        final /* synthetic */ TextView $value;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C09141(LastHrvItem lastHrvItem, TextView textView, TextView textView2, TextView textView3, QHrvChartHomeView qHrvChartHomeView, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, Continuation<? super C09141> continuation) {
            super(2, continuation);
            this.$item = lastHrvItem;
            this.$date = textView;
            this.$value = textView2;
            this.$range = textView3;
            this.$chart = qHrvChartHomeView;
            this.$noData = constraintLayout;
            this.$showView = constraintLayout2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C09141 c09141 = new C09141(this.$item, this.$date, this.$value, this.$range, this.$chart, this.$noData, this.$showView, continuation);
            c09141.L$0 = obj;
            return c09141;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                Flow<LastHrvItem> flowQueryLastHrv = this.$item.queryLastHrv();
                final TextView textView = this.$date;
                final TextView textView2 = this.$value;
                final TextView textView3 = this.$range;
                final QHrvChartHomeView qHrvChartHomeView = this.$chart;
                final ConstraintLayout constraintLayout = this.$noData;
                final ConstraintLayout constraintLayout2 = this.$showView;
                FlowCollector<? super LastHrvItem> flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.home.healthy.adapter.MultipleItemQuickAdapter.updateHrvView.1.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((LastHrvItem) obj2, (Continuation<? super Unit>) continuation);
                    }

                    @Nullable
                    public final Object emit(@NotNull final LastHrvItem lastHrvItem, @NotNull Continuation<? super Unit> continuation) {
                        CoroutineScope coroutineScope2 = coroutineScope;
                        final TextView textView4 = textView;
                        final TextView textView5 = textView2;
                        final TextView textView6 = textView3;
                        final QHrvChartHomeView qHrvChartHomeView2 = qHrvChartHomeView;
                        final ConstraintLayout constraintLayout3 = constraintLayout;
                        final ConstraintLayout constraintLayout4 = constraintLayout2;
                        ThreadExtKt.ktxRunOnUi(coroutineScope2, new Function1<CoroutineScope, Unit>() { // from class: com.qcwireless.smart.ui.home.healthy.adapter.MultipleItemQuickAdapter.updateHrvView.1.1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(CoroutineScope coroutineScope3) {
                                invoke2(coroutineScope3);
                                return Unit.a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(@NotNull CoroutineScope ktxRunOnUi) {
                                Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                                if (lastHrvItem.getValue() == 0) {
                                    textView4.setText(QcDateUtil.INSTANCE.getGetInstance().localDateFormat(new DateUtil()));
                                    textView5.setText("--");
                                    textView6.setText("");
                                    qHrvChartHomeView2.setData(new ArrayList());
                                    ViewKt.visible(constraintLayout3);
                                    ViewKt.gone(constraintLayout4);
                                    return;
                                }
                                textView4.setText(lastHrvItem.getDateStr());
                                textView5.setText(String.valueOf(lastHrvItem.getValue()));
                                if (lastHrvItem.getData() != null) {
                                    List<QHrvChartHomeView.BpDataBean> data = lastHrvItem.getData();
                                    Intrinsics.checkNotNull(data);
                                    if (!data.isEmpty()) {
                                        textView4.setText(lastHrvItem.getDateStr());
                                        textView5.setText(String.valueOf(lastHrvItem.getValue()));
                                        if (lastHrvItem.getValue() <= 30) {
                                            textView6.setText(GlobalKt.getString(R.string.qc_text_8016));
                                        } else {
                                            int value = lastHrvItem.getValue();
                                            if (31 > value || value >= 61) {
                                                int value2 = lastHrvItem.getValue();
                                                if (61 > value2 || value2 >= 102) {
                                                    textView6.setText(GlobalKt.getString(R.string.qc_text_8013));
                                                } else {
                                                    textView6.setText(GlobalKt.getString(R.string.qc_text_8014));
                                                }
                                            } else {
                                                textView6.setText(GlobalKt.getString(R.string.qc_text_8066));
                                            }
                                        }
                                        qHrvChartHomeView2.setData(lastHrvItem.getData());
                                        ViewKt.gone(constraintLayout3);
                                        ViewKt.visible(constraintLayout4);
                                        return;
                                    }
                                }
                                if (lastHrvItem.getValue() <= 0) {
                                    textView6.setText("");
                                    qHrvChartHomeView2.setData(new ArrayList());
                                    ViewKt.visible(constraintLayout3);
                                    ViewKt.gone(constraintLayout4);
                                    return;
                                }
                                textView4.setText(lastHrvItem.getDateStr());
                                textView5.setText(String.valueOf(lastHrvItem.getValue()));
                                qHrvChartHomeView2.setData(lastHrvItem.getData());
                                if (lastHrvItem.getValue() <= 30) {
                                    textView6.setText(GlobalKt.getString(R.string.qc_text_8016));
                                } else {
                                    int value3 = lastHrvItem.getValue();
                                    if (31 > value3 || value3 >= 61) {
                                        int value4 = lastHrvItem.getValue();
                                        if (61 > value4 || value4 >= 102) {
                                            textView6.setText(GlobalKt.getString(R.string.qc_text_8013));
                                        } else {
                                            textView6.setText(GlobalKt.getString(R.string.qc_text_8014));
                                        }
                                    } else {
                                        textView6.setText(GlobalKt.getString(R.string.qc_text_8066));
                                    }
                                }
                                ViewKt.gone(constraintLayout3);
                                ViewKt.visible(constraintLayout4);
                            }
                        });
                        return Unit.a;
                    }
                };
                this.label = 1;
                if (flowQueryLastHrv.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C09141) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.healthy.adapter.MultipleItemQuickAdapter$updateLastActivityView$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.healthy.adapter.MultipleItemQuickAdapter$updateLastActivityView$1", f = "MultipleItemQuickAdapter.kt", i = {}, l = {1531}, m = "invokeSuspend", n = {}, s = {})
    public static final class C09151 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ RingCircleProgressView $barChart;
        final /* synthetic */ ConstraintLayout $headerClick;
        final /* synthetic */ LastActivityItem $item;
        final /* synthetic */ ConstraintLayout $noDataLayoutActivity;
        final /* synthetic */ TextView $todayCalorie;
        final /* synthetic */ TextView $todayDate;
        final /* synthetic */ TextView $todayDistance;
        final /* synthetic */ TextView $todayDistanceUnit;
        final /* synthetic */ TextView $todayStep;
        final /* synthetic */ TextView $tvComment;
        final /* synthetic */ TextView $tvProgress;
        int label;
        final /* synthetic */ MultipleItemQuickAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C09151(LastActivityItem lastActivityItem, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, RingCircleProgressView ringCircleProgressView, TextView textView6, MultipleItemQuickAdapter multipleItemQuickAdapter, TextView textView7, Continuation<? super C09151> continuation) {
            super(2, continuation);
            this.$item = lastActivityItem;
            this.$todayDate = textView;
            this.$todayStep = textView2;
            this.$todayDistance = textView3;
            this.$todayDistanceUnit = textView4;
            this.$todayCalorie = textView5;
            this.$headerClick = constraintLayout;
            this.$noDataLayoutActivity = constraintLayout2;
            this.$barChart = ringCircleProgressView;
            this.$tvProgress = textView6;
            this.this$0 = multipleItemQuickAdapter;
            this.$tvComment = textView7;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C09151(this.$item, this.$todayDate, this.$todayStep, this.$todayDistance, this.$todayDistanceUnit, this.$todayCalorie, this.$headerClick, this.$noDataLayoutActivity, this.$barChart, this.$tvProgress, this.this$0, this.$tvComment, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow<HealthyViewModel.HealthUI> todayStepData = this.$item.getTodayStepData();
                final TextView textView = this.$todayDate;
                final TextView textView2 = this.$todayStep;
                final TextView textView3 = this.$todayDistance;
                final TextView textView4 = this.$todayDistanceUnit;
                final TextView textView5 = this.$todayCalorie;
                final ConstraintLayout constraintLayout = this.$headerClick;
                final ConstraintLayout constraintLayout2 = this.$noDataLayoutActivity;
                final RingCircleProgressView ringCircleProgressView = this.$barChart;
                final TextView textView6 = this.$tvProgress;
                final MultipleItemQuickAdapter multipleItemQuickAdapter = this.this$0;
                final TextView textView7 = this.$tvComment;
                FlowCollector<? super HealthyViewModel.HealthUI> flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.home.healthy.adapter.MultipleItemQuickAdapter.updateLastActivityView.1.1

                    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.healthy.adapter.MultipleItemQuickAdapter$updateLastActivityView$1$1$1, reason: invalid class name and collision with other inner class name */
                    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
                    @DebugMetadata(c = "com.qcwireless.smart.ui.home.healthy.adapter.MultipleItemQuickAdapter$updateLastActivityView$1$1$1", f = "MultipleItemQuickAdapter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                    public static final class C02651 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                        final /* synthetic */ RingCircleProgressView $barChart;
                        final /* synthetic */ ConstraintLayout $headerClick;
                        final /* synthetic */ HealthyViewModel.HealthUI $it;
                        final /* synthetic */ ConstraintLayout $noDataLayoutActivity;
                        final /* synthetic */ TextView $todayCalorie;
                        final /* synthetic */ TextView $todayDate;
                        final /* synthetic */ TextView $todayDistance;
                        final /* synthetic */ TextView $todayDistanceUnit;
                        final /* synthetic */ TextView $todayStep;
                        final /* synthetic */ TextView $tvComment;
                        final /* synthetic */ TextView $tvProgress;
                        private /* synthetic */ Object L$0;
                        int label;
                        final /* synthetic */ MultipleItemQuickAdapter this$0;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public C02651(HealthyViewModel.HealthUI healthUI, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, RingCircleProgressView ringCircleProgressView, TextView textView6, MultipleItemQuickAdapter multipleItemQuickAdapter, TextView textView7, Continuation<? super C02651> continuation) {
                            super(2, continuation);
                            this.$it = healthUI;
                            this.$todayDate = textView;
                            this.$todayStep = textView2;
                            this.$todayDistance = textView3;
                            this.$todayDistanceUnit = textView4;
                            this.$todayCalorie = textView5;
                            this.$headerClick = constraintLayout;
                            this.$noDataLayoutActivity = constraintLayout2;
                            this.$barChart = ringCircleProgressView;
                            this.$tvProgress = textView6;
                            this.this$0 = multipleItemQuickAdapter;
                            this.$tvComment = textView7;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        @NotNull
                        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                            C02651 c02651 = new C02651(this.$it, this.$todayDate, this.$todayStep, this.$todayDistance, this.$todayDistanceUnit, this.$todayCalorie, this.$headerClick, this.$noDataLayoutActivity, this.$barChart, this.$tvProgress, this.this$0, this.$tvComment, continuation);
                            c02651.L$0 = obj;
                            return c02651;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        @Nullable
                        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                            IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            if (this.label != 0) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                            if (this.$it.getTotalSteps() == null) {
                                return Unit.a;
                            }
                            TextView textView = this.$todayDate;
                            StepTotal totalSteps = this.$it.getTotalSteps();
                            Intrinsics.checkNotNull(totalSteps);
                            textView.setText(totalSteps.getDateStr());
                            TextView textView2 = this.$todayStep;
                            StepTotal totalSteps2 = this.$it.getTotalSteps();
                            Intrinsics.checkNotNull(totalSteps2);
                            textView2.setText(String.valueOf(totalSteps2.getStep()));
                            if (UserConfig.INSTANCE.getInstance().getMetric()) {
                                try {
                                    Intrinsics.checkNotNull(this.$it.getTotalSteps());
                                    this.$todayDistance.setText(String.valueOf(new BigDecimal(String.valueOf((r4.getDistance() * 1.0f) / 1000)).setScale(2, RoundingMode.HALF_UP)));
                                    this.$todayDistanceUnit.setText(GlobalKt.getString(R.string.qc_text_88));
                                } catch (Exception unused) {
                                }
                            } else {
                                try {
                                    Intrinsics.checkNotNull(this.$it.getTotalSteps());
                                    this.$todayDistance.setText(String.valueOf(new BigDecimal(String.valueOf(MetricUtilsKt.kmToIn((r4.getDistance() * 1.0f) / 1000))).setScale(2, RoundingMode.HALF_UP)));
                                    this.$todayDistanceUnit.setText(GlobalKt.getString(R.string.qc_text_358));
                                } catch (Exception e) {
                                    e.printStackTrace();
                                }
                            }
                            TextView textView3 = this.$todayCalorie;
                            StepTotal totalSteps3 = this.$it.getTotalSteps();
                            Intrinsics.checkNotNull(totalSteps3);
                            textView3.setText(String.valueOf(totalSteps3.getCarolie() / 1000));
                            StepTotal totalSteps4 = this.$it.getTotalSteps();
                            Intrinsics.checkNotNull(totalSteps4);
                            if (totalSteps4.getStep() <= 0) {
                                this.$todayStep.setText("--");
                            }
                            StepTotal totalSteps5 = this.$it.getTotalSteps();
                            Intrinsics.checkNotNull(totalSteps5);
                            if (totalSteps5.getDistance() <= 0) {
                                this.$todayDistance.setText("--");
                            }
                            StepTotal totalSteps6 = this.$it.getTotalSteps();
                            Intrinsics.checkNotNull(totalSteps6);
                            if (totalSteps6.getCarolie() <= 0) {
                                this.$todayCalorie.setText("--");
                            }
                            final ConstraintLayout constraintLayout = this.$headerClick;
                            final ConstraintLayout constraintLayout2 = this.$noDataLayoutActivity;
                            final HealthyViewModel.HealthUI healthUI = this.$it;
                            final RingCircleProgressView ringCircleProgressView = this.$barChart;
                            final TextView textView4 = this.$tvProgress;
                            final MultipleItemQuickAdapter multipleItemQuickAdapter = this.this$0;
                            final TextView textView5 = this.$tvComment;
                            ThreadExtKt.ktxRunOnBgSingle(coroutineScope, new Function1<CoroutineScope, Unit>() { // from class: com.qcwireless.smart.ui.home.healthy.adapter.MultipleItemQuickAdapter.updateLastActivityView.1.1.1.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(CoroutineScope coroutineScope2) {
                                    invoke2(coroutineScope2);
                                    return Unit.a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(@NotNull CoroutineScope ktxRunOnBgSingle) {
                                    Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                                    final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                                    T t = (T) UserProfileRepository.INSTANCE.getGetInstance().queryTarget();
                                    objectRef.element = t;
                                    if (t == null) {
                                        objectRef.element = (T) TargetEntity.INSTANCE.getDeFault();
                                    }
                                    final ConstraintLayout constraintLayout3 = constraintLayout;
                                    final ConstraintLayout constraintLayout4 = constraintLayout2;
                                    final HealthyViewModel.HealthUI healthUI2 = healthUI;
                                    final RingCircleProgressView ringCircleProgressView2 = ringCircleProgressView;
                                    final TextView textView6 = textView4;
                                    final MultipleItemQuickAdapter multipleItemQuickAdapter2 = multipleItemQuickAdapter;
                                    final TextView textView7 = textView5;
                                    ThreadExtKt.ktxRunOnUi(ktxRunOnBgSingle, new Function1<CoroutineScope, Unit>() { // from class: com.qcwireless.smart.ui.home.healthy.adapter.MultipleItemQuickAdapter.updateLastActivityView.1.1.1.1.1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Unit invoke(CoroutineScope coroutineScope2) {
                                            invoke2(coroutineScope2);
                                            return Unit.a;
                                        }

                                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                        public final void invoke2(@NotNull CoroutineScope ktxRunOnUi) {
                                            Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                                            if (UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear().length() > 0) {
                                                ViewKt.visible(constraintLayout3);
                                                ViewKt.gone(constraintLayout4);
                                            } else {
                                                ViewKt.gone(constraintLayout3);
                                                ViewKt.visible(constraintLayout4);
                                            }
                                            Intrinsics.checkNotNull(healthUI2.getTotalSteps());
                                            int iRoundToInt = MathKt.roundToInt(((r4.getStep() * 100) * 1.0f) / objectRef.element.getGoalSteps());
                                            if (iRoundToInt > 100) {
                                                iRoundToInt = 100;
                                            }
                                            RingCircleProgressView ringCircleProgressView3 = ringCircleProgressView2;
                                            Intrinsics.checkNotNull(healthUI2.getTotalSteps());
                                            ringCircleProgressView3.setProgress((r2.getStep() * 100) / objectRef.element.getGoalSteps());
                                            textView6.setText(String.valueOf(iRoundToInt));
                                            if (iRoundToInt <= 30) {
                                                constraintLayout3.setBackground(SkinCompatResources.getDrawable(multipleItemQuickAdapter2.getContext(), R.mipmap.ring_activity_bg_3));
                                                textView7.setText(GlobalKt.getString(R.string.qc_text_8012));
                                            } else if (31 > iRoundToInt || iRoundToInt >= 61) {
                                                constraintLayout3.setBackground(SkinCompatResources.getDrawable(multipleItemQuickAdapter2.getContext(), R.mipmap.ring_activity_bg_2));
                                                textView7.setText(GlobalKt.getString(R.string.qc_text_8013));
                                            } else {
                                                constraintLayout3.setBackground(SkinCompatResources.getDrawable(multipleItemQuickAdapter2.getContext(), R.mipmap.ring_activity_bg_1));
                                                textView7.setText(GlobalKt.getString(R.string.qc_text_8011));
                                            }
                                        }
                                    });
                                }
                            });
                            return Unit.a;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        @Nullable
                        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                            return ((C02651) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
                        }
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((HealthyViewModel.HealthUI) obj2, (Continuation<? super Unit>) continuation);
                    }

                    @Nullable
                    public final Object emit(@NotNull HealthyViewModel.HealthUI healthUI, @NotNull Continuation<? super Unit> continuation) {
                        Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new C02651(healthUI, textView, textView2, textView3, textView4, textView5, constraintLayout, constraintLayout2, ringCircleProgressView, textView6, multipleItemQuickAdapter, textView7, null), continuation);
                        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.a;
                    }
                };
                this.label = 1;
                if (todayStepData.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C09151) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.healthy.adapter.MultipleItemQuickAdapter$updateLoverSpaceView$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.healthy.adapter.MultipleItemQuickAdapter$updateLoverSpaceView$1", f = "MultipleItemQuickAdapter.kt", i = {}, l = {1787}, m = "invokeSuspend", n = {}, s = {})
    public static final class C09161 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ LastLoverSpaceItem $item;
        final /* synthetic */ ConstraintLayout $noData;
        final /* synthetic */ ConstraintLayout $showView;
        final /* synthetic */ TextView $tvAnd;
        final /* synthetic */ TextView $tvDate;
        final /* synthetic */ TextView $tvDays;
        final /* synthetic */ TextView $tvHer;
        final /* synthetic */ TextView $tvMe;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ MultipleItemQuickAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C09161(LastLoverSpaceItem lastLoverSpaceItem, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, TextView textView, MultipleItemQuickAdapter multipleItemQuickAdapter, TextView textView2, TextView textView3, TextView textView4, TextView textView5, Continuation<? super C09161> continuation) {
            super(2, continuation);
            this.$item = lastLoverSpaceItem;
            this.$showView = constraintLayout;
            this.$noData = constraintLayout2;
            this.$tvAnd = textView;
            this.this$0 = multipleItemQuickAdapter;
            this.$tvDays = textView2;
            this.$tvMe = textView3;
            this.$tvHer = textView4;
            this.$tvDate = textView5;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C09161 c09161 = new C09161(this.$item, this.$showView, this.$noData, this.$tvAnd, this.this$0, this.$tvDays, this.$tvMe, this.$tvHer, this.$tvDate, continuation);
            c09161.L$0 = obj;
            return c09161;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                Flow<LoverSpaceViewBean> dataBean = this.$item.getDataBean();
                final ConstraintLayout constraintLayout = this.$showView;
                final ConstraintLayout constraintLayout2 = this.$noData;
                final TextView textView = this.$tvAnd;
                final MultipleItemQuickAdapter multipleItemQuickAdapter = this.this$0;
                final TextView textView2 = this.$tvDays;
                final TextView textView3 = this.$tvMe;
                final TextView textView4 = this.$tvHer;
                final TextView textView5 = this.$tvDate;
                FlowCollector<? super LoverSpaceViewBean> flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.home.healthy.adapter.MultipleItemQuickAdapter.updateLoverSpaceView.1.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((LoverSpaceViewBean) obj2, (Continuation<? super Unit>) continuation);
                    }

                    @Nullable
                    public final Object emit(@NotNull final LoverSpaceViewBean loverSpaceViewBean, @NotNull Continuation<? super Unit> continuation) {
                        CoroutineScope coroutineScope2 = coroutineScope;
                        final ConstraintLayout constraintLayout3 = constraintLayout;
                        final ConstraintLayout constraintLayout4 = constraintLayout2;
                        final TextView textView6 = textView;
                        final MultipleItemQuickAdapter multipleItemQuickAdapter2 = multipleItemQuickAdapter;
                        final TextView textView7 = textView2;
                        final TextView textView8 = textView3;
                        final TextView textView9 = textView4;
                        final TextView textView10 = textView5;
                        ThreadExtKt.ktxRunOnUi(coroutineScope2, new Function1<CoroutineScope, Unit>() { // from class: com.qcwireless.smart.ui.home.healthy.adapter.MultipleItemQuickAdapter.updateLoverSpaceView.1.1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(CoroutineScope coroutineScope3) {
                                invoke2(coroutineScope3);
                                return Unit.a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(@NotNull CoroutineScope ktxRunOnUi) {
                                Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                                if (loverSpaceViewBean.getLoverName().length() == 0) {
                                    ViewKt.gone(constraintLayout3);
                                    ViewKt.visible(constraintLayout4);
                                    return;
                                }
                                ViewKt.visible(textView6);
                                String string = GlobalKt.getString(R.string.lover_text_44);
                                String strValueOf = String.valueOf(loverSpaceViewBean.getDay());
                                String str = string + strValueOf + GlobalKt.getString(R.string.qc_text_111);
                                SpannableString spannableString = new SpannableString(str);
                                int color = SkinCompatResources.getColor(multipleItemQuickAdapter2.getContext(), R.color.rcv_item_lover_value);
                                ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(color);
                                AbsoluteSizeSpan absoluteSizeSpan = new AbsoluteSizeSpan(18, true);
                                spannableString.setSpan(foregroundColorSpan, 0, string.length(), 33);
                                spannableString.setSpan(absoluteSizeSpan, 0, string.length(), 33);
                                ForegroundColorSpan foregroundColorSpan2 = new ForegroundColorSpan(SkinCompatResources.getColor(multipleItemQuickAdapter2.getContext(), R.color.rcv_item_lover_day));
                                AbsoluteSizeSpan absoluteSizeSpan2 = new AbsoluteSizeSpan(36, true);
                                spannableString.setSpan(foregroundColorSpan2, string.length(), string.length() + strValueOf.length(), 33);
                                spannableString.setSpan(absoluteSizeSpan2, string.length(), string.length() + strValueOf.length(), 33);
                                ForegroundColorSpan foregroundColorSpan3 = new ForegroundColorSpan(color);
                                AbsoluteSizeSpan absoluteSizeSpan3 = new AbsoluteSizeSpan(18, true);
                                spannableString.setSpan(foregroundColorSpan3, string.length() + strValueOf.length(), str.length(), 33);
                                spannableString.setSpan(absoluteSizeSpan3, string.length() + strValueOf.length(), str.length(), 33);
                                textView7.setText(spannableString);
                                textView8.setText(loverSpaceViewBean.getName());
                                textView9.setText(loverSpaceViewBean.getLoverName());
                                textView10.setText(loverSpaceViewBean.getDate());
                                ViewKt.visible(constraintLayout3);
                                ViewKt.gone(constraintLayout4);
                            }
                        });
                        return Unit.a;
                    }
                };
                this.label = 1;
                if (dataBean.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C09161) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.healthy.adapter.MultipleItemQuickAdapter$updateMenstruationView$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.healthy.adapter.MultipleItemQuickAdapter$updateMenstruationView$1", f = "MultipleItemQuickAdapter.kt", i = {}, l = {1086}, m = "invokeSuspend", n = {}, s = {})
    public static final class C09171 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ LastMenstruationItem $item;
        final /* synthetic */ QHomeMenstruationView $qHome;
        final /* synthetic */ TextView $state;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C09171(LastMenstruationItem lastMenstruationItem, QHomeMenstruationView qHomeMenstruationView, TextView textView, Continuation<? super C09171> continuation) {
            super(2, continuation);
            this.$item = lastMenstruationItem;
            this.$qHome = qHomeMenstruationView;
            this.$state = textView;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C09171 c09171 = new C09171(this.$item, this.$qHome, this.$state, continuation);
            c09171.L$0 = obj;
            return c09171;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                Flow<Integer> flowQueryTodayStatus = this.$item.queryTodayStatus();
                final QHomeMenstruationView qHomeMenstruationView = this.$qHome;
                final TextView textView = this.$state;
                FlowCollector<? super Integer> flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.home.healthy.adapter.MultipleItemQuickAdapter.updateMenstruationView.1.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit(((Number) obj2).intValue(), (Continuation<? super Unit>) continuation);
                    }

                    @Nullable
                    public final Object emit(final int i2, @NotNull Continuation<? super Unit> continuation) {
                        CoroutineScope coroutineScope2 = coroutineScope;
                        final QHomeMenstruationView qHomeMenstruationView2 = qHomeMenstruationView;
                        final TextView textView2 = textView;
                        ThreadExtKt.ktxRunOnUi(coroutineScope2, new Function1<CoroutineScope, Unit>() { // from class: com.qcwireless.smart.ui.home.healthy.adapter.MultipleItemQuickAdapter.updateMenstruationView.1.1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(CoroutineScope coroutineScope3) {
                                invoke2(coroutineScope3);
                                return Unit.a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(@NotNull CoroutineScope ktxRunOnUi) {
                                Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                                qHomeMenstruationView2.setType(i2);
                                int i3 = i2;
                                if (i3 == 1) {
                                    textView2.setText(GlobalKt.getString(R.string.qc_text_186));
                                    return;
                                }
                                if (i3 == 2) {
                                    textView2.setText(GlobalKt.getString(R.string.qc_text_185));
                                } else if (i3 == 3) {
                                    textView2.setText(GlobalKt.getString(R.string.qc_text_185));
                                } else {
                                    if (i3 != 4) {
                                        return;
                                    }
                                    textView2.setText(GlobalKt.getString(R.string.qc_text_184));
                                }
                            }
                        });
                        return Unit.a;
                    }
                };
                this.label = 1;
                if (flowQueryTodayStatus.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C09171) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.healthy.adapter.MultipleItemQuickAdapter$updateMuslimV2View$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.healthy.adapter.MultipleItemQuickAdapter$updateMuslimV2View$1", f = "MultipleItemQuickAdapter.kt", i = {0}, l = {1975}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
    public static final class C09181 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ TextView $date;
        final /* synthetic */ TextView $homeMuslimTime;
        final /* synthetic */ TextView $homeMuslimValue;
        final /* synthetic */ TextView $tvMuslim;
        final /* synthetic */ TextView $tvMuslimTime;
        final /* synthetic */ TextView $tvMuslimTimeCount;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C09181(TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, Continuation<? super C09181> continuation) {
            super(2, continuation);
            this.$tvMuslimTime = textView;
            this.$tvMuslim = textView2;
            this.$date = textView3;
            this.$tvMuslimTimeCount = textView4;
            this.$homeMuslimValue = textView5;
            this.$homeMuslimTime = textView6;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C09181 c09181 = new C09181(this.$tvMuslimTime, this.$tvMuslim, this.$date, this.$tvMuslimTimeCount, this.$homeMuslimValue, this.$homeMuslimTime, continuation);
            c09181.L$0 = obj;
            return c09181;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            CoroutineScope coroutineScope;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope2 = (CoroutineScope) this.L$0;
                Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default(coroutineScope2, null, null, new MultipleItemQuickAdapter$updateMuslimV2View$1$allTimes$1(null), 3, null);
                this.L$0 = coroutineScope2;
                this.label = 1;
                Object objAwait = deferredAsync$default.await(this);
                if (objAwait == coroutine_suspended) {
                    return coroutine_suspended;
                }
                coroutineScope = coroutineScope2;
                obj = objAwait;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                coroutineScope = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            final List list = (List) obj;
            if (!list.isEmpty()) {
                final TextView textView = this.$tvMuslimTime;
                final TextView textView2 = this.$tvMuslim;
                final TextView textView3 = this.$date;
                final TextView textView4 = this.$tvMuslimTimeCount;
                final TextView textView5 = this.$homeMuslimValue;
                final TextView textView6 = this.$homeMuslimTime;
                ThreadExtKt.ktxRunOnUi(coroutineScope, new Function1<CoroutineScope, Unit>() { // from class: com.qcwireless.smart.ui.home.healthy.adapter.MultipleItemQuickAdapter.updateMuslimV2View.1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(CoroutineScope coroutineScope3) {
                        invoke2(coroutineScope3);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull CoroutineScope ktxRunOnUi) {
                        Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                        Calendar calendar = Calendar.getInstance();
                        int i2 = calendar.get(11);
                        int i3 = calendar.get(12);
                        int i4 = calendar.get(13);
                        int i5 = (i2 * 60) + i3;
                        Iterator<WorshipTimeEntity> it = list.iterator();
                        int i6 = -1;
                        while (it.hasNext()) {
                            i6++;
                            if (i5 < it.next().getWorshipTime() + (r4.getOffsetTime() - 100)) {
                                break;
                            }
                        }
                        if (i6 != -1) {
                            if (i6 >= list.size()) {
                                i6 = 0;
                            }
                            List listListOf = CollectionsKt.listOf((Object[]) new String[]{GlobalKt.getString(R.string.qc_muslim_worship_1), GlobalKt.getString(R.string.qc_muslim_worship_2), GlobalKt.getString(R.string.qc_muslim_worship_3), GlobalKt.getString(R.string.qc_muslim_worship_4), GlobalKt.getString(R.string.qc_muslim_worship_5), GlobalKt.getString(R.string.qc_muslim_worship_6)});
                            WorshipTimeEntity worshipTimeEntity = (WorshipTimeEntity) CollectionsKt.getOrNull(list, i6);
                            if (worshipTimeEntity != null) {
                                int offsetTime = worshipTimeEntity.getOffsetTime() - 100;
                                int worshipTime = (worshipTimeEntity.getWorshipTime() + offsetTime) / 60;
                                int worshipTime2 = (worshipTimeEntity.getWorshipTime() + offsetTime) % 60;
                                TextView textView7 = textView;
                                NumberExt numberExt = NumberExt.a;
                                textView7.setText(numberExt.toTwoDigits(worshipTime) + ":" + numberExt.toTwoDigits(worshipTime2));
                                textView2.setText((CharSequence) CollectionsKt.getOrNull(listListOf, i6));
                                textView3.setText(new DateUtil().getY_M_D());
                                int worshipTime3 = ((worshipTimeEntity.getWorshipTime() + offsetTime) * 60) - ((i5 * 60) + i4);
                                boolean z = worshipTime3 > 0;
                                int iAbs = Math.abs(worshipTime3);
                                int i7 = iAbs / 3600;
                                int i8 = iAbs - (i7 * 3600);
                                int i9 = i8 / 60;
                                int i10 = i8 - (i9 * 60);
                                if (z) {
                                    textView4.setText("-" + numberExt.toTwoDigits(i7) + ":" + numberExt.toTwoDigits(i9) + ":" + numberExt.toTwoDigits(i10));
                                } else {
                                    textView4.setText(Marker.ANY_NON_NULL_MARKER + numberExt.toTwoDigits(i7) + ":" + numberExt.toTwoDigits(i9) + ":" + numberExt.toTwoDigits(i10));
                                }
                            }
                            int i11 = i6 + 1;
                            int i12 = i11 < list.size() ? i11 : 0;
                            WorshipTimeEntity worshipTimeEntity2 = list.get(i12);
                            int worshipTime4 = worshipTimeEntity2.getWorshipTime() / 60;
                            int worshipTime5 = worshipTimeEntity2.getWorshipTime() % 60;
                            textView5.setText((CharSequence) listListOf.get(i12));
                            TextView textView8 = textView6;
                            NumberExt numberExt2 = NumberExt.a;
                            textView8.setText(numberExt2.toTwoDigits(worshipTime4) + ":" + numberExt2.toTwoDigits(worshipTime5));
                        }
                    }
                });
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C09181) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.healthy.adapter.MultipleItemQuickAdapter$updateMuslimView$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.healthy.adapter.MultipleItemQuickAdapter$updateMuslimView$1", f = "MultipleItemQuickAdapter.kt", i = {}, l = {1741}, m = "invokeSuspend", n = {}, s = {})
    public static final class C09191 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ QMuslimHomeBarChart $chartView;
        final /* synthetic */ TextView $count;
        final /* synthetic */ TextView $date;
        final /* synthetic */ LastMuslimItem $item;
        final /* synthetic */ ConstraintLayout $noData;
        final /* synthetic */ ConstraintLayout $showView;
        final /* synthetic */ TextView $time;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ MultipleItemQuickAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C09191(LastMuslimItem lastMuslimItem, QMuslimHomeBarChart qMuslimHomeBarChart, TextView textView, TextView textView2, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, TextView textView3, MultipleItemQuickAdapter multipleItemQuickAdapter, Continuation<? super C09191> continuation) {
            super(2, continuation);
            this.$item = lastMuslimItem;
            this.$chartView = qMuslimHomeBarChart;
            this.$date = textView;
            this.$count = textView2;
            this.$noData = constraintLayout;
            this.$showView = constraintLayout2;
            this.$time = textView3;
            this.this$0 = multipleItemQuickAdapter;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C09191 c09191 = new C09191(this.$item, this.$chartView, this.$date, this.$count, this.$noData, this.$showView, this.$time, this.this$0, continuation);
            c09191.L$0 = obj;
            return c09191;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                Flow<LastMuslimItem> flowQueryLastPressure = this.$item.queryLastPressure();
                final QMuslimHomeBarChart qMuslimHomeBarChart = this.$chartView;
                final TextView textView = this.$date;
                final TextView textView2 = this.$count;
                final ConstraintLayout constraintLayout = this.$noData;
                final ConstraintLayout constraintLayout2 = this.$showView;
                final TextView textView3 = this.$time;
                final MultipleItemQuickAdapter multipleItemQuickAdapter = this.this$0;
                FlowCollector<? super LastMuslimItem> flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.home.healthy.adapter.MultipleItemQuickAdapter.updateMuslimView.1.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((LastMuslimItem) obj2, (Continuation<? super Unit>) continuation);
                    }

                    @Nullable
                    public final Object emit(@NotNull final LastMuslimItem lastMuslimItem, @NotNull Continuation<? super Unit> continuation) {
                        if (lastMuslimItem.getValue() == 0) {
                            qMuslimHomeBarChart.setData(new ArrayList());
                            CoroutineScope coroutineScope2 = coroutineScope;
                            final TextView textView4 = textView;
                            final TextView textView5 = textView2;
                            final ConstraintLayout constraintLayout3 = constraintLayout;
                            final ConstraintLayout constraintLayout4 = constraintLayout2;
                            final TextView textView6 = textView3;
                            ThreadExtKt.ktxRunOnUi(coroutineScope2, new Function1<CoroutineScope, Unit>() { // from class: com.qcwireless.smart.ui.home.healthy.adapter.MultipleItemQuickAdapter.updateMuslimView.1.1.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(CoroutineScope coroutineScope3) {
                                    invoke2(coroutineScope3);
                                    return Unit.a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(@NotNull CoroutineScope ktxRunOnUi) {
                                    Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                                    textView4.setText(QcDateUtil.INSTANCE.getGetInstance().localDateFormat(new DateUtil()));
                                    textView5.setText("--");
                                    ViewKt.visible(constraintLayout3);
                                    ViewKt.gone(constraintLayout4);
                                    textView6.setText("");
                                }
                            });
                        } else {
                            qMuslimHomeBarChart.setData(lastMuslimItem.getData());
                            CoroutineScope coroutineScope3 = coroutineScope;
                            final ConstraintLayout constraintLayout5 = constraintLayout;
                            final ConstraintLayout constraintLayout6 = constraintLayout2;
                            final TextView textView7 = textView;
                            final MultipleItemQuickAdapter multipleItemQuickAdapter2 = multipleItemQuickAdapter;
                            final TextView textView8 = textView2;
                            final TextView textView9 = textView3;
                            ThreadExtKt.ktxRunOnUi(coroutineScope3, new Function1<CoroutineScope, Unit>() { // from class: com.qcwireless.smart.ui.home.healthy.adapter.MultipleItemQuickAdapter.updateMuslimView.1.1.2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(CoroutineScope coroutineScope4) {
                                    invoke2(coroutineScope4);
                                    return Unit.a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(@NotNull CoroutineScope ktxRunOnUi) {
                                    Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                                    ViewKt.gone(constraintLayout5);
                                    ViewKt.visible(constraintLayout6);
                                    textView7.setText(lastMuslimItem.getDateStr());
                                    if (!multipleItemQuickAdapter2.muslimUpdate || multipleItemQuickAdapter2.muslimCount <= lastMuslimItem.getTotal()) {
                                        textView8.setText(String.valueOf(lastMuslimItem.getTotal()));
                                    }
                                    textView9.setText(lastMuslimItem.getTimeStr());
                                }
                            });
                        }
                        return Unit.a;
                    }
                };
                this.label = 1;
                if (flowQueryLastPressure.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C09191) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.healthy.adapter.MultipleItemQuickAdapter$updateOneKeyView$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.healthy.adapter.MultipleItemQuickAdapter$updateOneKeyView$1", f = "MultipleItemQuickAdapter.kt", i = {}, l = {806}, m = "invokeSuspend", n = {}, s = {})
    public static final class C09201 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ImageView $dataImage;
        final /* synthetic */ TextView $date;
        final /* synthetic */ ImageView $image;
        final /* synthetic */ LastOneKeyItem $item;
        final /* synthetic */ TextView $score;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C09201(LastOneKeyItem lastOneKeyItem, TextView textView, TextView textView2, ImageView imageView, ImageView imageView2, Continuation<? super C09201> continuation) {
            super(2, continuation);
            this.$item = lastOneKeyItem;
            this.$date = textView;
            this.$score = textView2;
            this.$dataImage = imageView;
            this.$image = imageView2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C09201 c09201 = new C09201(this.$item, this.$date, this.$score, this.$dataImage, this.$image, continuation);
            c09201.L$0 = obj;
            return c09201;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                Flow<LastOneKeyBean> flowLastOneKey = this.$item.lastOneKey();
                final TextView textView = this.$date;
                final TextView textView2 = this.$score;
                final ImageView imageView = this.$dataImage;
                final ImageView imageView2 = this.$image;
                FlowCollector<? super LastOneKeyBean> flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.home.healthy.adapter.MultipleItemQuickAdapter.updateOneKeyView.1.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((LastOneKeyBean) obj2, (Continuation<? super Unit>) continuation);
                    }

                    @Nullable
                    public final Object emit(@Nullable final LastOneKeyBean lastOneKeyBean, @NotNull Continuation<? super Unit> continuation) {
                        CoroutineScope coroutineScope2 = coroutineScope;
                        final TextView textView3 = textView;
                        final TextView textView4 = textView2;
                        final ImageView imageView3 = imageView;
                        final ImageView imageView4 = imageView2;
                        ThreadExtKt.ktxRunOnUi(coroutineScope2, new Function1<CoroutineScope, Unit>() { // from class: com.qcwireless.smart.ui.home.healthy.adapter.MultipleItemQuickAdapter.updateOneKeyView.1.1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(CoroutineScope coroutineScope3) {
                                invoke2(coroutineScope3);
                                return Unit.a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(@NotNull CoroutineScope ktxRunOnUi) {
                                Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                                LastOneKeyBean lastOneKeyBean2 = lastOneKeyBean;
                                if (lastOneKeyBean2 == null || lastOneKeyBean2.getHr() <= 0) {
                                    ViewKt.visible(imageView4);
                                    ViewKt.gone(imageView3);
                                    ViewKt.gone(textView3);
                                    textView4.setText("--");
                                    return;
                                }
                                textView3.setText(QcDateUtil.INSTANCE.getGetInstance().localDateFormat(new DateUtil(lastOneKeyBean.getLastTime(), true)));
                                textView4.setText(String.valueOf(lastOneKeyBean.getScore()));
                                ViewKt.visible(imageView3);
                                ViewKt.visible(textView3);
                                ViewKt.gone(imageView4);
                            }
                        });
                        return Unit.a;
                    }
                };
                this.label = 1;
                if (flowLastOneKey.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C09201) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.healthy.adapter.MultipleItemQuickAdapter$updatePressureView$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.healthy.adapter.MultipleItemQuickAdapter$updatePressureView$1", f = "MultipleItemQuickAdapter.kt", i = {}, l = {2137}, m = "invokeSuspend", n = {}, s = {})
    public static final class C09211 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ TextView $avgPressure;
        final /* synthetic */ TextView $date;
        final /* synthetic */ TextView $dayRange;
        final /* synthetic */ LastPressureItem $item;
        final /* synthetic */ ConstraintLayout $noData;
        final /* synthetic */ RingCircleProgressView $progressBar;
        final /* synthetic */ ConstraintLayout $showView;
        final /* synthetic */ TextView $tvComment;
        final /* synthetic */ TextView $value;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C09211(LastPressureItem lastPressureItem, TextView textView, TextView textView2, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, RingCircleProgressView ringCircleProgressView, TextView textView3, TextView textView4, TextView textView5, Continuation<? super C09211> continuation) {
            super(2, continuation);
            this.$item = lastPressureItem;
            this.$date = textView;
            this.$value = textView2;
            this.$noData = constraintLayout;
            this.$showView = constraintLayout2;
            this.$progressBar = ringCircleProgressView;
            this.$tvComment = textView3;
            this.$dayRange = textView4;
            this.$avgPressure = textView5;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C09211 c09211 = new C09211(this.$item, this.$date, this.$value, this.$noData, this.$showView, this.$progressBar, this.$tvComment, this.$dayRange, this.$avgPressure, continuation);
            c09211.L$0 = obj;
            return c09211;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                Flow<LastPressureItem> flowQueryLastPressure = this.$item.queryLastPressure();
                final TextView textView = this.$date;
                final TextView textView2 = this.$value;
                final ConstraintLayout constraintLayout = this.$noData;
                final ConstraintLayout constraintLayout2 = this.$showView;
                final RingCircleProgressView ringCircleProgressView = this.$progressBar;
                final TextView textView3 = this.$tvComment;
                final TextView textView4 = this.$dayRange;
                final TextView textView5 = this.$avgPressure;
                FlowCollector<? super LastPressureItem> flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.home.healthy.adapter.MultipleItemQuickAdapter.updatePressureView.1.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((LastPressureItem) obj2, (Continuation<? super Unit>) continuation);
                    }

                    @Nullable
                    public final Object emit(@NotNull final LastPressureItem lastPressureItem, @NotNull Continuation<? super Unit> continuation) {
                        CoroutineScope coroutineScope2 = coroutineScope;
                        final TextView textView6 = textView;
                        final TextView textView7 = textView2;
                        final ConstraintLayout constraintLayout3 = constraintLayout;
                        final ConstraintLayout constraintLayout4 = constraintLayout2;
                        final RingCircleProgressView ringCircleProgressView2 = ringCircleProgressView;
                        final TextView textView8 = textView3;
                        final TextView textView9 = textView4;
                        final TextView textView10 = textView5;
                        ThreadExtKt.ktxRunOnUi(coroutineScope2, new Function1<CoroutineScope, Unit>() { // from class: com.qcwireless.smart.ui.home.healthy.adapter.MultipleItemQuickAdapter.updatePressureView.1.1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(CoroutineScope coroutineScope3) {
                                invoke2(coroutineScope3);
                                return Unit.a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(@NotNull CoroutineScope ktxRunOnUi) {
                                Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                                if (lastPressureItem.getValue() == 0) {
                                    textView6.setText(QcDateUtil.INSTANCE.getGetInstance().localDateFormat(new DateUtil()));
                                    textView7.setText("--");
                                    ViewKt.visible(constraintLayout3);
                                    ViewKt.gone(constraintLayout4);
                                    return;
                                }
                                textView6.setText(lastPressureItem.getDateStr());
                                int value = lastPressureItem.getValue();
                                textView7.setText(String.valueOf(value));
                                ringCircleProgressView2.setProgress((value * 100.0f) / 100);
                                if (value < 30) {
                                    constraintLayout4.setBackgroundResource(R.mipmap.ring_pressure_bg_3);
                                    textView8.setText(GlobalKt.getString(R.string.qc_text_8021));
                                } else if (30 <= value && value < 60) {
                                    constraintLayout4.setBackgroundResource(R.mipmap.ring_pressure_bg_2);
                                    textView8.setText(GlobalKt.getString(R.string.qc_text_8020));
                                } else if (60 > value || value >= 80) {
                                    constraintLayout4.setBackgroundResource(R.mipmap.ring_pressure_bg_1);
                                    textView8.setText(GlobalKt.getString(R.string.qc_text_8019));
                                } else {
                                    constraintLayout4.setBackgroundResource(R.mipmap.ring_pressure_bg_1);
                                    textView8.setText(GlobalKt.getString(R.string.qc_text_6666564));
                                }
                                ViewKt.gone(constraintLayout3);
                                ViewKt.visible(constraintLayout4);
                                if (lastPressureItem.getData() == null) {
                                    textView9.setText("--");
                                    return;
                                }
                                List<QPressureLineChartHomeView.DataBean> data = lastPressureItem.getData();
                                Intrinsics.checkNotNull(data);
                                int maxValue = 0;
                                int i2 = 0;
                                int maxValue2 = 100;
                                int maxValue3 = 0;
                                for (QPressureLineChartHomeView.DataBean dataBean : data) {
                                    if (dataBean.getMaxValue() > 0) {
                                        i2++;
                                        maxValue3 += dataBean.getMaxValue();
                                        if (dataBean.getMaxValue() < maxValue2) {
                                            maxValue2 = dataBean.getMaxValue();
                                        }
                                        if (dataBean.getMaxValue() > maxValue) {
                                            maxValue = dataBean.getMaxValue();
                                        }
                                    }
                                }
                                if (maxValue > 0) {
                                    textView9.setText(maxValue2 + "-" + maxValue);
                                } else {
                                    textView9.setText("--");
                                    textView10.setText("--");
                                }
                                if (i2 <= 0) {
                                    textView10.setText("--");
                                } else {
                                    textView10.setText(String.valueOf(MathKt.roundToInt((maxValue3 * 1.0f) / i2)));
                                }
                            }
                        });
                        return Unit.a;
                    }
                };
                this.label = 1;
                if (flowQueryLastPressure.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C09211) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.healthy.adapter.MultipleItemQuickAdapter$updateSleepView$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.healthy.adapter.MultipleItemQuickAdapter$updateSleepView$1", f = "MultipleItemQuickAdapter.kt", i = {}, l = {2326}, m = "invokeSuspend", n = {}, s = {})
    public static final class C09221 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ QSleepHomeNewBarView $chart;
        final /* synthetic */ TextView $date;
        final /* synthetic */ TextView $hour;
        final /* synthetic */ LastSleepItem $item;
        final /* synthetic */ TextView $min;
        final /* synthetic */ ConstraintLayout $noData;
        final /* synthetic */ RingCircleProgressView $progressBar;
        final /* synthetic */ ConstraintLayout $showData;
        final /* synthetic */ TextView $tvComment;
        final /* synthetic */ TextView $tvScore;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C09221(LastSleepItem lastSleepItem, TextView textView, TextView textView2, TextView textView3, TextView textView4, ConstraintLayout constraintLayout, TextView textView5, RingCircleProgressView ringCircleProgressView, QSleepHomeNewBarView qSleepHomeNewBarView, ConstraintLayout constraintLayout2, Continuation<? super C09221> continuation) {
            super(2, continuation);
            this.$item = lastSleepItem;
            this.$date = textView;
            this.$hour = textView2;
            this.$min = textView3;
            this.$tvScore = textView4;
            this.$showData = constraintLayout;
            this.$tvComment = textView5;
            this.$progressBar = ringCircleProgressView;
            this.$chart = qSleepHomeNewBarView;
            this.$noData = constraintLayout2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C09221 c09221 = new C09221(this.$item, this.$date, this.$hour, this.$min, this.$tvScore, this.$showData, this.$tvComment, this.$progressBar, this.$chart, this.$noData, continuation);
            c09221.L$0 = obj;
            return c09221;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                Flow<SleepViewBean> flowCalcLastSleep = this.$item.calcLastSleep();
                final TextView textView = this.$date;
                final TextView textView2 = this.$hour;
                final TextView textView3 = this.$min;
                final TextView textView4 = this.$tvScore;
                final ConstraintLayout constraintLayout = this.$showData;
                final TextView textView5 = this.$tvComment;
                final RingCircleProgressView ringCircleProgressView = this.$progressBar;
                final QSleepHomeNewBarView qSleepHomeNewBarView = this.$chart;
                final ConstraintLayout constraintLayout2 = this.$noData;
                FlowCollector<? super SleepViewBean> flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.home.healthy.adapter.MultipleItemQuickAdapter.updateSleepView.1.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((SleepViewBean) obj2, (Continuation<? super Unit>) continuation);
                    }

                    @Nullable
                    public final Object emit(@NotNull final SleepViewBean sleepViewBean, @NotNull Continuation<? super Unit> continuation) {
                        CoroutineScope coroutineScope2 = coroutineScope;
                        final TextView textView6 = textView;
                        final TextView textView7 = textView2;
                        final TextView textView8 = textView3;
                        final TextView textView9 = textView4;
                        final ConstraintLayout constraintLayout3 = constraintLayout;
                        final TextView textView10 = textView5;
                        final RingCircleProgressView ringCircleProgressView2 = ringCircleProgressView;
                        final QSleepHomeNewBarView qSleepHomeNewBarView2 = qSleepHomeNewBarView;
                        final ConstraintLayout constraintLayout4 = constraintLayout2;
                        ThreadExtKt.ktxRunOnUi(coroutineScope2, new Function1<CoroutineScope, Unit>() { // from class: com.qcwireless.smart.ui.home.healthy.adapter.MultipleItemQuickAdapter.updateSleepView.1.1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(CoroutineScope coroutineScope3) {
                                invoke2(coroutineScope3);
                                return Unit.a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(@NotNull CoroutineScope ktxRunOnUi) {
                                String string;
                                String string2;
                                Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                                if (sleepViewBean.getTotalSleep() <= 0) {
                                    textView6.setText(QcDateUtil.INSTANCE.getGetInstance().localDateFormat(new DateUtil()));
                                    textView7.setText("--");
                                    textView8.setText("--");
                                    ViewKt.visible(constraintLayout4);
                                    ViewKt.gone(constraintLayout3);
                                    return;
                                }
                                textView6.setText(QcDateUtil.INSTANCE.getGetInstance().localDateFormat(new DateUtil(sleepViewBean.getEndTime(), true)));
                                int totalSleep = (sleepViewBean.getTotalSleep() / 60) / 60;
                                if (totalSleep < 10) {
                                    string = "0" + totalSleep;
                                } else {
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(totalSleep);
                                    string = sb.toString();
                                }
                                textView7.setText(string);
                                int totalSleep2 = (sleepViewBean.getTotalSleep() / 60) % 60;
                                if (totalSleep2 < 10) {
                                    string2 = "0" + totalSleep2;
                                } else {
                                    StringBuilder sb2 = new StringBuilder();
                                    sb2.append(totalSleep2);
                                    string2 = sb2.toString();
                                }
                                textView8.setText(string2);
                                int iCalcSleepScore = AlSleepUtil.calcSleepScore(sleepViewBean.getTotalSleep(), sleepViewBean.getDeepSleep(), sleepViewBean.getLightSleep(), 0);
                                textView9.setText(String.valueOf(iCalcSleepScore));
                                if (iCalcSleepScore < 60) {
                                    constraintLayout3.setBackgroundResource(R.mipmap.ring_sleep_bg_3);
                                    textView10.setText(GlobalKt.getString(R.string.qc_text_8016));
                                } else if (60 <= iCalcSleepScore && iCalcSleepScore < 75) {
                                    constraintLayout3.setBackgroundResource(R.mipmap.ring_sleep_bg_2);
                                    textView10.setText(GlobalKt.getString(R.string.qc_text_8015));
                                } else if (75 > iCalcSleepScore || iCalcSleepScore >= 90) {
                                    constraintLayout3.setBackgroundResource(R.mipmap.ring_sleep_bg_0);
                                    textView10.setText(GlobalKt.getString(R.string.qc_text_8013));
                                } else {
                                    constraintLayout3.setBackgroundResource(R.mipmap.ring_sleep_bg_1);
                                    textView10.setText(GlobalKt.getString(R.string.qc_text_8014));
                                }
                                ringCircleProgressView2.setProgress((iCalcSleepScore * 100.0f) / 100);
                                int totalSleep3 = sleepViewBean.getTotalSleep() / 60;
                                int deepSleep = sleepViewBean.getDeepSleep() / 60;
                                int lightSleep = sleepViewBean.getLightSleep() / 60;
                                int awakeSleep = sleepViewBean.getAwakeSleep() / 60;
                                int rapidSleep = sleepViewBean.getRapidSleep() / 60;
                                float f = totalSleep3;
                                qSleepHomeNewBarView2.setData(new QSleepHomeNewBarView.SleepDataBean(sleepViewBean.getEndTime(), totalSleep3, deepSleep, lightSleep, awakeSleep, rapidSleep, (deepSleep * 1.0f) / f, (lightSleep * 1.0f) / f, (awakeSleep * 1.0f) / f, (rapidSleep * 1.0f) / f), (int) sleepViewBean.getStartTime(), (int) sleepViewBean.getEndTime());
                                ViewKt.gone(constraintLayout4);
                                ViewKt.visible(constraintLayout3);
                            }
                        });
                        return Unit.a;
                    }
                };
                this.label = 1;
                if (flowCalcLastSleep.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C09221) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.healthy.adapter.MultipleItemQuickAdapter$updateSportView$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.healthy.adapter.MultipleItemQuickAdapter$updateSportView$2", f = "MultipleItemQuickAdapter.kt", i = {}, l = {1144}, m = "invokeSuspend", n = {}, s = {})
    public static final class C09232 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ TextView $date;
        final /* synthetic */ TextView $duration;
        final /* synthetic */ Group $group;
        final /* synthetic */ TextView $homeHeart;
        final /* synthetic */ TextView $homeKcal;
        final /* synthetic */ LastSportItem $item;
        final /* synthetic */ ConstraintLayout $noData;
        final /* synthetic */ RingCircleProgressView $progressBar;
        final /* synthetic */ ConstraintLayout $showView;
        final /* synthetic */ TextView $sportName;
        final /* synthetic */ PGHeartSportDetailLineChartView $sportView;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ MultipleItemQuickAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C09232(LastSportItem lastSportItem, TextView textView, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, TextView textView2, MultipleItemQuickAdapter multipleItemQuickAdapter, TextView textView3, TextView textView4, TextView textView5, PGHeartSportDetailLineChartView pGHeartSportDetailLineChartView, RingCircleProgressView ringCircleProgressView, Group group, Continuation<? super C09232> continuation) {
            super(2, continuation);
            this.$item = lastSportItem;
            this.$date = textView;
            this.$noData = constraintLayout;
            this.$showView = constraintLayout2;
            this.$sportName = textView2;
            this.this$0 = multipleItemQuickAdapter;
            this.$duration = textView3;
            this.$homeKcal = textView4;
            this.$homeHeart = textView5;
            this.$sportView = pGHeartSportDetailLineChartView;
            this.$progressBar = ringCircleProgressView;
            this.$group = group;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C09232 c09232 = new C09232(this.$item, this.$date, this.$noData, this.$showView, this.$sportName, this.this$0, this.$duration, this.$homeKcal, this.$homeHeart, this.$sportView, this.$progressBar, this.$group, continuation);
            c09232.L$0 = obj;
            return c09232;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                Flow<HomeSportDetail> flowQueryLastSport = this.$item.queryLastSport();
                final TextView textView = this.$date;
                final ConstraintLayout constraintLayout = this.$noData;
                final ConstraintLayout constraintLayout2 = this.$showView;
                final TextView textView2 = this.$sportName;
                final MultipleItemQuickAdapter multipleItemQuickAdapter = this.this$0;
                final TextView textView3 = this.$duration;
                final TextView textView4 = this.$homeKcal;
                final TextView textView5 = this.$homeHeart;
                final PGHeartSportDetailLineChartView pGHeartSportDetailLineChartView = this.$sportView;
                final RingCircleProgressView ringCircleProgressView = this.$progressBar;
                final Group group = this.$group;
                FlowCollector<? super HomeSportDetail> flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.home.healthy.adapter.MultipleItemQuickAdapter.updateSportView.2.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((HomeSportDetail) obj2, (Continuation<? super Unit>) continuation);
                    }

                    @Nullable
                    public final Object emit(@NotNull final HomeSportDetail homeSportDetail, @NotNull Continuation<? super Unit> continuation) {
                        CoroutineScope coroutineScope2 = coroutineScope;
                        final TextView textView6 = textView;
                        final ConstraintLayout constraintLayout3 = constraintLayout;
                        final ConstraintLayout constraintLayout4 = constraintLayout2;
                        final TextView textView7 = textView2;
                        final MultipleItemQuickAdapter multipleItemQuickAdapter2 = multipleItemQuickAdapter;
                        final TextView textView8 = textView3;
                        final TextView textView9 = textView4;
                        final TextView textView10 = textView5;
                        final PGHeartSportDetailLineChartView pGHeartSportDetailLineChartView2 = pGHeartSportDetailLineChartView;
                        final RingCircleProgressView ringCircleProgressView2 = ringCircleProgressView;
                        final Group group2 = group;
                        ThreadExtKt.ktxRunOnUi(coroutineScope2, new Function1<CoroutineScope, Unit>() { // from class: com.qcwireless.smart.ui.home.healthy.adapter.MultipleItemQuickAdapter.updateSportView.2.1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(CoroutineScope coroutineScope3) {
                                invoke2(coroutineScope3);
                                return Unit.a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(@NotNull CoroutineScope ktxRunOnUi) {
                                Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                                textView6.setText(homeSportDetail.getDateTime());
                                try {
                                    if (homeSportDetail.getDistance() <= 0.0f && homeSportDetail.getCalorie() <= 0.0f && homeSportDetail.getDuration() <= 0) {
                                        if (UserConfig.INSTANCE.getInstance().getDeviceAddress().length() == 0) {
                                            ViewKt.visible(constraintLayout3);
                                            ViewKt.gone(constraintLayout4);
                                        } else {
                                            ViewKt.gone(constraintLayout3);
                                            ViewKt.visible(constraintLayout4);
                                        }
                                        ViewKt.gone(group2);
                                        ArrayList arrayList = new ArrayList();
                                        textView8.setText("--:--:--");
                                        textView9.setText("--");
                                        textView10.setText("--");
                                        textView7.setText("");
                                        pGHeartSportDetailLineChartView2.setData(0L, 0L, arrayList);
                                        ringCircleProgressView2.setProgress(0.0f);
                                        return;
                                    }
                                    try {
                                        ViewKt.gone(constraintLayout3);
                                        ViewKt.visible(constraintLayout4);
                                        TextView textView11 = textView7;
                                        Object obj2 = multipleItemQuickAdapter2.sportMap.get(Integer.valueOf(homeSportDetail.getSportType()));
                                        Intrinsics.checkNotNull(obj2);
                                        textView11.setText(GlobalKt.getString(((Integer[]) obj2)[0].intValue()));
                                        if (homeSportDetail.getDuration() > 0) {
                                            textView8.setText(DateUtil.secondToStr(homeSportDetail.getDuration()));
                                        } else {
                                            textView8.setText("--:--:--");
                                        }
                                        if (homeSportDetail.getCalorie() > 0.0f) {
                                            textView9.setText(String.valueOf((int) (homeSportDetail.getCalorie() / 1000)));
                                        } else {
                                            textView9.setText("0");
                                        }
                                        if (homeSportDetail.getAvgHeart() > 0) {
                                            textView10.setText(String.valueOf(homeSportDetail.getAvgHeart()));
                                        } else {
                                            textView10.setText("--");
                                        }
                                        ArrayList arrayList2 = new ArrayList();
                                        int[] iArrStringToIntArray = StringUtilsKt.stringToIntArray(homeSportDetail.getHeartArray());
                                        int length = iArrStringToIntArray.length;
                                        for (int i2 = 0; i2 < length; i2++) {
                                            arrayList2.add(new PGHeartSportDetailLineChartView.HeartDataBean((int) (homeSportDetail.getStartTime() + ((long) (i2 * 60))), iArrStringToIntArray[i2], false));
                                        }
                                        if (arrayList2.isEmpty()) {
                                            pGHeartSportDetailLineChartView2.setData(0L, 0L, arrayList2);
                                        } else {
                                            pGHeartSportDetailLineChartView2.setData(homeSportDetail.getStartTime(), homeSportDetail.getStartTime() + ((long) homeSportDetail.getDuration()), arrayList2);
                                        }
                                        ringCircleProgressView2.setProgress((((int) (homeSportDetail.getCalorie() / 1000)) * 100.0f) / 200);
                                    } catch (Exception e) {
                                        e.printStackTrace();
                                    }
                                } catch (Exception e2) {
                                    e2.printStackTrace();
                                }
                            }
                        });
                        return Unit.a;
                    }
                };
                this.label = 1;
                if (flowQueryLastSport.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C09232) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.healthy.adapter.MultipleItemQuickAdapter$updateTemperature$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.healthy.adapter.MultipleItemQuickAdapter$updateTemperature$1", f = "MultipleItemQuickAdapter.kt", i = {}, l = {749}, m = "invokeSuspend", n = {}, s = {})
    public static final class C09241 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ QTemperatureLineHomeChartView $chart;
        final /* synthetic */ TextView $date;
        final /* synthetic */ LastBodyTemperatureItem $item;
        final /* synthetic */ TextView $lastValue;
        final /* synthetic */ ConstraintLayout $tempNoData;
        final /* synthetic */ TextView $tempRange;
        final /* synthetic */ ConstraintLayout $tempShow;
        final /* synthetic */ TextView $unit;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C09241(LastBodyTemperatureItem lastBodyTemperatureItem, QTemperatureLineHomeChartView qTemperatureLineHomeChartView, TextView textView, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, TextView textView2, TextView textView3, TextView textView4, Continuation<? super C09241> continuation) {
            super(2, continuation);
            this.$item = lastBodyTemperatureItem;
            this.$chart = qTemperatureLineHomeChartView;
            this.$date = textView;
            this.$tempNoData = constraintLayout;
            this.$tempShow = constraintLayout2;
            this.$unit = textView2;
            this.$lastValue = textView3;
            this.$tempRange = textView4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C09241 c09241 = new C09241(this.$item, this.$chart, this.$date, this.$tempNoData, this.$tempShow, this.$unit, this.$lastValue, this.$tempRange, continuation);
            c09241.L$0 = obj;
            return c09241;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                Flow<LastBodyTemperatureItem> flowLastTemperature = this.$item.lastTemperature();
                final QTemperatureLineHomeChartView qTemperatureLineHomeChartView = this.$chart;
                final TextView textView = this.$date;
                final ConstraintLayout constraintLayout = this.$tempNoData;
                final ConstraintLayout constraintLayout2 = this.$tempShow;
                final TextView textView2 = this.$unit;
                final TextView textView3 = this.$lastValue;
                final TextView textView4 = this.$tempRange;
                FlowCollector<? super LastBodyTemperatureItem> flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.home.healthy.adapter.MultipleItemQuickAdapter.updateTemperature.1.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((LastBodyTemperatureItem) obj2, (Continuation<? super Unit>) continuation);
                    }

                    @Nullable
                    public final Object emit(@NotNull final LastBodyTemperatureItem lastBodyTemperatureItem, @NotNull Continuation<? super Unit> continuation) {
                        CoroutineScope coroutineScope2 = coroutineScope;
                        final QTemperatureLineHomeChartView qTemperatureLineHomeChartView2 = qTemperatureLineHomeChartView;
                        final TextView textView5 = textView;
                        final ConstraintLayout constraintLayout3 = constraintLayout;
                        final ConstraintLayout constraintLayout4 = constraintLayout2;
                        final TextView textView6 = textView2;
                        final TextView textView7 = textView3;
                        final TextView textView8 = textView4;
                        ThreadExtKt.ktxRunOnUi(coroutineScope2, new Function1<CoroutineScope, Unit>() { // from class: com.qcwireless.smart.ui.home.healthy.adapter.MultipleItemQuickAdapter.updateTemperature.1.1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(CoroutineScope coroutineScope3) {
                                invoke2(coroutineScope3);
                                return Unit.a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(@NotNull CoroutineScope ktxRunOnUi) {
                                Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                                if (lastBodyTemperatureItem.getData() == null) {
                                    ViewKt.visible(constraintLayout3);
                                    ViewKt.gone(constraintLayout4);
                                    ViewKt.gone(textView5);
                                    ViewKt.gone(qTemperatureLineHomeChartView2);
                                    if (UserConfig.INSTANCE.getInstance().getTemperature()) {
                                        textView7.setText("--");
                                        textView6.setText("°F");
                                        return;
                                    } else {
                                        textView7.setText("--");
                                        textView6.setText("°C");
                                        return;
                                    }
                                }
                                ViewKt.visible(qTemperatureLineHomeChartView2);
                                QTemperatureLineHomeChartView qTemperatureLineHomeChartView3 = qTemperatureLineHomeChartView2;
                                List<QTemperatureLineHomeChartView.TemperatureDataBean> data = lastBodyTemperatureItem.getData();
                                UserConfig.Companion companion = UserConfig.INSTANCE;
                                qTemperatureLineHomeChartView3.setData(data, companion.getInstance().getTemperature());
                                textView5.setText(lastBodyTemperatureItem.getDateStr());
                                ViewKt.visible(textView5);
                                ViewKt.gone(constraintLayout3);
                                ViewKt.visible(constraintLayout4);
                                if (!companion.getInstance().getTemperature()) {
                                    textView8.setText(String.format(GlobalKt.getString(R.string.qc_text_801027), Float.valueOf(lastBodyTemperatureItem.getMinTemp()), Float.valueOf(lastBodyTemperatureItem.getMaxTemp())));
                                    textView7.setText(String.valueOf(lastBodyTemperatureItem.getValue()));
                                    textView6.setText(GlobalKt.getString(R.string.qc_text_27));
                                    return;
                                }
                                textView6.setText(GlobalKt.getString(R.string.qc_text_28));
                                TextView textView9 = textView7;
                                float f = 32;
                                String str = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf((lastBodyTemperatureItem.getValue() * 1.8f) + f)}, 1));
                                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                                textView9.setText(str);
                                BigDecimal bigDecimal = new BigDecimal(String.valueOf((lastBodyTemperatureItem.getMinTemp() * 1.8f) + f));
                                BigDecimal bigDecimal2 = new BigDecimal(String.valueOf((lastBodyTemperatureItem.getMaxTemp() * 1.8f) + f));
                                RoundingMode roundingMode = RoundingMode.HALF_UP;
                                textView8.setText(String.format(GlobalKt.getString(R.string.qc_text_801028), String.valueOf(bigDecimal.setScale(1, roundingMode)), String.valueOf(bigDecimal2.setScale(1, roundingMode))));
                            }
                        });
                        return Unit.a;
                    }
                };
                this.label = 1;
                if (flowLastTemperature.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C09241) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultipleItemQuickAdapter(@NotNull Context context, @NotNull List<MultiItemEntity> data) {
        super(data);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
        this._clickType = new MutableLiveData();
        this.sportMap = new LinkedHashMap();
        final Looper mainLooper = Looper.getMainLooper();
        this.handler = new Handler(mainLooper) { // from class: com.qcwireless.smart.ui.home.healthy.adapter.MultipleItemQuickAdapter$handler$1
            @Override // android.os.Handler
            public void handleMessage(@NotNull Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.handleMessage(msg);
            }
        };
        addItemType(-1, R.layout.recycleview_item_top_activity);
        addItemType(2, R.layout.recycleview_item_heart);
        addItemType(1, R.layout.recycleview_item_sleep);
        addItemType(8, R.layout.recycleview_item_sport);
        addItemType(4, R.layout.recycleview_item_blood_oxygen);
        addItemType(13, R.layout.recycleview_item_body_temperature);
        addItemType(11, R.layout.recycleview_item_menstruation);
        addItemType(6, R.layout.recycleview_item_blood_pressure);
        addItemType(12, R.layout.recycleview_item_blood_sugar);
        addItemType(5, R.layout.recycleview_item_pressure);
        addItemType(3, R.layout.recycleview_item_hrv);
        addItemType(14, R.layout.recycleview_item_muslim);
        addItemType(17, R.layout.recycleview_item_lover_space);
        addItemType(19, R.layout.recycleview_item_friends);
        addItemType(18, R.layout.recycleview_item_qibla_direction);
        addItemType(20, R.layout.recycleview_item_muslim_v2);
        addItemType(15, R.layout.recycleview_item_ecg);
        addItemType(16, R.layout.recycleview_item_rescue);
        this.sportMap.put(4, new Integer[]{Integer.valueOf(R.string.qc_text_213), Integer.valueOf(R.mipmap.ic_sport_4)});
        this.sportMap.put(5, new Integer[]{Integer.valueOf(R.string.qc_text_271), Integer.valueOf(R.mipmap.ic_sport_5)});
        this.sportMap.put(6, new Integer[]{Integer.valueOf(R.string.qc_text_338), Integer.valueOf(R.mipmap.ic_sport_6)});
        this.sportMap.put(7, new Integer[]{Integer.valueOf(R.string.qc_text_295), Integer.valueOf(R.mipmap.ic_sport_7)});
        this.sportMap.put(8, new Integer[]{Integer.valueOf(R.string.qc_text_214), Integer.valueOf(R.mipmap.ic_sport_8)});
        this.sportMap.put(9, new Integer[]{Integer.valueOf(R.string.qc_text_216), Integer.valueOf(R.mipmap.ic_sport_9)});
        this.sportMap.put(10, new Integer[]{Integer.valueOf(R.string.qc_text_215), Integer.valueOf(R.mipmap.ic_sport_10)});
        this.sportMap.put(11, new Integer[]{Integer.valueOf(R.string.qc_text_217), Integer.valueOf(R.mipmap.ic_sport_11)});
        this.sportMap.put(20, new Integer[]{Integer.valueOf(R.string.qc_text_339), Integer.valueOf(R.mipmap.ic_sport_8)});
        this.sportMap.put(21, new Integer[]{Integer.valueOf(R.string.qc_text_340), Integer.valueOf(R.mipmap.ic_sport_21)});
        this.sportMap.put(22, new Integer[]{Integer.valueOf(R.string.qc_text_341), Integer.valueOf(R.mipmap.ic_sport_22)});
        this.sportMap.put(23, new Integer[]{Integer.valueOf(R.string.qc_text_342), Integer.valueOf(R.mipmap.ic_sport_23)});
        this.sportMap.put(24, new Integer[]{Integer.valueOf(R.string.qc_text_343), Integer.valueOf(R.mipmap.ic_sport_24)});
        this.sportMap.put(25, new Integer[]{Integer.valueOf(R.string.qc_text_344), Integer.valueOf(R.mipmap.ic_sport_25)});
        this.sportMap.put(26, new Integer[]{Integer.valueOf(R.string.qc_text_345), Integer.valueOf(R.mipmap.ic_sport_26)});
        this.sportMap.put(27, new Integer[]{Integer.valueOf(R.string.qc_text_346), Integer.valueOf(R.mipmap.ic_sport_27)});
        this.sportMap.put(28, new Integer[]{Integer.valueOf(R.string.qc_text_347), Integer.valueOf(R.mipmap.ic_sport_28)});
        this.sportMap.put(29, new Integer[]{Integer.valueOf(R.string.qc_text_348), Integer.valueOf(R.mipmap.ic_sport_29)});
        this.sportMap.put(30, new Integer[]{Integer.valueOf(R.string.qc_text_349), Integer.valueOf(R.mipmap.ic_sport_30)});
        this.sportMap.put(31, new Integer[]{Integer.valueOf(R.string.qc_text_350), Integer.valueOf(R.mipmap.ic_sport_31)});
        this.sportMap.put(32, new Integer[]{Integer.valueOf(R.string.qc_text_351), Integer.valueOf(R.mipmap.ic_sport_32)});
        this.sportMap.put(33, new Integer[]{Integer.valueOf(R.string.qc_text_352), Integer.valueOf(R.mipmap.ic_sport_33)});
        this.sportMap.put(34, new Integer[]{Integer.valueOf(R.string.qc_text_353), Integer.valueOf(R.mipmap.ic_sport_34)});
        this.sportMap.put(35, new Integer[]{Integer.valueOf(R.string.qc_text_354), Integer.valueOf(R.mipmap.ic_sport_35)});
        this.sportMap.put(36, new Integer[]{Integer.valueOf(R.string.qc_text_355), Integer.valueOf(R.mipmap.ic_sport_36)});
        this.sportMap.put(40, new Integer[]{Integer.valueOf(R.string.qc_text_2590), Integer.valueOf(R.mipmap.ic_sport_40)});
        this.sportMap.put(41, new Integer[]{Integer.valueOf(R.string.qc_text_2615), Integer.valueOf(R.mipmap.ic_sport_41)});
        this.sportMap.put(42, new Integer[]{Integer.valueOf(R.string.qc_text_2654), Integer.valueOf(R.mipmap.ic_sport_42)});
        this.sportMap.put(43, new Integer[]{Integer.valueOf(R.string.qc_text_2576), Integer.valueOf(R.mipmap.ic_sport_43)});
        this.sportMap.put(44, new Integer[]{Integer.valueOf(R.string.qc_text_2526), Integer.valueOf(R.mipmap.ic_sport_44)});
        this.sportMap.put(45, new Integer[]{Integer.valueOf(R.string.qc_text_2567), Integer.valueOf(R.mipmap.ic_sport_45)});
        this.sportMap.put(50, new Integer[]{Integer.valueOf(R.string.qc_text_2557), Integer.valueOf(R.mipmap.ic_sport_50)});
        this.sportMap.put(51, new Integer[]{Integer.valueOf(R.string.qc_text_2618), Integer.valueOf(R.mipmap.ic_sport_51)});
        this.sportMap.put(52, new Integer[]{Integer.valueOf(R.string.qc_text_2613), Integer.valueOf(R.mipmap.ic_sport_52)});
        this.sportMap.put(53, new Integer[]{Integer.valueOf(R.string.qc_text_2645), Integer.valueOf(R.mipmap.ic_sport_53)});
        this.sportMap.put(55, new Integer[]{Integer.valueOf(R.string.qc_text_2651), Integer.valueOf(R.mipmap.ic_sport_55)});
        this.sportMap.put(56, new Integer[]{Integer.valueOf(R.string.qc_text_2620), Integer.valueOf(R.mipmap.ic_sport_56)});
        this.sportMap.put(57, new Integer[]{Integer.valueOf(R.string.qc_text_2597), Integer.valueOf(R.mipmap.ic_sport_57)});
        this.sportMap.put(58, new Integer[]{Integer.valueOf(R.string.qc_text_2559), Integer.valueOf(R.mipmap.ic_sport_58)});
        this.sportMap.put(60, new Integer[]{Integer.valueOf(R.string.qc_text_2558), Integer.valueOf(R.mipmap.ic_sport_60)});
        this.sportMap.put(61, new Integer[]{Integer.valueOf(R.string.qc_text_2537), Integer.valueOf(R.mipmap.ic_sport_61)});
        this.sportMap.put(62, new Integer[]{Integer.valueOf(R.string.qc_text_2535), Integer.valueOf(R.mipmap.ic_sport_62)});
        this.sportMap.put(63, new Integer[]{Integer.valueOf(R.string.qc_text_2528), Integer.valueOf(R.mipmap.ic_sport_63)});
        this.sportMap.put(64, new Integer[]{Integer.valueOf(R.string.qc_text_2560), Integer.valueOf(R.mipmap.ic_sport_64)});
        this.sportMap.put(65, new Integer[]{Integer.valueOf(R.string.qc_text_2591), Integer.valueOf(R.mipmap.ic_sport_65)});
        this.sportMap.put(66, new Integer[]{Integer.valueOf(R.string.qc_text_2610), Integer.valueOf(R.mipmap.ic_sport_66)});
        this.sportMap.put(67, new Integer[]{Integer.valueOf(R.string.qc_text_2653), Integer.valueOf(R.mipmap.ic_sport_67)});
        this.sportMap.put(68, new Integer[]{Integer.valueOf(R.string.qc_text_2607), Integer.valueOf(R.mipmap.ic_sport_68)});
        this.sportMap.put(69, new Integer[]{Integer.valueOf(R.string.qc_text_2622), Integer.valueOf(R.mipmap.ic_sport_69)});
        this.sportMap.put(70, new Integer[]{Integer.valueOf(R.string.qc_text_2584), Integer.valueOf(R.mipmap.ic_sport_70)});
        this.sportMap.put(71, new Integer[]{Integer.valueOf(R.string.qc_text_2657), Integer.valueOf(R.mipmap.ic_sport_71)});
        this.sportMap.put(80, new Integer[]{Integer.valueOf(R.string.qc_text_2589), Integer.valueOf(R.mipmap.ic_sport_80)});
        this.sportMap.put(81, new Integer[]{Integer.valueOf(R.string.qc_text_2627), Integer.valueOf(R.mipmap.ic_sport_81)});
        this.sportMap.put(82, new Integer[]{Integer.valueOf(R.string.qc_text_2563), Integer.valueOf(R.mipmap.ic_sport_82)});
        this.sportMap.put(83, new Integer[]{Integer.valueOf(R.string.qc_text_2525), Integer.valueOf(R.mipmap.ic_sport_83)});
        this.sportMap.put(84, new Integer[]{Integer.valueOf(R.string.qc_text_2553), Integer.valueOf(R.mipmap.ic_sport_84)});
        this.sportMap.put(85, new Integer[]{Integer.valueOf(R.string.qc_text_2573), Integer.valueOf(R.mipmap.ic_sport_85)});
        this.sportMap.put(86, new Integer[]{Integer.valueOf(R.string.qc_text_2617), Integer.valueOf(R.mipmap.ic_sport_86)});
        this.sportMap.put(87, new Integer[]{Integer.valueOf(R.string.qc_text_2638), Integer.valueOf(R.mipmap.ic_sport_87)});
        this.sportMap.put(88, new Integer[]{Integer.valueOf(R.string.qc_text_2582), Integer.valueOf(R.mipmap.ic_sport_88)});
        this.sportMap.put(89, new Integer[]{Integer.valueOf(R.string.qc_text_2566), Integer.valueOf(R.mipmap.ic_sport_89)});
        this.sportMap.put(90, new Integer[]{Integer.valueOf(R.string.qc_text_2672), Integer.valueOf(R.mipmap.ic_sport_90)});
        this.sportMap.put(91, new Integer[]{Integer.valueOf(R.string.qc_text_2605), Integer.valueOf(R.mipmap.ic_sport_91)});
        this.sportMap.put(92, new Integer[]{Integer.valueOf(R.string.qc_text_2634), Integer.valueOf(R.mipmap.ic_sport_92)});
        this.sportMap.put(93, new Integer[]{Integer.valueOf(R.string.qc_text_2580), Integer.valueOf(R.mipmap.ic_sport_93)});
        this.sportMap.put(94, new Integer[]{Integer.valueOf(R.string.qc_text_2596), Integer.valueOf(R.mipmap.ic_sport_94)});
        this.sportMap.put(95, new Integer[]{Integer.valueOf(R.string.qc_text_2530), Integer.valueOf(R.mipmap.ic_sport_95)});
        this.sportMap.put(96, new Integer[]{Integer.valueOf(R.string.qc_text_2625), Integer.valueOf(R.mipmap.ic_sport_96)});
        this.sportMap.put(97, new Integer[]{Integer.valueOf(R.string.qc_text_2656), Integer.valueOf(R.mipmap.ic_sport_97)});
        this.sportMap.put(98, new Integer[]{Integer.valueOf(R.string.qc_text_2570), Integer.valueOf(R.mipmap.ic_sport_98)});
        this.sportMap.put(99, new Integer[]{Integer.valueOf(R.string.qc_text_2595), Integer.valueOf(R.mipmap.ic_sport_99)});
        this.sportMap.put(100, new Integer[]{Integer.valueOf(R.string.qc_text_2628), Integer.valueOf(R.mipmap.ic_sport_100)});
        this.sportMap.put(110, new Integer[]{Integer.valueOf(R.string.qc_text_2550), Integer.valueOf(R.mipmap.ic_sport_110)});
        this.sportMap.put(111, new Integer[]{Integer.valueOf(R.string.qc_text_2574), Integer.valueOf(R.mipmap.ic_sport_111)});
        this.sportMap.put(Integer.valueOf(LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), new Integer[]{Integer.valueOf(R.string.qc_text_2539), Integer.valueOf(R.mipmap.ic_sport_112)});
        this.sportMap.put(Integer.valueOf(LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_MODEL_CUL_FAILED), new Integer[]{Integer.valueOf(R.string.qc_text_2516), Integer.valueOf(R.mipmap.ic_sport_113)});
        this.sportMap.put(114, new Integer[]{Integer.valueOf(R.string.qc_text_2575), Integer.valueOf(R.mipmap.ic_sport_114)});
        this.sportMap.put(115, new Integer[]{Integer.valueOf(R.string.qc_text_2673), Integer.valueOf(R.mipmap.ic_sport_115)});
        this.sportMap.put(116, new Integer[]{Integer.valueOf(R.string.qc_text_2579), Integer.valueOf(R.mipmap.ic_sport_116)});
        this.sportMap.put(117, new Integer[]{Integer.valueOf(R.string.qc_text_2577), Integer.valueOf(R.mipmap.ic_sport_117)});
        this.sportMap.put(118, new Integer[]{Integer.valueOf(R.string.qc_text_2642), Integer.valueOf(R.mipmap.ic_sport_118)});
        this.sportMap.put(119, new Integer[]{Integer.valueOf(R.string.qc_text_2548), Integer.valueOf(R.mipmap.ic_sport_119)});
        this.sportMap.put(120, new Integer[]{Integer.valueOf(R.string.qc_text_2592), Integer.valueOf(R.mipmap.ic_sport_120)});
        this.sportMap.put(121, new Integer[]{Integer.valueOf(R.string.qc_text_2588), Integer.valueOf(R.mipmap.ic_sport_121)});
        this.sportMap.put(122, new Integer[]{Integer.valueOf(R.string.qc_text_2641), Integer.valueOf(R.mipmap.ic_sport_122)});
        this.sportMap.put(123, new Integer[]{Integer.valueOf(R.string.qc_text_2643), Integer.valueOf(R.mipmap.ic_sport_123)});
        this.sportMap.put(124, new Integer[]{Integer.valueOf(R.string.qc_text_2533), Integer.valueOf(R.mipmap.ic_sport_124)});
        this.sportMap.put(125, new Integer[]{Integer.valueOf(R.string.qc_text_2633), Integer.valueOf(R.mipmap.ic_sport_125)});
        this.sportMap.put(126, new Integer[]{Integer.valueOf(R.string.qc_text_2598), Integer.valueOf(R.mipmap.ic_sport_126)});
        this.sportMap.put(Integer.valueOf(GattError.GATT_WRONG_STATE), new Integer[]{Integer.valueOf(R.string.qc_text_2603), Integer.valueOf(R.mipmap.ic_sport_130)});
        this.sportMap.put(Integer.valueOf(GattError.GATT_DB_FULL), new Integer[]{Integer.valueOf(R.string.qc_text_2623), Integer.valueOf(R.mipmap.ic_sport_131)});
        this.sportMap.put(Integer.valueOf(GattError.GATT_BUSY), new Integer[]{Integer.valueOf(R.string.qc_text_2640), Integer.valueOf(R.mipmap.ic_sport_132)});
        this.sportMap.put(Integer.valueOf(GattError.GATT_ERROR), new Integer[]{Integer.valueOf(R.string.qc_text_2630), Integer.valueOf(R.mipmap.ic_sport_133)});
        this.sportMap.put(Integer.valueOf(GattError.GATT_CMD_STARTED), new Integer[]{Integer.valueOf(R.string.qc_text_2631), Integer.valueOf(R.mipmap.ic_sport_134)});
        this.sportMap.put(Integer.valueOf(GattError.GATT_ILLEGAL_PARAMETER), new Integer[]{Integer.valueOf(R.string.qc_text_2604), Integer.valueOf(R.mipmap.ic_sport_135)});
        this.sportMap.put(Integer.valueOf(GattError.GATT_PENDING), new Integer[]{Integer.valueOf(R.string.qc_text_2629), Integer.valueOf(R.mipmap.ic_sport_136)});
        this.sportMap.put(Integer.valueOf(GattError.GATT_AUTH_FAIL), new Integer[]{Integer.valueOf(R.string.qc_text_2578), Integer.valueOf(R.mipmap.ic_sport_137)});
        this.sportMap.put(138, new Integer[]{Integer.valueOf(R.string.qc_text_2671), Integer.valueOf(R.mipmap.ic_sport_138)});
        this.sportMap.put(Integer.valueOf(GattError.GATT_INVALID_CFG), new Integer[]{Integer.valueOf(R.string.qc_text_2569), Integer.valueOf(R.mipmap.ic_sport_139)});
        this.sportMap.put(Integer.valueOf(GattError.GATT_SERVICE_STARTED), new Integer[]{Integer.valueOf(R.string.qc_text_2606), Integer.valueOf(R.mipmap.ic_sport_140)});
        this.sportMap.put(Integer.valueOf(GattError.GATT_ENCRYPED_NO_MITM), new Integer[]{Integer.valueOf(R.string.qc_text_2568), Integer.valueOf(R.mipmap.ic_sport_141)});
        this.sportMap.put(Integer.valueOf(GattError.GATT_NOT_ENCRYPTED), new Integer[]{Integer.valueOf(R.string.qc_text_2568), Integer.valueOf(R.mipmap.ic_sport_142)});
        this.sportMap.put(150, new Integer[]{Integer.valueOf(R.string.qc_text_2612), Integer.valueOf(R.mipmap.ic_sport_150)});
        this.sportMap.put(151, new Integer[]{Integer.valueOf(R.string.qc_text_2611), Integer.valueOf(R.mipmap.ic_sport_151)});
        this.sportMap.put(152, new Integer[]{Integer.valueOf(R.string.qc_text_2519), Integer.valueOf(R.mipmap.ic_sport_152)});
        this.sportMap.put(153, new Integer[]{Integer.valueOf(R.string.qc_text_2581), Integer.valueOf(R.mipmap.ic_sport_153)});
        this.sportMap.put(154, new Integer[]{Integer.valueOf(R.string.qc_text_2674), Integer.valueOf(R.mipmap.ic_sport_154)});
        this.sportMap.put(155, new Integer[]{Integer.valueOf(R.string.qc_text_2602), Integer.valueOf(R.mipmap.ic_sport_155)});
        this.sportMap.put(156, new Integer[]{Integer.valueOf(R.string.qc_text_2522), Integer.valueOf(R.mipmap.ic_sport_156)});
        this.sportMap.put(157, new Integer[]{Integer.valueOf(R.string.qc_text_2587), Integer.valueOf(R.mipmap.ic_sport_157)});
        this.sportMap.put(158, new Integer[]{Integer.valueOf(R.string.qc_text_2518), Integer.valueOf(R.mipmap.ic_sport_158)});
        this.sportMap.put(159, new Integer[]{Integer.valueOf(R.string.qc_text_2621), Integer.valueOf(R.mipmap.ic_sport_159)});
        this.sportMap.put(Integer.valueOf(BDLocation.TypeCoarseLocation), new Integer[]{Integer.valueOf(R.string.qc_text_2520), Integer.valueOf(R.mipmap.ic_sport_160)});
        this.sportMap.put(Integer.valueOf(BDLocation.TypeNetWorkLocation), new Integer[]{Integer.valueOf(R.string.qc_text_2585), Integer.valueOf(R.mipmap.ic_sport_161)});
        this.sportMap.put(Integer.valueOf(BDLocation.TypeServerDecryptError), new Integer[]{Integer.valueOf(R.string.qc_text_2599), Integer.valueOf(R.mipmap.ic_sport_162)});
        this.sportMap.put(163, new Integer[]{Integer.valueOf(R.string.qc_text_2658), Integer.valueOf(R.mipmap.ic_sport_163)});
        this.sportMap.put(164, new Integer[]{Integer.valueOf(R.string.qc_text_2632), Integer.valueOf(R.mipmap.ic_sport_164)});
        this.sportMap.put(165, new Integer[]{Integer.valueOf(R.string.qc_text_2540), Integer.valueOf(R.mipmap.ic_sport_165)});
        this.sportMap.put(166, new Integer[]{Integer.valueOf(R.string.qc_text_2626), Integer.valueOf(R.mipmap.ic_sport_166)});
        this.sportMap.put(Integer.valueOf(BDLocation.TypeServerError), new Integer[]{Integer.valueOf(R.string.qc_text_2524), Integer.valueOf(R.mipmap.ic_sport_167)});
        this.sportMap.put(168, new Integer[]{Integer.valueOf(R.string.qc_text_2571), Integer.valueOf(R.mipmap.ic_sport_168)});
        this.sportMap.put(169, new Integer[]{Integer.valueOf(R.string.qc_text_2619), Integer.valueOf(R.mipmap.ic_sport_169)});
        this.sportMap.put(170, new Integer[]{Integer.valueOf(R.string.qc_text_2608), Integer.valueOf(R.mipmap.ic_sport_170)});
        this.sportMap.put(171, new Integer[]{Integer.valueOf(R.string.qc_text_2532), Integer.valueOf(R.mipmap.ic_sport_171)});
        this.sportMap.put(172, new Integer[]{Integer.valueOf(R.string.qc_text_2562), Integer.valueOf(R.mipmap.ic_sport_172)});
        this.sportMap.put(173, new Integer[]{Integer.valueOf(R.string.qc_text_2531), Integer.valueOf(R.mipmap.ic_sport_173)});
        this.sportMap.put(174, new Integer[]{Integer.valueOf(R.string.qc_text_2515), Integer.valueOf(R.mipmap.ic_sport_174)});
        this.sportMap.put(175, new Integer[]{Integer.valueOf(R.string.qc_text_2593), Integer.valueOf(R.mipmap.ic_sport_175)});
        this.sportMap.put(180, new Integer[]{Integer.valueOf(R.string.qc_text_2556), Integer.valueOf(R.mipmap.ic_sport_180)});
        this.sportMap.put(181, new Integer[]{Integer.valueOf(R.string.qc_text_2541), Integer.valueOf(R.mipmap.ic_sport_181)});
        this.sportMap.put(182, new Integer[]{Integer.valueOf(R.string.qc_text_2583), Integer.valueOf(R.mipmap.ic_sport_182)});
        this.sportMap.put(183, new Integer[]{Integer.valueOf(R.string.qc_text_2527), Integer.valueOf(R.mipmap.ic_sport_183)});
        this.sportMap.put(184, new Integer[]{Integer.valueOf(R.string.qc_text_2545), Integer.valueOf(R.mipmap.ic_sport_184)});
        this.sportMap.put(185, new Integer[]{Integer.valueOf(R.string.qc_text_2561), Integer.valueOf(R.mipmap.ic_sport_185)});
        this.sportMap.put(186, new Integer[]{Integer.valueOf(R.string.qc_text_2572), Integer.valueOf(R.mipmap.ic_sport_186)});
        this.sportMap.put(187, new Integer[]{Integer.valueOf(R.string.qc_text_2616), Integer.valueOf(R.mipmap.ic_sport_187)});
        this.sportMap.put(188, new Integer[]{Integer.valueOf(R.string.qc_text_2594), Integer.valueOf(R.mipmap.ic_sport_188)});
        this.sportMap.put(189, new Integer[]{Integer.valueOf(R.string.qc_text_2546), Integer.valueOf(R.mipmap.ic_sport_189)});
        this.sportMap.put(190, new Integer[]{Integer.valueOf(R.string.qc_text_2624), Integer.valueOf(R.mipmap.ic_sport_190)});
        this.sportMap.put(191, new Integer[]{Integer.valueOf(R.string.qc_text_2529), Integer.valueOf(R.mipmap.ic_sport_191)});
        this.sportMap.put(192, new Integer[]{Integer.valueOf(R.string.qc_text_2549), Integer.valueOf(R.mipmap.ic_sport_192)});
        this.sportMap.put(193, new Integer[]{Integer.valueOf(R.string.qc_text_2652), Integer.valueOf(R.mipmap.ic_sport_193)});
        this.sportMap.put(194, new Integer[]{Integer.valueOf(R.string.qc_text_2536), Integer.valueOf(R.mipmap.ic_sport_194)});
        this.sportMap.put(195, new Integer[]{Integer.valueOf(R.string.qc_text_2538), Integer.valueOf(R.mipmap.ic_sport_195)});
        this.sportMap.put(196, new Integer[]{Integer.valueOf(R.string.qc_text_2555), Integer.valueOf(R.mipmap.ic_sport_196)});
        this.sportMap.put(197, new Integer[]{Integer.valueOf(R.string.qc_text_2675), Integer.valueOf(R.mipmap.ic_sport_197)});
        this.sportMap.put(198, new Integer[]{Integer.valueOf(R.string.qc_text_2523), Integer.valueOf(R.mipmap.ic_sport_198)});
        this.sportMap.put(199, new Integer[]{Integer.valueOf(R.string.qc_text_2646), Integer.valueOf(R.mipmap.ic_sport_199)});
        this.sportMap.put(200, new Integer[]{Integer.valueOf(R.string.qc_text_2648), Integer.valueOf(R.mipmap.ic_sport_200)});
        this.sportMap.put(201, new Integer[]{Integer.valueOf(R.string.qc_text_2647), Integer.valueOf(R.mipmap.ic_sport_201)});
        this.sportMap.put(202, new Integer[]{Integer.valueOf(R.string.qc_text_2649), Integer.valueOf(R.mipmap.ic_sport_202)});
        this.sportMap.put(210, new Integer[]{Integer.valueOf(R.string.qc_text_2554), Integer.valueOf(R.mipmap.ic_sport_210)});
        this.sportMap.put(211, new Integer[]{Integer.valueOf(R.string.qc_text_2544), Integer.valueOf(R.mipmap.ic_sport_211)});
        this.sportMap.put(Integer.valueOf(AudioEq.PARSE_EQ_DATA_LENGTH), new Integer[]{Integer.valueOf(R.string.qc_text_2543), Integer.valueOf(R.mipmap.ic_sport_212)});
        this.sportMap.put(213, new Integer[]{Integer.valueOf(R.string.qc_text_2542), Integer.valueOf(R.mipmap.ic_sport_213)});
        this.sportMap.put(214, new Integer[]{Integer.valueOf(R.string.qc_text_2517), Integer.valueOf(R.mipmap.ic_sport_214)});
        this.sportMap.put(215, new Integer[]{Integer.valueOf(R.string.qc_text_2534), Integer.valueOf(R.mipmap.ic_sport_215)});
        this.sportMap.put(216, new Integer[]{Integer.valueOf(R.string.qc_text_2586), Integer.valueOf(R.mipmap.ic_sport_216)});
        this.sportMap.put(217, new Integer[]{Integer.valueOf(R.string.qc_text_2601), Integer.valueOf(R.mipmap.ic_sport_217)});
        this.sportMap.put(218, new Integer[]{Integer.valueOf(R.string.qc_text_2609), Integer.valueOf(R.mipmap.ic_sport_218)});
        this.sportMap.put(219, new Integer[]{Integer.valueOf(R.string.qc_text_2659), Integer.valueOf(R.mipmap.ic_sport_219)});
        this.sportMap.put(220, new Integer[]{Integer.valueOf(R.string.qc_text_2635), Integer.valueOf(R.mipmap.ic_sport_220)});
        this.sportMap.put(221, new Integer[]{Integer.valueOf(R.string.qc_text_2521), Integer.valueOf(R.mipmap.ic_sport_221)});
        this.sportMap.put(222, new Integer[]{Integer.valueOf(R.string.qc_text_2636), Integer.valueOf(R.mipmap.ic_sport_222)});
        this.sportMap.put(223, new Integer[]{Integer.valueOf(R.string.qc_text_2514), Integer.valueOf(R.mipmap.ic_sport_223)});
        this.sportMap.put(224, new Integer[]{Integer.valueOf(R.string.qc_text_2650), Integer.valueOf(R.mipmap.ic_sport_224)});
        this.sportMap.put(225, new Integer[]{Integer.valueOf(R.string.qc_text_2655), Integer.valueOf(R.mipmap.ic_sport_225)});
        this.sportMap.put(230, new Integer[]{Integer.valueOf(R.string.qc_text_2552), Integer.valueOf(R.mipmap.ic_sport_230)});
        this.sportMap.put(231, new Integer[]{Integer.valueOf(R.string.qc_text_2639), Integer.valueOf(R.mipmap.ic_sport_231)});
        this.sportMap.put(232, new Integer[]{Integer.valueOf(R.string.qc_text_2551), Integer.valueOf(R.mipmap.ic_sport_232)});
        this.sportMap.put(233, new Integer[]{Integer.valueOf(R.string.qc_text_2670), Integer.valueOf(R.mipmap.ic_sport_233)});
        this.sportMap.put(234, new Integer[]{Integer.valueOf(R.string.qc_text_2600), Integer.valueOf(R.mipmap.ic_sport_234)});
        this.sportMap.put(235, new Integer[]{Integer.valueOf(R.string.qc_text_2637), Integer.valueOf(R.mipmap.ic_sport_235)});
        this.sportMap.put(236, new Integer[]{Integer.valueOf(R.string.qc_text_2614), Integer.valueOf(R.mipmap.ic_sport_236)});
        this.sportMap.put(237, new Integer[]{Integer.valueOf(R.string.qc_text_2547), Integer.valueOf(R.mipmap.ic_sport_237)});
        this.sportMap.put(238, new Integer[]{Integer.valueOf(R.string.qc_text_2565), Integer.valueOf(R.mipmap.ic_sport_238)});
        this.bloodPressureSbp = 120;
        this.bloodPressureDbp = 80;
        this.bpRunnable = new Runnable() { // from class: com.realsil.sdk.bbpro.o6.b
            @Override // java.lang.Runnable
            public final void run() {
                MultipleItemQuickAdapter.bpRunnable$lambda$1(this.a);
            }
        };
        this.bloodOxygenValue = 98;
        this.bloodRunnable = new Runnable() { // from class: com.realsil.sdk.bbpro.o6.c
            @Override // java.lang.Runnable
            public final void run() {
                MultipleItemQuickAdapter.bloodRunnable$lambda$2(this.a);
            }
        };
        this.heartValue = 85;
        this.heartRunnable = new Runnable() { // from class: com.realsil.sdk.bbpro.o6.d
            @Override // java.lang.Runnable
            public final void run() {
                MultipleItemQuickAdapter.heartRunnable$lambda$4(this.a);
            }
        };
        this.sugarValue = 42;
        this.sugarRunnable = new Runnable() { // from class: com.realsil.sdk.bbpro.o6.e
            @Override // java.lang.Runnable
            public final void run() {
                MultipleItemQuickAdapter.sugarRunnable$lambda$5(this.a);
            }
        };
        this.muslimV2Scope = CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)));
        this.currentMuslimTimeOffsetTime = -1;
        this.pressureValue = 42;
        this.pressureRunnable = new Runnable() { // from class: com.realsil.sdk.bbpro.o6.f
            @Override // java.lang.Runnable
            public final void run() {
                MultipleItemQuickAdapter.pressureRunnable$lambda$7(this.a);
            }
        };
    }

    private final void animatorText(View textView) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(500L);
        objectAnimatorOfFloat.setRepeatMode(2);
        objectAnimatorOfFloat.setRepeatCount(60);
        objectAnimatorOfFloat.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bloodRunnable$lambda$2(MultipleItemQuickAdapter this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.bloodOxygenStart = false;
        try {
            BaseViewHolder baseViewHolder = this$0.bloodOxygenHolder;
            if (baseViewHolder == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bloodOxygenHolder");
                baseViewHolder = null;
            }
            ((TextView) baseViewHolder.getView(R.id.home_text_measure)).setText(GlobalKt.getString(R.string.qc_text_6666560));
            BaseViewHolder baseViewHolder2 = this$0.bloodOxygenHolder;
            if (baseViewHolder2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bloodOxygenHolder");
                baseViewHolder2 = null;
            }
            Group group = (Group) baseViewHolder2.getView(R.id.heart_measuring_group);
            BaseViewHolder baseViewHolder3 = this$0.bloodOxygenHolder;
            if (baseViewHolder3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bloodOxygenHolder");
                baseViewHolder3 = null;
            }
            Group group2 = (Group) baseViewHolder3.getView(R.id.heart_measuring_group_2);
            ViewKt.gone(group);
            ViewKt.visible(group2);
            CommandHandle.getInstance().executeReqCmd(StopHeartRateReq.stopBloodOxygen((byte) this$0.bloodOxygenValue), null);
            this$0._clickType.postValue(new MeasureBean(4, false));
            BloodOxygenRepository.INSTANCE.getGetInstance().saveManualBloodOxygen((int) new DateUtil().getUnixTimestamp(), this$0.bloodOxygenValue);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bpRunnable$lambda$1(MultipleItemQuickAdapter this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.bloodPressureStart = false;
        try {
            BaseViewHolder baseViewHolder = this$0.bloodPressureHolder;
            if (baseViewHolder == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bloodPressureHolder");
                baseViewHolder = null;
            }
            ((TextView) baseViewHolder.getView(R.id.home_text_measure)).setText(GlobalKt.getString(R.string.qc_text_6666560));
            BaseViewHolder baseViewHolder2 = this$0.bloodPressureHolder;
            if (baseViewHolder2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bloodPressureHolder");
                baseViewHolder2 = null;
            }
            Group group = (Group) baseViewHolder2.getView(R.id.heart_measuring_group);
            BaseViewHolder baseViewHolder3 = this$0.bloodPressureHolder;
            if (baseViewHolder3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bloodPressureHolder");
                baseViewHolder3 = null;
            }
            Group group2 = (Group) baseViewHolder3.getView(R.id.heart_measuring_group_2);
            ViewKt.gone(group);
            ViewKt.visible(group2);
            CommandHandle.getInstance().executeReqCmd(StopHeartRateReq.stopBloodPressure((byte) this$0.bloodPressureSbp, (byte) this$0.bloodPressureDbp), null);
            this$0._clickType.postValue(new MeasureBean(6, false));
            BloodPressureRepository.INSTANCE.getGetInstance().saveManualBloodPressure((int) new DateUtil().getUnixTimestamp(), (byte) this$0.bloodPressureSbp, (byte) this$0.bloodPressureDbp);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void heartRunnable$lambda$4(MultipleItemQuickAdapter this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            XLog.i("------heartRunnable");
            this$0.heartStart = false;
            BaseViewHolder baseViewHolder = this$0.hearViewHolder;
            if (baseViewHolder == null) {
                Intrinsics.throwUninitializedPropertyAccessException("hearViewHolder");
                baseViewHolder = null;
            }
            TextView textView = (TextView) baseViewHolder.getView(R.id.home_text_measure_heart);
            BaseViewHolder baseViewHolder2 = this$0.hearViewHolder;
            if (baseViewHolder2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("hearViewHolder");
                baseViewHolder2 = null;
            }
            Group group = (Group) baseViewHolder2.getView(R.id.heart_measuring_group);
            BaseViewHolder baseViewHolder3 = this$0.hearViewHolder;
            if (baseViewHolder3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("hearViewHolder");
                baseViewHolder3 = null;
            }
            TextView textView2 = (TextView) baseViewHolder3.getView(R.id.home_ecg_value);
            ViewKt.gone(group);
            ViewKt.visible(textView2);
            textView.setText(GlobalKt.getString(R.string.qc_text_6666560));
            CommandHandle.getInstance().executeReqCmd(StopHeartRateReq.stopHeartRate((byte) this$0.heartValue), null);
            this$0._clickType.postValue(new MeasureBean(2, false));
            HeartRateDetailRepository.INSTANCE.getGetInstance().saveManualHeartRate(new DateUtil().getUnixTimestamp(), this$0.heartValue);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pressureRunnable$lambda$7(MultipleItemQuickAdapter this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            this$0.pressureStart = false;
            BaseViewHolder baseViewHolder = this$0.pressureHolder;
            if (baseViewHolder == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pressureHolder");
                baseViewHolder = null;
            }
            TextView textView = (TextView) baseViewHolder.getView(R.id.home_text_measure);
            BaseViewHolder baseViewHolder2 = this$0.pressureHolder;
            if (baseViewHolder2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pressureHolder");
                baseViewHolder2 = null;
            }
            Group group = (Group) baseViewHolder2.getView(R.id.heart_measuring_group);
            BaseViewHolder baseViewHolder3 = this$0.pressureHolder;
            if (baseViewHolder3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pressureHolder");
                baseViewHolder3 = null;
            }
            TextView textView2 = (TextView) baseViewHolder3.getView(R.id.home_pressure_value);
            ViewKt.gone(group);
            ViewKt.visible(textView2);
            textView.setText(GlobalKt.getString(R.string.qc_text_6666560));
            CommandHandle.getInstance().executeReqCmd(StopHeartRateReq.stopPressure((byte) this$0.pressureValue), null);
            PressureRepository.INSTANCE.getGetInstance().saveManualPressure(new DateUtil().getUnixTimestamp(), this$0.pressureValue);
            this$0._clickType.postValue(new MeasureBean(5, false));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sugarRunnable$lambda$5(MultipleItemQuickAdapter this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            XLog.i("------sugarRunnable");
            this$0.sugarStart = false;
            BaseViewHolder baseViewHolder = this$0.sugarHolder;
            if (baseViewHolder == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sugarHolder");
                baseViewHolder = null;
            }
            TextView textView = (TextView) baseViewHolder.getView(R.id.home_text_measure);
            BaseViewHolder baseViewHolder2 = this$0.sugarHolder;
            if (baseViewHolder2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sugarHolder");
                baseViewHolder2 = null;
            }
            Group group = (Group) baseViewHolder2.getView(R.id.heart_measuring_group);
            BaseViewHolder baseViewHolder3 = this$0.sugarHolder;
            if (baseViewHolder3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sugarHolder");
                baseViewHolder3 = null;
            }
            TextView textView2 = (TextView) baseViewHolder3.getView(R.id.home_sugar_value);
            ViewKt.gone(group);
            ViewKt.visible(textView2);
            textView.setText(GlobalKt.getString(R.string.qc_text_6666560));
            CommandHandle.getInstance().executeReqCmd(StopHeartRateReq.stopBloodSugar((byte) this$0.sugarValue), null);
            this$0._clickType.postValue(new MeasureBean(12, false));
            BloodSugarRepository.INSTANCE.getGetInstance().saveManualSugar(new DateUtil().getUnixTimestamp(), this$0.heartValue);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private final void textView(TextView view) {
        view.setEllipsize(TextUtils.TruncateAt.MARQUEE);
        view.setSingleLine();
        view.setSelected(true);
        view.setFocusable(true);
        view.setFocusableInTouchMode(true);
    }

    private final void updateBloodOxygen(BaseViewHolder holder, LastBloodOxygenItem item) {
        TextView textView = (TextView) holder.getView(R.id.home_bo_date);
        TextView textView2 = (TextView) holder.getView(R.id.home_bo_value);
        QBloodOxygenLineChartHomeView qBloodOxygenLineChartHomeView = (QBloodOxygenLineChartHomeView) holder.getView(R.id.home_bo_view);
        TextView textView3 = (TextView) holder.getView(R.id.home_bo_title);
        ConstraintLayout constraintLayout = (ConstraintLayout) holder.getView(R.id.blood_oxygen_show);
        ConstraintLayout constraintLayout2 = (ConstraintLayout) holder.getView(R.id.blood_oxygen_no_data_layout);
        TextView textView4 = (TextView) holder.getView(R.id.home_bo_range);
        textView(textView3);
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new AnonymousClass1(item, constraintLayout2, constraintLayout, textView, textView2, qBloodOxygenLineChartHomeView, textView4, null), 3, null);
    }

    private final void updateBloodPressure(BaseViewHolder holder, LastBloodPressureItem item) {
        TextView textView = (TextView) holder.getView(R.id.home_bp_date);
        QBloodPressureChartHomeView qBloodPressureChartHomeView = (QBloodPressureChartHomeView) holder.getView(R.id.home_bp_view);
        TextView textView2 = (TextView) holder.getView(R.id.home_bp_value);
        final Group group = (Group) holder.getView(R.id.heart_measuring_group);
        final Group group2 = (Group) holder.getView(R.id.heart_measuring_group_2);
        final TextView textView3 = (TextView) holder.getView(R.id.home_heart_value_measuring);
        LinearLayout linearLayout = (LinearLayout) holder.getView(R.id.bp_ll);
        TextView textView4 = (TextView) holder.getView(R.id.home_bp_title);
        final TextView textView5 = (TextView) holder.getView(R.id.home_text_measure);
        ConstraintLayout constraintLayout = (ConstraintLayout) holder.getView(R.id.heart_bp_no_data_layout);
        ConstraintLayout constraintLayout2 = (ConstraintLayout) holder.getView(R.id.bp_show);
        TextView textView6 = (TextView) holder.getView(R.id.tv_text_2);
        TextView textView7 = (TextView) holder.getView(R.id.tv_text_1);
        textView(textView4);
        textView(textView6);
        textView(textView7);
        linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.o6.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MultipleItemQuickAdapter.updateBloodPressure$lambda$0(this.a, textView5, textView3, group2, group, view);
            }
        });
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new AnonymousClass2(item, textView, textView2, qBloodPressureChartHomeView, constraintLayout, constraintLayout2, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateBloodPressure$lambda$0(final MultipleItemQuickAdapter this$0, final TextView measure, final TextView animTextView, final Group groupNormal, final Group group, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(measure, "$measure");
        Intrinsics.checkNotNullParameter(animTextView, "$animTextView");
        Intrinsics.checkNotNullParameter(groupNormal, "$groupNormal");
        Intrinsics.checkNotNullParameter(group, "$group");
        XLog.i(this$0.bloodPressureStart + "-----");
        this$0._clickType.postValue(new MeasureBean(6, this$0.bloodPressureStart));
        if (!BleOperateManager.getInstance().isConnected()) {
            GlobalKt.showToast$default(GlobalKt.getString(R.string.qc_text_75), 0, 1, null);
            return;
        }
        if (this$0.pressureStart || this$0.heartStart || this$0.sugarStart || this$0.bloodOxygenStart) {
            GlobalKt.showToast$default(GlobalKt.getString(R.string.qc_text_7666009), 0, 1, null);
            return;
        }
        if (this$0.bloodPressureStart) {
            this$0.bloodPressureStart = false;
            measure.setText(GlobalKt.getString(R.string.qc_text_6666560));
            CommandHandle.getInstance().executeReqCmd(StopHeartRateReq.stopBloodPressure((byte) 0, (byte) 0), null);
            this$0.handler.removeCallbacks(this$0.bloodRunnable);
            animTextView.clearAnimation();
            ViewKt.visible(groupNormal);
            ViewKt.gone(group);
            return;
        }
        this$0.bloodPressureStart = true;
        measure.setText(GlobalKt.getString(R.string.qc_text_6666065));
        this$0.animatorText(animTextView);
        groupNormal.setVisibility(4);
        ViewKt.visible(group);
        CommandHandle.getInstance().executeReqCmd(StartHeartRateReq.getSimpleReq((byte) 2), new ICommandResponse<StartHeartRateRsp>() { // from class: com.qcwireless.smart.ui.home.healthy.adapter.MultipleItemQuickAdapter$updateBloodPressure$1$1
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public void onDataResponse(@NotNull StartHeartRateRsp resultEntity) {
                Intrinsics.checkNotNullParameter(resultEntity, "resultEntity");
                XLog.i(resultEntity);
                if (resultEntity.getErrCode() == 0 && resultEntity.getType() == 2) {
                    if (resultEntity.getSbp() > 0) {
                        this.a.setBloodPressureSbp(resultEntity.getSbp());
                        this.a.setBloodPressureDbp(resultEntity.getDbp());
                        return;
                    }
                    return;
                }
                if (resultEntity.getErrCode() == 1) {
                    ThreadExtKt.ktxRunOnUi(this, new Function1<MultipleItemQuickAdapter$updateBloodPressure$1$1, Unit>() { // from class: com.qcwireless.smart.ui.home.healthy.adapter.MultipleItemQuickAdapter$updateBloodPressure$1$1$onDataResponse$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(MultipleItemQuickAdapter$updateBloodPressure$1$1 multipleItemQuickAdapter$updateBloodPressure$1$1) {
                            invoke2(multipleItemQuickAdapter$updateBloodPressure$1$1);
                            return Unit.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull MultipleItemQuickAdapter$updateBloodPressure$1$1 ktxRunOnUi) {
                            Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                            GlobalKt.showToast$default(GlobalKt.getString(R.string.qc_text_6666064), 0, 1, null);
                        }
                    });
                    this.a.bloodPressureStart = false;
                    this.a.handler.removeCallbacks(this.a.getBpRunnable());
                    animTextView.clearAnimation();
                    ViewKt.visible(groupNormal);
                    ViewKt.gone(group);
                }
                measure.setText(GlobalKt.getString(R.string.qc_text_6666560));
                if (resultEntity.getErrCode() == 0 || resultEntity.getErrCode() == 2) {
                    return;
                }
                this.a._clickType.postValue(new MeasureBean(6, false));
                measure.setText(GlobalKt.getString(R.string.qc_text_6666560));
                this.a.handler.removeCallbacks(this.a.getBpRunnable());
            }
        });
        this$0.handler.removeCallbacks(this$0.bpRunnable);
        this$0.handler.postDelayed(this$0.bpRunnable, 31000L);
    }

    private final void updateBloodSugar(BaseViewHolder holder, LastBloodSugarItem item) {
        TextView textView = (TextView) holder.getView(R.id.home_sugar_date);
        TextView textView2 = (TextView) holder.getView(R.id.home_sugar_value);
        QBloodSugarLineChartHomeView qBloodSugarLineChartHomeView = (QBloodSugarLineChartHomeView) holder.getView(R.id.home_sugar_view);
        TextView textView3 = (TextView) holder.getView(R.id.home_sugar_title);
        ConstraintLayout constraintLayout = (ConstraintLayout) holder.getView(R.id.sugar_show);
        ConstraintLayout constraintLayout2 = (ConstraintLayout) holder.getView(R.id.pressure_no_data_layout);
        TextView textView4 = (TextView) holder.getView(R.id.home_bo_range);
        textView(textView3);
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new C09101(item, constraintLayout, constraintLayout2, textView, textView2, qBloodSugarLineChartHomeView, textView4, null), 3, null);
    }

    private final void updateEcgView(BaseViewHolder holder, LastEcgItem item) {
        ConstraintLayout constraintLayout = (ConstraintLayout) holder.getView(R.id.ecg_layout_show);
        ConstraintLayout constraintLayout2 = (ConstraintLayout) holder.getView(R.id.ecg_no_data_layout);
        TextView textView = (TextView) holder.getView(R.id.home_heart_date);
        TextView textView2 = (TextView) holder.getView(R.id.home_ecg_value);
        TextView textView3 = (TextView) holder.getView(R.id.home_ecg_time);
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new C09111(item, constraintLayout2, constraintLayout, (ECGView) holder.getView(R.id.home_ecg_view), textView, textView3, textView2, this, null), 3, null);
    }

    @SuppressLint({"SetTextI18n"})
    private final void updateFriendsView(BaseViewHolder holder, LastFriendItem item) {
        TextView textView = (TextView) holder.getView(R.id.home_bo_date);
        ConstraintLayout constraintLayout = (ConstraintLayout) holder.getView(R.id.ecg_layout_show);
        ConstraintLayout constraintLayout2 = (ConstraintLayout) holder.getView(R.id.ecg_no_data_layout);
        TextView textView2 = (TextView) holder.getView(R.id.tv_ranking);
        TextView textView3 = (TextView) holder.getView(R.id.tv_step);
        TextView textView4 = (TextView) holder.getView(R.id.tv_top);
        if (!UserConfig.INSTANCE.getInstance().isLogin()) {
            ViewKt.gone(constraintLayout);
            ViewKt.visible(constraintLayout2);
        } else {
            Job job = this.friendJob;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            this.friendJob = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new C09121(item, constraintLayout, constraintLayout2, textView2, textView3, textView4, textView, null), 3, null);
        }
    }

    private final void updateHeartView(BaseViewHolder holder, LastHeartItem item) {
        TextView textView = (TextView) holder.getView(R.id.home_heart_date);
        QHomeHeartLineChartView qHomeHeartLineChartView = (QHomeHeartLineChartView) holder.getView(R.id.home_heart_view);
        TextView textView2 = (TextView) holder.getView(R.id.home_ecg_value);
        TextView textView3 = (TextView) holder.getView(R.id.home_ecg_title);
        ConstraintLayout constraintLayout = (ConstraintLayout) holder.getView(R.id.ecg_layout_show);
        ConstraintLayout constraintLayout2 = (ConstraintLayout) holder.getView(R.id.ecg_no_data_layout);
        TextView textView4 = (TextView) holder.getView(R.id.home_heart_range);
        textView(textView3);
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new C09131(item, textView, textView2, qHomeHeartLineChartView, constraintLayout2, constraintLayout, textView4, null), 3, null);
    }

    private final void updateHrvView(BaseViewHolder holder, LastHrvItem item) {
        TextView textView = (TextView) holder.getView(R.id.home_heart_date);
        QHrvChartHomeView qHrvChartHomeView = (QHrvChartHomeView) holder.getView(R.id.home_heart_view);
        TextView textView2 = (TextView) holder.getView(R.id.home_ecg_value);
        TextView textView3 = (TextView) holder.getView(R.id.home_ecg_title);
        TextView textView4 = (TextView) holder.getView(R.id.home_heart_range);
        ConstraintLayout constraintLayout = (ConstraintLayout) holder.getView(R.id.ecg_layout_show);
        ConstraintLayout constraintLayout2 = (ConstraintLayout) holder.getView(R.id.ecg_no_data_layout);
        textView(textView3);
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new C09141(item, textView, textView2, textView4, qHrvChartHomeView, constraintLayout2, constraintLayout, null), 3, null);
    }

    private final void updateLastActivityView(BaseViewHolder holder, LastActivityItem item) {
        ConstraintLayout constraintLayout = (ConstraintLayout) holder.getView(R.id.today_step_layout);
        ConstraintLayout constraintLayout2 = (ConstraintLayout) holder.getView(R.id.activity_no_data_layout);
        TextView textView = (TextView) holder.getView(R.id.tv_today_steps);
        TextView textView2 = (TextView) holder.getView(R.id.tv_distance);
        TextView textView3 = (TextView) holder.getView(R.id.tv_distance_unit);
        RingCircleProgressView ringCircleProgressView = (RingCircleProgressView) holder.getView(R.id.qc_step_chart);
        TextView textView4 = (TextView) holder.getView(R.id.tv_calorie);
        TextView textView5 = (TextView) holder.getView(R.id.home_step_date);
        TextView textView6 = (TextView) holder.getView(R.id.tv_activity_score);
        TextView textView7 = (TextView) holder.getView(R.id.tv_activity_comment);
        UserConfig.Companion companion = UserConfig.INSTANCE;
        if (companion.getInstance().getDeviceAddressNoClear().length() > 0) {
            ViewKt.visible(constraintLayout);
            ViewKt.gone(constraintLayout2);
        } else {
            ViewKt.gone(constraintLayout);
            ViewKt.visible(constraintLayout2);
        }
        if (companion.getInstance().getMetric()) {
            textView3.setText(GlobalKt.getString(R.string.qc_text_88));
        } else {
            textView3.setText(GlobalKt.getString(R.string.qc_text_358));
        }
        Job job = this.stepJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.stepJob = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new C09151(item, textView5, textView, textView2, textView3, textView4, constraintLayout, constraintLayout2, ringCircleProgressView, textView6, this, textView7, null), 3, null);
    }

    private final void updateLastActivityViewPayloads(BaseViewHolder holder, LastActivityItem item) {
        ConstraintLayout constraintLayout = (ConstraintLayout) holder.getView(R.id.today_step_layout);
        ConstraintLayout constraintLayout2 = (ConstraintLayout) holder.getView(R.id.activity_no_data_layout);
        TextView textView = (TextView) holder.getView(R.id.tv_today_steps);
        TextView textView2 = (TextView) holder.getView(R.id.tv_distance);
        TextView textView3 = (TextView) holder.getView(R.id.tv_distance_unit);
        TextView textView4 = (TextView) holder.getView(R.id.tv_calorie);
        UserConfig.Companion companion = UserConfig.INSTANCE;
        if (companion.getInstance().getDeviceAddressNoClear().length() > 0) {
            ViewKt.visible(constraintLayout);
            ViewKt.gone(constraintLayout2);
        } else {
            ViewKt.gone(constraintLayout);
            ViewKt.visible(constraintLayout2);
        }
        textView.setText(String.valueOf(item.getStep()));
        try {
            if (companion.getInstance().getMetric()) {
                textView2.setText(String.valueOf(new BigDecimal(String.valueOf((item.getDistance() * 1.0f) / 1000)).setScale(2, RoundingMode.HALF_UP)));
                textView3.setText(GlobalKt.getString(R.string.qc_text_88));
            } else {
                textView2.setText(String.valueOf(new BigDecimal(String.valueOf(MetricUtilsKt.kmToIn((item.getDistance() * 1.0f) / 1000))).setScale(2, RoundingMode.HALF_UP)));
                textView3.setText(GlobalKt.getString(R.string.qc_text_358));
            }
        } catch (Exception unused) {
        }
        textView4.setText(String.valueOf(item.getCalorie() / 1000));
    }

    private final void updateLoverSpaceView(BaseViewHolder holder, LastLoverSpaceItem item) {
        TextView textView = (TextView) holder.getView(R.id.home_bo_date);
        ConstraintLayout constraintLayout = (ConstraintLayout) holder.getView(R.id.ecg_layout_show);
        ConstraintLayout constraintLayout2 = (ConstraintLayout) holder.getView(R.id.ecg_no_data_layout);
        TextView textView2 = (TextView) holder.getView(R.id.tv_day);
        TextView textView3 = (TextView) holder.getView(R.id.tv_me);
        TextView textView4 = (TextView) holder.getView(R.id.tv_her);
        TextView textView5 = (TextView) holder.getView(R.id.tv_and);
        if (!UserConfig.INSTANCE.getInstance().isLogin()) {
            ViewKt.gone(constraintLayout);
            ViewKt.visible(constraintLayout2);
        } else {
            Job job = this.loverSpaceJob;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            this.loverSpaceJob = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new C09161(item, constraintLayout, constraintLayout2, textView5, this, textView2, textView3, textView4, textView, null), 3, null);
        }
    }

    private final void updateMenstruationView(BaseViewHolder holder, LastMenstruationItem item) {
        TextView textView = (TextView) holder.getView(R.id.home_bo_date);
        TextView textView2 = (TextView) holder.getView(R.id.home_bo_unit);
        QHomeMenstruationView qHomeMenstruationView = (QHomeMenstruationView) holder.getView(R.id.qms_view);
        ConstraintLayout constraintLayout = (ConstraintLayout) holder.getView(R.id.ecg_layout_show);
        ConstraintLayout constraintLayout2 = (ConstraintLayout) holder.getView(R.id.ecg_no_data_layout);
        if (UserConfig.INSTANCE.getInstance().getMenstruationSetting()) {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new C09171(item, qHomeMenstruationView, textView2, null), 3, null);
            ViewKt.visible(constraintLayout);
            ViewKt.gone(constraintLayout2);
            ViewKt.visible(qHomeMenstruationView);
        } else {
            textView2.setText("--");
            ViewKt.visible(constraintLayout2);
            ViewKt.gone(constraintLayout);
            ViewKt.gone(qHomeMenstruationView);
        }
        textView.setText(item.getDate());
    }

    @SuppressLint({"SetTextI18n"})
    private final void updateMuslimV2View(BaseViewHolder holder, LastMuslimV2Item item) {
        TextView textView = (TextView) holder.getView(R.id.home_heart_date);
        TextView textView2 = (TextView) holder.getView(R.id.tv_muslim);
        TextView textView3 = (TextView) holder.getView(R.id.tv_muslim_time);
        TextView textView4 = (TextView) holder.getView(R.id.tv_muslim_time_count);
        TextView textView5 = (TextView) holder.getView(R.id.home_muslim_value);
        TextView textView6 = (TextView) holder.getView(R.id.home_muslim_time);
        JobKt__JobKt.cancelChildren$default(this.muslimV2Scope.getCoroutineContext(), (CancellationException) null, 1, (Object) null);
        BuildersKt__Builders_commonKt.launch$default(this.muslimV2Scope, null, null, new C09181(textView3, textView2, textView, textView4, textView5, textView6, null), 3, null);
        UserConfig.Companion companion = UserConfig.INSTANCE;
        if (companion.getInstance().getIsInitMuslimCardSort()) {
            return;
        }
        companion.getInstance().setInitMuslimCardSort(true);
        companion.getInstance().save();
        EventBus.getDefault().post(new RefreshMuslimCardEvent());
    }

    @SuppressLint({"SetTextI18n"})
    private final void updateMuslimV2ViewPayloads(BaseViewHolder holder, LastMuslimV2Item item) {
        TextView textView = (TextView) holder.getView(R.id.tv_muslim_time_count);
        int i = this.currentMuslimTimeOffsetTime;
        if (i == -1) {
            return;
        }
        boolean z = i > 0;
        int iAbs = Math.abs(i);
        int i2 = iAbs / 3600;
        int i3 = iAbs - (i2 * 3600);
        int i4 = i3 / 60;
        int i5 = i3 - (i4 * 60);
        if (z) {
            NumberExt numberExt = NumberExt.a;
            textView.setText("-" + numberExt.toTwoDigits(i2) + ":" + numberExt.toTwoDigits(i4) + ":" + numberExt.toTwoDigits(i5));
            return;
        }
        NumberExt numberExt2 = NumberExt.a;
        textView.setText(Marker.ANY_NON_NULL_MARKER + numberExt2.toTwoDigits(i2) + ":" + numberExt2.toTwoDigits(i4) + ":" + numberExt2.toTwoDigits(i5));
    }

    private final void updateMuslimView(BaseViewHolder holder, LastMuslimItem item) {
        TextView textView = (TextView) holder.getView(R.id.home_heart_date);
        QMuslimHomeBarChart qMuslimHomeBarChart = (QMuslimHomeBarChart) holder.getView(R.id.home_muslim_view);
        TextView textView2 = (TextView) holder.getView(R.id.home_ecg_value);
        TextView textView3 = (TextView) holder.getView(R.id.home_ecg_time);
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new C09191(item, qMuslimHomeBarChart, textView, textView2, (ConstraintLayout) holder.getView(R.id.ecg_no_data_layout), (ConstraintLayout) holder.getView(R.id.ecg_layout_show), textView3, this, null), 3, null);
    }

    private final void updateOneKeyView(BaseViewHolder holder, LastOneKeyItem item) {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new C09201(item, (TextView) holder.getView(R.id.home_one_key_date), (TextView) holder.getView(R.id.home_one_key_value), (ImageView) holder.getView(R.id.home_one_key_view), (ImageView) holder.getView(R.id.image_no_data), null), 3, null);
    }

    private final void updatePressureView(BaseViewHolder holder, LastPressureItem item) {
        final TextView textView = (TextView) holder.getView(R.id.home_text_measure);
        LinearLayout linearLayout = (LinearLayout) holder.getView(R.id.pressure_ll);
        final TextView textView2 = (TextView) holder.getView(R.id.home_pressure_value);
        TextView textView3 = (TextView) holder.getView(R.id.home_bo_date);
        TextView textView4 = (TextView) holder.getView(R.id.home_pressure_title);
        TextView textView5 = (TextView) holder.getView(R.id.tv_pressure_range_1);
        final Group group = (Group) holder.getView(R.id.heart_measuring_group);
        final TextView textView6 = (TextView) holder.getView(R.id.home_heart_value_measuring);
        ConstraintLayout constraintLayout = (ConstraintLayout) holder.getView(R.id.pressure_show);
        ConstraintLayout constraintLayout2 = (ConstraintLayout) holder.getView(R.id.pressure_no_data_layout);
        RingCircleProgressView ringCircleProgressView = (RingCircleProgressView) holder.getView(R.id.qc_step_chart);
        TextView textView7 = (TextView) holder.getView(R.id.tv_pressure_value);
        TextView textView8 = (TextView) holder.getView(R.id.tv_pressure_range_value);
        TextView textView9 = (TextView) holder.getView(R.id.tv_activity_comment);
        textView(textView4);
        textView(textView5);
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new C09211(item, textView3, textView2, constraintLayout2, constraintLayout, ringCircleProgressView, textView9, textView8, textView7, null), 3, null);
        linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.o6.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MultipleItemQuickAdapter.updatePressureView$lambda$6(this.a, textView, group, textView6, textView2, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updatePressureView$lambda$6(final MultipleItemQuickAdapter this$0, final TextView measure, final Group group, final TextView animTextView, final TextView value, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(measure, "$measure");
        Intrinsics.checkNotNullParameter(group, "$group");
        Intrinsics.checkNotNullParameter(animTextView, "$animTextView");
        Intrinsics.checkNotNullParameter(value, "$value");
        if (!BleOperateManager.getInstance().isConnected()) {
            GlobalKt.showToast$default(GlobalKt.getString(R.string.qc_text_75), 0, 1, null);
            return;
        }
        if (this$0.bloodOxygenStart || this$0.heartStart || this$0.sugarStart || this$0.bloodPressureStart) {
            GlobalKt.showToast$default(GlobalKt.getString(R.string.qc_text_7666009), 0, 1, null);
            return;
        }
        this$0._clickType.postValue(new MeasureBean(5, this$0.pressureStart));
        if (this$0.pressureStart) {
            this$0.pressureStart = false;
            measure.setText(GlobalKt.getString(R.string.qc_text_6666560));
            ViewKt.gone(group);
            animTextView.clearAnimation();
            ViewKt.visible(value);
            CommandHandle.getInstance().executeReqCmd(StopHeartRateReq.stopPressure((byte) 0), null);
            this$0.handler.removeCallbacks(this$0.pressureRunnable);
            return;
        }
        this$0.pressureStart = true;
        measure.setText(GlobalKt.getString(R.string.qc_text_6666065));
        ViewKt.visible(group);
        this$0.animatorText(animTextView);
        value.setVisibility(4);
        CommandHandle.getInstance().executeReqCmd(StartHeartRateReq.getSimpleReq((byte) 8), new ICommandResponse<StartHeartRateRsp>() { // from class: com.qcwireless.smart.ui.home.healthy.adapter.MultipleItemQuickAdapter$updatePressureView$2$1
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public void onDataResponse(@NotNull StartHeartRateRsp resultEntity) {
                Intrinsics.checkNotNullParameter(resultEntity, "resultEntity");
                XLog.i(resultEntity);
                if (resultEntity.getErrCode() == 0 && resultEntity.getType() == 8) {
                    if (resultEntity.getValue() <= 0 || !this.a.pressureStart) {
                        return;
                    }
                    this.a.setPressureValue(resultEntity.getValue() > 50 ? new Random().nextInt(20) + 30 : resultEntity.getValue());
                    XLog.i(Integer.valueOf(this.a.getPressureValue()));
                    return;
                }
                if (resultEntity.getErrCode() == 1) {
                    ThreadExtKt.ktxRunOnUi(this, new Function1<MultipleItemQuickAdapter$updatePressureView$2$1, Unit>() { // from class: com.qcwireless.smart.ui.home.healthy.adapter.MultipleItemQuickAdapter$updatePressureView$2$1$onDataResponse$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(MultipleItemQuickAdapter$updatePressureView$2$1 multipleItemQuickAdapter$updatePressureView$2$1) {
                            invoke2(multipleItemQuickAdapter$updatePressureView$2$1);
                            return Unit.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull MultipleItemQuickAdapter$updatePressureView$2$1 ktxRunOnUi) {
                            Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                            GlobalKt.showToast$default(GlobalKt.getString(R.string.qc_text_6666064), 0, 1, null);
                        }
                    });
                    this.a.handler.removeCallbacks(this.a.getPressureRunnable());
                    this.a.pressureStart = false;
                }
                ViewKt.gone(group);
                animTextView.clearAnimation();
                ViewKt.visible(value);
                measure.setText(GlobalKt.getString(R.string.qc_text_6666560));
                if (resultEntity.getErrCode() == 0 || resultEntity.getErrCode() == 2) {
                    return;
                }
                this.a._clickType.postValue(new MeasureBean(5, false));
                measure.setText(GlobalKt.getString(R.string.qc_text_6666560));
                this.a.handler.removeCallbacks(this.a.getPressureRunnable());
            }
        });
        this$0.handler.removeCallbacks(this$0.pressureRunnable);
        this$0.handler.postDelayed(this$0.pressureRunnable, 31000L);
    }

    @SuppressLint({"SetTextI18n"})
    private final void updateQiblaDirectionView(BaseViewHolder holder, LastQiblaDirectionItem item) {
        TextView textView = (TextView) holder.getView(R.id.home_heart_date);
        TextView textView2 = (TextView) holder.getView(R.id.tv_phone_angle);
        TextView textView3 = (TextView) holder.getView(R.id.tv_qibla_angle);
        ImageView imageView = (ImageView) holder.getView(R.id.iv_arrow_out);
        ImageView imageView2 = (ImageView) holder.getView(R.id.iv_qibla_arrow);
        textView.setText(new DateUtil().getY_M_D());
        UserConfig.Companion companion = UserConfig.INSTANCE;
        textView2.setText(((int) companion.getInstance().getLastPhoneAngle()) + "°");
        textView3.setText(MuslimUtilKt.formatToTwoDecimalPlaces(companion.getInstance().getLastQiblaAngle()) + "°");
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        layoutParams2.r = companion.getInstance().getLastQiblaAngle();
        imageView.setLayoutParams(layoutParams2);
        imageView.setRotation(companion.getInstance().getLastQiblaAngle());
        imageView2.setRotation(companion.getInstance().getLastQiblaAngle());
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0070  */
    @android.annotation.SuppressLint({"SetTextI18n"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void updateQiblaDirectionViewPayload(com.chad.library.adapter.base.viewholder.BaseViewHolder r7, com.qcwireless.smart.ui.home.healthy.bean.LastQiblaDirectionItem r8) {
        /*
            r6 = this;
            int r0 = com.qcwireless.smart.R.id.tv_phone_angle
            android.view.View r0 = r7.getView(r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            int r1 = com.qcwireless.smart.R.id.tv_qibla_angle
            android.view.View r1 = r7.getView(r1)
            android.widget.TextView r1 = (android.widget.TextView) r1
            int r2 = com.qcwireless.smart.R.id.iv_arrow_out
            android.view.View r2 = r7.getView(r2)
            android.widget.ImageView r2 = (android.widget.ImageView) r2
            int r3 = com.qcwireless.smart.R.id.iv_qibla_arrow
            android.view.View r7 = r7.getView(r3)
            android.widget.ImageView r7 = (android.widget.ImageView) r7
            float r3 = r8.getNormalizedAzimuth()
            int r3 = (int) r3
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r3)
            java.lang.String r3 = "°"
            r4.append(r3)
            java.lang.String r4 = r4.toString()
            r0.setText(r4)
            float r0 = r8.getQiblaAngle()
            r4 = 0
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 != 0) goto L70
            com.qcwireless.smart.base.pref.UserConfig$Companion r0 = com.qcwireless.smart.base.pref.UserConfig.INSTANCE
            com.qcwireless.smart.base.pref.UserConfig r5 = r0.getInstance()
            float r5 = r5.getLastQiblaAngle()
            int r4 = (r5 > r4 ? 1 : (r5 == r4 ? 0 : -1))
            if (r4 != 0) goto L51
            goto L70
        L51:
            com.qcwireless.smart.base.pref.UserConfig r0 = r0.getInstance()
            float r0 = r0.getLastQiblaAngle()
            java.lang.String r0 = com.qcwireless.smart.ui.home.muslim.utils.MuslimUtilKt.formatToTwoDecimalPlaces(r0)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r0)
            r4.append(r3)
            java.lang.String r0 = r4.toString()
            r1.setText(r0)
            goto L8a
        L70:
            float r0 = r8.getQiblaAngle()
            java.lang.String r0 = com.qcwireless.smart.ui.home.muslim.utils.MuslimUtilKt.formatToTwoDecimalPlaces(r0)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r0)
            r4.append(r3)
            java.lang.String r0 = r4.toString()
            r1.setText(r0)
        L8a:
            android.view.ViewGroup$LayoutParams r0 = r2.getLayoutParams()
            java.lang.String r1 = "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
            androidx.constraintlayout.widget.ConstraintLayout$LayoutParams r0 = (androidx.constraintlayout.widget.ConstraintLayout.LayoutParams) r0
            float r1 = r8.getQiblaAngle()
            r0.r = r1
            r2.setLayoutParams(r0)
            float r0 = r8.getQiblaAngle()
            r2.setRotation(r0)
            float r8 = r8.getQiblaAngle()
            r7.setRotation(r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.home.healthy.adapter.MultipleItemQuickAdapter.updateQiblaDirectionViewPayload(com.chad.library.adapter.base.viewholder.BaseViewHolder, com.qcwireless.smart.ui.home.healthy.bean.LastQiblaDirectionItem):void");
    }

    private final void updateRescueView(BaseViewHolder holder, RescueItem item) {
        ((TextView) holder.getView(R.id.home_heart_date)).setText(item.getDate().getY_M_D());
    }

    private final void updateSleepView(BaseViewHolder holder, LastSleepItem item) {
        TextView textView = (TextView) holder.getView(R.id.home_sleep_date);
        QSleepHomeNewBarView qSleepHomeNewBarView = (QSleepHomeNewBarView) holder.getView(R.id.home_sleep_view);
        TextView textView2 = (TextView) holder.getView(R.id.home_sleep_value);
        TextView textView3 = (TextView) holder.getView(R.id.home_sleep_value_min);
        ConstraintLayout constraintLayout = (ConstraintLayout) holder.getView(R.id.sleep_no_data_layout);
        ConstraintLayout constraintLayout2 = (ConstraintLayout) holder.getView(R.id.sleep_data_layout);
        TextView textView4 = (TextView) holder.getView(R.id.home_sleep_title);
        RingCircleProgressView ringCircleProgressView = (RingCircleProgressView) holder.getView(R.id.qc_step_chart);
        TextView textView5 = (TextView) holder.getView(R.id.tv_activity_score);
        TextView textView6 = (TextView) holder.getView(R.id.tv_activity_comment);
        textView(textView4);
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new C09221(item, textView, textView2, textView3, textView5, constraintLayout2, textView6, ringCircleProgressView, qSleepHomeNewBarView, constraintLayout, null), 3, null);
    }

    private final void updateSportView(BaseViewHolder holder, LastSportItem item) {
        TextView textView = (TextView) holder.getView(R.id.home_sport_date);
        TextView textView2 = (TextView) holder.getView(R.id.home_sport_title);
        TextView textView3 = (TextView) holder.getView(R.id.tv_5);
        TextView textView4 = (TextView) holder.getView(R.id.tv_6);
        TextView textView5 = (TextView) holder.getView(R.id.tv_sport_name);
        TextView textView6 = (TextView) holder.getView(R.id.home_sport_value);
        Group group = (Group) holder.getView(R.id.group_1);
        TextView textView7 = (TextView) holder.getView(R.id.btn_sport_go);
        TextView textView8 = (TextView) holder.getView(R.id.tv_6_unit);
        ConstraintLayout constraintLayout = (ConstraintLayout) holder.getView(R.id.sport_show);
        ConstraintLayout constraintLayout2 = (ConstraintLayout) holder.getView(R.id.sport_no_data_layout);
        RingCircleProgressView ringCircleProgressView = (RingCircleProgressView) holder.getView(R.id.qc_step_chart);
        textView(textView5);
        textView(textView2);
        textView(textView8);
        textView7.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.o6.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MultipleItemQuickAdapter.updateSportView$lambda$3(this.a, view);
            }
        });
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new C09232(item, textView, constraintLayout2, constraintLayout, textView5, this, textView6, textView3, textView4, (PGHeartSportDetailLineChartView) holder.getView(R.id.home_sport_view), ringCircleProgressView, group, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateSportView$lambda$3(MultipleItemQuickAdapter this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0._clickType.setValue(new MeasureBean(8, false));
    }

    private final void updateTemperature(BaseViewHolder holder, LastBodyTemperatureItem item) {
        TextView textView = (TextView) holder.getView(R.id.home_body_temp_date);
        TextView textView2 = (TextView) holder.getView(R.id.home_ecg_title);
        TextView textView3 = (TextView) holder.getView(R.id.home_step_title_no_data);
        TextView textView4 = (TextView) holder.getView(R.id.home_body_temp_value);
        TextView textView5 = (TextView) holder.getView(R.id.home_temp_range);
        QTemperatureLineHomeChartView qTemperatureLineHomeChartView = (QTemperatureLineHomeChartView) holder.getView(R.id.home_temperature_view);
        TextView textView6 = (TextView) holder.getView(R.id.tv_skin_temperature);
        ConstraintLayout constraintLayout = (ConstraintLayout) holder.getView(R.id.temp_no_data_layout);
        ConstraintLayout constraintLayout2 = (ConstraintLayout) holder.getView(R.id.temp_show);
        TextView textView7 = (TextView) holder.getView(R.id.home_step_distance_unit);
        if (UserConfig.INSTANCE.getInstance().getSupportSkinTemperature()) {
            textView2.setText(GlobalKt.getString(R.string.ring_text_temp_6));
            textView3.setText(GlobalKt.getString(R.string.ring_text_temp_6));
            textView6.setText(GlobalKt.getString(R.string.ring_text_temp_9));
        } else {
            textView2.setText(GlobalKt.getString(R.string.qc_text_93));
            textView3.setText(GlobalKt.getString(R.string.qc_text_93));
            textView6.setText(GlobalKt.getString(R.string.ring_text_mine_165));
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new C09241(item, qTemperatureLineHomeChartView, textView, constraintLayout, constraintLayout2, textView7, textView4, textView5, null), 3, null);
    }

    @NotNull
    public final String formatText(int minute) {
        String string;
        String string2;
        String string3;
        int i = minute / 60;
        int i2 = minute % 60;
        if (i == 0) {
            if (i2 < 10) {
                string3 = "0" + i2;
            } else {
                StringBuilder sb = new StringBuilder();
                sb.append(i2);
                string3 = sb.toString();
            }
            StringCompanionObject stringCompanionObject = StringCompanionObject.a;
            String str = String.format(GlobalKt.getString(R.string.qc_text_8053), Arrays.copyOf(new Object[]{string3}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        if (i < 10) {
            string = "0" + i;
        } else {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(i);
            string = sb2.toString();
        }
        if (i2 < 10) {
            string2 = "0" + i2;
        } else {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(i2);
            string2 = sb3.toString();
        }
        StringCompanionObject stringCompanionObject2 = StringCompanionObject.a;
        String str2 = String.format(GlobalKt.getString(R.string.qc_text_8052), Arrays.copyOf(new Object[]{string, string2}, 2));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return str2;
    }

    public final int getBloodOxygenValue() {
        return this.bloodOxygenValue;
    }

    public final int getBloodPressureDbp() {
        return this.bloodPressureDbp;
    }

    public final int getBloodPressureSbp() {
        return this.bloodPressureSbp;
    }

    @NotNull
    public final Runnable getBloodRunnable() {
        return this.bloodRunnable;
    }

    @NotNull
    public final Runnable getBpRunnable() {
        return this.bpRunnable;
    }

    @NotNull
    public final LiveData<MeasureBean> getClickType() {
        return this._clickType;
    }

    public final int getCurrentMuslimTimeOffsetTime() {
        return this.currentMuslimTimeOffsetTime;
    }

    @NotNull
    public final String getEcgTypeStr(int ecgType) {
        return ecgType != 1 ? ecgType != 2 ? ecgType != 3 ? ecgType != 4 ? GlobalKt.getString(R.string.ecg_text_5) : GlobalKt.getString(R.string.ecg_text_4) : GlobalKt.getString(R.string.ecg_text_3) : GlobalKt.getString(R.string.ecg_text_2) : GlobalKt.getString(R.string.ecg_text_1);
    }

    @NotNull
    public final Runnable getHeartRunnable() {
        return this.heartRunnable;
    }

    public final int getHeartValue() {
        return this.heartValue;
    }

    @NotNull
    public final Runnable getPressureRunnable() {
        return this.pressureRunnable;
    }

    public final int getPressureValue() {
        return this.pressureValue;
    }

    @NotNull
    public final Runnable getSugarRunnable() {
        return this.sugarRunnable;
    }

    public final void removeMeasure() {
    }

    public final void setBloodOxygenValue(int i) {
        this.bloodOxygenValue = i;
    }

    public final void setBloodPressureDbp(int i) {
        this.bloodPressureDbp = i;
    }

    public final void setBloodPressureSbp(int i) {
        this.bloodPressureSbp = i;
    }

    public final void setCurrentMuslimTimeOffsetTime(int i) {
        this.currentMuslimTimeOffsetTime = i;
    }

    public final void setHeartValue(int i) {
        this.heartValue = i;
    }

    public final void setPressureValue(int i) {
        this.pressureValue = i;
    }

    public final void updateMuslimCount(int number, boolean refresh) {
        try {
            this.muslimUpdate = refresh;
            this.muslimCount = number;
            BaseViewHolder baseViewHolder = this.muslimViewHolder;
            BaseViewHolder baseViewHolder2 = null;
            if (baseViewHolder == null) {
                Intrinsics.throwUninitializedPropertyAccessException("muslimViewHolder");
                baseViewHolder = null;
            }
            TextView textView = (TextView) baseViewHolder.getView(R.id.home_ecg_value);
            BaseViewHolder baseViewHolder3 = this.muslimViewHolder;
            if (baseViewHolder3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("muslimViewHolder");
                baseViewHolder3 = null;
            }
            ConstraintLayout constraintLayout = (ConstraintLayout) baseViewHolder3.getView(R.id.ecg_layout_show);
            BaseViewHolder baseViewHolder4 = this.muslimViewHolder;
            if (baseViewHolder4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("muslimViewHolder");
                baseViewHolder4 = null;
            }
            ConstraintLayout constraintLayout2 = (ConstraintLayout) baseViewHolder4.getView(R.id.ecg_no_data_layout);
            BaseViewHolder baseViewHolder5 = this.muslimViewHolder;
            if (baseViewHolder5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("muslimViewHolder");
            } else {
                baseViewHolder2 = baseViewHolder5;
            }
            ((TextView) baseViewHolder2.getView(R.id.home_heart_date)).setText(new DateUtil().getY_M_D());
            ViewKt.visible(constraintLayout);
            ViewKt.gone(constraintLayout2);
            textView.setText(String.valueOf(number));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public /* bridge */ /* synthetic */ void convert(BaseViewHolder baseViewHolder, Object obj, List list) {
        convert(baseViewHolder, (MultiItemEntity) obj, (List<? extends Object>) list);
    }

    public void convert(@NotNull BaseViewHolder holder, @NotNull MultiItemEntity item, @NotNull List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.convert(holder, item, payloads);
        if (payloads.contains("muslimV2Time")) {
            if (item instanceof LastMuslimV2Item) {
                updateMuslimV2ViewPayloads(holder, (LastMuslimV2Item) item);
            }
        } else if (payloads.contains("todaySteps")) {
            if (item instanceof LastActivityItem) {
                updateLastActivityViewPayloads(holder, (LastActivityItem) item);
            }
        } else if (payloads.contains("muslimAngle") && (item instanceof LastQiblaDirectionItem)) {
            updateQiblaDirectionViewPayload(holder, (LastQiblaDirectionItem) item);
        }
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void convert(@NotNull BaseViewHolder holder, @NotNull MultiItemEntity item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        switch (item.getItemType()) {
            case -1:
                updateLastActivityView(holder, (LastActivityItem) item);
                break;
            case 1:
                updateSleepView(holder, (LastSleepItem) item);
                break;
            case 2:
                this.hearViewHolder = holder;
                updateHeartView(holder, (LastHeartItem) item);
                break;
            case 3:
                updateHrvView(holder, (LastHrvItem) item);
                break;
            case 4:
                this.bloodOxygenHolder = holder;
                updateBloodOxygen(holder, (LastBloodOxygenItem) item);
                break;
            case 5:
                this.pressureHolder = holder;
                updatePressureView(holder, (LastPressureItem) item);
                break;
            case 6:
                this.bloodPressureHolder = holder;
                updateBloodPressure(holder, (LastBloodPressureItem) item);
                break;
            case 8:
                updateSportView(holder, (LastSportItem) item);
                break;
            case 11:
                updateMenstruationView(holder, (LastMenstruationItem) item);
                break;
            case 12:
                this.sugarHolder = holder;
                updateBloodSugar(holder, (LastBloodSugarItem) item);
                break;
            case 13:
                updateTemperature(holder, (LastBodyTemperatureItem) item);
                break;
            case 14:
                this.muslimViewHolder = holder;
                updateMuslimView(holder, (LastMuslimItem) item);
                break;
            case 15:
                updateEcgView(holder, (LastEcgItem) item);
                break;
            case 16:
                updateRescueView(holder, (RescueItem) item);
                break;
            case 17:
                updateLoverSpaceView(holder, (LastLoverSpaceItem) item);
                break;
            case 18:
                updateQiblaDirectionView(holder, (LastQiblaDirectionItem) item);
                break;
            case 19:
                updateFriendsView(holder, (LastFriendItem) item);
                break;
            case 20:
                updateMuslimV2View(holder, (LastMuslimV2Item) item);
                break;
        }
    }
}
