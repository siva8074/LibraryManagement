package Library.example.LibraryManagement.repository;




import org.springframework.data.jpa.repository.JpaRepository;

import Library.example.LibraryManagement.entitys.Member;

import java.util.Optional;

public interface MemberRepository extends JpaRepository<Member, Long> {

    Optional<Member> findByEmail(String email);
}