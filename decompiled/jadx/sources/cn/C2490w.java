package cn;

import com.baidu.p055ar.util.SystemInfoUtil;
import com.jieli.jl_rcsp.constant.WatchConstant;
import com.qix.library.bean.BadgeInfoReturn;
import p467lq.C15836a;
import p585ql.C17762r;
import p789zl.C21275b0;
import to.C18912h;

/* JADX INFO: renamed from: cn.w */
/* JADX INFO: loaded from: classes5.dex */
public final class C2490w {

    /* JADX INFO: renamed from: a */
    public static final C2490w f11666a = new C2490w();

    /* JADX INFO: renamed from: b */
    public static final int[] f11667b = {10, 7, 5};

    /* JADX INFO: renamed from: c */
    public static final int[] f11668c = {8, 12, 16, 24};

    /* JADX INFO: renamed from: a */
    public final String m10576a(int i10, int i11, boolean z10) {
        String str = "crop='min(iw,ih*" + i10 + WatchConstant.FAT_FS_ROOT + i11 + ")':'min(ih,iw*" + i11 + WatchConstant.FAT_FS_ROOT + i10 + ")'";
        if (z10 && m10581f()) {
            return str + ",scale=" + i10 + SystemInfoUtil.COLON + i11 + ":flags=lanczos,eq=contrast=1.15:saturation=1.4,setsar=1";
        }
        return str + ",scale=" + i10 + SystemInfoUtil.COLON + i11 + ":flags=lanczos,setsar=1";
    }

    /* JADX INFO: renamed from: b */
    public final String m10577b(int i10, int i11, int i12) {
        if (m10581f()) {
            return "scale=" + i10 + SystemInfoUtil.COLON + i11 + ":force_original_aspect_ratio=disable:flags=lanczos,eq=contrast=1.3:brightness=-0.1,setsar=1,fps=" + i12;
        }
        return "scale=" + i10 + SystemInfoUtil.COLON + i11 + ":force_original_aspect_ratio=disable:flags=lanczos,setsar=1,fps=" + i12;
    }

    /* JADX INFO: renamed from: c */
    public final int m10578c() {
        int imageQuality;
        BadgeInfoReturn value = C17762r.f90892k1.m86958a().m86767B1().getValue();
        if (value == null || !value.isHasCustomConfig() || (imageQuality = value.getImageQuality()) < 0 || imageQuality >= 101) {
            return 82;
        }
        return C18912h.m91900l(100 - imageQuality, 1, 100);
    }

    /* JADX INFO: renamed from: d */
    public final int m10579d() {
        int imageQuality;
        BadgeInfoReturn value = C17762r.f90892k1.m86958a().m86767B1().getValue();
        if (value == null || !value.isHasCustomConfig() || (imageQuality = value.getImageQuality()) < 0 || imageQuality >= 101) {
            return 6;
        }
        return C18912h.m91900l((((imageQuality * 30) + 50) / 100) + 1, 1, 31);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m10580e() {
        BadgeInfoReturn value = C17762r.f90892k1.m86958a().m86767B1().getValue();
        int pictureWidth = value != null ? value.getPictureWidth() : 0;
        int pictureHeigh = value != null ? value.getPictureHeigh() : 0;
        if (pictureWidth > 0 && pictureHeigh > 0) {
            return pictureWidth == 128 && pictureHeigh == 128;
        }
        C21275b0 c21275b0 = C21275b0.f103086a;
        return c21275b0.m99171i("badge_pic_w", 0) == 128 && c21275b0.m99171i("badge_pic_h", 0) == 128;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m10581f() {
        BadgeInfoReturn value = C17762r.f90892k1.m86958a().m86767B1().getValue();
        return value != null && value.isHasCustomConfig();
    }

    /* JADX INFO: renamed from: g */
    public final int m10582g() {
        boolean zM10580e = m10580e();
        int i10 = zM10580e ? 2 : 1;
        int iM99171i = C21275b0.f103086a.m99171i("video_hd", i10);
        C15836a.f84054a.m80962q("BadgeMediaParams").mo80953a("qualityTier: isBadge128=" + zM10580e + ", default=" + i10 + ", 生效档位=" + iM99171i, new Object[0]);
        return iM99171i;
    }

    /* JADX INFO: renamed from: h */
    public final int m10583h(int i10) {
        BadgeInfoReturn value = C17762r.f90892k1.m86958a().m86767B1().getValue();
        if (value != null && value.isHasCustomConfig()) {
            int[] videoFps = value.getVideoFps();
            videoFps.getClass();
            int iM91900l = C18912h.m91900l(i10, 0, 3);
            int i11 = (iM91900l < 0 || iM91900l >= videoFps.length) ? -1 : videoFps[iM91900l];
            if (i11 > 0) {
                return i11;
            }
        }
        int[] iArr = f11668c;
        return (i10 < 0 || i10 >= iArr.length) ? iArr[1] : iArr[i10];
    }

    /* JADX INFO: renamed from: i */
    public final int m10584i(int i10) {
        BadgeInfoReturn value = C17762r.f90892k1.m86958a().m86767B1().getValue();
        if (value != null && value.isHasCustomConfig()) {
            int[] videoQuality = value.getVideoQuality();
            videoQuality.getClass();
            int iM91900l = C18912h.m91900l(i10, 0, 2);
            int i11 = (iM91900l < 0 || iM91900l >= videoQuality.length) ? -1 : videoQuality[iM91900l];
            if (i11 >= 0 && i11 < 101) {
                return C18912h.m91900l((((i11 * 30) + 50) / 100) + 1, 1, 31);
            }
        }
        int[] iArr = f11667b;
        return (i10 < 0 || i10 >= iArr.length) ? iArr[1] : iArr[i10];
    }
}
