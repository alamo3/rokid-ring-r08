package androidx.lifecycle;

import android.annotation.SuppressLint;
import android.app.Application;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.ViewModelProvider;
import androidx.savedstate.SavedStateRegistry;
import androidx.savedstate.SavedStateRegistryOwner;
import java.lang.reflect.Constructor;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class SavedStateViewModelFactory extends ViewModelProvider.KeyedFactory {
    public static final Class[] f = {Application.class, SavedStateHandle.class};
    public static final Class[] g = {SavedStateHandle.class};
    public final Application a;
    public final ViewModelProvider.Factory b;
    public final Bundle c;
    public final Lifecycle d;
    public final SavedStateRegistry e;

    public SavedStateViewModelFactory(@Nullable Application application, @NonNull SavedStateRegistryOwner savedStateRegistryOwner) {
        this(application, savedStateRegistryOwner, null);
    }

    private static <T> Constructor<T> findMatchingConstructor(Class<T> cls, Class<?>[] clsArr) {
        for (Object obj : cls.getConstructors()) {
            Constructor<T> constructor = (Constructor<T>) obj;
            if (Arrays.equals(clsArr, constructor.getParameterTypes())) {
                return constructor;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0047 A[Catch: InvocationTargetException -> 0x0041, InstantiationException -> 0x0043, IllegalAccessException -> 0x0045, TryCatch #2 {IllegalAccessException -> 0x0045, InstantiationException -> 0x0043, InvocationTargetException -> 0x0041, blocks: (B:13:0x002e, B:15:0x0032, B:23:0x0055, B:22:0x0047), top: B:31:0x002e }] */
    @Override // androidx.lifecycle.ViewModelProvider.KeyedFactory
    @androidx.annotation.NonNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public <T extends androidx.lifecycle.ViewModel> T create(@androidx.annotation.NonNull java.lang.String r6, @androidx.annotation.NonNull java.lang.Class<T> r7) {
        /*
            r5 = this;
            java.lang.Class<androidx.lifecycle.AndroidViewModel> r0 = androidx.lifecycle.AndroidViewModel.class
            boolean r0 = r0.isAssignableFrom(r7)
            if (r0 == 0) goto L13
            android.app.Application r1 = r5.a
            if (r1 == 0) goto L13
            java.lang.Class[] r1 = androidx.lifecycle.SavedStateViewModelFactory.f
            java.lang.reflect.Constructor r1 = findMatchingConstructor(r7, r1)
            goto L19
        L13:
            java.lang.Class[] r1 = androidx.lifecycle.SavedStateViewModelFactory.g
            java.lang.reflect.Constructor r1 = findMatchingConstructor(r7, r1)
        L19:
            if (r1 != 0) goto L22
            androidx.lifecycle.ViewModelProvider$Factory r6 = r5.b
            androidx.lifecycle.ViewModel r6 = r6.create(r7)
            return r6
        L22:
            androidx.savedstate.SavedStateRegistry r2 = r5.e
            androidx.lifecycle.Lifecycle r3 = r5.d
            android.os.Bundle r4 = r5.c
            androidx.lifecycle.SavedStateHandleController r6 = androidx.lifecycle.SavedStateHandleController.create(r2, r3, r6, r4)
            if (r0 == 0) goto L47
            android.app.Application r0 = r5.a     // Catch: java.lang.reflect.InvocationTargetException -> L41 java.lang.InstantiationException -> L43 java.lang.IllegalAccessException -> L45
            if (r0 == 0) goto L47
            androidx.lifecycle.SavedStateHandle r2 = r6.getHandle()     // Catch: java.lang.reflect.InvocationTargetException -> L41 java.lang.InstantiationException -> L43 java.lang.IllegalAccessException -> L45
            java.lang.Object[] r0 = new java.lang.Object[]{r0, r2}     // Catch: java.lang.reflect.InvocationTargetException -> L41 java.lang.InstantiationException -> L43 java.lang.IllegalAccessException -> L45
            java.lang.Object r0 = r1.newInstance(r0)     // Catch: java.lang.reflect.InvocationTargetException -> L41 java.lang.InstantiationException -> L43 java.lang.IllegalAccessException -> L45
            androidx.lifecycle.ViewModel r0 = (androidx.lifecycle.ViewModel) r0     // Catch: java.lang.reflect.InvocationTargetException -> L41 java.lang.InstantiationException -> L43 java.lang.IllegalAccessException -> L45
            goto L55
        L41:
            r6 = move-exception
            goto L5b
        L43:
            r6 = move-exception
            goto L76
        L45:
            r6 = move-exception
            goto L92
        L47:
            androidx.lifecycle.SavedStateHandle r0 = r6.getHandle()     // Catch: java.lang.reflect.InvocationTargetException -> L41 java.lang.InstantiationException -> L43 java.lang.IllegalAccessException -> L45
            java.lang.Object[] r0 = new java.lang.Object[]{r0}     // Catch: java.lang.reflect.InvocationTargetException -> L41 java.lang.InstantiationException -> L43 java.lang.IllegalAccessException -> L45
            java.lang.Object r0 = r1.newInstance(r0)     // Catch: java.lang.reflect.InvocationTargetException -> L41 java.lang.InstantiationException -> L43 java.lang.IllegalAccessException -> L45
            androidx.lifecycle.ViewModel r0 = (androidx.lifecycle.ViewModel) r0     // Catch: java.lang.reflect.InvocationTargetException -> L41 java.lang.InstantiationException -> L43 java.lang.IllegalAccessException -> L45
        L55:
            java.lang.String r1 = "androidx.lifecycle.savedstate.vm.tag"
            r0.setTagIfAbsent(r1, r6)     // Catch: java.lang.reflect.InvocationTargetException -> L41 java.lang.InstantiationException -> L43 java.lang.IllegalAccessException -> L45
            return r0
        L5b:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "An exception happened in constructor of "
            r1.append(r2)
            r1.append(r7)
            java.lang.String r7 = r1.toString()
            java.lang.Throwable r6 = r6.getCause()
            r0.<init>(r7, r6)
            throw r0
        L76:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "A "
            r1.append(r2)
            r1.append(r7)
            java.lang.String r7 = " cannot be instantiated."
            r1.append(r7)
            java.lang.String r7 = r1.toString()
            r0.<init>(r7, r6)
            throw r0
        L92:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Failed to access "
            r1.append(r2)
            r1.append(r7)
            java.lang.String r7 = r1.toString()
            r0.<init>(r7, r6)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.SavedStateViewModelFactory.create(java.lang.String, java.lang.Class):androidx.lifecycle.ViewModel");
    }

    @Override // androidx.lifecycle.ViewModelProvider.OnRequeryFactory
    public void onRequery(@NonNull ViewModel viewModel) {
        SavedStateHandleController.attachHandleIfNeeded(viewModel, this.e, this.d);
    }

    @SuppressLint({"LambdaLast"})
    public SavedStateViewModelFactory(@Nullable Application application, @NonNull SavedStateRegistryOwner savedStateRegistryOwner, @Nullable Bundle bundle) {
        this.e = savedStateRegistryOwner.getSavedStateRegistry();
        this.d = savedStateRegistryOwner.getLifecycle();
        this.c = bundle;
        this.a = application;
        this.b = application != null ? ViewModelProvider.AndroidViewModelFactory.getInstance(application) : ViewModelProvider.NewInstanceFactory.getInstance();
    }

    @Override // androidx.lifecycle.ViewModelProvider.KeyedFactory, androidx.lifecycle.ViewModelProvider.Factory
    @NonNull
    public <T extends ViewModel> T create(@NonNull Class<T> cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return (T) create(canonicalName, cls);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }
}
