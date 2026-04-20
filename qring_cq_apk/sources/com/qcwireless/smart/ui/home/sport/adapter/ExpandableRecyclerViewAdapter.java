package com.qcwireless.smart.ui.home.sport.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.location.BDLocation;
import com.baidu.location.LocationConst;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.R;
import com.qcwireless.smart.ui.home.sport.bean.DataListTree;
import com.qcwireless.smart.ui.home.sport.bean.ItemStatus;
import com.qcwireless.smart.ui.home.sport.bean.SportDetail;
import com.realsil.sdk.bbpro.equalizer.AudioEq;
import com.realsil.sdk.core.bluetooth.connection.le.GattError;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class ExpandableRecyclerViewAdapter extends RecyclerView.Adapter {
    public Context a;
    public List b;
    public List c;
    public Map d;
    public DecimalFormat e;
    public boolean f;
    public SubItemListener g;

    public static class GroupItemViewHolder extends RecyclerView.ViewHolder {
        public TextView a;
        public ImageView b;

        public GroupItemViewHolder(View view) {
            super(view);
            this.a = (TextView) view.findViewById(R.id.tv_item_group_title);
            this.b = (ImageView) view.findViewById(R.id.image_click);
        }
    }

    public interface SubItemListener {
        void itemClick(SportDetail sportDetail);
    }

    public static class SubItemViewHolder extends RecyclerView.ViewHolder {
        public TextView a;
        public TextView b;
        public TextView c;
        public Group d;
        public ImageView e;
        public ConstraintLayout f;

        public SubItemViewHolder(View view) {
            super(view);
            this.a = (TextView) view.findViewById(R.id.tv_sport_distance);
            this.b = (TextView) view.findViewById(R.id.tv_sport_duration);
            this.c = (TextView) view.findViewById(R.id.tv_sport_speed);
            this.d = (Group) view.findViewById(R.id.group_speed);
            this.e = (ImageView) view.findViewById(R.id.sport_type_image);
            this.f = (ConstraintLayout) view.findViewById(R.id.item_layout);
        }
    }

    public ExpandableRecyclerViewAdapter(Context context) {
        HashMap map = new HashMap();
        this.d = map;
        this.a = context;
        map.put(4, new int[]{R.string.qc_text_213, R.mipmap.ic_sport_4});
        this.d.put(5, new int[]{R.string.qc_text_271, R.mipmap.ic_sport_5});
        this.d.put(6, new int[]{R.string.qc_text_338, R.mipmap.ic_sport_6});
        this.d.put(7, new int[]{R.string.qc_text_295, R.mipmap.ic_sport_7});
        this.d.put(8, new int[]{R.string.qc_text_214, R.mipmap.ic_sport_8});
        this.d.put(9, new int[]{R.string.qc_text_216, R.mipmap.ic_sport_9});
        this.d.put(10, new int[]{R.string.qc_text_215, R.mipmap.ic_sport_10});
        this.d.put(11, new int[]{R.string.qc_text_217, R.mipmap.ic_sport_11});
        this.d.put(20, new int[]{R.string.qc_text_339, R.mipmap.ic_sport_8});
        this.d.put(21, new int[]{R.string.qc_text_340, R.mipmap.ic_sport_21});
        this.d.put(22, new int[]{R.string.qc_text_341, R.mipmap.ic_sport_22});
        this.d.put(23, new int[]{R.string.qc_text_342, R.mipmap.ic_sport_23});
        this.d.put(24, new int[]{R.string.qc_text_343, R.mipmap.ic_sport_24});
        this.d.put(25, new int[]{R.string.qc_text_344, R.mipmap.ic_sport_25});
        this.d.put(26, new int[]{R.string.qc_text_345, R.mipmap.ic_sport_26});
        this.d.put(27, new int[]{R.string.qc_text_346, R.mipmap.ic_sport_27});
        this.d.put(28, new int[]{R.string.qc_text_347, R.mipmap.ic_sport_28});
        this.d.put(29, new int[]{R.string.qc_text_348, R.mipmap.ic_sport_29});
        this.d.put(30, new int[]{R.string.qc_text_349, R.mipmap.ic_sport_30});
        this.d.put(31, new int[]{R.string.qc_text_350, R.mipmap.ic_sport_31});
        this.d.put(32, new int[]{R.string.qc_text_351, R.mipmap.ic_sport_32});
        this.d.put(33, new int[]{R.string.qc_text_352, R.mipmap.ic_sport_33});
        this.d.put(34, new int[]{R.string.qc_text_353, R.mipmap.ic_sport_34});
        this.d.put(35, new int[]{R.string.qc_text_354, R.mipmap.ic_sport_35});
        this.d.put(36, new int[]{R.string.qc_text_355, R.mipmap.ic_sport_36});
        this.d.put(40, new int[]{R.string.qc_text_2590, R.mipmap.ic_sport_40});
        this.d.put(41, new int[]{R.string.qc_text_2615, R.mipmap.ic_sport_41});
        this.d.put(42, new int[]{R.string.qc_text_2654, R.mipmap.ic_sport_42});
        this.d.put(43, new int[]{R.string.qc_text_2576, R.mipmap.ic_sport_43});
        this.d.put(44, new int[]{R.string.qc_text_2526, R.mipmap.ic_sport_44});
        this.d.put(45, new int[]{R.string.qc_text_2567, R.mipmap.ic_sport_45});
        this.d.put(50, new int[]{R.string.qc_text_2557, R.mipmap.ic_sport_50});
        this.d.put(51, new int[]{R.string.qc_text_2618, R.mipmap.ic_sport_51});
        this.d.put(52, new int[]{R.string.qc_text_2613, R.mipmap.ic_sport_52});
        this.d.put(53, new int[]{R.string.qc_text_2645, R.mipmap.ic_sport_53});
        this.d.put(55, new int[]{R.string.qc_text_2651, R.mipmap.ic_sport_55});
        this.d.put(56, new int[]{R.string.qc_text_2620, R.mipmap.ic_sport_56});
        this.d.put(57, new int[]{R.string.qc_text_2597, R.mipmap.ic_sport_57});
        this.d.put(58, new int[]{R.string.qc_text_2559, R.mipmap.ic_sport_58});
        this.d.put(60, new int[]{R.string.qc_text_2558, R.mipmap.ic_sport_60});
        this.d.put(61, new int[]{R.string.qc_text_2537, R.mipmap.ic_sport_61});
        this.d.put(62, new int[]{R.string.qc_text_2535, R.mipmap.ic_sport_62});
        this.d.put(63, new int[]{R.string.qc_text_2528, R.mipmap.ic_sport_63});
        this.d.put(64, new int[]{R.string.qc_text_2560, R.mipmap.ic_sport_64});
        this.d.put(65, new int[]{R.string.qc_text_2591, R.mipmap.ic_sport_65});
        this.d.put(66, new int[]{R.string.qc_text_2610, R.mipmap.ic_sport_66});
        this.d.put(67, new int[]{R.string.qc_text_2653, R.mipmap.ic_sport_67});
        this.d.put(68, new int[]{R.string.qc_text_2607, R.mipmap.ic_sport_68});
        this.d.put(69, new int[]{R.string.qc_text_2622, R.mipmap.ic_sport_69});
        this.d.put(70, new int[]{R.string.qc_text_2584, R.mipmap.ic_sport_70});
        this.d.put(71, new int[]{R.string.qc_text_2657, R.mipmap.ic_sport_71});
        this.d.put(80, new int[]{R.string.qc_text_2589, R.mipmap.ic_sport_80});
        this.d.put(81, new int[]{R.string.qc_text_2627, R.mipmap.ic_sport_81});
        this.d.put(82, new int[]{R.string.qc_text_2563, R.mipmap.ic_sport_82});
        this.d.put(83, new int[]{R.string.qc_text_2525, R.mipmap.ic_sport_83});
        this.d.put(84, new int[]{R.string.qc_text_2553, R.mipmap.ic_sport_84});
        this.d.put(85, new int[]{R.string.qc_text_2573, R.mipmap.ic_sport_85});
        this.d.put(86, new int[]{R.string.qc_text_2617, R.mipmap.ic_sport_86});
        this.d.put(87, new int[]{R.string.qc_text_2638, R.mipmap.ic_sport_87});
        this.d.put(88, new int[]{R.string.qc_text_2582, R.mipmap.ic_sport_88});
        this.d.put(89, new int[]{R.string.qc_text_2566, R.mipmap.ic_sport_89});
        this.d.put(90, new int[]{R.string.qc_text_2672, R.mipmap.ic_sport_90});
        this.d.put(91, new int[]{R.string.qc_text_2605, R.mipmap.ic_sport_91});
        this.d.put(92, new int[]{R.string.qc_text_2634, R.mipmap.ic_sport_92});
        this.d.put(93, new int[]{R.string.qc_text_2580, R.mipmap.ic_sport_93});
        this.d.put(94, new int[]{R.string.qc_text_2596, R.mipmap.ic_sport_94});
        this.d.put(95, new int[]{R.string.qc_text_2530, R.mipmap.ic_sport_95});
        this.d.put(96, new int[]{R.string.qc_text_2625, R.mipmap.ic_sport_96});
        this.d.put(97, new int[]{R.string.qc_text_2656, R.mipmap.ic_sport_97});
        this.d.put(98, new int[]{R.string.qc_text_2570, R.mipmap.ic_sport_98});
        this.d.put(99, new int[]{R.string.qc_text_2595, R.mipmap.ic_sport_99});
        this.d.put(100, new int[]{R.string.qc_text_2628, R.mipmap.ic_sport_100});
        this.d.put(110, new int[]{R.string.qc_text_2550, R.mipmap.ic_sport_110});
        this.d.put(111, new int[]{R.string.qc_text_2574, R.mipmap.ic_sport_111});
        this.d.put(Integer.valueOf(LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), new int[]{R.string.qc_text_2539, R.mipmap.ic_sport_112});
        this.d.put(Integer.valueOf(LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_MODEL_CUL_FAILED), new int[]{R.string.qc_text_2516, R.mipmap.ic_sport_113});
        this.d.put(114, new int[]{R.string.qc_text_2575, R.mipmap.ic_sport_114});
        this.d.put(115, new int[]{R.string.qc_text_2673, R.mipmap.ic_sport_115});
        this.d.put(116, new int[]{R.string.qc_text_2579, R.mipmap.ic_sport_116});
        this.d.put(117, new int[]{R.string.qc_text_2577, R.mipmap.ic_sport_117});
        this.d.put(118, new int[]{R.string.qc_text_2642, R.mipmap.ic_sport_118});
        this.d.put(119, new int[]{R.string.qc_text_2548, R.mipmap.ic_sport_119});
        this.d.put(120, new int[]{R.string.qc_text_2592, R.mipmap.ic_sport_120});
        this.d.put(121, new int[]{R.string.qc_text_2588, R.mipmap.ic_sport_121});
        this.d.put(122, new int[]{R.string.qc_text_2641, R.mipmap.ic_sport_122});
        this.d.put(123, new int[]{R.string.qc_text_2643, R.mipmap.ic_sport_123});
        this.d.put(124, new int[]{R.string.qc_text_2533, R.mipmap.ic_sport_124});
        this.d.put(125, new int[]{R.string.qc_text_2633, R.mipmap.ic_sport_125});
        this.d.put(126, new int[]{R.string.qc_text_2598, R.mipmap.ic_sport_126});
        this.d.put(Integer.valueOf(GattError.GATT_WRONG_STATE), new int[]{R.string.qc_text_2603, R.mipmap.ic_sport_130});
        this.d.put(Integer.valueOf(GattError.GATT_DB_FULL), new int[]{R.string.qc_text_2623, R.mipmap.ic_sport_131});
        this.d.put(Integer.valueOf(GattError.GATT_BUSY), new int[]{R.string.qc_text_2640, R.mipmap.ic_sport_132});
        this.d.put(Integer.valueOf(GattError.GATT_ERROR), new int[]{R.string.qc_text_2630, R.mipmap.ic_sport_133});
        this.d.put(Integer.valueOf(GattError.GATT_CMD_STARTED), new int[]{R.string.qc_text_2631, R.mipmap.ic_sport_134});
        this.d.put(Integer.valueOf(GattError.GATT_ILLEGAL_PARAMETER), new int[]{R.string.qc_text_2604, R.mipmap.ic_sport_135});
        this.d.put(Integer.valueOf(GattError.GATT_PENDING), new int[]{R.string.qc_text_2629, R.mipmap.ic_sport_136});
        this.d.put(Integer.valueOf(GattError.GATT_AUTH_FAIL), new int[]{R.string.qc_text_2578, R.mipmap.ic_sport_137});
        this.d.put(138, new int[]{R.string.qc_text_2671, R.mipmap.ic_sport_138});
        this.d.put(Integer.valueOf(GattError.GATT_INVALID_CFG), new int[]{R.string.qc_text_2569, R.mipmap.ic_sport_139});
        this.d.put(Integer.valueOf(GattError.GATT_SERVICE_STARTED), new int[]{R.string.qc_text_2606, R.mipmap.ic_sport_140});
        this.d.put(Integer.valueOf(GattError.GATT_ENCRYPED_NO_MITM), new int[]{R.string.qc_text_2568, R.mipmap.ic_sport_141});
        this.d.put(Integer.valueOf(GattError.GATT_NOT_ENCRYPTED), new int[]{R.string.qc_text_2568, R.mipmap.ic_sport_142});
        this.d.put(150, new int[]{R.string.qc_text_2612, R.mipmap.ic_sport_150});
        this.d.put(151, new int[]{R.string.qc_text_2611, R.mipmap.ic_sport_151});
        this.d.put(152, new int[]{R.string.qc_text_2519, R.mipmap.ic_sport_152});
        this.d.put(153, new int[]{R.string.qc_text_2581, R.mipmap.ic_sport_153});
        this.d.put(154, new int[]{R.string.qc_text_2674, R.mipmap.ic_sport_154});
        this.d.put(155, new int[]{R.string.qc_text_2602, R.mipmap.ic_sport_155});
        this.d.put(156, new int[]{R.string.qc_text_2522, R.mipmap.ic_sport_156});
        this.d.put(157, new int[]{R.string.qc_text_2587, R.mipmap.ic_sport_157});
        this.d.put(158, new int[]{R.string.qc_text_2518, R.mipmap.ic_sport_158});
        this.d.put(159, new int[]{R.string.qc_text_2621, R.mipmap.ic_sport_159});
        this.d.put(Integer.valueOf(BDLocation.TypeCoarseLocation), new int[]{R.string.qc_text_2520, R.mipmap.ic_sport_160});
        this.d.put(Integer.valueOf(BDLocation.TypeNetWorkLocation), new int[]{R.string.qc_text_2585, R.mipmap.ic_sport_161});
        this.d.put(Integer.valueOf(BDLocation.TypeServerDecryptError), new int[]{R.string.qc_text_2599, R.mipmap.ic_sport_162});
        this.d.put(163, new int[]{R.string.qc_text_2658, R.mipmap.ic_sport_163});
        this.d.put(164, new int[]{R.string.qc_text_2632, R.mipmap.ic_sport_164});
        this.d.put(165, new int[]{R.string.qc_text_2540, R.mipmap.ic_sport_165});
        this.d.put(166, new int[]{R.string.qc_text_2626, R.mipmap.ic_sport_166});
        this.d.put(Integer.valueOf(BDLocation.TypeServerError), new int[]{R.string.qc_text_2524, R.mipmap.ic_sport_167});
        this.d.put(168, new int[]{R.string.qc_text_2571, R.mipmap.ic_sport_168});
        this.d.put(169, new int[]{R.string.qc_text_2619, R.mipmap.ic_sport_169});
        this.d.put(170, new int[]{R.string.qc_text_2608, R.mipmap.ic_sport_170});
        this.d.put(171, new int[]{R.string.qc_text_2532, R.mipmap.ic_sport_171});
        this.d.put(172, new int[]{R.string.qc_text_2562, R.mipmap.ic_sport_172});
        this.d.put(173, new int[]{R.string.qc_text_2531, R.mipmap.ic_sport_173});
        this.d.put(174, new int[]{R.string.qc_text_2515, R.mipmap.ic_sport_174});
        this.d.put(175, new int[]{R.string.qc_text_2593, R.mipmap.ic_sport_175});
        this.d.put(180, new int[]{R.string.qc_text_2556, R.mipmap.ic_sport_180});
        this.d.put(181, new int[]{R.string.qc_text_2541, R.mipmap.ic_sport_181});
        this.d.put(182, new int[]{R.string.qc_text_2583, R.mipmap.ic_sport_182});
        this.d.put(183, new int[]{R.string.qc_text_2527, R.mipmap.ic_sport_183});
        this.d.put(184, new int[]{R.string.qc_text_2545, R.mipmap.ic_sport_184});
        this.d.put(185, new int[]{R.string.qc_text_2561, R.mipmap.ic_sport_185});
        this.d.put(186, new int[]{R.string.qc_text_2572, R.mipmap.ic_sport_186});
        this.d.put(187, new int[]{R.string.qc_text_2616, R.mipmap.ic_sport_187});
        this.d.put(188, new int[]{R.string.qc_text_2594, R.mipmap.ic_sport_188});
        this.d.put(189, new int[]{R.string.qc_text_2546, R.mipmap.ic_sport_189});
        this.d.put(190, new int[]{R.string.qc_text_2624, R.mipmap.ic_sport_190});
        this.d.put(191, new int[]{R.string.qc_text_2529, R.mipmap.ic_sport_191});
        this.d.put(192, new int[]{R.string.qc_text_2549, R.mipmap.ic_sport_192});
        this.d.put(193, new int[]{R.string.qc_text_2652, R.mipmap.ic_sport_193});
        this.d.put(194, new int[]{R.string.qc_text_2536, R.mipmap.ic_sport_194});
        this.d.put(195, new int[]{R.string.qc_text_2538, R.mipmap.ic_sport_195});
        this.d.put(196, new int[]{R.string.qc_text_2555, R.mipmap.ic_sport_196});
        this.d.put(197, new int[]{R.string.qc_text_2675, R.mipmap.ic_sport_197});
        this.d.put(198, new int[]{R.string.qc_text_2523, R.mipmap.ic_sport_198});
        this.d.put(199, new int[]{R.string.qc_text_2646, R.mipmap.ic_sport_199});
        this.d.put(200, new int[]{R.string.qc_text_2648, R.mipmap.ic_sport_200});
        this.d.put(201, new int[]{R.string.qc_text_2647, R.mipmap.ic_sport_201});
        this.d.put(202, new int[]{R.string.qc_text_2649, R.mipmap.ic_sport_202});
        this.d.put(210, new int[]{R.string.qc_text_2554, R.mipmap.ic_sport_210});
        this.d.put(211, new int[]{R.string.qc_text_2544, R.mipmap.ic_sport_211});
        this.d.put(Integer.valueOf(AudioEq.PARSE_EQ_DATA_LENGTH), new int[]{R.string.qc_text_2543, R.mipmap.ic_sport_212});
        this.d.put(213, new int[]{R.string.qc_text_2542, R.mipmap.ic_sport_213});
        this.d.put(214, new int[]{R.string.qc_text_2517, R.mipmap.ic_sport_214});
        this.d.put(215, new int[]{R.string.qc_text_2534, R.mipmap.ic_sport_215});
        this.d.put(216, new int[]{R.string.qc_text_2586, R.mipmap.ic_sport_216});
        this.d.put(217, new int[]{R.string.qc_text_2601, R.mipmap.ic_sport_217});
        this.d.put(218, new int[]{R.string.qc_text_2609, R.mipmap.ic_sport_218});
        this.d.put(219, new int[]{R.string.qc_text_2659, R.mipmap.ic_sport_219});
        this.d.put(220, new int[]{R.string.qc_text_2635, R.mipmap.ic_sport_220});
        this.d.put(221, new int[]{R.string.qc_text_2521, R.mipmap.ic_sport_221});
        this.d.put(222, new int[]{R.string.qc_text_2636, R.mipmap.ic_sport_222});
        this.d.put(223, new int[]{R.string.qc_text_2514, R.mipmap.ic_sport_223});
        this.d.put(224, new int[]{R.string.qc_text_2650, R.mipmap.ic_sport_224});
        this.d.put(225, new int[]{R.string.qc_text_2655, R.mipmap.ic_sport_225});
        this.d.put(230, new int[]{R.string.qc_text_2552, R.mipmap.ic_sport_230});
        this.d.put(231, new int[]{R.string.qc_text_2639, R.mipmap.ic_sport_231});
        this.d.put(232, new int[]{R.string.qc_text_2551, R.mipmap.ic_sport_232});
        this.d.put(233, new int[]{R.string.qc_text_2670, R.mipmap.ic_sport_233});
        this.d.put(234, new int[]{R.string.qc_text_2600, R.mipmap.ic_sport_234});
        this.d.put(235, new int[]{R.string.qc_text_2637, R.mipmap.ic_sport_235});
        this.d.put(236, new int[]{R.string.qc_text_2614, R.mipmap.ic_sport_236});
        this.d.put(237, new int[]{R.string.qc_text_2547, R.mipmap.ic_sport_237});
        this.d.put(238, new int[]{R.string.qc_text_2565, R.mipmap.ic_sport_238});
        DecimalFormat decimalFormat = new DecimalFormat("0");
        this.e = decimalFormat;
        decimalFormat.setRoundingMode(RoundingMode.DOWN);
    }

    private ItemStatus getItemStatusByPosition(int i) {
        ItemStatus itemStatus = new ItemStatus();
        int i2 = 0;
        int size = 0;
        while (true) {
            if (i2 >= this.c.size()) {
                break;
            }
            if (size == i) {
                itemStatus.setViewType(0);
                itemStatus.setGroupItemIndex(i2);
                break;
            }
            if (size > i) {
                itemStatus.setViewType(1);
                int i3 = i2 - 1;
                itemStatus.setGroupItemIndex(i3);
                itemStatus.setSubItemIndex(i - (size - ((DataListTree) this.b.get(i3)).getSubItem().size()));
                break;
            }
            size++;
            if (((Boolean) this.c.get(i2)).booleanValue()) {
                size += ((DataListTree) this.b.get(i2)).getSubItem().size();
            }
            i2++;
        }
        if (i2 >= this.c.size()) {
            itemStatus.setViewType(1);
            int i4 = i2 - 1;
            itemStatus.setGroupItemIndex(i4);
            itemStatus.setSubItemIndex(i - (size - ((DataListTree) this.b.get(i4)).getSubItem().size()));
        }
        return itemStatus;
    }

    private void initGroupItemStatus() {
        this.c = new ArrayList();
        for (int i = 0; i < this.b.size(); i++) {
            this.c.add(Boolean.FALSE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBindViewHolder$0(int i, GroupItemViewHolder groupItemViewHolder, DataListTree dataListTree, View view) {
        if (((Boolean) this.c.get(i)).booleanValue()) {
            this.c.set(i, Boolean.FALSE);
            groupItemViewHolder.b.setImageResource(R.mipmap.icon_next);
            notifyItemRangeRemoved(groupItemViewHolder.getAdapterPosition() + 1, dataListTree.getSubItem().size());
        } else {
            this.c.set(i, Boolean.TRUE);
            groupItemViewHolder.b.setImageResource(R.mipmap.icon_down);
            notifyDataSetChanged();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (this.c.size() == 0) {
            return 0;
        }
        int size = 0;
        for (int i = 0; i < this.b.size(); i++) {
            try {
                size++;
                if (i < this.c.size() && ((Boolean) this.c.get(i)).booleanValue()) {
                    size += ((DataListTree) this.b.get(i)).getSubItem().size();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return size;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return getItemStatusByPosition(i).getViewType();
    }

    public float kmToIn(float f) {
        return f * 0.6213712f;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        ItemStatus itemStatusByPosition = getItemStatusByPosition(i);
        final DataListTree dataListTree = (DataListTree) this.b.get(itemStatusByPosition.getGroupItemIndex());
        if (itemStatusByPosition.getViewType() == 0) {
            final GroupItemViewHolder groupItemViewHolder = (GroupItemViewHolder) viewHolder;
            groupItemViewHolder.a.setText((CharSequence) dataListTree.getGroupItem());
            final int groupItemIndex = itemStatusByPosition.getGroupItemIndex();
            groupItemViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.qcwireless.smart.ui.home.sport.adapter.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.a.lambda$onBindViewHolder$0(groupItemIndex, groupItemViewHolder, dataListTree, view);
                }
            });
            return;
        }
        if (itemStatusByPosition.getViewType() == 1) {
            SubItemViewHolder subItemViewHolder = (SubItemViewHolder) viewHolder;
            final SportDetail sportDetail = (SportDetail) dataListTree.getSubItem().get(itemStatusByPosition.getSubItemIndex());
            if (this.d.get(Integer.valueOf(sportDetail.getSportType())) != null) {
                subItemViewHolder.e.setImageResource(((int[]) this.d.get(Integer.valueOf(sportDetail.getSportType())))[1]);
            }
            subItemViewHolder.b.setText(DateUtil.secondToStr(sportDetail.getDuration()));
            if (sportDetail.getDistance() > 0.0f) {
                int i2 = 5999;
                if (this.f) {
                    try {
                        float distance = (sportDetail.getDistance() * 1.0f) / 1000.0f;
                        subItemViewHolder.a.setText((Math.round(distance * 100.0f) / 100.0f) + "km");
                        int duration = (int) (((float) (sportDetail.getDuration() * 1000)) / sportDetail.getDistance());
                        if (duration <= 5999) {
                            i2 = duration;
                        }
                        subItemViewHolder.c.setText(DateUtil.dayMinToStrSymbol(i2));
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                } else {
                    try {
                        float fKmToIn = kmToIn((sportDetail.getDistance() * 1.0f) / 1000.0f);
                        subItemViewHolder.a.setText((Math.round(fKmToIn * 100.0f) / 100.0f) + "mile");
                        int duration2 = (int) ((((double) sportDetail.getDuration()) * 1609.34d) / ((double) sportDetail.getDistance()));
                        if (duration2 <= 5999) {
                            i2 = duration2;
                        }
                        subItemViewHolder.c.setText(DateUtil.dayMinToStrSymbol(i2));
                    } catch (Exception unused) {
                    }
                }
                subItemViewHolder.d.setVisibility(0);
            } else {
                subItemViewHolder.a.setText(this.e.format((sportDetail.getCalorie() * 1.0f) / 1000.0f) + "kcal");
                subItemViewHolder.d.setVisibility(8);
            }
            subItemViewHolder.f.setOnClickListener(new View.OnClickListener() { // from class: com.qcwireless.smart.ui.home.sport.adapter.ExpandableRecyclerViewAdapter.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (ExpandableRecyclerViewAdapter.this.g != null) {
                        ExpandableRecyclerViewAdapter.this.g.itemClick(sportDetail);
                    }
                }
            });
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i == 0) {
            return new GroupItemViewHolder(LayoutInflater.from(this.a).inflate(R.layout.recycleview_exp_list_group, viewGroup, false));
        }
        if (i == 1) {
            return new SubItemViewHolder(LayoutInflater.from(this.a).inflate(R.layout.recycleview_item_sport_detail, viewGroup, false));
        }
        return null;
    }

    public void setData(List<DataListTree<String, SportDetail>> list, boolean z) {
        this.b = list;
        this.f = z;
        initGroupItemStatus();
        notifyDataSetChanged();
    }

    public void setListener(SubItemListener subItemListener) {
        this.g = subItemListener;
    }
}
