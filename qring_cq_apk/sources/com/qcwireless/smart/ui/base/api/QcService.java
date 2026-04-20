package com.qcwireless.smart.ui.base.api;

import com.google.android.gms.common.Scopes;
import com.google.firebase.messaging.Constants;
import com.qcwireless.smart.QCApplication;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.ui.base.bean.request.app.AiChatBean;
import com.qcwireless.smart.ui.base.bean.request.app.AppVersionRequest;
import com.qcwireless.smart.ui.base.bean.request.app.ShowHtmlPageRequest;
import com.qcwireless.smart.ui.base.bean.request.collection.CollectionRequest;
import com.qcwireless.smart.ui.base.bean.request.device.DeviceFeaturesListRequest;
import com.qcwireless.smart.ui.base.bean.request.device.DeviceMissingFileRequest;
import com.qcwireless.smart.ui.base.bean.request.device.LastOtaRequest;
import com.qcwireless.smart.ui.base.bean.request.healthy.BloodOxygenRequest;
import com.qcwireless.smart.ui.base.bean.request.healthy.BloodPressureRequest;
import com.qcwireless.smart.ui.base.bean.request.healthy.BpDownRequest;
import com.qcwireless.smart.ui.base.bean.request.healthy.CommitSleepNewProtocolParam;
import com.qcwireless.smart.ui.base.bean.request.healthy.HealthyDataDownRequest;
import com.qcwireless.smart.ui.base.bean.request.healthy.HeartRateIntervalRequest;
import com.qcwireless.smart.ui.base.bean.request.healthy.SleepDetailRequest;
import com.qcwireless.smart.ui.base.bean.request.healthy.Spo2DownRequest;
import com.qcwireless.smart.ui.base.bean.request.healthy.SportDetailRequest;
import com.qcwireless.smart.ui.base.bean.request.healthy.StepDetailRequest;
import com.qcwireless.smart.ui.base.bean.request.healthy.TemperatureDownloadRequest;
import com.qcwireless.smart.ui.base.bean.request.healthy.TemperatureRequest;
import com.qcwireless.smart.ui.base.bean.request.user.FindPwdRequest;
import com.qcwireless.smart.ui.base.bean.request.user.GoalSettingRequest;
import com.qcwireless.smart.ui.base.bean.request.user.LoginRequest;
import com.qcwireless.smart.ui.base.bean.request.user.ResetPwdRequest;
import com.qcwireless.smart.ui.base.bean.request.user.UserProfileRequest;
import com.qcwireless.smart.ui.base.bean.request.weather.WeatherRequest;
import com.qcwireless.smart.ui.base.bean.response.cs.SupportCsResp;
import com.qcwireless.smart.ui.base.bean.response.cs.WsChatMessage;
import com.qcwireless.smart.ui.base.bean.response.device.AndroidMessagePush;
import com.qcwireless.smart.ui.base.bean.response.device.CustomDialResp;
import com.qcwireless.smart.ui.base.bean.response.device.DeviceMissFileResp;
import com.qcwireless.smart.ui.base.bean.response.device.DevicePictureResp;
import com.qcwireless.smart.ui.base.bean.response.device.FirmwareOtaResp;
import com.qcwireless.smart.ui.base.bean.response.healthy.BpDownResp;
import com.qcwireless.smart.ui.base.bean.response.healthy.HeartRateResp;
import com.qcwireless.smart.ui.base.bean.response.healthy.ShowPageResp;
import com.qcwireless.smart.ui.base.bean.response.healthy.SleepDetailNewProtocolResp;
import com.qcwireless.smart.ui.base.bean.response.healthy.SleepDetailResp;
import com.qcwireless.smart.ui.base.bean.response.healthy.Spo2DownResp;
import com.qcwireless.smart.ui.base.bean.response.healthy.SportDetailResp;
import com.qcwireless.smart.ui.base.bean.response.healthy.StepDetailResp;
import com.qcwireless.smart.ui.base.bean.response.healthy.TemperatureDownResp;
import com.qcwireless.smart.ui.base.bean.response.mine.UserLoginResp;
import com.qcwireless.smart.ui.base.bean.response.mine.UserProfileResp;
import com.qcwireless.smart.ui.base.bean.response.mine.feedback.FeedbackResp;
import com.qcwireless.smart.ui.base.bean.response.watchface.GenerateOrderNumberResp;
import com.qcwireless.smart.ui.base.bean.response.watchface.WatchFaceIndex;
import com.qcwireless.smart.ui.base.bean.response.watchface.WatchFaceOrderGenerateParams;
import com.qcwireless.smart.ui.base.bean.response.watchface.WatchFaceOrderParams;
import com.qcwireless.smart.ui.base.bean.response.watchface.WatchFaceOrderResp;
import com.qcwireless.smart.ui.base.bean.response.watchface.WatchFaceRanking;
import com.qcwireless.smart.ui.base.bean.response.watchface.WatchFaceResp;
import com.qcwireless.smart.ui.base.bean.response.weather.WeatherResp;
import com.qcwireless.smart.ui.friends.model.FriendStepModel;
import com.qcwireless.smart.ui.friends.model.FriendUserModel;
import com.qcwireless.smart.ui.friends.model.InviteUserModel;
import com.qcwireless.smart.ui.friends.model.LoverSpaceModel;
import com.qcwireless.smart.ui.friends.model.MemorialModel;
import com.qcwireless.smart.ui.friends.model.UploadDataReq;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import okhttp3.MultipartBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Multipart;
import retrofit2.http.POST;
import retrofit2.http.Part;
import retrofit2.http.Path;
import retrofit2.http.Query;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000è\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\bf\u0018\u00002\u00020\u0001:\u0002õ\u0001J#\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00042\b\b\u0001\u0010\b\u001a\u00020\u0007H§@ø\u0001\u0000¢\u0006\u0004\b\b\u0010\nJ#\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\u00042\b\b\u0001\u0010\b\u001a\u00020\u0007H§@ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\nJ\u001d\u0010\u000f\u001a\u00020\u000e2\b\b\u0001\u0010\r\u001a\u00020\fH§@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0012\u001a\u00020\u000e2\b\b\u0001\u0010\u0012\u001a\u00020\u0011H§@ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0015\u001a\u00020\u000e2\b\b\u0001\u0010\u0014\u001a\u00020\u0002H§@ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0006J\u001d\u0010\u0018\u001a\u00020\u000e2\b\b\u0001\u0010\u0017\u001a\u00020\u0016H§@ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001c\u001a\u00020\u000e2\b\b\u0001\u0010\u001b\u001a\u00020\u001aH§@ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ#\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00160\u00042\b\b\u0001\u0010\u0014\u001a\u00020\u001eH§@ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010#\u001a\u00020\u000e2\b\b\u0001\u0010\"\u001a\u00020!H§@ø\u0001\u0000¢\u0006\u0004\b#\u0010$J-\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\b\b\u0001\u0010\u0014\u001a\u00020\u001e2\b\b\u0001\u0010&\u001a\u00020%H§@ø\u0001\u0000¢\u0006\u0004\b'\u0010(J#\u0010*\u001a\b\u0012\u0004\u0012\u00020)0\u00042\b\b\u0001\u0010\u0014\u001a\u00020\u001eH§@ø\u0001\u0000¢\u0006\u0004\b*\u0010 J)\u0010.\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0,0\u00042\b\b\u0001\u0010+\u001a\u00020\u0002H§@ø\u0001\u0000¢\u0006\u0004\b.\u0010\u0006J#\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\b\b\u0001\u0010+\u001a\u00020\u0002H§@ø\u0001\u0000¢\u0006\u0004\b/\u0010\u0006J#\u00101\u001a\b\u0012\u0004\u0012\u0002000\u00042\b\b\u0001\u0010+\u001a\u00020\u0002H§@ø\u0001\u0000¢\u0006\u0004\b1\u0010\u0006J#\u00102\u001a\b\u0012\u0004\u0012\u0002000\u00042\b\b\u0001\u0010+\u001a\u00020\u0002H§@ø\u0001\u0000¢\u0006\u0004\b2\u0010\u0006J#\u00104\u001a\b\u0012\u0004\u0012\u0002030\u00042\b\b\u0001\u0010+\u001a\u00020\u0002H§@ø\u0001\u0000¢\u0006\u0004\b4\u0010\u0006J#\u00105\u001a\b\u0012\u0004\u0012\u0002030\u00042\b\b\u0001\u0010+\u001a\u00020\u0002H§@ø\u0001\u0000¢\u0006\u0004\b5\u0010\u0006J#\u00107\u001a\b\u0012\u0004\u0012\u0002060\u00042\b\b\u0001\u0010+\u001a\u00020\u0002H§@ø\u0001\u0000¢\u0006\u0004\b7\u0010\u0006J\u001f\u00109\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002080,0\u0004H§@ø\u0001\u0000¢\u0006\u0004\b9\u0010:J#\u0010>\u001a\b\u0012\u0004\u0012\u00020=0\u00042\b\b\u0001\u0010<\u001a\u00020;H§@ø\u0001\u0000¢\u0006\u0004\b>\u0010?J#\u0010@\u001a\b\u0012\u0004\u0012\u00020=0\u00042\b\b\u0001\u0010<\u001a\u00020;H§@ø\u0001\u0000¢\u0006\u0004\b@\u0010?J3\u0010F\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020D0Cj\b\u0012\u0004\u0012\u00020D`E0\u00042\b\b\u0001\u0010B\u001a\u00020AH§@ø\u0001\u0000¢\u0006\u0004\bF\u0010GJ\u001d\u0010J\u001a\u00020\u000e2\b\b\u0001\u0010I\u001a\u00020HH§@ø\u0001\u0000¢\u0006\u0004\bJ\u0010KJ\u001d\u0010N\u001a\u00020\u000e2\b\b\u0001\u0010M\u001a\u00020LH§@ø\u0001\u0000¢\u0006\u0004\bN\u0010OJ\u001d\u0010Q\u001a\u00020\u000e2\b\b\u0001\u0010M\u001a\u00020PH§@ø\u0001\u0000¢\u0006\u0004\bQ\u0010RJ\u001d\u0010U\u001a\u00020\u000e2\b\b\u0001\u0010T\u001a\u00020SH§@ø\u0001\u0000¢\u0006\u0004\bU\u0010VJ\u001d\u0010Y\u001a\u00020\u000e2\b\b\u0001\u0010X\u001a\u00020WH§@ø\u0001\u0000¢\u0006\u0004\bY\u0010ZJ\u001d\u0010]\u001a\u00020\u000e2\b\b\u0001\u0010\\\u001a\u00020[H§@ø\u0001\u0000¢\u0006\u0004\b]\u0010^J)\u0010b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020a0,0\u00042\b\b\u0001\u0010`\u001a\u00020_H§@ø\u0001\u0000¢\u0006\u0004\bb\u0010cJ\u001d\u0010f\u001a\u00020\u000e2\b\b\u0001\u0010e\u001a\u00020dH§@ø\u0001\u0000¢\u0006\u0004\bf\u0010gJ)\u0010j\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020i0,0\u00042\b\b\u0001\u0010`\u001a\u00020hH§@ø\u0001\u0000¢\u0006\u0004\bj\u0010kJ)\u0010n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020m0,0\u00042\b\b\u0001\u0010`\u001a\u00020lH§@ø\u0001\u0000¢\u0006\u0004\bn\u0010oJ\u001d\u0010r\u001a\u00020\u000e2\b\b\u0001\u0010q\u001a\u00020pH§@ø\u0001\u0000¢\u0006\u0004\br\u0010sJ)\u0010j\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020a0,0\u00042\b\b\u0001\u0010`\u001a\u00020_H§@ø\u0001\u0000¢\u0006\u0004\bj\u0010cJ)\u0010v\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020u0,0\u00042\b\b\u0001\u0010`\u001a\u00020tH§@ø\u0001\u0000¢\u0006\u0004\bv\u0010wJ)\u0010y\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020x0,0\u00042\b\b\u0001\u0010`\u001a\u00020tH§@ø\u0001\u0000¢\u0006\u0004\by\u0010wJ)\u0010{\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020z0,0\u00042\b\b\u0001\u0010`\u001a\u00020tH§@ø\u0001\u0000¢\u0006\u0004\b{\u0010wJ)\u0010}\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020|0,0\u00042\b\b\u0001\u0010`\u001a\u00020tH§@ø\u0001\u0000¢\u0006\u0004\b}\u0010wJ)\u0010\u007f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020~0,0\u00042\b\b\u0001\u0010`\u001a\u00020tH§@ø\u0001\u0000¢\u0006\u0004\b\u007f\u0010wJ/\u0010\u0083\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u0082\u00010,0\u00042\n\b\u0001\u0010\u0081\u0001\u001a\u00030\u0080\u0001H§@ø\u0001\u0000¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J-\u0010\u0087\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u0086\u00010,0\u00042\t\b\u0001\u0010\u0085\u0001\u001a\u00020\u0002H§@ø\u0001\u0000¢\u0006\u0005\b\u0087\u0001\u0010\u0006JS\u0010\u008d\u0001\u001a\u00020\u000e2\t\b\u0001\u0010\u0088\u0001\u001a\u0002062\t\b\u0001\u0010\u0089\u0001\u001a\u0002062\t\b\u0001\u0010\u008a\u0001\u001a\u00020\u00022\t\b\u0001\u0010\u008b\u0001\u001a\u00020\u00022\u000f\b\u0001\u0010\u008c\u0001\u001a\b\u0012\u0004\u0012\u00020%0,H§@ø\u0001\u0000¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001J\"\u0010\u0091\u0001\u001a\u00020\u000e2\n\b\u0001\u0010\u0090\u0001\u001a\u00030\u008f\u0001H§@ø\u0001\u0000¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J-\u0010\u0095\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u0094\u00010,0\u00042\t\b\u0001\u0010\u0093\u0001\u001a\u00020\u0002H§@ø\u0001\u0000¢\u0006\u0005\b\u0095\u0001\u0010\u0006J-\u0010\u0096\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u0094\u00010,0\u00042\t\b\u0001\u0010\u0093\u0001\u001a\u00020\u0002H§@ø\u0001\u0000¢\u0006\u0005\b\u0096\u0001\u0010\u0006J8\u0010\u0097\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0,0\u00042\t\b\u0001\u0010\u0093\u0001\u001a\u00020\u00022\t\b\u0001\u0010\u0088\u0001\u001a\u000206H§@ø\u0001\u0000¢\u0006\u0006\b\u0097\u0001\u0010\u0098\u0001J8\u0010\u0099\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0,0\u00042\t\b\u0001\u0010\u0093\u0001\u001a\u00020\u00022\t\b\u0001\u0010\u0088\u0001\u001a\u000206H§@ø\u0001\u0000¢\u0006\u0006\b\u0099\u0001\u0010\u0098\u0001J8\u0010\u009b\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u009a\u00010,0\u00042\t\b\u0001\u0010\u0093\u0001\u001a\u00020\u00022\b\b\u0001\u0010\u0014\u001a\u00020\u0002H§@ø\u0001\u0000¢\u0006\u0006\b\u009b\u0001\u0010\u009c\u0001J\"\u0010\u009e\u0001\u001a\u00020\u000e2\n\b\u0001\u0010\u0090\u0001\u001a\u00030\u009d\u0001H§@ø\u0001\u0000¢\u0006\u0006\b\u009e\u0001\u0010\u009f\u0001J)\u0010¢\u0001\u001a\t\u0012\u0005\u0012\u00030¡\u00010\u00042\n\b\u0001\u0010\u0090\u0001\u001a\u00030 \u0001H§@ø\u0001\u0000¢\u0006\u0006\b¢\u0001\u0010£\u0001J\"\u0010¥\u0001\u001a\u00020\u000e2\n\b\u0001\u0010\u0090\u0001\u001a\u00030¤\u0001H§@ø\u0001\u0000¢\u0006\u0006\b¥\u0001\u0010¦\u0001J2\u0010¨\u0001\u001a\b\u0012\u0004\u0012\u0002060\u00042\t\b\u0001\u0010\u0093\u0001\u001a\u00020\u00022\t\b\u0001\u0010§\u0001\u001a\u00020\u0002H§@ø\u0001\u0000¢\u0006\u0006\b¨\u0001\u0010\u009c\u0001J8\u0010ª\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0,0\u00042\t\b\u0001\u0010\u0093\u0001\u001a\u00020\u00022\t\b\u0001\u0010©\u0001\u001a\u00020\u0002H§@ø\u0001\u0000¢\u0006\u0006\bª\u0001\u0010\u009c\u0001J8\u0010«\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0,0\u00042\t\b\u0001\u0010\u0093\u0001\u001a\u00020\u00022\t\b\u0001\u0010©\u0001\u001a\u00020\u0002H§@ø\u0001\u0000¢\u0006\u0006\b«\u0001\u0010\u009c\u0001J&\u0010\u00ad\u0001\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\t\b\u0001\u0010¬\u0001\u001a\u00020\u0002H§@ø\u0001\u0000¢\u0006\u0005\b\u00ad\u0001\u0010\u0006J1\u0010¯\u0001\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\b\b\u0001\u0010\u0014\u001a\u00020\u001e2\t\b\u0001\u0010®\u0001\u001a\u00020\u0002H§@ø\u0001\u0000¢\u0006\u0006\b¯\u0001\u0010°\u0001J-\u0010²\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030±\u00010,0\u00042\t\b\u0001\u0010¯\u0001\u001a\u00020\u0002H§@ø\u0001\u0000¢\u0006\u0005\b²\u0001\u0010\u0006J&\u0010³\u0001\u001a\b\u0012\u0004\u0012\u0002060\u00042\t\b\u0001\u0010¯\u0001\u001a\u00020\u0002H§@ø\u0001\u0000¢\u0006\u0005\b³\u0001\u0010\u0006J \u0010´\u0001\u001a\u00020\u000e2\t\b\u0001\u0010¯\u0001\u001a\u00020\u0002H§@ø\u0001\u0000¢\u0006\u0005\b´\u0001\u0010\u0006J(\u0010·\u0001\u001a\b\u0012\u0004\u0012\u0002060\u00042\n\b\u0001\u0010¶\u0001\u001a\u00030µ\u0001H§@ø\u0001\u0000¢\u0006\u0006\b·\u0001\u0010¸\u0001J\"\u0010º\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030¹\u00010,0\u0004H§@ø\u0001\u0000¢\u0006\u0005\bº\u0001\u0010:J)\u0010¾\u0001\u001a\t\u0012\u0005\u0012\u00030½\u00010\u00042\n\b\u0001\u0010¼\u0001\u001a\u00030»\u0001H§@ø\u0001\u0000¢\u0006\u0006\b¾\u0001\u0010¿\u0001J9\u0010Â\u0001\u001a\t\u0012\u0005\u0012\u00030À\u00010\u00042\b\b\u0001\u0010\u0014\u001a\u00020\u00022\u0010\b\u0001\u0010Á\u0001\u001a\t\u0012\u0005\u0012\u00030À\u00010,H§@ø\u0001\u0000¢\u0006\u0006\bÂ\u0001\u0010Ã\u0001J=\u0010Ç\u0001\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\t\b\u0001\u0010Ä\u0001\u001a\u00020\u00022\t\b\u0001\u0010Å\u0001\u001a\u00020\u00022\t\b\u0001\u0010Æ\u0001\u001a\u00020\u0002H§@ø\u0001\u0000¢\u0006\u0006\bÇ\u0001\u0010È\u0001JS\u0010Í\u0001\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\t\b\u0001\u0010Ä\u0001\u001a\u00020\u00022\t\b\u0001\u0010É\u0001\u001a\u00020\u00022\t\b\u0003\u0010Ê\u0001\u001a\u0002062\t\b\u0003\u0010Ë\u0001\u001a\u00020\u00022\t\b\u0003\u0010Ì\u0001\u001a\u000206H§@ø\u0001\u0000¢\u0006\u0006\bÍ\u0001\u0010Î\u0001J3\u0010Ñ\u0001\u001a\t\u0012\u0005\u0012\u00030Ð\u00010\u00042\t\b\u0001\u0010Å\u0001\u001a\u00020\u00022\t\b\u0001\u0010Ï\u0001\u001a\u00020\u0002H§@ø\u0001\u0000¢\u0006\u0006\bÑ\u0001\u0010\u009c\u0001J=\u0010Ò\u0001\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\t\b\u0001\u0010Ä\u0001\u001a\u00020\u00022\t\b\u0001\u0010Å\u0001\u001a\u00020\u00022\t\b\u0001\u0010Æ\u0001\u001a\u00020\u0002H§@ø\u0001\u0000¢\u0006\u0006\bÒ\u0001\u0010È\u0001J2\u0010Ô\u0001\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\t\b\u0001\u0010Ä\u0001\u001a\u00020\u00022\t\b\u0001\u0010Ó\u0001\u001a\u00020\u0002H§@ø\u0001\u0000¢\u0006\u0006\bÔ\u0001\u0010\u009c\u0001J2\u0010Õ\u0001\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\t\b\u0001\u0010Ä\u0001\u001a\u00020\u00022\t\b\u0001\u0010Å\u0001\u001a\u00020\u0002H§@ø\u0001\u0000¢\u0006\u0006\bÕ\u0001\u0010\u009c\u0001J'\u0010×\u0001\u001a\t\u0012\u0005\u0012\u00030Ö\u00010\u00042\t\b\u0001\u0010Ä\u0001\u001a\u00020\u0002H§@ø\u0001\u0000¢\u0006\u0005\b×\u0001\u0010\u0006J&\u0010Ø\u0001\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\t\b\u0001\u0010Ó\u0001\u001a\u00020\u0002H§@ø\u0001\u0000¢\u0006\u0005\bØ\u0001\u0010\u0006J-\u0010Ú\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030Ù\u00010,0\u00042\t\b\u0001\u0010Ä\u0001\u001a\u00020\u0002H§@ø\u0001\u0000¢\u0006\u0005\bÚ\u0001\u0010\u0006J-\u0010Û\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030Ù\u00010,0\u00042\t\b\u0001\u0010Ä\u0001\u001a\u00020\u0002H§@ø\u0001\u0000¢\u0006\u0005\bÛ\u0001\u0010\u0006J-\u0010Ü\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030Ù\u00010,0\u00042\t\b\u0001\u0010Ä\u0001\u001a\u00020\u0002H§@ø\u0001\u0000¢\u0006\u0005\bÜ\u0001\u0010\u0006J-\u0010Ý\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030Ù\u00010,0\u00042\t\b\u0001\u0010Ä\u0001\u001a\u00020\u0002H§@ø\u0001\u0000¢\u0006\u0005\bÝ\u0001\u0010\u0006J<\u0010à\u0001\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\b\b\u0001\u0010\u0014\u001a\u00020\u00022\t\b\u0001\u0010Þ\u0001\u001a\u00020\u00022\t\b\u0001\u0010ß\u0001\u001a\u00020\u0002H§@ø\u0001\u0000¢\u0006\u0006\bà\u0001\u0010È\u0001J<\u0010á\u0001\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\b\b\u0001\u0010\u0014\u001a\u00020\u00022\t\b\u0001\u0010Þ\u0001\u001a\u00020\u00022\t\b\u0001\u0010ß\u0001\u001a\u00020\u0002H§@ø\u0001\u0000¢\u0006\u0006\bá\u0001\u0010È\u0001J2\u0010â\u0001\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\t\b\u0001\u0010Ä\u0001\u001a\u00020\u00022\t\b\u0001\u0010Ï\u0001\u001a\u00020\u0002H§@ø\u0001\u0000¢\u0006\u0006\bâ\u0001\u0010\u009c\u0001J2\u0010ã\u0001\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\t\b\u0001\u0010Ä\u0001\u001a\u00020\u00022\t\b\u0001\u0010Ï\u0001\u001a\u00020\u0002H§@ø\u0001\u0000¢\u0006\u0006\bã\u0001\u0010\u009c\u0001J(\u0010æ\u0001\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\n\b\u0001\u0010å\u0001\u001a\u00030ä\u0001H§@ø\u0001\u0000¢\u0006\u0006\bæ\u0001\u0010ç\u0001J(\u0010é\u0001\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\n\b\u0001\u0010å\u0001\u001a\u00030è\u0001H§@ø\u0001\u0000¢\u0006\u0006\bé\u0001\u0010ê\u0001J-\u0010ì\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030ë\u00010,0\u00042\t\b\u0001\u0010Ä\u0001\u001a\u00020\u0002H§@ø\u0001\u0000¢\u0006\u0005\bì\u0001\u0010\u0006J9\u0010í\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030ë\u00010,0\u00042\t\b\u0001\u0010Ä\u0001\u001a\u00020\u00022\t\b\u0001\u0010Þ\u0001\u001a\u00020\u0002H§@ø\u0001\u0000¢\u0006\u0006\bí\u0001\u0010\u009c\u0001J9\u0010î\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030ë\u00010,0\u00042\t\b\u0001\u0010Ä\u0001\u001a\u00020\u00022\t\b\u0001\u0010Þ\u0001\u001a\u00020\u0002H§@ø\u0001\u0000¢\u0006\u0006\bî\u0001\u0010\u009c\u0001J&\u0010ð\u0001\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\t\b\u0001\u0010ï\u0001\u001a\u00020\u0002H§@ø\u0001\u0000¢\u0006\u0005\bð\u0001\u0010\u0006J-\u0010ò\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030è\u00010,0\u00042\t\b\u0001\u0010ñ\u0001\u001a\u00020\u0002H§@ø\u0001\u0000¢\u0006\u0005\bò\u0001\u0010\u0006J,\u0010ó\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030ë\u00010,0\u00042\b\b\u0001\u0010\u0014\u001a\u00020\u0002H§@ø\u0001\u0000¢\u0006\u0005\bó\u0001\u0010\u0006J/\u0010ô\u0001\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\b\b\u0001\u0010\u0014\u001a\u00020\u001e2\b\b\u0001\u0010&\u001a\u00020%H§@ø\u0001\u0000¢\u0006\u0005\bô\u0001\u0010(\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006ö\u0001"}, d2 = {"Lcom/qcwireless/smart/ui/base/api/QcService;", "", "", "key", "Lcom/qcwireless/smart/ui/base/api/QcResponse;", "getToken", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/qcwireless/smart/ui/base/bean/request/user/LoginRequest;", "login", "Lcom/qcwireless/smart/ui/base/bean/response/mine/UserLoginResp;", "(Lcom/qcwireless/smart/ui/base/bean/request/user/LoginRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "register", "Lcom/qcwireless/smart/ui/base/bean/request/user/FindPwdRequest;", "findPwdRequest", "Lcom/qcwireless/smart/ui/base/api/QcNoDataResponse;", "getVerifyCode", "(Lcom/qcwireless/smart/ui/base/bean/request/user/FindPwdRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/qcwireless/smart/ui/base/bean/request/user/ResetPwdRequest;", "restPwd", "(Lcom/qcwireless/smart/ui/base/bean/request/user/ResetPwdRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "uid", "logOff", "Lcom/qcwireless/smart/ui/base/bean/request/user/GoalSettingRequest;", "goalSetting", "goalUpdate", "(Lcom/qcwireless/smart/ui/base/bean/request/user/GoalSettingRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/qcwireless/smart/ui/base/bean/request/device/DeviceFeaturesListRequest;", "featureList", "deviceFeaturesList", "(Lcom/qcwireless/smart/ui/base/bean/request/device/DeviceFeaturesListRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "getGoal", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/qcwireless/smart/ui/base/bean/request/user/UserProfileRequest;", "userProfile", "updateProfile", "(Lcom/qcwireless/smart/ui/base/bean/request/user/UserProfileRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lokhttp3/MultipartBody$Part;", "file", "protoImage", "(JLokhttp3/MultipartBody$Part;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/qcwireless/smart/ui/base/bean/response/mine/UserProfileResp;", "getUserProfile", "version", "", "Lcom/qcwireless/smart/ui/base/bean/response/watchface/WatchFaceResp;", "getWatchFace", "getWatchFaceVersion", "Lcom/qcwireless/smart/ui/base/bean/response/device/CustomDialResp;", "getWatchFaceDialParameters", "getWatchFaceDialParametersChina", "Lcom/qcwireless/smart/ui/base/bean/response/device/DevicePictureResp;", "getDevicePicture", "getDevicePictureChina", "", "getDeviceConfig", "Lcom/qcwireless/smart/ui/base/bean/response/device/AndroidMessagePush;", "getDeviceMessagePush", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/qcwireless/smart/ui/base/bean/request/device/LastOtaRequest;", "otaRequest", "Lcom/qcwireless/smart/ui/base/bean/response/device/FirmwareOtaResp;", "getLastOta", "(Lcom/qcwireless/smart/ui/base/bean/request/device/LastOtaRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLastOtaChina", "Lcom/qcwireless/smart/ui/base/bean/request/device/DeviceMissingFileRequest;", "fileName", "Ljava/util/ArrayList;", "Lcom/qcwireless/smart/ui/base/bean/response/device/DeviceMissFileResp;", "Lkotlin/collections/ArrayList;", "getDeviceFileList", "(Lcom/qcwireless/smart/ui/base/bean/request/device/DeviceMissingFileRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/qcwireless/smart/ui/base/bean/request/healthy/StepDetailRequest;", "stepDetail", "upStepDetail", "(Lcom/qcwireless/smart/ui/base/bean/request/healthy/StepDetailRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/qcwireless/smart/ui/base/bean/request/healthy/SleepDetailRequest;", "sleepDetail", "upSleepDetail", "(Lcom/qcwireless/smart/ui/base/bean/request/healthy/SleepDetailRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/qcwireless/smart/ui/base/bean/request/healthy/CommitSleepNewProtocolParam;", "upSleepDetailV1", "(Lcom/qcwireless/smart/ui/base/bean/request/healthy/CommitSleepNewProtocolParam;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/qcwireless/smart/ui/base/bean/request/healthy/HeartRateIntervalRequest;", "heartRate", "upIntervalHeart", "(Lcom/qcwireless/smart/ui/base/bean/request/healthy/HeartRateIntervalRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/qcwireless/smart/ui/base/bean/request/healthy/BloodPressureRequest;", "bp", "upBloodPressure", "(Lcom/qcwireless/smart/ui/base/bean/request/healthy/BloodPressureRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/qcwireless/smart/ui/base/bean/request/healthy/BloodOxygenRequest;", "spo2", "upBloodOxygen", "(Lcom/qcwireless/smart/ui/base/bean/request/healthy/BloodOxygenRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/qcwireless/smart/ui/base/bean/request/healthy/Spo2DownRequest;", "healthy", "Lcom/qcwireless/smart/ui/base/bean/response/healthy/Spo2DownResp;", "downBo2", "(Lcom/qcwireless/smart/ui/base/bean/request/healthy/Spo2DownRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/qcwireless/smart/ui/base/bean/request/healthy/SportDetailRequest;", "sportDetail", "upSportDetail", "(Lcom/qcwireless/smart/ui/base/bean/request/healthy/SportDetailRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/qcwireless/smart/ui/base/bean/request/healthy/BpDownRequest;", "Lcom/qcwireless/smart/ui/base/bean/response/healthy/BpDownResp;", "downBp", "(Lcom/qcwireless/smart/ui/base/bean/request/healthy/BpDownRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/qcwireless/smart/ui/base/bean/request/healthy/TemperatureDownloadRequest;", "Lcom/qcwireless/smart/ui/base/bean/response/healthy/TemperatureDownResp;", "downTemperature", "(Lcom/qcwireless/smart/ui/base/bean/request/healthy/TemperatureDownloadRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/qcwireless/smart/ui/base/bean/request/healthy/TemperatureRequest;", "temperature", "upTemperature", "(Lcom/qcwireless/smart/ui/base/bean/request/healthy/TemperatureRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/qcwireless/smart/ui/base/bean/request/healthy/HealthyDataDownRequest;", "Lcom/qcwireless/smart/ui/base/bean/response/healthy/StepDetailResp;", "downStepDetail", "(Lcom/qcwireless/smart/ui/base/bean/request/healthy/HealthyDataDownRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/qcwireless/smart/ui/base/bean/response/healthy/SleepDetailResp;", "downSleepDetail", "Lcom/qcwireless/smart/ui/base/bean/response/healthy/SleepDetailNewProtocolResp;", "downSleepDetailV1", "Lcom/qcwireless/smart/ui/base/bean/response/healthy/HeartRateResp;", "downHeartRateDetail", "Lcom/qcwireless/smart/ui/base/bean/response/healthy/SportDetailResp;", "downSportDetail", "Lcom/qcwireless/smart/ui/base/bean/request/weather/WeatherRequest;", "weather", "Lcom/qcwireless/smart/ui/base/bean/response/weather/WeatherResp;", "weatherInfo", "(Lcom/qcwireless/smart/ui/base/bean/request/weather/WeatherRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "language", "Lcom/qcwireless/smart/ui/base/bean/response/mine/feedback/FeedbackResp;", "feedback", "typeId", "feedbackId", Scopes.EMAIL, "content", "files", "feedbackSubmit", "(IILjava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/qcwireless/smart/ui/base/bean/request/collection/CollectionRequest;", "request", "collectionData", "(Lcom/qcwireless/smart/ui/base/bean/request/collection/CollectionRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hdName", "Lcom/qcwireless/smart/ui/base/bean/response/watchface/WatchFaceIndex;", "watchFaceIndex", "watchFaceIndexChina", "watchFaceByType", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "watchFaceByTypeChina", "Lcom/qcwireless/smart/ui/base/bean/response/watchface/WatchFaceOrderResp;", "watchFacePays", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/qcwireless/smart/ui/base/bean/response/watchface/WatchFaceOrderParams;", "watchFacePaysUpdate", "(Lcom/qcwireless/smart/ui/base/bean/response/watchface/WatchFaceOrderParams;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/qcwireless/smart/ui/base/bean/response/watchface/WatchFaceOrderGenerateParams;", "Lcom/qcwireless/smart/ui/base/bean/response/watchface/GenerateOrderNumberResp;", "generateOrder", "(Lcom/qcwireless/smart/ui/base/bean/response/watchface/WatchFaceOrderGenerateParams;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/qcwireless/smart/ui/base/bean/response/watchface/WatchFaceRanking;", "rankingUpdate", "(Lcom/qcwireless/smart/ui/base/bean/response/watchface/WatchFaceRanking;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "name", "watchfaceDownloadCount", "names", "queryByNamesChina", "queryByNames", "app", "scanConfig", "hdVersion", "contactId", "(JLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/qcwireless/smart/ui/base/bean/response/cs/WsChatMessage;", "messageList", "unread", "deleteContact", "Lcom/qcwireless/smart/ui/base/bean/request/app/AppVersionRequest;", "appUpgrade", "appLastVersion", "(Lcom/qcwireless/smart/ui/base/bean/request/app/AppVersionRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/qcwireless/smart/ui/base/bean/response/cs/SupportCsResp;", "showSupportCs", "Lcom/qcwireless/smart/ui/base/bean/request/app/ShowHtmlPageRequest;", "showPage", "Lcom/qcwireless/smart/ui/base/bean/response/healthy/ShowPageResp;", "appShowPage", "(Lcom/qcwireless/smart/ui/base/bean/request/app/ShowHtmlPageRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/qcwireless/smart/ui/base/bean/request/app/AiChatBean;", "messages", "aiChatGPT", "(Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "mineUid", "friendUid", "agreeOrRefuse", "agreementOrRefuse", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cid", "phoneOs", "appName", "enable", "upPushCid", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "friendEmail", "Lcom/qcwireless/smart/ui/friends/model/FriendUserModel;", "familyUserInfo", "agreementOrRefuseLover", "coupleUid", "reminderOfLover", "deleteFriend", "Lcom/qcwireless/smart/ui/friends/model/LoverSpaceModel;", "loverSpace", "deleteLover", "Lcom/qcwireless/smart/ui/friends/model/InviteUserModel;", "inviteMyList", "myInvitationList", "inviteMyListLover", "myInvitationListLover", "friendId", "timeStamp", "likeFriend", "unlikeFriend", "inviteFriend", "inviteLover", "Lcom/qcwireless/smart/ui/friends/model/UploadDataReq;", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "uploadHealthData", "(Lcom/qcwireless/smart/ui/friends/model/UploadDataReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/qcwireless/smart/ui/friends/model/MemorialModel;", "addOrUpdateLoverEvent", "(Lcom/qcwireless/smart/ui/friends/model/MemorialModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/qcwireless/smart/ui/friends/model/FriendStepModel;", "familyDataList", "familyDataHistory", "loverDataHistory", "eventId", "deleteMemorialDayEvent", "uniqueId", "loverEventList", "likeMeList", "uploadBgImage", "Companion", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface QcService {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/qcwireless/smart/ui/base/api/QcService$Companion;", "", "<init>", "()V", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public static final /* synthetic */ Companion a = new Companion();

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ Object upPushCid$default(QcService qcService, String str, String str2, int i, String str3, int i2, Continuation continuation, int i3, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: upPushCid");
            }
            if ((i3 & 4) != 0) {
                i = 2;
            }
            int i4 = i;
            if ((i3 & 8) != 0) {
                str3 = GlobalKt.getAppName(QCApplication.INSTANCE.getCONTEXT());
            }
            String str4 = str3;
            if ((i3 & 16) != 0) {
                i2 = 1;
            }
            return qcService.upPushCid(str, str2, i4, str4, i2, continuation);
        }
    }

    @POST("couple/addOrUpdateLoverEvent")
    @Nullable
    Object addOrUpdateLoverEvent(@Body @NotNull MemorialModel memorialModel, @NotNull Continuation<? super QcResponse<String>> continuation);

    @GET("family/agreeOrRefuse")
    @Nullable
    Object agreementOrRefuse(@NotNull @Query("yourUid") String str, @NotNull @Query("friendUid") String str2, @NotNull @Query("agreeOrRefuse") String str3, @NotNull Continuation<? super QcResponse<String>> continuation);

    @GET("couple/agreeOrRefuse")
    @Nullable
    Object agreementOrRefuseLover(@NotNull @Query("yourUid") String str, @NotNull @Query("friendUid") String str2, @NotNull @Query("agreeOrRefuse") String str3, @NotNull Continuation<? super QcResponse<String>> continuation);

    @POST("ai/chat/{uid}")
    @Nullable
    Object aiChatGPT(@Path("uid") @NotNull String str, @Body @NotNull List<AiChatBean> list, @NotNull Continuation<? super QcResponse<AiChatBean>> continuation);

    @POST("app-update/appLastVersion")
    @Nullable
    Object appLastVersion(@Body @NotNull AppVersionRequest appVersionRequest, @NotNull Continuation<? super QcResponse<Integer>> continuation);

    @POST("customer/show/ads")
    @Nullable
    Object appShowPage(@Body @NotNull ShowHtmlPageRequest showHtmlPageRequest, @NotNull Continuation<? super QcResponse<ShowPageResp>> continuation);

    @POST("collection/system/info")
    @Nullable
    Object collectionData(@Body @NotNull CollectionRequest collectionRequest, @NotNull Continuation<? super QcNoDataResponse> continuation);

    @GET("ws/contact/queryId")
    @Nullable
    Object contactId(@Query("uid") long j, @NotNull @Query("hdVersion") String str, @NotNull Continuation<? super QcResponse<String>> continuation);

    @GET("ws/contact/delete")
    @Nullable
    Object deleteContact(@NotNull @Query("contactId") String str, @NotNull Continuation<? super QcNoDataResponse> continuation);

    @GET("family/delete/friend")
    @Nullable
    Object deleteFriend(@NotNull @Query("yourUid") String str, @NotNull @Query("friendUid") String str2, @NotNull Continuation<? super QcResponse<String>> continuation);

    @GET("couple/delete/lover")
    @Nullable
    Object deleteLover(@NotNull @Query("coupleUid") String str, @NotNull Continuation<? super QcResponse<String>> continuation);

    @GET("couple/deleteMemorialDayEvent")
    @Nullable
    Object deleteMemorialDayEvent(@NotNull @Query("eventId") String str, @NotNull Continuation<? super QcResponse<String>> continuation);

    @POST("device/features/list")
    @Nullable
    Object deviceFeaturesList(@Body @NotNull DeviceFeaturesListRequest deviceFeaturesListRequest, @NotNull Continuation<? super QcNoDataResponse> continuation);

    @POST("spo2/sync-from-id/v1")
    @Nullable
    Object downBo2(@Body @NotNull Spo2DownRequest spo2DownRequest, @NotNull Continuation<? super QcResponse<? extends List<Spo2DownResp>>> continuation);

    @POST("blood-pressure/sync-from-id")
    @Nullable
    Object downBp(@Body @NotNull BpDownRequest bpDownRequest, @NotNull Continuation<? super QcResponse<? extends List<BpDownResp>>> continuation);

    @POST("spo2/sync-from-id")
    @Nullable
    Object downBp(@Body @NotNull Spo2DownRequest spo2DownRequest, @NotNull Continuation<? super QcResponse<? extends List<Spo2DownResp>>> continuation);

    @POST("heart-rate-interval/sync-from-time")
    @Nullable
    Object downHeartRateDetail(@Body @NotNull HealthyDataDownRequest healthyDataDownRequest, @NotNull Continuation<? super QcResponse<? extends List<HeartRateResp>>> continuation);

    @POST("sleep/sync-from-time")
    @Nullable
    Object downSleepDetail(@Body @NotNull HealthyDataDownRequest healthyDataDownRequest, @NotNull Continuation<? super QcResponse<? extends List<SleepDetailResp>>> continuation);

    @POST("sleep/sync-from-time/v1")
    @Nullable
    Object downSleepDetailV1(@Body @NotNull HealthyDataDownRequest healthyDataDownRequest, @NotNull Continuation<? super QcResponse<? extends List<? extends SleepDetailNewProtocolResp>>> continuation);

    @POST("sport/sync-from-id")
    @Nullable
    Object downSportDetail(@Body @NotNull HealthyDataDownRequest healthyDataDownRequest, @NotNull Continuation<? super QcResponse<? extends List<SportDetailResp>>> continuation);

    @POST("step/sync-from-time")
    @Nullable
    Object downStepDetail(@Body @NotNull HealthyDataDownRequest healthyDataDownRequest, @NotNull Continuation<? super QcResponse<? extends List<StepDetailResp>>> continuation);

    @POST("temperature/sync-from-id")
    @Nullable
    Object downTemperature(@Body @NotNull TemperatureDownloadRequest temperatureDownloadRequest, @NotNull Continuation<? super QcResponse<? extends List<TemperatureDownResp>>> continuation);

    @GET("family/familyDataHistory")
    @Nullable
    Object familyDataHistory(@NotNull @Query("uid") String str, @NotNull @Query("friendId") String str2, @NotNull Continuation<? super QcResponse<? extends List<FriendStepModel>>> continuation);

    @GET("family/familyDataList")
    @Nullable
    Object familyDataList(@NotNull @Query("uid") String str, @NotNull Continuation<? super QcResponse<? extends List<FriendStepModel>>> continuation);

    @GET("family/familyUserInfo")
    @Nullable
    Object familyUserInfo(@NotNull @Query("friendUid") String str, @NotNull @Query("friendEmail") String str2, @NotNull Continuation<? super QcResponse<FriendUserModel>> continuation);

    @GET("customer/feedback")
    @Nullable
    Object feedback(@NotNull @Query("language") String str, @NotNull Continuation<? super QcResponse<? extends List<FeedbackResp>>> continuation);

    @POST("customer/submit")
    @Nullable
    @Multipart
    Object feedbackSubmit(@Query("typeId") int i, @Query("feedbackId") int i2, @NotNull @Query(Scopes.EMAIL) String str, @NotNull @Query("content") String str2, @NotNull @Part List<MultipartBody.Part> list, @NotNull Continuation<? super QcNoDataResponse> continuation);

    @POST("watchface/pay/generateOrder")
    @Nullable
    Object generateOrder(@Body @NotNull WatchFaceOrderGenerateParams watchFaceOrderGenerateParams, @NotNull Continuation<? super QcResponse<GenerateOrderNumberResp>> continuation);

    @GET("device/config")
    @Nullable
    Object getDeviceConfig(@NotNull @Query("hardwareVersion") String str, @NotNull Continuation<? super QcResponse<Integer>> continuation);

    @POST("device-file/find-list")
    @Nullable
    Object getDeviceFileList(@Body @NotNull DeviceMissingFileRequest deviceMissingFileRequest, @NotNull Continuation<? super QcResponse<? extends ArrayList<DeviceMissFileResp>>> continuation);

    @GET("device/messagePush")
    @Nullable
    Object getDeviceMessagePush(@NotNull Continuation<? super QcResponse<? extends List<AndroidMessagePush>>> continuation);

    @GET("device/effectPicture")
    @Nullable
    Object getDevicePicture(@NotNull @Query("hardwareVersion") String str, @NotNull Continuation<? super QcResponse<DevicePictureResp>> continuation);

    @GET("device/effectPicture/china")
    @Nullable
    Object getDevicePictureChina(@NotNull @Query("hardwareVersion") String str, @NotNull Continuation<? super QcResponse<DevicePictureResp>> continuation);

    @GET("goals/my")
    @Nullable
    Object getGoal(@Query("uid") long j, @NotNull Continuation<? super QcResponse<GoalSettingRequest>> continuation);

    @POST("app-update/last-ota")
    @Nullable
    Object getLastOta(@Body @NotNull LastOtaRequest lastOtaRequest, @NotNull Continuation<? super QcResponse<FirmwareOtaResp>> continuation);

    @POST("app-update/last-ota/china")
    @Nullable
    Object getLastOtaChina(@Body @NotNull LastOtaRequest lastOtaRequest, @NotNull Continuation<? super QcResponse<FirmwareOtaResp>> continuation);

    @GET("token/getToken")
    @Nullable
    Object getToken(@NotNull @Query("key") String str, @NotNull Continuation<? super QcResponse<String>> continuation);

    @GET("users/info")
    @Nullable
    Object getUserProfile(@Query("uid") long j, @NotNull Continuation<? super QcResponse<UserProfileResp>> continuation);

    @POST("users/reset-password-email")
    @Nullable
    Object getVerifyCode(@Body @NotNull FindPwdRequest findPwdRequest, @NotNull Continuation<? super QcNoDataResponse> continuation);

    @GET("device-file/list-watch-face")
    @Nullable
    Object getWatchFace(@NotNull @Query("hardwareVersion") String str, @NotNull Continuation<? super QcResponse<? extends List<WatchFaceResp>>> continuation);

    @GET("device/dialParameters")
    @Nullable
    Object getWatchFaceDialParameters(@NotNull @Query("hardwareVersion") String str, @NotNull Continuation<? super QcResponse<CustomDialResp>> continuation);

    @GET("device/dialParameters/china")
    @Nullable
    Object getWatchFaceDialParametersChina(@NotNull @Query("hardwareVersion") String str, @NotNull Continuation<? super QcResponse<CustomDialResp>> continuation);

    @GET("device-file/watchFaceVersion")
    @Nullable
    Object getWatchFaceVersion(@NotNull @Query("hardwareVersion") String str, @NotNull Continuation<? super QcResponse<String>> continuation);

    @POST("goals/update-goals")
    @Nullable
    Object goalUpdate(@Body @NotNull GoalSettingRequest goalSettingRequest, @NotNull Continuation<? super QcNoDataResponse> continuation);

    @GET("family/apply/invite")
    @Nullable
    Object inviteFriend(@NotNull @Query("yourUid") String str, @NotNull @Query("friendEmail") String str2, @NotNull Continuation<? super QcResponse<String>> continuation);

    @GET("couple/apply/invite")
    @Nullable
    Object inviteLover(@NotNull @Query("yourUid") String str, @NotNull @Query("friendEmail") String str2, @NotNull Continuation<? super QcResponse<String>> continuation);

    @GET("family/inviteMyList")
    @Nullable
    Object inviteMyList(@NotNull @Query("yourUid") String str, @NotNull Continuation<? super QcResponse<? extends List<InviteUserModel>>> continuation);

    @GET("couple/inviteMyList")
    @Nullable
    Object inviteMyListLover(@NotNull @Query("yourUid") String str, @NotNull Continuation<? super QcResponse<? extends List<InviteUserModel>>> continuation);

    @GET("family/likeFriend")
    @Nullable
    Object likeFriend(@NotNull @Query("uid") String str, @NotNull @Query("friendId") String str2, @NotNull @Query("timeStamp") String str3, @NotNull Continuation<? super QcResponse<String>> continuation);

    @GET("family/likeMeList")
    @Nullable
    Object likeMeList(@NotNull @Query("uid") String str, @NotNull Continuation<? super QcResponse<? extends List<FriendStepModel>>> continuation);

    @GET("users/login/logoff")
    @Nullable
    Object logOff(@NotNull @Query("uid") String str, @NotNull Continuation<? super QcNoDataResponse> continuation);

    @POST("users/login/v1")
    @Nullable
    Object login(@Body @NotNull LoginRequest loginRequest, @NotNull Continuation<? super QcResponse<UserLoginResp>> continuation);

    @GET("couple/familyDataHistory")
    @Nullable
    Object loverDataHistory(@NotNull @Query("uid") String str, @NotNull @Query("friendId") String str2, @NotNull Continuation<? super QcResponse<? extends List<FriendStepModel>>> continuation);

    @GET("couple/loverEvent")
    @Nullable
    Object loverEventList(@NotNull @Query("uniqueId") String str, @NotNull Continuation<? super QcResponse<? extends List<MemorialModel>>> continuation);

    @GET("couple/loverSpace")
    @Nullable
    Object loverSpace(@NotNull @Query("uid") String str, @NotNull Continuation<? super QcResponse<LoverSpaceModel>> continuation);

    @GET("ws/contact/messageList")
    @Nullable
    Object messageList(@NotNull @Query("contactId") String str, @NotNull Continuation<? super QcResponse<? extends List<? extends WsChatMessage>>> continuation);

    @GET("family/myInvitationList")
    @Nullable
    Object myInvitationList(@NotNull @Query("yourUid") String str, @NotNull Continuation<? super QcResponse<? extends List<InviteUserModel>>> continuation);

    @GET("couple/myInvitationList")
    @Nullable
    Object myInvitationListLover(@NotNull @Query("yourUid") String str, @NotNull Continuation<? super QcResponse<? extends List<InviteUserModel>>> continuation);

    @POST("users/image/upload")
    @Nullable
    @Multipart
    Object protoImage(@Query("uid") long j, @NotNull @Part MultipartBody.Part part, @NotNull Continuation<? super QcResponse<String>> continuation);

    @GET("watchface/query/names")
    @Nullable
    Object queryByNames(@NotNull @Query("hdName") String str, @NotNull @Query("names") String str2, @NotNull Continuation<? super QcResponse<? extends List<WatchFaceResp>>> continuation);

    @GET("watchface/query/names/china")
    @Nullable
    Object queryByNamesChina(@NotNull @Query("hdName") String str, @NotNull @Query("names") String str2, @NotNull Continuation<? super QcResponse<? extends List<WatchFaceResp>>> continuation);

    @POST("ranking/download/update")
    @Nullable
    Object rankingUpdate(@Body @NotNull WatchFaceRanking watchFaceRanking, @NotNull Continuation<? super QcNoDataResponse> continuation);

    @POST("users/register/v1")
    @Nullable
    Object register(@Body @NotNull LoginRequest loginRequest, @NotNull Continuation<? super QcResponse<UserLoginResp>> continuation);

    @GET("couple/reminderOfLove")
    @Nullable
    Object reminderOfLover(@NotNull @Query("yourUid") String str, @NotNull @Query("coupleUid") String str2, @NotNull Continuation<? super QcResponse<String>> continuation);

    @POST("users/reset-password")
    @Nullable
    Object restPwd(@Body @NotNull ResetPwdRequest resetPwdRequest, @NotNull Continuation<? super QcNoDataResponse> continuation);

    @GET("device/scanConfig")
    @Nullable
    Object scanConfig(@NotNull @Query("app") String str, @NotNull Continuation<? super QcResponse<String>> continuation);

    @GET("external/device/show/chat/withName")
    @Nullable
    Object showSupportCs(@NotNull Continuation<? super QcResponse<? extends List<SupportCsResp>>> continuation);

    @GET("family/unlikeFriend")
    @Nullable
    Object unlikeFriend(@NotNull @Query("uid") String str, @NotNull @Query("friendId") String str2, @NotNull @Query("timeStamp") String str3, @NotNull Continuation<? super QcResponse<String>> continuation);

    @GET("ws/contact/unread")
    @Nullable
    Object unread(@NotNull @Query("contactId") String str, @NotNull Continuation<? super QcResponse<Integer>> continuation);

    @POST("spo2/commit-list")
    @Nullable
    Object upBloodOxygen(@Body @NotNull BloodOxygenRequest bloodOxygenRequest, @NotNull Continuation<? super QcNoDataResponse> continuation);

    @POST("blood-pressure/commit-list")
    @Nullable
    Object upBloodPressure(@Body @NotNull BloodPressureRequest bloodPressureRequest, @NotNull Continuation<? super QcNoDataResponse> continuation);

    @POST("heart-rate-interval/commit")
    @Nullable
    Object upIntervalHeart(@Body @NotNull HeartRateIntervalRequest heartRateIntervalRequest, @NotNull Continuation<? super QcNoDataResponse> continuation);

    @GET("family/push/cid")
    @Nullable
    Object upPushCid(@NotNull @Query("uid") String str, @NotNull @Query("cid") String str2, @Query("phoneOs") int i, @NotNull @Query("appName") String str3, @Query("enable") int i2, @NotNull Continuation<? super QcResponse<String>> continuation);

    @POST("sleep/commit")
    @Nullable
    Object upSleepDetail(@Body @NotNull SleepDetailRequest sleepDetailRequest, @NotNull Continuation<? super QcNoDataResponse> continuation);

    @POST("sleep/commit/v1")
    @Nullable
    Object upSleepDetailV1(@Body @NotNull CommitSleepNewProtocolParam commitSleepNewProtocolParam, @NotNull Continuation<? super QcNoDataResponse> continuation);

    @POST("sport/commit")
    @Nullable
    Object upSportDetail(@Body @NotNull SportDetailRequest sportDetailRequest, @NotNull Continuation<? super QcNoDataResponse> continuation);

    @POST("step/commit")
    @Nullable
    Object upStepDetail(@Body @NotNull StepDetailRequest stepDetailRequest, @NotNull Continuation<? super QcNoDataResponse> continuation);

    @POST("temperature/commit")
    @Nullable
    Object upTemperature(@Body @NotNull TemperatureRequest temperatureRequest, @NotNull Continuation<? super QcNoDataResponse> continuation);

    @POST("users/update")
    @Nullable
    Object updateProfile(@Body @NotNull UserProfileRequest userProfileRequest, @NotNull Continuation<? super QcNoDataResponse> continuation);

    @POST("family/image/upload")
    @Nullable
    @Multipart
    Object uploadBgImage(@Query("uid") long j, @NotNull @Part MultipartBody.Part part, @NotNull Continuation<? super QcResponse<String>> continuation);

    @POST("family/rankings/data/v1")
    @Nullable
    Object uploadHealthData(@Body @NotNull UploadDataReq uploadDataReq, @NotNull Continuation<? super QcResponse<String>> continuation);

    @GET("watchface/download/type")
    @Nullable
    Object watchFaceByType(@NotNull @Query("hdName") String str, @Query("typeId") int i, @NotNull Continuation<? super QcResponse<? extends List<WatchFaceResp>>> continuation);

    @GET("watchface/download/type/china/android")
    @Nullable
    Object watchFaceByTypeChina(@NotNull @Query("hdName") String str, @Query("typeId") int i, @NotNull Continuation<? super QcResponse<? extends List<WatchFaceResp>>> continuation);

    @GET("watchface/index")
    @Nullable
    Object watchFaceIndex(@NotNull @Query("hdName") String str, @NotNull Continuation<? super QcResponse<? extends List<WatchFaceIndex>>> continuation);

    @GET("watchface/index/china/android")
    @Nullable
    Object watchFaceIndexChina(@NotNull @Query("hdName") String str, @NotNull Continuation<? super QcResponse<? extends List<WatchFaceIndex>>> continuation);

    @GET("watchface/pay/myAll")
    @Nullable
    Object watchFacePays(@NotNull @Query("hdName") String str, @NotNull @Query("uid") String str2, @NotNull Continuation<? super QcResponse<? extends List<WatchFaceOrderResp>>> continuation);

    @POST("watchface/pay/update")
    @Nullable
    Object watchFacePaysUpdate(@Body @NotNull WatchFaceOrderParams watchFaceOrderParams, @NotNull Continuation<? super QcNoDataResponse> continuation);

    @GET("ranking/download/count")
    @Nullable
    Object watchfaceDownloadCount(@NotNull @Query("hdName") String str, @NotNull @Query("name") String str2, @NotNull Continuation<? super QcResponse<Integer>> continuation);

    @POST("weather-com/five-days-forecastAndroid")
    @Nullable
    Object weatherInfo(@Body @NotNull WeatherRequest weatherRequest, @NotNull Continuation<? super QcResponse<? extends List<WeatherResp>>> continuation);
}
