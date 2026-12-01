package p305ed;

import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p456ld.C15678a;
import p456ld.C15681b0;
import p456ld.C15710s;
import p456ld.C15711t;
import p614rp.C18246q0;
import p755yc.AbstractC20612e;
import p755yc.C20609b;
import p755yc.InterfaceC20613f;

/* JADX INFO: renamed from: ed.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C13334a extends AbstractC20612e {

    /* JADX INFO: renamed from: q */
    public static final Pattern f75139q = Pattern.compile("\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*-->\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*");

    /* JADX INFO: renamed from: r */
    public static final Pattern f75140r = Pattern.compile("\\{\\\\.*?\\}");

    /* JADX INFO: renamed from: o */
    public final StringBuilder f75141o;

    /* JADX INFO: renamed from: p */
    public final ArrayList<String> f75142p;

    public C13334a() {
        super("SubripDecoder");
        this.f75141o = new StringBuilder();
        this.f75142p = new ArrayList<>();
    }

    /* JADX INFO: renamed from: C */
    public static float m71748C(int i10) {
        if (i10 == 0) {
            return 0.08f;
        }
        if (i10 == 1) {
            return 0.5f;
        }
        if (i10 == 2) {
            return 0.92f;
        }
        C18246q0.m88765a();
        return LlmConfig.TEMPERATURE_MIN;
    }

    /* JADX INFO: renamed from: D */
    public static long m71749D(Matcher matcher, int i10) {
        String strGroup = matcher.group(i10 + 1);
        long j10 = (strGroup != null ? Long.parseLong(strGroup) * 3600000 : 0L) + (Long.parseLong((String) C15678a.m80393e(matcher.group(i10 + 2))) * 60000) + (Long.parseLong((String) C15678a.m80393e(matcher.group(i10 + 3))) * 1000);
        String strGroup2 = matcher.group(i10 + 4);
        if (strGroup2 != null) {
            j10 += Long.parseLong(strGroup2);
        }
        return j10 * 1000;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:25:0x0059  */
    /* JADX WARN: Code duplicated, block: B:29:0x0068  */
    /* JADX WARN: Code duplicated, block: B:30:0x006c  */
    /* JADX WARN: Code duplicated, block: B:42:0x008b  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b6  */
    /* JADX INFO: renamed from: B */
    public final C20609b m71750B(Spanned spanned, String str) {
        C20609b.b bVarM97174o = new C20609b.b().m97174o(spanned);
        if (str == null) {
            return bVarM97174o.m97160a();
        }
        switch (str.hashCode()) {
            case -685620710:
                if (!str.equals("{\\an1}")) {
                    bVarM97174o.m97171l(1);
                } else {
                    bVarM97174o.m97171l(0);
                }
                break;
            case -685620679:
                str.equals("{\\an2}");
                bVarM97174o.m97171l(1);
                break;
            case -685620648:
                if (!str.equals("{\\an3}")) {
                    bVarM97174o.m97171l(1);
                } else {
                    bVarM97174o.m97171l(2);
                }
                break;
            case -685620617:
                if (!str.equals("{\\an4}")) {
                    bVarM97174o.m97171l(1);
                } else {
                    bVarM97174o.m97171l(0);
                }
                break;
            case -685620586:
                str.equals("{\\an5}");
                bVarM97174o.m97171l(1);
                break;
            case -685620555:
                if (!str.equals("{\\an6}")) {
                    bVarM97174o.m97171l(1);
                } else {
                    bVarM97174o.m97171l(2);
                }
                break;
            case -685620524:
                if (!str.equals("{\\an7}")) {
                    bVarM97174o.m97171l(1);
                } else {
                    bVarM97174o.m97171l(0);
                }
                break;
            case -685620493:
                str.equals("{\\an8}");
                bVarM97174o.m97171l(1);
                break;
            case -685620462:
                if (!str.equals("{\\an9}")) {
                    bVarM97174o.m97171l(1);
                } else {
                    bVarM97174o.m97171l(2);
                }
                break;
            default:
                bVarM97174o.m97171l(1);
                break;
        }
        switch (str.hashCode()) {
            case -685620710:
                if (!str.equals("{\\an1}")) {
                    bVarM97174o.m97168i(1);
                } else {
                    bVarM97174o.m97168i(2);
                }
                break;
            case -685620679:
                if (!str.equals("{\\an2}")) {
                    bVarM97174o.m97168i(1);
                } else {
                    bVarM97174o.m97168i(2);
                }
                break;
            case -685620648:
                if (!str.equals("{\\an3}")) {
                    bVarM97174o.m97168i(1);
                } else {
                    bVarM97174o.m97168i(2);
                }
                break;
            case -685620617:
                str.equals("{\\an4}");
                bVarM97174o.m97168i(1);
                break;
            case -685620586:
                str.equals("{\\an5}");
                bVarM97174o.m97168i(1);
                break;
            case -685620555:
                str.equals("{\\an6}");
                bVarM97174o.m97168i(1);
                break;
            case -685620524:
                if (!str.equals("{\\an7}")) {
                    bVarM97174o.m97168i(1);
                } else {
                    bVarM97174o.m97168i(0);
                }
                break;
            case -685620493:
                if (!str.equals("{\\an8}")) {
                    bVarM97174o.m97168i(1);
                } else {
                    bVarM97174o.m97168i(0);
                }
                break;
            case -685620462:
                if (!str.equals("{\\an9}")) {
                    bVarM97174o.m97168i(1);
                } else {
                    bVarM97174o.m97168i(0);
                }
                break;
            default:
                bVarM97174o.m97168i(1);
                break;
        }
        return bVarM97174o.m97170k(m71748C(bVarM97174o.m97163d())).m97167h(m71748C(bVarM97174o.m97162c()), 0).m97160a();
    }

    /* JADX INFO: renamed from: E */
    public final String m71751E(String str, ArrayList<String> arrayList) {
        String strTrim = str.trim();
        StringBuilder sb2 = new StringBuilder(strTrim);
        Matcher matcher = f75140r.matcher(strTrim);
        int i10 = 0;
        while (matcher.find()) {
            String strGroup = matcher.group();
            arrayList.add(strGroup);
            int iStart = matcher.start() - i10;
            int length = strGroup.length();
            sb2.replace(iStart, iStart + length, "");
            i10 += length;
        }
        return sb2.toString();
    }

    @Override // p755yc.AbstractC20612e
    /* JADX INFO: renamed from: z */
    public InterfaceC20613f mo820z(byte[] bArr, int i10, boolean z10) {
        StringBuilder sb2;
        String str;
        ArrayList arrayList = new ArrayList();
        C15711t c15711t = new C15711t();
        C15681b0 c15681b0 = new C15681b0(bArr, i10);
        while (true) {
            String strM80451p = c15681b0.m80451p();
            int i11 = 0;
            if (strM80451p == null) {
                break;
            }
            if (strM80451p.length() != 0) {
                try {
                    Integer.parseInt(strM80451p);
                    String strM80451p2 = c15681b0.m80451p();
                    if (strM80451p2 == null) {
                        C15710s.m80717i("SubripDecoder", "Unexpected end");
                        break;
                    }
                    Matcher matcher = f75139q.matcher(strM80451p2);
                    if (matcher.matches()) {
                        c15711t.m80719a(m71749D(matcher, 1));
                        c15711t.m80719a(m71749D(matcher, 6));
                        this.f75141o.setLength(0);
                        this.f75142p.clear();
                        String strM80451p3 = c15681b0.m80451p();
                        while (true) {
                            boolean zIsEmpty = TextUtils.isEmpty(strM80451p3);
                            sb2 = this.f75141o;
                            if (zIsEmpty) {
                                break;
                            }
                            if (sb2.length() > 0) {
                                this.f75141o.append("<br>");
                            }
                            this.f75141o.append(m71751E(strM80451p3, this.f75142p));
                            strM80451p3 = c15681b0.m80451p();
                        }
                        Spanned spannedFromHtml = Html.fromHtml(sb2.toString());
                        while (true) {
                            if (i11 >= this.f75142p.size()) {
                                str = null;
                                break;
                            }
                            str = this.f75142p.get(i11);
                            if (str.matches("\\{\\\\an[1-9]\\}")) {
                                break;
                            }
                            i11++;
                        }
                        arrayList.add(m71750B(spannedFromHtml, str));
                        arrayList.add(C20609b.f101388r);
                    } else {
                        C15710s.m80717i("SubripDecoder", strM80451p2.length() != 0 ? "Skipping invalid timing: ".concat(strM80451p2) : new String("Skipping invalid timing: "));
                    }
                } catch (NumberFormatException unused) {
                    C15710s.m80717i("SubripDecoder", strM80451p.length() != 0 ? "Skipping invalid index: ".concat(strM80451p) : new String("Skipping invalid index: "));
                }
            }
        }
        return new C13335b((C20609b[]) arrayList.toArray(new C20609b[0]), c15711t.m80722d());
    }
}
