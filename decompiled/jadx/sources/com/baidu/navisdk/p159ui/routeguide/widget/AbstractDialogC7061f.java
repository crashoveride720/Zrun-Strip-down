package com.baidu.navisdk.p159ui.routeguide.widget;

import android.app.Activity;
import android.media.AudioManager;
import android.view.KeyEvent;
import android.view.Window;
import com.baidu.navisdk.carlife.common.DialogC4521a;
import com.baidu.navisdk.module.vmsr.C5381c;
import com.baidu.navisdk.p159ui.routeguide.mapmode.C6851a;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.jieli.component.audio.AudioConfig;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.widget.f */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractDialogC7061f extends DialogC4521a {

    /* JADX INFO: renamed from: a */
    Activity f34409a;

    public AbstractDialogC7061f(Activity activity, int i10) {
        super(activity, i10);
        this.f34409a = activity;
        Window window = getWindow();
        if (window != null) {
            window.addFlags(8);
        }
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (this.f34409a == null) {
            return false;
        }
        C5381c.m25823f().onKeyDown(i10, keyEvent);
        AudioManager audioManager = (AudioManager) this.f34409a.getSystemService(AudioConfig.DIR_AUDIO);
        audioManager.getStreamVolume(3);
        int streamMaxVolume = audioManager.getStreamMaxVolume(3);
        if (i10 == 4) {
            super.onKeyDown(i10, keyEvent);
            return true;
        }
        if (i10 == 24) {
            if (C6851a.m35113X1().m35162G() != null) {
                C6851a.m35113X1().m35162G().mo18917b(audioManager, streamMaxVolume);
            }
            C7411b.m39083r().m39090c("3.ka");
            return true;
        }
        if (i10 != 25) {
            return false;
        }
        if (C6851a.m35113X1().m35162G() != null) {
            C6851a.m35113X1().m35162G().mo18916a(audioManager, streamMaxVolume);
        }
        C7411b.m39083r().m39090c("3.kb");
        return true;
    }
}
