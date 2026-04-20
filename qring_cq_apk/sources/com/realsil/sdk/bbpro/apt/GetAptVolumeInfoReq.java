package com.realsil.sdk.bbpro.apt;

import androidx.annotation.NonNull;
import com.realsil.sdk.bbpro.core.transportlayer.Command;
import com.realsil.sdk.bbpro.profile.AppReq;
import com.realsil.sdk.bbpro.profile.GetStatusReq;
import com.realsil.sdk.core.bluetooth.connection.le.GattConnParams;

/* JADX INFO: loaded from: classes4.dex */
public final class GetAptVolumeInfoReq extends AppReq {
    public int a;

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public Command encode() {
        int i = this.a;
        return i == 1 ? new GetStatusReq.Builder((byte) 7).build().encode() : i == 2 ? new Command.Builder().writeType(2).packet(527, null).eventId(GattConnParams.GATT_MAX_MTU_SIZE).build() : i == 3 ? new Command.Builder().writeType(2).packet(3118, null).eventId(3118).build() : new Command.Builder().writeType(2).packet(3118, null).eventId(3118).build();
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public int getCommandId() {
        return 3118;
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public int getEventId() {
        return 3118;
    }

    @NonNull
    public String toString() {
        return String.format("GetAptVolumeInfoReq(volumeSpecVersion=0x%04X) {", Integer.valueOf(this.a)) + "\n}";
    }

    public static class Builder {
        public int a;

        public Builder() {
            this.a = 3;
        }

        public GetAptVolumeInfoReq build() {
            return new GetAptVolumeInfoReq(this.a);
        }

        public Builder(int i) {
            this.a = i;
        }
    }

    public GetAptVolumeInfoReq(int i) {
        this.a = i;
    }
}
