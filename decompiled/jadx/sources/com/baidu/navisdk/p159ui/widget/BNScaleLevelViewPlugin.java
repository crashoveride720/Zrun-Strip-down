package com.baidu.navisdk.p159ui.widget;

import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.AbstractCallableC7422g;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes3.dex */
public class BNScaleLevelViewPlugin {
    private static final int DEFAULT_DELAY_TIME = 1000;
    private long mSwitchModeDelayTime;
    private AbstractC7421f mSwitchModeTask;
    private int mode;
    private SwitchModeCallback modeCallback;

    @Retention(RetentionPolicy.SOURCE)
    public @interface ScaleViewMode {
        public static final int LOGO = 1;
        public static final int NORMAL = 2;
    }

    public interface SwitchModeCallback {
        void switchMode(int i10);
    }

    public BNScaleLevelViewPlugin(SwitchModeCallback switchModeCallback) {
        this.mode = 2;
        this.mSwitchModeDelayTime = 1000L;
        this.modeCallback = switchModeCallback;
    }

    private void cancelTask() {
        if (this.mSwitchModeTask != null) {
            C7418c.m39119a().mo18733a((AbstractCallableC7422g) this.mSwitchModeTask, true);
        }
    }

    private void checkSwitchModeDelayTime() {
        if (this.mSwitchModeDelayTime < 0) {
            this.mSwitchModeDelayTime = 1000L;
        }
    }

    private AbstractC7421f getSwitchModeTask() {
        if (this.mSwitchModeTask == null) {
            this.mSwitchModeTask = new AbstractC7421f("BNScaleLevelView-Task", null) { // from class: com.baidu.navisdk.ui.widget.BNScaleLevelViewPlugin.1
                @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
                public Object execute() {
                    BNScaleLevelViewPlugin bNScaleLevelViewPlugin = BNScaleLevelViewPlugin.this;
                    bNScaleLevelViewPlugin.switchMode(bNScaleLevelViewPlugin.mode);
                    return null;
                }
            };
        }
        return this.mSwitchModeTask;
    }

    private void submitTask() {
        checkSwitchModeDelayTime();
        C7418c.m39119a().mo39124a(getSwitchModeTask(), new C7420e(9, 0), this.mSwitchModeDelayTime);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void switchMode(int i10) {
        SwitchModeCallback switchModeCallback = this.modeCallback;
        if (switchModeCallback != null) {
            switchModeCallback.switchMode(i10);
        }
    }

    public void release() {
        if (this.mSwitchModeTask != null) {
            C7418c.m39119a().mo18733a((AbstractCallableC7422g) this.mSwitchModeTask, true);
        }
        this.modeCallback = null;
    }

    public void setSwitchModeCallback(SwitchModeCallback switchModeCallback) {
        this.modeCallback = switchModeCallback;
    }

    public void setSwitchModeDelayTime(long j10) {
        this.mSwitchModeDelayTime = j10;
    }

    public void switchScaleViewMode(int i10) {
        this.mode = i10;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("switchScaleViewMode", "newMode:" + i10);
        }
        if (this.mSwitchModeDelayTime <= 0) {
            switchMode(i10);
            return;
        }
        cancelTask();
        if (i10 == 2) {
            switchMode(2);
        } else {
            submitTask();
        }
    }

    public BNScaleLevelViewPlugin(SwitchModeCallback switchModeCallback, long j10) {
        this.mode = 2;
        this.modeCallback = switchModeCallback;
        this.mSwitchModeDelayTime = j10;
    }
}
