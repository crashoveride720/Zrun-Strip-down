package com.baidu.mapframework.nirvana.schedule;

import com.baidu.mapframework.nirvana.NirvanaFramework;

/* JADX INFO: loaded from: classes2.dex */
public class ScheduleConfig {

    /* JADX INFO: renamed from: d */
    private static final ScheduleConfig f20197d;

    /* JADX INFO: renamed from: e */
    private static final ScheduleConfig f20198e;

    /* JADX INFO: renamed from: f */
    private static final ScheduleConfig f20199f;

    /* JADX INFO: renamed from: a */
    private final TaskType f20200a;

    /* JADX INFO: renamed from: b */
    private final ScheduleTag f20201b;

    /* JADX INFO: renamed from: c */
    private LifecycleManager.Lifecycle f20202c;

    static {
        DataTaskType dataTaskTypeForUpdateData = DataTaskType.forUpdateData();
        ScheduleTag scheduleTag = ScheduleTag.NULL;
        f20197d = new ScheduleConfig(dataTaskTypeForUpdateData, scheduleTag);
        f20198e = new ScheduleConfig(DataTaskType.forUpdateData(), ScheduleTag.SETUP);
        f20199f = new ScheduleConfig(DataTaskType.forStatictics(), scheduleTag);
    }

    public ScheduleConfig(TaskType taskType, ScheduleTag scheduleTag) {
        this.f20200a = taskType;
        this.f20201b = scheduleTag;
    }

    public static ScheduleConfig forData() {
        return f20197d;
    }

    public static ScheduleConfig forSetupData() {
        return f20198e;
    }

    public static ScheduleConfig forStatistics() {
        return f20199f;
    }

    public static ScheduleConfig uiPage(String str) {
        return new ScheduleConfig(UITaskType.forPage(str), ScheduleTag.NULL);
    }

    public static ScheduleConfig uiScene(String str) {
        return new ScheduleConfig(UITaskType.forScene(str), ScheduleTag.NULL);
    }

    public void bindLifecycle() {
        TaskType taskType = this.f20200a;
        if (taskType instanceof UITaskType) {
            UITaskType uITaskType = (UITaskType) taskType;
            this.f20202c = NirvanaFramework.getLifecycleManager().m17435a(uITaskType.getType(), uITaskType.getName());
        }
    }

    public ScheduleTag getTag() {
        return this.f20201b;
    }

    public TaskType getType() {
        return this.f20200a;
    }

    public boolean isLifecycleActive() {
        LifecycleManager.Lifecycle lifecycle = this.f20202c;
        if (lifecycle != null) {
            return lifecycle.isActive();
        }
        return true;
    }

    public String toString() {
        return "ScheduleConfig{type=" + this.f20200a + ", tag=" + this.f20201b + '}';
    }
}
