package com.zhangruibookssystem.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zhangruibookssystem.entity.*;
import com.zhangruibookssystem.mapper.*;
import com.zhangruibookssystem.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private UserInfoMapper userInfoMapper;

    @Autowired
    private UserRoleMapper userRoleMapper;

    @Autowired
    private RoleMapper roleMapper;

    @Autowired
    private PermissionMapper permissionMapper;

    @Autowired
    private RolePermissionMapper rolePermissionMapper;

    @Autowired
    private BookMapper bookMapper;

    @Autowired
    private OrderMapper orderMapper;

    @Autowired
    private ItemMapper itemMapper;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private UserService userService;

    private static final List<String> IMAGE_EXTENSIONS = Arrays.asList("jpg", "jpeg", "png", "gif", "webp");

    private Path getStaticImageDir() {
        Path staticDir = Paths.get("src", "main", "resources", "static", "img").toAbsolutePath().normalize();
        if (!Files.exists(staticDir)) {
            try {
                Files.createDirectories(staticDir);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return staticDir;
    }

    private String getFileExtension(String filename) {
        int lastDotIndex = filename.lastIndexOf('.');
        if (lastDotIndex == -1) {
            return "";
        }
        return filename.substring(lastDotIndex + 1);
    }

    // ==================== 仪表盘 ====================

    @GetMapping("/index")
    public String index(Model model) {
        model.addAttribute("userCount", userInfoMapper.selectCount(null));
        model.addAttribute("bookCount", bookMapper.selectCount(null));
        model.addAttribute("orderCount", orderMapper.selectCount(null));
        model.addAttribute("roleCount", roleMapper.selectCount(null));
        return "admin/index";
    }

    // ==================== 用户管理 ====================

    @GetMapping("/user/list")
    public String userList(@RequestParam(value = "pageNum", defaultValue = "1") int pageNum,
                           @RequestParam(value = "keyword", required = false) String keyword,
                           Model model) {
        int pageSize = 10;
        QueryWrapper<UserInfo> wrapper = new QueryWrapper<>();
        if (keyword != null && !keyword.trim().isEmpty()) {
            wrapper.like("userName", keyword.trim()).or().like("email", keyword.trim());
        }
        Page<UserInfo> page = userInfoMapper.selectPage(new Page<>(pageNum, pageSize), wrapper);

        List<Map<String, Object>> userList = new ArrayList<>();
        for (UserInfo user : page.getRecords()) {
            Map<String, Object> map = new HashMap<>();
            map.put("user", user);
            List<String> roles = userRoleMapper.selectRolesByUsername(user.getUserName());
            map.put("roles", roles);
            userList.add(map);
        }

        model.addAttribute("page", page);
        model.addAttribute("userList", userList);
        model.addAttribute("keyword", keyword);
        return "admin/user_list";
    }

    @GetMapping("/user/add")
    public String userAddPage(Model model) {
        model.addAttribute("roles", roleMapper.selectList(null));
        return "admin/user_form";
    }

    @PostMapping("/user/add")
    @Transactional
    public String userAdd(@RequestParam String username,
                          @RequestParam String password,
                          @RequestParam String email,
                          @RequestParam(required = false) List<Integer> roleIds,
                          RedirectAttributes redirectAttributes) {
        if (userService.isUsernameExist(username)) {
            redirectAttributes.addFlashAttribute("error", "用户名已存在");
            return "redirect:/admin/user/add";
        }

        UserInfo user = new UserInfo();
        user.setUserName(username);
        user.setPassword(passwordEncoder.encode(password));
        user.setEmail(email);
        userInfoMapper.insert(user);

        if (roleIds != null) {
            for (Integer roleId : roleIds) {
                UserRole ur = new UserRole();
                ur.setUsername(username);
                ur.setRoleId(roleId);
                userRoleMapper.insert(ur);
            }
        }

        redirectAttributes.addFlashAttribute("message", "用户添加成功");
        return "redirect:/admin/user/list";
    }

    @GetMapping("/user/edit/{username}")
    public String userEditPage(@PathVariable String username, Model model) {
        UserInfo user = userInfoMapper.selectById(username);
        if (user == null) {
            return "redirect:/admin/user/list";
        }

        List<String> userRoles = userRoleMapper.selectRolesByUsername(username);
        List<Role> roles = roleMapper.selectList(null);

        model.addAttribute("user", user);
        model.addAttribute("userRoles", userRoles);
        model.addAttribute("roles", roles);
        return "admin/user_form";
    }

    @PostMapping("/user/edit")
    @Transactional
    public String userEdit(@RequestParam String username,
                           @RequestParam(required = false) String password,
                           @RequestParam String email,
                           @RequestParam(required = false) List<Integer> roleIds,
                           RedirectAttributes redirectAttributes) {
        UserInfo user = userInfoMapper.selectById(username);
        if (user == null) {
            redirectAttributes.addFlashAttribute("error", "用户不存在");
            return "redirect:/admin/user/list";
        }

        user.setEmail(email);
        if (password != null && !password.trim().isEmpty()) {
            user.setPassword(passwordEncoder.encode(password));
        }
        userInfoMapper.updateById(user);

        QueryWrapper<UserRole> wrapper = new QueryWrapper<>();
        wrapper.eq("username", username);
        userRoleMapper.delete(wrapper);

        if (roleIds != null) {
            for (Integer roleId : roleIds) {
                UserRole ur = new UserRole();
                ur.setUsername(username);
                ur.setRoleId(roleId);
                userRoleMapper.insert(ur);
            }
        }

        redirectAttributes.addFlashAttribute("message", "用户更新成功");
        return "redirect:/admin/user/list";
    }

    @GetMapping("/user/delete/{username}")
    @Transactional
    public String userDelete(@PathVariable String username, RedirectAttributes redirectAttributes) {
        QueryWrapper<UserRole> urWrapper = new QueryWrapper<>();
        urWrapper.eq("username", username);
        userRoleMapper.delete(urWrapper);
        userInfoMapper.deleteById(username);
        redirectAttributes.addFlashAttribute("message", "用户删除成功");
        return "redirect:/admin/user/list";
    }

    // ==================== 图书管理 ====================

    @GetMapping("/book/list")
    public String bookList(@RequestParam(value = "pageNum", defaultValue = "1") int pageNum,
                           @RequestParam(value = "keyword", required = false) String keyword,
                           Model model) {
        int pageSize = 10;
        QueryWrapper<Book> wrapper = new QueryWrapper<>();
        if (keyword != null && !keyword.trim().isEmpty()) {
            wrapper.like("BOOKNAME", keyword.trim());
        }
        wrapper.orderByAsc("BID");
        Page<Book> page = bookMapper.selectPage(new Page<>(pageNum, pageSize), wrapper);

        model.addAttribute("page", page);
        model.addAttribute("keyword", keyword);
        return "admin/book_list";
    }

    @GetMapping("/book/add")
    public String bookAddPage() {
        return "admin/book_form";
    }

    @PostMapping("/book/add")
    public String bookAdd(@RequestParam String bookName,
                          @RequestParam String bPrice,
                          @RequestParam String imageType,
                          @RequestParam(required = false) MultipartFile file,
                          @RequestParam(required = false) String imageUrl,
                          @RequestParam Integer stock,
                          RedirectAttributes redirectAttributes,
                          Model model) {
        Book book = new Book();
        book.setBookName(bookName);
        book.setBPrice(bPrice);
        book.setStock(stock);

        String images = processImage(imageType, file, imageUrl, redirectAttributes);
        if (images == null) {
            return "admin/book_form";
        }
        book.setImages(images);

        bookMapper.insert(book);
        redirectAttributes.addFlashAttribute("message", "图书添加成功");
        return "redirect:/admin/book/list";
    }

    @GetMapping("/book/edit/{bid}")
    public String bookEditPage(@PathVariable Integer bid, Model model) {
        Book book = bookMapper.selectById(bid);
        if (book == null) {
            return "redirect:/admin/book/list";
        }
        model.addAttribute("book", book);
        return "admin/book_form";
    }

    @PostMapping("/book/edit")
    public String bookEdit(@RequestParam Integer bid,
                           @RequestParam String bookName,
                           @RequestParam String bPrice,
                           @RequestParam String imageType,
                           @RequestParam(required = false) MultipartFile file,
                           @RequestParam(required = false) String imageUrl,
                           @RequestParam Integer stock,
                           RedirectAttributes redirectAttributes,
                           Model model) {
        Book book = bookMapper.selectById(bid);
        if (book == null) {
            redirectAttributes.addFlashAttribute("error", "图书不存在");
            return "redirect:/admin/book/list";
        }

        book.setBookName(bookName);
        book.setBPrice(bPrice);
        book.setStock(stock);

        String images = processImage(imageType, file, imageUrl, redirectAttributes);
        if (images == null) {
            model.addAttribute("book", book);
            return "admin/book_form";
        }
        book.setImages(images);

        bookMapper.updateById(book);
        redirectAttributes.addFlashAttribute("message", "图书更新成功");
        return "redirect:/admin/book/list";
    }

    private String processImage(String imageType, MultipartFile file, 
                                String imageUrl, RedirectAttributes redirectAttributes) {
        switch (imageType) {
            case "upload":
                if (file != null && !file.isEmpty()) {
                    return handleFileUpload(file, redirectAttributes);
                }
                redirectAttributes.addFlashAttribute("error", "请选择要上传的图片");
                return null;
            case "url":
                if (StringUtils.hasText(imageUrl)) {
                    String url = imageUrl.trim();
                    if (url.startsWith("http://") || url.startsWith("https://")) {
                        return url;
                    }
                    redirectAttributes.addFlashAttribute("error", "请输入有效的图片URL");
                    return null;
                }
                redirectAttributes.addFlashAttribute("error", "请输入图片URL");
                return null;
            default:
                redirectAttributes.addFlashAttribute("error", "无效的图片类型");
                return null;
        }
    }

    private String handleFileUpload(MultipartFile file, RedirectAttributes redirectAttributes) {
        String originalFilename = file.getOriginalFilename();
        if (originalFilename == null) {
            redirectAttributes.addFlashAttribute("error", "文件名不能为空");
            return null;
        }

        String ext = getFileExtension(originalFilename).toLowerCase();
        if (!IMAGE_EXTENSIONS.contains(ext)) {
            redirectAttributes.addFlashAttribute("error", "不支持的图片格式，支持：jpg、jpeg、png、gif、webp");
            return null;
        }

        long size = file.getSize();
        if (size > 2 * 1024 * 1024) {
            redirectAttributes.addFlashAttribute("error", "图片大小不能超过 2MB");
            return null;
        }

        String newFilename = UUID.randomUUID().toString() + "." + ext;
        Path targetPath = getStaticImageDir().resolve(newFilename);

        try {
            Files.copy(file.getInputStream(), targetPath);
            return "/img/" + newFilename;
        } catch (IOException e) {
            e.printStackTrace();
            redirectAttributes.addFlashAttribute("error", "图片上传失败：" + e.getMessage());
            return null;
        }
    }

    @GetMapping("/book/delete/{bid}")
    public String bookDelete(@PathVariable Integer bid, RedirectAttributes redirectAttributes) {
        bookMapper.deleteById(bid);
        redirectAttributes.addFlashAttribute("message", "图书删除成功");
        return "redirect:/admin/book/list";
    }

    // ==================== 订单管理 ====================

    @GetMapping("/order/list")
    public String orderList(@RequestParam(value = "pageNum", defaultValue = "1") int pageNum,
                            Model model) {
        int pageSize = 10;
        QueryWrapper<Order> wrapper = new QueryWrapper<>();
        wrapper.orderByDesc("OID");
        Page<Order> page = orderMapper.selectPage(new Page<>(pageNum, pageSize), wrapper);

        List<Map<String, Object>> orderList = new ArrayList<>();
        for (Order order : page.getRecords()) {
            Map<String, Object> map = new HashMap<>();
            map.put("order", order);

            QueryWrapper<Item> itemWrapper = new QueryWrapper<>();
            itemWrapper.eq("OID", order.getOid());
            List<Item> items = itemMapper.selectList(itemWrapper);

            List<Map<String, Object>> itemList = new ArrayList<>();
            double total = 0;
            for (Item item : items) {
                Map<String, Object> im = new HashMap<>();
                Book book = bookMapper.selectById(item.getBid());
                im.put("bookName", book != null ? book.getBookName() : "未知");
                im.put("price", item.getPrice());
                im.put("count", item.getCount());
                im.put("totalPrice", item.getTotalPrice());
                im.put("createDate", item.getCreateDate());
                itemList.add(im);
                total += Double.parseDouble(item.getTotalPrice());
            }
            map.put("items", itemList);
            map.put("orderTotal", String.format("%.2f", total));
            orderList.add(map);
        }

        model.addAttribute("page", page);
        model.addAttribute("orderList", orderList);
        return "admin/order_list";
    }

    // ==================== 角色管理 ====================

    @GetMapping("/role/list")
    public String roleList(Model model) {
        List<Role> roles = roleMapper.selectList(null);
        List<Map<String, Object>> roleList = new ArrayList<>();
        for (Role role : roles) {
            Map<String, Object> map = new HashMap<>();
            map.put("role", role);

            List<String> perms = rolePermissionMapper.selectPermissionsByRoleId(role.getRoleId());
            map.put("permissions", perms);

            QueryWrapper<UserRole> wrapper = new QueryWrapper<>();
            wrapper.eq("ROLE_ID", role.getRoleId());
            map.put("userCount", userRoleMapper.selectCount(wrapper));

            roleList.add(map);
        }
        model.addAttribute("roleList", roleList);
        return "admin/role_list";
    }

    @GetMapping("/role/add")
    public String roleAddPage() {
        return "admin/role_form";
    }

    @PostMapping("/role/add")
    public String roleAdd(@RequestParam String roleName,
                          @RequestParam String roleDesc,
                          RedirectAttributes redirectAttributes) {
        Role role = new Role();
        role.setRoleName(roleName);
        role.setRoleDesc(roleDesc);
        roleMapper.insert(role);
        redirectAttributes.addFlashAttribute("message", "角色添加成功");
        return "redirect:/admin/role/list";
    }

    @GetMapping("/role/edit/{roleId}")
    public String roleEditPage(@PathVariable Integer roleId, Model model) {
        Role role = roleMapper.selectById(roleId);
        if (role == null) {
            return "redirect:/admin/role/list";
        }

        List<String> rolePerms = rolePermissionMapper.selectPermissionsByRoleId(roleId);
        List<Permission> allPerms = permissionMapper.selectList(null);

        model.addAttribute("role", role);
        model.addAttribute("rolePerms", rolePerms);
        model.addAttribute("allPerms", allPerms);
        return "admin/role_form";
    }

    @PostMapping("/role/edit")
    @Transactional
    public String roleEdit(@RequestParam Integer roleId,
                           @RequestParam String roleName,
                           @RequestParam String roleDesc,
                           @RequestParam(required = false) List<Integer> permIds,
                           RedirectAttributes redirectAttributes) {
        Role role = roleMapper.selectById(roleId);
        if (role == null) {
            redirectAttributes.addFlashAttribute("error", "角色不存在");
            return "redirect:/admin/role/list";
        }

        role.setRoleName(roleName);
        role.setRoleDesc(roleDesc);
        roleMapper.updateById(role);

        QueryWrapper<RolePermission> wrapper = new QueryWrapper<>();
        wrapper.eq("ROLE_ID", roleId);
        rolePermissionMapper.delete(wrapper);

        if (permIds != null) {
            for (Integer permId : permIds) {
                RolePermission rp = new RolePermission();
                rp.setRoleId(roleId);
                rp.setPermId(permId);
                rolePermissionMapper.insert(rp);
            }
        }

        redirectAttributes.addFlashAttribute("message", "角色更新成功");
        return "redirect:/admin/role/list";
    }

    @GetMapping("/role/delete/{roleId}")
    @Transactional
    public String roleDelete(@PathVariable Integer roleId, RedirectAttributes redirectAttributes) {
        QueryWrapper<RolePermission> rpWrapper = new QueryWrapper<>();
        rpWrapper.eq("ROLE_ID", roleId);
        rolePermissionMapper.delete(rpWrapper);

        QueryWrapper<UserRole> urWrapper = new QueryWrapper<>();
        urWrapper.eq("ROLE_ID", roleId);
        userRoleMapper.delete(urWrapper);

        roleMapper.deleteById(roleId);
        redirectAttributes.addFlashAttribute("message", "角色删除成功");
        return "redirect:/admin/role/list";
    }
}