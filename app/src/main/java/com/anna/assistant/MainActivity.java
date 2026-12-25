package com.anna.assistant;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.*;
import android.view.ViewGroup;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(24, 30, 24, 20);
        layout.setBackgroundColor(Color.rgb(15, 18, 32));

        TextView title = new TextView(this);
        title.setText("ANNA 🤖");
        title.setTextSize(30);
        title.setTextColor(Color.WHITE);
        title.setGravity(Gravity.CENTER);
        layout.addView(title);

        TextView welcome = new TextView(this);
        welcome.setText("Hello! I'm ANNA.\nYour friendly personal AI assistant.");
        welcome.setTextSize(18);
        welcome.setTextColor(Color.WHITE);
        welcome.setGravity(Gravity.CENTER);
        welcome.setPadding(10, 50, 10, 50);
        layout.addView(welcome);

        EditText input = new EditText(this);
        input.setHint("Talk to ANNA...");
        input.setTextColor(Color.WHITE);
        input.setHintTextColor(Color.LTGRAY);
        layout.addView(input);

        Button send = new Button(this);
        send.setText("Send");
        layout.addView(send);

        send.setOnClickListener(v -> {
            String message = input.getText().toString().trim();
            if (!message.isEmpty()) {
                Toast.makeText(this,
                    "ANNA received: " + message,
                    Toast.LENGTH_LONG).show();
                input.setText("");
            }
        });

        setContentView(layout);
    }
}
