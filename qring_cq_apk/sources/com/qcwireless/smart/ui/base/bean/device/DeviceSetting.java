package com.qcwireless.smart.ui.base.bean.device;

import com.baidu.location.BDLocation;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import com.bumptech.glide.request.target.Target;
import com.realsil.sdk.bbpro.equalizer.EqConstants;
import com.squareup.moshi.JsonClass;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u00009\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0003\bÎ\u0001\b\u0087\b\u0018\u00002\u00020\u0001BË\u0004\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\b\u0012\b\b\u0002\u0010\u000f\u001a\u00020\b\u0012\b\b\u0002\u0010\u0010\u001a\u00020\b\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0015\u001a\u00020\b\u0012\b\b\u0002\u0010\u0016\u001a\u00020\b\u0012\b\b\u0002\u0010\u0017\u001a\u00020\b\u0012\b\b\u0002\u0010\u0018\u001a\u00020\b\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001b\u001a\u00020\b\u0012\b\b\u0002\u0010\u001c\u001a\u00020\b\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u001e\u0012\b\b\u0002\u0010\u001f\u001a\u00020\b\u0012\b\b\u0002\u0010 \u001a\u00020\u0003\u0012\b\b\u0002\u0010!\u001a\u00020\b\u0012\b\b\u0002\u0010\"\u001a\u00020\b\u0012\b\b\u0002\u0010#\u001a\u00020\b\u0012\b\b\u0002\u0010$\u001a\u00020\b\u0012\b\b\u0002\u0010%\u001a\u00020\u0003\u0012\b\b\u0002\u0010&\u001a\u00020\b\u0012\b\b\u0002\u0010'\u001a\u00020\b\u0012\b\b\u0002\u0010(\u001a\u00020\b\u0012\b\b\u0002\u0010)\u001a\u00020\b\u0012\b\b\u0002\u0010*\u001a\u00020\u0003\u0012\b\b\u0002\u0010+\u001a\u00020\b\u0012\u000e\b\u0002\u0010,\u001a\b\u0012\u0004\u0012\u00020.0-\u0012\u000e\b\u0002\u0010/\u001a\b\u0012\u0004\u0012\u00020100\u0012\b\b\u0002\u00102\u001a\u00020\b\u0012\b\b\u0002\u00103\u001a\u00020\b\u0012\b\b\u0002\u00104\u001a\u00020\b\u0012\b\b\u0002\u00105\u001a\u00020\u0003\u0012\b\b\u0002\u00106\u001a\u00020\u0003\u0012\b\b\u0002\u00107\u001a\u00020\u0003\u0012\b\b\u0002\u00108\u001a\u00020\u0003\u0012\b\b\u0002\u00109\u001a\u00020\u0003\u0012\b\b\u0002\u0010:\u001a\u00020\u0003\u0012\b\b\u0002\u0010;\u001a\u00020\u0003\u0012\b\b\u0002\u0010<\u001a\u00020\b\u0012\b\b\u0002\u0010=\u001a\u00020\b\u0012\b\b\u0002\u0010>\u001a\u00020\b\u0012\b\b\u0002\u0010?\u001a\u00020\b\u0012\b\b\u0002\u0010@\u001a\u00020\b\u0012\b\b\u0002\u0010A\u001a\u00020\b¢\u0006\u0002\u0010BJ\n\u0010À\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010Á\u0001\u001a\u00020\bHÆ\u0003J\n\u0010Â\u0001\u001a\u00020\bHÆ\u0003J\n\u0010Ã\u0001\u001a\u00020\bHÆ\u0003J\n\u0010Ä\u0001\u001a\u00020\bHÆ\u0003J\n\u0010Å\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010Æ\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010Ç\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010È\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010É\u0001\u001a\u00020\bHÆ\u0003J\n\u0010Ê\u0001\u001a\u00020\bHÆ\u0003J\n\u0010Ë\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010Ì\u0001\u001a\u00020\bHÆ\u0003J\n\u0010Í\u0001\u001a\u00020\bHÆ\u0003J\n\u0010Î\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010Ï\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010Ð\u0001\u001a\u00020\bHÆ\u0003J\n\u0010Ñ\u0001\u001a\u00020\bHÆ\u0003J\n\u0010Ò\u0001\u001a\u00020\u001eHÆ\u0003J\n\u0010Ó\u0001\u001a\u00020\bHÆ\u0003J\n\u0010Ô\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010Õ\u0001\u001a\u00020\bHÆ\u0003J\n\u0010Ö\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010×\u0001\u001a\u00020\bHÆ\u0003J\n\u0010Ø\u0001\u001a\u00020\bHÆ\u0003J\n\u0010Ù\u0001\u001a\u00020\bHÆ\u0003J\n\u0010Ú\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010Û\u0001\u001a\u00020\bHÆ\u0003J\n\u0010Ü\u0001\u001a\u00020\bHÆ\u0003J\n\u0010Ý\u0001\u001a\u00020\bHÆ\u0003J\n\u0010Þ\u0001\u001a\u00020\bHÆ\u0003J\n\u0010ß\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010à\u0001\u001a\u00020\bHÆ\u0003J\n\u0010á\u0001\u001a\u00020\u0003HÆ\u0003J\u0015\u0010â\u0001\u001a\b\u0012\u0004\u0012\u00020.0-HÆ\u0003¢\u0006\u0002\u0010hJ\u0010\u0010ã\u0001\u001a\b\u0012\u0004\u0012\u00020100HÆ\u0003J\n\u0010ä\u0001\u001a\u00020\bHÆ\u0003J\n\u0010å\u0001\u001a\u00020\bHÆ\u0003J\n\u0010æ\u0001\u001a\u00020\bHÆ\u0003J\n\u0010ç\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010è\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010é\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010ê\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010ë\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010ì\u0001\u001a\u00020\bHÆ\u0003J\n\u0010í\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010î\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010ï\u0001\u001a\u00020\bHÆ\u0003J\n\u0010ð\u0001\u001a\u00020\bHÆ\u0003J\n\u0010ñ\u0001\u001a\u00020\bHÆ\u0003J\n\u0010ò\u0001\u001a\u00020\bHÆ\u0003J\n\u0010ó\u0001\u001a\u00020\bHÆ\u0003J\n\u0010ô\u0001\u001a\u00020\bHÆ\u0003J\n\u0010õ\u0001\u001a\u00020\bHÆ\u0003J\n\u0010ö\u0001\u001a\u00020\bHÆ\u0003J\n\u0010÷\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010ø\u0001\u001a\u00020\u0003HÆ\u0003JÖ\u0004\u0010ù\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\u000f\u001a\u00020\b2\b\b\u0002\u0010\u0010\u001a\u00020\b2\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\b2\b\b\u0002\u0010\u0016\u001a\u00020\b2\b\b\u0002\u0010\u0017\u001a\u00020\b2\b\b\u0002\u0010\u0018\u001a\u00020\b2\b\b\u0002\u0010\u0019\u001a\u00020\u00032\b\b\u0002\u0010\u001a\u001a\u00020\u00032\b\b\u0002\u0010\u001b\u001a\u00020\b2\b\b\u0002\u0010\u001c\u001a\u00020\b2\b\b\u0002\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u001f\u001a\u00020\b2\b\b\u0002\u0010 \u001a\u00020\u00032\b\b\u0002\u0010!\u001a\u00020\b2\b\b\u0002\u0010\"\u001a\u00020\b2\b\b\u0002\u0010#\u001a\u00020\b2\b\b\u0002\u0010$\u001a\u00020\b2\b\b\u0002\u0010%\u001a\u00020\u00032\b\b\u0002\u0010&\u001a\u00020\b2\b\b\u0002\u0010'\u001a\u00020\b2\b\b\u0002\u0010(\u001a\u00020\b2\b\b\u0002\u0010)\u001a\u00020\b2\b\b\u0002\u0010*\u001a\u00020\u00032\b\b\u0002\u0010+\u001a\u00020\b2\u000e\b\u0002\u0010,\u001a\b\u0012\u0004\u0012\u00020.0-2\u000e\b\u0002\u0010/\u001a\b\u0012\u0004\u0012\u000201002\b\b\u0002\u00102\u001a\u00020\b2\b\b\u0002\u00103\u001a\u00020\b2\b\b\u0002\u00104\u001a\u00020\b2\b\b\u0002\u00105\u001a\u00020\u00032\b\b\u0002\u00106\u001a\u00020\u00032\b\b\u0002\u00107\u001a\u00020\u00032\b\b\u0002\u00108\u001a\u00020\u00032\b\b\u0002\u00109\u001a\u00020\u00032\b\b\u0002\u0010:\u001a\u00020\u00032\b\b\u0002\u0010;\u001a\u00020\u00032\b\b\u0002\u0010<\u001a\u00020\b2\b\b\u0002\u0010=\u001a\u00020\b2\b\b\u0002\u0010>\u001a\u00020\b2\b\b\u0002\u0010?\u001a\u00020\b2\b\b\u0002\u0010@\u001a\u00020\b2\b\b\u0002\u0010A\u001a\u00020\bHÆ\u0001¢\u0006\u0003\u0010ú\u0001J\u0015\u0010û\u0001\u001a\u00020\u00032\t\u0010ü\u0001\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\t\u0010ý\u0001\u001a\u00020\bH\u0016J\n\u0010þ\u0001\u001a\u00020\u001eHÖ\u0001R \u0010/\u001a\b\u0012\u0004\u0012\u00020100X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\u001a\u00104\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\u001a\u00102\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bK\u0010H\"\u0004\bL\u0010JR\u001a\u00103\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010H\"\u0004\bN\u0010JR\u001a\u00105\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\u001a\u0010\u0012\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bS\u0010P\"\u0004\bT\u0010RR\u001a\u0010\t\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bU\u0010H\"\u0004\bV\u0010JR\u001a\u0010\n\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bW\u0010H\"\u0004\bX\u0010JR\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bY\u0010H\"\u0004\bZ\u0010JR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b[\u0010P\"\u0004\b\\\u0010RR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b]\u0010P\"\u0004\b^\u0010RR\u001a\u0010\u001c\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b_\u0010H\"\u0004\b`\u0010JR\u001a\u0010\u001a\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\ba\u0010P\"\u0004\bb\u0010RR\u001a\u0010\u001b\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bc\u0010H\"\u0004\bd\u0010JR\u001a\u0010\u0019\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\be\u0010P\"\u0004\bf\u0010RR\"\u0010,\u001a\b\u0012\u0004\u0012\u00020.0-X\u0086\u000e¢\u0006\u0010\n\u0002\u0010k\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR\u001a\u0010*\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bl\u0010P\"\u0004\bm\u0010RR\u001a\u0010+\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bn\u0010H\"\u0004\bo\u0010JR\u001a\u0010\u001d\u001a\u00020\u001eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bp\u0010q\"\u0004\br\u0010sR\u001a\u00106\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bt\u0010P\"\u0004\bu\u0010RR\u001a\u0010\u000b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bv\u0010P\"\u0004\bw\u0010RR\u001a\u0010\r\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bx\u0010H\"\u0004\by\u0010JR\u001a\u0010\u000e\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bz\u0010H\"\u0004\b{\u0010JR\u001a\u0010\u0010\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b|\u0010H\"\u0004\b}\u0010JR\u001a\u0010\u000f\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b~\u0010H\"\u0004\b\u007f\u0010JR\u001c\u0010\u0011\u001a\u00020\u0003X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0080\u0001\u0010P\"\u0005\b\u0081\u0001\u0010RR\u001c\u0010:\u001a\u00020\u0003X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0082\u0001\u0010P\"\u0005\b\u0083\u0001\u0010RR\u001c\u0010;\u001a\u00020\u0003X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0084\u0001\u0010P\"\u0005\b\u0085\u0001\u0010RR\u001c\u0010=\u001a\u00020\bX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0086\u0001\u0010H\"\u0005\b\u0087\u0001\u0010JR\u001c\u0010>\u001a\u00020\bX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0088\u0001\u0010H\"\u0005\b\u0089\u0001\u0010JR\u001c\u0010<\u001a\u00020\bX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008a\u0001\u0010H\"\u0005\b\u008b\u0001\u0010JR\u001c\u0010(\u001a\u00020\bX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008c\u0001\u0010H\"\u0005\b\u008d\u0001\u0010JR\u001c\u0010'\u001a\u00020\bX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008e\u0001\u0010H\"\u0005\b\u008f\u0001\u0010JR\u001c\u0010&\u001a\u00020\bX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0090\u0001\u0010H\"\u0005\b\u0091\u0001\u0010JR\u001c\u0010%\u001a\u00020\u0003X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0092\u0001\u0010P\"\u0005\b\u0093\u0001\u0010RR\u001c\u0010)\u001a\u00020\bX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0094\u0001\u0010H\"\u0005\b\u0095\u0001\u0010JR\u001c\u0010?\u001a\u00020\bX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0096\u0001\u0010H\"\u0005\b\u0097\u0001\u0010JR\u001c\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0098\u0001\u0010P\"\u0005\b\u0099\u0001\u0010RR\u001c\u0010\u0018\u001a\u00020\bX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u009a\u0001\u0010H\"\u0005\b\u009b\u0001\u0010JR\u001c\u0010A\u001a\u00020\bX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u009c\u0001\u0010H\"\u0005\b\u009d\u0001\u0010JR\u001c\u0010#\u001a\u00020\bX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u009e\u0001\u0010H\"\u0005\b\u009f\u0001\u0010JR\u001c\u0010\"\u001a\u00020\bX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b \u0001\u0010H\"\u0005\b¡\u0001\u0010JR\u001c\u0010 \u001a\u00020\u0003X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¢\u0001\u0010P\"\u0005\b£\u0001\u0010RR\u001c\u0010!\u001a\u00020\bX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¤\u0001\u0010H\"\u0005\b¥\u0001\u0010JR\u001c\u0010$\u001a\u00020\bX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¦\u0001\u0010H\"\u0005\b§\u0001\u0010JR\u001c\u0010\u0013\u001a\u00020\u0003X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¨\u0001\u0010P\"\u0005\b©\u0001\u0010RR\u001c\u0010\u001f\u001a\u00020\bX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bª\u0001\u0010H\"\u0005\b«\u0001\u0010JR\u001c\u00109\u001a\u00020\u0003X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¬\u0001\u0010P\"\u0005\b\u00ad\u0001\u0010RR\u001c\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b®\u0001\u0010P\"\u0005\b¯\u0001\u0010RR\u001c\u0010\f\u001a\u00020\u0003X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b°\u0001\u0010P\"\u0005\b±\u0001\u0010RR\u001c\u0010\u0016\u001a\u00020\bX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b²\u0001\u0010H\"\u0005\b³\u0001\u0010JR\u001c\u00108\u001a\u00020\u0003X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b´\u0001\u0010P\"\u0005\bµ\u0001\u0010RR\u001c\u00107\u001a\u00020\u0003X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¶\u0001\u0010P\"\u0005\b·\u0001\u0010RR\u001c\u0010@\u001a\u00020\bX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¸\u0001\u0010H\"\u0005\b¹\u0001\u0010JR\u001c\u0010\u0017\u001a\u00020\bX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bº\u0001\u0010H\"\u0005\b»\u0001\u0010JR\u001c\u0010\u0014\u001a\u00020\u0003X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¼\u0001\u0010P\"\u0005\b½\u0001\u0010RR\u001c\u0010\u0015\u001a\u00020\bX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¾\u0001\u0010H\"\u0005\b¿\u0001\u0010J¨\u0006ÿ\u0001"}, d2 = {"Lcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;", "", "callSwitch", "", "messagePushSwitch", "smsPushSwitch", "bpSwitch", "bpStart", "", "bpEnd", "bpInterval", "hrDetection", "tempDetection", "hrInterval", "hrStart", "hrTooLow", "hrTooHigh", "hrvEnable", "bo2Detection", "pressureDetection", "wristSense", "wristSenseHand", "timeFormat", "weatherFormat", "metricUnit", "disturbSwitch", "disturbManualSwitch", "disturbStart", "disturbEnd", "firmwareVersion", "", "screenLight", "prayRemindSwitch", "prayStart", "prayEnd", "prayDuring", "prayWeek", "longSitSwitch", "longSitStart", "longSitEnd", "longSitDuring", "longSitWeek", "drinkSwitch", "drinkWeek", "drinkArray", "", "Lcom/qcwireless/smart/ui/base/bean/device/DrinkBean;", "alarmList", "", "Lcom/qcwireless/smart/ui/base/bean/device/AlarmBean;", "avatarScreen", "avatarWidth", "avatarHeight", "batteryWarming", "gestureSwitch", "touchSwitch", "touchSleep", "screenSetting", "leftOrRight", "lightAllDay", "lightStart", "lightEnd", "lightLevel", "maxLightLevel", "warmingHeart", "open", "(ZZZZIIIZZIIIIZZZZIIIIZZIILjava/lang/String;IZIIIIZIIIIZI[Lcom/qcwireless/smart/ui/base/bean/device/DrinkBean;Ljava/util/List;IIIZZZZZZZIIIIII)V", "getAlarmList", "()Ljava/util/List;", "setAlarmList", "(Ljava/util/List;)V", "getAvatarHeight", "()I", "setAvatarHeight", "(I)V", "getAvatarScreen", "setAvatarScreen", "getAvatarWidth", "setAvatarWidth", "getBatteryWarming", "()Z", "setBatteryWarming", "(Z)V", "getBo2Detection", "setBo2Detection", "getBpEnd", "setBpEnd", "getBpInterval", "setBpInterval", "getBpStart", "setBpStart", "getBpSwitch", "setBpSwitch", "getCallSwitch", "setCallSwitch", "getDisturbEnd", "setDisturbEnd", "getDisturbManualSwitch", "setDisturbManualSwitch", "getDisturbStart", "setDisturbStart", "getDisturbSwitch", "setDisturbSwitch", "getDrinkArray", "()[Lcom/qcwireless/smart/ui/base/bean/device/DrinkBean;", "setDrinkArray", "([Lcom/qcwireless/smart/ui/base/bean/device/DrinkBean;)V", "[Lcom/qcwireless/smart/ui/base/bean/device/DrinkBean;", "getDrinkSwitch", "setDrinkSwitch", "getDrinkWeek", "setDrinkWeek", "getFirmwareVersion", "()Ljava/lang/String;", "setFirmwareVersion", "(Ljava/lang/String;)V", "getGestureSwitch", "setGestureSwitch", "getHrDetection", "setHrDetection", "getHrInterval", "setHrInterval", "getHrStart", "setHrStart", "getHrTooHigh", "setHrTooHigh", "getHrTooLow", "setHrTooLow", "getHrvEnable", "setHrvEnable", "getLeftOrRight", "setLeftOrRight", "getLightAllDay", "setLightAllDay", "getLightEnd", "setLightEnd", "getLightLevel", "setLightLevel", "getLightStart", "setLightStart", "getLongSitDuring", "setLongSitDuring", "getLongSitEnd", "setLongSitEnd", "getLongSitStart", "setLongSitStart", "getLongSitSwitch", "setLongSitSwitch", "getLongSitWeek", "setLongSitWeek", "getMaxLightLevel", "setMaxLightLevel", "getMessagePushSwitch", "setMessagePushSwitch", "getMetricUnit", "setMetricUnit", "getOpen", "setOpen", "getPrayDuring", "setPrayDuring", "getPrayEnd", "setPrayEnd", "getPrayRemindSwitch", "setPrayRemindSwitch", "getPrayStart", "setPrayStart", "getPrayWeek", "setPrayWeek", "getPressureDetection", "setPressureDetection", "getScreenLight", "setScreenLight", "getScreenSetting", "setScreenSetting", "getSmsPushSwitch", "setSmsPushSwitch", "getTempDetection", "setTempDetection", "getTimeFormat", "setTimeFormat", "getTouchSleep", "setTouchSleep", "getTouchSwitch", "setTouchSwitch", "getWarmingHeart", "setWarmingHeart", "getWeatherFormat", "setWeatherFormat", "getWristSense", "setWristSense", "getWristSenseHand", "setWristSenseHand", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component3", "component30", "component31", "component32", "component33", "component34", "component35", "component36", "component37", "component38", "component39", "component4", "component40", "component41", "component42", "component43", "component44", "component45", "component46", "component47", "component48", "component49", "component5", "component50", "component51", "component52", "component53", "component54", "component55", "component56", "component57", "component6", "component7", "component8", "component9", "copy", "(ZZZZIIIZZIIIIZZZZIIIIZZIILjava/lang/String;IZIIIIZIIIIZI[Lcom/qcwireless/smart/ui/base/bean/device/DrinkBean;Ljava/util/List;IIIZZZZZZZIIIIII)Lcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;", "equals", "other", "hashCode", "toString", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class DeviceSetting {

    @NotNull
    private List<AlarmBean> alarmList;
    private int avatarHeight;
    private int avatarScreen;
    private int avatarWidth;
    private boolean batteryWarming;
    private boolean bo2Detection;
    private int bpEnd;
    private int bpInterval;
    private int bpStart;
    private boolean bpSwitch;
    private boolean callSwitch;
    private int disturbEnd;
    private boolean disturbManualSwitch;
    private int disturbStart;
    private boolean disturbSwitch;

    @NotNull
    private DrinkBean[] drinkArray;
    private boolean drinkSwitch;
    private int drinkWeek;

    @NotNull
    private String firmwareVersion;
    private boolean gestureSwitch;
    private boolean hrDetection;
    private int hrInterval;
    private int hrStart;
    private int hrTooHigh;
    private int hrTooLow;
    private boolean hrvEnable;
    private boolean leftOrRight;
    private boolean lightAllDay;
    private int lightEnd;
    private int lightLevel;
    private int lightStart;
    private int longSitDuring;
    private int longSitEnd;
    private int longSitStart;
    private boolean longSitSwitch;
    private int longSitWeek;
    private int maxLightLevel;
    private boolean messagePushSwitch;
    private int metricUnit;
    private int open;
    private int prayDuring;
    private int prayEnd;
    private boolean prayRemindSwitch;
    private int prayStart;
    private int prayWeek;
    private boolean pressureDetection;
    private int screenLight;
    private boolean screenSetting;
    private boolean smsPushSwitch;
    private boolean tempDetection;
    private int timeFormat;
    private boolean touchSleep;
    private boolean touchSwitch;
    private int warmingHeart;
    private int weatherFormat;
    private boolean wristSense;
    private int wristSenseHand;

    public DeviceSetting() {
        this(false, false, false, false, 0, 0, 0, false, false, 0, 0, 0, 0, false, false, false, false, 0, 0, 0, 0, false, false, 0, 0, null, 0, false, 0, 0, 0, 0, false, 0, 0, 0, 0, false, 0, null, null, 0, 0, 0, false, false, false, false, false, false, false, 0, 0, 0, 0, 0, 0, -1, 33554431, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getCallSwitch() {
        return this.callSwitch;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getHrInterval() {
        return this.hrInterval;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getHrStart() {
        return this.hrStart;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final int getHrTooLow() {
        return this.hrTooLow;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final int getHrTooHigh() {
        return this.hrTooHigh;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final boolean getHrvEnable() {
        return this.hrvEnable;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final boolean getBo2Detection() {
        return this.bo2Detection;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final boolean getPressureDetection() {
        return this.pressureDetection;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final boolean getWristSense() {
        return this.wristSense;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final int getWristSenseHand() {
        return this.wristSenseHand;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final int getTimeFormat() {
        return this.timeFormat;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getMessagePushSwitch() {
        return this.messagePushSwitch;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final int getWeatherFormat() {
        return this.weatherFormat;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final int getMetricUnit() {
        return this.metricUnit;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final boolean getDisturbSwitch() {
        return this.disturbSwitch;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final boolean getDisturbManualSwitch() {
        return this.disturbManualSwitch;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final int getDisturbStart() {
        return this.disturbStart;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final int getDisturbEnd() {
        return this.disturbEnd;
    }

    @NotNull
    /* JADX INFO: renamed from: component26, reason: from getter */
    public final String getFirmwareVersion() {
        return this.firmwareVersion;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final int getScreenLight() {
        return this.screenLight;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    public final boolean getPrayRemindSwitch() {
        return this.prayRemindSwitch;
    }

    /* JADX INFO: renamed from: component29, reason: from getter */
    public final int getPrayStart() {
        return this.prayStart;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getSmsPushSwitch() {
        return this.smsPushSwitch;
    }

    /* JADX INFO: renamed from: component30, reason: from getter */
    public final int getPrayEnd() {
        return this.prayEnd;
    }

    /* JADX INFO: renamed from: component31, reason: from getter */
    public final int getPrayDuring() {
        return this.prayDuring;
    }

    /* JADX INFO: renamed from: component32, reason: from getter */
    public final int getPrayWeek() {
        return this.prayWeek;
    }

    /* JADX INFO: renamed from: component33, reason: from getter */
    public final boolean getLongSitSwitch() {
        return this.longSitSwitch;
    }

    /* JADX INFO: renamed from: component34, reason: from getter */
    public final int getLongSitStart() {
        return this.longSitStart;
    }

    /* JADX INFO: renamed from: component35, reason: from getter */
    public final int getLongSitEnd() {
        return this.longSitEnd;
    }

    /* JADX INFO: renamed from: component36, reason: from getter */
    public final int getLongSitDuring() {
        return this.longSitDuring;
    }

    /* JADX INFO: renamed from: component37, reason: from getter */
    public final int getLongSitWeek() {
        return this.longSitWeek;
    }

    /* JADX INFO: renamed from: component38, reason: from getter */
    public final boolean getDrinkSwitch() {
        return this.drinkSwitch;
    }

    /* JADX INFO: renamed from: component39, reason: from getter */
    public final int getDrinkWeek() {
        return this.drinkWeek;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getBpSwitch() {
        return this.bpSwitch;
    }

    @NotNull
    /* JADX INFO: renamed from: component40, reason: from getter */
    public final DrinkBean[] getDrinkArray() {
        return this.drinkArray;
    }

    @NotNull
    public final List<AlarmBean> component41() {
        return this.alarmList;
    }

    /* JADX INFO: renamed from: component42, reason: from getter */
    public final int getAvatarScreen() {
        return this.avatarScreen;
    }

    /* JADX INFO: renamed from: component43, reason: from getter */
    public final int getAvatarWidth() {
        return this.avatarWidth;
    }

    /* JADX INFO: renamed from: component44, reason: from getter */
    public final int getAvatarHeight() {
        return this.avatarHeight;
    }

    /* JADX INFO: renamed from: component45, reason: from getter */
    public final boolean getBatteryWarming() {
        return this.batteryWarming;
    }

    /* JADX INFO: renamed from: component46, reason: from getter */
    public final boolean getGestureSwitch() {
        return this.gestureSwitch;
    }

    /* JADX INFO: renamed from: component47, reason: from getter */
    public final boolean getTouchSwitch() {
        return this.touchSwitch;
    }

    /* JADX INFO: renamed from: component48, reason: from getter */
    public final boolean getTouchSleep() {
        return this.touchSleep;
    }

    /* JADX INFO: renamed from: component49, reason: from getter */
    public final boolean getScreenSetting() {
        return this.screenSetting;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getBpStart() {
        return this.bpStart;
    }

    /* JADX INFO: renamed from: component50, reason: from getter */
    public final boolean getLeftOrRight() {
        return this.leftOrRight;
    }

    /* JADX INFO: renamed from: component51, reason: from getter */
    public final boolean getLightAllDay() {
        return this.lightAllDay;
    }

    /* JADX INFO: renamed from: component52, reason: from getter */
    public final int getLightStart() {
        return this.lightStart;
    }

    /* JADX INFO: renamed from: component53, reason: from getter */
    public final int getLightEnd() {
        return this.lightEnd;
    }

    /* JADX INFO: renamed from: component54, reason: from getter */
    public final int getLightLevel() {
        return this.lightLevel;
    }

    /* JADX INFO: renamed from: component55, reason: from getter */
    public final int getMaxLightLevel() {
        return this.maxLightLevel;
    }

    /* JADX INFO: renamed from: component56, reason: from getter */
    public final int getWarmingHeart() {
        return this.warmingHeart;
    }

    /* JADX INFO: renamed from: component57, reason: from getter */
    public final int getOpen() {
        return this.open;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getBpEnd() {
        return this.bpEnd;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getBpInterval() {
        return this.bpInterval;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getHrDetection() {
        return this.hrDetection;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getTempDetection() {
        return this.tempDetection;
    }

    @NotNull
    public final DeviceSetting copy(boolean callSwitch, boolean messagePushSwitch, boolean smsPushSwitch, boolean bpSwitch, int bpStart, int bpEnd, int bpInterval, boolean hrDetection, boolean tempDetection, int hrInterval, int hrStart, int hrTooLow, int hrTooHigh, boolean hrvEnable, boolean bo2Detection, boolean pressureDetection, boolean wristSense, int wristSenseHand, int timeFormat, int weatherFormat, int metricUnit, boolean disturbSwitch, boolean disturbManualSwitch, int disturbStart, int disturbEnd, @NotNull String firmwareVersion, int screenLight, boolean prayRemindSwitch, int prayStart, int prayEnd, int prayDuring, int prayWeek, boolean longSitSwitch, int longSitStart, int longSitEnd, int longSitDuring, int longSitWeek, boolean drinkSwitch, int drinkWeek, @NotNull DrinkBean[] drinkArray, @NotNull List<AlarmBean> alarmList, int avatarScreen, int avatarWidth, int avatarHeight, boolean batteryWarming, boolean gestureSwitch, boolean touchSwitch, boolean touchSleep, boolean screenSetting, boolean leftOrRight, boolean lightAllDay, int lightStart, int lightEnd, int lightLevel, int maxLightLevel, int warmingHeart, int open) {
        Intrinsics.checkNotNullParameter(firmwareVersion, "firmwareVersion");
        Intrinsics.checkNotNullParameter(drinkArray, "drinkArray");
        Intrinsics.checkNotNullParameter(alarmList, "alarmList");
        return new DeviceSetting(callSwitch, messagePushSwitch, smsPushSwitch, bpSwitch, bpStart, bpEnd, bpInterval, hrDetection, tempDetection, hrInterval, hrStart, hrTooLow, hrTooHigh, hrvEnable, bo2Detection, pressureDetection, wristSense, wristSenseHand, timeFormat, weatherFormat, metricUnit, disturbSwitch, disturbManualSwitch, disturbStart, disturbEnd, firmwareVersion, screenLight, prayRemindSwitch, prayStart, prayEnd, prayDuring, prayWeek, longSitSwitch, longSitStart, longSitEnd, longSitDuring, longSitWeek, drinkSwitch, drinkWeek, drinkArray, alarmList, avatarScreen, avatarWidth, avatarHeight, batteryWarming, gestureSwitch, touchSwitch, touchSleep, screenSetting, leftOrRight, lightAllDay, lightStart, lightEnd, lightLevel, maxLightLevel, warmingHeart, open);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(DeviceSetting.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.qcwireless.smart.ui.base.bean.device.DeviceSetting");
        DeviceSetting deviceSetting = (DeviceSetting) other;
        if (this.callSwitch != deviceSetting.callSwitch || this.messagePushSwitch != deviceSetting.messagePushSwitch || this.smsPushSwitch != deviceSetting.smsPushSwitch || this.bpSwitch != deviceSetting.bpSwitch || this.bpStart != deviceSetting.bpStart || this.bpEnd != deviceSetting.bpEnd || this.bpInterval != deviceSetting.bpInterval || this.hrDetection != deviceSetting.hrDetection || this.wristSense != deviceSetting.wristSense || this.wristSenseHand != deviceSetting.wristSenseHand || this.timeFormat != deviceSetting.timeFormat || this.weatherFormat != deviceSetting.weatherFormat || this.metricUnit != deviceSetting.metricUnit || this.disturbSwitch != deviceSetting.disturbSwitch || this.disturbStart != deviceSetting.disturbStart || this.disturbEnd != deviceSetting.disturbEnd || !Intrinsics.areEqual(this.firmwareVersion, deviceSetting.firmwareVersion) || this.screenLight != deviceSetting.screenLight || this.longSitSwitch != deviceSetting.longSitSwitch || this.longSitStart != deviceSetting.longSitStart || this.longSitEnd != deviceSetting.longSitEnd || this.longSitDuring != deviceSetting.longSitDuring || this.longSitWeek != deviceSetting.longSitWeek || this.prayRemindSwitch != deviceSetting.prayRemindSwitch || this.prayStart != deviceSetting.prayStart || this.prayEnd != deviceSetting.prayEnd || this.prayDuring != deviceSetting.prayDuring || this.prayWeek != deviceSetting.prayWeek || this.drinkSwitch != deviceSetting.drinkSwitch || this.drinkWeek != deviceSetting.drinkWeek || !Arrays.equals(this.drinkArray, deviceSetting.drinkArray) || !Intrinsics.areEqual(this.alarmList, deviceSetting.alarmList)) {
            return false;
        }
        int i = this.warmingHeart;
        int i2 = deviceSetting.warmingHeart;
        return i == i2 && this.open == i2;
    }

    @NotNull
    public final List<AlarmBean> getAlarmList() {
        return this.alarmList;
    }

    public final int getAvatarHeight() {
        return this.avatarHeight;
    }

    public final int getAvatarScreen() {
        return this.avatarScreen;
    }

    public final int getAvatarWidth() {
        return this.avatarWidth;
    }

    public final boolean getBatteryWarming() {
        return this.batteryWarming;
    }

    public final boolean getBo2Detection() {
        return this.bo2Detection;
    }

    public final int getBpEnd() {
        return this.bpEnd;
    }

    public final int getBpInterval() {
        return this.bpInterval;
    }

    public final int getBpStart() {
        return this.bpStart;
    }

    public final boolean getBpSwitch() {
        return this.bpSwitch;
    }

    public final boolean getCallSwitch() {
        return this.callSwitch;
    }

    public final int getDisturbEnd() {
        return this.disturbEnd;
    }

    public final boolean getDisturbManualSwitch() {
        return this.disturbManualSwitch;
    }

    public final int getDisturbStart() {
        return this.disturbStart;
    }

    public final boolean getDisturbSwitch() {
        return this.disturbSwitch;
    }

    @NotNull
    public final DrinkBean[] getDrinkArray() {
        return this.drinkArray;
    }

    public final boolean getDrinkSwitch() {
        return this.drinkSwitch;
    }

    public final int getDrinkWeek() {
        return this.drinkWeek;
    }

    @NotNull
    public final String getFirmwareVersion() {
        return this.firmwareVersion;
    }

    public final boolean getGestureSwitch() {
        return this.gestureSwitch;
    }

    public final boolean getHrDetection() {
        return this.hrDetection;
    }

    public final int getHrInterval() {
        return this.hrInterval;
    }

    public final int getHrStart() {
        return this.hrStart;
    }

    public final int getHrTooHigh() {
        return this.hrTooHigh;
    }

    public final int getHrTooLow() {
        return this.hrTooLow;
    }

    public final boolean getHrvEnable() {
        return this.hrvEnable;
    }

    public final boolean getLeftOrRight() {
        return this.leftOrRight;
    }

    public final boolean getLightAllDay() {
        return this.lightAllDay;
    }

    public final int getLightEnd() {
        return this.lightEnd;
    }

    public final int getLightLevel() {
        return this.lightLevel;
    }

    public final int getLightStart() {
        return this.lightStart;
    }

    public final int getLongSitDuring() {
        return this.longSitDuring;
    }

    public final int getLongSitEnd() {
        return this.longSitEnd;
    }

    public final int getLongSitStart() {
        return this.longSitStart;
    }

    public final boolean getLongSitSwitch() {
        return this.longSitSwitch;
    }

    public final int getLongSitWeek() {
        return this.longSitWeek;
    }

    public final int getMaxLightLevel() {
        return this.maxLightLevel;
    }

    public final boolean getMessagePushSwitch() {
        return this.messagePushSwitch;
    }

    public final int getMetricUnit() {
        return this.metricUnit;
    }

    public final int getOpen() {
        return this.open;
    }

    public final int getPrayDuring() {
        return this.prayDuring;
    }

    public final int getPrayEnd() {
        return this.prayEnd;
    }

    public final boolean getPrayRemindSwitch() {
        return this.prayRemindSwitch;
    }

    public final int getPrayStart() {
        return this.prayStart;
    }

    public final int getPrayWeek() {
        return this.prayWeek;
    }

    public final boolean getPressureDetection() {
        return this.pressureDetection;
    }

    public final int getScreenLight() {
        return this.screenLight;
    }

    public final boolean getScreenSetting() {
        return this.screenSetting;
    }

    public final boolean getSmsPushSwitch() {
        return this.smsPushSwitch;
    }

    public final boolean getTempDetection() {
        return this.tempDetection;
    }

    public final int getTimeFormat() {
        return this.timeFormat;
    }

    public final boolean getTouchSleep() {
        return this.touchSleep;
    }

    public final boolean getTouchSwitch() {
        return this.touchSwitch;
    }

    public final int getWarmingHeart() {
        return this.warmingHeart;
    }

    public final int getWeatherFormat() {
        return this.weatherFormat;
    }

    public final boolean getWristSense() {
        return this.wristSense;
    }

    public final int getWristSenseHand() {
        return this.wristSenseHand;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((Boolean.hashCode(this.callSwitch) * 31) + Boolean.hashCode(this.messagePushSwitch)) * 31) + Boolean.hashCode(this.smsPushSwitch)) * 31) + Boolean.hashCode(this.bpSwitch)) * 31) + this.bpStart) * 31) + this.bpEnd) * 31) + this.bpInterval) * 31) + Boolean.hashCode(this.hrDetection)) * 31) + Boolean.hashCode(this.wristSense)) * 31) + this.wristSenseHand) * 31) + this.timeFormat) * 31) + this.weatherFormat) * 31) + this.metricUnit) * 31) + Boolean.hashCode(this.disturbSwitch)) * 31) + this.disturbStart) * 31) + this.disturbEnd) * 31) + this.firmwareVersion.hashCode()) * 31) + this.screenLight) * 31) + Boolean.hashCode(this.longSitSwitch)) * 31) + this.longSitStart) * 31) + this.longSitEnd) * 31) + this.longSitDuring) * 31) + this.longSitWeek) * 31) + Boolean.hashCode(this.prayRemindSwitch)) * 31) + this.prayStart) * 31) + this.prayEnd) * 31) + this.prayDuring) * 31) + this.prayWeek) * 31) + Boolean.hashCode(this.drinkSwitch)) * 31) + this.drinkWeek) * 31) + Arrays.hashCode(this.drinkArray)) * 31) + this.alarmList.hashCode();
    }

    public final void setAlarmList(@NotNull List<AlarmBean> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.alarmList = list;
    }

    public final void setAvatarHeight(int i) {
        this.avatarHeight = i;
    }

    public final void setAvatarScreen(int i) {
        this.avatarScreen = i;
    }

    public final void setAvatarWidth(int i) {
        this.avatarWidth = i;
    }

    public final void setBatteryWarming(boolean z) {
        this.batteryWarming = z;
    }

    public final void setBo2Detection(boolean z) {
        this.bo2Detection = z;
    }

    public final void setBpEnd(int i) {
        this.bpEnd = i;
    }

    public final void setBpInterval(int i) {
        this.bpInterval = i;
    }

    public final void setBpStart(int i) {
        this.bpStart = i;
    }

    public final void setBpSwitch(boolean z) {
        this.bpSwitch = z;
    }

    public final void setCallSwitch(boolean z) {
        this.callSwitch = z;
    }

    public final void setDisturbEnd(int i) {
        this.disturbEnd = i;
    }

    public final void setDisturbManualSwitch(boolean z) {
        this.disturbManualSwitch = z;
    }

    public final void setDisturbStart(int i) {
        this.disturbStart = i;
    }

    public final void setDisturbSwitch(boolean z) {
        this.disturbSwitch = z;
    }

    public final void setDrinkArray(@NotNull DrinkBean[] drinkBeanArr) {
        Intrinsics.checkNotNullParameter(drinkBeanArr, "<set-?>");
        this.drinkArray = drinkBeanArr;
    }

    public final void setDrinkSwitch(boolean z) {
        this.drinkSwitch = z;
    }

    public final void setDrinkWeek(int i) {
        this.drinkWeek = i;
    }

    public final void setFirmwareVersion(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.firmwareVersion = str;
    }

    public final void setGestureSwitch(boolean z) {
        this.gestureSwitch = z;
    }

    public final void setHrDetection(boolean z) {
        this.hrDetection = z;
    }

    public final void setHrInterval(int i) {
        this.hrInterval = i;
    }

    public final void setHrStart(int i) {
        this.hrStart = i;
    }

    public final void setHrTooHigh(int i) {
        this.hrTooHigh = i;
    }

    public final void setHrTooLow(int i) {
        this.hrTooLow = i;
    }

    public final void setHrvEnable(boolean z) {
        this.hrvEnable = z;
    }

    public final void setLeftOrRight(boolean z) {
        this.leftOrRight = z;
    }

    public final void setLightAllDay(boolean z) {
        this.lightAllDay = z;
    }

    public final void setLightEnd(int i) {
        this.lightEnd = i;
    }

    public final void setLightLevel(int i) {
        this.lightLevel = i;
    }

    public final void setLightStart(int i) {
        this.lightStart = i;
    }

    public final void setLongSitDuring(int i) {
        this.longSitDuring = i;
    }

    public final void setLongSitEnd(int i) {
        this.longSitEnd = i;
    }

    public final void setLongSitStart(int i) {
        this.longSitStart = i;
    }

    public final void setLongSitSwitch(boolean z) {
        this.longSitSwitch = z;
    }

    public final void setLongSitWeek(int i) {
        this.longSitWeek = i;
    }

    public final void setMaxLightLevel(int i) {
        this.maxLightLevel = i;
    }

    public final void setMessagePushSwitch(boolean z) {
        this.messagePushSwitch = z;
    }

    public final void setMetricUnit(int i) {
        this.metricUnit = i;
    }

    public final void setOpen(int i) {
        this.open = i;
    }

    public final void setPrayDuring(int i) {
        this.prayDuring = i;
    }

    public final void setPrayEnd(int i) {
        this.prayEnd = i;
    }

    public final void setPrayRemindSwitch(boolean z) {
        this.prayRemindSwitch = z;
    }

    public final void setPrayStart(int i) {
        this.prayStart = i;
    }

    public final void setPrayWeek(int i) {
        this.prayWeek = i;
    }

    public final void setPressureDetection(boolean z) {
        this.pressureDetection = z;
    }

    public final void setScreenLight(int i) {
        this.screenLight = i;
    }

    public final void setScreenSetting(boolean z) {
        this.screenSetting = z;
    }

    public final void setSmsPushSwitch(boolean z) {
        this.smsPushSwitch = z;
    }

    public final void setTempDetection(boolean z) {
        this.tempDetection = z;
    }

    public final void setTimeFormat(int i) {
        this.timeFormat = i;
    }

    public final void setTouchSleep(boolean z) {
        this.touchSleep = z;
    }

    public final void setTouchSwitch(boolean z) {
        this.touchSwitch = z;
    }

    public final void setWarmingHeart(int i) {
        this.warmingHeart = i;
    }

    public final void setWeatherFormat(int i) {
        this.weatherFormat = i;
    }

    public final void setWristSense(boolean z) {
        this.wristSense = z;
    }

    public final void setWristSenseHand(int i) {
        this.wristSenseHand = i;
    }

    @NotNull
    public String toString() {
        return "DeviceSetting(callSwitch=" + this.callSwitch + ", messagePushSwitch=" + this.messagePushSwitch + ", smsPushSwitch=" + this.smsPushSwitch + ", bpSwitch=" + this.bpSwitch + ", bpStart=" + this.bpStart + ", bpEnd=" + this.bpEnd + ", bpInterval=" + this.bpInterval + ", hrDetection=" + this.hrDetection + ", tempDetection=" + this.tempDetection + ", hrInterval=" + this.hrInterval + ", hrStart=" + this.hrStart + ", hrTooLow=" + this.hrTooLow + ", hrTooHigh=" + this.hrTooHigh + ", hrvEnable=" + this.hrvEnable + ", bo2Detection=" + this.bo2Detection + ", pressureDetection=" + this.pressureDetection + ", wristSense=" + this.wristSense + ", wristSenseHand=" + this.wristSenseHand + ", timeFormat=" + this.timeFormat + ", weatherFormat=" + this.weatherFormat + ", metricUnit=" + this.metricUnit + ", disturbSwitch=" + this.disturbSwitch + ", disturbManualSwitch=" + this.disturbManualSwitch + ", disturbStart=" + this.disturbStart + ", disturbEnd=" + this.disturbEnd + ", firmwareVersion=" + this.firmwareVersion + ", screenLight=" + this.screenLight + ", prayRemindSwitch=" + this.prayRemindSwitch + ", prayStart=" + this.prayStart + ", prayEnd=" + this.prayEnd + ", prayDuring=" + this.prayDuring + ", prayWeek=" + this.prayWeek + ", longSitSwitch=" + this.longSitSwitch + ", longSitStart=" + this.longSitStart + ", longSitEnd=" + this.longSitEnd + ", longSitDuring=" + this.longSitDuring + ", longSitWeek=" + this.longSitWeek + ", drinkSwitch=" + this.drinkSwitch + ", drinkWeek=" + this.drinkWeek + ", drinkArray=" + Arrays.toString(this.drinkArray) + ", alarmList=" + this.alarmList + ", avatarScreen=" + this.avatarScreen + ", avatarWidth=" + this.avatarWidth + ", avatarHeight=" + this.avatarHeight + ", batteryWarming=" + this.batteryWarming + ", gestureSwitch=" + this.gestureSwitch + ", touchSwitch=" + this.touchSwitch + ", touchSleep=" + this.touchSleep + ", screenSetting=" + this.screenSetting + ", leftOrRight=" + this.leftOrRight + ", lightAllDay=" + this.lightAllDay + ", lightStart=" + this.lightStart + ", lightEnd=" + this.lightEnd + ", lightLevel=" + this.lightLevel + ", maxLightLevel=" + this.maxLightLevel + ", warmingHeart=" + this.warmingHeart + ", open=" + this.open + ")";
    }

    public DeviceSetting(boolean z, boolean z2, boolean z3, boolean z4, int i, int i2, int i3, boolean z5, boolean z6, int i4, int i5, int i6, int i7, boolean z7, boolean z8, boolean z9, boolean z10, int i8, int i9, int i10, int i11, boolean z11, boolean z12, int i12, int i13, @NotNull String firmwareVersion, int i14, boolean z13, int i15, int i16, int i17, int i18, boolean z14, int i19, int i20, int i21, int i22, boolean z15, int i23, @NotNull DrinkBean[] drinkArray, @NotNull List<AlarmBean> alarmList, int i24, int i25, int i26, boolean z16, boolean z17, boolean z18, boolean z19, boolean z20, boolean z21, boolean z22, int i27, int i28, int i29, int i30, int i31, int i32) {
        Intrinsics.checkNotNullParameter(firmwareVersion, "firmwareVersion");
        Intrinsics.checkNotNullParameter(drinkArray, "drinkArray");
        Intrinsics.checkNotNullParameter(alarmList, "alarmList");
        this.callSwitch = z;
        this.messagePushSwitch = z2;
        this.smsPushSwitch = z3;
        this.bpSwitch = z4;
        this.bpStart = i;
        this.bpEnd = i2;
        this.bpInterval = i3;
        this.hrDetection = z5;
        this.tempDetection = z6;
        this.hrInterval = i4;
        this.hrStart = i5;
        this.hrTooLow = i6;
        this.hrTooHigh = i7;
        this.hrvEnable = z7;
        this.bo2Detection = z8;
        this.pressureDetection = z9;
        this.wristSense = z10;
        this.wristSenseHand = i8;
        this.timeFormat = i9;
        this.weatherFormat = i10;
        this.metricUnit = i11;
        this.disturbSwitch = z11;
        this.disturbManualSwitch = z12;
        this.disturbStart = i12;
        this.disturbEnd = i13;
        this.firmwareVersion = firmwareVersion;
        this.screenLight = i14;
        this.prayRemindSwitch = z13;
        this.prayStart = i15;
        this.prayEnd = i16;
        this.prayDuring = i17;
        this.prayWeek = i18;
        this.longSitSwitch = z14;
        this.longSitStart = i19;
        this.longSitEnd = i20;
        this.longSitDuring = i21;
        this.longSitWeek = i22;
        this.drinkSwitch = z15;
        this.drinkWeek = i23;
        this.drinkArray = drinkArray;
        this.alarmList = alarmList;
        this.avatarScreen = i24;
        this.avatarWidth = i25;
        this.avatarHeight = i26;
        this.batteryWarming = z16;
        this.gestureSwitch = z17;
        this.touchSwitch = z18;
        this.touchSleep = z19;
        this.screenSetting = z20;
        this.leftOrRight = z21;
        this.lightAllDay = z22;
        this.lightStart = i27;
        this.lightEnd = i28;
        this.lightLevel = i29;
        this.maxLightLevel = i30;
        this.warmingHeart = i31;
        this.open = i32;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r108v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r109v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v19 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r49v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r51v2 */
    /* JADX WARN: Type inference failed for: r51v3 */
    /* JADX WARN: Type inference failed for: r51v4 */
    /* JADX WARN: Type inference failed for: r52v2 */
    /* JADX WARN: Type inference failed for: r52v3 */
    /* JADX WARN: Type inference failed for: r52v4 */
    public /* synthetic */ DeviceSetting(boolean z, boolean z2, boolean z3, boolean z4, int i, int i2, int i3, boolean z5, boolean z6, int i4, int i5, int i6, int i7, boolean z7, boolean z8, boolean z9, boolean z10, int i8, int i9, int i10, int i11, boolean z11, boolean z12, int i12, int i13, String str, int i14, boolean z13, int i15, int i16, int i17, int i18, boolean z14, int i19, int i20, int i21, int i22, boolean z15, int i23, DrinkBean[] drinkBeanArr, List list, int i24, int i25, int i26, boolean z16, boolean z17, boolean z18, boolean z19, boolean z20, boolean z21, boolean z22, int i27, int i28, int i29, int i30, int i31, int i32, int i33, int i34, DefaultConstructorMarker defaultConstructorMarker) {
        int i35;
        int i36;
        int i37;
        int i38;
        int i39;
        int i40;
        DrinkBean[] drinkBeanArr2;
        boolean z23 = (i33 & 1) != 0 ? false : z;
        boolean z24 = (i33 & 2) != 0 ? true : z2;
        boolean z25 = (i33 & 4) != 0 ? false : z3;
        boolean z26 = (i33 & 8) != 0 ? false : z4;
        int i41 = (i33 & 16) != 0 ? 0 : i;
        int i42 = (i33 & 32) != 0 ? 23 : i2;
        int i43 = (i33 & 64) != 0 ? 1 : i3;
        boolean z27 = (i33 & 128) != 0 ? false : z5;
        boolean z28 = (i33 & 256) != 0 ? false : z6;
        int i44 = (i33 & 512) != 0 ? 30 : i4;
        int i45 = (i33 & EqConstants.CodeIndex.REALTIME_EQ_2) != 0 ? 5 : i5;
        int i46 = (i33 & EqConstants.CodeIndex.GAMING_MODE_EQ) != 0 ? 0 : i6;
        int i47 = (i33 & 4096) != 0 ? 0 : i7;
        boolean z29 = (i33 & 8192) != 0 ? false : z7;
        boolean z30 = (i33 & 16384) != 0 ? false : z8;
        boolean z31 = (i33 & 32768) != 0 ? false : z9;
        boolean z32 = (i33 & ArrayPool.STANDARD_BUFFER_SIZE_BYTES) != 0 ? true : z10;
        int i48 = (i33 & 131072) != 0 ? 0 : i8;
        int i49 = (i33 & 262144) != 0 ? 0 : i9;
        int i50 = (i33 & 524288) != 0 ? 0 : i10;
        int i51 = (i33 & 1048576) != 0 ? 0 : i11;
        boolean z33 = (i33 & 2097152) != 0 ? false : z11;
        boolean z34 = (i33 & 4194304) != 0 ? false : z12;
        int i52 = (i33 & 8388608) != 0 ? 1320 : i12;
        int i53 = (i33 & 16777216) != 0 ? 480 : i13;
        String str2 = (i33 & 33554432) != 0 ? "--" : str;
        int i54 = (i33 & 67108864) != 0 ? 5 : i14;
        boolean z35 = (i33 & 134217728) != 0 ? false : z13;
        boolean z36 = z30;
        int i55 = (i33 & 268435456) != 0 ? 540 : i15;
        int i56 = (i33 & 536870912) != 0 ? 1080 : i16;
        int i57 = (i33 & 1073741824) != 0 ? 60 : i17;
        int i58 = (i33 & Target.SIZE_ORIGINAL) != 0 ? 128 : i18;
        boolean z37 = (i34 & 1) != 0 ? false : z14;
        int i59 = (i34 & 2) != 0 ? 540 : i19;
        int i60 = (i34 & 4) != 0 ? 1080 : i20;
        int i61 = (i34 & 8) != 0 ? 60 : i21;
        int i62 = (i34 & 16) != 0 ? 128 : i22;
        boolean z38 = (i34 & 32) != 0 ? false : z15;
        int i63 = (i34 & 64) == 0 ? i23 : 128;
        if ((i34 & 128) != 0) {
            i35 = i58;
            i36 = i47;
            i38 = i46;
            i37 = i45;
            i39 = 0;
            i40 = 1;
            drinkBeanArr2 = new DrinkBean[]{new DrinkBean("", 480, false), new DrinkBean("", 540, false), new DrinkBean("", 690, false), new DrinkBean("", 810, false), new DrinkBean("", 930, false), new DrinkBean("", 1050, false), new DrinkBean("", 1170, false), new DrinkBean("", 1215, false)};
        } else {
            i35 = i58;
            i36 = i47;
            i37 = i45;
            i38 = i46;
            i39 = 0;
            i40 = 1;
            drinkBeanArr2 = drinkBeanArr;
        }
        this(z23, z24, z25, z26, i41, i42, i43, z27, z28, i44, i37, i38, i36, z29, z36, z31, z32, i48, i49, i50, i51, z33, z34, i52, i53, str2, i54, z35, i55, i56, i57, i35, z37, i59, i60, i61, i62, z38, i63, drinkBeanArr2, (i34 & 256) != 0 ? new ArrayList() : list, (i34 & 512) != 0 ? i39 : i24, (i34 & EqConstants.CodeIndex.REALTIME_EQ_2) != 0 ? 84 : i25, (i34 & EqConstants.CodeIndex.GAMING_MODE_EQ) != 0 ? 84 : i26, (i34 & 4096) != 0 ? i40 : z16, (i34 & 8192) != 0 ? false : z17, (i34 & 16384) != 0 ? false : z18, (i34 & 32768) != 0 ? false : z19, (i34 & ArrayPool.STANDARD_BUFFER_SIZE_BYTES) != 0 ? false : z20, (i34 & 131072) != 0 ? i40 : z21, (i34 & 262144) != 0 ? i40 : z22, (i34 & 524288) != 0 ? 540 : i27, (i34 & 1048576) == 0 ? i28 : 1080, (i34 & 2097152) == 0 ? i29 : i40, (i34 & 4194304) != 0 ? 5 : i30, (i34 & 8388608) != 0 ? BDLocation.TypeCoarseLocation : i31, (i34 & 16777216) == 0 ? i32 : 2);
    }
}
