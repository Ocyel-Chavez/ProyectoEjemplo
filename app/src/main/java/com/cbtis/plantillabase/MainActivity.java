package com.cbtis.plantillabase;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class MainActivity extends AppCompatActivity {

    EditText txtNombre;
    EditText txtPrecio;

    Button btnGuardar;
    Button btnConsultar;

    TextView txtResultado;

    String URL = "http://192.168.20.59:5000/productos"; //IMPORTANTE!!! CAMBIAR POR LA IP DE LA MAQUINA DONDE CORRE EL SERVIDOR
    String URLNombre = "http://192.168.20.59:5000/provedores/nombre";

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        txtNombre = findViewById(R.id.txtNombre);
        txtPrecio = findViewById(R.id.txtPrecio);

        btnGuardar = findViewById(R.id.btnGuardar);
        btnConsultar = findViewById(R.id.btnConsultar);

        txtResultado = findViewById(R.id.txtResultado);

        btnGuardar.setOnClickListener(v -> {

            guardarProducto();

        });

        btnConsultar.setOnClickListener(v -> {

            consultarProductos();

        });

    }

    // ==========================================
    // Metodo Guardar Producto
    // ==========================================

    private void guardarProducto() {

        JSONObject datos = new JSONObject();

        try {

            datos.put(
                    "nombre",
                    txtNombre.getText().toString()
            );

            datos.put(
                    "precio",
                    Integer.parseInt(
                            txtPrecio.getText().toString()
                    )
            );

        } catch (JSONException e) {

            e.printStackTrace();

        }

        JsonObjectRequest request =
                new JsonObjectRequest(

                        Request.Method.POST,
                        URL,
                        datos,

                        response -> {

                            txtResultado.setText(
                                    "Producto guardado"
                            );

                        },

                        error -> {

                            txtResultado.setText(
                                    "Error de conexión"
                            );

                        }

                );

        Volley.newRequestQueue(this)
                .add(request);

    }

    // ==========================================
    // Metodo Consultar producto
    // ==========================================

    private void consultarProductos() {


        JsonArrayRequest request =
                new JsonArrayRequest(

                        Request.Method.GET,
                        URL,
                        null,

                        response -> {

                            mostrarProductos(response);

                        },

                        error -> {

                            txtResultado.setText(
                                    "Error al consultar"
                            );

                        }

                );

        Volley.newRequestQueue(this)
                .add(request);

    }

    // ==========================================
    // Metodo mostrar producto
    // ==========================================

    private void mostrarProductos(JSONArray response) {

        String datos = "";

        try {

            for(int i = 0; i < response.length(); i++) {

                JSONObject producto =
                        response.getJSONObject(i);

                datos +=
                        "Nombre: "
                                + producto.getString("nombre")
                                + "\n"; //+= es lo mismo que decir datos = datos + cadena;

                datos +=
                        "Precio: "
                                + producto.getInt("precio")
                                + "\n\n";

            }

            txtResultado.setText(datos);

        }

        catch (JSONException e) {

            e.printStackTrace();

        }

    }

}
