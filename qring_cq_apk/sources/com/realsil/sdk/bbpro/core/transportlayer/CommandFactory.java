package com.realsil.sdk.bbpro.core.transportlayer;

import com.realsil.sdk.bbpro.core.transportlayer.Command;

/* JADX INFO: loaded from: classes4.dex */
public final class CommandFactory {
    public static Command fromCommandId(int i) {
        return new Command.Builder().writeType(2).packet(i, null).build();
    }

    public static Command fromCommandIdWithParameters(int i, byte[] bArr) {
        return new Command.Builder().writeType(2).packet(i, bArr).build();
    }
}
