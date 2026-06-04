package com.dev.hexagonal_commerce_system.infrastructure.adapters.input;

import com.dev.hexagonal_commerce_system.domain.model.Category;
import com.dev.hexagonal_commerce_system.domain.model.Product;
import com.dev.hexagonal_commerce_system.domain.model.User;
import com.dev.hexagonal_commerce_system.domain.service.CategoryService;
import com.dev.hexagonal_commerce_system.domain.service.ProductService;
import com.dev.hexagonal_commerce_system.domain.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;


@Controller
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminRestAdapter {

    private final UserService userService;
    private final CategoryService categoryService;
    private final ProductService productService;
    private static final String REDIRECT_ADMIN_PRODUCTS = "redirect:/admin/products";
    private static final String REDIRECT_ADMIN_CATEGORIES = "redirect:/admin/categories";
    private static final String VIEW_CATEGORIES = "categories";


    @GetMapping("/index")
    public String index(Model model) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        model.addAttribute("username", username);
        return "index";
    }

    @GetMapping("login")
    public ModelAndView adminLogin(@RequestParam(required = false) String error) {
        ModelAndView mv = new ModelAndView("adminlogin");
        if (error != null) {
            mv.addObject("msg", "Invalid username or password. Please try again.");
        }
        return mv;
    }

    @GetMapping(value = { "/", "Dashboard" })
    public ModelAndView adminHome() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        ModelAndView mv = new ModelAndView("adminHome");
        mv.addObject("admin", authentication.getName());
        return mv;
    }

    @GetMapping("categories")
    public ModelAndView getCategories() {
        ModelAndView mView = new ModelAndView(VIEW_CATEGORIES);
        List<Category> categories = this.categoryService.getCategories();
        mView.addObject(VIEW_CATEGORIES, categories);
        return mView;
    }

    @PostMapping("/categories")
    public String addCategory(@RequestParam("categoryname") String categoryName) {
        this.categoryService.addCategory(categoryName);
        return "redirect:categories";
    }

    @PostMapping("categories/delete")
    public String deleteCategory(@RequestParam("id") Long id) {
        this.categoryService.deleteCategory(id);
        return REDIRECT_ADMIN_CATEGORIES;
    }

    @PostMapping("categories/update")
    public String updateCategory(@RequestParam("categoryid") Long id,
                                 @RequestParam("categoryname") String categoryname) {
        this.categoryService.updateCategory(id, categoryname);
        return REDIRECT_ADMIN_CATEGORIES;
    }

    @GetMapping("products")
    public ModelAndView getProducts() {
        ModelAndView mView = new ModelAndView("products");

        List<Product> products = this.productService.getAllProducts();

        if (products.isEmpty()) {
            mView.addObject("msg", "No products are available");
        } else {
            mView.addObject("products", products);
        }
        return mView;
    }

    @GetMapping("products/add")
    public ModelAndView addProduct() {
        ModelAndView mView = new ModelAndView("productsAdd");
        List<Category> categories = this.categoryService.getCategories();
        mView.addObject(VIEW_CATEGORIES, categories);
        return mView;
    }

    @PostMapping("products/add")
    public String addProduct(@RequestParam("name") String name, @RequestParam("categoryid") Long categoryId,
                             @RequestParam("price") int price, @RequestParam("weight") int weight,
                             @RequestParam("quantity") int quantity, @RequestParam("description") String description,
                             @RequestParam("productImage") String productImage) {
        Product product = buildProduct(name, categoryId, price, weight, quantity, description, productImage);
        this.productService.createProduct(product);
        return REDIRECT_ADMIN_PRODUCTS;
    }

    @GetMapping("products/update/{id}")
    public ModelAndView getUpdateProductPage(@PathVariable("id") Long id) {

        ModelAndView mView = new ModelAndView("productsUpdate");
        Product product = this.productService.getProductById(id);
        List<Category> categories = this.categoryService.getCategories();

        mView.addObject(VIEW_CATEGORIES, categories);
        mView.addObject("product", product);
        return mView;
    }

    @PostMapping("products/update/{id}")
    public String updateProduct(@PathVariable("id") Long id, @RequestParam("name") String name,
                                @RequestParam("categoryid") Long categoryId, @RequestParam("price") int price,
                                @RequestParam("weight") int weight, @RequestParam("quantity") int quantity,
                                @RequestParam("description") String description, @RequestParam("productImage") String productImage) {
        Product product = buildProduct(name, categoryId, price, weight, quantity, description, productImage);
        this.productService.updateProduct(id, product);
        return REDIRECT_ADMIN_PRODUCTS;
    }

    @PostMapping("products/delete")
    public String removeProduct(@RequestParam("id") Long id) {
        this.productService.deleteProductById(id);
        return REDIRECT_ADMIN_PRODUCTS;
    }

    @PostMapping("products")
    public String redirectProductsPost() {
        return REDIRECT_ADMIN_CATEGORIES;
    }

    @GetMapping("customers")
    public ModelAndView getCustomerDetail() {
        ModelAndView mView = new ModelAndView("displayCustomers");
        List<User> users = this.userService.getAllUsers();
        mView.addObject("customers", users);
        return mView;
    }

    @GetMapping("profileDisplay")
    public String profileDisplay(Model model) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = this.userService.getUserByUsername(username);

        if (user != null) {
            model.addAttribute("userid", user.getId());
            model.addAttribute("username", user.getUsername());
            model.addAttribute("email", user.getEmail());
            model.addAttribute("password", "");
            model.addAttribute("address", user.getAddress());
        } else {
            model.addAttribute("msg", "User not found");
        }
        return "updateProfile";
    }

    @PostMapping("updateuser")
    public String updateUserProfile(@RequestParam("userid") Long userid, @RequestParam("username") String username,
                                    @RequestParam("email") String email, @RequestParam("password") String password,
                                    @RequestParam("address") String address) {
        User updatedUser = this.userService.updateUserProfile(userid, username, email, password, address);
        if (updatedUser != null) {
            refreshAuthenticatedPrincipal(username);
        }
        return "redirect:index";
    }

    private void refreshAuthenticatedPrincipal(String username) {
        Authentication currentAuthentication = SecurityContextHolder.getContext().getAuthentication();
        Authentication newAuthentication = new UsernamePasswordAuthenticationToken(
                username,
                currentAuthentication.getCredentials(),
                currentAuthentication.getAuthorities());
        SecurityContextHolder.getContext().setAuthentication(newAuthentication);
    }

    private Product buildProduct(String name, Long categoryId, int price, int weight, int quantity,
                                 String description, String productImage) {
        Category category = this.categoryService.getCategory(categoryId);
        Product product = new Product();
        product.setName(name);
        product.setCategory(category);
        product.setDescription(description);
        product.setPrice(price);
        product.setImage(productImage);
        product.setWeight(weight);
        product.setQuantity(quantity);
        return product;
    }

}
