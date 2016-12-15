package samuelpalmer.foregroundservicewithoutnotificationicon;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button normal = (Button)findViewById(R.id.normal);
        Button noid = (Button)findViewById(R.id.noid);
        Button noicon = (Button)findViewById(R.id.noicon);
        Button secondservice = (Button)findViewById(R.id.secondservice);

        normal.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startAndCheck(ForegroundService.ACTION_NORMAL);
            }
        });

        noid.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startAndCheck(ForegroundService.ACTION_NO_ID);
            }
        });

        noicon.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startAndCheck(ForegroundService.ACTION_NO_ICON);
            }
        });

        secondservice.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startAndCheck(ForegroundService.ACTION_SECOND_SERVICE);
            }
        });
    }


    @Override
    protected void onStart() {
        super.onStart();

        startAndCheck(null);
    }

    @Override
    protected void onStop() {
        super.onStop();

        stopService(intent());
    }

    private void startAndCheck(String action) {
        Intent intent = intent().setAction(action);
        if (startService(intent) == null)
            throw new RuntimeException();
    }

    private Intent intent() {
        return new Intent(this, ForegroundService.class);
    }
}
