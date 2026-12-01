package com.jieli.bluetooth_connect.bean.spp;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothSocket;
import com.jieli.bluetooth_connect.tool.spp.ReceiveSppDataThread;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public class SppDevice {
    private final BluetoothDevice device;
    private boolean isUsing;
    private boolean isWaitingBoundState;
    private boolean isWaitingUUID;
    private final SppConnectParam param;
    private final Map<UUID, UUIDState> uuidStateMap = new HashMap();
    private final List<UUID> connectingUUIDs = new ArrayList();

    public SppDevice(BluetoothDevice bluetoothDevice, SppConnectParam sppConnectParam) {
        this.device = bluetoothDevice;
        this.param = sppConnectParam;
    }

    private UUIDState getUUIDState(UUID uuid) {
        if (uuid == null) {
            return null;
        }
        return this.uuidStateMap.get(uuid);
    }

    private void removeUUIDState(UUID uuid) {
        UUIDState uUIDStateRemove;
        if (uuid == null || (uUIDStateRemove = this.uuidStateMap.remove(uuid)) == null) {
            return;
        }
        ReceiveSppDataThread recvThread = uUIDStateRemove.getRecvThread();
        if (recvThread != null) {
            recvThread.stopThread();
        }
        uUIDStateRemove.setRecvThread(null).setState(0);
    }

    public UUID getConnectingUUID() {
        if (this.connectingUUIDs.isEmpty()) {
            return null;
        }
        return this.connectingUUIDs.get(0);
    }

    public List<UUID> getConnectingUUIDList() {
        return this.connectingUUIDs;
    }

    public int getConnection(UUID uuid) {
        UUIDState uUIDState = getUUIDState(uuid);
        if (uUIDState == null) {
            return 0;
        }
        return uUIDState.getState();
    }

    public BluetoothDevice getDevice() {
        return this.device;
    }

    public SppConnectParam getParam() {
        return this.param;
    }

    public BluetoothSocket getSocket(UUID uuid) {
        ReceiveSppDataThread recvThread;
        UUIDState uUIDState = getUUIDState(uuid);
        if (uUIDState == null || (recvThread = uUIDState.getRecvThread()) == null) {
            return null;
        }
        return recvThread.getSocket();
    }

    public Map<UUID, UUIDState> getUuidStateMap() {
        return this.uuidStateMap;
    }

    public boolean isSppConnected() {
        ReceiveSppDataThread recvThread;
        for (UUIDState uUIDState : this.uuidStateMap.values()) {
            if (uUIDState.getState() == 2 && (recvThread = uUIDState.getRecvThread()) != null && recvThread.getSocket().isConnected()) {
                return true;
            }
        }
        return false;
    }

    public boolean isSppConnecting() {
        Iterator<UUIDState> it = this.uuidStateMap.values().iterator();
        while (it.hasNext()) {
            if (it.next().getState() == 1) {
                return true;
            }
        }
        return false;
    }

    public boolean isUsing() {
        return this.isUsing;
    }

    public boolean isWaitingBoundState() {
        return this.isWaitingBoundState;
    }

    public boolean isWaitingUUID() {
        return this.isWaitingUUID;
    }

    public void reset() {
        Iterator it = new HashSet(this.uuidStateMap.keySet()).iterator();
        while (it.hasNext()) {
            removeUUIDState((UUID) it.next());
        }
        this.connectingUUIDs.clear();
        this.isWaitingBoundState = false;
        this.isWaitingUUID = false;
        this.isUsing = false;
    }

    public SppDevice setConnection(UUID uuid, int i10) {
        UUIDState uUIDState = getUUIDState(uuid);
        if (uUIDState == null) {
            uUIDState = new UUIDState(uuid);
            this.uuidStateMap.put(uuid, uUIDState);
        }
        if (uUIDState.getState() != i10) {
            uUIDState.setState(i10);
            if (i10 == 0) {
                removeUUIDState(uuid);
            }
        }
        return this;
    }

    public void setReceiveSppDataThread(ReceiveSppDataThread receiveSppDataThread) {
        UUIDState uUIDState;
        if (receiveSppDataThread == null || (uUIDState = getUUIDState(receiveSppDataThread.getUuid())) == null) {
            return;
        }
        uUIDState.setRecvThread(receiveSppDataThread);
    }

    public SppDevice setUsing(boolean z10) {
        this.isUsing = z10;
        return this;
    }

    public SppDevice setWaitingBoundState(boolean z10) {
        this.isWaitingBoundState = z10;
        return this;
    }

    public SppDevice setWaitingUUID(boolean z10) {
        this.isWaitingUUID = z10;
        return this;
    }

    public String toString() {
        return "SppDevice{device=" + this.device + ", param=" + this.param + ", connectedUUIDs=" + this.uuidStateMap.keySet() + ", isWaitingBoundState=" + this.isWaitingBoundState + ", isWaitingUUID=" + this.isWaitingUUID + ", isUsing=" + this.isUsing + '}';
    }
}
