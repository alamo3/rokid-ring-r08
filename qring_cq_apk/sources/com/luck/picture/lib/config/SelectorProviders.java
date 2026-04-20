package com.luck.picture.lib.config;

import java.util.LinkedList;

/* JADX INFO: loaded from: classes4.dex */
public class SelectorProviders {
    public static volatile SelectorProviders b;
    public final LinkedList a = new LinkedList();

    public static SelectorProviders getInstance() {
        if (b == null) {
            synchronized (SelectorProviders.class) {
                try {
                    if (b == null) {
                        b = new SelectorProviders();
                    }
                } finally {
                }
            }
        }
        return b;
    }

    public void addSelectorConfigQueue(SelectorConfig selectorConfig) {
        this.a.add(selectorConfig);
    }

    public void destroy() {
        SelectorConfig selectorConfig = getSelectorConfig();
        if (selectorConfig != null) {
            selectorConfig.destroy();
            this.a.remove(selectorConfig);
        }
    }

    public SelectorConfig getSelectorConfig() {
        return this.a.size() > 0 ? (SelectorConfig) this.a.getLast() : new SelectorConfig();
    }

    public void reset() {
        for (int i = 0; i < this.a.size(); i++) {
            SelectorConfig selectorConfig = (SelectorConfig) this.a.get(i);
            if (selectorConfig != null) {
                selectorConfig.destroy();
            }
        }
        this.a.clear();
    }
}
