package Library.example.LibraryManagement.controller;



import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import Library.example.LibraryManagement.entitys.Member;
import Library.example.LibraryManagement.interfaces.MemberService;

@RestController
@RequestMapping("/members")
public class MemberController {

    private final MemberService memberService;

    // ✅ Constructor Injection (No Lombok)
    public MemberController(MemberService memberService) {
        this.memberService = memberService;
    }

    // ✅ Register Member
    @PostMapping
    public ResponseEntity<Member> registerMember(@RequestBody Member member) {
        return ResponseEntity.ok(memberService.registerMember(member));
    }

    // ✅ Get Member by ID
    @GetMapping("/{id}")
    public ResponseEntity<Member> getMemberById(@PathVariable Long id) {
        return ResponseEntity.ok(memberService.getMemberById(id));
    }
}
