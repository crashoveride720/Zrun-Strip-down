package p754yb;

import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.CommentFrame;
import com.google.android.exoplayer2.metadata.id3.InternalFrame;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p456ld.C15703m0;

/* JADX INFO: renamed from: yb.s */
/* JADX INFO: loaded from: classes3.dex */
public final class C20600s {

    /* JADX INFO: renamed from: c */
    public static final Pattern f101361c = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");

    /* JADX INFO: renamed from: a */
    public int f101362a = -1;

    /* JADX INFO: renamed from: b */
    public int f101363b = -1;

    /* JADX INFO: renamed from: a */
    public boolean m97145a() {
        return (this.f101362a == -1 || this.f101363b == -1) ? false : true;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m97146b(String str) {
        Matcher matcher = f101361c.matcher(str);
        if (!matcher.find()) {
            return false;
        }
        try {
            int i10 = Integer.parseInt((String) C15703m0.m80634j(matcher.group(1)), 16);
            int i11 = Integer.parseInt((String) C15703m0.m80634j(matcher.group(2)), 16);
            if (i10 <= 0 && i11 <= 0) {
                return false;
            }
            this.f101362a = i10;
            this.f101363b = i11;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    public boolean m97147c(Metadata metadata) {
        for (int i10 = 0; i10 < metadata.length(); i10++) {
            Metadata.Entry entry = metadata.get(i10);
            if (entry instanceof CommentFrame) {
                CommentFrame commentFrame = (CommentFrame) entry;
                if ("iTunSMPB".equals(commentFrame.description) && m97146b(commentFrame.text)) {
                    return true;
                }
            } else if (entry instanceof InternalFrame) {
                InternalFrame internalFrame = (InternalFrame) entry;
                if ("com.apple.iTunes".equals(internalFrame.domain) && "iTunSMPB".equals(internalFrame.description) && m97146b(internalFrame.text)) {
                    return true;
                }
            } else {
                continue;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public boolean m97148d(int i10) {
        int i11 = i10 >> 12;
        int i12 = i10 & 4095;
        if (i11 <= 0 && i12 <= 0) {
            return false;
        }
        this.f101362a = i11;
        this.f101363b = i12;
        return true;
    }
}
