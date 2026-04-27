package com.restaurant.exercise_03.controller;

import com.restaurant.exercise_03.model.Food;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Controller xử lý module Thêm Món Ăn Mới (Bài 3).
 *
 * Đặc điểm:
 *  - Quản lý dữ liệu tạm trong bộ nhớ (static List<Food>)
 *  - Upload ảnh vào thư mục vật lý C:/RikkeiFood_Temp/
 *  - Validation 3 tầng: file rỗng, sai định dạng, giá âm
 */
@Controller
@RequestMapping("/bai3/food")
public class FoodController {

    // ================================================================
    // IN-MEMORY STORE
    // Static List — tồn tại suốt vòng đời ứng dụng, chia sẻ toàn cục
    // ================================================================
    private static final List<Food> foodList = new ArrayList<>();

    // Thư mục lưu ảnh trên server vật lý
    private static final String UPLOAD_DIR = "C:/RikkeiFood_Temp/";

    // Danh sách định dạng được chấp nhận
    private static final List<String> ALLOWED_EXTENSIONS = Arrays.asList("jpg", "jpeg", "png");

    // ================================================================
    // @ModelAttribute — inject danh mục vào TẤT CẢ view của controller này
    // ================================================================
    @ModelAttribute("categories")
    public List<String> populateCategories() {
        return Arrays.asList("Khai vị", "Món chính", "Tráng miệng", "Đồ uống");
    }

    // ================================================================
    // GET /bai3/food/add — Hiển thị form thêm món mới
    // ================================================================
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("food", new Food());
        return "food-add";
    }

    // ================================================================
    // POST /bai3/food/add — Xử lý submit form + validation + upload
    // ================================================================
    @PostMapping("/add")
    public String handleAddFood(
            @RequestParam("name")     String name,
            @RequestParam("category") String category,
            @RequestParam("price")    double price,
            @RequestParam("image")    MultipartFile file,
            Model model) {

        // --------------------------------------------------------
        // VALIDATION TẦNG 1: Kiểm tra file có được đính kèm không
        // --------------------------------------------------------
        if (file.isEmpty()) {
            model.addAttribute("error", "Vui lòng chọn file ảnh trước khi thêm món.");
            model.addAttribute("food", new Food());
            return "food-add";
        }

        // --------------------------------------------------------
        // VALIDATION TẦNG 2: Kiểm tra định dạng file (extension)
        // Chỉ chấp nhận: .jpg, .jpeg, .png
        // --------------------------------------------------------
        String originalFilename = file.getOriginalFilename();
        String extension = "";
        if (originalFilename != null && originalFilename.contains(".")) {
            extension = originalFilename
                    .substring(originalFilename.lastIndexOf('.') + 1)
                    .toLowerCase();
        }

        if (!ALLOWED_EXTENSIONS.contains(extension)) {
            model.addAttribute("error",
                    "Định dạng file không hợp lệ. Chỉ chấp nhận: JPG, JPEG, PNG.");
            model.addAttribute("food", new Food());
            return "food-add";
        }

        // --------------------------------------------------------
        // VALIDATION TẦNG 3: Kiểm tra giá tiền phải >= 0
        // --------------------------------------------------------
        if (price < 0) {
            model.addAttribute("error", "Giá tiền phải lớn hơn hoặc bằng 0.");
            model.addAttribute("food", new Food());
            return "food-add";
        }

        // --------------------------------------------------------
        // LƯU FILE vào thư mục vật lý C:/RikkeiFood_Temp/
        // --------------------------------------------------------
        String savedFilename = System.currentTimeMillis() + "_" + originalFilename;
        String savedPath = UPLOAD_DIR + savedFilename;

        try {
            // Tạo thư mục nếu chưa tồn tại
            File uploadDir = new File(UPLOAD_DIR);
            if (!uploadDir.exists()) {
                uploadDir.mkdirs();
            }

            // Chuyển MultipartFile → file vật lý
            file.transferTo(new File(savedPath));

        } catch (IOException e) {
            model.addAttribute("error",
                    "Lỗi khi lưu file: " + e.getMessage());
            model.addAttribute("food", new Food());
            return "food-add";
        }

        // --------------------------------------------------------
        // LƯU VÀO IN-MEMORY LIST
        // --------------------------------------------------------
        Food newFood = new Food(name, category, price, savedPath);
        foodList.add(newFood);

        // --------------------------------------------------------
        // XÁC NHẬN: In thông tin ra console
        // --------------------------------------------------------
        System.out.println("========================================");
        System.out.println("[RikkeiFood] Món vừa thêm: " + newFood);
        System.out.println("[RikkeiFood] Tổng số món hiện tại: " + foodList.size());
        System.out.println("========================================");

        // --------------------------------------------------------
        // PRG (Post-Redirect-Get): Redirect sang trang danh sách
        // --------------------------------------------------------
        return "redirect:/bai3/food/list";
    }

    // ================================================================
    // GET /bai3/food/list — Hiển thị danh sách tất cả món đã thêm
    // ================================================================
    @GetMapping("/list")
    public String showFoodList(Model model) {
        model.addAttribute("foods", foodList);
        model.addAttribute("total", foodList.size());
        return "food-list";
    }
}
