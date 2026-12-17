package com.dreamrp.simulator;

import android.app.Activity;
import android.content.Intent;
import android.widget.Toast;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.ScrollView;
import android.widget.ImageView;

public class MainActivity extends Activity {

    private LinearLayout root;
    private final int BG = Color.rgb(12, 8, 24);
    private final int PURPLE = Color.rgb(145, 35, 255);
    private final int WHITE = Color.WHITE;
    private final int MUTED = Color.rgb(185, 175, 205);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setStatusBarColor(BG);
        getWindow().setNavigationBarColor(BG);
        showHome();
    }

    private GradientDrawable background(int color, int radius) {
        GradientDrawable bg = new GradientDrawable();
        bg.setColor(color);
        bg.setCornerRadius(radius);
        bg.setStroke(1, Color.rgb(75, 40, 115));
        return bg;
    }

    private TextView makeText(String value, int size, int color) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        t.setGravity(Gravity.CENTER);
        return t;
    }

    private void setup(String heading) {
        ScrollView scroll = new ScrollView(this);
        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(22, 22, 22, 22);
        root.setBackgroundColor(BG);
        scroll.addView(root);
        setContentView(scroll);

        ImageView logo = new ImageView(this);
        logo.setImageResource(R.drawable.dream_logo);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(100, 100);
        lp.gravity = Gravity.CENTER;
        root.addView(logo, lp);

        TextView brand = makeText("DREAM RP SIMULATOR", 23, WHITE);
        brand.setTypeface(Typeface.DEFAULT_BOLD);
        root.addView(brand);

        TextView sub = makeText("LIVE YOUR ROLEPLAY", 11, PURPLE);
        root.addView(sub);

        TextView title = makeText(heading, 22, WHITE);
        title.setTypeface(Typeface.DEFAULT_BOLD);
        title.setGravity(Gravity.CENTER_VERTICAL);
        title.setPadding(0, 28, 0, 15);
        root.addView(title);
    }

    private void card(String title, String detail) {
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(18, 17, 18, 17);
        box.setBackground(background(Color.rgb(27, 18, 44), 18));

        TextView t = makeText(title, 17, WHITE);
        t.setTypeface(Typeface.DEFAULT_BOLD);
        box.addView(t);

        TextView d = makeText(detail, 14, MUTED);
        d.setPadding(0, 9, 0, 0);
        box.addView(d);

        LinearLayout.LayoutParams p =
            new LinearLayout.LayoutParams(-1, -2);
        p.setMargins(0, 7, 0, 7);
        root.addView(box, p);
    }

    private void button(String label, Runnable action) {
        TextView b = makeText(label, 16, WHITE);
        b.setTypeface(Typeface.DEFAULT_BOLD);
        b.setPadding(15, 17, 15, 17);
        b.setBackground(background(PURPLE, 18));
        b.setOnClickListener(v -> action.run());

        LinearLayout.LayoutParams p =
            new LinearLayout.LayoutParams(-1, -2);
        p.setMargins(0, 7, 0, 7);
        root.addView(b, p);
    }


    private void launchGameClient() {
        Intent intent = getPackageManager()
                .getLaunchIntentForPackage("top.th1nk.samp");

        if (intent != null) {
            try {
                startActivity(intent);
            } catch (Exception e) {
                Toast.makeText(this, "Game launch failed: " + e.getMessage(),
                        Toast.LENGTH_LONG).show();
            }
        } else {
            Toast.makeText(this,
                    "SA-MP client is not installed.",
                    Toast.LENGTH_LONG).show();
        }
    }

    private void showHome() {
        setup("WELCOME TO YOUR CITY");

        card("SERVER STATUS", "●  SERVER CONFIGURED");
        card("SEVER 1", "51.83.49.125 : 29411");
        card("GAME VERSION", "Dream RP Simulator  •  v1.0.0");

        button("▶   PLAY NOW", () -> launchGameClient());
        button("SERVER LIST", () -> showServers());
        button("DOWNLOAD GAME", () -> showDownload());
        button("SETTINGS", () -> showSettings());
        button("ABOUT", () -> showAbout());

        TextView footer = makeText(
            "DREAM BIGGER  •  PLAY BETTER", 11, PURPLE);
        footer.setPadding(0, 24, 0, 15);
        root.addView(footer);
    }

    private void showServers() {
        setup("SERVER LIST");
        card("SEVER 1", "IP: 51.83.49.125\nPORT: 29411");
        card("CONNECTION", "Not connected");
        button("BACK", () -> showHome());
    }

    private void showDownload() {
        setup("GAME DOWNLOAD");
        card("GAME FILES", "Game download source is not configured yet.");
        card("NEXT STEP", "We will connect your existing game files.");
        button("BACK", () -> showHome());
    }

    private void showSettings() {
        setup("SETTINGS");
        card("APP NAME", "Dream RP Simulator");
        card("VERSION", "1.0.0");
        button("BACK", () -> showHome());
    }

    private void showAbout() {
        setup("ABOUT");
        card("DREAM RP SIMULATOR", "Independent CRMP launcher.");
        card("SERVER", "51.83.49.125:29411");
        button("BACK", () -> showHome());
    }
}
