package com.ecommerce.store.config;

import com.ecommerce.store.model.Category;
import com.ecommerce.store.model.Product;
import com.ecommerce.store.model.ProductImage;
import com.ecommerce.store.model.ProductReview;
import com.ecommerce.store.model.Role;
import com.ecommerce.store.model.User;
import com.ecommerce.store.repository.CategoryRepository;
import com.ecommerce.store.repository.ProductRepository;
import com.ecommerce.store.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Objects;

@Configuration
public class DataSeeder {
    private static final String FALLBACK_IMAGE = "https://images.pexels.com/photos/5632402/pexels-photo-5632402.jpeg?auto=compress&cs=tinysrgb&w=1200";
    private static final Map<String, String> MAIN_IMAGE_BY_PRODUCT = Map.ofEntries(
        Map.entry("Smartphone Pro Max", "https://images.pexels.com/photos/404280/pexels-photo-404280.jpeg?auto=compress&cs=tinysrgb&w=1200"),
        Map.entry("Wireless Earbuds ANC", "https://images.pexels.com/photos/3780681/pexels-photo-3780681.jpeg?auto=compress&cs=tinysrgb&w=1200"),
        Map.entry("Ultrabook Air 14", "https://images.pexels.com/photos/18105/pexels-photo.jpg?auto=compress&cs=tinysrgb&w=1200"),
        Map.entry("Tablet Plus 11", "https://images.pexels.com/photos/1334597/pexels-photo-1334597.jpeg?auto=compress&cs=tinysrgb&w=1200"),
        Map.entry("Bluetooth Speaker Mini", "https://images.pexels.com/photos/63703/pexels-photo-63703.jpeg?auto=compress&cs=tinysrgb&w=1200"),
        Map.entry("4K Smart TV 43", "https://images.pexels.com/photos/678257/pexels-photo-678257.jpeg?auto=compress&cs=tinysrgb&w=1200"),

        Map.entry("Classic Fleece Hoodie", "https://images.pexels.com/photos/8532616/pexels-photo-8532616.jpeg?auto=compress&cs=tinysrgb&w=1200"),
        Map.entry("Running Sneakers", "https://images.pexels.com/photos/2529148/pexels-photo-2529148.jpeg?auto=compress&cs=tinysrgb&w=1200"),
        Map.entry("Smart Fitness Watch", "https://images.pexels.com/photos/393047/pexels-photo-393047.jpeg?auto=compress&cs=tinysrgb&w=1200"),
        Map.entry("Denim Jacket Classic", "https://images.pexels.com/photos/1124465/pexels-photo-1124465.jpeg?auto=compress&cs=tinysrgb&w=1200"),
        Map.entry("Casual Chinos", "https://images.pexels.com/photos/298863/pexels-photo-298863.jpeg?auto=compress&cs=tinysrgb&w=1200"),
        Map.entry("Leather Wallet", "https://images.pexels.com/photos/2079249/pexels-photo-2079249.jpeg?auto=compress&cs=tinysrgb&w=1200"),

        Map.entry("Ergo Comfort Chair", "https://images.pexels.com/photos/1957478/pexels-photo-1957478.jpeg?auto=compress&cs=tinysrgb&w=1200"),
        Map.entry("Smart LED Floor Lamp", "https://images.pexels.com/photos/112811/pexels-photo-112811.jpeg?auto=compress&cs=tinysrgb&w=1200"),
        Map.entry("Robot Vacuum Cleaner", "https://images.pexels.com/photos/4108711/pexels-photo-4108711.jpeg?auto=compress&cs=tinysrgb&w=1200"),
        Map.entry("Digital Air Fryer 5L", "https://images.pexels.com/photos/6996088/pexels-photo-6996088.jpeg?auto=compress&cs=tinysrgb&w=1200"),
        Map.entry("Memory Foam Pillow", "https://images.pexels.com/photos/6316059/pexels-photo-6316059.jpeg?auto=compress&cs=tinysrgb&w=1200"),
        Map.entry("Non-Stick Cookware Set", "https://images.pexels.com/photos/4226806/pexels-photo-4226806.jpeg?auto=compress&cs=tinysrgb&w=1200"),

        Map.entry("Clean Code Handbook", "https://images.pexels.com/photos/159866/books-book-pages-read-literature-159866.jpeg?auto=compress&cs=tinysrgb&w=1200"),
        Map.entry("Spring Boot in Action", "https://images.pexels.com/photos/590493/pexels-photo-590493.jpeg?auto=compress&cs=tinysrgb&w=1200"),
        Map.entry("Data Structures Explained", "https://images.pexels.com/photos/1370298/pexels-photo-1370298.jpeg?auto=compress&cs=tinysrgb&w=1200"),
        Map.entry("Design Patterns Made Easy", "https://images.pexels.com/photos/159711/books-bookstore-book-reading-159711.jpeg?auto=compress&cs=tinysrgb&w=1200"),
        Map.entry("Java Interview Mastery", "https://images.pexels.com/photos/694740/pexels-photo-694740.jpeg?auto=compress&cs=tinysrgb&w=1200"),

        Map.entry("Vitamin C Face Serum", "https://images.pexels.com/photos/3735657/pexels-photo-3735657.jpeg?auto=compress&cs=tinysrgb&w=1200"),
        Map.entry("Daily Moisturizer SPF 30", "https://images.pexels.com/photos/6621337/pexels-photo-6621337.jpeg?auto=compress&cs=tinysrgb&w=1200"),
        Map.entry("Hydrating Face Wash", "https://images.pexels.com/photos/6621339/pexels-photo-6621339.jpeg?auto=compress&cs=tinysrgb&w=1200"),
        Map.entry("Matte Lipstick Set", "https://images.pexels.com/photos/2533266/pexels-photo-2533266.jpeg?auto=compress&cs=tinysrgb&w=1200"),
        Map.entry("Hair Repair Mask", "https://images.pexels.com/photos/7262888/pexels-photo-7262888.jpeg?auto=compress&cs=tinysrgb&w=1200"),

        Map.entry("Eco Yoga Mat", "https://images.pexels.com/photos/3823039/pexels-photo-3823039.jpeg?auto=compress&cs=tinysrgb&w=1200"),
        Map.entry("Adjustable Dumbbell Set", "https://images.pexels.com/photos/841130/pexels-photo-841130.jpeg?auto=compress&cs=tinysrgb&w=1200"),
        Map.entry("Resistance Bands Kit", "https://images.pexels.com/photos/45056/pexels-photo-45056.jpeg?auto=compress&cs=tinysrgb&w=1200"),
        Map.entry("Cricket Bat Pro", "https://images.pexels.com/photos/3657154/pexels-photo-3657154.jpeg?auto=compress&cs=tinysrgb&w=1200"),
        Map.entry("Cycling Helmet", "https://images.pexels.com/photos/100582/pexels-photo-100582.jpeg?auto=compress&cs=tinysrgb&w=1200"),

        Map.entry("Whole Grain Oats 1kg", "https://images.pexels.com/photos/216951/pexels-photo-216951.jpeg?auto=compress&cs=tinysrgb&w=1200"),
        Map.entry("Organic Basmati Rice 5kg", "https://images.pexels.com/photos/7439124/pexels-photo-7439124.jpeg?auto=compress&cs=tinysrgb&w=1200"),
        Map.entry("Cold Pressed Olive Oil 1L", "https://images.pexels.com/photos/33783/olive-oil-salad-dressing-cooking-olive.jpg?auto=compress&cs=tinysrgb&w=1200"),
        Map.entry("Peanut Butter Crunchy 500g", "https://images.pexels.com/photos/4110251/pexels-photo-4110251.jpeg?auto=compress&cs=tinysrgb&w=1200"),
        Map.entry("Green Tea Bags 100", "https://images.pexels.com/photos/1417945/pexels-photo-1417945.jpeg?auto=compress&cs=tinysrgb&w=1200"),

        Map.entry("Remote Control Car", "https://images.pexels.com/photos/1324196/pexels-photo-1324196.jpeg?auto=compress&cs=tinysrgb&w=1200"),
        Map.entry("Building Blocks Set", "https://images.pexels.com/photos/163696/toy-blocks-colorful-child-163696.jpeg?auto=compress&cs=tinysrgb&w=1200"),
        Map.entry("Plush Teddy Bear", "https://images.pexels.com/photos/459976/pexels-photo-459976.jpeg?auto=compress&cs=tinysrgb&w=1200"),
        Map.entry("Puzzle Board Game", "https://images.pexels.com/photos/278918/pexels-photo-278918.jpeg?auto=compress&cs=tinysrgb&w=1200"),
        Map.entry("Action Figure Hero", "https://images.pexels.com/photos/6948928/pexels-photo-6948928.jpeg?auto=compress&cs=tinysrgb&w=1200"),

        Map.entry("Ergonomic Keyboard", "https://images.pexels.com/photos/2115257/pexels-photo-2115257.jpeg?auto=compress&cs=tinysrgb&w=1200"),
        Map.entry("Wireless Mouse Pro", "https://images.pexels.com/photos/2115217/pexels-photo-2115217.jpeg?auto=compress&cs=tinysrgb&w=1200"),
        Map.entry("A4 Notebook Pack", "https://images.pexels.com/photos/733857/pexels-photo-733857.jpeg?auto=compress&cs=tinysrgb&w=1200"),
        Map.entry("Desk Organizer Stand", "https://images.pexels.com/photos/669615/pexels-photo-669615.jpeg?auto=compress&cs=tinysrgb&w=1200"),
        Map.entry("Gel Pen Set", "https://images.pexels.com/photos/236111/pexels-photo-236111.jpeg?auto=compress&cs=tinysrgb&w=1200"),

        Map.entry("Whey Protein 1kg", "https://images.pexels.com/photos/6550875/pexels-photo-6550875.jpeg?auto=compress&cs=tinysrgb&w=1200"),
        Map.entry("Multivitamin Tablets", "https://images.pexels.com/photos/3683107/pexels-photo-3683107.jpeg?auto=compress&cs=tinysrgb&w=1200"),
        Map.entry("Digital Thermometer", "https://images.pexels.com/photos/4386466/pexels-photo-4386466.jpeg?auto=compress&cs=tinysrgb&w=1200"),
        Map.entry("Yoga Resistance Ring", "https://images.pexels.com/photos/3076516/pexels-photo-3076516.jpeg?auto=compress&cs=tinysrgb&w=1200"),
        Map.entry("Herbal Immunity Kadha", "https://images.pexels.com/photos/5946978/pexels-photo-5946978.jpeg?auto=compress&cs=tinysrgb&w=1200")
    );

    private static final Map<String, String> IMAGE_BY_KEY = Map.ofEntries(
        Map.entry("smartphone-main", "https://images.pexels.com/photos/404280/pexels-photo-404280.jpeg?auto=compress&cs=tinysrgb&w=1200"),
        Map.entry("smartphone-1", "https://images.pexels.com/photos/1092644/pexels-photo-1092644.jpeg?auto=compress&cs=tinysrgb&w=1200"),
        Map.entry("smartphone-2", "https://images.pexels.com/photos/699122/pexels-photo-699122.jpeg?auto=compress&cs=tinysrgb&w=1200"),

        Map.entry("earbuds-main", "https://images.pexels.com/photos/3780681/pexels-photo-3780681.jpeg?auto=compress&cs=tinysrgb&w=1200"),
        Map.entry("earbuds-1", "https://images.pexels.com/photos/577769/pexels-photo-577769.jpeg?auto=compress&cs=tinysrgb&w=1200"),
        Map.entry("earbuds-2", "https://images.pexels.com/photos/8534088/pexels-photo-8534088.jpeg?auto=compress&cs=tinysrgb&w=1200"),

        Map.entry("laptop-main", "https://images.pexels.com/photos/18105/pexels-photo.jpg?auto=compress&cs=tinysrgb&w=1200"),
        Map.entry("laptop-1", "https://images.pexels.com/photos/1229861/pexels-photo-1229861.jpeg?auto=compress&cs=tinysrgb&w=1200"),
        Map.entry("laptop-2", "https://images.pexels.com/photos/374074/pexels-photo-374074.jpeg?auto=compress&cs=tinysrgb&w=1200"),

        Map.entry("hoodie-main", "https://images.pexels.com/photos/8532616/pexels-photo-8532616.jpeg?auto=compress&cs=tinysrgb&w=1200"),
        Map.entry("sneakers-main", "https://images.pexels.com/photos/2529148/pexels-photo-2529148.jpeg?auto=compress&cs=tinysrgb&w=1200"),
        Map.entry("sneakers-1", "https://images.pexels.com/photos/1456706/pexels-photo-1456706.jpeg?auto=compress&cs=tinysrgb&w=1200"),
        Map.entry("sneakers-2", "https://images.pexels.com/photos/19090/pexels-photo.jpg?auto=compress&cs=tinysrgb&w=1200"),

        Map.entry("watch-main", "https://images.pexels.com/photos/393047/pexels-photo-393047.jpeg?auto=compress&cs=tinysrgb&w=1200"),
        Map.entry("watch-1", "https://images.pexels.com/photos/9978720/pexels-photo-9978720.jpeg?auto=compress&cs=tinysrgb&w=1200"),
        Map.entry("watch-2", "https://images.pexels.com/photos/437038/pexels-photo-437038.jpeg?auto=compress&cs=tinysrgb&w=1200"),

        Map.entry("chair-main", "https://images.pexels.com/photos/1957478/pexels-photo-1957478.jpeg?auto=compress&cs=tinysrgb&w=1200"),
        Map.entry("chair-1", "https://images.pexels.com/photos/586763/pexels-photo-586763.jpeg?auto=compress&cs=tinysrgb&w=1200"),
        Map.entry("chair-2", "https://images.pexels.com/photos/6186529/pexels-photo-6186529.jpeg?auto=compress&cs=tinysrgb&w=1200"),

        Map.entry("lamp-main", "https://images.pexels.com/photos/112811/pexels-photo-112811.jpeg?auto=compress&cs=tinysrgb&w=1200"),
        Map.entry("vacuum-main", "https://images.pexels.com/photos/4108711/pexels-photo-4108711.jpeg?auto=compress&cs=tinysrgb&w=1200"),
        Map.entry("vacuum-1", "https://images.pexels.com/photos/4108714/pexels-photo-4108714.jpeg?auto=compress&cs=tinysrgb&w=1200"),
        Map.entry("vacuum-2", "https://images.pexels.com/photos/4239032/pexels-photo-4239032.jpeg?auto=compress&cs=tinysrgb&w=1200"),

        Map.entry("book-main", "https://images.pexels.com/photos/159866/books-book-pages-read-literature-159866.jpeg?auto=compress&cs=tinysrgb&w=1200"),
        Map.entry("book2-main", "https://images.pexels.com/photos/590493/pexels-photo-590493.jpeg?auto=compress&cs=tinysrgb&w=1200"),

        Map.entry("serum-main", "https://images.pexels.com/photos/3735657/pexels-photo-3735657.jpeg?auto=compress&cs=tinysrgb&w=1200"),
        Map.entry("moist-main", "https://images.pexels.com/photos/6621337/pexels-photo-6621337.jpeg?auto=compress&cs=tinysrgb&w=1200"),
        Map.entry("moist-1", "https://images.pexels.com/photos/6621351/pexels-photo-6621351.jpeg?auto=compress&cs=tinysrgb&w=1200"),
        Map.entry("moist-2", "https://images.pexels.com/photos/6621268/pexels-photo-6621268.jpeg?auto=compress&cs=tinysrgb&w=1200"),

        Map.entry("yoga-main", "https://images.pexels.com/photos/3823039/pexels-photo-3823039.jpeg?auto=compress&cs=tinysrgb&w=1200"),
        Map.entry("dumbbell-main", "https://images.pexels.com/photos/841130/pexels-photo-841130.jpeg?auto=compress&cs=tinysrgb&w=1200"),
        Map.entry("oats-main", "https://images.pexels.com/photos/216951/pexels-photo-216951.jpeg?auto=compress&cs=tinysrgb&w=1200"),

        Map.entry("toycar-main", "https://images.pexels.com/photos/163036/mario-luigi-yoschi-figures-163036.jpeg?auto=compress&cs=tinysrgb&w=1200"),
        Map.entry("toycar-1", "https://images.pexels.com/photos/1324196/pexels-photo-1324196.jpeg?auto=compress&cs=tinysrgb&w=1200"),
        Map.entry("toycar-2", "https://images.pexels.com/photos/919073/pexels-photo-919073.jpeg?auto=compress&cs=tinysrgb&w=1200")
    );

    @Bean
    CommandLineRunner seedData(CategoryRepository categoryRepository,
                               ProductRepository productRepository,
                               UserRepository userRepository,
                               PasswordEncoder passwordEncoder) {
        return args -> {
            ensureAdminUser(userRepository, passwordEncoder);

            Category electronics = ensureCategory(categoryRepository, "Electronics");
            Category fashion = ensureCategory(categoryRepository, "Fashion");
            Category home = ensureCategory(categoryRepository, "Home");
            Category books = ensureCategory(categoryRepository, "Books");
            Category beauty = ensureCategory(categoryRepository, "Beauty");
            Category sports = ensureCategory(categoryRepository, "Sports");
            Category grocery = ensureCategory(categoryRepository, "Grocery");
            Category toys = ensureCategory(categoryRepository, "Toys");
            Category office = ensureCategory(categoryRepository, "Office");
            Category health = ensureCategory(categoryRepository, "Health");

            Product phone = ensureProduct(productRepository, "Smartphone Pro Max", "Flagship camera phone with all-day battery.",
                "749.99", img("smartphone-main"), "NovaTech",
                "6.7 inch AMOLED display, 256GB storage, 5G, IP68 water resistance.", 31, electronics);
            Product earbuds = ensureProduct(productRepository, "Wireless Earbuds ANC", "Compact earbuds with deep bass and noise cancellation.",
                "89.99", img("earbuds-main"), "SoundPeak",
                "30-hour battery, Bluetooth 5.3, fast pair, dual mic ENC calling.", 52, electronics);
            Product laptop = ensureProduct(productRepository, "Ultrabook Air 14", "Thin and light laptop for coding and office work.",
                "999.99", img("laptop-main"), "ByteCore",
                "Intel i7, 16GB RAM, 512GB SSD, full-HD anti-glare panel.", 18, electronics);
            Product hoodie = ensureProduct(productRepository, "Classic Fleece Hoodie", "Premium cotton hoodie for daily comfort.",
                "54.99", img("hoodie-main"), "UrbanThread",
                "Brushed fleece interior, relaxed fit, machine washable fabric.", 40, fashion);
            Product sneakers = ensureProduct(productRepository, "Running Sneakers", "Lightweight sneakers with strong grip and cushioning.",
                "79.99", img("sneakers-main"), "StrideX",
                "Breathable mesh upper, anti-slip sole, suitable for road runs.", 63, fashion);
            Product watch = ensureProduct(productRepository, "Smart Fitness Watch", "Fitness tracking watch with heart and sleep monitor.",
                "119.99", img("watch-main"), "PulseFit",
                "AMOLED display, 10-day battery, GPS, 100+ workout modes.", 36, fashion);
            Product chair = ensureProduct(productRepository, "Ergo Comfort Chair", "Ergonomic office chair with lumbar support.",
                "179.99", img("chair-main"), "WorkNest",
                "Adjustable armrest, breathable mesh back, tilt lock mechanism.", 21, home);
            Product lamp = ensureProduct(productRepository, "Smart LED Floor Lamp", "Ambient lighting with app control and presets.",
                "69.99", img("lamp-main"), "LumaHome",
                "Voice control, 16M colors, timer scheduling, low power draw.", 44, home);
            Product vacuum = ensureProduct(productRepository, "Robot Vacuum Cleaner", "Smart home robot vacuum with mapping.",
                "259.99", img("vacuum-main"), "CleanBot",
                "Lidar mapping, app scheduling, 3000Pa suction, auto-dock charging.", 22, home);
            Product book1 = ensureProduct(productRepository, "Clean Code Handbook", "Practical guide to writing maintainable software.",
                "29.99", img("book-main"), "CodePress",
                "Covers refactoring patterns, architecture habits, and readability.", 80, books);
            Product book2 = ensureProduct(productRepository, "Spring Boot in Action", "Beginner-friendly Java backend development book.",
                "34.99", img("book2-main"), "TechShelf",
                "REST APIs, security, data JPA, and deployment fundamentals.", 52, books);
            Product serum = ensureProduct(productRepository, "Vitamin C Face Serum", "Brightening serum for daily skincare routine.",
                "24.99", img("serum-main"), "GlowLab",
                "Stable vitamin C blend, hyaluronic support, non-sticky finish.", 90, beauty);
            Product moisturizer = ensureProduct(productRepository, "Daily Moisturizer SPF 30", "Hydrating moisturizer with sun protection.",
                "19.99", img("moist-main"), "DermaLeaf",
                "Broad-spectrum SPF, light texture, suitable for normal to dry skin.", 71, beauty);
            Product yoga = ensureProduct(productRepository, "Eco Yoga Mat", "Comfortable anti-slip mat for yoga and workouts.",
                "39.99", img("yoga-main"), "ZenMove",
                "6mm thick, sweat resistant, carry strap included.", 55, sports);
            Product dumbbell = ensureProduct(productRepository, "Adjustable Dumbbell Set", "Space-saving dumbbell pair for strength training.",
                "119.99", img("dumbbell-main"), "IronFlex",
                "Quick dial mechanism, 2.5kg to 24kg range, steel plates.", 16, sports);
            Product oats = ensureProduct(productRepository, "Whole Grain Oats 1kg", "High fiber oats for healthy breakfast bowls.",
                "6.99", img("oats-main"), "NutriDaily",
                "Rich in fiber and protein, no added sugar, quick-cook format.", 130, grocery);
            Product toyCar = ensureProduct(productRepository, "Remote Control Car", "Rechargeable RC car with LED lighting.",
                "29.99", img("toycar-main"), "RoboKid",
                "2.4GHz remote, drift wheels, rechargeable battery, age 6+.", 48, toys);

            ensureProduct(productRepository, "Tablet Plus 11", "Portable tablet for work, study, and entertainment.",
                "399.99", "https://images.pexels.com/photos/1334597/pexels-photo-1334597.jpeg?auto=compress&cs=tinysrgb&w=1200", "NovaTech",
                "11-inch display, 128GB storage, stylus support, all-day battery.", 35, electronics);
            ensureProduct(productRepository, "Bluetooth Speaker Mini", "Compact speaker with punchy sound and rich bass.",
                "49.99", "https://images.pexels.com/photos/63703/pexels-photo-63703.jpeg?auto=compress&cs=tinysrgb&w=1200", "SoundPeak",
                "12-hour battery, IPX5 splash resistance, Bluetooth 5.2 connectivity.", 70, electronics);
            ensureProduct(productRepository, "4K Smart TV 43", "Ultra HD smart television with vivid color output.",
                "519.99", "https://images.pexels.com/photos/678257/pexels-photo-678257.jpeg?auto=compress&cs=tinysrgb&w=1200", "ViewMax",
                "43-inch 4K panel, HDR support, built-in apps, dual-band Wi-Fi.", 22, electronics);

            ensureProduct(productRepository, "Denim Jacket Classic", "Stylish denim jacket for everyday layering.",
                "64.99", "https://images.pexels.com/photos/1124465/pexels-photo-1124465.jpeg?auto=compress&cs=tinysrgb&w=1200", "UrbanThread",
                "Durable fabric, regular fit, button closure, machine washable.", 42, fashion);
            ensureProduct(productRepository, "Casual Chinos", "Comfort fit chinos for office and casual wear.",
                "39.99", "https://images.pexels.com/photos/298863/pexels-photo-298863.jpeg?auto=compress&cs=tinysrgb&w=1200", "StrideX",
                "Stretch blend, tapered cut, wrinkle-resistant finish.", 58, fashion);
            ensureProduct(productRepository, "Leather Wallet", "Premium bi-fold wallet with card and cash slots.",
                "24.99", "https://images.pexels.com/photos/2079249/pexels-photo-2079249.jpeg?auto=compress&cs=tinysrgb&w=1200", "UrbanThread",
                "Genuine leather, slim design, RFID-safe lining.", 75, fashion);

            ensureProduct(productRepository, "Digital Air Fryer 5L", "Healthy oil-free cooking appliance for quick meals.",
                "109.99", "https://images.pexels.com/photos/6996088/pexels-photo-6996088.jpeg?auto=compress&cs=tinysrgb&w=1200", "LumaHome",
                "5L basket, touch panel presets, auto shut-off safety.", 33, home);
            ensureProduct(productRepository, "Memory Foam Pillow", "Soft support pillow for neck and back comfort.",
                "27.99", "https://images.pexels.com/photos/6316059/pexels-photo-6316059.jpeg?auto=compress&cs=tinysrgb&w=1200", "HomeNest",
                "Breathable cover, ergonomic contour, washable outer fabric.", 66, home);
            ensureProduct(productRepository, "Non-Stick Cookware Set", "Versatile cookware set for daily family cooking.",
                "89.99", "https://images.pexels.com/photos/4226806/pexels-photo-4226806.jpeg?auto=compress&cs=tinysrgb&w=1200", "CookEase",
                "5-piece set, induction compatible, heat-safe handles.", 29, home);

            ensureProduct(productRepository, "Data Structures Explained", "Core data structures made simple with examples.",
                "24.99", "https://images.pexels.com/photos/1370298/pexels-photo-1370298.jpeg?auto=compress&cs=tinysrgb&w=1200", "CodePress",
                "Arrays, trees, graphs, and practical complexity insights.", 61, books);
            ensureProduct(productRepository, "Design Patterns Made Easy", "Learn popular software design patterns step-by-step.",
                "31.99", "https://images.pexels.com/photos/159711/books-bookstore-book-reading-159711.jpeg?auto=compress&cs=tinysrgb&w=1200", "TechShelf",
                "Factory, strategy, observer, and architecture best practices.", 48, books);
            ensureProduct(productRepository, "Java Interview Mastery", "Practice-focused guide for Java and Spring interviews.",
                "22.99", "https://images.pexels.com/photos/694740/pexels-photo-694740.jpeg?auto=compress&cs=tinysrgb&w=1200", "CareerReads",
                "500+ Q&A, coding drills, and system design interview tips.", 53, books);

            ensureProduct(productRepository, "Hydrating Face Wash", "Gentle face cleanser for daily fresh skin.",
                "14.99", "https://images.pexels.com/photos/6621339/pexels-photo-6621339.jpeg?auto=compress&cs=tinysrgb&w=1200", "GlowLab",
                "Soap-free formula with aloe and niacinamide support.", 88, beauty);
            ensureProduct(productRepository, "Matte Lipstick Set", "Long-wear matte shades for all-day makeup looks.",
                "18.99", "https://images.pexels.com/photos/2533266/pexels-photo-2533266.jpeg?auto=compress&cs=tinysrgb&w=1200", "DermaLeaf",
                "6-color set, smudge-resistant texture, lightweight finish.", 73, beauty);
            ensureProduct(productRepository, "Hair Repair Mask", "Deep conditioning mask for dry and damaged hair.",
                "16.99", "https://images.pexels.com/photos/7262888/pexels-photo-7262888.jpeg?auto=compress&cs=tinysrgb&w=1200", "GlowLab",
                "Argan and keratin blend, sulfate free, weekly use formula.", 64, beauty);

            ensureProduct(productRepository, "Resistance Bands Kit", "Multi-strength bands for home strength workouts.",
                "25.99", "https://images.pexels.com/photos/45056/pexels-photo-45056.jpeg?auto=compress&cs=tinysrgb&w=1200", "IronFlex",
                "5 resistance levels, door anchor, travel-friendly pouch.", 60, sports);
            ensureProduct(productRepository, "Cricket Bat Pro", "Balanced bat built for power and control shots.",
                "59.99", "https://images.pexels.com/photos/3657154/pexels-photo-3657154.jpeg?auto=compress&cs=tinysrgb&w=1200", "PlayMax",
                "Light pickup, durable willow profile, anti-slip grip.", 34, sports);
            ensureProduct(productRepository, "Cycling Helmet", "Protective helmet designed for daily city rides.",
                "34.99", "https://images.pexels.com/photos/100582/pexels-photo-100582.jpeg?auto=compress&cs=tinysrgb&w=1200", "ZenMove",
                "Adjustable strap, ventilation channels, impact-resistant shell.", 47, sports);

            ensureProduct(productRepository, "Organic Basmati Rice 5kg", "Premium long-grain rice for everyday cooking.",
                "19.99", "https://images.pexels.com/photos/7439124/pexels-photo-7439124.jpeg?auto=compress&cs=tinysrgb&w=1200", "NutriDaily",
                "Aromatic grains, aged quality, naturally gluten free.", 98, grocery);
            ensureProduct(productRepository, "Cold Pressed Olive Oil 1L", "Healthy cooking oil with rich natural flavor.",
                "13.99", "https://images.pexels.com/photos/33783/olive-oil-salad-dressing-cooking-olive.jpg?auto=compress&cs=tinysrgb&w=1200", "PureHarvest",
                "Extra virgin grade, cold pressed extraction, heart-friendly fats.", 91, grocery);
            ensureProduct(productRepository, "Peanut Butter Crunchy 500g", "Protein-rich crunchy spread for snacks and breakfast.",
                "8.49", "https://images.pexels.com/photos/4110251/pexels-photo-4110251.jpeg?auto=compress&cs=tinysrgb&w=1200", "NutriDaily",
                "High protein, no trans fat, delicious roasted peanut taste.", 112, grocery);
            ensureProduct(productRepository, "Green Tea Bags 100", "Refreshing antioxidant-rich tea for daily wellness.",
                "7.99", "https://images.pexels.com/photos/1417945/pexels-photo-1417945.jpeg?auto=compress&cs=tinysrgb&w=1200", "FreshLeaf",
                "100 tea bags, smooth flavor, no artificial additives.", 125, grocery);

            ensureProduct(productRepository, "Building Blocks Set", "Creative construction toy set for young builders.",
                "32.99", "https://images.pexels.com/photos/163696/toy-blocks-colorful-child-163696.jpeg?auto=compress&cs=tinysrgb&w=1200", "RoboKid",
                "150 pieces, safe edges, educational and fun activity.", 59, toys);
            ensureProduct(productRepository, "Plush Teddy Bear", "Soft and cuddly teddy bear for all age groups.",
                "18.99", "https://images.pexels.com/photos/459976/pexels-photo-459976.jpeg?auto=compress&cs=tinysrgb&w=1200", "HappyKids",
                "Premium plush fabric, child-safe stitching, gift ready.", 82, toys);
            ensureProduct(productRepository, "Puzzle Board Game", "Brain-teasing puzzle game for family game nights.",
                "21.99", "https://images.pexels.com/photos/278918/pexels-photo-278918.jpeg?auto=compress&cs=tinysrgb&w=1200", "MindPlay",
                "500+ puzzle pieces, reusable board, improves concentration.", 50, toys);
            ensureProduct(productRepository, "Action Figure Hero", "Collectible action figure with moveable joints.",
                "17.99", "https://images.pexels.com/photos/6948928/pexels-photo-6948928.jpeg?auto=compress&cs=tinysrgb&w=1200", "RoboKid",
                "Detailed design, durable plastic, accessories included.", 68, toys);

            ensureProduct(productRepository, "Ergonomic Keyboard", "Comfort keyboard for long typing sessions.",
                "44.99", "https://images.pexels.com/photos/2115257/pexels-photo-2115257.jpeg?auto=compress&cs=tinysrgb&w=1200", "WorkNest",
                "Split layout, cushioned wrist support, quiet tactile keys.", 46, office);
            ensureProduct(productRepository, "Wireless Mouse Pro", "Precise wireless mouse for office productivity.",
                "22.99", "https://images.pexels.com/photos/2115217/pexels-photo-2115217.jpeg?auto=compress&cs=tinysrgb&w=1200", "WorkNest",
                "Adjustable DPI, silent clicks, long battery life.", 74, office);
            ensureProduct(productRepository, "A4 Notebook Pack", "Pack of ruled notebooks for study and notes.",
                "11.99", "https://images.pexels.com/photos/733857/pexels-photo-733857.jpeg?auto=compress&cs=tinysrgb&w=1200", "PaperFlow",
                "5 notebooks, thick paper, durable stitched binding.", 109, office);
            ensureProduct(productRepository, "Desk Organizer Stand", "Multi-compartment desk organizer for clean workspace.",
                "15.99", "https://images.pexels.com/photos/590493/pexels-photo-590493.jpeg?auto=compress&cs=tinysrgb&w=1200", "DeskCraft",
                "Metal mesh build, pen slots, document holder tray.", 57, office);
            ensureProduct(productRepository, "Gel Pen Set", "Smooth-flow gel pens for writing and journaling.",
                "9.99", "https://images.pexels.com/photos/236111/pexels-photo-236111.jpeg?auto=compress&cs=tinysrgb&w=1200", "PaperFlow",
                "20 pens, quick-dry ink, assorted vibrant colors.", 126, office);

            ensureProduct(productRepository, "Whey Protein 1kg", "High quality whey for muscle recovery and strength.",
                "39.99", "https://images.pexels.com/photos/6550875/pexels-photo-6550875.jpeg?auto=compress&cs=tinysrgb&w=1200", "FitCore",
                "24g protein/serving, low sugar, fast absorption blend.", 54, health);
            ensureProduct(productRepository, "Multivitamin Tablets", "Daily vitamin support for active lifestyle.",
                "14.99", "https://images.pexels.com/photos/3683107/pexels-photo-3683107.jpeg?auto=compress&cs=tinysrgb&w=1200", "WellnessPlus",
                "60 tablets, immunity blend, essential daily nutrients.", 88, health);
            ensureProduct(productRepository, "Digital Thermometer", "Fast and accurate thermometer for home use.",
                "12.49", "https://images.pexels.com/photos/4386466/pexels-photo-4386466.jpeg?auto=compress&cs=tinysrgb&w=1200", "CareMed",
                "Quick reading, fever alarm, easy-to-read digital display.", 67, health);
            ensureProduct(productRepository, "Yoga Resistance Ring", "Pilates resistance ring for flexibility and strength.",
                "16.49", "https://images.pexels.com/photos/3076516/pexels-photo-3076516.jpeg?auto=compress&cs=tinysrgb&w=1200", "ZenMove",
                "Lightweight ring, anti-slip grip, home workout friendly.", 62, health);
            ensureProduct(productRepository, "Herbal Immunity Kadha", "Traditional herbal mix to support immunity daily.",
                "10.99", "https://images.pexels.com/photos/5946978/pexels-photo-5946978.jpeg?auto=compress&cs=tinysrgb&w=1200", "AyuHerb",
                "Natural herbs, caffeine free, warm wellness drink.", 94, health);

            addImages(phone, img("smartphone-1"), img("smartphone-2"));
            addImages(earbuds, img("earbuds-1"), img("earbuds-2"));
            addImages(laptop, img("laptop-1"), img("laptop-2"));
            addImages(chair, img("chair-1"), img("chair-2"));
            addImages(sneakers, img("sneakers-1"), img("sneakers-2"));
            addImages(vacuum, img("vacuum-1"), img("vacuum-2"));
            addImages(watch, img("watch-1"), img("watch-2"));
            addImages(moisturizer, img("moist-1"), img("moist-2"));
            addImages(toyCar, img("toycar-1"), img("toycar-2"));

            addReviews(phone,
                new String[]{"Ravi", "Aisha", "Karan"},
                new int[]{5, 4, 5},
                new String[]{
                    "Camera quality is amazing and battery lasts all day.",
                    "Very smooth performance. Charger could be faster.",
                    "Best phone I bought this year."
                });
            addReviews(laptop,
                new String[]{"Neha", "Arjun"},
                new int[]{5, 4},
                new String[]{
                    "Perfect for coding and online classes. Lightweight too.",
                    "Display is great and keyboard feels premium."
                });
            addReviews(chair,
                new String[]{"Madhav", "Pooja"},
                new int[]{4, 5},
                new String[]{
                    "Back pain reduced after using it for a week.",
                    "Easy to assemble and very comfortable."
                });
            addReviews(yoga,
                new String[]{"Ira", "Sonia"},
                new int[]{5, 4},
                new String[]{
                    "Excellent grip, no slipping during workouts.",
                    "Good quality mat with enough cushioning."
                });
            addReviews(watch,
                new String[]{"Aman", "Divya", "Nihar"},
                new int[]{4, 5, 5},
                new String[]{
                    "Accurate tracking and battery lasts long.",
                    "Great value for money and looks premium.",
                    "Workout tracking is surprisingly detailed."
                });
            addReviews(vacuum,
                new String[]{"Rahul", "Priya", "Meera"},
                new int[]{5, 4, 4},
                new String[]{
                    "Makes daily cleaning effortless.",
                    "Good suction and mapping, app could be faster.",
                    "Saves a lot of time every day."
                });

            productRepository.save(phone);
            productRepository.save(earbuds);
            productRepository.save(laptop);
            productRepository.save(chair);
            productRepository.save(sneakers);
            productRepository.save(vacuum);
            productRepository.save(watch);
            productRepository.save(moisturizer);
            productRepository.save(toyCar);
            productRepository.save(yoga);

            syncCuratedImages(productRepository);
        };
    }

    private Category ensureCategory(CategoryRepository categoryRepository, String name) {
        return categoryRepository.findByName(name).orElseGet(() -> categoryRepository.save(new Category(name)));
    }

    private Product ensureProduct(ProductRepository repository, String name, String description, String price, String image,
                                  String brand, String details, int stock, Category category) {
        if (repository.existsByName(name)) {
            return repository.findByName(name).orElseThrow();
        }
        return saveProduct(repository, name, description, price, image, brand, details, stock, category);
    }

    private Product saveProduct(ProductRepository repository, String name, String description, String price, String image,
                                String brand, String details, int stock, Category category) {
        return repository.save(new Product(
            name,
            description,
            new BigDecimal(price),
            image,
            brand,
            details,
            stock,
            category.getId(),
            category.getName()
        ));
    }

    private void addImages(Product product, String... urls) {
        if (!product.getImages().isEmpty()) {
            return;
        }
        for (String url : urls) {
            product.getImages().add(new ProductImage(url));
        }
    }

    private void addReviews(Product product, String[] names, int[] ratings, String[] comments) {
        if (!product.getReviews().isEmpty()) {
            return;
        }
        for (int i = 0; i < names.length; i++) {
            product.getReviews().add(new ProductReview(names[i], ratings[i], comments[i]));
        }
    }

    private void ensureAdminUser(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        if (userRepository.countByRole(Role.ADMIN) > 0) {
            return;
        }
        User admin = new User();
        admin.setEmail("admin@javashop.com");
        admin.setFullName("Store Admin");
        admin.setPhoneNumber("9999999999");
        admin.setAddressLine("Admin HQ");
        admin.setCity("Bangalore");
        admin.setState("Karnataka");
        admin.setPostalCode("560001");
        admin.setRole(Role.ADMIN);
        admin.setPassword(passwordEncoder.encode("admin123"));
        userRepository.save(admin);
    }

    private String img(String key) {
        return IMAGE_BY_KEY.getOrDefault(key, FALLBACK_IMAGE);
    }

    private void syncCuratedImages(ProductRepository productRepository) {
        for (Product product : productRepository.findAll()) {
            boolean changed = false;
            String curatedMain = MAIN_IMAGE_BY_PRODUCT.get(product.getName());
            if (curatedMain != null && !Objects.equals(product.getImageUrl(), curatedMain)) {
                product.setImageUrl(curatedMain);
                changed = true;
            }

            List<String> galleryKeys = galleryImageKeysForProduct(product.getName());
            if (!galleryKeys.isEmpty()) {
                product.getImages().clear();
                for (String galleryKey : galleryKeys) {
                    product.getImages().add(new ProductImage(img(galleryKey)));
                }
                changed = true;
            }

            if (changed) {
                productRepository.save(product);
            }
        }
    }

    private String mainImageKeyForProduct(String productName) {
        return switch (productName) {
            case "Smartphone Pro Max" -> "smartphone-main";
            case "Wireless Earbuds ANC" -> "earbuds-main";
            case "Ultrabook Air 14" -> "laptop-main";
            case "Classic Fleece Hoodie" -> "hoodie-main";
            case "Running Sneakers" -> "sneakers-main";
            case "Smart Fitness Watch" -> "watch-main";
            case "Ergo Comfort Chair" -> "chair-main";
            case "Smart LED Floor Lamp" -> "lamp-main";
            case "Robot Vacuum Cleaner" -> "vacuum-main";
            case "Clean Code Handbook" -> "book-main";
            case "Spring Boot in Action" -> "book2-main";
            case "Vitamin C Face Serum" -> "serum-main";
            case "Daily Moisturizer SPF 30" -> "moist-main";
            case "Eco Yoga Mat" -> "yoga-main";
            case "Adjustable Dumbbell Set" -> "dumbbell-main";
            case "Whole Grain Oats 1kg" -> "oats-main";
            case "Remote Control Car" -> "toycar-main";
            default -> null;
        };
    }

    private List<String> galleryImageKeysForProduct(String productName) {
        return switch (productName) {
            case "Smartphone Pro Max" -> List.of("smartphone-1", "smartphone-2");
            case "Wireless Earbuds ANC" -> List.of("earbuds-1", "earbuds-2");
            case "Ultrabook Air 14" -> List.of("laptop-1", "laptop-2");
            case "Ergo Comfort Chair" -> List.of("chair-1", "chair-2");
            case "Running Sneakers" -> List.of("sneakers-1", "sneakers-2");
            case "Robot Vacuum Cleaner" -> List.of("vacuum-1", "vacuum-2");
            case "Smart Fitness Watch" -> List.of("watch-1", "watch-2");
            case "Daily Moisturizer SPF 30" -> List.of("moist-1", "moist-2");
            case "Remote Control Car" -> List.of("toycar-1", "toycar-2");
            default -> List.of();
        };
    }
}
