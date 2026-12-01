package com.baidu.navisdk.p159ui.widget.utils;

import android.annotation.SuppressLint;
import android.os.Message;
import android.widget.TextView;
import com.baidu.navisdk.util.worker.loop.HandlerC7426a;

/* JADX INFO: loaded from: classes3.dex */
public class ScrollTextViewUtils {
    private static final int LOOP_DISPLAY_MSG_TYPE = 1;
    private static final String TAG = "ScrollTextViewUtils";
    private final int mLoopTime;
    private final TextView mTextView;
    private int mIndex = 0;
    private CharSequence mText = null;

    @SuppressLint({"HandlerLeak"})
    private final HandlerC7426a mMainLooperHandler = new HandlerC7426a() { // from class: com.baidu.navisdk.ui.widget.utils.ScrollTextViewUtils.1
        @Override // com.baidu.navisdk.util.worker.loop.HandlerC7426a
        public void onMessage(Message message) {
            if (message.what != 1) {
                return;
            }
            ScrollTextViewUtils.access$008(ScrollTextViewUtils.this);
            if (ScrollTextViewUtils.this.mText == null || ScrollTextViewUtils.this.mIndex > ScrollTextViewUtils.this.mText.length()) {
                ScrollTextViewUtils.this.stop();
            } else {
                ScrollTextViewUtils.this.mTextView.setText(ScrollTextViewUtils.this.mText.subSequence(0, ScrollTextViewUtils.this.mIndex));
                ScrollTextViewUtils.this.mMainLooperHandler.sendEmptyMessageDelayed(1, ScrollTextViewUtils.this.mLoopTime);
            }
        }
    };

    public ScrollTextViewUtils(int i10, TextView textView) {
        this.mLoopTime = i10;
        this.mTextView = textView;
    }

    public static /* synthetic */ int access$008(ScrollTextViewUtils scrollTextViewUtils) {
        int i10 = scrollTextViewUtils.mIndex;
        scrollTextViewUtils.mIndex = i10 + 1;
        return i10;
    }

    public CharSequence getText() {
        return this.mText;
    }

    public void start(CharSequence charSequence) {
        this.mText = charSequence;
        stop();
        this.mMainLooperHandler.sendEmptyMessage(1);
    }

    public void stop() {
        this.mIndex = 0;
        this.mMainLooperHandler.removeMessages(1);
    }
}
