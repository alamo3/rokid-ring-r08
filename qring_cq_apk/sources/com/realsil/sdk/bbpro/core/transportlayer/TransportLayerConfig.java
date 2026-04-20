package com.realsil.sdk.bbpro.core.transportlayer;

/* JADX INFO: loaded from: classes4.dex */
public final class TransportLayerConfig {
    public boolean ackRequired;
    public DataParser dataParser;
    public boolean flushEnabled;

    public static final class Builder {
        public boolean a = true;
        public boolean b = true;
        public DataParser dataParser = null;

        public Builder ackRequired(boolean z) {
            this.a = z;
            return this;
        }

        public TransportLayerConfig build() {
            return new TransportLayerConfig(this.a, this.b, this.dataParser);
        }

        public Builder dataParser(DataParser dataParser) {
            this.dataParser = dataParser;
            return this;
        }

        public Builder output(boolean z) {
            this.b = z;
            return this;
        }
    }

    public TransportLayerConfig(boolean z, boolean z2, DataParser dataParser) {
        this.ackRequired = z;
        this.flushEnabled = z2;
        this.dataParser = dataParser;
    }
}
