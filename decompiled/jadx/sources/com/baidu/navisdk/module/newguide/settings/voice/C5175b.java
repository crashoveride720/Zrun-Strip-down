package com.baidu.navisdk.module.newguide.settings.voice;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.navisdk.embed.C4662R;

/* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.voice.b */
/* JADX INFO: loaded from: classes2.dex */
public class C5175b extends RecyclerView.AbstractC1122d0 {

    /* JADX INFO: renamed from: a */
    public ImageView f25102a;

    /* JADX INFO: renamed from: b */
    public View f25103b;

    /* JADX INFO: renamed from: c */
    public TextView f25104c;

    /* JADX INFO: renamed from: d */
    public BNVoiceTagView f25105d;

    /* JADX INFO: renamed from: e */
    public ImageView f25106e;

    public C5175b(View view) {
        super(view);
        this.f25102a = (ImageView) view.findViewById(C4662R.id.voice_item_icon);
        this.f25103b = view.findViewById(C4662R.id.voice_item_selected);
        this.f25104c = (TextView) view.findViewById(C4662R.id.voice_item_title);
        this.f25105d = (BNVoiceTagView) view.findViewById(C4662R.id.vipTag);
        this.f25106e = (ImageView) view.findViewById(C4662R.id.status);
    }
}
