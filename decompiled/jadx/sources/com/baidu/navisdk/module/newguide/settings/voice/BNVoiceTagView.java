package com.baidu.navisdk.module.newguide.settings.voice;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.util.jar.JarUtils;

/* JADX INFO: loaded from: classes2.dex */
public class BNVoiceTagView extends ConstraintLayout {

    /* JADX INFO: renamed from: a */
    private ImageView f25099a;

    public BNVoiceTagView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        m24302a(attributeSet);
    }

    /* JADX INFO: renamed from: a */
    private void m24302a(AttributeSet attributeSet) {
        JarUtils.inflate(getContext(), C4662R.layout.nsdk_layout_rg_setting_navi_voice_adapter_tag, this);
        this.f25099a = (ImageView) findViewById(C4662R.id.imageview);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0056  */
    public void setImage(String str) {
        Drawable drawable;
        if (this.f25099a != null) {
            if (TextUtils.isEmpty(str)) {
                drawable = null;
            } else if ("官方".equals(str)) {
                drawable = getResources().getDrawable(C4662R.drawable.nsdk_voice_item_vip_tag_gf);
            } else if ("入驻".equals(str)) {
                drawable = getResources().getDrawable(C4662R.drawable.nsdk_voice_item_vip_tag_rz);
            } else if ("推广".equals(str)) {
                drawable = getResources().getDrawable(C4662R.drawable.nsdk_voice_item_vip_tag_tg);
            } else if ("数字人".equals(str)) {
                drawable = getResources().getDrawable(C4662R.drawable.nsdk_voice_item_vip_tag_szr);
            } else {
                drawable = null;
            }
            this.f25099a.setImageDrawable(drawable);
        }
    }

    public BNVoiceTagView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BNVoiceTagView(Context context) {
        this(context, null);
    }
}
