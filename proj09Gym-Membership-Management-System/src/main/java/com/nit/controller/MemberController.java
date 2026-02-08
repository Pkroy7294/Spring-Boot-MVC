package com.nit.controller;

import java.beans.PropertyEditorSupport;
import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.nit.entity.Member;
import com.nit.service.MemberService;

@Controller
public class MemberController {

    private final MemberService service;

    public MemberController(MemberService service) {
        this.service = service;
    }

    @InitBinder
    public void initBinder(WebDataBinder binder) {
        binder.registerCustomEditor(LocalDate.class,
            new PropertyEditorSupport() {
                @Override
                public void setAsText(String text) throws IllegalArgumentException {
                    setValue(LocalDate.parse(text));
                }
            });
    }

    @GetMapping("/list")
    public String listMembers(Model model) {
        model.addAttribute("members", service.findAll());
        return "index";
    }

    @GetMapping("/add")
    public String addMember(Model model) {
        model.addAttribute("member", new Member());
        return "add-member";
    }

    @PostMapping("/save")
    public String saveMember(@ModelAttribute("member") Member member) {
        service.addMember(member);
        return "redirect:/list";
    }

    @GetMapping("/edit/{id}")
    public String editMember(@PathVariable Long id, Model model) {
        Member m = service.findById(id).orElse(null);
        model.addAttribute("member", m);
        return "add-member";
    }

    @GetMapping("/delete/{id}")
    public String deleteMember(@PathVariable long id) {
        service.deleteByMember(id);
        return "redirect:/list";
    }

    @GetMapping("/expired")
    public String expiredMembers(Model model) {
        LocalDate today = LocalDate.now();
        List<Member> expiredList = service.findExpried(today);

        model.addAttribute("expiredMembers", expiredList);
        return "expired-members";
    }
}
