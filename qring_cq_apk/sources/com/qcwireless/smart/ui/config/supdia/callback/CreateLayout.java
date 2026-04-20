package com.qcwireless.smart.ui.config.supdia.callback;

import android.view.View;

/* JADX INFO: loaded from: classes4.dex */
public interface CreateLayout {
    void buildHead();

    View buildInputBody();

    void buildInputFooter(View view);

    void buildMultipleBody();

    void buildMultipleFooter();

    void buildProgressBody();

    void buildSingleBody();

    void buildSingleFooter();

    View buildView();

    View findMultipleBody();

    View findProgressBody();

    View findSingleBody();
}
