package com.luck.picture.lib;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import bj.C1608b;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.widget.PreviewViewPager;
import com.yalantis.ucrop.C12158b;
import com.yalantis.ucrop.R$string;
import com.yalantis.ucrop.model.CutInfo;
import dj.C13117c;
import dj.C13122h;
import dj.C13125k;
import dj.C13127m;
import dj.C13128n;
import dj.C13129o;
import dj.C13130p;
import fi.AbstractActivityC13690c;
import fi.C13719w;
import gi.C14001k;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import p520oi.C16867a;
import p707wi.C19718a;
import p734xi.C20200d;
import p760yi.C20687a;
import vi.InterfaceC19523h;

/* JADX INFO: loaded from: classes2.dex */
public class PicturePreviewActivity extends AbstractActivityC13690c implements View.OnClickListener, C14001k.a {

    /* JADX INFO: renamed from: A */
    public Animation f65945A;

    /* JADX INFO: renamed from: B */
    public TextView f65946B;

    /* JADX INFO: renamed from: C */
    public View f65947C;

    /* JADX INFO: renamed from: D */
    public boolean f65948D;

    /* JADX INFO: renamed from: E */
    public int f65949E;

    /* JADX INFO: renamed from: F */
    public int f65950F;

    /* JADX INFO: renamed from: G */
    public Handler f65951G;

    /* JADX INFO: renamed from: H */
    public RelativeLayout f65952H;

    /* JADX INFO: renamed from: I */
    public CheckBox f65953I;

    /* JADX INFO: renamed from: J */
    public boolean f65954J;

    /* JADX INFO: renamed from: K */
    public String f65955K;

    /* JADX INFO: renamed from: L */
    public boolean f65956L;

    /* JADX INFO: renamed from: M */
    public boolean f65957M;

    /* JADX INFO: renamed from: m */
    public ViewGroup f65959m;

    /* JADX INFO: renamed from: n */
    public ImageView f65960n;

    /* JADX INFO: renamed from: o */
    public TextView f65961o;

    /* JADX INFO: renamed from: p */
    public TextView f65962p;

    /* JADX INFO: renamed from: q */
    public TextView f65963q;

    /* JADX INFO: renamed from: r */
    public TextView f65964r;

    /* JADX INFO: renamed from: s */
    public ImageView f65965s;

    /* JADX INFO: renamed from: t */
    public PreviewViewPager f65966t;

    /* JADX INFO: renamed from: u */
    public View f65967u;

    /* JADX INFO: renamed from: v */
    public int f65968v;

    /* JADX INFO: renamed from: w */
    public boolean f65969w;

    /* JADX INFO: renamed from: x */
    public int f65970x;

    /* JADX INFO: renamed from: z */
    public C14001k f65972z;

    /* JADX INFO: renamed from: y */
    public List<LocalMedia> f65971y = new ArrayList();

    /* JADX INFO: renamed from: N */
    public int f65958N = 0;

    /* JADX INFO: renamed from: com.luck.picture.lib.PicturePreviewActivity$a */
    public class C11583a implements ViewPager.InterfaceC1254j {
        public C11583a() {
        }

        @Override // androidx.viewpager.widget.ViewPager.InterfaceC1254j
        public void onPageScrollStateChanged(int i10) {
        }

        @Override // androidx.viewpager.widget.ViewPager.InterfaceC1254j
        public void onPageScrolled(int i10, float f10, int i11) {
            PicturePreviewActivity picturePreviewActivity = PicturePreviewActivity.this;
            picturePreviewActivity.m63367o0(picturePreviewActivity.f76505a.previewEggs, i10, i11);
        }

        @Override // androidx.viewpager.widget.ViewPager.InterfaceC1254j
        public void onPageSelected(int i10) {
            PicturePreviewActivity picturePreviewActivity = PicturePreviewActivity.this;
            picturePreviewActivity.f65968v = i10;
            picturePreviewActivity.m63348F0();
            PicturePreviewActivity picturePreviewActivity2 = PicturePreviewActivity.this;
            LocalMedia localMediaM73906h = picturePreviewActivity2.f65972z.m73906h(picturePreviewActivity2.f65968v);
            if (localMediaM73906h == null) {
                return;
            }
            PicturePreviewActivity.this.f65949E = localMediaM73906h.getPosition();
            PicturePreviewActivity picturePreviewActivity3 = PicturePreviewActivity.this;
            PictureSelectionConfig pictureSelectionConfig = picturePreviewActivity3.f76505a;
            if (!pictureSelectionConfig.previewEggs) {
                if (pictureSelectionConfig.checkNumMode) {
                    picturePreviewActivity3.f65946B.setText(C13129o.m70581e(Integer.valueOf(localMediaM73906h.getNum())));
                    PicturePreviewActivity.this.m63374v0(localMediaM73906h);
                }
                PicturePreviewActivity picturePreviewActivity4 = PicturePreviewActivity.this;
                picturePreviewActivity4.m63377y0(picturePreviewActivity4.f65968v);
            }
            if (PicturePreviewActivity.this.f76505a.isOriginalControl) {
                PicturePreviewActivity.this.f65953I.setVisibility(C16867a.m84266j(localMediaM73906h.getMimeType()) ? 8 : 0);
                PicturePreviewActivity picturePreviewActivity5 = PicturePreviewActivity.this;
                picturePreviewActivity5.f65953I.setChecked(picturePreviewActivity5.f76505a.isCheckOriginalImage);
            }
            PicturePreviewActivity.this.mo63378z0(localMediaM73906h);
            PicturePreviewActivity picturePreviewActivity6 = PicturePreviewActivity.this;
            if (picturePreviewActivity6.f76505a.isPageStrategy && !picturePreviewActivity6.f65969w && picturePreviewActivity6.f76514j) {
                if (picturePreviewActivity6.f65968v != picturePreviewActivity6.f65972z.m73907i() - 11) {
                    PicturePreviewActivity picturePreviewActivity7 = PicturePreviewActivity.this;
                    if (picturePreviewActivity7.f65968v != picturePreviewActivity7.f65972z.m73907i() - 1) {
                        return;
                    }
                }
                PicturePreviewActivity.this.m63373u0();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F0 */
    public void m63348F0() {
        if (!this.f76505a.isPageStrategy || this.f65969w) {
            this.f65963q.setText(getString(R$string.picture_preview_image_num, Integer.valueOf(this.f65968v + 1), Integer.valueOf(this.f65972z.m73907i())));
        } else {
            this.f65963q.setText(getString(R$string.picture_preview_image_num, Integer.valueOf(this.f65968v + 1), Integer.valueOf(this.f65970x)));
        }
    }

    /* JADX INFO: renamed from: A0 */
    public void mo63356A0(boolean z10) {
        this.f65948D = z10;
        List<LocalMedia> list = this.f65971y;
        if (list == null || list.size() == 0) {
            this.f65964r.setEnabled(false);
            this.f65964r.setSelected(false);
            C1608b c1608b = PictureSelectionConfig.uiStyle;
            if (this.f76507c) {
                mo63365m0(0);
                return;
            } else {
                this.f65962p.setVisibility(4);
                this.f65964r.setText(getString(R$string.picture_please_select));
                return;
            }
        }
        this.f65964r.setEnabled(true);
        this.f65964r.setSelected(true);
        C1608b c1608b2 = PictureSelectionConfig.uiStyle;
        if (this.f76507c) {
            mo63365m0(this.f65971y.size());
            return;
        }
        if (this.f65948D) {
            this.f65962p.startAnimation(this.f65945A);
        }
        this.f65962p.setVisibility(0);
        this.f65962p.setText(String.valueOf(this.f65971y.size()));
        this.f65964r.setText(getString(R$string.picture_completed));
    }

    /* JADX INFO: renamed from: B0 */
    public void mo63357B0(boolean z10, LocalMedia localMedia) {
    }

    /* JADX INFO: renamed from: C0 */
    public void mo63358C0(LocalMedia localMedia) {
    }

    /* JADX INFO: renamed from: D0 */
    public final void m63359D0(String str, LocalMedia localMedia) {
        if (!this.f76505a.enableCrop || !C16867a.m84265i(str)) {
            m63284t0();
            return;
        }
        this.f65956L = false;
        PictureSelectionConfig pictureSelectionConfig = this.f76505a;
        if (pictureSelectionConfig.selectionMode == 1) {
            pictureSelectionConfig.originalPath = localMedia.getPath();
            C19718a.m94225b(this, this.f76505a.originalPath, localMedia.getMimeType());
            return;
        }
        ArrayList arrayList = new ArrayList();
        int size = this.f65971y.size();
        for (int i10 = 0; i10 < size; i10++) {
            LocalMedia localMedia2 = this.f65971y.get(i10);
            if (localMedia2 != null && !TextUtils.isEmpty(localMedia2.getPath())) {
                CutInfo cutInfo = new CutInfo();
                cutInfo.setId(localMedia2.getId());
                cutInfo.setPath(localMedia2.getPath());
                cutInfo.setImageWidth(localMedia2.getWidth());
                cutInfo.setImageHeight(localMedia2.getHeight());
                cutInfo.setMimeType(localMedia2.getMimeType());
                cutInfo.setAndroidQToPath(localMedia2.getAndroidQToPath());
                cutInfo.setId(localMedia2.getId());
                cutInfo.setDuration(localMedia2.getDuration());
                cutInfo.setRealPath(localMedia2.getRealPath());
                arrayList.add(cutInfo);
            }
        }
        C19718a.m94226c(this, arrayList);
    }

    /* JADX INFO: renamed from: E0 */
    public final void m63360E0() {
        this.f65958N = 0;
        this.f65968v = 0;
        m63348F0();
    }

    @Override // fi.AbstractActivityC13690c
    /* JADX INFO: renamed from: I */
    public int mo63307I() {
        return R$layout.picture_preview;
    }

    /* JADX INFO: renamed from: J0 */
    public final void m63361J0() {
        int size = this.f65971y.size();
        int i10 = 0;
        while (i10 < size) {
            LocalMedia localMedia = this.f65971y.get(i10);
            i10++;
            localMedia.setNum(i10);
        }
    }

    /* JADX INFO: renamed from: N0 */
    public final void m63362N0() {
        Intent intent = new Intent();
        if (this.f65957M) {
            intent.putExtra("isCompleteOrSelected", this.f65956L);
            intent.putParcelableArrayListExtra("selectList", (ArrayList) this.f65971y);
        }
        PictureSelectionConfig pictureSelectionConfig = this.f76505a;
        if (pictureSelectionConfig.isOriginalControl) {
            intent.putExtra("isOriginal", pictureSelectionConfig.isCheckOriginalImage);
        }
        setResult(0, intent);
    }

    @Override // fi.AbstractActivityC13690c
    /* JADX INFO: renamed from: O */
    public void mo63308O() {
        C1608b c1608b = PictureSelectionConfig.uiStyle;
        this.f65946B.setBackground(C13117c.m70493d(m73037G(), R$attr.picture_checked_style, R$drawable.picture_checkbox_selector));
        ColorStateList colorStateListM70492c = C13117c.m70492c(m73037G(), R$attr.picture_ac_preview_complete_textColor);
        if (colorStateListM70492c != null) {
            this.f65964r.setTextColor(colorStateListM70492c);
        }
        this.f65960n.setImageDrawable(C13117c.m70493d(m73037G(), R$attr.picture_preview_leftBack_icon, R$drawable.picture_icon_back));
        int iM70491b = C13117c.m70491b(m73037G(), R$attr.picture_ac_preview_title_textColor);
        if (iM70491b != 0) {
            this.f65963q.setTextColor(iM70491b);
        }
        this.f65962p.setBackground(C13117c.m70493d(m73037G(), R$attr.picture_num_style, R$drawable.picture_num_oval));
        int iM70491b2 = C13117c.m70491b(m73037G(), R$attr.picture_ac_preview_bottom_bg);
        if (iM70491b2 != 0) {
            this.f65952H.setBackgroundColor(iM70491b2);
        }
        int iM70495f = C13117c.m70495f(m73037G(), R$attr.picture_titleBar_height);
        if (iM70495f > 0) {
            this.f65959m.getLayoutParams().height = iM70495f;
        }
        if (this.f76505a.isOriginalControl) {
            this.f65953I.setButtonDrawable(C13117c.m70493d(m73037G(), R$attr.picture_original_check_style, R$drawable.picture_original_wechat_checkbox));
            int iM70491b3 = C13117c.m70491b(m73037G(), R$attr.picture_original_text_color);
            if (iM70491b3 != 0) {
                this.f65953I.setTextColor(iM70491b3);
            }
        }
        this.f65959m.setBackgroundColor(this.f76508d);
        mo63356A0(false);
    }

    @Override // fi.AbstractActivityC13690c
    /* JADX INFO: renamed from: P */
    public void mo63309P() {
        super.mo63309P();
        this.f65951G = new Handler();
        this.f65959m = (ViewGroup) findViewById(R$id.titleBar);
        this.f65950F = C13125k.m70564c(this);
        this.f65945A = AnimationUtils.loadAnimation(this, R$anim.picture_anim_modal_in);
        this.f65960n = (ImageView) findViewById(R$id.pictureLeftBack);
        this.f65961o = (TextView) findViewById(R$id.picture_right);
        this.f65965s = (ImageView) findViewById(R$id.ivArrow);
        this.f65966t = (PreviewViewPager) findViewById(R$id.preview_pager);
        this.f65967u = findViewById(R$id.picture_id_preview);
        this.f65947C = findViewById(R$id.btnCheck);
        this.f65946B = (TextView) findViewById(R$id.check);
        this.f65960n.setOnClickListener(this);
        this.f65964r = (TextView) findViewById(R$id.picture_tv_ok);
        this.f65953I = (CheckBox) findViewById(R$id.cb_original);
        this.f65962p = (TextView) findViewById(R$id.tv_media_num);
        this.f65952H = (RelativeLayout) findViewById(R$id.select_bar_layout);
        this.f65964r.setOnClickListener(this);
        this.f65962p.setOnClickListener(this);
        this.f65963q = (TextView) findViewById(R$id.picture_title);
        this.f65967u.setVisibility(8);
        this.f65965s.setVisibility(8);
        this.f65961o.setVisibility(8);
        this.f65946B.setVisibility(0);
        this.f65947C.setVisibility(0);
        this.f65968v = getIntent().getIntExtra("position", 0);
        if (this.f76507c) {
            mo63365m0(0);
        }
        this.f65962p.setSelected(this.f76505a.checkNumMode);
        this.f65947C.setOnClickListener(this);
        if (getIntent().getParcelableArrayListExtra("selectList") != null) {
            this.f65971y = getIntent().getParcelableArrayListExtra("selectList");
        }
        this.f65969w = getIntent().getBooleanExtra("bottom_preview", false);
        this.f65954J = getIntent().getBooleanExtra("isShowCamera", this.f76505a.isCamera);
        this.f65955K = getIntent().getStringExtra("currentDirectory");
        if (this.f65969w) {
            m63366n0(getIntent().getParcelableArrayListExtra("previewSelectList"));
        } else {
            ArrayList arrayList = new ArrayList(C20687a.m97279b().m97281c());
            boolean z10 = arrayList.size() == 0;
            this.f65970x = getIntent().getIntExtra("count", 0);
            if (this.f76505a.isPageStrategy) {
                if (z10) {
                    m63360E0();
                } else {
                    this.f65958N = getIntent().getIntExtra("page", 0);
                }
                m63366n0(arrayList);
                m63372t0();
                m63348F0();
            } else {
                m63366n0(arrayList);
                if (z10) {
                    this.f76505a.isPageStrategy = true;
                    m63360E0();
                    m63372t0();
                }
            }
        }
        this.f65966t.addOnPageChangeListener(new C11583a());
        if (this.f76505a.isOriginalControl) {
            boolean booleanExtra = getIntent().getBooleanExtra("isOriginal", this.f76505a.isCheckOriginalImage);
            this.f65953I.setVisibility(0);
            this.f76505a.isCheckOriginalImage = booleanExtra;
            this.f65953I.setChecked(booleanExtra);
            this.f65953I.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: fi.s
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                    this.f76559a.m63369q0(compoundButton, z11);
                }
            });
        }
    }

    @Override // gi.C14001k.a
    /* JADX INFO: renamed from: e */
    public void mo63363e() {
        m63284t0();
    }

    /* JADX INFO: renamed from: l0 */
    public final void m63364l0(String str, LocalMedia localMedia) {
        if (!this.f76505a.enableCrop) {
            m63284t0();
            return;
        }
        this.f65956L = false;
        boolean zM84265i = C16867a.m84265i(str);
        PictureSelectionConfig pictureSelectionConfig = this.f76505a;
        if (pictureSelectionConfig.selectionMode == 1 && zM84265i) {
            pictureSelectionConfig.originalPath = localMedia.getPath();
            C19718a.m94225b(this, this.f76505a.originalPath, localMedia.getMimeType());
            return;
        }
        ArrayList arrayList = new ArrayList();
        int size = this.f65971y.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            LocalMedia localMedia2 = this.f65971y.get(i11);
            if (localMedia2 != null && !TextUtils.isEmpty(localMedia2.getPath())) {
                if (C16867a.m84265i(localMedia2.getMimeType())) {
                    i10++;
                }
                CutInfo cutInfo = new CutInfo();
                cutInfo.setId(localMedia2.getId());
                cutInfo.setPath(localMedia2.getPath());
                cutInfo.setImageWidth(localMedia2.getWidth());
                cutInfo.setImageHeight(localMedia2.getHeight());
                cutInfo.setMimeType(localMedia2.getMimeType());
                cutInfo.setAndroidQToPath(localMedia2.getAndroidQToPath());
                cutInfo.setId(localMedia2.getId());
                cutInfo.setDuration(localMedia2.getDuration());
                cutInfo.setRealPath(localMedia2.getRealPath());
                arrayList.add(cutInfo);
            }
        }
        if (i10 > 0) {
            C19718a.m94226c(this, arrayList);
        } else {
            this.f65956L = true;
            m63284t0();
        }
    }

    /* JADX INFO: renamed from: m0 */
    public void mo63365m0(int i10) {
        if (this.f76505a.selectionMode == 1) {
            if (i10 <= 0) {
                C1608b c1608b = PictureSelectionConfig.uiStyle;
                return;
            } else {
                C1608b c1608b2 = PictureSelectionConfig.uiStyle;
                return;
            }
        }
        if (i10 <= 0) {
            C1608b c1608b3 = PictureSelectionConfig.uiStyle;
        } else {
            C1608b c1608b4 = PictureSelectionConfig.uiStyle;
        }
    }

    /* JADX INFO: renamed from: n0 */
    public final void m63366n0(List<LocalMedia> list) {
        C14001k c14001k = new C14001k(this.f76505a, this);
        this.f65972z = c14001k;
        c14001k.m73902d(list);
        this.f65966t.setAdapter(this.f65972z);
        this.f65966t.setCurrentItem(this.f65968v);
        m63348F0();
        m63377y0(this.f65968v);
        LocalMedia localMediaM73906h = this.f65972z.m73906h(this.f65968v);
        if (localMediaM73906h != null) {
            this.f65949E = localMediaM73906h.getPosition();
            if (this.f76505a.checkNumMode) {
                this.f65962p.setSelected(true);
                this.f65946B.setText(C13129o.m70581e(Integer.valueOf(localMediaM73906h.getNum())));
                m63374v0(localMediaM73906h);
            }
        }
    }

    /* JADX INFO: renamed from: o0 */
    public final void m63367o0(boolean z10, int i10, int i11) {
        if (!z10 || this.f65972z.m73907i() <= 0) {
            return;
        }
        int i12 = this.f65950F / 2;
        C14001k c14001k = this.f65972z;
        if (i11 < i12) {
            LocalMedia localMediaM73906h = c14001k.m73906h(i10);
            if (localMediaM73906h != null) {
                this.f65946B.setSelected(m63368p0(localMediaM73906h));
                PictureSelectionConfig pictureSelectionConfig = this.f76505a;
                if (pictureSelectionConfig.isWeChatStyle) {
                    mo63358C0(localMediaM73906h);
                    return;
                } else {
                    if (pictureSelectionConfig.checkNumMode) {
                        this.f65946B.setText(C13129o.m70581e(Integer.valueOf(localMediaM73906h.getNum())));
                        m63374v0(localMediaM73906h);
                        m63377y0(i10);
                        return;
                    }
                    return;
                }
            }
            return;
        }
        int i13 = i10 + 1;
        LocalMedia localMediaM73906h2 = c14001k.m73906h(i13);
        if (localMediaM73906h2 != null) {
            this.f65946B.setSelected(m63368p0(localMediaM73906h2));
            PictureSelectionConfig pictureSelectionConfig2 = this.f76505a;
            if (pictureSelectionConfig2.isWeChatStyle) {
                mo63358C0(localMediaM73906h2);
            } else if (pictureSelectionConfig2.checkNumMode) {
                this.f65946B.setText(C13129o.m70581e(Integer.valueOf(localMediaM73906h2.getNum())));
                m63374v0(localMediaM73906h2);
                m63377y0(i13);
            }
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, p269d.ActivityC12919j, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        Throwable th2;
        super.onActivityResult(i10, i11, intent);
        if (i11 != -1) {
            if (i11 != 96 || (th2 = (Throwable) intent.getSerializableExtra("com.yalantis.ucrop.Error")) == null) {
                return;
            }
            C13128n.m70576b(m73037G(), th2.getMessage());
            return;
        }
        if (i10 == 69) {
            if (intent != null) {
                intent.putParcelableArrayListExtra("selectList", (ArrayList) this.f65971y);
                setResult(-1, intent);
            }
            finish();
            return;
        }
        if (i10 != 609) {
            return;
        }
        intent.putParcelableArrayListExtra(C12158b.a.EXTRA_OUTPUT_URI_LIST, (ArrayList) C12158b.m66680c(intent));
        intent.putParcelableArrayListExtra("selectList", (ArrayList) this.f65971y);
        setResult(-1, intent);
        finish();
    }

    @Override // p269d.ActivityC12919j, android.app.Activity
    /* JADX INFO: renamed from: onBackPressed */
    public void m63284t0() {
        m63362N0();
        finish();
        overridePendingTransition(0, PictureSelectionConfig.windowAnimationStyle.activityPreviewExitAnimation);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        int id2 = view.getId();
        if (id2 == R$id.pictureLeftBack) {
            m63284t0();
            return;
        }
        if (id2 == R$id.picture_tv_ok || id2 == R$id.tv_media_num) {
            m63376x0();
        } else if (id2 == R$id.btnCheck) {
            m63375w0();
        }
    }

    @Override // fi.AbstractActivityC13690c, androidx.fragment.app.FragmentActivity, p269d.ActivityC12919j, p382i1.ActivityC14444j, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            List<LocalMedia> listM73096e = C13719w.m73096e(bundle);
            if (listM73096e == null) {
                listM73096e = this.f65971y;
            }
            this.f65971y = listM73096e;
            this.f65956L = bundle.getBoolean("isCompleteOrSelected", false);
            this.f65957M = bundle.getBoolean("isChangeSelectedData", false);
            m63377y0(this.f65968v);
            mo63356A0(false);
        }
    }

    @Override // fi.AbstractActivityC13690c, androidx.appcompat.app.ActivityC0509d, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (!this.f76516l) {
            C20687a.m97279b().m97280a();
        }
        Handler handler = this.f65951G;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f65951G = null;
        }
        Animation animation = this.f65945A;
        if (animation != null) {
            animation.cancel();
            this.f65945A = null;
        }
        C14001k c14001k = this.f65972z;
        if (c14001k != null) {
            c14001k.m73903e();
        }
    }

    @Override // fi.AbstractActivityC13690c, p269d.ActivityC12919j, p382i1.ActivityC14444j, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("isCompleteOrSelected", this.f65956L);
        bundle.putBoolean("isChangeSelectedData", this.f65957M);
        C13719w.m73098h(bundle, this.f65971y);
    }

    /* JADX INFO: renamed from: p0 */
    public boolean m63368p0(LocalMedia localMedia) {
        int size = this.f65971y.size();
        for (int i10 = 0; i10 < size; i10++) {
            LocalMedia localMedia2 = this.f65971y.get(i10);
            if (localMedia2.getPath().equals(localMedia.getPath()) || localMedia2.getId() == localMedia.getId()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: q0 */
    public final /* synthetic */ void m63369q0(CompoundButton compoundButton, boolean z10) {
        this.f76505a.isCheckOriginalImage = z10;
    }

    /* JADX INFO: renamed from: r0 */
    public final /* synthetic */ void m63370r0(List list, int i10, boolean z10) {
        C14001k c14001k;
        if (isFinishing()) {
            return;
        }
        this.f76514j = z10;
        if (z10) {
            if (list.size() <= 0 || (c14001k = this.f65972z) == null) {
                m63373u0();
            } else {
                c14001k.m73905g().addAll(list);
                this.f65972z.notifyDataSetChanged();
            }
        }
    }

    /* JADX INFO: renamed from: s0 */
    public final /* synthetic */ void m63371s0(List list, int i10, boolean z10) {
        C14001k c14001k;
        if (isFinishing()) {
            return;
        }
        this.f76514j = z10;
        if (z10) {
            if (list.size() <= 0 || (c14001k = this.f65972z) == null) {
                m63373u0();
            } else {
                c14001k.m73905g().addAll(list);
                this.f65972z.notifyDataSetChanged();
            }
        }
    }

    /* JADX INFO: renamed from: t0 */
    public final void m63372t0() {
        long longExtra = getIntent().getLongExtra("bucket_id", -1L);
        this.f65958N++;
        C20200d.m95506u(m73037G()).m95510G(longExtra, this.f65958N, this.f76505a.pageSize, new InterfaceC19523h() { // from class: fi.t
            @Override // vi.InterfaceC19523h
            /* JADX INFO: renamed from: a */
            public final void mo73027a(List list, int i10, boolean z10) {
                this.f76560a.m63370r0(list, i10, z10);
            }
        });
    }

    /* JADX INFO: renamed from: u0 */
    public final void m63373u0() {
        long longExtra = getIntent().getLongExtra("bucket_id", -1L);
        this.f65958N++;
        C20200d.m95506u(m73037G()).m95510G(longExtra, this.f65958N, this.f76505a.pageSize, new InterfaceC19523h() { // from class: fi.u
            @Override // vi.InterfaceC19523h
            /* JADX INFO: renamed from: a */
            public final void mo73027a(List list, int i10, boolean z10) {
                this.f76561a.m63371s0(list, i10, z10);
            }
        });
    }

    /* JADX INFO: renamed from: v0 */
    public final void m63374v0(LocalMedia localMedia) {
        if (this.f76505a.checkNumMode) {
            this.f65946B.setText("");
            int size = this.f65971y.size();
            for (int i10 = 0; i10 < size; i10++) {
                LocalMedia localMedia2 = this.f65971y.get(i10);
                if (localMedia2.getPath().equals(localMedia.getPath()) || localMedia2.getId() == localMedia.getId()) {
                    localMedia.setNum(localMedia2.getNum());
                    this.f65946B.setText(String.valueOf(localMedia.getNum()));
                }
            }
        }
    }

    /* JADX INFO: renamed from: w0 */
    public void m63375w0() throws Throwable {
        int i10;
        boolean z10;
        if (this.f65972z.m73907i() > 0) {
            LocalMedia localMediaM73906h = this.f65972z.m73906h(this.f65966t.getCurrentItem());
            String realPath = localMediaM73906h.getRealPath();
            if (!TextUtils.isEmpty(realPath) && !new File(realPath).exists()) {
                C13128n.m70576b(m73037G(), C16867a.m84277u(m73037G(), localMediaM73906h.getMimeType()));
                return;
            }
            String mimeType = this.f65971y.size() > 0 ? this.f65971y.get(0).getMimeType() : "";
            int size = this.f65971y.size();
            if (this.f76505a.isWithVideoImage) {
                int i11 = 0;
                for (int i12 = 0; i12 < size; i12++) {
                    if (C16867a.m84266j(this.f65971y.get(i12).getMimeType())) {
                        i11++;
                    }
                }
                boolean zM84266j = C16867a.m84266j(localMediaM73906h.getMimeType());
                PictureSelectionConfig pictureSelectionConfig = this.f76505a;
                if (zM84266j) {
                    if (pictureSelectionConfig.maxVideoSelectNum <= 0) {
                        m73050Z(getString(R$string.picture_rule));
                        return;
                    }
                    if (size >= pictureSelectionConfig.maxSelectNum && !this.f65946B.isSelected()) {
                        m73050Z(getString(R$string.picture_message_max_num, Integer.valueOf(this.f76505a.maxSelectNum)));
                        return;
                    }
                    if (i11 >= this.f76505a.maxVideoSelectNum && !this.f65946B.isSelected()) {
                        m73050Z(C13127m.m70569b(m73037G(), localMediaM73906h.getMimeType(), this.f76505a.maxVideoSelectNum));
                        return;
                    }
                    if (!this.f65946B.isSelected() && this.f76505a.videoMinSecond > 0 && localMediaM73906h.getDuration() < this.f76505a.videoMinSecond) {
                        m73050Z(m73037G().getString(R$string.picture_choose_min_seconds, Integer.valueOf(this.f76505a.videoMinSecond / 1000)));
                        return;
                    } else if (!this.f65946B.isSelected() && this.f76505a.videoMaxSecond > 0 && localMediaM73906h.getDuration() > this.f76505a.videoMaxSecond) {
                        m73050Z(m73037G().getString(R$string.picture_choose_max_seconds, Integer.valueOf(this.f76505a.videoMaxSecond / 1000)));
                        return;
                    }
                } else if (size >= pictureSelectionConfig.maxSelectNum && !this.f65946B.isSelected()) {
                    m73050Z(getString(R$string.picture_message_max_num, Integer.valueOf(this.f76505a.maxSelectNum)));
                    return;
                }
            } else {
                if (!TextUtils.isEmpty(mimeType) && !C16867a.m84268l(mimeType, localMediaM73906h.getMimeType())) {
                    m73050Z(getString(R$string.picture_rule));
                    return;
                }
                if (!C16867a.m84266j(mimeType) || (i10 = this.f76505a.maxVideoSelectNum) <= 0) {
                    if (size >= this.f76505a.maxSelectNum && !this.f65946B.isSelected()) {
                        m73050Z(C13127m.m70569b(m73037G(), mimeType, this.f76505a.maxSelectNum));
                        return;
                    }
                    if (C16867a.m84266j(localMediaM73906h.getMimeType())) {
                        if (!this.f65946B.isSelected() && this.f76505a.videoMinSecond > 0 && localMediaM73906h.getDuration() < this.f76505a.videoMinSecond) {
                            m73050Z(m73037G().getString(R$string.picture_choose_min_seconds, Integer.valueOf(this.f76505a.videoMinSecond / 1000)));
                            return;
                        } else if (!this.f65946B.isSelected() && this.f76505a.videoMaxSecond > 0 && localMediaM73906h.getDuration() > this.f76505a.videoMaxSecond) {
                            m73050Z(m73037G().getString(R$string.picture_choose_max_seconds, Integer.valueOf(this.f76505a.videoMaxSecond / 1000)));
                            return;
                        }
                    }
                } else {
                    if (size >= i10 && !this.f65946B.isSelected()) {
                        m73050Z(C13127m.m70569b(m73037G(), mimeType, this.f76505a.maxVideoSelectNum));
                        return;
                    }
                    if (!this.f65946B.isSelected() && this.f76505a.videoMinSecond > 0 && localMediaM73906h.getDuration() < this.f76505a.videoMinSecond) {
                        m73050Z(m73037G().getString(R$string.picture_choose_min_seconds, Integer.valueOf(this.f76505a.videoMinSecond / 1000)));
                        return;
                    } else if (!this.f65946B.isSelected() && this.f76505a.videoMaxSecond > 0 && localMediaM73906h.getDuration() > this.f76505a.videoMaxSecond) {
                        m73050Z(m73037G().getString(R$string.picture_choose_max_seconds, Integer.valueOf(this.f76505a.videoMaxSecond / 1000)));
                        return;
                    }
                }
            }
            boolean zIsSelected = this.f65946B.isSelected();
            TextView textView = this.f65946B;
            if (zIsSelected) {
                textView.setSelected(false);
                z10 = false;
            } else {
                textView.setSelected(true);
                this.f65946B.startAnimation(this.f65945A);
                z10 = true;
            }
            this.f65957M = true;
            if (z10) {
                C13130p.m70582a().m70585d();
                if (this.f76505a.selectionMode == 1) {
                    this.f65971y.clear();
                }
                if (localMediaM73906h.getWidth() == 0 || localMediaM73906h.getHeight() == 0) {
                    localMediaM73906h.setOrientation(-1);
                    if (C16867a.m84261e(localMediaM73906h.getPath())) {
                        if (C16867a.m84266j(localMediaM73906h.getMimeType())) {
                            C13122h.m70521p(m73037G(), Uri.parse(localMediaM73906h.getPath()), localMediaM73906h);
                        } else if (C16867a.m84265i(localMediaM73906h.getMimeType())) {
                            int[] iArrM70514i = C13122h.m70514i(m73037G(), Uri.parse(localMediaM73906h.getPath()));
                            localMediaM73906h.setWidth(iArrM70514i[0]);
                            localMediaM73906h.setHeight(iArrM70514i[1]);
                        }
                    } else if (C16867a.m84266j(localMediaM73906h.getMimeType())) {
                        int[] iArrM70522q = C13122h.m70522q(localMediaM73906h.getPath());
                        localMediaM73906h.setWidth(iArrM70522q[0]);
                        localMediaM73906h.setHeight(iArrM70522q[1]);
                    } else if (C16867a.m84265i(localMediaM73906h.getMimeType())) {
                        int[] iArrM70515j = C13122h.m70515j(localMediaM73906h.getPath());
                        localMediaM73906h.setWidth(iArrM70515j[0]);
                        localMediaM73906h.setHeight(iArrM70515j[1]);
                    }
                }
                Context contextM73037G = m73037G();
                PictureSelectionConfig pictureSelectionConfig2 = this.f76505a;
                C13122h.m70526u(contextM73037G, localMediaM73906h, pictureSelectionConfig2.isAndroidQChangeWH, pictureSelectionConfig2.isAndroidQChangeVideoWH, null);
                this.f65971y.add(localMediaM73906h);
                mo63357B0(true, localMediaM73906h);
                localMediaM73906h.setNum(this.f65971y.size());
                if (this.f76505a.checkNumMode) {
                    this.f65946B.setText(String.valueOf(localMediaM73906h.getNum()));
                }
            } else {
                int size2 = this.f65971y.size();
                for (int i13 = 0; i13 < size2; i13++) {
                    LocalMedia localMedia = this.f65971y.get(i13);
                    if (localMedia.getPath().equals(localMediaM73906h.getPath()) || localMedia.getId() == localMediaM73906h.getId()) {
                        this.f65971y.remove(localMedia);
                        mo63357B0(false, localMediaM73906h);
                        m63361J0();
                        m63374v0(localMedia);
                        break;
                    }
                }
            }
            mo63356A0(true);
        }
    }

    /* JADX INFO: renamed from: x0 */
    public void m63376x0() {
        int i10;
        int i11;
        int size = this.f65971y.size();
        LocalMedia localMedia = this.f65971y.size() > 0 ? this.f65971y.get(0) : null;
        String mimeType = localMedia != null ? localMedia.getMimeType() : "";
        PictureSelectionConfig pictureSelectionConfig = this.f76505a;
        if (pictureSelectionConfig.isWithVideoImage) {
            int size2 = this.f65971y.size();
            int i12 = 0;
            int i13 = 0;
            for (int i14 = 0; i14 < size2; i14++) {
                if (C16867a.m84266j(this.f65971y.get(i14).getMimeType())) {
                    i13++;
                } else {
                    i12++;
                }
            }
            PictureSelectionConfig pictureSelectionConfig2 = this.f76505a;
            if (pictureSelectionConfig2.selectionMode == 2) {
                int i15 = pictureSelectionConfig2.minSelectNum;
                if (i15 > 0 && i12 < i15) {
                    m73050Z(getString(R$string.picture_min_img_num, Integer.valueOf(i15)));
                    return;
                }
                int i16 = pictureSelectionConfig2.minVideoSelectNum;
                if (i16 > 0 && i13 < i16) {
                    m73050Z(getString(R$string.picture_min_video_num, Integer.valueOf(i16)));
                    return;
                }
            }
        } else if (pictureSelectionConfig.selectionMode == 2) {
            if (C16867a.m84265i(mimeType) && (i11 = this.f76505a.minSelectNum) > 0 && size < i11) {
                m73050Z(getString(R$string.picture_min_img_num, Integer.valueOf(i11)));
                return;
            } else if (C16867a.m84266j(mimeType) && (i10 = this.f76505a.minVideoSelectNum) > 0 && size < i10) {
                m73050Z(getString(R$string.picture_min_video_num, Integer.valueOf(i10)));
                return;
            }
        }
        this.f65956L = true;
        this.f65957M = true;
        PictureSelectionConfig pictureSelectionConfig3 = this.f76505a;
        if (pictureSelectionConfig3.isCheckOriginalImage) {
            m63284t0();
        } else if (pictureSelectionConfig3.chooseMode == C16867a.m84270n() && this.f76505a.isWithVideoImage) {
            m63364l0(mimeType, localMedia);
        } else {
            m63359D0(mimeType, localMedia);
        }
    }

    /* JADX INFO: renamed from: y0 */
    public void m63377y0(int i10) {
        if (this.f65972z.m73907i() <= 0) {
            this.f65946B.setSelected(false);
            return;
        }
        LocalMedia localMediaM73906h = this.f65972z.m73906h(i10);
        if (localMediaM73906h != null) {
            this.f65946B.setSelected(m63368p0(localMediaM73906h));
        }
    }

    /* JADX INFO: renamed from: z0 */
    public void mo63378z0(LocalMedia localMedia) {
    }
}
