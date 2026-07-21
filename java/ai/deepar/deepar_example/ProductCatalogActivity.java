package ai.deepar.deepar_example;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class ProductCatalogActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_catalog);

        RecyclerView recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new GridLayoutManager(this, 2)); // 2 Columns

        // Define your products here (Name, Description, Drawable Image ID)
        List<Product> products = new ArrayList<>();
        products.add(new Product("Gold Earring", "24k pure gold earrings", R.drawable.earring1));
        products.add(new Product("Blue Stone Earrings", "Solitaire diamond ring", R.drawable.earring2));
        products.add(new Product("Egyptian Model Necklace", "Handcrafted Necklace", R.drawable.egypt_necklace));
        products.add(new Product("Platinum Band", "Elegant platinum band", R.drawable.ic_launcher_background));
        // Add more products as needed

        ProductAdapter adapter = new ProductAdapter(this, products);
        recyclerView.setAdapter(adapter);
    }
}
