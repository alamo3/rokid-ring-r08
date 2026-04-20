package io.fotoapparat.log;

import io.fotoapparat.log.Logger;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u001b\u0010\u0010\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lio/fotoapparat/log/FileLogger;", "Lio/fotoapparat/log/Logger;", "Ljava/io/File;", "file", "<init>", "(Ljava/io/File;)V", "", "message", "", "log", "(Ljava/lang/String;)V", "Ljava/io/FileWriter;", "a", "Lkotlin/Lazy;", "getWriter", "()Ljava/io/FileWriter;", "writer", "b", "Ljava/io/File;", "fotoapparat_release"}, k = 1, mv = {1, 4, 0})
public final class FileLogger implements Logger {
    public static final /* synthetic */ KProperty[] c = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(FileLogger.class), "writer", "getWriter()Ljava/io/FileWriter;"))};

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Lazy writer;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final File file;

    public FileLogger(@NotNull File file) {
        Intrinsics.checkParameterIsNotNull(file, "file");
        this.file = file;
        this.writer = LazyKt.lazy(new Function0<FileWriter>() { // from class: io.fotoapparat.log.FileLogger$writer$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final FileWriter invoke() {
                return new FileWriter(this.this$0.file);
            }
        });
    }

    private final FileWriter getWriter() {
        Lazy lazy = this.writer;
        KProperty kProperty = c[0];
        return (FileWriter) lazy.getValue();
    }

    @Override // io.fotoapparat.log.Logger
    public void log(@NotNull String message) {
        Intrinsics.checkParameterIsNotNull(message, "message");
        try {
            getWriter().write(message + "\n");
            getWriter().flush();
        } catch (IOException unused) {
        }
    }

    @Override // io.fotoapparat.log.Logger
    public void recordMethod() {
        Logger.DefaultImpls.recordMethod(this);
    }
}
