package org.koin.core;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.koin.core.error.NoPropertyFileFoundException;
import org.koin.core.logger.EmptyLogger;
import org.koin.core.logger.Level;
import org.koin.core.logger.Logger;
import org.koin.core.logger.PrintLogger;
import org.koin.core.module.Module;
import org.koin.core.scope.ScopeDefinition;
import org.koin.core.time.MeasureKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 +2\u00020\u0001:\u0001,B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\n\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\fJ\u001b\u0010\u0006\u001a\u00020\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\r¢\u0006\u0004\b\u0006\u0010\u000eJ!\u0010\u0012\u001a\u00020\u00002\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00010\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0014\u001a\u00020\u0010¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u001d\u001a\u00020\u001cH\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\u0000¢\u0006\u0004\b \u0010\u0018J\r\u0010!\u001a\u00020\u0007¢\u0006\u0004\b!\u0010\u0003J!\u0010#\u001a\u00020\u00002\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\"\"\u00020\u0005¢\u0006\u0004\b#\u0010$J\u001b\u0010#\u001a\u00020\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\r¢\u0006\u0004\b#\u0010\u000eR\u0017\u0010*\u001a\u00020%8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)¨\u0006-"}, d2 = {"Lorg/koin/core/KoinApplication;", "", "<init>", "()V", "", "Lorg/koin/core/module/Module;", "modules", "", "loadModulesAndScopes", "(Ljava/lang/Iterable;)V", "loadDefaults$koin_core", "loadDefaults", "(Lorg/koin/core/module/Module;)Lorg/koin/core/KoinApplication;", "", "(Ljava/util/List;)Lorg/koin/core/KoinApplication;", "", "", "values", "properties", "(Ljava/util/Map;)Lorg/koin/core/KoinApplication;", "fileName", "fileProperties", "(Ljava/lang/String;)Lorg/koin/core/KoinApplication;", "environmentProperties", "()Lorg/koin/core/KoinApplication;", "Lorg/koin/core/logger/Logger;", "logger", "(Lorg/koin/core/logger/Logger;)Lorg/koin/core/KoinApplication;", "Lorg/koin/core/logger/Level;", "level", "printLogger", "(Lorg/koin/core/logger/Level;)Lorg/koin/core/KoinApplication;", "createEagerInstances", "close", "", "unloadModules", "([Lorg/koin/core/module/Module;)Lorg/koin/core/KoinApplication;", "Lorg/koin/core/Koin;", "a", "Lorg/koin/core/Koin;", "getKoin", "()Lorg/koin/core/Koin;", "koin", "c", "Companion", "koin-core"}, k = 1, mv = {1, 4, 0})
public final class KoinApplication {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Koin koin;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static Logger b = new EmptyLogger();

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\t\u001a\u00020\nH\u0007R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lorg/koin/core/KoinApplication$Companion;", "", "()V", "logger", "Lorg/koin/core/logger/Logger;", "getLogger", "()Lorg/koin/core/logger/Logger;", "setLogger", "(Lorg/koin/core/logger/Logger;)V", "create", "Lorg/koin/core/KoinApplication;", "koin-core"}, k = 1, mv = {1, 1, 15})
    public static final class Companion {
        private Companion() {
        }

        @JvmStatic
        @NotNull
        public final KoinApplication create() {
            KoinApplication koinApplication = new KoinApplication(null);
            koinApplication.loadDefaults$koin_core();
            return koinApplication;
        }

        @NotNull
        public final Logger getLogger() {
            return KoinApplication.b;
        }

        public final void setLogger(@NotNull Logger logger) {
            Intrinsics.checkParameterIsNotNull(logger, "<set-?>");
            KoinApplication.b = logger;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private KoinApplication() {
        this.koin = new Koin();
    }

    @JvmStatic
    @NotNull
    public static final KoinApplication create() {
        return INSTANCE.create();
    }

    @NotNull
    public static /* synthetic */ KoinApplication fileProperties$default(KoinApplication koinApplication, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "/koin.properties";
        }
        return koinApplication.fileProperties(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadModulesAndScopes(Iterable<Module> modules) {
        this.koin.getRootScope().getBeanRegistry().loadModules(modules);
        this.koin.getScopeRegistry().loadScopes$koin_core(modules);
    }

    @JvmOverloads
    @NotNull
    public static /* synthetic */ KoinApplication printLogger$default(KoinApplication koinApplication, Level level, int i, Object obj) {
        if ((i & 1) != 0) {
            level = Level.INFO;
        }
        return koinApplication.printLogger(level);
    }

    public final void close() {
        synchronized (this) {
            try {
                this.koin.close();
                if (b.isAt(Level.INFO)) {
                    b.info("stopped");
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @NotNull
    public final KoinApplication createEagerInstances() {
        if (b.isAt(Level.DEBUG)) {
            double dMeasureDurationOnly = MeasureKt.measureDurationOnly(new Function0<Unit>() { // from class: org.koin.core.KoinApplication$createEagerInstances$duration$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.this$0.getKoin().createEagerInstances$koin_core();
                }
            });
            b.debug("instances started in " + dMeasureDurationOnly + " ms");
        } else {
            this.koin.createEagerInstances$koin_core();
        }
        return this;
    }

    @NotNull
    public final KoinApplication environmentProperties() {
        this.koin.getPropertyRegistry().loadEnvironmentProperties();
        return this;
    }

    @NotNull
    public final KoinApplication fileProperties(@NotNull String fileName) throws NoPropertyFileFoundException {
        Intrinsics.checkParameterIsNotNull(fileName, "fileName");
        this.koin.getPropertyRegistry().loadPropertiesFromFile(fileName);
        return this;
    }

    @NotNull
    public final Koin getKoin() {
        return this.koin;
    }

    public final void loadDefaults$koin_core() {
        this.koin.getScopeRegistry().loadDefaultScopes(this.koin);
    }

    @NotNull
    public final KoinApplication logger(@NotNull Logger logger) {
        Intrinsics.checkParameterIsNotNull(logger, "logger");
        b = logger;
        return this;
    }

    @NotNull
    public final KoinApplication modules(@NotNull Module modules) {
        Intrinsics.checkParameterIsNotNull(modules, "modules");
        return modules(CollectionsKt.listOf(modules));
    }

    @JvmOverloads
    @NotNull
    public final KoinApplication printLogger() {
        return printLogger$default(this, null, 1, null);
    }

    @NotNull
    public final KoinApplication properties(@NotNull Map<String, ? extends Object> values) {
        Intrinsics.checkParameterIsNotNull(values, "values");
        this.koin.getPropertyRegistry().saveProperties(values);
        return this;
    }

    @NotNull
    public final KoinApplication unloadModules(@NotNull Module... modules) {
        Intrinsics.checkParameterIsNotNull(modules, "modules");
        return unloadModules(ArraysKt.toList(modules));
    }

    @NotNull
    public final KoinApplication modules(@NotNull final List<Module> modules) {
        Intrinsics.checkParameterIsNotNull(modules, "modules");
        if (b.isAt(Level.INFO)) {
            double dMeasureDurationOnly = MeasureKt.measureDurationOnly(new Function0<Unit>() { // from class: org.koin.core.KoinApplication$modules$duration$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.this$0.loadModulesAndScopes(modules);
                }
            });
            int size = this.koin.getRootScope().getBeanRegistry().getAllDefinitions().size();
            Collection<ScopeDefinition> scopeSets = this.koin.getScopeRegistry().getScopeSets();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(scopeSets, 10));
            Iterator<T> it = scopeSets.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(((ScopeDefinition) it.next()).getDefinitions().size()));
            }
            int iSumOfInt = size + CollectionsKt.sumOfInt(arrayList);
            b.info("total " + iSumOfInt + " registered definitions");
            b.info("load modules in " + dMeasureDurationOnly + " ms");
        } else {
            loadModulesAndScopes(modules);
        }
        return this;
    }

    @JvmOverloads
    @NotNull
    public final KoinApplication printLogger(@NotNull Level level) {
        Intrinsics.checkParameterIsNotNull(level, "level");
        return logger(new PrintLogger(level));
    }

    @NotNull
    public final KoinApplication unloadModules(@NotNull List<Module> modules) {
        Intrinsics.checkParameterIsNotNull(modules, "modules");
        this.koin.getRootScope().getBeanRegistry().unloadModules$koin_core(modules);
        this.koin.getScopeRegistry().unloadScopedDefinitions$koin_core(modules);
        return this;
    }

    public /* synthetic */ KoinApplication(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
