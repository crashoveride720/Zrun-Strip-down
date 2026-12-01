package com.jieli.bluetooth_connect.tool.task;

import com.baidu.mapapi.UIMsg;
import com.jieli.bluetooth_connect.util.ConnectUtil;
import com.jieli.bluetooth_connect.util.JL_Log;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class TaskManager extends Thread {
    private static final String TAG = "TaskManager";
    private static volatile TaskManager instance;
    private volatile boolean isLocked;
    private volatile boolean isRunning;
    private volatile TaskBase task;
    private final List<TaskBase> taskList;
    private volatile int taskResult;

    private TaskManager() {
        super(TAG);
        this.taskList = new CopyOnWriteArrayList();
        this.taskResult = -1;
    }

    public static TaskManager getInstance() {
        if (instance == null) {
            synchronized (TaskManager.class) {
                try {
                    if (instance == null) {
                        instance = new TaskManager();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return instance;
    }

    private void lock() {
        if (this.isLocked) {
            return;
        }
        synchronized (this.taskList) {
            try {
                this.isLocked = true;
                JL_Log.m61886d(TAG, "lock", "Ready to lock thread.");
                this.taskList.wait();
            } catch (InterruptedException e10) {
                e10.printStackTrace();
            }
            this.isLocked = false;
            JL_Log.m61886d(TAG, "lock", "Release lock.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void unlock() {
        if (this.isLocked) {
            synchronized (this.taskList) {
                try {
                    this.taskList.notifyAll();
                } catch (Exception e10) {
                    e10.printStackTrace();
                    this.isLocked = false;
                    JL_Log.m61886d(TAG, "unlock", "occurred exception : " + e10.getMessage());
                }
            }
        }
    }

    public void abortTask(String str) {
        if (str == null || str.length() == 0) {
            if (this.task != null) {
                this.task.abort();
                this.task = null;
            }
            this.taskList.clear();
            return;
        }
        if (this.task != null && str.equals(this.task.getName())) {
            this.task.abort();
            this.task = null;
        }
        ArrayList arrayList = new ArrayList();
        for (TaskBase taskBase : this.taskList) {
            if (str.equals(taskBase.getName())) {
                arrayList.add(taskBase);
            }
        }
        if (arrayList.size() > 0) {
            this.taskList.removeAll(arrayList);
        }
    }

    public boolean addTask(TaskBase taskBase, boolean z10) {
        boolean zAdd = false;
        if (taskBase == null) {
            return false;
        }
        List<TaskBase> list = this.taskList;
        try {
            if (z10) {
                list.add(0, taskBase);
                zAdd = true;
            } else {
                zAdd = list.add(taskBase);
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        if (zAdd && this.taskList.size() == 1) {
            if (this.isRunning) {
                unlock();
            } else {
                start();
            }
        }
        return zAdd;
    }

    public void close() {
        this.isRunning = false;
        unlock();
        instance = null;
    }

    public TaskBase getCurrentTask() {
        return this.task;
    }

    public boolean isRunning() {
        return this.isRunning;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        this.isRunning = true;
        String str = TAG;
        JL_Log.m61886d(str, str, "start.");
        synchronized (this.taskList) {
            while (this.isRunning) {
                try {
                    this.task = null;
                    if (this.taskList.isEmpty()) {
                        lock();
                    } else {
                        this.task = this.taskList.remove(0);
                        if (this.task != null) {
                            this.taskResult = -1;
                            final String name = this.task.getName();
                            this.task.execute(new TaskObserver() { // from class: com.jieli.bluetooth_connect.tool.task.TaskManager.1
                                @Override // com.jieli.bluetooth_connect.tool.task.TaskObserver
                                public void onCancel(int i10) {
                                    JL_Log.m61886d(TaskManager.TAG, name, ConnectUtil.formatString("onCancel. reason = %d", Integer.valueOf(i10)));
                                    TaskManager.this.taskResult = UIMsg.m_AppUI.V_WM_ADDLISTUPDATE;
                                    TaskManager.this.unlock();
                                }

                                @Override // com.jieli.bluetooth_connect.tool.task.TaskObserver
                                public void onProgress(int i10) {
                                }

                                @Override // com.jieli.bluetooth_connect.tool.task.TaskObserver
                                public void onStart() {
                                }

                                @Override // com.jieli.bluetooth_connect.tool.task.TaskObserver
                                public void onStop(int i10, String str2) {
                                    JL_Log.m61886d(TaskManager.TAG, name, ConnectUtil.formatString("onStop. code = %d, %s", Integer.valueOf(i10), str2));
                                    TaskManager.this.taskResult = i10;
                                    TaskManager.this.unlock();
                                }
                            });
                            if (this.taskResult == -1) {
                                lock();
                            }
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        this.isRunning = false;
        this.taskList.clear();
        String str2 = TAG;
        JL_Log.m61886d(str2, str2, "stop.");
    }

    public boolean addTask(TaskBase taskBase) {
        return addTask(taskBase, false);
    }
}
