package com.qcwireless.smart.ui.base.repository.healthy;

import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.QCApplication;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.ui.base.repository.dao.QcDatabase;
import com.qcwireless.smart.ui.base.repository.dao.QcStepTotalDao;
import com.qcwireless.smart.ui.base.repository.entity.StepTotal;
import com.qcwireless.smart.ui.base.view.QStepMonthHistoryBarChart;
import com.qcwireless.smart.ui.base.view.QStepWeekHistoryBarChart;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ#\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\nR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/healthy/StepHistoryRepository;", "", "<init>", "()V", "Lcom/oudmon/qc_utils/date/DateUtil;", "start", "end", "", "Lcom/qcwireless/smart/ui/base/view/QStepWeekHistoryBarChart$StepDataBean;", "queryWeekHistoryStepByDate", "(Lcom/oudmon/qc_utils/date/DateUtil;Lcom/oudmon/qc_utils/date/DateUtil;)Ljava/util/List;", "Lcom/qcwireless/smart/ui/base/view/QStepMonthHistoryBarChart$StepDataBean;", "queryMonthHistoryStepByDate", "Lcom/qcwireless/smart/ui/base/repository/dao/QcStepTotalDao;", "a", "Lcom/qcwireless/smart/ui/base/repository/dao/QcStepTotalDao;", "stepTotalDao", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class StepHistoryRepository {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final QcStepTotalDao stepTotalDao = QcDatabase.INSTANCE.getDatabase(QCApplication.INSTANCE.getCONTEXT()).qcStepTotalDao();

    @NotNull
    public final List<QStepMonthHistoryBarChart.StepDataBean> queryMonthHistoryStepByDate(@NotNull DateUtil start, @NotNull DateUtil end) {
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(end, "end");
        DateUtil dateUtil = new DateUtil(start.getUnixTimestamp(), true);
        dateUtil.setHour(0);
        dateUtil.setMinute(0);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List<StepTotal> listQueryByAddressAndDate = this.stepTotalDao.queryByAddressAndDate(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), String.valueOf(start.getZeroTime()), String.valueOf(end.getUnixTimestamp()));
        int daysOfMonth = DateUtil.getDaysOfMonth(start.toDate());
        if (1 <= daysOfMonth) {
            int i = 1;
            while (true) {
                String y_m_d = dateUtil.getY_M_D();
                Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
                linkedHashMap.put(y_m_d, new QStepMonthHistoryBarChart.StepDataBean(dateUtil.getUnixTimestamp(), 0));
                dateUtil.addDay(1);
                if (i == daysOfMonth) {
                    break;
                }
                i++;
            }
        }
        for (StepTotal stepTotal : listQueryByAddressAndDate) {
            String dateStr = stepTotal.getDateStr();
            QStepMonthHistoryBarChart.StepDataBean stepDataBean = (QStepMonthHistoryBarChart.StepDataBean) linkedHashMap.get(dateStr);
            if (stepDataBean != null) {
                stepDataBean.setSteps(stepTotal.getStep());
            }
            if (stepDataBean != null) {
                stepDataBean.setDistance(stepTotal.getDistance());
            }
            if (stepDataBean != null) {
                stepDataBean.setCalorie(stepTotal.getCarolie());
            }
            if (stepDataBean != null) {
                linkedHashMap.put(dateStr, stepDataBean);
            }
        }
        return new ArrayList(linkedHashMap.values());
    }

    @NotNull
    public final List<QStepWeekHistoryBarChart.StepDataBean> queryWeekHistoryStepByDate(@NotNull DateUtil start, @NotNull DateUtil end) {
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(end, "end");
        DateUtil dateUtil = new DateUtil(start.getUnixTimestamp(), true);
        dateUtil.setHour(0);
        dateUtil.setMinute(0);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List<StepTotal> listQueryByAddressAndDate = this.stepTotalDao.queryByAddressAndDate(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), String.valueOf(start.getZeroTime()), String.valueOf(end.getUnixTimestamp()));
        for (int i = 0; i < 7; i++) {
            String y_m_d = dateUtil.getY_M_D();
            Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
            linkedHashMap.put(y_m_d, new QStepWeekHistoryBarChart.StepDataBean(dateUtil.getUnixTimestamp(), 0));
            dateUtil.addDay(1);
        }
        for (StepTotal stepTotal : listQueryByAddressAndDate) {
            String dateStr = stepTotal.getDateStr();
            QStepWeekHistoryBarChart.StepDataBean stepDataBean = (QStepWeekHistoryBarChart.StepDataBean) linkedHashMap.get(dateStr);
            if (stepDataBean != null) {
                stepDataBean.setSteps(stepTotal.getStep());
            }
            if (stepDataBean != null) {
                stepDataBean.setDistance(stepTotal.getDistance());
            }
            if (stepDataBean != null) {
                stepDataBean.setCalorie(stepTotal.getCarolie());
            }
            if (stepDataBean != null) {
                linkedHashMap.put(dateStr, stepDataBean);
            }
        }
        return new ArrayList(linkedHashMap.values());
    }
}
