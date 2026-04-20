package com.qcwireless.smart.ui.base.bean.device;

import com.realsil.sdk.bbpro.vendor.VendorConstants;
import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.JsonDataException;
import com.squareup.moshi.JsonReader;
import com.squareup.moshi.JsonWriter;
import com.squareup.moshi.Moshi;
import com.squareup.moshi.Types;
import com.squareup.moshi.internal.Util;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.qcwireless.smart.ui.base.bean.device.DeviceSettingJsonAdapter, reason: from toString */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u001a\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0002H\u0016J\b\u0010\u001e\u001a\u00020\u0015H\u0016R\u001a\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/qcwireless/smart/ui/base/bean/device/DeviceSettingJsonAdapter;", "Lcom/squareup/moshi/JsonAdapter;", "Lcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;", "moshi", "Lcom/squareup/moshi/Moshi;", "(Lcom/squareup/moshi/Moshi;)V", "arrayOfDrinkBeanAdapter", "", "Lcom/qcwireless/smart/ui/base/bean/device/DrinkBean;", "booleanAdapter", "", "constructorRef", "Ljava/lang/reflect/Constructor;", "intAdapter", "", "mutableListOfAlarmBeanAdapter", "", "Lcom/qcwireless/smart/ui/base/bean/device/AlarmBean;", "options", "Lcom/squareup/moshi/JsonReader$Options;", "stringAdapter", "", "fromJson", "reader", "Lcom/squareup/moshi/JsonReader;", "toJson", "", "writer", "Lcom/squareup/moshi/JsonWriter;", "value_", "toString", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class GeneratedJsonAdapter extends JsonAdapter<DeviceSetting> {

    @NotNull
    private final JsonAdapter<DrinkBean[]> arrayOfDrinkBeanAdapter;

    @NotNull
    private final JsonAdapter<Boolean> booleanAdapter;

    @Nullable
    private volatile Constructor<DeviceSetting> constructorRef;

    @NotNull
    private final JsonAdapter<Integer> intAdapter;

    @NotNull
    private final JsonAdapter<List<AlarmBean>> mutableListOfAlarmBeanAdapter;

    @NotNull
    private final JsonReader.Options options;

    @NotNull
    private final JsonAdapter<String> stringAdapter;

    public GeneratedJsonAdapter(@NotNull Moshi moshi) {
        Intrinsics.checkNotNullParameter(moshi, "moshi");
        JsonReader.Options optionsOf = JsonReader.Options.of("callSwitch", "messagePushSwitch", "smsPushSwitch", "bpSwitch", "bpStart", "bpEnd", "bpInterval", "hrDetection", "tempDetection", "hrInterval", "hrStart", "hrTooLow", "hrTooHigh", "hrvEnable", "bo2Detection", "pressureDetection", "wristSense", "wristSenseHand", "timeFormat", "weatherFormat", "metricUnit", "disturbSwitch", "disturbManualSwitch", "disturbStart", "disturbEnd", "firmwareVersion", "screenLight", "prayRemindSwitch", "prayStart", "prayEnd", "prayDuring", "prayWeek", "longSitSwitch", "longSitStart", "longSitEnd", "longSitDuring", "longSitWeek", "drinkSwitch", "drinkWeek", "drinkArray", "alarmList", "avatarScreen", "avatarWidth", "avatarHeight", "batteryWarming", "gestureSwitch", "touchSwitch", "touchSleep", "screenSetting", "leftOrRight", "lightAllDay", "lightStart", "lightEnd", "lightLevel", "maxLightLevel", "warmingHeart", "open");
        Intrinsics.checkNotNullExpressionValue(optionsOf, "of(...)");
        this.options = optionsOf;
        JsonAdapter<Boolean> jsonAdapterAdapter = moshi.adapter(Boolean.TYPE, SetsKt.emptySet(), "callSwitch");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "adapter(...)");
        this.booleanAdapter = jsonAdapterAdapter;
        JsonAdapter<Integer> jsonAdapterAdapter2 = moshi.adapter(Integer.TYPE, SetsKt.emptySet(), "bpStart");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter2, "adapter(...)");
        this.intAdapter = jsonAdapterAdapter2;
        JsonAdapter<String> jsonAdapterAdapter3 = moshi.adapter(String.class, SetsKt.emptySet(), "firmwareVersion");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter3, "adapter(...)");
        this.stringAdapter = jsonAdapterAdapter3;
        JsonAdapter<DrinkBean[]> jsonAdapterAdapter4 = moshi.adapter(Types.arrayOf(DrinkBean.class), SetsKt.emptySet(), "drinkArray");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter4, "adapter(...)");
        this.arrayOfDrinkBeanAdapter = jsonAdapterAdapter4;
        JsonAdapter<List<AlarmBean>> jsonAdapterAdapter5 = moshi.adapter(Types.newParameterizedType(List.class, AlarmBean.class), SetsKt.emptySet(), "alarmList");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter5, "adapter(...)");
        this.mutableListOfAlarmBeanAdapter = jsonAdapterAdapter5;
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder(35);
        sb.append("GeneratedJsonAdapter(");
        sb.append("DeviceSetting");
        sb.append(')');
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.moshi.JsonAdapter
    @NotNull
    public DeviceSetting fromJson(@NotNull JsonReader reader) throws IllegalAccessException, NoSuchMethodException, InstantiationException, IOException, InvocationTargetException {
        List<AlarmBean> list;
        int i;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Boolean bool = Boolean.FALSE;
        Integer numFromJson = 0;
        reader.beginObject();
        String str = null;
        int i2 = -1;
        Boolean boolFromJson = bool;
        Boolean boolFromJson2 = boolFromJson;
        Boolean boolFromJson3 = boolFromJson2;
        Boolean boolFromJson4 = boolFromJson3;
        Boolean boolFromJson5 = boolFromJson4;
        Boolean boolFromJson6 = boolFromJson5;
        Boolean boolFromJson7 = boolFromJson6;
        Boolean boolFromJson8 = boolFromJson7;
        Boolean boolFromJson9 = boolFromJson8;
        Boolean boolFromJson10 = boolFromJson9;
        Boolean boolFromJson11 = boolFromJson10;
        Boolean boolFromJson12 = boolFromJson11;
        Boolean boolFromJson13 = boolFromJson12;
        Boolean boolFromJson14 = boolFromJson13;
        Boolean boolFromJson15 = boolFromJson14;
        Boolean boolFromJson16 = boolFromJson15;
        Boolean boolFromJson17 = boolFromJson16;
        Boolean boolFromJson18 = boolFromJson17;
        Boolean boolFromJson19 = boolFromJson18;
        Boolean boolFromJson20 = boolFromJson19;
        Boolean boolFromJson21 = boolFromJson20;
        Boolean boolFromJson22 = boolFromJson21;
        Integer numFromJson2 = numFromJson;
        Integer numFromJson3 = numFromJson2;
        Integer numFromJson4 = numFromJson3;
        Integer numFromJson5 = numFromJson4;
        Integer numFromJson6 = numFromJson5;
        Integer numFromJson7 = numFromJson6;
        Integer numFromJson8 = numFromJson7;
        Integer numFromJson9 = numFromJson8;
        Integer numFromJson10 = numFromJson9;
        Integer numFromJson11 = numFromJson10;
        Integer numFromJson12 = numFromJson11;
        Integer numFromJson13 = numFromJson12;
        Integer numFromJson14 = numFromJson13;
        Integer numFromJson15 = numFromJson14;
        Integer numFromJson16 = numFromJson15;
        Integer numFromJson17 = numFromJson16;
        Integer numFromJson18 = numFromJson17;
        Integer numFromJson19 = numFromJson18;
        Integer numFromJson20 = numFromJson19;
        Integer numFromJson21 = numFromJson20;
        Integer numFromJson22 = numFromJson21;
        Integer numFromJson23 = numFromJson22;
        Integer numFromJson24 = numFromJson23;
        Integer numFromJson25 = numFromJson24;
        Integer numFromJson26 = numFromJson25;
        Integer numFromJson27 = numFromJson26;
        Integer numFromJson28 = numFromJson27;
        Integer numFromJson29 = numFromJson28;
        Integer numFromJson30 = numFromJson29;
        Integer numFromJson31 = numFromJson30;
        Integer numFromJson32 = numFromJson31;
        List<AlarmBean> listFromJson = null;
        DrinkBean[] drinkBeanArrFromJson = null;
        int i3 = -1;
        while (reader.hasNext()) {
            Integer num = numFromJson;
            String str2 = str;
            switch (reader.selectName(this.options)) {
                case -1:
                    reader.skipName();
                    reader.skipValue();
                    numFromJson = num;
                    str = str2;
                    break;
                case 0:
                    boolFromJson = this.booleanAdapter.fromJson(reader);
                    if (boolFromJson == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull = Util.unexpectedNull("callSwitch", "callSwitch", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull;
                    }
                    i2 &= -2;
                    numFromJson = num;
                    str = str2;
                    break;
                    break;
                case 1:
                    boolFromJson2 = this.booleanAdapter.fromJson(reader);
                    if (boolFromJson2 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull2 = Util.unexpectedNull("messagePushSwitch", "messagePushSwitch", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull2, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull2;
                    }
                    i2 &= -3;
                    numFromJson = num;
                    str = str2;
                    break;
                    break;
                case 2:
                    boolFromJson3 = this.booleanAdapter.fromJson(reader);
                    if (boolFromJson3 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull3 = Util.unexpectedNull("smsPushSwitch", "smsPushSwitch", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull3, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull3;
                    }
                    i2 &= -5;
                    numFromJson = num;
                    str = str2;
                    break;
                    break;
                case 3:
                    boolFromJson4 = this.booleanAdapter.fromJson(reader);
                    if (boolFromJson4 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull4 = Util.unexpectedNull("bpSwitch", "bpSwitch", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull4, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull4;
                    }
                    i2 &= -9;
                    numFromJson = num;
                    str = str2;
                    break;
                    break;
                case 4:
                    numFromJson2 = this.intAdapter.fromJson(reader);
                    if (numFromJson2 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull5 = Util.unexpectedNull("bpStart", "bpStart", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull5, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull5;
                    }
                    i2 &= -17;
                    numFromJson = num;
                    str = str2;
                    break;
                    break;
                case 5:
                    numFromJson3 = this.intAdapter.fromJson(reader);
                    if (numFromJson3 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull6 = Util.unexpectedNull("bpEnd", "bpEnd", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull6, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull6;
                    }
                    i2 &= -33;
                    numFromJson = num;
                    str = str2;
                    break;
                    break;
                case 6:
                    numFromJson4 = this.intAdapter.fromJson(reader);
                    if (numFromJson4 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull7 = Util.unexpectedNull("bpInterval", "bpInterval", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull7, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull7;
                    }
                    i2 &= -65;
                    numFromJson = num;
                    str = str2;
                    break;
                    break;
                case 7:
                    boolFromJson5 = this.booleanAdapter.fromJson(reader);
                    if (boolFromJson5 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull8 = Util.unexpectedNull("hrDetection", "hrDetection", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull8, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull8;
                    }
                    i2 &= -129;
                    numFromJson = num;
                    str = str2;
                    break;
                    break;
                case 8:
                    boolFromJson6 = this.booleanAdapter.fromJson(reader);
                    if (boolFromJson6 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull9 = Util.unexpectedNull("tempDetection", "tempDetection", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull9, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull9;
                    }
                    i2 &= -257;
                    numFromJson = num;
                    str = str2;
                    break;
                    break;
                case 9:
                    numFromJson5 = this.intAdapter.fromJson(reader);
                    if (numFromJson5 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull10 = Util.unexpectedNull("hrInterval", "hrInterval", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull10, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull10;
                    }
                    i2 &= -513;
                    numFromJson = num;
                    str = str2;
                    break;
                    break;
                case 10:
                    numFromJson6 = this.intAdapter.fromJson(reader);
                    if (numFromJson6 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull11 = Util.unexpectedNull("hrStart", "hrStart", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull11, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull11;
                    }
                    i2 &= -1025;
                    numFromJson = num;
                    str = str2;
                    break;
                    break;
                case 11:
                    numFromJson7 = this.intAdapter.fromJson(reader);
                    if (numFromJson7 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull12 = Util.unexpectedNull("hrTooLow", "hrTooLow", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull12, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull12;
                    }
                    i2 &= -2049;
                    numFromJson = num;
                    str = str2;
                    break;
                    break;
                case 12:
                    numFromJson8 = this.intAdapter.fromJson(reader);
                    if (numFromJson8 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull13 = Util.unexpectedNull("hrTooHigh", "hrTooHigh", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull13, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull13;
                    }
                    i2 &= -4097;
                    numFromJson = num;
                    str = str2;
                    break;
                    break;
                case 13:
                    boolFromJson7 = this.booleanAdapter.fromJson(reader);
                    if (boolFromJson7 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull14 = Util.unexpectedNull("hrvEnable", "hrvEnable", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull14, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull14;
                    }
                    i2 &= -8193;
                    numFromJson = num;
                    str = str2;
                    break;
                    break;
                case 14:
                    boolFromJson8 = this.booleanAdapter.fromJson(reader);
                    if (boolFromJson8 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull15 = Util.unexpectedNull("bo2Detection", "bo2Detection", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull15, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull15;
                    }
                    i2 &= -16385;
                    numFromJson = num;
                    str = str2;
                    break;
                    break;
                case 15:
                    boolFromJson9 = this.booleanAdapter.fromJson(reader);
                    if (boolFromJson9 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull16 = Util.unexpectedNull("pressureDetection", "pressureDetection", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull16, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull16;
                    }
                    i = -32769;
                    i2 &= i;
                    numFromJson = num;
                    str = str2;
                    break;
                    break;
                case 16:
                    boolFromJson10 = this.booleanAdapter.fromJson(reader);
                    if (boolFromJson10 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull17 = Util.unexpectedNull("wristSense", "wristSense", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull17, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull17;
                    }
                    i2 &= -65537;
                    numFromJson = num;
                    str = str2;
                    break;
                    break;
                case 17:
                    numFromJson9 = this.intAdapter.fromJson(reader);
                    if (numFromJson9 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull18 = Util.unexpectedNull("wristSenseHand", "wristSenseHand", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull18, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull18;
                    }
                    i2 &= -131073;
                    numFromJson = num;
                    str = str2;
                    break;
                    break;
                case 18:
                    numFromJson10 = this.intAdapter.fromJson(reader);
                    if (numFromJson10 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull19 = Util.unexpectedNull("timeFormat", "timeFormat", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull19, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull19;
                    }
                    i2 &= -262145;
                    numFromJson = num;
                    str = str2;
                    break;
                    break;
                case 19:
                    numFromJson11 = this.intAdapter.fromJson(reader);
                    if (numFromJson11 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull20 = Util.unexpectedNull("weatherFormat", "weatherFormat", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull20, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull20;
                    }
                    i2 &= -524289;
                    numFromJson = num;
                    str = str2;
                    break;
                    break;
                case 20:
                    numFromJson12 = this.intAdapter.fromJson(reader);
                    if (numFromJson12 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull21 = Util.unexpectedNull("metricUnit", "metricUnit", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull21, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull21;
                    }
                    i2 &= -1048577;
                    numFromJson = num;
                    str = str2;
                    break;
                    break;
                case 21:
                    boolFromJson11 = this.booleanAdapter.fromJson(reader);
                    if (boolFromJson11 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull22 = Util.unexpectedNull("disturbSwitch", "disturbSwitch", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull22, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull22;
                    }
                    i2 &= -2097153;
                    numFromJson = num;
                    str = str2;
                    break;
                    break;
                case 22:
                    boolFromJson12 = this.booleanAdapter.fromJson(reader);
                    if (boolFromJson12 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull23 = Util.unexpectedNull("disturbManualSwitch", "disturbManualSwitch", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull23, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull23;
                    }
                    i2 &= -4194305;
                    numFromJson = num;
                    str = str2;
                    break;
                    break;
                case 23:
                    numFromJson13 = this.intAdapter.fromJson(reader);
                    if (numFromJson13 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull24 = Util.unexpectedNull("disturbStart", "disturbStart", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull24, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull24;
                    }
                    i2 &= -8388609;
                    numFromJson = num;
                    str = str2;
                    break;
                    break;
                case 24:
                    numFromJson14 = this.intAdapter.fromJson(reader);
                    if (numFromJson14 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull25 = Util.unexpectedNull("disturbEnd", "disturbEnd", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull25, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull25;
                    }
                    i2 &= -16777217;
                    numFromJson = num;
                    str = str2;
                    break;
                    break;
                case 25:
                    String strFromJson = this.stringAdapter.fromJson(reader);
                    if (strFromJson == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull26 = Util.unexpectedNull("firmwareVersion", "firmwareVersion", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull26, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull26;
                    }
                    i2 &= -33554433;
                    str = strFromJson;
                    numFromJson = num;
                    break;
                    break;
                case VendorConstants.Operation.SET_CONFIGURATION /* 26 */:
                    numFromJson = this.intAdapter.fromJson(reader);
                    if (numFromJson == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull27 = Util.unexpectedNull("screenLight", "screenLight", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull27, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull27;
                    }
                    i2 &= -67108865;
                    str = str2;
                    break;
                    break;
                case 27:
                    boolFromJson13 = this.booleanAdapter.fromJson(reader);
                    if (boolFromJson13 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull28 = Util.unexpectedNull("prayRemindSwitch", "prayRemindSwitch", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull28, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull28;
                    }
                    i = -134217729;
                    i2 &= i;
                    numFromJson = num;
                    str = str2;
                    break;
                    break;
                case 28:
                    numFromJson15 = this.intAdapter.fromJson(reader);
                    if (numFromJson15 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull29 = Util.unexpectedNull("prayStart", "prayStart", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull29, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull29;
                    }
                    i = -268435457;
                    i2 &= i;
                    numFromJson = num;
                    str = str2;
                    break;
                    break;
                case VendorConstants.Operation.SET_MMI /* 29 */:
                    numFromJson16 = this.intAdapter.fromJson(reader);
                    if (numFromJson16 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull30 = Util.unexpectedNull("prayEnd", "prayEnd", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull30, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull30;
                    }
                    i = -536870913;
                    i2 &= i;
                    numFromJson = num;
                    str = str2;
                    break;
                    break;
                case VendorConstants.Operation.GET_INFO_REQ /* 30 */:
                    numFromJson17 = this.intAdapter.fromJson(reader);
                    if (numFromJson17 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull31 = Util.unexpectedNull("prayDuring", "prayDuring", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull31, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull31;
                    }
                    i = -1073741825;
                    i2 &= i;
                    numFromJson = num;
                    str = str2;
                    break;
                    break;
                case 31:
                    numFromJson18 = this.intAdapter.fromJson(reader);
                    if (numFromJson18 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull32 = Util.unexpectedNull("prayWeek", "prayWeek", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull32, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull32;
                    }
                    i = Integer.MAX_VALUE;
                    i2 &= i;
                    numFromJson = num;
                    str = str2;
                    break;
                    break;
                case 32:
                    boolFromJson14 = this.booleanAdapter.fromJson(reader);
                    if (boolFromJson14 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull33 = Util.unexpectedNull("longSitSwitch", "longSitSwitch", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull33, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull33;
                    }
                    i3 &= -2;
                    numFromJson = num;
                    str = str2;
                    break;
                    break;
                case 33:
                    numFromJson19 = this.intAdapter.fromJson(reader);
                    if (numFromJson19 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull34 = Util.unexpectedNull("longSitStart", "longSitStart", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull34, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull34;
                    }
                    i3 &= -3;
                    numFromJson = num;
                    str = str2;
                    break;
                    break;
                case 34:
                    numFromJson20 = this.intAdapter.fromJson(reader);
                    if (numFromJson20 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull35 = Util.unexpectedNull("longSitEnd", "longSitEnd", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull35, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull35;
                    }
                    i3 &= -5;
                    numFromJson = num;
                    str = str2;
                    break;
                    break;
                case 35:
                    numFromJson21 = this.intAdapter.fromJson(reader);
                    if (numFromJson21 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull36 = Util.unexpectedNull("longSitDuring", "longSitDuring", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull36, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull36;
                    }
                    i3 &= -9;
                    numFromJson = num;
                    str = str2;
                    break;
                    break;
                case 36:
                    numFromJson22 = this.intAdapter.fromJson(reader);
                    if (numFromJson22 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull37 = Util.unexpectedNull("longSitWeek", "longSitWeek", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull37, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull37;
                    }
                    i3 &= -17;
                    numFromJson = num;
                    str = str2;
                    break;
                    break;
                case 37:
                    boolFromJson15 = this.booleanAdapter.fromJson(reader);
                    if (boolFromJson15 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull38 = Util.unexpectedNull("drinkSwitch", "drinkSwitch", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull38, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull38;
                    }
                    i3 &= -33;
                    numFromJson = num;
                    str = str2;
                    break;
                    break;
                case 38:
                    numFromJson23 = this.intAdapter.fromJson(reader);
                    if (numFromJson23 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull39 = Util.unexpectedNull("drinkWeek", "drinkWeek", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull39, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull39;
                    }
                    i3 &= -65;
                    numFromJson = num;
                    str = str2;
                    break;
                    break;
                case 39:
                    drinkBeanArrFromJson = this.arrayOfDrinkBeanAdapter.fromJson(reader);
                    if (drinkBeanArrFromJson == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull40 = Util.unexpectedNull("drinkArray", "drinkArray", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull40, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull40;
                    }
                    i3 &= -129;
                    numFromJson = num;
                    str = str2;
                    break;
                    break;
                case 40:
                    listFromJson = this.mutableListOfAlarmBeanAdapter.fromJson(reader);
                    if (listFromJson == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull41 = Util.unexpectedNull("alarmList", "alarmList", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull41, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull41;
                    }
                    i3 &= -257;
                    numFromJson = num;
                    str = str2;
                    break;
                    break;
                case 41:
                    numFromJson24 = this.intAdapter.fromJson(reader);
                    if (numFromJson24 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull42 = Util.unexpectedNull("avatarScreen", "avatarScreen", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull42, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull42;
                    }
                    i3 &= -513;
                    numFromJson = num;
                    str = str2;
                    break;
                    break;
                case VendorConstants.Operation.SET_LLAPT_BRIGHTNESS /* 42 */:
                    numFromJson25 = this.intAdapter.fromJson(reader);
                    if (numFromJson25 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull43 = Util.unexpectedNull("avatarWidth", "avatarWidth", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull43, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull43;
                    }
                    i3 &= -1025;
                    numFromJson = num;
                    str = str2;
                    break;
                    break;
                case VendorConstants.Operation.GET_LLAPT_BRIGHTNESS_STATUS /* 43 */:
                    numFromJson26 = this.intAdapter.fromJson(reader);
                    if (numFromJson26 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull44 = Util.unexpectedNull("avatarHeight", "avatarHeight", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull44, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull44;
                    }
                    i3 &= -2049;
                    numFromJson = num;
                    str = str2;
                    break;
                    break;
                case 44:
                    boolFromJson16 = this.booleanAdapter.fromJson(reader);
                    if (boolFromJson16 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull45 = Util.unexpectedNull("batteryWarming", "batteryWarming", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull45, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull45;
                    }
                    i3 &= -4097;
                    numFromJson = num;
                    str = str2;
                    break;
                    break;
                case 45:
                    boolFromJson17 = this.booleanAdapter.fromJson(reader);
                    if (boolFromJson17 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull46 = Util.unexpectedNull("gestureSwitch", "gestureSwitch", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull46, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull46;
                    }
                    i3 &= -8193;
                    numFromJson = num;
                    str = str2;
                    break;
                    break;
                case VendorConstants.Operation.SET_LOW_LATENCY_LEVEL /* 46 */:
                    boolFromJson18 = this.booleanAdapter.fromJson(reader);
                    if (boolFromJson18 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull47 = Util.unexpectedNull("touchSwitch", "touchSwitch", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull47, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull47;
                    }
                    i3 &= -16385;
                    numFromJson = num;
                    str = str2;
                    break;
                    break;
                case VendorConstants.Operation.SET_APT_NR_ON_OFF /* 47 */:
                    boolFromJson19 = this.booleanAdapter.fromJson(reader);
                    if (boolFromJson19 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull48 = Util.unexpectedNull("touchSleep", "touchSleep", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull48, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull48;
                    }
                    i3 &= -32769;
                    numFromJson = num;
                    str = str2;
                    break;
                    break;
                case 48:
                    boolFromJson20 = this.booleanAdapter.fromJson(reader);
                    if (boolFromJson20 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull49 = Util.unexpectedNull("screenSetting", "screenSetting", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull49, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull49;
                    }
                    i3 &= -65537;
                    numFromJson = num;
                    str = str2;
                    break;
                    break;
                case 49:
                    boolFromJson21 = this.booleanAdapter.fromJson(reader);
                    if (boolFromJson21 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull50 = Util.unexpectedNull("leftOrRight", "leftOrRight", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull50, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull50;
                    }
                    i3 &= -131073;
                    numFromJson = num;
                    str = str2;
                    break;
                    break;
                case 50:
                    boolFromJson22 = this.booleanAdapter.fromJson(reader);
                    if (boolFromJson22 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull51 = Util.unexpectedNull("lightAllDay", "lightAllDay", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull51, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull51;
                    }
                    i3 &= -262145;
                    numFromJson = num;
                    str = str2;
                    break;
                    break;
                case 51:
                    numFromJson27 = this.intAdapter.fromJson(reader);
                    if (numFromJson27 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull52 = Util.unexpectedNull("lightStart", "lightStart", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull52, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull52;
                    }
                    i3 &= -524289;
                    numFromJson = num;
                    str = str2;
                    break;
                    break;
                case 52:
                    numFromJson28 = this.intAdapter.fromJson(reader);
                    if (numFromJson28 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull53 = Util.unexpectedNull("lightEnd", "lightEnd", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull53, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull53;
                    }
                    i3 &= -1048577;
                    numFromJson = num;
                    str = str2;
                    break;
                    break;
                case 53:
                    numFromJson29 = this.intAdapter.fromJson(reader);
                    if (numFromJson29 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull54 = Util.unexpectedNull("lightLevel", "lightLevel", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull54, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull54;
                    }
                    i3 &= -2097153;
                    numFromJson = num;
                    str = str2;
                    break;
                    break;
                case 54:
                    numFromJson30 = this.intAdapter.fromJson(reader);
                    if (numFromJson30 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull55 = Util.unexpectedNull("maxLightLevel", "maxLightLevel", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull55, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull55;
                    }
                    i3 &= -4194305;
                    numFromJson = num;
                    str = str2;
                    break;
                    break;
                case 55:
                    numFromJson31 = this.intAdapter.fromJson(reader);
                    if (numFromJson31 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull56 = Util.unexpectedNull("warmingHeart", "warmingHeart", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull56, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull56;
                    }
                    i3 &= -8388609;
                    numFromJson = num;
                    str = str2;
                    break;
                    break;
                case 56:
                    numFromJson32 = this.intAdapter.fromJson(reader);
                    if (numFromJson32 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull57 = Util.unexpectedNull("open_", "open", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull57, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull57;
                    }
                    i3 &= -16777217;
                    numFromJson = num;
                    str = str2;
                    break;
                    break;
                default:
                    numFromJson = num;
                    str = str2;
                    break;
            }
        }
        Integer num2 = numFromJson;
        String str3 = str;
        reader.endObject();
        if (i2 != 0 || i3 != -33554432) {
            List<AlarmBean> list2 = listFromJson;
            Constructor<DeviceSetting> declaredConstructor = this.constructorRef;
            if (declaredConstructor == null) {
                Class cls = Boolean.TYPE;
                Class cls2 = Integer.TYPE;
                list = list2;
                declaredConstructor = DeviceSetting.class.getDeclaredConstructor(cls, cls, cls, cls, cls2, cls2, cls2, cls, cls, cls2, cls2, cls2, cls2, cls, cls, cls, cls, cls2, cls2, cls2, cls2, cls, cls, cls2, cls2, String.class, cls2, cls, cls2, cls2, cls2, cls2, cls, cls2, cls2, cls2, cls2, cls, cls2, DrinkBean[].class, List.class, cls2, cls2, cls2, cls, cls, cls, cls, cls, cls, cls, cls2, cls2, cls2, cls2, cls2, cls2, cls2, cls2, Util.c);
                this.constructorRef = declaredConstructor;
                Intrinsics.checkNotNullExpressionValue(declaredConstructor, "also(...)");
            } else {
                list = list2;
            }
            DeviceSetting deviceSettingNewInstance = declaredConstructor.newInstance(boolFromJson, boolFromJson2, boolFromJson3, boolFromJson4, numFromJson2, numFromJson3, numFromJson4, boolFromJson5, boolFromJson6, numFromJson5, numFromJson6, numFromJson7, numFromJson8, boolFromJson7, boolFromJson8, boolFromJson9, boolFromJson10, numFromJson9, numFromJson10, numFromJson11, numFromJson12, boolFromJson11, boolFromJson12, numFromJson13, numFromJson14, str3, num2, boolFromJson13, numFromJson15, numFromJson16, numFromJson17, numFromJson18, boolFromJson14, numFromJson19, numFromJson20, numFromJson21, numFromJson22, boolFromJson15, numFromJson23, drinkBeanArrFromJson, list, numFromJson24, numFromJson25, numFromJson26, boolFromJson16, boolFromJson17, boolFromJson18, boolFromJson19, boolFromJson20, boolFromJson21, boolFromJson22, numFromJson27, numFromJson28, numFromJson29, numFromJson30, numFromJson31, numFromJson32, Integer.valueOf(i2), Integer.valueOf(i3), null);
            Intrinsics.checkNotNullExpressionValue(deviceSettingNewInstance, "newInstance(...)");
            return deviceSettingNewInstance;
        }
        boolean zBooleanValue = boolFromJson.booleanValue();
        boolean zBooleanValue2 = boolFromJson2.booleanValue();
        boolean zBooleanValue3 = boolFromJson3.booleanValue();
        boolean zBooleanValue4 = boolFromJson4.booleanValue();
        int iIntValue = numFromJson2.intValue();
        int iIntValue2 = numFromJson3.intValue();
        int iIntValue3 = numFromJson4.intValue();
        boolean zBooleanValue5 = boolFromJson5.booleanValue();
        boolean zBooleanValue6 = boolFromJson6.booleanValue();
        int iIntValue4 = numFromJson5.intValue();
        int iIntValue5 = numFromJson6.intValue();
        int iIntValue6 = numFromJson7.intValue();
        int iIntValue7 = numFromJson8.intValue();
        boolean zBooleanValue7 = boolFromJson7.booleanValue();
        boolean zBooleanValue8 = boolFromJson8.booleanValue();
        boolean zBooleanValue9 = boolFromJson9.booleanValue();
        boolean zBooleanValue10 = boolFromJson10.booleanValue();
        int iIntValue8 = numFromJson9.intValue();
        int iIntValue9 = numFromJson10.intValue();
        int iIntValue10 = numFromJson11.intValue();
        int iIntValue11 = numFromJson12.intValue();
        boolean zBooleanValue11 = boolFromJson11.booleanValue();
        boolean zBooleanValue12 = boolFromJson12.booleanValue();
        int iIntValue12 = numFromJson13.intValue();
        int iIntValue13 = numFromJson14.intValue();
        Intrinsics.checkNotNull(str3, "null cannot be cast to non-null type kotlin.String");
        int iIntValue14 = num2.intValue();
        boolean zBooleanValue13 = boolFromJson13.booleanValue();
        int iIntValue15 = numFromJson15.intValue();
        int iIntValue16 = numFromJson16.intValue();
        int iIntValue17 = numFromJson17.intValue();
        int iIntValue18 = numFromJson18.intValue();
        boolean zBooleanValue14 = boolFromJson14.booleanValue();
        int iIntValue19 = numFromJson19.intValue();
        int iIntValue20 = numFromJson20.intValue();
        int iIntValue21 = numFromJson21.intValue();
        int iIntValue22 = numFromJson22.intValue();
        boolean zBooleanValue15 = boolFromJson15.booleanValue();
        int iIntValue23 = numFromJson23.intValue();
        List<AlarmBean> list3 = listFromJson;
        Intrinsics.checkNotNull(list3, "null cannot be cast to non-null type kotlin.collections.MutableList<com.qcwireless.smart.ui.base.bean.device.AlarmBean>");
        return new DeviceSetting(zBooleanValue, zBooleanValue2, zBooleanValue3, zBooleanValue4, iIntValue, iIntValue2, iIntValue3, zBooleanValue5, zBooleanValue6, iIntValue4, iIntValue5, iIntValue6, iIntValue7, zBooleanValue7, zBooleanValue8, zBooleanValue9, zBooleanValue10, iIntValue8, iIntValue9, iIntValue10, iIntValue11, zBooleanValue11, zBooleanValue12, iIntValue12, iIntValue13, str3, iIntValue14, zBooleanValue13, iIntValue15, iIntValue16, iIntValue17, iIntValue18, zBooleanValue14, iIntValue19, iIntValue20, iIntValue21, iIntValue22, zBooleanValue15, iIntValue23, drinkBeanArrFromJson, TypeIntrinsics.asMutableList(list3), numFromJson24.intValue(), numFromJson25.intValue(), numFromJson26.intValue(), boolFromJson16.booleanValue(), boolFromJson17.booleanValue(), boolFromJson18.booleanValue(), boolFromJson19.booleanValue(), boolFromJson20.booleanValue(), boolFromJson21.booleanValue(), boolFromJson22.booleanValue(), numFromJson27.intValue(), numFromJson28.intValue(), numFromJson29.intValue(), numFromJson30.intValue(), numFromJson31.intValue(), numFromJson32.intValue());
    }

    @Override // com.squareup.moshi.JsonAdapter
    public void toJson(@NotNull JsonWriter writer, @Nullable DeviceSetting value_) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.beginObject();
        writer.name("callSwitch");
        this.booleanAdapter.toJson(writer, Boolean.valueOf(value_.getCallSwitch()));
        writer.name("messagePushSwitch");
        this.booleanAdapter.toJson(writer, Boolean.valueOf(value_.getMessagePushSwitch()));
        writer.name("smsPushSwitch");
        this.booleanAdapter.toJson(writer, Boolean.valueOf(value_.getSmsPushSwitch()));
        writer.name("bpSwitch");
        this.booleanAdapter.toJson(writer, Boolean.valueOf(value_.getBpSwitch()));
        writer.name("bpStart");
        this.intAdapter.toJson(writer, Integer.valueOf(value_.getBpStart()));
        writer.name("bpEnd");
        this.intAdapter.toJson(writer, Integer.valueOf(value_.getBpEnd()));
        writer.name("bpInterval");
        this.intAdapter.toJson(writer, Integer.valueOf(value_.getBpInterval()));
        writer.name("hrDetection");
        this.booleanAdapter.toJson(writer, Boolean.valueOf(value_.getHrDetection()));
        writer.name("tempDetection");
        this.booleanAdapter.toJson(writer, Boolean.valueOf(value_.getTempDetection()));
        writer.name("hrInterval");
        this.intAdapter.toJson(writer, Integer.valueOf(value_.getHrInterval()));
        writer.name("hrStart");
        this.intAdapter.toJson(writer, Integer.valueOf(value_.getHrStart()));
        writer.name("hrTooLow");
        this.intAdapter.toJson(writer, Integer.valueOf(value_.getHrTooLow()));
        writer.name("hrTooHigh");
        this.intAdapter.toJson(writer, Integer.valueOf(value_.getHrTooHigh()));
        writer.name("hrvEnable");
        this.booleanAdapter.toJson(writer, Boolean.valueOf(value_.getHrvEnable()));
        writer.name("bo2Detection");
        this.booleanAdapter.toJson(writer, Boolean.valueOf(value_.getBo2Detection()));
        writer.name("pressureDetection");
        this.booleanAdapter.toJson(writer, Boolean.valueOf(value_.getPressureDetection()));
        writer.name("wristSense");
        this.booleanAdapter.toJson(writer, Boolean.valueOf(value_.getWristSense()));
        writer.name("wristSenseHand");
        this.intAdapter.toJson(writer, Integer.valueOf(value_.getWristSenseHand()));
        writer.name("timeFormat");
        this.intAdapter.toJson(writer, Integer.valueOf(value_.getTimeFormat()));
        writer.name("weatherFormat");
        this.intAdapter.toJson(writer, Integer.valueOf(value_.getWeatherFormat()));
        writer.name("metricUnit");
        this.intAdapter.toJson(writer, Integer.valueOf(value_.getMetricUnit()));
        writer.name("disturbSwitch");
        this.booleanAdapter.toJson(writer, Boolean.valueOf(value_.getDisturbSwitch()));
        writer.name("disturbManualSwitch");
        this.booleanAdapter.toJson(writer, Boolean.valueOf(value_.getDisturbManualSwitch()));
        writer.name("disturbStart");
        this.intAdapter.toJson(writer, Integer.valueOf(value_.getDisturbStart()));
        writer.name("disturbEnd");
        this.intAdapter.toJson(writer, Integer.valueOf(value_.getDisturbEnd()));
        writer.name("firmwareVersion");
        this.stringAdapter.toJson(writer, value_.getFirmwareVersion());
        writer.name("screenLight");
        this.intAdapter.toJson(writer, Integer.valueOf(value_.getScreenLight()));
        writer.name("prayRemindSwitch");
        this.booleanAdapter.toJson(writer, Boolean.valueOf(value_.getPrayRemindSwitch()));
        writer.name("prayStart");
        this.intAdapter.toJson(writer, Integer.valueOf(value_.getPrayStart()));
        writer.name("prayEnd");
        this.intAdapter.toJson(writer, Integer.valueOf(value_.getPrayEnd()));
        writer.name("prayDuring");
        this.intAdapter.toJson(writer, Integer.valueOf(value_.getPrayDuring()));
        writer.name("prayWeek");
        this.intAdapter.toJson(writer, Integer.valueOf(value_.getPrayWeek()));
        writer.name("longSitSwitch");
        this.booleanAdapter.toJson(writer, Boolean.valueOf(value_.getLongSitSwitch()));
        writer.name("longSitStart");
        this.intAdapter.toJson(writer, Integer.valueOf(value_.getLongSitStart()));
        writer.name("longSitEnd");
        this.intAdapter.toJson(writer, Integer.valueOf(value_.getLongSitEnd()));
        writer.name("longSitDuring");
        this.intAdapter.toJson(writer, Integer.valueOf(value_.getLongSitDuring()));
        writer.name("longSitWeek");
        this.intAdapter.toJson(writer, Integer.valueOf(value_.getLongSitWeek()));
        writer.name("drinkSwitch");
        this.booleanAdapter.toJson(writer, Boolean.valueOf(value_.getDrinkSwitch()));
        writer.name("drinkWeek");
        this.intAdapter.toJson(writer, Integer.valueOf(value_.getDrinkWeek()));
        writer.name("drinkArray");
        this.arrayOfDrinkBeanAdapter.toJson(writer, value_.getDrinkArray());
        writer.name("alarmList");
        this.mutableListOfAlarmBeanAdapter.toJson(writer, value_.getAlarmList());
        writer.name("avatarScreen");
        this.intAdapter.toJson(writer, Integer.valueOf(value_.getAvatarScreen()));
        writer.name("avatarWidth");
        this.intAdapter.toJson(writer, Integer.valueOf(value_.getAvatarWidth()));
        writer.name("avatarHeight");
        this.intAdapter.toJson(writer, Integer.valueOf(value_.getAvatarHeight()));
        writer.name("batteryWarming");
        this.booleanAdapter.toJson(writer, Boolean.valueOf(value_.getBatteryWarming()));
        writer.name("gestureSwitch");
        this.booleanAdapter.toJson(writer, Boolean.valueOf(value_.getGestureSwitch()));
        writer.name("touchSwitch");
        this.booleanAdapter.toJson(writer, Boolean.valueOf(value_.getTouchSwitch()));
        writer.name("touchSleep");
        this.booleanAdapter.toJson(writer, Boolean.valueOf(value_.getTouchSleep()));
        writer.name("screenSetting");
        this.booleanAdapter.toJson(writer, Boolean.valueOf(value_.getScreenSetting()));
        writer.name("leftOrRight");
        this.booleanAdapter.toJson(writer, Boolean.valueOf(value_.getLeftOrRight()));
        writer.name("lightAllDay");
        this.booleanAdapter.toJson(writer, Boolean.valueOf(value_.getLightAllDay()));
        writer.name("lightStart");
        this.intAdapter.toJson(writer, Integer.valueOf(value_.getLightStart()));
        writer.name("lightEnd");
        this.intAdapter.toJson(writer, Integer.valueOf(value_.getLightEnd()));
        writer.name("lightLevel");
        this.intAdapter.toJson(writer, Integer.valueOf(value_.getLightLevel()));
        writer.name("maxLightLevel");
        this.intAdapter.toJson(writer, Integer.valueOf(value_.getMaxLightLevel()));
        writer.name("warmingHeart");
        this.intAdapter.toJson(writer, Integer.valueOf(value_.getWarmingHeart()));
        writer.name("open");
        this.intAdapter.toJson(writer, Integer.valueOf(value_.getOpen()));
        writer.endObject();
    }
}
