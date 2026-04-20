package org.koin.core.registry;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.core.KoinApplication;
import org.koin.core.definition.BeanDefinition;
import org.koin.core.error.DefinitionOverrideException;
import org.koin.core.error.NoBeanDefFoundException;
import org.koin.core.instance.DefinitionInstance;
import org.koin.core.logger.Level;
import org.koin.core.module.Module;
import org.koin.core.qualifier.Qualifier;
import org.koin.ext.KClassExtKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u001c\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\bJ\u001b\u0010\f\u001a\u00020\u00062\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u000e\u001a\u00020\u00062\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\nH\u0002¢\u0006\u0004\b\u000e\u0010\rJ'\u0010\u0011\u001a\u00020\u00062\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\n2\n\u0010\u0010\u001a\u0006\u0012\u0002\b\u00030\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J3\u0010\u0015\u001a\u001a\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\u0013j\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n`\u00142\n\u0010\u0010\u001a\u0006\u0012\u0002\b\u00030\u000fH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u0017\u001a\u00020\u00062\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\nH\u0002¢\u0006\u0004\b\u0017\u0010\rJ7\u0010\u001a\u001a\u00020\u0006*\u001a\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\u0018j\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n`\u00192\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\nH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001b\u0010\u001c\u001a\u00020\u00062\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\nH\u0002¢\u0006\u0004\b\u001c\u0010\rJ\u001b\u0010\u001d\u001a\u00020\u00062\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\nH\u0002¢\u0006\u0004\b\u001d\u0010\rJ'\u0010\u001e\u001a\u00020\u00062\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\n2\n\u0010\u0010\u001a\u0006\u0012\u0002\b\u00030\u000fH\u0002¢\u0006\u0004\b\u001e\u0010\u0012J\u001b\u0010\u001f\u001a\u00020\u00062\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\nH\u0002¢\u0006\u0004\b\u001f\u0010\rJ'\u0010 \u001a\u00020\u00062\n\u0010\u0010\u001a\u0006\u0012\u0002\b\u00030\u000f2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\nH\u0002¢\u0006\u0004\b \u0010!J\u001b\u0010\"\u001a\u00020\u00062\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\nH\u0002¢\u0006\u0004\b\"\u0010\rJ\u001b\u0010#\u001a\u00020\u00062\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\nH\u0002¢\u0006\u0004\b#\u0010\rJ!\u0010%\u001a\b\u0012\u0002\b\u0003\u0018\u00010\n2\n\u0010$\u001a\u0006\u0012\u0002\b\u00030\u000fH\u0002¢\u0006\u0004\b%\u0010&J!\u0010'\u001a\b\u0012\u0002\b\u0003\u0018\u00010\n2\n\u0010$\u001a\u0006\u0012\u0002\b\u00030\u000fH\u0002¢\u0006\u0004\b'\u0010&J\u001d\u0010*\u001a\b\u0012\u0002\b\u0003\u0018\u00010\n2\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b*\u0010+J\u001b\u0010.\u001a\u00020\u00062\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00040,¢\u0006\u0004\b.\u0010/J\u001d\u00101\u001a\u00020\u00062\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00040,H\u0000¢\u0006\u0004\b0\u0010/J\u0017\u00103\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n02¢\u0006\u0004\b3\u00104J\u0019\u00105\u001a\u00020\u00062\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\n¢\u0006\u0004\b5\u0010\rJ+\u00109\u001a\b\u0012\u0002\b\u0003\u0018\u00010\n2\n\b\u0002\u00107\u001a\u0004\u0018\u0001062\n\u00108\u001a\u0006\u0012\u0002\b\u00030\u000f¢\u0006\u0004\b9\u0010:J\u0019\u0010<\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n02H\u0000¢\u0006\u0004\b;\u00104J\r\u0010>\u001a\u00020=¢\u0006\u0004\b>\u0010?J\u001f\u0010@\u001a\b\u0012\u0002\b\u0003\u0018\u00010\n2\n\u00108\u001a\u0006\u0012\u0002\b\u00030\u000f¢\u0006\u0004\b@\u0010&J\r\u0010A\u001a\u00020\u0006¢\u0006\u0004\bA\u0010\u0003J#\u0010C\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0B2\n\u00108\u001a\u0006\u0012\u0002\b\u00030\u000f¢\u0006\u0004\bC\u0010DR,\u0010G\u001a\u001a\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\u0018j\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n`\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR$\u0010K\u001a\u0012\u0012\u0004\u0012\u00020(\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR(\u0010M\u001a\u0016\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010JR<\u0010O\u001a*\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000f\u0012\u001c\u0012\u001a\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\u0013j\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n`\u00140H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010JR,\u0010Q\u001a\u001a\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\u0018j\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n`\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010F¨\u0006R"}, d2 = {"Lorg/koin/core/registry/BeanRegistry;", "", "<init>", "()V", "Lorg/koin/core/module/Module;", "module", "", "removeDefinitions", "(Lorg/koin/core/module/Module;)V", "saveDefinitions", "Lorg/koin/core/definition/BeanDefinition;", "definition", "removeDefinition", "(Lorg/koin/core/definition/BeanDefinition;)V", "saveDefinitionForSecondaryTypes", "Lkotlin/reflect/KClass;", "type", "saveDefinitionForSecondaryType", "(Lorg/koin/core/definition/BeanDefinition;Lkotlin/reflect/KClass;)V", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "createSecondaryType", "(Lkotlin/reflect/KClass;)Ljava/util/ArrayList;", "saveDefinitionForStart", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "addDefinition", "(Ljava/util/HashSet;Lorg/koin/core/definition/BeanDefinition;)V", "saveDefinitionForTypes", "removeDefinitionForSecondaryTypes", "removeDefinitionForSecondaryType", "removeDefinitionForTypes", "saveDefinitionForType", "(Lkotlin/reflect/KClass;Lorg/koin/core/definition/BeanDefinition;)V", "removeDefinitionForName", "saveDefinitionForName", "kClass", "findDefinitionByType", "(Lkotlin/reflect/KClass;)Lorg/koin/core/definition/BeanDefinition;", "findDefinitionBySecondaryType", "", "name", "findDefinitionByName", "(Ljava/lang/String;)Lorg/koin/core/definition/BeanDefinition;", "", "modules", "loadModules", "(Ljava/lang/Iterable;)V", "unloadModules$koin_core", "unloadModules", "", "getAllDefinitions", "()Ljava/util/Set;", "saveDefinition", "Lorg/koin/core/qualifier/Qualifier;", "qualifier", "clazz", "findDefinition", "(Lorg/koin/core/qualifier/Qualifier;Lkotlin/reflect/KClass;)Lorg/koin/core/definition/BeanDefinition;", "findAllCreatedAtStartDefinition$koin_core", "findAllCreatedAtStartDefinition", "", "size", "()I", "getDefinition", "close", "", "getDefinitionsForClass", "(Lkotlin/reflect/KClass;)Ljava/util/List;", "a", "Ljava/util/HashSet;", "definitions", "", "b", "Ljava/util/Map;", "definitionsNames", "c", "definitionsPrimaryTypes", "d", "definitionsSecondaryTypes", "e", "definitionsToCreate", "koin-core"}, k = 1, mv = {1, 4, 0})
public final class BeanRegistry {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final HashSet definitions = new HashSet();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Map definitionsNames = new ConcurrentHashMap();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Map definitionsPrimaryTypes = new ConcurrentHashMap();

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Map definitionsSecondaryTypes = new ConcurrentHashMap();

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final HashSet definitionsToCreate = new HashSet();

    private final void addDefinition(@NotNull HashSet<BeanDefinition<?>> hashSet, BeanDefinition<?> beanDefinition) throws DefinitionOverrideException {
        if (hashSet.add(beanDefinition) || beanDefinition.getOptions().getOverride()) {
            return;
        }
        throw new DefinitionOverrideException("Already existing definition or try to override an existing one: " + beanDefinition);
    }

    private final ArrayList<BeanDefinition<?>> createSecondaryType(KClass<?> type) {
        this.definitionsSecondaryTypes.put(type, new ArrayList());
        Object obj = this.definitionsSecondaryTypes.get(type);
        if (obj == null) {
            Intrinsics.throwNpe();
        }
        return (ArrayList) obj;
    }

    @Nullable
    public static /* synthetic */ BeanDefinition findDefinition$default(BeanRegistry beanRegistry, Qualifier qualifier, KClass kClass, int i, Object obj) {
        if ((i & 1) != 0) {
            qualifier = null;
        }
        return beanRegistry.findDefinition(qualifier, kClass);
    }

    private final BeanDefinition<?> findDefinitionByName(String name) {
        return (BeanDefinition) this.definitionsNames.get(name);
    }

    private final BeanDefinition<?> findDefinitionBySecondaryType(KClass<?> kClass) throws NoBeanDefFoundException {
        ArrayList arrayList = (ArrayList) this.definitionsSecondaryTypes.get(kClass);
        if (arrayList != null && arrayList.size() == 1) {
            return (BeanDefinition) arrayList.get(0);
        }
        if (arrayList == null || arrayList.size() <= 1) {
            return null;
        }
        throw new NoBeanDefFoundException("Found multiple definitions for type '" + KClassExtKt.getFullName(kClass) + "': " + arrayList + ". Please use the 'bind<P,S>()' function to bind your instance from primary and secondary types.");
    }

    private final BeanDefinition<?> findDefinitionByType(KClass<?> kClass) {
        return (BeanDefinition) this.definitionsPrimaryTypes.get(kClass);
    }

    private final void removeDefinition(BeanDefinition<?> definition) {
        DefinitionInstance<?> beanDefinition = definition.getInstance();
        if (beanDefinition != null) {
            beanDefinition.close();
        }
        this.definitions.remove(definition);
        if (definition.getQualifier() != null) {
            removeDefinitionForName(definition);
        } else {
            removeDefinitionForTypes(definition);
        }
        removeDefinitionForSecondaryTypes(definition);
    }

    private final void removeDefinitionForName(BeanDefinition<?> definition) {
        Qualifier qualifier = definition.getQualifier();
        if (qualifier != null) {
            String string = qualifier.toString();
            if (Intrinsics.areEqual((BeanDefinition) this.definitionsNames.get(string), definition)) {
                this.definitionsNames.remove(string);
                KoinApplication.Companion companion = KoinApplication.INSTANCE;
                if (companion.getLogger().isAt(Level.DEBUG)) {
                    companion.getLogger().info("unbind qualifier:'" + string + "' ~ " + definition);
                }
            }
        }
    }

    private final void removeDefinitionForSecondaryType(BeanDefinition<?> definition, KClass<?> type) {
        ArrayList arrayList = (ArrayList) this.definitionsSecondaryTypes.get(type);
        boolean zRemove = arrayList != null ? arrayList.remove(definition) : false;
        KoinApplication.Companion companion = KoinApplication.INSTANCE;
        if (companion.getLogger().isAt(Level.DEBUG) && zRemove) {
            companion.getLogger().info("unbind secondary type:'" + KClassExtKt.getFullName(type) + "' ~ " + definition);
        }
    }

    private final void removeDefinitionForSecondaryTypes(BeanDefinition<?> definition) {
        Iterator<T> it = definition.getSecondaryTypes().iterator();
        while (it.hasNext()) {
            removeDefinitionForSecondaryType(definition, (KClass) it.next());
        }
    }

    private final void removeDefinitionForTypes(BeanDefinition<?> definition) {
        KClass<?> primaryType = definition.getPrimaryType();
        if (Intrinsics.areEqual((BeanDefinition) this.definitionsPrimaryTypes.get(primaryType), definition)) {
            this.definitionsPrimaryTypes.remove(primaryType);
            KoinApplication.Companion companion = KoinApplication.INSTANCE;
            if (companion.getLogger().isAt(Level.DEBUG)) {
                companion.getLogger().info("unbind type:'" + KClassExtKt.getFullName(primaryType) + "' ~ " + definition);
            }
        }
    }

    private final void removeDefinitions(Module module) {
        Iterator<T> it = module.getDefinitions$koin_core().iterator();
        while (it.hasNext()) {
            removeDefinition((BeanDefinition) it.next());
        }
    }

    private final void saveDefinitionForName(BeanDefinition<?> definition) throws DefinitionOverrideException {
        Qualifier qualifier = definition.getQualifier();
        if (qualifier != null) {
            if (this.definitionsNames.get(qualifier.toString()) != null && !definition.getOptions().getOverride()) {
                throw new DefinitionOverrideException("Already existing definition or try to override an existing one with qualifier '" + qualifier + "' with " + definition + " but has already registered " + ((BeanDefinition) this.definitionsNames.get(qualifier.toString())));
            }
            this.definitionsNames.put(qualifier.toString(), definition);
            KoinApplication.Companion companion = KoinApplication.INSTANCE;
            if (companion.getLogger().isAt(Level.INFO)) {
                companion.getLogger().info("bind qualifier:'" + definition.getQualifier() + "' ~ " + definition);
            }
        }
    }

    private final void saveDefinitionForSecondaryType(BeanDefinition<?> definition, KClass<?> type) {
        ArrayList<BeanDefinition<?>> arrayListCreateSecondaryType = (ArrayList) this.definitionsSecondaryTypes.get(type);
        if (arrayListCreateSecondaryType == null) {
            arrayListCreateSecondaryType = createSecondaryType(type);
        }
        arrayListCreateSecondaryType.add(definition);
        KoinApplication.Companion companion = KoinApplication.INSTANCE;
        if (companion.getLogger().isAt(Level.INFO)) {
            companion.getLogger().info("bind secondary type:'" + KClassExtKt.getFullName(type) + "' ~ " + definition);
        }
    }

    private final void saveDefinitionForSecondaryTypes(BeanDefinition<?> definition) {
        Iterator<T> it = definition.getSecondaryTypes().iterator();
        while (it.hasNext()) {
            saveDefinitionForSecondaryType(definition, (KClass) it.next());
        }
    }

    private final void saveDefinitionForStart(BeanDefinition<?> definition) {
        this.definitionsToCreate.add(definition);
    }

    private final void saveDefinitionForType(KClass<?> type, BeanDefinition<?> definition) throws DefinitionOverrideException {
        if (this.definitionsPrimaryTypes.get(type) != null && !definition.getOptions().getOverride()) {
            throw new DefinitionOverrideException("Already existing definition or try to override an existing one with type '" + type + "' and " + definition + " but has already registered " + ((BeanDefinition) this.definitionsPrimaryTypes.get(type)));
        }
        this.definitionsPrimaryTypes.put(type, definition);
        KoinApplication.Companion companion = KoinApplication.INSTANCE;
        if (companion.getLogger().isAt(Level.INFO)) {
            companion.getLogger().info("bind type:'" + KClassExtKt.getFullName(type) + "' ~ " + definition);
        }
    }

    private final void saveDefinitionForTypes(BeanDefinition<?> definition) throws DefinitionOverrideException {
        saveDefinitionForType(definition.getPrimaryType(), definition);
    }

    private final void saveDefinitions(Module module) {
        Iterator<T> it = module.getDefinitions$koin_core().iterator();
        while (it.hasNext()) {
            saveDefinition((BeanDefinition) it.next());
        }
    }

    public final void close() {
        Iterator it = this.definitions.iterator();
        while (it.hasNext()) {
            ((BeanDefinition) it.next()).close();
        }
        this.definitions.clear();
        this.definitionsNames.clear();
        this.definitionsPrimaryTypes.clear();
        this.definitionsToCreate.clear();
    }

    @NotNull
    public final Set<BeanDefinition<?>> findAllCreatedAtStartDefinition$koin_core() {
        return this.definitionsToCreate;
    }

    @Nullable
    public final BeanDefinition<?> findDefinition(@Nullable Qualifier qualifier, @NotNull KClass<?> clazz) {
        Intrinsics.checkParameterIsNotNull(clazz, "clazz");
        if (qualifier != null) {
            return findDefinitionByName(qualifier.toString());
        }
        BeanDefinition<?> beanDefinitionFindDefinitionByType = findDefinitionByType(clazz);
        return beanDefinitionFindDefinitionByType != null ? beanDefinitionFindDefinitionByType : findDefinitionBySecondaryType(clazz);
    }

    @NotNull
    public final Set<BeanDefinition<?>> getAllDefinitions() {
        return this.definitions;
    }

    @Nullable
    public final BeanDefinition<?> getDefinition(@NotNull KClass<?> clazz) {
        Object next;
        Intrinsics.checkParameterIsNotNull(clazz, "clazz");
        Iterator it = this.definitions.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            BeanDefinition beanDefinition = (BeanDefinition) next;
            if (Intrinsics.areEqual(beanDefinition.getPrimaryType(), clazz) || beanDefinition.getSecondaryTypes().contains(clazz)) {
                break;
            }
        }
        return (BeanDefinition) next;
    }

    @NotNull
    public final List<BeanDefinition<?>> getDefinitionsForClass(@NotNull KClass<?> clazz) {
        Intrinsics.checkParameterIsNotNull(clazz, "clazz");
        Set<BeanDefinition<?>> allDefinitions = getAllDefinitions();
        ArrayList arrayList = new ArrayList();
        for (Object obj : allDefinitions) {
            BeanDefinition beanDefinition = (BeanDefinition) obj;
            if (Intrinsics.areEqual(beanDefinition.getPrimaryType(), clazz) || (beanDefinition.getSecondaryTypes().contains(clazz) && !beanDefinition.hasScopeSet())) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final void loadModules(@NotNull Iterable<Module> modules) {
        Intrinsics.checkParameterIsNotNull(modules, "modules");
        Iterator<Module> it = modules.iterator();
        while (it.hasNext()) {
            saveDefinitions(it.next());
        }
    }

    public final void saveDefinition(@NotNull BeanDefinition<?> definition) {
        Intrinsics.checkParameterIsNotNull(definition, "definition");
        addDefinition(this.definitions, definition);
        definition.createInstanceHolder();
        if (definition.getQualifier() != null) {
            saveDefinitionForName(definition);
        } else {
            saveDefinitionForTypes(definition);
        }
        if (!definition.getSecondaryTypes().isEmpty()) {
            saveDefinitionForSecondaryTypes(definition);
        }
        if (definition.getOptions().isCreatedAtStart()) {
            saveDefinitionForStart(definition);
        }
    }

    public final int size() {
        return this.definitions.size();
    }

    public final void unloadModules$koin_core(@NotNull Iterable<Module> modules) {
        Intrinsics.checkParameterIsNotNull(modules, "modules");
        Iterator<Module> it = modules.iterator();
        while (it.hasNext()) {
            removeDefinitions(it.next());
        }
    }
}
