package com.portal.controller;

import com.portal.common.PortalConstants;
import com.portal.common.PortalMenu;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

/**
 * 포털 웹 화면 (Thymeleaf)
 */
@Controller
public class PortalController {

    @GetMapping({"/", "/portal", "/portal/home"})
    public String home(Model model) {
        model.addAttribute("portalName", PortalConstants.PORTAL_NAME);
        model.addAttribute("menus", buildMenus("/portal/home"));
        model.addAttribute("pageTitle", "실시간 트랜잭션");
        model.addAttribute("query", "");
        return "portal/home";
    }

    @GetMapping("/portal/search")
    public String search(Model model, @RequestParam(required = false) String q) {
        model.addAttribute("portalName", PortalConstants.PORTAL_NAME);
        model.addAttribute("menus", buildMenus("/portal/search"));
        model.addAttribute("pageTitle", "전체 검색");
        model.addAttribute("query", q != null ? q : "");
        return "portal/search";
    }

    @GetMapping("/portal/sample")
    public String sample(Model model) {
        model.addAttribute("portalName", PortalConstants.PORTAL_NAME);
        model.addAttribute("menus", buildMenus("/portal/sample"));
        model.addAttribute("pageTitle", "샘플");
        model.addAttribute("query", "");
        return "portal/sample";
    }

    private List<PortalMenu> buildMenus(String currentPath) {
        return List.of(
                PortalMenu.of("home", "홈", "/portal/home", "/portal/home".equals(currentPath)),
                PortalMenu.of("search", "검색", "/portal/search", "/portal/search".equals(currentPath)),
                PortalMenu.of("sample", "샘플", "/portal/sample", "/portal/sample".equals(currentPath)),
                PortalMenu.of("api", "API 샘플", "/api/samples", false)
        );
    }
}
