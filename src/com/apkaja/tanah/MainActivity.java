package com.apkaja.tanah;

import android.app.Activity;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.InputType;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.ScrollView;
import android.widget.TextView;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

/**
 * Kalkulator Luas Tanah - APK Aja (com.apkaja.tanah)
 * Luas persegi panjang (panjang x lebar) dan tanah 4 sisi tidak beraturan (2 segitiga via diagonal,
 * rumus Heron), lalu dikonversi ke m2, bata/ubin/ru/tumbak, are, hektare, dan bau.
 * Patokan 1 bata = 14 m2 (umum) atau 14,0625 m2 (tepat, 3,75 x 3,75 m).
 * Offline, tanpa iklan, tanpa izin.
 */
public class MainActivity extends Activity {

    private static final int BG = 0xFF0B1B14;
    private static final int CARD = 0xFF14291F;
    private static final int ACCENT = 0xFF2ECC71;
    private static final int GOLD = 0xFFE9C46A;
    private static final int TEXT = 0xFFF2F7F4;
    private static final int MUTED = 0xFF8FA79C;
    private static final int DARK = 0xFF06231A;

    private RadioGroup rgMode, rgPatokan;
    private RadioButton rbPersegi, rbEmpat, rb14, rbTepat;
    private LinearLayout boxPersegi, boxEmpat;
    private EditText inP, inL, inA, inB, inC, inD, inDiag;
    private TextView tvBig, tvDetail;

    private int dp(float v) {
        return Math.round(v * getResources().getDisplayMetrics().density);
    }

    private GradientDrawable round(int fill, int stroke, float radiusDp) {
        GradientDrawable g = new GradientDrawable();
        g.setShape(GradientDrawable.RECTANGLE);
        g.setColor(fill);
        g.setCornerRadius(dp(radiusDp));
        if (stroke != 0) g.setStroke(dp(1.2f), stroke);
        return g;
    }

    private TextView label(String s, int color, float size, boolean bold) {
        TextView t = new TextView(this);
        t.setText(s);
        t.setTextColor(color);
        t.setTextSize(size);
        if (bold) t.setTypeface(Typeface.DEFAULT_BOLD);
        return t;
    }

    private EditText num(String hint) {
        EditText e = new EditText(this);
        e.setHint(hint);
        e.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
        e.setTextColor(TEXT);
        e.setHintTextColor(0xFF6B8579);
        e.setTextSize(16);
        e.setSingleLine(true);
        e.setBackground(round(0xFF0D211A, 0x332ECC71, 12));
        e.setPadding(dp(10), dp(8), dp(10), dp(8));
        e.setLayoutParams(new LinearLayout.LayoutParams(0, dp(46), 1));
        return e;
    }

    private LinearLayout row(String name, EditText e1, EditText e2) {
        LinearLayout r = new LinearLayout(this);
        r.setOrientation(LinearLayout.HORIZONTAL);
        r.setGravity(Gravity.CENTER_VERTICAL);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        lp.topMargin = dp(6);
        r.setLayoutParams(lp);
        if (name != null) {
            r.addView(label(name, MUTED, 13, false), new LinearLayout.LayoutParams(dp(78), ViewGroup.LayoutParams.WRAP_CONTENT));
        }
        r.addView(e1);
        if (e2 != null) {
            r.addView(new View(this), new LinearLayout.LayoutParams(dp(8), 1));
            r.addView(e2);
        }
        return r;
    }

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        ScrollView sv = new ScrollView(this);
        sv.setBackgroundColor(BG);
        sv.setFillViewport(true);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(20), dp(28), dp(20), dp(24));
        sv.addView(root);

        root.addView(label("Kalkulator Luas Tanah", GOLD, 23, true));
        root.addView(label("m\u00b2 \u2022 bata \u2022 tumbak \u2022 ru \u2022 are \u2022 hektare \u2014 offline, tanpa iklan, tanpa izin", MUTED, 12, false));

        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setBackground(round(CARD, 0, 20));
        card.setPadding(dp(14), dp(14), dp(14), dp(14));
        LinearLayout.LayoutParams clp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        clp.topMargin = dp(16);
        root.addView(card, clp);

        card.addView(label("Bentuk tanah", TEXT, 15, true));
        rgMode = new RadioGroup(this);
        rgMode.setOrientation(RadioGroup.HORIZONTAL);
        rbPersegi = new RadioButton(this);
        rbPersegi.setText("Persegi panjang");
        rbPersegi.setTextColor(TEXT);
        rbPersegi.setButtonTintList(ColorStateList.valueOf(ACCENT));
        rbEmpat = new RadioButton(this);
        rbEmpat.setText("4 sisi tidak beraturan");
        rbEmpat.setTextColor(TEXT);
        rbEmpat.setButtonTintList(ColorStateList.valueOf(ACCENT));
        rgMode.addView(rbPersegi);
        rgMode.addView(rbEmpat);
        rbPersegi.setChecked(true);
        card.addView(rgMode);

        boxPersegi = new LinearLayout(this);
        boxPersegi.setOrientation(LinearLayout.VERTICAL);
        card.addView(boxPersegi);
        inP = num("Panjang (m)");
        inL = num("Lebar (m)");
        boxPersegi.addView(row("Panjang", inP, null));
        boxPersegi.addView(row("Lebar", inL, null));

        boxEmpat = new LinearLayout(this);
        boxEmpat.setOrientation(LinearLayout.VERTICAL);
        card.addView(boxEmpat);
        TextView note4 = label("Ukur 4 sisi (A, B, C, D) dan 1 diagonal: garis dari sudut antara A\u2013B ke sudut antara C\u2013D. Luas = segitiga A-B-diagonal + segitiga C-D-diagonal (rumus Heron).", MUTED, 12, false);
        note4.setLineSpacing(dp(2), 1f);
        boxEmpat.addView(note4);
        inA = num("Sisi A (m)");
        inB = num("Sisi B (m)");
        inC = num("Sisi C (m)");
        inD = num("Sisi D (m)");
        inDiag = num("Diagonal (m)");
        boxEmpat.addView(row("Sisi A", inA, inB));
        boxEmpat.addView(row("Sisi C", inC, inD));
        boxEmpat.addView(row("Diagonal", inDiag, null));
        boxEmpat.setVisibility(View.GONE);

        rgMode.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            public void onCheckedChanged(RadioGroup group, int id) {
                boolean p = id == rbPersegi.getId();
                boxPersegi.setVisibility(p ? View.VISIBLE : View.GONE);
                boxEmpat.setVisibility(p ? View.GONE : View.VISIBLE);
            }
        });

        LinearLayout.LayoutParams plp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        plp.topMargin = dp(12);
        card.addView(label("Patokan 1 bata / ubin / ru", TEXT, 15, true), plp);
        rgPatokan = new RadioGroup(this);
        rgPatokan.setOrientation(RadioGroup.HORIZONTAL);
        rb14 = new RadioButton(this);
        rb14.setText("14 m\u00b2 (umum)");
        rb14.setTextColor(TEXT);
        rb14.setTextSize(14);
        rb14.setButtonTintList(ColorStateList.valueOf(ACCENT));
        rbTepat = new RadioButton(this);
        rbTepat.setText("14,0625 m\u00b2 (3,75\u00d73,75)");
        rbTepat.setTextColor(TEXT);
        rbTepat.setTextSize(14);
        rbTepat.setButtonTintList(ColorStateList.valueOf(ACCENT));
        rgPatokan.addView(rb14);
        rgPatokan.addView(rbTepat);
        rb14.setChecked(true);
        card.addView(rgPatokan);

        TextView btn = label("Hitung Luas Tanah", DARK, 17, true);
        btn.setGravity(Gravity.CENTER);
        btn.setBackground(round(ACCENT, 0, 16));
        LinearLayout.LayoutParams blp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(54));
        blp.topMargin = dp(16);
        root.addView(btn, blp);
        btn.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { hitung(); }
        });

        LinearLayout res = new LinearLayout(this);
        res.setOrientation(LinearLayout.VERTICAL);
        res.setBackground(round(0xFF0D211A, 0x552ECC71, 22));
        res.setPadding(dp(16), dp(16), dp(16), dp(16));
        LinearLayout.LayoutParams rlp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        rlp.topMargin = dp(14);
        root.addView(res, rlp);
        res.addView(label("Hasil", GOLD, 12, true));
        tvBig = label("\u2014", TEXT, 20, true);
        LinearLayout.LayoutParams vblp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        vblp.topMargin = dp(4);
        res.addView(tvBig, vblp);
        tvDetail = label("Isi ukuran tanah lalu tekan Hitung.", MUTED, 13, false);
        tvDetail.setLineSpacing(dp(4), 1f);
        LinearLayout.LayoutParams dlp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        dlp.topMargin = dp(6);
        res.addView(tvDetail, dlp);

        LinearLayout note = new LinearLayout(this);
        note.setOrientation(LinearLayout.VERTICAL);
        note.setBackground(round(CARD, 0, 18));
        note.setPadding(dp(16), dp(14), dp(16), dp(14));
        LinearLayout.LayoutParams nlp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        nlp.topMargin = dp(14);
        root.addView(note, nlp);
        note.addView(label("Patokan satuan (bisa berbeda antardaerah)", TEXT, 14, true));
        TextView nt = label("\u2022 1 ubin = 1 ru = 1 tumbak \u2248 14 m\u00b2; nilai tepat 3,75 \u00d7 3,75 m = 14,0625 m\u00b2.\n"
                + "\u2022 1 are = 100 m\u00b2; 1 hektare = 10.000 m\u00b2.\n"
                + "\u2022 1 bau \u2248 7.096 m\u00b2 (500 ubin).\n"
                + "\u2022 Untuk 4 sisi tidak beraturan, luas dihitung dari 2 segitiga yang dipisah diagonal. Untuk bentuk tanah rumit, tetap utamakan hasil pengukuran petugas BPN.", MUTED, 13, false);
        nt.setLineSpacing(dp(3), 1f);
        LinearLayout.LayoutParams ntlp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        ntlp.topMargin = dp(6);
        note.addView(nt, ntlp);

        TextView footer = label("APK Aja \u2022 apkaja.com \u2022 v1.0.0", 0xFF56706A, 11, false);
        footer.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams flp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        flp.topMargin = dp(18);
        root.addView(footer, flp);

        setContentView(sv);
    }

    private String fmt(double v, int dec) {
        StringBuilder p = new StringBuilder("0");
        if (dec > 0) {
            p.append('.');
            for (int i = 0; i < dec; i++) p.append('#');
        }
        DecimalFormat df = new DecimalFormat(p.toString(), new DecimalFormatSymbols(new Locale("in", "ID")));
        return df.format(v);
    }

    private double numOr(EditText e) {
        String s = e.getText().toString().trim().replace(',', '.');
        if (s.isEmpty()) return -1;
        try {
            return Double.parseDouble(s);
        } catch (Exception ex) {
            return -1;
        }
    }

    private double heron(double a, double b, double c) {
        double s = (a + b + c) / 2.0;
        double x = s * (s - a) * (s - b) * (s - c);
        return x > 0 ? Math.sqrt(x) : -1;
    }

    private void hitung() {
        double luas;
        String bentuk;
        if (rbPersegi.isChecked()) {
            double p = numOr(inP), l = numOr(inL);
            if (p <= 0 || l <= 0) {
                tvBig.setText("Periksa isian");
                tvDetail.setText("Isi panjang dan lebar dalam meter (angka lebih dari 0).");
                return;
            }
            luas = p * l;
            bentuk = "Persegi panjang " + fmt(p, 2) + " m \u00d7 " + fmt(l, 2) + " m";
        } else {
            double a = numOr(inA), bb = numOr(inB), c = numOr(inC), d = numOr(inD), dg = numOr(inDiag);
            if (a <= 0 || bb <= 0 || c <= 0 || d <= 0 || dg <= 0) {
                tvBig.setText("Periksa isian");
                tvDetail.setText("Isi sisi A, B, C, D dan diagonal (semua dalam meter).");
                return;
            }
            double t1 = heron(a, bb, dg);
            double t2 = heron(c, d, dg);
            if (t1 <= 0 || t2 <= 0) {
                tvBig.setText("Diagonal tidak cocok");
                tvDetail.setText("Diagonal harus lebih pendek dari (A+B) dan lebih panjang dari |A\u2212B|, begitu juga untuk C dan D. Periksa lagi ukuran diagonalnya.");
                return;
            }
            luas = t1 + t2;
            bentuk = "4 sisi: A " + fmt(a, 2) + ", B " + fmt(bb, 2) + ", C " + fmt(c, 2) + ", D " + fmt(d, 2) + " m; diagonal " + fmt(dg, 2) + " m";
        }
        double patokan = rbTepat.isChecked() ? 14.0625 : 14.0;
        double bata = luas / patokan;
        tvBig.setText("Luas: " + fmt(luas, 2) + " m\u00b2");
        StringBuilder sb = new StringBuilder();
        sb.append(bentuk).append("\n\n");
        sb.append("= ").append(fmt(bata, 2)).append(" bata / ubin / ru / tumbak (patokan ").append(fmt(patokan, 4)).append(" m\u00b2)\n");
        sb.append("= ").append(fmt(luas / 100.0, 3)).append(" are\n");
        sb.append("= ").append(fmt(luas / 10000.0, 4)).append(" hektare\n");
        sb.append("= ").append(fmt(luas / 7096.0, 3)).append(" bau (1 bau \u2248 7.096 m\u00b2)");
        tvDetail.setText(sb.toString());
    }
}