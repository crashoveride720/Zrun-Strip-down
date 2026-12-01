package com.jieli.bluetooth_connect.tool.task;

import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.jieli.bluetooth_connect.impl.BluetoothCore;
import com.jieli.bluetooth_connect.util.BluetoothUtil;

/* JADX INFO: loaded from: classes4.dex */
abstract class TaskBase {
    public static final String TASK_RECONNECT_DEVICE = "reconnect_device";
    public static final String TASK_REMOVE_HISTORY = "remove_history";

    /* JADX INFO: renamed from: id */
    protected final int f64378id;
    protected volatile boolean isRunning;
    protected final String name;
    protected TaskObserver observer;
    protected final String tag = getClass().getSimpleName();

    public TaskBase(int i10, String str) {
        this.f64378id = i10;
        this.name = str;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m61881a(TaskBase taskBase) {
        TaskObserver taskObserver = taskBase.observer;
        if (taskObserver != null) {
            taskObserver.onStart();
        }
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m61882b(TaskBase taskBase, int i10) {
        TaskObserver taskObserver = taskBase.observer;
        if (taskObserver != null) {
            taskObserver.onCancel(i10);
        }
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m61883c(TaskBase taskBase, int i10, String str) {
        TaskObserver taskObserver = taskBase.observer;
        if (taskObserver != null) {
            taskObserver.onStop(i10, str);
        }
    }

    private void callbackEvent(Handler handler, Runnable runnable) {
        if (runnable == null) {
            return;
        }
        if (handler == null) {
            runnable.run();
        } else if (Looper.getMainLooper() == Looper.myLooper()) {
            runnable.run();
        } else {
            handler.post(runnable);
        }
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m61884d(TaskBase taskBase, int i10) {
        TaskObserver taskObserver = taskBase.observer;
        if (taskObserver != null) {
            taskObserver.onProgress(i10);
        }
    }

    public abstract boolean abort();

    public abstract void execute(TaskObserver taskObserver);

    public Context getContext() {
        return BluetoothCore.getContext();
    }

    public int getId() {
        return this.f64378id;
    }

    public String getName() {
        return this.name;
    }

    public BluetoothDevice getRemoteDevice(String str) {
        return BluetoothUtil.getRemoteDevice(getContext(), str);
    }

    public abstract boolean isTaskRunning();

    public void onCancel(Handler handler, final int i10) {
        if (this.isRunning) {
            this.isRunning = false;
            callbackEvent(handler, new Runnable() { // from class: com.jieli.bluetooth_connect.tool.task.e
                @Override // java.lang.Runnable
                public final void run() {
                    TaskBase.m61882b(this.f64385a, i10);
                }
            });
        }
    }

    public void onProgress(Handler handler, final int i10) {
        if (this.isRunning) {
            callbackEvent(handler, new Runnable() { // from class: com.jieli.bluetooth_connect.tool.task.f
                @Override // java.lang.Runnable
                public final void run() {
                    TaskBase.m61884d(this.f64387a, i10);
                }
            });
        }
    }

    public void onStart(Handler handler) {
        this.isRunning = true;
        callbackEvent(handler, new Runnable() { // from class: com.jieli.bluetooth_connect.tool.task.c
            @Override // java.lang.Runnable
            public final void run() {
                TaskBase.m61881a(this.f64381a);
            }
        });
    }

    public void onStop(Handler handler, final int i10, final String str) {
        if (this.isRunning) {
            this.isRunning = false;
            callbackEvent(handler, new Runnable() { // from class: com.jieli.bluetooth_connect.tool.task.d
                @Override // java.lang.Runnable
                public final void run() {
                    TaskBase.m61883c(this.f64382a, i10, str);
                }
            });
        }
    }

    public String printBtDeviceInfo(BluetoothDevice bluetoothDevice) {
        return BluetoothUtil.printBtDeviceInfo(getContext(), bluetoothDevice);
    }
}
