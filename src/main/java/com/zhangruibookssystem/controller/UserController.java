package com.zhangruibookssystem.controller;

import com.zhangruibookssystem.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.HashMap;
import java.util.Map;

@Controller
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    /**
     * 登录页面
     * Spring Security 接管登录认证，此处仅处理页面展示
     * ?error  → 显示"用户名或密码错误"
     * ?logout → 显示"已退出登录"
     */
    @GetMapping("/login")
    public String loginPage(@RequestParam(value = "error", required = false) String error,
                            @RequestParam(value = "logout", required = false) String logout,
                            Model model) {
        if (error != null) {
            model.addAttribute("error", "用户名或密码错误");
        }
        if (logout != null) {
            model.addAttribute("message", "已退出登录");
        }
        return "login";
    }

    /**
     * 注册页面
     */
    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }

    /**
     * 处理注册请求
     */
    @PostMapping("/register")
    public String register(@RequestParam String username,
                           @RequestParam String password,
                           @RequestParam String email,
                           Model model,
                           RedirectAttributes redirectAttributes) {
        // 表单非空验证
        if (username == null || username.trim().isEmpty()) {
            model.addAttribute("error", "用户名不能为空");
            model.addAttribute("email", email);
            return "register";
        }
        if (password == null || password.trim().isEmpty()) {
            model.addAttribute("error", "密码不能为空");
            model.addAttribute("username", username);
            model.addAttribute("email", email);
            return "register";
        }
        if (email == null || email.trim().isEmpty()) {
            model.addAttribute("error", "邮箱不能为空");
            model.addAttribute("username", username);
            return "register";
        }

        boolean success = userService.register(username.trim(), password, email.trim());
        if (success) {
            redirectAttributes.addFlashAttribute("message", "注册成功，请登录");
            return "redirect:/user/login";
        } else {
            model.addAttribute("error", "该用户名已被注册");
            model.addAttribute("username", username);
            model.addAttribute("email", email);
            return "register";
        }
    }

    /**
     * Ajax 检查用户名是否已存在
     */
    @GetMapping("/checkUsername")
    @ResponseBody
    public Map<String, Object> checkUsername(@RequestParam String username) {
        Map<String, Object> result = new HashMap<>();
        boolean exists = userService.isUsernameExist(username);
        result.put("exists", exists);
        return result;
    }
}