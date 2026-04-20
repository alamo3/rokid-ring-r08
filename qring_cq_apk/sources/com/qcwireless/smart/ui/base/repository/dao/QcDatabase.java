package com.qcwireless.smart.ui.base.repository.dao;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import com.qcwireless.smart.ui.base.repository.entity.AnlaNameEntity;
import com.qcwireless.smart.ui.base.repository.entity.AppBloodSugarContinuousEntity;
import com.qcwireless.smart.ui.base.repository.entity.AppBloodSugarEntity;
import com.qcwireless.smart.ui.base.repository.entity.AppHeartEntity;
import com.qcwireless.smart.ui.base.repository.entity.AppTemperatureEntity;
import com.qcwireless.smart.ui.base.repository.entity.BloodOxygenEntity;
import com.qcwireless.smart.ui.base.repository.entity.BloodOxygenManualEntity;
import com.qcwireless.smart.ui.base.repository.entity.BloodPressureEntity;
import com.qcwireless.smart.ui.base.repository.entity.BloodPressureManualEntity;
import com.qcwireless.smart.ui.base.repository.entity.BloodSugarEntity;
import com.qcwireless.smart.ui.base.repository.entity.BodyTemperatureEntity;
import com.qcwireless.smart.ui.base.repository.entity.ContactsEntity;
import com.qcwireless.smart.ui.base.repository.entity.CustomFaceEntity;
import com.qcwireless.smart.ui.base.repository.entity.CustomerPraiseEntity;
import com.qcwireless.smart.ui.base.repository.entity.DeviceSettingEntity;
import com.qcwireless.smart.ui.base.repository.entity.EbookEntity;
import com.qcwireless.smart.ui.base.repository.entity.FeedbackEntity;
import com.qcwireless.smart.ui.base.repository.entity.GpsDetail;
import com.qcwireless.smart.ui.base.repository.entity.HRVDetail;
import com.qcwireless.smart.ui.base.repository.entity.HRVManualEntity;
import com.qcwireless.smart.ui.base.repository.entity.HeartRateDetail;
import com.qcwireless.smart.ui.base.repository.entity.ManualHeartEntity;
import com.qcwireless.smart.ui.base.repository.entity.MenstruationEntity;
import com.qcwireless.smart.ui.base.repository.entity.MessagePushEntity;
import com.qcwireless.smart.ui.base.repository.entity.MusicToDeviceEntity;
import com.qcwireless.smart.ui.base.repository.entity.MuslimDetail;
import com.qcwireless.smart.ui.base.repository.entity.MuslimTotal;
import com.qcwireless.smart.ui.base.repository.entity.PayWatchFace;
import com.qcwireless.smart.ui.base.repository.entity.PressureDetail;
import com.qcwireless.smart.ui.base.repository.entity.PressureManualEntity;
import com.qcwireless.smart.ui.base.repository.entity.QcDeviceEntity;
import com.qcwireless.smart.ui.base.repository.entity.QcEcgEntity;
import com.qcwireless.smart.ui.base.repository.entity.QuranEntity;
import com.qcwireless.smart.ui.base.repository.entity.SleepDetail;
import com.qcwireless.smart.ui.base.repository.entity.SleepLunchProtocol;
import com.qcwireless.smart.ui.base.repository.entity.SleepNewProtocol;
import com.qcwireless.smart.ui.base.repository.entity.SleepTotalHistory;
import com.qcwireless.smart.ui.base.repository.entity.SongMenuEntity;
import com.qcwireless.smart.ui.base.repository.entity.SportPlusDetail;
import com.qcwireless.smart.ui.base.repository.entity.StepDetail;
import com.qcwireless.smart.ui.base.repository.entity.StepTotal;
import com.qcwireless.smart.ui.base.repository.entity.SyncDataEntity;
import com.qcwireless.smart.ui.base.repository.entity.TargetEntity;
import com.qcwireless.smart.ui.base.repository.entity.UserEntity;
import com.qcwireless.smart.ui.base.repository.entity.WatchFace;
import com.qcwireless.smart.ui.base.repository.entity.WatchFaceIndexEntity;
import com.qcwireless.smart.ui.base.repository.entity.WorshipTimeEntity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Database(autoMigrations = {}, entities = {UserEntity.class, DeviceSettingEntity.class, StepDetail.class, SleepDetail.class, StepTotal.class, SleepTotalHistory.class, HeartRateDetail.class, SportPlusDetail.class, WatchFace.class, MenstruationEntity.class, MessagePushEntity.class, SyncDataEntity.class, GpsDetail.class, BloodPressureEntity.class, BloodOxygenEntity.class, FeedbackEntity.class, CustomFaceEntity.class, BodyTemperatureEntity.class, SleepNewProtocol.class, ContactsEntity.class, ManualHeartEntity.class, PayWatchFace.class, WatchFaceIndexEntity.class, MusicToDeviceEntity.class, SongMenuEntity.class, EbookEntity.class, BloodSugarEntity.class, TargetEntity.class, PressureDetail.class, BloodOxygenManualEntity.class, PressureManualEntity.class, AppHeartEntity.class, AppBloodSugarEntity.class, AppBloodSugarContinuousEntity.class, BloodPressureManualEntity.class, HRVDetail.class, HRVManualEntity.class, MuslimTotal.class, MuslimDetail.class, AppTemperatureEntity.class, SleepLunchProtocol.class, QcEcgEntity.class, AnlaNameEntity.class, WorshipTimeEntity.class, QuranEntity.class, QcDeviceEntity.class, CustomerPraiseEntity.class}, exportSchema = true, version = 55)
@Metadata(d1 = {"\u0000¢\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000 _2\u00020\u0001:\u0001_B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H&J\b\u0010\u0005\u001a\u00020\u0006H&J\b\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\nH&J\b\u0010\u000b\u001a\u00020\fH&J\b\u0010\r\u001a\u00020\u000eH&J\b\u0010\u000f\u001a\u00020\u0010H&J\b\u0010\u0011\u001a\u00020\u0012H&J\b\u0010\u0013\u001a\u00020\u0014H&J\b\u0010\u0015\u001a\u00020\u0016H&J\b\u0010\u0017\u001a\u00020\u0018H&J\b\u0010\u0019\u001a\u00020\u001aH&J\b\u0010\u001b\u001a\u00020\u001cH&J\b\u0010\u001d\u001a\u00020\u001eH&J\b\u0010\u001f\u001a\u00020 H&J\b\u0010!\u001a\u00020\"H&J\b\u0010#\u001a\u00020$H&J\b\u0010%\u001a\u00020&H&J\b\u0010'\u001a\u00020(H&J\b\u0010)\u001a\u00020*H&J\b\u0010+\u001a\u00020,H&J\b\u0010-\u001a\u00020.H&J\b\u0010/\u001a\u000200H&J\b\u00101\u001a\u000202H&J\b\u00103\u001a\u000204H&J\b\u00105\u001a\u000206H&J\b\u00107\u001a\u000208H&J\b\u00109\u001a\u00020:H&J\b\u0010;\u001a\u00020<H&J\b\u0010=\u001a\u00020>H&J\b\u0010?\u001a\u00020@H&J\b\u0010A\u001a\u00020BH&J\b\u0010C\u001a\u00020DH&J\b\u0010E\u001a\u00020FH&J\b\u0010G\u001a\u00020HH&J\b\u0010I\u001a\u00020JH&J\b\u0010K\u001a\u00020LH&J\b\u0010M\u001a\u00020NH&J\b\u0010O\u001a\u00020PH&J\b\u0010Q\u001a\u00020RH&J\b\u0010S\u001a\u00020TH&J\b\u0010U\u001a\u00020VH&J\b\u0010W\u001a\u00020XH&J\b\u0010Y\u001a\u00020ZH&J\b\u0010[\u001a\u00020\\H&J\b\u0010]\u001a\u00020^H&¨\u0006`"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/dao/QcDatabase;", "Landroidx/room/RoomDatabase;", "()V", "anlaNameDao", "Lcom/qcwireless/smart/ui/base/repository/dao/AnlaNameDao;", "customerPraiseDao", "Lcom/qcwireless/smart/ui/base/repository/dao/QcCustomerPraiseDao;", "manualBloodOxygenDao", "Lcom/qcwireless/smart/ui/base/repository/dao/ManualBloodOxygenDao;", "manualBloodPressureDao", "Lcom/qcwireless/smart/ui/base/repository/dao/ManualBloodPressureDao;", "manualHrvDao", "Lcom/qcwireless/smart/ui/base/repository/dao/ManualHrvDao;", "manualPressureDao", "Lcom/qcwireless/smart/ui/base/repository/dao/ManualPressureDao;", "qcAppManualHeartDao", "Lcom/qcwireless/smart/ui/base/repository/dao/QcAppManualHeartDao;", "qcAppManualSugarContinuousDao", "Lcom/qcwireless/smart/ui/base/repository/dao/QcAppManualSugarContinuousDao;", "qcAppManualSugarDao", "Lcom/qcwireless/smart/ui/base/repository/dao/QcAppManualSugarDao;", "qcAppManualTemperatureDao", "Lcom/qcwireless/smart/ui/base/repository/dao/QcAppManualTemperatureDao;", "qcBloodOxygenDao", "Lcom/qcwireless/smart/ui/base/repository/dao/QcBloodOxygenDao;", "qcBloodPressureDao", "Lcom/qcwireless/smart/ui/base/repository/dao/QcBloodPressureDao;", "qcBloodSugar", "Lcom/qcwireless/smart/ui/base/repository/dao/QcBloodSugarDao;", "qcContactDao", "Lcom/qcwireless/smart/ui/base/repository/dao/QcContactsDao;", "qcCustomFaceDao", "Lcom/qcwireless/smart/ui/base/repository/dao/QcCustomFaceDao;", "qcDeviceDao", "Lcom/qcwireless/smart/ui/base/repository/dao/QcDeviceDao;", "qcDeviceSettingDao", "Lcom/qcwireless/smart/ui/base/repository/dao/QcDeviceSettingDao;", "qcEbookDao", "Lcom/qcwireless/smart/ui/base/repository/dao/QcEbookDao;", "qcEcgDao", "Lcom/qcwireless/smart/ui/base/repository/dao/QcEcgDao;", "qcFeedbackDao", "Lcom/qcwireless/smart/ui/base/repository/dao/QcFeedbackDao;", "qcGpsDao", "Lcom/qcwireless/smart/ui/base/repository/dao/QcGpsDetailDao;", "qcHeartRateDao", "Lcom/qcwireless/smart/ui/base/repository/dao/QcHeartRateDetailDao;", "qcHrvDetailDao", "Lcom/qcwireless/smart/ui/base/repository/dao/QcHrvDetailDao;", "qcManualHeartDao", "Lcom/qcwireless/smart/ui/base/repository/dao/QcManualHeartDao;", "qcMenstruationDao", "Lcom/qcwireless/smart/ui/base/repository/dao/QcMenstruationDao;", "qcMessagePushDao", "Lcom/qcwireless/smart/ui/base/repository/dao/QcMessagePushDao;", "qcMusicManagerDao", "Lcom/qcwireless/smart/ui/base/repository/dao/QcMusicManagerDao;", "qcMusicMenuDao", "Lcom/qcwireless/smart/ui/base/repository/dao/QcMusicMenuDao;", "qcMuslimDetailDao", "Lcom/qcwireless/smart/ui/base/repository/dao/QcMuslimDetailDao;", "qcMuslimTotalDao", "Lcom/qcwireless/smart/ui/base/repository/dao/QcMuslimTotalDao;", "qcPressureDao", "Lcom/qcwireless/smart/ui/base/repository/dao/QcPressureDetailDao;", "qcQuranDao", "Lcom/qcwireless/smart/ui/base/repository/dao/QcQuranDao;", "qcSleepDetailDao", "Lcom/qcwireless/smart/ui/base/repository/dao/QcSleepDetailDao;", "qcSleepLunchProtocolDao", "Lcom/qcwireless/smart/ui/base/repository/dao/QcSleepLunchProtocolDao;", "qcSleepNewProtocolDao", "Lcom/qcwireless/smart/ui/base/repository/dao/QcSleepNewProtocolDao;", "qcSleepTotalDao", "Lcom/qcwireless/smart/ui/base/repository/dao/QcSleepTotalDao;", "qcSportPlusDao", "Lcom/qcwireless/smart/ui/base/repository/dao/QcSportPlusDetailDao;", "qcStepDetailDao", "Lcom/qcwireless/smart/ui/base/repository/dao/QcStepDetailDao;", "qcStepTotalDao", "Lcom/qcwireless/smart/ui/base/repository/dao/QcStepTotalDao;", "qcSyncDao", "Lcom/qcwireless/smart/ui/base/repository/dao/QcSyncDao;", "qcTargetDao", "Lcom/qcwireless/smart/ui/base/repository/dao/QcTargetDao;", "qcTemperatureDao", "Lcom/qcwireless/smart/ui/base/repository/dao/QcTemperatureDao;", "qcUserDao", "Lcom/qcwireless/smart/ui/base/repository/dao/QcUserDao;", "qcWatchFaceDao", "Lcom/qcwireless/smart/ui/base/repository/dao/QcWatchFaceDao;", "qcWatchFaceIndexDao", "Lcom/qcwireless/smart/ui/base/repository/dao/QcWatchFaceIndexDao;", "worshipTimeDao", "Lcom/qcwireless/smart/ui/base/repository/dao/WorshipTimeDao;", "Companion", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class QcDatabase extends RoomDatabase {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private static volatile QcDatabase INSTANCE;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0007R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/dao/QcDatabase$Companion;", "", "()V", "INSTANCE", "Lcom/qcwireless/smart/ui/base/repository/dao/QcDatabase;", "getDatabase", "context", "Landroid/content/Context;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final QcDatabase getDatabase(@NotNull Context context) {
            QcDatabase qcDatabase;
            Intrinsics.checkNotNullParameter(context, "context");
            QcDatabase qcDatabase2 = QcDatabase.INSTANCE;
            if (qcDatabase2 != null) {
                return qcDatabase2;
            }
            synchronized (this) {
                RoomDatabase roomDatabaseBuild = Room.databaseBuilder(context.getApplicationContext(), QcDatabase.class, "qc_database.db").fallbackToDestructiveMigration().build();
                Intrinsics.checkNotNullExpressionValue(roomDatabaseBuild, "build(...)");
                qcDatabase = (QcDatabase) roomDatabaseBuild;
                QcDatabase.INSTANCE = qcDatabase;
            }
            return qcDatabase;
        }

        private Companion() {
        }
    }

    @NotNull
    public abstract AnlaNameDao anlaNameDao();

    @NotNull
    public abstract QcCustomerPraiseDao customerPraiseDao();

    @NotNull
    public abstract ManualBloodOxygenDao manualBloodOxygenDao();

    @NotNull
    public abstract ManualBloodPressureDao manualBloodPressureDao();

    @NotNull
    public abstract ManualHrvDao manualHrvDao();

    @NotNull
    public abstract ManualPressureDao manualPressureDao();

    @NotNull
    public abstract QcAppManualHeartDao qcAppManualHeartDao();

    @NotNull
    public abstract QcAppManualSugarContinuousDao qcAppManualSugarContinuousDao();

    @NotNull
    public abstract QcAppManualSugarDao qcAppManualSugarDao();

    @NotNull
    public abstract QcAppManualTemperatureDao qcAppManualTemperatureDao();

    @NotNull
    public abstract QcBloodOxygenDao qcBloodOxygenDao();

    @NotNull
    public abstract QcBloodPressureDao qcBloodPressureDao();

    @NotNull
    public abstract QcBloodSugarDao qcBloodSugar();

    @NotNull
    public abstract QcContactsDao qcContactDao();

    @NotNull
    public abstract QcCustomFaceDao qcCustomFaceDao();

    @NotNull
    public abstract QcDeviceDao qcDeviceDao();

    @NotNull
    public abstract QcDeviceSettingDao qcDeviceSettingDao();

    @NotNull
    public abstract QcEbookDao qcEbookDao();

    @NotNull
    public abstract QcEcgDao qcEcgDao();

    @NotNull
    public abstract QcFeedbackDao qcFeedbackDao();

    @NotNull
    public abstract QcGpsDetailDao qcGpsDao();

    @NotNull
    public abstract QcHeartRateDetailDao qcHeartRateDao();

    @NotNull
    public abstract QcHrvDetailDao qcHrvDetailDao();

    @NotNull
    public abstract QcManualHeartDao qcManualHeartDao();

    @NotNull
    public abstract QcMenstruationDao qcMenstruationDao();

    @NotNull
    public abstract QcMessagePushDao qcMessagePushDao();

    @NotNull
    public abstract QcMusicManagerDao qcMusicManagerDao();

    @NotNull
    public abstract QcMusicMenuDao qcMusicMenuDao();

    @NotNull
    public abstract QcMuslimDetailDao qcMuslimDetailDao();

    @NotNull
    public abstract QcMuslimTotalDao qcMuslimTotalDao();

    @NotNull
    public abstract QcPressureDetailDao qcPressureDao();

    @NotNull
    public abstract QcQuranDao qcQuranDao();

    @NotNull
    public abstract QcSleepDetailDao qcSleepDetailDao();

    @NotNull
    public abstract QcSleepLunchProtocolDao qcSleepLunchProtocolDao();

    @NotNull
    public abstract QcSleepNewProtocolDao qcSleepNewProtocolDao();

    @NotNull
    public abstract QcSleepTotalDao qcSleepTotalDao();

    @NotNull
    public abstract QcSportPlusDetailDao qcSportPlusDao();

    @NotNull
    public abstract QcStepDetailDao qcStepDetailDao();

    @NotNull
    public abstract QcStepTotalDao qcStepTotalDao();

    @NotNull
    public abstract QcSyncDao qcSyncDao();

    @NotNull
    public abstract QcTargetDao qcTargetDao();

    @NotNull
    public abstract QcTemperatureDao qcTemperatureDao();

    @NotNull
    public abstract QcUserDao qcUserDao();

    @NotNull
    public abstract QcWatchFaceDao qcWatchFaceDao();

    @NotNull
    public abstract QcWatchFaceIndexDao qcWatchFaceIndexDao();

    @NotNull
    public abstract WorshipTimeDao worshipTimeDao();
}
