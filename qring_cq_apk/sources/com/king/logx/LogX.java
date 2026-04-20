package com.king.logx;

import com.king.logx.logger.CompositeLogger;
import com.king.logx.logger.DefaultLogger;
import com.king.logx.logger.ILogger;
import com.king.logx.logger.LogFormat;
import com.king.logx.logger.Logger;
import java.util.Arrays;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/king/logx/LogX;", "", "()V", "Companion", "logx_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class LogX {
    public static final int ASSERT = 7;
    public static final int DEBUG = 3;
    public static final int ERROR = 6;
    public static final int INFO = 4;
    public static final int VERBOSE = 2;
    public static final int WARN = 5;

    @NotNull
    private static final Set<String> internalIgnore;

    @NotNull
    private static Logger logger;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static boolean isDebug = true;

    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J/\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\f2\u0016\u0010\u001b\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u001d0\u001c\"\u0004\u0018\u00010\u001dH\u0017¢\u0006\u0002\u0010\u001eJ\u0012\u0010\u0018\u001a\u00020\u00192\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0017J9\u0010\u0018\u001a\u00020\u00192\b\u0010\u001f\u001a\u0004\u0018\u00010 2\b\u0010\u001a\u001a\u0004\u0018\u00010\f2\u0016\u0010\u001b\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u001d0\u001c\"\u0004\u0018\u00010\u001dH\u0017¢\u0006\u0002\u0010!J/\u0010\"\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\f2\u0016\u0010\u001b\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u001d0\u001c\"\u0004\u0018\u00010\u001dH\u0017¢\u0006\u0002\u0010\u001eJ\u0012\u0010\"\u001a\u00020\u00192\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0017J9\u0010\"\u001a\u00020\u00192\b\u0010\u001f\u001a\u0004\u0018\u00010 2\b\u0010\u001a\u001a\u0004\u0018\u00010\f2\u0016\u0010\u001b\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u001d0\u001c\"\u0004\u0018\u00010\u001dH\u0017¢\u0006\u0002\u0010!J\u0010\u0010#\u001a\u00020\u00012\u0006\u0010$\u001a\u00020%H\u0017J/\u0010&\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\f2\u0016\u0010\u001b\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u001d0\u001c\"\u0004\u0018\u00010\u001dH\u0017¢\u0006\u0002\u0010\u001eJ\u0012\u0010&\u001a\u00020\u00192\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0017J9\u0010&\u001a\u00020\u00192\b\u0010\u001f\u001a\u0004\u0018\u00010 2\b\u0010\u001a\u001a\u0004\u0018\u00010\f2\u0016\u0010\u001b\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u001d0\u001c\"\u0004\u0018\u00010\u001dH\u0017¢\u0006\u0002\u0010!J\u001a\u0010'\u001a\u00020\u00192\u0006\u0010(\u001a\u00020\u00042\b\u0010\u001a\u001a\u0004\u0018\u00010\fH\u0017J\u001a\u0010'\u001a\u00020\u00192\u0006\u0010(\u001a\u00020\u00042\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0017J$\u0010'\u001a\u00020\u00192\u0006\u0010(\u001a\u00020\u00042\b\u0010\u001f\u001a\u0004\u0018\u00010 2\b\u0010\u001a\u001a\u0004\u0018\u00010\fH\u0017J\u0010\u0010)\u001a\u00020\u00012\u0006\u0010*\u001a\u00020\u0004H\u0017J\u0010\u0010+\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u0016H\u0007J\u0010\u0010,\u001a\u00020\u00012\u0006\u0010,\u001a\u00020\fH\u0017J/\u0010-\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\f2\u0016\u0010\u001b\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u001d0\u001c\"\u0004\u0018\u00010\u001dH\u0017¢\u0006\u0002\u0010\u001eJ\u0012\u0010-\u001a\u00020\u00192\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0017J9\u0010-\u001a\u00020\u00192\b\u0010\u001f\u001a\u0004\u0018\u00010 2\b\u0010\u001a\u001a\u0004\u0018\u00010\f2\u0016\u0010\u001b\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u001d0\u001c\"\u0004\u0018\u00010\u001dH\u0017¢\u0006\u0002\u0010!J/\u0010.\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\f2\u0016\u0010\u001b\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u001d0\u001c\"\u0004\u0018\u00010\u001dH\u0017¢\u0006\u0002\u0010\u001eJ\u0012\u0010.\u001a\u00020\u00192\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0017J9\u0010.\u001a\u00020\u00192\b\u0010\u001f\u001a\u0004\u0018\u00010 2\b\u0010\u001a\u001a\u0004\u0018\u00010\f2\u0016\u0010\u001b\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u001d0\u001c\"\u0004\u0018\u00010\u001dH\u0017¢\u0006\u0002\u0010!J/\u0010/\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\f2\u0016\u0010\u001b\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u001d0\u001c\"\u0004\u0018\u00010\u001dH\u0017¢\u0006\u0002\u0010\u001eJ\u0012\u0010/\u001a\u00020\u00192\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0017J9\u0010/\u001a\u00020\u00192\b\u0010\u001f\u001a\u0004\u0018\u00010 2\b\u0010\u001a\u001a\u0004\u0018\u00010\f2\u0016\u0010\u001b\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u001d0\u001c\"\u0004\u0018\u00010\u001dH\u0017¢\u0006\u0002\u0010!R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u001c\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8@X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u00020\u00108@X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0015\u001a\u00020\u00168\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0000\u0012\u0004\b\u0017\u0010\u0002¨\u00060"}, d2 = {"Lcom/king/logx/LogX$Companion;", "Lcom/king/logx/logger/ILogger;", "()V", "ASSERT", "", "DEBUG", "ERROR", "INFO", "VERBOSE", "WARN", "internalIgnore", "", "", "getInternalIgnore$logx_release", "()Ljava/util/Set;", "isDebug", "", "isDebug$logx_release", "()Z", "setDebug$logx_release", "(Z)V", "logger", "Lcom/king/logx/logger/Logger;", "getLogger$annotations", "d", "", "message", "args", "", "", "(Ljava/lang/String;[Ljava/lang/Object;)V", "t", "", "(Ljava/lang/Throwable;Ljava/lang/String;[Ljava/lang/Object;)V", "e", "format", "logFormat", "Lcom/king/logx/logger/LogFormat;", "i", "log", "priority", "offset", "methodOffset", "setLogger", "tag", "v", "w", "wtf", "logx_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion implements ILogger {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        private static /* synthetic */ void getLogger$annotations() {
        }

        @Override // com.king.logx.logger.ILogger
        @JvmStatic
        public void d(@Nullable String message, @NotNull Object... args) {
            Intrinsics.checkNotNullParameter(args, "args");
            LogX.logger.d(message, Arrays.copyOf(args, args.length));
        }

        @Override // com.king.logx.logger.ILogger
        @JvmStatic
        public void e(@Nullable String message, @NotNull Object... args) {
            Intrinsics.checkNotNullParameter(args, "args");
            LogX.logger.e(message, Arrays.copyOf(args, args.length));
        }

        @Override // com.king.logx.logger.ILogger
        @JvmStatic
        @NotNull
        public ILogger format(@NotNull LogFormat logFormat) {
            Intrinsics.checkNotNullParameter(logFormat, "logFormat");
            LogX.logger.format(logFormat);
            return this;
        }

        public final /* synthetic */ Set getInternalIgnore$logx_release() {
            return LogX.internalIgnore;
        }

        @Override // com.king.logx.logger.ILogger
        @JvmStatic
        public void i(@Nullable String message, @NotNull Object... args) {
            Intrinsics.checkNotNullParameter(args, "args");
            LogX.logger.i(message, Arrays.copyOf(args, args.length));
        }

        public final /* synthetic */ boolean isDebug$logx_release() {
            return LogX.isDebug;
        }

        @Override // com.king.logx.logger.ILogger
        @JvmStatic
        public void log(int priority, @Nullable String message) {
            LogX.logger.log(priority, message);
        }

        @Override // com.king.logx.logger.ILogger
        @JvmStatic
        @NotNull
        public ILogger offset(int methodOffset) {
            LogX.logger.offset(methodOffset);
            return this;
        }

        public final void setDebug$logx_release(boolean z) {
            LogX.isDebug = z;
        }

        @JvmStatic
        public final void setLogger(@NotNull Logger logger) {
            Intrinsics.checkNotNullParameter(logger, "logger");
            LogX.logger = logger;
        }

        @Override // com.king.logx.logger.ILogger
        @JvmStatic
        @NotNull
        public ILogger tag(@NotNull String tag) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            LogX.logger.tag(tag);
            return this;
        }

        @Override // com.king.logx.logger.ILogger
        @JvmStatic
        public void v(@Nullable String message, @NotNull Object... args) {
            Intrinsics.checkNotNullParameter(args, "args");
            LogX.logger.v(message, Arrays.copyOf(args, args.length));
        }

        @Override // com.king.logx.logger.ILogger
        @JvmStatic
        public void w(@Nullable String message, @NotNull Object... args) {
            Intrinsics.checkNotNullParameter(args, "args");
            LogX.logger.w(message, Arrays.copyOf(args, args.length));
        }

        @Override // com.king.logx.logger.ILogger
        @JvmStatic
        public void wtf(@Nullable String message, @NotNull Object... args) {
            Intrinsics.checkNotNullParameter(args, "args");
            LogX.logger.wtf(message, Arrays.copyOf(args, args.length));
        }

        private Companion() {
        }

        @Override // com.king.logx.logger.ILogger
        @JvmStatic
        public void d(@Nullable Throwable t, @Nullable String message, @NotNull Object... args) {
            Intrinsics.checkNotNullParameter(args, "args");
            LogX.logger.d(t, message, Arrays.copyOf(args, args.length));
        }

        @Override // com.king.logx.logger.ILogger
        @JvmStatic
        public void e(@Nullable Throwable t, @Nullable String message, @NotNull Object... args) {
            Intrinsics.checkNotNullParameter(args, "args");
            LogX.logger.e(t, message, Arrays.copyOf(args, args.length));
        }

        @Override // com.king.logx.logger.ILogger
        @JvmStatic
        public void i(@Nullable Throwable t, @Nullable String message, @NotNull Object... args) {
            Intrinsics.checkNotNullParameter(args, "args");
            LogX.logger.i(t, message, Arrays.copyOf(args, args.length));
        }

        @Override // com.king.logx.logger.ILogger
        @JvmStatic
        public void log(int priority, @Nullable Throwable t, @Nullable String message) {
            LogX.logger.log(priority, t, message);
        }

        @Override // com.king.logx.logger.ILogger
        @JvmStatic
        public void v(@Nullable Throwable t, @Nullable String message, @NotNull Object... args) {
            Intrinsics.checkNotNullParameter(args, "args");
            LogX.logger.v(t, message, Arrays.copyOf(args, args.length));
        }

        @Override // com.king.logx.logger.ILogger
        @JvmStatic
        public void w(@Nullable Throwable t, @Nullable String message, @NotNull Object... args) {
            Intrinsics.checkNotNullParameter(args, "args");
            LogX.logger.w(t, message, Arrays.copyOf(args, args.length));
        }

        @Override // com.king.logx.logger.ILogger
        @JvmStatic
        public void wtf(@Nullable Throwable t, @Nullable String message, @NotNull Object... args) {
            Intrinsics.checkNotNullParameter(args, "args");
            LogX.logger.wtf(t, message, Arrays.copyOf(args, args.length));
        }

        @Override // com.king.logx.logger.ILogger
        @JvmStatic
        public void d(@Nullable Throwable t) {
            LogX.logger.d(t);
        }

        @Override // com.king.logx.logger.ILogger
        @JvmStatic
        public void e(@Nullable Throwable t) {
            LogX.logger.e(t);
        }

        @Override // com.king.logx.logger.ILogger
        @JvmStatic
        public void i(@Nullable Throwable t) {
            LogX.logger.i(t);
        }

        @Override // com.king.logx.logger.ILogger
        @JvmStatic
        public void log(int priority, @Nullable Throwable t) {
            LogX.logger.log(priority, t);
        }

        @Override // com.king.logx.logger.ILogger
        @JvmStatic
        public void v(@Nullable Throwable t) {
            LogX.logger.v(t);
        }

        @Override // com.king.logx.logger.ILogger
        @JvmStatic
        public void w(@Nullable Throwable t) {
            LogX.logger.w(t);
        }

        @Override // com.king.logx.logger.ILogger
        @JvmStatic
        public void wtf(@Nullable Throwable t) {
            LogX.logger.wtf(t);
        }
    }

    static {
        String name = LogX.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "LogX::class.java.name");
        String name2 = Companion.class.getName();
        Intrinsics.checkNotNullExpressionValue(name2, "Companion::class.java.name");
        String name3 = DefaultLogger.class.getName();
        Intrinsics.checkNotNullExpressionValue(name3, "DefaultLogger::class.java.name");
        String name4 = CompositeLogger.class.getName();
        Intrinsics.checkNotNullExpressionValue(name4, "CompositeLogger::class.java.name");
        String name5 = Logger.class.getName();
        Intrinsics.checkNotNullExpressionValue(name5, "Logger::class.java.name");
        String name6 = ILogger.class.getName();
        Intrinsics.checkNotNullExpressionValue(name6, "ILogger::class.java.name");
        internalIgnore = SetsKt.setOf((Object[]) new String[]{name, name2, name3, name4, name5, name6});
        logger = new DefaultLogger(0 == true ? 1 : 0, 1, 0 == true ? 1 : 0);
    }

    private LogX() {
        throw new AssertionError();
    }

    @JvmStatic
    public static void d(@Nullable String str, @NotNull Object... objArr) {
        INSTANCE.d(str, objArr);
    }

    @JvmStatic
    public static void e(@Nullable String str, @NotNull Object... objArr) {
        INSTANCE.e(str, objArr);
    }

    @JvmStatic
    @NotNull
    public static ILogger format(@NotNull LogFormat logFormat) {
        return INSTANCE.format(logFormat);
    }

    @JvmStatic
    public static void i(@Nullable String str, @NotNull Object... objArr) {
        INSTANCE.i(str, objArr);
    }

    @JvmStatic
    public static void log(int i, @Nullable String str) {
        INSTANCE.log(i, str);
    }

    @JvmStatic
    @NotNull
    public static ILogger offset(int i) {
        return INSTANCE.offset(i);
    }

    @JvmStatic
    public static final void setLogger(@NotNull Logger logger2) {
        INSTANCE.setLogger(logger2);
    }

    @JvmStatic
    @NotNull
    public static ILogger tag(@NotNull String str) {
        return INSTANCE.tag(str);
    }

    @JvmStatic
    public static void v(@Nullable String str, @NotNull Object... objArr) {
        INSTANCE.v(str, objArr);
    }

    @JvmStatic
    public static void w(@Nullable String str, @NotNull Object... objArr) {
        INSTANCE.w(str, objArr);
    }

    @JvmStatic
    public static void wtf(@Nullable String str, @NotNull Object... objArr) {
        INSTANCE.wtf(str, objArr);
    }

    @JvmStatic
    public static void d(@Nullable Throwable th) {
        INSTANCE.d(th);
    }

    @JvmStatic
    public static void e(@Nullable Throwable th) {
        INSTANCE.e(th);
    }

    @JvmStatic
    public static void i(@Nullable Throwable th) {
        INSTANCE.i(th);
    }

    @JvmStatic
    public static void log(int i, @Nullable Throwable th) {
        INSTANCE.log(i, th);
    }

    @JvmStatic
    public static void v(@Nullable Throwable th) {
        INSTANCE.v(th);
    }

    @JvmStatic
    public static void w(@Nullable Throwable th) {
        INSTANCE.w(th);
    }

    @JvmStatic
    public static void wtf(@Nullable Throwable th) {
        INSTANCE.wtf(th);
    }

    @JvmStatic
    public static void d(@Nullable Throwable th, @Nullable String str, @NotNull Object... objArr) {
        INSTANCE.d(th, str, objArr);
    }

    @JvmStatic
    public static void e(@Nullable Throwable th, @Nullable String str, @NotNull Object... objArr) {
        INSTANCE.e(th, str, objArr);
    }

    @JvmStatic
    public static void i(@Nullable Throwable th, @Nullable String str, @NotNull Object... objArr) {
        INSTANCE.i(th, str, objArr);
    }

    @JvmStatic
    public static void log(int i, @Nullable Throwable th, @Nullable String str) {
        INSTANCE.log(i, th, str);
    }

    @JvmStatic
    public static void v(@Nullable Throwable th, @Nullable String str, @NotNull Object... objArr) {
        INSTANCE.v(th, str, objArr);
    }

    @JvmStatic
    public static void w(@Nullable Throwable th, @Nullable String str, @NotNull Object... objArr) {
        INSTANCE.w(th, str, objArr);
    }

    @JvmStatic
    public static void wtf(@Nullable Throwable th, @Nullable String str, @NotNull Object... objArr) {
        INSTANCE.wtf(th, str, objArr);
    }
}
