import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button btnConstraint, btnGrid, btnList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnConstraint = findViewById(R.id.btnConstraint);
        btnGrid = findViewById(R.id.btnGrid);
        btnList = findViewById(R.id.btnList);

        btnConstraint.setOnClickListener(v ->
                startActivity(new Intent(this, ConstraintDemoActivity.class)));

        btnGrid.setOnClickListener(v ->
                startActivity(new Intent(this, GridDemoActivity.class)));

        btnList.setOnClickListener(v ->
                startActivity(new Intent(this, ListViewActivity.class)));
    }
}
