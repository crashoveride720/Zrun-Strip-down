package com.zijun.zrun.p266ui.device.card;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.Toolbar;
import bm.AbstractC1806m0;
import com.blankj.utilcode.util.C8190b;
import com.kongzue.dialogx.dialogs.PopTip;
import com.zijun.zrun.R;
import com.zijun.zrun.base.AbstractActivityC12349a;
import com.zijun.zrun.p266ui.device.card.CardPushActivity;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C15509j;
import p029b7.C1525f;
import p029b7.C1530k;
import p467lq.C15836a;
import p490n6.C16402c0;
import p508o6.C16666h;
import p580qg.AbstractC17682q;
import p580qg.C17668c;
import p580qg.C17676k;
import p580qg.C17680o;
import p580qg.C17683r;
import p580qg.EnumC17670e;
import p585ql.C17717a0;
import p585ql.C17762r;
import p732xg.C20171h;
import p732xg.C20173j;
import p739xn.C20221e0;
import p739xn.C20232n;
import p739xn.C20238t;
import p765yn.C20771a0;
import p765yn.C20796n;
import p765yn.C20803r;
import p789zl.C21289g;
import p789zl.C21312q0;

/* JADX INFO: loaded from: classes5.dex */
public final class CardPushActivity extends AbstractActivityC12349a<AbstractC1806m0> {

    /* JADX INFO: renamed from: l */
    public static final C12425a f70044l = new C12425a(null);

    /* JADX INFO: renamed from: h */
    public final int f70045h = 2;

    /* JADX INFO: renamed from: i */
    public final int f70046i = 100;

    /* JADX INFO: renamed from: j */
    public String f70047j = "";

    /* JADX INFO: renamed from: k */
    public int f70048k;

    /* JADX INFO: renamed from: K */
    public static void m67416K(CardPushActivity cardPushActivity, View view) {
        cardPushActivity.m67423S();
    }

    /* JADX INFO: renamed from: M */
    public static void m67417M(CardPushActivity cardPushActivity, View view) {
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.setType("image/*");
        cardPushActivity.startActivityForResult(intent, cardPushActivity.f70045h);
    }

    /* JADX INFO: renamed from: N */
    public final C17683r m67418N(Bitmap bitmap) {
        Integer numValueOf;
        Integer numValueOf2;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int[] iArr = new int[width * height];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        Hashtable hashtable = new Hashtable();
        hashtable.put(EnumC17670e.CHARACTER_SET, "UTF-8");
        EnumC17670e enumC17670e = EnumC17670e.TRY_HARDER;
        Boolean bool = Boolean.TRUE;
        hashtable.put(enumC17670e, bool);
        C17676k c17676k = new C17676k();
        c17676k.m86250e(hashtable);
        List<C20232n> listM97728o = C20803r.m97728o(C20238t.m95628a(iArr, Boolean.FALSE), C20238t.m95628a(m67421Q(iArr), bool));
        List listM97728o2 = C20803r.m97728o(0, 90, 180, 270);
        for (C20232n c20232n : listM97728o) {
            int[] iArr2 = (int[]) c20232n.m95606a();
            boolean zBooleanValue = ((Boolean) c20232n.m95607b()).booleanValue();
            Iterator it = listM97728o2.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                int[] iArrM67424T = iIntValue == 0 ? iArr2 : m67424T(iArr2, width, height, iIntValue);
                if (iIntValue == 90 || iIntValue == 270) {
                    numValueOf = Integer.valueOf(height);
                    numValueOf2 = Integer.valueOf(width);
                } else {
                    numValueOf = Integer.valueOf(width);
                    numValueOf2 = Integer.valueOf(height);
                }
                C20232n c20232nM95628a = C20238t.m95628a(numValueOf, numValueOf2);
                C17683r c17683rM67427W = m67427W(c17676k, iArrM67424T, ((Number) c20232nM95628a.m95606a()).intValue(), ((Number) c20232nM95628a.m95607b()).intValue());
                if (c17683rM67427W != null) {
                    C15836a.f84054a.m80962q(getTAG()).mo80953a("二维码识别成功: rotation=" + iIntValue + ", inverted=" + zBooleanValue + ", text=" + c17683rM67427W.m86259f(), new Object[0]);
                    return c17683rM67427W;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: O */
    public final void m67419O(String str) {
        Bitmap bitmapM86377b = C17717a0.m86377b(C17717a0.f90457a, str, 0, 0, 6, null);
        if (bitmapM86377b != null) {
            ImageView imageView = getMBind().f8366H;
            imageView.getClass();
            C16402c0.m82562a(imageView.getContext()).mo82643d(C1530k.m8114r(new C1525f.a(imageView.getContext()).m8040b(bitmapM86377b), imageView).m8039a());
        }
    }

    /* JADX INFO: renamed from: P */
    public final void m67420P(Intent intent) {
        if (intent != null) {
            C17683r c17683rM67425U = m67425U(intent.getData());
            if (c17683rM67425U == null) {
                PopTip.show(getString(R.string.qr_not_recognized)).iconError();
                return;
            }
            C21312q0 c21312q0 = C21312q0.f103238a;
            String strM86259f = c17683rM67425U.m86259f();
            strM86259f.getClass();
            C21312q0.a aVarM99313a = c21312q0.m99313a(strM86259f, this.f70048k, true);
            if (!(aVarM99313a instanceof C21312q0.a.b)) {
                if (aVarM99313a instanceof C21312q0.a.C21800a) {
                    PopTip.show(getString(((C21312q0.a.C21800a) aVarM99313a).m99324a())).iconError();
                    return;
                } else {
                    C16666h.m83504a();
                    return;
                }
            }
            String strM86259f2 = c17683rM67425U.m86259f();
            strM86259f2.getClass();
            this.f70047j = strM86259f2;
            C17717a0 c17717a0 = C17717a0.f90457a;
            int i10 = this.f70048k;
            String strM86259f3 = c17683rM67425U.m86259f();
            strM86259f3.getClass();
            c17717a0.m86381e(i10, strM86259f3);
            String strM86259f4 = c17683rM67425U.m86259f();
            strM86259f4.getClass();
            m67419O(strM86259f4);
            C20221e0 c20221e0 = C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: Q */
    public final int[] m67421Q(int[] iArr) {
        int length = iArr.length;
        int[] iArr2 = new int[length];
        for (int i10 = 0; i10 < length; i10++) {
            int i11 = iArr[i10];
            iArr2[i10] = ((~i11) & 16777215) | ((-16777216) & i11);
        }
        return iArr2;
    }

    /* JADX INFO: renamed from: R */
    public final void m67422R() {
        String strM86379c = C17717a0.f90457a.m86379c(this.f70048k);
        if (strM86379c == null || strM86379c.length() == 0) {
            return;
        }
        this.f70047j = strM86379c;
        m67419O(strM86379c);
    }

    /* JADX INFO: renamed from: S */
    public final void m67423S() {
        if (this.f70047j.length() <= 0) {
            PopTip.show(getString(R.string.card_please_select_qr)).iconError();
            return;
        }
        switch (this.f70048k) {
            case 2:
                C17762r.f90892k1.m86958a().m86913o3(1, 0, this.f70047j);
                break;
            case 3:
                C17762r.f90892k1.m86958a().m86913o3(1, 3, this.f70047j);
                break;
            case 4:
                C17762r.f90892k1.m86958a().m86913o3(0, 1, this.f70047j);
                break;
            case 5:
                C17762r.f90892k1.m86958a().m86913o3(0, 0, this.f70047j);
                break;
            case 6:
                C17762r.f90892k1.m86958a().m86913o3(0, 4, this.f70047j);
                break;
            case 7:
                C17762r.f90892k1.m86958a().m86913o3(0, 5, this.f70047j);
                break;
            case 8:
                C17762r.f90892k1.m86958a().m86913o3(0, 6, this.f70047j);
                break;
            case 9:
                C17762r.f90892k1.m86958a().m86913o3(0, 7, this.f70047j);
                break;
            case 10:
                C17762r.f90892k1.m86958a().m86913o3(0, 8, this.f70047j);
                break;
            case 11:
                C17762r.f90892k1.m86958a().m86913o3(0, 9, this.f70047j);
                break;
        }
        C17717a0.f90457a.m86381e(this.f70048k, this.f70047j);
        PopTip.show(getString(R.string.card_push_success)).iconSuccess();
    }

    /* JADX INFO: renamed from: T */
    public final int[] m67424T(int[] iArr, int i10, int i11, int i12) {
        if (i12 == 90) {
            int[] iArr2 = new int[i11 * i10];
            for (int i13 = 0; i13 < i11; i13++) {
                for (int i14 = 0; i14 < i10; i14++) {
                    iArr2[(i14 * i11) + ((i11 - 1) - i13)] = iArr[(i13 * i10) + i14];
                }
            }
            return iArr2;
        }
        if (i12 == 180) {
            return C20771a0.m97514C0(C20796n.m97687c0(iArr));
        }
        if (i12 != 270) {
            return iArr;
        }
        int[] iArr3 = new int[i11 * i10];
        for (int i15 = 0; i15 < i11; i15++) {
            for (int i16 = 0; i16 < i10; i16++) {
                iArr3[(((i10 - 1) - i16) * i11) + i15] = iArr[(i15 * i10) + i16];
            }
        }
        return iArr3;
    }

    /* JADX INFO: renamed from: U */
    public final C17683r m67425U(Uri uri) {
        Bitmap bitmapM99202a;
        if (uri == null || (bitmapM99202a = C21289g.m99202a(this, uri, 1000, 1000)) == null) {
            return null;
        }
        return m67418N(bitmapM99202a);
    }

    /* JADX INFO: renamed from: V */
    public final void m67426V(int i10) {
        this.f70048k = i10;
    }

    /* JADX INFO: renamed from: W */
    public final C17683r m67427W(C17676k c17676k, int[] iArr, int i10, int i11) {
        C17680o c17680o = new C17680o(i10, i11, iArr);
        Iterator it = C20803r.m97728o(new C17668c(new C20173j(c17680o)), new C17668c(new C20171h(c17680o))).iterator();
        while (it.hasNext()) {
            try {
                return c17676k.mo1149a((C17668c) it.next());
            } catch (AbstractC17682q unused) {
            }
        }
        return null;
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public int getLayoutID() {
        return R.layout.activity_card_push;
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public void init() {
        int i10;
        int i11 = R.string.wallet_title;
        switch (this.f70048k) {
            case 2:
                i10 = R.string.notify_wechat;
                break;
            case 3:
                i10 = R.string.notify_alipay;
                break;
            case 4:
                i11 = R.string.carte_title;
                i10 = R.string.notify_qq;
                break;
            case 5:
                i11 = R.string.carte_title;
                i10 = R.string.notify_wechat;
                break;
            case 6:
                i11 = R.string.carte_title;
                i10 = R.string.notify_whatsapp;
                break;
            case 7:
                i11 = R.string.carte_title;
                i10 = R.string.notify_messenger;
                break;
            case 8:
                i11 = R.string.carte_title;
                i10 = R.string.notify_line;
                break;
            case 9:
                i11 = R.string.carte_title;
                i10 = R.string.notify_kakao_talk;
                break;
            case 10:
                i11 = R.string.carte_title;
                i10 = R.string.notify_snapchat;
                break;
            case 11:
                i11 = R.string.carte_title;
                i10 = R.string.notify_linkedin;
                break;
            default:
                i10 = R.string.notify_wechat;
                break;
        }
        String string = getString(R.string.card_bind_step_1, getString(i10));
        string.getClass();
        getMBind().f8360B.setText(string);
        String strM43366a = C8190b.m43366a();
        strM43366a.getClass();
        String string2 = getString(R.string.card_bind_step_2, strM43366a, getString(i11), getString(i10));
        string2.getClass();
        getMBind().f8361C.setText(string2);
        String string3 = getString(R.string.card_bind_step_3, getString(i10));
        string3.getClass();
        getMBind().f8362D.setText(string3);
        String string4 = getString(i10);
        string4.getClass();
        Toolbar toolbar = getMBind().f8372N.f8961D;
        toolbar.getClass();
        m66921J(string4, toolbar);
        m67422R();
        getMBind().f8365G.setOnClickListener(new View.OnClickListener() { // from class: km.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CardPushActivity.m67417M(this.f83242a, view);
            }
        });
        getMBind().f8359A.setOnClickListener(new View.OnClickListener() { // from class: km.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CardPushActivity.m67416K(this.f83243a, view);
            }
        });
    }

    @Override // androidx.fragment.app.FragmentActivity, p269d.ActivityC12919j, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        if (i11 == -1) {
            if (i10 == this.f70045h) {
                if (intent != null) {
                    m67420P(intent);
                }
            } else if (i10 == this.f70046i) {
                String stringExtra = intent != null ? intent.getStringExtra("scan_result") : null;
                if (stringExtra != null && stringExtra.length() != 0) {
                    C21312q0.a aVarM99313a = C21312q0.f103238a.m99313a(stringExtra, this.f70048k, true);
                    if (aVarM99313a instanceof C21312q0.a.b) {
                        this.f70047j = stringExtra;
                        C17717a0.f90457a.m86381e(this.f70048k, stringExtra);
                        m67419O(stringExtra);
                        C15836a.f84054a.m80962q(getTAG()).mo80953a("扫码成功: " + stringExtra, new Object[0]);
                    } else {
                        if (!(aVarM99313a instanceof C21312q0.a.C21800a)) {
                            C16666h.m83504a();
                            return;
                        }
                        PopTip.show(getString(((C21312q0.a.C21800a) aVarM99313a).m99324a())).iconError();
                    }
                }
            }
        }
        super.onActivityResult(i10, i11, intent);
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.card.CardPushActivity$a */
    public static final class C12425a {
        public /* synthetic */ C12425a(C15509j c15509j) {
            this();
        }

        public C12425a() {
        }
    }
}
