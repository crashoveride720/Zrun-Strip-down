package com.yalantis.ucrop;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.AbstractC1154b0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.yalantis.ucrop.model.CutInfo;
import java.io.File;
import java.util.ArrayList;
import p398ik.C14638e;
import p398ik.C14640g;
import p398ik.C14643j;
import p402j1.C14715a;

/* JADX INFO: loaded from: classes5.dex */
public class PictureMultiCuttingActivity extends UCropActivity {

    /* JADX INFO: renamed from: N */
    public RecyclerView f69198N;

    /* JADX INFO: renamed from: O */
    public C12157a f69199O;

    /* JADX INFO: renamed from: P */
    public ArrayList<CutInfo> f69200P;

    /* JADX INFO: renamed from: Q */
    public boolean f69201Q;

    /* JADX INFO: renamed from: R */
    public int f69202R;

    /* JADX INFO: renamed from: S */
    public int f69203S;

    /* JADX INFO: renamed from: T */
    public String f69204T;

    /* JADX INFO: renamed from: U */
    public boolean f69205U;

    /* JADX INFO: renamed from: V */
    public boolean f69206V;

    /* JADX INFO: renamed from: com.yalantis.ucrop.PictureMultiCuttingActivity$a */
    public class C12148a implements C12157a.c {
        public C12148a() {
        }

        @Override // com.yalantis.ucrop.C12157a.c
        /* JADX INFO: renamed from: a */
        public void mo66625a(int i10, View view) {
            if (C14640g.m76228h(((CutInfo) PictureMultiCuttingActivity.this.f69200P.get(i10)).getMimeType()) || PictureMultiCuttingActivity.this.f69202R == i10) {
                return;
            }
            PictureMultiCuttingActivity.this.m66624y0();
            PictureMultiCuttingActivity.this.f69202R = i10;
            PictureMultiCuttingActivity pictureMultiCuttingActivity = PictureMultiCuttingActivity.this;
            pictureMultiCuttingActivity.f69203S = pictureMultiCuttingActivity.f69202R;
            PictureMultiCuttingActivity.this.m66622w0();
        }
    }

    @Override // com.yalantis.ucrop.UCropActivity
    /* JADX INFO: renamed from: c0 */
    public void mo66616c0(Uri uri, float f10, int i10, int i11, int i12, int i13) {
        try {
            int size = this.f69200P.size();
            int i14 = this.f69202R;
            if (size < i14) {
                m63284t0();
                return;
            }
            CutInfo cutInfo = this.f69200P.get(i14);
            cutInfo.setCutPath(uri.getPath());
            cutInfo.setCut(true);
            cutInfo.setResultAspectRatio(f10);
            cutInfo.setOffsetX(i10);
            cutInfo.setOffsetY(i11);
            cutInfo.setImageWidth(i12);
            cutInfo.setImageHeight(i13);
            m66624y0();
            int i15 = this.f69202R + 1;
            this.f69202R = i15;
            if (this.f69201Q && i15 < this.f69200P.size() && C14640g.m76228h(this.f69200P.get(this.f69202R).getMimeType())) {
                while (this.f69202R < this.f69200P.size() && !C14640g.m76227g(this.f69200P.get(this.f69202R).getMimeType())) {
                    this.f69202R++;
                }
            }
            int i16 = this.f69202R;
            this.f69203S = i16;
            if (i16 < this.f69200P.size()) {
                m66622w0();
            } else {
                setResult(-1, new Intent().putExtra(C12158b.a.EXTRA_OUTPUT_URI_LIST, this.f69200P));
                m63284t0();
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    @Override // com.yalantis.ucrop.UCropActivity, androidx.fragment.app.FragmentActivity, p269d.ActivityC12919j, p382i1.ActivityC14444j, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        this.f69204T = intent.getStringExtra(C12158b.a.EXTRA_RENAME_CROP_FILENAME);
        this.f69205U = intent.getBooleanExtra(C12158b.a.EXTRA_CAMERA, false);
        this.f69201Q = intent.getBooleanExtra(C12158b.a.EXTRA_WITH_VIDEO_IMAGE, false);
        this.f69200P = getIntent().getParcelableArrayListExtra(C12158b.a.EXTRA_CUT_CROP);
        this.f69206V = getIntent().getBooleanExtra(C12158b.a.EXTRA_MULTIPLE_RECYCLERANIMATION, true);
        ArrayList<CutInfo> arrayList = this.f69200P;
        if (arrayList == null || arrayList.size() == 0) {
            m63284t0();
        } else if (this.f69200P.size() > 1) {
            m66620u0();
            m66617r0();
        }
    }

    @Override // androidx.appcompat.app.ActivityC0509d, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        C12157a c12157a = this.f69199O;
        if (c12157a != null) {
            c12157a.m66677f(null);
        }
        super.onDestroy();
    }

    /* JADX INFO: renamed from: r0 */
    public final void m66617r0() {
        boolean booleanExtra = getIntent().getBooleanExtra(C12158b.a.EXTRA_SKIP_MULTIPLE_CROP, true);
        RecyclerView recyclerView = new RecyclerView(this);
        this.f69198N = recyclerView;
        recyclerView.setId(R$id.id_recycler);
        this.f69198N.setBackgroundColor(C14715a.m76421b(this, R$color.ucrop_color_widget_background));
        this.f69198N.setLayoutParams(new RelativeLayout.LayoutParams(-1, C14643j.m76238a(this, 80.0f)));
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.setOrientation(0);
        if (this.f69206V) {
            this.f69198N.setLayoutAnimation(AnimationUtils.loadLayoutAnimation(getApplicationContext(), R$anim.ucrop_layout_animation_fall_down));
        }
        this.f69198N.setLayoutManager(linearLayoutManager);
        ((AbstractC1154b0) this.f69198N.getItemAnimator()).m6164R(false);
        m66623x0();
        this.f69200P.get(this.f69202R).setCut(true);
        C12157a c12157a = new C12157a(this, this.f69200P);
        this.f69199O = c12157a;
        this.f69198N.setAdapter(c12157a);
        if (booleanExtra) {
            this.f69199O.m66677f(new C12148a());
        }
        this.f69238n.addView(this.f69198N);
        m66618s0(this.f69236l);
        ((RelativeLayout.LayoutParams) ((FrameLayout) findViewById(R$id.ucrop_frame)).getLayoutParams()).addRule(2, R$id.id_recycler);
        ((RelativeLayout.LayoutParams) this.f69198N.getLayoutParams()).addRule(2, R$id.controls_wrapper);
    }

    /* JADX INFO: renamed from: s0 */
    public final void m66618s0(boolean z10) {
        if (this.f69198N.getLayoutParams() == null) {
            return;
        }
        RecyclerView recyclerView = this.f69198N;
        if (z10) {
            ((RelativeLayout.LayoutParams) recyclerView.getLayoutParams()).addRule(12, 0);
            ((RelativeLayout.LayoutParams) this.f69198N.getLayoutParams()).addRule(2, R$id.wrapper_controls);
        } else {
            ((RelativeLayout.LayoutParams) recyclerView.getLayoutParams()).addRule(12);
            ((RelativeLayout.LayoutParams) this.f69198N.getLayoutParams()).addRule(2, 0);
        }
    }

    /* JADX INFO: renamed from: t0 */
    public final void m66619t0(int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            CutInfo cutInfo = this.f69200P.get(i11);
            if (cutInfo != null && C14640g.m76227g(cutInfo.getMimeType())) {
                this.f69202R = i11;
                return;
            }
        }
    }

    /* JADX INFO: renamed from: u0 */
    public final void m66620u0() {
        ArrayList<CutInfo> arrayList = this.f69200P;
        if (arrayList == null || arrayList.size() == 0) {
            m63284t0();
            return;
        }
        int size = this.f69200P.size();
        if (this.f69201Q) {
            m66619t0(size);
        }
        for (int i10 = 0; i10 < size; i10++) {
            CutInfo cutInfo = this.f69200P.get(i10);
            if (C14640g.m76229i(cutInfo.getPath())) {
                String path = this.f69200P.get(i10).getPath();
                String strM76222b = C14640g.m76222b(path);
                if (!TextUtils.isEmpty(path) && !TextUtils.isEmpty(strM76222b)) {
                    File file = new File(Environment.getExternalStorageState().equals("mounted") ? getExternalFilesDir(Environment.DIRECTORY_PICTURES) : getCacheDir(), "temporary_thumbnail_" + i10 + strM76222b);
                    cutInfo.setMimeType(C14640g.m76221a(path));
                    cutInfo.setHttpOutUri(Uri.fromFile(file));
                }
            }
        }
    }

    /* JADX INFO: renamed from: v0 */
    public final void m66621v0() {
        m66623x0();
        this.f69200P.get(this.f69202R).setCut(true);
        this.f69199O.notifyItemChanged(this.f69202R);
        this.f69238n.addView(this.f69198N);
        m66618s0(this.f69236l);
        ((RelativeLayout.LayoutParams) ((FrameLayout) findViewById(R$id.ucrop_frame)).getLayoutParams()).addRule(2, R$id.id_recycler);
        ((RelativeLayout.LayoutParams) this.f69198N.getLayoutParams()).addRule(2, R$id.controls_wrapper);
    }

    /* JADX INFO: renamed from: w0 */
    public void m66622w0() {
        Uri uriFromFile;
        String strM76205k;
        this.f69238n.removeView(this.f69198N);
        View view = this.f69214B;
        if (view != null) {
            this.f69238n.removeView(view);
        }
        setContentView(R$layout.ucrop_activity_photobox);
        this.f69238n = (RelativeLayout) findViewById(R$id.ucrop_photobox);
        m66636H();
        Intent intent = getIntent();
        Bundle extras = intent.getExtras();
        if (extras == null) {
            extras = new Bundle();
        }
        CutInfo cutInfo = this.f69200P.get(this.f69202R);
        String path = cutInfo.getPath();
        boolean zM76229i = C14640g.m76229i(path);
        String strM76222b = C14640g.m76222b(C14640g.m76224d(path) ? C14638e.m76200f(this, Uri.parse(path)) : path);
        if (TextUtils.isEmpty(cutInfo.getAndroidQToPath())) {
            uriFromFile = (zM76229i || C14640g.m76224d(path)) ? Uri.parse(path) : Uri.fromFile(new File(path));
        } else {
            uriFromFile = Uri.fromFile(new File(cutInfo.getAndroidQToPath()));
        }
        extras.putParcelable("com.yalantis.ucrop.InputUri", uriFromFile);
        File externalFilesDir = Environment.getExternalStorageState().equals("mounted") ? getExternalFilesDir(Environment.DIRECTORY_PICTURES) : getCacheDir();
        if (TextUtils.isEmpty(this.f69204T)) {
            strM76205k = C14638e.m76198d("IMG_CROP_") + strM76222b;
        } else {
            boolean z10 = this.f69205U;
            String str = this.f69204T;
            strM76205k = z10 ? str : C14638e.m76205k(str);
        }
        extras.putParcelable("com.yalantis.ucrop.OutputUri", Uri.fromFile(new File(externalFilesDir, strM76205k)));
        intent.putExtras(extras);
        m66664l0(intent);
        m66621v0();
        m66652Y(intent);
        m66653Z();
        double dM76238a = this.f69202R * C14643j.m76238a(this, 60.0f);
        int i10 = this.f69226b;
        if (dM76238a > ((double) i10) * 0.8d) {
            this.f69198N.scrollBy(C14643j.m76238a(this, 60.0f), 0);
        } else if (dM76238a < ((double) i10) * 0.4d) {
            this.f69198N.scrollBy(C14643j.m76238a(this, -60.0f), 0);
        }
    }

    /* JADX INFO: renamed from: x0 */
    public final void m66623x0() {
        int size = this.f69200P.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f69200P.get(i10).setCut(false);
        }
    }

    /* JADX INFO: renamed from: y0 */
    public final void m66624y0() {
        int i10;
        int size = this.f69200P.size();
        if (size <= 1 || size <= (i10 = this.f69203S)) {
            return;
        }
        this.f69200P.get(i10).setCut(false);
        this.f69199O.notifyItemChanged(this.f69202R);
    }
}
