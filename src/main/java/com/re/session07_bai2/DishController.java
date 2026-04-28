package com.re.session07_bai2;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.Arrays;
import java.util.List;

@Controller
@RequestMapping("/merchant/dish")
public class DishController {

    /**
     * @ModelAttribute ở cấp độ METHOD:
     * Spring MVC sẽ tự động gọi hàm này TRƯỚC KHI gọi bất kỳ
     * handler method (@GetMapping, @PostMapping...) nào trong Controller này.
     * Giá trị trả về được tự động đưa vào Model với key = "categories".
     * → Chỉ viết 1 lần, tất cả các trang trong Controller đều nhận được.
     */
    @ModelAttribute("categories")
    public List<String> populateCategories() {
        return Arrays.asList("Món chính", "Đồ uống", "Tráng miệng", "Topping");
    }

    // API 1: Mở form thêm mới
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("dish", new Dish());
        return "dish-add";
    }

    // API 2: Mở form chỉnh sửa
    @GetMapping("/edit")
    public String showEditForm(Model model) {
        model.addAttribute("dish", new Dish("Trà sữa", "Đồ uống"));
        return "dish-edit";
    }

    // API 3: Mở trang tìm kiếm
    @GetMapping("/search")
    public String showSearchPage() {
        return "dish-search";
    }
}