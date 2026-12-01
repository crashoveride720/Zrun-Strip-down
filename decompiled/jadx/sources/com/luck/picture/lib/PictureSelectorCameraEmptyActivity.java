package com.luck.picture.lib;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.text.TextUtils;
import bj.C1608b;
import com.hjq.permissions.Permission;
import com.jieli.jl_rcsp.constant.WatchConstant;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.entity.LocalMedia;
import com.yalantis.ucrop.C12158b;
import com.yalantis.ucrop.R$string;
import dj.C13118d;
import dj.C13122h;
import dj.C13123i;
import dj.C13126l;
import dj.C13128n;
import dj.C13129o;
import fi.AbstractActivityC13690c;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import p050cj.C2199a;
import p402j1.C14715a;
import p520oi.C16867a;
import p642ti.C18889a;
import p707wi.C19718a;
import p786zi.C21254a;
import vi.InterfaceC19517b;

/* JADX INFO: loaded from: classes2.dex */
public class PictureSelectorCameraEmptyActivity extends AbstractActivityC13690c {

    /* JADX INFO: renamed from: com.luck.picture.lib.PictureSelectorCameraEmptyActivity$a */
    public class C11590a extends C2199a.c<LocalMedia> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ boolean f66016f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ Intent f66017g;

        public C11590a(boolean z10, Intent intent) {
            this.f66016f = z10;
            this.f66017g = intent;
        }

        @Override // p050cj.C2199a.d
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public LocalMedia mo9326b() throws Throwable {
            LocalMedia localMedia = new LocalMedia();
            boolean z10 = this.f66016f;
            String strM84260d = z10 ? "audio/mpeg" : "";
            if (!z10) {
                long jM70509d = 0;
                if (C16867a.m84261e(PictureSelectorCameraEmptyActivity.this.f76505a.cameraPath)) {
                    String strM70545n = C13123i.m70545n(PictureSelectorCameraEmptyActivity.this.m73037G(), Uri.parse(PictureSelectorCameraEmptyActivity.this.f76505a.cameraPath));
                    if (!TextUtils.isEmpty(strM70545n)) {
                        File file = new File(strM70545n);
                        String strM84260d2 = C16867a.m84260d(PictureSelectorCameraEmptyActivity.this.f76505a.cameraMimeType);
                        localMedia.setSize(file.length());
                        strM84260d = strM84260d2;
                    }
                    if (C16867a.m84265i(strM84260d)) {
                        int[] iArrM70516k = C13122h.m70516k(PictureSelectorCameraEmptyActivity.this.m73037G(), PictureSelectorCameraEmptyActivity.this.f76505a.cameraPath);
                        localMedia.setWidth(iArrM70516k[0]);
                        localMedia.setHeight(iArrM70516k[1]);
                    } else if (C16867a.m84266j(strM84260d)) {
                        C13122h.m70521p(PictureSelectorCameraEmptyActivity.this.m73037G(), Uri.parse(PictureSelectorCameraEmptyActivity.this.f76505a.cameraPath), localMedia);
                        jM70509d = C13122h.m70509d(PictureSelectorCameraEmptyActivity.this.m73037G(), C13126l.m70566a(), PictureSelectorCameraEmptyActivity.this.f76505a.cameraPath);
                    }
                    int iLastIndexOf = PictureSelectorCameraEmptyActivity.this.f76505a.cameraPath.lastIndexOf(WatchConstant.FAT_FS_ROOT) + 1;
                    localMedia.setId(iLastIndexOf > 0 ? C13129o.m70579c(PictureSelectorCameraEmptyActivity.this.f76505a.cameraPath.substring(iLastIndexOf)) : -1L);
                    localMedia.setRealPath(strM70545n);
                    Intent intent = this.f66017g;
                    localMedia.setAndroidQToPath(intent != null ? intent.getStringExtra("mediaPath") : null);
                } else {
                    File file2 = new File(PictureSelectorCameraEmptyActivity.this.f76505a.cameraPath);
                    strM84260d = C16867a.m84260d(PictureSelectorCameraEmptyActivity.this.f76505a.cameraMimeType);
                    localMedia.setSize(file2.length());
                    if (C16867a.m84265i(strM84260d)) {
                        C13118d.m70496a(C13123i.m70554w(PictureSelectorCameraEmptyActivity.this.m73037G(), PictureSelectorCameraEmptyActivity.this.f76505a.cameraPath), PictureSelectorCameraEmptyActivity.this.f76505a.cameraPath);
                        int[] iArrM70515j = C13122h.m70515j(PictureSelectorCameraEmptyActivity.this.f76505a.cameraPath);
                        localMedia.setWidth(iArrM70515j[0]);
                        localMedia.setHeight(iArrM70515j[1]);
                    } else if (C16867a.m84266j(strM84260d)) {
                        int[] iArrM70522q = C13122h.m70522q(PictureSelectorCameraEmptyActivity.this.f76505a.cameraPath);
                        jM70509d = C13122h.m70509d(PictureSelectorCameraEmptyActivity.this.m73037G(), C13126l.m70566a(), PictureSelectorCameraEmptyActivity.this.f76505a.cameraPath);
                        localMedia.setWidth(iArrM70522q[0]);
                        localMedia.setHeight(iArrM70522q[1]);
                    }
                    localMedia.setId(System.currentTimeMillis());
                }
                localMedia.setPath(PictureSelectorCameraEmptyActivity.this.f76505a.cameraPath);
                localMedia.setDuration(jM70509d);
                localMedia.setMimeType(strM84260d);
                if (C13126l.m70566a() && C16867a.m84266j(localMedia.getMimeType())) {
                    localMedia.setParentFolderName(Environment.DIRECTORY_MOVIES);
                } else {
                    localMedia.setParentFolderName("Camera");
                }
                localMedia.setChooseModel(PictureSelectorCameraEmptyActivity.this.f76505a.chooseMode);
                localMedia.setBucketId(C13122h.m70511f(PictureSelectorCameraEmptyActivity.this.m73037G()));
                Context contextM73037G = PictureSelectorCameraEmptyActivity.this.m73037G();
                PictureSelectionConfig pictureSelectionConfig = PictureSelectorCameraEmptyActivity.this.f76505a;
                C13122h.m70527v(contextM73037G, localMedia, pictureSelectionConfig.isAndroidQChangeWH, pictureSelectionConfig.isAndroidQChangeVideoWH);
            }
            return localMedia;
        }

        @Override // p050cj.C2199a.d
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void mo9329g(LocalMedia localMedia) {
            int iM70512g;
            PictureSelectorCameraEmptyActivity.this.m73034D();
            if (!C13126l.m70566a()) {
                PictureSelectorCameraEmptyActivity pictureSelectorCameraEmptyActivity = PictureSelectorCameraEmptyActivity.this;
                if (pictureSelectorCameraEmptyActivity.f76505a.isFallbackVersion3) {
                    new C11592a(pictureSelectorCameraEmptyActivity.m73037G(), PictureSelectorCameraEmptyActivity.this.f76505a.cameraPath);
                } else {
                    pictureSelectorCameraEmptyActivity.sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", Uri.fromFile(new File(PictureSelectorCameraEmptyActivity.this.f76505a.cameraPath))));
                }
            }
            PictureSelectorCameraEmptyActivity.this.m63465g0(localMedia);
            if (C13126l.m70566a() || !C16867a.m84265i(localMedia.getMimeType()) || (iM70512g = C13122h.m70512g(PictureSelectorCameraEmptyActivity.this.m73037G())) == -1) {
                return;
            }
            C13122h.m70525t(PictureSelectorCameraEmptyActivity.this.m73037G(), iM70512g);
        }
    }

    /* JADX INFO: renamed from: h */
    private void m63462h() {
        if (!C21254a.m99093a(this, Permission.CAMERA)) {
            C21254a.m99096d(this, new String[]{Permission.CAMERA}, 2);
            return;
        }
        PictureSelectionConfig pictureSelectionConfig = this.f76505a;
        if ((pictureSelectionConfig == null || !pictureSelectionConfig.isUseCustomCamera) ? true : C21254a.m99093a(this, Permission.RECORD_AUDIO)) {
            m63463k0();
        } else {
            C21254a.m99096d(this, new String[]{Permission.RECORD_AUDIO}, 4);
        }
    }

    /* JADX INFO: renamed from: k0 */
    private void m63463k0() {
        int i10 = this.f76505a.chooseMode;
        if (i10 == 0 || i10 == 1) {
            m73052b0();
        } else if (i10 == 2) {
            m73054d0();
        } else {
            if (i10 != 3) {
                return;
            }
            m73053c0();
        }
    }

    @Override // fi.AbstractActivityC13690c
    /* JADX INFO: renamed from: I */
    public int mo63307I() {
        return R$layout.picture_empty;
    }

    @Override // fi.AbstractActivityC13690c
    /* JADX INFO: renamed from: M */
    public void mo63464M() {
        C18889a.m91831a(this, C14715a.m76421b(this, R$color.picture_color_transparent), C14715a.m76421b(this, R$color.picture_color_transparent), this.f76506b);
    }

    /* JADX INFO: renamed from: g0 */
    public final void m63465g0(LocalMedia localMedia) {
        boolean zM84265i = C16867a.m84265i(localMedia.getMimeType());
        PictureSelectionConfig pictureSelectionConfig = this.f76505a;
        if (pictureSelectionConfig.enableCrop && zM84265i) {
            String str = pictureSelectionConfig.cameraPath;
            pictureSelectionConfig.originalPath = str;
            C19718a.m94225b(this, str, localMedia.getMimeType());
        } else if (pictureSelectionConfig.isCompress && zM84265i && !pictureSelectionConfig.isCheckOriginalImage) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(localMedia);
            m73031A(arrayList);
        } else {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(localMedia);
            m73045U(arrayList2);
        }
    }

    /* JADX INFO: renamed from: h0 */
    public void m63466h0(Intent intent) {
        boolean z10 = this.f76505a.chooseMode == C16867a.m84271o();
        PictureSelectionConfig pictureSelectionConfig = this.f76505a;
        pictureSelectionConfig.cameraPath = z10 ? m73036F(intent) : pictureSelectionConfig.cameraPath;
        if (TextUtils.isEmpty(this.f76505a.cameraPath)) {
            return;
        }
        m73049Y();
        C2199a.m9315h(new C11590a(z10, intent));
    }

    /* JADX INFO: renamed from: i0 */
    public final /* synthetic */ void m63467i0(List list, LocalMedia localMedia) {
        list.add(localMedia);
        m73040K(list);
    }

    /* JADX INFO: renamed from: j0 */
    public void m63468j0(Intent intent) throws Throwable {
        if (intent == null) {
            return;
        }
        final ArrayList arrayList = new ArrayList();
        Uri uriM66681d = C12158b.m66681d(intent);
        if (uriM66681d == null) {
            return;
        }
        String path = uriM66681d.getPath();
        boolean zIsEmpty = TextUtils.isEmpty(path);
        PictureSelectionConfig pictureSelectionConfig = this.f76505a;
        LocalMedia localMedia = new LocalMedia(pictureSelectionConfig.cameraPath, 0L, false, pictureSelectionConfig.isCamera ? 1 : 0, 0, pictureSelectionConfig.chooseMode);
        if (C13126l.m70566a()) {
            int iLastIndexOf = this.f76505a.cameraPath.lastIndexOf(WatchConstant.FAT_FS_ROOT) + 1;
            localMedia.setId(iLastIndexOf > 0 ? C13129o.m70579c(this.f76505a.cameraPath.substring(iLastIndexOf)) : -1L);
            localMedia.setAndroidQToPath(path);
            if (!zIsEmpty) {
                localMedia.setSize(new File(path).length());
            } else if (C16867a.m84261e(this.f76505a.cameraPath)) {
                String strM70545n = C13123i.m70545n(this, Uri.parse(this.f76505a.cameraPath));
                localMedia.setSize(!TextUtils.isEmpty(strM70545n) ? new File(strM70545n).length() : 0L);
            } else {
                localMedia.setSize(new File(this.f76505a.cameraPath).length());
            }
        } else {
            localMedia.setId(System.currentTimeMillis());
            localMedia.setSize(new File(zIsEmpty ? localMedia.getPath() : path).length());
        }
        localMedia.setCut(!zIsEmpty);
        localMedia.setCutPath(path);
        localMedia.setMimeType(C16867a.m84257a(path));
        localMedia.setOrientation(-1);
        if (C16867a.m84261e(localMedia.getPath())) {
            if (C16867a.m84266j(localMedia.getMimeType())) {
                C13122h.m70521p(m73037G(), Uri.parse(localMedia.getPath()), localMedia);
            } else if (C16867a.m84265i(localMedia.getMimeType())) {
                int[] iArrM70514i = C13122h.m70514i(m73037G(), Uri.parse(localMedia.getPath()));
                localMedia.setWidth(iArrM70514i[0]);
                localMedia.setHeight(iArrM70514i[1]);
            }
        } else if (C16867a.m84266j(localMedia.getMimeType())) {
            int[] iArrM70522q = C13122h.m70522q(localMedia.getPath());
            localMedia.setWidth(iArrM70522q[0]);
            localMedia.setHeight(iArrM70522q[1]);
        } else if (C16867a.m84265i(localMedia.getMimeType())) {
            int[] iArrM70515j = C13122h.m70515j(localMedia.getPath());
            localMedia.setWidth(iArrM70515j[0]);
            localMedia.setHeight(iArrM70515j[1]);
        }
        Context contextM73037G = m73037G();
        PictureSelectionConfig pictureSelectionConfig2 = this.f76505a;
        C13122h.m70526u(contextM73037G, localMedia, pictureSelectionConfig2.isAndroidQChangeWH, pictureSelectionConfig2.isAndroidQChangeVideoWH, new InterfaceC19517b() { // from class: fi.i0
            @Override // vi.InterfaceC19517b
            /* JADX INFO: renamed from: a */
            public final void mo73061a(Object obj) {
                this.f76540a.m63467i0(arrayList, (LocalMedia) obj);
            }
        });
    }

    @Override // androidx.fragment.app.FragmentActivity, p269d.ActivityC12919j, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) throws Throwable {
        Throwable th2;
        super.onActivityResult(i10, i11, intent);
        if (i11 == -1) {
            if (i10 == 69) {
                m63468j0(intent);
                return;
            } else {
                if (i10 != 909) {
                    return;
                }
                m63466h0(intent);
                return;
            }
        }
        if (i11 == 0) {
            C1608b c1608b = PictureSelectionConfig.uiStyle;
            m73035E();
        } else {
            if (i11 != 96 || intent == null || (th2 = (Throwable) intent.getSerializableExtra("com.yalantis.ucrop.Error")) == null) {
                return;
            }
            C13128n.m70576b(m73037G(), th2.getMessage());
        }
    }

    @Override // p269d.ActivityC12919j, android.app.Activity
    /* JADX INFO: renamed from: onBackPressed */
    public void m63284t0() {
        super.m63284t0();
        m73035E();
    }

    @Override // fi.AbstractActivityC13690c, androidx.fragment.app.FragmentActivity, p269d.ActivityC12919j, p382i1.ActivityC14444j, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        PictureSelectionConfig pictureSelectionConfig = this.f76505a;
        if (pictureSelectionConfig == null) {
            m73035E();
        } else {
            if (pictureSelectionConfig.isUseCustomCamera) {
                return;
            }
            if (bundle == null) {
                C1608b c1608b = PictureSelectionConfig.uiStyle;
                m63462h();
            }
            setTheme(R$style.Picture_Theme_Translucent);
        }
    }

    @Override // fi.AbstractActivityC13690c, androidx.fragment.app.FragmentActivity, p269d.ActivityC12919j, android.app.Activity
    public void onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i10, strArr, iArr);
        if (i10 == 1) {
            if (iArr.length > 0 && iArr[0] == 0) {
                C21254a.m99096d(this, new String[]{Permission.CAMERA}, 2);
                return;
            } else {
                C13128n.m70576b(m73037G(), getString(R$string.picture_jurisdiction));
                m73035E();
                return;
            }
        }
        if (i10 == 2) {
            if (iArr.length > 0 && iArr[0] == 0) {
                m63462h();
                return;
            } else {
                m73035E();
                C13128n.m70576b(m73037G(), getString(R$string.picture_camera));
                return;
            }
        }
        if (i10 != 4) {
            return;
        }
        if (iArr.length > 0 && iArr[0] == 0) {
            m63462h();
        } else {
            m73035E();
            C13128n.m70576b(m73037G(), getString(R$string.picture_audio));
        }
    }
}
