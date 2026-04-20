package ss09.javaweb.it210_ss09_03.controller;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Controller
@RequestMapping("/home")
public class PageController implements WebMvcConfigurer {
    @PostMapping("/changeTheme")
    public String changeTheme(@RequestParam("theme") String theme,
                              HttpServletResponse response){
        Cookie cookie=new Cookie("theme",theme);
        cookie.setMaxAge(7*24*690*60);
        cookie.setHttpOnly(true);
        response.addCookie(cookie);
        return  "redirect:/";
    }
    @GetMapping("/")
    public String home(@CookieValue(value = "theme",
                               defaultValue = "light") String theme,
                       Model model) {
        model.addAttribute("theme", theme);
        return "home";
    }
}

/*
Công cụ sử dụng: Cookie

Lý do: Cookie được lưu trực tiếp trên trình duyệt của người dùng và có thể thiết lập thời gian sống (maxAge), phù hợp với yêu cầu ghi nhớ trong 30 ngày kể cả khi tắt trình duyệt. Session không phù hợp vì sẽ bị mất khi người dùng đóng trình duyệt.

Chống XSS: Đặt thuộc tính HttpOnly cho Cookie để ngăn JavaScript truy cập vào document.cookie. Ngoài ra có thể kết hợp thêm Secure để chỉ gửi qua HTTPS.
 */