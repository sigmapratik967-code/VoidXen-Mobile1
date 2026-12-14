
package com.voidxen.mobilerp;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.widget.*;

public class MainActivity extends Activity {

    int red = Color.rgb(210, 25, 48);
    int white = Color.WHITE;

    GradientDrawable bg(int color, int radius) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(radius);
        return d;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER);
        root.setPadding(30, 30, 30, 30);
        root.setBackgroundColor(Color.rgb(12, 12, 15));

        TextView logo = new TextView(this);
        logo.setText("VOIDXEN");
        logo.setTextColor(red);
        logo.setTextSize(36);
        logo.setTypeface(null, Typeface.BOLD);
        logo.setGravity(Gravity.CENTER);
        root.addView(logo);

        TextView subtitle = new TextView(this);
        subtitle.setText("MOBILE ROLEPLAY");
        subtitle.setTextColor(white);
        subtitle.setTextSize(13);
        subtitle.setGravity(Gravity.CENTER);
        root.addView(subtitle);

        TextView heading = new TextView(this);
        heading.setText("WELCOME BACK");
        heading.setTextColor(white);
        heading.setTextSize(23);
        heading.setTypeface(null, Typeface.BOLD);
        heading.setGravity(Gravity.CENTER);
        heading.setPadding(0, 55, 0, 25);
        root.addView(heading);

        EditText username = new EditText(this);
        username.setHint("Username");
        username.setSingleLine(true);
        username.setTextColor(white);
        username.setHintTextColor(Color.GRAY);
        username.setPadding(20, 12, 20, 12);
        username.setBackground(bg(Color.rgb(32, 32, 38), 16));
        root.addView(username, new LinearLayout.LayoutParams(
            -1, 58));

        EditText password = new EditText(this);
        password.setHint("Password");
        password.setSingleLine(true);
        password.setInputType(129);
        password.setTextColor(white);
        password.setHintTextColor(Color.GRAY);
        password.setPadding(20, 12, 20, 12);
        password.setBackground(bg(Color.rgb(32, 32, 38), 16));

        LinearLayout.LayoutParams pp =
            new LinearLayout.LayoutParams(-1, 58);
        pp.topMargin = 16;
        root.addView(password, pp);

        Button login = new Button(this);
        login.setText("LOGIN");
        login.setTextColor(white);
        login.setTextSize(16);
        login.setTypeface(null, Typeface.BOLD);
        login.setBackground(bg(red, 16));

        LinearLayout.LayoutParams lp =
            new LinearLayout.LayoutParams(-1, 58);
        lp.topMargin = 25;
        root.addView(login, lp);

        Button register = new Button(this);
        register.setText("CREATE ACCOUNT");
        register.setTextColor(white);
        register.setBackground(bg(Color.rgb(40, 40, 46), 16));

        LinearLayout.LayoutParams rp =
            new LinearLayout.LayoutParams(-1, 58);
        rp.topMargin = 12;
        root.addView(register, rp);

        TextView footer = new TextView(this);
        footer.setText("YOUR CITY. YOUR LIFE. YOUR STORY.");
        footer.setTextColor(Color.GRAY);
        footer.setTextSize(10);
        footer.setGravity(Gravity.CENTER);
        footer.setPadding(0, 40, 0, 0);
        root.addView(footer);

        login.setOnClickListener(v ->
            Toast.makeText(this,
                "Login server connection coming soon!",
                Toast.LENGTH_SHORT).show());

        register.setOnClickListener(v ->
            Toast.makeText(this,
                "Registration coming soon!",
                Toast.LENGTH_SHORT).show());

        setContentView(root);
    }
}
