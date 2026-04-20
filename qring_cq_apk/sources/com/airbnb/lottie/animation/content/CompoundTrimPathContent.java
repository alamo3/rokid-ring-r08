package com.airbnb.lottie.animation.content;

import android.graphics.Path;
import com.airbnb.lottie.utils.Utils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class CompoundTrimPathContent {
    public List a = new ArrayList();

    public void addTrimPath(TrimPathContent trimPathContent) {
        this.a.add(trimPathContent);
    }

    public void apply(Path path) {
        for (int size = this.a.size() - 1; size >= 0; size--) {
            Utils.applyTrimPathIfNeeded(path, (TrimPathContent) this.a.get(size));
        }
    }
}
