package Library.example.LibraryManagement.interfaces;

import Library.example.LibraryManagement.entitys.Member;

public interface MemberService {

    Member registerMember(Member member);

    Member getMemberById(Long id);
}
