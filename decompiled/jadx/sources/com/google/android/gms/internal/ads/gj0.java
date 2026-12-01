package com.google.android.gms.internal.ads;

import ae.C0186f;
import ae.C0195o;
import android.app.Activity;
import android.graphics.Bitmap;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import java.util.Map;
import p657ud.C19070s;
import p680vd.C19327a0;
import p680vd.C19466x;
import p781zd.C21148d2;
import p781zd.C21183m1;
import se.C18467f;

/* JADX INFO: loaded from: classes4.dex */
public final class gj0 extends mj0 {

    /* JADX INFO: renamed from: c */
    public String f48359c;

    /* JADX INFO: renamed from: d */
    public boolean f48360d;

    /* JADX INFO: renamed from: e */
    public int f48361e;

    /* JADX INFO: renamed from: f */
    public int f48362f;

    /* JADX INFO: renamed from: g */
    public int f48363g;

    /* JADX INFO: renamed from: h */
    public int f48364h;

    /* JADX INFO: renamed from: i */
    public int f48365i;

    /* JADX INFO: renamed from: j */
    public int f48366j;

    /* JADX INFO: renamed from: k */
    public final Object f48367k;

    /* JADX INFO: renamed from: l */
    public final sv0 f48368l;

    /* JADX INFO: renamed from: m */
    public final Activity f48369m;

    /* JADX INFO: renamed from: n */
    public gy0 f48370n;

    /* JADX INFO: renamed from: o */
    public ImageView f48371o;

    /* JADX INFO: renamed from: p */
    public LinearLayout f48372p;

    /* JADX INFO: renamed from: q */
    public final nj0 f48373q;

    /* JADX INFO: renamed from: r */
    public PopupWindow f48374r;

    /* JADX INFO: renamed from: s */
    public RelativeLayout f48375s;

    /* JADX INFO: renamed from: t */
    public ViewGroup f48376t;

    static {
        C18467f.m89632d("top-left", "top-right", "top-center", "center", "bottom-left", "bottom-right", "bottom-center");
    }

    public gj0(sv0 sv0Var, nj0 nj0Var) {
        super(sv0Var, "resize");
        this.f48359c = "top-right";
        this.f48360d = true;
        this.f48361e = 0;
        this.f48362f = 0;
        this.f48363g = -1;
        this.f48364h = 0;
        this.f48365i = 0;
        this.f48366j = -1;
        this.f48367k = new Object();
        this.f48368l = sv0Var;
        this.f48369m = sv0Var.mo50473I0();
        this.f48373q = nj0Var;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:123:0x0246 A[Catch: all -> 0x0014, TryCatch #0 {all -> 0x0014, blocks: (B:4:0x0009, B:6:0x000d, B:7:0x0012, B:11:0x0017, B:13:0x001f, B:14:0x0024, B:16:0x0026, B:18:0x0030, B:19:0x0035, B:21:0x0037, B:23:0x003d, B:24:0x0042, B:26:0x0044, B:28:0x0052, B:29:0x0063, B:31:0x0071, B:32:0x0082, B:34:0x0090, B:35:0x00a1, B:37:0x00af, B:38:0x00c0, B:40:0x00ce, B:41:0x00dc, B:43:0x00ea, B:44:0x00ec, B:46:0x00f0, B:48:0x00f4, B:50:0x00fa, B:53:0x0102, B:57:0x0120, B:63:0x012c, B:123:0x0246, B:124:0x024b, B:126:0x024d, B:128:0x026a, B:130:0x0276, B:132:0x02ad, B:138:0x031f, B:161:0x0376, B:162:0x038e, B:163:0x03ab, B:165:0x03b3, B:166:0x03ba, B:167:0x03e1, B:170:0x03e4, B:172:0x0412, B:173:0x0424, B:142:0x032e, B:146:0x033d, B:150:0x034c, B:154:0x035b, B:159:0x036c, B:160:0x0370, B:131:0x02aa, B:175:0x0426, B:176:0x042b, B:65:0x0136, B:67:0x013a, B:72:0x014d, B:98:0x01d8, B:100:0x01db, B:102:0x01df, B:76:0x0165, B:77:0x0170, B:82:0x0181, B:86:0x0194, B:90:0x01a4, B:91:0x01ac, B:95:0x01b8, B:96:0x01cb, B:106:0x01e8, B:107:0x01f7, B:113:0x021d, B:119:0x022d, B:116:0x0223, B:118:0x022b, B:110:0x0215, B:112:0x021b, B:120:0x0232, B:121:0x023b, B:178:0x042d, B:179:0x0432, B:181:0x0434, B:182:0x0439), top: B:186:0x0009, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:126:0x024d A[Catch: all -> 0x0014, TryCatch #0 {all -> 0x0014, blocks: (B:4:0x0009, B:6:0x000d, B:7:0x0012, B:11:0x0017, B:13:0x001f, B:14:0x0024, B:16:0x0026, B:18:0x0030, B:19:0x0035, B:21:0x0037, B:23:0x003d, B:24:0x0042, B:26:0x0044, B:28:0x0052, B:29:0x0063, B:31:0x0071, B:32:0x0082, B:34:0x0090, B:35:0x00a1, B:37:0x00af, B:38:0x00c0, B:40:0x00ce, B:41:0x00dc, B:43:0x00ea, B:44:0x00ec, B:46:0x00f0, B:48:0x00f4, B:50:0x00fa, B:53:0x0102, B:57:0x0120, B:63:0x012c, B:123:0x0246, B:124:0x024b, B:126:0x024d, B:128:0x026a, B:130:0x0276, B:132:0x02ad, B:138:0x031f, B:161:0x0376, B:162:0x038e, B:163:0x03ab, B:165:0x03b3, B:166:0x03ba, B:167:0x03e1, B:170:0x03e4, B:172:0x0412, B:173:0x0424, B:142:0x032e, B:146:0x033d, B:150:0x034c, B:154:0x035b, B:159:0x036c, B:160:0x0370, B:131:0x02aa, B:175:0x0426, B:176:0x042b, B:65:0x0136, B:67:0x013a, B:72:0x014d, B:98:0x01d8, B:100:0x01db, B:102:0x01df, B:76:0x0165, B:77:0x0170, B:82:0x0181, B:86:0x0194, B:90:0x01a4, B:91:0x01ac, B:95:0x01b8, B:96:0x01cb, B:106:0x01e8, B:107:0x01f7, B:113:0x021d, B:119:0x022d, B:116:0x0223, B:118:0x022b, B:110:0x0215, B:112:0x021b, B:120:0x0232, B:121:0x023b, B:178:0x042d, B:179:0x0432, B:181:0x0434, B:182:0x0439), top: B:186:0x0009, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:128:0x026a A[Catch: all -> 0x0014, TryCatch #0 {all -> 0x0014, blocks: (B:4:0x0009, B:6:0x000d, B:7:0x0012, B:11:0x0017, B:13:0x001f, B:14:0x0024, B:16:0x0026, B:18:0x0030, B:19:0x0035, B:21:0x0037, B:23:0x003d, B:24:0x0042, B:26:0x0044, B:28:0x0052, B:29:0x0063, B:31:0x0071, B:32:0x0082, B:34:0x0090, B:35:0x00a1, B:37:0x00af, B:38:0x00c0, B:40:0x00ce, B:41:0x00dc, B:43:0x00ea, B:44:0x00ec, B:46:0x00f0, B:48:0x00f4, B:50:0x00fa, B:53:0x0102, B:57:0x0120, B:63:0x012c, B:123:0x0246, B:124:0x024b, B:126:0x024d, B:128:0x026a, B:130:0x0276, B:132:0x02ad, B:138:0x031f, B:161:0x0376, B:162:0x038e, B:163:0x03ab, B:165:0x03b3, B:166:0x03ba, B:167:0x03e1, B:170:0x03e4, B:172:0x0412, B:173:0x0424, B:142:0x032e, B:146:0x033d, B:150:0x034c, B:154:0x035b, B:159:0x036c, B:160:0x0370, B:131:0x02aa, B:175:0x0426, B:176:0x042b, B:65:0x0136, B:67:0x013a, B:72:0x014d, B:98:0x01d8, B:100:0x01db, B:102:0x01df, B:76:0x0165, B:77:0x0170, B:82:0x0181, B:86:0x0194, B:90:0x01a4, B:91:0x01ac, B:95:0x01b8, B:96:0x01cb, B:106:0x01e8, B:107:0x01f7, B:113:0x021d, B:119:0x022d, B:116:0x0223, B:118:0x022b, B:110:0x0215, B:112:0x021b, B:120:0x0232, B:121:0x023b, B:178:0x042d, B:179:0x0432, B:181:0x0434, B:182:0x0439), top: B:186:0x0009, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:130:0x0276 A[Catch: all -> 0x0014, TryCatch #0 {all -> 0x0014, blocks: (B:4:0x0009, B:6:0x000d, B:7:0x0012, B:11:0x0017, B:13:0x001f, B:14:0x0024, B:16:0x0026, B:18:0x0030, B:19:0x0035, B:21:0x0037, B:23:0x003d, B:24:0x0042, B:26:0x0044, B:28:0x0052, B:29:0x0063, B:31:0x0071, B:32:0x0082, B:34:0x0090, B:35:0x00a1, B:37:0x00af, B:38:0x00c0, B:40:0x00ce, B:41:0x00dc, B:43:0x00ea, B:44:0x00ec, B:46:0x00f0, B:48:0x00f4, B:50:0x00fa, B:53:0x0102, B:57:0x0120, B:63:0x012c, B:123:0x0246, B:124:0x024b, B:126:0x024d, B:128:0x026a, B:130:0x0276, B:132:0x02ad, B:138:0x031f, B:161:0x0376, B:162:0x038e, B:163:0x03ab, B:165:0x03b3, B:166:0x03ba, B:167:0x03e1, B:170:0x03e4, B:172:0x0412, B:173:0x0424, B:142:0x032e, B:146:0x033d, B:150:0x034c, B:154:0x035b, B:159:0x036c, B:160:0x0370, B:131:0x02aa, B:175:0x0426, B:176:0x042b, B:65:0x0136, B:67:0x013a, B:72:0x014d, B:98:0x01d8, B:100:0x01db, B:102:0x01df, B:76:0x0165, B:77:0x0170, B:82:0x0181, B:86:0x0194, B:90:0x01a4, B:91:0x01ac, B:95:0x01b8, B:96:0x01cb, B:106:0x01e8, B:107:0x01f7, B:113:0x021d, B:119:0x022d, B:116:0x0223, B:118:0x022b, B:110:0x0215, B:112:0x021b, B:120:0x0232, B:121:0x023b, B:178:0x042d, B:179:0x0432, B:181:0x0434, B:182:0x0439), top: B:186:0x0009, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:131:0x02aa A[Catch: all -> 0x0014, TryCatch #0 {all -> 0x0014, blocks: (B:4:0x0009, B:6:0x000d, B:7:0x0012, B:11:0x0017, B:13:0x001f, B:14:0x0024, B:16:0x0026, B:18:0x0030, B:19:0x0035, B:21:0x0037, B:23:0x003d, B:24:0x0042, B:26:0x0044, B:28:0x0052, B:29:0x0063, B:31:0x0071, B:32:0x0082, B:34:0x0090, B:35:0x00a1, B:37:0x00af, B:38:0x00c0, B:40:0x00ce, B:41:0x00dc, B:43:0x00ea, B:44:0x00ec, B:46:0x00f0, B:48:0x00f4, B:50:0x00fa, B:53:0x0102, B:57:0x0120, B:63:0x012c, B:123:0x0246, B:124:0x024b, B:126:0x024d, B:128:0x026a, B:130:0x0276, B:132:0x02ad, B:138:0x031f, B:161:0x0376, B:162:0x038e, B:163:0x03ab, B:165:0x03b3, B:166:0x03ba, B:167:0x03e1, B:170:0x03e4, B:172:0x0412, B:173:0x0424, B:142:0x032e, B:146:0x033d, B:150:0x034c, B:154:0x035b, B:159:0x036c, B:160:0x0370, B:131:0x02aa, B:175:0x0426, B:176:0x042b, B:65:0x0136, B:67:0x013a, B:72:0x014d, B:98:0x01d8, B:100:0x01db, B:102:0x01df, B:76:0x0165, B:77:0x0170, B:82:0x0181, B:86:0x0194, B:90:0x01a4, B:91:0x01ac, B:95:0x01b8, B:96:0x01cb, B:106:0x01e8, B:107:0x01f7, B:113:0x021d, B:119:0x022d, B:116:0x0223, B:118:0x022b, B:110:0x0215, B:112:0x021b, B:120:0x0232, B:121:0x023b, B:178:0x042d, B:179:0x0432, B:181:0x0434, B:182:0x0439), top: B:186:0x0009, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:136:0x0317  */
    /* JADX WARN: Code duplicated, block: B:138:0x031f A[Catch: all -> 0x0014, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0014, blocks: (B:4:0x0009, B:6:0x000d, B:7:0x0012, B:11:0x0017, B:13:0x001f, B:14:0x0024, B:16:0x0026, B:18:0x0030, B:19:0x0035, B:21:0x0037, B:23:0x003d, B:24:0x0042, B:26:0x0044, B:28:0x0052, B:29:0x0063, B:31:0x0071, B:32:0x0082, B:34:0x0090, B:35:0x00a1, B:37:0x00af, B:38:0x00c0, B:40:0x00ce, B:41:0x00dc, B:43:0x00ea, B:44:0x00ec, B:46:0x00f0, B:48:0x00f4, B:50:0x00fa, B:53:0x0102, B:57:0x0120, B:63:0x012c, B:123:0x0246, B:124:0x024b, B:126:0x024d, B:128:0x026a, B:130:0x0276, B:132:0x02ad, B:138:0x031f, B:161:0x0376, B:162:0x038e, B:163:0x03ab, B:165:0x03b3, B:166:0x03ba, B:167:0x03e1, B:170:0x03e4, B:172:0x0412, B:173:0x0424, B:142:0x032e, B:146:0x033d, B:150:0x034c, B:154:0x035b, B:159:0x036c, B:160:0x0370, B:131:0x02aa, B:175:0x0426, B:176:0x042b, B:65:0x0136, B:67:0x013a, B:72:0x014d, B:98:0x01d8, B:100:0x01db, B:102:0x01df, B:76:0x0165, B:77:0x0170, B:82:0x0181, B:86:0x0194, B:90:0x01a4, B:91:0x01ac, B:95:0x01b8, B:96:0x01cb, B:106:0x01e8, B:107:0x01f7, B:113:0x021d, B:119:0x022d, B:116:0x0223, B:118:0x022b, B:110:0x0215, B:112:0x021b, B:120:0x0232, B:121:0x023b, B:178:0x042d, B:179:0x0432, B:181:0x0434, B:182:0x0439), top: B:186:0x0009, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:140:0x0326  */
    /* JADX WARN: Code duplicated, block: B:142:0x032e A[Catch: all -> 0x0014, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0014, blocks: (B:4:0x0009, B:6:0x000d, B:7:0x0012, B:11:0x0017, B:13:0x001f, B:14:0x0024, B:16:0x0026, B:18:0x0030, B:19:0x0035, B:21:0x0037, B:23:0x003d, B:24:0x0042, B:26:0x0044, B:28:0x0052, B:29:0x0063, B:31:0x0071, B:32:0x0082, B:34:0x0090, B:35:0x00a1, B:37:0x00af, B:38:0x00c0, B:40:0x00ce, B:41:0x00dc, B:43:0x00ea, B:44:0x00ec, B:46:0x00f0, B:48:0x00f4, B:50:0x00fa, B:53:0x0102, B:57:0x0120, B:63:0x012c, B:123:0x0246, B:124:0x024b, B:126:0x024d, B:128:0x026a, B:130:0x0276, B:132:0x02ad, B:138:0x031f, B:161:0x0376, B:162:0x038e, B:163:0x03ab, B:165:0x03b3, B:166:0x03ba, B:167:0x03e1, B:170:0x03e4, B:172:0x0412, B:173:0x0424, B:142:0x032e, B:146:0x033d, B:150:0x034c, B:154:0x035b, B:159:0x036c, B:160:0x0370, B:131:0x02aa, B:175:0x0426, B:176:0x042b, B:65:0x0136, B:67:0x013a, B:72:0x014d, B:98:0x01d8, B:100:0x01db, B:102:0x01df, B:76:0x0165, B:77:0x0170, B:82:0x0181, B:86:0x0194, B:90:0x01a4, B:91:0x01ac, B:95:0x01b8, B:96:0x01cb, B:106:0x01e8, B:107:0x01f7, B:113:0x021d, B:119:0x022d, B:116:0x0223, B:118:0x022b, B:110:0x0215, B:112:0x021b, B:120:0x0232, B:121:0x023b, B:178:0x042d, B:179:0x0432, B:181:0x0434, B:182:0x0439), top: B:186:0x0009, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:144:0x0335  */
    /* JADX WARN: Code duplicated, block: B:146:0x033d A[Catch: all -> 0x0014, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0014, blocks: (B:4:0x0009, B:6:0x000d, B:7:0x0012, B:11:0x0017, B:13:0x001f, B:14:0x0024, B:16:0x0026, B:18:0x0030, B:19:0x0035, B:21:0x0037, B:23:0x003d, B:24:0x0042, B:26:0x0044, B:28:0x0052, B:29:0x0063, B:31:0x0071, B:32:0x0082, B:34:0x0090, B:35:0x00a1, B:37:0x00af, B:38:0x00c0, B:40:0x00ce, B:41:0x00dc, B:43:0x00ea, B:44:0x00ec, B:46:0x00f0, B:48:0x00f4, B:50:0x00fa, B:53:0x0102, B:57:0x0120, B:63:0x012c, B:123:0x0246, B:124:0x024b, B:126:0x024d, B:128:0x026a, B:130:0x0276, B:132:0x02ad, B:138:0x031f, B:161:0x0376, B:162:0x038e, B:163:0x03ab, B:165:0x03b3, B:166:0x03ba, B:167:0x03e1, B:170:0x03e4, B:172:0x0412, B:173:0x0424, B:142:0x032e, B:146:0x033d, B:150:0x034c, B:154:0x035b, B:159:0x036c, B:160:0x0370, B:131:0x02aa, B:175:0x0426, B:176:0x042b, B:65:0x0136, B:67:0x013a, B:72:0x014d, B:98:0x01d8, B:100:0x01db, B:102:0x01df, B:76:0x0165, B:77:0x0170, B:82:0x0181, B:86:0x0194, B:90:0x01a4, B:91:0x01ac, B:95:0x01b8, B:96:0x01cb, B:106:0x01e8, B:107:0x01f7, B:113:0x021d, B:119:0x022d, B:116:0x0223, B:118:0x022b, B:110:0x0215, B:112:0x021b, B:120:0x0232, B:121:0x023b, B:178:0x042d, B:179:0x0432, B:181:0x0434, B:182:0x0439), top: B:186:0x0009, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:148:0x0344  */
    /* JADX WARN: Code duplicated, block: B:150:0x034c A[Catch: all -> 0x0014, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0014, blocks: (B:4:0x0009, B:6:0x000d, B:7:0x0012, B:11:0x0017, B:13:0x001f, B:14:0x0024, B:16:0x0026, B:18:0x0030, B:19:0x0035, B:21:0x0037, B:23:0x003d, B:24:0x0042, B:26:0x0044, B:28:0x0052, B:29:0x0063, B:31:0x0071, B:32:0x0082, B:34:0x0090, B:35:0x00a1, B:37:0x00af, B:38:0x00c0, B:40:0x00ce, B:41:0x00dc, B:43:0x00ea, B:44:0x00ec, B:46:0x00f0, B:48:0x00f4, B:50:0x00fa, B:53:0x0102, B:57:0x0120, B:63:0x012c, B:123:0x0246, B:124:0x024b, B:126:0x024d, B:128:0x026a, B:130:0x0276, B:132:0x02ad, B:138:0x031f, B:161:0x0376, B:162:0x038e, B:163:0x03ab, B:165:0x03b3, B:166:0x03ba, B:167:0x03e1, B:170:0x03e4, B:172:0x0412, B:173:0x0424, B:142:0x032e, B:146:0x033d, B:150:0x034c, B:154:0x035b, B:159:0x036c, B:160:0x0370, B:131:0x02aa, B:175:0x0426, B:176:0x042b, B:65:0x0136, B:67:0x013a, B:72:0x014d, B:98:0x01d8, B:100:0x01db, B:102:0x01df, B:76:0x0165, B:77:0x0170, B:82:0x0181, B:86:0x0194, B:90:0x01a4, B:91:0x01ac, B:95:0x01b8, B:96:0x01cb, B:106:0x01e8, B:107:0x01f7, B:113:0x021d, B:119:0x022d, B:116:0x0223, B:118:0x022b, B:110:0x0215, B:112:0x021b, B:120:0x0232, B:121:0x023b, B:178:0x042d, B:179:0x0432, B:181:0x0434, B:182:0x0439), top: B:186:0x0009, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:152:0x0353  */
    /* JADX WARN: Code duplicated, block: B:154:0x035b A[Catch: all -> 0x0014, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0014, blocks: (B:4:0x0009, B:6:0x000d, B:7:0x0012, B:11:0x0017, B:13:0x001f, B:14:0x0024, B:16:0x0026, B:18:0x0030, B:19:0x0035, B:21:0x0037, B:23:0x003d, B:24:0x0042, B:26:0x0044, B:28:0x0052, B:29:0x0063, B:31:0x0071, B:32:0x0082, B:34:0x0090, B:35:0x00a1, B:37:0x00af, B:38:0x00c0, B:40:0x00ce, B:41:0x00dc, B:43:0x00ea, B:44:0x00ec, B:46:0x00f0, B:48:0x00f4, B:50:0x00fa, B:53:0x0102, B:57:0x0120, B:63:0x012c, B:123:0x0246, B:124:0x024b, B:126:0x024d, B:128:0x026a, B:130:0x0276, B:132:0x02ad, B:138:0x031f, B:161:0x0376, B:162:0x038e, B:163:0x03ab, B:165:0x03b3, B:166:0x03ba, B:167:0x03e1, B:170:0x03e4, B:172:0x0412, B:173:0x0424, B:142:0x032e, B:146:0x033d, B:150:0x034c, B:154:0x035b, B:159:0x036c, B:160:0x0370, B:131:0x02aa, B:175:0x0426, B:176:0x042b, B:65:0x0136, B:67:0x013a, B:72:0x014d, B:98:0x01d8, B:100:0x01db, B:102:0x01df, B:76:0x0165, B:77:0x0170, B:82:0x0181, B:86:0x0194, B:90:0x01a4, B:91:0x01ac, B:95:0x01b8, B:96:0x01cb, B:106:0x01e8, B:107:0x01f7, B:113:0x021d, B:119:0x022d, B:116:0x0223, B:118:0x022b, B:110:0x0215, B:112:0x021b, B:120:0x0232, B:121:0x023b, B:178:0x042d, B:179:0x0432, B:181:0x0434, B:182:0x0439), top: B:186:0x0009, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:156:0x0362  */
    /* JADX WARN: Code duplicated, block: B:158:0x036a  */
    /* JADX WARN: Code duplicated, block: B:160:0x0370 A[Catch: all -> 0x0014, TryCatch #0 {all -> 0x0014, blocks: (B:4:0x0009, B:6:0x000d, B:7:0x0012, B:11:0x0017, B:13:0x001f, B:14:0x0024, B:16:0x0026, B:18:0x0030, B:19:0x0035, B:21:0x0037, B:23:0x003d, B:24:0x0042, B:26:0x0044, B:28:0x0052, B:29:0x0063, B:31:0x0071, B:32:0x0082, B:34:0x0090, B:35:0x00a1, B:37:0x00af, B:38:0x00c0, B:40:0x00ce, B:41:0x00dc, B:43:0x00ea, B:44:0x00ec, B:46:0x00f0, B:48:0x00f4, B:50:0x00fa, B:53:0x0102, B:57:0x0120, B:63:0x012c, B:123:0x0246, B:124:0x024b, B:126:0x024d, B:128:0x026a, B:130:0x0276, B:132:0x02ad, B:138:0x031f, B:161:0x0376, B:162:0x038e, B:163:0x03ab, B:165:0x03b3, B:166:0x03ba, B:167:0x03e1, B:170:0x03e4, B:172:0x0412, B:173:0x0424, B:142:0x032e, B:146:0x033d, B:150:0x034c, B:154:0x035b, B:159:0x036c, B:160:0x0370, B:131:0x02aa, B:175:0x0426, B:176:0x042b, B:65:0x0136, B:67:0x013a, B:72:0x014d, B:98:0x01d8, B:100:0x01db, B:102:0x01df, B:76:0x0165, B:77:0x0170, B:82:0x0181, B:86:0x0194, B:90:0x01a4, B:91:0x01ac, B:95:0x01b8, B:96:0x01cb, B:106:0x01e8, B:107:0x01f7, B:113:0x021d, B:119:0x022d, B:116:0x0223, B:118:0x022b, B:110:0x0215, B:112:0x021b, B:120:0x0232, B:121:0x023b, B:178:0x042d, B:179:0x0432, B:181:0x0434, B:182:0x0439), top: B:186:0x0009, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:165:0x03b3 A[Catch: all -> 0x0014, TryCatch #0 {all -> 0x0014, blocks: (B:4:0x0009, B:6:0x000d, B:7:0x0012, B:11:0x0017, B:13:0x001f, B:14:0x0024, B:16:0x0026, B:18:0x0030, B:19:0x0035, B:21:0x0037, B:23:0x003d, B:24:0x0042, B:26:0x0044, B:28:0x0052, B:29:0x0063, B:31:0x0071, B:32:0x0082, B:34:0x0090, B:35:0x00a1, B:37:0x00af, B:38:0x00c0, B:40:0x00ce, B:41:0x00dc, B:43:0x00ea, B:44:0x00ec, B:46:0x00f0, B:48:0x00f4, B:50:0x00fa, B:53:0x0102, B:57:0x0120, B:63:0x012c, B:123:0x0246, B:124:0x024b, B:126:0x024d, B:128:0x026a, B:130:0x0276, B:132:0x02ad, B:138:0x031f, B:161:0x0376, B:162:0x038e, B:163:0x03ab, B:165:0x03b3, B:166:0x03ba, B:167:0x03e1, B:170:0x03e4, B:172:0x0412, B:173:0x0424, B:142:0x032e, B:146:0x033d, B:150:0x034c, B:154:0x035b, B:159:0x036c, B:160:0x0370, B:131:0x02aa, B:175:0x0426, B:176:0x042b, B:65:0x0136, B:67:0x013a, B:72:0x014d, B:98:0x01d8, B:100:0x01db, B:102:0x01df, B:76:0x0165, B:77:0x0170, B:82:0x0181, B:86:0x0194, B:90:0x01a4, B:91:0x01ac, B:95:0x01b8, B:96:0x01cb, B:106:0x01e8, B:107:0x01f7, B:113:0x021d, B:119:0x022d, B:116:0x0223, B:118:0x022b, B:110:0x0215, B:112:0x021b, B:120:0x0232, B:121:0x023b, B:178:0x042d, B:179:0x0432, B:181:0x0434, B:182:0x0439), top: B:186:0x0009, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:175:0x0426 A[Catch: all -> 0x0014, TryCatch #0 {all -> 0x0014, blocks: (B:4:0x0009, B:6:0x000d, B:7:0x0012, B:11:0x0017, B:13:0x001f, B:14:0x0024, B:16:0x0026, B:18:0x0030, B:19:0x0035, B:21:0x0037, B:23:0x003d, B:24:0x0042, B:26:0x0044, B:28:0x0052, B:29:0x0063, B:31:0x0071, B:32:0x0082, B:34:0x0090, B:35:0x00a1, B:37:0x00af, B:38:0x00c0, B:40:0x00ce, B:41:0x00dc, B:43:0x00ea, B:44:0x00ec, B:46:0x00f0, B:48:0x00f4, B:50:0x00fa, B:53:0x0102, B:57:0x0120, B:63:0x012c, B:123:0x0246, B:124:0x024b, B:126:0x024d, B:128:0x026a, B:130:0x0276, B:132:0x02ad, B:138:0x031f, B:161:0x0376, B:162:0x038e, B:163:0x03ab, B:165:0x03b3, B:166:0x03ba, B:167:0x03e1, B:170:0x03e4, B:172:0x0412, B:173:0x0424, B:142:0x032e, B:146:0x033d, B:150:0x034c, B:154:0x035b, B:159:0x036c, B:160:0x0370, B:131:0x02aa, B:175:0x0426, B:176:0x042b, B:65:0x0136, B:67:0x013a, B:72:0x014d, B:98:0x01d8, B:100:0x01db, B:102:0x01df, B:76:0x0165, B:77:0x0170, B:82:0x0181, B:86:0x0194, B:90:0x01a4, B:91:0x01ac, B:95:0x01b8, B:96:0x01cb, B:106:0x01e8, B:107:0x01f7, B:113:0x021d, B:119:0x022d, B:116:0x0223, B:118:0x022b, B:110:0x0215, B:112:0x021b, B:120:0x0232, B:121:0x023b, B:178:0x042d, B:179:0x0432, B:181:0x0434, B:182:0x0439), top: B:186:0x0009, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x01cb A[Catch: all -> 0x0014, TryCatch #0 {all -> 0x0014, blocks: (B:4:0x0009, B:6:0x000d, B:7:0x0012, B:11:0x0017, B:13:0x001f, B:14:0x0024, B:16:0x0026, B:18:0x0030, B:19:0x0035, B:21:0x0037, B:23:0x003d, B:24:0x0042, B:26:0x0044, B:28:0x0052, B:29:0x0063, B:31:0x0071, B:32:0x0082, B:34:0x0090, B:35:0x00a1, B:37:0x00af, B:38:0x00c0, B:40:0x00ce, B:41:0x00dc, B:43:0x00ea, B:44:0x00ec, B:46:0x00f0, B:48:0x00f4, B:50:0x00fa, B:53:0x0102, B:57:0x0120, B:63:0x012c, B:123:0x0246, B:124:0x024b, B:126:0x024d, B:128:0x026a, B:130:0x0276, B:132:0x02ad, B:138:0x031f, B:161:0x0376, B:162:0x038e, B:163:0x03ab, B:165:0x03b3, B:166:0x03ba, B:167:0x03e1, B:170:0x03e4, B:172:0x0412, B:173:0x0424, B:142:0x032e, B:146:0x033d, B:150:0x034c, B:154:0x035b, B:159:0x036c, B:160:0x0370, B:131:0x02aa, B:175:0x0426, B:176:0x042b, B:65:0x0136, B:67:0x013a, B:72:0x014d, B:98:0x01d8, B:100:0x01db, B:102:0x01df, B:76:0x0165, B:77:0x0170, B:82:0x0181, B:86:0x0194, B:90:0x01a4, B:91:0x01ac, B:95:0x01b8, B:96:0x01cb, B:106:0x01e8, B:107:0x01f7, B:113:0x021d, B:119:0x022d, B:116:0x0223, B:118:0x022b, B:110:0x0215, B:112:0x021b, B:120:0x0232, B:121:0x023b, B:178:0x042d, B:179:0x0432, B:181:0x0434, B:182:0x0439), top: B:186:0x0009, inners: #1 }] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: h */
    public final void m49737h(Map map) {
        int[] iArr;
        int iM854e;
        int iM854e2;
        ViewParent parent;
        ViewGroup viewGroup;
        PopupWindow popupWindow;
        RelativeLayout.LayoutParams layoutParams;
        String str;
        int i10;
        int i11;
        nj0 nj0Var;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        synchronized (this.f48367k) {
            try {
                Activity activity = this.f48369m;
                if (activity == null) {
                    m52843b("Not an activity context. Cannot resize.");
                    return;
                }
                sv0 sv0Var = this.f48368l;
                if (sv0Var.mo53638b() == null) {
                    m52843b("Webview is not yet available, size is not set.");
                    return;
                }
                if (sv0Var.mo53638b().m50097g()) {
                    m52843b("Is interstitial. Cannot resize an interstitial.");
                    return;
                }
                if (sv0Var.mo54437m0()) {
                    m52843b("Cannot resize an expanded banner.");
                    return;
                }
                if (!TextUtils.isEmpty((CharSequence) map.get("width"))) {
                    C19070s.m92441g();
                    this.f48366j = C21148d2.m98841s((String) map.get("width"));
                }
                if (!TextUtils.isEmpty((CharSequence) map.get("height"))) {
                    C19070s.m92441g();
                    this.f48363g = C21148d2.m98841s((String) map.get("height"));
                }
                if (!TextUtils.isEmpty((CharSequence) map.get("offsetX"))) {
                    C19070s.m92441g();
                    this.f48364h = C21148d2.m98841s((String) map.get("offsetX"));
                }
                if (!TextUtils.isEmpty((CharSequence) map.get("offsetY"))) {
                    C19070s.m92441g();
                    this.f48365i = C21148d2.m98841s((String) map.get("offsetY"));
                }
                if (!TextUtils.isEmpty((CharSequence) map.get("allowOffscreen"))) {
                    this.f48360d = Boolean.parseBoolean((String) map.get("allowOffscreen"));
                }
                String str2 = (String) map.get("customClosePosition");
                if (!TextUtils.isEmpty(str2)) {
                    this.f48359c = str2;
                }
                if (this.f48366j < 0 || this.f48363g < 0) {
                    m52843b("Invalid width and height options. Cannot resize.");
                    return;
                }
                Window window = activity.getWindow();
                if (window != null && window.getDecorView() != null) {
                    C19070s.m92441g();
                    int[] iArrM98798B = C21148d2.m98798B(activity);
                    C19070s.m92441g();
                    int[] iArrM98845w = C21148d2.m98845w(activity);
                    int i18 = iArrM98798B[0];
                    int i19 = iArrM98798B[1];
                    int i20 = this.f48366j;
                    if (i20 < 50 || i20 > i18) {
                        int i21 = C21183m1.f102850b;
                        C0195o.m907f("Width is too small or too large.");
                    } else {
                        int i22 = this.f48363g;
                        if (i22 < 50 || i22 > i19) {
                            int i23 = C21183m1.f102850b;
                            C0195o.m907f("Height is too small or too large.");
                        } else {
                            if (i22 != i19 || i20 != i18) {
                                boolean z10 = this.f48360d;
                                if (z10) {
                                    String str3 = this.f48359c;
                                    switch (str3) {
                                        case "center":
                                            i14 = ((this.f48361e + this.f48364h) + (i20 >> 1)) - 25;
                                            i15 = ((this.f48362f + this.f48365i) + (i22 >> 1)) - 25;
                                            i12 = i14;
                                            i16 = i15;
                                            break;
                                        case "top-left":
                                            i12 = this.f48361e + this.f48364h;
                                            i13 = this.f48362f;
                                        case "bottom-left":
                                            i14 = this.f48361e + this.f48364h;
                                            i17 = this.f48362f;
                                            i15 = ((i17 + this.f48365i) + i22) - 50;
                                            i12 = i14;
                                            i16 = i15;
                                            break;
                                        case "bottom-right":
                                            i14 = ((this.f48361e + this.f48364h) + i20) - 50;
                                            i17 = this.f48362f;
                                            i15 = ((i17 + this.f48365i) + i22) - 50;
                                            i12 = i14;
                                            i16 = i15;
                                            break;
                                        case "bottom-center":
                                            i14 = ((this.f48361e + this.f48364h) + (i20 >> 1)) - 25;
                                            i17 = this.f48362f;
                                            i15 = ((i17 + this.f48365i) + i22) - 50;
                                            i12 = i14;
                                            i16 = i15;
                                            break;
                                        case "top-center":
                                            i12 = ((this.f48361e + this.f48364h) + (i20 >> 1)) - 25;
                                            i16 = this.f48362f + this.f48365i;
                                            break;
                                        default:
                                            if (str3.equals("center")) {
                                                i14 = ((this.f48361e + this.f48364h) + (i20 >> 1)) - 25;
                                                i15 = ((this.f48362f + this.f48365i) + (i22 >> 1)) - 25;
                                                i12 = i14;
                                                i16 = i15;
                                                break;
                                            }
                                            i12 = ((this.f48361e + this.f48364h) + i20) - 50;
                                            i13 = this.f48362f;
                                            i16 = i13 + this.f48365i;
                                            break;
                                    }
                                    if (i12 < 0 || i12 + 50 > i18 || i16 < iArrM98845w[0] || i16 + 50 > iArrM98845w[1]) {
                                    }
                                    if (iArr == null) {
                                        m52843b("Resize location out of screen or close button is not visible.");
                                        return;
                                    }
                                    C19466x.m93622a();
                                    iM854e = C0186f.m854e(activity, this.f48366j);
                                    C19466x.m93622a();
                                    iM854e2 = C0186f.m854e(activity, this.f48363g);
                                    parent = ((View) sv0Var).getParent();
                                    if (!(parent instanceof ViewGroup)) {
                                        m52843b("Webview is detached, probably in the middle of a resize or expand.");
                                        return;
                                    }
                                    viewGroup = (ViewGroup) parent;
                                    viewGroup.removeView((View) sv0Var);
                                    popupWindow = this.f48374r;
                                    if (popupWindow == null) {
                                        this.f48376t = viewGroup;
                                        C19070s.m92441g();
                                        ((View) sv0Var).setDrawingCacheEnabled(true);
                                        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((View) sv0Var).getDrawingCache());
                                        ((View) sv0Var).setDrawingCacheEnabled(false);
                                        ImageView imageView = new ImageView(activity);
                                        this.f48371o = imageView;
                                        imageView.setImageBitmap(bitmapCreateBitmap);
                                        this.f48370n = sv0Var.mo53638b();
                                        this.f48376t.addView(this.f48371o);
                                    } else {
                                        popupWindow.dismiss();
                                    }
                                    RelativeLayout relativeLayout = new RelativeLayout(activity);
                                    this.f48375s = relativeLayout;
                                    relativeLayout.setBackgroundColor(0);
                                    this.f48375s.setLayoutParams(new ViewGroup.LayoutParams(iM854e, iM854e2));
                                    C19070s.m92441g();
                                    PopupWindow popupWindow2 = new PopupWindow((View) this.f48375s, iM854e, iM854e2, false);
                                    this.f48374r = popupWindow2;
                                    popupWindow2.setOutsideTouchable(false);
                                    this.f48374r.setTouchable(true);
                                    this.f48374r.setClippingEnabled(!this.f48360d);
                                    this.f48375s.addView((View) sv0Var, -1, -1);
                                    this.f48372p = new LinearLayout(activity);
                                    C19466x.m93622a();
                                    int iM854e3 = C0186f.m854e(activity, 50);
                                    C19466x.m93622a();
                                    layoutParams = new RelativeLayout.LayoutParams(iM854e3, C0186f.m854e(activity, 50));
                                    str = this.f48359c;
                                    switch (str.hashCode()) {
                                        case -1364013995:
                                            if (!str.equals("center")) {
                                                layoutParams.addRule(10);
                                                layoutParams.addRule(11);
                                            } else {
                                                layoutParams.addRule(13);
                                            }
                                            break;
                                        case -1012429441:
                                            if (!str.equals("top-left")) {
                                                layoutParams.addRule(10);
                                                layoutParams.addRule(11);
                                            } else {
                                                layoutParams.addRule(10);
                                                layoutParams.addRule(9);
                                            }
                                            break;
                                        case -655373719:
                                            if (!str.equals("bottom-left")) {
                                                layoutParams.addRule(10);
                                                layoutParams.addRule(11);
                                            } else {
                                                layoutParams.addRule(12);
                                                layoutParams.addRule(9);
                                            }
                                            break;
                                        case 1163912186:
                                            if (!str.equals("bottom-right")) {
                                                layoutParams.addRule(10);
                                                layoutParams.addRule(11);
                                            } else {
                                                layoutParams.addRule(12);
                                                layoutParams.addRule(11);
                                            }
                                            break;
                                        case 1288627767:
                                            if (!str.equals("bottom-center")) {
                                                layoutParams.addRule(10);
                                                layoutParams.addRule(11);
                                            } else {
                                                layoutParams.addRule(12);
                                                layoutParams.addRule(14);
                                            }
                                            break;
                                        case 1755462605:
                                            if (!str.equals("top-center")) {
                                                layoutParams.addRule(10);
                                                layoutParams.addRule(11);
                                            } else {
                                                layoutParams.addRule(10);
                                                layoutParams.addRule(14);
                                            }
                                            break;
                                        default:
                                            layoutParams.addRule(10);
                                            layoutParams.addRule(11);
                                            break;
                                    }
                                    this.f48372p.setOnClickListener(new ej0(this));
                                    this.f48372p.setContentDescription("Close button");
                                    this.f48375s.addView(this.f48372p, layoutParams);
                                    try {
                                        PopupWindow popupWindow3 = this.f48374r;
                                        View decorView = window.getDecorView();
                                        C19466x.m93622a();
                                        int iM854e4 = C0186f.m854e(activity, iArr[0]);
                                        C19466x.m93622a();
                                        popupWindow3.showAtLocation(decorView, 0, iM854e4, C0186f.m854e(activity, iArr[1]));
                                        i10 = iArr[0];
                                        i11 = iArr[1];
                                        nj0Var = this.f48373q;
                                        if (nj0Var != null) {
                                            nj0Var.mo53488a(i10, i11, this.f48366j, this.f48363g);
                                        }
                                        this.f48368l.mo54456y0(gy0.m50093c(iM854e, iM854e2));
                                        int i24 = iArr[0];
                                        int i25 = iArr[1];
                                        C19070s.m92441g();
                                        m52845d(i24, i25 - C21148d2.m98845w(this.f48369m)[0], this.f48366j, this.f48363g);
                                        m52847f("resized");
                                        return;
                                    } catch (RuntimeException e10) {
                                        String message = e10.getMessage();
                                        StringBuilder sb2 = new StringBuilder(String.valueOf(message).length() + 26);
                                        sb2.append("Cannot show popup window: ");
                                        sb2.append(message);
                                        m52843b(sb2.toString());
                                        RelativeLayout relativeLayout2 = this.f48375s;
                                        sv0 sv0Var2 = this.f48368l;
                                        relativeLayout2.removeView((View) sv0Var2);
                                        ViewGroup viewGroup2 = this.f48376t;
                                        if (viewGroup2 != null) {
                                            viewGroup2.removeView(this.f48371o);
                                            this.f48376t.addView((View) sv0Var2);
                                            sv0Var2.mo54456y0(this.f48370n);
                                        }
                                        return;
                                    }
                                }
                                if (z10) {
                                    iArr = new int[]{this.f48361e + this.f48364h, this.f48362f + this.f48365i};
                                } else {
                                    C19070s.m92441g();
                                    int[] iArrM98798B2 = C21148d2.m98798B(activity);
                                    C19070s.m92441g();
                                    int[] iArrM98845w2 = C21148d2.m98845w(activity);
                                    int i26 = iArrM98798B2[0];
                                    int i27 = this.f48361e + this.f48364h;
                                    int i28 = this.f48362f + this.f48365i;
                                    if (i27 < 0) {
                                        i27 = 0;
                                    } else {
                                        int i29 = this.f48366j;
                                        if (i27 + i29 > i26) {
                                            i27 = i26 - i29;
                                        }
                                    }
                                    int i30 = iArrM98845w2[0];
                                    if (i28 < i30) {
                                        i28 = i30;
                                    } else {
                                        int i31 = this.f48363g;
                                        int i32 = i28 + i31;
                                        int i33 = iArrM98845w2[1];
                                        if (i32 > i33) {
                                            i28 = i33 - i31;
                                        }
                                    }
                                    iArr = new int[]{i27, i28};
                                }
                                if (iArr == null) {
                                    m52843b("Resize location out of screen or close button is not visible.");
                                    return;
                                }
                                C19466x.m93622a();
                                iM854e = C0186f.m854e(activity, this.f48366j);
                                C19466x.m93622a();
                                iM854e2 = C0186f.m854e(activity, this.f48363g);
                                parent = ((View) sv0Var).getParent();
                                if (!(parent instanceof ViewGroup)) {
                                    m52843b("Webview is detached, probably in the middle of a resize or expand.");
                                    return;
                                }
                                viewGroup = (ViewGroup) parent;
                                viewGroup.removeView((View) sv0Var);
                                popupWindow = this.f48374r;
                                if (popupWindow == null) {
                                    this.f48376t = viewGroup;
                                    C19070s.m92441g();
                                    ((View) sv0Var).setDrawingCacheEnabled(true);
                                    Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(((View) sv0Var).getDrawingCache());
                                    ((View) sv0Var).setDrawingCacheEnabled(false);
                                    ImageView imageView2 = new ImageView(activity);
                                    this.f48371o = imageView2;
                                    imageView2.setImageBitmap(bitmapCreateBitmap2);
                                    this.f48370n = sv0Var.mo53638b();
                                    this.f48376t.addView(this.f48371o);
                                } else {
                                    popupWindow.dismiss();
                                }
                                RelativeLayout relativeLayout3 = new RelativeLayout(activity);
                                this.f48375s = relativeLayout3;
                                relativeLayout3.setBackgroundColor(0);
                                this.f48375s.setLayoutParams(new ViewGroup.LayoutParams(iM854e, iM854e2));
                                C19070s.m92441g();
                                PopupWindow popupWindow4 = new PopupWindow((View) this.f48375s, iM854e, iM854e2, false);
                                this.f48374r = popupWindow4;
                                popupWindow4.setOutsideTouchable(false);
                                this.f48374r.setTouchable(true);
                                this.f48374r.setClippingEnabled(!this.f48360d);
                                this.f48375s.addView((View) sv0Var, -1, -1);
                                this.f48372p = new LinearLayout(activity);
                                C19466x.m93622a();
                                int iM854e5 = C0186f.m854e(activity, 50);
                                C19466x.m93622a();
                                layoutParams = new RelativeLayout.LayoutParams(iM854e5, C0186f.m854e(activity, 50));
                                str = this.f48359c;
                                switch (str.hashCode()) {
                                    case -1364013995:
                                        if (!str.equals("center")) {
                                            layoutParams.addRule(10);
                                            layoutParams.addRule(11);
                                        } else {
                                            layoutParams.addRule(13);
                                        }
                                        break;
                                    case -1012429441:
                                        if (!str.equals("top-left")) {
                                            layoutParams.addRule(10);
                                            layoutParams.addRule(11);
                                        } else {
                                            layoutParams.addRule(10);
                                            layoutParams.addRule(9);
                                        }
                                        break;
                                    case -655373719:
                                        if (!str.equals("bottom-left")) {
                                            layoutParams.addRule(10);
                                            layoutParams.addRule(11);
                                        } else {
                                            layoutParams.addRule(12);
                                            layoutParams.addRule(9);
                                        }
                                        break;
                                    case 1163912186:
                                        if (!str.equals("bottom-right")) {
                                            layoutParams.addRule(10);
                                            layoutParams.addRule(11);
                                        } else {
                                            layoutParams.addRule(12);
                                            layoutParams.addRule(11);
                                        }
                                        break;
                                    case 1288627767:
                                        if (!str.equals("bottom-center")) {
                                            layoutParams.addRule(10);
                                            layoutParams.addRule(11);
                                        } else {
                                            layoutParams.addRule(12);
                                            layoutParams.addRule(14);
                                        }
                                        break;
                                    case 1755462605:
                                        if (!str.equals("top-center")) {
                                            layoutParams.addRule(10);
                                            layoutParams.addRule(11);
                                        } else {
                                            layoutParams.addRule(10);
                                            layoutParams.addRule(14);
                                        }
                                        break;
                                    default:
                                        layoutParams.addRule(10);
                                        layoutParams.addRule(11);
                                        break;
                                }
                                this.f48372p.setOnClickListener(new ej0(this));
                                this.f48372p.setContentDescription("Close button");
                                this.f48375s.addView(this.f48372p, layoutParams);
                                PopupWindow popupWindow5 = this.f48374r;
                                View decorView2 = window.getDecorView();
                                C19466x.m93622a();
                                int iM854e6 = C0186f.m854e(activity, iArr[0]);
                                C19466x.m93622a();
                                popupWindow5.showAtLocation(decorView2, 0, iM854e6, C0186f.m854e(activity, iArr[1]));
                                i10 = iArr[0];
                                i11 = iArr[1];
                                nj0Var = this.f48373q;
                                if (nj0Var != null) {
                                    nj0Var.mo53488a(i10, i11, this.f48366j, this.f48363g);
                                }
                                this.f48368l.mo54456y0(gy0.m50093c(iM854e, iM854e2));
                                int i210 = iArr[0];
                                int i211 = iArr[1];
                                C19070s.m92441g();
                                m52845d(i210, i211 - C21148d2.m98845w(this.f48369m)[0], this.f48366j, this.f48363g);
                                m52847f("resized");
                                return;
                            }
                            int i34 = C21183m1.f102850b;
                            C0195o.m907f("Cannot resize to a full-screen ad.");
                        }
                    }
                    iArr = null;
                    if (iArr == null) {
                        m52843b("Resize location out of screen or close button is not visible.");
                        return;
                    }
                    C19466x.m93622a();
                    iM854e = C0186f.m854e(activity, this.f48366j);
                    C19466x.m93622a();
                    iM854e2 = C0186f.m854e(activity, this.f48363g);
                    parent = ((View) sv0Var).getParent();
                    if (!(parent instanceof ViewGroup)) {
                        m52843b("Webview is detached, probably in the middle of a resize or expand.");
                        return;
                    }
                    viewGroup = (ViewGroup) parent;
                    viewGroup.removeView((View) sv0Var);
                    popupWindow = this.f48374r;
                    if (popupWindow == null) {
                        this.f48376t = viewGroup;
                        C19070s.m92441g();
                        ((View) sv0Var).setDrawingCacheEnabled(true);
                        Bitmap bitmapCreateBitmap3 = Bitmap.createBitmap(((View) sv0Var).getDrawingCache());
                        ((View) sv0Var).setDrawingCacheEnabled(false);
                        ImageView imageView3 = new ImageView(activity);
                        this.f48371o = imageView3;
                        imageView3.setImageBitmap(bitmapCreateBitmap3);
                        this.f48370n = sv0Var.mo53638b();
                        this.f48376t.addView(this.f48371o);
                    } else {
                        popupWindow.dismiss();
                    }
                    RelativeLayout relativeLayout4 = new RelativeLayout(activity);
                    this.f48375s = relativeLayout4;
                    relativeLayout4.setBackgroundColor(0);
                    this.f48375s.setLayoutParams(new ViewGroup.LayoutParams(iM854e, iM854e2));
                    C19070s.m92441g();
                    PopupWindow popupWindow6 = new PopupWindow((View) this.f48375s, iM854e, iM854e2, false);
                    this.f48374r = popupWindow6;
                    popupWindow6.setOutsideTouchable(false);
                    this.f48374r.setTouchable(true);
                    this.f48374r.setClippingEnabled(!this.f48360d);
                    this.f48375s.addView((View) sv0Var, -1, -1);
                    this.f48372p = new LinearLayout(activity);
                    C19466x.m93622a();
                    int iM854e7 = C0186f.m854e(activity, 50);
                    C19466x.m93622a();
                    layoutParams = new RelativeLayout.LayoutParams(iM854e7, C0186f.m854e(activity, 50));
                    str = this.f48359c;
                    switch (str.hashCode()) {
                        case -1364013995:
                            if (!str.equals("center")) {
                                layoutParams.addRule(10);
                                layoutParams.addRule(11);
                            } else {
                                layoutParams.addRule(13);
                            }
                            break;
                        case -1012429441:
                            if (!str.equals("top-left")) {
                                layoutParams.addRule(10);
                                layoutParams.addRule(11);
                            } else {
                                layoutParams.addRule(10);
                                layoutParams.addRule(9);
                            }
                            break;
                        case -655373719:
                            if (!str.equals("bottom-left")) {
                                layoutParams.addRule(10);
                                layoutParams.addRule(11);
                            } else {
                                layoutParams.addRule(12);
                                layoutParams.addRule(9);
                            }
                            break;
                        case 1163912186:
                            if (!str.equals("bottom-right")) {
                                layoutParams.addRule(10);
                                layoutParams.addRule(11);
                            } else {
                                layoutParams.addRule(12);
                                layoutParams.addRule(11);
                            }
                            break;
                        case 1288627767:
                            if (!str.equals("bottom-center")) {
                                layoutParams.addRule(10);
                                layoutParams.addRule(11);
                            } else {
                                layoutParams.addRule(12);
                                layoutParams.addRule(14);
                            }
                            break;
                        case 1755462605:
                            if (!str.equals("top-center")) {
                                layoutParams.addRule(10);
                                layoutParams.addRule(11);
                            } else {
                                layoutParams.addRule(10);
                                layoutParams.addRule(14);
                            }
                            break;
                        default:
                            layoutParams.addRule(10);
                            layoutParams.addRule(11);
                            break;
                    }
                    this.f48372p.setOnClickListener(new ej0(this));
                    this.f48372p.setContentDescription("Close button");
                    this.f48375s.addView(this.f48372p, layoutParams);
                    PopupWindow popupWindow7 = this.f48374r;
                    View decorView3 = window.getDecorView();
                    C19466x.m93622a();
                    int iM854e8 = C0186f.m854e(activity, iArr[0]);
                    C19466x.m93622a();
                    popupWindow7.showAtLocation(decorView3, 0, iM854e8, C0186f.m854e(activity, iArr[1]));
                    i10 = iArr[0];
                    i11 = iArr[1];
                    nj0Var = this.f48373q;
                    if (nj0Var != null) {
                        nj0Var.mo53488a(i10, i11, this.f48366j, this.f48363g);
                    }
                    this.f48368l.mo54456y0(gy0.m50093c(iM854e, iM854e2));
                    int i212 = iArr[0];
                    int i213 = iArr[1];
                    C19070s.m92441g();
                    m52845d(i212, i213 - C21148d2.m98845w(this.f48369m)[0], this.f48366j, this.f48363g);
                    m52847f("resized");
                    return;
                }
                m52843b("Activity context is not ready, cannot get window or decor view.");
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m49738i(final boolean z10) {
        synchronized (this.f48367k) {
            try {
                if (this.f48374r != null) {
                    if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43414Dc)).booleanValue() || Looper.getMainLooper().getThread() == Thread.currentThread()) {
                        m49742m(z10);
                    } else {
                        kq0.f51522f.submit(new Runnable() { // from class: com.google.android.gms.internal.ads.fj0
                            @Override // java.lang.Runnable
                            public final /* synthetic */ void run() {
                                this.f47604a.m49742m(z10);
                            }
                        });
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m49739j(int i10, int i11, boolean z10) {
        synchronized (this.f48367k) {
            this.f48361e = i10;
            this.f48362f = i11;
        }
    }

    /* JADX INFO: renamed from: k */
    public final boolean m49740k() {
        boolean z10;
        synchronized (this.f48367k) {
            z10 = this.f48374r != null;
        }
        return z10;
    }

    /* JADX INFO: renamed from: l */
    public final void m49741l(int i10, int i11) {
        this.f48361e = i10;
        this.f48362f = i11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public final void m49742m(boolean z10) {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43431Ec)).booleanValue()) {
            this.f48375s.removeView((View) this.f48368l);
            this.f48374r.dismiss();
        } else {
            this.f48374r.dismiss();
            this.f48375s.removeView((View) this.f48368l);
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43448Fc)).booleanValue()) {
            View view = (View) this.f48368l;
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view);
            }
        }
        ViewGroup viewGroup = this.f48376t;
        if (viewGroup != null) {
            viewGroup.removeView(this.f48371o);
            boolean zBooleanValue = ((Boolean) C19327a0.m93451c().m58502d(b40.f43465Gc)).booleanValue();
            ViewGroup viewGroup2 = this.f48376t;
            if (zBooleanValue) {
                try {
                    sv0 sv0Var = this.f48368l;
                    viewGroup2.addView((View) sv0Var);
                    sv0Var.mo54456y0(this.f48370n);
                } catch (IllegalStateException e10) {
                    int i10 = C21183m1.f102850b;
                    C0195o.m905d("Unable to add webview back to view hierarchy.", e10);
                    C19070s.m92446l().m57511l(e10, "MraidCallResizeHandler.collapseInternal");
                }
            } else {
                sv0 sv0Var2 = this.f48368l;
                viewGroup2.addView((View) sv0Var2);
                sv0Var2.mo54456y0(this.f48370n);
            }
        }
        if (z10) {
            m52847f("default");
            nj0 nj0Var = this.f48373q;
            if (nj0Var != null) {
                nj0Var.mo53489p();
            }
        }
        this.f48374r = null;
        this.f48375s = null;
        this.f48376t = null;
        this.f48372p = null;
    }
}
