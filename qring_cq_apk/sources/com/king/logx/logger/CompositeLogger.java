package com.king.logx.logger;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0001J\u001f\u0010\f\u001a\u00020\r2\u0012\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0004\"\u00020\u0001¢\u0006\u0002\u0010\u000fJ/\u0010\u0010\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0016\u0010\u0013\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00140\u0004\"\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0002\u0010\u0015J\u0012\u0010\u0010\u001a\u00020\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J9\u0010\u0010\u001a\u00020\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0016\u0010\u0013\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00140\u0004\"\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0002\u0010\u0018J/\u0010\u0019\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0016\u0010\u0013\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00140\u0004\"\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0002\u0010\u0015J\u0012\u0010\u0019\u001a\u00020\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J9\u0010\u0019\u001a\u00020\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0016\u0010\u0013\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00140\u0004\"\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0002\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J/\u0010\u001e\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0016\u0010\u0013\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00140\u0004\"\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0002\u0010\u0015J\u0012\u0010\u001e\u001a\u00020\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J9\u0010\u001e\u001a\u00020\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0016\u0010\u0013\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00140\u0004\"\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0002\u0010\u0018J\u001a\u0010\u001f\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J.\u0010\u001f\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u00072\b\u0010!\u001a\u0004\u0018\u00010\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0014J\u001a\u0010\u001f\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J$\u0010\u001f\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\u0010\u0010\"\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020\u0007H\u0016J\u0006\u0010$\u001a\u00020\rJ\u000e\u0010%\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0001J\u0010\u0010!\u001a\u00020\u001b2\u0006\u0010!\u001a\u00020\u0012H\u0016J/\u0010&\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0016\u0010\u0013\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00140\u0004\"\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0002\u0010\u0015J\u0012\u0010&\u001a\u00020\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J9\u0010&\u001a\u00020\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0016\u0010\u0013\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00140\u0004\"\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0002\u0010\u0018J/\u0010'\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0016\u0010\u0013\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00140\u0004\"\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0002\u0010\u0015J\u0012\u0010'\u001a\u00020\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J9\u0010'\u001a\u00020\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0016\u0010\u0013\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00140\u0004\"\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0002\u0010\u0018J/\u0010(\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0016\u0010\u0013\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00140\u0004\"\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0002\u0010\u0015J\u0012\u0010(\u001a\u00020\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J9\u0010(\u001a\u00020\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0016\u0010\u0013\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00140\u0004\"\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0002\u0010\u0018R\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u00078G¢\u0006\u0006\u001a\u0004\b\u0006\u0010\bR\u001e\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u00010\nj\b\u0012\u0004\u0012\u00020\u0001`\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/king/logx/logger/CompositeLogger;", "Lcom/king/logx/logger/Logger;", "()V", "loggerArray", "", "[Lcom/king/logx/logger/Logger;", "loggerCount", "", "()I", "loggers", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "addLogger", "", "logger", "([Lcom/king/logx/logger/Logger;)V", "d", "message", "", "args", "", "(Ljava/lang/String;[Ljava/lang/Object;)V", "t", "", "(Ljava/lang/Throwable;Ljava/lang/String;[Ljava/lang/Object;)V", "e", "format", "Lcom/king/logx/logger/ILogger;", "logFormat", "Lcom/king/logx/logger/LogFormat;", "i", "log", "priority", "tag", "offset", "methodOffset", "removeAllLoggers", "removeLogger", "v", "w", "wtf", "logx_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCompositeLogger.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CompositeLogger.kt\ncom/king/logx/logger/CompositeLogger\n+ 2 ArrayIntrinsics.kt\nkotlin/ArrayIntrinsicsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,239:1\n26#2:240\n26#2:296\n13579#3,2:241\n13579#3,2:243\n13579#3,2:245\n13579#3,2:247\n13579#3,2:249\n13579#3,2:251\n13579#3,2:253\n13579#3,2:255\n13579#3,2:257\n13579#3,2:259\n13579#3,2:261\n13579#3,2:263\n13579#3,2:265\n13579#3,2:267\n13579#3,2:269\n13579#3,2:271\n13579#3,2:273\n13579#3,2:275\n13579#3,2:277\n13579#3,2:279\n13579#3,2:281\n13579#3,2:283\n13579#3,2:285\n13579#3,2:287\n1#4:289\n37#5,2:290\n37#5,2:292\n37#5,2:294\n*S KotlinDebug\n*F\n+ 1 CompositeLogger.kt\ncom/king/logx/logger/CompositeLogger\n*L\n23#1:240\n227#1:296\n26#1:241,2\n33#1:243,2\n40#1:245,2\n47#1:247,2\n53#1:249,2\n59#1:251,2\n65#1:253,2\n71#1:255,2\n77#1:257,2\n83#1:259,2\n89#1:261,2\n95#1:263,2\n101#1:265,2\n107#1:267,2\n113#1:269,2\n119#1:271,2\n125#1:273,2\n131#1:275,2\n137#1:277,2\n143#1:279,2\n149#1:281,2\n155#1:283,2\n161#1:285,2\n167#1:287,2\n186#1:290,2\n202#1:292,2\n215#1:294,2\n*E\n"})
public final class CompositeLogger extends Logger {

    @NotNull
    private volatile Logger[] loggerArray;

    @NotNull
    private final ArrayList<Logger> loggers;

    public CompositeLogger() {
        super(null, 0, 3, 0 == true ? 1 : 0);
        this.loggers = new ArrayList<>();
        this.loggerArray = new Logger[0];
    }

    public final void addLogger(@NotNull Logger logger) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        if (logger == this) {
            throw new IllegalArgumentException(("Cannot add " + logger.getClass().getSimpleName() + " into itself.").toString());
        }
        synchronized (this.loggers) {
            this.loggers.add(logger);
            this.loggerArray = (Logger[]) this.loggers.toArray(new Logger[0]);
            Unit unit = Unit.a;
        }
    }

    @Override // com.king.logx.logger.Logger, com.king.logx.logger.ILogger
    public void d(@Nullable String message, @NotNull Object... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        for (Logger logger : this.loggerArray) {
            logger.d(message, Arrays.copyOf(args, args.length));
        }
    }

    @Override // com.king.logx.logger.Logger, com.king.logx.logger.ILogger
    public void e(@Nullable String message, @NotNull Object... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        for (Logger logger : this.loggerArray) {
            logger.e(message, Arrays.copyOf(args, args.length));
        }
    }

    @Override // com.king.logx.logger.Logger, com.king.logx.logger.ILogger
    @NotNull
    public ILogger format(@NotNull LogFormat logFormat) {
        Intrinsics.checkNotNullParameter(logFormat, "logFormat");
        for (Logger logger : this.loggerArray) {
            logger.format(logFormat);
        }
        return this;
    }

    @Override // com.king.logx.logger.Logger, com.king.logx.logger.ILogger
    public void i(@Nullable String message, @NotNull Object... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        for (Logger logger : this.loggerArray) {
            logger.i(message, Arrays.copyOf(args, args.length));
        }
    }

    @Override // com.king.logx.logger.Logger, com.king.logx.logger.ILogger
    public void log(int priority, @Nullable String message) {
        for (Logger logger : this.loggerArray) {
            logger.log(priority, message);
        }
    }

    @JvmName(name = "loggerCount")
    public final int loggerCount() {
        return this.loggerArray.length;
    }

    @Override // com.king.logx.logger.Logger, com.king.logx.logger.ILogger
    @NotNull
    public ILogger offset(int methodOffset) {
        for (Logger logger : this.loggerArray) {
            logger.offset(methodOffset);
        }
        return this;
    }

    public final void removeAllLoggers() {
        synchronized (this.loggers) {
            this.loggers.clear();
            this.loggerArray = new Logger[0];
            Unit unit = Unit.a;
        }
    }

    public final void removeLogger(@NotNull Logger logger) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        synchronized (this.loggers) {
            if (!this.loggers.remove(logger)) {
                throw new IllegalArgumentException(("Cannot remove logger which is not added: " + logger).toString());
            }
            this.loggerArray = (Logger[]) this.loggers.toArray(new Logger[0]);
            Unit unit = Unit.a;
        }
    }

    @Override // com.king.logx.logger.Logger, com.king.logx.logger.ILogger
    @NotNull
    public ILogger tag(@NotNull String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        for (Logger logger : this.loggerArray) {
            logger.tag(tag);
        }
        return this;
    }

    @Override // com.king.logx.logger.Logger, com.king.logx.logger.ILogger
    public void v(@Nullable String message, @NotNull Object... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        for (Logger logger : this.loggerArray) {
            logger.v(message, Arrays.copyOf(args, args.length));
        }
    }

    @Override // com.king.logx.logger.Logger, com.king.logx.logger.ILogger
    public void w(@Nullable String message, @NotNull Object... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        for (Logger logger : this.loggerArray) {
            logger.w(message, Arrays.copyOf(args, args.length));
        }
    }

    @Override // com.king.logx.logger.Logger, com.king.logx.logger.ILogger
    public void wtf(@Nullable String message, @NotNull Object... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        for (Logger logger : this.loggerArray) {
            logger.wtf(message, Arrays.copyOf(args, args.length));
        }
    }

    @Override // com.king.logx.logger.Logger, com.king.logx.logger.ILogger
    public void d(@Nullable Throwable t, @Nullable String message, @NotNull Object... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        for (Logger logger : this.loggerArray) {
            logger.d(t, message, Arrays.copyOf(args, args.length));
        }
    }

    @Override // com.king.logx.logger.Logger, com.king.logx.logger.ILogger
    public void e(@Nullable Throwable t, @Nullable String message, @NotNull Object... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        for (Logger logger : this.loggerArray) {
            logger.e(t, message, Arrays.copyOf(args, args.length));
        }
    }

    @Override // com.king.logx.logger.Logger, com.king.logx.logger.ILogger
    public void i(@Nullable Throwable t, @Nullable String message, @NotNull Object... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        for (Logger logger : this.loggerArray) {
            logger.i(t, message, Arrays.copyOf(args, args.length));
        }
    }

    @Override // com.king.logx.logger.Logger, com.king.logx.logger.ILogger
    public void log(int priority, @Nullable Throwable t, @Nullable String message) {
        for (Logger logger : this.loggerArray) {
            logger.log(priority, t, message);
        }
    }

    @Override // com.king.logx.logger.Logger, com.king.logx.logger.ILogger
    public void v(@Nullable Throwable t, @Nullable String message, @NotNull Object... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        for (Logger logger : this.loggerArray) {
            logger.v(t, message, Arrays.copyOf(args, args.length));
        }
    }

    @Override // com.king.logx.logger.Logger, com.king.logx.logger.ILogger
    public void w(@Nullable Throwable t, @Nullable String message, @NotNull Object... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        for (Logger logger : this.loggerArray) {
            logger.w(t, message, Arrays.copyOf(args, args.length));
        }
    }

    @Override // com.king.logx.logger.Logger, com.king.logx.logger.ILogger
    public void wtf(@Nullable Throwable t, @Nullable String message, @NotNull Object... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        for (Logger logger : this.loggerArray) {
            logger.wtf(t, message, Arrays.copyOf(args, args.length));
        }
    }

    @Override // com.king.logx.logger.Logger, com.king.logx.logger.ILogger
    public void d(@Nullable Throwable t) {
        for (Logger logger : this.loggerArray) {
            logger.d(t);
        }
    }

    @Override // com.king.logx.logger.Logger, com.king.logx.logger.ILogger
    public void e(@Nullable Throwable t) {
        for (Logger logger : this.loggerArray) {
            logger.e(t);
        }
    }

    @Override // com.king.logx.logger.Logger, com.king.logx.logger.ILogger
    public void i(@Nullable Throwable t) {
        for (Logger logger : this.loggerArray) {
            logger.i(t);
        }
    }

    @Override // com.king.logx.logger.Logger, com.king.logx.logger.ILogger
    public void log(int priority, @Nullable Throwable t) {
        for (Logger logger : this.loggerArray) {
            logger.log(priority, t);
        }
    }

    @Override // com.king.logx.logger.Logger, com.king.logx.logger.ILogger
    public void v(@Nullable Throwable t) {
        for (Logger logger : this.loggerArray) {
            logger.v(t);
        }
    }

    @Override // com.king.logx.logger.Logger, com.king.logx.logger.ILogger
    public void w(@Nullable Throwable t) {
        for (Logger logger : this.loggerArray) {
            logger.w(t);
        }
    }

    @Override // com.king.logx.logger.Logger, com.king.logx.logger.ILogger
    public void wtf(@Nullable Throwable t) {
        for (Logger logger : this.loggerArray) {
            logger.wtf(t);
        }
    }

    public final void addLogger(@NotNull Logger... loggers) {
        Intrinsics.checkNotNullParameter(loggers, "loggers");
        if (loggers.length == 0) {
            return;
        }
        for (Logger logger : loggers) {
            if (logger == this) {
                throw new IllegalArgumentException(("Cannot add " + logger.getClass().getSimpleName() + " into itself.").toString());
            }
        }
        synchronized (this.loggers) {
            Collections.addAll(this.loggers, Arrays.copyOf(loggers, loggers.length));
            this.loggerArray = (Logger[]) this.loggers.toArray(new Logger[0]);
            Unit unit = Unit.a;
        }
    }

    @Override // com.king.logx.logger.Logger
    public void log(int priority, @Nullable String tag, @Nullable String message, @Nullable Throwable t) {
        throw new AssertionError();
    }
}
