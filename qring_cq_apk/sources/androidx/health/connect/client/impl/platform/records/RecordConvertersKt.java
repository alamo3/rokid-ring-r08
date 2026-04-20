package androidx.health.connect.client.impl.platform.records;

import android.annotation.SuppressLint;
import android.health.connect.datatypes.ActiveCaloriesBurnedRecord;
import android.health.connect.datatypes.BasalBodyTemperatureRecord;
import android.health.connect.datatypes.BasalMetabolicRateRecord;
import android.health.connect.datatypes.BloodGlucoseRecord;
import android.health.connect.datatypes.BloodPressureRecord;
import android.health.connect.datatypes.BodyFatRecord;
import android.health.connect.datatypes.BodyTemperatureRecord;
import android.health.connect.datatypes.BodyWaterMassRecord;
import android.health.connect.datatypes.BoneMassRecord;
import android.health.connect.datatypes.CervicalMucusRecord;
import android.health.connect.datatypes.CyclingPedalingCadenceRecord;
import android.health.connect.datatypes.DistanceRecord;
import android.health.connect.datatypes.ElevationGainedRecord;
import android.health.connect.datatypes.ExerciseCompletionGoal;
import android.health.connect.datatypes.ExerciseLap;
import android.health.connect.datatypes.ExercisePerformanceGoal;
import android.health.connect.datatypes.ExerciseRoute;
import android.health.connect.datatypes.ExerciseSegment;
import android.health.connect.datatypes.ExerciseSessionRecord;
import android.health.connect.datatypes.FloorsClimbedRecord;
import android.health.connect.datatypes.HeartRateRecord;
import android.health.connect.datatypes.HeartRateVariabilityRmssdRecord;
import android.health.connect.datatypes.HeightRecord;
import android.health.connect.datatypes.HydrationRecord;
import android.health.connect.datatypes.IntermenstrualBleedingRecord;
import android.health.connect.datatypes.LeanBodyMassRecord;
import android.health.connect.datatypes.MenstruationFlowRecord;
import android.health.connect.datatypes.MenstruationPeriodRecord;
import android.health.connect.datatypes.NutritionRecord;
import android.health.connect.datatypes.OvulationTestRecord;
import android.health.connect.datatypes.OxygenSaturationRecord;
import android.health.connect.datatypes.PlannedExerciseBlock;
import android.health.connect.datatypes.PlannedExerciseSessionRecord;
import android.health.connect.datatypes.PlannedExerciseStep;
import android.health.connect.datatypes.PowerRecord;
import android.health.connect.datatypes.Record;
import android.health.connect.datatypes.RespiratoryRateRecord;
import android.health.connect.datatypes.RestingHeartRateRecord;
import android.health.connect.datatypes.SexualActivityRecord;
import android.health.connect.datatypes.SkinTemperatureRecord;
import android.health.connect.datatypes.SleepSessionRecord;
import android.health.connect.datatypes.SpeedRecord;
import android.health.connect.datatypes.StepsCadenceRecord;
import android.health.connect.datatypes.StepsRecord;
import android.health.connect.datatypes.TotalCaloriesBurnedRecord;
import android.health.connect.datatypes.Vo2MaxRecord;
import android.health.connect.datatypes.WeightRecord;
import android.health.connect.datatypes.WheelchairPushesRecord;
import android.health.connect.datatypes.units.BloodGlucose;
import android.health.connect.datatypes.units.Percentage;
import android.health.connect.datatypes.units.Power;
import android.health.connect.datatypes.units.Pressure;
import android.health.connect.datatypes.units.TemperatureDelta;
import android.health.connect.datatypes.units.Velocity;
import android.health.connect.datatypes.units.Volume;
import androidx.annotation.RequiresApi;
import androidx.annotation.RequiresExtension;
import androidx.annotation.RestrictTo;
import androidx.health.connect.client.records.CyclingPedalingCadenceRecord;
import androidx.health.connect.client.records.ExerciseCompletionGoal;
import androidx.health.connect.client.records.ExercisePerformanceTarget;
import androidx.health.connect.client.records.ExerciseRoute;
import androidx.health.connect.client.records.ExerciseRouteResult;
import androidx.health.connect.client.records.HeartRateRecord;
import androidx.health.connect.client.records.PlannedExerciseStep;
import androidx.health.connect.client.records.PowerRecord;
import androidx.health.connect.client.records.RespiratoryRateRecord;
import androidx.health.connect.client.records.RestingHeartRateRecord;
import androidx.health.connect.client.records.SexualActivityRecord;
import androidx.health.connect.client.records.SkinTemperatureRecord;
import androidx.health.connect.client.records.SleepSessionRecord;
import androidx.health.connect.client.records.SpeedRecord;
import androidx.health.connect.client.records.StepsCadenceRecord;
import androidx.health.connect.client.records.StepsRecord;
import androidx.health.connect.client.records.TotalCaloriesBurnedRecord;
import androidx.health.connect.client.records.UtilsKt;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.health.connect.client.records.WeightRecord;
import androidx.health.connect.client.records.WheelchairPushesRecord;
import androidx.health.connect.client.units.Energy;
import androidx.health.connect.client.units.Length;
import androidx.health.connect.client.units.Mass;
import androidx.health.connect.client.units.Temperature;
import com.realsil.sdk.bbpro.q1.t;
import com.realsil.sdk.bbpro.t1.a2;
import com.realsil.sdk.bbpro.t1.a9;
import com.realsil.sdk.bbpro.t1.aa;
import com.realsil.sdk.bbpro.t1.ab;
import com.realsil.sdk.bbpro.t1.an;
import com.realsil.sdk.bbpro.t1.ao;
import com.realsil.sdk.bbpro.t1.ap;
import com.realsil.sdk.bbpro.t1.aq;
import com.realsil.sdk.bbpro.t1.b2;
import com.realsil.sdk.bbpro.t1.ba;
import com.realsil.sdk.bbpro.t1.bb;
import com.realsil.sdk.bbpro.t1.bl;
import com.realsil.sdk.bbpro.t1.bn;
import com.realsil.sdk.bbpro.t1.bo;
import com.realsil.sdk.bbpro.t1.bp;
import com.realsil.sdk.bbpro.t1.bq;
import com.realsil.sdk.bbpro.t1.br;
import com.realsil.sdk.bbpro.t1.c9;
import com.realsil.sdk.bbpro.t1.ca;
import com.realsil.sdk.bbpro.t1.cb;
import com.realsil.sdk.bbpro.t1.cl;
import com.realsil.sdk.bbpro.t1.cn;
import com.realsil.sdk.bbpro.t1.co;
import com.realsil.sdk.bbpro.t1.cp;
import com.realsil.sdk.bbpro.t1.cq;
import com.realsil.sdk.bbpro.t1.cr;
import com.realsil.sdk.bbpro.t1.d9;
import com.realsil.sdk.bbpro.t1.da;
import com.realsil.sdk.bbpro.t1.db;
import com.realsil.sdk.bbpro.t1.dl;
import com.realsil.sdk.bbpro.t1.dp;
import com.realsil.sdk.bbpro.t1.dq;
import com.realsil.sdk.bbpro.t1.dr;
import com.realsil.sdk.bbpro.t1.e2;
import com.realsil.sdk.bbpro.t1.e9;
import com.realsil.sdk.bbpro.t1.ea;
import com.realsil.sdk.bbpro.t1.en;
import com.realsil.sdk.bbpro.t1.eo;
import com.realsil.sdk.bbpro.t1.ep;
import com.realsil.sdk.bbpro.t1.er;
import com.realsil.sdk.bbpro.t1.f9;
import com.realsil.sdk.bbpro.t1.fa;
import com.realsil.sdk.bbpro.t1.fb;
import com.realsil.sdk.bbpro.t1.fl;
import com.realsil.sdk.bbpro.t1.fn;
import com.realsil.sdk.bbpro.t1.fo;
import com.realsil.sdk.bbpro.t1.fp;
import com.realsil.sdk.bbpro.t1.fq;
import com.realsil.sdk.bbpro.t1.fr;
import com.realsil.sdk.bbpro.t1.g2;
import com.realsil.sdk.bbpro.t1.g9;
import com.realsil.sdk.bbpro.t1.ga;
import com.realsil.sdk.bbpro.t1.gb;
import com.realsil.sdk.bbpro.t1.gi;
import com.realsil.sdk.bbpro.t1.gl;
import com.realsil.sdk.bbpro.t1.gn;
import com.realsil.sdk.bbpro.t1.go;
import com.realsil.sdk.bbpro.t1.gp;
import com.realsil.sdk.bbpro.t1.gq;
import com.realsil.sdk.bbpro.t1.gr;
import com.realsil.sdk.bbpro.t1.gs;
import com.realsil.sdk.bbpro.t1.h2;
import com.realsil.sdk.bbpro.t1.h8;
import com.realsil.sdk.bbpro.t1.h9;
import com.realsil.sdk.bbpro.t1.ha;
import com.realsil.sdk.bbpro.t1.hb;
import com.realsil.sdk.bbpro.t1.hn;
import com.realsil.sdk.bbpro.t1.ho;
import com.realsil.sdk.bbpro.t1.hq;
import com.realsil.sdk.bbpro.t1.hr;
import com.realsil.sdk.bbpro.t1.i7;
import com.realsil.sdk.bbpro.t1.i9;
import com.realsil.sdk.bbpro.t1.ib;
import com.realsil.sdk.bbpro.t1.ie;
import com.realsil.sdk.bbpro.t1.il;
import com.realsil.sdk.bbpro.t1.im;
import com.realsil.sdk.bbpro.t1.in;
import com.realsil.sdk.bbpro.t1.io;
import com.realsil.sdk.bbpro.t1.ip;
import com.realsil.sdk.bbpro.t1.iq;
import com.realsil.sdk.bbpro.t1.ir;
import com.realsil.sdk.bbpro.t1.j2;
import com.realsil.sdk.bbpro.t1.j8;
import com.realsil.sdk.bbpro.t1.j9;
import com.realsil.sdk.bbpro.t1.ja;
import com.realsil.sdk.bbpro.t1.jb;
import com.realsil.sdk.bbpro.t1.jl;
import com.realsil.sdk.bbpro.t1.jm;
import com.realsil.sdk.bbpro.t1.jn;
import com.realsil.sdk.bbpro.t1.jo;
import com.realsil.sdk.bbpro.t1.jp;
import com.realsil.sdk.bbpro.t1.jq;
import com.realsil.sdk.bbpro.t1.jr;
import com.realsil.sdk.bbpro.t1.k2;
import com.realsil.sdk.bbpro.t1.k8;
import com.realsil.sdk.bbpro.t1.k9;
import com.realsil.sdk.bbpro.t1.ka;
import com.realsil.sdk.bbpro.t1.kb;
import com.realsil.sdk.bbpro.t1.km;
import com.realsil.sdk.bbpro.t1.kn;
import com.realsil.sdk.bbpro.t1.ko;
import com.realsil.sdk.bbpro.t1.kp;
import com.realsil.sdk.bbpro.t1.kq;
import com.realsil.sdk.bbpro.t1.kr;
import com.realsil.sdk.bbpro.t1.l8;
import com.realsil.sdk.bbpro.t1.l9;
import com.realsil.sdk.bbpro.t1.la;
import com.realsil.sdk.bbpro.t1.lb;
import com.realsil.sdk.bbpro.t1.li;
import com.realsil.sdk.bbpro.t1.lm;
import com.realsil.sdk.bbpro.t1.ln;
import com.realsil.sdk.bbpro.t1.lp;
import com.realsil.sdk.bbpro.t1.lq;
import com.realsil.sdk.bbpro.t1.m2;
import com.realsil.sdk.bbpro.t1.m8;
import com.realsil.sdk.bbpro.t1.m9;
import com.realsil.sdk.bbpro.t1.ma;
import com.realsil.sdk.bbpro.t1.mb;
import com.realsil.sdk.bbpro.t1.mm;
import com.realsil.sdk.bbpro.t1.mn;
import com.realsil.sdk.bbpro.t1.mo;
import com.realsil.sdk.bbpro.t1.mp;
import com.realsil.sdk.bbpro.t1.mq;
import com.realsil.sdk.bbpro.t1.mr;
import com.realsil.sdk.bbpro.t1.n2;
import com.realsil.sdk.bbpro.t1.n8;
import com.realsil.sdk.bbpro.t1.n9;
import com.realsil.sdk.bbpro.t1.na;
import com.realsil.sdk.bbpro.t1.nb;
import com.realsil.sdk.bbpro.t1.nm;
import com.realsil.sdk.bbpro.t1.nn;
import com.realsil.sdk.bbpro.t1.no;
import com.realsil.sdk.bbpro.t1.np;
import com.realsil.sdk.bbpro.t1.nq;
import com.realsil.sdk.bbpro.t1.nr;
import com.realsil.sdk.bbpro.t1.o3;
import com.realsil.sdk.bbpro.t1.o8;
import com.realsil.sdk.bbpro.t1.o9;
import com.realsil.sdk.bbpro.t1.oa;
import com.realsil.sdk.bbpro.t1.ob;
import com.realsil.sdk.bbpro.t1.oh;
import com.realsil.sdk.bbpro.t1.ol;
import com.realsil.sdk.bbpro.t1.om;
import com.realsil.sdk.bbpro.t1.oo;
import com.realsil.sdk.bbpro.t1.op;
import com.realsil.sdk.bbpro.t1.oq;
import com.realsil.sdk.bbpro.t1.or;
import com.realsil.sdk.bbpro.t1.p9;
import com.realsil.sdk.bbpro.t1.pa;
import com.realsil.sdk.bbpro.t1.pk;
import com.realsil.sdk.bbpro.t1.pl;
import com.realsil.sdk.bbpro.t1.pm;
import com.realsil.sdk.bbpro.t1.pn;
import com.realsil.sdk.bbpro.t1.po;
import com.realsil.sdk.bbpro.t1.pp;
import com.realsil.sdk.bbpro.t1.pr;
import com.realsil.sdk.bbpro.t1.q9;
import com.realsil.sdk.bbpro.t1.qa;
import com.realsil.sdk.bbpro.t1.qh;
import com.realsil.sdk.bbpro.t1.qm;
import com.realsil.sdk.bbpro.t1.qn;
import com.realsil.sdk.bbpro.t1.qo;
import com.realsil.sdk.bbpro.t1.qp;
import com.realsil.sdk.bbpro.t1.qq;
import com.realsil.sdk.bbpro.t1.qr;
import com.realsil.sdk.bbpro.t1.r2;
import com.realsil.sdk.bbpro.t1.r8;
import com.realsil.sdk.bbpro.t1.r9;
import com.realsil.sdk.bbpro.t1.ra;
import com.realsil.sdk.bbpro.t1.rf;
import com.realsil.sdk.bbpro.t1.rg;
import com.realsil.sdk.bbpro.t1.rh;
import com.realsil.sdk.bbpro.t1.rj;
import com.realsil.sdk.bbpro.t1.rk;
import com.realsil.sdk.bbpro.t1.rm;
import com.realsil.sdk.bbpro.t1.rn;
import com.realsil.sdk.bbpro.t1.ro;
import com.realsil.sdk.bbpro.t1.rp;
import com.realsil.sdk.bbpro.t1.rq;
import com.realsil.sdk.bbpro.t1.rr;
import com.realsil.sdk.bbpro.t1.s2;
import com.realsil.sdk.bbpro.t1.s8;
import com.realsil.sdk.bbpro.t1.s9;
import com.realsil.sdk.bbpro.t1.sa;
import com.realsil.sdk.bbpro.t1.sh;
import com.realsil.sdk.bbpro.t1.sk;
import com.realsil.sdk.bbpro.t1.sn;
import com.realsil.sdk.bbpro.t1.so;
import com.realsil.sdk.bbpro.t1.sq;
import com.realsil.sdk.bbpro.t1.sr;
import com.realsil.sdk.bbpro.t1.t8;
import com.realsil.sdk.bbpro.t1.t9;
import com.realsil.sdk.bbpro.t1.ti;
import com.realsil.sdk.bbpro.t1.tm;
import com.realsil.sdk.bbpro.t1.tn;
import com.realsil.sdk.bbpro.t1.to;
import com.realsil.sdk.bbpro.t1.tq;
import com.realsil.sdk.bbpro.t1.u7;
import com.realsil.sdk.bbpro.t1.u8;
import com.realsil.sdk.bbpro.t1.u9;
import com.realsil.sdk.bbpro.t1.ua;
import com.realsil.sdk.bbpro.t1.uk;
import com.realsil.sdk.bbpro.t1.um;
import com.realsil.sdk.bbpro.t1.un;
import com.realsil.sdk.bbpro.t1.uo;
import com.realsil.sdk.bbpro.t1.up;
import com.realsil.sdk.bbpro.t1.uq;
import com.realsil.sdk.bbpro.t1.v1;
import com.realsil.sdk.bbpro.t1.v8;
import com.realsil.sdk.bbpro.t1.v9;
import com.realsil.sdk.bbpro.t1.va;
import com.realsil.sdk.bbpro.t1.ve;
import com.realsil.sdk.bbpro.t1.vk;
import com.realsil.sdk.bbpro.t1.vm;
import com.realsil.sdk.bbpro.t1.vn;
import com.realsil.sdk.bbpro.t1.vo;
import com.realsil.sdk.bbpro.t1.vp;
import com.realsil.sdk.bbpro.t1.vq;
import com.realsil.sdk.bbpro.t1.w1;
import com.realsil.sdk.bbpro.t1.w8;
import com.realsil.sdk.bbpro.t1.w9;
import com.realsil.sdk.bbpro.t1.wa;
import com.realsil.sdk.bbpro.t1.wm;
import com.realsil.sdk.bbpro.t1.wn;
import com.realsil.sdk.bbpro.t1.wp;
import com.realsil.sdk.bbpro.t1.wq;
import com.realsil.sdk.bbpro.t1.x1;
import com.realsil.sdk.bbpro.t1.x8;
import com.realsil.sdk.bbpro.t1.xa;
import com.realsil.sdk.bbpro.t1.xk;
import com.realsil.sdk.bbpro.t1.xm;
import com.realsil.sdk.bbpro.t1.xn;
import com.realsil.sdk.bbpro.t1.xo;
import com.realsil.sdk.bbpro.t1.xp;
import com.realsil.sdk.bbpro.t1.xq;
import com.realsil.sdk.bbpro.t1.y8;
import com.realsil.sdk.bbpro.t1.y9;
import com.realsil.sdk.bbpro.t1.ya;
import com.realsil.sdk.bbpro.t1.yk;
import com.realsil.sdk.bbpro.t1.ym;
import com.realsil.sdk.bbpro.t1.yn;
import com.realsil.sdk.bbpro.t1.yo;
import com.realsil.sdk.bbpro.t1.yp;
import com.realsil.sdk.bbpro.t1.yq;
import com.realsil.sdk.bbpro.t1.z8;
import com.realsil.sdk.bbpro.t1.z9;
import com.realsil.sdk.bbpro.t1.za;
import com.realsil.sdk.bbpro.t1.zm;
import com.realsil.sdk.bbpro.t1.zo;
import com.realsil.sdk.bbpro.t1.zp;
import com.realsil.sdk.bbpro.t1.zq;
import java.time.Duration;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000ü\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0002\u001a\f\u0010\u0003\u001a\u00020\u0004*\u00020\u0005H\u0002\u001a\f\u0010\u0006\u001a\u00020\u0007*\u00020\bH\u0002\u001a\f\u0010\t\u001a\u00020\n*\u00020\u000bH\u0002\u001a\f\u0010\f\u001a\u00020\r*\u00020\u000eH\u0002\u001a\f\u0010\u000f\u001a\u00020\u0010*\u00020\u0011H\u0002\u001a\f\u0010\u0012\u001a\u00020\u0013*\u00020\u0014H\u0002\u001a\f\u0010\u0015\u001a\u00020\u0016*\u00020\u0017H\u0002\u001a\f\u0010\u0018\u001a\u00020\u0019*\u00020\u001aH\u0002\u001a\f\u0010\u001b\u001a\u00020\u001c*\u00020\u001dH\u0002\u001a\f\u0010\u001e\u001a\u00020\u001f*\u00020 H\u0002\u001a\u0010\u0010!\u001a\u00060\"j\u0002`#*\u00020$H\u0002\u001a\f\u0010%\u001a\u00020&*\u00020'H\u0002\u001a\f\u0010(\u001a\u00020)*\u00020*H\u0002\u001a\f\u0010+\u001a\u00020,*\u00020-H\u0001\u001a\f\u0010.\u001a\u00020/*\u000200H\u0002\u001a\f\u00101\u001a\u000202*\u000203H\u0001\u001a\u0010\u00104\u001a\u000605j\u0002`6*\u000207H\u0002\u001a\f\u00108\u001a\u000209*\u00020:H\u0002\u001a\f\u0010;\u001a\u00020<*\u00020=H\u0003\u001a\f\u0010>\u001a\u00020?*\u00020@H\u0002\u001a\f\u0010A\u001a\u00020B*\u00020CH\u0002\u001a\u0010\u0010D\u001a\u00060Ej\u0002`F*\u00020GH\u0002\u001a\f\u0010H\u001a\u00020I*\u00020JH\u0002\u001a\f\u0010K\u001a\u00020L*\u00020MH\u0002\u001a\f\u0010N\u001a\u00020O*\u00020PH\u0002\u001a\f\u0010Q\u001a\u00020R*\u00020SH\u0002\u001a\f\u0010T\u001a\u00020U*\u00020VH\u0002\u001a\f\u0010W\u001a\u00020X*\u00020YH\u0002\u001a\f\u0010Z\u001a\u00020[*\u00020\\H\u0002\u001a\f\u0010]\u001a\u00020^*\u00020_H\u0002\u001a\f\u0010`\u001a\u00020a*\u00020bH\u0002\u001a\f\u0010c\u001a\u00020d*\u00020eH\u0002\u001a\f\u0010f\u001a\u00020g*\u00020hH\u0003\u001a\f\u0010i\u001a\u00020j*\u00020kH\u0003\u001a\f\u0010l\u001a\u00020m*\u00020nH\u0003\u001a\f\u0010o\u001a\u00020p*\u00020qH\u0002\u001a\u0010\u0010r\u001a\u00060sj\u0002`t*\u00020uH\u0002\u001a\u000e\u0010v\u001a\u00060wj\u0002`x*\u00020y\u001a \u0010z\u001a\u000e\u0012\n\b\u0001\u0012\u00060wj\u0002`x0{*\n\u0012\u0006\b\u0001\u0012\u00020y0|H\u0000\u001a\"\u0010}\u001a\u0010\u0012\n\b\u0001\u0012\u00060wj\u0002`x\u0018\u00010{*\n\u0012\u0006\b\u0001\u0012\u00020y0|H\u0003\u001a\u0014\u0010~\u001a\n\u0018\u00010wj\u0004\u0018\u0001`x*\u00020yH\u0002\u001a\u000e\u0010\u007f\u001a\u00030\u0080\u0001*\u00030\u0081\u0001H\u0002\u001a\u000f\u0010\u0082\u0001\u001a\u00030\u0083\u0001*\u00030\u0084\u0001H\u0002\u001a\u000f\u0010\u0085\u0001\u001a\u00030\u0086\u0001*\u00030\u0087\u0001H\u0002\u001a\u000f\u0010\u0088\u0001\u001a\u00030\u0089\u0001*\u00030\u008a\u0001H\u0003\u001a\u0014\u0010\u008b\u0001\u001a\b0\u008c\u0001j\u0003`\u008d\u0001*\u00030\u008e\u0001H\u0003\u001a\u000f\u0010\u008f\u0001\u001a\u00030\u0090\u0001*\u00030\u0091\u0001H\u0002\u001a\u0014\u0010\u0092\u0001\u001a\b0\u0093\u0001j\u0003`\u0094\u0001*\u00030\u0095\u0001H\u0002\u001a\u000f\u0010\u0096\u0001\u001a\u00030\u0097\u0001*\u00030\u0098\u0001H\u0002\u001a\u0014\u0010\u0099\u0001\u001a\b0\u009a\u0001j\u0003`\u009b\u0001*\u00030\u009c\u0001H\u0002\u001a\u000f\u0010\u009d\u0001\u001a\u00030\u009e\u0001*\u00030\u009f\u0001H\u0002\u001a\u0014\u0010 \u0001\u001a\b0¡\u0001j\u0003`¢\u0001*\u00030£\u0001H\u0002\u001a\u000f\u0010¤\u0001\u001a\u00030¥\u0001*\u00030¦\u0001H\u0002\u001a\u000f\u0010§\u0001\u001a\u00030¨\u0001*\u00030©\u0001H\u0002\u001a\u000f\u0010ª\u0001\u001a\u00030«\u0001*\u00030¬\u0001H\u0002\u001a\u000f\u0010\u00ad\u0001\u001a\u00030®\u0001*\u00030¯\u0001H\u0002\u001a\u000f\u0010°\u0001\u001a\u00030±\u0001*\u00030²\u0001H\u0002\u001a\u0012\u0010³\u0001\u001a\u00020\u0002*\u00070\u0001j\u0003`´\u0001H\u0002\u001a\u0012\u0010µ\u0001\u001a\u00020\u0005*\u00070\u0004j\u0003`¶\u0001H\u0002\u001a\u0012\u0010·\u0001\u001a\u00020\b*\u00070\u0007j\u0003`¸\u0001H\u0002\u001a\u0012\u0010¹\u0001\u001a\u00020\u000b*\u00070\nj\u0003`º\u0001H\u0002\u001a\u0012\u0010»\u0001\u001a\u00020\u000e*\u00070\rj\u0003`¼\u0001H\u0002\u001a\u0012\u0010½\u0001\u001a\u00020\u0011*\u00070\u0010j\u0003`¾\u0001H\u0002\u001a\u0012\u0010¿\u0001\u001a\u00020\u0014*\u00070\u0013j\u0003`À\u0001H\u0002\u001a\u0012\u0010Á\u0001\u001a\u00020\u0017*\u00070\u0016j\u0003`Â\u0001H\u0002\u001a\u0012\u0010Ã\u0001\u001a\u00020\u001a*\u00070\u0019j\u0003`Ä\u0001H\u0002\u001a\u0012\u0010Å\u0001\u001a\u00020\u001d*\u00070\u001cj\u0003`Æ\u0001H\u0002\u001a\u0012\u0010Ç\u0001\u001a\u00020 *\u00070\u001fj\u0003`È\u0001H\u0002\u001a\u0011\u0010É\u0001\u001a\u00020$*\u00060\"j\u0002`#H\u0002\u001a\u0012\u0010Ê\u0001\u001a\u00020'*\u00070&j\u0003`Ë\u0001H\u0002\u001a\u0012\u0010Ì\u0001\u001a\u00020**\u00070)j\u0003`Í\u0001H\u0002\u001a\u0012\u0010Î\u0001\u001a\u00020-*\u00070,j\u0003`Ï\u0001H\u0001\u001a\u0012\u0010Ð\u0001\u001a\u000200*\u00070/j\u0003`Ñ\u0001H\u0000\u001a\u0012\u0010Ò\u0001\u001a\u000203*\u000702j\u0003`Ó\u0001H\u0001\u001a\u0011\u0010Ô\u0001\u001a\u000207*\u000605j\u0002`6H\u0000\u001a\u0012\u0010Õ\u0001\u001a\u00020:*\u000709j\u0003`Ö\u0001H\u0000\u001a\u0012\u0010×\u0001\u001a\u00020=*\u00070<j\u0003`Ø\u0001H\u0003\u001a\u0012\u0010Ù\u0001\u001a\u00020@*\u00070?j\u0003`Ú\u0001H\u0002\u001a\u0012\u0010Û\u0001\u001a\u00020C*\u00070Bj\u0003`Ü\u0001H\u0002\u001a\u0011\u0010Ý\u0001\u001a\u00020G*\u00060Ej\u0002`FH\u0002\u001a\u0012\u0010Þ\u0001\u001a\u00020J*\u00070Ij\u0003`ß\u0001H\u0002\u001a\u0012\u0010à\u0001\u001a\u00020M*\u00070Lj\u0003`á\u0001H\u0002\u001a\u0012\u0010â\u0001\u001a\u00020P*\u00070Oj\u0003`ã\u0001H\u0002\u001a\u0012\u0010ä\u0001\u001a\u00020S*\u00070Rj\u0003`å\u0001H\u0002\u001a\u0012\u0010æ\u0001\u001a\u00020V*\u00070Uj\u0003`ç\u0001H\u0002\u001a\u0012\u0010è\u0001\u001a\u00020Y*\u00070Xj\u0003`é\u0001H\u0002\u001a\u0012\u0010ê\u0001\u001a\u00020\\*\u00070[j\u0003`ë\u0001H\u0002\u001a\u0012\u0010ì\u0001\u001a\u00020_*\u00070^j\u0003`í\u0001H\u0002\u001a\u0012\u0010î\u0001\u001a\u00020b*\u00070aj\u0003`ï\u0001H\u0002\u001a\u0012\u0010ð\u0001\u001a\u00020e*\u00070dj\u0003`ñ\u0001H\u0002\u001a\u0012\u0010ò\u0001\u001a\u00020h*\u00070gj\u0003`ó\u0001H\u0003\u001a\u0012\u0010ô\u0001\u001a\u00020k*\u00070jj\u0003`õ\u0001H\u0001\u001a\u0012\u0010ö\u0001\u001a\u00020n*\u00070mj\u0003`÷\u0001H\u0003\u001a\u0012\u0010ø\u0001\u001a\u00020q*\u00070pj\u0003`ù\u0001H\u0002\u001a\u0011\u0010ú\u0001\u001a\u00020u*\u00060sj\u0002`tH\u0002\u001a\u000f\u0010û\u0001\u001a\u00020y*\u00060wj\u0002`x\u001a\u0013\u0010ü\u0001\u001a\u0004\u0018\u00010y*\u00060wj\u0002`xH\u0003\u001a\u0014\u0010ý\u0001\u001a\u00030\u0081\u0001*\b0\u0080\u0001j\u0003`þ\u0001H\u0002\u001a\u0014\u0010ÿ\u0001\u001a\u00030\u0084\u0001*\b0\u0083\u0001j\u0003`\u0080\u0002H\u0002\u001a\u0014\u0010\u0081\u0002\u001a\u00030\u0087\u0001*\b0\u0086\u0001j\u0003`\u0082\u0002H\u0002\u001a\u0014\u0010\u0083\u0002\u001a\u00030\u008e\u0001*\b0\u008c\u0001j\u0003`\u008d\u0001H\u0003\u001a\u0014\u0010\u0084\u0002\u001a\u00030\u008a\u0001*\b0\u0089\u0001j\u0003`\u0085\u0002H\u0003\u001a\u0014\u0010\u0086\u0002\u001a\u00030\u0091\u0001*\b0\u0090\u0001j\u0003`\u0087\u0002H\u0002\u001a\u0014\u0010\u0088\u0002\u001a\u00030\u0095\u0001*\b0\u0093\u0001j\u0003`\u0094\u0001H\u0002\u001a\u0014\u0010\u0089\u0002\u001a\u00030\u0098\u0001*\b0\u0097\u0001j\u0003`\u008a\u0002H\u0002\u001a\u0014\u0010\u008b\u0002\u001a\u00030\u009c\u0001*\b0\u009a\u0001j\u0003`\u009b\u0001H\u0002\u001a\u0014\u0010\u008c\u0002\u001a\u00030\u009f\u0001*\b0\u009e\u0001j\u0003`\u008d\u0002H\u0002\u001a\u0014\u0010\u008e\u0002\u001a\u00030£\u0001*\b0¡\u0001j\u0003`¢\u0001H\u0002\u001a\u0014\u0010\u008f\u0002\u001a\u00030¦\u0001*\b0¥\u0001j\u0003`\u0090\u0002H\u0002\u001a\u0014\u0010\u0091\u0002\u001a\u00030©\u0001*\b0¨\u0001j\u0003`\u0092\u0002H\u0002\u001a\u0014\u0010\u0093\u0002\u001a\u00030¬\u0001*\b0«\u0001j\u0003`\u0094\u0002H\u0002\u001a\u0014\u0010\u0095\u0002\u001a\u00030¯\u0001*\b0®\u0001j\u0003`\u0096\u0002H\u0002\u001a\u0014\u0010\u0097\u0002\u001a\u00030²\u0001*\b0±\u0001j\u0003`\u0098\u0002H\u0002¨\u0006\u0099\u0002"}, d2 = {"toPlatformActiveCaloriesBurnedRecord", "Landroid/health/connect/datatypes/ActiveCaloriesBurnedRecord;", "Landroidx/health/connect/client/records/ActiveCaloriesBurnedRecord;", "toPlatformBasalBodyTemperatureRecord", "Landroid/health/connect/datatypes/BasalBodyTemperatureRecord;", "Landroidx/health/connect/client/records/BasalBodyTemperatureRecord;", "toPlatformBasalMetabolicRateRecord", "Landroid/health/connect/datatypes/BasalMetabolicRateRecord;", "Landroidx/health/connect/client/records/BasalMetabolicRateRecord;", "toPlatformBloodGlucoseRecord", "Landroid/health/connect/datatypes/BloodGlucoseRecord;", "Landroidx/health/connect/client/records/BloodGlucoseRecord;", "toPlatformBloodPressureRecord", "Landroid/health/connect/datatypes/BloodPressureRecord;", "Landroidx/health/connect/client/records/BloodPressureRecord;", "toPlatformBodyFatRecord", "Landroid/health/connect/datatypes/BodyFatRecord;", "Landroidx/health/connect/client/records/BodyFatRecord;", "toPlatformBodyTemperatureRecord", "Landroid/health/connect/datatypes/BodyTemperatureRecord;", "Landroidx/health/connect/client/records/BodyTemperatureRecord;", "toPlatformBodyWaterMassRecord", "Landroid/health/connect/datatypes/BodyWaterMassRecord;", "Landroidx/health/connect/client/records/BodyWaterMassRecord;", "toPlatformBoneMassRecord", "Landroid/health/connect/datatypes/BoneMassRecord;", "Landroidx/health/connect/client/records/BoneMassRecord;", "toPlatformCervicalMucusRecord", "Landroid/health/connect/datatypes/CervicalMucusRecord;", "Landroidx/health/connect/client/records/CervicalMucusRecord;", "toPlatformCyclingPedalingCadenceRecord", "Landroid/health/connect/datatypes/CyclingPedalingCadenceRecord;", "Landroidx/health/connect/client/records/CyclingPedalingCadenceRecord;", "toPlatformCyclingPedalingCadenceSample", "Landroid/health/connect/datatypes/CyclingPedalingCadenceRecord$CyclingPedalingCadenceRecordSample;", "Landroidx/health/connect/client/impl/platform/records/PlatformCyclingPedalingCadenceSample;", "Landroidx/health/connect/client/records/CyclingPedalingCadenceRecord$Sample;", "toPlatformDistanceRecord", "Landroid/health/connect/datatypes/DistanceRecord;", "Landroidx/health/connect/client/records/DistanceRecord;", "toPlatformElevationGainedRecord", "Landroid/health/connect/datatypes/ElevationGainedRecord;", "Landroidx/health/connect/client/records/ElevationGainedRecord;", "toPlatformExerciseCompletionGoal", "Landroid/health/connect/datatypes/ExerciseCompletionGoal;", "Landroidx/health/connect/client/records/ExerciseCompletionGoal;", "toPlatformExerciseLap", "Landroid/health/connect/datatypes/ExerciseLap;", "Landroidx/health/connect/client/records/ExerciseLap;", "toPlatformExercisePerformanceTarget", "Landroid/health/connect/datatypes/ExercisePerformanceGoal;", "Landroidx/health/connect/client/records/ExercisePerformanceTarget;", "toPlatformExerciseRoute", "Landroid/health/connect/datatypes/ExerciseRoute;", "Landroidx/health/connect/client/impl/platform/records/PlatformExerciseRoute;", "Landroidx/health/connect/client/records/ExerciseRoute;", "toPlatformExerciseSegment", "Landroid/health/connect/datatypes/ExerciseSegment;", "Landroidx/health/connect/client/records/ExerciseSegment;", "toPlatformExerciseSessionRecord", "Landroid/health/connect/datatypes/ExerciseSessionRecord;", "Landroidx/health/connect/client/records/ExerciseSessionRecord;", "toPlatformFloorsClimbedRecord", "Landroid/health/connect/datatypes/FloorsClimbedRecord;", "Landroidx/health/connect/client/records/FloorsClimbedRecord;", "toPlatformHeartRateRecord", "Landroid/health/connect/datatypes/HeartRateRecord;", "Landroidx/health/connect/client/records/HeartRateRecord;", "toPlatformHeartRateSample", "Landroid/health/connect/datatypes/HeartRateRecord$HeartRateSample;", "Landroidx/health/connect/client/impl/platform/records/PlatformHeartRateSample;", "Landroidx/health/connect/client/records/HeartRateRecord$Sample;", "toPlatformHeartRateVariabilityRmssdRecord", "Landroid/health/connect/datatypes/HeartRateVariabilityRmssdRecord;", "Landroidx/health/connect/client/records/HeartRateVariabilityRmssdRecord;", "toPlatformHeightRecord", "Landroid/health/connect/datatypes/HeightRecord;", "Landroidx/health/connect/client/records/HeightRecord;", "toPlatformHydrationRecord", "Landroid/health/connect/datatypes/HydrationRecord;", "Landroidx/health/connect/client/records/HydrationRecord;", "toPlatformIntermenstrualBleedingRecord", "Landroid/health/connect/datatypes/IntermenstrualBleedingRecord;", "Landroidx/health/connect/client/records/IntermenstrualBleedingRecord;", "toPlatformLeanBodyMassRecord", "Landroid/health/connect/datatypes/LeanBodyMassRecord;", "Landroidx/health/connect/client/records/LeanBodyMassRecord;", "toPlatformMenstruationFlowRecord", "Landroid/health/connect/datatypes/MenstruationFlowRecord;", "Landroidx/health/connect/client/records/MenstruationFlowRecord;", "toPlatformMenstruationPeriodRecord", "Landroid/health/connect/datatypes/MenstruationPeriodRecord;", "Landroidx/health/connect/client/records/MenstruationPeriodRecord;", "toPlatformNutritionRecord", "Landroid/health/connect/datatypes/NutritionRecord;", "Landroidx/health/connect/client/records/NutritionRecord;", "toPlatformOvulationTestRecord", "Landroid/health/connect/datatypes/OvulationTestRecord;", "Landroidx/health/connect/client/records/OvulationTestRecord;", "toPlatformOxygenSaturationRecord", "Landroid/health/connect/datatypes/OxygenSaturationRecord;", "Landroidx/health/connect/client/records/OxygenSaturationRecord;", "toPlatformPlannedExerciseBlock", "Landroid/health/connect/datatypes/PlannedExerciseBlock;", "Landroidx/health/connect/client/records/PlannedExerciseBlock;", "toPlatformPlannedExerciseSessionRecord", "Landroid/health/connect/datatypes/PlannedExerciseSessionRecord;", "Landroidx/health/connect/client/records/PlannedExerciseSessionRecord;", "toPlatformPlannedExerciseStep", "Landroid/health/connect/datatypes/PlannedExerciseStep;", "Landroidx/health/connect/client/records/PlannedExerciseStep;", "toPlatformPowerRecord", "Landroid/health/connect/datatypes/PowerRecord;", "Landroidx/health/connect/client/records/PowerRecord;", "toPlatformPowerRecordSample", "Landroid/health/connect/datatypes/PowerRecord$PowerRecordSample;", "Landroidx/health/connect/client/impl/platform/records/PlatformPowerRecordSample;", "Landroidx/health/connect/client/records/PowerRecord$Sample;", "toPlatformRecord", "Landroid/health/connect/datatypes/Record;", "Landroidx/health/connect/client/impl/platform/records/PlatformRecord;", "Landroidx/health/connect/client/records/Record;", "toPlatformRecordClass", "Ljava/lang/Class;", "Lkotlin/reflect/KClass;", "toPlatformRecordClassExt13", "toPlatformRecordExt13", "toPlatformRespiratoryRateRecord", "Landroid/health/connect/datatypes/RespiratoryRateRecord;", "Landroidx/health/connect/client/records/RespiratoryRateRecord;", "toPlatformRestingHeartRateRecord", "Landroid/health/connect/datatypes/RestingHeartRateRecord;", "Landroidx/health/connect/client/records/RestingHeartRateRecord;", "toPlatformSexualActivityRecord", "Landroid/health/connect/datatypes/SexualActivityRecord;", "Landroidx/health/connect/client/records/SexualActivityRecord;", "toPlatformSkinTemperatureRecord", "Landroid/health/connect/datatypes/SkinTemperatureRecord;", "Landroidx/health/connect/client/records/SkinTemperatureRecord;", "toPlatformSkinTemperatureRecordDelta", "Landroid/health/connect/datatypes/SkinTemperatureRecord$Delta;", "Landroidx/health/connect/client/impl/platform/records/PlatformSkinTemperatureDelta;", "Landroidx/health/connect/client/records/SkinTemperatureRecord$Delta;", "toPlatformSleepSessionRecord", "Landroid/health/connect/datatypes/SleepSessionRecord;", "Landroidx/health/connect/client/records/SleepSessionRecord;", "toPlatformSleepSessionStage", "Landroid/health/connect/datatypes/SleepSessionRecord$Stage;", "Landroidx/health/connect/client/impl/platform/records/PlatformSleepSessionStage;", "Landroidx/health/connect/client/records/SleepSessionRecord$Stage;", "toPlatformSpeedRecord", "Landroid/health/connect/datatypes/SpeedRecord;", "Landroidx/health/connect/client/records/SpeedRecord;", "toPlatformSpeedRecordSample", "Landroid/health/connect/datatypes/SpeedRecord$SpeedRecordSample;", "Landroidx/health/connect/client/impl/platform/records/PlatformSpeedSample;", "Landroidx/health/connect/client/records/SpeedRecord$Sample;", "toPlatformStepsCadenceRecord", "Landroid/health/connect/datatypes/StepsCadenceRecord;", "Landroidx/health/connect/client/records/StepsCadenceRecord;", "toPlatformStepsCadenceSample", "Landroid/health/connect/datatypes/StepsCadenceRecord$StepsCadenceRecordSample;", "Landroidx/health/connect/client/impl/platform/records/PlatformStepsCadenceSample;", "Landroidx/health/connect/client/records/StepsCadenceRecord$Sample;", "toPlatformStepsRecord", "Landroid/health/connect/datatypes/StepsRecord;", "Landroidx/health/connect/client/records/StepsRecord;", "toPlatformTotalCaloriesBurnedRecord", "Landroid/health/connect/datatypes/TotalCaloriesBurnedRecord;", "Landroidx/health/connect/client/records/TotalCaloriesBurnedRecord;", "toPlatformVo2MaxRecord", "Landroid/health/connect/datatypes/Vo2MaxRecord;", "Landroidx/health/connect/client/records/Vo2MaxRecord;", "toPlatformWeightRecord", "Landroid/health/connect/datatypes/WeightRecord;", "Landroidx/health/connect/client/records/WeightRecord;", "toPlatformWheelchairPushesRecord", "Landroid/health/connect/datatypes/WheelchairPushesRecord;", "Landroidx/health/connect/client/records/WheelchairPushesRecord;", "toSdkActiveCaloriesBurnedRecord", "Landroidx/health/connect/client/impl/platform/records/PlatformActiveCaloriesBurnedRecord;", "toSdkBasalBodyTemperatureRecord", "Landroidx/health/connect/client/impl/platform/records/PlatformBasalBodyTemperatureRecord;", "toSdkBasalMetabolicRateRecord", "Landroidx/health/connect/client/impl/platform/records/PlatformBasalMetabolicRateRecord;", "toSdkBloodGlucoseRecord", "Landroidx/health/connect/client/impl/platform/records/PlatformBloodGlucoseRecord;", "toSdkBloodPressureRecord", "Landroidx/health/connect/client/impl/platform/records/PlatformBloodPressureRecord;", "toSdkBodyFatRecord", "Landroidx/health/connect/client/impl/platform/records/PlatformBodyFatRecord;", "toSdkBodyTemperatureRecord", "Landroidx/health/connect/client/impl/platform/records/PlatformBodyTemperatureRecord;", "toSdkBodyWaterMassRecord", "Landroidx/health/connect/client/impl/platform/records/PlatformBodyWaterMassRecord;", "toSdkBoneMassRecord", "Landroidx/health/connect/client/impl/platform/records/PlatformBoneMassRecord;", "toSdkCervicalMucusRecord", "Landroidx/health/connect/client/impl/platform/records/PlatformCervicalMucusRecord;", "toSdkCyclingPedalingCadenceRecord", "Landroidx/health/connect/client/impl/platform/records/PlatformCyclingPedalingCadenceRecord;", "toSdkCyclingPedalingCadenceSample", "toSdkDistanceRecord", "Landroidx/health/connect/client/impl/platform/records/PlatformDistanceRecord;", "toSdkElevationGainedRecord", "Landroidx/health/connect/client/impl/platform/records/PlatformElevationGainedRecord;", "toSdkExerciseCompletionGoal", "Landroidx/health/connect/client/impl/platform/records/PlatformExerciseCompletionGoal;", "toSdkExerciseLap", "Landroidx/health/connect/client/impl/platform/records/PlatformExerciseLap;", "toSdkExercisePerformanceTarget", "Landroidx/health/connect/client/impl/platform/records/PlatformExercisePerformanceTarget;", "toSdkExerciseRoute", "toSdkExerciseSegment", "Landroidx/health/connect/client/impl/platform/records/PlatformExerciseSegment;", "toSdkExerciseSessionRecord", "Landroidx/health/connect/client/impl/platform/records/PlatformExerciseSessionRecord;", "toSdkFloorsClimbedRecord", "Landroidx/health/connect/client/impl/platform/records/PlatformFloorsClimbedRecord;", "toSdkHeartRateRecord", "Landroidx/health/connect/client/impl/platform/records/PlatformHeartRateRecord;", "toSdkHeartRateSample", "toSdkHeartRateVariabilityRmssdRecord", "Landroidx/health/connect/client/impl/platform/records/PlatformHeartRateVariabilityRmssdRecord;", "toSdkHeightRecord", "Landroidx/health/connect/client/impl/platform/records/PlatformHeightRecord;", "toSdkHydrationRecord", "Landroidx/health/connect/client/impl/platform/records/PlatformHydrationRecord;", "toSdkIntermenstrualBleedingRecord", "Landroidx/health/connect/client/impl/platform/records/PlatformIntermenstrualBleedingRecord;", "toSdkLeanBodyMassRecord", "Landroidx/health/connect/client/impl/platform/records/PlatformLeanBodyMassRecord;", "toSdkMenstruationFlowRecord", "Landroidx/health/connect/client/impl/platform/records/PlatformMenstruationFlowRecord;", "toSdkMenstruationPeriodRecord", "Landroidx/health/connect/client/impl/platform/records/PlatformMenstruationPeriodRecord;", "toSdkNutritionRecord", "Landroidx/health/connect/client/impl/platform/records/PlatformNutritionRecord;", "toSdkOvulationTestRecord", "Landroidx/health/connect/client/impl/platform/records/PlatformOvulationTestRecord;", "toSdkOxygenSaturationRecord", "Landroidx/health/connect/client/impl/platform/records/PlatformOxygenSaturationRecord;", "toSdkPlannedExerciseBlock", "Landroidx/health/connect/client/impl/platform/records/PlatformPlannedExerciseBlock;", "toSdkPlannedExerciseSessionRecord", "Landroidx/health/connect/client/impl/platform/records/PlatformPlannedExerciseSessionRecord;", "toSdkPlannedExerciseStep", "Landroidx/health/connect/client/impl/platform/records/PlatformPlannedExerciseStep;", "toSdkPowerRecord", "Landroidx/health/connect/client/impl/platform/records/PlatformPowerRecord;", "toSdkPowerRecordSample", "toSdkRecord", "toSdkRecordExt13", "toSdkRespiratoryRateRecord", "Landroidx/health/connect/client/impl/platform/records/PlatformRespiratoryRateRecord;", "toSdkRestingHeartRateRecord", "Landroidx/health/connect/client/impl/platform/records/PlatformRestingHeartRateRecord;", "toSdkSexualActivityRecord", "Landroidx/health/connect/client/impl/platform/records/PlatformSexualActivityRecord;", "toSdkSkinTemperatureDelta", "toSdkSkinTemperatureRecord", "Landroidx/health/connect/client/impl/platform/records/PlatformSkinTemperatureRecord;", "toSdkSleepSessionRecord", "Landroidx/health/connect/client/impl/platform/records/PlatformSleepSessionRecord;", "toSdkSleepSessionStage", "toSdkSpeedRecord", "Landroidx/health/connect/client/impl/platform/records/PlatformSpeedRecord;", "toSdkSpeedSample", "toSdkStepsCadenceRecord", "Landroidx/health/connect/client/impl/platform/records/PlatformStepsCadenceRecord;", "toSdkStepsCadenceSample", "toSdkStepsRecord", "Landroidx/health/connect/client/impl/platform/records/PlatformStepsRecord;", "toSdkTotalCaloriesBurnedRecord", "Landroidx/health/connect/client/impl/platform/records/PlatformTotalCaloriesBurnedRecord;", "toSdkVo2MaxRecord", "Landroidx/health/connect/client/impl/platform/records/PlatformVo2MaxRecord;", "toSdkWeightRecord", "Landroidx/health/connect/client/impl/platform/records/PlatformWeightRecord;", "toWheelchairPushesRecord", "Landroidx/health/connect/client/impl/platform/records/PlatformWheelchairPushesRecord;", "connect-client_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@RequiresApi(api = 34)
@RestrictTo({RestrictTo.Scope.LIBRARY})
@SourceDebugExtension({"SMAP\nRecordConverters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecordConverters.kt\nandroidx/health/connect/client/impl/platform/records/RecordConvertersKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1315:1\n1549#2:1316\n1620#2,3:1317\n1045#2:1320\n1549#2:1321\n1620#2,3:1322\n1045#2:1325\n1549#2:1326\n1620#2,3:1327\n1045#2:1330\n1549#2:1332\n1620#2,3:1333\n1045#2:1336\n1549#2:1337\n1620#2,3:1338\n1045#2:1341\n1549#2:1342\n1620#2,3:1343\n1045#2:1346\n1549#2:1347\n1620#2,3:1348\n1549#2:1351\n1620#2,3:1352\n1045#2:1355\n1549#2:1356\n1620#2,3:1357\n1045#2:1360\n1549#2:1361\n1620#2,3:1362\n1549#2:1365\n1620#2,3:1366\n1549#2:1369\n1620#2,3:1370\n1549#2:1373\n1620#2,3:1374\n1549#2:1377\n1620#2,3:1378\n1549#2:1381\n1620#2,3:1382\n1549#2:1385\n1620#2,3:1386\n1549#2:1389\n1620#2,3:1390\n1549#2:1393\n1620#2,3:1394\n1549#2:1397\n1620#2,3:1398\n1549#2:1401\n1620#2,3:1402\n1549#2:1405\n1620#2,3:1406\n1549#2:1409\n1620#2,3:1410\n1549#2:1413\n1620#2,3:1414\n1549#2:1417\n1620#2,3:1418\n1549#2:1421\n1620#2,3:1422\n1549#2:1425\n1620#2,3:1426\n1#3:1331\n*S KotlinDebug\n*F\n+ 1 RecordConverters.kt\nandroidx/health/connect/client/impl/platform/records/RecordConvertersKt\n*L\n307#1:1316\n307#1:1317,3\n307#1:1320\n341#1:1321\n341#1:1322,3\n341#1:1325\n342#1:1326\n342#1:1327,3\n342#1:1330\n372#1:1332\n372#1:1333,3\n372#1:1336\n509#1:1337\n509#1:1338,3\n509#1:1341\n546#1:1342\n546#1:1343,3\n546#1:1346\n559#1:1347\n559#1:1348,3\n569#1:1351\n569#1:1352,3\n569#1:1355\n579#1:1356\n579#1:1357,3\n579#1:1360\n730#1:1361\n730#1:1362,3\n780#1:1365\n780#1:1366,3\n781#1:1369\n781#1:1370,3\n796#1:1373\n796#1:1374,3\n831#1:1377\n831#1:1378,3\n989#1:1381\n989#1:1382,3\n1001#1:1385\n1001#1:1386,3\n1014#1:1389\n1014#1:1390,3\n1066#1:1393\n1066#1:1394,3\n1077#1:1397\n1077#1:1398,3\n1087#1:1401\n1087#1:1402,3\n1134#1:1405\n1134#1:1406,3\n1175#1:1409\n1175#1:1410,3\n1191#1:1413\n1191#1:1414,3\n1203#1:1417\n1203#1:1418,3\n1227#1:1421\n1227#1:1422,3\n1298#1:1425\n1298#1:1426,3\n*E\n"})
public final class RecordConvertersKt {
    private static final ActiveCaloriesBurnedRecord toPlatformActiveCaloriesBurnedRecord(androidx.health.connect.client.records.ActiveCaloriesBurnedRecord activeCaloriesBurnedRecord) {
        to.a();
        ActiveCaloriesBurnedRecord.Builder builderA = so.a(MetadataConvertersKt.toPlatformMetadata(activeCaloriesBurnedRecord.getMetadata()), activeCaloriesBurnedRecord.getStartTime(), activeCaloriesBurnedRecord.getEndTime(), UnitConvertersKt.toPlatformEnergy(activeCaloriesBurnedRecord.getEnergy()));
        ZoneOffset startZoneOffset = activeCaloriesBurnedRecord.getStartZoneOffset();
        if (startZoneOffset != null) {
            builderA.setStartZoneOffset(startZoneOffset);
        }
        ZoneOffset endZoneOffset = activeCaloriesBurnedRecord.getEndZoneOffset();
        if (endZoneOffset != null) {
            builderA.setEndZoneOffset(endZoneOffset);
        }
        ActiveCaloriesBurnedRecord activeCaloriesBurnedRecordBuild = builderA.build();
        Intrinsics.checkNotNullExpressionValue(activeCaloriesBurnedRecordBuild, "PlatformActiveCaloriesBu…       }\n        .build()");
        return activeCaloriesBurnedRecordBuild;
    }

    private static final BasalBodyTemperatureRecord toPlatformBasalBodyTemperatureRecord(androidx.health.connect.client.records.BasalBodyTemperatureRecord basalBodyTemperatureRecord) {
        vp.a();
        BasalBodyTemperatureRecord.Builder builderA = up.a(MetadataConvertersKt.toPlatformMetadata(basalBodyTemperatureRecord.getMetadata()), basalBodyTemperatureRecord.getTime(), IntDefMappingsKt.toPlatformBodyTemperatureMeasurementLocation(basalBodyTemperatureRecord.getMeasurementLocation()), UnitConvertersKt.toPlatformTemperature(basalBodyTemperatureRecord.getTemperature()));
        ZoneOffset zoneOffset = basalBodyTemperatureRecord.getZoneOffset();
        if (zoneOffset != null) {
            builderA.setZoneOffset(zoneOffset);
        }
        BasalBodyTemperatureRecord basalBodyTemperatureRecordBuild = builderA.build();
        Intrinsics.checkNotNullExpressionValue(basalBodyTemperatureRecordBuild, "PlatformBasalBodyTempera…(it) } }\n        .build()");
        return basalBodyTemperatureRecordBuild;
    }

    private static final BasalMetabolicRateRecord toPlatformBasalMetabolicRateRecord(androidx.health.connect.client.records.BasalMetabolicRateRecord basalMetabolicRateRecord) {
        wn.a();
        BasalMetabolicRateRecord.Builder builderA = vn.a(MetadataConvertersKt.toPlatformMetadata(basalMetabolicRateRecord.getMetadata()), basalMetabolicRateRecord.getTime(), UnitConvertersKt.toPlatformPower(basalMetabolicRateRecord.getBasalMetabolicRate()));
        ZoneOffset zoneOffset = basalMetabolicRateRecord.getZoneOffset();
        if (zoneOffset != null) {
            builderA.setZoneOffset(zoneOffset);
        }
        BasalMetabolicRateRecord basalMetabolicRateRecordBuild = builderA.build();
        Intrinsics.checkNotNullExpressionValue(basalMetabolicRateRecordBuild, "PlatformBasalMetabolicRa…(it) } }\n        .build()");
        return basalMetabolicRateRecordBuild;
    }

    private static final BloodGlucoseRecord toPlatformBloodGlucoseRecord(androidx.health.connect.client.records.BloodGlucoseRecord bloodGlucoseRecord) {
        xp.a();
        BloodGlucoseRecord.Builder builderA = wp.a(MetadataConvertersKt.toPlatformMetadata(bloodGlucoseRecord.getMetadata()), bloodGlucoseRecord.getTime(), IntDefMappingsKt.toPlatformBloodGlucoseSpecimenSource(bloodGlucoseRecord.getSpecimenSource()), UnitConvertersKt.toPlatformBloodGlucose(bloodGlucoseRecord.getLevel()), IntDefMappingsKt.toPlatformBloodGlucoseRelationToMeal(bloodGlucoseRecord.getRelationToMeal()), IntDefMappingsKt.toPlatformMealType(bloodGlucoseRecord.getMealType()));
        ZoneOffset zoneOffset = bloodGlucoseRecord.getZoneOffset();
        if (zoneOffset != null) {
            builderA.setZoneOffset(zoneOffset);
        }
        BloodGlucoseRecord bloodGlucoseRecordBuild = builderA.build();
        Intrinsics.checkNotNullExpressionValue(bloodGlucoseRecordBuild, "PlatformBloodGlucoseReco…(it) } }\n        .build()");
        return bloodGlucoseRecordBuild;
    }

    private static final BloodPressureRecord toPlatformBloodPressureRecord(androidx.health.connect.client.records.BloodPressureRecord bloodPressureRecord) {
        ap.a();
        BloodPressureRecord.Builder builderA = zo.a(MetadataConvertersKt.toPlatformMetadata(bloodPressureRecord.getMetadata()), bloodPressureRecord.getTime(), IntDefMappingsKt.toPlatformBloodPressureMeasurementLocation(bloodPressureRecord.getMeasurementLocation()), UnitConvertersKt.toPlatformPressure(bloodPressureRecord.getSystolic()), UnitConvertersKt.toPlatformPressure(bloodPressureRecord.getDiastolic()), IntDefMappingsKt.toPlatformBloodPressureBodyPosition(bloodPressureRecord.getBodyPosition()));
        ZoneOffset zoneOffset = bloodPressureRecord.getZoneOffset();
        if (zoneOffset != null) {
            builderA.setZoneOffset(zoneOffset);
        }
        BloodPressureRecord bloodPressureRecordBuild = builderA.build();
        Intrinsics.checkNotNullExpressionValue(bloodPressureRecordBuild, "PlatformBloodPressureRec…(it) } }\n        .build()");
        return bloodPressureRecordBuild;
    }

    private static final BodyFatRecord toPlatformBodyFatRecord(androidx.health.connect.client.records.BodyFatRecord bodyFatRecord) {
        po.a();
        BodyFatRecord.Builder builderA = oo.a(MetadataConvertersKt.toPlatformMetadata(bodyFatRecord.getMetadata()), bodyFatRecord.getTime(), UnitConvertersKt.toPlatformPercentage(bodyFatRecord.getPercentage()));
        ZoneOffset zoneOffset = bodyFatRecord.getZoneOffset();
        if (zoneOffset != null) {
            builderA.setZoneOffset(zoneOffset);
        }
        BodyFatRecord bodyFatRecordBuild = builderA.build();
        Intrinsics.checkNotNullExpressionValue(bodyFatRecordBuild, "PlatformBodyFatRecordBui…(it) } }\n        .build()");
        return bodyFatRecordBuild;
    }

    private static final BodyTemperatureRecord toPlatformBodyTemperatureRecord(androidx.health.connect.client.records.BodyTemperatureRecord bodyTemperatureRecord) {
        rm.a();
        BodyTemperatureRecord.Builder builderA = qm.a(MetadataConvertersKt.toPlatformMetadata(bodyTemperatureRecord.getMetadata()), bodyTemperatureRecord.getTime(), IntDefMappingsKt.toPlatformBodyTemperatureMeasurementLocation(bodyTemperatureRecord.getMeasurementLocation()), UnitConvertersKt.toPlatformTemperature(bodyTemperatureRecord.getTemperature()));
        ZoneOffset zoneOffset = bodyTemperatureRecord.getZoneOffset();
        if (zoneOffset != null) {
            builderA.setZoneOffset(zoneOffset);
        }
        BodyTemperatureRecord bodyTemperatureRecordBuild = builderA.build();
        Intrinsics.checkNotNullExpressionValue(bodyTemperatureRecordBuild, "PlatformBodyTemperatureR…(it) } }\n        .build()");
        return bodyTemperatureRecordBuild;
    }

    private static final BodyWaterMassRecord toPlatformBodyWaterMassRecord(androidx.health.connect.client.records.BodyWaterMassRecord bodyWaterMassRecord) {
        lm.a();
        BodyWaterMassRecord.Builder builderA = km.a(MetadataConvertersKt.toPlatformMetadata(bodyWaterMassRecord.getMetadata()), bodyWaterMassRecord.getTime(), UnitConvertersKt.toPlatformMass(bodyWaterMassRecord.getMass()));
        ZoneOffset zoneOffset = bodyWaterMassRecord.getZoneOffset();
        if (zoneOffset != null) {
            builderA.setZoneOffset(zoneOffset);
        }
        BodyWaterMassRecord bodyWaterMassRecordBuild = builderA.build();
        Intrinsics.checkNotNullExpressionValue(bodyWaterMassRecordBuild, "PlatformBodyWaterMassRec…(it) } }\n        .build()");
        return bodyWaterMassRecordBuild;
    }

    private static final BoneMassRecord toPlatformBoneMassRecord(androidx.health.connect.client.records.BoneMassRecord boneMassRecord) {
        iq.a();
        BoneMassRecord.Builder builderA = hq.a(MetadataConvertersKt.toPlatformMetadata(boneMassRecord.getMetadata()), boneMassRecord.getTime(), UnitConvertersKt.toPlatformMass(boneMassRecord.getMass()));
        ZoneOffset zoneOffset = boneMassRecord.getZoneOffset();
        if (zoneOffset != null) {
            builderA.setZoneOffset(zoneOffset);
        }
        BoneMassRecord boneMassRecordBuild = builderA.build();
        Intrinsics.checkNotNullExpressionValue(boneMassRecordBuild, "PlatformBoneMassRecordBu…(it) } }\n        .build()");
        return boneMassRecordBuild;
    }

    private static final CervicalMucusRecord toPlatformCervicalMucusRecord(androidx.health.connect.client.records.CervicalMucusRecord cervicalMucusRecord) {
        yo.a();
        CervicalMucusRecord.Builder builderA = xo.a(MetadataConvertersKt.toPlatformMetadata(cervicalMucusRecord.getMetadata()), cervicalMucusRecord.getTime(), IntDefMappingsKt.toPlatformCervicalMucusSensation(cervicalMucusRecord.getSensation()), IntDefMappingsKt.toPlatformCervicalMucusAppearance(cervicalMucusRecord.getAppearance()));
        ZoneOffset zoneOffset = cervicalMucusRecord.getZoneOffset();
        if (zoneOffset != null) {
            builderA.setZoneOffset(zoneOffset);
        }
        CervicalMucusRecord cervicalMucusRecordBuild = builderA.build();
        Intrinsics.checkNotNullExpressionValue(cervicalMucusRecordBuild, "PlatformCervicalMucusRec…(it) } }\n        .build()");
        return cervicalMucusRecordBuild;
    }

    private static final CyclingPedalingCadenceRecord toPlatformCyclingPedalingCadenceRecord(androidx.health.connect.client.records.CyclingPedalingCadenceRecord cyclingPedalingCadenceRecord) {
        android.health.connect.datatypes.Metadata platformMetadata = MetadataConvertersKt.toPlatformMetadata(cyclingPedalingCadenceRecord.getMetadata());
        Instant startTime = cyclingPedalingCadenceRecord.getStartTime();
        Instant endTime = cyclingPedalingCadenceRecord.getEndTime();
        List<CyclingPedalingCadenceRecord.Sample> samples = cyclingPedalingCadenceRecord.getSamples();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(samples, 10));
        Iterator<T> it = samples.iterator();
        while (it.hasNext()) {
            arrayList.add(toPlatformCyclingPedalingCadenceSample((CyclingPedalingCadenceRecord.Sample) it.next()));
        }
        CyclingPedalingCadenceRecord.Builder builderA = wq.a(platformMetadata, startTime, endTime, arrayList);
        ZoneOffset startZoneOffset = cyclingPedalingCadenceRecord.getStartZoneOffset();
        if (startZoneOffset != null) {
            builderA.setStartZoneOffset(startZoneOffset);
        }
        ZoneOffset endZoneOffset = cyclingPedalingCadenceRecord.getEndZoneOffset();
        if (endZoneOffset != null) {
            builderA.setEndZoneOffset(endZoneOffset);
        }
        android.health.connect.datatypes.CyclingPedalingCadenceRecord cyclingPedalingCadenceRecordBuild = builderA.build();
        Intrinsics.checkNotNullExpressionValue(cyclingPedalingCadenceRecordBuild, "PlatformCyclingPedalingC…       }\n        .build()");
        return cyclingPedalingCadenceRecordBuild;
    }

    private static final CyclingPedalingCadenceRecord.CyclingPedalingCadenceRecordSample toPlatformCyclingPedalingCadenceSample(CyclingPedalingCadenceRecord.Sample sample) {
        wm.a();
        return vm.a(sample.getRevolutionsPerMinute(), sample.getTime());
    }

    private static final DistanceRecord toPlatformDistanceRecord(androidx.health.connect.client.records.DistanceRecord distanceRecord) {
        jp.a();
        DistanceRecord.Builder builderA = ip.a(MetadataConvertersKt.toPlatformMetadata(distanceRecord.getMetadata()), distanceRecord.getStartTime(), distanceRecord.getEndTime(), UnitConvertersKt.toPlatformLength(distanceRecord.getDistance()));
        ZoneOffset startZoneOffset = distanceRecord.getStartZoneOffset();
        if (startZoneOffset != null) {
            builderA.setStartZoneOffset(startZoneOffset);
        }
        ZoneOffset endZoneOffset = distanceRecord.getEndZoneOffset();
        if (endZoneOffset != null) {
            builderA.setEndZoneOffset(endZoneOffset);
        }
        DistanceRecord distanceRecordBuild = builderA.build();
        Intrinsics.checkNotNullExpressionValue(distanceRecordBuild, "PlatformDistanceRecordBu…       }\n        .build()");
        return distanceRecordBuild;
    }

    private static final ElevationGainedRecord toPlatformElevationGainedRecord(androidx.health.connect.client.records.ElevationGainedRecord elevationGainedRecord) {
        gq.a();
        ElevationGainedRecord.Builder builderA = fq.a(MetadataConvertersKt.toPlatformMetadata(elevationGainedRecord.getMetadata()), elevationGainedRecord.getStartTime(), elevationGainedRecord.getEndTime(), UnitConvertersKt.toPlatformLength(elevationGainedRecord.getElevation()));
        ZoneOffset startZoneOffset = elevationGainedRecord.getStartZoneOffset();
        if (startZoneOffset != null) {
            builderA.setStartZoneOffset(startZoneOffset);
        }
        ZoneOffset endZoneOffset = elevationGainedRecord.getEndZoneOffset();
        if (endZoneOffset != null) {
            builderA.setEndZoneOffset(endZoneOffset);
        }
        ElevationGainedRecord elevationGainedRecordBuild = builderA.build();
        Intrinsics.checkNotNullExpressionValue(elevationGainedRecordBuild, "PlatformElevationGainedR…       }\n        .build()");
        return elevationGainedRecordBuild;
    }

    @SuppressLint({"NewApi"})
    @NotNull
    public static final ExerciseCompletionGoal toPlatformExerciseCompletionGoal(@NotNull androidx.health.connect.client.records.ExerciseCompletionGoal exerciseCompletionGoal) {
        Intrinsics.checkNotNullParameter(exerciseCompletionGoal, "<this>");
        if (exerciseCompletionGoal instanceof ExerciseCompletionGoal.DistanceGoal) {
            ln.a();
            return o3.a(zm.a(UnitConvertersKt.toPlatformLength(((ExerciseCompletionGoal.DistanceGoal) exerciseCompletionGoal).getDistance())));
        }
        if (exerciseCompletionGoal instanceof ExerciseCompletionGoal.DistanceAndDurationGoal) {
            mn.a();
            ExerciseCompletionGoal.DistanceAndDurationGoal distanceAndDurationGoal = (ExerciseCompletionGoal.DistanceAndDurationGoal) exerciseCompletionGoal;
            return o3.a(fn.a(UnitConvertersKt.toPlatformLength(distanceAndDurationGoal.getDistance()), distanceAndDurationGoal.getDuration()));
        }
        if (exerciseCompletionGoal instanceof ExerciseCompletionGoal.StepsGoal) {
            nn.a();
            return o3.a(gn.a(((ExerciseCompletionGoal.StepsGoal) exerciseCompletionGoal).getSteps()));
        }
        if (exerciseCompletionGoal instanceof ExerciseCompletionGoal.DurationGoal) {
            an.a();
            return o3.a(hn.a(((ExerciseCompletionGoal.DurationGoal) exerciseCompletionGoal).getDuration()));
        }
        if (exerciseCompletionGoal instanceof ExerciseCompletionGoal.RepetitionsGoal) {
            bn.a();
            return o3.a(in.a(((ExerciseCompletionGoal.RepetitionsGoal) exerciseCompletionGoal).getRepetitions()));
        }
        if (exerciseCompletionGoal instanceof ExerciseCompletionGoal.TotalCaloriesBurnedGoal) {
            cn.a();
            return o3.a(jn.a(UnitConvertersKt.toPlatformEnergy(((ExerciseCompletionGoal.TotalCaloriesBurnedGoal) exerciseCompletionGoal).getTotalCalories())));
        }
        if (exerciseCompletionGoal instanceof ExerciseCompletionGoal.ActiveCaloriesBurnedGoal) {
            en.a();
            return o3.a(kn.a(UnitConvertersKt.toPlatformEnergy(((ExerciseCompletionGoal.ActiveCaloriesBurnedGoal) exerciseCompletionGoal).getActiveCalories())));
        }
        if (exerciseCompletionGoal instanceof ExerciseCompletionGoal.UnknownGoal) {
            ExerciseCompletionGoal.UnknownGoal INSTANCE = ExerciseCompletionGoal.UnknownGoal.INSTANCE;
            Intrinsics.checkNotNullExpressionValue(INSTANCE, "INSTANCE");
            return o3.a(INSTANCE);
        }
        if (exerciseCompletionGoal instanceof ExerciseCompletionGoal.ManualCompletion) {
            ExerciseCompletionGoal.UnspecifiedGoal INSTANCE2 = ExerciseCompletionGoal.UnspecifiedGoal.INSTANCE;
            Intrinsics.checkNotNullExpressionValue(INSTANCE2, "INSTANCE");
            return o3.a(INSTANCE2);
        }
        throw new IllegalArgumentException("Unsupported exercise completion goal " + exerciseCompletionGoal);
    }

    private static final ExerciseLap toPlatformExerciseLap(androidx.health.connect.client.records.ExerciseLap exerciseLap) {
        ep.a();
        ExerciseLap.Builder builderA = dp.a(exerciseLap.getStartTime(), exerciseLap.getEndTime());
        Length length = exerciseLap.getLength();
        if (length != null) {
            builderA.setLength(UnitConvertersKt.toPlatformLength(length));
        }
        ExerciseLap exerciseLapBuild = builderA.build();
        Intrinsics.checkNotNullExpressionValue(exerciseLapBuild, "PlatformExerciseLapBuild…h()) } }\n        .build()");
        return exerciseLapBuild;
    }

    @SuppressLint({"NewApi"})
    @NotNull
    public static final ExercisePerformanceGoal toPlatformExercisePerformanceTarget(@NotNull ExercisePerformanceTarget exercisePerformanceTarget) {
        Intrinsics.checkNotNullParameter(exercisePerformanceTarget, "<this>");
        if (exercisePerformanceTarget instanceof ExercisePerformanceTarget.PowerTarget) {
            pr.a();
            ExercisePerformanceTarget.PowerTarget powerTarget = (ExercisePerformanceTarget.PowerTarget) exercisePerformanceTarget;
            return u7.a(gr.a(UnitConvertersKt.toPlatformPower(powerTarget.getMinPower()), UnitConvertersKt.toPlatformPower(powerTarget.getMaxPower())));
        }
        if (exercisePerformanceTarget instanceof ExercisePerformanceTarget.SpeedTarget) {
            qr.a();
            ExercisePerformanceTarget.SpeedTarget speedTarget = (ExercisePerformanceTarget.SpeedTarget) exercisePerformanceTarget;
            return u7.a(jr.a(UnitConvertersKt.toPlatformVelocity(speedTarget.getMinSpeed()), UnitConvertersKt.toPlatformVelocity(speedTarget.getMaxSpeed())));
        }
        if (exercisePerformanceTarget instanceof ExercisePerformanceTarget.CadenceTarget) {
            rr.a();
            ExercisePerformanceTarget.CadenceTarget cadenceTarget = (ExercisePerformanceTarget.CadenceTarget) exercisePerformanceTarget;
            return u7.a(kr.a(cadenceTarget.getMinCadence(), cadenceTarget.getMaxCadence()));
        }
        if (exercisePerformanceTarget instanceof ExercisePerformanceTarget.HeartRateTarget) {
            sr.a();
            ExercisePerformanceTarget.HeartRateTarget heartRateTarget = (ExercisePerformanceTarget.HeartRateTarget) exercisePerformanceTarget;
            return u7.a(mr.a(MathKt.roundToInt(heartRateTarget.getMinHeartRate()), MathKt.roundToInt(heartRateTarget.getMaxHeartRate())));
        }
        if (exercisePerformanceTarget instanceof ExercisePerformanceTarget.WeightTarget) {
            hr.a();
            return u7.a(nr.a(UnitConvertersKt.toPlatformMass(((ExercisePerformanceTarget.WeightTarget) exercisePerformanceTarget).getMass())));
        }
        if (exercisePerformanceTarget instanceof ExercisePerformanceTarget.RateOfPerceivedExertionTarget) {
            ir.a();
            return u7.a(or.a(((ExercisePerformanceTarget.RateOfPerceivedExertionTarget) exercisePerformanceTarget).getRpe()));
        }
        if (exercisePerformanceTarget instanceof ExercisePerformanceTarget.AmrapTarget) {
            ExercisePerformanceGoal.AmrapGoal INSTANCE = ExercisePerformanceGoal.AmrapGoal.INSTANCE;
            Intrinsics.checkNotNullExpressionValue(INSTANCE, "INSTANCE");
            return u7.a(INSTANCE);
        }
        if (exercisePerformanceTarget instanceof ExercisePerformanceTarget.UnknownTarget) {
            ExercisePerformanceGoal.UnknownGoal INSTANCE2 = ExercisePerformanceGoal.UnknownGoal.INSTANCE;
            Intrinsics.checkNotNullExpressionValue(INSTANCE2, "INSTANCE");
            return u7.a(INSTANCE2);
        }
        throw new IllegalArgumentException("Unsupported exercise performance target " + exercisePerformanceTarget);
    }

    private static final ExerciseRoute toPlatformExerciseRoute(androidx.health.connect.client.records.ExerciseRoute exerciseRoute) {
        List<ExerciseRoute.Location> route = exerciseRoute.getRoute();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(route, 10));
        for (ExerciseRoute.Location location : route) {
            br.a();
            ExerciseRoute.Location.Builder builderA = yq.a(location.getTime(), location.getLatitude(), location.getLongitude());
            Length horizontalAccuracy = location.getHorizontalAccuracy();
            if (horizontalAccuracy != null) {
                builderA.setHorizontalAccuracy(UnitConvertersKt.toPlatformLength(horizontalAccuracy));
            }
            Length verticalAccuracy = location.getVerticalAccuracy();
            if (verticalAccuracy != null) {
                builderA.setVerticalAccuracy(UnitConvertersKt.toPlatformLength(verticalAccuracy));
            }
            Length altitude = location.getAltitude();
            if (altitude != null) {
                builderA.setAltitude(UnitConvertersKt.toPlatformLength(altitude));
            }
            arrayList.add(builderA.build());
        }
        return zq.a(arrayList);
    }

    private static final ExerciseSegment toPlatformExerciseSegment(androidx.health.connect.client.records.ExerciseSegment exerciseSegment) {
        cp.a();
        ExerciseSegment exerciseSegmentBuild = bp.a(exerciseSegment.getStartTime(), exerciseSegment.getEndTime(), IntDefMappingsKt.toPlatformExerciseSegmentType(exerciseSegment.getSegmentType())).setRepetitionsCount(exerciseSegment.getRepetitions()).build();
        Intrinsics.checkNotNullExpressionValue(exerciseSegmentBuild, "PlatformExerciseSegmentB…titions)\n        .build()");
        return exerciseSegmentBuild;
    }

    @SuppressLint({"NewApi"})
    private static final ExerciseSessionRecord toPlatformExerciseSessionRecord(androidx.health.connect.client.records.ExerciseSessionRecord exerciseSessionRecord) {
        vq.a();
        ExerciseSessionRecord.Builder builderA = uq.a(MetadataConvertersKt.toPlatformMetadata(exerciseSessionRecord.getMetadata()), exerciseSessionRecord.getStartTime(), exerciseSessionRecord.getEndTime(), IntDefMappingsKt.toPlatformExerciseSessionType(exerciseSessionRecord.getExerciseType()));
        ZoneOffset startZoneOffset = exerciseSessionRecord.getStartZoneOffset();
        if (startZoneOffset != null) {
            builderA.setStartZoneOffset(startZoneOffset);
        }
        ZoneOffset endZoneOffset = exerciseSessionRecord.getEndZoneOffset();
        if (endZoneOffset != null) {
            builderA.setEndZoneOffset(endZoneOffset);
        }
        String notes = exerciseSessionRecord.getNotes();
        if (notes != null) {
            builderA.setNotes(notes);
        }
        String title = exerciseSessionRecord.getTitle();
        if (title != null) {
            builderA.setTitle(title);
        }
        List<androidx.health.connect.client.records.ExerciseLap> laps = exerciseSessionRecord.getLaps();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(laps, 10));
        Iterator<T> it = laps.iterator();
        while (it.hasNext()) {
            arrayList.add(toPlatformExerciseLap((androidx.health.connect.client.records.ExerciseLap) it.next()));
        }
        builderA.setLaps(arrayList);
        List<androidx.health.connect.client.records.ExerciseSegment> segments = exerciseSessionRecord.getSegments();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(segments, 10));
        Iterator<T> it2 = segments.iterator();
        while (it2.hasNext()) {
            arrayList2.add(toPlatformExerciseSegment((androidx.health.connect.client.records.ExerciseSegment) it2.next()));
        }
        builderA.setSegments(arrayList2);
        if (exerciseSessionRecord.getExerciseRouteResult() instanceof ExerciseRouteResult.Data) {
            builderA.setRoute(toPlatformExerciseRoute(((ExerciseRouteResult.Data) exerciseSessionRecord.getExerciseRouteResult()).getExerciseRoute()));
        }
        String plannedExerciseSessionId = exerciseSessionRecord.getPlannedExerciseSessionId();
        if (plannedExerciseSessionId != null) {
            builderA.setPlannedExerciseSessionId(plannedExerciseSessionId);
        }
        ExerciseSessionRecord exerciseSessionRecordBuild = builderA.build();
        Intrinsics.checkNotNullExpressionValue(exerciseSessionRecordBuild, "PlatformExerciseSessionR…       }\n        .build()");
        return exerciseSessionRecordBuild;
    }

    private static final FloorsClimbedRecord toPlatformFloorsClimbedRecord(androidx.health.connect.client.records.FloorsClimbedRecord floorsClimbedRecord) {
        um.a();
        FloorsClimbedRecord.Builder builderA = tm.a(MetadataConvertersKt.toPlatformMetadata(floorsClimbedRecord.getMetadata()), floorsClimbedRecord.getStartTime(), floorsClimbedRecord.getEndTime(), floorsClimbedRecord.getFloors());
        ZoneOffset startZoneOffset = floorsClimbedRecord.getStartZoneOffset();
        if (startZoneOffset != null) {
            builderA.setStartZoneOffset(startZoneOffset);
        }
        ZoneOffset endZoneOffset = floorsClimbedRecord.getEndZoneOffset();
        if (endZoneOffset != null) {
            builderA.setEndZoneOffset(endZoneOffset);
        }
        FloorsClimbedRecord floorsClimbedRecordBuild = builderA.build();
        Intrinsics.checkNotNullExpressionValue(floorsClimbedRecordBuild, "PlatformFloorsClimbedRec…       }\n        .build()");
        return floorsClimbedRecordBuild;
    }

    private static final HeartRateRecord toPlatformHeartRateRecord(androidx.health.connect.client.records.HeartRateRecord heartRateRecord) {
        android.health.connect.datatypes.Metadata platformMetadata = MetadataConvertersKt.toPlatformMetadata(heartRateRecord.getMetadata());
        Instant startTime = heartRateRecord.getStartTime();
        Instant endTime = heartRateRecord.getEndTime();
        List<HeartRateRecord.Sample> samples = heartRateRecord.getSamples();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(samples, 10));
        Iterator<T> it = samples.iterator();
        while (it.hasNext()) {
            arrayList.add(toPlatformHeartRateSample((HeartRateRecord.Sample) it.next()));
        }
        HeartRateRecord.Builder builderA = xq.a(platformMetadata, startTime, endTime, arrayList);
        ZoneOffset startZoneOffset = heartRateRecord.getStartZoneOffset();
        if (startZoneOffset != null) {
            builderA.setStartZoneOffset(startZoneOffset);
        }
        ZoneOffset endZoneOffset = heartRateRecord.getEndZoneOffset();
        if (endZoneOffset != null) {
            builderA.setEndZoneOffset(endZoneOffset);
        }
        android.health.connect.datatypes.HeartRateRecord heartRateRecordBuild = builderA.build();
        Intrinsics.checkNotNullExpressionValue(heartRateRecordBuild, "PlatformHeartRateRecordB…       }\n        .build()");
        return heartRateRecordBuild;
    }

    private static final HeartRateRecord.HeartRateSample toPlatformHeartRateSample(HeartRateRecord.Sample sample) {
        go.a();
        return fo.a(sample.getBeatsPerMinute(), sample.getTime());
    }

    private static final HeartRateVariabilityRmssdRecord toPlatformHeartRateVariabilityRmssdRecord(androidx.health.connect.client.records.HeartRateVariabilityRmssdRecord heartRateVariabilityRmssdRecord) {
        zp.a();
        HeartRateVariabilityRmssdRecord.Builder builderA = yp.a(MetadataConvertersKt.toPlatformMetadata(heartRateVariabilityRmssdRecord.getMetadata()), heartRateVariabilityRmssdRecord.getTime(), heartRateVariabilityRmssdRecord.getHeartRateVariabilityMillis());
        ZoneOffset zoneOffset = heartRateVariabilityRmssdRecord.getZoneOffset();
        if (zoneOffset != null) {
            builderA.setZoneOffset(zoneOffset);
        }
        HeartRateVariabilityRmssdRecord heartRateVariabilityRmssdRecordBuild = builderA.build();
        Intrinsics.checkNotNullExpressionValue(heartRateVariabilityRmssdRecordBuild, "PlatformHeartRateVariabi…(it) } }\n        .build()");
        return heartRateVariabilityRmssdRecordBuild;
    }

    private static final HeightRecord toPlatformHeightRecord(androidx.health.connect.client.records.HeightRecord heightRecord) {
        gp.a();
        HeightRecord.Builder builderA = fp.a(MetadataConvertersKt.toPlatformMetadata(heightRecord.getMetadata()), heightRecord.getTime(), UnitConvertersKt.toPlatformLength(heightRecord.getHeight()));
        ZoneOffset zoneOffset = heightRecord.getZoneOffset();
        if (zoneOffset != null) {
            builderA.setZoneOffset(zoneOffset);
        }
        HeightRecord heightRecordBuild = builderA.build();
        Intrinsics.checkNotNullExpressionValue(heightRecordBuild, "PlatformHeightRecordBuil…(it) } }\n        .build()");
        return heightRecordBuild;
    }

    private static final HydrationRecord toPlatformHydrationRecord(androidx.health.connect.client.records.HydrationRecord hydrationRecord) {
        ko.a();
        HydrationRecord.Builder builderA = jo.a(MetadataConvertersKt.toPlatformMetadata(hydrationRecord.getMetadata()), hydrationRecord.getStartTime(), hydrationRecord.getEndTime(), UnitConvertersKt.toPlatformVolume(hydrationRecord.getVolume()));
        ZoneOffset startZoneOffset = hydrationRecord.getStartZoneOffset();
        if (startZoneOffset != null) {
            builderA.setStartZoneOffset(startZoneOffset);
        }
        ZoneOffset endZoneOffset = hydrationRecord.getEndZoneOffset();
        if (endZoneOffset != null) {
            builderA.setEndZoneOffset(endZoneOffset);
        }
        HydrationRecord hydrationRecordBuild = builderA.build();
        Intrinsics.checkNotNullExpressionValue(hydrationRecordBuild, "PlatformHydrationRecordB…       }\n        .build()");
        return hydrationRecordBuild;
    }

    private static final IntermenstrualBleedingRecord toPlatformIntermenstrualBleedingRecord(androidx.health.connect.client.records.IntermenstrualBleedingRecord intermenstrualBleedingRecord) {
        ym.a();
        IntermenstrualBleedingRecord.Builder builderA = xm.a(MetadataConvertersKt.toPlatformMetadata(intermenstrualBleedingRecord.getMetadata()), intermenstrualBleedingRecord.getTime());
        ZoneOffset zoneOffset = intermenstrualBleedingRecord.getZoneOffset();
        if (zoneOffset != null) {
            builderA.setZoneOffset(zoneOffset);
        }
        IntermenstrualBleedingRecord intermenstrualBleedingRecordBuild = builderA.build();
        Intrinsics.checkNotNullExpressionValue(intermenstrualBleedingRecordBuild, "PlatformIntermenstrualBl…(it) } }\n        .build()");
        return intermenstrualBleedingRecordBuild;
    }

    private static final LeanBodyMassRecord toPlatformLeanBodyMassRecord(androidx.health.connect.client.records.LeanBodyMassRecord leanBodyMassRecord) {
        np.a();
        LeanBodyMassRecord.Builder builderA = mp.a(MetadataConvertersKt.toPlatformMetadata(leanBodyMassRecord.getMetadata()), leanBodyMassRecord.getTime(), UnitConvertersKt.toPlatformMass(leanBodyMassRecord.getMass()));
        ZoneOffset zoneOffset = leanBodyMassRecord.getZoneOffset();
        if (zoneOffset != null) {
            builderA.setZoneOffset(zoneOffset);
        }
        LeanBodyMassRecord leanBodyMassRecordBuild = builderA.build();
        Intrinsics.checkNotNullExpressionValue(leanBodyMassRecordBuild, "PlatformLeanBodyMassReco…(it) } }\n        .build()");
        return leanBodyMassRecordBuild;
    }

    private static final MenstruationFlowRecord toPlatformMenstruationFlowRecord(androidx.health.connect.client.records.MenstruationFlowRecord menstruationFlowRecord) {
        sn.a();
        MenstruationFlowRecord.Builder builderA = rn.a(MetadataConvertersKt.toPlatformMetadata(menstruationFlowRecord.getMetadata()), menstruationFlowRecord.getTime(), IntDefMappingsKt.toPlatformMenstruationFlow(menstruationFlowRecord.getFlow()));
        ZoneOffset zoneOffset = menstruationFlowRecord.getZoneOffset();
        if (zoneOffset != null) {
            builderA.setZoneOffset(zoneOffset);
        }
        MenstruationFlowRecord menstruationFlowRecordBuild = builderA.build();
        Intrinsics.checkNotNullExpressionValue(menstruationFlowRecordBuild, "PlatformMenstruationFlow…(it) } }\n        .build()");
        return menstruationFlowRecordBuild;
    }

    private static final MenstruationPeriodRecord toPlatformMenstruationPeriodRecord(androidx.health.connect.client.records.MenstruationPeriodRecord menstruationPeriodRecord) {
        qn.a();
        MenstruationPeriodRecord.Builder builderA = pn.a(MetadataConvertersKt.toPlatformMetadata(menstruationPeriodRecord.getMetadata()), menstruationPeriodRecord.getStartTime(), menstruationPeriodRecord.getEndTime());
        ZoneOffset startZoneOffset = menstruationPeriodRecord.getStartZoneOffset();
        if (startZoneOffset != null) {
            builderA.setStartZoneOffset(startZoneOffset);
        }
        ZoneOffset endZoneOffset = menstruationPeriodRecord.getEndZoneOffset();
        if (endZoneOffset != null) {
            builderA.setEndZoneOffset(endZoneOffset);
        }
        MenstruationPeriodRecord menstruationPeriodRecordBuild = builderA.build();
        Intrinsics.checkNotNullExpressionValue(menstruationPeriodRecordBuild, "PlatformMenstruationPeri…       }\n        .build()");
        return menstruationPeriodRecordBuild;
    }

    private static final NutritionRecord toPlatformNutritionRecord(androidx.health.connect.client.records.NutritionRecord nutritionRecord) {
        un.a();
        NutritionRecord.Builder mealType = tn.a(MetadataConvertersKt.toPlatformMetadata(nutritionRecord.getMetadata()), nutritionRecord.getStartTime(), nutritionRecord.getEndTime()).setMealType(IntDefMappingsKt.toPlatformMealType(nutritionRecord.getMealType()));
        ZoneOffset startZoneOffset = nutritionRecord.getStartZoneOffset();
        if (startZoneOffset != null) {
            mealType.setStartZoneOffset(startZoneOffset);
        }
        ZoneOffset endZoneOffset = nutritionRecord.getEndZoneOffset();
        if (endZoneOffset != null) {
            mealType.setEndZoneOffset(endZoneOffset);
        }
        Mass biotin = nutritionRecord.getBiotin();
        if (biotin != null) {
            mealType.setBiotin(UnitConvertersKt.toPlatformMass(biotin));
        }
        Mass caffeine = nutritionRecord.getCaffeine();
        if (caffeine != null) {
            mealType.setCaffeine(UnitConvertersKt.toPlatformMass(caffeine));
        }
        Mass calcium = nutritionRecord.getCalcium();
        if (calcium != null) {
            mealType.setCalcium(UnitConvertersKt.toPlatformMass(calcium));
        }
        Mass chloride = nutritionRecord.getChloride();
        if (chloride != null) {
            mealType.setChloride(UnitConvertersKt.toPlatformMass(chloride));
        }
        Mass cholesterol = nutritionRecord.getCholesterol();
        if (cholesterol != null) {
            mealType.setCholesterol(UnitConvertersKt.toPlatformMass(cholesterol));
        }
        Mass chromium = nutritionRecord.getChromium();
        if (chromium != null) {
            mealType.setChromium(UnitConvertersKt.toPlatformMass(chromium));
        }
        Mass copper = nutritionRecord.getCopper();
        if (copper != null) {
            mealType.setCopper(UnitConvertersKt.toPlatformMass(copper));
        }
        Mass dietaryFiber = nutritionRecord.getDietaryFiber();
        if (dietaryFiber != null) {
            mealType.setDietaryFiber(UnitConvertersKt.toPlatformMass(dietaryFiber));
        }
        Energy energy = nutritionRecord.getEnergy();
        if (energy != null) {
            mealType.setEnergy(UnitConvertersKt.toPlatformEnergy(energy));
        }
        Energy energyFromFat = nutritionRecord.getEnergyFromFat();
        if (energyFromFat != null) {
            mealType.setEnergyFromFat(UnitConvertersKt.toPlatformEnergy(energyFromFat));
        }
        Mass folate = nutritionRecord.getFolate();
        if (folate != null) {
            mealType.setFolate(UnitConvertersKt.toPlatformMass(folate));
        }
        Mass folicAcid = nutritionRecord.getFolicAcid();
        if (folicAcid != null) {
            mealType.setFolicAcid(UnitConvertersKt.toPlatformMass(folicAcid));
        }
        Mass iodine = nutritionRecord.getIodine();
        if (iodine != null) {
            mealType.setIodine(UnitConvertersKt.toPlatformMass(iodine));
        }
        Mass iron = nutritionRecord.getIron();
        if (iron != null) {
            mealType.setIron(UnitConvertersKt.toPlatformMass(iron));
        }
        Mass magnesium = nutritionRecord.getMagnesium();
        if (magnesium != null) {
            mealType.setMagnesium(UnitConvertersKt.toPlatformMass(magnesium));
        }
        Mass manganese = nutritionRecord.getManganese();
        if (manganese != null) {
            mealType.setManganese(UnitConvertersKt.toPlatformMass(manganese));
        }
        Mass molybdenum = nutritionRecord.getMolybdenum();
        if (molybdenum != null) {
            mealType.setMolybdenum(UnitConvertersKt.toPlatformMass(molybdenum));
        }
        Mass monounsaturatedFat = nutritionRecord.getMonounsaturatedFat();
        if (monounsaturatedFat != null) {
            mealType.setMonounsaturatedFat(UnitConvertersKt.toPlatformMass(monounsaturatedFat));
        }
        String name = nutritionRecord.getName();
        if (name != null) {
            mealType.setMealName(name);
        }
        Mass niacin = nutritionRecord.getNiacin();
        if (niacin != null) {
            mealType.setNiacin(UnitConvertersKt.toPlatformMass(niacin));
        }
        Mass pantothenicAcid = nutritionRecord.getPantothenicAcid();
        if (pantothenicAcid != null) {
            mealType.setPantothenicAcid(UnitConvertersKt.toPlatformMass(pantothenicAcid));
        }
        Mass phosphorus = nutritionRecord.getPhosphorus();
        if (phosphorus != null) {
            mealType.setPhosphorus(UnitConvertersKt.toPlatformMass(phosphorus));
        }
        Mass polyunsaturatedFat = nutritionRecord.getPolyunsaturatedFat();
        if (polyunsaturatedFat != null) {
            mealType.setPolyunsaturatedFat(UnitConvertersKt.toPlatformMass(polyunsaturatedFat));
        }
        Mass potassium = nutritionRecord.getPotassium();
        if (potassium != null) {
            mealType.setPotassium(UnitConvertersKt.toPlatformMass(potassium));
        }
        Mass protein = nutritionRecord.getProtein();
        if (protein != null) {
            mealType.setProtein(UnitConvertersKt.toPlatformMass(protein));
        }
        Mass riboflavin = nutritionRecord.getRiboflavin();
        if (riboflavin != null) {
            mealType.setRiboflavin(UnitConvertersKt.toPlatformMass(riboflavin));
        }
        Mass saturatedFat = nutritionRecord.getSaturatedFat();
        if (saturatedFat != null) {
            mealType.setSaturatedFat(UnitConvertersKt.toPlatformMass(saturatedFat));
        }
        Mass selenium = nutritionRecord.getSelenium();
        if (selenium != null) {
            mealType.setSelenium(UnitConvertersKt.toPlatformMass(selenium));
        }
        Mass sodium = nutritionRecord.getSodium();
        if (sodium != null) {
            mealType.setSodium(UnitConvertersKt.toPlatformMass(sodium));
        }
        Mass sugar = nutritionRecord.getSugar();
        if (sugar != null) {
            mealType.setSugar(UnitConvertersKt.toPlatformMass(sugar));
        }
        Mass thiamin = nutritionRecord.getThiamin();
        if (thiamin != null) {
            mealType.setThiamin(UnitConvertersKt.toPlatformMass(thiamin));
        }
        Mass totalCarbohydrate = nutritionRecord.getTotalCarbohydrate();
        if (totalCarbohydrate != null) {
            mealType.setTotalCarbohydrate(UnitConvertersKt.toPlatformMass(totalCarbohydrate));
        }
        Mass totalFat = nutritionRecord.getTotalFat();
        if (totalFat != null) {
            mealType.setTotalFat(UnitConvertersKt.toPlatformMass(totalFat));
        }
        Mass transFat = nutritionRecord.getTransFat();
        if (transFat != null) {
            mealType.setTransFat(UnitConvertersKt.toPlatformMass(transFat));
        }
        Mass unsaturatedFat = nutritionRecord.getUnsaturatedFat();
        if (unsaturatedFat != null) {
            mealType.setUnsaturatedFat(UnitConvertersKt.toPlatformMass(unsaturatedFat));
        }
        Mass vitaminA = nutritionRecord.getVitaminA();
        if (vitaminA != null) {
            mealType.setVitaminA(UnitConvertersKt.toPlatformMass(vitaminA));
        }
        Mass vitaminB6 = nutritionRecord.getVitaminB6();
        if (vitaminB6 != null) {
            mealType.setVitaminB6(UnitConvertersKt.toPlatformMass(vitaminB6));
        }
        Mass vitaminB12 = nutritionRecord.getVitaminB12();
        if (vitaminB12 != null) {
            mealType.setVitaminB12(UnitConvertersKt.toPlatformMass(vitaminB12));
        }
        Mass vitaminC = nutritionRecord.getVitaminC();
        if (vitaminC != null) {
            mealType.setVitaminC(UnitConvertersKt.toPlatformMass(vitaminC));
        }
        Mass vitaminD = nutritionRecord.getVitaminD();
        if (vitaminD != null) {
            mealType.setVitaminD(UnitConvertersKt.toPlatformMass(vitaminD));
        }
        Mass vitaminE = nutritionRecord.getVitaminE();
        if (vitaminE != null) {
            mealType.setVitaminE(UnitConvertersKt.toPlatformMass(vitaminE));
        }
        Mass vitaminK = nutritionRecord.getVitaminK();
        if (vitaminK != null) {
            mealType.setVitaminK(UnitConvertersKt.toPlatformMass(vitaminK));
        }
        Mass zinc = nutritionRecord.getZinc();
        if (zinc != null) {
            mealType.setZinc(UnitConvertersKt.toPlatformMass(zinc));
        }
        NutritionRecord nutritionRecordBuild = mealType.build();
        Intrinsics.checkNotNullExpressionValue(nutritionRecordBuild, "PlatformNutritionRecordB…       }\n        .build()");
        return nutritionRecordBuild;
    }

    private static final OvulationTestRecord toPlatformOvulationTestRecord(androidx.health.connect.client.records.OvulationTestRecord ovulationTestRecord) {
        io.a();
        OvulationTestRecord.Builder builderA = ho.a(MetadataConvertersKt.toPlatformMetadata(ovulationTestRecord.getMetadata()), ovulationTestRecord.getTime(), IntDefMappingsKt.toPlatformOvulationTestResult(ovulationTestRecord.getResult()));
        ZoneOffset zoneOffset = ovulationTestRecord.getZoneOffset();
        if (zoneOffset != null) {
            builderA.setZoneOffset(zoneOffset);
        }
        OvulationTestRecord ovulationTestRecordBuild = builderA.build();
        Intrinsics.checkNotNullExpressionValue(ovulationTestRecordBuild, "PlatformOvulationTestRec…(it) } }\n        .build()");
        return ovulationTestRecordBuild;
    }

    private static final OxygenSaturationRecord toPlatformOxygenSaturationRecord(androidx.health.connect.client.records.OxygenSaturationRecord oxygenSaturationRecord) {
        vo.a();
        OxygenSaturationRecord.Builder builderA = uo.a(MetadataConvertersKt.toPlatformMetadata(oxygenSaturationRecord.getMetadata()), oxygenSaturationRecord.getTime(), UnitConvertersKt.toPlatformPercentage(oxygenSaturationRecord.getPercentage()));
        ZoneOffset zoneOffset = oxygenSaturationRecord.getZoneOffset();
        if (zoneOffset != null) {
            builderA.setZoneOffset(zoneOffset);
        }
        OxygenSaturationRecord oxygenSaturationRecordBuild = builderA.build();
        Intrinsics.checkNotNullExpressionValue(oxygenSaturationRecordBuild, "PlatformOxygenSaturation…(it) } }\n        .build()");
        return oxygenSaturationRecordBuild;
    }

    @RequiresExtension(extension = 34, version = 13)
    @SuppressLint({"NewApi"})
    private static final PlannedExerciseBlock toPlatformPlannedExerciseBlock(androidx.health.connect.client.records.PlannedExerciseBlock plannedExerciseBlock) {
        fr.a();
        PlannedExerciseBlock.Builder builderA = er.a(plannedExerciseBlock.getRepetitions());
        builderA.setDescription(plannedExerciseBlock.getDescription());
        List<PlannedExerciseStep> steps = plannedExerciseBlock.getSteps();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(steps, 10));
        Iterator<T> it = steps.iterator();
        while (it.hasNext()) {
            arrayList.add(toPlatformPlannedExerciseStep((PlannedExerciseStep) it.next()));
        }
        builderA.setSteps(arrayList);
        PlannedExerciseBlock plannedExerciseBlockBuild = builderA.build();
        Intrinsics.checkNotNullExpressionValue(plannedExerciseBlockBuild, "PlatformPlannedExerciseB…       }\n        .build()");
        return plannedExerciseBlockBuild;
    }

    @RequiresExtension(extension = 34, version = 13)
    @SuppressLint({"NewApi"})
    private static final PlannedExerciseSessionRecord toPlatformPlannedExerciseSessionRecord(androidx.health.connect.client.records.PlannedExerciseSessionRecord plannedExerciseSessionRecord) {
        PlannedExerciseSessionRecord.Builder builderA;
        if (plannedExerciseSessionRecord.getHasExplicitTime()) {
            tq.a();
            builderA = rq.a(MetadataConvertersKt.toPlatformMetadata(plannedExerciseSessionRecord.getMetadata()), IntDefMappingsKt.toPlatformExerciseSessionType(plannedExerciseSessionRecord.getExerciseType()), plannedExerciseSessionRecord.getStartTime(), plannedExerciseSessionRecord.getEndTime());
        } else {
            tq.a();
            builderA = sq.a(MetadataConvertersKt.toPlatformMetadata(plannedExerciseSessionRecord.getMetadata()), IntDefMappingsKt.toPlatformExerciseSessionType(plannedExerciseSessionRecord.getExerciseType()), plannedExerciseSessionRecord.getStartTime().atZone(plannedExerciseSessionRecord.getStartZoneOffset()).toLocalDate(), Duration.between(plannedExerciseSessionRecord.getStartTime(), plannedExerciseSessionRecord.getEndTime()));
        }
        ZoneOffset startZoneOffset = plannedExerciseSessionRecord.getStartZoneOffset();
        if (startZoneOffset != null) {
            builderA.setStartZoneOffset(startZoneOffset);
        }
        ZoneOffset endZoneOffset = plannedExerciseSessionRecord.getEndZoneOffset();
        if (endZoneOffset != null) {
            builderA.setEndZoneOffset(endZoneOffset);
        }
        String title = plannedExerciseSessionRecord.getTitle();
        if (title != null) {
            builderA.setTitle(title);
        }
        String notes = plannedExerciseSessionRecord.getNotes();
        if (notes != null) {
            builderA.setNotes(notes);
        }
        List<androidx.health.connect.client.records.PlannedExerciseBlock> blocks = plannedExerciseSessionRecord.getBlocks();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(blocks, 10));
        Iterator<T> it = blocks.iterator();
        while (it.hasNext()) {
            arrayList.add(toPlatformPlannedExerciseBlock((androidx.health.connect.client.records.PlannedExerciseBlock) it.next()));
        }
        builderA.setBlocks(arrayList);
        PlannedExerciseSessionRecord plannedExerciseSessionRecordBuild = builderA.build();
        Intrinsics.checkNotNullExpressionValue(plannedExerciseSessionRecordBuild, "if (hasExplicitTime) {\n …       }\n        .build()");
        return plannedExerciseSessionRecordBuild;
    }

    @SuppressLint({"NewApi"})
    private static final android.health.connect.datatypes.PlannedExerciseStep toPlatformPlannedExerciseStep(PlannedExerciseStep plannedExerciseStep) {
        dr.a();
        PlannedExerciseStep.Builder builderA = cr.a(IntDefMappingsKt.toPlatformExerciseSegmentType(plannedExerciseStep.getExerciseType()), IntDefMappingsKt.toPlatformExerciseCategory(plannedExerciseStep.getExerciseCategory()), toPlatformExerciseCompletionGoal(plannedExerciseStep.getCompletionGoal()));
        builderA.setDescription(plannedExerciseStep.getDescription());
        List<ExercisePerformanceTarget> performanceTargets = plannedExerciseStep.getPerformanceTargets();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(performanceTargets, 10));
        Iterator<T> it = performanceTargets.iterator();
        while (it.hasNext()) {
            arrayList.add(toPlatformExercisePerformanceTarget((ExercisePerformanceTarget) it.next()));
        }
        builderA.setPerformanceGoals(arrayList);
        android.health.connect.datatypes.PlannedExerciseStep plannedExerciseStepBuild = builderA.build();
        Intrinsics.checkNotNullExpressionValue(plannedExerciseStepBuild, "PlatformPlannedExerciseS…       }\n        .build()");
        return plannedExerciseStepBuild;
    }

    private static final PowerRecord toPlatformPowerRecord(androidx.health.connect.client.records.PowerRecord powerRecord) {
        android.health.connect.datatypes.Metadata platformMetadata = MetadataConvertersKt.toPlatformMetadata(powerRecord.getMetadata());
        Instant startTime = powerRecord.getStartTime();
        Instant endTime = powerRecord.getEndTime();
        List<PowerRecord.Sample> samples = powerRecord.getSamples();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(samples, 10));
        Iterator<T> it = samples.iterator();
        while (it.hasNext()) {
            arrayList.add(toPlatformPowerRecordSample((PowerRecord.Sample) it.next()));
        }
        PowerRecord.Builder builderA = jq.a(platformMetadata, startTime, endTime, arrayList);
        ZoneOffset startZoneOffset = powerRecord.getStartZoneOffset();
        if (startZoneOffset != null) {
            builderA.setStartZoneOffset(startZoneOffset);
        }
        ZoneOffset endZoneOffset = powerRecord.getEndZoneOffset();
        if (endZoneOffset != null) {
            builderA.setEndZoneOffset(endZoneOffset);
        }
        android.health.connect.datatypes.PowerRecord powerRecordBuild = builderA.build();
        Intrinsics.checkNotNullExpressionValue(powerRecordBuild, "PlatformPowerRecordBuild…       }\n        .build()");
        return powerRecordBuild;
    }

    private static final PowerRecord.PowerRecordSample toPlatformPowerRecordSample(PowerRecord.Sample sample) {
        no.a();
        return mo.a(UnitConvertersKt.toPlatformPower(sample.getPower()), sample.getTime());
    }

    @NotNull
    public static final Record toPlatformRecord(@NotNull androidx.health.connect.client.records.Record record) {
        Intrinsics.checkNotNullParameter(record, "<this>");
        Record platformRecordExt13 = toPlatformRecordExt13(record);
        if (platformRecordExt13 != null) {
            return platformRecordExt13;
        }
        if (record instanceof androidx.health.connect.client.records.ActiveCaloriesBurnedRecord) {
            return t.a(toPlatformActiveCaloriesBurnedRecord((androidx.health.connect.client.records.ActiveCaloriesBurnedRecord) record));
        }
        if (record instanceof androidx.health.connect.client.records.BasalBodyTemperatureRecord) {
            return t.a(toPlatformBasalBodyTemperatureRecord((androidx.health.connect.client.records.BasalBodyTemperatureRecord) record));
        }
        if (record instanceof androidx.health.connect.client.records.BasalMetabolicRateRecord) {
            return t.a(toPlatformBasalMetabolicRateRecord((androidx.health.connect.client.records.BasalMetabolicRateRecord) record));
        }
        if (record instanceof androidx.health.connect.client.records.BloodGlucoseRecord) {
            return t.a(toPlatformBloodGlucoseRecord((androidx.health.connect.client.records.BloodGlucoseRecord) record));
        }
        if (record instanceof androidx.health.connect.client.records.BloodPressureRecord) {
            return t.a(toPlatformBloodPressureRecord((androidx.health.connect.client.records.BloodPressureRecord) record));
        }
        if (record instanceof androidx.health.connect.client.records.BodyFatRecord) {
            return t.a(toPlatformBodyFatRecord((androidx.health.connect.client.records.BodyFatRecord) record));
        }
        if (record instanceof androidx.health.connect.client.records.BodyTemperatureRecord) {
            return t.a(toPlatformBodyTemperatureRecord((androidx.health.connect.client.records.BodyTemperatureRecord) record));
        }
        if (record instanceof androidx.health.connect.client.records.BodyWaterMassRecord) {
            return t.a(toPlatformBodyWaterMassRecord((androidx.health.connect.client.records.BodyWaterMassRecord) record));
        }
        if (record instanceof androidx.health.connect.client.records.BoneMassRecord) {
            return t.a(toPlatformBoneMassRecord((androidx.health.connect.client.records.BoneMassRecord) record));
        }
        if (record instanceof androidx.health.connect.client.records.CervicalMucusRecord) {
            return t.a(toPlatformCervicalMucusRecord((androidx.health.connect.client.records.CervicalMucusRecord) record));
        }
        if (record instanceof androidx.health.connect.client.records.CyclingPedalingCadenceRecord) {
            return t.a(toPlatformCyclingPedalingCadenceRecord((androidx.health.connect.client.records.CyclingPedalingCadenceRecord) record));
        }
        if (record instanceof androidx.health.connect.client.records.DistanceRecord) {
            return t.a(toPlatformDistanceRecord((androidx.health.connect.client.records.DistanceRecord) record));
        }
        if (record instanceof androidx.health.connect.client.records.ElevationGainedRecord) {
            return t.a(toPlatformElevationGainedRecord((androidx.health.connect.client.records.ElevationGainedRecord) record));
        }
        if (record instanceof androidx.health.connect.client.records.ExerciseSessionRecord) {
            return t.a(toPlatformExerciseSessionRecord((androidx.health.connect.client.records.ExerciseSessionRecord) record));
        }
        if (record instanceof androidx.health.connect.client.records.FloorsClimbedRecord) {
            return t.a(toPlatformFloorsClimbedRecord((androidx.health.connect.client.records.FloorsClimbedRecord) record));
        }
        if (record instanceof androidx.health.connect.client.records.HeartRateRecord) {
            return t.a(toPlatformHeartRateRecord((androidx.health.connect.client.records.HeartRateRecord) record));
        }
        if (record instanceof androidx.health.connect.client.records.HeartRateVariabilityRmssdRecord) {
            return t.a(toPlatformHeartRateVariabilityRmssdRecord((androidx.health.connect.client.records.HeartRateVariabilityRmssdRecord) record));
        }
        if (record instanceof androidx.health.connect.client.records.HeightRecord) {
            return t.a(toPlatformHeightRecord((androidx.health.connect.client.records.HeightRecord) record));
        }
        if (record instanceof androidx.health.connect.client.records.HydrationRecord) {
            return t.a(toPlatformHydrationRecord((androidx.health.connect.client.records.HydrationRecord) record));
        }
        if (record instanceof androidx.health.connect.client.records.IntermenstrualBleedingRecord) {
            return t.a(toPlatformIntermenstrualBleedingRecord((androidx.health.connect.client.records.IntermenstrualBleedingRecord) record));
        }
        if (record instanceof androidx.health.connect.client.records.LeanBodyMassRecord) {
            return t.a(toPlatformLeanBodyMassRecord((androidx.health.connect.client.records.LeanBodyMassRecord) record));
        }
        if (record instanceof androidx.health.connect.client.records.MenstruationFlowRecord) {
            return t.a(toPlatformMenstruationFlowRecord((androidx.health.connect.client.records.MenstruationFlowRecord) record));
        }
        if (record instanceof androidx.health.connect.client.records.MenstruationPeriodRecord) {
            return t.a(toPlatformMenstruationPeriodRecord((androidx.health.connect.client.records.MenstruationPeriodRecord) record));
        }
        if (record instanceof androidx.health.connect.client.records.NutritionRecord) {
            return t.a(toPlatformNutritionRecord((androidx.health.connect.client.records.NutritionRecord) record));
        }
        if (record instanceof androidx.health.connect.client.records.OvulationTestRecord) {
            return t.a(toPlatformOvulationTestRecord((androidx.health.connect.client.records.OvulationTestRecord) record));
        }
        if (record instanceof androidx.health.connect.client.records.OxygenSaturationRecord) {
            return t.a(toPlatformOxygenSaturationRecord((androidx.health.connect.client.records.OxygenSaturationRecord) record));
        }
        if (record instanceof androidx.health.connect.client.records.PowerRecord) {
            return t.a(toPlatformPowerRecord((androidx.health.connect.client.records.PowerRecord) record));
        }
        if (record instanceof RespiratoryRateRecord) {
            return t.a(toPlatformRespiratoryRateRecord((RespiratoryRateRecord) record));
        }
        if (record instanceof RestingHeartRateRecord) {
            return t.a(toPlatformRestingHeartRateRecord((RestingHeartRateRecord) record));
        }
        if (record instanceof SexualActivityRecord) {
            return t.a(toPlatformSexualActivityRecord((SexualActivityRecord) record));
        }
        if (record instanceof SleepSessionRecord) {
            return t.a(toPlatformSleepSessionRecord((SleepSessionRecord) record));
        }
        if (record instanceof SpeedRecord) {
            return t.a(toPlatformSpeedRecord((SpeedRecord) record));
        }
        if (record instanceof StepsCadenceRecord) {
            return t.a(toPlatformStepsCadenceRecord((StepsCadenceRecord) record));
        }
        if (record instanceof StepsRecord) {
            return t.a(toPlatformStepsRecord((StepsRecord) record));
        }
        if (record instanceof TotalCaloriesBurnedRecord) {
            return t.a(toPlatformTotalCaloriesBurnedRecord((TotalCaloriesBurnedRecord) record));
        }
        if (record instanceof Vo2MaxRecord) {
            return t.a(toPlatformVo2MaxRecord((Vo2MaxRecord) record));
        }
        if (record instanceof WeightRecord) {
            return t.a(toPlatformWeightRecord((WeightRecord) record));
        }
        if (record instanceof WheelchairPushesRecord) {
            return t.a(toPlatformWheelchairPushesRecord((WheelchairPushesRecord) record));
        }
        throw new IllegalArgumentException("Unsupported record " + record);
    }

    @NotNull
    public static final Class<? extends Record> toPlatformRecordClass(@NotNull KClass<? extends androidx.health.connect.client.records.Record> kClass) {
        Intrinsics.checkNotNullParameter(kClass, "<this>");
        Class<? extends Record> platformRecordClassExt13 = toPlatformRecordClassExt13(kClass);
        if (platformRecordClassExt13 != null || (platformRecordClassExt13 = RecordMappingsKt.getSDK_TO_PLATFORM_RECORD_CLASS().get(kClass)) != null) {
            return platformRecordClassExt13;
        }
        throw new IllegalArgumentException("Unsupported record type " + kClass);
    }

    @SuppressLint({"NewApi"})
    private static final Class<? extends Record> toPlatformRecordClassExt13(KClass<? extends androidx.health.connect.client.records.Record> kClass) {
        if (UtilsKt.isAtLeastSdkExtension13()) {
            return RecordMappingsKt.getSDK_TO_PLATFORM_RECORD_CLASS_EXT_13().get(kClass);
        }
        return null;
    }

    private static final Record toPlatformRecordExt13(androidx.health.connect.client.records.Record record) {
        if (!UtilsKt.isAtLeastSdkExtension13()) {
            return null;
        }
        if (record instanceof androidx.health.connect.client.records.PlannedExerciseSessionRecord) {
            return t.a(toPlatformPlannedExerciseSessionRecord((androidx.health.connect.client.records.PlannedExerciseSessionRecord) record));
        }
        if (record instanceof SkinTemperatureRecord) {
            return t.a(toPlatformSkinTemperatureRecord((SkinTemperatureRecord) record));
        }
        return null;
    }

    private static final android.health.connect.datatypes.RespiratoryRateRecord toPlatformRespiratoryRateRecord(RespiratoryRateRecord respiratoryRateRecord) {
        rp.a();
        RespiratoryRateRecord.Builder builderA = qp.a(MetadataConvertersKt.toPlatformMetadata(respiratoryRateRecord.getMetadata()), respiratoryRateRecord.getTime(), respiratoryRateRecord.getRate());
        ZoneOffset zoneOffset = respiratoryRateRecord.getZoneOffset();
        if (zoneOffset != null) {
            builderA.setZoneOffset(zoneOffset);
        }
        android.health.connect.datatypes.RespiratoryRateRecord respiratoryRateRecordBuild = builderA.build();
        Intrinsics.checkNotNullExpressionValue(respiratoryRateRecordBuild, "PlatformRespiratoryRateR…(it) } }\n        .build()");
        return respiratoryRateRecordBuild;
    }

    private static final android.health.connect.datatypes.RestingHeartRateRecord toPlatformRestingHeartRateRecord(RestingHeartRateRecord restingHeartRateRecord) {
        bq.a();
        RestingHeartRateRecord.Builder builderA = aq.a(MetadataConvertersKt.toPlatformMetadata(restingHeartRateRecord.getMetadata()), restingHeartRateRecord.getTime(), restingHeartRateRecord.getBeatsPerMinute());
        ZoneOffset zoneOffset = restingHeartRateRecord.getZoneOffset();
        if (zoneOffset != null) {
            builderA.setZoneOffset(zoneOffset);
        }
        android.health.connect.datatypes.RestingHeartRateRecord restingHeartRateRecordBuild = builderA.build();
        Intrinsics.checkNotNullExpressionValue(restingHeartRateRecordBuild, "PlatformRestingHeartRate…(it) } }\n        .build()");
        return restingHeartRateRecordBuild;
    }

    private static final android.health.connect.datatypes.SexualActivityRecord toPlatformSexualActivityRecord(SexualActivityRecord sexualActivityRecord) {
        eo.a();
        SexualActivityRecord.Builder builderA = co.a(MetadataConvertersKt.toPlatformMetadata(sexualActivityRecord.getMetadata()), sexualActivityRecord.getTime(), IntDefMappingsKt.toPlatformSexualActivityProtectionUsed(sexualActivityRecord.getProtectionUsed()));
        ZoneOffset zoneOffset = sexualActivityRecord.getZoneOffset();
        if (zoneOffset != null) {
            builderA.setZoneOffset(zoneOffset);
        }
        android.health.connect.datatypes.SexualActivityRecord sexualActivityRecordBuild = builderA.build();
        Intrinsics.checkNotNullExpressionValue(sexualActivityRecordBuild, "PlatformSexualActivityRe…(it) } }\n        .build()");
        return sexualActivityRecordBuild;
    }

    @RequiresExtension(extension = 34, version = 13)
    @SuppressLint({"NewApi"})
    private static final android.health.connect.datatypes.SkinTemperatureRecord toPlatformSkinTemperatureRecord(SkinTemperatureRecord skinTemperatureRecord) {
        lq.a();
        SkinTemperatureRecord.Builder builderA = kq.a(MetadataConvertersKt.toPlatformMetadata(skinTemperatureRecord.getMetadata()), skinTemperatureRecord.getStartTime(), skinTemperatureRecord.getEndTime());
        ZoneOffset startZoneOffset = skinTemperatureRecord.getStartZoneOffset();
        if (startZoneOffset != null) {
            builderA.setStartZoneOffset(startZoneOffset);
        }
        ZoneOffset endZoneOffset = skinTemperatureRecord.getEndZoneOffset();
        if (endZoneOffset != null) {
            builderA.setEndZoneOffset(endZoneOffset);
        }
        Temperature baseline = skinTemperatureRecord.getBaseline();
        if (baseline != null) {
            builderA.setBaseline(UnitConvertersKt.toPlatformTemperature(baseline));
        }
        builderA.setMeasurementLocation(IntDefMappingsKt.toPlatformSkinTemperatureMeasurementLocation(skinTemperatureRecord.getMeasurementLocation()));
        List<SkinTemperatureRecord.Delta> deltas = skinTemperatureRecord.getDeltas();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(deltas, 10));
        Iterator<T> it = deltas.iterator();
        while (it.hasNext()) {
            arrayList.add(toPlatformSkinTemperatureRecordDelta((SkinTemperatureRecord.Delta) it.next()));
        }
        builderA.setDeltas(arrayList);
        android.health.connect.datatypes.SkinTemperatureRecord skinTemperatureRecordBuild = builderA.build();
        Intrinsics.checkNotNullExpressionValue(skinTemperatureRecordBuild, "PlatformSkinTemperatureR…       }\n        .build()");
        return skinTemperatureRecordBuild;
    }

    @RequiresExtension(extension = 34, version = 13)
    @SuppressLint({"NewApi"})
    private static final SkinTemperatureRecord.Delta toPlatformSkinTemperatureRecordDelta(SkinTemperatureRecord.Delta delta) {
        pp.a();
        return op.a(UnitConvertersKt.toPlatformTemperatureDelta(delta.getDelta()), delta.getTime());
    }

    private static final android.health.connect.datatypes.SleepSessionRecord toPlatformSleepSessionRecord(SleepSessionRecord sleepSessionRecord) {
        oq.a();
        SleepSessionRecord.Builder builderA = nq.a(MetadataConvertersKt.toPlatformMetadata(sleepSessionRecord.getMetadata()), sleepSessionRecord.getStartTime(), sleepSessionRecord.getEndTime());
        ZoneOffset startZoneOffset = sleepSessionRecord.getStartZoneOffset();
        if (startZoneOffset != null) {
            builderA.setStartZoneOffset(startZoneOffset);
        }
        ZoneOffset endZoneOffset = sleepSessionRecord.getEndZoneOffset();
        if (endZoneOffset != null) {
            builderA.setEndZoneOffset(endZoneOffset);
        }
        String notes = sleepSessionRecord.getNotes();
        if (notes != null) {
            builderA.setNotes(notes);
        }
        String title = sleepSessionRecord.getTitle();
        if (title != null) {
            builderA.setTitle(title);
        }
        List<SleepSessionRecord.Stage> stages = sleepSessionRecord.getStages();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(stages, 10));
        Iterator<T> it = stages.iterator();
        while (it.hasNext()) {
            arrayList.add(toPlatformSleepSessionStage((SleepSessionRecord.Stage) it.next()));
        }
        builderA.setStages(arrayList);
        android.health.connect.datatypes.SleepSessionRecord sleepSessionRecordBuild = builderA.build();
        Intrinsics.checkNotNullExpressionValue(sleepSessionRecordBuild, "PlatformSleepSessionReco…       }\n        .build()");
        return sleepSessionRecordBuild;
    }

    private static final SleepSessionRecord.Stage toPlatformSleepSessionStage(SleepSessionRecord.Stage stage) {
        yn.a();
        return xn.a(stage.getStartTime(), stage.getEndTime(), IntDefMappingsKt.toPlatformSleepStageType(stage.getStage()));
    }

    private static final android.health.connect.datatypes.SpeedRecord toPlatformSpeedRecord(SpeedRecord speedRecord) {
        android.health.connect.datatypes.Metadata platformMetadata = MetadataConvertersKt.toPlatformMetadata(speedRecord.getMetadata());
        Instant startTime = speedRecord.getStartTime();
        Instant endTime = speedRecord.getEndTime();
        List<SpeedRecord.Sample> samples = speedRecord.getSamples();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(samples, 10));
        Iterator<T> it = samples.iterator();
        while (it.hasNext()) {
            arrayList.add(toPlatformSpeedRecordSample((SpeedRecord.Sample) it.next()));
        }
        SpeedRecord.Builder builderA = qq.a(platformMetadata, startTime, endTime, arrayList);
        ZoneOffset startZoneOffset = speedRecord.getStartZoneOffset();
        if (startZoneOffset != null) {
            builderA.setStartZoneOffset(startZoneOffset);
        }
        ZoneOffset endZoneOffset = speedRecord.getEndZoneOffset();
        if (endZoneOffset != null) {
            builderA.setEndZoneOffset(endZoneOffset);
        }
        android.health.connect.datatypes.SpeedRecord speedRecordBuild = builderA.build();
        Intrinsics.checkNotNullExpressionValue(speedRecordBuild, "PlatformSpeedRecordBuild…       }\n        .build()");
        return speedRecordBuild;
    }

    private static final SpeedRecord.SpeedRecordSample toPlatformSpeedRecordSample(SpeedRecord.Sample sample) {
        nm.a();
        return mm.a(UnitConvertersKt.toPlatformVelocity(sample.getSpeed()), sample.getTime());
    }

    private static final android.health.connect.datatypes.StepsCadenceRecord toPlatformStepsCadenceRecord(StepsCadenceRecord stepsCadenceRecord) {
        android.health.connect.datatypes.Metadata platformMetadata = MetadataConvertersKt.toPlatformMetadata(stepsCadenceRecord.getMetadata());
        Instant startTime = stepsCadenceRecord.getStartTime();
        Instant endTime = stepsCadenceRecord.getEndTime();
        List<StepsCadenceRecord.Sample> samples = stepsCadenceRecord.getSamples();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(samples, 10));
        Iterator<T> it = samples.iterator();
        while (it.hasNext()) {
            arrayList.add(toPlatformStepsCadenceSample((StepsCadenceRecord.Sample) it.next()));
        }
        StepsCadenceRecord.Builder builderA = mq.a(platformMetadata, startTime, endTime, arrayList);
        ZoneOffset startZoneOffset = stepsCadenceRecord.getStartZoneOffset();
        if (startZoneOffset != null) {
            builderA.setStartZoneOffset(startZoneOffset);
        }
        ZoneOffset endZoneOffset = stepsCadenceRecord.getEndZoneOffset();
        if (endZoneOffset != null) {
            builderA.setEndZoneOffset(endZoneOffset);
        }
        android.health.connect.datatypes.StepsCadenceRecord stepsCadenceRecordBuild = builderA.build();
        Intrinsics.checkNotNullExpressionValue(stepsCadenceRecordBuild, "PlatformStepsCadenceReco…       }\n        .build()");
        return stepsCadenceRecordBuild;
    }

    private static final StepsCadenceRecord.StepsCadenceRecordSample toPlatformStepsCadenceSample(StepsCadenceRecord.Sample sample) {
        pm.a();
        return om.a(sample.getRate(), sample.getTime());
    }

    private static final android.health.connect.datatypes.StepsRecord toPlatformStepsRecord(StepsRecord stepsRecord) {
        ro.a();
        StepsRecord.Builder builderA = qo.a(MetadataConvertersKt.toPlatformMetadata(stepsRecord.getMetadata()), stepsRecord.getStartTime(), stepsRecord.getEndTime(), stepsRecord.getCount());
        ZoneOffset startZoneOffset = stepsRecord.getStartZoneOffset();
        if (startZoneOffset != null) {
            builderA.setStartZoneOffset(startZoneOffset);
        }
        ZoneOffset endZoneOffset = stepsRecord.getEndZoneOffset();
        if (endZoneOffset != null) {
            builderA.setEndZoneOffset(endZoneOffset);
        }
        android.health.connect.datatypes.StepsRecord stepsRecordBuild = builderA.build();
        Intrinsics.checkNotNullExpressionValue(stepsRecordBuild, "PlatformStepsRecordBuild…       }\n        .build()");
        return stepsRecordBuild;
    }

    private static final android.health.connect.datatypes.TotalCaloriesBurnedRecord toPlatformTotalCaloriesBurnedRecord(TotalCaloriesBurnedRecord totalCaloriesBurnedRecord) {
        dq.a();
        TotalCaloriesBurnedRecord.Builder builderA = cq.a(MetadataConvertersKt.toPlatformMetadata(totalCaloriesBurnedRecord.getMetadata()), totalCaloriesBurnedRecord.getStartTime(), totalCaloriesBurnedRecord.getEndTime(), UnitConvertersKt.toPlatformEnergy(totalCaloriesBurnedRecord.getEnergy()));
        ZoneOffset startZoneOffset = totalCaloriesBurnedRecord.getStartZoneOffset();
        if (startZoneOffset != null) {
            builderA.setStartZoneOffset(startZoneOffset);
        }
        ZoneOffset endZoneOffset = totalCaloriesBurnedRecord.getEndZoneOffset();
        if (endZoneOffset != null) {
            builderA.setEndZoneOffset(endZoneOffset);
        }
        android.health.connect.datatypes.TotalCaloriesBurnedRecord totalCaloriesBurnedRecordBuild = builderA.build();
        Intrinsics.checkNotNullExpressionValue(totalCaloriesBurnedRecordBuild, "PlatformTotalCaloriesBur…       }\n        .build()");
        return totalCaloriesBurnedRecordBuild;
    }

    private static final android.health.connect.datatypes.Vo2MaxRecord toPlatformVo2MaxRecord(Vo2MaxRecord vo2MaxRecord) {
        bo.a();
        Vo2MaxRecord.Builder builderA = ao.a(MetadataConvertersKt.toPlatformMetadata(vo2MaxRecord.getMetadata()), vo2MaxRecord.getTime(), IntDefMappingsKt.toPlatformVo2MaxMeasurementMethod(vo2MaxRecord.getMeasurementMethod()), vo2MaxRecord.getVo2MillilitersPerMinuteKilogram());
        ZoneOffset zoneOffset = vo2MaxRecord.getZoneOffset();
        if (zoneOffset != null) {
            builderA.setZoneOffset(zoneOffset);
        }
        android.health.connect.datatypes.Vo2MaxRecord vo2MaxRecordBuild = builderA.build();
        Intrinsics.checkNotNullExpressionValue(vo2MaxRecordBuild, "PlatformVo2MaxRecordBuil…(it) } }\n        .build()");
        return vo2MaxRecordBuild;
    }

    private static final android.health.connect.datatypes.WeightRecord toPlatformWeightRecord(WeightRecord weightRecord) {
        jm.a();
        WeightRecord.Builder builderA = im.a(MetadataConvertersKt.toPlatformMetadata(weightRecord.getMetadata()), weightRecord.getTime(), UnitConvertersKt.toPlatformMass(weightRecord.getWeight()));
        ZoneOffset zoneOffset = weightRecord.getZoneOffset();
        if (zoneOffset != null) {
            builderA.setZoneOffset(zoneOffset);
        }
        android.health.connect.datatypes.WeightRecord weightRecordBuild = builderA.build();
        Intrinsics.checkNotNullExpressionValue(weightRecordBuild, "PlatformWeightRecordBuil…(it) } }\n        .build()");
        return weightRecordBuild;
    }

    private static final android.health.connect.datatypes.WheelchairPushesRecord toPlatformWheelchairPushesRecord(WheelchairPushesRecord wheelchairPushesRecord) {
        lp.a();
        WheelchairPushesRecord.Builder builderA = kp.a(MetadataConvertersKt.toPlatformMetadata(wheelchairPushesRecord.getMetadata()), wheelchairPushesRecord.getStartTime(), wheelchairPushesRecord.getEndTime(), wheelchairPushesRecord.getCount());
        ZoneOffset startZoneOffset = wheelchairPushesRecord.getStartZoneOffset();
        if (startZoneOffset != null) {
            builderA.setStartZoneOffset(startZoneOffset);
        }
        ZoneOffset endZoneOffset = wheelchairPushesRecord.getEndZoneOffset();
        if (endZoneOffset != null) {
            builderA.setEndZoneOffset(endZoneOffset);
        }
        android.health.connect.datatypes.WheelchairPushesRecord wheelchairPushesRecordBuild = builderA.build();
        Intrinsics.checkNotNullExpressionValue(wheelchairPushesRecordBuild, "PlatformWheelchairPushes…       }\n        .build()");
        return wheelchairPushesRecordBuild;
    }

    private static final androidx.health.connect.client.records.ActiveCaloriesBurnedRecord toSdkActiveCaloriesBurnedRecord(ActiveCaloriesBurnedRecord activeCaloriesBurnedRecord) {
        Instant startTime = activeCaloriesBurnedRecord.getStartTime();
        Intrinsics.checkNotNullExpressionValue(startTime, "startTime");
        ZoneOffset startZoneOffset = activeCaloriesBurnedRecord.getStartZoneOffset();
        Instant endTime = activeCaloriesBurnedRecord.getEndTime();
        Intrinsics.checkNotNullExpressionValue(endTime, "endTime");
        ZoneOffset endZoneOffset = activeCaloriesBurnedRecord.getEndZoneOffset();
        android.health.connect.datatypes.units.Energy energy = activeCaloriesBurnedRecord.getEnergy();
        Intrinsics.checkNotNullExpressionValue(energy, "energy");
        Energy sdkEnergy = UnitConvertersKt.toSdkEnergy(energy);
        android.health.connect.datatypes.Metadata metadata = activeCaloriesBurnedRecord.getMetadata();
        Intrinsics.checkNotNullExpressionValue(metadata, "metadata");
        return new androidx.health.connect.client.records.ActiveCaloriesBurnedRecord(startTime, startZoneOffset, endTime, endZoneOffset, sdkEnergy, MetadataConvertersKt.toSdkMetadata(metadata));
    }

    private static final androidx.health.connect.client.records.BasalBodyTemperatureRecord toSdkBasalBodyTemperatureRecord(BasalBodyTemperatureRecord basalBodyTemperatureRecord) {
        Instant time = basalBodyTemperatureRecord.getTime();
        ZoneOffset zoneOffset = basalBodyTemperatureRecord.getZoneOffset();
        android.health.connect.datatypes.units.Temperature temperature = basalBodyTemperatureRecord.getTemperature();
        Intrinsics.checkNotNullExpressionValue(temperature, "temperature");
        Temperature sdkTemperature = UnitConvertersKt.toSdkTemperature(temperature);
        int measurementLocation = basalBodyTemperatureRecord.getMeasurementLocation();
        android.health.connect.datatypes.Metadata metadata = basalBodyTemperatureRecord.getMetadata();
        Intrinsics.checkNotNullExpressionValue(metadata, "metadata");
        androidx.health.connect.client.records.metadata.Metadata sdkMetadata = MetadataConvertersKt.toSdkMetadata(metadata);
        Intrinsics.checkNotNullExpressionValue(time, "time");
        return new androidx.health.connect.client.records.BasalBodyTemperatureRecord(time, zoneOffset, sdkMetadata, sdkTemperature, measurementLocation);
    }

    private static final androidx.health.connect.client.records.BasalMetabolicRateRecord toSdkBasalMetabolicRateRecord(BasalMetabolicRateRecord basalMetabolicRateRecord) {
        Instant time = basalMetabolicRateRecord.getTime();
        Intrinsics.checkNotNullExpressionValue(time, "time");
        ZoneOffset zoneOffset = basalMetabolicRateRecord.getZoneOffset();
        Power basalMetabolicRate = basalMetabolicRateRecord.getBasalMetabolicRate();
        Intrinsics.checkNotNullExpressionValue(basalMetabolicRate, "basalMetabolicRate");
        androidx.health.connect.client.units.Power sdkPower = UnitConvertersKt.toSdkPower(basalMetabolicRate);
        android.health.connect.datatypes.Metadata metadata = basalMetabolicRateRecord.getMetadata();
        Intrinsics.checkNotNullExpressionValue(metadata, "metadata");
        return new androidx.health.connect.client.records.BasalMetabolicRateRecord(time, zoneOffset, sdkPower, MetadataConvertersKt.toSdkMetadata(metadata));
    }

    private static final androidx.health.connect.client.records.BloodGlucoseRecord toSdkBloodGlucoseRecord(BloodGlucoseRecord bloodGlucoseRecord) {
        Instant time = bloodGlucoseRecord.getTime();
        ZoneOffset zoneOffset = bloodGlucoseRecord.getZoneOffset();
        BloodGlucose level = bloodGlucoseRecord.getLevel();
        Intrinsics.checkNotNullExpressionValue(level, "level");
        androidx.health.connect.client.units.BloodGlucose sdkBloodGlucose = UnitConvertersKt.toSdkBloodGlucose(level);
        int sdkBloodGlucoseSpecimenSource = IntDefMappingsKt.toSdkBloodGlucoseSpecimenSource(bloodGlucoseRecord.getSpecimenSource());
        int sdkMealType = IntDefMappingsKt.toSdkMealType(bloodGlucoseRecord.getMealType());
        int sdkRelationToMeal = IntDefMappingsKt.toSdkRelationToMeal(bloodGlucoseRecord.getRelationToMeal());
        android.health.connect.datatypes.Metadata metadata = bloodGlucoseRecord.getMetadata();
        Intrinsics.checkNotNullExpressionValue(metadata, "metadata");
        androidx.health.connect.client.records.metadata.Metadata sdkMetadata = MetadataConvertersKt.toSdkMetadata(metadata);
        Intrinsics.checkNotNullExpressionValue(time, "time");
        return new androidx.health.connect.client.records.BloodGlucoseRecord(time, zoneOffset, sdkMetadata, sdkBloodGlucose, sdkBloodGlucoseSpecimenSource, sdkMealType, sdkRelationToMeal);
    }

    private static final androidx.health.connect.client.records.BloodPressureRecord toSdkBloodPressureRecord(BloodPressureRecord bloodPressureRecord) {
        Instant time = bloodPressureRecord.getTime();
        ZoneOffset zoneOffset = bloodPressureRecord.getZoneOffset();
        Pressure systolic = bloodPressureRecord.getSystolic();
        Intrinsics.checkNotNullExpressionValue(systolic, "systolic");
        androidx.health.connect.client.units.Pressure sdkPressure = UnitConvertersKt.toSdkPressure(systolic);
        Pressure diastolic = bloodPressureRecord.getDiastolic();
        Intrinsics.checkNotNullExpressionValue(diastolic, "diastolic");
        androidx.health.connect.client.units.Pressure sdkPressure2 = UnitConvertersKt.toSdkPressure(diastolic);
        int sdkBloodPressureBodyPosition = IntDefMappingsKt.toSdkBloodPressureBodyPosition(bloodPressureRecord.getBodyPosition());
        int sdkBloodPressureMeasurementLocation = IntDefMappingsKt.toSdkBloodPressureMeasurementLocation(bloodPressureRecord.getMeasurementLocation());
        android.health.connect.datatypes.Metadata metadata = bloodPressureRecord.getMetadata();
        Intrinsics.checkNotNullExpressionValue(metadata, "metadata");
        androidx.health.connect.client.records.metadata.Metadata sdkMetadata = MetadataConvertersKt.toSdkMetadata(metadata);
        Intrinsics.checkNotNullExpressionValue(time, "time");
        return new androidx.health.connect.client.records.BloodPressureRecord(time, zoneOffset, sdkMetadata, sdkPressure, sdkPressure2, sdkBloodPressureBodyPosition, sdkBloodPressureMeasurementLocation);
    }

    private static final androidx.health.connect.client.records.BodyFatRecord toSdkBodyFatRecord(BodyFatRecord bodyFatRecord) {
        Instant time = bodyFatRecord.getTime();
        Intrinsics.checkNotNullExpressionValue(time, "time");
        ZoneOffset zoneOffset = bodyFatRecord.getZoneOffset();
        Percentage percentage = bodyFatRecord.getPercentage();
        Intrinsics.checkNotNullExpressionValue(percentage, "percentage");
        androidx.health.connect.client.units.Percentage sdkPercentage = UnitConvertersKt.toSdkPercentage(percentage);
        android.health.connect.datatypes.Metadata metadata = bodyFatRecord.getMetadata();
        Intrinsics.checkNotNullExpressionValue(metadata, "metadata");
        return new androidx.health.connect.client.records.BodyFatRecord(time, zoneOffset, sdkPercentage, MetadataConvertersKt.toSdkMetadata(metadata));
    }

    private static final androidx.health.connect.client.records.BodyTemperatureRecord toSdkBodyTemperatureRecord(BodyTemperatureRecord bodyTemperatureRecord) {
        Instant time = bodyTemperatureRecord.getTime();
        ZoneOffset zoneOffset = bodyTemperatureRecord.getZoneOffset();
        android.health.connect.datatypes.units.Temperature temperature = bodyTemperatureRecord.getTemperature();
        Intrinsics.checkNotNullExpressionValue(temperature, "temperature");
        Temperature sdkTemperature = UnitConvertersKt.toSdkTemperature(temperature);
        int sdkBodyTemperatureMeasurementLocation = IntDefMappingsKt.toSdkBodyTemperatureMeasurementLocation(bodyTemperatureRecord.getMeasurementLocation());
        android.health.connect.datatypes.Metadata metadata = bodyTemperatureRecord.getMetadata();
        Intrinsics.checkNotNullExpressionValue(metadata, "metadata");
        androidx.health.connect.client.records.metadata.Metadata sdkMetadata = MetadataConvertersKt.toSdkMetadata(metadata);
        Intrinsics.checkNotNullExpressionValue(time, "time");
        return new androidx.health.connect.client.records.BodyTemperatureRecord(time, zoneOffset, sdkMetadata, sdkTemperature, sdkBodyTemperatureMeasurementLocation);
    }

    private static final androidx.health.connect.client.records.BodyWaterMassRecord toSdkBodyWaterMassRecord(BodyWaterMassRecord bodyWaterMassRecord) {
        Instant time = bodyWaterMassRecord.getTime();
        Intrinsics.checkNotNullExpressionValue(time, "time");
        ZoneOffset zoneOffset = bodyWaterMassRecord.getZoneOffset();
        android.health.connect.datatypes.units.Mass bodyWaterMass = bodyWaterMassRecord.getBodyWaterMass();
        Intrinsics.checkNotNullExpressionValue(bodyWaterMass, "bodyWaterMass");
        Mass sdkMass = UnitConvertersKt.toSdkMass(bodyWaterMass);
        android.health.connect.datatypes.Metadata metadata = bodyWaterMassRecord.getMetadata();
        Intrinsics.checkNotNullExpressionValue(metadata, "metadata");
        return new androidx.health.connect.client.records.BodyWaterMassRecord(time, zoneOffset, sdkMass, MetadataConvertersKt.toSdkMetadata(metadata));
    }

    private static final androidx.health.connect.client.records.BoneMassRecord toSdkBoneMassRecord(BoneMassRecord boneMassRecord) {
        Instant time = boneMassRecord.getTime();
        Intrinsics.checkNotNullExpressionValue(time, "time");
        ZoneOffset zoneOffset = boneMassRecord.getZoneOffset();
        android.health.connect.datatypes.units.Mass mass = boneMassRecord.getMass();
        Intrinsics.checkNotNullExpressionValue(mass, "mass");
        Mass sdkMass = UnitConvertersKt.toSdkMass(mass);
        android.health.connect.datatypes.Metadata metadata = boneMassRecord.getMetadata();
        Intrinsics.checkNotNullExpressionValue(metadata, "metadata");
        return new androidx.health.connect.client.records.BoneMassRecord(time, zoneOffset, sdkMass, MetadataConvertersKt.toSdkMetadata(metadata));
    }

    private static final androidx.health.connect.client.records.CervicalMucusRecord toSdkCervicalMucusRecord(CervicalMucusRecord cervicalMucusRecord) {
        Instant time = cervicalMucusRecord.getTime();
        ZoneOffset zoneOffset = cervicalMucusRecord.getZoneOffset();
        int sdkCervicalMucusAppearance = IntDefMappingsKt.toSdkCervicalMucusAppearance(cervicalMucusRecord.getAppearance());
        int sdkCervicalMucusSensation = IntDefMappingsKt.toSdkCervicalMucusSensation(cervicalMucusRecord.getSensation());
        android.health.connect.datatypes.Metadata metadata = cervicalMucusRecord.getMetadata();
        Intrinsics.checkNotNullExpressionValue(metadata, "metadata");
        androidx.health.connect.client.records.metadata.Metadata sdkMetadata = MetadataConvertersKt.toSdkMetadata(metadata);
        Intrinsics.checkNotNullExpressionValue(time, "time");
        return new androidx.health.connect.client.records.CervicalMucusRecord(time, zoneOffset, sdkMetadata, sdkCervicalMucusAppearance, sdkCervicalMucusSensation);
    }

    private static final androidx.health.connect.client.records.CyclingPedalingCadenceRecord toSdkCyclingPedalingCadenceRecord(android.health.connect.datatypes.CyclingPedalingCadenceRecord cyclingPedalingCadenceRecord) {
        Instant startTime = cyclingPedalingCadenceRecord.getStartTime();
        Intrinsics.checkNotNullExpressionValue(startTime, "startTime");
        ZoneOffset startZoneOffset = cyclingPedalingCadenceRecord.getStartZoneOffset();
        Instant endTime = cyclingPedalingCadenceRecord.getEndTime();
        Intrinsics.checkNotNullExpressionValue(endTime, "endTime");
        ZoneOffset endZoneOffset = cyclingPedalingCadenceRecord.getEndZoneOffset();
        List samples = cyclingPedalingCadenceRecord.getSamples();
        Intrinsics.checkNotNullExpressionValue(samples, "samples");
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(samples, 10));
        Iterator it = samples.iterator();
        while (it.hasNext()) {
            CyclingPedalingCadenceRecord.CyclingPedalingCadenceRecordSample it2 = h8.a(it.next());
            Intrinsics.checkNotNullExpressionValue(it2, "it");
            arrayList.add(toSdkCyclingPedalingCadenceSample(it2));
        }
        List listSortedWith = CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: androidx.health.connect.client.impl.platform.records.RecordConvertersKt$toSdkCyclingPedalingCadenceRecord$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(((CyclingPedalingCadenceRecord.Sample) t).getTime(), ((CyclingPedalingCadenceRecord.Sample) t2).getTime());
            }
        });
        android.health.connect.datatypes.Metadata metadata = cyclingPedalingCadenceRecord.getMetadata();
        Intrinsics.checkNotNullExpressionValue(metadata, "metadata");
        return new androidx.health.connect.client.records.CyclingPedalingCadenceRecord(startTime, startZoneOffset, endTime, endZoneOffset, listSortedWith, MetadataConvertersKt.toSdkMetadata(metadata));
    }

    private static final CyclingPedalingCadenceRecord.Sample toSdkCyclingPedalingCadenceSample(CyclingPedalingCadenceRecord.CyclingPedalingCadenceRecordSample cyclingPedalingCadenceRecordSample) {
        Instant time = cyclingPedalingCadenceRecordSample.getTime();
        Intrinsics.checkNotNullExpressionValue(time, "time");
        return new CyclingPedalingCadenceRecord.Sample(time, cyclingPedalingCadenceRecordSample.getRevolutionsPerMinute());
    }

    private static final androidx.health.connect.client.records.DistanceRecord toSdkDistanceRecord(DistanceRecord distanceRecord) {
        Instant startTime = distanceRecord.getStartTime();
        Intrinsics.checkNotNullExpressionValue(startTime, "startTime");
        ZoneOffset startZoneOffset = distanceRecord.getStartZoneOffset();
        Instant endTime = distanceRecord.getEndTime();
        Intrinsics.checkNotNullExpressionValue(endTime, "endTime");
        ZoneOffset endZoneOffset = distanceRecord.getEndZoneOffset();
        android.health.connect.datatypes.units.Length distance = distanceRecord.getDistance();
        Intrinsics.checkNotNullExpressionValue(distance, "distance");
        Length sdkLength = UnitConvertersKt.toSdkLength(distance);
        android.health.connect.datatypes.Metadata metadata = distanceRecord.getMetadata();
        Intrinsics.checkNotNullExpressionValue(metadata, "metadata");
        return new androidx.health.connect.client.records.DistanceRecord(startTime, startZoneOffset, endTime, endZoneOffset, sdkLength, MetadataConvertersKt.toSdkMetadata(metadata));
    }

    private static final androidx.health.connect.client.records.ElevationGainedRecord toSdkElevationGainedRecord(ElevationGainedRecord elevationGainedRecord) {
        Instant startTime = elevationGainedRecord.getStartTime();
        Intrinsics.checkNotNullExpressionValue(startTime, "startTime");
        ZoneOffset startZoneOffset = elevationGainedRecord.getStartZoneOffset();
        Instant endTime = elevationGainedRecord.getEndTime();
        Intrinsics.checkNotNullExpressionValue(endTime, "endTime");
        ZoneOffset endZoneOffset = elevationGainedRecord.getEndZoneOffset();
        android.health.connect.datatypes.units.Length elevation = elevationGainedRecord.getElevation();
        Intrinsics.checkNotNullExpressionValue(elevation, "elevation");
        Length sdkLength = UnitConvertersKt.toSdkLength(elevation);
        android.health.connect.datatypes.Metadata metadata = elevationGainedRecord.getMetadata();
        Intrinsics.checkNotNullExpressionValue(metadata, "metadata");
        return new androidx.health.connect.client.records.ElevationGainedRecord(startTime, startZoneOffset, endTime, endZoneOffset, sdkLength, MetadataConvertersKt.toSdkMetadata(metadata));
    }

    @SuppressLint({"NewApi"})
    @NotNull
    public static final androidx.health.connect.client.records.ExerciseCompletionGoal toSdkExerciseCompletionGoal(@NotNull android.health.connect.datatypes.ExerciseCompletionGoal exerciseCompletionGoal) {
        Intrinsics.checkNotNullParameter(exerciseCompletionGoal, "<this>");
        if (pk.a(exerciseCompletionGoal)) {
            android.health.connect.datatypes.units.Length distance = bl.a(exerciseCompletionGoal).getDistance();
            Intrinsics.checkNotNullExpressionValue(distance, "distance");
            return new ExerciseCompletionGoal.DistanceGoal(UnitConvertersKt.toSdkLength(distance));
        }
        if (il.a(exerciseCompletionGoal)) {
            android.health.connect.datatypes.units.Length distance2 = jl.a(exerciseCompletionGoal).getDistance();
            Intrinsics.checkNotNullExpressionValue(distance2, "distance");
            Length sdkLength = UnitConvertersKt.toSdkLength(distance2);
            Duration duration = jl.a(exerciseCompletionGoal).getDuration();
            Intrinsics.checkNotNullExpressionValue(duration, "duration");
            return new ExerciseCompletionGoal.DistanceAndDurationGoal(sdkLength, duration);
        }
        if (ol.a(exerciseCompletionGoal)) {
            return new ExerciseCompletionGoal.StepsGoal(pl.a(exerciseCompletionGoal).getSteps());
        }
        if (rk.a(exerciseCompletionGoal)) {
            Duration duration2 = sk.a(exerciseCompletionGoal).getDuration();
            Intrinsics.checkNotNullExpressionValue(duration2, "duration");
            return new ExerciseCompletionGoal.DurationGoal(duration2);
        }
        if (uk.a(exerciseCompletionGoal)) {
            return new ExerciseCompletionGoal.RepetitionsGoal(vk.a(exerciseCompletionGoal).getRepetitions());
        }
        if (xk.a(exerciseCompletionGoal)) {
            android.health.connect.datatypes.units.Energy totalCalories = yk.a(exerciseCompletionGoal).getTotalCalories();
            Intrinsics.checkNotNullExpressionValue(totalCalories, "totalCalories");
            return new ExerciseCompletionGoal.TotalCaloriesBurnedGoal(UnitConvertersKt.toSdkEnergy(totalCalories));
        }
        if (cl.a(exerciseCompletionGoal)) {
            android.health.connect.datatypes.units.Energy activeCalories = dl.a(exerciseCompletionGoal).getActiveCalories();
            Intrinsics.checkNotNullExpressionValue(activeCalories, "activeCalories");
            return new ExerciseCompletionGoal.ActiveCaloriesBurnedGoal(UnitConvertersKt.toSdkEnergy(activeCalories));
        }
        if (fl.a(exerciseCompletionGoal)) {
            return ExerciseCompletionGoal.UnknownGoal.a;
        }
        if (gl.a(exerciseCompletionGoal)) {
            return ExerciseCompletionGoal.ManualCompletion.a;
        }
        throw new IllegalArgumentException("Unsupported exercise completion goal " + exerciseCompletionGoal);
    }

    @NotNull
    public static final androidx.health.connect.client.records.ExerciseLap toSdkExerciseLap(@NotNull ExerciseLap exerciseLap) {
        Intrinsics.checkNotNullParameter(exerciseLap, "<this>");
        Instant startTime = exerciseLap.getStartTime();
        Intrinsics.checkNotNullExpressionValue(startTime, "startTime");
        Instant endTime = exerciseLap.getEndTime();
        Intrinsics.checkNotNullExpressionValue(endTime, "endTime");
        android.health.connect.datatypes.units.Length length = exerciseLap.getLength();
        return new androidx.health.connect.client.records.ExerciseLap(startTime, endTime, length != null ? UnitConvertersKt.toSdkLength(length) : null);
    }

    @SuppressLint({"NewApi"})
    @NotNull
    public static final ExercisePerformanceTarget toSdkExercisePerformanceTarget(@NotNull ExercisePerformanceGoal exercisePerformanceGoal) {
        Intrinsics.checkNotNullParameter(exercisePerformanceGoal, "<this>");
        if (v1.a(exercisePerformanceGoal)) {
            Power minPower = e2.a(exercisePerformanceGoal).getMinPower();
            Intrinsics.checkNotNullExpressionValue(minPower, "minPower");
            androidx.health.connect.client.units.Power sdkPower = UnitConvertersKt.toSdkPower(minPower);
            Power maxPower = e2.a(exercisePerformanceGoal).getMaxPower();
            Intrinsics.checkNotNullExpressionValue(maxPower, "maxPower");
            return new ExercisePerformanceTarget.PowerTarget(sdkPower, UnitConvertersKt.toSdkPower(maxPower));
        }
        if (r2.a(exercisePerformanceGoal)) {
            Velocity minSpeed = s2.a(exercisePerformanceGoal).getMinSpeed();
            Intrinsics.checkNotNullExpressionValue(minSpeed, "minSpeed");
            androidx.health.connect.client.units.Velocity sdkVelocity = UnitConvertersKt.toSdkVelocity(minSpeed);
            Velocity maxSpeed = s2.a(exercisePerformanceGoal).getMaxSpeed();
            Intrinsics.checkNotNullExpressionValue(maxSpeed, "maxSpeed");
            return new ExercisePerformanceTarget.SpeedTarget(sdkVelocity, UnitConvertersKt.toSdkVelocity(maxSpeed));
        }
        if (w1.a(exercisePerformanceGoal)) {
            return new ExercisePerformanceTarget.CadenceTarget(x1.a(exercisePerformanceGoal).getMinRpm(), x1.a(exercisePerformanceGoal).getMaxRpm());
        }
        if (a2.a(exercisePerformanceGoal)) {
            return new ExercisePerformanceTarget.HeartRateTarget(b2.a(exercisePerformanceGoal).getMinBpm(), b2.a(exercisePerformanceGoal).getMaxBpm());
        }
        if (g2.a(exercisePerformanceGoal)) {
            android.health.connect.datatypes.units.Mass mass = h2.a(exercisePerformanceGoal).getMass();
            Intrinsics.checkNotNullExpressionValue(mass, "mass");
            return new ExercisePerformanceTarget.WeightTarget(UnitConvertersKt.toSdkMass(mass));
        }
        if (j2.a(exercisePerformanceGoal)) {
            return new ExercisePerformanceTarget.RateOfPerceivedExertionTarget(k2.a(exercisePerformanceGoal).getRpe());
        }
        if (m2.a(exercisePerformanceGoal)) {
            return ExercisePerformanceTarget.AmrapTarget.a;
        }
        if (n2.a(exercisePerformanceGoal)) {
            return ExercisePerformanceTarget.UnknownTarget.a;
        }
        throw new IllegalArgumentException("Unsupported exercise performance target " + exercisePerformanceGoal);
    }

    @NotNull
    public static final androidx.health.connect.client.records.ExerciseRoute toSdkExerciseRoute(@NotNull android.health.connect.datatypes.ExerciseRoute exerciseRoute) {
        Length sdkLength;
        Length sdkLength2;
        Length sdkLength3;
        Intrinsics.checkNotNullParameter(exerciseRoute, "<this>");
        List routeLocations = exerciseRoute.getRouteLocations();
        Intrinsics.checkNotNullExpressionValue(routeLocations, "routeLocations");
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(routeLocations, 10));
        Iterator it = routeLocations.iterator();
        while (it.hasNext()) {
            ExerciseRoute.Location locationA = rf.a(it.next());
            Instant time = locationA.getTime();
            Intrinsics.checkNotNullExpressionValue(time, "value.time");
            double latitude = locationA.getLatitude();
            double longitude = locationA.getLongitude();
            android.health.connect.datatypes.units.Length horizontalAccuracy = locationA.getHorizontalAccuracy();
            if (horizontalAccuracy != null) {
                Intrinsics.checkNotNullExpressionValue(horizontalAccuracy, "horizontalAccuracy");
                sdkLength = UnitConvertersKt.toSdkLength(horizontalAccuracy);
            } else {
                sdkLength = null;
            }
            android.health.connect.datatypes.units.Length verticalAccuracy = locationA.getVerticalAccuracy();
            if (verticalAccuracy != null) {
                Intrinsics.checkNotNullExpressionValue(verticalAccuracy, "verticalAccuracy");
                sdkLength2 = UnitConvertersKt.toSdkLength(verticalAccuracy);
            } else {
                sdkLength2 = null;
            }
            android.health.connect.datatypes.units.Length altitude = locationA.getAltitude();
            if (altitude != null) {
                Intrinsics.checkNotNullExpressionValue(altitude, "altitude");
                sdkLength3 = UnitConvertersKt.toSdkLength(altitude);
            } else {
                sdkLength3 = null;
            }
            arrayList.add(new ExerciseRoute.Location(time, latitude, longitude, sdkLength, sdkLength2, sdkLength3));
        }
        return new androidx.health.connect.client.records.ExerciseRoute(arrayList);
    }

    @NotNull
    public static final androidx.health.connect.client.records.ExerciseSegment toSdkExerciseSegment(@NotNull ExerciseSegment exerciseSegment) {
        Intrinsics.checkNotNullParameter(exerciseSegment, "<this>");
        Instant startTime = exerciseSegment.getStartTime();
        Intrinsics.checkNotNullExpressionValue(startTime, "startTime");
        Instant endTime = exerciseSegment.getEndTime();
        Intrinsics.checkNotNullExpressionValue(endTime, "endTime");
        return new androidx.health.connect.client.records.ExerciseSegment(startTime, endTime, IntDefMappingsKt.toSdkExerciseSegmentType(exerciseSegment.getSegmentType()), exerciseSegment.getRepetitionsCount());
    }

    @SuppressLint({"NewApi"})
    private static final androidx.health.connect.client.records.ExerciseSessionRecord toSdkExerciseSessionRecord(ExerciseSessionRecord exerciseSessionRecord) {
        ExerciseRouteResult consentRequired;
        Instant startTime = exerciseSessionRecord.getStartTime();
        ZoneOffset startZoneOffset = exerciseSessionRecord.getStartZoneOffset();
        Instant endTime = exerciseSessionRecord.getEndTime();
        ZoneOffset endZoneOffset = exerciseSessionRecord.getEndZoneOffset();
        int sdkExerciseSessionType = IntDefMappingsKt.toSdkExerciseSessionType(exerciseSessionRecord.getExerciseType());
        CharSequence title = exerciseSessionRecord.getTitle();
        String string = title != null ? title.toString() : null;
        CharSequence notes = exerciseSessionRecord.getNotes();
        String string2 = notes != null ? notes.toString() : null;
        List laps = exerciseSessionRecord.getLaps();
        Intrinsics.checkNotNullExpressionValue(laps, "laps");
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(laps, 10));
        Iterator it = laps.iterator();
        while (it.hasNext()) {
            ExerciseLap it2 = ve.a(it.next());
            Intrinsics.checkNotNullExpressionValue(it2, "it");
            arrayList.add(toSdkExerciseLap(it2));
        }
        List listSortedWith = CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: androidx.health.connect.client.impl.platform.records.RecordConvertersKt$toSdkExerciseSessionRecord$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(((androidx.health.connect.client.records.ExerciseLap) t).getStartTime(), ((androidx.health.connect.client.records.ExerciseLap) t2).getStartTime());
            }
        });
        List segments = exerciseSessionRecord.getSegments();
        Intrinsics.checkNotNullExpressionValue(segments, "segments");
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(segments, 10));
        Iterator it3 = segments.iterator();
        while (it3.hasNext()) {
            ExerciseSegment it4 = ie.a(it3.next());
            Intrinsics.checkNotNullExpressionValue(it4, "it");
            arrayList2.add(toSdkExerciseSegment(it4));
        }
        List listSortedWith2 = CollectionsKt.sortedWith(arrayList2, new Comparator() { // from class: androidx.health.connect.client.impl.platform.records.RecordConvertersKt$toSdkExerciseSessionRecord$$inlined$sortedBy$2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(((androidx.health.connect.client.records.ExerciseSegment) t).getStartTime(), ((androidx.health.connect.client.records.ExerciseSegment) t2).getStartTime());
            }
        });
        android.health.connect.datatypes.Metadata metadata = exerciseSessionRecord.getMetadata();
        Intrinsics.checkNotNullExpressionValue(metadata, "metadata");
        androidx.health.connect.client.records.metadata.Metadata sdkMetadata = MetadataConvertersKt.toSdkMetadata(metadata);
        android.health.connect.datatypes.ExerciseRoute route = exerciseSessionRecord.getRoute();
        if (route != null) {
            consentRequired = new ExerciseRouteResult.Data(toSdkExerciseRoute(route));
        } else {
            consentRequired = exerciseSessionRecord.hasRoute() ? new ExerciseRouteResult.ConsentRequired() : new ExerciseRouteResult.NoData();
        }
        String plannedExerciseSessionId = UtilsKt.isAtLeastSdkExtension13() ? exerciseSessionRecord.getPlannedExerciseSessionId() : null;
        Intrinsics.checkNotNullExpressionValue(startTime, "startTime");
        Intrinsics.checkNotNullExpressionValue(endTime, "endTime");
        return new androidx.health.connect.client.records.ExerciseSessionRecord(startTime, startZoneOffset, endTime, endZoneOffset, sdkMetadata, sdkExerciseSessionType, string, string2, (List<androidx.health.connect.client.records.ExerciseSegment>) listSortedWith2, (List<androidx.health.connect.client.records.ExerciseLap>) listSortedWith, consentRequired, plannedExerciseSessionId);
    }

    private static final androidx.health.connect.client.records.FloorsClimbedRecord toSdkFloorsClimbedRecord(FloorsClimbedRecord floorsClimbedRecord) {
        Instant startTime = floorsClimbedRecord.getStartTime();
        Intrinsics.checkNotNullExpressionValue(startTime, "startTime");
        ZoneOffset startZoneOffset = floorsClimbedRecord.getStartZoneOffset();
        Instant endTime = floorsClimbedRecord.getEndTime();
        Intrinsics.checkNotNullExpressionValue(endTime, "endTime");
        ZoneOffset endZoneOffset = floorsClimbedRecord.getEndZoneOffset();
        double floors = floorsClimbedRecord.getFloors();
        android.health.connect.datatypes.Metadata metadata = floorsClimbedRecord.getMetadata();
        Intrinsics.checkNotNullExpressionValue(metadata, "metadata");
        return new androidx.health.connect.client.records.FloorsClimbedRecord(startTime, startZoneOffset, endTime, endZoneOffset, floors, MetadataConvertersKt.toSdkMetadata(metadata));
    }

    private static final androidx.health.connect.client.records.HeartRateRecord toSdkHeartRateRecord(android.health.connect.datatypes.HeartRateRecord heartRateRecord) {
        Instant startTime = heartRateRecord.getStartTime();
        Intrinsics.checkNotNullExpressionValue(startTime, "startTime");
        ZoneOffset startZoneOffset = heartRateRecord.getStartZoneOffset();
        Instant endTime = heartRateRecord.getEndTime();
        Intrinsics.checkNotNullExpressionValue(endTime, "endTime");
        ZoneOffset endZoneOffset = heartRateRecord.getEndZoneOffset();
        List samples = heartRateRecord.getSamples();
        Intrinsics.checkNotNullExpressionValue(samples, "samples");
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(samples, 10));
        Iterator it = samples.iterator();
        while (it.hasNext()) {
            HeartRateRecord.HeartRateSample it2 = gi.a(it.next());
            Intrinsics.checkNotNullExpressionValue(it2, "it");
            arrayList.add(toSdkHeartRateSample(it2));
        }
        List listSortedWith = CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: androidx.health.connect.client.impl.platform.records.RecordConvertersKt$toSdkHeartRateRecord$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(((HeartRateRecord.Sample) t).getTime(), ((HeartRateRecord.Sample) t2).getTime());
            }
        });
        android.health.connect.datatypes.Metadata metadata = heartRateRecord.getMetadata();
        Intrinsics.checkNotNullExpressionValue(metadata, "metadata");
        return new androidx.health.connect.client.records.HeartRateRecord(startTime, startZoneOffset, endTime, endZoneOffset, listSortedWith, MetadataConvertersKt.toSdkMetadata(metadata));
    }

    private static final HeartRateRecord.Sample toSdkHeartRateSample(HeartRateRecord.HeartRateSample heartRateSample) {
        Instant time = heartRateSample.getTime();
        Intrinsics.checkNotNullExpressionValue(time, "time");
        return new HeartRateRecord.Sample(time, heartRateSample.getBeatsPerMinute());
    }

    private static final androidx.health.connect.client.records.HeartRateVariabilityRmssdRecord toSdkHeartRateVariabilityRmssdRecord(HeartRateVariabilityRmssdRecord heartRateVariabilityRmssdRecord) {
        Instant time = heartRateVariabilityRmssdRecord.getTime();
        Intrinsics.checkNotNullExpressionValue(time, "time");
        ZoneOffset zoneOffset = heartRateVariabilityRmssdRecord.getZoneOffset();
        double heartRateVariabilityMillis = heartRateVariabilityRmssdRecord.getHeartRateVariabilityMillis();
        android.health.connect.datatypes.Metadata metadata = heartRateVariabilityRmssdRecord.getMetadata();
        Intrinsics.checkNotNullExpressionValue(metadata, "metadata");
        return new androidx.health.connect.client.records.HeartRateVariabilityRmssdRecord(time, zoneOffset, heartRateVariabilityMillis, MetadataConvertersKt.toSdkMetadata(metadata));
    }

    private static final androidx.health.connect.client.records.HeightRecord toSdkHeightRecord(HeightRecord heightRecord) {
        Instant time = heightRecord.getTime();
        Intrinsics.checkNotNullExpressionValue(time, "time");
        ZoneOffset zoneOffset = heightRecord.getZoneOffset();
        android.health.connect.datatypes.units.Length height = heightRecord.getHeight();
        Intrinsics.checkNotNullExpressionValue(height, "height");
        Length sdkLength = UnitConvertersKt.toSdkLength(height);
        android.health.connect.datatypes.Metadata metadata = heightRecord.getMetadata();
        Intrinsics.checkNotNullExpressionValue(metadata, "metadata");
        return new androidx.health.connect.client.records.HeightRecord(time, zoneOffset, sdkLength, MetadataConvertersKt.toSdkMetadata(metadata));
    }

    private static final androidx.health.connect.client.records.HydrationRecord toSdkHydrationRecord(HydrationRecord hydrationRecord) {
        Instant startTime = hydrationRecord.getStartTime();
        Intrinsics.checkNotNullExpressionValue(startTime, "startTime");
        ZoneOffset startZoneOffset = hydrationRecord.getStartZoneOffset();
        Instant endTime = hydrationRecord.getEndTime();
        Intrinsics.checkNotNullExpressionValue(endTime, "endTime");
        ZoneOffset endZoneOffset = hydrationRecord.getEndZoneOffset();
        Volume volume = hydrationRecord.getVolume();
        Intrinsics.checkNotNullExpressionValue(volume, "volume");
        androidx.health.connect.client.units.Volume sdkVolume = UnitConvertersKt.toSdkVolume(volume);
        android.health.connect.datatypes.Metadata metadata = hydrationRecord.getMetadata();
        Intrinsics.checkNotNullExpressionValue(metadata, "metadata");
        return new androidx.health.connect.client.records.HydrationRecord(startTime, startZoneOffset, endTime, endZoneOffset, sdkVolume, MetadataConvertersKt.toSdkMetadata(metadata));
    }

    private static final androidx.health.connect.client.records.IntermenstrualBleedingRecord toSdkIntermenstrualBleedingRecord(IntermenstrualBleedingRecord intermenstrualBleedingRecord) {
        Instant time = intermenstrualBleedingRecord.getTime();
        Intrinsics.checkNotNullExpressionValue(time, "time");
        ZoneOffset zoneOffset = intermenstrualBleedingRecord.getZoneOffset();
        android.health.connect.datatypes.Metadata metadata = intermenstrualBleedingRecord.getMetadata();
        Intrinsics.checkNotNullExpressionValue(metadata, "metadata");
        return new androidx.health.connect.client.records.IntermenstrualBleedingRecord(time, zoneOffset, MetadataConvertersKt.toSdkMetadata(metadata));
    }

    private static final androidx.health.connect.client.records.LeanBodyMassRecord toSdkLeanBodyMassRecord(LeanBodyMassRecord leanBodyMassRecord) {
        Instant time = leanBodyMassRecord.getTime();
        Intrinsics.checkNotNullExpressionValue(time, "time");
        ZoneOffset zoneOffset = leanBodyMassRecord.getZoneOffset();
        android.health.connect.datatypes.units.Mass mass = leanBodyMassRecord.getMass();
        Intrinsics.checkNotNullExpressionValue(mass, "mass");
        Mass sdkMass = UnitConvertersKt.toSdkMass(mass);
        android.health.connect.datatypes.Metadata metadata = leanBodyMassRecord.getMetadata();
        Intrinsics.checkNotNullExpressionValue(metadata, "metadata");
        return new androidx.health.connect.client.records.LeanBodyMassRecord(time, zoneOffset, sdkMass, MetadataConvertersKt.toSdkMetadata(metadata));
    }

    private static final androidx.health.connect.client.records.MenstruationFlowRecord toSdkMenstruationFlowRecord(MenstruationFlowRecord menstruationFlowRecord) {
        Instant time = menstruationFlowRecord.getTime();
        ZoneOffset zoneOffset = menstruationFlowRecord.getZoneOffset();
        int sdkMenstruationFlow = IntDefMappingsKt.toSdkMenstruationFlow(menstruationFlowRecord.getFlow());
        android.health.connect.datatypes.Metadata metadata = menstruationFlowRecord.getMetadata();
        Intrinsics.checkNotNullExpressionValue(metadata, "metadata");
        androidx.health.connect.client.records.metadata.Metadata sdkMetadata = MetadataConvertersKt.toSdkMetadata(metadata);
        Intrinsics.checkNotNullExpressionValue(time, "time");
        return new androidx.health.connect.client.records.MenstruationFlowRecord(time, zoneOffset, sdkMetadata, sdkMenstruationFlow);
    }

    private static final androidx.health.connect.client.records.MenstruationPeriodRecord toSdkMenstruationPeriodRecord(MenstruationPeriodRecord menstruationPeriodRecord) {
        Instant startTime = menstruationPeriodRecord.getStartTime();
        Intrinsics.checkNotNullExpressionValue(startTime, "startTime");
        ZoneOffset startZoneOffset = menstruationPeriodRecord.getStartZoneOffset();
        Instant endTime = menstruationPeriodRecord.getEndTime();
        Intrinsics.checkNotNullExpressionValue(endTime, "endTime");
        ZoneOffset endZoneOffset = menstruationPeriodRecord.getEndZoneOffset();
        android.health.connect.datatypes.Metadata metadata = menstruationPeriodRecord.getMetadata();
        Intrinsics.checkNotNullExpressionValue(metadata, "metadata");
        return new androidx.health.connect.client.records.MenstruationPeriodRecord(startTime, startZoneOffset, endTime, endZoneOffset, MetadataConvertersKt.toSdkMetadata(metadata));
    }

    private static final androidx.health.connect.client.records.NutritionRecord toSdkNutritionRecord(NutritionRecord nutritionRecord) {
        Instant startTime = nutritionRecord.getStartTime();
        ZoneOffset startZoneOffset = nutritionRecord.getStartZoneOffset();
        Instant endTime = nutritionRecord.getEndTime();
        ZoneOffset endZoneOffset = nutritionRecord.getEndZoneOffset();
        String mealName = nutritionRecord.getMealName();
        int sdkMealType = IntDefMappingsKt.toSdkMealType(nutritionRecord.getMealType());
        android.health.connect.datatypes.Metadata metadata = nutritionRecord.getMetadata();
        Intrinsics.checkNotNullExpressionValue(metadata, "metadata");
        androidx.health.connect.client.records.metadata.Metadata sdkMetadata = MetadataConvertersKt.toSdkMetadata(metadata);
        android.health.connect.datatypes.units.Mass biotin = nutritionRecord.getBiotin();
        Mass nonDefaultSdkMass = biotin != null ? UnitConvertersKt.toNonDefaultSdkMass(biotin) : null;
        android.health.connect.datatypes.units.Mass caffeine = nutritionRecord.getCaffeine();
        Mass nonDefaultSdkMass2 = caffeine != null ? UnitConvertersKt.toNonDefaultSdkMass(caffeine) : null;
        android.health.connect.datatypes.units.Mass calcium = nutritionRecord.getCalcium();
        Mass nonDefaultSdkMass3 = calcium != null ? UnitConvertersKt.toNonDefaultSdkMass(calcium) : null;
        android.health.connect.datatypes.units.Energy energy = nutritionRecord.getEnergy();
        Energy nonDefaultSdkEnergy = energy != null ? UnitConvertersKt.toNonDefaultSdkEnergy(energy) : null;
        android.health.connect.datatypes.units.Energy energyFromFat = nutritionRecord.getEnergyFromFat();
        Energy nonDefaultSdkEnergy2 = energyFromFat != null ? UnitConvertersKt.toNonDefaultSdkEnergy(energyFromFat) : null;
        android.health.connect.datatypes.units.Mass chloride = nutritionRecord.getChloride();
        Mass nonDefaultSdkMass4 = chloride != null ? UnitConvertersKt.toNonDefaultSdkMass(chloride) : null;
        android.health.connect.datatypes.units.Mass cholesterol = nutritionRecord.getCholesterol();
        Mass nonDefaultSdkMass5 = cholesterol != null ? UnitConvertersKt.toNonDefaultSdkMass(cholesterol) : null;
        android.health.connect.datatypes.units.Mass chromium = nutritionRecord.getChromium();
        Mass nonDefaultSdkMass6 = chromium != null ? UnitConvertersKt.toNonDefaultSdkMass(chromium) : null;
        android.health.connect.datatypes.units.Mass copper = nutritionRecord.getCopper();
        Mass nonDefaultSdkMass7 = copper != null ? UnitConvertersKt.toNonDefaultSdkMass(copper) : null;
        android.health.connect.datatypes.units.Mass dietaryFiber = nutritionRecord.getDietaryFiber();
        Mass nonDefaultSdkMass8 = dietaryFiber != null ? UnitConvertersKt.toNonDefaultSdkMass(dietaryFiber) : null;
        android.health.connect.datatypes.units.Mass folate = nutritionRecord.getFolate();
        Mass nonDefaultSdkMass9 = folate != null ? UnitConvertersKt.toNonDefaultSdkMass(folate) : null;
        android.health.connect.datatypes.units.Mass folicAcid = nutritionRecord.getFolicAcid();
        Mass nonDefaultSdkMass10 = folicAcid != null ? UnitConvertersKt.toNonDefaultSdkMass(folicAcid) : null;
        android.health.connect.datatypes.units.Mass iodine = nutritionRecord.getIodine();
        Mass nonDefaultSdkMass11 = iodine != null ? UnitConvertersKt.toNonDefaultSdkMass(iodine) : null;
        android.health.connect.datatypes.units.Mass iron = nutritionRecord.getIron();
        Mass nonDefaultSdkMass12 = iron != null ? UnitConvertersKt.toNonDefaultSdkMass(iron) : null;
        android.health.connect.datatypes.units.Mass magnesium = nutritionRecord.getMagnesium();
        Mass nonDefaultSdkMass13 = magnesium != null ? UnitConvertersKt.toNonDefaultSdkMass(magnesium) : null;
        android.health.connect.datatypes.units.Mass manganese = nutritionRecord.getManganese();
        Mass nonDefaultSdkMass14 = manganese != null ? UnitConvertersKt.toNonDefaultSdkMass(manganese) : null;
        android.health.connect.datatypes.units.Mass molybdenum = nutritionRecord.getMolybdenum();
        Mass nonDefaultSdkMass15 = molybdenum != null ? UnitConvertersKt.toNonDefaultSdkMass(molybdenum) : null;
        android.health.connect.datatypes.units.Mass monounsaturatedFat = nutritionRecord.getMonounsaturatedFat();
        Mass nonDefaultSdkMass16 = monounsaturatedFat != null ? UnitConvertersKt.toNonDefaultSdkMass(monounsaturatedFat) : null;
        android.health.connect.datatypes.units.Mass niacin = nutritionRecord.getNiacin();
        Mass nonDefaultSdkMass17 = niacin != null ? UnitConvertersKt.toNonDefaultSdkMass(niacin) : null;
        android.health.connect.datatypes.units.Mass pantothenicAcid = nutritionRecord.getPantothenicAcid();
        Mass nonDefaultSdkMass18 = pantothenicAcid != null ? UnitConvertersKt.toNonDefaultSdkMass(pantothenicAcid) : null;
        android.health.connect.datatypes.units.Mass phosphorus = nutritionRecord.getPhosphorus();
        Mass nonDefaultSdkMass19 = phosphorus != null ? UnitConvertersKt.toNonDefaultSdkMass(phosphorus) : null;
        android.health.connect.datatypes.units.Mass polyunsaturatedFat = nutritionRecord.getPolyunsaturatedFat();
        Mass nonDefaultSdkMass20 = polyunsaturatedFat != null ? UnitConvertersKt.toNonDefaultSdkMass(polyunsaturatedFat) : null;
        android.health.connect.datatypes.units.Mass potassium = nutritionRecord.getPotassium();
        Mass nonDefaultSdkMass21 = potassium != null ? UnitConvertersKt.toNonDefaultSdkMass(potassium) : null;
        android.health.connect.datatypes.units.Mass protein = nutritionRecord.getProtein();
        Mass nonDefaultSdkMass22 = protein != null ? UnitConvertersKt.toNonDefaultSdkMass(protein) : null;
        android.health.connect.datatypes.units.Mass riboflavin = nutritionRecord.getRiboflavin();
        Mass nonDefaultSdkMass23 = riboflavin != null ? UnitConvertersKt.toNonDefaultSdkMass(riboflavin) : null;
        android.health.connect.datatypes.units.Mass saturatedFat = nutritionRecord.getSaturatedFat();
        Mass nonDefaultSdkMass24 = saturatedFat != null ? UnitConvertersKt.toNonDefaultSdkMass(saturatedFat) : null;
        android.health.connect.datatypes.units.Mass selenium = nutritionRecord.getSelenium();
        Mass nonDefaultSdkMass25 = selenium != null ? UnitConvertersKt.toNonDefaultSdkMass(selenium) : null;
        android.health.connect.datatypes.units.Mass sodium = nutritionRecord.getSodium();
        Mass nonDefaultSdkMass26 = sodium != null ? UnitConvertersKt.toNonDefaultSdkMass(sodium) : null;
        android.health.connect.datatypes.units.Mass sugar = nutritionRecord.getSugar();
        Mass nonDefaultSdkMass27 = sugar != null ? UnitConvertersKt.toNonDefaultSdkMass(sugar) : null;
        android.health.connect.datatypes.units.Mass thiamin = nutritionRecord.getThiamin();
        Mass nonDefaultSdkMass28 = thiamin != null ? UnitConvertersKt.toNonDefaultSdkMass(thiamin) : null;
        android.health.connect.datatypes.units.Mass totalCarbohydrate = nutritionRecord.getTotalCarbohydrate();
        Mass nonDefaultSdkMass29 = totalCarbohydrate != null ? UnitConvertersKt.toNonDefaultSdkMass(totalCarbohydrate) : null;
        android.health.connect.datatypes.units.Mass totalFat = nutritionRecord.getTotalFat();
        Mass nonDefaultSdkMass30 = totalFat != null ? UnitConvertersKt.toNonDefaultSdkMass(totalFat) : null;
        android.health.connect.datatypes.units.Mass transFat = nutritionRecord.getTransFat();
        Mass nonDefaultSdkMass31 = transFat != null ? UnitConvertersKt.toNonDefaultSdkMass(transFat) : null;
        android.health.connect.datatypes.units.Mass unsaturatedFat = nutritionRecord.getUnsaturatedFat();
        Mass nonDefaultSdkMass32 = unsaturatedFat != null ? UnitConvertersKt.toNonDefaultSdkMass(unsaturatedFat) : null;
        android.health.connect.datatypes.units.Mass vitaminA = nutritionRecord.getVitaminA();
        Mass nonDefaultSdkMass33 = vitaminA != null ? UnitConvertersKt.toNonDefaultSdkMass(vitaminA) : null;
        android.health.connect.datatypes.units.Mass vitaminB12 = nutritionRecord.getVitaminB12();
        Mass nonDefaultSdkMass34 = vitaminB12 != null ? UnitConvertersKt.toNonDefaultSdkMass(vitaminB12) : null;
        android.health.connect.datatypes.units.Mass vitaminB6 = nutritionRecord.getVitaminB6();
        Mass nonDefaultSdkMass35 = vitaminB6 != null ? UnitConvertersKt.toNonDefaultSdkMass(vitaminB6) : null;
        android.health.connect.datatypes.units.Mass vitaminC = nutritionRecord.getVitaminC();
        Mass nonDefaultSdkMass36 = vitaminC != null ? UnitConvertersKt.toNonDefaultSdkMass(vitaminC) : null;
        android.health.connect.datatypes.units.Mass vitaminD = nutritionRecord.getVitaminD();
        Mass nonDefaultSdkMass37 = vitaminD != null ? UnitConvertersKt.toNonDefaultSdkMass(vitaminD) : null;
        android.health.connect.datatypes.units.Mass vitaminE = nutritionRecord.getVitaminE();
        Mass nonDefaultSdkMass38 = vitaminE != null ? UnitConvertersKt.toNonDefaultSdkMass(vitaminE) : null;
        android.health.connect.datatypes.units.Mass vitaminK = nutritionRecord.getVitaminK();
        Mass nonDefaultSdkMass39 = vitaminK != null ? UnitConvertersKt.toNonDefaultSdkMass(vitaminK) : null;
        android.health.connect.datatypes.units.Mass zinc = nutritionRecord.getZinc();
        Mass nonDefaultSdkMass40 = zinc != null ? UnitConvertersKt.toNonDefaultSdkMass(zinc) : null;
        Intrinsics.checkNotNullExpressionValue(startTime, "startTime");
        Intrinsics.checkNotNullExpressionValue(endTime, "endTime");
        return new androidx.health.connect.client.records.NutritionRecord(startTime, startZoneOffset, endTime, endZoneOffset, sdkMetadata, nonDefaultSdkMass, nonDefaultSdkMass2, nonDefaultSdkMass3, nonDefaultSdkEnergy, nonDefaultSdkEnergy2, nonDefaultSdkMass4, nonDefaultSdkMass5, nonDefaultSdkMass6, nonDefaultSdkMass7, nonDefaultSdkMass8, nonDefaultSdkMass9, nonDefaultSdkMass10, nonDefaultSdkMass11, nonDefaultSdkMass12, nonDefaultSdkMass13, nonDefaultSdkMass14, nonDefaultSdkMass15, nonDefaultSdkMass16, nonDefaultSdkMass17, nonDefaultSdkMass18, nonDefaultSdkMass19, nonDefaultSdkMass20, nonDefaultSdkMass21, nonDefaultSdkMass22, nonDefaultSdkMass23, nonDefaultSdkMass24, nonDefaultSdkMass25, nonDefaultSdkMass26, nonDefaultSdkMass27, nonDefaultSdkMass28, nonDefaultSdkMass29, nonDefaultSdkMass30, nonDefaultSdkMass31, nonDefaultSdkMass32, nonDefaultSdkMass33, nonDefaultSdkMass34, nonDefaultSdkMass35, nonDefaultSdkMass36, nonDefaultSdkMass37, nonDefaultSdkMass38, nonDefaultSdkMass39, nonDefaultSdkMass40, mealName, sdkMealType);
    }

    private static final androidx.health.connect.client.records.OvulationTestRecord toSdkOvulationTestRecord(OvulationTestRecord ovulationTestRecord) {
        Instant time = ovulationTestRecord.getTime();
        Intrinsics.checkNotNullExpressionValue(time, "time");
        ZoneOffset zoneOffset = ovulationTestRecord.getZoneOffset();
        int sdkOvulationTestResult = IntDefMappingsKt.toSdkOvulationTestResult(ovulationTestRecord.getResult());
        android.health.connect.datatypes.Metadata metadata = ovulationTestRecord.getMetadata();
        Intrinsics.checkNotNullExpressionValue(metadata, "metadata");
        return new androidx.health.connect.client.records.OvulationTestRecord(time, zoneOffset, sdkOvulationTestResult, MetadataConvertersKt.toSdkMetadata(metadata));
    }

    private static final androidx.health.connect.client.records.OxygenSaturationRecord toSdkOxygenSaturationRecord(OxygenSaturationRecord oxygenSaturationRecord) {
        Instant time = oxygenSaturationRecord.getTime();
        Intrinsics.checkNotNullExpressionValue(time, "time");
        ZoneOffset zoneOffset = oxygenSaturationRecord.getZoneOffset();
        Percentage percentage = oxygenSaturationRecord.getPercentage();
        Intrinsics.checkNotNullExpressionValue(percentage, "percentage");
        androidx.health.connect.client.units.Percentage sdkPercentage = UnitConvertersKt.toSdkPercentage(percentage);
        android.health.connect.datatypes.Metadata metadata = oxygenSaturationRecord.getMetadata();
        Intrinsics.checkNotNullExpressionValue(metadata, "metadata");
        return new androidx.health.connect.client.records.OxygenSaturationRecord(time, zoneOffset, sdkPercentage, MetadataConvertersKt.toSdkMetadata(metadata));
    }

    @RequiresExtension(extension = 34, version = 13)
    @SuppressLint({"NewApi"})
    private static final androidx.health.connect.client.records.PlannedExerciseBlock toSdkPlannedExerciseBlock(PlannedExerciseBlock plannedExerciseBlock) {
        int repetitions = plannedExerciseBlock.getRepetitions();
        CharSequence description = plannedExerciseBlock.getDescription();
        String string = description != null ? description.toString() : null;
        List steps = plannedExerciseBlock.getSteps();
        Intrinsics.checkNotNullExpressionValue(steps, "steps");
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(steps, 10));
        Iterator it = steps.iterator();
        while (it.hasNext()) {
            android.health.connect.datatypes.PlannedExerciseStep it2 = m9.a(it.next());
            Intrinsics.checkNotNullExpressionValue(it2, "it");
            arrayList.add(toSdkPlannedExerciseStep(it2));
        }
        return new androidx.health.connect.client.records.PlannedExerciseBlock(repetitions, arrayList, string);
    }

    @RequiresExtension(extension = 34, version = 13)
    @SuppressLint({"NewApi"})
    @NotNull
    public static final androidx.health.connect.client.records.PlannedExerciseSessionRecord toSdkPlannedExerciseSessionRecord(@NotNull PlannedExerciseSessionRecord plannedExerciseSessionRecord) {
        Intrinsics.checkNotNullParameter(plannedExerciseSessionRecord, "<this>");
        Instant startTime = plannedExerciseSessionRecord.getStartTime();
        Intrinsics.checkNotNullExpressionValue(startTime, "startTime");
        ZoneOffset startZoneOffset = plannedExerciseSessionRecord.getStartZoneOffset();
        Instant endTime = plannedExerciseSessionRecord.getEndTime();
        Intrinsics.checkNotNullExpressionValue(endTime, "endTime");
        ZoneOffset endZoneOffset = plannedExerciseSessionRecord.getEndZoneOffset();
        android.health.connect.datatypes.Metadata metadata = plannedExerciseSessionRecord.getMetadata();
        Intrinsics.checkNotNullExpressionValue(metadata, "metadata");
        androidx.health.connect.client.records.metadata.Metadata sdkMetadata = MetadataConvertersKt.toSdkMetadata(metadata);
        boolean zHasExplicitTime = plannedExerciseSessionRecord.hasExplicitTime();
        int sdkExerciseSessionType = IntDefMappingsKt.toSdkExerciseSessionType(plannedExerciseSessionRecord.getExerciseType());
        String completedExerciseSessionId = plannedExerciseSessionRecord.getCompletedExerciseSessionId();
        List blocks = plannedExerciseSessionRecord.getBlocks();
        Intrinsics.checkNotNullExpressionValue(blocks, "blocks");
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(blocks, 10));
        Iterator it = blocks.iterator();
        while (it.hasNext()) {
            PlannedExerciseBlock it2 = rg.a(it.next());
            Intrinsics.checkNotNullExpressionValue(it2, "it");
            arrayList.add(toSdkPlannedExerciseBlock(it2));
        }
        CharSequence title = plannedExerciseSessionRecord.getTitle();
        String string = title != null ? title.toString() : null;
        CharSequence notes = plannedExerciseSessionRecord.getNotes();
        return new androidx.health.connect.client.records.PlannedExerciseSessionRecord(startTime, startZoneOffset, endTime, endZoneOffset, sdkMetadata, zHasExplicitTime, sdkExerciseSessionType, completedExerciseSessionId, arrayList, string, notes != null ? notes.toString() : null);
    }

    @SuppressLint({"NewApi"})
    private static final androidx.health.connect.client.records.PlannedExerciseStep toSdkPlannedExerciseStep(android.health.connect.datatypes.PlannedExerciseStep plannedExerciseStep) {
        CharSequence description = plannedExerciseStep.getDescription();
        String string = description != null ? description.toString() : null;
        int sdkExerciseSegmentType = IntDefMappingsKt.toSdkExerciseSegmentType(plannedExerciseStep.getExerciseType());
        int sdkExerciseCategory = IntDefMappingsKt.toSdkExerciseCategory(plannedExerciseStep.getExerciseCategory());
        android.health.connect.datatypes.ExerciseCompletionGoal completionGoal = plannedExerciseStep.getCompletionGoal();
        Intrinsics.checkNotNullExpressionValue(completionGoal, "completionGoal");
        androidx.health.connect.client.records.ExerciseCompletionGoal sdkExerciseCompletionGoal = toSdkExerciseCompletionGoal(completionGoal);
        List performanceGoals = plannedExerciseStep.getPerformanceGoals();
        Intrinsics.checkNotNullExpressionValue(performanceGoals, "performanceGoals");
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(performanceGoals, 10));
        Iterator it = performanceGoals.iterator();
        while (it.hasNext()) {
            ExercisePerformanceGoal it2 = u7.a(it.next());
            Intrinsics.checkNotNullExpressionValue(it2, "it");
            arrayList.add(toSdkExercisePerformanceTarget(it2));
        }
        return new androidx.health.connect.client.records.PlannedExerciseStep(sdkExerciseSegmentType, sdkExerciseCategory, sdkExerciseCompletionGoal, arrayList, string);
    }

    private static final androidx.health.connect.client.records.PowerRecord toSdkPowerRecord(android.health.connect.datatypes.PowerRecord powerRecord) {
        Instant startTime = powerRecord.getStartTime();
        Intrinsics.checkNotNullExpressionValue(startTime, "startTime");
        ZoneOffset startZoneOffset = powerRecord.getStartZoneOffset();
        Instant endTime = powerRecord.getEndTime();
        Intrinsics.checkNotNullExpressionValue(endTime, "endTime");
        ZoneOffset endZoneOffset = powerRecord.getEndZoneOffset();
        List samples = powerRecord.getSamples();
        Intrinsics.checkNotNullExpressionValue(samples, "samples");
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(samples, 10));
        Iterator it = samples.iterator();
        while (it.hasNext()) {
            PowerRecord.PowerRecordSample it2 = rj.a(it.next());
            Intrinsics.checkNotNullExpressionValue(it2, "it");
            arrayList.add(toSdkPowerRecordSample(it2));
        }
        List listSortedWith = CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: androidx.health.connect.client.impl.platform.records.RecordConvertersKt$toSdkPowerRecord$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(((PowerRecord.Sample) t).getTime(), ((PowerRecord.Sample) t2).getTime());
            }
        });
        android.health.connect.datatypes.Metadata metadata = powerRecord.getMetadata();
        Intrinsics.checkNotNullExpressionValue(metadata, "metadata");
        return new androidx.health.connect.client.records.PowerRecord(startTime, startZoneOffset, endTime, endZoneOffset, listSortedWith, MetadataConvertersKt.toSdkMetadata(metadata));
    }

    private static final PowerRecord.Sample toSdkPowerRecordSample(PowerRecord.PowerRecordSample powerRecordSample) {
        Instant time = powerRecordSample.getTime();
        Intrinsics.checkNotNullExpressionValue(time, "time");
        Power power = powerRecordSample.getPower();
        Intrinsics.checkNotNullExpressionValue(power, "power");
        return new PowerRecord.Sample(time, UnitConvertersKt.toSdkPower(power));
    }

    @NotNull
    public static final androidx.health.connect.client.records.Record toSdkRecord(@NotNull Record record) {
        Intrinsics.checkNotNullParameter(record, "<this>");
        androidx.health.connect.client.records.Record sdkRecordExt13 = toSdkRecordExt13(record);
        if (sdkRecordExt13 != null) {
            return sdkRecordExt13;
        }
        if (j8.a(record)) {
            return toSdkActiveCaloriesBurnedRecord(w8.a(record));
        }
        if (i9.a(record)) {
            return toSdkBasalBodyTemperatureRecord(u9.a(record));
        }
        if (ga.a(record)) {
            return toSdkBasalMetabolicRateRecord(sa.a(record));
        }
        if (fb.a(record)) {
            return toSdkBloodGlucoseRecord(mb.a(record));
        }
        if (nb.a(record)) {
            return toSdkBloodPressureRecord(ob.a(record));
        }
        if (k8.a(record)) {
            return toSdkBodyFatRecord(l8.a(record));
        }
        if (m8.a(record)) {
            return toSdkBodyTemperatureRecord(n8.a(record));
        }
        if (o8.a(record)) {
            return toSdkBodyWaterMassRecord(r8.a(record));
        }
        if (s8.a(record)) {
            return toSdkBoneMassRecord(t8.a(record));
        }
        if (u8.a(record)) {
            return toSdkCervicalMucusRecord(v8.a(record));
        }
        if (x8.a(record)) {
            return toSdkCyclingPedalingCadenceRecord(y8.a(record));
        }
        if (z8.a(record)) {
            return toSdkDistanceRecord(a9.a(record));
        }
        if (c9.a(record)) {
            return toSdkElevationGainedRecord(d9.a(record));
        }
        if (e9.a(record)) {
            return toSdkExerciseSessionRecord(f9.a(record));
        }
        if (g9.a(record)) {
            return toSdkFloorsClimbedRecord(h9.a(record));
        }
        if (j9.a(record)) {
            return toSdkHeartRateRecord(k9.a(record));
        }
        if (l9.a(record)) {
            return toSdkHeartRateVariabilityRmssdRecord(n9.a(record));
        }
        if (o9.a(record)) {
            return toSdkHeightRecord(p9.a(record));
        }
        if (q9.a(record)) {
            return toSdkHydrationRecord(r9.a(record));
        }
        if (s9.a(record)) {
            return toSdkIntermenstrualBleedingRecord(t9.a(record));
        }
        if (v9.a(record)) {
            return toSdkLeanBodyMassRecord(w9.a(record));
        }
        if (y9.a(record)) {
            return toSdkMenstruationFlowRecord(z9.a(record));
        }
        if (aa.a(record)) {
            return toSdkMenstruationPeriodRecord(ba.a(record));
        }
        if (ca.a(record)) {
            return toSdkNutritionRecord(da.a(record));
        }
        if (ea.a(record)) {
            return toSdkOvulationTestRecord(fa.a(record));
        }
        if (ha.a(record)) {
            return toSdkOxygenSaturationRecord(ja.a(record));
        }
        if (ka.a(record)) {
            return toSdkPowerRecord(la.a(record));
        }
        if (ma.a(record)) {
            return toSdkRespiratoryRateRecord(na.a(record));
        }
        if (oa.a(record)) {
            return toSdkRestingHeartRateRecord(pa.a(record));
        }
        if (qa.a(record)) {
            return toSdkSexualActivityRecord(ra.a(record));
        }
        if (ua.a(record)) {
            return toSdkSleepSessionRecord(va.a(record));
        }
        if (wa.a(record)) {
            return toSdkSpeedRecord(xa.a(record));
        }
        if (ya.a(record)) {
            return toSdkStepsCadenceRecord(za.a(record));
        }
        if (ab.a(record)) {
            return toSdkStepsRecord(bb.a(record));
        }
        if (cb.a(record)) {
            return toSdkTotalCaloriesBurnedRecord(db.a(record));
        }
        if (gb.a(record)) {
            return toSdkVo2MaxRecord(hb.a(record));
        }
        if (ib.a(record)) {
            return toSdkWeightRecord(jb.a(record));
        }
        if (kb.a(record)) {
            return toWheelchairPushesRecord(lb.a(record));
        }
        throw new IllegalArgumentException("Unsupported record " + record);
    }

    @SuppressLint({"NewApi"})
    private static final androidx.health.connect.client.records.Record toSdkRecordExt13(Record record) {
        if (!UtilsKt.isAtLeastSdkExtension13()) {
            return null;
        }
        if (oh.a(record)) {
            return toSdkPlannedExerciseSessionRecord(qh.a(record));
        }
        if (rh.a(record)) {
            return toSdkSkinTemperatureRecord(sh.a(record));
        }
        return null;
    }

    private static final androidx.health.connect.client.records.RespiratoryRateRecord toSdkRespiratoryRateRecord(android.health.connect.datatypes.RespiratoryRateRecord respiratoryRateRecord) {
        Instant time = respiratoryRateRecord.getTime();
        Intrinsics.checkNotNullExpressionValue(time, "time");
        ZoneOffset zoneOffset = respiratoryRateRecord.getZoneOffset();
        double rate = respiratoryRateRecord.getRate();
        android.health.connect.datatypes.Metadata metadata = respiratoryRateRecord.getMetadata();
        Intrinsics.checkNotNullExpressionValue(metadata, "metadata");
        return new androidx.health.connect.client.records.RespiratoryRateRecord(time, zoneOffset, rate, MetadataConvertersKt.toSdkMetadata(metadata));
    }

    private static final androidx.health.connect.client.records.RestingHeartRateRecord toSdkRestingHeartRateRecord(android.health.connect.datatypes.RestingHeartRateRecord restingHeartRateRecord) {
        Instant time = restingHeartRateRecord.getTime();
        Intrinsics.checkNotNullExpressionValue(time, "time");
        ZoneOffset zoneOffset = restingHeartRateRecord.getZoneOffset();
        long beatsPerMinute = restingHeartRateRecord.getBeatsPerMinute();
        android.health.connect.datatypes.Metadata metadata = restingHeartRateRecord.getMetadata();
        Intrinsics.checkNotNullExpressionValue(metadata, "metadata");
        return new androidx.health.connect.client.records.RestingHeartRateRecord(time, zoneOffset, beatsPerMinute, MetadataConvertersKt.toSdkMetadata(metadata));
    }

    private static final androidx.health.connect.client.records.SexualActivityRecord toSdkSexualActivityRecord(android.health.connect.datatypes.SexualActivityRecord sexualActivityRecord) {
        Instant time = sexualActivityRecord.getTime();
        ZoneOffset zoneOffset = sexualActivityRecord.getZoneOffset();
        int sdkProtectionUsed = IntDefMappingsKt.toSdkProtectionUsed(sexualActivityRecord.getProtectionUsed());
        android.health.connect.datatypes.Metadata metadata = sexualActivityRecord.getMetadata();
        Intrinsics.checkNotNullExpressionValue(metadata, "metadata");
        androidx.health.connect.client.records.metadata.Metadata sdkMetadata = MetadataConvertersKt.toSdkMetadata(metadata);
        Intrinsics.checkNotNullExpressionValue(time, "time");
        return new androidx.health.connect.client.records.SexualActivityRecord(time, zoneOffset, sdkMetadata, sdkProtectionUsed);
    }

    @RequiresExtension(extension = 34, version = 13)
    @SuppressLint({"NewApi"})
    private static final SkinTemperatureRecord.Delta toSdkSkinTemperatureDelta(SkinTemperatureRecord.Delta delta) {
        Instant time = delta.getTime();
        Intrinsics.checkNotNullExpressionValue(time, "time");
        TemperatureDelta delta2 = delta.getDelta();
        Intrinsics.checkNotNullExpressionValue(delta2, "delta");
        return new SkinTemperatureRecord.Delta(time, UnitConvertersKt.toSdkTemperatureDelta(delta2));
    }

    @RequiresExtension(extension = 34, version = 13)
    @SuppressLint({"NewApi"})
    private static final androidx.health.connect.client.records.SkinTemperatureRecord toSdkSkinTemperatureRecord(android.health.connect.datatypes.SkinTemperatureRecord skinTemperatureRecord) {
        Instant startTime = skinTemperatureRecord.getStartTime();
        ZoneOffset startZoneOffset = skinTemperatureRecord.getStartZoneOffset();
        Instant endTime = skinTemperatureRecord.getEndTime();
        ZoneOffset endZoneOffset = skinTemperatureRecord.getEndZoneOffset();
        android.health.connect.datatypes.Metadata metadata = skinTemperatureRecord.getMetadata();
        Intrinsics.checkNotNullExpressionValue(metadata, "metadata");
        androidx.health.connect.client.records.metadata.Metadata sdkMetadata = MetadataConvertersKt.toSdkMetadata(metadata);
        int sdkSkinTemperatureMeasurementLocation = IntDefMappingsKt.toSdkSkinTemperatureMeasurementLocation(skinTemperatureRecord.getMeasurementLocation());
        List deltas = skinTemperatureRecord.getDeltas();
        Intrinsics.checkNotNullExpressionValue(deltas, "deltas");
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(deltas, 10));
        Iterator it = deltas.iterator();
        while (it.hasNext()) {
            SkinTemperatureRecord.Delta it2 = gs.a(it.next());
            Intrinsics.checkNotNullExpressionValue(it2, "it");
            arrayList.add(toSdkSkinTemperatureDelta(it2));
        }
        android.health.connect.datatypes.units.Temperature baseline = skinTemperatureRecord.getBaseline();
        Temperature sdkTemperature = baseline != null ? UnitConvertersKt.toSdkTemperature(baseline) : null;
        Intrinsics.checkNotNullExpressionValue(startTime, "startTime");
        Intrinsics.checkNotNullExpressionValue(endTime, "endTime");
        return new androidx.health.connect.client.records.SkinTemperatureRecord(startTime, startZoneOffset, endTime, endZoneOffset, sdkMetadata, arrayList, sdkTemperature, sdkSkinTemperatureMeasurementLocation);
    }

    private static final androidx.health.connect.client.records.SleepSessionRecord toSdkSleepSessionRecord(android.health.connect.datatypes.SleepSessionRecord sleepSessionRecord) {
        Instant startTime = sleepSessionRecord.getStartTime();
        Intrinsics.checkNotNullExpressionValue(startTime, "startTime");
        ZoneOffset startZoneOffset = sleepSessionRecord.getStartZoneOffset();
        Instant endTime = sleepSessionRecord.getEndTime();
        Intrinsics.checkNotNullExpressionValue(endTime, "endTime");
        ZoneOffset endZoneOffset = sleepSessionRecord.getEndZoneOffset();
        android.health.connect.datatypes.Metadata metadata = sleepSessionRecord.getMetadata();
        Intrinsics.checkNotNullExpressionValue(metadata, "metadata");
        androidx.health.connect.client.records.metadata.Metadata sdkMetadata = MetadataConvertersKt.toSdkMetadata(metadata);
        CharSequence title = sleepSessionRecord.getTitle();
        String string = title != null ? title.toString() : null;
        CharSequence notes = sleepSessionRecord.getNotes();
        String string2 = notes != null ? notes.toString() : null;
        List stages = sleepSessionRecord.getStages();
        Intrinsics.checkNotNullExpressionValue(stages, "stages");
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(stages, 10));
        Iterator it = stages.iterator();
        while (it.hasNext()) {
            SleepSessionRecord.Stage it2 = ti.a(it.next());
            Intrinsics.checkNotNullExpressionValue(it2, "it");
            arrayList.add(toSdkSleepSessionStage(it2));
        }
        return new androidx.health.connect.client.records.SleepSessionRecord(startTime, startZoneOffset, endTime, endZoneOffset, sdkMetadata, string, string2, CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: androidx.health.connect.client.impl.platform.records.RecordConvertersKt$toSdkSleepSessionRecord$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(((SleepSessionRecord.Stage) t).getStartTime(), ((SleepSessionRecord.Stage) t2).getStartTime());
            }
        }));
    }

    private static final SleepSessionRecord.Stage toSdkSleepSessionStage(SleepSessionRecord.Stage stage) {
        Instant startTime = stage.getStartTime();
        Intrinsics.checkNotNullExpressionValue(startTime, "startTime");
        Instant endTime = stage.getEndTime();
        Intrinsics.checkNotNullExpressionValue(endTime, "endTime");
        return new SleepSessionRecord.Stage(startTime, endTime, IntDefMappingsKt.toSdkSleepStageType(stage.getType()));
    }

    private static final androidx.health.connect.client.records.SpeedRecord toSdkSpeedRecord(android.health.connect.datatypes.SpeedRecord speedRecord) {
        Instant startTime = speedRecord.getStartTime();
        Intrinsics.checkNotNullExpressionValue(startTime, "startTime");
        ZoneOffset startZoneOffset = speedRecord.getStartZoneOffset();
        Instant endTime = speedRecord.getEndTime();
        Intrinsics.checkNotNullExpressionValue(endTime, "endTime");
        ZoneOffset endZoneOffset = speedRecord.getEndZoneOffset();
        List samples = speedRecord.getSamples();
        Intrinsics.checkNotNullExpressionValue(samples, "samples");
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(samples, 10));
        Iterator it = samples.iterator();
        while (it.hasNext()) {
            SpeedRecord.SpeedRecordSample it2 = li.a(it.next());
            Intrinsics.checkNotNullExpressionValue(it2, "it");
            arrayList.add(toSdkSpeedSample(it2));
        }
        List listSortedWith = CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: androidx.health.connect.client.impl.platform.records.RecordConvertersKt$toSdkSpeedRecord$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(((SpeedRecord.Sample) t).getTime(), ((SpeedRecord.Sample) t2).getTime());
            }
        });
        android.health.connect.datatypes.Metadata metadata = speedRecord.getMetadata();
        Intrinsics.checkNotNullExpressionValue(metadata, "metadata");
        return new androidx.health.connect.client.records.SpeedRecord(startTime, startZoneOffset, endTime, endZoneOffset, listSortedWith, MetadataConvertersKt.toSdkMetadata(metadata));
    }

    private static final SpeedRecord.Sample toSdkSpeedSample(SpeedRecord.SpeedRecordSample speedRecordSample) {
        Instant time = speedRecordSample.getTime();
        Intrinsics.checkNotNullExpressionValue(time, "time");
        Velocity speed = speedRecordSample.getSpeed();
        Intrinsics.checkNotNullExpressionValue(speed, "speed");
        return new SpeedRecord.Sample(time, UnitConvertersKt.toSdkVelocity(speed));
    }

    private static final androidx.health.connect.client.records.StepsCadenceRecord toSdkStepsCadenceRecord(android.health.connect.datatypes.StepsCadenceRecord stepsCadenceRecord) {
        Instant startTime = stepsCadenceRecord.getStartTime();
        Intrinsics.checkNotNullExpressionValue(startTime, "startTime");
        ZoneOffset startZoneOffset = stepsCadenceRecord.getStartZoneOffset();
        Instant endTime = stepsCadenceRecord.getEndTime();
        Intrinsics.checkNotNullExpressionValue(endTime, "endTime");
        ZoneOffset endZoneOffset = stepsCadenceRecord.getEndZoneOffset();
        List samples = stepsCadenceRecord.getSamples();
        Intrinsics.checkNotNullExpressionValue(samples, "samples");
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(samples, 10));
        Iterator it = samples.iterator();
        while (it.hasNext()) {
            StepsCadenceRecord.StepsCadenceRecordSample it2 = i7.a(it.next());
            Intrinsics.checkNotNullExpressionValue(it2, "it");
            arrayList.add(toSdkStepsCadenceSample(it2));
        }
        List listSortedWith = CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: androidx.health.connect.client.impl.platform.records.RecordConvertersKt$toSdkStepsCadenceRecord$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(((StepsCadenceRecord.Sample) t).getTime(), ((StepsCadenceRecord.Sample) t2).getTime());
            }
        });
        android.health.connect.datatypes.Metadata metadata = stepsCadenceRecord.getMetadata();
        Intrinsics.checkNotNullExpressionValue(metadata, "metadata");
        return new androidx.health.connect.client.records.StepsCadenceRecord(startTime, startZoneOffset, endTime, endZoneOffset, listSortedWith, MetadataConvertersKt.toSdkMetadata(metadata));
    }

    private static final StepsCadenceRecord.Sample toSdkStepsCadenceSample(StepsCadenceRecord.StepsCadenceRecordSample stepsCadenceRecordSample) {
        Instant time = stepsCadenceRecordSample.getTime();
        Intrinsics.checkNotNullExpressionValue(time, "time");
        return new StepsCadenceRecord.Sample(time, stepsCadenceRecordSample.getRate());
    }

    private static final androidx.health.connect.client.records.StepsRecord toSdkStepsRecord(android.health.connect.datatypes.StepsRecord stepsRecord) {
        Instant startTime = stepsRecord.getStartTime();
        Intrinsics.checkNotNullExpressionValue(startTime, "startTime");
        ZoneOffset startZoneOffset = stepsRecord.getStartZoneOffset();
        Instant endTime = stepsRecord.getEndTime();
        Intrinsics.checkNotNullExpressionValue(endTime, "endTime");
        ZoneOffset endZoneOffset = stepsRecord.getEndZoneOffset();
        long count = stepsRecord.getCount();
        android.health.connect.datatypes.Metadata metadata = stepsRecord.getMetadata();
        Intrinsics.checkNotNullExpressionValue(metadata, "metadata");
        return new androidx.health.connect.client.records.StepsRecord(startTime, startZoneOffset, endTime, endZoneOffset, count, MetadataConvertersKt.toSdkMetadata(metadata));
    }

    private static final androidx.health.connect.client.records.TotalCaloriesBurnedRecord toSdkTotalCaloriesBurnedRecord(android.health.connect.datatypes.TotalCaloriesBurnedRecord totalCaloriesBurnedRecord) {
        Instant startTime = totalCaloriesBurnedRecord.getStartTime();
        Intrinsics.checkNotNullExpressionValue(startTime, "startTime");
        ZoneOffset startZoneOffset = totalCaloriesBurnedRecord.getStartZoneOffset();
        Instant endTime = totalCaloriesBurnedRecord.getEndTime();
        Intrinsics.checkNotNullExpressionValue(endTime, "endTime");
        ZoneOffset endZoneOffset = totalCaloriesBurnedRecord.getEndZoneOffset();
        android.health.connect.datatypes.units.Energy energy = totalCaloriesBurnedRecord.getEnergy();
        Intrinsics.checkNotNullExpressionValue(energy, "energy");
        Energy sdkEnergy = UnitConvertersKt.toSdkEnergy(energy);
        android.health.connect.datatypes.Metadata metadata = totalCaloriesBurnedRecord.getMetadata();
        Intrinsics.checkNotNullExpressionValue(metadata, "metadata");
        return new androidx.health.connect.client.records.TotalCaloriesBurnedRecord(startTime, startZoneOffset, endTime, endZoneOffset, sdkEnergy, MetadataConvertersKt.toSdkMetadata(metadata));
    }

    private static final androidx.health.connect.client.records.Vo2MaxRecord toSdkVo2MaxRecord(android.health.connect.datatypes.Vo2MaxRecord vo2MaxRecord) {
        Instant time = vo2MaxRecord.getTime();
        ZoneOffset zoneOffset = vo2MaxRecord.getZoneOffset();
        double vo2MillilitersPerMinuteKilogram = vo2MaxRecord.getVo2MillilitersPerMinuteKilogram();
        int sdkVo2MaxMeasurementMethod = IntDefMappingsKt.toSdkVo2MaxMeasurementMethod(vo2MaxRecord.getMeasurementMethod());
        android.health.connect.datatypes.Metadata metadata = vo2MaxRecord.getMetadata();
        Intrinsics.checkNotNullExpressionValue(metadata, "metadata");
        androidx.health.connect.client.records.metadata.Metadata sdkMetadata = MetadataConvertersKt.toSdkMetadata(metadata);
        Intrinsics.checkNotNullExpressionValue(time, "time");
        return new androidx.health.connect.client.records.Vo2MaxRecord(time, zoneOffset, sdkMetadata, vo2MillilitersPerMinuteKilogram, sdkVo2MaxMeasurementMethod);
    }

    private static final androidx.health.connect.client.records.WeightRecord toSdkWeightRecord(android.health.connect.datatypes.WeightRecord weightRecord) {
        Instant time = weightRecord.getTime();
        Intrinsics.checkNotNullExpressionValue(time, "time");
        ZoneOffset zoneOffset = weightRecord.getZoneOffset();
        android.health.connect.datatypes.units.Mass weight = weightRecord.getWeight();
        Intrinsics.checkNotNullExpressionValue(weight, "weight");
        Mass sdkMass = UnitConvertersKt.toSdkMass(weight);
        android.health.connect.datatypes.Metadata metadata = weightRecord.getMetadata();
        Intrinsics.checkNotNullExpressionValue(metadata, "metadata");
        return new androidx.health.connect.client.records.WeightRecord(time, zoneOffset, sdkMass, MetadataConvertersKt.toSdkMetadata(metadata));
    }

    private static final androidx.health.connect.client.records.WheelchairPushesRecord toWheelchairPushesRecord(android.health.connect.datatypes.WheelchairPushesRecord wheelchairPushesRecord) {
        Instant startTime = wheelchairPushesRecord.getStartTime();
        Intrinsics.checkNotNullExpressionValue(startTime, "startTime");
        ZoneOffset startZoneOffset = wheelchairPushesRecord.getStartZoneOffset();
        Instant endTime = wheelchairPushesRecord.getEndTime();
        Intrinsics.checkNotNullExpressionValue(endTime, "endTime");
        ZoneOffset endZoneOffset = wheelchairPushesRecord.getEndZoneOffset();
        long count = wheelchairPushesRecord.getCount();
        android.health.connect.datatypes.Metadata metadata = wheelchairPushesRecord.getMetadata();
        Intrinsics.checkNotNullExpressionValue(metadata, "metadata");
        return new androidx.health.connect.client.records.WheelchairPushesRecord(startTime, startZoneOffset, endTime, endZoneOffset, count, MetadataConvertersKt.toSdkMetadata(metadata));
    }
}
