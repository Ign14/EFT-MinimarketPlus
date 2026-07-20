package com.minimarket.config;

import com.minimarket.entity.Categoria;
import com.minimarket.entity.Producto;
import com.minimarket.entity.Rol;
import com.minimarket.entity.Usuario;
import com.minimarket.repository.CategoriaRepository;
import com.minimarket.repository.ProductoRepository;
import com.minimarket.repository.RolRepository;
import com.minimarket.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Set;

/**
 * Carga inicial de datos de prueba: los tres roles del caso, un usuario por rol,
 * y un catalogo de categorias y productos de ejemplo (marcas reales del caso).
 * Las contrasenas se guardan con hash BCrypt. Datos solo para pruebas locales.
 */
@Component
public class DataInitializer implements CommandLineRunner {

    private final RolRepository rolRepository;
    private final UsuarioRepository usuarioRepository;
    private final CategoriaRepository categoriaRepository;
    private final ProductoRepository productoRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(RolRepository rolRepository, UsuarioRepository usuarioRepository,
                           CategoriaRepository categoriaRepository, ProductoRepository productoRepository,
                           PasswordEncoder passwordEncoder) {
        this.rolRepository = rolRepository;
        this.usuarioRepository = usuarioRepository;
        this.categoriaRepository = categoriaRepository;
        this.productoRepository = productoRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        // --- Roles y usuarios de prueba ---
        Rol admin = obtenerOCrear("ADMINISTRADOR");
        Rol cajero = obtenerOCrear("CAJERO");
        Rol cliente = obtenerOCrear("CLIENTE");

        crearSiNoExiste("admin", "admin@minimarket.cl", "admin123", Set.of(admin));
        crearSiNoExiste("cajero", "cajero@minimarket.cl", "cajero123", Set.of(cajero));
        crearSiNoExiste("cliente", "cliente@minimarket.cl", "cliente123", Set.of(cliente));

        // --- Catalogo de ejemplo (solo si aun no hay productos) ---
        if (productoRepository.count() == 0) {
            Categoria abarrotes = crearCategoria("Abarrotes");
            Categoria bebidas = crearCategoria("Bebidas");
            Categoria lacteos = crearCategoria("Lacteos y congelados");
            Categoria limpieza = crearCategoria("Articulos de limpieza");
            Categoria cuidado = crearCategoria("Cuidado personal");

            crearProducto("Arroz Grado 1 Tucapel 1 kg", 1290.0, 120, abarrotes);
            crearProducto("Fideos Carozzi Spaghetti 400 g", 990.0, 90, abarrotes);
            crearProducto("Aceite Chef 1 L", 2490.0, 60, abarrotes);
            crearProducto("Atun San Jose lata 170 g", 1690.0, 75, abarrotes);

            crearProducto("Coca-Cola 1.5 L", 1990.0, 150, bebidas);
            crearProducto("Agua mineral Cachantun 1.5 L", 1190.0, 100, bebidas);
            crearProducto("Cerveza Cristal lata 470 ml (CCU)", 1290.0, 80, bebidas);
            crearProducto("Jugo Watts Naranja 1 L", 1490.0, 70, bebidas);

            crearProducto("Leche Soprole entera 1 L", 1190.0, 110, lacteos);
            crearProducto("Yogurt Nestle Batido 120 g", 490.0, 130, lacteos);
            crearProducto("Mantequilla Soprole 250 g", 2790.0, 40, lacteos);
            crearProducto("Helado Savory Trencito 1 L", 3490.0, 35, lacteos);

            crearProducto("Detergente Omo 1 kg (Unilever)", 4990.0, 50, limpieza);
            crearProducto("Cloro Clorox 900 ml", 1590.0, 65, limpieza);
            crearProducto("Lavaloza Quix 750 ml", 1890.0, 55, limpieza);

            crearProducto("Shampoo Sedal 340 ml (Unilever)", 3290.0, 45, cuidado);
            crearProducto("Jabon Dove 90 g (Unilever)", 990.0, 85, cuidado);
            crearProducto("Pasta dental Colgate 90 g", 1690.0, 95, cuidado);
        }
    }

    private Rol obtenerOCrear(String nombre) {
        return rolRepository.findByNombre(nombre).orElseGet(() -> rolRepository.save(new Rol(nombre)));
    }

    private void crearSiNoExiste(String username, String email, String pass, Set<Rol> roles) {
        if (usuarioRepository.findByUsername(username).isPresent()) return;
        Usuario u = new Usuario();
        u.setUsername(username);
        u.setEmail(email);
        u.setPassword(passwordEncoder.encode(pass));
        u.setActivo(true);
        u.setRoles(roles);
        usuarioRepository.save(u);
    }

    private Categoria crearCategoria(String nombre) {
        Categoria c = new Categoria();
        c.setNombre(nombre);
        return categoriaRepository.save(c);
    }

    private void crearProducto(String nombre, Double precio, Integer stock, Categoria categoria) {
        Producto p = new Producto();
        p.setNombre(nombre);
        p.setPrecio(precio);
        p.setStock(stock);
        p.setCategoria(categoria);
        productoRepository.save(p);
    }
}
