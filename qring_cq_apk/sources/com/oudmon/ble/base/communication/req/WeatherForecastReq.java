package com.oudmon.ble.base.communication.req;

import com.oudmon.ble.base.communication.utils.DataParseUtils;

/* JADX INFO: loaded from: classes4.dex */
public class WeatherForecastReq extends MixtureReq {

    public static class WeatherForecastBuilder {
        public int a;
        public long b;
        public int c;
        public int d;
        public int e;
        public int f;
        public boolean g;

        public WeatherForecastBuilder setHumidity(int i) {
            this.f = i;
            return this;
        }

        public WeatherForecastBuilder setIndex(int i) {
            this.a = i;
            return this;
        }

        public WeatherForecastBuilder setMaxDegree(int i) {
            this.e = i;
            return this;
        }

        public WeatherForecastBuilder setMinDegree(int i) {
            this.d = i;
            return this;
        }

        public WeatherForecastBuilder setTakeUmbrella(boolean z) {
            this.g = z;
            return this;
        }

        public WeatherForecastBuilder setTimeStamp(long j) {
            this.b = j;
            return this;
        }

        public WeatherForecastBuilder setWeatherType(int i) {
            this.c = i;
            return this;
        }

        public String toString() {
            return "WeatherForecastBuilder{index=" + this.a + ", timeStamp=" + this.b + ", weatherType=" + this.c + ", minDegree=" + this.d + ", maxDegree=" + this.e + ", humidity=" + this.f + ", takeUmbrella=" + this.g + '}';
        }
    }

    public static WeatherForecastReq getWriteInstance(WeatherForecastBuilder weatherForecastBuilder) {
        return new WeatherForecastReq() { // from class: com.oudmon.ble.base.communication.req.WeatherForecastReq.1
            {
                super();
                byte[] bArr = new byte[10];
                this.b = bArr;
                bArr[0] = (byte) this.c.a;
                System.arraycopy(DataParseUtils.intToByteArray((int) this.c.b), 0, this.b, 1, 4);
                this.b[5] = (byte) this.c.c;
                this.b[6] = (byte) this.c.d;
                this.b[7] = (byte) this.c.e;
                this.b[8] = (byte) this.c.f;
                this.b[9] = (byte) (this.c.g ? 1 : 2);
            }
        };
    }

    private WeatherForecastReq() {
        super((byte) 26);
    }
}
