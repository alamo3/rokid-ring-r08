package androidx.camera.core;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.core.processing.TargetUtils;
import androidx.core.util.Preconditions;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class UseCaseGroup {
    public final ViewPort a;
    public final List b;
    public final List c;

    public static final class Builder {
        public static final List d = Arrays.asList(1, 2, 4, 3, 7);
        public ViewPort a;
        public final List b = new ArrayList();
        public final List c = new ArrayList();

        private void checkEffectTargets() {
            Iterator it = this.c.iterator();
            int i = 0;
            while (it.hasNext()) {
                int targets = ((CameraEffect) it.next()).getTargets();
                TargetUtils.checkSupportedTargets(d, targets);
                int i2 = i & targets;
                if (i2 > 0) {
                    throw new IllegalArgumentException(String.format(Locale.US, "More than one effects has targets %s.", TargetUtils.getHumanReadableName(i2)));
                }
                i |= targets;
            }
        }

        @NonNull
        public Builder addEffect(@NonNull CameraEffect cameraEffect) {
            this.c.add(cameraEffect);
            return this;
        }

        @NonNull
        public Builder addUseCase(@NonNull UseCase useCase) {
            this.b.add(useCase);
            return this;
        }

        @NonNull
        public UseCaseGroup build() {
            Preconditions.checkArgument(!this.b.isEmpty(), "UseCase must not be empty.");
            checkEffectTargets();
            return new UseCaseGroup(this.a, this.b, this.c);
        }

        @NonNull
        public Builder setViewPort(@NonNull ViewPort viewPort) {
            this.a = viewPort;
            return this;
        }
    }

    public UseCaseGroup(@Nullable ViewPort viewPort, @NonNull List<UseCase> list, @NonNull List<CameraEffect> list2) {
        this.a = viewPort;
        this.b = list;
        this.c = list2;
    }

    @NonNull
    public List<CameraEffect> getEffects() {
        return this.c;
    }

    @NonNull
    public List<UseCase> getUseCases() {
        return this.b;
    }

    @Nullable
    public ViewPort getViewPort() {
        return this.a;
    }
}
