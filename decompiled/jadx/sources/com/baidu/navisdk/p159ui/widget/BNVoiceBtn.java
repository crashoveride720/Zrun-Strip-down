package com.baidu.navisdk.p159ui.widget;

import android.content.Context;
import android.graphics.drawable.AnimationDrawable;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.module.asr.C4978h;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.worker.loop.HandlerC7426a;
import com.hjq.permissions.Permission;

/* JADX INFO: loaded from: classes3.dex */
public class BNVoiceBtn extends RelativeLayout {
    private static final int MSG_START_ANIM = 1;
    private static final int MSG_STOP_ANIM = 2;
    private static final String TAG = "BNVoiceBtn";
    private boolean isCurrentOnStatus;
    private boolean isOffAnimDoing;
    private boolean isOnAnimDoing;
    private boolean mAnimated;
    private AnimationDrawable mAwakeDrawable;
    private XDVoiceBtnCallback mBtnCallback;
    private AnimationDrawable mForbidAwakeDrawable;
    private Handler mHandler;
    private ImageView mImageView;

    public interface XDVoiceBtnCallback {
        boolean isAllowedBtnShow();

        boolean isSwitchOn();
    }

    public BNVoiceBtn(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.isOnAnimDoing = false;
        this.isOffAnimDoing = false;
        this.isCurrentOnStatus = true;
        this.mHandler = new HandlerC7426a() { // from class: com.baidu.navisdk.ui.widget.BNVoiceBtn.1
            @Override // com.baidu.navisdk.util.worker.loop.HandlerC7426a
            public void onMessage(Message message) {
                EnumC7268i enumC7268i = EnumC7268i.ASR;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e(BNVoiceBtn.TAG, "onMessage :" + message.what);
                }
                int i11 = message.what;
                if (i11 != 1) {
                    if (i11 != 2) {
                        return;
                    }
                    BNVoiceBtn.this.stopAni();
                } else {
                    BNVoiceBtn.this.startWakeUpAniInner();
                    BNVoiceBtn.this.mHandler.removeMessages(2);
                    BNVoiceBtn.this.mHandler.sendEmptyMessageDelayed(2, 9000L);
                }
            }
        };
        initView();
    }

    private void initView() {
        JarUtils.inflate(C4665a.m20958c().m20959a(), C4662R.layout.bnav_xd_voice_btn, this);
        this.mImageView = (ImageView) findViewById(C4662R.id.bnav_xd_imageview);
    }

    private boolean isHasRecordAudioPermission() {
        try {
            return getContext().checkSelfPermission(Permission.RECORD_AUDIO) == 0;
        } catch (Exception e10) {
            EnumC7268i enumC7268i = EnumC7268i.ASR;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(TAG, "isHasRecordAudioPermission() error, e =" + e10.toString());
            }
            return false;
        }
    }

    private boolean isSwitchOn() {
        XDVoiceBtnCallback xDVoiceBtnCallback = this.mBtnCallback;
        if (xDVoiceBtnCallback == null) {
            return false;
        }
        return xDVoiceBtnCallback.isSwitchOn();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startWakeUpAniInner() {
        try {
            if (isSwitchOn()) {
                if (this.mAwakeDrawable == null) {
                    this.mAwakeDrawable = (AnimationDrawable) getContext().getResources().getDrawable(C4662R.drawable.nsdk_xd_voice_entry_awake_animation);
                }
                this.mImageView.setImageDrawable(this.mAwakeDrawable);
                if (!C4820j.m21708c()) {
                    this.mAwakeDrawable.start();
                }
                this.isOnAnimDoing = true;
                this.isOffAnimDoing = false;
                this.isCurrentOnStatus = true;
                return;
            }
            if (this.mForbidAwakeDrawable == null) {
                this.mForbidAwakeDrawable = (AnimationDrawable) getContext().getResources().getDrawable(C4662R.drawable.nsdk_xd_voice_entry_forbid_awake_animation);
            }
            this.mImageView.setImageDrawable(this.mForbidAwakeDrawable);
            if (!C4820j.m21708c()) {
                this.mForbidAwakeDrawable.start();
            }
            this.isOnAnimDoing = false;
            this.isOffAnimDoing = true;
            this.isCurrentOnStatus = false;
        } catch (Exception e10) {
            EnumC7268i enumC7268i = EnumC7268i.ASR;
            if (enumC7268i.m38117c()) {
                enumC7268i.m38116c(TAG, "startWakeUpAniInner(), e = " + e10);
            }
        }
    }

    private void startWakeupAni() {
        if (this.mAnimated) {
            return;
        }
        this.mAnimated = true;
        this.mHandler.removeMessages(1);
        this.mHandler.sendEmptyMessageDelayed(1, 200L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateDrawableStatus() {
        int i10;
        if (isSwitchOn()) {
            i10 = C4662R.drawable.nsdk_voice_awake_icon_00016;
            this.isCurrentOnStatus = true;
        } else {
            i10 = C4662R.drawable.nsdk_voice_forbid_awake_icon_00026;
            this.isCurrentOnStatus = false;
        }
        this.mImageView.setImageDrawable(getContext().getResources().getDrawable(i10));
    }

    public boolean isAllowedBtnShow() {
        XDVoiceBtnCallback xDVoiceBtnCallback = this.mBtnCallback;
        if (xDVoiceBtnCallback == null) {
            return false;
        }
        return xDVoiceBtnCallback.isAllowedBtnShow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        boolean z10;
        super.onDetachedFromWindow();
        boolean z11 = true;
        if (this.mHandler.hasMessages(1)) {
            this.mHandler.removeMessages(1);
            z10 = true;
        } else {
            z10 = false;
        }
        if (this.mHandler.hasMessages(2)) {
            this.mHandler.removeMessages(2);
        } else {
            z11 = z10;
        }
        if (z11) {
            stopAni();
        }
    }

    public void setBtnCallback(XDVoiceBtnCallback xDVoiceBtnCallback) {
        this.mBtnCallback = xDVoiceBtnCallback;
    }

    public void startAni() {
        if (isAllowedBtnShow()) {
            startWakeupAni();
        } else {
            stopAni();
            setVisibility(8);
        }
    }

    public void stopAni() {
        if (this.mAwakeDrawable != null) {
            if (!C4820j.m21708c()) {
                this.mAwakeDrawable.stop();
            }
            this.mAwakeDrawable = null;
            this.isOnAnimDoing = false;
        }
        if (this.mForbidAwakeDrawable != null) {
            if (!C4820j.m21708c()) {
                this.mForbidAwakeDrawable.stop();
            }
            this.mForbidAwakeDrawable = null;
            this.isOffAnimDoing = false;
        }
        updateDrawableStatus();
    }

    public void updateStatus() {
        if (getVisibility() == 0 && isAllowedBtnShow()) {
            boolean zIsSwitchOn = isSwitchOn();
            if (!this.mAnimated || this.isOnAnimDoing || this.isOffAnimDoing) {
                this.mHandler.removeMessages(1);
                this.mHandler.sendEmptyMessage(1);
            } else if (this.isCurrentOnStatus != zIsSwitchOn) {
                C4978h.m22788b(TAG, new Runnable() { // from class: com.baidu.navisdk.ui.widget.BNVoiceBtn.2
                    @Override // java.lang.Runnable
                    public void run() {
                        BNVoiceBtn.this.updateDrawableStatus();
                    }
                });
            }
        }
    }

    public BNVoiceBtn(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public BNVoiceBtn(Context context) {
        this(context, null);
    }
}
