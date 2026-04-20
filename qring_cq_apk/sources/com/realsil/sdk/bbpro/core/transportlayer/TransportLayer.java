package com.realsil.sdk.bbpro.core.transportlayer;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.text.TextUtils;
import com.realsil.sdk.bbpro.core.transportlayer.Command;
import com.realsil.sdk.bbpro.core.transportlayer.TransportLayerConfig;
import com.realsil.sdk.core.RtkCore;
import com.realsil.sdk.core.base.BaseThread;
import com.realsil.sdk.core.bluetooth.compat.BluetoothAdapterCompat;
import com.realsil.sdk.core.logger.ZLogger;
import com.realsil.sdk.core.utility.DataConverter;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class TransportLayer {
    public static boolean D = true;
    public static boolean TDBG = false;
    public static boolean TTDBG = false;
    public static boolean VDBG = true;
    public Context a;
    public BluetoothAdapter b;
    public final Object c;
    public volatile int d;
    public volatile int e;
    public CommandThread f;
    public volatile boolean g;
    public final Object h;
    public AckThread i;
    public ThreadRx j;
    public List k;
    public TransportLayerConfig l;
    public HashSet m;
    public volatile Command n;
    public final Object o;
    public volatile boolean p;
    public final Object q;
    public volatile boolean r;
    public final Object s;
    public DataParser t;

    public class AckThread extends BaseThread<Command> {
        public AckThread() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            setName("AckThread");
            if (TransportLayer.VDBG) {
                ZLogger.v("AckThread is running...");
            }
            while (!Thread.currentThread().isInterrupted() && !isCanceled()) {
                Command commandTake = take();
                if (commandTake != null) {
                    TransportLayer.this.b(commandTake);
                    TransportLayer.this.g = !isEmpty();
                    ZLogger.v(TransportLayer.VDBG, "hasPendingAck=" + TransportLayer.this.g);
                    TransportLayer.this.d();
                }
            }
            if (TransportLayer.VDBG) {
                ZLogger.v("AckThread stopped");
            }
        }
    }

    public class CommandThread extends BaseThread<Command> {
        public CommandThread() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            setName("CommandThread");
            if (TransportLayer.VDBG) {
                ZLogger.v("CommandThread is running...");
            }
            TransportLayer.this.n = null;
            while (!Thread.currentThread().isInterrupted() && !isCanceled()) {
                Command commandTake = take();
                if (commandTake != null) {
                    TransportLayer.this.sendPacket(commandTake);
                }
            }
            if (TransportLayer.VDBG) {
                ZLogger.v("CommandThread stopped");
            }
        }
    }

    public TransportLayer(Context context) {
        this(context, new TransportLayerConfig.Builder().build());
    }

    public void addIgnoreAckEvent(int i) {
        this.m.add(Integer.valueOf(i));
    }

    public void appendRxData(byte[] bArr) {
        if (this.j == null || bArr == null) {
            return;
        }
        ZLogger.v(TTDBG, "append rx data");
        this.j.addQueue(bArr);
    }

    public void destroy() {
        if (VDBG) {
            ZLogger.v("destroy transport layer");
        }
        synchronized (this.k) {
            try {
                List list = this.k;
                if (list != null) {
                    list.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        a();
    }

    public void disconnect() {
        if (VDBG) {
            ZLogger.v("disconnect");
        }
        a();
    }

    public void dispatchConnectionStateChange(String str, int i) {
        try {
            synchronized (this.k) {
                try {
                    List list = this.k;
                    if (list != null && !list.isEmpty()) {
                        Iterator it = this.k.iterator();
                        while (it.hasNext()) {
                            ((TransportLayerCallback) it.next()).onConnectionStateChanged(str, i);
                        }
                    }
                } finally {
                }
            }
        } catch (Exception e) {
            ZLogger.w(e.toString());
        }
    }

    public int getConnectionState() {
        return 0;
    }

    public TransportLayerConfig getTransportLayerConfig() {
        return this.l;
    }

    public void initConnector() {
        this.e = 0;
        this.d = 1;
        g();
        e();
        f();
    }

    public boolean isConnected() {
        return false;
    }

    public boolean isDisConnected() {
        return true;
    }

    public void register(TransportLayerCallback transportLayerCallback) {
        if (transportLayerCallback == null) {
            ZLogger.w(D, "callback should not be null");
            return;
        }
        synchronized (this.k) {
            try {
                if (this.k == null) {
                    this.k = new CopyOnWriteArrayList();
                }
                if (!this.k.contains(transportLayerCallback)) {
                    this.k.add(transportLayerCallback);
                }
                if (VDBG) {
                    ZLogger.v("callback's size=" + this.k.size());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void removeIgnoreAckEvent(int i) {
        this.m.remove(Integer.valueOf(i));
    }

    public synchronized boolean sendAck(Command command) {
        try {
            if (this.i == null) {
                e();
            }
            if (this.i == null) {
                return false;
            }
            if (TDBG) {
                ZLogger.v(String.format(Locale.US, "<< writeType=%d, (%d)%s", Integer.valueOf(command.getWriteType()), Integer.valueOf(command.getPayloadLength()), DataConverter.bytes2Hex(command.getPayload())));
            }
            this.g = true;
            this.i.addQueue(command);
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Deprecated
    public boolean sendCmd(byte[] bArr) {
        return sendCommand(new Command.Builder().writeType(2).payload(bArr).build());
    }

    public synchronized boolean sendCommand(Command command) {
        if (command == null) {
            return false;
        }
        try {
            if (this.f == null) {
                g();
            }
            CommandThread commandThread = this.f;
            if (commandThread == null) {
                return false;
            }
            commandThread.addQueue(command);
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized boolean sendData(byte[] bArr) {
        ZLogger.v("sendData");
        return false;
    }

    public boolean sendPacket(Command command) {
        boolean zTransmitCommand;
        if (TDBG) {
            ZLogger.v(String.format(Locale.US, "<< writeType=%d,(0x%04X -> 0x%04X) (%d)%s", Integer.valueOf(command.getWriteType()), Integer.valueOf(command.getCommandId()), Integer.valueOf(command.getEventId()), Integer.valueOf(command.getPayloadLength()), DataConverter.bytes2Hex(command.getPayload())));
        }
        a(command);
        if (command.getWriteType() == 1) {
            return transmitCommand(command);
        }
        synchronized (this.o) {
            try {
                if (command.isCommandIdAvailable()) {
                    this.n = command;
                }
            } finally {
            }
        }
        int i = 0;
        this.p = false;
        this.r = false;
        boolean z = false;
        do {
            if (this.g) {
                ZLogger.v(TDBG, "wait ack transmitter");
                synchronized (this.h) {
                    if (this.g) {
                        try {
                            this.h.wait(1000L);
                        } catch (InterruptedException unused) {
                        }
                    }
                    ZLogger.v(TDBG, "hasPendingAck=" + this.g);
                }
            }
            zTransmitCommand = transmitCommand(command);
            if (!zTransmitCommand) {
                break;
            }
            synchronized (this.q) {
                if (!this.p) {
                    try {
                        this.q.wait(command.getTimeout());
                    } catch (InterruptedException unused2) {
                    }
                    boolean z2 = this.p;
                    boolean z3 = !z2;
                    boolean z4 = this.p;
                    if (z2) {
                        ZLogger.v(TDBG, String.format(Locale.US, "ACK(0x%04X) complete, writeType=%d times=%d", Integer.valueOf(command.getCommandId()), Integer.valueOf(command.getWriteType()), Integer.valueOf(i)));
                    } else {
                        ZLogger.v(VDBG, String.format(Locale.US, "ACK(0x%04X), writeType=%d timeout for %d ms, times=%d", Integer.valueOf(command.getCommandId()), Integer.valueOf(command.getWriteType()), Long.valueOf(command.getTimeout()), Integer.valueOf(i)));
                    }
                    z = z3;
                    zTransmitCommand = z4;
                }
            }
            i++;
            if (i > command.getRetransmitCount()) {
                break;
            }
        } while (z);
        if (command.getWriteType() == 3) {
            synchronized (this.s) {
                if (!this.r) {
                    ZLogger.v(TDBG, String.format("wait response for command 0x%04X", Integer.valueOf(command.getCommandId())));
                    try {
                        this.s.wait(command.getResponseTimeout());
                    } catch (InterruptedException unused3) {
                    }
                    if (!this.r) {
                        ZLogger.d(VDBG, String.format(Locale.US, "Event(0x%04X), timeout for %d ms", Integer.valueOf(command.getEventId()), Long.valueOf(command.getResponseTimeout())));
                    }
                }
            }
        }
        return zTransmitCommand;
    }

    public void setDataParser(DataParser dataParser) {
        ZLogger.v("setDataParser");
        this.t = dataParser;
    }

    public boolean transmitCommand(Command command) {
        return sendData(command.encode());
    }

    public synchronized boolean transmitCommandSync(Command command) {
        return sendData(command.encode());
    }

    public void unregister(TransportLayerCallback transportLayerCallback) {
        synchronized (this.k) {
            try {
                List list = this.k;
                if (list != null) {
                    list.remove(transportLayerCallback);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public TransportLayer(Context context, TransportLayerConfig transportLayerConfig) {
        this.c = new Object();
        this.d = 1;
        this.e = 0;
        this.g = false;
        this.h = new Object();
        this.m = new HashSet();
        this.o = new Object();
        this.q = new Object();
        this.s = new Object();
        this.t = null;
        this.a = context;
        this.l = transportLayerConfig;
        D = RtkCore.DEBUG;
        VDBG = RtkCore.VDBG;
        this.k = new CopyOnWriteArrayList();
        this.b = BluetoothAdapterCompat.getBluetoothAdapter(this.a);
    }

    public final void c() {
        synchronized (this.q) {
            this.p = true;
            this.q.notifyAll();
        }
    }

    public final void d() {
        synchronized (this.h) {
            this.h.notifyAll();
        }
    }

    public final void e() {
        AckThread ackThread = this.i;
        if (ackThread != null) {
            ackThread.cancel(true);
        }
        if (VDBG) {
            ZLogger.v("startAckThread.");
        }
        this.g = false;
        AckThread ackThread2 = new AckThread();
        this.i = ackThread2;
        ackThread2.start();
    }

    public final void f() {
        ZLogger.v(TDBG, "startRxSchedule.");
        ThreadRx threadRx = this.j;
        if (threadRx != null) {
            threadRx.cancel(true);
        }
        ThreadRx threadRx2 = new ThreadRx();
        this.j = threadRx2;
        threadRx2.start();
    }

    public final void g() {
        CommandThread commandThread = this.f;
        if (commandThread != null) {
            commandThread.cancel(true);
        }
        if (VDBG) {
            ZLogger.v("startTxSchedule.");
        }
        CommandThread commandThread2 = new CommandThread();
        this.f = commandThread2;
        commandThread2.start();
    }

    public final boolean b(Command command) {
        if (command.getPayload() == null) {
            ZLogger.v("payload == null");
            return false;
        }
        a(command);
        return transmitCommand(command);
    }

    public BluetoothDevice a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        BluetoothAdapter bluetoothAdapter = this.b;
        if (bluetoothAdapter == null) {
            ZLogger.w(D, "mBluetoothAdapter == null");
            return null;
        }
        try {
            return bluetoothAdapter.getRemoteDevice(str);
        } catch (Exception e) {
            ZLogger.w(e.toString());
            return null;
        }
    }

    @Deprecated
    public boolean sendCommand(short s, short s2, byte[] bArr) {
        return sendCommand(new Command.Builder().writeType(2).packet(s, bArr).eventId(s2).build());
    }

    @Deprecated
    public boolean sendCmd(short s, byte[] bArr) {
        return sendCommand(new Command.Builder().writeType(2).packet(s, bArr).build());
    }

    public void b() {
        a();
    }

    public final synchronized void a(Command command) {
        command.setSn(this.d);
        ZLogger.v(TTDBG, String.format("increaseSequenceId:0x%02X", Integer.valueOf(this.d)));
        if (this.d != 255) {
            this.d++;
        } else {
            this.d = 1;
        }
    }

    public boolean sendAck(int i, byte b) {
        return b(new Command.Builder().writeType(1).commandId(i).payload(AckPacket.encode(i, b)).build());
    }

    public final void a(boolean z) {
        synchronized (this.s) {
            this.r = z;
            this.s.notifyAll();
        }
    }

    public final void a() {
        if (this.j != null) {
            if (TDBG) {
                ZLogger.v("clearRx");
            }
            this.j.clearQueue();
            this.j.cancel(true);
        }
        if (this.f != null) {
            if (TDBG) {
                ZLogger.v("clearTx.");
            }
            this.f.clearQueue();
            c();
        }
        if (this.i != null) {
            this.g = false;
            if (TDBG) {
                ZLogger.v("clearAck.hasPendingAck=" + this.g);
            }
            this.i.clearQueue();
            c();
            d();
        }
    }

    public class ThreadRx extends BaseThread<byte[]> {
        public byte[] c;

        public ThreadRx() {
            this.c = new byte[0];
        }

        public final void a(byte[] bArr, boolean z) {
            if (TransportLayer.this.t != null) {
                ZLogger.v(TransportLayer.VDBG, "use customize data parser to parse decode");
                DataRarserResult dataRarserResultDecodeRxData = TransportLayer.this.t.decodeRxData(bArr, z);
                List<TransportLayerPacket> list = dataRarserResultDecodeRxData.transportLayerPacketList;
                if (list == null || list.isEmpty()) {
                    ZLogger.v("no packet found");
                } else {
                    Iterator<TransportLayerPacket> it = list.iterator();
                    while (it.hasNext()) {
                        b(it.next());
                    }
                }
                this.c = dataRarserResultDecodeRxData.cacheBuffer;
                return;
            }
            int length = bArr.length;
            ZLogger.v(TransportLayer.TDBG, String.format(Locale.US, "decodeRxData,totalLength=%d, containsCache=%b", Integer.valueOf(length), Boolean.valueOf(z)));
            int packetLength = 0;
            do {
                int i = length - packetLength;
                if (i <= 0) {
                    break;
                }
                try {
                    byte[] bArr2 = new byte[i];
                    System.arraycopy(bArr, packetLength, bArr2, 0, i);
                    TransportLayerPacket transportLayerPacketBuilderPacket = TransportLayerPacket.builderPacket(bArr2);
                    if (transportLayerPacketBuilderPacket == null) {
                        break;
                    }
                    b(transportLayerPacketBuilderPacket);
                    packetLength += transportLayerPacketBuilderPacket.getPacketLength();
                } catch (Exception e) {
                    ZLogger.w(e.toString());
                }
            } while (packetLength < length);
            int i2 = length - packetLength;
            if (i2 <= 0) {
                this.c = new byte[0];
                return;
            }
            ZLogger.v(TransportLayer.TDBG, String.format(Locale.US, "decodeRxData,remainLength=%d", Integer.valueOf(i2)));
            if (!z || i2 <= 2024) {
                byte[] bArr3 = new byte[i2];
                this.c = bArr3;
                System.arraycopy(bArr, packetLength, bArr3, 0, i2);
            } else {
                this.c = new byte[0];
                ZLogger.v(TransportLayer.VDBG, "auto clean cache:" + i2);
            }
        }

        public final void b(TransportLayerPacket transportLayerPacket) {
            int opcode = transportLayerPacket.getOpcode();
            transportLayerPacket.getPayload();
            byte[] parameters = transportLayerPacket.getParameters();
            boolean z = transportLayerPacket.getSeqNum() == TransportLayer.this.e;
            TransportLayer.this.e = transportLayerPacket.getSeqNum();
            ZLogger.v(TransportLayer.TTDBG, String.format("processPacket:isAck=%b", Boolean.valueOf(transportLayerPacket.isAckPkt())));
            if (!transportLayerPacket.isAckPkt()) {
                TransportLayer transportLayer = TransportLayer.this;
                if (transportLayer.l.ackRequired && !transportLayer.m.contains(Integer.valueOf(transportLayerPacket.getOpcode()))) {
                    TransportLayer.this.sendAck(transportLayerPacket.getOpcode(), (byte) 0);
                }
                if (TransportLayer.TDBG) {
                    ZLogger.v(String.format(Locale.US, ">> [0x%02X(%b) PACK->0x%04X] %s", Byte.valueOf(transportLayerPacket.getSeqNum()), Boolean.valueOf(z), Integer.valueOf(opcode), DataConverter.bytes2Hex(parameters)));
                }
                if (z) {
                    return;
                }
                a(transportLayerPacket);
                return;
            }
            if (z) {
                return;
            }
            AckPacket ackPacket = transportLayerPacket.toAckPacket();
            if (ackPacket != null) {
                if (TransportLayer.TDBG) {
                    ZLogger.v(String.format(Locale.US, ">> [0x%02X ACK->0x%04X] 0x%02X", Byte.valueOf(transportLayerPacket.getSeqNum()), Integer.valueOf(ackPacket.getToAckId()), Byte.valueOf(ackPacket.getStatus())));
                }
                a(ackPacket);
            } else if (TransportLayer.VDBG) {
                ZLogger.d(String.format(Locale.US, ">> [0x%02X NA->0x%04X] %s", Byte.valueOf(transportLayerPacket.getSeqNum()), Integer.valueOf(opcode), DataConverter.bytes2Hex(parameters)));
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            if (TransportLayer.VDBG) {
                ZLogger.d("RxThread is running");
            }
            while (!Thread.currentThread().isInterrupted() && !isCanceled()) {
                byte[] bArrTake = take();
                if (bArrTake != null) {
                    ZLogger.v(TransportLayer.TTDBG, "decode rx data");
                    byte[] bArr = this.c;
                    if (bArr.length > 0) {
                        byte[] bArr2 = new byte[bArr.length + bArrTake.length];
                        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                        System.arraycopy(bArrTake, 0, bArr2, this.c.length, bArrTake.length);
                        a(bArr2, true);
                    } else {
                        a(bArrTake, false);
                    }
                }
            }
            if (TransportLayer.TTDBG) {
                ZLogger.d("RxThread stopped");
            }
        }

        public final void a(AckPacket ackPacket) {
            synchronized (TransportLayer.this.o) {
                try {
                    if (TransportLayer.this.n != null) {
                        if (TransportLayer.this.n.getCommandId() == ackPacket.getToAckId()) {
                            if (TransportLayer.this.n.getWriteType() == 2) {
                                ZLogger.v(TransportLayer.TDBG, String.format("clean active command 0x%04X", Integer.valueOf(TransportLayer.this.n.getCommandId())));
                                TransportLayer.this.n = null;
                            } else if (ackPacket.getStatus() == 2) {
                                ZLogger.v(TransportLayer.TDBG, String.format("clean active command 0x%04X", Integer.valueOf(TransportLayer.this.n.getCommandId())));
                                TransportLayer.this.n = null;
                                TransportLayer.this.a(true);
                            }
                            TransportLayer.this.c();
                        } else {
                            ZLogger.v(TransportLayer.VDBG, String.format("ignore ACK, expect is 0x%04X", Integer.valueOf(TransportLayer.this.n.getCommandId())));
                        }
                    } else {
                        ZLogger.v(TransportLayer.TDBG, String.format("no process command for ACK 0x%04X", Integer.valueOf(ackPacket.getToAckId())));
                        TransportLayer.this.c();
                    }
                } finally {
                }
            }
            try {
                synchronized (TransportLayer.this.k) {
                    try {
                        List list = TransportLayer.this.k;
                        if (list != null && !list.isEmpty()) {
                            Iterator it = TransportLayer.this.k.iterator();
                            while (it.hasNext()) {
                                ((TransportLayerCallback) it.next()).onAckReceive(ackPacket);
                            }
                        }
                    } finally {
                    }
                }
            } catch (Exception e) {
                ZLogger.w(e.toString());
            }
        }

        public final void a(TransportLayerPacket transportLayerPacket) {
            synchronized (TransportLayer.this.o) {
                try {
                    if (TransportLayer.this.n != null) {
                        if (TransportLayer.this.n.getEventId() == transportLayerPacket.getOpcode()) {
                            ZLogger.v(TransportLayer.TTDBG, String.format("clean active command 0x%04X", Integer.valueOf(TransportLayer.this.n.getCommandId())));
                            TransportLayer.this.n = null;
                            TransportLayer.this.c();
                            TransportLayer.this.a(true);
                        } else {
                            ZLogger.v(TransportLayer.TTDBG, String.format("processCommand.eventId(0x%04X) != packet.opcode(0x%04X)", Integer.valueOf(TransportLayer.this.n.getEventId()), Integer.valueOf(transportLayerPacket.getOpcode())));
                        }
                    } else {
                        ZLogger.v(TransportLayer.TTDBG, "no command is processing");
                    }
                } finally {
                }
            }
            try {
                synchronized (TransportLayer.this.k) {
                    try {
                        List list = TransportLayer.this.k;
                        if (list != null && !list.isEmpty()) {
                            Iterator it = TransportLayer.this.k.iterator();
                            while (it.hasNext()) {
                                ((TransportLayerCallback) it.next()).onDataReceive(transportLayerPacket);
                            }
                        }
                    } finally {
                    }
                }
            } catch (Exception e) {
                ZLogger.w(e.toString());
            }
        }
    }
}
