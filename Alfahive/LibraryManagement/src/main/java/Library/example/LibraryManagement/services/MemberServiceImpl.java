package Library.example.LibraryManagement.services;




import org.springframework.stereotype.Service;

import Library.example.LibraryManagement.entitys.Member;
import Library.example.LibraryManagement.interfaces.MemberService;
import Library.example.LibraryManagement.repository.MemberRepository;

@Service
public class MemberServiceImpl implements MemberService {

    private final MemberRepository memberRepository;

    // ✅ Constructor Injection (No Lombok)
    public MemberServiceImpl(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    // ✅ Register Member
    @Override
    public Member registerMember(Member member) {

        // Check duplicate email
        memberRepository.findByEmail(member.getEmail())
                .ifPresent(m -> {
                    throw new RuntimeException("Email already registered");
                });

        return memberRepository.save(member);
    }

    // ✅ Get Member by ID
    @Override
    public Member getMemberById(Long id) {
        return memberRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Member not found with id: " + id));
    }
}
