package androidx.camera.core.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.core.impl.Config;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public interface MutableConfig extends Config {
    @Override // androidx.camera.core.impl.Config
    /* synthetic */ boolean containsOption(@NonNull Config.Option option);

    @Override // androidx.camera.core.impl.Config
    /* synthetic */ void findOptions(@NonNull String str, @NonNull Config.OptionMatcher optionMatcher);

    @Override // androidx.camera.core.impl.Config
    @NonNull
    /* synthetic */ Config.OptionPriority getOptionPriority(@NonNull Config.Option option);

    @Override // androidx.camera.core.impl.Config
    @NonNull
    /* synthetic */ Set getPriorities(@NonNull Config.Option option);

    <ValueT> void insertOption(@NonNull Config.Option<ValueT> option, @NonNull Config.OptionPriority optionPriority, @Nullable ValueT valuet);

    <ValueT> void insertOption(@NonNull Config.Option<ValueT> option, @Nullable ValueT valuet);

    @Override // androidx.camera.core.impl.Config
    @NonNull
    /* synthetic */ Set listOptions();

    @Nullable
    <ValueT> ValueT removeOption(@NonNull Config.Option<ValueT> option);

    @Override // androidx.camera.core.impl.Config
    @Nullable
    /* synthetic */ Object retrieveOption(@NonNull Config.Option option);

    @Override // androidx.camera.core.impl.Config
    @Nullable
    /* synthetic */ Object retrieveOption(@NonNull Config.Option option, @Nullable Object obj);

    @Override // androidx.camera.core.impl.Config
    @Nullable
    /* synthetic */ Object retrieveOptionWithPriority(@NonNull Config.Option option, @NonNull Config.OptionPriority optionPriority);
}
