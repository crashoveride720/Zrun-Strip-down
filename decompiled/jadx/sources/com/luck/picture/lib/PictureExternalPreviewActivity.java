package com.luck.picture.lib;

import android.content.ContentValues;
import android.content.Intent;
import android.graphics.PointF;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.viewpager.widget.AbstractC1259a;
import androidx.viewpager.widget.ViewPager;
import bj.C1608b;
import com.jieli.jl_rcsp.constant.Command;
import com.luck.picture.lib.PictureExternalPreviewActivity;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.photoview.PhotoView;
import com.luck.picture.lib.widget.PreviewViewPager;
import com.luck.picture.lib.widget.longimage.SubsamplingScaleImageView;
import com.yalantis.ucrop.R$string;
import com.zijun.voicelib.llm.LlmConfig;
import dj.C13117c;
import dj.C13119e;
import dj.C13121g;
import dj.C13122h;
import dj.C13123i;
import dj.C13126l;
import dj.C13128n;
import dj.C13129o;
import fi.AbstractActivityC13690c;
import fj.C13727e;
import fj.C13728f;
import java.io.File;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import p014aj.InterfaceC0245j;
import p050cj.C2199a;
import p418ji.C14919a;
import p520oi.C16867a;
import p582qi.DialogC17700b;
import p608ri.InterfaceC18148b;
import p614rp.C18219e0;
import p614rp.InterfaceC18235l;
import vi.InterfaceC19520e;

/* JADX INFO: loaded from: classes2.dex */
public class PictureExternalPreviewActivity extends AbstractActivityC13690c implements View.OnClickListener {

    /* JADX INFO: renamed from: m */
    public ImageButton f65913m;

    /* JADX INFO: renamed from: n */
    public TextView f65914n;

    /* JADX INFO: renamed from: o */
    public PreviewViewPager f65915o;

    /* JADX INFO: renamed from: p */
    public List<LocalMedia> f65916p = new ArrayList();

    /* JADX INFO: renamed from: q */
    public int f65917q = 0;

    /* JADX INFO: renamed from: r */
    public C11580d f65918r;

    /* JADX INFO: renamed from: s */
    public String f65919s;

    /* JADX INFO: renamed from: t */
    public String f65920t;

    /* JADX INFO: renamed from: u */
    public ImageButton f65921u;

    /* JADX INFO: renamed from: v */
    public View f65922v;

    /* JADX INFO: renamed from: com.luck.picture.lib.PictureExternalPreviewActivity$a */
    public class C11577a implements ViewPager.InterfaceC1254j {
        public C11577a() {
        }

        @Override // androidx.viewpager.widget.ViewPager.InterfaceC1254j
        public void onPageScrollStateChanged(int i10) {
        }

        @Override // androidx.viewpager.widget.ViewPager.InterfaceC1254j
        public void onPageScrolled(int i10, float f10, int i11) {
        }

        @Override // androidx.viewpager.widget.ViewPager.InterfaceC1254j
        public void onPageSelected(int i10) {
            PictureExternalPreviewActivity.this.f65914n.setText(PictureExternalPreviewActivity.this.getString(R$string.picture_preview_image_num, Integer.valueOf(i10 + 1), Integer.valueOf(PictureExternalPreviewActivity.this.f65916p.size())));
            PictureExternalPreviewActivity.this.f65917q = i10;
        }
    }

    /* JADX INFO: renamed from: com.luck.picture.lib.PictureExternalPreviewActivity$b */
    public class C11578b extends C2199a.c<String> {
        public C11578b() {
        }

        @Override // p050cj.C2199a.d
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public String mo9326b() {
            PictureExternalPreviewActivity pictureExternalPreviewActivity = PictureExternalPreviewActivity.this;
            return pictureExternalPreviewActivity.m63306B0(pictureExternalPreviewActivity.f65919s);
        }

        @Override // p050cj.C2199a.d
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void mo9329g(String str) {
            PictureExternalPreviewActivity.this.m63315x0(str);
        }
    }

    /* JADX INFO: renamed from: com.luck.picture.lib.PictureExternalPreviewActivity$c */
    public class C11579c extends C2199a.c<String> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ Uri f65925f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ Uri f65926g;

        public C11579c(Uri uri, Uri uri2) {
            this.f65925f = uri;
            this.f65926g = uri2;
        }

        @Override // p050cj.C2199a.d
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public String mo9326b() {
            boolean zIsOpen;
            InterfaceC18235l interfaceC18235lM88561d = null;
            try {
                InputStream inputStreamOpenInputStream = PictureExternalPreviewActivity.this.getContentResolver().openInputStream(this.f65925f);
                Objects.requireNonNull(inputStreamOpenInputStream);
                interfaceC18235lM88561d = C18219e0.m88561d(C18219e0.m88570m(inputStreamOpenInputStream));
                if (C13123i.m70534c(interfaceC18235lM88561d, PictureExternalPreviewActivity.this.getContentResolver().openOutputStream(this.f65926g))) {
                    return C13123i.m70545n(PictureExternalPreviewActivity.this.m73037G(), this.f65926g);
                }
                if (interfaceC18235lM88561d == null) {
                    return "";
                }
                if (!zIsOpen) {
                    return "";
                }
                return "";
            } catch (Exception e10) {
                e10.printStackTrace();
                if (interfaceC18235lM88561d == null) {
                    return "";
                }
                if (!zIsOpen) {
                    return "";
                }
            } finally {
                if (interfaceC18235lM88561d != null && interfaceC18235lM88561d.isOpen()) {
                    C13123i.m70535d(interfaceC18235lM88561d);
                }
            }
        }

        @Override // p050cj.C2199a.d
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void mo9329g(String str) {
            C2199a.m9312e(C2199a.m9317j());
            PictureExternalPreviewActivity.this.m63315x0(str);
        }
    }

    /* JADX INFO: renamed from: com.luck.picture.lib.PictureExternalPreviewActivity$d */
    public class C11580d extends AbstractC1259a {

        /* JADX INFO: renamed from: e */
        public SparseArray<View> f65928e = new SparseArray<>();

        /* JADX INFO: renamed from: com.luck.picture.lib.PictureExternalPreviewActivity$d$a */
        public class a implements InterfaceC19520e {
            public a() {
            }

            @Override // vi.InterfaceC19520e
            /* JADX INFO: renamed from: a */
            public void mo63334a() {
                PictureExternalPreviewActivity.this.m73049Y();
            }

            @Override // vi.InterfaceC19520e
            /* JADX INFO: renamed from: b */
            public void mo63335b() {
                PictureExternalPreviewActivity.this.m73034D();
            }
        }

        public C11580d() {
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m63322a(LocalMedia localMedia, String str, ViewGroup viewGroup, View view) {
            C1608b c1608b = PictureSelectionConfig.uiStyle;
            Intent intent = new Intent();
            Bundle bundle = new Bundle();
            bundle.putString("videoPath", str);
            intent.putExtras(bundle);
            C13121g.m70505b(viewGroup.getContext(), bundle, Command.CMD_SPORTS_INFO_STATUS_SYNC);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: g */
        public void m63328g() {
            SparseArray<View> sparseArray = this.f65928e;
            if (sparseArray != null) {
                sparseArray.clear();
                this.f65928e = null;
            }
        }

        @Override // androidx.viewpager.widget.AbstractC1259a
        public void destroyItem(ViewGroup viewGroup, int i10, Object obj) {
            viewGroup.removeView((View) obj);
            if (this.f65928e.size() > 20) {
                this.f65928e.remove(i10);
            }
        }

        @Override // androidx.viewpager.widget.AbstractC1259a
        public int getCount() {
            if (PictureExternalPreviewActivity.this.f65916p != null) {
                return PictureExternalPreviewActivity.this.f65916p.size();
            }
            return 0;
        }

        @Override // androidx.viewpager.widget.AbstractC1259a
        public int getItemPosition(Object obj) {
            return -2;
        }

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ void m63329h(View view, float f10, float f11) {
            PictureExternalPreviewActivity.this.finish();
            PictureExternalPreviewActivity.this.m63304t0();
        }

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ void m63330i(View view) {
            PictureExternalPreviewActivity.this.finish();
            PictureExternalPreviewActivity.this.m63304t0();
        }

        @Override // androidx.viewpager.widget.AbstractC1259a
        public Object instantiateItem(final ViewGroup viewGroup, int i10) {
            String compressPath;
            View viewInflate = this.f65928e.get(i10);
            if (viewInflate == null) {
                viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.picture_image_preview, viewGroup, false);
                this.f65928e.put(i10, viewInflate);
            }
            PhotoView photoView = (PhotoView) viewInflate.findViewById(R$id.preview_image);
            SubsamplingScaleImageView subsamplingScaleImageView = (SubsamplingScaleImageView) viewInflate.findViewById(R$id.longImg);
            ImageView imageView = (ImageView) viewInflate.findViewById(R$id.iv_play);
            final LocalMedia localMedia = (LocalMedia) PictureExternalPreviewActivity.this.f65916p.get(i10);
            if (localMedia != null) {
                if (localMedia.isCut() && !localMedia.isCompressed()) {
                    compressPath = localMedia.getCutPath();
                } else if (localMedia.isCompressed() || (localMedia.isCut() && localMedia.isCompressed())) {
                    compressPath = localMedia.getCompressPath();
                } else {
                    compressPath = !TextUtils.isEmpty(localMedia.getAndroidQToPath()) ? localMedia.getAndroidQToPath() : localMedia.getPath();
                }
                final String str = compressPath;
                boolean zM84264h = C16867a.m84264h(str);
                String strM84257a = zM84264h ? C16867a.m84257a(localMedia.getPath()) : localMedia.getMimeType();
                boolean zM84266j = C16867a.m84266j(strM84257a);
                int i11 = 8;
                imageView.setVisibility(zM84266j ? 0 : 8);
                boolean zM84262f = C16867a.m84262f(strM84257a);
                boolean zM70524s = C13122h.m70524s(localMedia);
                photoView.setVisibility((!zM70524s || zM84262f) ? 0 : 8);
                if (zM70524s && !zM84262f) {
                    i11 = 0;
                }
                subsamplingScaleImageView.setVisibility(i11);
                if (!zM84262f || localMedia.isCompressed()) {
                    InterfaceC18148b interfaceC18148b = PictureSelectionConfig.imageEngine;
                    if (interfaceC18148b != null) {
                        if (zM84264h) {
                            interfaceC18148b.mo1259a(viewInflate.getContext(), str, photoView, subsamplingScaleImageView, new a());
                        } else if (zM70524s) {
                            PictureExternalPreviewActivity.this.m63311s0(C16867a.m84261e(str) ? Uri.parse(str) : Uri.fromFile(new File(str)), subsamplingScaleImageView);
                        } else {
                            interfaceC18148b.mo1261c(viewInflate.getContext(), str, photoView);
                        }
                    }
                } else {
                    InterfaceC18148b interfaceC18148b2 = PictureSelectionConfig.imageEngine;
                    if (interfaceC18148b2 != null) {
                        interfaceC18148b2.mo1263e(PictureExternalPreviewActivity.this.m73037G(), str, photoView);
                    }
                }
                photoView.setOnViewTapListener(new InterfaceC0245j() { // from class: fi.l
                    @Override // p014aj.InterfaceC0245j
                    /* JADX INFO: renamed from: a */
                    public final void mo1166a(View view, float f10, float f11) {
                        this.f76546a.m63329h(view, f10, f11);
                    }
                });
                subsamplingScaleImageView.setOnClickListener(new View.OnClickListener() { // from class: fi.m
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.f76547a.m63330i(view);
                    }
                });
                if (!zM84266j) {
                    subsamplingScaleImageView.setOnLongClickListener(new View.OnLongClickListener() { // from class: fi.n
                        @Override // android.view.View.OnLongClickListener
                        public final boolean onLongClick(View view) {
                            return this.f76548a.m63331j(str, localMedia, view);
                        }
                    });
                }
                if (!zM84266j) {
                    photoView.setOnLongClickListener(new View.OnLongClickListener() { // from class: fi.o
                        @Override // android.view.View.OnLongClickListener
                        public final boolean onLongClick(View view) {
                            return this.f76551a.m63332k(str, localMedia, view);
                        }
                    });
                }
                imageView.setOnClickListener(new View.OnClickListener() { // from class: fi.p
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        PictureExternalPreviewActivity.C11580d.m63322a(localMedia, str, viewGroup, view);
                    }
                });
            }
            viewGroup.addView(viewInflate, 0);
            return viewInflate;
        }

        @Override // androidx.viewpager.widget.AbstractC1259a
        public boolean isViewFromObject(View view, Object obj) {
            return view == obj;
        }

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean m63331j(String str, LocalMedia localMedia, View view) {
            PictureExternalPreviewActivity pictureExternalPreviewActivity = PictureExternalPreviewActivity.this;
            if (!pictureExternalPreviewActivity.f76505a.isNotPreviewDownload) {
                return true;
            }
            pictureExternalPreviewActivity.f65919s = str;
            String strM84257a = C16867a.m84264h(str) ? C16867a.m84257a(localMedia.getPath()) : localMedia.getMimeType();
            PictureExternalPreviewActivity pictureExternalPreviewActivity2 = PictureExternalPreviewActivity.this;
            if (C16867a.m84267k(strM84257a)) {
                strM84257a = "image/jpeg";
            }
            pictureExternalPreviewActivity2.f65920t = strM84257a;
            PictureExternalPreviewActivity.this.m63305A0();
            return true;
        }

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ boolean m63332k(String str, LocalMedia localMedia, View view) {
            PictureExternalPreviewActivity pictureExternalPreviewActivity = PictureExternalPreviewActivity.this;
            if (!pictureExternalPreviewActivity.f76505a.isNotPreviewDownload) {
                return true;
            }
            pictureExternalPreviewActivity.f65919s = str;
            String strM84257a = C16867a.m84264h(str) ? C16867a.m84257a(localMedia.getPath()) : localMedia.getMimeType();
            PictureExternalPreviewActivity pictureExternalPreviewActivity2 = PictureExternalPreviewActivity.this;
            if (C16867a.m84267k(strM84257a)) {
                strM84257a = "image/jpeg";
            }
            pictureExternalPreviewActivity2.f65920t = strM84257a;
            PictureExternalPreviewActivity.this.m63305A0();
            return true;
        }

        /* JADX INFO: renamed from: l */
        public void m63333l(int i10) {
            SparseArray<View> sparseArray = this.f65928e;
            if (sparseArray == null || i10 >= sparseArray.size()) {
                return;
            }
            this.f65928e.removeAt(i10);
        }
    }

    /* JADX INFO: renamed from: e0 */
    public static /* synthetic */ void m63291e0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t0 */
    public void m63304t0() {
        overridePendingTransition(R$anim.picture_anim_fade_in, PictureSelectionConfig.windowAnimationStyle.activityPreviewExitAnimation);
    }

    /* JADX INFO: renamed from: A0 */
    public final void m63305A0() {
        if (isFinishing() || TextUtils.isEmpty(this.f65919s)) {
            return;
        }
        final DialogC17700b dialogC17700b = new DialogC17700b(m73037G(), R$layout.picture_wind_base_dialog);
        Button button = (Button) dialogC17700b.findViewById(R$id.btn_cancel);
        Button button2 = (Button) dialogC17700b.findViewById(R$id.btn_commit);
        TextView textView = (TextView) dialogC17700b.findViewById(R$id.tvTitle);
        TextView textView2 = (TextView) dialogC17700b.findViewById(R$id.tv_content);
        textView.setText(getString(R$string.picture_prompt));
        textView2.setText(getString(R$string.picture_prompt_content));
        button.setOnClickListener(new View.OnClickListener() { // from class: fi.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f76538a.m63313v0(dialogC17700b, view);
            }
        });
        button2.setOnClickListener(new View.OnClickListener() { // from class: fi.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f76542a.m63314w0(dialogC17700b, view);
            }
        });
        dialogC17700b.show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v18, types: [java.io.Closeable, rp.l] */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.io.Closeable] */
    /* JADX INFO: renamed from: B0 */
    public String m63306B0(String str) throws Throwable {
        OutputStream outputStreamOpenOutputStream;
        ?? r10;
        InputStream inputStreamOpenStream;
        Uri uriFromFile;
        ?? M88561d;
        Throwable th2;
        String string;
        InputStream inputStream = null;
        try {
            try {
                if (C13126l.m70566a()) {
                    uriFromFile = m63310r0();
                } else {
                    String strM84258b = C16867a.m84258b(this.f65920t);
                    String externalStorageState = Environment.getExternalStorageState();
                    File externalStoragePublicDirectory = externalStorageState.equals("mounted") ? Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM) : m73037G().getExternalFilesDir(Environment.DIRECTORY_PICTURES);
                    if (externalStoragePublicDirectory != null) {
                        if (!externalStoragePublicDirectory.exists()) {
                            externalStoragePublicDirectory.mkdirs();
                        }
                        if (externalStorageState.equals("mounted")) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(externalStoragePublicDirectory.getAbsolutePath());
                            String str2 = File.separator;
                            sb2.append(str2);
                            sb2.append("Camera");
                            sb2.append(str2);
                            string = sb2.toString();
                        } else {
                            string = externalStoragePublicDirectory.getAbsolutePath();
                        }
                        File file = new File(string);
                        if (!file.exists()) {
                            file.mkdirs();
                        }
                        uriFromFile = Uri.fromFile(new File(file, C13119e.m70502d("IMG_") + strM84258b));
                    } else {
                        uriFromFile = null;
                    }
                }
                if (uriFromFile != null) {
                    try {
                        outputStreamOpenOutputStream = getContentResolver().openOutputStream(uriFromFile);
                        Objects.requireNonNull(outputStreamOpenOutputStream);
                        try {
                            inputStreamOpenStream = new URL(str).openStream();
                            try {
                                M88561d = C18219e0.m88561d(C18219e0.m88570m(inputStreamOpenStream));
                                try {
                                    try {
                                        if (C13123i.m70534c(M88561d, outputStreamOpenOutputStream)) {
                                            String strM70545n = C13123i.m70545n(this, uriFromFile);
                                            C13123i.m70535d(inputStreamOpenStream);
                                            C13123i.m70535d(outputStreamOpenOutputStream);
                                            C13123i.m70535d(M88561d);
                                            return strM70545n;
                                        }
                                    } catch (Exception unused) {
                                        if (uriFromFile != null && C13126l.m70566a()) {
                                            getContentResolver().delete(uriFromFile, null, null);
                                        }
                                    }
                                } catch (Throwable th3) {
                                    th2 = th3;
                                    inputStream = inputStreamOpenStream;
                                    th = th2;
                                    r10 = M88561d;
                                    C13123i.m70535d(inputStream);
                                    C13123i.m70535d(outputStreamOpenOutputStream);
                                    C13123i.m70535d(r10);
                                    throw th;
                                }
                            } catch (Exception unused2) {
                                M88561d = 0;
                            } catch (Throwable th4) {
                                th2 = th4;
                                M88561d = 0;
                                inputStream = inputStreamOpenStream;
                                th = th2;
                                r10 = M88561d;
                                C13123i.m70535d(inputStream);
                                C13123i.m70535d(outputStreamOpenOutputStream);
                                C13123i.m70535d(r10);
                                throw th;
                            }
                        } catch (Exception unused3) {
                            inputStreamOpenStream = null;
                            M88561d = 0;
                        } catch (Throwable th5) {
                            th = th5;
                            r10 = 0;
                            C13123i.m70535d(inputStream);
                            C13123i.m70535d(outputStreamOpenOutputStream);
                            C13123i.m70535d(r10);
                            throw th;
                        }
                    } catch (Exception unused4) {
                        inputStreamOpenStream = null;
                        outputStreamOpenOutputStream = null;
                        M88561d = outputStreamOpenOutputStream;
                        if (uriFromFile != null) {
                            getContentResolver().delete(uriFromFile, null, null);
                        }
                        C13123i.m70535d(inputStreamOpenStream);
                        C13123i.m70535d(outputStreamOpenOutputStream);
                        C13123i.m70535d(M88561d);
                        return null;
                    }
                } else {
                    inputStreamOpenStream = null;
                    outputStreamOpenOutputStream = null;
                    M88561d = 0;
                }
            } catch (Exception unused5) {
                inputStreamOpenStream = null;
                uriFromFile = null;
                outputStreamOpenOutputStream = null;
            }
            C13123i.m70535d(inputStreamOpenStream);
            C13123i.m70535d(outputStreamOpenOutputStream);
            C13123i.m70535d(M88561d);
            return null;
        } catch (Throwable th6) {
            th = th6;
            outputStreamOpenOutputStream = null;
            r10 = 0;
        }
    }

    @Override // fi.AbstractActivityC13690c
    /* JADX INFO: renamed from: I */
    public int mo63307I() {
        return R$layout.picture_activity_external_preview;
    }

    @Override // fi.AbstractActivityC13690c
    /* JADX INFO: renamed from: O */
    public void mo63308O() {
        C1608b c1608b = PictureSelectionConfig.uiStyle;
        int iM70491b = C13117c.m70491b(m73037G(), R$attr.picture_ac_preview_title_bg);
        View view = this.f65922v;
        if (iM70491b != 0) {
            view.setBackgroundColor(iM70491b);
        } else {
            view.setBackgroundColor(this.f76508d);
        }
    }

    @Override // fi.AbstractActivityC13690c
    /* JADX INFO: renamed from: P */
    public void mo63309P() {
        super.mo63309P();
        this.f65922v = findViewById(R$id.titleBar);
        this.f65914n = (TextView) findViewById(R$id.picture_title);
        this.f65913m = (ImageButton) findViewById(R$id.left_back);
        this.f65921u = (ImageButton) findViewById(R$id.ib_delete);
        this.f65915o = (PreviewViewPager) findViewById(R$id.preview_pager);
        this.f65917q = getIntent().getIntExtra("position", 0);
        if (getIntent().getSerializableExtra("previewSelectList") != null) {
            this.f65916p = (List) getIntent().getSerializableExtra("previewSelectList");
        }
        this.f65913m.setOnClickListener(this);
        this.f65921u.setOnClickListener(this);
        ImageButton imageButton = this.f65921u;
        C1608b c1608b = PictureSelectionConfig.uiStyle;
        imageButton.setVisibility(8);
        m63312u0();
    }

    @Override // p269d.ActivityC12919j, android.app.Activity
    /* JADX INFO: renamed from: onBackPressed */
    public void m63284t0() {
        super.m63284t0();
        finish();
        m63304t0();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        List<LocalMedia> list;
        int id2 = view.getId();
        if (id2 == R$id.left_back) {
            finish();
            m63304t0();
            return;
        }
        if (id2 != R$id.ib_delete || (list = this.f65916p) == null || list.size() <= 0) {
            return;
        }
        int currentItem = this.f65915o.getCurrentItem();
        this.f65916p.remove(currentItem);
        this.f65918r.m63333l(currentItem);
        Bundle bundle = new Bundle();
        bundle.putInt("position", currentItem);
        C14919a.m77375e(m73037G()).m77376a("com.luck.picture.lib.action.delete_preview_position").m77379d(bundle).m77377b();
        if (this.f65916p.size() == 0) {
            m63284t0();
            return;
        }
        this.f65914n.setText(getString(R$string.picture_preview_image_num, Integer.valueOf(this.f65917q + 1), Integer.valueOf(this.f65916p.size())));
        this.f65917q = currentItem;
        this.f65918r.notifyDataSetChanged();
    }

    @Override // fi.AbstractActivityC13690c, androidx.appcompat.app.ActivityC0509d, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        C11580d c11580d = this.f65918r;
        if (c11580d != null) {
            c11580d.m63328g();
        }
        PictureSelectionConfig.destroy();
    }

    @Override // fi.AbstractActivityC13690c, androidx.fragment.app.FragmentActivity, p269d.ActivityC12919j, android.app.Activity
    public void onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i10, strArr, iArr);
        if (i10 == 1) {
            for (int i11 : iArr) {
                if (i11 == 0) {
                    m63305A0();
                } else {
                    C13128n.m70576b(m73037G(), getString(R$string.picture_jurisdiction));
                }
            }
        }
    }

    /* JADX INFO: renamed from: r0 */
    public final Uri m63310r0() {
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", C13119e.m70502d("IMG_"));
        contentValues.put("datetaken", C13129o.m70581e(Long.valueOf(System.currentTimeMillis())));
        contentValues.put("mime_type", this.f65920t);
        contentValues.put("relative_path", "DCIM/Camera");
        return getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
    }

    /* JADX INFO: renamed from: s0 */
    public final void m63311s0(Uri uri, SubsamplingScaleImageView subsamplingScaleImageView) {
        subsamplingScaleImageView.setQuickScaleEnabled(true);
        subsamplingScaleImageView.setZoomEnabled(true);
        subsamplingScaleImageView.setDoubleTapZoomDuration(100);
        subsamplingScaleImageView.setMinimumScaleType(2);
        subsamplingScaleImageView.setDoubleTapZoomDpi(2);
        subsamplingScaleImageView.m63567D0(C13727e.m73111n(uri), new C13728f(LlmConfig.TEMPERATURE_MIN, new PointF(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN), 0));
    }

    /* JADX INFO: renamed from: u0 */
    public final void m63312u0() {
        this.f65914n.setText(getString(R$string.picture_preview_image_num, Integer.valueOf(this.f65917q + 1), Integer.valueOf(this.f65916p.size())));
        C11580d c11580d = new C11580d();
        this.f65918r = c11580d;
        this.f65915o.setAdapter(c11580d);
        this.f65915o.setCurrentItem(this.f65917q);
        this.f65915o.addOnPageChangeListener(new C11577a());
    }

    /* JADX INFO: renamed from: v0 */
    public final /* synthetic */ void m63313v0(DialogC17700b dialogC17700b, View view) {
        if (isFinishing()) {
            return;
        }
        dialogC17700b.dismiss();
    }

    /* JADX INFO: renamed from: w0 */
    public final /* synthetic */ void m63314w0(DialogC17700b dialogC17700b, View view) {
        boolean zM84264h = C16867a.m84264h(this.f65919s);
        m73049Y();
        if (zM84264h) {
            C2199a.m9315h(new C11578b());
        } else {
            try {
                if (C16867a.m84261e(this.f65919s)) {
                    m63317z0(C16867a.m84261e(this.f65919s) ? Uri.parse(this.f65919s) : Uri.fromFile(new File(this.f65919s)));
                } else {
                    m63316y0();
                }
            } catch (Exception e10) {
                C13128n.m70576b(m73037G(), getString(R$string.picture_save_error) + "\n" + e10.getMessage());
                m73034D();
                e10.printStackTrace();
            }
        }
        if (isFinishing()) {
            return;
        }
        dialogC17700b.dismiss();
    }

    /* JADX INFO: renamed from: x0 */
    public final void m63315x0(String str) {
        m73034D();
        if (TextUtils.isEmpty(str)) {
            C13128n.m70576b(m73037G(), getString(R$string.picture_save_error));
            return;
        }
        try {
            if (!C13126l.m70566a()) {
                File file = new File(str);
                MediaStore.Images.Media.insertImage(getContentResolver(), file.getAbsolutePath(), file.getName(), (String) null);
                new C11592a(m73037G(), file.getAbsolutePath(), new C11592a.a() { // from class: fi.k
                    @Override // com.luck.picture.lib.C11592a.a
                    /* JADX INFO: renamed from: a */
                    public final void mo63481a() {
                        PictureExternalPreviewActivity.m63291e0();
                    }
                });
            }
            C13128n.m70576b(m73037G(), getString(R$string.picture_save_success) + "\n" + str);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: y0 */
    public final void m63316y0() throws Exception {
        String absolutePath;
        String strM84258b = C16867a.m84258b(this.f65920t);
        String externalStorageState = Environment.getExternalStorageState();
        File externalStoragePublicDirectory = externalStorageState.equals("mounted") ? Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM) : m73037G().getExternalFilesDir(Environment.DIRECTORY_PICTURES);
        if (externalStoragePublicDirectory != null && !externalStoragePublicDirectory.exists()) {
            externalStoragePublicDirectory.mkdirs();
        }
        if (C13126l.m70566a() || !externalStorageState.equals("mounted")) {
            absolutePath = externalStoragePublicDirectory.getAbsolutePath();
        } else {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(externalStoragePublicDirectory.getAbsolutePath());
            String str = File.separator;
            sb2.append(str);
            sb2.append("Camera");
            sb2.append(str);
            absolutePath = sb2.toString();
        }
        File file = new File(absolutePath);
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(file, C13119e.m70502d("IMG_") + strM84258b);
        C13123i.m70536e(this.f65919s, file2.getAbsolutePath());
        m63315x0(file2.getAbsolutePath());
    }

    /* JADX INFO: renamed from: z0 */
    public final void m63317z0(Uri uri) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", C13119e.m70502d("IMG_"));
        contentValues.put("datetaken", C13129o.m70581e(Long.valueOf(System.currentTimeMillis())));
        contentValues.put("mime_type", this.f65920t);
        contentValues.put("relative_path", "DCIM/Camera");
        Uri uriInsert = getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
        if (uriInsert == null) {
            C13128n.m70576b(m73037G(), getString(R$string.picture_save_error));
        } else {
            C2199a.m9315h(new C11579c(uri, uriInsert));
        }
    }
}
