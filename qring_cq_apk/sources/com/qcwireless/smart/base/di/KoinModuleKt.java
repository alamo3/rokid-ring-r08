package com.qcwireless.smart.base.di;

import com.qcwireless.smart.ui.base.repository.device.ContactsRepository;
import com.qcwireless.smart.ui.base.repository.device.DeviceBindRepository;
import com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository;
import com.qcwireless.smart.ui.base.repository.device.EbookRepository;
import com.qcwireless.smart.ui.base.repository.device.MusicRepository;
import com.qcwireless.smart.ui.base.repository.device.OTARepository;
import com.qcwireless.smart.ui.base.repository.healthy.BloodOxygenRepository;
import com.qcwireless.smart.ui.base.repository.healthy.BloodPressureRepository;
import com.qcwireless.smart.ui.base.repository.healthy.BloodSugarRepository;
import com.qcwireless.smart.ui.base.repository.healthy.EcgRepository;
import com.qcwireless.smart.ui.base.repository.healthy.HRVRepository;
import com.qcwireless.smart.ui.base.repository.healthy.HealthyRepository;
import com.qcwireless.smart.ui.base.repository.healthy.HeartRateDetailRepository;
import com.qcwireless.smart.ui.base.repository.healthy.MenstruationRepository;
import com.qcwireless.smart.ui.base.repository.healthy.MuslimRepository;
import com.qcwireless.smart.ui.base.repository.healthy.MuslimV2Repository;
import com.qcwireless.smart.ui.base.repository.healthy.OneKeyCheckRepository;
import com.qcwireless.smart.ui.base.repository.healthy.PressureRepository;
import com.qcwireless.smart.ui.base.repository.healthy.SleepDetailRepository;
import com.qcwireless.smart.ui.base.repository.healthy.SportPlusRepository;
import com.qcwireless.smart.ui.base.repository.healthy.StepDetailRepository;
import com.qcwireless.smart.ui.base.repository.healthy.StepHistoryRepository;
import com.qcwireless.smart.ui.base.repository.healthy.TemperatureRepository;
import com.qcwireless.smart.ui.base.repository.mine.FeedbackRepository;
import com.qcwireless.smart.ui.base.repository.mine.FindPwdRepository;
import com.qcwireless.smart.ui.base.repository.mine.LoginRepository;
import com.qcwireless.smart.ui.base.repository.mine.RegisterRepository;
import com.qcwireless.smart.ui.base.repository.mine.UserProfileRepository;
import com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository;
import com.qcwireless.smart.ui.base.repository.ws.WebsocketRepository;
import com.qcwireless.smart.ui.device.connect.DeviceBindViewModel;
import com.qcwireless.smart.ui.device.contact.vm.ContactViewModel;
import com.qcwireless.smart.ui.device.dfu.vm.DeviceFirmwareUpdateViewModel;
import com.qcwireless.smart.ui.device.dfu.vm.WatchFileDismissViewModel;
import com.qcwireless.smart.ui.device.disturb.DisturbViewModel;
import com.qcwireless.smart.ui.device.ebook.vm.EbookManagerViewModel;
import com.qcwireless.smart.ui.device.ebook.vm.EbookSelectViewModel;
import com.qcwireless.smart.ui.device.heart.HeartDetectionViewModel;
import com.qcwireless.smart.ui.device.more.MoreSettingViewModel;
import com.qcwireless.smart.ui.device.music.vm.MusicManagerViewModel;
import com.qcwireless.smart.ui.device.music.vm.MusicSelectViewModel;
import com.qcwireless.smart.ui.device.music.vm.MyMusicListViewModel;
import com.qcwireless.smart.ui.device.push.MessagePushRepository;
import com.qcwireless.smart.ui.device.push.msg.MessagePushViewModel;
import com.qcwireless.smart.ui.device.push.msg.OtherSoftwareViewModel;
import com.qcwireless.smart.ui.device.remind.AiReminderViewModel;
import com.qcwireless.smart.ui.device.remind.drink.DrinkViewModel;
import com.qcwireless.smart.ui.device.remind.longsit.LongSitViewModel;
import com.qcwireless.smart.ui.device.vm.DeviceSettingViewModel;
import com.qcwireless.smart.ui.device.vm.DeviceViewModel;
import com.qcwireless.smart.ui.friends.vm.FriendsRankingVM;
import com.qcwireless.smart.ui.friends.vm.FriendsRepository;
import com.qcwireless.smart.ui.friends.vm.LoverInviteVM;
import com.qcwireless.smart.ui.friends.vm.LoverRepository;
import com.qcwireless.smart.ui.friends.vm.LoverSpaceVM;
import com.qcwireless.smart.ui.friends.vm.PushViewModel;
import com.qcwireless.smart.ui.home.bloodoxgen.BloodOxygenViewModel;
import com.qcwireless.smart.ui.home.bloodsugar.BloodSugarActivityViewModel;
import com.qcwireless.smart.ui.home.bp.BloodPressureViewModel;
import com.qcwireless.smart.ui.home.ecg.EcgViewModel;
import com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel;
import com.qcwireless.smart.ui.home.heart.HeartActivityViewModel;
import com.qcwireless.smart.ui.home.heart.HrvActivityViewModel;
import com.qcwireless.smart.ui.home.menstruation.MenstruationViewModel;
import com.qcwireless.smart.ui.home.muslim.day.DayMuslimFragmentViewModel;
import com.qcwireless.smart.ui.home.muslim.month.MonthMuslimFragmentViewModel;
import com.qcwireless.smart.ui.home.muslim.vm.CustomerPraiseVM;
import com.qcwireless.smart.ui.home.muslim.vm.MuslimViewModel;
import com.qcwireless.smart.ui.home.onekey.OneKeyCheckViewModel;
import com.qcwireless.smart.ui.home.pressure.day.DayPressureFragmentViewModel;
import com.qcwireless.smart.ui.home.pressure.month.MonthPressureFragmentViewModel;
import com.qcwireless.smart.ui.home.pressure.week.WeekPressureFragmentViewModel;
import com.qcwireless.smart.ui.home.sleep.day.DaySleepFragmentViewModel;
import com.qcwireless.smart.ui.home.sleep.month.MonthSleepFragmentViewModel;
import com.qcwireless.smart.ui.home.sleep.week.WeekSleepFragmentViewModel;
import com.qcwireless.smart.ui.home.sport.day.DaySportFragmentViewModel;
import com.qcwireless.smart.ui.home.sport.month.MonthSportFragmentViewModel;
import com.qcwireless.smart.ui.home.sport.vm.SportDetailViewModel;
import com.qcwireless.smart.ui.home.sport.week.WeekSportViewModel;
import com.qcwireless.smart.ui.home.step.day.DayStepFragmentViewModel;
import com.qcwireless.smart.ui.home.step.month.MonthStepFragmentViewModel;
import com.qcwireless.smart.ui.home.step.week.WeekStepFragmentViewModel;
import com.qcwireless.smart.ui.home.temperature.vm.TemperatureViewModel;
import com.qcwireless.smart.ui.mine.ai_analysis.vm.AiHealthViewModel;
import com.qcwireless.smart.ui.mine.feedback.FeedbackViewModel;
import com.qcwireless.smart.ui.mine.findpwd.ForgetPwdViewModel;
import com.qcwireless.smart.ui.mine.goal.GoalSettingViewModel;
import com.qcwireless.smart.ui.mine.login.LoginViewModel;
import com.qcwireless.smart.ui.mine.register.RegisterViewModel;
import com.qcwireless.smart.ui.mine.skin.SkinSelectViewModel;
import com.qcwireless.smart.ui.mine.ucenter.FirstProfileViewModel;
import com.qcwireless.smart.ui.mine.ucenter.UserProfileViewModel;
import com.qcwireless.smart.ui.plate.diy.DiyWatchFaceViewModel;
import com.qcwireless.smart.ui.plate.market.WatchFaceInstallViewModel;
import com.qcwireless.smart.ui.plate.market.WatchMarketFragmentViewModel;
import com.qcwireless.smart.ui.plate.vm.PlateFragmentViewModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;
import org.koin.androidx.viewmodel.dsl.ModuleExtKt;
import org.koin.core.definition.BeanDefinition;
import org.koin.core.definition.DefinitionFactory;
import org.koin.core.definition.Kind;
import org.koin.core.definition.Options;
import org.koin.core.module.Module;
import org.koin.core.parameter.DefinitionParameters;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;
import org.koin.dsl.ModuleKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0006\"\u0017\u0010\u0005\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0003\u0010\u0004\"\u0017\u0010\b\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0002\u001a\u0004\b\u0007\u0010\u0004\"\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00000\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lorg/koin/core/module/Module;", "a", "Lorg/koin/core/module/Module;", "getViewModelModule", "()Lorg/koin/core/module/Module;", "viewModelModule", "b", "getRepositoryModule", "repositoryModule", "", "c", "Ljava/util/List;", "getAppModule", "()Ljava/util/List;", "appModule", "app_QRingRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class KoinModuleKt {
    public static final Module a;
    public static final Module b;
    public static final List c;

    static {
        Module moduleModule$default = ModuleKt.module$default(false, false, new Function1<Module, Unit>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$viewModelModule$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Module module) {
                invoke2(module);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull Module module) {
                Intrinsics.checkNotNullParameter(module, "$this$module");
                AnonymousClass1 anonymousClass1 = new Function2<Scope, DefinitionParameters, DeviceBindViewModel>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$viewModelModule$1.1
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final DeviceBindViewModel invoke(@NotNull Scope viewModel, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new DeviceBindViewModel((DeviceBindRepository) viewModel.get(Reflection.getOrCreateKotlinClass(DeviceBindRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null));
                    }
                };
                DefinitionFactory definitionFactory = DefinitionFactory.a;
                Kind kind = Kind.Factory;
                BeanDefinition beanDefinition = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(DeviceBindViewModel.class));
                beanDefinition.setDefinition(anonymousClass1);
                beanDefinition.setKind(kind);
                module.declareDefinition(beanDefinition, new Options(false, false, 1, null));
                ModuleExtKt.setIsViewModel(beanDefinition);
                AnonymousClass2 anonymousClass2 = new Function2<Scope, DefinitionParameters, LoginViewModel>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$viewModelModule$1.2
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final LoginViewModel invoke(@NotNull Scope viewModel, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new LoginViewModel((LoginRepository) viewModel.get(Reflection.getOrCreateKotlinClass(LoginRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null), (UserProfileRepository) viewModel.get(Reflection.getOrCreateKotlinClass(UserProfileRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null));
                    }
                };
                BeanDefinition beanDefinition2 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(LoginViewModel.class));
                beanDefinition2.setDefinition(anonymousClass2);
                beanDefinition2.setKind(kind);
                module.declareDefinition(beanDefinition2, new Options(false, false, 1, null));
                ModuleExtKt.setIsViewModel(beanDefinition2);
                AnonymousClass3 anonymousClass3 = new Function2<Scope, DefinitionParameters, HeartDetectionViewModel>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$viewModelModule$1.3
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final HeartDetectionViewModel invoke(@NotNull Scope viewModel, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new HeartDetectionViewModel((DeviceSettingRepository) viewModel.get(Reflection.getOrCreateKotlinClass(DeviceSettingRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null));
                    }
                };
                BeanDefinition beanDefinition3 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(HeartDetectionViewModel.class));
                beanDefinition3.setDefinition(anonymousClass3);
                beanDefinition3.setKind(kind);
                module.declareDefinition(beanDefinition3, new Options(false, false, 1, null));
                ModuleExtKt.setIsViewModel(beanDefinition3);
                AnonymousClass4 anonymousClass4 = new Function2<Scope, DefinitionParameters, LongSitViewModel>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$viewModelModule$1.4
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final LongSitViewModel invoke(@NotNull Scope viewModel, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new LongSitViewModel((DeviceSettingRepository) viewModel.get(Reflection.getOrCreateKotlinClass(DeviceSettingRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null));
                    }
                };
                BeanDefinition beanDefinition4 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(LongSitViewModel.class));
                beanDefinition4.setDefinition(anonymousClass4);
                beanDefinition4.setKind(kind);
                module.declareDefinition(beanDefinition4, new Options(false, false, 1, null));
                ModuleExtKt.setIsViewModel(beanDefinition4);
                AnonymousClass5 anonymousClass5 = new Function2<Scope, DefinitionParameters, RegisterViewModel>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$viewModelModule$1.5
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final RegisterViewModel invoke(@NotNull Scope viewModel, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new RegisterViewModel((RegisterRepository) viewModel.get(Reflection.getOrCreateKotlinClass(RegisterRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null), (UserProfileRepository) viewModel.get(Reflection.getOrCreateKotlinClass(UserProfileRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null));
                    }
                };
                BeanDefinition beanDefinition5 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(RegisterViewModel.class));
                beanDefinition5.setDefinition(anonymousClass5);
                beanDefinition5.setKind(kind);
                module.declareDefinition(beanDefinition5, new Options(false, false, 1, null));
                ModuleExtKt.setIsViewModel(beanDefinition5);
                AnonymousClass6 anonymousClass6 = new Function2<Scope, DefinitionParameters, HealthyViewModel>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$viewModelModule$1.6
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final HealthyViewModel invoke(@NotNull Scope viewModel, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new HealthyViewModel((HealthyRepository) viewModel.get(Reflection.getOrCreateKotlinClass(HealthyRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null), (StepDetailRepository) viewModel.get(Reflection.getOrCreateKotlinClass(StepDetailRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null), (SleepDetailRepository) viewModel.get(Reflection.getOrCreateKotlinClass(SleepDetailRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null), (HeartRateDetailRepository) viewModel.get(Reflection.getOrCreateKotlinClass(HeartRateDetailRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null), (SportPlusRepository) viewModel.get(Reflection.getOrCreateKotlinClass(SportPlusRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null), (WatchFaceRepository) viewModel.get(Reflection.getOrCreateKotlinClass(WatchFaceRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null), (BloodPressureRepository) viewModel.get(Reflection.getOrCreateKotlinClass(BloodPressureRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null), (BloodOxygenRepository) viewModel.get(Reflection.getOrCreateKotlinClass(BloodOxygenRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null), (TemperatureRepository) viewModel.get(Reflection.getOrCreateKotlinClass(TemperatureRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null), (BloodSugarRepository) viewModel.get(Reflection.getOrCreateKotlinClass(BloodSugarRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null), (PressureRepository) viewModel.get(Reflection.getOrCreateKotlinClass(PressureRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null), (HRVRepository) viewModel.get(Reflection.getOrCreateKotlinClass(HRVRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null), (MuslimRepository) viewModel.get(Reflection.getOrCreateKotlinClass(MuslimRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null), (MuslimV2Repository) viewModel.get(Reflection.getOrCreateKotlinClass(MuslimV2Repository.class), (Qualifier) null, (Function0<DefinitionParameters>) null), (FriendsRepository) viewModel.get(Reflection.getOrCreateKotlinClass(FriendsRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null), (DeviceSettingRepository) viewModel.get(Reflection.getOrCreateKotlinClass(DeviceSettingRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null), (LoverRepository) viewModel.get(Reflection.getOrCreateKotlinClass(LoverRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null));
                    }
                };
                BeanDefinition beanDefinition6 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(HealthyViewModel.class));
                beanDefinition6.setDefinition(anonymousClass6);
                beanDefinition6.setKind(kind);
                module.declareDefinition(beanDefinition6, new Options(false, false, 1, null));
                ModuleExtKt.setIsViewModel(beanDefinition6);
                AnonymousClass7 anonymousClass7 = new Function2<Scope, DefinitionParameters, DeviceViewModel>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$viewModelModule$1.7
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final DeviceViewModel invoke(@NotNull Scope viewModel, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new DeviceViewModel((DeviceSettingRepository) viewModel.get(Reflection.getOrCreateKotlinClass(DeviceSettingRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null));
                    }
                };
                BeanDefinition beanDefinition7 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(DeviceViewModel.class));
                beanDefinition7.setDefinition(anonymousClass7);
                beanDefinition7.setKind(kind);
                module.declareDefinition(beanDefinition7, new Options(false, false, 1, null));
                ModuleExtKt.setIsViewModel(beanDefinition7);
                AnonymousClass8 anonymousClass8 = new Function2<Scope, DefinitionParameters, DisturbViewModel>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$viewModelModule$1.8
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final DisturbViewModel invoke(@NotNull Scope viewModel, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new DisturbViewModel((DeviceSettingRepository) viewModel.get(Reflection.getOrCreateKotlinClass(DeviceSettingRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null));
                    }
                };
                BeanDefinition beanDefinition8 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(DisturbViewModel.class));
                beanDefinition8.setDefinition(anonymousClass8);
                beanDefinition8.setKind(kind);
                module.declareDefinition(beanDefinition8, new Options(false, false, 1, null));
                ModuleExtKt.setIsViewModel(beanDefinition8);
                AnonymousClass9 anonymousClass9 = new Function2<Scope, DefinitionParameters, DeviceSettingViewModel>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$viewModelModule$1.9
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final DeviceSettingViewModel invoke(@NotNull Scope viewModel, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new DeviceSettingViewModel((DeviceSettingRepository) viewModel.get(Reflection.getOrCreateKotlinClass(DeviceSettingRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null));
                    }
                };
                BeanDefinition beanDefinition9 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(DeviceSettingViewModel.class));
                beanDefinition9.setDefinition(anonymousClass9);
                beanDefinition9.setKind(kind);
                module.declareDefinition(beanDefinition9, new Options(false, false, 1, null));
                ModuleExtKt.setIsViewModel(beanDefinition9);
                AnonymousClass10 anonymousClass10 = new Function2<Scope, DefinitionParameters, AiReminderViewModel>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$viewModelModule$1.10
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final AiReminderViewModel invoke(@NotNull Scope viewModel, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new AiReminderViewModel((DeviceSettingRepository) viewModel.get(Reflection.getOrCreateKotlinClass(DeviceSettingRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null));
                    }
                };
                BeanDefinition beanDefinition10 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(AiReminderViewModel.class));
                beanDefinition10.setDefinition(anonymousClass10);
                beanDefinition10.setKind(kind);
                module.declareDefinition(beanDefinition10, new Options(false, false, 1, null));
                ModuleExtKt.setIsViewModel(beanDefinition10);
                AnonymousClass11 anonymousClass11 = new Function2<Scope, DefinitionParameters, MoreSettingViewModel>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$viewModelModule$1.11
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final MoreSettingViewModel invoke(@NotNull Scope viewModel, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new MoreSettingViewModel((DeviceSettingRepository) viewModel.get(Reflection.getOrCreateKotlinClass(DeviceSettingRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null));
                    }
                };
                BeanDefinition beanDefinition11 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(MoreSettingViewModel.class));
                beanDefinition11.setDefinition(anonymousClass11);
                beanDefinition11.setKind(kind);
                module.declareDefinition(beanDefinition11, new Options(false, false, 1, null));
                ModuleExtKt.setIsViewModel(beanDefinition11);
                AnonymousClass12 anonymousClass12 = new Function2<Scope, DefinitionParameters, DrinkViewModel>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$viewModelModule$1.12
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final DrinkViewModel invoke(@NotNull Scope viewModel, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new DrinkViewModel((DeviceSettingRepository) viewModel.get(Reflection.getOrCreateKotlinClass(DeviceSettingRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null));
                    }
                };
                BeanDefinition beanDefinition12 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(DrinkViewModel.class));
                beanDefinition12.setDefinition(anonymousClass12);
                beanDefinition12.setKind(kind);
                module.declareDefinition(beanDefinition12, new Options(false, false, 1, null));
                ModuleExtKt.setIsViewModel(beanDefinition12);
                AnonymousClass13 anonymousClass13 = new Function2<Scope, DefinitionParameters, WeekSportViewModel>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$viewModelModule$1.13
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final WeekSportViewModel invoke(@NotNull Scope viewModel, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new WeekSportViewModel((SportPlusRepository) viewModel.get(Reflection.getOrCreateKotlinClass(SportPlusRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null));
                    }
                };
                BeanDefinition beanDefinition13 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(WeekSportViewModel.class));
                beanDefinition13.setDefinition(anonymousClass13);
                beanDefinition13.setKind(kind);
                module.declareDefinition(beanDefinition13, new Options(false, false, 1, null));
                ModuleExtKt.setIsViewModel(beanDefinition13);
                AnonymousClass14 anonymousClass14 = new Function2<Scope, DefinitionParameters, UserProfileViewModel>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$viewModelModule$1.14
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final UserProfileViewModel invoke(@NotNull Scope viewModel, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new UserProfileViewModel((UserProfileRepository) viewModel.get(Reflection.getOrCreateKotlinClass(UserProfileRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null), (DeviceSettingRepository) viewModel.get(Reflection.getOrCreateKotlinClass(DeviceSettingRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null));
                    }
                };
                BeanDefinition beanDefinition14 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(UserProfileViewModel.class));
                beanDefinition14.setDefinition(anonymousClass14);
                beanDefinition14.setKind(kind);
                module.declareDefinition(beanDefinition14, new Options(false, false, 1, null));
                ModuleExtKt.setIsViewModel(beanDefinition14);
                AnonymousClass15 anonymousClass15 = new Function2<Scope, DefinitionParameters, PlateFragmentViewModel>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$viewModelModule$1.15
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final PlateFragmentViewModel invoke(@NotNull Scope viewModel, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new PlateFragmentViewModel((WatchFaceRepository) viewModel.get(Reflection.getOrCreateKotlinClass(WatchFaceRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null));
                    }
                };
                BeanDefinition beanDefinition15 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(PlateFragmentViewModel.class));
                beanDefinition15.setDefinition(anonymousClass15);
                beanDefinition15.setKind(kind);
                module.declareDefinition(beanDefinition15, new Options(false, false, 1, null));
                ModuleExtKt.setIsViewModel(beanDefinition15);
                AnonymousClass16 anonymousClass16 = new Function2<Scope, DefinitionParameters, DayStepFragmentViewModel>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$viewModelModule$1.16
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final DayStepFragmentViewModel invoke(@NotNull Scope viewModel, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new DayStepFragmentViewModel((StepDetailRepository) viewModel.get(Reflection.getOrCreateKotlinClass(StepDetailRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null));
                    }
                };
                BeanDefinition beanDefinition16 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(DayStepFragmentViewModel.class));
                beanDefinition16.setDefinition(anonymousClass16);
                beanDefinition16.setKind(kind);
                module.declareDefinition(beanDefinition16, new Options(false, false, 1, null));
                ModuleExtKt.setIsViewModel(beanDefinition16);
                AnonymousClass17 anonymousClass17 = new Function2<Scope, DefinitionParameters, WeekStepFragmentViewModel>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$viewModelModule$1.17
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final WeekStepFragmentViewModel invoke(@NotNull Scope viewModel, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new WeekStepFragmentViewModel((StepHistoryRepository) viewModel.get(Reflection.getOrCreateKotlinClass(StepHistoryRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null));
                    }
                };
                BeanDefinition beanDefinition17 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(WeekStepFragmentViewModel.class));
                beanDefinition17.setDefinition(anonymousClass17);
                beanDefinition17.setKind(kind);
                module.declareDefinition(beanDefinition17, new Options(false, false, 1, null));
                ModuleExtKt.setIsViewModel(beanDefinition17);
                AnonymousClass18 anonymousClass18 = new Function2<Scope, DefinitionParameters, MonthStepFragmentViewModel>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$viewModelModule$1.18
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final MonthStepFragmentViewModel invoke(@NotNull Scope viewModel, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new MonthStepFragmentViewModel((StepHistoryRepository) viewModel.get(Reflection.getOrCreateKotlinClass(StepHistoryRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null));
                    }
                };
                BeanDefinition beanDefinition18 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(MonthStepFragmentViewModel.class));
                beanDefinition18.setDefinition(anonymousClass18);
                beanDefinition18.setKind(kind);
                module.declareDefinition(beanDefinition18, new Options(false, false, 1, null));
                ModuleExtKt.setIsViewModel(beanDefinition18);
                AnonymousClass19 anonymousClass19 = new Function2<Scope, DefinitionParameters, DaySleepFragmentViewModel>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$viewModelModule$1.19
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final DaySleepFragmentViewModel invoke(@NotNull Scope viewModel, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new DaySleepFragmentViewModel((SleepDetailRepository) viewModel.get(Reflection.getOrCreateKotlinClass(SleepDetailRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null));
                    }
                };
                BeanDefinition beanDefinition19 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(DaySleepFragmentViewModel.class));
                beanDefinition19.setDefinition(anonymousClass19);
                beanDefinition19.setKind(kind);
                module.declareDefinition(beanDefinition19, new Options(false, false, 1, null));
                ModuleExtKt.setIsViewModel(beanDefinition19);
                AnonymousClass20 anonymousClass20 = new Function2<Scope, DefinitionParameters, WeekSleepFragmentViewModel>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$viewModelModule$1.20
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final WeekSleepFragmentViewModel invoke(@NotNull Scope viewModel, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new WeekSleepFragmentViewModel((SleepDetailRepository) viewModel.get(Reflection.getOrCreateKotlinClass(SleepDetailRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null));
                    }
                };
                BeanDefinition beanDefinition20 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(WeekSleepFragmentViewModel.class));
                beanDefinition20.setDefinition(anonymousClass20);
                beanDefinition20.setKind(kind);
                module.declareDefinition(beanDefinition20, new Options(false, false, 1, null));
                ModuleExtKt.setIsViewModel(beanDefinition20);
                AnonymousClass21 anonymousClass21 = new Function2<Scope, DefinitionParameters, MonthSleepFragmentViewModel>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$viewModelModule$1.21
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final MonthSleepFragmentViewModel invoke(@NotNull Scope viewModel, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new MonthSleepFragmentViewModel((SleepDetailRepository) viewModel.get(Reflection.getOrCreateKotlinClass(SleepDetailRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null));
                    }
                };
                BeanDefinition beanDefinition21 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(MonthSleepFragmentViewModel.class));
                beanDefinition21.setDefinition(anonymousClass21);
                beanDefinition21.setKind(kind);
                module.declareDefinition(beanDefinition21, new Options(false, false, 1, null));
                ModuleExtKt.setIsViewModel(beanDefinition21);
                AnonymousClass22 anonymousClass22 = new Function2<Scope, DefinitionParameters, HeartActivityViewModel>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$viewModelModule$1.22
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final HeartActivityViewModel invoke(@NotNull Scope viewModel, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new HeartActivityViewModel((HeartRateDetailRepository) viewModel.get(Reflection.getOrCreateKotlinClass(HeartRateDetailRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null), (UserProfileRepository) viewModel.get(Reflection.getOrCreateKotlinClass(UserProfileRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null), (DeviceSettingRepository) viewModel.get(Reflection.getOrCreateKotlinClass(DeviceSettingRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null));
                    }
                };
                BeanDefinition beanDefinition22 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(HeartActivityViewModel.class));
                beanDefinition22.setDefinition(anonymousClass22);
                beanDefinition22.setKind(kind);
                module.declareDefinition(beanDefinition22, new Options(false, false, 1, null));
                ModuleExtKt.setIsViewModel(beanDefinition22);
                AnonymousClass23 anonymousClass23 = new Function2<Scope, DefinitionParameters, MonthSportFragmentViewModel>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$viewModelModule$1.23
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final MonthSportFragmentViewModel invoke(@NotNull Scope viewModel, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new MonthSportFragmentViewModel((SportPlusRepository) viewModel.get(Reflection.getOrCreateKotlinClass(SportPlusRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null));
                    }
                };
                BeanDefinition beanDefinition23 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(MonthSportFragmentViewModel.class));
                beanDefinition23.setDefinition(anonymousClass23);
                beanDefinition23.setKind(kind);
                module.declareDefinition(beanDefinition23, new Options(false, false, 1, null));
                ModuleExtKt.setIsViewModel(beanDefinition23);
                AnonymousClass24 anonymousClass24 = new Function2<Scope, DefinitionParameters, DaySportFragmentViewModel>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$viewModelModule$1.24
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final DaySportFragmentViewModel invoke(@NotNull Scope viewModel, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new DaySportFragmentViewModel((SportPlusRepository) viewModel.get(Reflection.getOrCreateKotlinClass(SportPlusRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null));
                    }
                };
                BeanDefinition beanDefinition24 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(DaySportFragmentViewModel.class));
                beanDefinition24.setDefinition(anonymousClass24);
                beanDefinition24.setKind(kind);
                module.declareDefinition(beanDefinition24, new Options(false, false, 1, null));
                ModuleExtKt.setIsViewModel(beanDefinition24);
                AnonymousClass25 anonymousClass25 = new Function2<Scope, DefinitionParameters, GoalSettingViewModel>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$viewModelModule$1.25
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final GoalSettingViewModel invoke(@NotNull Scope viewModel, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new GoalSettingViewModel((UserProfileRepository) viewModel.get(Reflection.getOrCreateKotlinClass(UserProfileRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null));
                    }
                };
                BeanDefinition beanDefinition25 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(GoalSettingViewModel.class));
                beanDefinition25.setDefinition(anonymousClass25);
                beanDefinition25.setKind(kind);
                module.declareDefinition(beanDefinition25, new Options(false, false, 1, null));
                ModuleExtKt.setIsViewModel(beanDefinition25);
                AnonymousClass26 anonymousClass26 = new Function2<Scope, DefinitionParameters, MenstruationViewModel>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$viewModelModule$1.26
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final MenstruationViewModel invoke(@NotNull Scope viewModel, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new MenstruationViewModel((MenstruationRepository) viewModel.get(Reflection.getOrCreateKotlinClass(MenstruationRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null));
                    }
                };
                BeanDefinition beanDefinition26 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(MenstruationViewModel.class));
                beanDefinition26.setDefinition(anonymousClass26);
                beanDefinition26.setKind(kind);
                module.declareDefinition(beanDefinition26, new Options(false, false, 1, null));
                ModuleExtKt.setIsViewModel(beanDefinition26);
                AnonymousClass27 anonymousClass27 = new Function2<Scope, DefinitionParameters, ForgetPwdViewModel>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$viewModelModule$1.27
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final ForgetPwdViewModel invoke(@NotNull Scope viewModel, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new ForgetPwdViewModel((FindPwdRepository) viewModel.get(Reflection.getOrCreateKotlinClass(FindPwdRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null));
                    }
                };
                BeanDefinition beanDefinition27 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(ForgetPwdViewModel.class));
                beanDefinition27.setDefinition(anonymousClass27);
                beanDefinition27.setKind(kind);
                module.declareDefinition(beanDefinition27, new Options(false, false, 1, null));
                ModuleExtKt.setIsViewModel(beanDefinition27);
                AnonymousClass28 anonymousClass28 = new Function2<Scope, DefinitionParameters, WatchFileDismissViewModel>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$viewModelModule$1.28
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final WatchFileDismissViewModel invoke(@NotNull Scope viewModel, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new WatchFileDismissViewModel((OTARepository) viewModel.get(Reflection.getOrCreateKotlinClass(OTARepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null));
                    }
                };
                BeanDefinition beanDefinition28 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(WatchFileDismissViewModel.class));
                beanDefinition28.setDefinition(anonymousClass28);
                beanDefinition28.setKind(kind);
                module.declareDefinition(beanDefinition28, new Options(false, false, 1, null));
                ModuleExtKt.setIsViewModel(beanDefinition28);
                AnonymousClass29 anonymousClass29 = new Function2<Scope, DefinitionParameters, DeviceFirmwareUpdateViewModel>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$viewModelModule$1.29
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final DeviceFirmwareUpdateViewModel invoke(@NotNull Scope viewModel, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new DeviceFirmwareUpdateViewModel((OTARepository) viewModel.get(Reflection.getOrCreateKotlinClass(OTARepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null));
                    }
                };
                BeanDefinition beanDefinition29 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(DeviceFirmwareUpdateViewModel.class));
                beanDefinition29.setDefinition(anonymousClass29);
                beanDefinition29.setKind(kind);
                module.declareDefinition(beanDefinition29, new Options(false, false, 1, null));
                ModuleExtKt.setIsViewModel(beanDefinition29);
                AnonymousClass30 anonymousClass30 = new Function2<Scope, DefinitionParameters, DiyWatchFaceViewModel>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$viewModelModule$1.30
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final DiyWatchFaceViewModel invoke(@NotNull Scope viewModel, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new DiyWatchFaceViewModel((WatchFaceRepository) viewModel.get(Reflection.getOrCreateKotlinClass(WatchFaceRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null));
                    }
                };
                BeanDefinition beanDefinition30 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(DiyWatchFaceViewModel.class));
                beanDefinition30.setDefinition(anonymousClass30);
                beanDefinition30.setKind(kind);
                module.declareDefinition(beanDefinition30, new Options(false, false, 1, null));
                ModuleExtKt.setIsViewModel(beanDefinition30);
                AnonymousClass31 anonymousClass31 = new Function2<Scope, DefinitionParameters, SkinSelectViewModel>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$viewModelModule$1.31
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final SkinSelectViewModel invoke(@NotNull Scope viewModel, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new SkinSelectViewModel();
                    }
                };
                BeanDefinition beanDefinition31 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(SkinSelectViewModel.class));
                beanDefinition31.setDefinition(anonymousClass31);
                beanDefinition31.setKind(kind);
                module.declareDefinition(beanDefinition31, new Options(false, false, 1, null));
                ModuleExtKt.setIsViewModel(beanDefinition31);
                AnonymousClass32 anonymousClass32 = new Function2<Scope, DefinitionParameters, BloodPressureViewModel>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$viewModelModule$1.32
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final BloodPressureViewModel invoke(@NotNull Scope viewModel, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new BloodPressureViewModel((BloodPressureRepository) viewModel.get(Reflection.getOrCreateKotlinClass(BloodPressureRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null), (DeviceSettingRepository) viewModel.get(Reflection.getOrCreateKotlinClass(DeviceSettingRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null));
                    }
                };
                BeanDefinition beanDefinition32 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(BloodPressureViewModel.class));
                beanDefinition32.setDefinition(anonymousClass32);
                beanDefinition32.setKind(kind);
                module.declareDefinition(beanDefinition32, new Options(false, false, 1, null));
                ModuleExtKt.setIsViewModel(beanDefinition32);
                AnonymousClass33 anonymousClass33 = new Function2<Scope, DefinitionParameters, BloodOxygenViewModel>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$viewModelModule$1.33
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final BloodOxygenViewModel invoke(@NotNull Scope viewModel, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new BloodOxygenViewModel((BloodOxygenRepository) viewModel.get(Reflection.getOrCreateKotlinClass(BloodOxygenRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null), (DeviceSettingRepository) viewModel.get(Reflection.getOrCreateKotlinClass(DeviceSettingRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null));
                    }
                };
                BeanDefinition beanDefinition33 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(BloodOxygenViewModel.class));
                beanDefinition33.setDefinition(anonymousClass33);
                beanDefinition33.setKind(kind);
                module.declareDefinition(beanDefinition33, new Options(false, false, 1, null));
                ModuleExtKt.setIsViewModel(beanDefinition33);
                AnonymousClass34 anonymousClass34 = new Function2<Scope, DefinitionParameters, EcgViewModel>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$viewModelModule$1.34
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final EcgViewModel invoke(@NotNull Scope viewModel, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new EcgViewModel((EcgRepository) viewModel.get(Reflection.getOrCreateKotlinClass(EcgRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null));
                    }
                };
                BeanDefinition beanDefinition34 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(EcgViewModel.class));
                beanDefinition34.setDefinition(anonymousClass34);
                beanDefinition34.setKind(kind);
                module.declareDefinition(beanDefinition34, new Options(false, false, 1, null));
                ModuleExtKt.setIsViewModel(beanDefinition34);
                AnonymousClass35 anonymousClass35 = new Function2<Scope, DefinitionParameters, OneKeyCheckViewModel>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$viewModelModule$1.35
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final OneKeyCheckViewModel invoke(@NotNull Scope viewModel, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new OneKeyCheckViewModel((OneKeyCheckRepository) viewModel.get(Reflection.getOrCreateKotlinClass(OneKeyCheckRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null), (DeviceSettingRepository) viewModel.get(Reflection.getOrCreateKotlinClass(DeviceSettingRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null));
                    }
                };
                BeanDefinition beanDefinition35 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(OneKeyCheckViewModel.class));
                beanDefinition35.setDefinition(anonymousClass35);
                beanDefinition35.setKind(kind);
                module.declareDefinition(beanDefinition35, new Options(false, false, 1, null));
                ModuleExtKt.setIsViewModel(beanDefinition35);
                AnonymousClass36 anonymousClass36 = new Function2<Scope, DefinitionParameters, FeedbackViewModel>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$viewModelModule$1.36
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final FeedbackViewModel invoke(@NotNull Scope viewModel, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new FeedbackViewModel((FeedbackRepository) viewModel.get(Reflection.getOrCreateKotlinClass(FeedbackRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null));
                    }
                };
                BeanDefinition beanDefinition36 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(FeedbackViewModel.class));
                beanDefinition36.setDefinition(anonymousClass36);
                beanDefinition36.setKind(kind);
                module.declareDefinition(beanDefinition36, new Options(false, false, 1, null));
                ModuleExtKt.setIsViewModel(beanDefinition36);
                AnonymousClass37 anonymousClass37 = new Function2<Scope, DefinitionParameters, TemperatureViewModel>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$viewModelModule$1.37
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final TemperatureViewModel invoke(@NotNull Scope viewModel, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new TemperatureViewModel((TemperatureRepository) viewModel.get(Reflection.getOrCreateKotlinClass(TemperatureRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null));
                    }
                };
                BeanDefinition beanDefinition37 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(TemperatureViewModel.class));
                beanDefinition37.setDefinition(anonymousClass37);
                beanDefinition37.setKind(kind);
                module.declareDefinition(beanDefinition37, new Options(false, false, 1, null));
                ModuleExtKt.setIsViewModel(beanDefinition37);
                AnonymousClass38 anonymousClass38 = new Function2<Scope, DefinitionParameters, FirstProfileViewModel>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$viewModelModule$1.38
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final FirstProfileViewModel invoke(@NotNull Scope viewModel, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new FirstProfileViewModel((UserProfileRepository) viewModel.get(Reflection.getOrCreateKotlinClass(UserProfileRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null), (DeviceSettingRepository) viewModel.get(Reflection.getOrCreateKotlinClass(DeviceSettingRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null));
                    }
                };
                BeanDefinition beanDefinition38 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(FirstProfileViewModel.class));
                beanDefinition38.setDefinition(anonymousClass38);
                beanDefinition38.setKind(kind);
                module.declareDefinition(beanDefinition38, new Options(false, false, 1, null));
                ModuleExtKt.setIsViewModel(beanDefinition38);
                AnonymousClass39 anonymousClass39 = new Function2<Scope, DefinitionParameters, SportDetailViewModel>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$viewModelModule$1.39
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final SportDetailViewModel invoke(@NotNull Scope viewModel, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new SportDetailViewModel((SportPlusRepository) viewModel.get(Reflection.getOrCreateKotlinClass(SportPlusRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null), (UserProfileRepository) viewModel.get(Reflection.getOrCreateKotlinClass(UserProfileRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null));
                    }
                };
                BeanDefinition beanDefinition39 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(SportDetailViewModel.class));
                beanDefinition39.setDefinition(anonymousClass39);
                beanDefinition39.setKind(kind);
                module.declareDefinition(beanDefinition39, new Options(false, false, 1, null));
                ModuleExtKt.setIsViewModel(beanDefinition39);
                AnonymousClass40 anonymousClass40 = new Function2<Scope, DefinitionParameters, ContactViewModel>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$viewModelModule$1.40
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final ContactViewModel invoke(@NotNull Scope viewModel, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new ContactViewModel((ContactsRepository) viewModel.get(Reflection.getOrCreateKotlinClass(ContactsRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null), (DeviceSettingRepository) viewModel.get(Reflection.getOrCreateKotlinClass(DeviceSettingRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null));
                    }
                };
                BeanDefinition beanDefinition40 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(ContactViewModel.class));
                beanDefinition40.setDefinition(anonymousClass40);
                beanDefinition40.setKind(kind);
                module.declareDefinition(beanDefinition40, new Options(false, false, 1, null));
                ModuleExtKt.setIsViewModel(beanDefinition40);
                AnonymousClass41 anonymousClass41 = new Function2<Scope, DefinitionParameters, MusicSelectViewModel>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$viewModelModule$1.41
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final MusicSelectViewModel invoke(@NotNull Scope viewModel, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new MusicSelectViewModel((MusicRepository) viewModel.get(Reflection.getOrCreateKotlinClass(MusicRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null));
                    }
                };
                BeanDefinition beanDefinition41 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(MusicSelectViewModel.class));
                beanDefinition41.setDefinition(anonymousClass41);
                beanDefinition41.setKind(kind);
                module.declareDefinition(beanDefinition41, new Options(false, false, 1, null));
                ModuleExtKt.setIsViewModel(beanDefinition41);
                AnonymousClass42 anonymousClass42 = new Function2<Scope, DefinitionParameters, MusicManagerViewModel>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$viewModelModule$1.42
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final MusicManagerViewModel invoke(@NotNull Scope viewModel, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new MusicManagerViewModel((MusicRepository) viewModel.get(Reflection.getOrCreateKotlinClass(MusicRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null));
                    }
                };
                BeanDefinition beanDefinition42 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(MusicManagerViewModel.class));
                beanDefinition42.setDefinition(anonymousClass42);
                beanDefinition42.setKind(kind);
                module.declareDefinition(beanDefinition42, new Options(false, false, 1, null));
                ModuleExtKt.setIsViewModel(beanDefinition42);
                AnonymousClass43 anonymousClass43 = new Function2<Scope, DefinitionParameters, MyMusicListViewModel>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$viewModelModule$1.43
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final MyMusicListViewModel invoke(@NotNull Scope viewModel, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new MyMusicListViewModel((MusicRepository) viewModel.get(Reflection.getOrCreateKotlinClass(MusicRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null));
                    }
                };
                BeanDefinition beanDefinition43 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(MyMusicListViewModel.class));
                beanDefinition43.setDefinition(anonymousClass43);
                beanDefinition43.setKind(kind);
                module.declareDefinition(beanDefinition43, new Options(false, false, 1, null));
                ModuleExtKt.setIsViewModel(beanDefinition43);
                AnonymousClass44 anonymousClass44 = new Function2<Scope, DefinitionParameters, EbookSelectViewModel>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$viewModelModule$1.44
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final EbookSelectViewModel invoke(@NotNull Scope viewModel, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new EbookSelectViewModel((EbookRepository) viewModel.get(Reflection.getOrCreateKotlinClass(EbookRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null));
                    }
                };
                BeanDefinition beanDefinition44 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(EbookSelectViewModel.class));
                beanDefinition44.setDefinition(anonymousClass44);
                beanDefinition44.setKind(kind);
                module.declareDefinition(beanDefinition44, new Options(false, false, 1, null));
                ModuleExtKt.setIsViewModel(beanDefinition44);
                AnonymousClass45 anonymousClass45 = new Function2<Scope, DefinitionParameters, EbookManagerViewModel>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$viewModelModule$1.45
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final EbookManagerViewModel invoke(@NotNull Scope viewModel, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new EbookManagerViewModel((EbookRepository) viewModel.get(Reflection.getOrCreateKotlinClass(EbookRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null));
                    }
                };
                BeanDefinition beanDefinition45 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(EbookManagerViewModel.class));
                beanDefinition45.setDefinition(anonymousClass45);
                beanDefinition45.setKind(kind);
                module.declareDefinition(beanDefinition45, new Options(false, false, 1, null));
                ModuleExtKt.setIsViewModel(beanDefinition45);
                AnonymousClass46 anonymousClass46 = new Function2<Scope, DefinitionParameters, BloodSugarActivityViewModel>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$viewModelModule$1.46
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final BloodSugarActivityViewModel invoke(@NotNull Scope viewModel, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new BloodSugarActivityViewModel((BloodSugarRepository) viewModel.get(Reflection.getOrCreateKotlinClass(BloodSugarRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null));
                    }
                };
                BeanDefinition beanDefinition46 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(BloodSugarActivityViewModel.class));
                beanDefinition46.setDefinition(anonymousClass46);
                beanDefinition46.setKind(kind);
                module.declareDefinition(beanDefinition46, new Options(false, false, 1, null));
                ModuleExtKt.setIsViewModel(beanDefinition46);
                AnonymousClass47 anonymousClass47 = new Function2<Scope, DefinitionParameters, WatchFaceInstallViewModel>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$viewModelModule$1.47
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final WatchFaceInstallViewModel invoke(@NotNull Scope viewModel, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new WatchFaceInstallViewModel((WatchFaceRepository) viewModel.get(Reflection.getOrCreateKotlinClass(WatchFaceRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null));
                    }
                };
                BeanDefinition beanDefinition47 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(WatchFaceInstallViewModel.class));
                beanDefinition47.setDefinition(anonymousClass47);
                beanDefinition47.setKind(kind);
                module.declareDefinition(beanDefinition47, new Options(false, false, 1, null));
                ModuleExtKt.setIsViewModel(beanDefinition47);
                AnonymousClass48 anonymousClass48 = new Function2<Scope, DefinitionParameters, WatchMarketFragmentViewModel>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$viewModelModule$1.48
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final WatchMarketFragmentViewModel invoke(@NotNull Scope viewModel, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new WatchMarketFragmentViewModel((WatchFaceRepository) viewModel.get(Reflection.getOrCreateKotlinClass(WatchFaceRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null));
                    }
                };
                BeanDefinition beanDefinition48 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(WatchMarketFragmentViewModel.class));
                beanDefinition48.setDefinition(anonymousClass48);
                beanDefinition48.setKind(kind);
                module.declareDefinition(beanDefinition48, new Options(false, false, 1, null));
                ModuleExtKt.setIsViewModel(beanDefinition48);
                AnonymousClass49 anonymousClass49 = new Function2<Scope, DefinitionParameters, DayPressureFragmentViewModel>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$viewModelModule$1.49
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final DayPressureFragmentViewModel invoke(@NotNull Scope viewModel, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new DayPressureFragmentViewModel((PressureRepository) viewModel.get(Reflection.getOrCreateKotlinClass(PressureRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null));
                    }
                };
                BeanDefinition beanDefinition49 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(DayPressureFragmentViewModel.class));
                beanDefinition49.setDefinition(anonymousClass49);
                beanDefinition49.setKind(kind);
                module.declareDefinition(beanDefinition49, new Options(false, false, 1, null));
                ModuleExtKt.setIsViewModel(beanDefinition49);
                AnonymousClass50 anonymousClass50 = new Function2<Scope, DefinitionParameters, WeekPressureFragmentViewModel>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$viewModelModule$1.50
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final WeekPressureFragmentViewModel invoke(@NotNull Scope viewModel, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new WeekPressureFragmentViewModel((PressureRepository) viewModel.get(Reflection.getOrCreateKotlinClass(PressureRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null));
                    }
                };
                BeanDefinition beanDefinition50 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(WeekPressureFragmentViewModel.class));
                beanDefinition50.setDefinition(anonymousClass50);
                beanDefinition50.setKind(kind);
                module.declareDefinition(beanDefinition50, new Options(false, false, 1, null));
                ModuleExtKt.setIsViewModel(beanDefinition50);
                AnonymousClass51 anonymousClass51 = new Function2<Scope, DefinitionParameters, MonthPressureFragmentViewModel>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$viewModelModule$1.51
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final MonthPressureFragmentViewModel invoke(@NotNull Scope viewModel, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new MonthPressureFragmentViewModel((PressureRepository) viewModel.get(Reflection.getOrCreateKotlinClass(PressureRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null));
                    }
                };
                BeanDefinition beanDefinition51 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(MonthPressureFragmentViewModel.class));
                beanDefinition51.setDefinition(anonymousClass51);
                beanDefinition51.setKind(kind);
                module.declareDefinition(beanDefinition51, new Options(false, false, 1, null));
                ModuleExtKt.setIsViewModel(beanDefinition51);
                AnonymousClass52 anonymousClass52 = new Function2<Scope, DefinitionParameters, HrvActivityViewModel>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$viewModelModule$1.52
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final HrvActivityViewModel invoke(@NotNull Scope viewModel, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new HrvActivityViewModel((HRVRepository) viewModel.get(Reflection.getOrCreateKotlinClass(HRVRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null));
                    }
                };
                BeanDefinition beanDefinition52 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(HrvActivityViewModel.class));
                beanDefinition52.setDefinition(anonymousClass52);
                beanDefinition52.setKind(kind);
                module.declareDefinition(beanDefinition52, new Options(false, false, 1, null));
                ModuleExtKt.setIsViewModel(beanDefinition52);
                AnonymousClass53 anonymousClass53 = new Function2<Scope, DefinitionParameters, MessagePushViewModel>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$viewModelModule$1.53
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final MessagePushViewModel invoke(@NotNull Scope viewModel, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new MessagePushViewModel((MessagePushRepository) viewModel.get(Reflection.getOrCreateKotlinClass(MessagePushRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null), (DeviceSettingRepository) viewModel.get(Reflection.getOrCreateKotlinClass(DeviceSettingRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null));
                    }
                };
                BeanDefinition beanDefinition53 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(MessagePushViewModel.class));
                beanDefinition53.setDefinition(anonymousClass53);
                beanDefinition53.setKind(kind);
                module.declareDefinition(beanDefinition53, new Options(false, false, 1, null));
                ModuleExtKt.setIsViewModel(beanDefinition53);
                AnonymousClass54 anonymousClass54 = new Function2<Scope, DefinitionParameters, OtherSoftwareViewModel>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$viewModelModule$1.54
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final OtherSoftwareViewModel invoke(@NotNull Scope viewModel, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new OtherSoftwareViewModel((MessagePushRepository) viewModel.get(Reflection.getOrCreateKotlinClass(MessagePushRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null));
                    }
                };
                BeanDefinition beanDefinition54 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(OtherSoftwareViewModel.class));
                beanDefinition54.setDefinition(anonymousClass54);
                beanDefinition54.setKind(kind);
                module.declareDefinition(beanDefinition54, new Options(false, false, 1, null));
                ModuleExtKt.setIsViewModel(beanDefinition54);
                AnonymousClass55 anonymousClass55 = new Function2<Scope, DefinitionParameters, DayMuslimFragmentViewModel>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$viewModelModule$1.55
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final DayMuslimFragmentViewModel invoke(@NotNull Scope viewModel, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new DayMuslimFragmentViewModel((MuslimRepository) viewModel.get(Reflection.getOrCreateKotlinClass(MuslimRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null));
                    }
                };
                BeanDefinition beanDefinition55 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(DayMuslimFragmentViewModel.class));
                beanDefinition55.setDefinition(anonymousClass55);
                beanDefinition55.setKind(kind);
                module.declareDefinition(beanDefinition55, new Options(false, false, 1, null));
                ModuleExtKt.setIsViewModel(beanDefinition55);
                AnonymousClass56 anonymousClass56 = new Function2<Scope, DefinitionParameters, MonthMuslimFragmentViewModel>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$viewModelModule$1.56
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final MonthMuslimFragmentViewModel invoke(@NotNull Scope viewModel, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new MonthMuslimFragmentViewModel((MuslimRepository) viewModel.get(Reflection.getOrCreateKotlinClass(MuslimRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null));
                    }
                };
                BeanDefinition beanDefinition56 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(MonthMuslimFragmentViewModel.class));
                beanDefinition56.setDefinition(anonymousClass56);
                beanDefinition56.setKind(kind);
                module.declareDefinition(beanDefinition56, new Options(false, false, 1, null));
                ModuleExtKt.setIsViewModel(beanDefinition56);
                AnonymousClass57 anonymousClass57 = new Function2<Scope, DefinitionParameters, MuslimViewModel>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$viewModelModule$1.57
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final MuslimViewModel invoke(@NotNull Scope viewModel, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new MuslimViewModel((DeviceSettingRepository) viewModel.get(Reflection.getOrCreateKotlinClass(DeviceSettingRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null), (MuslimV2Repository) viewModel.get(Reflection.getOrCreateKotlinClass(MuslimV2Repository.class), (Qualifier) null, (Function0<DefinitionParameters>) null));
                    }
                };
                BeanDefinition beanDefinition57 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(MuslimViewModel.class));
                beanDefinition57.setDefinition(anonymousClass57);
                beanDefinition57.setKind(kind);
                module.declareDefinition(beanDefinition57, new Options(false, false, 1, null));
                ModuleExtKt.setIsViewModel(beanDefinition57);
                AnonymousClass58 anonymousClass58 = new Function2<Scope, DefinitionParameters, CustomerPraiseVM>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$viewModelModule$1.58
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final CustomerPraiseVM invoke(@NotNull Scope viewModel, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new CustomerPraiseVM((MuslimV2Repository) viewModel.get(Reflection.getOrCreateKotlinClass(MuslimV2Repository.class), (Qualifier) null, (Function0<DefinitionParameters>) null));
                    }
                };
                BeanDefinition beanDefinition58 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(CustomerPraiseVM.class));
                beanDefinition58.setDefinition(anonymousClass58);
                beanDefinition58.setKind(kind);
                module.declareDefinition(beanDefinition58, new Options(false, false, 1, null));
                ModuleExtKt.setIsViewModel(beanDefinition58);
                AnonymousClass59 anonymousClass59 = new Function2<Scope, DefinitionParameters, LoverInviteVM>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$viewModelModule$1.59
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final LoverInviteVM invoke(@NotNull Scope viewModel, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new LoverInviteVM((FriendsRepository) viewModel.get(Reflection.getOrCreateKotlinClass(FriendsRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null), (LoverRepository) viewModel.get(Reflection.getOrCreateKotlinClass(LoverRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null));
                    }
                };
                BeanDefinition beanDefinition59 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(LoverInviteVM.class));
                beanDefinition59.setDefinition(anonymousClass59);
                beanDefinition59.setKind(kind);
                module.declareDefinition(beanDefinition59, new Options(false, false, 1, null));
                ModuleExtKt.setIsViewModel(beanDefinition59);
                AnonymousClass60 anonymousClass60 = new Function2<Scope, DefinitionParameters, LoverSpaceVM>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$viewModelModule$1.60
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final LoverSpaceVM invoke(@NotNull Scope viewModel, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new LoverSpaceVM((FriendsRepository) viewModel.get(Reflection.getOrCreateKotlinClass(FriendsRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null), (LoverRepository) viewModel.get(Reflection.getOrCreateKotlinClass(LoverRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null));
                    }
                };
                BeanDefinition beanDefinition60 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(LoverSpaceVM.class));
                beanDefinition60.setDefinition(anonymousClass60);
                beanDefinition60.setKind(kind);
                module.declareDefinition(beanDefinition60, new Options(false, false, 1, null));
                ModuleExtKt.setIsViewModel(beanDefinition60);
                AnonymousClass61 anonymousClass61 = new Function2<Scope, DefinitionParameters, FriendsRankingVM>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$viewModelModule$1.61
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final FriendsRankingVM invoke(@NotNull Scope viewModel, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new FriendsRankingVM((FriendsRepository) viewModel.get(Reflection.getOrCreateKotlinClass(FriendsRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null), (StepDetailRepository) viewModel.get(Reflection.getOrCreateKotlinClass(StepDetailRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null));
                    }
                };
                BeanDefinition beanDefinition61 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(FriendsRankingVM.class));
                beanDefinition61.setDefinition(anonymousClass61);
                beanDefinition61.setKind(kind);
                module.declareDefinition(beanDefinition61, new Options(false, false, 1, null));
                ModuleExtKt.setIsViewModel(beanDefinition61);
                AnonymousClass62 anonymousClass62 = new Function2<Scope, DefinitionParameters, PushViewModel>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$viewModelModule$1.62
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final PushViewModel invoke(@NotNull Scope viewModel, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new PushViewModel((FriendsRepository) viewModel.get(Reflection.getOrCreateKotlinClass(FriendsRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null), (LoverRepository) viewModel.get(Reflection.getOrCreateKotlinClass(LoverRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null));
                    }
                };
                BeanDefinition beanDefinition62 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(PushViewModel.class));
                beanDefinition62.setDefinition(anonymousClass62);
                beanDefinition62.setKind(kind);
                module.declareDefinition(beanDefinition62, new Options(false, false, 1, null));
                ModuleExtKt.setIsViewModel(beanDefinition62);
                AnonymousClass63 anonymousClass63 = new Function2<Scope, DefinitionParameters, AiHealthViewModel>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$viewModelModule$1.63
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final AiHealthViewModel invoke(@NotNull Scope viewModel, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new AiHealthViewModel((HealthyRepository) viewModel.get(Reflection.getOrCreateKotlinClass(HealthyRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null), (StepDetailRepository) viewModel.get(Reflection.getOrCreateKotlinClass(StepDetailRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null), (SleepDetailRepository) viewModel.get(Reflection.getOrCreateKotlinClass(SleepDetailRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null), (HeartRateDetailRepository) viewModel.get(Reflection.getOrCreateKotlinClass(HeartRateDetailRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null), (SportPlusRepository) viewModel.get(Reflection.getOrCreateKotlinClass(SportPlusRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null), (WatchFaceRepository) viewModel.get(Reflection.getOrCreateKotlinClass(WatchFaceRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null), (BloodPressureRepository) viewModel.get(Reflection.getOrCreateKotlinClass(BloodPressureRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null), (BloodOxygenRepository) viewModel.get(Reflection.getOrCreateKotlinClass(BloodOxygenRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null), (TemperatureRepository) viewModel.get(Reflection.getOrCreateKotlinClass(TemperatureRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null), (BloodSugarRepository) viewModel.get(Reflection.getOrCreateKotlinClass(BloodSugarRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null), (PressureRepository) viewModel.get(Reflection.getOrCreateKotlinClass(PressureRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null), (HRVRepository) viewModel.get(Reflection.getOrCreateKotlinClass(HRVRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null), (MuslimRepository) viewModel.get(Reflection.getOrCreateKotlinClass(MuslimRepository.class), (Qualifier) null, (Function0<DefinitionParameters>) null));
                    }
                };
                BeanDefinition beanDefinition63 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(AiHealthViewModel.class));
                beanDefinition63.setDefinition(anonymousClass63);
                beanDefinition63.setKind(kind);
                module.declareDefinition(beanDefinition63, new Options(false, false, 1, null));
                ModuleExtKt.setIsViewModel(beanDefinition63);
            }
        }, 3, null);
        a = moduleModule$default;
        Module moduleModule$default2 = ModuleKt.module$default(false, false, new Function1<Module, Unit>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$repositoryModule$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Module module) {
                invoke2(module);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull Module module) {
                Intrinsics.checkNotNullParameter(module, "$this$module");
                AnonymousClass1 anonymousClass1 = new Function2<Scope, DefinitionParameters, DeviceBindRepository>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$repositoryModule$1.1
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final DeviceBindRepository invoke(@NotNull Scope single, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(single, "$this$single");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new DeviceBindRepository();
                    }
                };
                DefinitionFactory definitionFactory = DefinitionFactory.a;
                Kind kind = Kind.Single;
                BeanDefinition beanDefinition = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(DeviceBindRepository.class));
                beanDefinition.setDefinition(anonymousClass1);
                beanDefinition.setKind(kind);
                module.declareDefinition(beanDefinition, new Options(false, false));
                AnonymousClass2 anonymousClass2 = new Function2<Scope, DefinitionParameters, LoginRepository>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$repositoryModule$1.2
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final LoginRepository invoke(@NotNull Scope single, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(single, "$this$single");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new LoginRepository();
                    }
                };
                BeanDefinition beanDefinition2 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(LoginRepository.class));
                beanDefinition2.setDefinition(anonymousClass2);
                beanDefinition2.setKind(kind);
                module.declareDefinition(beanDefinition2, new Options(false, false));
                AnonymousClass3 anonymousClass3 = new Function2<Scope, DefinitionParameters, DeviceSettingRepository>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$repositoryModule$1.3
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final DeviceSettingRepository invoke(@NotNull Scope single, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(single, "$this$single");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new DeviceSettingRepository();
                    }
                };
                BeanDefinition beanDefinition3 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(DeviceSettingRepository.class));
                beanDefinition3.setDefinition(anonymousClass3);
                beanDefinition3.setKind(kind);
                module.declareDefinition(beanDefinition3, new Options(false, false));
                AnonymousClass4 anonymousClass4 = new Function2<Scope, DefinitionParameters, HealthyRepository>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$repositoryModule$1.4
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final HealthyRepository invoke(@NotNull Scope single, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(single, "$this$single");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new HealthyRepository();
                    }
                };
                BeanDefinition beanDefinition4 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(HealthyRepository.class));
                beanDefinition4.setDefinition(anonymousClass4);
                beanDefinition4.setKind(kind);
                module.declareDefinition(beanDefinition4, new Options(false, false));
                AnonymousClass5 anonymousClass5 = new Function2<Scope, DefinitionParameters, StepDetailRepository>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$repositoryModule$1.5
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final StepDetailRepository invoke(@NotNull Scope single, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(single, "$this$single");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new StepDetailRepository();
                    }
                };
                BeanDefinition beanDefinition5 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(StepDetailRepository.class));
                beanDefinition5.setDefinition(anonymousClass5);
                beanDefinition5.setKind(kind);
                module.declareDefinition(beanDefinition5, new Options(false, false));
                AnonymousClass6 anonymousClass6 = new Function2<Scope, DefinitionParameters, SleepDetailRepository>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$repositoryModule$1.6
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final SleepDetailRepository invoke(@NotNull Scope single, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(single, "$this$single");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new SleepDetailRepository();
                    }
                };
                BeanDefinition beanDefinition6 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(SleepDetailRepository.class));
                beanDefinition6.setDefinition(anonymousClass6);
                beanDefinition6.setKind(kind);
                module.declareDefinition(beanDefinition6, new Options(false, false));
                AnonymousClass7 anonymousClass7 = new Function2<Scope, DefinitionParameters, StepHistoryRepository>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$repositoryModule$1.7
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final StepHistoryRepository invoke(@NotNull Scope single, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(single, "$this$single");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new StepHistoryRepository();
                    }
                };
                BeanDefinition beanDefinition7 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(StepHistoryRepository.class));
                beanDefinition7.setDefinition(anonymousClass7);
                beanDefinition7.setKind(kind);
                module.declareDefinition(beanDefinition7, new Options(false, false));
                AnonymousClass8 anonymousClass8 = new Function2<Scope, DefinitionParameters, HeartRateDetailRepository>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$repositoryModule$1.8
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final HeartRateDetailRepository invoke(@NotNull Scope single, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(single, "$this$single");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new HeartRateDetailRepository();
                    }
                };
                BeanDefinition beanDefinition8 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(HeartRateDetailRepository.class));
                beanDefinition8.setDefinition(anonymousClass8);
                beanDefinition8.setKind(kind);
                module.declareDefinition(beanDefinition8, new Options(false, false));
                AnonymousClass9 anonymousClass9 = new Function2<Scope, DefinitionParameters, UserProfileRepository>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$repositoryModule$1.9
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final UserProfileRepository invoke(@NotNull Scope single, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(single, "$this$single");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new UserProfileRepository();
                    }
                };
                BeanDefinition beanDefinition9 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(UserProfileRepository.class));
                beanDefinition9.setDefinition(anonymousClass9);
                beanDefinition9.setKind(kind);
                module.declareDefinition(beanDefinition9, new Options(false, false));
                AnonymousClass10 anonymousClass10 = new Function2<Scope, DefinitionParameters, SportPlusRepository>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$repositoryModule$1.10
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final SportPlusRepository invoke(@NotNull Scope single, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(single, "$this$single");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new SportPlusRepository();
                    }
                };
                BeanDefinition beanDefinition10 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(SportPlusRepository.class));
                beanDefinition10.setDefinition(anonymousClass10);
                beanDefinition10.setKind(kind);
                module.declareDefinition(beanDefinition10, new Options(false, false));
                AnonymousClass11 anonymousClass11 = new Function2<Scope, DefinitionParameters, WatchFaceRepository>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$repositoryModule$1.11
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final WatchFaceRepository invoke(@NotNull Scope single, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(single, "$this$single");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new WatchFaceRepository();
                    }
                };
                BeanDefinition beanDefinition11 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(WatchFaceRepository.class));
                beanDefinition11.setDefinition(anonymousClass11);
                beanDefinition11.setKind(kind);
                module.declareDefinition(beanDefinition11, new Options(false, false));
                AnonymousClass12 anonymousClass12 = new Function2<Scope, DefinitionParameters, RegisterRepository>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$repositoryModule$1.12
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final RegisterRepository invoke(@NotNull Scope single, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(single, "$this$single");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new RegisterRepository();
                    }
                };
                BeanDefinition beanDefinition12 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(RegisterRepository.class));
                beanDefinition12.setDefinition(anonymousClass12);
                beanDefinition12.setKind(kind);
                module.declareDefinition(beanDefinition12, new Options(false, false));
                AnonymousClass13 anonymousClass13 = new Function2<Scope, DefinitionParameters, MenstruationRepository>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$repositoryModule$1.13
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final MenstruationRepository invoke(@NotNull Scope single, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(single, "$this$single");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new MenstruationRepository();
                    }
                };
                BeanDefinition beanDefinition13 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(MenstruationRepository.class));
                beanDefinition13.setDefinition(anonymousClass13);
                beanDefinition13.setKind(kind);
                module.declareDefinition(beanDefinition13, new Options(false, false));
                AnonymousClass14 anonymousClass14 = new Function2<Scope, DefinitionParameters, FindPwdRepository>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$repositoryModule$1.14
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final FindPwdRepository invoke(@NotNull Scope single, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(single, "$this$single");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new FindPwdRepository();
                    }
                };
                BeanDefinition beanDefinition14 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(FindPwdRepository.class));
                beanDefinition14.setDefinition(anonymousClass14);
                beanDefinition14.setKind(kind);
                module.declareDefinition(beanDefinition14, new Options(false, false));
                AnonymousClass15 anonymousClass15 = new Function2<Scope, DefinitionParameters, OTARepository>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$repositoryModule$1.15
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final OTARepository invoke(@NotNull Scope single, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(single, "$this$single");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new OTARepository();
                    }
                };
                BeanDefinition beanDefinition15 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(OTARepository.class));
                beanDefinition15.setDefinition(anonymousClass15);
                beanDefinition15.setKind(kind);
                module.declareDefinition(beanDefinition15, new Options(false, false));
                AnonymousClass16 anonymousClass16 = new Function2<Scope, DefinitionParameters, BloodPressureRepository>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$repositoryModule$1.16
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final BloodPressureRepository invoke(@NotNull Scope single, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(single, "$this$single");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new BloodPressureRepository();
                    }
                };
                BeanDefinition beanDefinition16 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(BloodPressureRepository.class));
                beanDefinition16.setDefinition(anonymousClass16);
                beanDefinition16.setKind(kind);
                module.declareDefinition(beanDefinition16, new Options(false, false));
                AnonymousClass17 anonymousClass17 = new Function2<Scope, DefinitionParameters, BloodOxygenRepository>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$repositoryModule$1.17
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final BloodOxygenRepository invoke(@NotNull Scope single, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(single, "$this$single");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new BloodOxygenRepository();
                    }
                };
                BeanDefinition beanDefinition17 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(BloodOxygenRepository.class));
                beanDefinition17.setDefinition(anonymousClass17);
                beanDefinition17.setKind(kind);
                module.declareDefinition(beanDefinition17, new Options(false, false));
                AnonymousClass18 anonymousClass18 = new Function2<Scope, DefinitionParameters, OneKeyCheckRepository>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$repositoryModule$1.18
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final OneKeyCheckRepository invoke(@NotNull Scope single, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(single, "$this$single");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new OneKeyCheckRepository();
                    }
                };
                BeanDefinition beanDefinition18 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(OneKeyCheckRepository.class));
                beanDefinition18.setDefinition(anonymousClass18);
                beanDefinition18.setKind(kind);
                module.declareDefinition(beanDefinition18, new Options(false, false));
                AnonymousClass19 anonymousClass19 = new Function2<Scope, DefinitionParameters, FeedbackRepository>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$repositoryModule$1.19
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final FeedbackRepository invoke(@NotNull Scope single, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(single, "$this$single");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new FeedbackRepository();
                    }
                };
                BeanDefinition beanDefinition19 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(FeedbackRepository.class));
                beanDefinition19.setDefinition(anonymousClass19);
                beanDefinition19.setKind(kind);
                module.declareDefinition(beanDefinition19, new Options(false, false));
                AnonymousClass20 anonymousClass20 = new Function2<Scope, DefinitionParameters, TemperatureRepository>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$repositoryModule$1.20
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final TemperatureRepository invoke(@NotNull Scope single, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(single, "$this$single");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new TemperatureRepository();
                    }
                };
                BeanDefinition beanDefinition20 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(TemperatureRepository.class));
                beanDefinition20.setDefinition(anonymousClass20);
                beanDefinition20.setKind(kind);
                module.declareDefinition(beanDefinition20, new Options(false, false));
                AnonymousClass21 anonymousClass21 = new Function2<Scope, DefinitionParameters, ContactsRepository>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$repositoryModule$1.21
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final ContactsRepository invoke(@NotNull Scope single, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(single, "$this$single");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new ContactsRepository();
                    }
                };
                BeanDefinition beanDefinition21 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(ContactsRepository.class));
                beanDefinition21.setDefinition(anonymousClass21);
                beanDefinition21.setKind(kind);
                module.declareDefinition(beanDefinition21, new Options(false, false));
                AnonymousClass22 anonymousClass22 = new Function2<Scope, DefinitionParameters, MusicRepository>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$repositoryModule$1.22
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final MusicRepository invoke(@NotNull Scope single, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(single, "$this$single");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new MusicRepository();
                    }
                };
                BeanDefinition beanDefinition22 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(MusicRepository.class));
                beanDefinition22.setDefinition(anonymousClass22);
                beanDefinition22.setKind(kind);
                module.declareDefinition(beanDefinition22, new Options(false, false));
                AnonymousClass23 anonymousClass23 = new Function2<Scope, DefinitionParameters, EbookRepository>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$repositoryModule$1.23
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final EbookRepository invoke(@NotNull Scope single, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(single, "$this$single");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new EbookRepository();
                    }
                };
                BeanDefinition beanDefinition23 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(EbookRepository.class));
                beanDefinition23.setDefinition(anonymousClass23);
                beanDefinition23.setKind(kind);
                module.declareDefinition(beanDefinition23, new Options(false, false));
                AnonymousClass24 anonymousClass24 = new Function2<Scope, DefinitionParameters, MessagePushRepository>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$repositoryModule$1.24
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final MessagePushRepository invoke(@NotNull Scope single, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(single, "$this$single");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new MessagePushRepository();
                    }
                };
                BeanDefinition beanDefinition24 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(MessagePushRepository.class));
                beanDefinition24.setDefinition(anonymousClass24);
                beanDefinition24.setKind(kind);
                module.declareDefinition(beanDefinition24, new Options(false, false));
                AnonymousClass25 anonymousClass25 = new Function2<Scope, DefinitionParameters, BloodSugarRepository>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$repositoryModule$1.25
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final BloodSugarRepository invoke(@NotNull Scope single, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(single, "$this$single");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new BloodSugarRepository();
                    }
                };
                BeanDefinition beanDefinition25 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(BloodSugarRepository.class));
                beanDefinition25.setDefinition(anonymousClass25);
                beanDefinition25.setKind(kind);
                module.declareDefinition(beanDefinition25, new Options(false, false));
                AnonymousClass26 anonymousClass26 = new Function2<Scope, DefinitionParameters, PressureRepository>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$repositoryModule$1.26
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final PressureRepository invoke(@NotNull Scope single, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(single, "$this$single");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new PressureRepository();
                    }
                };
                BeanDefinition beanDefinition26 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(PressureRepository.class));
                beanDefinition26.setDefinition(anonymousClass26);
                beanDefinition26.setKind(kind);
                module.declareDefinition(beanDefinition26, new Options(false, false));
                AnonymousClass27 anonymousClass27 = new Function2<Scope, DefinitionParameters, HRVRepository>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$repositoryModule$1.27
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final HRVRepository invoke(@NotNull Scope single, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(single, "$this$single");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new HRVRepository();
                    }
                };
                BeanDefinition beanDefinition27 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(HRVRepository.class));
                beanDefinition27.setDefinition(anonymousClass27);
                beanDefinition27.setKind(kind);
                module.declareDefinition(beanDefinition27, new Options(false, false));
                AnonymousClass28 anonymousClass28 = new Function2<Scope, DefinitionParameters, MuslimRepository>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$repositoryModule$1.28
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final MuslimRepository invoke(@NotNull Scope single, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(single, "$this$single");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new MuslimRepository();
                    }
                };
                BeanDefinition beanDefinition28 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(MuslimRepository.class));
                beanDefinition28.setDefinition(anonymousClass28);
                beanDefinition28.setKind(kind);
                module.declareDefinition(beanDefinition28, new Options(false, false));
                AnonymousClass29 anonymousClass29 = new Function2<Scope, DefinitionParameters, WebsocketRepository>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$repositoryModule$1.29
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final WebsocketRepository invoke(@NotNull Scope single, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(single, "$this$single");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new WebsocketRepository();
                    }
                };
                BeanDefinition beanDefinition29 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(WebsocketRepository.class));
                beanDefinition29.setDefinition(anonymousClass29);
                beanDefinition29.setKind(kind);
                module.declareDefinition(beanDefinition29, new Options(false, false));
                AnonymousClass30 anonymousClass30 = new Function2<Scope, DefinitionParameters, EcgRepository>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$repositoryModule$1.30
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final EcgRepository invoke(@NotNull Scope single, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(single, "$this$single");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new EcgRepository();
                    }
                };
                BeanDefinition beanDefinition30 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(EcgRepository.class));
                beanDefinition30.setDefinition(anonymousClass30);
                beanDefinition30.setKind(kind);
                module.declareDefinition(beanDefinition30, new Options(false, false));
                AnonymousClass31 anonymousClass31 = new Function2<Scope, DefinitionParameters, MuslimV2Repository>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$repositoryModule$1.31
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final MuslimV2Repository invoke(@NotNull Scope single, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(single, "$this$single");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new MuslimV2Repository();
                    }
                };
                BeanDefinition beanDefinition31 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(MuslimV2Repository.class));
                beanDefinition31.setDefinition(anonymousClass31);
                beanDefinition31.setKind(kind);
                module.declareDefinition(beanDefinition31, new Options(false, false));
                AnonymousClass32 anonymousClass32 = new Function2<Scope, DefinitionParameters, LoverRepository>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$repositoryModule$1.32
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final LoverRepository invoke(@NotNull Scope single, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(single, "$this$single");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new LoverRepository();
                    }
                };
                BeanDefinition beanDefinition32 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(LoverRepository.class));
                beanDefinition32.setDefinition(anonymousClass32);
                beanDefinition32.setKind(kind);
                module.declareDefinition(beanDefinition32, new Options(false, false));
                AnonymousClass33 anonymousClass33 = new Function2<Scope, DefinitionParameters, FriendsRepository>() { // from class: com.qcwireless.smart.base.di.KoinModuleKt$repositoryModule$1.33
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final FriendsRepository invoke(@NotNull Scope single, @NotNull DefinitionParameters it) {
                        Intrinsics.checkNotNullParameter(single, "$this$single");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new FriendsRepository();
                    }
                };
                BeanDefinition beanDefinition33 = new BeanDefinition(null, null, Reflection.getOrCreateKotlinClass(FriendsRepository.class));
                beanDefinition33.setDefinition(anonymousClass33);
                beanDefinition33.setKind(kind);
                module.declareDefinition(beanDefinition33, new Options(false, false));
            }
        }, 3, null);
        b = moduleModule$default2;
        c = CollectionsKt.listOf((Object[]) new Module[]{moduleModule$default, moduleModule$default2});
    }

    @NotNull
    public static final List<Module> getAppModule() {
        return c;
    }

    @NotNull
    public static final Module getRepositoryModule() {
        return b;
    }

    @NotNull
    public static final Module getViewModelModule() {
        return a;
    }
}
