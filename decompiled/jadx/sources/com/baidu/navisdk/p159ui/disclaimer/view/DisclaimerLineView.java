package com.baidu.navisdk.p159ui.disclaimer.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.util.jar.JarUtils;

/* JADX INFO: loaded from: classes3.dex */
public class DisclaimerLineView extends RelativeLayout {
    public DisclaimerLineView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        View viewInflate = JarUtils.inflate(context, C4662R.layout.nsdk_layout_disclaimer_line, this);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4662R.styleable.DisclaimerLineView);
        String string = typedArrayObtainStyledAttributes.getString(C4662R.styleable.DisclaimerLineView_nsdk_content);
        typedArrayObtainStyledAttributes.recycle();
        TextView textView = (TextView) viewInflate.findViewById(C4662R.id.content);
        if (TextUtils.isEmpty(string)) {
            return;
        }
        textView.setText(String.format("\u3000 %s", string));
    }

    public DisclaimerLineView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DisclaimerLineView(Context context) {
        this(context, null);
    }
}
