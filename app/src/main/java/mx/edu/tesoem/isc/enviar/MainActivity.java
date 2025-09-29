package mx.edu.tesoem.isc.enviar;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    private TextView textView;
    private Button button;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Referenciar los elementos del layout
        textView = findViewById(R.id.textView);
        button = findViewById(R.id.button);

        // Configurar el evento click del botón
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Cambiar el texto del TextView
                textView.setText("¡Botón presionado!");

                // Mostrar un mensaje Toast
                Toast.makeText(MainActivity.this,
                        "¡Hola desde Android Studio!",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}
