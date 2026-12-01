package com.baidu.navisdk.ugc.eventdetails.view;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.imageloader.ImageLoader;
import com.baidu.navisdk.util.jar.JarUtils;

/* JADX INFO: loaded from: classes2.dex */
public class VideoWidget extends FrameLayout implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    private ImageView f30215a;

    /* JADX INFO: renamed from: b */
    private ImageView f30216b;

    /* JADX INFO: renamed from: c */
    private String f30217c;

    /* JADX INFO: renamed from: d */
    private InterfaceC6498a f30218d;

    /* JADX INFO: renamed from: e */
    private int f30219e;

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.VideoWidget$a */
    public interface InterfaceC6498a {
        /* JADX INFO: renamed from: a */
        void mo31693a(String str, int i10);
    }

    public VideoWidget(Context context) {
        super(context);
        this.f30219e = 1;
        m32016a(context);
    }

    /* JADX INFO: renamed from: a */
    private void m32016a(Context context) {
        JarUtils.inflate(context, C4662R.layout.nsdk_layout_ugc_detail_video_info, this);
        this.f30215a = (ImageView) findViewById(C4662R.id.iv_ugc_detail_video_cover);
        this.f30216b = (ImageView) findViewById(C4662R.id.iv_ugc_detail_video_play_btn);
        boolean zM21710e = C4820j.m21710e();
        ImageView imageView = this.f30216b;
        if (zM21710e) {
            imageView.setOnClickListener(this);
        } else {
            imageView.setVisibility(8);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        InterfaceC6498a interfaceC6498a = this.f30218d;
        if (interfaceC6498a != null) {
            interfaceC6498a.mo31693a(this.f30217c, this.f30219e);
        }
    }

    public void setClickPlayVideoListener(InterfaceC6498a interfaceC6498a) {
        this.f30218d = interfaceC6498a;
    }

    public void setFrom(int i10) {
        this.f30219e = i10;
        if (i10 == 1) {
            int dimensionPixelSize = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_30dp);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f30216b.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new FrameLayout.LayoutParams(dimensionPixelSize, dimensionPixelSize);
            } else {
                layoutParams.height = dimensionPixelSize;
                layoutParams.width = dimensionPixelSize;
            }
            this.f30216b.setLayoutParams(layoutParams);
        }
    }

    public VideoWidget(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f30219e = 1;
        m32016a(context);
    }

    public VideoWidget(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f30219e = 1;
        m32016a(context);
    }

    /* JADX INFO: renamed from: a */
    public void m32019a(String str, String str2, int i10) {
        if (TextUtils.isEmpty(str)) {
            m32018a();
            return;
        }
        setVisibility(0);
        this.f30217c = str2;
        m32017a(str);
        this.f30216b.setEnabled(true);
    }

    /* JADX INFO: renamed from: a */
    public void m32018a() {
        this.f30216b.setEnabled(false);
        setVisibility(8);
        this.f30215a.setImageDrawable(null);
    }

    /* JADX INFO: renamed from: a */
    private void m32017a(String str) {
        ImageLoader.with(getContext()).load(str).error(C4662R.drawable.nsdk_rc_img_default_bg).into(this.f30215a);
    }
}
