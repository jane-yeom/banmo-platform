package com.banmo.platform.domain.member.mapper;

import com.banmo.platform.domain.member.model.Member;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface MemberMapper {
    void insertMember(Member member);

    Member findByEmail(String email);

    // 닉네임으로 회원 정보 조회 (중복체크)
    int countByNickname(@Param("nickname") String nickname);

    // 매너 온도 업데이트 (리뷰 완료 시 호출)
    void update(@Param("memberId") Long memberId, @Param("point") Double point);

    Member findByLoginId(String loginId, String password);
}
